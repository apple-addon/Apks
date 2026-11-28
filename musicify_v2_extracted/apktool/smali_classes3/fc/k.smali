.class public final Lfc/k;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/List;ZLoi/l;Lz0/n;I)V
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v4, "incomingColors"

    .line 8
    .line 9
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v4, "onGenerateBitmap"

    .line 13
    .line 14
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v4, 0x3043c6e

    .line 18
    .line 19
    .line 20
    move-object/from16 v5, p3

    .line 21
    .line 22
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v12

    .line 26
    invoke-virtual {v12, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    const/4 v5, 0x2

    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    const/4 v4, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v4, v5

    .line 36
    :goto_0
    or-int v4, p4, v4

    .line 37
    .line 38
    invoke-virtual {v12, v1}, Lz0/q;->c(Z)Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    if-eqz v6, :cond_1

    .line 43
    .line 44
    const/16 v6, 0x20

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/16 v6, 0x10

    .line 48
    .line 49
    :goto_1
    or-int/2addr v4, v6

    .line 50
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_2

    .line 55
    .line 56
    const/16 v6, 0x100

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v6, 0x80

    .line 60
    .line 61
    :goto_2
    or-int/2addr v4, v6

    .line 62
    and-int/lit16 v6, v4, 0x93

    .line 63
    .line 64
    const/16 v9, 0x92

    .line 65
    .line 66
    if-ne v6, v9, :cond_4

    .line 67
    .line 68
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-nez v6, :cond_3

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_3
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_c

    .line 79
    .line 80
    :cond_4
    :goto_3
    const v6, 0x2253e2bd

    .line 81
    .line 82
    .line 83
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 91
    .line 92
    if-ne v6, v15, :cond_5

    .line 93
    .line 94
    new-instance v6, Lz0/z0;

    .line 95
    .line 96
    const v9, 0x44ec4000    # 1890.0f

    .line 97
    .line 98
    .line 99
    invoke-direct {v6, v9}, Lz0/z0;-><init>(F)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v12, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_5
    check-cast v6, Lz0/q0;

    .line 106
    .line 107
    const/4 v9, 0x0

    .line 108
    invoke-virtual {v12, v9}, Lz0/q;->Y(Z)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v6}, Lz0/W;->a()F

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    float-to-double v10, v10

    .line 116
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v13

    .line 120
    check-cast v13, Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {v13}, Lcom/apple/android/music/utils/ExtensionsKt;->y(Ljava/lang/String;)J

    .line 123
    .line 124
    .line 125
    move-result-wide v13

    .line 126
    const/4 v9, 0x1

    .line 127
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v16

    .line 131
    check-cast v16, Ljava/lang/String;

    .line 132
    .line 133
    invoke-static/range {v16 .. v16}, Lcom/apple/android/music/utils/ExtensionsKt;->y(Ljava/lang/String;)J

    .line 134
    .line 135
    .line 136
    move-result-wide v8

    .line 137
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v16

    .line 141
    check-cast v16, Ljava/lang/String;

    .line 142
    .line 143
    move-object/from16 v19, v6

    .line 144
    .line 145
    invoke-static/range {v16 .. v16}, Lcom/apple/android/music/utils/ExtensionsKt;->y(Ljava/lang/String;)J

    .line 146
    .line 147
    .line 148
    move-result-wide v5

    .line 149
    const/4 v7, 0x3

    .line 150
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    check-cast v7, Ljava/lang/String;

    .line 155
    .line 156
    move-wide/from16 v20, v8

    .line 157
    .line 158
    invoke-static {v7}, Lcom/apple/android/music/utils/ExtensionsKt;->y(Ljava/lang/String;)J

    .line 159
    .line 160
    .line 161
    move-result-wide v8

    .line 162
    invoke-static {v12}, LV0/N;->a(Lz0/n;)LY0/e;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    const v3, 0x22541a9b

    .line 171
    .line 172
    .line 173
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    .line 174
    .line 175
    .line 176
    and-int/lit8 v3, v4, 0x70

    .line 177
    .line 178
    move-wide/from16 v22, v5

    .line 179
    .line 180
    const/16 v5, 0x20

    .line 181
    .line 182
    if-ne v3, v5, :cond_6

    .line 183
    .line 184
    const/4 v3, 0x1

    .line 185
    goto :goto_4

    .line 186
    :cond_6
    const/4 v3, 0x0

    .line 187
    :goto_4
    invoke-virtual {v12, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    or-int/2addr v3, v5

    .line 192
    and-int/lit16 v4, v4, 0x380

    .line 193
    .line 194
    const/16 v5, 0x100

    .line 195
    .line 196
    if-ne v4, v5, :cond_7

    .line 197
    .line 198
    const/4 v4, 0x1

    .line 199
    goto :goto_5

    .line 200
    :cond_7
    const/4 v4, 0x0

    .line 201
    :goto_5
    or-int/2addr v3, v4

    .line 202
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    const/4 v5, 0x0

    .line 207
    if-nez v3, :cond_8

    .line 208
    .line 209
    if-ne v4, v15, :cond_9

    .line 210
    .line 211
    :cond_8
    new-instance v4, Lfc/j;

    .line 212
    .line 213
    invoke-direct {v4, v1, v7, v2, v5}, Lfc/j;-><init>(ZLY0/e;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v12, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_9
    check-cast v4, Loi/p;

    .line 220
    .line 221
    const/4 v3, 0x0

    .line 222
    invoke-virtual {v12, v3}, Lz0/q;->Y(Z)V

    .line 223
    .line 224
    .line 225
    invoke-static {v0, v4, v12}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 226
    .line 227
    .line 228
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 229
    .line 230
    const/high16 v3, 0x3f800000    # 1.0f

    .line 231
    .line 232
    invoke-static {v0, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    sget-wide v5, LV0/y;->e:J

    .line 237
    .line 238
    move/from16 v17, v3

    .line 239
    .line 240
    sget-object v3, LV0/a0;->a:LV0/a0$a;

    .line 241
    .line 242
    invoke-static {v4, v5, v6, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    const v5, 0x225480ad

    .line 247
    .line 248
    .line 249
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    if-ne v5, v15, :cond_a

    .line 257
    .line 258
    new-instance v5, LBa/W;

    .line 259
    .line 260
    const/16 v6, 0xa

    .line 261
    .line 262
    move-object/from16 v1, v19

    .line 263
    .line 264
    invoke-direct {v5, v1, v6}, LBa/W;-><init>(Ljava/lang/Object;I)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v12, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    goto :goto_6

    .line 271
    :cond_a
    move-object/from16 v1, v19

    .line 272
    .line 273
    :goto_6
    check-cast v5, Loi/l;

    .line 274
    .line 275
    const/4 v6, 0x0

    .line 276
    invoke-virtual {v12, v6}, Lz0/q;->Y(Z)V

    .line 277
    .line 278
    .line 279
    invoke-static {v4, v5}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    invoke-static {v4, v3}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 284
    .line 285
    .line 286
    move-result-object v4

    .line 287
    const v5, 0x22549290

    .line 288
    .line 289
    .line 290
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v12, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v5

    .line 297
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v6

    .line 301
    if-nez v5, :cond_b

    .line 302
    .line 303
    if-ne v6, v15, :cond_c

    .line 304
    .line 305
    :cond_b
    new-instance v6, LW/n;

    .line 306
    .line 307
    const/16 v5, 0xa

    .line 308
    .line 309
    invoke-direct {v6, v7, v5}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v12, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    :cond_c
    check-cast v6, Loi/l;

    .line 316
    .line 317
    const/4 v5, 0x0

    .line 318
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 319
    .line 320
    .line 321
    invoke-static {v4, v6}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    sget-object v6, LO0/c$a;->a:LO0/e;

    .line 326
    .line 327
    invoke-static {v6, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 328
    .line 329
    .line 330
    move-result-object v6

    .line 331
    move-object/from16 v19, v1

    .line 332
    .line 333
    iget-wide v1, v12, Lz0/q;->T:J

    .line 334
    .line 335
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    invoke-static {v4, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 344
    .line 345
    .line 346
    move-result-object v4

    .line 347
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 348
    .line 349
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 350
    .line 351
    .line 352
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 353
    .line 354
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 355
    .line 356
    .line 357
    iget-boolean v7, v12, Lz0/q;->S:Z

    .line 358
    .line 359
    if-eqz v7, :cond_d

    .line 360
    .line 361
    invoke-virtual {v12, v5}, Lz0/q;->H(Loi/a;)V

    .line 362
    .line 363
    .line 364
    goto :goto_7

    .line 365
    :cond_d
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 366
    .line 367
    .line 368
    :goto_7
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 369
    .line 370
    invoke-static {v6, v5, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 371
    .line 372
    .line 373
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 374
    .line 375
    invoke-static {v2, v5, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 376
    .line 377
    .line 378
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 383
    .line 384
    invoke-static {v12, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 385
    .line 386
    .line 387
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 388
    .line 389
    invoke-static {v12, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 390
    .line 391
    .line 392
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 393
    .line 394
    invoke-static {v4, v1, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 395
    .line 396
    .line 397
    const/4 v1, 0x0

    .line 398
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 399
    .line 400
    .line 401
    move-result-object v2

    .line 402
    new-instance v4, LV0/y;

    .line 403
    .line 404
    invoke-direct {v4, v8, v9}, LV0/y;-><init>(J)V

    .line 405
    .line 406
    .line 407
    new-instance v5, Lkotlin/Pair;

    .line 408
    .line 409
    invoke-direct {v5, v2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    const v2, 0x3f051eb8    # 0.52f

    .line 413
    .line 414
    .line 415
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 416
    .line 417
    .line 418
    move-result-object v2

    .line 419
    new-instance v4, LV0/y;

    .line 420
    .line 421
    invoke-direct {v4, v8, v9}, LV0/y;-><init>(J)V

    .line 422
    .line 423
    .line 424
    new-instance v6, Lkotlin/Pair;

    .line 425
    .line 426
    invoke-direct {v6, v2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 430
    .line 431
    .line 432
    move-result-object v2

    .line 433
    new-instance v4, LV0/y;

    .line 434
    .line 435
    invoke-direct {v4, v13, v14}, LV0/y;-><init>(J)V

    .line 436
    .line 437
    .line 438
    new-instance v7, Lkotlin/Pair;

    .line 439
    .line 440
    invoke-direct {v7, v2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 441
    .line 442
    .line 443
    filled-new-array {v5, v6, v7}, [Lkotlin/Pair;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    invoke-static {v10, v11, v10, v11}, Ljava/lang/Math;->hypot(DD)D

    .line 448
    .line 449
    .line 450
    move-result-wide v4

    .line 451
    double-to-float v4, v4

    .line 452
    move/from16 v5, v17

    .line 453
    .line 454
    invoke-static {v0, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 455
    .line 456
    .line 457
    move-result-object v6

    .line 458
    const v5, 0x7fc896c9

    .line 459
    .line 460
    .line 461
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    move-result v5

    .line 468
    invoke-virtual {v12, v4}, Lz0/q;->d(F)Z

    .line 469
    .line 470
    .line 471
    move-result v7

    .line 472
    or-int/2addr v5, v7

    .line 473
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    move-result-object v7

    .line 477
    if-nez v5, :cond_e

    .line 478
    .line 479
    if-ne v7, v15, :cond_f

    .line 480
    .line 481
    :cond_e
    new-instance v7, Lfc/e;

    .line 482
    .line 483
    invoke-direct {v7, v2, v4}, Lfc/e;-><init>([Lkotlin/Pair;F)V

    .line 484
    .line 485
    .line 486
    invoke-virtual {v12, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 487
    .line 488
    .line 489
    :cond_f
    check-cast v7, Loi/l;

    .line 490
    .line 491
    const/4 v5, 0x0

    .line 492
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 493
    .line 494
    .line 495
    const/4 v2, 0x6

    .line 496
    invoke-static {v6, v7, v12, v2}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 497
    .line 498
    .line 499
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 500
    .line 501
    .line 502
    move-result-object v4

    .line 503
    new-instance v5, LV0/y;

    .line 504
    .line 505
    invoke-direct {v5, v13, v14}, LV0/y;-><init>(J)V

    .line 506
    .line 507
    .line 508
    new-instance v6, Lkotlin/Pair;

    .line 509
    .line 510
    invoke-direct {v6, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 511
    .line 512
    .line 513
    const v4, 0x3f404189    # 0.751f

    .line 514
    .line 515
    .line 516
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 517
    .line 518
    .line 519
    move-result-object v4

    .line 520
    new-instance v5, LV0/y;

    .line 521
    .line 522
    invoke-direct {v5, v8, v9}, LV0/y;-><init>(J)V

    .line 523
    .line 524
    .line 525
    new-instance v7, Lkotlin/Pair;

    .line 526
    .line 527
    invoke-direct {v7, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 528
    .line 529
    .line 530
    const/high16 v17, 0x3f800000    # 1.0f

    .line 531
    .line 532
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 533
    .line 534
    .line 535
    move-result-object v4

    .line 536
    new-instance v5, LV0/y;

    .line 537
    .line 538
    invoke-direct {v5, v8, v9}, LV0/y;-><init>(J)V

    .line 539
    .line 540
    .line 541
    new-instance v10, Lkotlin/Pair;

    .line 542
    .line 543
    invoke-direct {v10, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 544
    .line 545
    .line 546
    filled-new-array {v6, v7, v10}, [Lkotlin/Pair;

    .line 547
    .line 548
    .line 549
    move-result-object v4

    .line 550
    invoke-interface/range {v19 .. v19}, Lz0/W;->a()F

    .line 551
    .line 552
    .line 553
    move-result v5

    .line 554
    const/high16 v6, 0x3f800000    # 1.0f

    .line 555
    .line 556
    invoke-static {v0, v6}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 557
    .line 558
    .line 559
    move-result-object v7

    .line 560
    const/16 v6, 0x28

    .line 561
    .line 562
    int-to-float v6, v6

    .line 563
    invoke-static {v7, v6, v6, v3}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 564
    .line 565
    .line 566
    move-result-object v7

    .line 567
    const v10, 0x7fc8fc02

    .line 568
    .line 569
    .line 570
    invoke-virtual {v12, v10}, Lz0/q;->P(I)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v12, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    move-result v10

    .line 577
    invoke-virtual {v12, v5}, Lz0/q;->d(F)Z

    .line 578
    .line 579
    .line 580
    move-result v11

    .line 581
    or-int/2addr v10, v11

    .line 582
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object v11

    .line 586
    if-nez v10, :cond_11

    .line 587
    .line 588
    if-ne v11, v15, :cond_10

    .line 589
    .line 590
    goto :goto_8

    .line 591
    :cond_10
    move-object/from16 v10, v19

    .line 592
    .line 593
    goto :goto_9

    .line 594
    :cond_11
    :goto_8
    new-instance v11, Lfc/f;

    .line 595
    .line 596
    move-object/from16 v10, v19

    .line 597
    .line 598
    invoke-direct {v11, v4, v5, v10}, Lfc/f;-><init>([Lkotlin/Pair;FLz0/q0;)V

    .line 599
    .line 600
    .line 601
    invoke-virtual {v12, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 602
    .line 603
    .line 604
    :goto_9
    check-cast v11, Loi/l;

    .line 605
    .line 606
    const/4 v5, 0x0

    .line 607
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 608
    .line 609
    .line 610
    invoke-static {v7, v11, v12, v5}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 611
    .line 612
    .line 613
    invoke-interface {v10}, Lz0/W;->a()F

    .line 614
    .line 615
    .line 616
    move-result v4

    .line 617
    const/4 v5, 0x2

    .line 618
    int-to-float v5, v5

    .line 619
    div-float/2addr v4, v5

    .line 620
    const/high16 v5, 0x3f800000    # 1.0f

    .line 621
    .line 622
    invoke-static {v0, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 623
    .line 624
    .line 625
    move-result-object v7

    .line 626
    invoke-static {v7, v6, v6, v3}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 627
    .line 628
    .line 629
    move-result-object v5

    .line 630
    const v6, 0x7fc95a38

    .line 631
    .line 632
    .line 633
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v12, v4}, Lz0/q;->d(F)Z

    .line 637
    .line 638
    .line 639
    move-result v6

    .line 640
    move-wide/from16 v13, v22

    .line 641
    .line 642
    invoke-virtual {v12, v13, v14}, Lz0/q;->f(J)Z

    .line 643
    .line 644
    .line 645
    move-result v7

    .line 646
    or-int/2addr v6, v7

    .line 647
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 648
    .line 649
    .line 650
    move-result-object v7

    .line 651
    if-nez v6, :cond_12

    .line 652
    .line 653
    if-ne v7, v15, :cond_13

    .line 654
    .line 655
    :cond_12
    new-instance v7, Lfc/g;

    .line 656
    .line 657
    invoke-direct {v7, v4, v13, v14, v10}, Lfc/g;-><init>(FJLz0/q0;)V

    .line 658
    .line 659
    .line 660
    invoke-virtual {v12, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 661
    .line 662
    .line 663
    :cond_13
    check-cast v7, Loi/l;

    .line 664
    .line 665
    const/4 v6, 0x0

    .line 666
    invoke-virtual {v12, v6}, Lz0/q;->Y(Z)V

    .line 667
    .line 668
    .line 669
    invoke-static {v5, v7, v12, v6}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 670
    .line 671
    .line 672
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 673
    .line 674
    move-wide v5, v8

    .line 675
    sget-object v9, Lm1/k$a;->b:Lm1/k$a$e;

    .line 676
    .line 677
    const/16 v7, 0x1f

    .line 678
    .line 679
    const/16 v8, 0x32

    .line 680
    .line 681
    const/16 v11, 0x30

    .line 682
    .line 683
    if-lt v4, v7, :cond_18

    .line 684
    .line 685
    const v13, 0x7969935c

    .line 686
    .line 687
    .line 688
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 689
    .line 690
    .line 691
    const v13, 0x7fc99d54

    .line 692
    .line 693
    .line 694
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 695
    .line 696
    .line 697
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 698
    .line 699
    .line 700
    move-result-object v13

    .line 701
    if-ne v13, v15, :cond_14

    .line 702
    .line 703
    new-instance v13, LK/p;

    .line 704
    .line 705
    const/4 v14, 0x3

    .line 706
    invoke-direct {v13, v14}, LK/p;-><init>(I)V

    .line 707
    .line 708
    .line 709
    invoke-virtual {v12, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 710
    .line 711
    .line 712
    :cond_14
    check-cast v13, Loi/l;

    .line 713
    .line 714
    const/4 v14, 0x0

    .line 715
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 716
    .line 717
    .line 718
    invoke-static {v0, v13}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 719
    .line 720
    .line 721
    move-result-object v13

    .line 722
    move/from16 p3, v1

    .line 723
    .line 724
    const/16 v1, 0xf

    .line 725
    .line 726
    int-to-float v1, v1

    .line 727
    invoke-static {v13, v1, v1, v3}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 728
    .line 729
    .line 730
    move-result-object v1

    .line 731
    const v13, 0x7f0803a3

    .line 732
    .line 733
    .line 734
    invoke-static {v13, v12, v2}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 735
    .line 736
    .line 737
    move-result-object v13

    .line 738
    move-object/from16 v19, v10

    .line 739
    .line 740
    const/4 v10, 0x0

    .line 741
    move/from16 v18, v11

    .line 742
    .line 743
    const/4 v11, 0x0

    .line 744
    move-wide/from16 v22, v5

    .line 745
    .line 746
    const-string v6, ""

    .line 747
    .line 748
    move v5, v8

    .line 749
    const/4 v8, 0x0

    .line 750
    move/from16 v24, v5

    .line 751
    .line 752
    move-object v5, v13

    .line 753
    const/16 v13, 0x6038

    .line 754
    .line 755
    move/from16 v25, v14

    .line 756
    .line 757
    const/16 v14, 0x68

    .line 758
    .line 759
    move-object v7, v1

    .line 760
    move-object/from16 v1, v19

    .line 761
    .line 762
    move-wide/from16 v26, v20

    .line 763
    .line 764
    move-wide/from16 v28, v22

    .line 765
    .line 766
    move/from16 v2, v24

    .line 767
    .line 768
    invoke-static/range {v5 .. v14}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 769
    .line 770
    .line 771
    const/high16 v5, 0x3f800000    # 1.0f

    .line 772
    .line 773
    invoke-static {v0, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 774
    .line 775
    .line 776
    move-result-object v6

    .line 777
    int-to-float v5, v2

    .line 778
    const/4 v7, 0x0

    .line 779
    invoke-static {v6, v5, v5, v7}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 780
    .line 781
    .line 782
    move-result-object v6

    .line 783
    const/high16 v7, 0x3f000000    # 0.5f

    .line 784
    .line 785
    invoke-static {v6, v7}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 786
    .line 787
    .line 788
    move-result-object v6

    .line 789
    const v8, 0x7fca0312

    .line 790
    .line 791
    .line 792
    invoke-virtual {v12, v8}, Lz0/q;->P(I)V

    .line 793
    .line 794
    .line 795
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 796
    .line 797
    .line 798
    move-result-object v8

    .line 799
    if-ne v8, v15, :cond_15

    .line 800
    .line 801
    new-instance v8, LCk/H;

    .line 802
    .line 803
    const/4 v10, 0x7

    .line 804
    invoke-direct {v8, v1, v10}, LCk/H;-><init>(Ljava/lang/Object;I)V

    .line 805
    .line 806
    .line 807
    invoke-virtual {v12, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 808
    .line 809
    .line 810
    :cond_15
    check-cast v8, Loi/l;

    .line 811
    .line 812
    const/4 v14, 0x0

    .line 813
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 814
    .line 815
    .line 816
    const/16 v10, 0x30

    .line 817
    .line 818
    invoke-static {v6, v8, v12, v10}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 819
    .line 820
    .line 821
    const/high16 v6, 0x3f800000    # 1.0f

    .line 822
    .line 823
    invoke-static {v0, v6}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 824
    .line 825
    .line 826
    move-result-object v8

    .line 827
    const/4 v6, 0x0

    .line 828
    invoke-static {v8, v5, v5, v6}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 829
    .line 830
    .line 831
    move-result-object v8

    .line 832
    invoke-static {v8, v7}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 833
    .line 834
    .line 835
    move-result-object v6

    .line 836
    const v7, 0x7fca5f6e

    .line 837
    .line 838
    .line 839
    invoke-virtual {v12, v7}, Lz0/q;->P(I)V

    .line 840
    .line 841
    .line 842
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 843
    .line 844
    .line 845
    move-result-object v7

    .line 846
    if-ne v7, v15, :cond_16

    .line 847
    .line 848
    new-instance v7, LBa/c0;

    .line 849
    .line 850
    const/16 v8, 0x8

    .line 851
    .line 852
    invoke-direct {v7, v1, v8}, LBa/c0;-><init>(Ljava/lang/Object;I)V

    .line 853
    .line 854
    .line 855
    invoke-virtual {v12, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 856
    .line 857
    .line 858
    :cond_16
    check-cast v7, Loi/l;

    .line 859
    .line 860
    const/4 v14, 0x0

    .line 861
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 862
    .line 863
    .line 864
    invoke-static {v6, v7, v12, v10}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 865
    .line 866
    .line 867
    const/high16 v6, 0x3f800000    # 1.0f

    .line 868
    .line 869
    invoke-static {v0, v6}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 870
    .line 871
    .line 872
    move-result-object v7

    .line 873
    const/4 v6, 0x0

    .line 874
    invoke-static {v7, v5, v5, v6}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 875
    .line 876
    .line 877
    move-result-object v5

    .line 878
    const v6, 0x3e4ccccd    # 0.2f

    .line 879
    .line 880
    .line 881
    invoke-static {v5, v6}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 882
    .line 883
    .line 884
    move-result-object v5

    .line 885
    const v6, 0x7fcac6d4

    .line 886
    .line 887
    .line 888
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 889
    .line 890
    .line 891
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 892
    .line 893
    .line 894
    move-result-object v6

    .line 895
    if-ne v6, v15, :cond_17

    .line 896
    .line 897
    new-instance v6, LVa/x;

    .line 898
    .line 899
    const/4 v7, 0x1

    .line 900
    invoke-direct {v6, v1, v7}, LVa/x;-><init>(Lz0/q0;I)V

    .line 901
    .line 902
    .line 903
    invoke-virtual {v12, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 904
    .line 905
    .line 906
    :cond_17
    check-cast v6, Loi/l;

    .line 907
    .line 908
    const/4 v14, 0x0

    .line 909
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 910
    .line 911
    .line 912
    invoke-static {v5, v6, v12, v10}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 913
    .line 914
    .line 915
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 916
    .line 917
    .line 918
    goto/16 :goto_a

    .line 919
    .line 920
    :cond_18
    move/from16 p3, v1

    .line 921
    .line 922
    move-wide/from16 v28, v5

    .line 923
    .line 924
    move v2, v8

    .line 925
    move-object v1, v10

    .line 926
    move v10, v11

    .line 927
    move-wide/from16 v26, v20

    .line 928
    .line 929
    const v5, 0x7994ec83

    .line 930
    .line 931
    .line 932
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 933
    .line 934
    .line 935
    const v5, 0x7fcb09f6

    .line 936
    .line 937
    .line 938
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 939
    .line 940
    .line 941
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 942
    .line 943
    .line 944
    move-result-object v5

    .line 945
    if-ne v5, v15, :cond_19

    .line 946
    .line 947
    new-instance v5, LSb/A2;

    .line 948
    .line 949
    const/4 v6, 0x7

    .line 950
    invoke-direct {v5, v6}, LSb/A2;-><init>(I)V

    .line 951
    .line 952
    .line 953
    invoke-virtual {v12, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 954
    .line 955
    .line 956
    :cond_19
    check-cast v5, Loi/l;

    .line 957
    .line 958
    const/4 v14, 0x0

    .line 959
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 960
    .line 961
    .line 962
    invoke-static {v0, v5}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 963
    .line 964
    .line 965
    move-result-object v5

    .line 966
    const v6, 0x3ebd70a4    # 0.37f

    .line 967
    .line 968
    .line 969
    invoke-static {v5, v6}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 970
    .line 971
    .line 972
    move-result-object v7

    .line 973
    const v5, 0x7f080488

    .line 974
    .line 975
    .line 976
    const/4 v6, 0x6

    .line 977
    invoke-static {v5, v12, v6}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 978
    .line 979
    .line 980
    move-result-object v5

    .line 981
    const-string v6, ""

    .line 982
    .line 983
    const/4 v8, 0x0

    .line 984
    move/from16 v30, v10

    .line 985
    .line 986
    const/4 v10, 0x0

    .line 987
    const/4 v11, 0x0

    .line 988
    const/16 v13, 0x61b8

    .line 989
    .line 990
    const/16 v14, 0x68

    .line 991
    .line 992
    invoke-static/range {v5 .. v14}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 993
    .line 994
    .line 995
    const v5, 0x7fcb3cb6

    .line 996
    .line 997
    .line 998
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 999
    .line 1000
    .line 1001
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v5

    .line 1005
    if-ne v5, v15, :cond_1a

    .line 1006
    .line 1007
    new-instance v5, LO/d;

    .line 1008
    .line 1009
    const/4 v6, 0x6

    .line 1010
    invoke-direct {v5, v6}, LO/d;-><init>(I)V

    .line 1011
    .line 1012
    .line 1013
    invoke-virtual {v12, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1014
    .line 1015
    .line 1016
    :cond_1a
    check-cast v5, Loi/l;

    .line 1017
    .line 1018
    const/4 v14, 0x0

    .line 1019
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 1020
    .line 1021
    .line 1022
    invoke-static {v0, v5}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v7

    .line 1026
    const v5, 0x7f08048a

    .line 1027
    .line 1028
    .line 1029
    const/4 v6, 0x6

    .line 1030
    invoke-static {v5, v12, v6}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v5

    .line 1034
    const/4 v8, 0x0

    .line 1035
    const/4 v10, 0x0

    .line 1036
    const-string v6, ""

    .line 1037
    .line 1038
    const/4 v11, 0x0

    .line 1039
    const/16 v14, 0x68

    .line 1040
    .line 1041
    invoke-static/range {v5 .. v14}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 1042
    .line 1043
    .line 1044
    const v5, 0x7fcb6e94

    .line 1045
    .line 1046
    .line 1047
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 1048
    .line 1049
    .line 1050
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v5

    .line 1054
    if-ne v5, v15, :cond_1b

    .line 1055
    .line 1056
    new-instance v5, LK/D;

    .line 1057
    .line 1058
    const/4 v6, 0x6

    .line 1059
    invoke-direct {v5, v6}, LK/D;-><init>(I)V

    .line 1060
    .line 1061
    .line 1062
    invoke-virtual {v12, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1063
    .line 1064
    .line 1065
    :cond_1b
    check-cast v5, Loi/l;

    .line 1066
    .line 1067
    const/4 v14, 0x0

    .line 1068
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 1069
    .line 1070
    .line 1071
    invoke-static {v0, v5}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v7

    .line 1075
    const v5, 0x7f08048c

    .line 1076
    .line 1077
    .line 1078
    const/4 v6, 0x6

    .line 1079
    invoke-static {v5, v12, v6}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v5

    .line 1083
    const/4 v8, 0x0

    .line 1084
    const/4 v10, 0x0

    .line 1085
    const-string v6, ""

    .line 1086
    .line 1087
    const/4 v11, 0x0

    .line 1088
    const/16 v14, 0x68

    .line 1089
    .line 1090
    invoke-static/range {v5 .. v14}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 1091
    .line 1092
    .line 1093
    const/4 v14, 0x0

    .line 1094
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 1095
    .line 1096
    .line 1097
    :goto_a
    invoke-interface {v1}, Lz0/W;->a()F

    .line 1098
    .line 1099
    .line 1100
    move-result v5

    .line 1101
    const/high16 v6, 0x44070000    # 540.0f

    .line 1102
    .line 1103
    div-float/2addr v5, v6

    .line 1104
    const v6, 0x43c48000    # 393.0f

    .line 1105
    .line 1106
    .line 1107
    mul-float/2addr v5, v6

    .line 1108
    const/high16 v6, 0x3f800000    # 1.0f

    .line 1109
    .line 1110
    invoke-static {v0, v6}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v7

    .line 1114
    const/16 v6, 0x19

    .line 1115
    .line 1116
    int-to-float v6, v6

    .line 1117
    invoke-static {v7, v6, v6, v3}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v6

    .line 1121
    const v7, 0x7fcbc4dd

    .line 1122
    .line 1123
    .line 1124
    invoke-virtual {v12, v7}, Lz0/q;->P(I)V

    .line 1125
    .line 1126
    .line 1127
    move-wide/from16 v7, v26

    .line 1128
    .line 1129
    invoke-virtual {v12, v7, v8}, Lz0/q;->f(J)Z

    .line 1130
    .line 1131
    .line 1132
    move-result v10

    .line 1133
    invoke-virtual {v12, v5}, Lz0/q;->d(F)Z

    .line 1134
    .line 1135
    .line 1136
    move-result v11

    .line 1137
    or-int/2addr v10, v11

    .line 1138
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v11

    .line 1142
    if-nez v10, :cond_1c

    .line 1143
    .line 1144
    if-ne v11, v15, :cond_1d

    .line 1145
    .line 1146
    :cond_1c
    new-instance v11, Lfc/h;

    .line 1147
    .line 1148
    invoke-direct {v11, v7, v8, v5}, Lfc/h;-><init>(JF)V

    .line 1149
    .line 1150
    .line 1151
    invoke-virtual {v12, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1152
    .line 1153
    .line 1154
    :cond_1d
    check-cast v11, Loi/l;

    .line 1155
    .line 1156
    const/4 v14, 0x0

    .line 1157
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 1158
    .line 1159
    .line 1160
    invoke-static {v6, v11, v12, v14}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 1161
    .line 1162
    .line 1163
    const/16 v5, 0x1f

    .line 1164
    .line 1165
    if-lt v4, v5, :cond_1f

    .line 1166
    .line 1167
    const v4, 0x79b3d9dd    # 1.1672999E35f

    .line 1168
    .line 1169
    .line 1170
    invoke-virtual {v12, v4}, Lz0/q;->P(I)V

    .line 1171
    .line 1172
    .line 1173
    const/high16 v6, 0x3f800000    # 1.0f

    .line 1174
    .line 1175
    invoke-static {v0, v6}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v4

    .line 1179
    int-to-float v5, v2

    .line 1180
    invoke-static {v4, v5, v5, v3}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v4

    .line 1184
    const/high16 v5, 0x3e800000    # 0.25f

    .line 1185
    .line 1186
    invoke-static {v4, v5}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 1187
    .line 1188
    .line 1189
    move-result-object v4

    .line 1190
    const v5, 0x7fcc2aa2

    .line 1191
    .line 1192
    .line 1193
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 1194
    .line 1195
    .line 1196
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v5

    .line 1200
    if-ne v5, v15, :cond_1e

    .line 1201
    .line 1202
    new-instance v5, LE8/a;

    .line 1203
    .line 1204
    const/4 v6, 0x6

    .line 1205
    invoke-direct {v5, v1, v6}, LE8/a;-><init>(Ljava/lang/Object;I)V

    .line 1206
    .line 1207
    .line 1208
    invoke-virtual {v12, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1209
    .line 1210
    .line 1211
    :cond_1e
    check-cast v5, Loi/l;

    .line 1212
    .line 1213
    const/4 v14, 0x0

    .line 1214
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 1215
    .line 1216
    .line 1217
    const/16 v10, 0x30

    .line 1218
    .line 1219
    invoke-static {v4, v5, v12, v10}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 1220
    .line 1221
    .line 1222
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 1223
    .line 1224
    .line 1225
    goto :goto_b

    .line 1226
    :cond_1f
    const v1, 0x79c0498a

    .line 1227
    .line 1228
    .line 1229
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 1230
    .line 1231
    .line 1232
    const v1, 0x7fcc6fd4

    .line 1233
    .line 1234
    .line 1235
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 1236
    .line 1237
    .line 1238
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v1

    .line 1242
    if-ne v1, v15, :cond_20

    .line 1243
    .line 1244
    new-instance v1, LBc/a;

    .line 1245
    .line 1246
    const/4 v4, 0x7

    .line 1247
    invoke-direct {v1, v4}, LBc/a;-><init>(I)V

    .line 1248
    .line 1249
    .line 1250
    invoke-virtual {v12, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1251
    .line 1252
    .line 1253
    :cond_20
    check-cast v1, Loi/l;

    .line 1254
    .line 1255
    const/4 v14, 0x0

    .line 1256
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 1257
    .line 1258
    .line 1259
    invoke-static {v0, v1}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 1260
    .line 1261
    .line 1262
    move-result-object v7

    .line 1263
    const v1, 0x7f08048e

    .line 1264
    .line 1265
    .line 1266
    const/4 v6, 0x6

    .line 1267
    invoke-static {v1, v12, v6}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 1268
    .line 1269
    .line 1270
    move-result-object v5

    .line 1271
    const/4 v10, 0x0

    .line 1272
    const/4 v11, 0x0

    .line 1273
    const-string v6, ""

    .line 1274
    .line 1275
    const/4 v8, 0x0

    .line 1276
    const/16 v13, 0x61b8

    .line 1277
    .line 1278
    const/16 v14, 0x68

    .line 1279
    .line 1280
    invoke-static/range {v5 .. v14}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 1281
    .line 1282
    .line 1283
    const/4 v14, 0x0

    .line 1284
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 1285
    .line 1286
    .line 1287
    :goto_b
    invoke-static/range {p3 .. p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v1

    .line 1291
    new-instance v4, LV0/y;

    .line 1292
    .line 1293
    move-wide/from16 v5, v28

    .line 1294
    .line 1295
    invoke-direct {v4, v5, v6}, LV0/y;-><init>(J)V

    .line 1296
    .line 1297
    .line 1298
    new-instance v5, Lkotlin/Pair;

    .line 1299
    .line 1300
    invoke-direct {v5, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1301
    .line 1302
    .line 1303
    const v1, 0x3f0d0e56    # 0.551f

    .line 1304
    .line 1305
    .line 1306
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v1

    .line 1310
    sget-wide v6, LV0/y;->h:J

    .line 1311
    .line 1312
    new-instance v4, LV0/y;

    .line 1313
    .line 1314
    invoke-direct {v4, v6, v7}, LV0/y;-><init>(J)V

    .line 1315
    .line 1316
    .line 1317
    new-instance v8, Lkotlin/Pair;

    .line 1318
    .line 1319
    invoke-direct {v8, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1320
    .line 1321
    .line 1322
    const/high16 v1, 0x3f800000    # 1.0f

    .line 1323
    .line 1324
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1325
    .line 1326
    .line 1327
    move-result-object v4

    .line 1328
    new-instance v9, LV0/y;

    .line 1329
    .line 1330
    invoke-direct {v9, v6, v7}, LV0/y;-><init>(J)V

    .line 1331
    .line 1332
    .line 1333
    new-instance v6, Lkotlin/Pair;

    .line 1334
    .line 1335
    invoke-direct {v6, v4, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1336
    .line 1337
    .line 1338
    filled-new-array {v5, v8, v6}, [Lkotlin/Pair;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v4

    .line 1342
    invoke-static {v0, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 1343
    .line 1344
    .line 1345
    move-result-object v0

    .line 1346
    int-to-float v1, v2

    .line 1347
    invoke-static {v0, v1, v1, v3}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v0

    .line 1351
    const v1, 0x7fcccb60

    .line 1352
    .line 1353
    .line 1354
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 1355
    .line 1356
    .line 1357
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v1

    .line 1361
    if-ne v1, v15, :cond_21

    .line 1362
    .line 1363
    new-instance v1, LBc/b;

    .line 1364
    .line 1365
    const/4 v2, 0x7

    .line 1366
    invoke-direct {v1, v2}, LBc/b;-><init>(I)V

    .line 1367
    .line 1368
    .line 1369
    invoke-virtual {v12, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1370
    .line 1371
    .line 1372
    :cond_21
    check-cast v1, Loi/l;

    .line 1373
    .line 1374
    const/4 v14, 0x0

    .line 1375
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 1376
    .line 1377
    .line 1378
    invoke-static {v0, v1}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v0

    .line 1382
    const v1, 0x7fcce167

    .line 1383
    .line 1384
    .line 1385
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 1386
    .line 1387
    .line 1388
    invoke-virtual {v12, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1389
    .line 1390
    .line 1391
    move-result v1

    .line 1392
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 1393
    .line 1394
    .line 1395
    move-result-object v2

    .line 1396
    if-nez v1, :cond_22

    .line 1397
    .line 1398
    if-ne v2, v15, :cond_23

    .line 1399
    .line 1400
    :cond_22
    new-instance v2, LY9/i;

    .line 1401
    .line 1402
    const/16 v1, 0x8

    .line 1403
    .line 1404
    invoke-direct {v2, v4, v1}, LY9/i;-><init>(Ljava/lang/Object;I)V

    .line 1405
    .line 1406
    .line 1407
    invoke-virtual {v12, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1408
    .line 1409
    .line 1410
    :cond_23
    check-cast v2, Loi/l;

    .line 1411
    .line 1412
    const/4 v14, 0x0

    .line 1413
    invoke-virtual {v12, v14}, Lz0/q;->Y(Z)V

    .line 1414
    .line 1415
    .line 1416
    invoke-static {v0, v2, v12, v14}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 1417
    .line 1418
    .line 1419
    const/4 v0, 0x1

    .line 1420
    invoke-virtual {v12, v0}, Lz0/q;->Y(Z)V

    .line 1421
    .line 1422
    .line 1423
    :goto_c
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v0

    .line 1427
    if-eqz v0, :cond_24

    .line 1428
    .line 1429
    new-instance v1, Lfc/i;

    .line 1430
    .line 1431
    move-object/from16 v2, p0

    .line 1432
    .line 1433
    move/from16 v3, p1

    .line 1434
    .line 1435
    move-object/from16 v4, p2

    .line 1436
    .line 1437
    move/from16 v5, p4

    .line 1438
    .line 1439
    invoke-direct {v1, v2, v3, v4, v5}, Lfc/i;-><init>(Ljava/util/List;ZLoi/l;I)V

    .line 1440
    .line 1441
    .line 1442
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 1443
    .line 1444
    :cond_24
    return-void
.end method
