.class public final Lw0/D0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LS/T0;

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    const/16 v1, 0xa

    .line 5
    .line 6
    int-to-float v1, v1

    .line 7
    const/16 v2, 0x8

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-static {v0, v1, v0, v3, v2}, LS/O0;->b(FFFFI)LS/T0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lw0/D0;->a:LS/T0;

    .line 15
    .line 16
    const/16 v0, 0x10

    .line 17
    .line 18
    int-to-float v0, v0

    .line 19
    sput v0, Lw0/D0;->b:F

    .line 20
    .line 21
    return-void
.end method

.method public static final a(LO0/i;Ljava/lang/Long;Loi/l;Lx0/M;LH0/h;LH0/h;ILw0/E0;Lx0/T;Ljava/util/Locale;Lw0/F0;LT0/A;Lz0/n;II)V
    .locals 34

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move-object/from16 v3, p8

    .line 6
    .line 7
    move-object/from16 v6, p9

    .line 8
    .line 9
    move-object/from16 v11, p10

    .line 10
    .line 11
    move-object/from16 v12, p11

    .line 12
    .line 13
    const v0, 0x56cd8699

    .line 14
    .line 15
    .line 16
    move-object/from16 v2, p12

    .line 17
    .line 18
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    move-object/from16 v9, p0

    .line 23
    .line 24
    invoke-virtual {v0, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v5, 0x2

    .line 29
    const/4 v7, 0x4

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    move v2, v7

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v2, v5

    .line 35
    :goto_0
    or-int v2, p13, v2

    .line 36
    .line 37
    and-int/lit8 v8, p13, 0x30

    .line 38
    .line 39
    if-nez v8, :cond_2

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    if-eqz v8, :cond_1

    .line 46
    .line 47
    const/16 v8, 0x20

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const/16 v8, 0x10

    .line 51
    .line 52
    :goto_1
    or-int/2addr v2, v8

    .line 53
    :cond_2
    move-object/from16 v8, p2

    .line 54
    .line 55
    invoke-virtual {v0, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v14

    .line 59
    if-eqz v14, :cond_3

    .line 60
    .line 61
    const/16 v14, 0x100

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    const/16 v14, 0x80

    .line 65
    .line 66
    :goto_2
    or-int/2addr v2, v14

    .line 67
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v14

    .line 71
    if-eqz v14, :cond_4

    .line 72
    .line 73
    const/16 v14, 0x800

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    const/16 v14, 0x400

    .line 77
    .line 78
    :goto_3
    or-int/2addr v2, v14

    .line 79
    move-object/from16 v14, p7

    .line 80
    .line 81
    invoke-virtual {v0, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v16

    .line 85
    if-eqz v16, :cond_5

    .line 86
    .line 87
    const/high16 v16, 0x800000

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_5
    const/high16 v16, 0x400000

    .line 91
    .line 92
    :goto_4
    or-int v2, v2, v16

    .line 93
    .line 94
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v16

    .line 98
    if-eqz v16, :cond_6

    .line 99
    .line 100
    const/high16 v16, 0x4000000

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_6
    const/high16 v16, 0x2000000

    .line 104
    .line 105
    :goto_5
    or-int v2, v2, v16

    .line 106
    .line 107
    invoke-virtual {v0, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v16

    .line 111
    if-eqz v16, :cond_7

    .line 112
    .line 113
    const/high16 v16, 0x20000000

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_7
    const/high16 v16, 0x10000000

    .line 117
    .line 118
    :goto_6
    or-int v2, v2, v16

    .line 119
    .line 120
    and-int/lit8 v16, p14, 0x6

    .line 121
    .line 122
    if-nez v16, :cond_9

    .line 123
    .line 124
    invoke-virtual {v0, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v16

    .line 128
    if-eqz v16, :cond_8

    .line 129
    .line 130
    move v5, v7

    .line 131
    :cond_8
    or-int v5, p14, v5

    .line 132
    .line 133
    goto :goto_7

    .line 134
    :cond_9
    move/from16 v5, p14

    .line 135
    .line 136
    :goto_7
    and-int/lit8 v7, p14, 0x30

    .line 137
    .line 138
    if-nez v7, :cond_b

    .line 139
    .line 140
    invoke-virtual {v0, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    if-eqz v7, :cond_a

    .line 145
    .line 146
    const/16 v7, 0x20

    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_a
    const/16 v7, 0x10

    .line 150
    .line 151
    :goto_8
    or-int/2addr v5, v7

    .line 152
    :cond_b
    move/from16 v32, v5

    .line 153
    .line 154
    const v5, 0x12492493

    .line 155
    .line 156
    .line 157
    and-int/2addr v5, v2

    .line 158
    const v7, 0x12492492

    .line 159
    .line 160
    .line 161
    const/4 v1, 0x0

    .line 162
    if-ne v5, v7, :cond_d

    .line 163
    .line 164
    and-int/lit8 v5, v32, 0x13

    .line 165
    .line 166
    const/16 v7, 0x12

    .line 167
    .line 168
    if-eq v5, v7, :cond_c

    .line 169
    .line 170
    goto :goto_9

    .line 171
    :cond_c
    move v5, v1

    .line 172
    goto :goto_a

    .line 173
    :cond_d
    :goto_9
    const/4 v5, 0x1

    .line 174
    :goto_a
    and-int/lit8 v7, v2, 0x1

    .line 175
    .line 176
    invoke-virtual {v0, v7, v5}, Lz0/q;->s(IZ)Z

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    if-eqz v5, :cond_23

    .line 181
    .line 182
    new-array v5, v1, [Ljava/lang/Object;

    .line 183
    .line 184
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v7

    .line 188
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 189
    .line 190
    if-ne v7, v1, :cond_e

    .line 191
    .line 192
    new-instance v7, LR4/b;

    .line 193
    .line 194
    const/4 v10, 0x5

    .line 195
    invoke-direct {v7, v10}, LR4/b;-><init>(I)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    :cond_e
    check-cast v7, Loi/a;

    .line 202
    .line 203
    const/4 v10, 0x0

    .line 204
    invoke-static {v5, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    new-instance v10, LL0/c;

    .line 209
    .line 210
    const/4 v13, 0x0

    .line 211
    invoke-direct {v10, v13}, LL0/c;-><init>(I)V

    .line 212
    .line 213
    .line 214
    new-instance v13, LAa/g;

    .line 215
    .line 216
    const/4 v15, 0x2

    .line 217
    invoke-direct {v13, v15}, LAa/g;-><init>(I)V

    .line 218
    .line 219
    .line 220
    new-instance v14, LL0/u;

    .line 221
    .line 222
    invoke-direct {v14, v10, v13}, LL0/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    const/16 v18, 0x0

    .line 226
    .line 227
    const/16 v10, 0x100

    .line 228
    .line 229
    const/16 v17, 0xd80

    .line 230
    .line 231
    move-object/from16 v16, v0

    .line 232
    .line 233
    move-object v13, v5

    .line 234
    move-object v15, v7

    .line 235
    const/16 v0, 0x20

    .line 236
    .line 237
    invoke-static/range {v13 .. v18}, LL0/d;->c([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;II)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    move-object/from16 v13, v16

    .line 242
    .line 243
    check-cast v5, Lz0/t0;

    .line 244
    .line 245
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    check-cast v7, LE1/L;

    .line 250
    .line 251
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v14

    .line 255
    invoke-virtual {v13, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v7

    .line 259
    const/high16 v15, 0x1c00000

    .line 260
    .line 261
    and-int/2addr v15, v2

    .line 262
    const/high16 v0, 0x800000

    .line 263
    .line 264
    if-ne v15, v0, :cond_f

    .line 265
    .line 266
    const/4 v0, 0x1

    .line 267
    goto :goto_b

    .line 268
    :cond_f
    const/4 v0, 0x0

    .line 269
    :goto_b
    or-int/2addr v0, v7

    .line 270
    invoke-virtual {v13, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v7

    .line 274
    or-int/2addr v0, v7

    .line 275
    const/high16 v7, 0xe000000

    .line 276
    .line 277
    and-int/2addr v7, v2

    .line 278
    const/high16 v10, 0x4000000

    .line 279
    .line 280
    if-ne v7, v10, :cond_10

    .line 281
    .line 282
    const/4 v10, 0x1

    .line 283
    goto :goto_c

    .line 284
    :cond_10
    const/4 v10, 0x0

    .line 285
    :goto_c
    or-int/2addr v0, v10

    .line 286
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v10

    .line 290
    or-int/2addr v0, v10

    .line 291
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v10

    .line 295
    if-nez v0, :cond_11

    .line 296
    .line 297
    if-ne v10, v1, :cond_12

    .line 298
    .line 299
    :cond_11
    move v0, v2

    .line 300
    goto :goto_d

    .line 301
    :cond_12
    move v0, v2

    .line 302
    move-object v2, v10

    .line 303
    move v10, v7

    .line 304
    goto :goto_e

    .line 305
    :goto_d
    new-instance v2, Lw0/x0;

    .line 306
    .line 307
    move-object v8, v5

    .line 308
    move v10, v7

    .line 309
    move/from16 v7, p6

    .line 310
    .line 311
    move-object v5, v3

    .line 312
    move-object/from16 v3, p7

    .line 313
    .line 314
    invoke-direct/range {v2 .. v8}, Lw0/x0;-><init>(Lw0/E0;Lx0/M;Lx0/T;Ljava/util/Locale;ILz0/t0;)V

    .line 315
    .line 316
    .line 317
    move-object v5, v8

    .line 318
    invoke-virtual {v13, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    :goto_e
    check-cast v2, Loi/a;

    .line 322
    .line 323
    const/4 v3, 0x0

    .line 324
    invoke-static {v14, v2, v13, v3}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    check-cast v2, Lz0/t0;

    .line 329
    .line 330
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    check-cast v3, Ljava/lang/CharSequence;

    .line 335
    .line 336
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 337
    .line 338
    .line 339
    move-result v3

    .line 340
    sget v7, Lw0/D0;->b:F

    .line 341
    .line 342
    if-eqz v3, :cond_13

    .line 343
    .line 344
    :goto_f
    move v14, v7

    .line 345
    goto :goto_10

    .line 346
    :cond_13
    invoke-static {}, Lw0/B5;->g()LS/T0;

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    iget v8, v3, LS/T0;->e:F

    .line 351
    .line 352
    iget v3, v3, LS/T0;->c:F

    .line 353
    .line 354
    add-float/2addr v8, v3

    .line 355
    sub-float/2addr v7, v8

    .line 356
    goto :goto_f

    .line 357
    :goto_10
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    move-object/from16 v16, v3

    .line 362
    .line 363
    check-cast v16, LE1/L;

    .line 364
    .line 365
    const/high16 v3, 0x4000000

    .line 366
    .line 367
    if-ne v10, v3, :cond_14

    .line 368
    .line 369
    const/4 v7, 0x1

    .line 370
    goto :goto_11

    .line 371
    :cond_14
    const/4 v7, 0x0

    .line 372
    :goto_11
    invoke-virtual {v13, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v8

    .line 376
    or-int/2addr v7, v8

    .line 377
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    move-result v8

    .line 381
    or-int/2addr v7, v8

    .line 382
    and-int/lit16 v8, v0, 0x380

    .line 383
    .line 384
    const/16 v3, 0x100

    .line 385
    .line 386
    if-ne v8, v3, :cond_15

    .line 387
    .line 388
    const/4 v3, 0x1

    .line 389
    goto :goto_12

    .line 390
    :cond_15
    const/4 v3, 0x0

    .line 391
    :goto_12
    or-int/2addr v3, v7

    .line 392
    invoke-virtual {v13, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v7

    .line 396
    or-int/2addr v3, v7

    .line 397
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    move-result v7

    .line 401
    or-int/2addr v3, v7

    .line 402
    const/high16 v7, 0x800000

    .line 403
    .line 404
    if-ne v15, v7, :cond_16

    .line 405
    .line 406
    const/4 v7, 0x1

    .line 407
    goto :goto_13

    .line 408
    :cond_16
    const/4 v7, 0x0

    .line 409
    :goto_13
    or-int/2addr v3, v7

    .line 410
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v7

    .line 414
    if-nez v3, :cond_17

    .line 415
    .line 416
    if-ne v7, v1, :cond_18

    .line 417
    .line 418
    :cond_17
    move-object v4, v2

    .line 419
    goto :goto_14

    .line 420
    :cond_18
    move-object/from16 v9, p8

    .line 421
    .line 422
    move-object v8, v4

    .line 423
    move/from16 v33, v10

    .line 424
    .line 425
    const/4 v15, 0x1

    .line 426
    move-object v4, v2

    .line 427
    move-object v10, v6

    .line 428
    goto :goto_15

    .line 429
    :goto_14
    new-instance v2, Lw0/y0;

    .line 430
    .line 431
    move/from16 v9, p6

    .line 432
    .line 433
    move-object/from16 v8, p7

    .line 434
    .line 435
    move-object/from16 v3, p8

    .line 436
    .line 437
    move-object v7, v6

    .line 438
    move/from16 v33, v10

    .line 439
    .line 440
    const/4 v15, 0x1

    .line 441
    move-object/from16 v6, p3

    .line 442
    .line 443
    move-object v10, v5

    .line 444
    move-object/from16 v5, p2

    .line 445
    .line 446
    invoke-direct/range {v2 .. v10}, Lw0/y0;-><init>(Lx0/T;Lz0/t0;Loi/l;Lx0/M;Ljava/util/Locale;Lw0/E0;ILz0/t0;)V

    .line 447
    .line 448
    .line 449
    move-object v9, v3

    .line 450
    move-object v8, v6

    .line 451
    move-object v5, v10

    .line 452
    move-object v10, v7

    .line 453
    invoke-virtual {v13, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 454
    .line 455
    .line 456
    move-object v7, v2

    .line 457
    :goto_15
    move-object/from16 v17, v7

    .line 458
    .line 459
    check-cast v17, Loi/l;

    .line 460
    .line 461
    move-object v2, v4

    .line 462
    const/4 v4, 0x0

    .line 463
    move-object v3, v5

    .line 464
    const/4 v5, 0x0

    .line 465
    move-object v6, v3

    .line 466
    const/4 v3, 0x0

    .line 467
    const/4 v7, 0x7

    .line 468
    move v15, v14

    .line 469
    move-object v14, v6

    .line 470
    move v6, v15

    .line 471
    move-object v15, v2

    .line 472
    move-object/from16 v2, p0

    .line 473
    .line 474
    invoke-static/range {v2 .. v7}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 475
    .line 476
    .line 477
    move-result-object v3

    .line 478
    invoke-virtual {v13, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result v2

    .line 482
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v4

    .line 486
    if-nez v2, :cond_19

    .line 487
    .line 488
    if-ne v4, v1, :cond_1a

    .line 489
    .line 490
    :cond_19
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/X0;

    .line 491
    .line 492
    const/4 v2, 0x1

    .line 493
    invoke-direct {v4, v15, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/X0;-><init>(Lz0/t0;I)V

    .line 494
    .line 495
    .line 496
    invoke-virtual {v13, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 497
    .line 498
    .line 499
    :cond_1a
    check-cast v4, Loi/l;

    .line 500
    .line 501
    const/4 v2, 0x0

    .line 502
    invoke-static {v3, v2, v4}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 507
    .line 508
    if-eqz v12, :cond_1b

    .line 509
    .line 510
    invoke-static {v2, v12}, LT0/D;->a(LO0/i;LT0/A;)LO0/i;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    :cond_1b
    invoke-interface {v3, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 515
    .line 516
    .line 517
    move-result-object v2

    .line 518
    new-instance v3, Lw0/A0;

    .line 519
    .line 520
    invoke-direct {v3, v15}, Lw0/A0;-><init>(Lz0/t0;)V

    .line 521
    .line 522
    .line 523
    const v4, -0x1554d7ee

    .line 524
    .line 525
    .line 526
    const/4 v5, 0x1

    .line 527
    invoke-static {v4, v5, v3, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 528
    .line 529
    .line 530
    move-result-object v20

    .line 531
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    check-cast v3, Ljava/lang/CharSequence;

    .line 536
    .line 537
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 538
    .line 539
    .line 540
    move-result v3

    .line 541
    xor-int/lit8 v21, v3, 0x1

    .line 542
    .line 543
    new-instance v3, Lw0/q1;

    .line 544
    .line 545
    invoke-direct {v3, v9}, Lw0/q1;-><init>(Lx0/T;)V

    .line 546
    .line 547
    .line 548
    new-instance v4, Lb0/T0;

    .line 549
    .line 550
    const/4 v6, 0x3

    .line 551
    const/4 v7, 0x7

    .line 552
    const/16 v15, 0x71

    .line 553
    .line 554
    const/4 v5, 0x0

    .line 555
    invoke-direct {v4, v5, v6, v7, v15}, Lb0/T0;-><init>(IIII)V

    .line 556
    .line 557
    .line 558
    const/16 v27, 0x0

    .line 559
    .line 560
    const/16 v28, 0x0

    .line 561
    .line 562
    move-object/from16 v30, v13

    .line 563
    .line 564
    move-object/from16 v13, v16

    .line 565
    .line 566
    const/16 v16, 0x0

    .line 567
    .line 568
    move-object/from16 v7, v17

    .line 569
    .line 570
    const/16 v17, 0x0

    .line 571
    .line 572
    const/16 v24, 0x0

    .line 573
    .line 574
    const/16 v25, 0x1

    .line 575
    .line 576
    const/16 v26, 0x0

    .line 577
    .line 578
    iget-object v6, v11, Lw0/F0;->y:Lw0/u5;

    .line 579
    .line 580
    const/high16 v31, 0xd80000

    .line 581
    .line 582
    move-object/from16 v18, p4

    .line 583
    .line 584
    move-object/from16 v19, p5

    .line 585
    .line 586
    move-object v15, v2

    .line 587
    move-object/from16 v22, v3

    .line 588
    .line 589
    move-object/from16 v23, v4

    .line 590
    .line 591
    move-object/from16 v29, v6

    .line 592
    .line 593
    move-object v3, v14

    .line 594
    const/4 v2, 0x1

    .line 595
    move-object v14, v7

    .line 596
    invoke-static/range {v13 .. v31}, Lw0/j3;->a(LE1/L;Loi/l;LO0/i;ZLz1/X;LH0/h;LH0/h;LH0/h;ZLE1/Z;Lb0/T0;Lb0/S0;ZIILV0/f0;Lw0/u5;Lz0/n;I)V

    .line 597
    .line 598
    .line 599
    move-object/from16 v13, v30

    .line 600
    .line 601
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 602
    .line 603
    and-int/lit8 v6, v32, 0x70

    .line 604
    .line 605
    const/16 v7, 0x20

    .line 606
    .line 607
    if-ne v6, v7, :cond_1c

    .line 608
    .line 609
    move v6, v2

    .line 610
    goto :goto_16

    .line 611
    :cond_1c
    move v6, v5

    .line 612
    :goto_16
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    move-result-object v7

    .line 616
    if-nez v6, :cond_1d

    .line 617
    .line 618
    if-ne v7, v1, :cond_1e

    .line 619
    .line 620
    :cond_1d
    new-instance v7, Lw0/B0;

    .line 621
    .line 622
    const/4 v6, 0x0

    .line 623
    invoke-direct {v7, v12, v6}, Lw0/B0;-><init>(LT0/A;Lkotlin/coroutines/Continuation;)V

    .line 624
    .line 625
    .line 626
    invoke-virtual {v13, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 627
    .line 628
    .line 629
    :cond_1e
    check-cast v7, Loi/p;

    .line 630
    .line 631
    invoke-static {v4, v7, v13}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 632
    .line 633
    .line 634
    and-int/lit8 v0, v0, 0x70

    .line 635
    .line 636
    const/16 v7, 0x20

    .line 637
    .line 638
    if-ne v0, v7, :cond_1f

    .line 639
    .line 640
    move v0, v2

    .line 641
    goto :goto_17

    .line 642
    :cond_1f
    move v0, v5

    .line 643
    :goto_17
    invoke-virtual {v13, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 644
    .line 645
    .line 646
    move-result v4

    .line 647
    or-int/2addr v0, v4

    .line 648
    move/from16 v6, v33

    .line 649
    .line 650
    const/high16 v4, 0x4000000

    .line 651
    .line 652
    if-ne v6, v4, :cond_20

    .line 653
    .line 654
    goto :goto_18

    .line 655
    :cond_20
    move v2, v5

    .line 656
    :goto_18
    or-int/2addr v0, v2

    .line 657
    invoke-virtual {v13, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 658
    .line 659
    .line 660
    move-result v2

    .line 661
    or-int/2addr v0, v2

    .line 662
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 663
    .line 664
    .line 665
    move-result v2

    .line 666
    or-int/2addr v0, v2

    .line 667
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 668
    .line 669
    .line 670
    move-result-object v2

    .line 671
    if-nez v0, :cond_22

    .line 672
    .line 673
    if-ne v2, v1, :cond_21

    .line 674
    .line 675
    goto :goto_19

    .line 676
    :cond_21
    move-object/from16 v1, p1

    .line 677
    .line 678
    goto :goto_1a

    .line 679
    :cond_22
    :goto_19
    new-instance v0, Lw0/C0;

    .line 680
    .line 681
    const/4 v6, 0x0

    .line 682
    move-object/from16 v1, p1

    .line 683
    .line 684
    move-object v5, v3

    .line 685
    move-object v2, v8

    .line 686
    move-object v3, v9

    .line 687
    move-object v4, v10

    .line 688
    invoke-direct/range {v0 .. v6}, Lw0/C0;-><init>(Ljava/lang/Long;Lx0/M;Lx0/T;Ljava/util/Locale;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 689
    .line 690
    .line 691
    invoke-virtual {v13, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 692
    .line 693
    .line 694
    move-object v2, v0

    .line 695
    :goto_1a
    check-cast v2, Loi/p;

    .line 696
    .line 697
    invoke-static {v1, v2, v13}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 698
    .line 699
    .line 700
    goto :goto_1b

    .line 701
    :cond_23
    move-object/from16 v1, p1

    .line 702
    .line 703
    move-object v13, v0

    .line 704
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 705
    .line 706
    .line 707
    :goto_1b
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 708
    .line 709
    .line 710
    move-result-object v15

    .line 711
    if-eqz v15, :cond_24

    .line 712
    .line 713
    new-instance v0, Lw0/z0;

    .line 714
    .line 715
    move-object/from16 v3, p2

    .line 716
    .line 717
    move-object/from16 v4, p3

    .line 718
    .line 719
    move-object/from16 v5, p4

    .line 720
    .line 721
    move-object/from16 v6, p5

    .line 722
    .line 723
    move/from16 v7, p6

    .line 724
    .line 725
    move-object/from16 v8, p7

    .line 726
    .line 727
    move-object/from16 v9, p8

    .line 728
    .line 729
    move-object/from16 v10, p9

    .line 730
    .line 731
    move/from16 v13, p13

    .line 732
    .line 733
    move/from16 v14, p14

    .line 734
    .line 735
    move-object v2, v1

    .line 736
    move-object/from16 v1, p0

    .line 737
    .line 738
    invoke-direct/range {v0 .. v14}, Lw0/z0;-><init>(LO0/i;Ljava/lang/Long;Loi/l;Lx0/M;LH0/h;LH0/h;ILw0/E0;Lx0/T;Ljava/util/Locale;Lw0/F0;LT0/A;II)V

    .line 739
    .line 740
    .line 741
    iput-object v0, v15, Lz0/S0;->d:Loi/p;

    .line 742
    .line 743
    :cond_24
    return-void
.end method
