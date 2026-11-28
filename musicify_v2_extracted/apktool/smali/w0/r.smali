.class public final Lw0/r;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LS1/T;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LS1/T;

    .line 2
    .line 3
    const/16 v1, 0xe

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v0, v2, v1}, LS1/T;-><init>(ZI)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lw0/r;->a:LS1/T;

    .line 10
    .line 11
    return-void
.end method

.method public static final a(ZLoi/a;LO0/i;JLK/p1;LS1/T;LV0/f0;JFFLH0/h;Lz0/n;II)V
    .locals 31

    .line 1
    move/from16 v15, p15

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    const/16 v2, 0x80

    .line 5
    .line 6
    const v3, 0x66dab59f

    .line 7
    .line 8
    .line 9
    move-object/from16 v4, p13

    .line 10
    .line 11
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    move/from16 v4, p0

    .line 16
    .line 17
    invoke-virtual {v3, v4}, Lz0/q;->c(Z)Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    move v5, v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v5, 0x2

    .line 26
    :goto_0
    or-int v5, p14, v5

    .line 27
    .line 28
    and-int/lit8 v6, p14, 0x30

    .line 29
    .line 30
    if-nez v6, :cond_2

    .line 31
    .line 32
    move-object/from16 v6, p1

    .line 33
    .line 34
    invoke-virtual {v3, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    if-eqz v8, :cond_1

    .line 39
    .line 40
    const/16 v8, 0x20

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/16 v8, 0x10

    .line 44
    .line 45
    :goto_1
    or-int/2addr v5, v8

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    move-object/from16 v6, p1

    .line 48
    .line 49
    :goto_2
    and-int/2addr v0, v15

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    or-int/lit16 v5, v5, 0x180

    .line 53
    .line 54
    move-object/from16 v8, p2

    .line 55
    .line 56
    goto :goto_4

    .line 57
    :cond_3
    move-object/from16 v8, p2

    .line 58
    .line 59
    invoke-virtual {v3, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    if-eqz v9, :cond_4

    .line 64
    .line 65
    const/16 v9, 0x100

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    move v9, v2

    .line 69
    :goto_3
    or-int/2addr v5, v9

    .line 70
    :goto_4
    const v9, 0x32c00

    .line 71
    .line 72
    .line 73
    or-int/2addr v5, v9

    .line 74
    and-int/lit8 v9, v15, 0x40

    .line 75
    .line 76
    if-nez v9, :cond_5

    .line 77
    .line 78
    move-object/from16 v9, p7

    .line 79
    .line 80
    invoke-virtual {v3, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v10

    .line 84
    if-eqz v10, :cond_6

    .line 85
    .line 86
    const/high16 v10, 0x100000

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_5
    move-object/from16 v9, p7

    .line 90
    .line 91
    :cond_6
    const/high16 v10, 0x80000

    .line 92
    .line 93
    :goto_5
    or-int/2addr v5, v10

    .line 94
    const/high16 v10, 0xc00000

    .line 95
    .line 96
    and-int v10, p14, v10

    .line 97
    .line 98
    if-nez v10, :cond_9

    .line 99
    .line 100
    and-int/lit16 v10, v15, 0x80

    .line 101
    .line 102
    if-nez v10, :cond_7

    .line 103
    .line 104
    move-wide/from16 v10, p8

    .line 105
    .line 106
    invoke-virtual {v3, v10, v11}, Lz0/q;->f(J)Z

    .line 107
    .line 108
    .line 109
    move-result v12

    .line 110
    if-eqz v12, :cond_8

    .line 111
    .line 112
    const/high16 v12, 0x800000

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_7
    move-wide/from16 v10, p8

    .line 116
    .line 117
    :cond_8
    const/high16 v12, 0x400000

    .line 118
    .line 119
    :goto_6
    or-int/2addr v5, v12

    .line 120
    goto :goto_7

    .line 121
    :cond_9
    move-wide/from16 v10, p8

    .line 122
    .line 123
    :goto_7
    const/high16 v12, 0x6000000

    .line 124
    .line 125
    or-int/2addr v12, v5

    .line 126
    and-int/lit16 v13, v15, 0x200

    .line 127
    .line 128
    if-eqz v13, :cond_b

    .line 129
    .line 130
    const/high16 v12, 0x36000000

    .line 131
    .line 132
    or-int/2addr v12, v5

    .line 133
    :cond_a
    move/from16 v5, p11

    .line 134
    .line 135
    goto :goto_9

    .line 136
    :cond_b
    const/high16 v5, 0x30000000

    .line 137
    .line 138
    and-int v5, p14, v5

    .line 139
    .line 140
    if-nez v5, :cond_a

    .line 141
    .line 142
    move/from16 v5, p11

    .line 143
    .line 144
    invoke-virtual {v3, v5}, Lz0/q;->d(F)Z

    .line 145
    .line 146
    .line 147
    move-result v14

    .line 148
    if-eqz v14, :cond_c

    .line 149
    .line 150
    const/high16 v14, 0x20000000

    .line 151
    .line 152
    goto :goto_8

    .line 153
    :cond_c
    const/high16 v14, 0x10000000

    .line 154
    .line 155
    :goto_8
    or-int/2addr v12, v14

    .line 156
    :goto_9
    const v14, 0x12492493

    .line 157
    .line 158
    .line 159
    and-int/2addr v14, v12

    .line 160
    const/16 p13, 0x20

    .line 161
    .line 162
    const v7, 0x12492492

    .line 163
    .line 164
    .line 165
    const/16 v16, 0x1

    .line 166
    .line 167
    const/4 v1, 0x0

    .line 168
    if-ne v14, v7, :cond_d

    .line 169
    .line 170
    move v7, v1

    .line 171
    goto :goto_a

    .line 172
    :cond_d
    move/from16 v7, v16

    .line 173
    .line 174
    :goto_a
    and-int/lit8 v14, v12, 0x1

    .line 175
    .line 176
    invoke-virtual {v3, v14, v7}, Lz0/q;->s(IZ)Z

    .line 177
    .line 178
    .line 179
    move-result v7

    .line 180
    if-eqz v7, :cond_1c

    .line 181
    .line 182
    invoke-virtual {v3}, Lz0/q;->z0()V

    .line 183
    .line 184
    .line 185
    and-int/lit8 v7, p14, 0x1

    .line 186
    .line 187
    const v14, -0x38e001

    .line 188
    .line 189
    .line 190
    const v17, -0x1c00001

    .line 191
    .line 192
    .line 193
    const v18, -0xe001

    .line 194
    .line 195
    .line 196
    if-eqz v7, :cond_11

    .line 197
    .line 198
    invoke-virtual {v3}, Lz0/q;->g0()Z

    .line 199
    .line 200
    .line 201
    move-result v7

    .line 202
    if-eqz v7, :cond_e

    .line 203
    .line 204
    goto :goto_b

    .line 205
    :cond_e
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 206
    .line 207
    .line 208
    and-int v0, v12, v18

    .line 209
    .line 210
    and-int/lit8 v7, v15, 0x40

    .line 211
    .line 212
    if-eqz v7, :cond_f

    .line 213
    .line 214
    and-int v0, v12, v14

    .line 215
    .line 216
    :cond_f
    and-int/2addr v2, v15

    .line 217
    if-eqz v2, :cond_10

    .line 218
    .line 219
    and-int v0, v0, v17

    .line 220
    .line 221
    :cond_10
    move-wide/from16 v1, p3

    .line 222
    .line 223
    move-object/from16 v23, p5

    .line 224
    .line 225
    move-object/from16 v13, p6

    .line 226
    .line 227
    move/from16 v27, p10

    .line 228
    .line 229
    move/from16 v28, v5

    .line 230
    .line 231
    move-object/from16 v20, v8

    .line 232
    .line 233
    move-object/from16 v24, v9

    .line 234
    .line 235
    move-wide/from16 v25, v10

    .line 236
    .line 237
    goto :goto_f

    .line 238
    :cond_11
    :goto_b
    if-eqz v0, :cond_12

    .line 239
    .line 240
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 241
    .line 242
    goto :goto_c

    .line 243
    :cond_12
    move-object v0, v8

    .line 244
    :goto_c
    int-to-float v7, v1

    .line 245
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 246
    .line 247
    .line 248
    move-result v8

    .line 249
    int-to-long v1, v8

    .line 250
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 251
    .line 252
    .line 253
    move-result v7

    .line 254
    int-to-long v7, v7

    .line 255
    shl-long v1, v1, p13

    .line 256
    .line 257
    const-wide v20, 0xffffffffL

    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    and-long v7, v7, v20

    .line 263
    .line 264
    or-long/2addr v1, v7

    .line 265
    invoke-static {v3}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    and-int v8, v12, v18

    .line 270
    .line 271
    and-int/lit8 v18, v15, 0x40

    .line 272
    .line 273
    if-eqz v18, :cond_13

    .line 274
    .line 275
    sget v8, Lw0/a2;->a:F

    .line 276
    .line 277
    sget-object v8, Ly0/z;->c:Ly0/J;

    .line 278
    .line 279
    invoke-static {v8, v3}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 280
    .line 281
    .line 282
    move-result-object v8

    .line 283
    and-int v9, v12, v14

    .line 284
    .line 285
    :goto_d
    const/16 v12, 0x80

    .line 286
    .line 287
    goto :goto_e

    .line 288
    :cond_13
    move-object v12, v9

    .line 289
    move v9, v8

    .line 290
    move-object v8, v12

    .line 291
    goto :goto_d

    .line 292
    :goto_e
    and-int/2addr v12, v15

    .line 293
    if-eqz v12, :cond_14

    .line 294
    .line 295
    sget v10, Lw0/a2;->a:F

    .line 296
    .line 297
    sget-object v10, Ly0/z;->a:Ly0/m;

    .line 298
    .line 299
    invoke-static {v10, v3}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 300
    .line 301
    .line 302
    move-result-wide v10

    .line 303
    and-int v9, v9, v17

    .line 304
    .line 305
    :cond_14
    sget v12, Lw0/a2;->a:F

    .line 306
    .line 307
    if-eqz v13, :cond_15

    .line 308
    .line 309
    sget v5, Lw0/a2;->b:F

    .line 310
    .line 311
    :cond_15
    sget-object v13, Lw0/r;->a:LS1/T;

    .line 312
    .line 313
    move-object/from16 v20, v0

    .line 314
    .line 315
    move/from16 v28, v5

    .line 316
    .line 317
    move-object/from16 v23, v7

    .line 318
    .line 319
    move-object/from16 v24, v8

    .line 320
    .line 321
    move v0, v9

    .line 322
    move-wide/from16 v25, v10

    .line 323
    .line 324
    move/from16 v27, v12

    .line 325
    .line 326
    :goto_f
    invoke-virtual {v3}, Lz0/q;->Z()V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v5

    .line 333
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 334
    .line 335
    if-ne v5, v7, :cond_16

    .line 336
    .line 337
    new-instance v5, LI/b0;

    .line 338
    .line 339
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 340
    .line 341
    invoke-direct {v5, v8}, LI/b0;-><init>(Ljava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v3, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    :cond_16
    check-cast v5, LI/b0;

    .line 348
    .line 349
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 350
    .line 351
    .line 352
    move-result-object v8

    .line 353
    invoke-virtual {v5, v8}, LI/b0;->I(Ljava/lang/Boolean;)V

    .line 354
    .line 355
    .line 356
    iget-object v8, v5, LI/b0;->b:Lz0/C0;

    .line 357
    .line 358
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v8

    .line 362
    check-cast v8, Ljava/lang/Boolean;

    .line 363
    .line 364
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 365
    .line 366
    .line 367
    move-result v8

    .line 368
    if-nez v8, :cond_18

    .line 369
    .line 370
    iget-object v8, v5, LI/b0;->c:Lz0/C0;

    .line 371
    .line 372
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v8

    .line 376
    check-cast v8, Ljava/lang/Boolean;

    .line 377
    .line 378
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 379
    .line 380
    .line 381
    move-result v8

    .line 382
    if-eqz v8, :cond_17

    .line 383
    .line 384
    goto :goto_10

    .line 385
    :cond_17
    const v0, 0x458e7b43

    .line 386
    .line 387
    .line 388
    invoke-virtual {v3, v0}, Lz0/q;->P(I)V

    .line 389
    .line 390
    .line 391
    const/4 v0, 0x0

    .line 392
    invoke-virtual {v3, v0}, Lz0/q;->Y(Z)V

    .line 393
    .line 394
    .line 395
    move-object v0, v3

    .line 396
    goto/16 :goto_11

    .line 397
    .line 398
    :cond_18
    :goto_10
    const v8, 0x457e4eb4

    .line 399
    .line 400
    .line 401
    invoke-virtual {v3, v8}, Lz0/q;->P(I)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v8

    .line 408
    if-ne v8, v7, :cond_19

    .line 409
    .line 410
    sget-wide v8, LV0/l0;->b:J

    .line 411
    .line 412
    new-instance v10, LV0/l0;

    .line 413
    .line 414
    invoke-direct {v10, v8, v9}, LV0/l0;-><init>(J)V

    .line 415
    .line 416
    .line 417
    invoke-static {v10}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 418
    .line 419
    .line 420
    move-result-object v8

    .line 421
    invoke-virtual {v3, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    :cond_19
    check-cast v8, Lz0/t0;

    .line 425
    .line 426
    sget-object v9, Lp1/o0;->h:Lz0/E1;

    .line 427
    .line 428
    invoke-virtual {v3, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v9

    .line 432
    check-cast v9, LO1/c;

    .line 433
    .line 434
    invoke-virtual {v3, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    move-result v10

    .line 438
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v11

    .line 442
    if-nez v10, :cond_1a

    .line 443
    .line 444
    if-ne v11, v7, :cond_1b

    .line 445
    .line 446
    :cond_1a
    new-instance v11, Lx0/Y;

    .line 447
    .line 448
    new-instance v7, La7/b;

    .line 449
    .line 450
    const/4 v10, 0x3

    .line 451
    invoke-direct {v7, v8, v10}, La7/b;-><init>(Ljava/lang/Object;I)V

    .line 452
    .line 453
    .line 454
    invoke-direct {v11, v1, v2, v9, v7}, Lx0/Y;-><init>(JLO1/c;La7/b;)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v3, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    :cond_1b
    check-cast v11, Lx0/Y;

    .line 461
    .line 462
    new-instance v19, Lw0/q;

    .line 463
    .line 464
    move-object/from16 v29, p12

    .line 465
    .line 466
    move-object/from16 v21, v5

    .line 467
    .line 468
    move-object/from16 v22, v8

    .line 469
    .line 470
    invoke-direct/range {v19 .. v29}, Lw0/q;-><init>(LO0/i;LI/b0;Lz0/t0;LK/p1;LV0/f0;JFFLH0/h;)V

    .line 471
    .line 472
    .line 473
    move-object/from16 v5, v19

    .line 474
    .line 475
    const v7, -0x36afd328    # -852685.5f

    .line 476
    .line 477
    .line 478
    move/from16 v8, v16

    .line 479
    .line 480
    invoke-static {v7, v8, v5, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 481
    .line 482
    .line 483
    move-result-object v5

    .line 484
    and-int/lit8 v0, v0, 0x70

    .line 485
    .line 486
    or-int/lit16 v0, v0, 0xd80

    .line 487
    .line 488
    const/4 v7, 0x0

    .line 489
    move/from16 p7, v0

    .line 490
    .line 491
    move-object/from16 p6, v3

    .line 492
    .line 493
    move-object/from16 p5, v5

    .line 494
    .line 495
    move-object/from16 p3, v6

    .line 496
    .line 497
    move/from16 p8, v7

    .line 498
    .line 499
    move-object/from16 p2, v11

    .line 500
    .line 501
    move-object/from16 p4, v13

    .line 502
    .line 503
    invoke-static/range {p2 .. p8}, LS1/k;->a(LS1/S;Loi/a;LS1/T;LH0/h;Lz0/n;II)V

    .line 504
    .line 505
    .line 506
    move-object/from16 v0, p6

    .line 507
    .line 508
    const/4 v3, 0x0

    .line 509
    invoke-virtual {v0, v3}, Lz0/q;->Y(Z)V

    .line 510
    .line 511
    .line 512
    :goto_11
    move-wide v4, v1

    .line 513
    move-object v7, v13

    .line 514
    move-object/from16 v3, v20

    .line 515
    .line 516
    move-object/from16 v6, v23

    .line 517
    .line 518
    move-object/from16 v8, v24

    .line 519
    .line 520
    move-wide/from16 v9, v25

    .line 521
    .line 522
    move/from16 v11, v27

    .line 523
    .line 524
    move/from16 v12, v28

    .line 525
    .line 526
    goto :goto_12

    .line 527
    :cond_1c
    move-object v0, v3

    .line 528
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 529
    .line 530
    .line 531
    move-object/from16 v6, p5

    .line 532
    .line 533
    move-object/from16 v7, p6

    .line 534
    .line 535
    move v12, v5

    .line 536
    move-object v3, v8

    .line 537
    move-object v8, v9

    .line 538
    move-wide v9, v10

    .line 539
    move-wide/from16 v4, p3

    .line 540
    .line 541
    move/from16 v11, p10

    .line 542
    .line 543
    :goto_12
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    if-eqz v0, :cond_1d

    .line 548
    .line 549
    move-object v1, v0

    .line 550
    new-instance v0, Lw0/o;

    .line 551
    .line 552
    move-object/from16 v2, p1

    .line 553
    .line 554
    move-object/from16 v13, p12

    .line 555
    .line 556
    move/from16 v14, p14

    .line 557
    .line 558
    move-object/from16 v30, v1

    .line 559
    .line 560
    move/from16 v1, p0

    .line 561
    .line 562
    invoke-direct/range {v0 .. v15}, Lw0/o;-><init>(ZLoi/a;LO0/i;JLK/p1;LS1/T;LV0/f0;JFFLH0/h;II)V

    .line 563
    .line 564
    .line 565
    move-object/from16 v1, v30

    .line 566
    .line 567
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    .line 568
    .line 569
    :cond_1d
    return-void
.end method

.method public static final b(LH0/h;Loi/a;LO0/i$a;LH0/h;ZLw0/b2;LS/T0;Lz0/n;II)V
    .locals 24

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const v1, -0x1fc44f8d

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
    move-object/from16 v10, p1

    .line 14
    .line 15
    invoke-virtual {v1, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const/16 v2, 0x20

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/16 v2, 0x10

    .line 25
    .line 26
    :goto_0
    or-int/2addr v2, v8

    .line 27
    or-int/lit16 v3, v2, 0x180

    .line 28
    .line 29
    and-int/lit8 v4, p9, 0x8

    .line 30
    .line 31
    if-eqz v4, :cond_2

    .line 32
    .line 33
    or-int/lit16 v3, v2, 0xd80

    .line 34
    .line 35
    :cond_1
    move-object/from16 v2, p3

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    and-int/lit16 v2, v8, 0xc00

    .line 39
    .line 40
    if-nez v2, :cond_1

    .line 41
    .line 42
    move-object/from16 v2, p3

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_3

    .line 49
    .line 50
    const/16 v5, 0x800

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    const/16 v5, 0x400

    .line 54
    .line 55
    :goto_1
    or-int/2addr v3, v5

    .line 56
    :goto_2
    const v5, 0x6cb6000

    .line 57
    .line 58
    .line 59
    or-int/2addr v3, v5

    .line 60
    const v5, 0x2492493

    .line 61
    .line 62
    .line 63
    and-int/2addr v5, v3

    .line 64
    const v6, 0x2492492

    .line 65
    .line 66
    .line 67
    if-eq v5, v6, :cond_4

    .line 68
    .line 69
    move v5, v0

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/4 v5, 0x0

    .line 72
    :goto_3
    and-int/lit8 v6, v3, 0x1

    .line 73
    .line 74
    invoke-virtual {v1, v6, v5}, Lz0/q;->s(IZ)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-eqz v5, :cond_9

    .line 79
    .line 80
    invoke-virtual {v1}, Lz0/q;->z0()V

    .line 81
    .line 82
    .line 83
    and-int/lit8 v5, v8, 0x1

    .line 84
    .line 85
    const v6, -0x380001

    .line 86
    .line 87
    .line 88
    if-eqz v5, :cond_6

    .line 89
    .line 90
    invoke-virtual {v1}, Lz0/q;->g0()Z

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    if-eqz v5, :cond_5

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_5
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 98
    .line 99
    .line 100
    and-int v0, v3, v6

    .line 101
    .line 102
    move-object/from16 v11, p2

    .line 103
    .line 104
    move/from16 v13, p4

    .line 105
    .line 106
    move-object/from16 v14, p5

    .line 107
    .line 108
    move-object/from16 v15, p6

    .line 109
    .line 110
    move-object/from16 p7, v1

    .line 111
    .line 112
    :goto_4
    move-object v12, v2

    .line 113
    goto :goto_7

    .line 114
    :cond_6
    :goto_5
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 115
    .line 116
    if-eqz v4, :cond_7

    .line 117
    .line 118
    const/4 v2, 0x0

    .line 119
    :cond_7
    sget v4, Lw0/a2;->a:F

    .line 120
    .line 121
    sget-object v4, Lw0/q0;->a:Lz0/E1;

    .line 122
    .line 123
    invoke-virtual {v1, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    check-cast v4, Lw0/o0;

    .line 128
    .line 129
    iget-object v7, v4, Lw0/o0;->h0:Lw0/b2;

    .line 130
    .line 131
    if-nez v7, :cond_8

    .line 132
    .line 133
    new-instance v11, Lw0/b2;

    .line 134
    .line 135
    sget-object v7, Ly0/y;->g:Ly0/m;

    .line 136
    .line 137
    invoke-static {v4, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 138
    .line 139
    .line 140
    move-result-wide v12

    .line 141
    sget-object v7, Ly0/y;->h:Ly0/m;

    .line 142
    .line 143
    invoke-static {v4, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 144
    .line 145
    .line 146
    move-result-wide v14

    .line 147
    sget-object v7, Ly0/y;->j:Ly0/m;

    .line 148
    .line 149
    invoke-static {v4, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 150
    .line 151
    .line 152
    move-result-wide v16

    .line 153
    sget-object v7, Ly0/y;->a:Ly0/m;

    .line 154
    .line 155
    move-object/from16 p7, v1

    .line 156
    .line 157
    invoke-static {v4, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 158
    .line 159
    .line 160
    move-result-wide v0

    .line 161
    sget v7, Ly0/y;->b:F

    .line 162
    .line 163
    invoke-static {v0, v1, v7}, LV0/y;->b(JF)J

    .line 164
    .line 165
    .line 166
    move-result-wide v18

    .line 167
    sget-object v0, Ly0/y;->c:Ly0/m;

    .line 168
    .line 169
    invoke-static {v4, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 170
    .line 171
    .line 172
    move-result-wide v0

    .line 173
    sget v7, Ly0/y;->d:F

    .line 174
    .line 175
    invoke-static {v0, v1, v7}, LV0/y;->b(JF)J

    .line 176
    .line 177
    .line 178
    move-result-wide v20

    .line 179
    sget-object v0, Ly0/y;->e:Ly0/m;

    .line 180
    .line 181
    invoke-static {v4, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 182
    .line 183
    .line 184
    move-result-wide v0

    .line 185
    sget v7, Ly0/y;->f:F

    .line 186
    .line 187
    invoke-static {v0, v1, v7}, LV0/y;->b(JF)J

    .line 188
    .line 189
    .line 190
    move-result-wide v22

    .line 191
    invoke-direct/range {v11 .. v23}, Lw0/b2;-><init>(JJJJJJ)V

    .line 192
    .line 193
    .line 194
    iput-object v11, v4, Lw0/o0;->h0:Lw0/b2;

    .line 195
    .line 196
    move-object v7, v11

    .line 197
    goto :goto_6

    .line 198
    :cond_8
    move-object/from16 p7, v1

    .line 199
    .line 200
    :goto_6
    and-int v0, v3, v6

    .line 201
    .line 202
    sget-object v1, Lw0/a2;->c:LS/T0;

    .line 203
    .line 204
    move-object v15, v1

    .line 205
    move-object v11, v5

    .line 206
    move-object v14, v7

    .line 207
    const/4 v13, 0x1

    .line 208
    goto :goto_4

    .line 209
    :goto_7
    invoke-virtual/range {p7 .. p7}, Lz0/q;->Z()V

    .line 210
    .line 211
    .line 212
    const v1, 0xffffffe

    .line 213
    .line 214
    .line 215
    and-int v17, v0, v1

    .line 216
    .line 217
    move-object/from16 v9, p0

    .line 218
    .line 219
    move-object/from16 v16, p7

    .line 220
    .line 221
    invoke-static/range {v9 .. v17}, Lw0/j2;->b(LH0/h;Loi/a;LO0/i$a;LH0/h;ZLw0/b2;LS/T0;Lz0/n;I)V

    .line 222
    .line 223
    .line 224
    move-object v3, v11

    .line 225
    move-object v4, v12

    .line 226
    move v5, v13

    .line 227
    move-object v6, v14

    .line 228
    move-object v7, v15

    .line 229
    goto :goto_8

    .line 230
    :cond_9
    move-object/from16 v16, v1

    .line 231
    .line 232
    invoke-virtual/range {v16 .. v16}, Lz0/q;->I()V

    .line 233
    .line 234
    .line 235
    move-object/from16 v3, p2

    .line 236
    .line 237
    move/from16 v5, p4

    .line 238
    .line 239
    move-object/from16 v6, p5

    .line 240
    .line 241
    move-object/from16 v7, p6

    .line 242
    .line 243
    move-object v4, v2

    .line 244
    :goto_8
    invoke-virtual/range {v16 .. v16}, Lz0/q;->a0()Lz0/S0;

    .line 245
    .line 246
    .line 247
    move-result-object v10

    .line 248
    if-eqz v10, :cond_a

    .line 249
    .line 250
    new-instance v0, Lw0/p;

    .line 251
    .line 252
    move-object/from16 v1, p0

    .line 253
    .line 254
    move-object/from16 v2, p1

    .line 255
    .line 256
    move/from16 v9, p9

    .line 257
    .line 258
    invoke-direct/range {v0 .. v9}, Lw0/p;-><init>(LH0/h;Loi/a;LO0/i$a;LH0/h;ZLw0/b2;LS/T0;II)V

    .line 259
    .line 260
    .line 261
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 262
    .line 263
    :cond_a
    return-void
.end method
