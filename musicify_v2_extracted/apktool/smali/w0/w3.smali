.class public final Lw0/w3;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:LI/w;

.field public static final e:LI/w;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0xf0

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lw0/w3;->a:F

    .line 5
    .line 6
    sget v0, Ly0/x;->a:F

    .line 7
    .line 8
    sget v0, Ly0/x;->a:F

    .line 9
    .line 10
    sput v0, Lw0/w3;->b:F

    .line 11
    .line 12
    sget v0, Ly0/j;->a:F

    .line 13
    .line 14
    sget v0, Ly0/j;->a:F

    .line 15
    .line 16
    sput v0, Lw0/w3;->c:F

    .line 17
    .line 18
    sget-object v0, Ly0/B;->a:LI/w;

    .line 19
    .line 20
    sget-object v0, Ly0/B;->a:LI/w;

    .line 21
    .line 22
    sput-object v0, Lw0/w3;->d:LI/w;

    .line 23
    .line 24
    sget-object v0, Ly0/B;->c:LI/w;

    .line 25
    .line 26
    sput-object v0, Lw0/w3;->e:LI/w;

    .line 27
    .line 28
    return-void
.end method

.method public static final a(LO0/i;JFJIFLz0/n;II)V
    .locals 35

    .line 1
    move/from16 v9, p9

    .line 2
    .line 3
    const/4 v3, 0x4

    .line 4
    const/4 v4, 0x6

    .line 5
    const/16 v5, 0x8

    .line 6
    .line 7
    const v6, 0x13db87c1

    .line 8
    .line 9
    .line 10
    move-object/from16 v7, p8

    .line 11
    .line 12
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    const/4 v7, 0x1

    .line 17
    and-int/lit8 v8, p10, 0x1

    .line 18
    .line 19
    const/4 v10, 0x2

    .line 20
    if-eqz v8, :cond_0

    .line 21
    .line 22
    or-int/lit8 v11, v9, 0x6

    .line 23
    .line 24
    move v12, v11

    .line 25
    move-object/from16 v11, p0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    and-int/lit8 v11, v9, 0x6

    .line 29
    .line 30
    if-nez v11, :cond_2

    .line 31
    .line 32
    move-object/from16 v11, p0

    .line 33
    .line 34
    invoke-virtual {v6, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v12

    .line 38
    if-eqz v12, :cond_1

    .line 39
    .line 40
    move v12, v3

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move v12, v10

    .line 43
    :goto_0
    or-int/2addr v12, v9

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    move-object/from16 v11, p0

    .line 46
    .line 47
    move v12, v9

    .line 48
    :goto_1
    and-int/lit8 v13, v9, 0x30

    .line 49
    .line 50
    if-nez v13, :cond_5

    .line 51
    .line 52
    and-int/lit8 v13, p10, 0x2

    .line 53
    .line 54
    if-nez v13, :cond_3

    .line 55
    .line 56
    move-wide/from16 v13, p1

    .line 57
    .line 58
    invoke-virtual {v6, v13, v14}, Lz0/q;->f(J)Z

    .line 59
    .line 60
    .line 61
    move-result v15

    .line 62
    if-eqz v15, :cond_4

    .line 63
    .line 64
    const/16 v15, 0x20

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    move-wide/from16 v13, p1

    .line 68
    .line 69
    :cond_4
    const/16 v15, 0x10

    .line 70
    .line 71
    :goto_2
    or-int/2addr v12, v15

    .line 72
    goto :goto_3

    .line 73
    :cond_5
    move-wide/from16 v13, p1

    .line 74
    .line 75
    :goto_3
    and-int/lit8 v3, p10, 0x4

    .line 76
    .line 77
    if-eqz v3, :cond_6

    .line 78
    .line 79
    or-int/lit16 v12, v12, 0x180

    .line 80
    .line 81
    move/from16 v1, p3

    .line 82
    .line 83
    const/16 v16, 0x10

    .line 84
    .line 85
    :goto_4
    const/16 v17, 0x20

    .line 86
    .line 87
    goto :goto_6

    .line 88
    :cond_6
    const/16 v16, 0x10

    .line 89
    .line 90
    and-int/lit16 v1, v9, 0x180

    .line 91
    .line 92
    if-nez v1, :cond_8

    .line 93
    .line 94
    move/from16 v1, p3

    .line 95
    .line 96
    invoke-virtual {v6, v1}, Lz0/q;->d(F)Z

    .line 97
    .line 98
    .line 99
    move-result v17

    .line 100
    if-eqz v17, :cond_7

    .line 101
    .line 102
    const/16 v17, 0x100

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_7
    const/16 v17, 0x80

    .line 106
    .line 107
    :goto_5
    or-int v12, v12, v17

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_8
    move/from16 v1, p3

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :goto_6
    and-int/lit16 v2, v9, 0xc00

    .line 114
    .line 115
    if-nez v2, :cond_a

    .line 116
    .line 117
    and-int/lit8 v2, p10, 0x8

    .line 118
    .line 119
    move/from16 v18, v5

    .line 120
    .line 121
    move-wide/from16 v4, p4

    .line 122
    .line 123
    if-nez v2, :cond_9

    .line 124
    .line 125
    invoke-virtual {v6, v4, v5}, Lz0/q;->f(J)Z

    .line 126
    .line 127
    .line 128
    move-result v19

    .line 129
    if-eqz v19, :cond_9

    .line 130
    .line 131
    const/16 v19, 0x800

    .line 132
    .line 133
    goto :goto_7

    .line 134
    :cond_9
    const/16 v19, 0x400

    .line 135
    .line 136
    :goto_7
    or-int v12, v12, v19

    .line 137
    .line 138
    goto :goto_8

    .line 139
    :cond_a
    move/from16 v18, v5

    .line 140
    .line 141
    move-wide/from16 v4, p4

    .line 142
    .line 143
    :goto_8
    and-int/lit8 v16, p10, 0x10

    .line 144
    .line 145
    if-eqz v16, :cond_c

    .line 146
    .line 147
    or-int/lit16 v12, v12, 0x6000

    .line 148
    .line 149
    :cond_b
    move/from16 v15, p6

    .line 150
    .line 151
    goto :goto_a

    .line 152
    :cond_c
    and-int/lit16 v15, v9, 0x6000

    .line 153
    .line 154
    if-nez v15, :cond_b

    .line 155
    .line 156
    move/from16 v15, p6

    .line 157
    .line 158
    invoke-virtual {v6, v15}, Lz0/q;->e(I)Z

    .line 159
    .line 160
    .line 161
    move-result v20

    .line 162
    if-eqz v20, :cond_d

    .line 163
    .line 164
    const/16 v20, 0x4000

    .line 165
    .line 166
    goto :goto_9

    .line 167
    :cond_d
    const/16 v20, 0x2000

    .line 168
    .line 169
    :goto_9
    or-int v12, v12, v20

    .line 170
    .line 171
    :goto_a
    and-int/lit8 v20, p10, 0x20

    .line 172
    .line 173
    const/high16 v21, 0x30000

    .line 174
    .line 175
    if-eqz v20, :cond_e

    .line 176
    .line 177
    or-int v12, v12, v21

    .line 178
    .line 179
    move/from16 v2, p7

    .line 180
    .line 181
    goto :goto_c

    .line 182
    :cond_e
    and-int v21, v9, v21

    .line 183
    .line 184
    move/from16 v2, p7

    .line 185
    .line 186
    if-nez v21, :cond_10

    .line 187
    .line 188
    invoke-virtual {v6, v2}, Lz0/q;->d(F)Z

    .line 189
    .line 190
    .line 191
    move-result v22

    .line 192
    if-eqz v22, :cond_f

    .line 193
    .line 194
    const/high16 v22, 0x20000

    .line 195
    .line 196
    goto :goto_b

    .line 197
    :cond_f
    const/high16 v22, 0x10000

    .line 198
    .line 199
    :goto_b
    or-int v12, v12, v22

    .line 200
    .line 201
    :cond_10
    :goto_c
    const v22, 0x12493

    .line 202
    .line 203
    .line 204
    and-int v0, v12, v22

    .line 205
    .line 206
    move/from16 v22, v10

    .line 207
    .line 208
    const v10, 0x12492

    .line 209
    .line 210
    .line 211
    if-eq v0, v10, :cond_11

    .line 212
    .line 213
    move v0, v7

    .line 214
    goto :goto_d

    .line 215
    :cond_11
    const/4 v0, 0x0

    .line 216
    :goto_d
    and-int/lit8 v10, v12, 0x1

    .line 217
    .line 218
    invoke-virtual {v6, v10, v0}, Lz0/q;->s(IZ)Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-eqz v0, :cond_27

    .line 223
    .line 224
    invoke-virtual {v6}, Lz0/q;->z0()V

    .line 225
    .line 226
    .line 227
    and-int/lit8 v0, v9, 0x1

    .line 228
    .line 229
    if-eqz v0, :cond_15

    .line 230
    .line 231
    invoke-virtual {v6}, Lz0/q;->g0()Z

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    if-eqz v0, :cond_12

    .line 236
    .line 237
    goto :goto_f

    .line 238
    :cond_12
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 239
    .line 240
    .line 241
    and-int/lit8 v0, p10, 0x2

    .line 242
    .line 243
    if-eqz v0, :cond_13

    .line 244
    .line 245
    and-int/lit8 v12, v12, -0x71

    .line 246
    .line 247
    :cond_13
    and-int/lit8 v0, p10, 0x8

    .line 248
    .line 249
    if-eqz v0, :cond_14

    .line 250
    .line 251
    and-int/lit16 v12, v12, -0x1c01

    .line 252
    .line 253
    :cond_14
    move v0, v1

    .line 254
    move/from16 v26, v2

    .line 255
    .line 256
    move-wide v3, v4

    .line 257
    :goto_e
    move/from16 v25, v15

    .line 258
    .line 259
    goto :goto_12

    .line 260
    :cond_15
    :goto_f
    if-eqz v8, :cond_16

    .line 261
    .line 262
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 263
    .line 264
    move-object v11, v0

    .line 265
    :cond_16
    and-int/lit8 v0, p10, 0x2

    .line 266
    .line 267
    if-eqz v0, :cond_17

    .line 268
    .line 269
    sget v0, Lw0/n3;->a:F

    .line 270
    .line 271
    sget-object v0, Ly0/G;->a:Ly0/m;

    .line 272
    .line 273
    invoke-static {v0, v6}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 274
    .line 275
    .line 276
    move-result-wide v13

    .line 277
    and-int/lit8 v12, v12, -0x71

    .line 278
    .line 279
    :cond_17
    if-eqz v3, :cond_18

    .line 280
    .line 281
    sget v0, Lw0/n3;->a:F

    .line 282
    .line 283
    goto :goto_10

    .line 284
    :cond_18
    move v0, v1

    .line 285
    :goto_10
    and-int/lit8 v1, p10, 0x8

    .line 286
    .line 287
    if-eqz v1, :cond_19

    .line 288
    .line 289
    sget v1, Lw0/n3;->a:F

    .line 290
    .line 291
    sget-wide v3, LV0/y;->h:J

    .line 292
    .line 293
    and-int/lit16 v1, v12, -0x1c01

    .line 294
    .line 295
    move v12, v1

    .line 296
    goto :goto_11

    .line 297
    :cond_19
    move-wide v3, v4

    .line 298
    :goto_11
    if-eqz v16, :cond_1a

    .line 299
    .line 300
    sget v1, Lw0/n3;->d:I

    .line 301
    .line 302
    move v15, v1

    .line 303
    :cond_1a
    if-eqz v20, :cond_1b

    .line 304
    .line 305
    sget v1, Lw0/n3;->e:F

    .line 306
    .line 307
    move/from16 v26, v1

    .line 308
    .line 309
    goto :goto_e

    .line 310
    :cond_1b
    move/from16 v26, v2

    .line 311
    .line 312
    goto :goto_e

    .line 313
    :goto_12
    invoke-virtual {v6}, Lz0/q;->Z()V

    .line 314
    .line 315
    .line 316
    sget-object v1, Lp1/o0;->h:Lz0/E1;

    .line 317
    .line 318
    invoke-virtual {v6, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    check-cast v1, LO1/c;

    .line 323
    .line 324
    new-instance v32, LX0/j;

    .line 325
    .line 326
    invoke-interface {v1, v0}, LO1/c;->A1(F)F

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    const/4 v2, 0x0

    .line 331
    const/4 v5, 0x0

    .line 332
    const/16 v8, 0x1a

    .line 333
    .line 334
    move/from16 p3, v1

    .line 335
    .line 336
    move/from16 p4, v2

    .line 337
    .line 338
    move/from16 p2, v5

    .line 339
    .line 340
    move/from16 p5, v8

    .line 341
    .line 342
    move/from16 p1, v25

    .line 343
    .line 344
    move-object/from16 p0, v32

    .line 345
    .line 346
    invoke-direct/range {p0 .. p5}, LX0/j;-><init>(IIFFI)V

    .line 347
    .line 348
    .line 349
    move-object/from16 v1, p0

    .line 350
    .line 351
    const/4 v2, 0x0

    .line 352
    invoke-static {v2, v6, v7}, LI/V;->c(Ljava/lang/String;Lz0/n;I)LI/O;

    .line 353
    .line 354
    .line 355
    move-result-object v5

    .line 356
    sget-object v8, LI/D;->d:LI/C;

    .line 357
    .line 358
    const/16 v10, 0x1770

    .line 359
    .line 360
    move/from16 v15, v22

    .line 361
    .line 362
    const/4 v7, 0x0

    .line 363
    invoke-static {v10, v7, v8, v15}, LI/m;->f(IILI/B;I)LI/R0;

    .line 364
    .line 365
    .line 366
    move-result-object v8

    .line 367
    const/4 v7, 0x6

    .line 368
    invoke-static {v8, v2, v7}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 369
    .line 370
    .line 371
    move-result-object v8

    .line 372
    const/4 v15, 0x0

    .line 373
    const/high16 v19, 0x44870000    # 1080.0f

    .line 374
    .line 375
    const/16 v20, 0x0

    .line 376
    .line 377
    const/16 v22, 0x11b8

    .line 378
    .line 379
    const/16 v23, 0x8

    .line 380
    .line 381
    move-object/from16 p0, v5

    .line 382
    .line 383
    move-object/from16 p5, v6

    .line 384
    .line 385
    move-object/from16 p3, v8

    .line 386
    .line 387
    move/from16 p1, v15

    .line 388
    .line 389
    move/from16 p2, v19

    .line 390
    .line 391
    move-object/from16 p4, v20

    .line 392
    .line 393
    move/from16 p6, v22

    .line 394
    .line 395
    move/from16 p7, v23

    .line 396
    .line 397
    invoke-static/range {p0 .. p7}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 398
    .line 399
    .line 400
    move-result-object v5

    .line 401
    move-object/from16 v8, p0

    .line 402
    .line 403
    move/from16 v15, p6

    .line 404
    .line 405
    new-instance v7, LCk/J;

    .line 406
    .line 407
    move/from16 v15, v18

    .line 408
    .line 409
    invoke-direct {v7, v15}, LCk/J;-><init>(I)V

    .line 410
    .line 411
    .line 412
    invoke-static {v7}, LI/m;->b(Loi/l;)LI/X;

    .line 413
    .line 414
    .line 415
    move-result-object v7

    .line 416
    const/4 v15, 0x6

    .line 417
    invoke-static {v7, v2, v15}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 418
    .line 419
    .line 420
    move-result-object v7

    .line 421
    const/4 v15, 0x0

    .line 422
    const/high16 v18, 0x43b40000    # 360.0f

    .line 423
    .line 424
    const/16 v20, 0x0

    .line 425
    .line 426
    const/16 v22, 0x8

    .line 427
    .line 428
    move-object/from16 p5, v6

    .line 429
    .line 430
    move-object/from16 p3, v7

    .line 431
    .line 432
    move-object/from16 p0, v8

    .line 433
    .line 434
    move/from16 p1, v15

    .line 435
    .line 436
    move/from16 p2, v18

    .line 437
    .line 438
    move-object/from16 p4, v20

    .line 439
    .line 440
    move/from16 p7, v22

    .line 441
    .line 442
    const/16 p6, 0x11b8

    .line 443
    .line 444
    invoke-static/range {p0 .. p7}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 445
    .line 446
    .line 447
    move-result-object v6

    .line 448
    move-object/from16 v7, p5

    .line 449
    .line 450
    new-instance v15, LI/X;

    .line 451
    .line 452
    new-instance v2, LI/X$b;

    .line 453
    .line 454
    invoke-direct {v2}, LI/X$b;-><init>()V

    .line 455
    .line 456
    .line 457
    iput v10, v2, LI/Y;->a:I

    .line 458
    .line 459
    const v18, 0x3f5eb852    # 0.87f

    .line 460
    .line 461
    .line 462
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 463
    .line 464
    .line 465
    move-result-object v10

    .line 466
    move/from16 v27, v0

    .line 467
    .line 468
    const/16 v0, 0xbb8

    .line 469
    .line 470
    invoke-virtual {v2, v0, v10}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    sget-object v10, Lw0/w3;->e:LI/w;

    .line 475
    .line 476
    iput-object v10, v0, LAj/C;->b:Ljava/lang/Object;

    .line 477
    .line 478
    const v0, 0x3dcccccd    # 0.1f

    .line 479
    .line 480
    .line 481
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    const/16 v10, 0x1770

    .line 486
    .line 487
    invoke-virtual {v2, v10, v0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 488
    .line 489
    .line 490
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 491
    .line 492
    invoke-direct {v15, v2}, LI/X;-><init>(LI/X$b;)V

    .line 493
    .line 494
    .line 495
    const/4 v0, 0x0

    .line 496
    const/4 v2, 0x6

    .line 497
    invoke-static {v15, v0, v2}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    const v2, 0x3dcccccd    # 0.1f

    .line 502
    .line 503
    .line 504
    const v10, 0x3f5eb852    # 0.87f

    .line 505
    .line 506
    .line 507
    const/4 v15, 0x0

    .line 508
    const/16 v18, 0x8

    .line 509
    .line 510
    move-object/from16 p3, v0

    .line 511
    .line 512
    move/from16 p1, v2

    .line 513
    .line 514
    move-object/from16 p5, v7

    .line 515
    .line 516
    move-object/from16 p0, v8

    .line 517
    .line 518
    move/from16 p2, v10

    .line 519
    .line 520
    move-object/from16 p4, v15

    .line 521
    .line 522
    move/from16 p7, v18

    .line 523
    .line 524
    const/16 p6, 0x11b8

    .line 525
    .line 526
    invoke-static/range {p0 .. p7}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    new-instance v2, LK/f1;

    .line 531
    .line 532
    const/4 v8, 0x0

    .line 533
    invoke-direct {v2, v8}, LK/f1;-><init>(I)V

    .line 534
    .line 535
    .line 536
    const/4 v8, 0x1

    .line 537
    invoke-static {v11, v8, v2}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 538
    .line 539
    .line 540
    move-result-object v2

    .line 541
    sget v10, Lw0/w3;->c:F

    .line 542
    .line 543
    invoke-static {v2, v10}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 544
    .line 545
    .line 546
    move-result-object v2

    .line 547
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v10

    .line 551
    const v15, 0xe000

    .line 552
    .line 553
    .line 554
    and-int/2addr v15, v12

    .line 555
    const/16 v8, 0x4000

    .line 556
    .line 557
    if-ne v15, v8, :cond_1c

    .line 558
    .line 559
    const/4 v8, 0x1

    .line 560
    goto :goto_13

    .line 561
    :cond_1c
    const/4 v8, 0x0

    .line 562
    :goto_13
    or-int/2addr v8, v10

    .line 563
    const/high16 v10, 0x70000

    .line 564
    .line 565
    and-int/2addr v10, v12

    .line 566
    const/high16 v15, 0x20000

    .line 567
    .line 568
    if-ne v10, v15, :cond_1d

    .line 569
    .line 570
    const/4 v10, 0x1

    .line 571
    goto :goto_14

    .line 572
    :cond_1d
    const/4 v10, 0x0

    .line 573
    :goto_14
    or-int/2addr v8, v10

    .line 574
    and-int/lit16 v10, v12, 0x380

    .line 575
    .line 576
    const/16 v15, 0x100

    .line 577
    .line 578
    if-ne v10, v15, :cond_1e

    .line 579
    .line 580
    const/4 v10, 0x1

    .line 581
    goto :goto_15

    .line 582
    :cond_1e
    const/4 v10, 0x0

    .line 583
    :goto_15
    or-int/2addr v8, v10

    .line 584
    invoke-virtual {v7, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 585
    .line 586
    .line 587
    move-result v10

    .line 588
    or-int/2addr v8, v10

    .line 589
    invoke-virtual {v7, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 590
    .line 591
    .line 592
    move-result v10

    .line 593
    or-int/2addr v8, v10

    .line 594
    and-int/lit16 v10, v12, 0x1c00

    .line 595
    .line 596
    xor-int/lit16 v10, v10, 0xc00

    .line 597
    .line 598
    const/16 v15, 0x800

    .line 599
    .line 600
    if-le v10, v15, :cond_1f

    .line 601
    .line 602
    invoke-virtual {v7, v3, v4}, Lz0/q;->f(J)Z

    .line 603
    .line 604
    .line 605
    move-result v10

    .line 606
    if-nez v10, :cond_20

    .line 607
    .line 608
    :cond_1f
    and-int/lit16 v10, v12, 0xc00

    .line 609
    .line 610
    if-ne v10, v15, :cond_21

    .line 611
    .line 612
    :cond_20
    const/4 v10, 0x1

    .line 613
    goto :goto_16

    .line 614
    :cond_21
    const/4 v10, 0x0

    .line 615
    :goto_16
    or-int/2addr v8, v10

    .line 616
    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 617
    .line 618
    .line 619
    move-result v10

    .line 620
    or-int/2addr v8, v10

    .line 621
    and-int/lit8 v10, v12, 0x70

    .line 622
    .line 623
    xor-int/lit8 v10, v10, 0x30

    .line 624
    .line 625
    move/from16 v15, v17

    .line 626
    .line 627
    if-le v10, v15, :cond_22

    .line 628
    .line 629
    invoke-virtual {v7, v13, v14}, Lz0/q;->f(J)Z

    .line 630
    .line 631
    .line 632
    move-result v10

    .line 633
    if-nez v10, :cond_23

    .line 634
    .line 635
    :cond_22
    and-int/lit8 v10, v12, 0x30

    .line 636
    .line 637
    if-ne v10, v15, :cond_24

    .line 638
    .line 639
    :cond_23
    const/16 v16, 0x1

    .line 640
    .line 641
    goto :goto_17

    .line 642
    :cond_24
    const/16 v16, 0x0

    .line 643
    .line 644
    :goto_17
    or-int v8, v8, v16

    .line 645
    .line 646
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v10

    .line 650
    if-nez v8, :cond_26

    .line 651
    .line 652
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 653
    .line 654
    if-ne v10, v8, :cond_25

    .line 655
    .line 656
    goto :goto_18

    .line 657
    :cond_25
    move-wide/from16 v30, v3

    .line 658
    .line 659
    move-wide/from16 v33, v13

    .line 660
    .line 661
    goto :goto_19

    .line 662
    :cond_26
    :goto_18
    new-instance v23, Lw0/o3;

    .line 663
    .line 664
    move-object/from16 v24, v0

    .line 665
    .line 666
    move-object/from16 v32, v1

    .line 667
    .line 668
    move-wide/from16 v30, v3

    .line 669
    .line 670
    move-object/from16 v28, v5

    .line 671
    .line 672
    move-object/from16 v29, v6

    .line 673
    .line 674
    move-wide/from16 v33, v13

    .line 675
    .line 676
    invoke-direct/range {v23 .. v34}, Lw0/o3;-><init>(LI/O$a;IFFLI/O$a;LI/O$a;JLX0/j;J)V

    .line 677
    .line 678
    .line 679
    move-object/from16 v10, v23

    .line 680
    .line 681
    invoke-virtual {v7, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 682
    .line 683
    .line 684
    :goto_19
    check-cast v10, Loi/l;

    .line 685
    .line 686
    const/4 v8, 0x0

    .line 687
    invoke-static {v2, v10, v7, v8}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 688
    .line 689
    .line 690
    move-object v0, v7

    .line 691
    move/from16 v7, v25

    .line 692
    .line 693
    move/from16 v8, v26

    .line 694
    .line 695
    move/from16 v4, v27

    .line 696
    .line 697
    move-wide/from16 v5, v30

    .line 698
    .line 699
    move-wide/from16 v2, v33

    .line 700
    .line 701
    :goto_1a
    move-object v1, v11

    .line 702
    goto :goto_1b

    .line 703
    :cond_27
    move-object v7, v6

    .line 704
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 705
    .line 706
    .line 707
    move v8, v2

    .line 708
    move-wide v5, v4

    .line 709
    move-object v0, v7

    .line 710
    move-wide v2, v13

    .line 711
    move v7, v15

    .line 712
    move v4, v1

    .line 713
    goto :goto_1a

    .line 714
    :goto_1b
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 715
    .line 716
    .line 717
    move-result-object v11

    .line 718
    if-eqz v11, :cond_28

    .line 719
    .line 720
    new-instance v0, Lw0/r3;

    .line 721
    .line 722
    move/from16 v10, p10

    .line 723
    .line 724
    invoke-direct/range {v0 .. v10}, Lw0/r3;-><init>(LO0/i;JFJIFII)V

    .line 725
    .line 726
    .line 727
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 728
    .line 729
    :cond_28
    return-void
.end method

.method public static final b(Loi/a;LO0/i;JFJIFLz0/n;II)V
    .locals 29
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "LO0/i;",
            "JFJIF",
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
    move-wide/from16 v11, p2

    .line 6
    .line 7
    move-wide/from16 v6, p5

    .line 8
    .line 9
    move/from16 v0, p10

    .line 10
    .line 11
    const v3, -0x6b38c90b

    .line 12
    .line 13
    .line 14
    move-object/from16 v4, p9

    .line 15
    .line 16
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v13

    .line 20
    and-int/lit8 v3, v0, 0x6

    .line 21
    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    const/4 v3, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v3, 0x2

    .line 33
    :goto_0
    or-int/2addr v3, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v3, v0

    .line 36
    :goto_1
    and-int/lit8 v5, v0, 0x30

    .line 37
    .line 38
    if-nez v5, :cond_3

    .line 39
    .line 40
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    const/16 v5, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v5, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v3, v5

    .line 52
    :cond_3
    and-int/lit16 v5, v0, 0x180

    .line 53
    .line 54
    if-nez v5, :cond_5

    .line 55
    .line 56
    invoke-virtual {v13, v11, v12}, Lz0/q;->f(J)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_4

    .line 61
    .line 62
    const/16 v5, 0x100

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v5, 0x80

    .line 66
    .line 67
    :goto_3
    or-int/2addr v3, v5

    .line 68
    :cond_5
    and-int/lit8 v5, p11, 0x8

    .line 69
    .line 70
    if-eqz v5, :cond_7

    .line 71
    .line 72
    or-int/lit16 v3, v3, 0xc00

    .line 73
    .line 74
    :cond_6
    move/from16 v10, p4

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v10, v0, 0xc00

    .line 78
    .line 79
    if-nez v10, :cond_6

    .line 80
    .line 81
    move/from16 v10, p4

    .line 82
    .line 83
    invoke-virtual {v13, v10}, Lz0/q;->d(F)Z

    .line 84
    .line 85
    .line 86
    move-result v14

    .line 87
    if-eqz v14, :cond_8

    .line 88
    .line 89
    const/16 v14, 0x800

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v14, 0x400

    .line 93
    .line 94
    :goto_4
    or-int/2addr v3, v14

    .line 95
    :goto_5
    and-int/lit16 v14, v0, 0x6000

    .line 96
    .line 97
    if-nez v14, :cond_a

    .line 98
    .line 99
    invoke-virtual {v13, v6, v7}, Lz0/q;->f(J)Z

    .line 100
    .line 101
    .line 102
    move-result v14

    .line 103
    if-eqz v14, :cond_9

    .line 104
    .line 105
    const/16 v14, 0x4000

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_9
    const/16 v14, 0x2000

    .line 109
    .line 110
    :goto_6
    or-int/2addr v3, v14

    .line 111
    :cond_a
    and-int/lit8 v14, p11, 0x20

    .line 112
    .line 113
    const/high16 v16, 0x30000

    .line 114
    .line 115
    if-eqz v14, :cond_b

    .line 116
    .line 117
    or-int v3, v3, v16

    .line 118
    .line 119
    move/from16 v15, p7

    .line 120
    .line 121
    goto :goto_8

    .line 122
    :cond_b
    and-int v16, v0, v16

    .line 123
    .line 124
    move/from16 v15, p7

    .line 125
    .line 126
    if-nez v16, :cond_d

    .line 127
    .line 128
    invoke-virtual {v13, v15}, Lz0/q;->e(I)Z

    .line 129
    .line 130
    .line 131
    move-result v17

    .line 132
    if-eqz v17, :cond_c

    .line 133
    .line 134
    const/high16 v17, 0x20000

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_c
    const/high16 v17, 0x10000

    .line 138
    .line 139
    :goto_7
    or-int v3, v3, v17

    .line 140
    .line 141
    :cond_d
    :goto_8
    and-int/lit8 v17, p11, 0x40

    .line 142
    .line 143
    const/high16 v18, 0x180000

    .line 144
    .line 145
    if-eqz v17, :cond_e

    .line 146
    .line 147
    or-int v3, v3, v18

    .line 148
    .line 149
    move/from16 v9, p8

    .line 150
    .line 151
    goto :goto_a

    .line 152
    :cond_e
    and-int v18, v0, v18

    .line 153
    .line 154
    move/from16 v9, p8

    .line 155
    .line 156
    if-nez v18, :cond_10

    .line 157
    .line 158
    invoke-virtual {v13, v9}, Lz0/q;->d(F)Z

    .line 159
    .line 160
    .line 161
    move-result v19

    .line 162
    if-eqz v19, :cond_f

    .line 163
    .line 164
    const/high16 v19, 0x100000

    .line 165
    .line 166
    goto :goto_9

    .line 167
    :cond_f
    const/high16 v19, 0x80000

    .line 168
    .line 169
    :goto_9
    or-int v3, v3, v19

    .line 170
    .line 171
    :cond_10
    :goto_a
    const v19, 0x92493

    .line 172
    .line 173
    .line 174
    and-int v8, v3, v19

    .line 175
    .line 176
    const v4, 0x92492

    .line 177
    .line 178
    .line 179
    if-eq v8, v4, :cond_11

    .line 180
    .line 181
    const/4 v4, 0x1

    .line 182
    goto :goto_b

    .line 183
    :cond_11
    const/4 v4, 0x0

    .line 184
    :goto_b
    and-int/lit8 v8, v3, 0x1

    .line 185
    .line 186
    invoke-virtual {v13, v8, v4}, Lz0/q;->s(IZ)Z

    .line 187
    .line 188
    .line 189
    move-result v4

    .line 190
    if-eqz v4, :cond_27

    .line 191
    .line 192
    invoke-virtual {v13}, Lz0/q;->z0()V

    .line 193
    .line 194
    .line 195
    and-int/lit8 v4, p10, 0x1

    .line 196
    .line 197
    if-eqz v4, :cond_13

    .line 198
    .line 199
    invoke-virtual {v13}, Lz0/q;->g0()Z

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    if-eqz v4, :cond_12

    .line 204
    .line 205
    goto :goto_c

    .line 206
    :cond_12
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 207
    .line 208
    .line 209
    move v4, v10

    .line 210
    move v5, v15

    .line 211
    goto :goto_f

    .line 212
    :cond_13
    :goto_c
    if-eqz v5, :cond_14

    .line 213
    .line 214
    sget v4, Lw0/n3;->a:F

    .line 215
    .line 216
    goto :goto_d

    .line 217
    :cond_14
    move v4, v10

    .line 218
    :goto_d
    if-eqz v14, :cond_15

    .line 219
    .line 220
    sget v5, Lw0/n3;->c:I

    .line 221
    .line 222
    goto :goto_e

    .line 223
    :cond_15
    move v5, v15

    .line 224
    :goto_e
    if-eqz v17, :cond_16

    .line 225
    .line 226
    sget v8, Lw0/n3;->e:F

    .line 227
    .line 228
    move v9, v8

    .line 229
    :cond_16
    :goto_f
    invoke-virtual {v13}, Lz0/q;->Z()V

    .line 230
    .line 231
    .line 232
    and-int/lit8 v8, v3, 0xe

    .line 233
    .line 234
    const/4 v10, 0x4

    .line 235
    if-ne v8, v10, :cond_17

    .line 236
    .line 237
    const/4 v8, 0x1

    .line 238
    goto :goto_10

    .line 239
    :cond_17
    const/4 v8, 0x0

    .line 240
    :goto_10
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v10

    .line 244
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 245
    .line 246
    if-nez v8, :cond_18

    .line 247
    .line 248
    if-ne v10, v14, :cond_19

    .line 249
    .line 250
    :cond_18
    new-instance v10, Lcom/apple/android/music/ui/modal/r;

    .line 251
    .line 252
    const/4 v8, 0x1

    .line 253
    invoke-direct {v10, v8, v1}, Lcom/apple/android/music/ui/modal/r;-><init>(ILoi/a;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v13, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    :cond_19
    check-cast v10, Loi/a;

    .line 260
    .line 261
    sget-object v8, Lp1/o0;->h:Lz0/E1;

    .line 262
    .line 263
    invoke-virtual {v13, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v8

    .line 267
    check-cast v8, LO1/c;

    .line 268
    .line 269
    new-instance v21, LX0/j;

    .line 270
    .line 271
    invoke-interface {v8, v4}, LO1/c;->A1(F)F

    .line 272
    .line 273
    .line 274
    move-result v24

    .line 275
    const/16 v25, 0x0

    .line 276
    .line 277
    const/16 v23, 0x0

    .line 278
    .line 279
    const/16 v26, 0x1a

    .line 280
    .line 281
    move/from16 v22, v5

    .line 282
    .line 283
    invoke-direct/range {v21 .. v26}, LX0/j;-><init>(IIFFI)V

    .line 284
    .line 285
    .line 286
    move-object/from16 v8, v21

    .line 287
    .line 288
    invoke-virtual {v13, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result v15

    .line 292
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    if-nez v15, :cond_1a

    .line 297
    .line 298
    if-ne v0, v14, :cond_1b

    .line 299
    .line 300
    :cond_1a
    new-instance v0, LS/o1;

    .line 301
    .line 302
    const/16 v15, 0xa

    .line 303
    .line 304
    invoke-direct {v0, v10, v15}, LS/o1;-><init>(Ljava/lang/Object;I)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v13, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    :cond_1b
    check-cast v0, Loi/l;

    .line 311
    .line 312
    const/4 v15, 0x1

    .line 313
    invoke-static {v2, v15, v0}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    sget v15, Lw0/w3;->c:F

    .line 318
    .line 319
    invoke-static {v0, v15}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-virtual {v13, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v15

    .line 327
    const/high16 v19, 0x70000

    .line 328
    .line 329
    and-int v1, v3, v19

    .line 330
    .line 331
    const/high16 v2, 0x20000

    .line 332
    .line 333
    if-ne v1, v2, :cond_1c

    .line 334
    .line 335
    const/4 v1, 0x1

    .line 336
    goto :goto_11

    .line 337
    :cond_1c
    const/4 v1, 0x0

    .line 338
    :goto_11
    or-int/2addr v1, v15

    .line 339
    const/high16 v2, 0x380000

    .line 340
    .line 341
    and-int/2addr v2, v3

    .line 342
    const/high16 v15, 0x100000

    .line 343
    .line 344
    if-ne v2, v15, :cond_1d

    .line 345
    .line 346
    const/4 v2, 0x1

    .line 347
    goto :goto_12

    .line 348
    :cond_1d
    const/4 v2, 0x0

    .line 349
    :goto_12
    or-int/2addr v1, v2

    .line 350
    and-int/lit16 v2, v3, 0x1c00

    .line 351
    .line 352
    const/16 v15, 0x800

    .line 353
    .line 354
    if-ne v2, v15, :cond_1e

    .line 355
    .line 356
    const/4 v2, 0x1

    .line 357
    goto :goto_13

    .line 358
    :cond_1e
    const/4 v2, 0x0

    .line 359
    :goto_13
    or-int/2addr v1, v2

    .line 360
    const v2, 0xe000

    .line 361
    .line 362
    .line 363
    and-int/2addr v2, v3

    .line 364
    xor-int/lit16 v2, v2, 0x6000

    .line 365
    .line 366
    const/16 v15, 0x4000

    .line 367
    .line 368
    if-le v2, v15, :cond_1f

    .line 369
    .line 370
    invoke-virtual {v13, v6, v7}, Lz0/q;->f(J)Z

    .line 371
    .line 372
    .line 373
    move-result v2

    .line 374
    if-nez v2, :cond_20

    .line 375
    .line 376
    :cond_1f
    and-int/lit16 v2, v3, 0x6000

    .line 377
    .line 378
    if-ne v2, v15, :cond_21

    .line 379
    .line 380
    :cond_20
    const/4 v2, 0x1

    .line 381
    goto :goto_14

    .line 382
    :cond_21
    const/4 v2, 0x0

    .line 383
    :goto_14
    or-int/2addr v1, v2

    .line 384
    invoke-virtual {v13, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-result v2

    .line 388
    or-int/2addr v1, v2

    .line 389
    and-int/lit16 v2, v3, 0x380

    .line 390
    .line 391
    xor-int/lit16 v2, v2, 0x180

    .line 392
    .line 393
    const/16 v15, 0x100

    .line 394
    .line 395
    if-le v2, v15, :cond_22

    .line 396
    .line 397
    invoke-virtual {v13, v11, v12}, Lz0/q;->f(J)Z

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    if-nez v2, :cond_23

    .line 402
    .line 403
    :cond_22
    and-int/lit16 v2, v3, 0x180

    .line 404
    .line 405
    if-ne v2, v15, :cond_24

    .line 406
    .line 407
    :cond_23
    const/16 v20, 0x1

    .line 408
    .line 409
    goto :goto_15

    .line 410
    :cond_24
    const/16 v20, 0x0

    .line 411
    .line 412
    :goto_15
    or-int v1, v1, v20

    .line 413
    .line 414
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    if-nez v1, :cond_26

    .line 419
    .line 420
    if-ne v2, v14, :cond_25

    .line 421
    .line 422
    goto :goto_16

    .line 423
    :cond_25
    move v7, v4

    .line 424
    move v6, v9

    .line 425
    goto :goto_17

    .line 426
    :cond_26
    :goto_16
    new-instance v3, Lw0/p3;

    .line 427
    .line 428
    move-wide/from16 v27, v6

    .line 429
    .line 430
    move v7, v4

    .line 431
    move v6, v9

    .line 432
    move-object v4, v10

    .line 433
    move-object v10, v8

    .line 434
    move-wide/from16 v8, v27

    .line 435
    .line 436
    invoke-direct/range {v3 .. v12}, Lw0/p3;-><init>(Loi/a;IFFJLX0/j;J)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v13, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 440
    .line 441
    .line 442
    move-object v2, v3

    .line 443
    :goto_17
    check-cast v2, Loi/l;

    .line 444
    .line 445
    const/4 v1, 0x0

    .line 446
    invoke-static {v0, v2, v13, v1}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 447
    .line 448
    .line 449
    move v8, v5

    .line 450
    move v9, v6

    .line 451
    move v5, v7

    .line 452
    goto :goto_18

    .line 453
    :cond_27
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 454
    .line 455
    .line 456
    move v5, v10

    .line 457
    move v8, v15

    .line 458
    :goto_18
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 459
    .line 460
    .line 461
    move-result-object v12

    .line 462
    if-eqz v12, :cond_28

    .line 463
    .line 464
    new-instance v0, Lw0/q3;

    .line 465
    .line 466
    move-object/from16 v1, p0

    .line 467
    .line 468
    move-object/from16 v2, p1

    .line 469
    .line 470
    move-wide/from16 v3, p2

    .line 471
    .line 472
    move-wide/from16 v6, p5

    .line 473
    .line 474
    move/from16 v10, p10

    .line 475
    .line 476
    move/from16 v11, p11

    .line 477
    .line 478
    invoke-direct/range {v0 .. v11}, Lw0/q3;-><init>(Loi/a;LO0/i;JFJIFII)V

    .line 479
    .line 480
    .line 481
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 482
    .line 483
    :cond_28
    return-void
.end method

.method public static final c(Loi/a;LO0/i;JJIFLoi/l;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-wide/from16 v9, p2

    .line 6
    .line 7
    move-wide/from16 v5, p4

    .line 8
    .line 9
    const v0, -0x144387f6

    .line 10
    .line 11
    .line 12
    move-object/from16 v3, p9

    .line 13
    .line 14
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const/4 v4, 0x4

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    move v3, v4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v3, 0x2

    .line 28
    :goto_0
    or-int v3, p10, v3

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    if-eqz v7, :cond_1

    .line 35
    .line 36
    const/16 v7, 0x20

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v7, 0x10

    .line 40
    .line 41
    :goto_1
    or-int/2addr v3, v7

    .line 42
    invoke-virtual {v0, v9, v10}, Lz0/q;->f(J)Z

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    if-eqz v7, :cond_2

    .line 47
    .line 48
    const/16 v7, 0x100

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v7, 0x80

    .line 52
    .line 53
    :goto_2
    or-int/2addr v3, v7

    .line 54
    invoke-virtual {v0, v5, v6}, Lz0/q;->f(J)Z

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    const/16 v11, 0x800

    .line 59
    .line 60
    if-eqz v7, :cond_3

    .line 61
    .line 62
    move v7, v11

    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v7, 0x400

    .line 65
    .line 66
    :goto_3
    or-int/2addr v3, v7

    .line 67
    or-int/lit16 v3, v3, 0x6000

    .line 68
    .line 69
    const v7, 0x92493

    .line 70
    .line 71
    .line 72
    and-int/2addr v7, v3

    .line 73
    const/4 v12, 0x1

    .line 74
    const v13, 0x92492

    .line 75
    .line 76
    .line 77
    if-eq v7, v13, :cond_4

    .line 78
    .line 79
    move v7, v12

    .line 80
    goto :goto_4

    .line 81
    :cond_4
    const/4 v7, 0x0

    .line 82
    :goto_4
    and-int/lit8 v13, v3, 0x1

    .line 83
    .line 84
    invoke-virtual {v0, v13, v7}, Lz0/q;->s(IZ)Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-eqz v7, :cond_14

    .line 89
    .line 90
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 91
    .line 92
    .line 93
    and-int/lit8 v7, p10, 0x1

    .line 94
    .line 95
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 96
    .line 97
    if-eqz v7, :cond_6

    .line 98
    .line 99
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-eqz v7, :cond_5

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_5
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 107
    .line 108
    .line 109
    move/from16 v7, p6

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_6
    :goto_5
    sget v7, Lw0/n3;->b:I

    .line 113
    .line 114
    :goto_6
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 115
    .line 116
    .line 117
    and-int/lit8 v15, v3, 0xe

    .line 118
    .line 119
    if-ne v15, v4, :cond_7

    .line 120
    .line 121
    move v4, v12

    .line 122
    goto :goto_7

    .line 123
    :cond_7
    const/4 v4, 0x0

    .line 124
    :goto_7
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v15

    .line 128
    if-nez v4, :cond_8

    .line 129
    .line 130
    if-ne v15, v13, :cond_9

    .line 131
    .line 132
    :cond_8
    new-instance v15, LCk/D;

    .line 133
    .line 134
    const/4 v4, 0x7

    .line 135
    invoke-direct {v15, v1, v4}, LCk/D;-><init>(Ljava/lang/Object;I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    :cond_9
    check-cast v15, Loi/a;

    .line 142
    .line 143
    sget-object v4, Lx0/e;->d:LO0/i;

    .line 144
    .line 145
    invoke-interface {v2, v4}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    invoke-virtual {v0, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v16

    .line 153
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v14

    .line 157
    if-nez v16, :cond_a

    .line 158
    .line 159
    if-ne v14, v13, :cond_b

    .line 160
    .line 161
    :cond_a
    new-instance v14, Lt7/c;

    .line 162
    .line 163
    const/4 v8, 0x1

    .line 164
    invoke-direct {v14, v8, v15}, Lt7/c;-><init>(ILoi/a;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    :cond_b
    check-cast v14, Loi/l;

    .line 171
    .line 172
    invoke-static {v4, v12, v14}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    sget v8, Lw0/w3;->a:F

    .line 177
    .line 178
    sget v14, Lw0/w3;->b:F

    .line 179
    .line 180
    invoke-static {v4, v8, v14}, LS/f1;->p(LO0/i;FF)LO0/i;

    .line 181
    .line 182
    .line 183
    move-result-object v14

    .line 184
    invoke-virtual {v0, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v4

    .line 188
    and-int/lit16 v8, v3, 0x1c00

    .line 189
    .line 190
    xor-int/lit16 v8, v8, 0xc00

    .line 191
    .line 192
    if-le v8, v11, :cond_c

    .line 193
    .line 194
    invoke-virtual {v0, v5, v6}, Lz0/q;->f(J)Z

    .line 195
    .line 196
    .line 197
    move-result v8

    .line 198
    if-nez v8, :cond_d

    .line 199
    .line 200
    :cond_c
    and-int/lit16 v8, v3, 0xc00

    .line 201
    .line 202
    if-ne v8, v11, :cond_e

    .line 203
    .line 204
    :cond_d
    move v8, v12

    .line 205
    goto :goto_8

    .line 206
    :cond_e
    const/4 v8, 0x0

    .line 207
    :goto_8
    or-int/2addr v4, v8

    .line 208
    and-int/lit16 v8, v3, 0x380

    .line 209
    .line 210
    xor-int/lit16 v8, v8, 0x180

    .line 211
    .line 212
    const/16 v11, 0x100

    .line 213
    .line 214
    if-le v8, v11, :cond_f

    .line 215
    .line 216
    invoke-virtual {v0, v9, v10}, Lz0/q;->f(J)Z

    .line 217
    .line 218
    .line 219
    move-result v8

    .line 220
    if-nez v8, :cond_11

    .line 221
    .line 222
    :cond_f
    and-int/lit16 v3, v3, 0x180

    .line 223
    .line 224
    if-ne v3, v11, :cond_10

    .line 225
    .line 226
    goto :goto_9

    .line 227
    :cond_10
    const/4 v12, 0x0

    .line 228
    :cond_11
    :goto_9
    or-int v3, v4, v12

    .line 229
    .line 230
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    if-nez v3, :cond_13

    .line 235
    .line 236
    if-ne v4, v13, :cond_12

    .line 237
    .line 238
    goto :goto_a

    .line 239
    :cond_12
    move-object v3, v4

    .line 240
    move v4, v7

    .line 241
    goto :goto_b

    .line 242
    :cond_13
    :goto_a
    new-instance v3, Lw0/s3;

    .line 243
    .line 244
    move-object/from16 v11, p8

    .line 245
    .line 246
    move v4, v7

    .line 247
    move-wide v7, v5

    .line 248
    move-object v6, v15

    .line 249
    move/from16 v5, p7

    .line 250
    .line 251
    invoke-direct/range {v3 .. v11}, Lw0/s3;-><init>(IFLoi/a;JJLoi/l;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    :goto_b
    check-cast v3, Loi/l;

    .line 258
    .line 259
    const/4 v5, 0x0

    .line 260
    invoke-static {v14, v3, v0, v5}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 261
    .line 262
    .line 263
    move v7, v4

    .line 264
    goto :goto_c

    .line 265
    :cond_14
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 266
    .line 267
    .line 268
    move/from16 v7, p6

    .line 269
    .line 270
    :goto_c
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 271
    .line 272
    .line 273
    move-result-object v11

    .line 274
    if-eqz v11, :cond_15

    .line 275
    .line 276
    new-instance v0, Lw0/t3;

    .line 277
    .line 278
    move-wide/from16 v3, p2

    .line 279
    .line 280
    move-wide/from16 v5, p4

    .line 281
    .line 282
    move/from16 v8, p7

    .line 283
    .line 284
    move-object/from16 v9, p8

    .line 285
    .line 286
    move/from16 v10, p10

    .line 287
    .line 288
    invoke-direct/range {v0 .. v10}, Lw0/t3;-><init>(Loi/a;LO0/i;JJIFLoi/l;I)V

    .line 289
    .line 290
    .line 291
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 292
    .line 293
    :cond_15
    return-void
.end method

.method public static final d(LO0/i;JJIFLz0/n;II)V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v2, 0x6

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x2

    .line 7
    const/4 v5, 0x4

    .line 8
    const v6, 0x21d4b971

    .line 9
    .line 10
    .line 11
    move-object/from16 v7, p7

    .line 12
    .line 13
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v12

    .line 17
    and-int/lit8 v6, p8, 0x6

    .line 18
    .line 19
    if-nez v6, :cond_1

    .line 20
    .line 21
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    if-eqz v6, :cond_0

    .line 26
    .line 27
    move v6, v5

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v6, v4

    .line 30
    :goto_0
    or-int v6, p8, v6

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move/from16 v6, p8

    .line 34
    .line 35
    :goto_1
    and-int/lit8 v7, p9, 0x2

    .line 36
    .line 37
    if-nez v7, :cond_2

    .line 38
    .line 39
    move-wide/from16 v7, p1

    .line 40
    .line 41
    invoke-virtual {v12, v7, v8}, Lz0/q;->f(J)Z

    .line 42
    .line 43
    .line 44
    move-result v9

    .line 45
    if-eqz v9, :cond_3

    .line 46
    .line 47
    const/16 v9, 0x20

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move-wide/from16 v7, p1

    .line 51
    .line 52
    :cond_3
    const/16 v9, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr v6, v9

    .line 55
    and-int/lit8 v9, p9, 0x4

    .line 56
    .line 57
    move-wide/from16 v13, p3

    .line 58
    .line 59
    if-nez v9, :cond_4

    .line 60
    .line 61
    invoke-virtual {v12, v13, v14}, Lz0/q;->f(J)Z

    .line 62
    .line 63
    .line 64
    move-result v9

    .line 65
    if-eqz v9, :cond_4

    .line 66
    .line 67
    const/16 v9, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v9, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v6, v9

    .line 73
    or-int/lit16 v6, v6, 0xc00

    .line 74
    .line 75
    and-int/lit16 v9, v6, 0x2493

    .line 76
    .line 77
    const/16 v11, 0x2492

    .line 78
    .line 79
    if-eq v9, v11, :cond_5

    .line 80
    .line 81
    move v9, v3

    .line 82
    goto :goto_4

    .line 83
    :cond_5
    move v9, v0

    .line 84
    :goto_4
    and-int/lit8 v11, v6, 0x1

    .line 85
    .line 86
    invoke-virtual {v12, v11, v9}, Lz0/q;->s(IZ)Z

    .line 87
    .line 88
    .line 89
    move-result v9

    .line 90
    if-eqz v9, :cond_14

    .line 91
    .line 92
    invoke-virtual {v12}, Lz0/q;->z0()V

    .line 93
    .line 94
    .line 95
    and-int/lit8 v9, p8, 0x1

    .line 96
    .line 97
    if-eqz v9, :cond_9

    .line 98
    .line 99
    invoke-virtual {v12}, Lz0/q;->g0()Z

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    if-eqz v9, :cond_6

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_6
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 107
    .line 108
    .line 109
    and-int/lit8 v4, p9, 0x2

    .line 110
    .line 111
    if-eqz v4, :cond_7

    .line 112
    .line 113
    and-int/lit8 v6, v6, -0x71

    .line 114
    .line 115
    :cond_7
    and-int/lit8 v4, p9, 0x4

    .line 116
    .line 117
    if-eqz v4, :cond_8

    .line 118
    .line 119
    and-int/lit16 v6, v6, -0x381

    .line 120
    .line 121
    :cond_8
    move/from16 v17, p5

    .line 122
    .line 123
    :goto_5
    move-wide v4, v7

    .line 124
    move-wide/from16 v20, v13

    .line 125
    .line 126
    goto :goto_7

    .line 127
    :cond_9
    :goto_6
    and-int/lit8 v4, p9, 0x2

    .line 128
    .line 129
    if-eqz v4, :cond_a

    .line 130
    .line 131
    sget v4, Lw0/n3;->a:F

    .line 132
    .line 133
    sget-object v4, Ly0/G;->a:Ly0/m;

    .line 134
    .line 135
    invoke-static {v4, v12}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 136
    .line 137
    .line 138
    move-result-wide v7

    .line 139
    and-int/lit8 v6, v6, -0x71

    .line 140
    .line 141
    :cond_a
    and-int/lit8 v4, p9, 0x4

    .line 142
    .line 143
    if-eqz v4, :cond_b

    .line 144
    .line 145
    sget v4, Lw0/n3;->a:F

    .line 146
    .line 147
    sget-object v4, Ly0/G;->b:Ly0/m;

    .line 148
    .line 149
    invoke-static {v4, v12}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 150
    .line 151
    .line 152
    move-result-wide v4

    .line 153
    and-int/lit16 v6, v6, -0x381

    .line 154
    .line 155
    move-wide v13, v4

    .line 156
    :cond_b
    sget v4, Lw0/n3;->b:I

    .line 157
    .line 158
    move/from16 v17, v4

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :goto_7
    invoke-virtual {v12}, Lz0/q;->Z()V

    .line 162
    .line 163
    .line 164
    const/4 v7, 0x0

    .line 165
    invoke-static {v7, v12, v3}, LI/V;->c(Ljava/lang/String;Lz0/n;I)LI/O;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    new-instance v9, LI/X;

    .line 170
    .line 171
    new-instance v11, LI/X$b;

    .line 172
    .line 173
    invoke-direct {v11}, LI/X$b;-><init>()V

    .line 174
    .line 175
    .line 176
    const/16 v13, 0x6d6

    .line 177
    .line 178
    iput v13, v11, LI/Y;->a:I

    .line 179
    .line 180
    const/16 v16, 0x0

    .line 181
    .line 182
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 183
    .line 184
    .line 185
    move-result-object v14

    .line 186
    invoke-virtual {v11, v0, v14}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 187
    .line 188
    .line 189
    move-result-object v14

    .line 190
    sget-object v15, Lw0/w3;->d:LI/w;

    .line 191
    .line 192
    iput-object v15, v14, LAj/C;->b:Ljava/lang/Object;

    .line 193
    .line 194
    const/high16 v18, 0x3f800000    # 1.0f

    .line 195
    .line 196
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 197
    .line 198
    .line 199
    move-result-object v14

    .line 200
    const/16 v10, 0x3e8

    .line 201
    .line 202
    invoke-virtual {v11, v10, v14}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 203
    .line 204
    .line 205
    sget-object v10, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 206
    .line 207
    invoke-direct {v9, v11}, LI/X;-><init>(LI/X$b;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v9, v7, v2}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 211
    .line 212
    .line 213
    move-result-object v10

    .line 214
    move-object v9, v7

    .line 215
    move-object v7, v8

    .line 216
    const/4 v8, 0x0

    .line 217
    move-object v11, v9

    .line 218
    const/high16 v9, 0x3f800000    # 1.0f

    .line 219
    .line 220
    move-object v14, v11

    .line 221
    const/4 v11, 0x0

    .line 222
    move/from16 v22, v13

    .line 223
    .line 224
    const/16 v13, 0x11b8

    .line 225
    .line 226
    move-object/from16 v23, v14

    .line 227
    .line 228
    const/16 v14, 0x8

    .line 229
    .line 230
    move-wide/from16 v27, v20

    .line 231
    .line 232
    move/from16 v0, v22

    .line 233
    .line 234
    move-object/from16 v3, v23

    .line 235
    .line 236
    invoke-static/range {v7 .. v14}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 237
    .line 238
    .line 239
    move-result-object v8

    .line 240
    new-instance v9, LI/X;

    .line 241
    .line 242
    new-instance v10, LI/X$b;

    .line 243
    .line 244
    invoke-direct {v10}, LI/X$b;-><init>()V

    .line 245
    .line 246
    .line 247
    iput v0, v10, LI/Y;->a:I

    .line 248
    .line 249
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 250
    .line 251
    .line 252
    move-result-object v11

    .line 253
    const/16 v14, 0xfa

    .line 254
    .line 255
    invoke-virtual {v10, v14, v11}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 256
    .line 257
    .line 258
    move-result-object v11

    .line 259
    iput-object v15, v11, LAj/C;->b:Ljava/lang/Object;

    .line 260
    .line 261
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 262
    .line 263
    .line 264
    move-result-object v11

    .line 265
    const/16 v14, 0x4e2

    .line 266
    .line 267
    invoke-virtual {v10, v14, v11}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 268
    .line 269
    .line 270
    invoke-direct {v9, v10}, LI/X;-><init>(LI/X$b;)V

    .line 271
    .line 272
    .line 273
    invoke-static {v9, v3, v2}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 274
    .line 275
    .line 276
    move-result-object v10

    .line 277
    move-object v9, v8

    .line 278
    const/4 v8, 0x0

    .line 279
    move-object v11, v9

    .line 280
    const/high16 v9, 0x3f800000    # 1.0f

    .line 281
    .line 282
    move-object v14, v11

    .line 283
    const/4 v11, 0x0

    .line 284
    move-object/from16 v20, v14

    .line 285
    .line 286
    const/16 v14, 0x8

    .line 287
    .line 288
    move-object/from16 v29, v20

    .line 289
    .line 290
    invoke-static/range {v7 .. v14}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 291
    .line 292
    .line 293
    move-result-object v22

    .line 294
    new-instance v8, LI/X;

    .line 295
    .line 296
    new-instance v9, LI/X$b;

    .line 297
    .line 298
    invoke-direct {v9}, LI/X$b;-><init>()V

    .line 299
    .line 300
    .line 301
    iput v0, v9, LI/Y;->a:I

    .line 302
    .line 303
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 304
    .line 305
    .line 306
    move-result-object v10

    .line 307
    const/16 v11, 0x28a

    .line 308
    .line 309
    invoke-virtual {v9, v11, v10}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 310
    .line 311
    .line 312
    move-result-object v10

    .line 313
    iput-object v15, v10, LAj/C;->b:Ljava/lang/Object;

    .line 314
    .line 315
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 316
    .line 317
    .line 318
    move-result-object v10

    .line 319
    const/16 v11, 0x5dc

    .line 320
    .line 321
    invoke-virtual {v9, v11, v10}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 322
    .line 323
    .line 324
    invoke-direct {v8, v9}, LI/X;-><init>(LI/X$b;)V

    .line 325
    .line 326
    .line 327
    invoke-static {v8, v3, v2}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 328
    .line 329
    .line 330
    move-result-object v10

    .line 331
    const/4 v8, 0x0

    .line 332
    const/high16 v9, 0x3f800000    # 1.0f

    .line 333
    .line 334
    const/4 v11, 0x0

    .line 335
    const/16 v14, 0x8

    .line 336
    .line 337
    move-object/from16 v30, v22

    .line 338
    .line 339
    invoke-static/range {v7 .. v14}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 340
    .line 341
    .line 342
    move-result-object v25

    .line 343
    new-instance v8, LI/X;

    .line 344
    .line 345
    new-instance v9, LI/X$b;

    .line 346
    .line 347
    invoke-direct {v9}, LI/X$b;-><init>()V

    .line 348
    .line 349
    .line 350
    iput v0, v9, LI/Y;->a:I

    .line 351
    .line 352
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 353
    .line 354
    .line 355
    move-result-object v10

    .line 356
    const/16 v11, 0x384

    .line 357
    .line 358
    invoke-virtual {v9, v11, v10}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 359
    .line 360
    .line 361
    move-result-object v10

    .line 362
    iput-object v15, v10, LAj/C;->b:Ljava/lang/Object;

    .line 363
    .line 364
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 365
    .line 366
    .line 367
    move-result-object v10

    .line 368
    invoke-virtual {v9, v0, v10}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 369
    .line 370
    .line 371
    invoke-direct {v8, v9}, LI/X;-><init>(LI/X$b;)V

    .line 372
    .line 373
    .line 374
    invoke-static {v8, v3, v2}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 375
    .line 376
    .line 377
    move-result-object v10

    .line 378
    const/4 v8, 0x0

    .line 379
    const/high16 v9, 0x3f800000    # 1.0f

    .line 380
    .line 381
    const/4 v11, 0x0

    .line 382
    const/16 v14, 0x8

    .line 383
    .line 384
    move-object/from16 v0, v25

    .line 385
    .line 386
    invoke-static/range {v7 .. v14}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    sget-object v3, Lx0/e;->d:LO0/i;

    .line 391
    .line 392
    invoke-interface {v1, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    new-instance v7, LK/f1;

    .line 397
    .line 398
    const/4 v8, 0x0

    .line 399
    invoke-direct {v7, v8}, LK/f1;-><init>(I)V

    .line 400
    .line 401
    .line 402
    const/4 v8, 0x1

    .line 403
    invoke-static {v3, v8, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 404
    .line 405
    .line 406
    move-result-object v3

    .line 407
    sget v7, Lw0/w3;->a:F

    .line 408
    .line 409
    sget v9, Lw0/w3;->b:F

    .line 410
    .line 411
    invoke-static {v3, v7, v9}, LS/f1;->p(LO0/i;FF)LO0/i;

    .line 412
    .line 413
    .line 414
    move-result-object v3

    .line 415
    move-object/from16 v9, v29

    .line 416
    .line 417
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v7

    .line 421
    and-int/lit16 v10, v6, 0x380

    .line 422
    .line 423
    xor-int/lit16 v10, v10, 0x180

    .line 424
    .line 425
    const/16 v11, 0x100

    .line 426
    .line 427
    move-wide/from16 v13, v27

    .line 428
    .line 429
    if-le v10, v11, :cond_c

    .line 430
    .line 431
    invoke-virtual {v12, v13, v14}, Lz0/q;->f(J)Z

    .line 432
    .line 433
    .line 434
    move-result v10

    .line 435
    if-nez v10, :cond_d

    .line 436
    .line 437
    :cond_c
    and-int/lit16 v10, v6, 0x180

    .line 438
    .line 439
    if-ne v10, v11, :cond_e

    .line 440
    .line 441
    :cond_d
    move v10, v8

    .line 442
    goto :goto_8

    .line 443
    :cond_e
    const/4 v10, 0x0

    .line 444
    :goto_8
    or-int/2addr v7, v10

    .line 445
    move-object/from16 v10, v30

    .line 446
    .line 447
    invoke-virtual {v12, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 448
    .line 449
    .line 450
    move-result v11

    .line 451
    or-int/2addr v7, v11

    .line 452
    and-int/lit8 v11, v6, 0x70

    .line 453
    .line 454
    xor-int/lit8 v11, v11, 0x30

    .line 455
    .line 456
    const/16 v15, 0x20

    .line 457
    .line 458
    if-le v11, v15, :cond_f

    .line 459
    .line 460
    invoke-virtual {v12, v4, v5}, Lz0/q;->f(J)Z

    .line 461
    .line 462
    .line 463
    move-result v11

    .line 464
    if-nez v11, :cond_11

    .line 465
    .line 466
    :cond_f
    and-int/lit8 v6, v6, 0x30

    .line 467
    .line 468
    if-ne v6, v15, :cond_10

    .line 469
    .line 470
    goto :goto_9

    .line 471
    :cond_10
    const/4 v8, 0x0

    .line 472
    :cond_11
    :goto_9
    or-int v6, v7, v8

    .line 473
    .line 474
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v7

    .line 478
    or-int/2addr v6, v7

    .line 479
    invoke-virtual {v12, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v7

    .line 483
    or-int/2addr v6, v7

    .line 484
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v7

    .line 488
    if-nez v6, :cond_13

    .line 489
    .line 490
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 491
    .line 492
    if-ne v7, v6, :cond_12

    .line 493
    .line 494
    goto :goto_a

    .line 495
    :cond_12
    move-wide/from16 v23, v4

    .line 496
    .line 497
    move-wide/from16 v27, v13

    .line 498
    .line 499
    goto :goto_b

    .line 500
    :cond_13
    :goto_a
    new-instance v16, Lw0/u3;

    .line 501
    .line 502
    move/from16 v18, p6

    .line 503
    .line 504
    move-object/from16 v25, v0

    .line 505
    .line 506
    move-object/from16 v26, v2

    .line 507
    .line 508
    move-wide/from16 v23, v4

    .line 509
    .line 510
    move-object/from16 v19, v9

    .line 511
    .line 512
    move-object/from16 v22, v10

    .line 513
    .line 514
    move-wide/from16 v20, v13

    .line 515
    .line 516
    invoke-direct/range {v16 .. v26}, Lw0/u3;-><init>(IFLI/O$a;JLI/O$a;JLI/O$a;LI/O$a;)V

    .line 517
    .line 518
    .line 519
    move-object/from16 v7, v16

    .line 520
    .line 521
    move-wide/from16 v27, v20

    .line 522
    .line 523
    invoke-virtual {v12, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    :goto_b
    check-cast v7, Loi/l;

    .line 527
    .line 528
    const/4 v8, 0x0

    .line 529
    invoke-static {v3, v7, v12, v8}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 530
    .line 531
    .line 532
    move/from16 v6, v17

    .line 533
    .line 534
    move-wide/from16 v2, v23

    .line 535
    .line 536
    move-wide/from16 v4, v27

    .line 537
    .line 538
    goto :goto_c

    .line 539
    :cond_14
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 540
    .line 541
    .line 542
    move/from16 v6, p5

    .line 543
    .line 544
    move-wide v2, v7

    .line 545
    move-wide v4, v13

    .line 546
    :goto_c
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 547
    .line 548
    .line 549
    move-result-object v10

    .line 550
    if-eqz v10, :cond_15

    .line 551
    .line 552
    new-instance v0, Lw0/v3;

    .line 553
    .line 554
    move/from16 v7, p6

    .line 555
    .line 556
    move/from16 v8, p8

    .line 557
    .line 558
    move/from16 v9, p9

    .line 559
    .line 560
    invoke-direct/range {v0 .. v9}, Lw0/v3;-><init>(LO0/i;JJIFII)V

    .line 561
    .line 562
    .line 563
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 564
    .line 565
    :cond_15
    return-void
.end method

.method public static final e(LX0/e;FFJLX0/j;)V
    .locals 15

    .line 1
    const/4 v0, 0x2

    .line 2
    int-to-float v0, v0

    .line 3
    move-object/from16 v12, p5

    .line 4
    .line 5
    iget v1, v12, LX0/j;->a:F

    .line 6
    .line 7
    div-float/2addr v1, v0

    .line 8
    invoke-interface {p0}, LX0/e;->c()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    const/16 v4, 0x20

    .line 13
    .line 14
    shr-long/2addr v2, v4

    .line 15
    long-to-int v2, v2

    .line 16
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    mul-float/2addr v0, v1

    .line 21
    sub-float/2addr v2, v0

    .line 22
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    int-to-long v5, v0

    .line 27
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    int-to-long v0, v0

    .line 32
    shl-long/2addr v5, v4

    .line 33
    const-wide v7, 0xffffffffL

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    and-long/2addr v0, v7

    .line 39
    or-long/2addr v0, v5

    .line 40
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    int-to-long v5, v3

    .line 45
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    int-to-long v2, v2

    .line 50
    shl-long v4, v5, v4

    .line 51
    .line 52
    and-long/2addr v2, v7

    .line 53
    or-long v9, v4, v2

    .line 54
    .line 55
    const/4 v11, 0x0

    .line 56
    const/4 v13, 0x0

    .line 57
    const/4 v6, 0x0

    .line 58
    const/16 v14, 0x340

    .line 59
    .line 60
    move/from16 v4, p1

    .line 61
    .line 62
    move/from16 v5, p2

    .line 63
    .line 64
    move-wide/from16 v2, p3

    .line 65
    .line 66
    move-wide v7, v0

    .line 67
    move-object v1, p0

    .line 68
    invoke-static/range {v1 .. v14}, LX0/e;->w1(LX0/e;JFFZJJFLX0/f;II)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public static final f(LX0/e;FFJFI)V
    .locals 21

    .line 1
    invoke-interface/range {p0 .. p0}, LX0/e;->c()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-interface/range {p0 .. p0}, LX0/e;->c()J

    .line 14
    .line 15
    .line 16
    move-result-wide v3

    .line 17
    const-wide v5, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long/2addr v3, v5

    .line 23
    long-to-int v1, v3

    .line 24
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v3, 0x2

    .line 29
    int-to-float v3, v3

    .line 30
    div-float v4, v1, v3

    .line 31
    .line 32
    invoke-interface/range {p0 .. p0}, LX0/e;->getLayoutDirection()LO1/n;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    sget-object v8, LO1/n;->Ltr:LO1/n;

    .line 37
    .line 38
    if-ne v7, v8, :cond_0

    .line 39
    .line 40
    const/4 v7, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v7, 0x0

    .line 43
    :goto_0
    const/high16 v8, 0x3f800000    # 1.0f

    .line 44
    .line 45
    if-eqz v7, :cond_1

    .line 46
    .line 47
    move/from16 v9, p1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    sub-float v9, v8, p2

    .line 51
    .line 52
    :goto_1
    mul-float/2addr v9, v0

    .line 53
    if-eqz v7, :cond_2

    .line 54
    .line 55
    move/from16 v8, p2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    sub-float v8, v8, p1

    .line 59
    .line 60
    :goto_2
    mul-float/2addr v8, v0

    .line 61
    if-nez p6, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    cmpl-float v1, v1, v0

    .line 65
    .line 66
    if-lez v1, :cond_4

    .line 67
    .line 68
    :goto_3
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    int-to-long v0, v0

    .line 73
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    int-to-long v9, v3

    .line 78
    shl-long/2addr v0, v2

    .line 79
    and-long/2addr v9, v5

    .line 80
    or-long v14, v0, v9

    .line 81
    .line 82
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    int-to-long v0, v0

    .line 87
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    int-to-long v3, v3

    .line 92
    shl-long/2addr v0, v2

    .line 93
    and-long v2, v3, v5

    .line 94
    .line 95
    or-long v16, v0, v2

    .line 96
    .line 97
    const/16 v20, 0x1f0

    .line 98
    .line 99
    const/16 v19, 0x0

    .line 100
    .line 101
    move-object/from16 v11, p0

    .line 102
    .line 103
    move-wide/from16 v12, p3

    .line 104
    .line 105
    move/from16 v18, p5

    .line 106
    .line 107
    invoke-static/range {v11 .. v20}, LX0/e;->T0(LX0/e;JJJFII)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_4
    div-float v1, p5, v3

    .line 112
    .line 113
    sub-float/2addr v0, v1

    .line 114
    cmpg-float v3, v9, v1

    .line 115
    .line 116
    if-gez v3, :cond_5

    .line 117
    .line 118
    move v9, v1

    .line 119
    :cond_5
    cmpl-float v3, v9, v0

    .line 120
    .line 121
    if-lez v3, :cond_6

    .line 122
    .line 123
    move v9, v0

    .line 124
    :cond_6
    cmpg-float v3, v8, v1

    .line 125
    .line 126
    if-gez v3, :cond_7

    .line 127
    .line 128
    move v8, v1

    .line 129
    :cond_7
    cmpl-float v1, v8, v0

    .line 130
    .line 131
    if-lez v1, :cond_8

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_8
    move v0, v8

    .line 135
    :goto_4
    sub-float v1, p2, p1

    .line 136
    .line 137
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    const/4 v3, 0x0

    .line 142
    cmpl-float v1, v1, v3

    .line 143
    .line 144
    if-lez v1, :cond_9

    .line 145
    .line 146
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    int-to-long v7, v1

    .line 151
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    int-to-long v9, v1

    .line 156
    shl-long/2addr v7, v2

    .line 157
    and-long/2addr v9, v5

    .line 158
    or-long/2addr v7, v9

    .line 159
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    int-to-long v0, v0

    .line 164
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    int-to-long v3, v3

    .line 169
    shl-long/2addr v0, v2

    .line 170
    and-long v2, v3, v5

    .line 171
    .line 172
    or-long v5, v0, v2

    .line 173
    .line 174
    const/16 v9, 0x1e0

    .line 175
    .line 176
    move-object/from16 v0, p0

    .line 177
    .line 178
    move-wide/from16 v1, p3

    .line 179
    .line 180
    move-wide v3, v7

    .line 181
    move/from16 v7, p5

    .line 182
    .line 183
    move/from16 v8, p6

    .line 184
    .line 185
    invoke-static/range {v0 .. v9}, LX0/e;->T0(LX0/e;JJJFII)V

    .line 186
    .line 187
    .line 188
    :cond_9
    return-void
.end method
