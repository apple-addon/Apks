.class public final LSb/B4;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(IZFLjava/util/List;Ljava/util/List;ILoi/l;LSb/n4;LH0/h;Lz0/n;I)V
    .locals 32

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move/from16 v6, p5

    .line 12
    .line 13
    move-object/from16 v7, p6

    .line 14
    .line 15
    move-object/from16 v9, p8

    .line 16
    .line 17
    move/from16 v10, p10

    .line 18
    .line 19
    const/4 v11, 0x1

    .line 20
    const-string v12, "onDraggedOut"

    .line 21
    .line 22
    invoke-static {v7, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const v12, -0x7d896cd2

    .line 26
    .line 27
    .line 28
    move-object/from16 v13, p9

    .line 29
    .line 30
    invoke-interface {v13, v12}, Lz0/n;->i(I)Lz0/q;

    .line 31
    .line 32
    .line 33
    move-result-object v12

    .line 34
    and-int/lit8 v13, v10, 0x6

    .line 35
    .line 36
    if-nez v13, :cond_1

    .line 37
    .line 38
    invoke-virtual {v12, v1}, Lz0/q;->e(I)Z

    .line 39
    .line 40
    .line 41
    move-result v13

    .line 42
    if-eqz v13, :cond_0

    .line 43
    .line 44
    const/4 v13, 0x4

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/4 v13, 0x2

    .line 47
    :goto_0
    or-int/2addr v13, v10

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move v13, v10

    .line 50
    :goto_1
    and-int/lit8 v14, v10, 0x30

    .line 51
    .line 52
    if-nez v14, :cond_3

    .line 53
    .line 54
    invoke-virtual {v12, v2}, Lz0/q;->c(Z)Z

    .line 55
    .line 56
    .line 57
    move-result v14

    .line 58
    if-eqz v14, :cond_2

    .line 59
    .line 60
    const/16 v14, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    const/16 v14, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v13, v14

    .line 66
    :cond_3
    and-int/lit16 v14, v10, 0x180

    .line 67
    .line 68
    if-nez v14, :cond_5

    .line 69
    .line 70
    invoke-virtual {v12, v3}, Lz0/q;->d(F)Z

    .line 71
    .line 72
    .line 73
    move-result v14

    .line 74
    if-eqz v14, :cond_4

    .line 75
    .line 76
    const/16 v14, 0x100

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    const/16 v14, 0x80

    .line 80
    .line 81
    :goto_3
    or-int/2addr v13, v14

    .line 82
    :cond_5
    and-int/lit16 v14, v10, 0xc00

    .line 83
    .line 84
    if-nez v14, :cond_7

    .line 85
    .line 86
    invoke-virtual {v12, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v14

    .line 90
    if-eqz v14, :cond_6

    .line 91
    .line 92
    const/16 v14, 0x800

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_6
    const/16 v14, 0x400

    .line 96
    .line 97
    :goto_4
    or-int/2addr v13, v14

    .line 98
    :cond_7
    and-int/lit16 v14, v10, 0x6000

    .line 99
    .line 100
    if-nez v14, :cond_9

    .line 101
    .line 102
    invoke-virtual {v12, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v14

    .line 106
    if-eqz v14, :cond_8

    .line 107
    .line 108
    const/16 v14, 0x4000

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_8
    const/16 v14, 0x2000

    .line 112
    .line 113
    :goto_5
    or-int/2addr v13, v14

    .line 114
    :cond_9
    const/high16 v14, 0x30000

    .line 115
    .line 116
    and-int/2addr v14, v10

    .line 117
    if-nez v14, :cond_b

    .line 118
    .line 119
    invoke-virtual {v12, v6}, Lz0/q;->e(I)Z

    .line 120
    .line 121
    .line 122
    move-result v14

    .line 123
    if-eqz v14, :cond_a

    .line 124
    .line 125
    const/high16 v14, 0x20000

    .line 126
    .line 127
    goto :goto_6

    .line 128
    :cond_a
    const/high16 v14, 0x10000

    .line 129
    .line 130
    :goto_6
    or-int/2addr v13, v14

    .line 131
    :cond_b
    const/high16 v14, 0x180000

    .line 132
    .line 133
    and-int/2addr v14, v10

    .line 134
    if-nez v14, :cond_d

    .line 135
    .line 136
    invoke-virtual {v12, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v14

    .line 140
    if-eqz v14, :cond_c

    .line 141
    .line 142
    const/high16 v14, 0x100000

    .line 143
    .line 144
    goto :goto_7

    .line 145
    :cond_c
    const/high16 v14, 0x80000

    .line 146
    .line 147
    :goto_7
    or-int/2addr v13, v14

    .line 148
    :cond_d
    const/high16 v14, 0xc00000

    .line 149
    .line 150
    and-int/2addr v14, v10

    .line 151
    if-nez v14, :cond_e

    .line 152
    .line 153
    const/high16 v14, 0x400000

    .line 154
    .line 155
    or-int/2addr v13, v14

    .line 156
    :cond_e
    const/high16 v14, 0x6000000

    .line 157
    .line 158
    and-int/2addr v14, v10

    .line 159
    if-nez v14, :cond_10

    .line 160
    .line 161
    invoke-virtual {v12, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v14

    .line 165
    if-eqz v14, :cond_f

    .line 166
    .line 167
    const/high16 v14, 0x4000000

    .line 168
    .line 169
    goto :goto_8

    .line 170
    :cond_f
    const/high16 v14, 0x2000000

    .line 171
    .line 172
    :goto_8
    or-int/2addr v13, v14

    .line 173
    :cond_10
    const v14, 0x2492493

    .line 174
    .line 175
    .line 176
    and-int/2addr v14, v13

    .line 177
    const v15, 0x2492492

    .line 178
    .line 179
    .line 180
    if-ne v14, v15, :cond_12

    .line 181
    .line 182
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 183
    .line 184
    .line 185
    move-result v14

    .line 186
    if-nez v14, :cond_11

    .line 187
    .line 188
    goto :goto_9

    .line 189
    :cond_11
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 190
    .line 191
    .line 192
    move-object/from16 v8, p7

    .line 193
    .line 194
    move-object v4, v12

    .line 195
    goto/16 :goto_1f

    .line 196
    .line 197
    :cond_12
    :goto_9
    invoke-virtual {v12}, Lz0/q;->z0()V

    .line 198
    .line 199
    .line 200
    and-int/lit8 v14, v10, 0x1

    .line 201
    .line 202
    const v15, -0x1c00001

    .line 203
    .line 204
    .line 205
    move/from16 p9, v14

    .line 206
    .line 207
    const/4 v14, 0x0

    .line 208
    if-eqz p9, :cond_13

    .line 209
    .line 210
    invoke-virtual {v12}, Lz0/q;->g0()Z

    .line 211
    .line 212
    .line 213
    move-result v16

    .line 214
    if-eqz v16, :cond_14

    .line 215
    .line 216
    :cond_13
    move/from16 p9, v15

    .line 217
    .line 218
    goto :goto_a

    .line 219
    :cond_14
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 220
    .line 221
    .line 222
    and-int/2addr v13, v15

    .line 223
    move v15, v13

    .line 224
    move-object/from16 v13, p7

    .line 225
    .line 226
    goto :goto_b

    .line 227
    :goto_a
    new-instance v15, LSb/n4;

    .line 228
    .line 229
    invoke-direct {v15, v14}, LSb/n4;-><init>(I)V

    .line 230
    .line 231
    .line 232
    and-int v13, v13, p9

    .line 233
    .line 234
    move-object/from16 v31, v15

    .line 235
    .line 236
    move v15, v13

    .line 237
    move-object/from16 v13, v31

    .line 238
    .line 239
    :goto_b
    invoke-virtual {v12}, Lz0/q;->Z()V

    .line 240
    .line 241
    .line 242
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 243
    .line 244
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    check-cast v0, LO1/c;

    .line 249
    .line 250
    invoke-static {v12}, LH/e1;->a(Lz0/n;)LI/y;

    .line 251
    .line 252
    .line 253
    move-result-object v8

    .line 254
    const v11, 0x5ceeabaa

    .line 255
    .line 256
    .line 257
    invoke-virtual {v12, v11}, Lz0/q;->P(I)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v12, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v11

    .line 264
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v14

    .line 268
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 269
    .line 270
    if-nez v11, :cond_16

    .line 271
    .line 272
    if-ne v14, v2, :cond_15

    .line 273
    .line 274
    goto :goto_c

    .line 275
    :cond_15
    move/from16 v16, v15

    .line 276
    .line 277
    goto :goto_d

    .line 278
    :cond_16
    :goto_c
    invoke-interface {v0, v3}, LO1/c;->A1(F)F

    .line 279
    .line 280
    .line 281
    move-result v11

    .line 282
    sget-object v14, LSb/C4;->Neutral:LSb/C4;

    .line 283
    .line 284
    new-instance v4, LB1/b;

    .line 285
    .line 286
    invoke-direct {v4}, LB1/b;-><init>()V

    .line 287
    .line 288
    .line 289
    sget-object v5, LSb/C4;->Start:LSb/C4;

    .line 290
    .line 291
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    .line 292
    .line 293
    .line 294
    move-result v10

    .line 295
    int-to-float v10, v10

    .line 296
    mul-float/2addr v10, v11

    .line 297
    invoke-virtual {v4, v5, v10}, LB1/b;->e(LSb/C4;F)V

    .line 298
    .line 299
    .line 300
    const/4 v5, 0x0

    .line 301
    invoke-virtual {v4, v14, v5}, LB1/b;->e(LSb/C4;F)V

    .line 302
    .line 303
    .line 304
    sget-object v5, LSb/C4;->End:LSb/C4;

    .line 305
    .line 306
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    .line 307
    .line 308
    .line 309
    move-result v10

    .line 310
    int-to-float v10, v10

    .line 311
    mul-float/2addr v11, v10

    .line 312
    neg-float v10, v11

    .line 313
    invoke-virtual {v4, v5, v10}, LB1/b;->e(LSb/C4;F)V

    .line 314
    .line 315
    .line 316
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 317
    .line 318
    new-instance v5, LO/z;

    .line 319
    .line 320
    iget-object v10, v4, LB1/b;->a:Ljava/lang/Object;

    .line 321
    .line 322
    check-cast v10, Ljava/util/ArrayList;

    .line 323
    .line 324
    iget-object v4, v4, LB1/b;->b:Ljava/lang/Object;

    .line 325
    .line 326
    check-cast v4, [F

    .line 327
    .line 328
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 329
    .line 330
    .line 331
    move-result v11

    .line 332
    move/from16 v16, v15

    .line 333
    .line 334
    const-string v15, "<this>"

    .line 335
    .line 336
    invoke-static {v4, v15}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    array-length v15, v4

    .line 340
    invoke-static {v11, v15}, Lla/f0;->o(II)V

    .line 341
    .line 342
    .line 343
    const/4 v15, 0x0

    .line 344
    invoke-static {v4, v15, v11}, Ljava/util/Arrays;->copyOfRange([FII)[F

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    const-string v11, "copyOfRange(...)"

    .line 349
    .line 350
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    invoke-direct {v5, v10, v4}, LO/z;-><init>(Ljava/util/List;[F)V

    .line 354
    .line 355
    .line 356
    new-instance v4, LSb/k0;

    .line 357
    .line 358
    const/4 v10, 0x1

    .line 359
    invoke-direct {v4, v13, v10}, LSb/k0;-><init>(Ljava/lang/Object;I)V

    .line 360
    .line 361
    .line 362
    new-instance v11, LSb/o4;

    .line 363
    .line 364
    invoke-direct {v11, v0, v3, v13}, LSb/o4;-><init>(LO1/c;FLSb/n4;)V

    .line 365
    .line 366
    .line 367
    const/4 v0, 0x7

    .line 368
    const/4 v10, 0x0

    .line 369
    invoke-static {v15, v15, v10, v0}, LI/m;->f(IILI/B;I)LI/R0;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    new-instance v0, LE7/b;

    .line 374
    .line 375
    const/4 v10, 0x1

    .line 376
    invoke-direct {v0, v10}, LE7/b;-><init>(I)V

    .line 377
    .line 378
    .line 379
    new-instance v10, LO/p;

    .line 380
    .line 381
    invoke-direct {v10, v14, v5, v0}, LO/p;-><init>(LSb/C4;LO/z;LE7/b;)V

    .line 382
    .line 383
    .line 384
    iput-object v4, v10, LO/p;->b:LSb/k0;

    .line 385
    .line 386
    iput-object v11, v10, LO/p;->c:LSb/o4;

    .line 387
    .line 388
    iput-object v3, v10, LO/p;->d:LI/R0;

    .line 389
    .line 390
    iput-object v8, v10, LO/p;->e:LI/y;

    .line 391
    .line 392
    invoke-virtual {v12, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    move-object v14, v10

    .line 396
    :goto_d
    move-object v0, v14

    .line 397
    check-cast v0, LO/p;

    .line 398
    .line 399
    const v3, 0x5cef0962

    .line 400
    .line 401
    .line 402
    const/4 v15, 0x0

    .line 403
    invoke-static {v3, v12, v15}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v3

    .line 407
    if-ne v3, v2, :cond_17

    .line 408
    .line 409
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 410
    .line 411
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 412
    .line 413
    .line 414
    move-result-object v3

    .line 415
    invoke-virtual {v12, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 416
    .line 417
    .line 418
    :cond_17
    check-cast v3, Lz0/t0;

    .line 419
    .line 420
    const v4, 0x5cef26e2

    .line 421
    .line 422
    .line 423
    invoke-static {v4, v12, v15}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v4

    .line 427
    if-ne v4, v2, :cond_18

    .line 428
    .line 429
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 430
    .line 431
    invoke-static {v4}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 432
    .line 433
    .line 434
    move-result-object v4

    .line 435
    invoke-virtual {v12, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 436
    .line 437
    .line 438
    :cond_18
    check-cast v4, Lz0/t0;

    .line 439
    .line 440
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v5

    .line 447
    if-ne v5, v2, :cond_19

    .line 448
    .line 449
    sget-object v5, Lz0/V;->a:Lz0/S;

    .line 450
    .line 451
    invoke-virtual {v12}, Lz0/q;->p()Lei/e;

    .line 452
    .line 453
    .line 454
    move-result-object v5

    .line 455
    invoke-static {v5, v12}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 456
    .line 457
    .line 458
    move-result-object v5

    .line 459
    :cond_19
    check-cast v5, LNj/G;

    .line 460
    .line 461
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v8

    .line 465
    check-cast v8, Ljava/lang/Boolean;

    .line 466
    .line 467
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 468
    .line 469
    .line 470
    move-result v8

    .line 471
    if-nez v8, :cond_1a

    .line 472
    .line 473
    const/4 v8, -0x1

    .line 474
    if-eq v6, v8, :cond_1a

    .line 475
    .line 476
    if-eq v6, v1, :cond_1a

    .line 477
    .line 478
    iget-object v8, v0, LO/p;->h:Lz0/C0;

    .line 479
    .line 480
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v8

    .line 484
    sget-object v10, LSb/C4;->Neutral:LSb/C4;

    .line 485
    .line 486
    if-eq v8, v10, :cond_1a

    .line 487
    .line 488
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v8

    .line 492
    check-cast v8, Ljava/lang/Boolean;

    .line 493
    .line 494
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 495
    .line 496
    .line 497
    move-result v8

    .line 498
    if-eqz v8, :cond_1a

    .line 499
    .line 500
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 501
    .line 502
    invoke-interface {v3, v8}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 503
    .line 504
    .line 505
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 506
    .line 507
    invoke-interface {v4, v8}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 508
    .line 509
    .line 510
    goto :goto_e

    .line 511
    :cond_1a
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v8

    .line 515
    check-cast v8, Ljava/lang/Boolean;

    .line 516
    .line 517
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 518
    .line 519
    .line 520
    move-result v8

    .line 521
    if-nez v8, :cond_1b

    .line 522
    .line 523
    iget-object v8, v0, LO/p;->h:Lz0/C0;

    .line 524
    .line 525
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    move-result-object v8

    .line 529
    sget-object v10, LSb/C4;->Neutral:LSb/C4;

    .line 530
    .line 531
    if-eq v8, v10, :cond_1b

    .line 532
    .line 533
    if-eq v6, v1, :cond_1b

    .line 534
    .line 535
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v8

    .line 539
    check-cast v8, Ljava/lang/Boolean;

    .line 540
    .line 541
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 542
    .line 543
    .line 544
    move-result v8

    .line 545
    if-nez v8, :cond_1b

    .line 546
    .line 547
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 548
    .line 549
    invoke-interface {v3, v8}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 550
    .line 551
    .line 552
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 553
    .line 554
    .line 555
    move-result-object v8

    .line 556
    invoke-interface {v7, v8}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    :cond_1b
    :goto_e
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 560
    .line 561
    .line 562
    move-result-object v8

    .line 563
    check-cast v8, Ljava/lang/Boolean;

    .line 564
    .line 565
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 566
    .line 567
    .line 568
    const v10, 0x5cef86ad

    .line 569
    .line 570
    .line 571
    invoke-virtual {v12, v10}, Lz0/q;->P(I)V

    .line 572
    .line 573
    .line 574
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 575
    .line 576
    .line 577
    move-result v10

    .line 578
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v11

    .line 582
    if-nez v10, :cond_1c

    .line 583
    .line 584
    if-ne v11, v2, :cond_1d

    .line 585
    .line 586
    :cond_1c
    new-instance v11, LSb/q4;

    .line 587
    .line 588
    const/4 v10, 0x0

    .line 589
    invoke-direct {v11, v0, v3, v4, v10}, LSb/q4;-><init>(LO/p;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v12, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 593
    .line 594
    .line 595
    :cond_1d
    check-cast v11, Loi/p;

    .line 596
    .line 597
    const/4 v15, 0x0

    .line 598
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 599
    .line 600
    .line 601
    invoke-static {v8, v11, v12}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 602
    .line 603
    .line 604
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 605
    .line 606
    const/high16 v4, 0x3f800000    # 1.0f

    .line 607
    .line 608
    invoke-static {v3, v4}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 609
    .line 610
    .line 611
    move-result-object v8

    .line 612
    if-nez p1, :cond_1e

    .line 613
    .line 614
    sget-object v10, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 615
    .line 616
    new-instance v11, LSb/A4;

    .line 617
    .line 618
    invoke-direct {v11, v0, v5, v13}, LSb/A4;-><init>(LO/p;LNj/G;LSb/n4;)V

    .line 619
    .line 620
    .line 621
    invoke-static {v8, v10, v11}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 622
    .line 623
    .line 624
    move-result-object v8

    .line 625
    :cond_1e
    sget-object v10, LO0/c$a;->a:LO0/e;

    .line 626
    .line 627
    const/4 v15, 0x0

    .line 628
    invoke-static {v10, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 629
    .line 630
    .line 631
    move-result-object v11

    .line 632
    iget-wide v14, v12, Lz0/q;->T:J

    .line 633
    .line 634
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 635
    .line 636
    .line 637
    move-result v14

    .line 638
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 639
    .line 640
    .line 641
    move-result-object v15

    .line 642
    invoke-static {v8, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 643
    .line 644
    .line 645
    move-result-object v8

    .line 646
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 647
    .line 648
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 649
    .line 650
    .line 651
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 652
    .line 653
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 654
    .line 655
    .line 656
    iget-boolean v1, v12, Lz0/q;->S:Z

    .line 657
    .line 658
    if-eqz v1, :cond_1f

    .line 659
    .line 660
    invoke-virtual {v12, v4}, Lz0/q;->H(Loi/a;)V

    .line 661
    .line 662
    .line 663
    goto :goto_f

    .line 664
    :cond_1f
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 665
    .line 666
    .line 667
    :goto_f
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 668
    .line 669
    invoke-static {v11, v1, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 670
    .line 671
    .line 672
    sget-object v11, Lo1/g$a;->e:Lo1/g$a$e;

    .line 673
    .line 674
    invoke-static {v15, v11, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 675
    .line 676
    .line 677
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 678
    .line 679
    .line 680
    move-result-object v14

    .line 681
    sget-object v15, Lo1/g$a;->g:Lo1/g$a$b;

    .line 682
    .line 683
    invoke-static {v12, v14, v15}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 684
    .line 685
    .line 686
    sget-object v14, Lo1/g$a;->h:Lo1/g$a$a;

    .line 687
    .line 688
    invoke-static {v12, v14}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 689
    .line 690
    .line 691
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 692
    .line 693
    invoke-static {v8, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 694
    .line 695
    .line 696
    sget-object v8, LS/q;->a:LS/q;

    .line 697
    .line 698
    const v7, -0x7706e1b7

    .line 699
    .line 700
    .line 701
    invoke-virtual {v12, v7}, Lz0/q;->P(I)V

    .line 702
    .line 703
    .line 704
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 705
    .line 706
    .line 707
    move-result v7

    .line 708
    move/from16 v17, v7

    .line 709
    .line 710
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v7

    .line 714
    if-nez v17, :cond_21

    .line 715
    .line 716
    if-ne v7, v2, :cond_20

    .line 717
    .line 718
    goto :goto_10

    .line 719
    :cond_20
    move-object/from16 v17, v8

    .line 720
    .line 721
    goto :goto_11

    .line 722
    :cond_21
    :goto_10
    new-instance v7, LR4/i;

    .line 723
    .line 724
    move-object/from16 v17, v8

    .line 725
    .line 726
    const/4 v8, 0x2

    .line 727
    invoke-direct {v7, v0, v8}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 728
    .line 729
    .line 730
    invoke-virtual {v12, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 731
    .line 732
    .line 733
    :goto_11
    check-cast v7, Loi/l;

    .line 734
    .line 735
    const/4 v8, 0x0

    .line 736
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 737
    .line 738
    .line 739
    invoke-static {v3, v7}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 740
    .line 741
    .line 742
    move-result-object v3

    .line 743
    invoke-static {v10, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 744
    .line 745
    .line 746
    move-result-object v7

    .line 747
    iget-wide v8, v12, Lz0/q;->T:J

    .line 748
    .line 749
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 750
    .line 751
    .line 752
    move-result v8

    .line 753
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 754
    .line 755
    .line 756
    move-result-object v9

    .line 757
    invoke-static {v3, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 758
    .line 759
    .line 760
    move-result-object v3

    .line 761
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 762
    .line 763
    .line 764
    iget-boolean v10, v12, Lz0/q;->S:Z

    .line 765
    .line 766
    if-eqz v10, :cond_22

    .line 767
    .line 768
    invoke-virtual {v12, v4}, Lz0/q;->H(Loi/a;)V

    .line 769
    .line 770
    .line 771
    goto :goto_12

    .line 772
    :cond_22
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 773
    .line 774
    .line 775
    :goto_12
    invoke-static {v7, v1, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 776
    .line 777
    .line 778
    invoke-static {v9, v11, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 779
    .line 780
    .line 781
    invoke-static {v8, v12, v15, v12, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 782
    .line 783
    .line 784
    invoke-static {v3, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 785
    .line 786
    .line 787
    shr-int/lit8 v3, v16, 0x18

    .line 788
    .line 789
    and-int/lit8 v3, v3, 0xe

    .line 790
    .line 791
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 792
    .line 793
    .line 794
    move-result-object v3

    .line 795
    move-object/from16 v9, p8

    .line 796
    .line 797
    invoke-virtual {v9, v12, v3}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 798
    .line 799
    .line 800
    const/4 v10, 0x1

    .line 801
    invoke-virtual {v12, v10}, Lz0/q;->Y(Z)V

    .line 802
    .line 803
    .line 804
    invoke-virtual/range {v17 .. v17}, LS/q;->b()LO0/i;

    .line 805
    .line 806
    .line 807
    move-result-object v3

    .line 808
    sget-object v7, LS/e;->g:LS/e$h;

    .line 809
    .line 810
    sget-object v8, LO0/c$a;->k:LO0/e$b;

    .line 811
    .line 812
    const/16 v10, 0x36

    .line 813
    .line 814
    invoke-static {v7, v8, v12, v10}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 815
    .line 816
    .line 817
    move-result-object v7

    .line 818
    iget-wide v8, v12, Lz0/q;->T:J

    .line 819
    .line 820
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 821
    .line 822
    .line 823
    move-result v8

    .line 824
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 825
    .line 826
    .line 827
    move-result-object v9

    .line 828
    invoke-static {v3, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 829
    .line 830
    .line 831
    move-result-object v3

    .line 832
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 833
    .line 834
    .line 835
    iget-boolean v10, v12, Lz0/q;->S:Z

    .line 836
    .line 837
    if-eqz v10, :cond_23

    .line 838
    .line 839
    invoke-virtual {v12, v4}, Lz0/q;->H(Loi/a;)V

    .line 840
    .line 841
    .line 842
    goto :goto_13

    .line 843
    :cond_23
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 844
    .line 845
    .line 846
    :goto_13
    invoke-static {v7, v1, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 847
    .line 848
    .line 849
    invoke-static {v9, v11, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 850
    .line 851
    .line 852
    invoke-static {v8, v12, v15, v12, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 853
    .line 854
    .line 855
    invoke-static {v3, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 856
    .line 857
    .line 858
    const v1, -0x37536446

    .line 859
    .line 860
    .line 861
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 862
    .line 863
    .line 864
    move-object/from16 v1, p3

    .line 865
    .line 866
    check-cast v1, Ljava/lang/Iterable;

    .line 867
    .line 868
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 869
    .line 870
    .line 871
    move-result-object v1

    .line 872
    :goto_14
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 873
    .line 874
    .line 875
    move-result v3

    .line 876
    if-eqz v3, :cond_27

    .line 877
    .line 878
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 879
    .line 880
    .line 881
    move-result-object v3

    .line 882
    check-cast v3, LSb/m4;

    .line 883
    .line 884
    iget-object v4, v0, LO/p;->g:Lz0/C0;

    .line 885
    .line 886
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    move-result-object v4

    .line 890
    sget-object v6, LSb/C4;->Start:LSb/C4;

    .line 891
    .line 892
    if-ne v4, v6, :cond_24

    .line 893
    .line 894
    const/4 v4, 0x1

    .line 895
    :goto_15
    const/4 v6, 0x7

    .line 896
    const/4 v10, 0x0

    .line 897
    const/4 v15, 0x0

    .line 898
    goto :goto_16

    .line 899
    :cond_24
    const/4 v4, 0x0

    .line 900
    goto :goto_15

    .line 901
    :goto_16
    invoke-static {v15, v15, v10, v6}, LI/m;->f(IILI/B;I)LI/R0;

    .line 902
    .line 903
    .line 904
    move-result-object v7

    .line 905
    const v6, -0x66a05890

    .line 906
    .line 907
    .line 908
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 909
    .line 910
    .line 911
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 912
    .line 913
    .line 914
    move-result-object v6

    .line 915
    if-ne v6, v2, :cond_25

    .line 916
    .line 917
    new-instance v6, LI/c1;

    .line 918
    .line 919
    const/4 v8, 0x2

    .line 920
    invoke-direct {v6, v8}, LI/c1;-><init>(I)V

    .line 921
    .line 922
    .line 923
    invoke-virtual {v12, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 924
    .line 925
    .line 926
    goto :goto_17

    .line 927
    :cond_25
    const/4 v8, 0x2

    .line 928
    :goto_17
    check-cast v6, Loi/l;

    .line 929
    .line 930
    const/4 v15, 0x0

    .line 931
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 932
    .line 933
    .line 934
    sget-object v9, LH/p0;->a:LI/T0;

    .line 935
    .line 936
    new-instance v9, LH/F0;

    .line 937
    .line 938
    invoke-direct {v9, v6}, LH/F0;-><init>(Loi/l;)V

    .line 939
    .line 940
    .line 941
    new-instance v15, LH/N0;

    .line 942
    .line 943
    new-instance v24, LH/f1;

    .line 944
    .line 945
    new-instance v6, LH/c1;

    .line 946
    .line 947
    invoke-direct {v6, v9, v7}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 948
    .line 949
    .line 950
    const/16 v28, 0x0

    .line 951
    .line 952
    const/16 v29, 0x0

    .line 953
    .line 954
    const/16 v25, 0x0

    .line 955
    .line 956
    const/16 v27, 0x0

    .line 957
    .line 958
    const/16 v30, 0x7d

    .line 959
    .line 960
    move-object/from16 v26, v6

    .line 961
    .line 962
    invoke-direct/range {v24 .. v30}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 963
    .line 964
    .line 965
    move-object/from16 v6, v24

    .line 966
    .line 967
    invoke-direct {v15, v6}, LH/N0;-><init>(LH/f1;)V

    .line 968
    .line 969
    .line 970
    const/4 v6, 0x0

    .line 971
    const/4 v7, 0x7

    .line 972
    const/4 v10, 0x0

    .line 973
    invoke-static {v6, v6, v10, v7}, LI/m;->f(IILI/B;I)LI/R0;

    .line 974
    .line 975
    .line 976
    move-result-object v9

    .line 977
    const v6, -0x66a04cd0

    .line 978
    .line 979
    .line 980
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 981
    .line 982
    .line 983
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 984
    .line 985
    .line 986
    move-result-object v6

    .line 987
    if-ne v6, v2, :cond_26

    .line 988
    .line 989
    new-instance v6, LE1/K;

    .line 990
    .line 991
    const/4 v7, 0x3

    .line 992
    invoke-direct {v6, v7}, LE1/K;-><init>(I)V

    .line 993
    .line 994
    .line 995
    invoke-virtual {v12, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 996
    .line 997
    .line 998
    :cond_26
    check-cast v6, Loi/l;

    .line 999
    .line 1000
    const/4 v7, 0x0

    .line 1001
    invoke-virtual {v12, v7}, Lz0/q;->Y(Z)V

    .line 1002
    .line 1003
    .line 1004
    new-instance v10, LH/I0;

    .line 1005
    .line 1006
    invoke-direct {v10, v6}, LH/I0;-><init>(Loi/l;)V

    .line 1007
    .line 1008
    .line 1009
    new-instance v6, LH/P0;

    .line 1010
    .line 1011
    new-instance v24, LH/f1;

    .line 1012
    .line 1013
    new-instance v11, LH/c1;

    .line 1014
    .line 1015
    invoke-direct {v11, v10, v9}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 1016
    .line 1017
    .line 1018
    const/16 v28, 0x0

    .line 1019
    .line 1020
    const/16 v29, 0x0

    .line 1021
    .line 1022
    const/16 v25, 0x0

    .line 1023
    .line 1024
    const/16 v27, 0x0

    .line 1025
    .line 1026
    const/16 v30, 0x7d

    .line 1027
    .line 1028
    move-object/from16 v26, v11

    .line 1029
    .line 1030
    invoke-direct/range {v24 .. v30}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 1031
    .line 1032
    .line 1033
    move-object/from16 v9, v24

    .line 1034
    .line 1035
    invoke-direct {v6, v9}, LH/P0;-><init>(LH/f1;)V

    .line 1036
    .line 1037
    .line 1038
    new-instance v9, LSb/u4;

    .line 1039
    .line 1040
    invoke-direct {v9, v3, v5, v0}, LSb/u4;-><init>(LSb/m4;LNj/G;LO/p;)V

    .line 1041
    .line 1042
    .line 1043
    const v3, -0x256ce16d

    .line 1044
    .line 1045
    .line 1046
    const/4 v10, 0x1

    .line 1047
    invoke-static {v3, v10, v9, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v18

    .line 1051
    const/4 v14, 0x0

    .line 1052
    const/16 v17, 0x0

    .line 1053
    .line 1054
    const v20, 0x186c06

    .line 1055
    .line 1056
    .line 1057
    move-object/from16 v16, v6

    .line 1058
    .line 1059
    move v6, v7

    .line 1060
    move-object/from16 v19, v12

    .line 1061
    .line 1062
    move-object v3, v13

    .line 1063
    move v13, v4

    .line 1064
    invoke-static/range {v13 .. v20}, LH/S;->c(ZLO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;I)V

    .line 1065
    .line 1066
    .line 1067
    move-object v13, v3

    .line 1068
    goto/16 :goto_14

    .line 1069
    .line 1070
    :cond_27
    move-object v4, v12

    .line 1071
    move-object v3, v13

    .line 1072
    const/4 v6, 0x0

    .line 1073
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    .line 1074
    .line 1075
    .line 1076
    const/high16 v1, 0x3f800000    # 1.0f

    .line 1077
    .line 1078
    float-to-double v7, v1

    .line 1079
    const-wide/16 v9, 0x0

    .line 1080
    .line 1081
    cmpl-double v7, v7, v9

    .line 1082
    .line 1083
    if-lez v7, :cond_28

    .line 1084
    .line 1085
    goto :goto_18

    .line 1086
    :cond_28
    const-string v7, "invalid weight; must be greater than zero"

    .line 1087
    .line 1088
    invoke-static {v7}, LT/a;->a(Ljava/lang/String;)V

    .line 1089
    .line 1090
    .line 1091
    :goto_18
    new-instance v7, LS/x0;

    .line 1092
    .line 1093
    const v8, 0x7f7fffff    # Float.MAX_VALUE

    .line 1094
    .line 1095
    .line 1096
    cmpl-float v9, v1, v8

    .line 1097
    .line 1098
    if-lez v9, :cond_29

    .line 1099
    .line 1100
    :goto_19
    const/4 v10, 0x1

    .line 1101
    goto :goto_1a

    .line 1102
    :cond_29
    move v8, v1

    .line 1103
    goto :goto_19

    .line 1104
    :goto_1a
    invoke-direct {v7, v8, v10}, LS/x0;-><init>(FZ)V

    .line 1105
    .line 1106
    .line 1107
    invoke-static {v7, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 1108
    .line 1109
    .line 1110
    const v1, -0x3752dfea

    .line 1111
    .line 1112
    .line 1113
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 1114
    .line 1115
    .line 1116
    move-object/from16 v1, p4

    .line 1117
    .line 1118
    check-cast v1, Ljava/lang/Iterable;

    .line 1119
    .line 1120
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v1

    .line 1124
    :goto_1b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1125
    .line 1126
    .line 1127
    move-result v7

    .line 1128
    if-eqz v7, :cond_2d

    .line 1129
    .line 1130
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v7

    .line 1134
    check-cast v7, LSb/m4;

    .line 1135
    .line 1136
    iget-object v8, v0, LO/p;->g:Lz0/C0;

    .line 1137
    .line 1138
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v8

    .line 1142
    sget-object v9, LSb/C4;->End:LSb/C4;

    .line 1143
    .line 1144
    if-ne v8, v9, :cond_2a

    .line 1145
    .line 1146
    const/4 v13, 0x1

    .line 1147
    :goto_1c
    const/4 v8, 0x7

    .line 1148
    const/4 v10, 0x0

    .line 1149
    goto :goto_1d

    .line 1150
    :cond_2a
    move v13, v6

    .line 1151
    goto :goto_1c

    .line 1152
    :goto_1d
    invoke-static {v6, v6, v10, v8}, LI/m;->f(IILI/B;I)LI/R0;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v9

    .line 1156
    const v8, -0x669fd471

    .line 1157
    .line 1158
    .line 1159
    invoke-virtual {v4, v8}, Lz0/q;->P(I)V

    .line 1160
    .line 1161
    .line 1162
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 1163
    .line 1164
    .line 1165
    move-result-object v8

    .line 1166
    if-ne v8, v2, :cond_2b

    .line 1167
    .line 1168
    new-instance v8, LI/d1;

    .line 1169
    .line 1170
    const/4 v10, 0x3

    .line 1171
    invoke-direct {v8, v10}, LI/d1;-><init>(I)V

    .line 1172
    .line 1173
    .line 1174
    invoke-virtual {v4, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1175
    .line 1176
    .line 1177
    :cond_2b
    check-cast v8, Loi/l;

    .line 1178
    .line 1179
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    .line 1180
    .line 1181
    .line 1182
    sget-object v10, LH/p0;->a:LI/T0;

    .line 1183
    .line 1184
    new-instance v10, LH/F0;

    .line 1185
    .line 1186
    invoke-direct {v10, v8}, LH/F0;-><init>(Loi/l;)V

    .line 1187
    .line 1188
    .line 1189
    new-instance v15, LH/N0;

    .line 1190
    .line 1191
    new-instance v23, LH/f1;

    .line 1192
    .line 1193
    new-instance v8, LH/c1;

    .line 1194
    .line 1195
    invoke-direct {v8, v10, v9}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 1196
    .line 1197
    .line 1198
    const/16 v27, 0x0

    .line 1199
    .line 1200
    const/16 v28, 0x0

    .line 1201
    .line 1202
    const/16 v24, 0x0

    .line 1203
    .line 1204
    const/16 v26, 0x0

    .line 1205
    .line 1206
    const/16 v29, 0x7d

    .line 1207
    .line 1208
    move-object/from16 v25, v8

    .line 1209
    .line 1210
    invoke-direct/range {v23 .. v29}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 1211
    .line 1212
    .line 1213
    move-object/from16 v8, v23

    .line 1214
    .line 1215
    invoke-direct {v15, v8}, LH/N0;-><init>(LH/f1;)V

    .line 1216
    .line 1217
    .line 1218
    const/4 v8, 0x7

    .line 1219
    const/4 v10, 0x0

    .line 1220
    invoke-static {v6, v6, v10, v8}, LI/m;->f(IILI/B;I)LI/R0;

    .line 1221
    .line 1222
    .line 1223
    move-result-object v9

    .line 1224
    const v11, -0x669fc8d1

    .line 1225
    .line 1226
    .line 1227
    invoke-virtual {v4, v11}, Lz0/q;->P(I)V

    .line 1228
    .line 1229
    .line 1230
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 1231
    .line 1232
    .line 1233
    move-result-object v11

    .line 1234
    if-ne v11, v2, :cond_2c

    .line 1235
    .line 1236
    new-instance v11, LI/d1;

    .line 1237
    .line 1238
    const/4 v12, 0x3

    .line 1239
    invoke-direct {v11, v12}, LI/d1;-><init>(I)V

    .line 1240
    .line 1241
    .line 1242
    invoke-virtual {v4, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1243
    .line 1244
    .line 1245
    goto :goto_1e

    .line 1246
    :cond_2c
    const/4 v12, 0x3

    .line 1247
    :goto_1e
    check-cast v11, Loi/l;

    .line 1248
    .line 1249
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    .line 1250
    .line 1251
    .line 1252
    new-instance v14, LH/I0;

    .line 1253
    .line 1254
    invoke-direct {v14, v11}, LH/I0;-><init>(Loi/l;)V

    .line 1255
    .line 1256
    .line 1257
    new-instance v11, LH/P0;

    .line 1258
    .line 1259
    new-instance v16, LH/f1;

    .line 1260
    .line 1261
    new-instance v8, LH/c1;

    .line 1262
    .line 1263
    invoke-direct {v8, v14, v9}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 1264
    .line 1265
    .line 1266
    const/16 v20, 0x0

    .line 1267
    .line 1268
    const/16 v21, 0x0

    .line 1269
    .line 1270
    const/16 v17, 0x0

    .line 1271
    .line 1272
    const/16 v19, 0x0

    .line 1273
    .line 1274
    const/16 v22, 0x7d

    .line 1275
    .line 1276
    move-object/from16 v18, v8

    .line 1277
    .line 1278
    invoke-direct/range {v16 .. v22}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 1279
    .line 1280
    .line 1281
    move-object/from16 v8, v16

    .line 1282
    .line 1283
    invoke-direct {v11, v8}, LH/P0;-><init>(LH/f1;)V

    .line 1284
    .line 1285
    .line 1286
    new-instance v8, LSb/y4;

    .line 1287
    .line 1288
    invoke-direct {v8, v7, v5, v0}, LSb/y4;-><init>(LSb/m4;LNj/G;LO/p;)V

    .line 1289
    .line 1290
    .line 1291
    const v7, -0x188999c4

    .line 1292
    .line 1293
    .line 1294
    const/4 v9, 0x1

    .line 1295
    invoke-static {v7, v9, v8, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v18

    .line 1299
    const/4 v14, 0x0

    .line 1300
    const/16 v17, 0x0

    .line 1301
    .line 1302
    const v20, 0x186c06

    .line 1303
    .line 1304
    .line 1305
    move-object/from16 v19, v4

    .line 1306
    .line 1307
    move-object/from16 v16, v11

    .line 1308
    .line 1309
    invoke-static/range {v13 .. v20}, LH/S;->c(ZLO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;I)V

    .line 1310
    .line 1311
    .line 1312
    goto/16 :goto_1b

    .line 1313
    .line 1314
    :cond_2d
    const/4 v9, 0x1

    .line 1315
    invoke-static {v4, v6, v9, v9}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 1316
    .line 1317
    .line 1318
    move-object v8, v3

    .line 1319
    :goto_1f
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 1320
    .line 1321
    .line 1322
    move-result-object v11

    .line 1323
    if-eqz v11, :cond_2e

    .line 1324
    .line 1325
    new-instance v0, LSb/p4;

    .line 1326
    .line 1327
    move/from16 v1, p0

    .line 1328
    .line 1329
    move/from16 v2, p1

    .line 1330
    .line 1331
    move/from16 v3, p2

    .line 1332
    .line 1333
    move-object/from16 v4, p3

    .line 1334
    .line 1335
    move-object/from16 v5, p4

    .line 1336
    .line 1337
    move/from16 v6, p5

    .line 1338
    .line 1339
    move-object/from16 v7, p6

    .line 1340
    .line 1341
    move-object/from16 v9, p8

    .line 1342
    .line 1343
    move/from16 v10, p10

    .line 1344
    .line 1345
    invoke-direct/range {v0 .. v10}, LSb/p4;-><init>(IZFLjava/util/List;Ljava/util/List;ILoi/l;LSb/n4;LH0/h;I)V

    .line 1346
    .line 1347
    .line 1348
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 1349
    .line 1350
    :cond_2e
    return-void
.end method
