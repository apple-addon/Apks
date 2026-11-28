.class public final LS/S;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LO0/c$a;->j:LO0/e$b;

    .line 2
    .line 3
    new-instance v1, LS/F$c;

    .line 4
    .line 5
    invoke-direct {v1, v0}, LS/F$c;-><init>(LO0/c$c;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, LO0/c$a;->m:LO0/e$a;

    .line 9
    .line 10
    new-instance v1, LS/F$b;

    .line 11
    .line 12
    invoke-direct {v1, v0}, LS/F$b;-><init>(LO0/e$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final a(LO0/i;LS/e$e;LS/e$m;LO0/c$c;ILS/b0;LH0/h;Lz0/n;I)V
    .locals 18
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v0, p3

    .line 8
    .line 9
    move/from16 v8, p4

    .line 10
    .line 11
    move-object/from16 v10, p5

    .line 12
    .line 13
    move-object/from16 v11, p6

    .line 14
    .line 15
    move/from16 v12, p8

    .line 16
    .line 17
    const v4, -0x749f38e1

    .line 18
    .line 19
    .line 20
    move-object/from16 v5, p7

    .line 21
    .line 22
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v13

    .line 26
    and-int/lit8 v4, v12, 0x6

    .line 27
    .line 28
    const/4 v5, 0x4

    .line 29
    if-nez v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    move v4, v5

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v4, 0x2

    .line 40
    :goto_0
    or-int/2addr v4, v12

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v4, v12

    .line 43
    :goto_1
    and-int/lit8 v6, v12, 0x30

    .line 44
    .line 45
    const/16 v7, 0x20

    .line 46
    .line 47
    if-nez v6, :cond_3

    .line 48
    .line 49
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_2

    .line 54
    .line 55
    move v6, v7

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/16 v6, 0x10

    .line 58
    .line 59
    :goto_2
    or-int/2addr v4, v6

    .line 60
    :cond_3
    and-int/lit16 v6, v12, 0x180

    .line 61
    .line 62
    if-nez v6, :cond_5

    .line 63
    .line 64
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_4

    .line 69
    .line 70
    const/16 v6, 0x100

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    const/16 v6, 0x80

    .line 74
    .line 75
    :goto_3
    or-int/2addr v4, v6

    .line 76
    :cond_5
    and-int/lit16 v6, v12, 0xc00

    .line 77
    .line 78
    if-nez v6, :cond_7

    .line 79
    .line 80
    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_6

    .line 85
    .line 86
    const/16 v6, 0x800

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_6
    const/16 v6, 0x400

    .line 90
    .line 91
    :goto_4
    or-int/2addr v4, v6

    .line 92
    :cond_7
    and-int/lit16 v6, v12, 0x6000

    .line 93
    .line 94
    const v15, 0x7fffffff

    .line 95
    .line 96
    .line 97
    if-nez v6, :cond_9

    .line 98
    .line 99
    invoke-virtual {v13, v15}, Lz0/q;->e(I)Z

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    if-eqz v6, :cond_8

    .line 104
    .line 105
    const/16 v6, 0x4000

    .line 106
    .line 107
    goto :goto_5

    .line 108
    :cond_8
    const/16 v6, 0x2000

    .line 109
    .line 110
    :goto_5
    or-int/2addr v4, v6

    .line 111
    :cond_9
    const/high16 v6, 0x30000

    .line 112
    .line 113
    and-int/2addr v6, v12

    .line 114
    if-nez v6, :cond_b

    .line 115
    .line 116
    invoke-virtual {v13, v8}, Lz0/q;->e(I)Z

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    if-eqz v6, :cond_a

    .line 121
    .line 122
    const/high16 v6, 0x20000

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_a
    const/high16 v6, 0x10000

    .line 126
    .line 127
    :goto_6
    or-int/2addr v4, v6

    .line 128
    :cond_b
    const/high16 v6, 0x180000

    .line 129
    .line 130
    and-int/2addr v6, v12

    .line 131
    const/high16 v14, 0x100000

    .line 132
    .line 133
    if-nez v6, :cond_d

    .line 134
    .line 135
    invoke-virtual {v13, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    if-eqz v6, :cond_c

    .line 140
    .line 141
    move v6, v14

    .line 142
    goto :goto_7

    .line 143
    :cond_c
    const/high16 v6, 0x80000

    .line 144
    .line 145
    :goto_7
    or-int/2addr v4, v6

    .line 146
    :cond_d
    const/high16 v6, 0xc00000

    .line 147
    .line 148
    and-int/2addr v6, v12

    .line 149
    if-nez v6, :cond_f

    .line 150
    .line 151
    invoke-virtual {v13, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    if-eqz v6, :cond_e

    .line 156
    .line 157
    const/high16 v6, 0x800000

    .line 158
    .line 159
    goto :goto_8

    .line 160
    :cond_e
    const/high16 v6, 0x400000

    .line 161
    .line 162
    :goto_8
    or-int/2addr v4, v6

    .line 163
    :cond_f
    move/from16 v16, v4

    .line 164
    .line 165
    const v4, 0x492493

    .line 166
    .line 167
    .line 168
    and-int v4, v16, v4

    .line 169
    .line 170
    const v6, 0x492492

    .line 171
    .line 172
    .line 173
    if-eq v4, v6, :cond_10

    .line 174
    .line 175
    const/4 v4, 0x1

    .line 176
    goto :goto_9

    .line 177
    :cond_10
    const/4 v4, 0x0

    .line 178
    :goto_9
    and-int/lit8 v6, v16, 0x1

    .line 179
    .line 180
    invoke-virtual {v13, v6, v4}, Lz0/q;->s(IZ)Z

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    if-eqz v4, :cond_2d

    .line 185
    .line 186
    const/high16 v4, 0x380000

    .line 187
    .line 188
    and-int v4, v16, v4

    .line 189
    .line 190
    if-ne v4, v14, :cond_11

    .line 191
    .line 192
    const/4 v6, 0x1

    .line 193
    goto :goto_a

    .line 194
    :cond_11
    const/4 v6, 0x0

    .line 195
    :goto_a
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v15

    .line 199
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 200
    .line 201
    if-nez v6, :cond_12

    .line 202
    .line 203
    if-ne v15, v14, :cond_13

    .line 204
    .line 205
    :cond_12
    new-instance v15, LS/W;

    .line 206
    .line 207
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    iget-object v6, v10, LS/T;->a:LS/T$a;

    .line 211
    .line 212
    invoke-direct {v15, v6}, LS/W;-><init>(LS/T$a;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v13, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    :cond_13
    check-cast v15, LS/W;

    .line 219
    .line 220
    shr-int/lit8 v6, v16, 0x3

    .line 221
    .line 222
    and-int/lit8 v17, v6, 0xe

    .line 223
    .line 224
    xor-int/lit8 v9, v17, 0x6

    .line 225
    .line 226
    if-le v9, v5, :cond_14

    .line 227
    .line 228
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    if-nez v9, :cond_15

    .line 233
    .line 234
    :cond_14
    and-int/lit8 v9, v6, 0x6

    .line 235
    .line 236
    if-ne v9, v5, :cond_16

    .line 237
    .line 238
    :cond_15
    const/4 v5, 0x1

    .line 239
    goto :goto_b

    .line 240
    :cond_16
    const/4 v5, 0x0

    .line 241
    :goto_b
    and-int/lit8 v9, v6, 0x70

    .line 242
    .line 243
    xor-int/lit8 v9, v9, 0x30

    .line 244
    .line 245
    if-le v9, v7, :cond_17

    .line 246
    .line 247
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v9

    .line 251
    if-nez v9, :cond_18

    .line 252
    .line 253
    :cond_17
    and-int/lit8 v9, v6, 0x30

    .line 254
    .line 255
    if-ne v9, v7, :cond_19

    .line 256
    .line 257
    :cond_18
    const/4 v7, 0x1

    .line 258
    goto :goto_c

    .line 259
    :cond_19
    const/4 v7, 0x0

    .line 260
    :goto_c
    or-int/2addr v5, v7

    .line 261
    and-int/lit16 v7, v6, 0x380

    .line 262
    .line 263
    xor-int/lit16 v7, v7, 0x180

    .line 264
    .line 265
    const/16 v9, 0x100

    .line 266
    .line 267
    if-le v7, v9, :cond_1a

    .line 268
    .line 269
    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v7

    .line 273
    if-nez v7, :cond_1b

    .line 274
    .line 275
    :cond_1a
    and-int/lit16 v7, v6, 0x180

    .line 276
    .line 277
    if-ne v7, v9, :cond_1c

    .line 278
    .line 279
    :cond_1b
    const/4 v7, 0x1

    .line 280
    goto :goto_d

    .line 281
    :cond_1c
    const/4 v7, 0x0

    .line 282
    :goto_d
    or-int/2addr v5, v7

    .line 283
    and-int/lit16 v7, v6, 0x1c00

    .line 284
    .line 285
    xor-int/lit16 v7, v7, 0xc00

    .line 286
    .line 287
    const/16 v9, 0x800

    .line 288
    .line 289
    if-le v7, v9, :cond_1d

    .line 290
    .line 291
    const v7, 0x7fffffff

    .line 292
    .line 293
    .line 294
    invoke-virtual {v13, v7}, Lz0/q;->e(I)Z

    .line 295
    .line 296
    .line 297
    move-result v7

    .line 298
    if-nez v7, :cond_1e

    .line 299
    .line 300
    :cond_1d
    and-int/lit16 v7, v6, 0xc00

    .line 301
    .line 302
    if-ne v7, v9, :cond_1f

    .line 303
    .line 304
    :cond_1e
    const/4 v7, 0x1

    .line 305
    goto :goto_e

    .line 306
    :cond_1f
    const/4 v7, 0x0

    .line 307
    :goto_e
    or-int/2addr v5, v7

    .line 308
    const v7, 0xe000

    .line 309
    .line 310
    .line 311
    and-int/2addr v7, v6

    .line 312
    xor-int/lit16 v7, v7, 0x6000

    .line 313
    .line 314
    const/16 v9, 0x4000

    .line 315
    .line 316
    if-le v7, v9, :cond_20

    .line 317
    .line 318
    invoke-virtual {v13, v8}, Lz0/q;->e(I)Z

    .line 319
    .line 320
    .line 321
    move-result v7

    .line 322
    if-nez v7, :cond_21

    .line 323
    .line 324
    :cond_20
    and-int/lit16 v6, v6, 0x6000

    .line 325
    .line 326
    if-ne v6, v9, :cond_22

    .line 327
    .line 328
    :cond_21
    const/4 v6, 0x1

    .line 329
    goto :goto_f

    .line 330
    :cond_22
    const/4 v6, 0x0

    .line 331
    :goto_f
    or-int/2addr v5, v6

    .line 332
    invoke-virtual {v13, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v6

    .line 336
    or-int/2addr v5, v6

    .line 337
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v6

    .line 341
    if-nez v5, :cond_24

    .line 342
    .line 343
    if-ne v6, v14, :cond_23

    .line 344
    .line 345
    goto :goto_10

    .line 346
    :cond_23
    move v15, v4

    .line 347
    goto :goto_11

    .line 348
    :cond_24
    :goto_10
    invoke-interface {v2}, LS/e$e;->a()F

    .line 349
    .line 350
    .line 351
    move-result v5

    .line 352
    new-instance v6, LS/F$c;

    .line 353
    .line 354
    invoke-direct {v6, v0}, LS/F$c;-><init>(LO0/c$c;)V

    .line 355
    .line 356
    .line 357
    invoke-interface {v3}, LS/e$m;->a()F

    .line 358
    .line 359
    .line 360
    move-result v7

    .line 361
    new-instance v2, LS/a0;

    .line 362
    .line 363
    move-object v9, v15

    .line 364
    move v15, v4

    .line 365
    move-object v4, v3

    .line 366
    move-object/from16 v3, p1

    .line 367
    .line 368
    invoke-direct/range {v2 .. v9}, LS/a0;-><init>(LS/e$e;LS/e$m;FLS/F$c;FILS/W;)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v13, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    move-object v6, v2

    .line 375
    :goto_11
    check-cast v6, LS/a0;

    .line 376
    .line 377
    const/high16 v2, 0x100000

    .line 378
    .line 379
    if-ne v15, v2, :cond_25

    .line 380
    .line 381
    const/4 v2, 0x1

    .line 382
    goto :goto_12

    .line 383
    :cond_25
    const/4 v2, 0x0

    .line 384
    :goto_12
    const/high16 v3, 0x1c00000

    .line 385
    .line 386
    and-int v3, v16, v3

    .line 387
    .line 388
    const/high16 v4, 0x800000

    .line 389
    .line 390
    if-ne v3, v4, :cond_26

    .line 391
    .line 392
    const/4 v3, 0x1

    .line 393
    goto :goto_13

    .line 394
    :cond_26
    const/4 v3, 0x0

    .line 395
    :goto_13
    or-int/2addr v2, v3

    .line 396
    const/high16 v3, 0x70000

    .line 397
    .line 398
    and-int v3, v16, v3

    .line 399
    .line 400
    const/high16 v4, 0x20000

    .line 401
    .line 402
    if-ne v3, v4, :cond_27

    .line 403
    .line 404
    const/4 v3, 0x1

    .line 405
    goto :goto_14

    .line 406
    :cond_27
    const/4 v3, 0x0

    .line 407
    :goto_14
    or-int/2addr v2, v3

    .line 408
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v3

    .line 412
    if-nez v2, :cond_28

    .line 413
    .line 414
    if-ne v3, v14, :cond_29

    .line 415
    .line 416
    :cond_28
    new-instance v3, Ljava/util/ArrayList;

    .line 417
    .line 418
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 419
    .line 420
    .line 421
    new-instance v2, LS/O;

    .line 422
    .line 423
    const/4 v4, 0x0

    .line 424
    invoke-direct {v2, v11, v4}, LS/O;-><init>(Ljava/lang/Object;I)V

    .line 425
    .line 426
    .line 427
    new-instance v4, LH0/h;

    .line 428
    .line 429
    const v5, -0x471afb91

    .line 430
    .line 431
    .line 432
    const/4 v7, 0x1

    .line 433
    invoke-direct {v4, v5, v2, v7}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 437
    .line 438
    .line 439
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 440
    .line 441
    .line 442
    sget-object v2, LS/T$b;->a:[I

    .line 443
    .line 444
    iget-object v4, v10, LS/T;->a:LS/T$a;

    .line 445
    .line 446
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 447
    .line 448
    .line 449
    move-result v4

    .line 450
    aget v2, v2, v4

    .line 451
    .line 452
    invoke-virtual {v13, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    :cond_29
    check-cast v3, Ljava/util/List;

    .line 456
    .line 457
    new-instance v2, Lm1/J;

    .line 458
    .line 459
    invoke-direct {v2, v3}, Lm1/J;-><init>(Ljava/util/List;)V

    .line 460
    .line 461
    .line 462
    new-instance v3, LH0/h;

    .line 463
    .line 464
    const v4, 0x4bcece3c    # 2.7106424E7f

    .line 465
    .line 466
    .line 467
    const/4 v7, 0x1

    .line 468
    invoke-direct {v3, v4, v2, v7}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v13, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 472
    .line 473
    .line 474
    move-result v2

    .line 475
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v4

    .line 479
    if-nez v2, :cond_2a

    .line 480
    .line 481
    if-ne v4, v14, :cond_2b

    .line 482
    .line 483
    :cond_2a
    new-instance v4, Lm1/j0;

    .line 484
    .line 485
    invoke-direct {v4, v6}, Lm1/j0;-><init>(LS/a0;)V

    .line 486
    .line 487
    .line 488
    invoke-virtual {v13, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 489
    .line 490
    .line 491
    :cond_2b
    check-cast v4, Lm1/a0;

    .line 492
    .line 493
    iget-wide v5, v13, Lz0/q;->T:J

    .line 494
    .line 495
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 496
    .line 497
    .line 498
    move-result v2

    .line 499
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 500
    .line 501
    .line 502
    move-result-object v5

    .line 503
    invoke-static {v1, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 504
    .line 505
    .line 506
    move-result-object v6

    .line 507
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 508
    .line 509
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 510
    .line 511
    .line 512
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 513
    .line 514
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 515
    .line 516
    .line 517
    iget-boolean v8, v13, Lz0/q;->S:Z

    .line 518
    .line 519
    if-eqz v8, :cond_2c

    .line 520
    .line 521
    invoke-virtual {v13, v7}, Lz0/q;->H(Loi/a;)V

    .line 522
    .line 523
    .line 524
    goto :goto_15

    .line 525
    :cond_2c
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 526
    .line 527
    .line 528
    :goto_15
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 529
    .line 530
    invoke-static {v4, v7, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 531
    .line 532
    .line 533
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 534
    .line 535
    invoke-static {v5, v4, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 536
    .line 537
    .line 538
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 539
    .line 540
    .line 541
    move-result-object v2

    .line 542
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 543
    .line 544
    invoke-static {v13, v2, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 545
    .line 546
    .line 547
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 548
    .line 549
    invoke-static {v13, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 550
    .line 551
    .line 552
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 553
    .line 554
    invoke-static {v6, v2, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 555
    .line 556
    .line 557
    const/4 v2, 0x0

    .line 558
    const/4 v7, 0x1

    .line 559
    invoke-static {v2, v3, v13, v7}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 560
    .line 561
    .line 562
    goto :goto_16

    .line 563
    :cond_2d
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 564
    .line 565
    .line 566
    :goto_16
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 567
    .line 568
    .line 569
    move-result-object v9

    .line 570
    if-eqz v9, :cond_2e

    .line 571
    .line 572
    new-instance v0, LS/P;

    .line 573
    .line 574
    move-object/from16 v2, p1

    .line 575
    .line 576
    move-object/from16 v3, p2

    .line 577
    .line 578
    move-object/from16 v4, p3

    .line 579
    .line 580
    move/from16 v5, p4

    .line 581
    .line 582
    move-object v6, v10

    .line 583
    move-object v7, v11

    .line 584
    move v8, v12

    .line 585
    invoke-direct/range {v0 .. v8}, LS/P;-><init>(LO0/i;LS/e$e;LS/e$m;LO0/c$c;ILS/b0;LH0/h;I)V

    .line 586
    .line 587
    .line 588
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 589
    .line 590
    :cond_2e
    return-void
.end method

.method public static final b(LO0/i;LS/e$e;LS/e$m;LO0/e$b;IILH0/h;Lz0/n;II)V
    .locals 19

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const v0, -0x4dacdb7f

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p7

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    and-int/lit8 v1, p9, 0x1

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    or-int/lit8 v2, v8, 0x6

    .line 17
    .line 18
    move v3, v2

    .line 19
    move-object/from16 v2, p0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 23
    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    move-object/from16 v2, p0

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v8

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v2, p0

    .line 40
    .line 41
    move v3, v8

    .line 42
    :goto_1
    and-int/lit8 v4, p9, 0x2

    .line 43
    .line 44
    if-eqz v4, :cond_4

    .line 45
    .line 46
    or-int/lit8 v3, v3, 0x30

    .line 47
    .line 48
    :cond_3
    move-object/from16 v5, p1

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_4
    and-int/lit8 v5, v8, 0x30

    .line 52
    .line 53
    if-nez v5, :cond_3

    .line 54
    .line 55
    move-object/from16 v5, p1

    .line 56
    .line 57
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-eqz v6, :cond_5

    .line 62
    .line 63
    const/16 v6, 0x20

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_5
    const/16 v6, 0x10

    .line 67
    .line 68
    :goto_2
    or-int/2addr v3, v6

    .line 69
    :goto_3
    and-int/lit8 v6, p9, 0x4

    .line 70
    .line 71
    if-eqz v6, :cond_7

    .line 72
    .line 73
    or-int/lit16 v3, v3, 0x180

    .line 74
    .line 75
    :cond_6
    move-object/from16 v7, p2

    .line 76
    .line 77
    goto :goto_5

    .line 78
    :cond_7
    and-int/lit16 v7, v8, 0x180

    .line 79
    .line 80
    if-nez v7, :cond_6

    .line 81
    .line 82
    move-object/from16 v7, p2

    .line 83
    .line 84
    invoke-virtual {v0, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v9

    .line 88
    if-eqz v9, :cond_8

    .line 89
    .line 90
    const/16 v9, 0x100

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_8
    const/16 v9, 0x80

    .line 94
    .line 95
    :goto_4
    or-int/2addr v3, v9

    .line 96
    :goto_5
    and-int/lit8 v9, p9, 0x8

    .line 97
    .line 98
    if-eqz v9, :cond_a

    .line 99
    .line 100
    or-int/lit16 v3, v3, 0xc00

    .line 101
    .line 102
    :cond_9
    move-object/from16 v10, p3

    .line 103
    .line 104
    goto :goto_7

    .line 105
    :cond_a
    and-int/lit16 v10, v8, 0xc00

    .line 106
    .line 107
    if-nez v10, :cond_9

    .line 108
    .line 109
    move-object/from16 v10, p3

    .line 110
    .line 111
    invoke-virtual {v0, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v11

    .line 115
    if-eqz v11, :cond_b

    .line 116
    .line 117
    const/16 v11, 0x800

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_b
    const/16 v11, 0x400

    .line 121
    .line 122
    :goto_6
    or-int/2addr v3, v11

    .line 123
    :goto_7
    or-int/lit16 v11, v3, 0x6000

    .line 124
    .line 125
    and-int/lit8 v12, p9, 0x20

    .line 126
    .line 127
    if-eqz v12, :cond_d

    .line 128
    .line 129
    const v11, 0x36000

    .line 130
    .line 131
    .line 132
    or-int/2addr v11, v3

    .line 133
    :cond_c
    move/from16 v3, p5

    .line 134
    .line 135
    goto :goto_9

    .line 136
    :cond_d
    const/high16 v3, 0x30000

    .line 137
    .line 138
    and-int/2addr v3, v8

    .line 139
    if-nez v3, :cond_c

    .line 140
    .line 141
    move/from16 v3, p5

    .line 142
    .line 143
    invoke-virtual {v0, v3}, Lz0/q;->e(I)Z

    .line 144
    .line 145
    .line 146
    move-result v13

    .line 147
    if-eqz v13, :cond_e

    .line 148
    .line 149
    const/high16 v13, 0x20000

    .line 150
    .line 151
    goto :goto_8

    .line 152
    :cond_e
    const/high16 v13, 0x10000

    .line 153
    .line 154
    :goto_8
    or-int/2addr v11, v13

    .line 155
    :goto_9
    const/high16 v13, 0x180000

    .line 156
    .line 157
    and-int v14, v8, v13

    .line 158
    .line 159
    move-object/from16 v15, p6

    .line 160
    .line 161
    if-nez v14, :cond_10

    .line 162
    .line 163
    invoke-virtual {v0, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v14

    .line 167
    if-eqz v14, :cond_f

    .line 168
    .line 169
    const/high16 v14, 0x100000

    .line 170
    .line 171
    goto :goto_a

    .line 172
    :cond_f
    const/high16 v14, 0x80000

    .line 173
    .line 174
    :goto_a
    or-int/2addr v11, v14

    .line 175
    :cond_10
    const v14, 0x92493

    .line 176
    .line 177
    .line 178
    and-int/2addr v14, v11

    .line 179
    move/from16 p7, v13

    .line 180
    .line 181
    const v13, 0x92492

    .line 182
    .line 183
    .line 184
    if-eq v14, v13, :cond_11

    .line 185
    .line 186
    const/4 v13, 0x1

    .line 187
    goto :goto_b

    .line 188
    :cond_11
    const/4 v13, 0x0

    .line 189
    :goto_b
    and-int/lit8 v14, v11, 0x1

    .line 190
    .line 191
    invoke-virtual {v0, v14, v13}, Lz0/q;->s(IZ)Z

    .line 192
    .line 193
    .line 194
    move-result v13

    .line 195
    if-eqz v13, :cond_17

    .line 196
    .line 197
    if-eqz v1, :cond_12

    .line 198
    .line 199
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 200
    .line 201
    move/from16 v18, v9

    .line 202
    .line 203
    move-object v9, v1

    .line 204
    move/from16 v1, v18

    .line 205
    .line 206
    goto :goto_c

    .line 207
    :cond_12
    move v1, v9

    .line 208
    move-object v9, v2

    .line 209
    :goto_c
    if-eqz v4, :cond_13

    .line 210
    .line 211
    sget-object v2, LS/e;->a:LS/e$k;

    .line 212
    .line 213
    move-object v10, v2

    .line 214
    goto :goto_d

    .line 215
    :cond_13
    move-object v10, v5

    .line 216
    :goto_d
    if-eqz v6, :cond_14

    .line 217
    .line 218
    sget-object v2, LS/e;->c:LS/e$l;

    .line 219
    .line 220
    move-object v7, v2

    .line 221
    :cond_14
    if-eqz v1, :cond_15

    .line 222
    .line 223
    sget-object v1, LO0/c$a;->j:LO0/e$b;

    .line 224
    .line 225
    move/from16 v18, v12

    .line 226
    .line 227
    move-object v12, v1

    .line 228
    move/from16 v1, v18

    .line 229
    .line 230
    goto :goto_e

    .line 231
    :cond_15
    move v1, v12

    .line 232
    move-object/from16 v12, p3

    .line 233
    .line 234
    :goto_e
    const v2, 0x7fffffff

    .line 235
    .line 236
    .line 237
    if-eqz v1, :cond_16

    .line 238
    .line 239
    move v13, v2

    .line 240
    goto :goto_f

    .line 241
    :cond_16
    move v13, v3

    .line 242
    :goto_f
    sget-object v14, LS/b0;->b:LS/b0;

    .line 243
    .line 244
    and-int/lit8 v1, v11, 0xe

    .line 245
    .line 246
    or-int v1, v1, p7

    .line 247
    .line 248
    and-int/lit8 v3, v11, 0x70

    .line 249
    .line 250
    or-int/2addr v1, v3

    .line 251
    and-int/lit16 v3, v11, 0x380

    .line 252
    .line 253
    or-int/2addr v1, v3

    .line 254
    and-int/lit16 v3, v11, 0x1c00

    .line 255
    .line 256
    or-int/2addr v1, v3

    .line 257
    const v3, 0xe000

    .line 258
    .line 259
    .line 260
    and-int/2addr v3, v11

    .line 261
    or-int/2addr v1, v3

    .line 262
    const/high16 v3, 0x70000

    .line 263
    .line 264
    and-int/2addr v3, v11

    .line 265
    or-int/2addr v1, v3

    .line 266
    shl-int/lit8 v3, v11, 0x3

    .line 267
    .line 268
    const/high16 v4, 0x1c00000

    .line 269
    .line 270
    and-int/2addr v3, v4

    .line 271
    or-int v17, v1, v3

    .line 272
    .line 273
    move-object/from16 v16, v0

    .line 274
    .line 275
    move-object v11, v7

    .line 276
    invoke-static/range {v9 .. v17}, LS/S;->a(LO0/i;LS/e$e;LS/e$m;LO0/c$c;ILS/b0;LH0/h;Lz0/n;I)V

    .line 277
    .line 278
    .line 279
    move v5, v2

    .line 280
    move-object v1, v9

    .line 281
    move-object v2, v10

    .line 282
    move-object v3, v11

    .line 283
    move-object v4, v12

    .line 284
    move v6, v13

    .line 285
    goto :goto_10

    .line 286
    :cond_17
    move-object/from16 v16, v0

    .line 287
    .line 288
    invoke-virtual/range {v16 .. v16}, Lz0/q;->I()V

    .line 289
    .line 290
    .line 291
    move-object/from16 v4, p3

    .line 292
    .line 293
    move-object v1, v2

    .line 294
    move v6, v3

    .line 295
    move-object v2, v5

    .line 296
    move-object v3, v7

    .line 297
    move/from16 v5, p4

    .line 298
    .line 299
    :goto_10
    invoke-virtual/range {v16 .. v16}, Lz0/q;->a0()Lz0/S0;

    .line 300
    .line 301
    .line 302
    move-result-object v10

    .line 303
    if-eqz v10, :cond_18

    .line 304
    .line 305
    new-instance v0, LS/N;

    .line 306
    .line 307
    move-object/from16 v7, p6

    .line 308
    .line 309
    move/from16 v9, p9

    .line 310
    .line 311
    invoke-direct/range {v0 .. v9}, LS/N;-><init>(LO0/i;LS/e$e;LS/e$m;LO0/e$b;IILH0/h;II)V

    .line 312
    .line 313
    .line 314
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 315
    .line 316
    :cond_18
    return-void
.end method

.method public static final c(Lm1/Z;LS/a0;JLoi/l;)V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/library3/X0;->d(Lm1/u;)LS/X0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/library3/X0;->e(LS/X0;)F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    cmpg-float v0, v0, v1

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/library3/X0;->d(Lm1/u;)LS/X0;

    .line 15
    .line 16
    .line 17
    invoke-interface {p0, p2, p3}, Lm1/Z;->z(J)Lm1/y0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-interface {p4, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, p0}, LS/Y;->d(Lm1/y0;)I

    .line 25
    .line 26
    .line 27
    invoke-interface {p1, p0}, LS/Y;->a(Lm1/y0;)I

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    const p1, 0x7fffffff

    .line 32
    .line 33
    .line 34
    invoke-interface {p0, p1}, Lm1/u;->v(I)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-interface {p0, p1}, Lm1/u;->o(I)I

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public static final d(Ljava/util/Iterator;LD0/n;)Lm1/Z;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Iterator<",
            "+",
            "Lm1/Z;",
            ">;",
            "LD0/n;",
            ")",
            "Lm1/Z;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    instance-of v1, p0, LS/E;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lm1/Z;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    throw v0
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    :catch_0
    return-object v0
.end method
