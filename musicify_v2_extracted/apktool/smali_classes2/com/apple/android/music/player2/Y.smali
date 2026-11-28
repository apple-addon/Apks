.class public final Lcom/apple/android/music/player2/Y;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;Loi/a;Lz0/n;I)V
    .locals 60
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

    .line 2
    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const-string v1, "onVolumeMuteToggleClick"

    .line 7
    .line 8
    invoke-static {v15, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "onExitClick"

    .line 12
    .line 13
    invoke-static {v13, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v1, -0x72832cd4

    .line 17
    .line 18
    .line 19
    move-object/from16 v2, p2

    .line 20
    .line 21
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x2

    .line 34
    :goto_0
    or-int v2, p3, v2

    .line 35
    .line 36
    invoke-virtual {v1, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_1

    .line 41
    .line 42
    const/16 v5, 0x20

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/16 v5, 0x10

    .line 46
    .line 47
    :goto_1
    or-int/2addr v2, v5

    .line 48
    and-int/lit8 v2, v2, 0x13

    .line 49
    .line 50
    const/16 v5, 0x12

    .line 51
    .line 52
    if-ne v2, v5, :cond_3

    .line 53
    .line 54
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-nez v2, :cond_2

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 62
    .line 63
    .line 64
    move-object v8, v1

    .line 65
    move-object v1, v13

    .line 66
    move-object v0, v15

    .line 67
    goto/16 :goto_12

    .line 68
    .line 69
    :cond_3
    :goto_2
    invoke-static {v1}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    if-eqz v2, :cond_27

    .line 74
    .line 75
    instance-of v5, v2, Landroidx/lifecycle/q;

    .line 76
    .line 77
    if-eqz v5, :cond_4

    .line 78
    .line 79
    move-object v5, v2

    .line 80
    check-cast v5, Landroidx/lifecycle/q;

    .line 81
    .line 82
    invoke-interface {v5}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    goto :goto_3

    .line 87
    :cond_4
    sget-object v5, Ls3/a$a;->b:Ls3/a$a;

    .line 88
    .line 89
    :goto_3
    sget-object v6, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 90
    .line 91
    const-class v7, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 92
    .line 93
    invoke-virtual {v6, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    invoke-static {v6, v2, v5, v1}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    move-object v12, v2

    .line 102
    check-cast v12, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 103
    .line 104
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 105
    .line 106
    const/high16 v5, 0x3f800000    # 1.0f

    .line 107
    .line 108
    invoke-static {v2, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    sget-object v7, LO0/c$a;->a:LO0/e;

    .line 113
    .line 114
    invoke-static {v7, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    iget-wide v8, v1, Lz0/q;->T:J

    .line 119
    .line 120
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 121
    .line 122
    .line 123
    move-result v8

    .line 124
    invoke-virtual {v1}, Lz0/q;->T()Lz0/J0;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    invoke-static {v6, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 133
    .line 134
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 138
    .line 139
    invoke-virtual {v1}, Lz0/q;->G()V

    .line 140
    .line 141
    .line 142
    iget-boolean v11, v1, Lz0/q;->S:Z

    .line 143
    .line 144
    if-eqz v11, :cond_5

    .line 145
    .line 146
    invoke-virtual {v1, v10}, Lz0/q;->H(Loi/a;)V

    .line 147
    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_5
    invoke-virtual {v1}, Lz0/q;->r()V

    .line 151
    .line 152
    .line 153
    :goto_4
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 154
    .line 155
    invoke-static {v7, v11, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 156
    .line 157
    .line 158
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 159
    .line 160
    invoke-static {v9, v7, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 161
    .line 162
    .line 163
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 168
    .line 169
    invoke-static {v1, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 170
    .line 171
    .line 172
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 173
    .line 174
    invoke-static {v1, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 175
    .line 176
    .line 177
    sget-object v14, Lo1/g$a;->d:Lo1/g$a$d;

    .line 178
    .line 179
    invoke-static {v6, v14, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 180
    .line 181
    .line 182
    sget-object v6, LS/q;->a:LS/q;

    .line 183
    .line 184
    const/16 p2, 0x4

    .line 185
    .line 186
    const v3, 0x7f06003f

    .line 187
    .line 188
    .line 189
    invoke-static {v1, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 190
    .line 191
    .line 192
    move-result-wide v16

    .line 193
    const v3, 0x7f060467

    .line 194
    .line 195
    .line 196
    invoke-static {v1, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 197
    .line 198
    .line 199
    move-result-wide v18

    .line 200
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 201
    .line 202
    invoke-virtual {v1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    check-cast v3, Lbc/a;

    .line 207
    .line 208
    const/16 v20, 0x2

    .line 209
    .line 210
    iget-wide v4, v3, Lbc/a;->C:J

    .line 211
    .line 212
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 213
    .line 214
    invoke-virtual {v1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v22

    .line 218
    move/from16 v23, v0

    .line 219
    .line 220
    move-object/from16 v0, v22

    .line 221
    .line 222
    check-cast v0, Lbc/l;

    .line 223
    .line 224
    iget v0, v0, Lbc/l;->b:F

    .line 225
    .line 226
    move-object/from16 v22, v2

    .line 227
    .line 228
    const-string v2, "playPauseSwitcherId"

    .line 229
    .line 230
    move-wide/from16 v34, v4

    .line 231
    .line 232
    const-string v4, "fastForwardId"

    .line 233
    .line 234
    const-string v5, "rewindId"

    .line 235
    .line 236
    move-object/from16 v36, v6

    .line 237
    .line 238
    const-string v6, "exitId"

    .line 239
    .line 240
    move-object/from16 v37, v7

    .line 241
    .line 242
    const-string v7, "volumeMuteSwitcherId"

    .line 243
    .line 244
    filled-new-array {v5, v2, v4, v6, v7}, [Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    aget-object v5, v2, v23

    .line 249
    .line 250
    const/4 v4, 0x1

    .line 251
    aget-object v6, v2, v4

    .line 252
    .line 253
    aget-object v7, v2, v20

    .line 254
    .line 255
    move-object/from16 v24, v2

    .line 256
    .line 257
    const/16 v38, 0x3

    .line 258
    .line 259
    aget-object v2, v24, v38

    .line 260
    .line 261
    aget-object v4, v24, p2

    .line 262
    .line 263
    sget-object v24, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 264
    .line 265
    move-object/from16 p2, v8

    .line 266
    .line 267
    invoke-static {v1}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 268
    .line 269
    .line 270
    move-result-object v8

    .line 271
    iget-object v8, v8, LS/w1;->m:LS/k1;

    .line 272
    .line 273
    invoke-static {v8, v1}, LS/x1;->b(LS/t1;Lz0/n;)LS/m0;

    .line 274
    .line 275
    .line 276
    move-result-object v8

    .line 277
    invoke-virtual {v8}, LS/m0;->d()F

    .line 278
    .line 279
    .line 280
    move-result v8

    .line 281
    invoke-virtual {v1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v24

    .line 285
    move-object/from16 v40, v9

    .line 286
    .line 287
    move-object/from16 v9, v24

    .line 288
    .line 289
    check-cast v9, Lbc/l;

    .line 290
    .line 291
    iget v9, v9, Lbc/l;->y:F

    .line 292
    .line 293
    invoke-virtual {v1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v24

    .line 297
    move-object/from16 v41, v3

    .line 298
    .line 299
    move-object/from16 v3, v24

    .line 300
    .line 301
    check-cast v3, Lbc/l;

    .line 302
    .line 303
    iget v3, v3, Lbc/l;->z:F

    .line 304
    .line 305
    move-object/from16 v42, v10

    .line 306
    .line 307
    const v10, -0x97cdafb

    .line 308
    .line 309
    .line 310
    invoke-virtual {v1, v10}, Lz0/q;->P(I)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v1, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v10

    .line 317
    invoke-virtual {v1, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v24

    .line 321
    or-int v10, v10, v24

    .line 322
    .line 323
    invoke-virtual {v1, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v24

    .line 327
    or-int v10, v10, v24

    .line 328
    .line 329
    invoke-virtual {v1, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v24

    .line 333
    or-int v10, v10, v24

    .line 334
    .line 335
    invoke-virtual {v1, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v24

    .line 339
    or-int v10, v10, v24

    .line 340
    .line 341
    invoke-virtual {v1, v8}, Lz0/q;->d(F)Z

    .line 342
    .line 343
    .line 344
    move-result v24

    .line 345
    or-int v10, v10, v24

    .line 346
    .line 347
    invoke-virtual {v1, v9}, Lz0/q;->d(F)Z

    .line 348
    .line 349
    .line 350
    move-result v24

    .line 351
    or-int v10, v10, v24

    .line 352
    .line 353
    invoke-virtual {v1, v3}, Lz0/q;->d(F)Z

    .line 354
    .line 355
    .line 356
    move-result v24

    .line 357
    or-int v10, v10, v24

    .line 358
    .line 359
    invoke-virtual {v1, v0}, Lz0/q;->d(F)Z

    .line 360
    .line 361
    .line 362
    move-result v24

    .line 363
    or-int v10, v10, v24

    .line 364
    .line 365
    move/from16 v33, v0

    .line 366
    .line 367
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    move-object/from16 v28, v2

    .line 372
    .line 373
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 374
    .line 375
    if-nez v10, :cond_7

    .line 376
    .line 377
    if-ne v0, v2, :cond_6

    .line 378
    .line 379
    goto :goto_5

    .line 380
    :cond_6
    move-object/from16 v29, v4

    .line 381
    .line 382
    move-object v8, v6

    .line 383
    move-object/from16 v27, v7

    .line 384
    .line 385
    goto :goto_6

    .line 386
    :cond_7
    :goto_5
    new-instance v24, Lcom/apple/android/music/player2/L;

    .line 387
    .line 388
    move/from16 v32, v3

    .line 389
    .line 390
    move-object/from16 v29, v4

    .line 391
    .line 392
    move-object/from16 v25, v5

    .line 393
    .line 394
    move-object/from16 v26, v6

    .line 395
    .line 396
    move-object/from16 v27, v7

    .line 397
    .line 398
    move/from16 v30, v8

    .line 399
    .line 400
    move/from16 v31, v9

    .line 401
    .line 402
    invoke-direct/range {v24 .. v33}, Lcom/apple/android/music/player2/L;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFFF)V

    .line 403
    .line 404
    .line 405
    move-object/from16 v0, v24

    .line 406
    .line 407
    move-object/from16 v8, v26

    .line 408
    .line 409
    invoke-virtual {v1, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    :goto_6
    check-cast v0, Loi/l;

    .line 413
    .line 414
    move/from16 v3, v23

    .line 415
    .line 416
    invoke-virtual {v1, v3}, Lz0/q;->Y(Z)V

    .line 417
    .line 418
    .line 419
    new-instance v3, LU1/x;

    .line 420
    .line 421
    invoke-direct {v3, v0}, LU1/x;-><init>(Loi/l;)V

    .line 422
    .line 423
    .line 424
    const v0, -0x97bedda

    .line 425
    .line 426
    .line 427
    invoke-virtual {v1, v0}, Lz0/q;->P(I)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    if-ne v0, v2, :cond_8

    .line 435
    .line 436
    new-instance v0, LI/b0;

    .line 437
    .line 438
    invoke-virtual {v12}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getArePlayerControlsVisible()Z

    .line 439
    .line 440
    .line 441
    move-result v4

    .line 442
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 443
    .line 444
    .line 445
    move-result-object v4

    .line 446
    invoke-direct {v0, v4}, LI/b0;-><init>(Ljava/lang/Object;)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v1, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 450
    .line 451
    .line 452
    :cond_8
    check-cast v0, LI/b0;

    .line 453
    .line 454
    const/4 v4, 0x0

    .line 455
    invoke-virtual {v1, v4}, Lz0/q;->Y(Z)V

    .line 456
    .line 457
    .line 458
    invoke-virtual {v12}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getArePlayerControlsVisible()Z

    .line 459
    .line 460
    .line 461
    move-result v4

    .line 462
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 463
    .line 464
    .line 465
    move-result-object v4

    .line 466
    invoke-virtual {v0, v4}, LI/b0;->I(Ljava/lang/Boolean;)V

    .line 467
    .line 468
    .line 469
    const v4, -0x97bd35a

    .line 470
    .line 471
    .line 472
    invoke-virtual {v1, v4}, Lz0/q;->P(I)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v4

    .line 479
    if-ne v4, v2, :cond_9

    .line 480
    .line 481
    new-instance v4, LI/b0;

    .line 482
    .line 483
    invoke-virtual {v12}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getArePlayerControlsVisible()Z

    .line 484
    .line 485
    .line 486
    move-result v6

    .line 487
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 488
    .line 489
    .line 490
    move-result-object v6

    .line 491
    invoke-direct {v4, v6}, LI/b0;-><init>(Ljava/lang/Object;)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v1, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 495
    .line 496
    .line 497
    :cond_9
    check-cast v4, LI/b0;

    .line 498
    .line 499
    const/4 v6, 0x0

    .line 500
    invoke-virtual {v1, v6}, Lz0/q;->Y(Z)V

    .line 501
    .line 502
    .line 503
    invoke-virtual {v12}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getArePlayerControlsVisible()Z

    .line 504
    .line 505
    .line 506
    move-result v6

    .line 507
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 508
    .line 509
    .line 510
    move-result-object v6

    .line 511
    invoke-virtual {v4, v6}, LI/b0;->I(Ljava/lang/Boolean;)V

    .line 512
    .line 513
    .line 514
    const v6, -0x97bb93a

    .line 515
    .line 516
    .line 517
    invoke-virtual {v1, v6}, Lz0/q;->P(I)V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v6

    .line 524
    if-ne v6, v2, :cond_a

    .line 525
    .line 526
    new-instance v6, LI/b0;

    .line 527
    .line 528
    invoke-virtual {v12}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getArePlayerControlsVisible()Z

    .line 529
    .line 530
    .line 531
    move-result v7

    .line 532
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 533
    .line 534
    .line 535
    move-result-object v7

    .line 536
    invoke-direct {v6, v7}, LI/b0;-><init>(Ljava/lang/Object;)V

    .line 537
    .line 538
    .line 539
    invoke-virtual {v1, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 540
    .line 541
    .line 542
    :cond_a
    check-cast v6, LI/b0;

    .line 543
    .line 544
    const/4 v7, 0x0

    .line 545
    invoke-virtual {v1, v7}, Lz0/q;->Y(Z)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v12}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getArePlayerControlsVisible()Z

    .line 549
    .line 550
    .line 551
    move-result v7

    .line 552
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 553
    .line 554
    .line 555
    move-result-object v7

    .line 556
    invoke-virtual {v6, v7}, LI/b0;->I(Ljava/lang/Boolean;)V

    .line 557
    .line 558
    .line 559
    const v7, -0x97b867f

    .line 560
    .line 561
    .line 562
    invoke-virtual {v1, v7}, Lz0/q;->P(I)V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v7

    .line 569
    if-ne v7, v2, :cond_b

    .line 570
    .line 571
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 572
    .line 573
    invoke-static {v7}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 574
    .line 575
    .line 576
    move-result-object v7

    .line 577
    invoke-virtual {v1, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 578
    .line 579
    .line 580
    :cond_b
    check-cast v7, Lz0/t0;

    .line 581
    .line 582
    const/4 v9, 0x0

    .line 583
    invoke-virtual {v1, v9}, Lz0/q;->Y(Z)V

    .line 584
    .line 585
    .line 586
    invoke-virtual {v0}, LI/b0;->C()Z

    .line 587
    .line 588
    .line 589
    move-result v10

    .line 590
    if-eqz v10, :cond_c

    .line 591
    .line 592
    iget-object v10, v0, LI/b0;->b:Lz0/C0;

    .line 593
    .line 594
    invoke-virtual {v10}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    move-result-object v10

    .line 598
    check-cast v10, Ljava/lang/Boolean;

    .line 599
    .line 600
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 601
    .line 602
    .line 603
    move-result v10

    .line 604
    if-eqz v10, :cond_c

    .line 605
    .line 606
    invoke-virtual {v4}, LI/b0;->C()Z

    .line 607
    .line 608
    .line 609
    move-result v10

    .line 610
    if-eqz v10, :cond_c

    .line 611
    .line 612
    iget-object v10, v4, LI/b0;->b:Lz0/C0;

    .line 613
    .line 614
    invoke-virtual {v10}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    move-result-object v10

    .line 618
    check-cast v10, Ljava/lang/Boolean;

    .line 619
    .line 620
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 621
    .line 622
    .line 623
    move-result v10

    .line 624
    if-eqz v10, :cond_c

    .line 625
    .line 626
    invoke-virtual {v6}, LI/b0;->C()Z

    .line 627
    .line 628
    .line 629
    move-result v10

    .line 630
    if-eqz v10, :cond_c

    .line 631
    .line 632
    iget-object v10, v6, LI/b0;->b:Lz0/C0;

    .line 633
    .line 634
    invoke-virtual {v10}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v10

    .line 638
    check-cast v10, Ljava/lang/Boolean;

    .line 639
    .line 640
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 641
    .line 642
    .line 643
    move-result v10

    .line 644
    if-eqz v10, :cond_c

    .line 645
    .line 646
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 647
    .line 648
    invoke-interface {v7, v10}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 649
    .line 650
    .line 651
    :cond_c
    sget-object v23, LH/M0;->a:LH/N0;

    .line 652
    .line 653
    sget-object v24, LH/O0;->a:LH/P0;

    .line 654
    .line 655
    move-object v10, v0

    .line 656
    new-instance v0, Lcom/apple/android/music/player2/Y$a;

    .line 657
    .line 658
    move-object/from16 v50, p2

    .line 659
    .line 660
    move-object/from16 v43, v1

    .line 661
    .line 662
    move-object/from16 v55, v2

    .line 663
    .line 664
    move-object/from16 v47, v11

    .line 665
    .line 666
    move-object/from16 v51, v14

    .line 667
    .line 668
    move-wide/from16 v1, v16

    .line 669
    .line 670
    move-object/from16 v45, v22

    .line 671
    .line 672
    move-object/from16 v11, v27

    .line 673
    .line 674
    move-object/from16 v14, v29

    .line 675
    .line 676
    move/from16 v54, v33

    .line 677
    .line 678
    move-object/from16 v52, v36

    .line 679
    .line 680
    move-object/from16 v48, v37

    .line 681
    .line 682
    move-object/from16 v49, v40

    .line 683
    .line 684
    move-object/from16 v53, v41

    .line 685
    .line 686
    move-object/from16 v46, v42

    .line 687
    .line 688
    move-object/from16 v16, v7

    .line 689
    .line 690
    move-object/from16 v17, v10

    .line 691
    .line 692
    move-wide/from16 v9, v34

    .line 693
    .line 694
    move-wide/from16 v58, v18

    .line 695
    .line 696
    move-object/from16 v18, v4

    .line 697
    .line 698
    move-object/from16 v19, v6

    .line 699
    .line 700
    move-object v4, v12

    .line 701
    move-wide/from16 v6, v58

    .line 702
    .line 703
    move-object/from16 v12, v28

    .line 704
    .line 705
    invoke-direct/range {v0 .. v16}, Lcom/apple/android/music/player2/Y$a;-><init>(JLU1/x;Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Loi/a;Ljava/lang/String;Loi/a;Lz0/t0;)V

    .line 706
    .line 707
    .line 708
    move-object v2, v0

    .line 709
    move-object v12, v4

    .line 710
    move-object v1, v13

    .line 711
    move-object v0, v15

    .line 712
    move-wide v10, v6

    .line 713
    const v3, -0x95ec672

    .line 714
    .line 715
    .line 716
    move-object/from16 v8, v43

    .line 717
    .line 718
    const/4 v13, 0x1

    .line 719
    invoke-static {v3, v13, v2, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 720
    .line 721
    .line 722
    move-result-object v7

    .line 723
    const/4 v3, 0x0

    .line 724
    const/4 v6, 0x0

    .line 725
    const/high16 v9, 0x30000

    .line 726
    .line 727
    move-object/from16 v2, v17

    .line 728
    .line 729
    move-object/from16 v4, v23

    .line 730
    .line 731
    move-object/from16 v5, v24

    .line 732
    .line 733
    invoke-static/range {v2 .. v9}, LH/S;->b(LI/b0;LO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;I)V

    .line 734
    .line 735
    .line 736
    const v2, -0x9775c9f

    .line 737
    .line 738
    .line 739
    invoke-virtual {v8, v2}, Lz0/q;->P(I)V

    .line 740
    .line 741
    .line 742
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v2

    .line 746
    move-object/from16 v14, v55

    .line 747
    .line 748
    if-ne v2, v14, :cond_d

    .line 749
    .line 750
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 751
    .line 752
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 753
    .line 754
    .line 755
    move-result-object v2

    .line 756
    invoke-virtual {v8, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 757
    .line 758
    .line 759
    :cond_d
    move-object v15, v2

    .line 760
    check-cast v15, Lz0/t0;

    .line 761
    .line 762
    const/4 v9, 0x0

    .line 763
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 764
    .line 765
    .line 766
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 767
    .line 768
    .line 769
    move-result-object v2

    .line 770
    check-cast v2, Ljava/lang/Boolean;

    .line 771
    .line 772
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 773
    .line 774
    .line 775
    move-result v2

    .line 776
    if-eqz v2, :cond_e

    .line 777
    .line 778
    sget v2, Lcom/apple/android/music/player2/K;->b:F

    .line 779
    .line 780
    const/4 v3, 0x2

    .line 781
    int-to-float v4, v3

    .line 782
    mul-float/2addr v2, v4

    .line 783
    goto :goto_7

    .line 784
    :cond_e
    const/4 v3, 0x2

    .line 785
    sget v2, Lcom/apple/android/music/player2/K;->b:F

    .line 786
    .line 787
    :goto_7
    const/high16 v4, 0x43480000    # 200.0f

    .line 788
    .line 789
    const/4 v5, 0x5

    .line 790
    const/4 v6, 0x0

    .line 791
    const/4 v7, 0x0

    .line 792
    invoke-static {v6, v4, v7, v5}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 793
    .line 794
    .line 795
    move-result-object v4

    .line 796
    move-object v5, v7

    .line 797
    const/16 v7, 0x8

    .line 798
    .line 799
    move/from16 v44, v3

    .line 800
    .line 801
    move-object v3, v4

    .line 802
    const-string v4, "timeSliderHeight"

    .line 803
    .line 804
    const/16 v6, 0x1b0

    .line 805
    .line 806
    move-object v13, v5

    .line 807
    move-object v5, v8

    .line 808
    move/from16 v8, v44

    .line 809
    .line 810
    invoke-static/range {v2 .. v7}, LI/g;->a(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 811
    .line 812
    .line 813
    move-result-object v17

    .line 814
    sget-object v2, LO0/c$a;->h:LO0/e;

    .line 815
    .line 816
    move-object/from16 v3, v45

    .line 817
    .line 818
    move-object/from16 v4, v52

    .line 819
    .line 820
    invoke-virtual {v4, v3, v2}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 821
    .line 822
    .line 823
    move-result-object v20

    .line 824
    invoke-static {v5}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 825
    .line 826
    .line 827
    move-result-object v2

    .line 828
    iget-object v2, v2, LS/w1;->m:LS/k1;

    .line 829
    .line 830
    invoke-static {v2, v5}, LS/x1;->b(LS/t1;Lz0/n;)LS/m0;

    .line 831
    .line 832
    .line 833
    move-result-object v2

    .line 834
    invoke-virtual {v2}, LS/m0;->a()F

    .line 835
    .line 836
    .line 837
    move-result v2

    .line 838
    move-object/from16 v3, v53

    .line 839
    .line 840
    invoke-virtual {v5, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 841
    .line 842
    .line 843
    move-result-object v3

    .line 844
    check-cast v3, Lbc/l;

    .line 845
    .line 846
    iget v3, v3, Lbc/l;->A:F

    .line 847
    .line 848
    cmpg-float v4, v2, v3

    .line 849
    .line 850
    if-gez v4, :cond_f

    .line 851
    .line 852
    move v2, v3

    .line 853
    :cond_f
    invoke-interface/range {v17 .. v17}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 854
    .line 855
    .line 856
    move-result-object v3

    .line 857
    check-cast v3, LO1/f;

    .line 858
    .line 859
    iget v3, v3, LO1/f;->a:F

    .line 860
    .line 861
    sget v4, Lcom/apple/android/music/player2/K;->b:F

    .line 862
    .line 863
    sub-float/2addr v3, v4

    .line 864
    int-to-float v4, v8

    .line 865
    div-float/2addr v3, v4

    .line 866
    sub-float v24, v2, v3

    .line 867
    .line 868
    const/16 v22, 0x0

    .line 869
    .line 870
    const/16 v23, 0x0

    .line 871
    .line 872
    const/16 v21, 0x0

    .line 873
    .line 874
    const/16 v25, 0x7

    .line 875
    .line 876
    invoke-static/range {v20 .. v25}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 877
    .line 878
    .line 879
    move-result-object v2

    .line 880
    const/high16 v3, 0x3f800000    # 1.0f

    .line 881
    .line 882
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 883
    .line 884
    .line 885
    move-result-object v2

    .line 886
    sget-object v3, LS/e;->c:LS/e$l;

    .line 887
    .line 888
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 889
    .line 890
    invoke-static {v3, v4, v5, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 891
    .line 892
    .line 893
    move-result-object v3

    .line 894
    iget-wide v6, v5, Lz0/q;->T:J

    .line 895
    .line 896
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 897
    .line 898
    .line 899
    move-result v4

    .line 900
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 901
    .line 902
    .line 903
    move-result-object v6

    .line 904
    invoke-static {v2, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 905
    .line 906
    .line 907
    move-result-object v2

    .line 908
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 909
    .line 910
    .line 911
    iget-boolean v7, v5, Lz0/q;->S:Z

    .line 912
    .line 913
    if-eqz v7, :cond_10

    .line 914
    .line 915
    move-object/from16 v7, v46

    .line 916
    .line 917
    invoke-virtual {v5, v7}, Lz0/q;->H(Loi/a;)V

    .line 918
    .line 919
    .line 920
    :goto_8
    move-object/from16 v7, v47

    .line 921
    .line 922
    goto :goto_9

    .line 923
    :cond_10
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 924
    .line 925
    .line 926
    goto :goto_8

    .line 927
    :goto_9
    invoke-static {v3, v7, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 928
    .line 929
    .line 930
    move-object/from16 v3, v48

    .line 931
    .line 932
    invoke-static {v6, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 933
    .line 934
    .line 935
    move-object/from16 v3, v49

    .line 936
    .line 937
    move-object/from16 v6, v50

    .line 938
    .line 939
    invoke-static {v4, v5, v3, v5, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 940
    .line 941
    .line 942
    move-object/from16 v3, v51

    .line 943
    .line 944
    invoke-static {v2, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 945
    .line 946
    .line 947
    sget v2, Lcom/apple/android/music/player2/K;->a:F

    .line 948
    .line 949
    invoke-static {v2, v5}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 950
    .line 951
    .line 952
    move-result v2

    .line 953
    const v3, 0x6ade8087

    .line 954
    .line 955
    .line 956
    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 957
    .line 958
    .line 959
    invoke-static/range {v16 .. v16}, Lcom/apple/android/music/player2/Y;->b(Lz0/t0;)Z

    .line 960
    .line 961
    .line 962
    move-result v3

    .line 963
    if-eqz v3, :cond_11

    .line 964
    .line 965
    const/4 v3, 0x3

    .line 966
    invoke-static {v13, v3}, LH/p0;->e(LI/E;I)LH/N0;

    .line 967
    .line 968
    .line 969
    move-result-object v4

    .line 970
    goto :goto_a

    .line 971
    :cond_11
    const/4 v3, 0x3

    .line 972
    invoke-static {v13, v3}, LH/p0;->e(LI/E;I)LH/N0;

    .line 973
    .line 974
    .line 975
    move-result-object v4

    .line 976
    const v6, 0x6ade943b

    .line 977
    .line 978
    .line 979
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    .line 980
    .line 981
    .line 982
    invoke-virtual {v5, v2}, Lz0/q;->e(I)Z

    .line 983
    .line 984
    .line 985
    move-result v6

    .line 986
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 987
    .line 988
    .line 989
    move-result-object v7

    .line 990
    if-nez v6, :cond_12

    .line 991
    .line 992
    if-ne v7, v14, :cond_13

    .line 993
    .line 994
    :cond_12
    new-instance v7, Lcom/apple/android/music/player2/M;

    .line 995
    .line 996
    invoke-direct {v7, v2}, Lcom/apple/android/music/player2/M;-><init>(I)V

    .line 997
    .line 998
    .line 999
    invoke-virtual {v5, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1000
    .line 1001
    .line 1002
    :cond_13
    check-cast v7, Loi/l;

    .line 1003
    .line 1004
    invoke-virtual {v5, v9}, Lz0/q;->Y(Z)V

    .line 1005
    .line 1006
    .line 1007
    const/4 v6, 0x1

    .line 1008
    invoke-static {v7, v6}, LH/p0;->k(Loi/l;I)LH/N0;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v7

    .line 1012
    invoke-virtual {v4, v7}, LH/M0;->b(LH/M0;)LH/N0;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v4

    .line 1016
    :goto_a
    invoke-virtual {v5, v9}, Lz0/q;->Y(Z)V

    .line 1017
    .line 1018
    .line 1019
    const v6, 0x6adea749

    .line 1020
    .line 1021
    .line 1022
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    .line 1023
    .line 1024
    .line 1025
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v6

    .line 1029
    check-cast v6, Ljava/lang/Boolean;

    .line 1030
    .line 1031
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1032
    .line 1033
    .line 1034
    move-result v6

    .line 1035
    if-eqz v6, :cond_14

    .line 1036
    .line 1037
    invoke-static {v13, v3}, LH/p0;->f(LI/E;I)LH/P0;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v6

    .line 1041
    const/4 v7, 0x1

    .line 1042
    goto :goto_b

    .line 1043
    :cond_14
    invoke-static {v13, v3}, LH/p0;->f(LI/E;I)LH/P0;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v6

    .line 1047
    const v7, 0x6adebb3b

    .line 1048
    .line 1049
    .line 1050
    invoke-virtual {v5, v7}, Lz0/q;->P(I)V

    .line 1051
    .line 1052
    .line 1053
    invoke-virtual {v5, v2}, Lz0/q;->e(I)Z

    .line 1054
    .line 1055
    .line 1056
    move-result v7

    .line 1057
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v3

    .line 1061
    if-nez v7, :cond_15

    .line 1062
    .line 1063
    if-ne v3, v14, :cond_16

    .line 1064
    .line 1065
    :cond_15
    new-instance v3, Lcom/apple/android/music/player2/M;

    .line 1066
    .line 1067
    invoke-direct {v3, v2}, Lcom/apple/android/music/player2/M;-><init>(I)V

    .line 1068
    .line 1069
    .line 1070
    invoke-virtual {v5, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1071
    .line 1072
    .line 1073
    :cond_16
    check-cast v3, Loi/l;

    .line 1074
    .line 1075
    invoke-virtual {v5, v9}, Lz0/q;->Y(Z)V

    .line 1076
    .line 1077
    .line 1078
    const/4 v7, 0x1

    .line 1079
    invoke-static {v3, v7}, LH/p0;->l(Loi/l;I)LH/P0;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v3

    .line 1083
    invoke-virtual {v6, v3}, LH/O0;->b(LH/O0;)LH/P0;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v6

    .line 1087
    :goto_b
    invoke-virtual {v5, v9}, Lz0/q;->Y(Z)V

    .line 1088
    .line 1089
    .line 1090
    new-instance v3, Lcom/apple/android/music/player2/Y$b;

    .line 1091
    .line 1092
    move/from16 v13, v54

    .line 1093
    .line 1094
    invoke-direct {v3, v13, v12}, Lcom/apple/android/music/player2/Y$b;-><init>(FLcom/apple/android/music/player2/FullScreenVideoViewModel;)V

    .line 1095
    .line 1096
    .line 1097
    const v8, -0x4dbf6a28

    .line 1098
    .line 1099
    .line 1100
    invoke-static {v8, v7, v3, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v3

    .line 1104
    move-object v7, v3

    .line 1105
    const/4 v3, 0x0

    .line 1106
    move-object v8, v5

    .line 1107
    move-object v5, v6

    .line 1108
    const/4 v6, 0x0

    .line 1109
    move/from16 v23, v9

    .line 1110
    .line 1111
    const v9, 0x180006

    .line 1112
    .line 1113
    .line 1114
    move/from16 v56, v2

    .line 1115
    .line 1116
    move-object/from16 v2, v18

    .line 1117
    .line 1118
    const/16 v44, 0x2

    .line 1119
    .line 1120
    move-object/from16 v18, v12

    .line 1121
    .line 1122
    const/4 v12, 0x3

    .line 1123
    invoke-static/range {v2 .. v9}, LH/S;->e(LI/b0;LO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;I)V

    .line 1124
    .line 1125
    .line 1126
    move-object v2, v8

    .line 1127
    move v3, v9

    .line 1128
    const v4, 0x6adf08a7

    .line 1129
    .line 1130
    .line 1131
    invoke-virtual {v2, v4}, Lz0/q;->P(I)V

    .line 1132
    .line 1133
    .line 1134
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v4

    .line 1138
    check-cast v4, Ljava/lang/Boolean;

    .line 1139
    .line 1140
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1141
    .line 1142
    .line 1143
    move-result v4

    .line 1144
    if-eqz v4, :cond_17

    .line 1145
    .line 1146
    const/4 v5, 0x0

    .line 1147
    invoke-static {v5, v12}, LH/p0;->e(LI/E;I)LH/N0;

    .line 1148
    .line 1149
    .line 1150
    move-result-object v4

    .line 1151
    move/from16 v5, v56

    .line 1152
    .line 1153
    const/4 v6, 0x0

    .line 1154
    goto :goto_c

    .line 1155
    :cond_17
    const/4 v5, 0x0

    .line 1156
    invoke-static {v5, v12}, LH/p0;->e(LI/E;I)LH/N0;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v4

    .line 1160
    const v5, 0x6adf1c5b

    .line 1161
    .line 1162
    .line 1163
    invoke-virtual {v2, v5}, Lz0/q;->P(I)V

    .line 1164
    .line 1165
    .line 1166
    move/from16 v5, v56

    .line 1167
    .line 1168
    invoke-virtual {v2, v5}, Lz0/q;->e(I)Z

    .line 1169
    .line 1170
    .line 1171
    move-result v6

    .line 1172
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v7

    .line 1176
    if-nez v6, :cond_18

    .line 1177
    .line 1178
    if-ne v7, v14, :cond_19

    .line 1179
    .line 1180
    :cond_18
    new-instance v7, Lcom/apple/android/music/player2/M;

    .line 1181
    .line 1182
    invoke-direct {v7, v5}, Lcom/apple/android/music/player2/M;-><init>(I)V

    .line 1183
    .line 1184
    .line 1185
    invoke-virtual {v2, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1186
    .line 1187
    .line 1188
    :cond_19
    check-cast v7, Loi/l;

    .line 1189
    .line 1190
    const/4 v6, 0x0

    .line 1191
    invoke-virtual {v2, v6}, Lz0/q;->Y(Z)V

    .line 1192
    .line 1193
    .line 1194
    const/4 v8, 0x1

    .line 1195
    invoke-static {v7, v8}, LH/p0;->k(Loi/l;I)LH/N0;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v7

    .line 1199
    invoke-virtual {v4, v7}, LH/M0;->b(LH/M0;)LH/N0;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v4

    .line 1203
    :goto_c
    invoke-virtual {v2, v6}, Lz0/q;->Y(Z)V

    .line 1204
    .line 1205
    .line 1206
    const v7, 0x6adf2f69

    .line 1207
    .line 1208
    .line 1209
    invoke-virtual {v2, v7}, Lz0/q;->P(I)V

    .line 1210
    .line 1211
    .line 1212
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v7

    .line 1216
    check-cast v7, Ljava/lang/Boolean;

    .line 1217
    .line 1218
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1219
    .line 1220
    .line 1221
    move-result v7

    .line 1222
    if-eqz v7, :cond_1a

    .line 1223
    .line 1224
    const/4 v7, 0x0

    .line 1225
    invoke-static {v7, v12}, LH/p0;->f(LI/E;I)LH/P0;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v8

    .line 1229
    const/4 v7, 0x1

    .line 1230
    :goto_d
    move-object/from16 v21, v8

    .line 1231
    .line 1232
    goto :goto_e

    .line 1233
    :cond_1a
    const/4 v7, 0x0

    .line 1234
    invoke-static {v7, v12}, LH/p0;->f(LI/E;I)LH/P0;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v8

    .line 1238
    const v7, 0x6adf435b

    .line 1239
    .line 1240
    .line 1241
    invoke-virtual {v2, v7}, Lz0/q;->P(I)V

    .line 1242
    .line 1243
    .line 1244
    invoke-virtual {v2, v5}, Lz0/q;->e(I)Z

    .line 1245
    .line 1246
    .line 1247
    move-result v7

    .line 1248
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v9

    .line 1252
    if-nez v7, :cond_1b

    .line 1253
    .line 1254
    if-ne v9, v14, :cond_1c

    .line 1255
    .line 1256
    :cond_1b
    new-instance v9, Lcom/apple/android/music/player2/M;

    .line 1257
    .line 1258
    invoke-direct {v9, v5}, Lcom/apple/android/music/player2/M;-><init>(I)V

    .line 1259
    .line 1260
    .line 1261
    invoke-virtual {v2, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1262
    .line 1263
    .line 1264
    :cond_1c
    check-cast v9, Loi/l;

    .line 1265
    .line 1266
    invoke-virtual {v2, v6}, Lz0/q;->Y(Z)V

    .line 1267
    .line 1268
    .line 1269
    const/4 v7, 0x1

    .line 1270
    invoke-static {v9, v7}, LH/p0;->l(Loi/l;I)LH/P0;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v9

    .line 1274
    invoke-virtual {v8, v9}, LH/O0;->b(LH/O0;)LH/P0;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v8

    .line 1278
    goto :goto_d

    .line 1279
    :goto_e
    invoke-virtual {v2, v6}, Lz0/q;->Y(Z)V

    .line 1280
    .line 1281
    .line 1282
    move/from16 v56, v5

    .line 1283
    .line 1284
    new-instance v5, Lcom/apple/android/music/player2/Y$c;

    .line 1285
    .line 1286
    move v12, v6

    .line 1287
    move-wide v8, v10

    .line 1288
    move v6, v13

    .line 1289
    move-wide/from16 v10, v34

    .line 1290
    .line 1291
    move/from16 v57, v56

    .line 1292
    .line 1293
    move v13, v7

    .line 1294
    move-object/from16 v7, v18

    .line 1295
    .line 1296
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/player2/Y$c;-><init>(FLcom/apple/android/music/player2/FullScreenVideoViewModel;JJ)V

    .line 1297
    .line 1298
    .line 1299
    move v10, v6

    .line 1300
    const v6, 0x430adb01

    .line 1301
    .line 1302
    .line 1303
    invoke-static {v6, v13, v5, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v7

    .line 1307
    move v9, v3

    .line 1308
    const/4 v3, 0x0

    .line 1309
    const/4 v6, 0x0

    .line 1310
    move-object v8, v2

    .line 1311
    move-object/from16 v2, v19

    .line 1312
    .line 1313
    move-object/from16 v5, v21

    .line 1314
    .line 1315
    invoke-static/range {v2 .. v9}, LH/S;->e(LI/b0;LO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;I)V

    .line 1316
    .line 1317
    .line 1318
    move-object v2, v8

    .line 1319
    const-string v3, "timeSliderId"

    .line 1320
    .line 1321
    const-string v4, "elapsedTimeId"

    .line 1322
    .line 1323
    const-string v5, "remainingTimeId"

    .line 1324
    .line 1325
    filled-new-array {v4, v5, v3}, [Ljava/lang/String;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v3

    .line 1329
    aget-object v7, v3, v12

    .line 1330
    .line 1331
    aget-object v8, v3, v13

    .line 1332
    .line 1333
    aget-object v13, v3, v44

    .line 1334
    .line 1335
    const v3, 0x6adfbced

    .line 1336
    .line 1337
    .line 1338
    invoke-virtual {v2, v3}, Lz0/q;->P(I)V

    .line 1339
    .line 1340
    .line 1341
    invoke-virtual {v2, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1342
    .line 1343
    .line 1344
    move-result v3

    .line 1345
    invoke-virtual {v2, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1346
    .line 1347
    .line 1348
    move-result v4

    .line 1349
    or-int/2addr v3, v4

    .line 1350
    invoke-virtual {v2, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1351
    .line 1352
    .line 1353
    move-result v4

    .line 1354
    or-int/2addr v3, v4

    .line 1355
    invoke-virtual {v2, v10}, Lz0/q;->d(F)Z

    .line 1356
    .line 1357
    .line 1358
    move-result v4

    .line 1359
    or-int/2addr v3, v4

    .line 1360
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 1361
    .line 1362
    .line 1363
    move-result-object v4

    .line 1364
    if-nez v3, :cond_1d

    .line 1365
    .line 1366
    if-ne v4, v14, :cond_1e

    .line 1367
    .line 1368
    :cond_1d
    new-instance v4, Lcom/apple/android/music/player2/N;

    .line 1369
    .line 1370
    invoke-direct {v4, v10, v7, v8, v13}, Lcom/apple/android/music/player2/N;-><init>(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1371
    .line 1372
    .line 1373
    invoke-virtual {v2, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1374
    .line 1375
    .line 1376
    :cond_1e
    check-cast v4, Loi/l;

    .line 1377
    .line 1378
    invoke-virtual {v2, v12}, Lz0/q;->Y(Z)V

    .line 1379
    .line 1380
    .line 1381
    new-instance v6, LU1/x;

    .line 1382
    .line 1383
    invoke-direct {v6, v4}, LU1/x;-><init>(Loi/l;)V

    .line 1384
    .line 1385
    .line 1386
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getPlaybackPositionMillis()LQj/x0;

    .line 1387
    .line 1388
    .line 1389
    move-result-object v3

    .line 1390
    invoke-static {v3, v2}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 1391
    .line 1392
    .line 1393
    move-result-object v11

    .line 1394
    const v3, 0x6ae09d29

    .line 1395
    .line 1396
    .line 1397
    invoke-virtual {v2, v3}, Lz0/q;->P(I)V

    .line 1398
    .line 1399
    .line 1400
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 1401
    .line 1402
    .line 1403
    move-result-object v3

    .line 1404
    if-ne v3, v14, :cond_1f

    .line 1405
    .line 1406
    new-instance v3, Lz0/B0;

    .line 1407
    .line 1408
    const-wide/16 v4, 0x0

    .line 1409
    .line 1410
    invoke-direct {v3, v4, v5}, Lz0/B0;-><init>(J)V

    .line 1411
    .line 1412
    .line 1413
    invoke-virtual {v2, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1414
    .line 1415
    .line 1416
    :cond_1f
    check-cast v3, Lz0/s0;

    .line 1417
    .line 1418
    invoke-virtual {v2, v12}, Lz0/q;->Y(Z)V

    .line 1419
    .line 1420
    .line 1421
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getArePlayerControlsVisible()Z

    .line 1422
    .line 1423
    .line 1424
    move-result v4

    .line 1425
    if-nez v4, :cond_21

    .line 1426
    .line 1427
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 1428
    .line 1429
    .line 1430
    move-result-object v4

    .line 1431
    check-cast v4, Ljava/lang/Boolean;

    .line 1432
    .line 1433
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1434
    .line 1435
    .line 1436
    move-result v4

    .line 1437
    if-eqz v4, :cond_20

    .line 1438
    .line 1439
    goto :goto_10

    .line 1440
    :cond_20
    move v4, v12

    .line 1441
    :goto_f
    const/4 v5, 0x3

    .line 1442
    const/4 v9, 0x0

    .line 1443
    goto :goto_11

    .line 1444
    :cond_21
    :goto_10
    const/4 v4, 0x1

    .line 1445
    goto :goto_f

    .line 1446
    :goto_11
    invoke-static {v9, v5}, LH/p0;->e(LI/E;I)LH/N0;

    .line 1447
    .line 1448
    .line 1449
    move-result-object v12

    .line 1450
    const v5, 0x6ae0bf93

    .line 1451
    .line 1452
    .line 1453
    invoke-virtual {v2, v5}, Lz0/q;->P(I)V

    .line 1454
    .line 1455
    .line 1456
    move/from16 v5, v57

    .line 1457
    .line 1458
    invoke-virtual {v2, v5}, Lz0/q;->e(I)Z

    .line 1459
    .line 1460
    .line 1461
    move-result v9

    .line 1462
    move-object/from16 p2, v3

    .line 1463
    .line 1464
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 1465
    .line 1466
    .line 1467
    move-result-object v3

    .line 1468
    if-nez v9, :cond_22

    .line 1469
    .line 1470
    if-ne v3, v14, :cond_23

    .line 1471
    .line 1472
    :cond_22
    new-instance v3, Lcom/apple/android/music/player2/M;

    .line 1473
    .line 1474
    invoke-direct {v3, v5}, Lcom/apple/android/music/player2/M;-><init>(I)V

    .line 1475
    .line 1476
    .line 1477
    invoke-virtual {v2, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1478
    .line 1479
    .line 1480
    :cond_23
    check-cast v3, Loi/l;

    .line 1481
    .line 1482
    const/4 v9, 0x0

    .line 1483
    invoke-virtual {v2, v9}, Lz0/q;->Y(Z)V

    .line 1484
    .line 1485
    .line 1486
    const/4 v9, 0x1

    .line 1487
    invoke-static {v3, v9}, LH/p0;->k(Loi/l;I)LH/N0;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v3

    .line 1491
    invoke-virtual {v12, v3}, LH/M0;->b(LH/M0;)LH/N0;

    .line 1492
    .line 1493
    .line 1494
    move-result-object v3

    .line 1495
    const/4 v9, 0x0

    .line 1496
    const/4 v12, 0x3

    .line 1497
    invoke-static {v9, v12}, LH/p0;->f(LI/E;I)LH/P0;

    .line 1498
    .line 1499
    .line 1500
    move-result-object v9

    .line 1501
    const v12, 0x6ae0d693

    .line 1502
    .line 1503
    .line 1504
    invoke-virtual {v2, v12}, Lz0/q;->P(I)V

    .line 1505
    .line 1506
    .line 1507
    invoke-virtual {v2, v5}, Lz0/q;->e(I)Z

    .line 1508
    .line 1509
    .line 1510
    move-result v12

    .line 1511
    move-object/from16 v19, v3

    .line 1512
    .line 1513
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v3

    .line 1517
    if-nez v12, :cond_24

    .line 1518
    .line 1519
    if-ne v3, v14, :cond_25

    .line 1520
    .line 1521
    :cond_24
    new-instance v3, Lcom/apple/android/music/player2/M;

    .line 1522
    .line 1523
    invoke-direct {v3, v5}, Lcom/apple/android/music/player2/M;-><init>(I)V

    .line 1524
    .line 1525
    .line 1526
    invoke-virtual {v2, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1527
    .line 1528
    .line 1529
    :cond_25
    check-cast v3, Loi/l;

    .line 1530
    .line 1531
    const/4 v12, 0x0

    .line 1532
    invoke-virtual {v2, v12}, Lz0/q;->Y(Z)V

    .line 1533
    .line 1534
    .line 1535
    const/4 v5, 0x1

    .line 1536
    invoke-static {v3, v5}, LH/p0;->l(Loi/l;I)LH/P0;

    .line 1537
    .line 1538
    .line 1539
    move-result-object v3

    .line 1540
    invoke-virtual {v9, v3}, LH/O0;->b(LH/O0;)LH/P0;

    .line 1541
    .line 1542
    .line 1543
    move-result-object v3

    .line 1544
    move/from16 v39, v5

    .line 1545
    .line 1546
    new-instance v5, Lcom/apple/android/music/player2/Y$d;

    .line 1547
    .line 1548
    move-object/from16 v20, v3

    .line 1549
    .line 1550
    move v14, v10

    .line 1551
    move-object v9, v15

    .line 1552
    move-object/from16 v15, v17

    .line 1553
    .line 1554
    move-object/from16 v12, v18

    .line 1555
    .line 1556
    move/from16 v3, v39

    .line 1557
    .line 1558
    move-object/from16 v10, p2

    .line 1559
    .line 1560
    invoke-direct/range {v5 .. v16}, Lcom/apple/android/music/player2/Y$d;-><init>(LU1/x;Ljava/lang/String;Ljava/lang/String;Lz0/t0;Lz0/s0;Lz0/t0;Lcom/apple/android/music/player2/FullScreenVideoViewModel;Ljava/lang/String;FLz0/D1;Lz0/t0;)V

    .line 1561
    .line 1562
    .line 1563
    const v6, 0x3b054960

    .line 1564
    .line 1565
    .line 1566
    invoke-static {v6, v3, v5, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1567
    .line 1568
    .line 1569
    move-result-object v7

    .line 1570
    const/4 v6, 0x0

    .line 1571
    const v9, 0x180006

    .line 1572
    .line 1573
    .line 1574
    const/4 v3, 0x0

    .line 1575
    const/16 v10, 0x12

    .line 1576
    .line 1577
    move-object v8, v2

    .line 1578
    move v2, v4

    .line 1579
    move-object/from16 v4, v19

    .line 1580
    .line 1581
    move-object/from16 v5, v20

    .line 1582
    .line 1583
    move/from16 v13, v39

    .line 1584
    .line 1585
    invoke-static/range {v2 .. v10}, LH/S;->f(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 1586
    .line 1587
    .line 1588
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 1589
    .line 1590
    .line 1591
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 1592
    .line 1593
    .line 1594
    :goto_12
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 1595
    .line 1596
    .line 1597
    move-result-object v2

    .line 1598
    if-eqz v2, :cond_26

    .line 1599
    .line 1600
    new-instance v3, Lcom/apple/android/music/player2/O;

    .line 1601
    .line 1602
    move/from16 v4, p3

    .line 1603
    .line 1604
    const/4 v9, 0x0

    .line 1605
    invoke-direct {v3, v4, v9, v0, v1}, Lcom/apple/android/music/player2/O;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 1606
    .line 1607
    .line 1608
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 1609
    .line 1610
    :cond_26
    return-void

    .line 1611
    :cond_27
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1612
    .line 1613
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 1614
    .line 1615
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1616
    .line 1617
    .line 1618
    throw v0
.end method

.method public static final b(Lz0/t0;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
