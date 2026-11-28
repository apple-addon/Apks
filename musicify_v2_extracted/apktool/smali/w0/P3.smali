.class public final Lw0/P3;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lw0/P3;->a:F

    .line 5
    .line 6
    return-void
.end method

.method public static final a(LO0/i;LH0/h;LH0/h;LH0/h;LH0/h;IJJLS/k1;LH0/h;Lz0/n;II)V
    .locals 30

    .line 1
    move/from16 v13, p13

    .line 2
    .line 3
    move/from16 v14, p14

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    const/16 v1, 0x80

    .line 7
    .line 8
    const v2, -0x4835c278

    .line 9
    .line 10
    .line 11
    move-object/from16 v3, p12

    .line 12
    .line 13
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x1

    .line 18
    and-int/lit8 v4, v14, 0x1

    .line 19
    .line 20
    const/4 v5, 0x2

    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    or-int/lit8 v6, v13, 0x6

    .line 24
    .line 25
    move v7, v6

    .line 26
    move-object/from16 v6, p0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    and-int/lit8 v6, v13, 0x6

    .line 30
    .line 31
    if-nez v6, :cond_2

    .line 32
    .line 33
    move-object/from16 v6, p0

    .line 34
    .line 35
    invoke-virtual {v2, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    if-eqz v7, :cond_1

    .line 40
    .line 41
    move v7, v0

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    move v7, v5

    .line 44
    :goto_0
    or-int/2addr v7, v13

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move-object/from16 v6, p0

    .line 47
    .line 48
    move v7, v13

    .line 49
    :goto_1
    and-int/lit8 v8, v14, 0x2

    .line 50
    .line 51
    if-eqz v8, :cond_4

    .line 52
    .line 53
    or-int/lit8 v7, v7, 0x30

    .line 54
    .line 55
    :cond_3
    move-object/from16 v9, p1

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    and-int/lit8 v9, v13, 0x30

    .line 59
    .line 60
    if-nez v9, :cond_3

    .line 61
    .line 62
    move-object/from16 v9, p1

    .line 63
    .line 64
    invoke-virtual {v2, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    if-eqz v10, :cond_5

    .line 69
    .line 70
    const/16 v10, 0x20

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_5
    const/16 v10, 0x10

    .line 74
    .line 75
    :goto_2
    or-int/2addr v7, v10

    .line 76
    :goto_3
    and-int/2addr v0, v14

    .line 77
    if-eqz v0, :cond_7

    .line 78
    .line 79
    or-int/lit16 v7, v7, 0x180

    .line 80
    .line 81
    :cond_6
    move-object/from16 v10, p2

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_7
    and-int/lit16 v10, v13, 0x180

    .line 85
    .line 86
    if-nez v10, :cond_6

    .line 87
    .line 88
    move-object/from16 v10, p2

    .line 89
    .line 90
    invoke-virtual {v2, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v11

    .line 94
    if-eqz v11, :cond_8

    .line 95
    .line 96
    const/16 v11, 0x100

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_8
    move v11, v1

    .line 100
    :goto_4
    or-int/2addr v7, v11

    .line 101
    :goto_5
    const v11, 0x36c00

    .line 102
    .line 103
    .line 104
    or-int/2addr v7, v11

    .line 105
    const/high16 v11, 0x180000

    .line 106
    .line 107
    and-int/2addr v11, v13

    .line 108
    if-nez v11, :cond_b

    .line 109
    .line 110
    and-int/lit8 v11, v14, 0x40

    .line 111
    .line 112
    if-nez v11, :cond_9

    .line 113
    .line 114
    move-wide/from16 v11, p6

    .line 115
    .line 116
    invoke-virtual {v2, v11, v12}, Lz0/q;->f(J)Z

    .line 117
    .line 118
    .line 119
    move-result v15

    .line 120
    if-eqz v15, :cond_a

    .line 121
    .line 122
    const/high16 v15, 0x100000

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_9
    move-wide/from16 v11, p6

    .line 126
    .line 127
    :cond_a
    const/high16 v15, 0x80000

    .line 128
    .line 129
    :goto_6
    or-int/2addr v7, v15

    .line 130
    goto :goto_7

    .line 131
    :cond_b
    move-wide/from16 v11, p6

    .line 132
    .line 133
    :goto_7
    const/high16 v15, 0xc00000

    .line 134
    .line 135
    and-int v16, v13, v15

    .line 136
    .line 137
    if-nez v16, :cond_e

    .line 138
    .line 139
    and-int/lit16 v5, v14, 0x80

    .line 140
    .line 141
    if-nez v5, :cond_c

    .line 142
    .line 143
    move v5, v3

    .line 144
    move/from16 v16, v4

    .line 145
    .line 146
    move-wide/from16 v3, p8

    .line 147
    .line 148
    invoke-virtual {v2, v3, v4}, Lz0/q;->f(J)Z

    .line 149
    .line 150
    .line 151
    move-result v17

    .line 152
    if-eqz v17, :cond_d

    .line 153
    .line 154
    const/high16 v17, 0x800000

    .line 155
    .line 156
    goto :goto_8

    .line 157
    :cond_c
    move v5, v3

    .line 158
    move/from16 v16, v4

    .line 159
    .line 160
    move-wide/from16 v3, p8

    .line 161
    .line 162
    :cond_d
    const/high16 v17, 0x400000

    .line 163
    .line 164
    :goto_8
    or-int v7, v7, v17

    .line 165
    .line 166
    goto :goto_9

    .line 167
    :cond_e
    move v5, v3

    .line 168
    move/from16 v16, v4

    .line 169
    .line 170
    move-wide/from16 v3, p8

    .line 171
    .line 172
    :goto_9
    const/high16 v17, 0x2000000

    .line 173
    .line 174
    or-int v7, v7, v17

    .line 175
    .line 176
    const v17, 0x12492493

    .line 177
    .line 178
    .line 179
    move/from16 v18, v5

    .line 180
    .line 181
    and-int v5, v7, v17

    .line 182
    .line 183
    move/from16 v17, v15

    .line 184
    .line 185
    const v15, 0x12492492

    .line 186
    .line 187
    .line 188
    const/16 v19, 0x0

    .line 189
    .line 190
    if-eq v5, v15, :cond_f

    .line 191
    .line 192
    move/from16 v5, v18

    .line 193
    .line 194
    goto :goto_a

    .line 195
    :cond_f
    move/from16 v5, v19

    .line 196
    .line 197
    :goto_a
    and-int/lit8 v15, v7, 0x1

    .line 198
    .line 199
    invoke-virtual {v2, v15, v5}, Lz0/q;->s(IZ)Z

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    if-eqz v5, :cond_1d

    .line 204
    .line 205
    invoke-virtual {v2}, Lz0/q;->z0()V

    .line 206
    .line 207
    .line 208
    and-int/lit8 v5, v13, 0x1

    .line 209
    .line 210
    const v15, -0xe000001

    .line 211
    .line 212
    .line 213
    const v19, -0x1c00001

    .line 214
    .line 215
    .line 216
    const v20, -0x380001

    .line 217
    .line 218
    .line 219
    if-eqz v5, :cond_13

    .line 220
    .line 221
    invoke-virtual {v2}, Lz0/q;->g0()Z

    .line 222
    .line 223
    .line 224
    move-result v5

    .line 225
    if-eqz v5, :cond_10

    .line 226
    .line 227
    goto :goto_c

    .line 228
    :cond_10
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 229
    .line 230
    .line 231
    and-int/lit8 v0, v14, 0x40

    .line 232
    .line 233
    if-eqz v0, :cond_11

    .line 234
    .line 235
    and-int v7, v7, v20

    .line 236
    .line 237
    :cond_11
    and-int/lit16 v0, v14, 0x80

    .line 238
    .line 239
    if-eqz v0, :cond_12

    .line 240
    .line 241
    and-int v7, v7, v19

    .line 242
    .line 243
    :cond_12
    and-int v0, v7, v15

    .line 244
    .line 245
    move-object/from16 v8, p4

    .line 246
    .line 247
    move/from16 v1, p5

    .line 248
    .line 249
    move-wide/from16 v19, v3

    .line 250
    .line 251
    move-object v5, v6

    .line 252
    move-object v6, v9

    .line 253
    move-object/from16 v3, p10

    .line 254
    .line 255
    move v4, v0

    .line 256
    move-object/from16 v0, p3

    .line 257
    .line 258
    :goto_b
    move/from16 v9, v17

    .line 259
    .line 260
    move/from16 v7, v18

    .line 261
    .line 262
    move-wide/from16 v17, v11

    .line 263
    .line 264
    goto :goto_f

    .line 265
    :cond_13
    :goto_c
    if-eqz v16, :cond_14

    .line 266
    .line 267
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 268
    .line 269
    goto :goto_d

    .line 270
    :cond_14
    move-object v5, v6

    .line 271
    :goto_d
    if-eqz v8, :cond_15

    .line 272
    .line 273
    sget-object v6, Lw0/t0;->a:LH0/h;

    .line 274
    .line 275
    goto :goto_e

    .line 276
    :cond_15
    move-object v6, v9

    .line 277
    :goto_e
    if-eqz v0, :cond_16

    .line 278
    .line 279
    sget-object v0, Lw0/t0;->b:LH0/h;

    .line 280
    .line 281
    move-object v10, v0

    .line 282
    :cond_16
    sget-object v0, Lw0/t0;->c:LH0/h;

    .line 283
    .line 284
    sget-object v8, Lw0/t0;->d:LH0/h;

    .line 285
    .line 286
    and-int/lit8 v9, v14, 0x40

    .line 287
    .line 288
    if-eqz v9, :cond_17

    .line 289
    .line 290
    sget-object v9, Lw0/q0;->a:Lz0/E1;

    .line 291
    .line 292
    invoke-virtual {v2, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v9

    .line 296
    check-cast v9, Lw0/o0;

    .line 297
    .line 298
    iget-wide v11, v9, Lw0/o0;->n:J

    .line 299
    .line 300
    and-int v7, v7, v20

    .line 301
    .line 302
    :cond_17
    and-int/2addr v1, v14

    .line 303
    if-eqz v1, :cond_18

    .line 304
    .line 305
    invoke-static {v11, v12, v2}, Lw0/q0;->b(JLz0/n;)J

    .line 306
    .line 307
    .line 308
    move-result-wide v3

    .line 309
    and-int v7, v7, v19

    .line 310
    .line 311
    :cond_18
    sget-object v1, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 312
    .line 313
    invoke-static {v2}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-static {v2}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 318
    .line 319
    .line 320
    move-result-object v9

    .line 321
    move/from16 v16, v15

    .line 322
    .line 323
    new-instance v15, LS/k1;

    .line 324
    .line 325
    iget-object v9, v9, LS/w1;->b:LS/b;

    .line 326
    .line 327
    iget-object v1, v1, LS/w1;->g:LS/b;

    .line 328
    .line 329
    invoke-direct {v15, v1, v9}, LS/k1;-><init>(LS/t1;LS/t1;)V

    .line 330
    .line 331
    .line 332
    and-int v1, v7, v16

    .line 333
    .line 334
    move-wide/from16 v19, v3

    .line 335
    .line 336
    move-object v3, v15

    .line 337
    move v4, v1

    .line 338
    const/4 v1, 0x2

    .line 339
    goto :goto_b

    .line 340
    :goto_f
    invoke-virtual {v2}, Lz0/q;->Z()V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v2, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result v11

    .line 347
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v12

    .line 351
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 352
    .line 353
    if-nez v11, :cond_19

    .line 354
    .line 355
    if-ne v12, v15, :cond_1a

    .line 356
    .line 357
    :cond_19
    new-instance v12, Lx0/i0;

    .line 358
    .line 359
    invoke-direct {v12, v3}, Lx0/i0;-><init>(LS/t1;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 363
    .line 364
    .line 365
    :cond_1a
    check-cast v12, Lx0/i0;

    .line 366
    .line 367
    invoke-virtual {v2, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v11

    .line 371
    invoke-virtual {v2, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v16

    .line 375
    or-int v11, v11, v16

    .line 376
    .line 377
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v7

    .line 381
    if-nez v11, :cond_1b

    .line 382
    .line 383
    if-ne v7, v15, :cond_1c

    .line 384
    .line 385
    :cond_1b
    new-instance v7, LQ7/j;

    .line 386
    .line 387
    const/4 v11, 0x5

    .line 388
    invoke-direct {v7, v12, v11, v3}, LQ7/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v2, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    :cond_1c
    check-cast v7, Loi/l;

    .line 395
    .line 396
    invoke-static {v5, v7}, LS/y1;->b(LO0/i;Loi/l;)LO0/i;

    .line 397
    .line 398
    .line 399
    move-result-object v15

    .line 400
    new-instance v7, Lw0/I3;

    .line 401
    .line 402
    move-object/from16 p3, p11

    .line 403
    .line 404
    move-object/from16 p4, v0

    .line 405
    .line 406
    move/from16 p1, v1

    .line 407
    .line 408
    move-object/from16 p2, v6

    .line 409
    .line 410
    move-object/from16 p0, v7

    .line 411
    .line 412
    move-object/from16 p5, v8

    .line 413
    .line 414
    move-object/from16 p7, v10

    .line 415
    .line 416
    move-object/from16 p6, v12

    .line 417
    .line 418
    invoke-direct/range {p0 .. p7}, Lw0/I3;-><init>(ILH0/h;LH0/h;LH0/h;LH0/h;Lx0/i0;LH0/h;)V

    .line 419
    .line 420
    .line 421
    const v11, 0x329906e3

    .line 422
    .line 423
    .line 424
    const/4 v12, 0x1

    .line 425
    invoke-static {v11, v12, v7, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 426
    .line 427
    .line 428
    move-result-object v24

    .line 429
    shr-int/lit8 v4, v4, 0xc

    .line 430
    .line 431
    and-int/lit16 v7, v4, 0x380

    .line 432
    .line 433
    or-int/2addr v7, v9

    .line 434
    and-int/lit16 v4, v4, 0x1c00

    .line 435
    .line 436
    or-int v26, v7, v4

    .line 437
    .line 438
    const/16 v22, 0x0

    .line 439
    .line 440
    const/16 v23, 0x0

    .line 441
    .line 442
    const/16 v16, 0x0

    .line 443
    .line 444
    const/16 v21, 0x0

    .line 445
    .line 446
    const/16 v27, 0x72

    .line 447
    .line 448
    move-object/from16 v25, v2

    .line 449
    .line 450
    invoke-static/range {v15 .. v27}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 451
    .line 452
    .line 453
    move-object v4, v0

    .line 454
    move-object v11, v3

    .line 455
    move-object v2, v6

    .line 456
    move-object v3, v10

    .line 457
    move-wide/from16 v9, v19

    .line 458
    .line 459
    move v6, v1

    .line 460
    move-object v1, v5

    .line 461
    move-object v5, v8

    .line 462
    move-wide/from16 v7, v17

    .line 463
    .line 464
    goto :goto_10

    .line 465
    :cond_1d
    move-object/from16 v25, v2

    .line 466
    .line 467
    invoke-virtual/range {v25 .. v25}, Lz0/q;->I()V

    .line 468
    .line 469
    .line 470
    move-object/from16 v5, p4

    .line 471
    .line 472
    move-object v1, v6

    .line 473
    move-object v2, v9

    .line 474
    move-wide v7, v11

    .line 475
    move/from16 v6, p5

    .line 476
    .line 477
    move-object/from16 v11, p10

    .line 478
    .line 479
    move-wide/from16 v28, v3

    .line 480
    .line 481
    move-object/from16 v4, p3

    .line 482
    .line 483
    move-object v3, v10

    .line 484
    move-wide/from16 v9, v28

    .line 485
    .line 486
    :goto_10
    invoke-virtual/range {v25 .. v25}, Lz0/q;->a0()Lz0/S0;

    .line 487
    .line 488
    .line 489
    move-result-object v15

    .line 490
    if-eqz v15, :cond_1e

    .line 491
    .line 492
    new-instance v0, Lw0/E3;

    .line 493
    .line 494
    move-object/from16 v12, p11

    .line 495
    .line 496
    invoke-direct/range {v0 .. v14}, Lw0/E3;-><init>(LO0/i;LH0/h;LH0/h;LH0/h;LH0/h;IJJLS/k1;LH0/h;II)V

    .line 497
    .line 498
    .line 499
    iput-object v0, v15, Lz0/S0;->d:Loi/p;

    .line 500
    .line 501
    :cond_1e
    return-void
.end method

.method public static final b(ILH0/h;LH0/h;LH0/h;LH0/h;LS/t1;LH0/h;Lz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move-object/from16 v7, p6

    .line 10
    .line 11
    const v0, -0x10b4d90d

    .line 12
    .line 13
    .line 14
    move-object/from16 v1, p7

    .line 15
    .line 16
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    move/from16 v13, p0

    .line 21
    .line 22
    invoke-virtual {v0, v13}, Lz0/q;->e(I)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x2

    .line 31
    :goto_0
    or-int v1, p8, v1

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v8

    .line 37
    const/16 v9, 0x20

    .line 38
    .line 39
    if-eqz v8, :cond_1

    .line 40
    .line 41
    move v8, v9

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/16 v8, 0x10

    .line 44
    .line 45
    :goto_1
    or-int/2addr v1, v8

    .line 46
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    if-eqz v8, :cond_2

    .line 51
    .line 52
    const/16 v8, 0x100

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v8, 0x80

    .line 56
    .line 57
    :goto_2
    or-int/2addr v1, v8

    .line 58
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    const/16 v11, 0x800

    .line 63
    .line 64
    if-eqz v8, :cond_3

    .line 65
    .line 66
    move v8, v11

    .line 67
    goto :goto_3

    .line 68
    :cond_3
    const/16 v8, 0x400

    .line 69
    .line 70
    :goto_3
    or-int/2addr v1, v8

    .line 71
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    if-eqz v8, :cond_4

    .line 76
    .line 77
    const/16 v8, 0x4000

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_4
    const/16 v8, 0x2000

    .line 81
    .line 82
    :goto_4
    or-int/2addr v1, v8

    .line 83
    move-object/from16 v8, p5

    .line 84
    .line 85
    invoke-virtual {v0, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v14

    .line 89
    if-eqz v14, :cond_5

    .line 90
    .line 91
    const/high16 v14, 0x20000

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_5
    const/high16 v14, 0x10000

    .line 95
    .line 96
    :goto_5
    or-int/2addr v1, v14

    .line 97
    invoke-virtual {v0, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v14

    .line 101
    if-eqz v14, :cond_6

    .line 102
    .line 103
    const/high16 v14, 0x100000

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_6
    const/high16 v14, 0x80000

    .line 107
    .line 108
    :goto_6
    or-int/2addr v1, v14

    .line 109
    const v14, 0x92493

    .line 110
    .line 111
    .line 112
    and-int/2addr v14, v1

    .line 113
    const/4 v15, 0x1

    .line 114
    const v6, 0x92492

    .line 115
    .line 116
    .line 117
    if-eq v14, v6, :cond_7

    .line 118
    .line 119
    move v6, v15

    .line 120
    goto :goto_7

    .line 121
    :cond_7
    const/4 v6, 0x0

    .line 122
    :goto_7
    and-int/lit8 v14, v1, 0x1

    .line 123
    .line 124
    invoke-virtual {v0, v14, v6}, Lz0/q;->s(IZ)Z

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    if-eqz v6, :cond_1c

    .line 129
    .line 130
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 135
    .line 136
    if-ne v6, v14, :cond_8

    .line 137
    .line 138
    new-instance v6, Lw0/L3;

    .line 139
    .line 140
    invoke-direct {v6}, Lw0/L3;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_8
    check-cast v6, Lw0/L3;

    .line 147
    .line 148
    and-int/lit8 v10, v1, 0x70

    .line 149
    .line 150
    if-ne v10, v9, :cond_9

    .line 151
    .line 152
    move v9, v15

    .line 153
    goto :goto_8

    .line 154
    :cond_9
    const/4 v9, 0x0

    .line 155
    :goto_8
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    if-nez v9, :cond_a

    .line 160
    .line 161
    if-ne v10, v14, :cond_b

    .line 162
    .line 163
    :cond_a
    new-instance v9, Lw0/O3;

    .line 164
    .line 165
    invoke-direct {v9, v2}, Lw0/O3;-><init>(LH0/h;)V

    .line 166
    .line 167
    .line 168
    new-instance v10, LH0/h;

    .line 169
    .line 170
    const v12, 0x24128b30

    .line 171
    .line 172
    .line 173
    invoke-direct {v10, v12, v9, v15}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    :cond_b
    check-cast v10, Loi/p;

    .line 180
    .line 181
    and-int/lit16 v9, v1, 0x1c00

    .line 182
    .line 183
    if-ne v9, v11, :cond_c

    .line 184
    .line 185
    move v9, v15

    .line 186
    goto :goto_9

    .line 187
    :cond_c
    const/4 v9, 0x0

    .line 188
    :goto_9
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v11

    .line 192
    if-nez v9, :cond_d

    .line 193
    .line 194
    if-ne v11, v14, :cond_e

    .line 195
    .line 196
    :cond_d
    new-instance v9, Lw0/N3;

    .line 197
    .line 198
    invoke-direct {v9, v4}, Lw0/N3;-><init>(LH0/h;)V

    .line 199
    .line 200
    .line 201
    new-instance v11, LH0/h;

    .line 202
    .line 203
    const v12, 0x18f7e4f7

    .line 204
    .line 205
    .line 206
    invoke-direct {v11, v12, v9, v15}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    :cond_e
    check-cast v11, Loi/p;

    .line 213
    .line 214
    const v9, 0xe000

    .line 215
    .line 216
    .line 217
    and-int/2addr v9, v1

    .line 218
    const/16 v12, 0x4000

    .line 219
    .line 220
    if-ne v9, v12, :cond_f

    .line 221
    .line 222
    move v9, v15

    .line 223
    goto :goto_a

    .line 224
    :cond_f
    const/4 v9, 0x0

    .line 225
    :goto_a
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v12

    .line 229
    if-nez v9, :cond_10

    .line 230
    .line 231
    if-ne v12, v14, :cond_11

    .line 232
    .line 233
    :cond_10
    new-instance v9, Lw0/M3;

    .line 234
    .line 235
    const/4 v12, 0x0

    .line 236
    invoke-direct {v9, v5, v12}, Lw0/M3;-><init>(Ljava/lang/Object;I)V

    .line 237
    .line 238
    .line 239
    new-instance v12, LH0/h;

    .line 240
    .line 241
    const v2, 0x142ea147

    .line 242
    .line 243
    .line 244
    invoke-direct {v12, v2, v9, v15}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    :cond_11
    check-cast v12, Loi/p;

    .line 251
    .line 252
    and-int/lit16 v2, v1, 0x380

    .line 253
    .line 254
    const/16 v9, 0x100

    .line 255
    .line 256
    if-ne v2, v9, :cond_12

    .line 257
    .line 258
    move v2, v15

    .line 259
    goto :goto_b

    .line 260
    :cond_12
    const/4 v2, 0x0

    .line 261
    :goto_b
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v9

    .line 265
    if-nez v2, :cond_14

    .line 266
    .line 267
    if-ne v9, v14, :cond_13

    .line 268
    .line 269
    goto :goto_c

    .line 270
    :cond_13
    move/from16 v17, v1

    .line 271
    .line 272
    goto :goto_d

    .line 273
    :cond_14
    :goto_c
    new-instance v2, Lw0/J3;

    .line 274
    .line 275
    invoke-direct {v2, v3, v6}, Lw0/J3;-><init>(LH0/h;Lw0/L3;)V

    .line 276
    .line 277
    .line 278
    new-instance v9, LH0/h;

    .line 279
    .line 280
    move/from16 v17, v1

    .line 281
    .line 282
    const v1, -0x69e1890d

    .line 283
    .line 284
    .line 285
    invoke-direct {v9, v1, v2, v15}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v0, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    :goto_d
    check-cast v9, Loi/p;

    .line 292
    .line 293
    const/high16 v1, 0x380000

    .line 294
    .line 295
    and-int v1, v17, v1

    .line 296
    .line 297
    const/high16 v2, 0x100000

    .line 298
    .line 299
    if-ne v1, v2, :cond_15

    .line 300
    .line 301
    move v1, v15

    .line 302
    goto :goto_e

    .line 303
    :cond_15
    const/4 v1, 0x0

    .line 304
    :goto_e
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    if-nez v1, :cond_16

    .line 309
    .line 310
    if-ne v2, v14, :cond_17

    .line 311
    .line 312
    :cond_16
    new-instance v1, Lw0/K3;

    .line 313
    .line 314
    invoke-direct {v1, v7}, Lw0/K3;-><init>(LH0/h;)V

    .line 315
    .line 316
    .line 317
    new-instance v2, LH0/h;

    .line 318
    .line 319
    const v3, -0x67371298

    .line 320
    .line 321
    .line 322
    invoke-direct {v2, v3, v1, v15}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    :cond_17
    check-cast v2, Loi/p;

    .line 329
    .line 330
    const/high16 v1, 0x70000

    .line 331
    .line 332
    and-int v1, v17, v1

    .line 333
    .line 334
    const/high16 v3, 0x20000

    .line 335
    .line 336
    if-ne v1, v3, :cond_18

    .line 337
    .line 338
    move v1, v15

    .line 339
    goto :goto_f

    .line 340
    :cond_18
    const/4 v1, 0x0

    .line 341
    :goto_f
    invoke-virtual {v0, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v3

    .line 345
    or-int/2addr v1, v3

    .line 346
    invoke-virtual {v0, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v3

    .line 350
    or-int/2addr v1, v3

    .line 351
    invoke-virtual {v0, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result v3

    .line 355
    or-int/2addr v1, v3

    .line 356
    and-int/lit8 v3, v17, 0xe

    .line 357
    .line 358
    const/4 v15, 0x4

    .line 359
    if-ne v3, v15, :cond_19

    .line 360
    .line 361
    const/4 v3, 0x1

    .line 362
    goto :goto_10

    .line 363
    :cond_19
    const/4 v3, 0x0

    .line 364
    :goto_10
    or-int/2addr v1, v3

    .line 365
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v3

    .line 369
    or-int/2addr v1, v3

    .line 370
    invoke-virtual {v0, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v3

    .line 374
    or-int/2addr v1, v3

    .line 375
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    if-nez v1, :cond_1b

    .line 380
    .line 381
    if-ne v3, v14, :cond_1a

    .line 382
    .line 383
    goto :goto_11

    .line 384
    :cond_1a
    const/4 v1, 0x1

    .line 385
    const/4 v2, 0x0

    .line 386
    goto :goto_12

    .line 387
    :cond_1b
    :goto_11
    new-instance v8, Lw0/F3;

    .line 388
    .line 389
    move-object v14, v2

    .line 390
    move-object v15, v6

    .line 391
    move-object/from16 v16, v9

    .line 392
    .line 393
    const/4 v1, 0x1

    .line 394
    const/4 v2, 0x0

    .line 395
    move-object/from16 v9, p5

    .line 396
    .line 397
    invoke-direct/range {v8 .. v16}, Lw0/F3;-><init>(LS/t1;Loi/p;Loi/p;Loi/p;ILoi/p;Lw0/L3;Loi/p;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v0, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 401
    .line 402
    .line 403
    move-object v3, v8

    .line 404
    :goto_12
    check-cast v3, Loi/p;

    .line 405
    .line 406
    const/4 v6, 0x0

    .line 407
    invoke-static {v6, v3, v0, v2, v1}, Lm1/K0;->a(LO0/i;Loi/p;Lz0/n;II)V

    .line 408
    .line 409
    .line 410
    goto :goto_13

    .line 411
    :cond_1c
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 412
    .line 413
    .line 414
    :goto_13
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 415
    .line 416
    .line 417
    move-result-object v9

    .line 418
    if-eqz v9, :cond_1d

    .line 419
    .line 420
    new-instance v0, Lw0/G3;

    .line 421
    .line 422
    move/from16 v1, p0

    .line 423
    .line 424
    move-object/from16 v2, p1

    .line 425
    .line 426
    move-object/from16 v3, p2

    .line 427
    .line 428
    move-object/from16 v6, p5

    .line 429
    .line 430
    move/from16 v8, p8

    .line 431
    .line 432
    invoke-direct/range {v0 .. v8}, Lw0/G3;-><init>(ILH0/h;LH0/h;LH0/h;LH0/h;LS/t1;LH0/h;I)V

    .line 433
    .line 434
    .line 435
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 436
    .line 437
    :cond_1d
    return-void
.end method
