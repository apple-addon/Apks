.class public final Lw7/C;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LS/x0;Lq7/k;Lq7/j;LH0/h;LH0/h;Lkotlin/Pair;Loi/a;Loi/a;Loi/p;Loi/l;Lz0/n;I)V
    .locals 48

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move-object/from16 v8, p2

    .line 6
    .line 7
    move-object/from16 v7, p6

    .line 8
    .line 9
    move-object/from16 v11, p7

    .line 10
    .line 11
    move-object/from16 v0, p8

    .line 12
    .line 13
    const/4 v9, 0x0

    .line 14
    const-string v10, "playlistAudioPreviewState"

    .line 15
    .line 16
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v10, "onMoveItemStarted"

    .line 20
    .line 21
    invoke-static {v7, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v10, "onMoveItemEnd"

    .line 25
    .line 26
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v10, "onMoveItem"

    .line 30
    .line 31
    invoke-static {v0, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const v10, 0x59180996

    .line 35
    .line 36
    .line 37
    move-object/from16 v12, p10

    .line 38
    .line 39
    invoke-interface {v12, v10}, Lz0/n;->i(I)Lz0/q;

    .line 40
    .line 41
    .line 42
    move-result-object v15

    .line 43
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v10

    .line 47
    if-eqz v10, :cond_0

    .line 48
    .line 49
    const/4 v10, 0x4

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const/4 v10, 0x2

    .line 52
    :goto_0
    or-int v10, p11, v10

    .line 53
    .line 54
    invoke-virtual {v15, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v13

    .line 58
    if-eqz v13, :cond_1

    .line 59
    .line 60
    const/16 v13, 0x20

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    const/16 v13, 0x10

    .line 64
    .line 65
    :goto_1
    or-int/2addr v10, v13

    .line 66
    invoke-virtual {v15, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v13

    .line 70
    if-eqz v13, :cond_2

    .line 71
    .line 72
    const/16 v13, 0x100

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    const/16 v13, 0x80

    .line 76
    .line 77
    :goto_2
    or-int/2addr v10, v13

    .line 78
    move-object/from16 v13, p5

    .line 79
    .line 80
    invoke-virtual {v15, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v14

    .line 84
    if-eqz v14, :cond_3

    .line 85
    .line 86
    const/high16 v14, 0x20000

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_3
    const/high16 v14, 0x10000

    .line 90
    .line 91
    :goto_3
    or-int/2addr v10, v14

    .line 92
    invoke-virtual {v15, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v14

    .line 96
    if-eqz v14, :cond_4

    .line 97
    .line 98
    const/high16 v14, 0x100000

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_4
    const/high16 v14, 0x80000

    .line 102
    .line 103
    :goto_4
    or-int/2addr v10, v14

    .line 104
    invoke-virtual {v15, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v14

    .line 108
    if-eqz v14, :cond_5

    .line 109
    .line 110
    const/high16 v14, 0x800000

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_5
    const/high16 v14, 0x400000

    .line 114
    .line 115
    :goto_5
    or-int/2addr v10, v14

    .line 116
    move-object/from16 v14, p9

    .line 117
    .line 118
    invoke-virtual {v15, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v16

    .line 122
    if-eqz v16, :cond_6

    .line 123
    .line 124
    const/high16 v16, 0x20000000

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_6
    const/high16 v16, 0x10000000

    .line 128
    .line 129
    :goto_6
    or-int v10, v10, v16

    .line 130
    .line 131
    const v16, 0x12492493

    .line 132
    .line 133
    .line 134
    and-int v3, v10, v16

    .line 135
    .line 136
    const v2, 0x12492492

    .line 137
    .line 138
    .line 139
    if-ne v3, v2, :cond_8

    .line 140
    .line 141
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-nez v2, :cond_7

    .line 146
    .line 147
    goto :goto_7

    .line 148
    :cond_7
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 149
    .line 150
    .line 151
    goto/16 :goto_21

    .line 152
    .line 153
    :cond_8
    :goto_7
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 154
    .line 155
    invoke-static {v15}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    if-eqz v3, :cond_34

    .line 160
    .line 161
    const/16 v24, 0x1

    .line 162
    .line 163
    instance-of v5, v3, Landroidx/lifecycle/q;

    .line 164
    .line 165
    if-eqz v5, :cond_9

    .line 166
    .line 167
    move-object v5, v3

    .line 168
    check-cast v5, Landroidx/lifecycle/q;

    .line 169
    .line 170
    invoke-interface {v5}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    goto :goto_8

    .line 175
    :cond_9
    sget-object v5, Ls3/a$a;->b:Ls3/a$a;

    .line 176
    .line 177
    :goto_8
    sget-object v12, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 178
    .line 179
    const-class v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 180
    .line 181
    invoke-virtual {v12, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    invoke-static {v4, v3, v5, v15}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    move-object v5, v3

    .line 190
    check-cast v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 191
    .line 192
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getShaderState()LQj/x0;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    invoke-static {v3, v15}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 197
    .line 198
    .line 199
    move-result-object v25

    .line 200
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getFirstTrackColor()LQj/x0;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    invoke-static {v3, v15}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    const v4, -0x311d8dd6

    .line 209
    .line 210
    .line 211
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    const/4 v12, 0x0

    .line 219
    if-ne v4, v2, :cond_a

    .line 220
    .line 221
    new-instance v4, Lz0/z0;

    .line 222
    .line 223
    invoke-direct {v4, v12}, Lz0/z0;-><init>(F)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v15, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    :cond_a
    check-cast v4, Lz0/q0;

    .line 230
    .line 231
    const v12, -0x311d7ff6    # -1.900021E9f

    .line 232
    .line 233
    .line 234
    invoke-static {v12, v15, v9}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v12

    .line 238
    if-ne v12, v2, :cond_b

    .line 239
    .line 240
    new-instance v12, Lz0/z0;

    .line 241
    .line 242
    const/4 v9, 0x0

    .line 243
    invoke-direct {v12, v9}, Lz0/z0;-><init>(F)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v15, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    goto :goto_9

    .line 250
    :cond_b
    const/4 v9, 0x0

    .line 251
    :goto_9
    check-cast v12, Lz0/q0;

    .line 252
    .line 253
    const v9, -0x311d6dd6

    .line 254
    .line 255
    .line 256
    const/4 v7, 0x0

    .line 257
    invoke-static {v9, v15, v7}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v9

    .line 261
    if-ne v9, v2, :cond_c

    .line 262
    .line 263
    new-instance v9, Lz0/z0;

    .line 264
    .line 265
    const/4 v7, 0x0

    .line 266
    invoke-direct {v9, v7}, Lz0/z0;-><init>(F)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v15, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    goto :goto_a

    .line 273
    :cond_c
    const/4 v7, 0x0

    .line 274
    :goto_a
    check-cast v9, Lz0/q0;

    .line 275
    .line 276
    const v7, -0x311d5a36

    .line 277
    .line 278
    .line 279
    move-object/from16 v26, v9

    .line 280
    .line 281
    const/4 v9, 0x0

    .line 282
    invoke-static {v7, v15, v9}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v7

    .line 286
    if-ne v7, v2, :cond_d

    .line 287
    .line 288
    new-instance v7, Lz0/z0;

    .line 289
    .line 290
    const/4 v9, 0x0

    .line 291
    invoke-direct {v7, v9}, Lz0/z0;-><init>(F)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v15, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    goto :goto_b

    .line 298
    :cond_d
    const/4 v9, 0x0

    .line 299
    :goto_b
    check-cast v7, Lz0/q0;

    .line 300
    .line 301
    const/4 v9, 0x0

    .line 302
    invoke-virtual {v15, v9}, Lz0/q;->Y(Z)V

    .line 303
    .line 304
    .line 305
    invoke-interface/range {v26 .. v26}, Lz0/W;->a()F

    .line 306
    .line 307
    .line 308
    move-result v9

    .line 309
    invoke-interface {v7}, Lz0/W;->a()F

    .line 310
    .line 311
    .line 312
    move-result v18

    .line 313
    sub-float v9, v9, v18

    .line 314
    .line 315
    invoke-interface {v4}, Lz0/W;->a()F

    .line 316
    .line 317
    .line 318
    move-result v18

    .line 319
    move/from16 v27, v10

    .line 320
    .line 321
    sub-float v10, v18, v9

    .line 322
    .line 323
    const-string v11, "infinite"

    .line 324
    .line 325
    move-object/from16 v18, v12

    .line 326
    .line 327
    const/4 v12, 0x0

    .line 328
    invoke-static {v11, v15, v12}, LI/V;->c(Ljava/lang/String;Lz0/n;I)LI/O;

    .line 329
    .line 330
    .line 331
    move-result-object v11

    .line 332
    neg-float v13, v10

    .line 333
    new-instance v12, LI/w;

    .line 334
    .line 335
    move/from16 v19, v10

    .line 336
    .line 337
    const v10, 0x3f4ccccd    # 0.8f

    .line 338
    .line 339
    .line 340
    move-object/from16 v28, v11

    .line 341
    .line 342
    const v11, 0x3f333333    # 0.7f

    .line 343
    .line 344
    .line 345
    move/from16 v29, v13

    .line 346
    .line 347
    const v13, 0x3e4ccccd    # 0.2f

    .line 348
    .line 349
    .line 350
    invoke-direct {v12, v11, v13, v13, v10}, LI/w;-><init>(FFFF)V

    .line 351
    .line 352
    .line 353
    const/16 v10, 0x11f8

    .line 354
    .line 355
    const/4 v11, 0x0

    .line 356
    const/4 v13, 0x2

    .line 357
    invoke-static {v10, v11, v12, v13}, LI/m;->f(IILI/B;I)LI/R0;

    .line 358
    .line 359
    .line 360
    move-result-object v10

    .line 361
    sget-object v11, LI/h0;->Restart:LI/h0;

    .line 362
    .line 363
    const/4 v12, 0x4

    .line 364
    invoke-static {v10, v11, v12}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 365
    .line 366
    .line 367
    move-result-object v10

    .line 368
    move/from16 v14, v19

    .line 369
    .line 370
    const/16 v19, 0x0

    .line 371
    .line 372
    const-string v16, "startY"

    .line 373
    .line 374
    move-object/from16 v12, v18

    .line 375
    .line 376
    const/16 v18, 0x7008

    .line 377
    .line 378
    move-object v11, v12

    .line 379
    move-object/from16 v17, v15

    .line 380
    .line 381
    move-object/from16 v12, v28

    .line 382
    .line 383
    move/from16 v13, v29

    .line 384
    .line 385
    move-object v15, v10

    .line 386
    const/4 v10, 0x0

    .line 387
    invoke-static/range {v12 .. v19}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 388
    .line 389
    .line 390
    move-result-object v12

    .line 391
    move-object/from16 v15, v17

    .line 392
    .line 393
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getNumOfItemsInSession()LQj/x0;

    .line 394
    .line 395
    .line 396
    move-result-object v13

    .line 397
    invoke-static {v13, v15}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 398
    .line 399
    .line 400
    move-result-object v13

    .line 401
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getAnthemUpdate()LQj/x0;

    .line 402
    .line 403
    .line 404
    move-result-object v10

    .line 405
    invoke-static {v10, v15}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 406
    .line 407
    .line 408
    move-result-object v10

    .line 409
    move-object/from16 v16, v10

    .line 410
    .line 411
    sget-object v10, Lq3/c;->a:Lz0/O0;

    .line 412
    .line 413
    invoke-virtual {v15, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v10

    .line 417
    check-cast v10, Landroidx/lifecycle/C;

    .line 418
    .line 419
    move-object/from16 v18, v12

    .line 420
    .line 421
    sget-object v12, LRb/n;->d:Lz0/E1;

    .line 422
    .line 423
    invoke-virtual {v15, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v12

    .line 427
    check-cast v12, Lbc/a;

    .line 428
    .line 429
    move-object/from16 v19, v13

    .line 430
    .line 431
    iget-wide v12, v12, Lbc/a;->p:J

    .line 432
    .line 433
    invoke-static {v12, v13}, Lcom/apple/android/music/utils/ExtensionsKt;->A(J)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v12

    .line 437
    invoke-interface/range {v19 .. v19}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v13

    .line 441
    check-cast v13, Ljava/lang/Number;

    .line 442
    .line 443
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 444
    .line 445
    .line 446
    move-result v13

    .line 447
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 448
    .line 449
    .line 450
    move-result-object v13

    .line 451
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    move-result-object v28

    .line 455
    move/from16 v29, v14

    .line 456
    .line 457
    move-object/from16 v14, v28

    .line 458
    .line 459
    check-cast v14, Ljava/lang/String;

    .line 460
    .line 461
    move-object/from16 v28, v3

    .line 462
    .line 463
    const v3, -0x311cb23e

    .line 464
    .line 465
    .line 466
    invoke-virtual {v15, v3}, Lz0/q;->P(I)V

    .line 467
    .line 468
    .line 469
    invoke-virtual {v15, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result v3

    .line 473
    invoke-virtual {v15, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    move-result v30

    .line 477
    or-int v3, v3, v30

    .line 478
    .line 479
    invoke-virtual {v15, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v30

    .line 483
    or-int v3, v3, v30

    .line 484
    .line 485
    move/from16 v30, v3

    .line 486
    .line 487
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object v3

    .line 491
    if-nez v30, :cond_e

    .line 492
    .line 493
    if-ne v3, v2, :cond_f

    .line 494
    .line 495
    :cond_e
    new-instance v3, Lw7/r;

    .line 496
    .line 497
    invoke-direct {v3, v5, v12, v10}, Lw7/r;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Ljava/lang/String;Landroidx/lifecycle/C;)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v15, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 501
    .line 502
    .line 503
    :cond_f
    check-cast v3, Loi/l;

    .line 504
    .line 505
    const/4 v12, 0x0

    .line 506
    invoke-virtual {v15, v12}, Lz0/q;->Y(Z)V

    .line 507
    .line 508
    .line 509
    invoke-static {v13, v14, v10, v3, v15}, Lz0/V;->b(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 510
    .line 511
    .line 512
    invoke-interface/range {v19 .. v19}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v3

    .line 516
    check-cast v3, Ljava/lang/Number;

    .line 517
    .line 518
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 519
    .line 520
    .line 521
    move-result v3

    .line 522
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    move-result-object v10

    .line 526
    check-cast v10, Ljava/lang/String;

    .line 527
    .line 528
    const v12, -0x311c35f1

    .line 529
    .line 530
    .line 531
    invoke-virtual {v15, v12}, Lz0/q;->P(I)V

    .line 532
    .line 533
    .line 534
    invoke-virtual {v15, v3}, Lz0/q;->e(I)Z

    .line 535
    .line 536
    .line 537
    move-result v3

    .line 538
    invoke-virtual {v15, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    move-result v10

    .line 542
    or-int/2addr v3, v10

    .line 543
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    move-result-object v10

    .line 547
    if-nez v3, :cond_10

    .line 548
    .line 549
    if-ne v10, v2, :cond_13

    .line 550
    .line 551
    :cond_10
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSession()LJ9/a;

    .line 552
    .line 553
    .line 554
    move-result-object v3

    .line 555
    if-eqz v3, :cond_11

    .line 556
    .line 557
    invoke-interface {v3}, LJ9/a;->numOfItems()I

    .line 558
    .line 559
    .line 560
    move-result v3

    .line 561
    goto :goto_c

    .line 562
    :cond_11
    const/4 v3, 0x0

    .line 563
    :goto_c
    new-instance v10, Ljava/util/ArrayList;

    .line 564
    .line 565
    invoke-direct {v10, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 566
    .line 567
    .line 568
    const/4 v12, 0x0

    .line 569
    :goto_d
    if-ge v12, v3, :cond_12

    .line 570
    .line 571
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 572
    .line 573
    .line 574
    move-result-object v13

    .line 575
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 576
    .line 577
    .line 578
    add-int/lit8 v12, v12, 0x1

    .line 579
    .line 580
    goto :goto_d

    .line 581
    :cond_12
    invoke-static {v10}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 582
    .line 583
    .line 584
    move-result-object v10

    .line 585
    invoke-virtual {v15, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 586
    .line 587
    .line 588
    :cond_13
    check-cast v10, Lz0/t0;

    .line 589
    .line 590
    const/4 v12, 0x0

    .line 591
    invoke-virtual {v15, v12}, Lz0/q;->Y(Z)V

    .line 592
    .line 593
    .line 594
    sget-object v3, Lp1/o0;->l:Lz0/E1;

    .line 595
    .line 596
    invoke-virtual {v15, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v3

    .line 600
    check-cast v3, Ld1/a;

    .line 601
    .line 602
    const/4 v13, 0x3

    .line 603
    invoke-static {v12, v15, v13}, LU/O;->a(ILz0/n;I)LU/L;

    .line 604
    .line 605
    .line 606
    move-result-object v13

    .line 607
    const v12, -0x311c03a7

    .line 608
    .line 609
    .line 610
    invoke-virtual {v15, v12}, Lz0/q;->P(I)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {v15, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 614
    .line 615
    .line 616
    move-result v12

    .line 617
    invoke-virtual {v15, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 618
    .line 619
    .line 620
    move-result v14

    .line 621
    or-int/2addr v12, v14

    .line 622
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 623
    .line 624
    .line 625
    move-result-object v14

    .line 626
    if-nez v12, :cond_14

    .line 627
    .line 628
    if-ne v14, v2, :cond_15

    .line 629
    .line 630
    :cond_14
    new-instance v14, Lw7/B;

    .line 631
    .line 632
    const/4 v12, 0x0

    .line 633
    invoke-direct {v14, v0, v3, v10, v12}, Lw7/B;-><init>(Loi/p;Ld1/a;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v15, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 637
    .line 638
    .line 639
    :cond_15
    check-cast v14, Loi/r;

    .line 640
    .line 641
    const/4 v12, 0x0

    .line 642
    invoke-virtual {v15, v12}, Lz0/q;->Y(Z)V

    .line 643
    .line 644
    .line 645
    const-string v12, "lazyListState"

    .line 646
    .line 647
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    const-string v12, "onMove"

    .line 651
    .line 652
    invoke-static {v14, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    const v12, -0x26729d78

    .line 656
    .line 657
    .line 658
    invoke-virtual {v15, v12}, Lz0/q;->P(I)V

    .line 659
    .line 660
    .line 661
    const/4 v12, 0x0

    .line 662
    int-to-float v0, v12

    .line 663
    new-instance v12, LS/T0;

    .line 664
    .line 665
    invoke-direct {v12, v0, v0, v0, v0}, LS/T0;-><init>(FFFF)V

    .line 666
    .line 667
    .line 668
    move-object/from16 v19, v3

    .line 669
    .line 670
    sget v3, LCk/u;->a:F

    .line 671
    .line 672
    const v8, 0x50503642

    .line 673
    .line 674
    .line 675
    invoke-virtual {v15, v8}, Lz0/q;->P(I)V

    .line 676
    .line 677
    .line 678
    invoke-virtual {v15, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 679
    .line 680
    .line 681
    move-result v8

    .line 682
    move/from16 v16, v8

    .line 683
    .line 684
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 685
    .line 686
    .line 687
    move-result-object v8

    .line 688
    if-nez v16, :cond_17

    .line 689
    .line 690
    if-ne v8, v2, :cond_16

    .line 691
    .line 692
    goto :goto_e

    .line 693
    :cond_16
    const/4 v6, 0x0

    .line 694
    goto :goto_f

    .line 695
    :cond_17
    :goto_e
    new-instance v8, LCk/d0;

    .line 696
    .line 697
    const/4 v6, 0x0

    .line 698
    invoke-direct {v8, v13, v6}, LCk/d0;-><init>(Ljava/lang/Object;I)V

    .line 699
    .line 700
    .line 701
    invoke-virtual {v15, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 702
    .line 703
    .line 704
    :goto_f
    check-cast v8, Loi/a;

    .line 705
    .line 706
    invoke-virtual {v15, v6}, Lz0/q;->Y(Z)V

    .line 707
    .line 708
    .line 709
    invoke-static {v13, v8, v15}, Lcom/apple/android/music/library3/W;->d(LO/e1;Loi/a;Lz0/n;)LCk/u0;

    .line 710
    .line 711
    .line 712
    move-result-object v6

    .line 713
    sget-object v8, Lp1/o0;->h:Lz0/E1;

    .line 714
    .line 715
    invoke-virtual {v15, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 716
    .line 717
    .line 718
    move-result-object v8

    .line 719
    check-cast v8, LO1/c;

    .line 720
    .line 721
    invoke-interface {v8, v3}, LO1/c;->A1(F)F

    .line 722
    .line 723
    .line 724
    move-result v34

    .line 725
    move-object/from16 v41, v5

    .line 726
    .line 727
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    move-result-object v5

    .line 731
    if-ne v5, v2, :cond_18

    .line 732
    .line 733
    invoke-virtual {v15}, Lz0/q;->p()Lei/e;

    .line 734
    .line 735
    .line 736
    move-result-object v5

    .line 737
    invoke-static {v5, v15}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 738
    .line 739
    .line 740
    move-result-object v5

    .line 741
    :cond_18
    check-cast v5, LNj/G;

    .line 742
    .line 743
    invoke-static {v14, v15}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 744
    .line 745
    .line 746
    move-result-object v33

    .line 747
    sget-object v14, Lp1/o0;->n:Lz0/E1;

    .line 748
    .line 749
    invoke-virtual {v15, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 750
    .line 751
    .line 752
    move-result-object v14

    .line 753
    check-cast v14, LO1/n;

    .line 754
    .line 755
    move-object/from16 v42, v10

    .line 756
    .line 757
    invoke-static {v12, v14}, LS/O0;->d(LS/R0;LO1/n;)F

    .line 758
    .line 759
    .line 760
    move-result v10

    .line 761
    invoke-interface {v8, v10}, LO1/c;->A1(F)F

    .line 762
    .line 763
    .line 764
    move-result v10

    .line 765
    move/from16 v43, v9

    .line 766
    .line 767
    invoke-static {v12, v14}, LS/O0;->c(LS/R0;LO1/n;)F

    .line 768
    .line 769
    .line 770
    move-result v9

    .line 771
    invoke-interface {v8, v9}, LO1/c;->A1(F)F

    .line 772
    .line 773
    .line 774
    move-result v9

    .line 775
    move-object/from16 v44, v4

    .line 776
    .line 777
    invoke-interface {v8, v0}, LO1/c;->A1(F)F

    .line 778
    .line 779
    .line 780
    move-result v4

    .line 781
    invoke-interface {v8, v0}, LO1/c;->A1(F)F

    .line 782
    .line 783
    .line 784
    move-result v0

    .line 785
    new-instance v8, LCk/a;

    .line 786
    .line 787
    invoke-direct {v8, v10, v9, v4, v0}, LCk/a;-><init>(FFFF)V

    .line 788
    .line 789
    .line 790
    const v0, 0x5050b180

    .line 791
    .line 792
    .line 793
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 794
    .line 795
    .line 796
    invoke-virtual {v15, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 797
    .line 798
    .line 799
    move-result v0

    .line 800
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 801
    .line 802
    .line 803
    move-result-object v4

    .line 804
    if-nez v0, :cond_1a

    .line 805
    .line 806
    if-ne v4, v2, :cond_19

    .line 807
    .line 808
    goto :goto_10

    .line 809
    :cond_19
    const/4 v9, 0x0

    .line 810
    goto :goto_11

    .line 811
    :cond_1a
    :goto_10
    new-instance v4, LCk/e0;

    .line 812
    .line 813
    const/4 v9, 0x0

    .line 814
    invoke-direct {v4, v13, v9}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 815
    .line 816
    .line 817
    invoke-virtual {v15, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 818
    .line 819
    .line 820
    :goto_11
    check-cast v4, Loi/a;

    .line 821
    .line 822
    invoke-virtual {v15, v9}, Lz0/q;->Y(Z)V

    .line 823
    .line 824
    .line 825
    invoke-static {v4}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 826
    .line 827
    .line 828
    move-result-object v0

    .line 829
    invoke-virtual {v0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 830
    .line 831
    .line 832
    move-result-object v4

    .line 833
    check-cast v4, LO/D0;

    .line 834
    .line 835
    const v9, 0x5050bbec

    .line 836
    .line 837
    .line 838
    invoke-virtual {v15, v9}, Lz0/q;->P(I)V

    .line 839
    .line 840
    .line 841
    invoke-virtual {v15, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 842
    .line 843
    .line 844
    move-result v9

    .line 845
    invoke-virtual {v15, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 846
    .line 847
    .line 848
    move-result v10

    .line 849
    or-int/2addr v9, v10

    .line 850
    invoke-virtual {v15, v3}, Lz0/q;->d(F)Z

    .line 851
    .line 852
    .line 853
    move-result v3

    .line 854
    or-int/2addr v3, v9

    .line 855
    invoke-virtual {v15, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 856
    .line 857
    .line 858
    move-result v9

    .line 859
    or-int/2addr v3, v9

    .line 860
    invoke-virtual {v15, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 861
    .line 862
    .line 863
    move-result v9

    .line 864
    or-int/2addr v3, v9

    .line 865
    invoke-virtual {v15, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 866
    .line 867
    .line 868
    move-result v4

    .line 869
    or-int/2addr v3, v4

    .line 870
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 871
    .line 872
    .line 873
    move-result-object v4

    .line 874
    if-nez v3, :cond_1c

    .line 875
    .line 876
    if-ne v4, v2, :cond_1b

    .line 877
    .line 878
    goto :goto_12

    .line 879
    :cond_1b
    move/from16 v3, v24

    .line 880
    .line 881
    goto :goto_15

    .line 882
    :cond_1c
    :goto_12
    new-instance v30, LCk/r0;

    .line 883
    .line 884
    invoke-virtual {v0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 885
    .line 886
    .line 887
    move-result-object v0

    .line 888
    check-cast v0, LO/D0;

    .line 889
    .line 890
    sget-object v3, LCk/n0$a;->a:[I

    .line 891
    .line 892
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 893
    .line 894
    .line 895
    move-result v0

    .line 896
    aget v0, v3, v0

    .line 897
    .line 898
    move/from16 v3, v24

    .line 899
    .line 900
    if-eq v0, v3, :cond_1e

    .line 901
    .line 902
    const/4 v4, 0x2

    .line 903
    if-ne v0, v4, :cond_1d

    .line 904
    .line 905
    new-instance v0, LCk/g0;

    .line 906
    .line 907
    const/4 v12, 0x0

    .line 908
    invoke-direct {v0, v12}, LCk/g0;-><init>(I)V

    .line 909
    .line 910
    .line 911
    :goto_13
    move-object/from16 v39, v0

    .line 912
    .line 913
    goto :goto_14

    .line 914
    :cond_1d
    new-instance v0, Lai/n;

    .line 915
    .line 916
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 917
    .line 918
    .line 919
    throw v0

    .line 920
    :cond_1e
    const/4 v12, 0x0

    .line 921
    new-instance v0, LCk/f0;

    .line 922
    .line 923
    invoke-direct {v0, v12}, LCk/f0;-><init>(I)V

    .line 924
    .line 925
    .line 926
    goto :goto_13

    .line 927
    :goto_14
    const-string v0, "scope"

    .line 928
    .line 929
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 930
    .line 931
    .line 932
    const-string v0, "scroller"

    .line 933
    .line 934
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 935
    .line 936
    .line 937
    const-string v0, "layoutDirection"

    .line 938
    .line 939
    invoke-static {v14, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 940
    .line 941
    .line 942
    new-instance v0, LCk/q0;

    .line 943
    .line 944
    invoke-direct {v0, v13}, LCk/q0;-><init>(Ljava/lang/Object;)V

    .line 945
    .line 946
    .line 947
    const/16 v40, 0x140

    .line 948
    .line 949
    const/16 v37, 0x0

    .line 950
    .line 951
    move-object/from16 v31, v0

    .line 952
    .line 953
    move-object/from16 v32, v5

    .line 954
    .line 955
    move-object/from16 v36, v6

    .line 956
    .line 957
    move-object/from16 v35, v8

    .line 958
    .line 959
    move-object/from16 v38, v14

    .line 960
    .line 961
    invoke-direct/range {v30 .. v40}, LCk/K;-><init>(LCk/n;LNj/G;Lz0/t0;FLCk/a;LCk/u0;LCk/t0;LO1/n;Loi/p;I)V

    .line 962
    .line 963
    .line 964
    move-object/from16 v4, v30

    .line 965
    .line 966
    invoke-virtual {v15, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 967
    .line 968
    .line 969
    :goto_15
    move-object v9, v4

    .line 970
    check-cast v9, LCk/r0;

    .line 971
    .line 972
    const/4 v12, 0x0

    .line 973
    invoke-virtual {v15, v12}, Lz0/q;->Y(Z)V

    .line 974
    .line 975
    .line 976
    invoke-virtual {v15, v12}, Lz0/q;->Y(Z)V

    .line 977
    .line 978
    .line 979
    sget-object v0, LUa/X;->a:Lz0/T;

    .line 980
    .line 981
    invoke-virtual {v15, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 982
    .line 983
    .line 984
    move-result-object v0

    .line 985
    check-cast v0, LUa/c;

    .line 986
    .line 987
    sget-object v4, LTa/s;->a:LTa/s;

    .line 988
    .line 989
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 990
    .line 991
    .line 992
    sget-object v4, LTa/s;->d:LQj/l0;

    .line 993
    .line 994
    invoke-static {v4, v15}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 995
    .line 996
    .line 997
    move-result-object v4

    .line 998
    invoke-virtual/range {v41 .. v41}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getEditState()LQj/x0;

    .line 999
    .line 1000
    .line 1001
    move-result-object v5

    .line 1002
    invoke-static {v5, v15}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v5

    .line 1006
    const v6, -0x311bbcaf

    .line 1007
    .line 1008
    .line 1009
    invoke-virtual {v15, v6}, Lz0/q;->P(I)V

    .line 1010
    .line 1011
    .line 1012
    invoke-virtual {v15, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1013
    .line 1014
    .line 1015
    move-result v6

    .line 1016
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v8

    .line 1020
    if-nez v6, :cond_1f

    .line 1021
    .line 1022
    if-ne v8, v2, :cond_20

    .line 1023
    .line 1024
    :cond_1f
    new-instance v6, Lw7/s;

    .line 1025
    .line 1026
    invoke-direct {v6, v5, v0, v4}, Lw7/s;-><init>(Lz0/t0;LUa/c;Lz0/t0;)V

    .line 1027
    .line 1028
    .line 1029
    invoke-static {v6}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v8

    .line 1033
    invoke-virtual {v15, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1034
    .line 1035
    .line 1036
    :cond_20
    check-cast v8, Lz0/D1;

    .line 1037
    .line 1038
    const/4 v12, 0x0

    .line 1039
    invoke-virtual {v15, v12}, Lz0/q;->Y(Z)V

    .line 1040
    .line 1041
    .line 1042
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v0

    .line 1046
    check-cast v0, Ljava/lang/Boolean;

    .line 1047
    .line 1048
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1049
    .line 1050
    .line 1051
    move-result v0

    .line 1052
    if-eqz v0, :cond_21

    .line 1053
    .line 1054
    const/high16 v12, 0x3f800000    # 1.0f

    .line 1055
    .line 1056
    goto :goto_16

    .line 1057
    :cond_21
    const/4 v12, 0x0

    .line 1058
    :goto_16
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v0

    .line 1062
    sget-object v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATED_TRACKS_LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 1063
    .line 1064
    if-ne v0, v4, :cond_22

    .line 1065
    .line 1066
    sget v0, LTa/n;->g:F

    .line 1067
    .line 1068
    sget-object v0, LI/D;->d:LI/C;

    .line 1069
    .line 1070
    const/16 v4, 0x1388

    .line 1071
    .line 1072
    const/4 v6, 0x0

    .line 1073
    const/4 v8, 0x2

    .line 1074
    invoke-static {v4, v6, v0, v8}, LI/m;->f(IILI/B;I)LI/R0;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v0

    .line 1078
    goto :goto_17

    .line 1079
    :cond_22
    const/4 v6, 0x0

    .line 1080
    const/4 v8, 0x2

    .line 1081
    sget-object v0, LI/D;->d:LI/C;

    .line 1082
    .line 1083
    const/16 v4, 0xfa

    .line 1084
    .line 1085
    invoke-static {v4, v6, v0, v8}, LI/m;->f(IILI/B;I)LI/R0;

    .line 1086
    .line 1087
    .line 1088
    move-result-object v0

    .line 1089
    :goto_17
    const/16 v17, 0x14

    .line 1090
    .line 1091
    const-string v14, "tracksAlpha"

    .line 1092
    .line 1093
    const/16 v16, 0xc00

    .line 1094
    .line 1095
    move-object/from16 v4, v18

    .line 1096
    .line 1097
    move-object/from16 v18, v13

    .line 1098
    .line 1099
    move-object v13, v0

    .line 1100
    move/from16 v0, v29

    .line 1101
    .line 1102
    invoke-static/range {v12 .. v17}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 1103
    .line 1104
    .line 1105
    move-result-object v8

    .line 1106
    move-object v10, v15

    .line 1107
    sget-object v12, LO0/c$a;->a:LO0/e;

    .line 1108
    .line 1109
    invoke-static {v12, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 1110
    .line 1111
    .line 1112
    move-result-object v12

    .line 1113
    iget-wide v13, v10, Lz0/q;->T:J

    .line 1114
    .line 1115
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 1116
    .line 1117
    .line 1118
    move-result v6

    .line 1119
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v13

    .line 1123
    invoke-static {v1, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v14

    .line 1127
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 1128
    .line 1129
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1130
    .line 1131
    .line 1132
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 1133
    .line 1134
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 1135
    .line 1136
    .line 1137
    iget-boolean v3, v10, Lz0/q;->S:Z

    .line 1138
    .line 1139
    if-eqz v3, :cond_23

    .line 1140
    .line 1141
    invoke-virtual {v10, v15}, Lz0/q;->H(Loi/a;)V

    .line 1142
    .line 1143
    .line 1144
    goto :goto_18

    .line 1145
    :cond_23
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 1146
    .line 1147
    .line 1148
    :goto_18
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 1149
    .line 1150
    invoke-static {v12, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1151
    .line 1152
    .line 1153
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 1154
    .line 1155
    invoke-static {v13, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1156
    .line 1157
    .line 1158
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v3

    .line 1162
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 1163
    .line 1164
    invoke-static {v10, v3, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 1165
    .line 1166
    .line 1167
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 1168
    .line 1169
    invoke-static {v10, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 1170
    .line 1171
    .line 1172
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 1173
    .line 1174
    invoke-static {v14, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1175
    .line 1176
    .line 1177
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 1178
    .line 1179
    const v6, 0x494a14e4    # 827726.25f

    .line 1180
    .line 1181
    .line 1182
    invoke-virtual {v10, v6}, Lz0/q;->P(I)V

    .line 1183
    .line 1184
    .line 1185
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 1186
    .line 1187
    .line 1188
    move-result-object v6

    .line 1189
    if-ne v6, v2, :cond_24

    .line 1190
    .line 1191
    new-instance v6, LD0/b;

    .line 1192
    .line 1193
    const/16 v12, 0x9

    .line 1194
    .line 1195
    invoke-direct {v6, v7, v12}, LD0/b;-><init>(Ljava/lang/Object;I)V

    .line 1196
    .line 1197
    .line 1198
    invoke-virtual {v10, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1199
    .line 1200
    .line 1201
    :cond_24
    check-cast v6, Loi/l;

    .line 1202
    .line 1203
    const/4 v12, 0x0

    .line 1204
    invoke-virtual {v10, v12}, Lz0/q;->Y(Z)V

    .line 1205
    .line 1206
    .line 1207
    invoke-static {v3, v6}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v3

    .line 1211
    const v6, 0x494a2688    # 828008.5f

    .line 1212
    .line 1213
    .line 1214
    invoke-virtual {v10, v6}, Lz0/q;->P(I)V

    .line 1215
    .line 1216
    .line 1217
    invoke-virtual {v10, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1218
    .line 1219
    .line 1220
    move-result v6

    .line 1221
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v12

    .line 1225
    if-nez v6, :cond_25

    .line 1226
    .line 1227
    if-ne v12, v2, :cond_26

    .line 1228
    .line 1229
    :cond_25
    new-instance v12, LK/b0;

    .line 1230
    .line 1231
    const/16 v6, 0xc

    .line 1232
    .line 1233
    invoke-direct {v12, v8, v6}, LK/b0;-><init>(Ljava/lang/Object;I)V

    .line 1234
    .line 1235
    .line 1236
    invoke-virtual {v10, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1237
    .line 1238
    .line 1239
    :cond_26
    check-cast v12, Loi/l;

    .line 1240
    .line 1241
    const/4 v6, 0x0

    .line 1242
    invoke-virtual {v10, v6}, Lz0/q;->Y(Z)V

    .line 1243
    .line 1244
    .line 1245
    invoke-static {v3, v12}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v3

    .line 1249
    const v6, 0x494a4044    # 828420.25f

    .line 1250
    .line 1251
    .line 1252
    invoke-virtual {v10, v6}, Lz0/q;->P(I)V

    .line 1253
    .line 1254
    .line 1255
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v6

    .line 1259
    if-ne v6, v2, :cond_27

    .line 1260
    .line 1261
    new-instance v6, Lcom/apple/mediaservices/amsuikit/pageview/d;

    .line 1262
    .line 1263
    move-object/from16 v8, v44

    .line 1264
    .line 1265
    const/4 v13, 0x2

    .line 1266
    invoke-direct {v6, v8, v13, v11}, Lcom/apple/mediaservices/amsuikit/pageview/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1267
    .line 1268
    .line 1269
    invoke-virtual {v10, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1270
    .line 1271
    .line 1272
    goto :goto_19

    .line 1273
    :cond_27
    move-object/from16 v8, v44

    .line 1274
    .line 1275
    :goto_19
    check-cast v6, Loi/l;

    .line 1276
    .line 1277
    const/4 v12, 0x0

    .line 1278
    invoke-virtual {v10, v12}, Lz0/q;->Y(Z)V

    .line 1279
    .line 1280
    .line 1281
    invoke-static {v3, v6}, Lm1/r0;->a(LO0/i;Loi/l;)LO0/i;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v3

    .line 1285
    const v6, 0x494a59e7

    .line 1286
    .line 1287
    .line 1288
    invoke-virtual {v10, v6}, Lz0/q;->P(I)V

    .line 1289
    .line 1290
    .line 1291
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1292
    .line 1293
    .line 1294
    move-result v6

    .line 1295
    move/from16 v12, v43

    .line 1296
    .line 1297
    invoke-virtual {v10, v12}, Lz0/q;->d(F)Z

    .line 1298
    .line 1299
    .line 1300
    move-result v13

    .line 1301
    or-int/2addr v6, v13

    .line 1302
    invoke-virtual {v10, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1303
    .line 1304
    .line 1305
    move-result v13

    .line 1306
    or-int/2addr v6, v13

    .line 1307
    invoke-virtual {v10, v0}, Lz0/q;->d(F)Z

    .line 1308
    .line 1309
    .line 1310
    move-result v13

    .line 1311
    or-int/2addr v6, v13

    .line 1312
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 1313
    .line 1314
    .line 1315
    move-result-object v13

    .line 1316
    if-nez v6, :cond_28

    .line 1317
    .line 1318
    if-ne v13, v2, :cond_29

    .line 1319
    .line 1320
    :cond_28
    new-instance v13, Lw7/t;

    .line 1321
    .line 1322
    invoke-direct {v13, v5, v12, v0, v4}, Lw7/t;-><init>(Lz0/t0;FFLI/O$a;)V

    .line 1323
    .line 1324
    .line 1325
    invoke-virtual {v10, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1326
    .line 1327
    .line 1328
    :cond_29
    check-cast v13, Loi/l;

    .line 1329
    .line 1330
    const/4 v12, 0x0

    .line 1331
    invoke-virtual {v10, v12}, Lz0/q;->Y(Z)V

    .line 1332
    .line 1333
    .line 1334
    invoke-static {v3, v13}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v0

    .line 1338
    const/16 v3, 0x8

    .line 1339
    .line 1340
    int-to-float v4, v3

    .line 1341
    invoke-static {v4}, LS/e;->g(F)LS/e$j;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v17

    .line 1345
    const v4, 0x494afc38

    .line 1346
    .line 1347
    .line 1348
    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    .line 1349
    .line 1350
    .line 1351
    move-object/from16 v4, v42

    .line 1352
    .line 1353
    invoke-virtual {v10, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1354
    .line 1355
    .line 1356
    move-result v6

    .line 1357
    move-object/from16 v13, v41

    .line 1358
    .line 1359
    invoke-virtual {v10, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1360
    .line 1361
    .line 1362
    move-result v14

    .line 1363
    or-int/2addr v6, v14

    .line 1364
    move-object/from16 v14, p1

    .line 1365
    .line 1366
    invoke-virtual {v10, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1367
    .line 1368
    .line 1369
    move-result v15

    .line 1370
    or-int/2addr v6, v15

    .line 1371
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1372
    .line 1373
    .line 1374
    move-result v15

    .line 1375
    or-int/2addr v6, v15

    .line 1376
    move-object/from16 v15, p2

    .line 1377
    .line 1378
    invoke-virtual {v10, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1379
    .line 1380
    .line 1381
    move-result v16

    .line 1382
    or-int v6, v6, v16

    .line 1383
    .line 1384
    invoke-virtual {v10, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1385
    .line 1386
    .line 1387
    move-result v16

    .line 1388
    or-int v6, v6, v16

    .line 1389
    .line 1390
    const/high16 v16, 0x380000

    .line 1391
    .line 1392
    and-int v3, v27, v16

    .line 1393
    .line 1394
    const/high16 v12, 0x100000

    .line 1395
    .line 1396
    if-ne v3, v12, :cond_2a

    .line 1397
    .line 1398
    const/4 v3, 0x1

    .line 1399
    goto :goto_1a

    .line 1400
    :cond_2a
    const/4 v3, 0x0

    .line 1401
    :goto_1a
    or-int/2addr v3, v6

    .line 1402
    const/high16 v6, 0x1c00000

    .line 1403
    .line 1404
    and-int v6, v27, v6

    .line 1405
    .line 1406
    const/high16 v12, 0x800000

    .line 1407
    .line 1408
    if-ne v6, v12, :cond_2b

    .line 1409
    .line 1410
    const/4 v6, 0x1

    .line 1411
    goto :goto_1b

    .line 1412
    :cond_2b
    const/4 v6, 0x0

    .line 1413
    :goto_1b
    or-int/2addr v3, v6

    .line 1414
    move-object/from16 v12, v19

    .line 1415
    .line 1416
    invoke-virtual {v10, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1417
    .line 1418
    .line 1419
    move-result v6

    .line 1420
    or-int/2addr v3, v6

    .line 1421
    move-object/from16 v6, v28

    .line 1422
    .line 1423
    invoke-virtual {v10, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1424
    .line 1425
    .line 1426
    move-result v16

    .line 1427
    or-int v3, v3, v16

    .line 1428
    .line 1429
    const/high16 v16, 0x70000000

    .line 1430
    .line 1431
    move-object/from16 p10, v0

    .line 1432
    .line 1433
    and-int v0, v27, v16

    .line 1434
    .line 1435
    const/high16 v1, 0x20000000

    .line 1436
    .line 1437
    if-ne v0, v1, :cond_2c

    .line 1438
    .line 1439
    const/4 v0, 0x1

    .line 1440
    goto :goto_1c

    .line 1441
    :cond_2c
    const/4 v0, 0x0

    .line 1442
    :goto_1c
    or-int/2addr v0, v3

    .line 1443
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v1

    .line 1447
    if-nez v0, :cond_2d

    .line 1448
    .line 1449
    if-ne v1, v2, :cond_2e

    .line 1450
    .line 1451
    :cond_2d
    move-object v0, v2

    .line 1452
    goto :goto_1d

    .line 1453
    :cond_2e
    move-object/from16 v23, v2

    .line 1454
    .line 1455
    move-object/from16 v47, v7

    .line 1456
    .line 1457
    move-object/from16 v45, v8

    .line 1458
    .line 1459
    move-object v0, v10

    .line 1460
    move-object/from16 v46, v11

    .line 1461
    .line 1462
    move-object v2, v1

    .line 1463
    const/4 v1, 0x0

    .line 1464
    goto :goto_1e

    .line 1465
    :goto_1d
    new-instance v2, Lw7/u;

    .line 1466
    .line 1467
    move-object/from16 v3, p3

    .line 1468
    .line 1469
    move-object/from16 v16, p4

    .line 1470
    .line 1471
    move-object/from16 v23, v0

    .line 1472
    .line 1473
    move-object/from16 v47, v7

    .line 1474
    .line 1475
    move-object/from16 v45, v8

    .line 1476
    .line 1477
    move-object v0, v10

    .line 1478
    move-object/from16 v46, v11

    .line 1479
    .line 1480
    move-object v8, v15

    .line 1481
    move-object/from16 v15, v26

    .line 1482
    .line 1483
    const/4 v1, 0x0

    .line 1484
    move-object/from16 v10, p6

    .line 1485
    .line 1486
    move-object/from16 v11, p7

    .line 1487
    .line 1488
    move-object v7, v5

    .line 1489
    move-object v5, v13

    .line 1490
    move-object v13, v6

    .line 1491
    move-object v6, v14

    .line 1492
    move-object/from16 v14, p9

    .line 1493
    .line 1494
    invoke-direct/range {v2 .. v16}, Lw7/u;-><init>(LH0/h;Lz0/t0;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lq7/k;Lz0/t0;Lq7/j;LCk/r0;Loi/a;Loi/a;Ld1/a;Lz0/t0;Loi/l;Lz0/q0;LH0/h;)V

    .line 1495
    .line 1496
    .line 1497
    invoke-virtual {v0, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1498
    .line 1499
    .line 1500
    :goto_1e
    move-object/from16 v19, v2

    .line 1501
    .line 1502
    check-cast v19, Loi/l;

    .line 1503
    .line 1504
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 1505
    .line 1506
    .line 1507
    move-object/from16 v14, v17

    .line 1508
    .line 1509
    const/16 v17, 0x0

    .line 1510
    .line 1511
    move-object/from16 v12, v18

    .line 1512
    .line 1513
    const/16 v18, 0x0

    .line 1514
    .line 1515
    const/4 v13, 0x0

    .line 1516
    const/4 v15, 0x0

    .line 1517
    const/16 v16, 0x0

    .line 1518
    .line 1519
    const/16 v21, 0x6000

    .line 1520
    .line 1521
    const/16 v22, 0x1ec

    .line 1522
    .line 1523
    move-object/from16 v11, p10

    .line 1524
    .line 1525
    move-object/from16 v20, v0

    .line 1526
    .line 1527
    invoke-static/range {v11 .. v22}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 1528
    .line 1529
    .line 1530
    move-object/from16 v15, v20

    .line 1531
    .line 1532
    const v0, 0x494be762    # 835190.1f

    .line 1533
    .line 1534
    .line 1535
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 1536
    .line 1537
    .line 1538
    invoke-interface/range {v25 .. v25}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 1539
    .line 1540
    .line 1541
    move-result-object v0

    .line 1542
    check-cast v0, LTa/n0;

    .line 1543
    .line 1544
    sget-object v2, LTa/n0$b;->a:LTa/n0$b;

    .line 1545
    .line 1546
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1547
    .line 1548
    .line 1549
    move-result v0

    .line 1550
    if-eqz v0, :cond_32

    .line 1551
    .line 1552
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1553
    .line 1554
    const/16 v2, 0x1f

    .line 1555
    .line 1556
    if-lt v0, v2, :cond_32

    .line 1557
    .line 1558
    const v0, 0x494bfc48    # 835524.5f

    .line 1559
    .line 1560
    .line 1561
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 1562
    .line 1563
    .line 1564
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 1565
    .line 1566
    .line 1567
    move-result-object v0

    .line 1568
    move-object/from16 v2, v23

    .line 1569
    .line 1570
    if-ne v0, v2, :cond_2f

    .line 1571
    .line 1572
    new-instance v0, LUa/C;

    .line 1573
    .line 1574
    move-object/from16 v11, v46

    .line 1575
    .line 1576
    const/4 v3, 0x1

    .line 1577
    invoke-direct {v0, v11, v3}, LUa/C;-><init>(Lz0/q0;I)V

    .line 1578
    .line 1579
    .line 1580
    invoke-virtual {v15, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1581
    .line 1582
    .line 1583
    goto :goto_1f

    .line 1584
    :cond_2f
    const/4 v3, 0x1

    .line 1585
    :goto_1f
    move-object v11, v0

    .line 1586
    check-cast v11, Loi/a;

    .line 1587
    .line 1588
    const v0, 0x494c03c9

    .line 1589
    .line 1590
    .line 1591
    invoke-static {v0, v15, v1}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 1592
    .line 1593
    .line 1594
    move-result-object v0

    .line 1595
    if-ne v0, v2, :cond_30

    .line 1596
    .line 1597
    new-instance v0, LN5/B;

    .line 1598
    .line 1599
    move-object/from16 v8, v45

    .line 1600
    .line 1601
    const/16 v4, 0x10

    .line 1602
    .line 1603
    invoke-direct {v0, v8, v4}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 1604
    .line 1605
    .line 1606
    invoke-virtual {v15, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1607
    .line 1608
    .line 1609
    :cond_30
    move-object v12, v0

    .line 1610
    check-cast v12, Loi/a;

    .line 1611
    .line 1612
    invoke-virtual {v15, v1}, Lz0/q;->Y(Z)V

    .line 1613
    .line 1614
    .line 1615
    invoke-virtual/range {p5 .. p5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 1616
    .line 1617
    .line 1618
    move-result-object v0

    .line 1619
    check-cast v0, LO1/f;

    .line 1620
    .line 1621
    iget v13, v0, LO1/f;->a:F

    .line 1622
    .line 1623
    const v0, 0x494c1130    # 835859.0f

    .line 1624
    .line 1625
    .line 1626
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 1627
    .line 1628
    .line 1629
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 1630
    .line 1631
    .line 1632
    move-result-object v0

    .line 1633
    if-ne v0, v2, :cond_31

    .line 1634
    .line 1635
    new-instance v0, LSa/s;

    .line 1636
    .line 1637
    move-object/from16 v7, v47

    .line 1638
    .line 1639
    const/16 v2, 0x8

    .line 1640
    .line 1641
    invoke-direct {v0, v7, v2}, LSa/s;-><init>(Ljava/lang/Object;I)V

    .line 1642
    .line 1643
    .line 1644
    invoke-virtual {v15, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1645
    .line 1646
    .line 1647
    :cond_31
    move-object v14, v0

    .line 1648
    check-cast v14, Loi/a;

    .line 1649
    .line 1650
    invoke-virtual {v15, v1}, Lz0/q;->Y(Z)V

    .line 1651
    .line 1652
    .line 1653
    const/16 v16, 0xc36

    .line 1654
    .line 1655
    invoke-static/range {v11 .. v16}, LVa/B;->a(Loi/a;Loi/a;FLoi/a;Lz0/n;I)V

    .line 1656
    .line 1657
    .line 1658
    goto :goto_20

    .line 1659
    :cond_32
    const/4 v3, 0x1

    .line 1660
    :goto_20
    invoke-virtual {v15, v1}, Lz0/q;->Y(Z)V

    .line 1661
    .line 1662
    .line 1663
    invoke-virtual {v15, v3}, Lz0/q;->Y(Z)V

    .line 1664
    .line 1665
    .line 1666
    :goto_21
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 1667
    .line 1668
    .line 1669
    move-result-object v12

    .line 1670
    if-eqz v12, :cond_33

    .line 1671
    .line 1672
    new-instance v0, Lw7/p;

    .line 1673
    .line 1674
    move-object/from16 v1, p0

    .line 1675
    .line 1676
    move-object/from16 v2, p1

    .line 1677
    .line 1678
    move-object/from16 v3, p2

    .line 1679
    .line 1680
    move-object/from16 v4, p3

    .line 1681
    .line 1682
    move-object/from16 v5, p4

    .line 1683
    .line 1684
    move-object/from16 v6, p5

    .line 1685
    .line 1686
    move-object/from16 v7, p6

    .line 1687
    .line 1688
    move-object/from16 v8, p7

    .line 1689
    .line 1690
    move-object/from16 v9, p8

    .line 1691
    .line 1692
    move-object/from16 v10, p9

    .line 1693
    .line 1694
    move/from16 v11, p11

    .line 1695
    .line 1696
    invoke-direct/range {v0 .. v11}, Lw7/p;-><init>(LS/x0;Lq7/k;Lq7/j;LH0/h;LH0/h;Lkotlin/Pair;Loi/a;Loi/a;Loi/p;Loi/l;I)V

    .line 1697
    .line 1698
    .line 1699
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 1700
    .line 1701
    :cond_33
    return-void

    .line 1702
    :cond_34
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1703
    .line 1704
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 1705
    .line 1706
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1707
    .line 1708
    .line 1709
    throw v0
.end method

.method public static final b(Loi/a;ZZILz0/n;I)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;ZZI",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move/from16 v2, p1

    .line 2
    .line 3
    move/from16 v3, p2

    .line 4
    .line 5
    move/from16 v4, p3

    .line 6
    .line 7
    const-string v0, "onClickAddSong"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v0, -0x19f74768

    .line 13
    .line 14
    .line 15
    move-object/from16 v1, p4

    .line 16
    .line 17
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v11

    .line 21
    invoke-virtual {v11, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x2

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v0, v1

    .line 31
    :goto_0
    or-int v0, p5, v0

    .line 32
    .line 33
    invoke-virtual {v11, v2}, Lz0/q;->c(Z)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    const/16 v14, 0x20

    .line 38
    .line 39
    if-eqz v5, :cond_1

    .line 40
    .line 41
    move v5, v14

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/16 v5, 0x10

    .line 44
    .line 45
    :goto_1
    or-int/2addr v0, v5

    .line 46
    invoke-virtual {v11, v3}, Lz0/q;->c(Z)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_2

    .line 51
    .line 52
    const/16 v5, 0x100

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v5, 0x80

    .line 56
    .line 57
    :goto_2
    or-int/2addr v0, v5

    .line 58
    invoke-virtual {v11, v4}, Lz0/q;->e(I)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_3

    .line 63
    .line 64
    const/16 v5, 0x800

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_3
    const/16 v5, 0x400

    .line 68
    .line 69
    :goto_3
    or-int/2addr v0, v5

    .line 70
    and-int/lit16 v5, v0, 0x493

    .line 71
    .line 72
    const/16 v6, 0x492

    .line 73
    .line 74
    if-ne v5, v6, :cond_5

    .line 75
    .line 76
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-nez v5, :cond_4

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_4
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_7

    .line 87
    .line 88
    :cond_5
    :goto_4
    const v5, 0x25e15533

    .line 89
    .line 90
    .line 91
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 92
    .line 93
    .line 94
    if-nez v2, :cond_6

    .line 95
    .line 96
    and-int/lit8 v0, v0, 0xe

    .line 97
    .line 98
    invoke-static {p0, v11, v0}, Lw7/g;->a(Loi/a;Lz0/n;I)V

    .line 99
    .line 100
    .line 101
    :cond_6
    const/4 v0, 0x0

    .line 102
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 103
    .line 104
    .line 105
    sget-object v5, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 106
    .line 107
    invoke-static {v11}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    iget-object v5, v5, LS/w1;->c:LS/b;

    .line 112
    .line 113
    iget-object v5, v5, LS/b;->d:Lz0/C0;

    .line 114
    .line 115
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    check-cast v5, Ljava/lang/Boolean;

    .line 120
    .line 121
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    const/4 v6, 0x1

    .line 126
    if-nez v5, :cond_7

    .line 127
    .line 128
    if-nez v4, :cond_7

    .line 129
    .line 130
    move v5, v6

    .line 131
    goto :goto_5

    .line 132
    :cond_7
    move v5, v0

    .line 133
    :goto_5
    sget-object v7, LI/D;->d:LI/C;

    .line 134
    .line 135
    const/16 v8, 0x64

    .line 136
    .line 137
    invoke-static {v8, v0, v7, v1}, LI/m;->f(IILI/B;I)LI/R0;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    invoke-static {v9, v1}, LH/p0;->e(LI/E;I)LH/N0;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    invoke-static {v8, v0, v7, v1}, LI/m;->f(IILI/B;I)LI/R0;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    invoke-static {v7, v1}, LH/p0;->f(LI/E;I)LH/P0;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    new-instance v1, Lw7/C$a;

    .line 154
    .line 155
    invoke-direct {v1, v3}, Lw7/C$a;-><init>(Z)V

    .line 156
    .line 157
    .line 158
    const v7, -0x372cb340    # -432742.0f

    .line 159
    .line 160
    .line 161
    invoke-static {v7, v6, v1, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 162
    .line 163
    .line 164
    move-result-object v10

    .line 165
    const/4 v6, 0x0

    .line 166
    move-object v7, v9

    .line 167
    const/4 v9, 0x0

    .line 168
    const/high16 v12, 0x30000

    .line 169
    .line 170
    const/16 v13, 0x12

    .line 171
    .line 172
    invoke-static/range {v5 .. v13}, LH/S;->d(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 173
    .line 174
    .line 175
    if-eqz v3, :cond_9

    .line 176
    .line 177
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 178
    .line 179
    invoke-static {v11}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    new-instance v6, LS/z0;

    .line 184
    .line 185
    iget-object v5, v5, LS/w1;->g:LS/b;

    .line 186
    .line 187
    invoke-direct {v6, v5, v14}, LS/z0;-><init>(LS/t1;I)V

    .line 188
    .line 189
    .line 190
    invoke-static {v1, v6}, LS/y1;->c(LO0/i;LS/t1;)LO0/i;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    sget-object v5, LRb/n;->c:Lz0/E1;

    .line 195
    .line 196
    invoke-virtual {v11, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    check-cast v5, Lbc/l;

    .line 201
    .line 202
    iget-boolean v5, v5, Lbc/l;->x:Z

    .line 203
    .line 204
    if-eqz v5, :cond_8

    .line 205
    .line 206
    int-to-float v0, v0

    .line 207
    goto :goto_6

    .line 208
    :cond_8
    sget v0, Lcom/apple/android/music/ui/modal/p0;->b:F

    .line 209
    .line 210
    :goto_6
    invoke-static {v1, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-static {v0, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 215
    .line 216
    .line 217
    :cond_9
    :goto_7
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 218
    .line 219
    .line 220
    move-result-object v6

    .line 221
    if-eqz v6, :cond_a

    .line 222
    .line 223
    new-instance v0, Lw7/l;

    .line 224
    .line 225
    move-object v1, p0

    .line 226
    move/from16 v5, p5

    .line 227
    .line 228
    invoke-direct/range {v0 .. v5}, Lw7/l;-><init>(Loi/a;ZZII)V

    .line 229
    .line 230
    .line 231
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 232
    .line 233
    :cond_a
    return-void
.end method

.method public static final c(LH0/h;ILoi/l;LH0/h;Loi/l;ZLz0/n;I)V
    .locals 29

    .line 1
    move/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move/from16 v6, p5

    .line 6
    .line 7
    move/from16 v7, p7

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const-string v4, "onPlaylistTitleUpdate"

    .line 11
    .line 12
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const v4, -0x77ec9393

    .line 16
    .line 17
    .line 18
    move-object/from16 v5, p6

    .line 19
    .line 20
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-virtual {v4, v2}, Lz0/q;->e(I)Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_0

    .line 29
    .line 30
    const/16 v5, 0x20

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/16 v5, 0x10

    .line 34
    .line 35
    :goto_0
    or-int/2addr v5, v7

    .line 36
    and-int/lit16 v8, v7, 0x180

    .line 37
    .line 38
    if-nez v8, :cond_2

    .line 39
    .line 40
    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    if-eqz v8, :cond_1

    .line 45
    .line 46
    const/16 v8, 0x100

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/16 v8, 0x80

    .line 50
    .line 51
    :goto_1
    or-int/2addr v5, v8

    .line 52
    :cond_2
    or-int/lit16 v5, v5, 0x6000

    .line 53
    .line 54
    invoke-virtual {v4, v6}, Lz0/q;->c(Z)Z

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    if-eqz v8, :cond_3

    .line 59
    .line 60
    const/high16 v8, 0x20000

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    const/high16 v8, 0x10000

    .line 64
    .line 65
    :goto_2
    or-int/2addr v5, v8

    .line 66
    const v8, 0x12493

    .line 67
    .line 68
    .line 69
    and-int/2addr v8, v5

    .line 70
    const v10, 0x12492

    .line 71
    .line 72
    .line 73
    if-ne v8, v10, :cond_5

    .line 74
    .line 75
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-nez v8, :cond_4

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_4
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 83
    .line 84
    .line 85
    move-object/from16 v5, p4

    .line 86
    .line 87
    move-object v8, v4

    .line 88
    goto/16 :goto_12

    .line 89
    .line 90
    :cond_5
    :goto_3
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 91
    .line 92
    const v10, 0x4fc91f2d

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4, v10}, Lz0/q;->P(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v10

    .line 102
    if-ne v10, v8, :cond_6

    .line 103
    .line 104
    new-instance v10, LBc/b;

    .line 105
    .line 106
    const/16 v11, 0xb

    .line 107
    .line 108
    invoke-direct {v10, v11}, LBc/b;-><init>(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v4, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_6
    check-cast v10, Loi/l;

    .line 115
    .line 116
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 117
    .line 118
    .line 119
    sget-object v11, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 120
    .line 121
    invoke-virtual {v4, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    move-object/from16 v27, v11

    .line 126
    .line 127
    check-cast v27, Landroid/content/Context;

    .line 128
    .line 129
    new-instance v11, Lg8/a;

    .line 130
    .line 131
    const/16 v12, 0x26

    .line 132
    .line 133
    invoke-static {v12}, LO1/q;->k(I)J

    .line 134
    .line 135
    .line 136
    move-result-wide v12

    .line 137
    const/16 v14, 0x29

    .line 138
    .line 139
    invoke-static {v14}, LO1/q;->k(I)J

    .line 140
    .line 141
    .line 142
    move-result-wide v16

    .line 143
    const/16 v15, 0x14

    .line 144
    .line 145
    const v14, 0x7f090041

    .line 146
    .line 147
    .line 148
    invoke-direct/range {v11 .. v17}, Lg8/a;-><init>(JIIJ)V

    .line 149
    .line 150
    .line 151
    const/4 v12, 0x6

    .line 152
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v13

    .line 156
    move-object/from16 v14, p0

    .line 157
    .line 158
    invoke-virtual {v14, v4, v13}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    invoke-static {v4}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 162
    .line 163
    .line 164
    move-result-object v13

    .line 165
    if-eqz v13, :cond_22

    .line 166
    .line 167
    instance-of v15, v13, Landroidx/lifecycle/q;

    .line 168
    .line 169
    if-eqz v15, :cond_7

    .line 170
    .line 171
    move-object v15, v13

    .line 172
    check-cast v15, Landroidx/lifecycle/q;

    .line 173
    .line 174
    invoke-interface {v15}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 175
    .line 176
    .line 177
    move-result-object v15

    .line 178
    :goto_4
    move/from16 p4, v12

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_7
    sget-object v15, Ls3/a$a;->b:Ls3/a$a;

    .line 182
    .line 183
    goto :goto_4

    .line 184
    :goto_5
    sget-object v12, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 185
    .line 186
    const-class v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 187
    .line 188
    invoke-virtual {v12, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-static {v0, v13, v15, v4}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 197
    .line 198
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getEditState()LQj/x0;

    .line 199
    .line 200
    .line 201
    move-result-object v12

    .line 202
    invoke-static {v12, v4}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 203
    .line 204
    .line 205
    move-result-object v12

    .line 206
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getTitleToShow()LQj/x0;

    .line 207
    .line 208
    .line 209
    move-result-object v13

    .line 210
    invoke-static {v13, v4}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 211
    .line 212
    .line 213
    move-result-object v13

    .line 214
    const v15, 0x4fc9554c

    .line 215
    .line 216
    .line 217
    invoke-virtual {v4, v15}, Lz0/q;->P(I)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v15

    .line 224
    if-ne v15, v8, :cond_8

    .line 225
    .line 226
    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 227
    .line 228
    invoke-static {v15}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 229
    .line 230
    .line 231
    move-result-object v15

    .line 232
    invoke-virtual {v4, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_8
    check-cast v15, Lz0/t0;

    .line 236
    .line 237
    const v9, 0x4fc95d34

    .line 238
    .line 239
    .line 240
    invoke-static {v9, v4, v1}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v9

    .line 244
    if-ne v9, v8, :cond_9

    .line 245
    .line 246
    new-instance v9, Lw7/n;

    .line 247
    .line 248
    invoke-direct {v9, v12, v1}, Lw7/n;-><init>(Lz0/t0;I)V

    .line 249
    .line 250
    .line 251
    invoke-static {v9}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 252
    .line 253
    .line 254
    move-result-object v9

    .line 255
    invoke-virtual {v4, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    :cond_9
    check-cast v9, Lz0/D1;

    .line 259
    .line 260
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 261
    .line 262
    .line 263
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v9

    .line 267
    check-cast v9, Ljava/lang/Boolean;

    .line 268
    .line 269
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 270
    .line 271
    .line 272
    move-result v9

    .line 273
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 274
    .line 275
    if-eqz v9, :cond_20

    .line 276
    .line 277
    const v9, -0x568e1bd0

    .line 278
    .line 279
    .line 280
    invoke-virtual {v4, v9}, Lz0/q;->P(I)V

    .line 281
    .line 282
    .line 283
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v9

    .line 287
    move-object/from16 v1, p3

    .line 288
    .line 289
    invoke-virtual {v1, v4, v9}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    const/high16 v9, 0x3f800000    # 1.0f

    .line 293
    .line 294
    invoke-static {v12, v9}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    if-eqz v6, :cond_a

    .line 299
    .line 300
    sget v17, Lcom/apple/android/music/ui/modal/L;->h:F

    .line 301
    .line 302
    :goto_6
    move/from16 v9, v17

    .line 303
    .line 304
    move-object/from16 v17, v12

    .line 305
    .line 306
    goto :goto_7

    .line 307
    :cond_a
    sget v17, Lcom/apple/android/music/ui/modal/L;->e:F

    .line 308
    .line 309
    goto :goto_6

    .line 310
    :goto_7
    sget v12, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 311
    .line 312
    invoke-static {v1, v12, v9, v12, v12}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    const v9, 0x4fca122e

    .line 317
    .line 318
    .line 319
    invoke-virtual {v4, v9}, Lz0/q;->P(I)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v4, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v9

    .line 326
    invoke-virtual {v4, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v18

    .line 330
    or-int v9, v9, v18

    .line 331
    .line 332
    and-int/lit16 v5, v5, 0x380

    .line 333
    .line 334
    const/16 v6, 0x100

    .line 335
    .line 336
    if-ne v5, v6, :cond_b

    .line 337
    .line 338
    const/4 v6, 0x1

    .line 339
    goto :goto_8

    .line 340
    :cond_b
    const/4 v6, 0x0

    .line 341
    :goto_8
    or-int/2addr v6, v9

    .line 342
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v9

    .line 346
    if-nez v6, :cond_c

    .line 347
    .line 348
    if-ne v9, v8, :cond_d

    .line 349
    .line 350
    :cond_c
    new-instance v9, Lw7/o;

    .line 351
    .line 352
    invoke-direct {v9, v0, v3, v15, v13}, Lw7/o;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Loi/l;Lz0/t0;Lz0/t0;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v4, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    :cond_d
    check-cast v9, Loi/l;

    .line 359
    .line 360
    const/4 v6, 0x0

    .line 361
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    .line 362
    .line 363
    .line 364
    invoke-static {v1, v9}, LT0/e;->a(LO0/i;Loi/l;)LO0/i;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    const/4 v6, 0x3

    .line 369
    const/4 v9, 0x0

    .line 370
    invoke-static {v1, v9, v6}, LK/i0;->b(LO0/i;LQ/k;I)LO0/i;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    sget-object v6, LO0/c$a;->k:LO0/e$b;

    .line 375
    .line 376
    const/4 v9, 0x2

    .line 377
    invoke-static {v1, v6, v9}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 378
    .line 379
    .line 380
    move-result-object v1

    .line 381
    const v6, 0x4fca700e

    .line 382
    .line 383
    .line 384
    invoke-virtual {v4, v6}, Lz0/q;->P(I)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v6

    .line 391
    if-ne v6, v8, :cond_e

    .line 392
    .line 393
    new-instance v6, LW/n;

    .line 394
    .line 395
    const/16 v9, 0xe

    .line 396
    .line 397
    invoke-direct {v6, v10, v9}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v4, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 401
    .line 402
    .line 403
    :cond_e
    check-cast v6, Loi/l;

    .line 404
    .line 405
    const/4 v9, 0x0

    .line 406
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 407
    .line 408
    .line 409
    invoke-static {v1, v6}, Lm1/r0;->a(LO0/i;Loi/l;)LO0/i;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    const v6, 0x4fca8446

    .line 414
    .line 415
    .line 416
    invoke-virtual {v4, v6}, Lz0/q;->P(I)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v6

    .line 423
    if-ne v6, v8, :cond_f

    .line 424
    .line 425
    new-instance v6, LSa/y;

    .line 426
    .line 427
    const/4 v9, 0x4

    .line 428
    invoke-direct {v6, v9}, LSa/y;-><init>(I)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v4, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    :cond_f
    check-cast v6, Loi/l;

    .line 435
    .line 436
    const/4 v9, 0x0

    .line 437
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 438
    .line 439
    .line 440
    invoke-static {v1, v6}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    const v6, 0x4fca93e5

    .line 445
    .line 446
    .line 447
    invoke-virtual {v4, v6}, Lz0/q;->P(I)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v6

    .line 454
    if-ne v6, v8, :cond_10

    .line 455
    .line 456
    new-instance v6, LPb/c;

    .line 457
    .line 458
    const/16 v9, 0x8

    .line 459
    .line 460
    invoke-direct {v6, v9}, LPb/c;-><init>(I)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v4, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 464
    .line 465
    .line 466
    :cond_10
    check-cast v6, Loi/l;

    .line 467
    .line 468
    const/4 v9, 0x0

    .line 469
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 470
    .line 471
    .line 472
    invoke-static {v1, v6}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 473
    .line 474
    .line 475
    move-result-object v1

    .line 476
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v6

    .line 480
    move-object v9, v6

    .line 481
    check-cast v9, Ljava/lang/String;

    .line 482
    .line 483
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isPlaylistCollaborator()Z

    .line 484
    .line 485
    .line 486
    move-result v6

    .line 487
    if-nez v6, :cond_11

    .line 488
    .line 489
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getEditState()LQj/x0;

    .line 490
    .line 491
    .line 492
    move-result-object v6

    .line 493
    invoke-interface {v6}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v6

    .line 497
    move-object/from16 v19, v1

    .line 498
    .line 499
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 500
    .line 501
    if-eq v6, v1, :cond_12

    .line 502
    .line 503
    const/4 v1, 0x1

    .line 504
    :goto_9
    const/4 v6, 0x0

    .line 505
    goto :goto_a

    .line 506
    :cond_11
    move-object/from16 v19, v1

    .line 507
    .line 508
    :cond_12
    const/4 v1, 0x0

    .line 509
    goto :goto_9

    .line 510
    :goto_a
    invoke-virtual {v0, v4, v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isEmptyState(Lz0/n;I)Z

    .line 511
    .line 512
    .line 513
    move-result v20

    .line 514
    if-eqz v20, :cond_13

    .line 515
    .line 516
    const v6, -0x566e6ec5

    .line 517
    .line 518
    .line 519
    invoke-virtual {v4, v6}, Lz0/q;->P(I)V

    .line 520
    .line 521
    .line 522
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 523
    .line 524
    invoke-virtual {v4, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    move-result-object v6

    .line 528
    check-cast v6, Lbc/g;

    .line 529
    .line 530
    iget-object v6, v6, Lbc/g;->b:Lg8/a;

    .line 531
    .line 532
    invoke-virtual {v6, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 533
    .line 534
    .line 535
    move-result-object v6

    .line 536
    const/4 v11, 0x0

    .line 537
    invoke-virtual {v4, v11}, Lz0/q;->Y(Z)V

    .line 538
    .line 539
    .line 540
    :goto_b
    move-object v11, v6

    .line 541
    goto :goto_c

    .line 542
    :cond_13
    const v6, -0x566cf704

    .line 543
    .line 544
    .line 545
    invoke-virtual {v4, v6}, Lz0/q;->P(I)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v11, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 549
    .line 550
    .line 551
    move-result-object v6

    .line 552
    const/4 v11, 0x0

    .line 553
    invoke-virtual {v4, v11}, Lz0/q;->Y(Z)V

    .line 554
    .line 555
    .line 556
    goto :goto_b

    .line 557
    :goto_c
    invoke-static {v4}, LXb/m;->b(Lz0/n;)Lw0/u5;

    .line 558
    .line 559
    .line 560
    move-result-object v6

    .line 561
    move/from16 v20, v1

    .line 562
    .line 563
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 564
    .line 565
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v1

    .line 569
    check-cast v1, Lbc/a;

    .line 570
    .line 571
    move-object/from16 v22, v9

    .line 572
    .line 573
    move-object/from16 v21, v10

    .line 574
    .line 575
    iget-wide v9, v1, Lbc/a;->l:J

    .line 576
    .line 577
    const/high16 v1, 0x3f800000    # 1.0f

    .line 578
    .line 579
    invoke-static {v9, v10, v1}, LV0/y;->b(JF)J

    .line 580
    .line 581
    .line 582
    move-result-wide v9

    .line 583
    const/4 v1, -0x2

    .line 584
    const/4 v7, 0x0

    .line 585
    invoke-static {v6, v9, v10, v7, v1}, Lw0/u5;->b(Lw0/u5;JLp0/A0;I)Lw0/u5;

    .line 586
    .line 587
    .line 588
    move-result-object v1

    .line 589
    const v6, 0x4fcaafca

    .line 590
    .line 591
    .line 592
    invoke-virtual {v4, v6}, Lz0/q;->P(I)V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v4, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 596
    .line 597
    .line 598
    move-result v6

    .line 599
    const/16 v9, 0x100

    .line 600
    .line 601
    if-ne v5, v9, :cond_14

    .line 602
    .line 603
    const/4 v5, 0x1

    .line 604
    goto :goto_d

    .line 605
    :cond_14
    const/4 v5, 0x0

    .line 606
    :goto_d
    or-int/2addr v5, v6

    .line 607
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 608
    .line 609
    .line 610
    move-result-object v6

    .line 611
    if-nez v5, :cond_15

    .line 612
    .line 613
    if-ne v6, v8, :cond_16

    .line 614
    .line 615
    :cond_15
    new-instance v6, Lcom/apple/mediaservices/amskit/purchase/google/a;

    .line 616
    .line 617
    const/4 v5, 0x1

    .line 618
    invoke-direct {v6, v3, v13, v15, v5}, Lcom/apple/mediaservices/amskit/purchase/google/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 619
    .line 620
    .line 621
    invoke-virtual {v4, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    :cond_16
    move-object v10, v6

    .line 625
    check-cast v10, Loi/l;

    .line 626
    .line 627
    const/4 v9, 0x0

    .line 628
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 629
    .line 630
    .line 631
    sget-object v14, Lw7/a;->a:LH0/h;

    .line 632
    .line 633
    move-object/from16 v5, v21

    .line 634
    .line 635
    const/16 v21, 0x0

    .line 636
    .line 637
    const/high16 v24, 0x180000

    .line 638
    .line 639
    move/from16 v18, v12

    .line 640
    .line 641
    const/4 v12, 0x0

    .line 642
    const/4 v13, 0x0

    .line 643
    const/16 v16, 0x0

    .line 644
    .line 645
    move-object/from16 v6, v17

    .line 646
    .line 647
    const/16 v17, 0x0

    .line 648
    .line 649
    move/from16 v9, v18

    .line 650
    .line 651
    const/16 v18, 0x0

    .line 652
    .line 653
    move-object v15, v8

    .line 654
    move-object/from16 v8, v19

    .line 655
    .line 656
    const/16 v19, 0x0

    .line 657
    .line 658
    move-object/from16 v23, v15

    .line 659
    .line 660
    move/from16 v15, v20

    .line 661
    .line 662
    const/16 v20, 0x0

    .line 663
    .line 664
    const/16 v25, 0x0

    .line 665
    .line 666
    const/16 v26, 0x3f30

    .line 667
    .line 668
    move-object/from16 v28, v22

    .line 669
    .line 670
    move-object/from16 v22, v1

    .line 671
    .line 672
    move-object/from16 v1, v23

    .line 673
    .line 674
    move-object/from16 v23, v4

    .line 675
    .line 676
    move v4, v9

    .line 677
    move-object/from16 v9, v28

    .line 678
    .line 679
    invoke-static/range {v8 .. v26}, LXb/m;->a(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;ILjava/lang/String;LH0/h;ZZZIILoi/a;Loi/p;Lw0/u5;Lz0/n;III)V

    .line 680
    .line 681
    .line 682
    move-object/from16 v8, v23

    .line 683
    .line 684
    const v9, 0x4fcb158e

    .line 685
    .line 686
    .line 687
    invoke-virtual {v8, v9}, Lz0/q;->P(I)V

    .line 688
    .line 689
    .line 690
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    move-result-object v9

    .line 694
    const-wide/16 v10, 0x0

    .line 695
    .line 696
    if-ne v9, v1, :cond_17

    .line 697
    .line 698
    new-instance v9, Lz0/B0;

    .line 699
    .line 700
    invoke-direct {v9, v10, v11}, Lz0/B0;-><init>(J)V

    .line 701
    .line 702
    .line 703
    invoke-virtual {v8, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 704
    .line 705
    .line 706
    :cond_17
    check-cast v9, Lz0/s0;

    .line 707
    .line 708
    const/4 v12, 0x0

    .line 709
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSession()LJ9/a;

    .line 713
    .line 714
    .line 715
    move-result-object v12

    .line 716
    if-eqz v12, :cond_18

    .line 717
    .line 718
    invoke-interface {v12}, LJ9/a;->numOfItems()I

    .line 719
    .line 720
    .line 721
    move-result v12

    .line 722
    goto :goto_e

    .line 723
    :cond_18
    const/4 v12, 0x0

    .line 724
    :goto_e
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 725
    .line 726
    .line 727
    move-result-object v12

    .line 728
    const v13, 0x4fcb23a9

    .line 729
    .line 730
    .line 731
    invoke-virtual {v8, v13}, Lz0/q;->P(I)V

    .line 732
    .line 733
    .line 734
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 735
    .line 736
    .line 737
    move-result v13

    .line 738
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v14

    .line 742
    if-nez v13, :cond_19

    .line 743
    .line 744
    if-ne v14, v1, :cond_1a

    .line 745
    .line 746
    :cond_19
    new-instance v14, Lw7/D;

    .line 747
    .line 748
    invoke-direct {v14, v0, v9, v7}, Lw7/D;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lz0/s0;Lkotlin/coroutines/Continuation;)V

    .line 749
    .line 750
    .line 751
    invoke-virtual {v8, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 752
    .line 753
    .line 754
    :cond_1a
    check-cast v14, Loi/p;

    .line 755
    .line 756
    const/4 v0, 0x0

    .line 757
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 758
    .line 759
    .line 760
    invoke-static {v12, v14, v8}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 761
    .line 762
    .line 763
    if-lez v2, :cond_1f

    .line 764
    .line 765
    invoke-static {v6}, Lcom/apple/android/music/utils/ExtensionsKt;->u(LO0/i;)LO0/i;

    .line 766
    .line 767
    .line 768
    move-result-object v17

    .line 769
    sget v21, Lcom/apple/android/music/ui/modal/L;->g:F

    .line 770
    .line 771
    const/16 v22, 0x2

    .line 772
    .line 773
    const/16 v19, 0x0

    .line 774
    .line 775
    move/from16 v20, v4

    .line 776
    .line 777
    move/from16 v18, v4

    .line 778
    .line 779
    invoke-static/range {v17 .. v22}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 780
    .line 781
    .line 782
    move-result-object v0

    .line 783
    invoke-interface {v9}, Lz0/s0;->m()J

    .line 784
    .line 785
    .line 786
    move-result-wide v6

    .line 787
    cmp-long v1, v6, v10

    .line 788
    .line 789
    const v4, 0x7f120030

    .line 790
    .line 791
    .line 792
    if-nez v1, :cond_1b

    .line 793
    .line 794
    const v1, -0x565d5424

    .line 795
    .line 796
    .line 797
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 798
    .line 799
    .line 800
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 801
    .line 802
    .line 803
    move-result-object v1

    .line 804
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    move-result-object v1

    .line 808
    invoke-static {v4, v2, v1, v8}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    move-result-object v1

    .line 812
    const/4 v9, 0x0

    .line 813
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 814
    .line 815
    .line 816
    const/4 v9, 0x0

    .line 817
    goto/16 :goto_10

    .line 818
    .line 819
    :cond_1b
    const v1, -0x5659d143

    .line 820
    .line 821
    .line 822
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 823
    .line 824
    .line 825
    invoke-virtual/range {v27 .. v27}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 826
    .line 827
    .line 828
    move-result-object v1

    .line 829
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 830
    .line 831
    .line 832
    move-result-object v6

    .line 833
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 834
    .line 835
    .line 836
    move-result-object v6

    .line 837
    invoke-virtual {v1, v4, v2, v6}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 838
    .line 839
    .line 840
    move-result-object v1

    .line 841
    sget-object v4, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 842
    .line 843
    invoke-interface {v9}, Lz0/s0;->m()J

    .line 844
    .line 845
    .line 846
    move-result-wide v6

    .line 847
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 848
    .line 849
    .line 850
    cmp-long v4, v6, v10

    .line 851
    .line 852
    const v9, 0x7f14034e

    .line 853
    .line 854
    .line 855
    if-gtz v4, :cond_1c

    .line 856
    .line 857
    const-string v4, ""

    .line 858
    .line 859
    goto :goto_f

    .line 860
    :cond_1c
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 861
    .line 862
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 863
    .line 864
    .line 865
    move-result-object v4

    .line 866
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 867
    .line 868
    .line 869
    move-result-object v4

    .line 870
    sget-object v12, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 871
    .line 872
    invoke-virtual {v12, v6, v7}, Ljava/util/concurrent/TimeUnit;->toHours(J)J

    .line 873
    .line 874
    .line 875
    move-result-wide v13

    .line 876
    invoke-virtual {v12, v6, v7}, Ljava/util/concurrent/TimeUnit;->toMinutes(J)J

    .line 877
    .line 878
    .line 879
    move-result-wide v6

    .line 880
    sget-object v12, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 881
    .line 882
    invoke-virtual {v12, v13, v14}, Ljava/util/concurrent/TimeUnit;->toMinutes(J)J

    .line 883
    .line 884
    .line 885
    move-result-wide v15

    .line 886
    sub-long/2addr v6, v15

    .line 887
    cmp-long v12, v13, v10

    .line 888
    .line 889
    const v15, 0x7f120013

    .line 890
    .line 891
    .line 892
    if-lez v12, :cond_1e

    .line 893
    .line 894
    cmp-long v10, v6, v10

    .line 895
    .line 896
    const v11, 0x7f120012

    .line 897
    .line 898
    .line 899
    if-lez v10, :cond_1d

    .line 900
    .line 901
    long-to-int v10, v13

    .line 902
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 903
    .line 904
    .line 905
    move-result-object v12

    .line 906
    filled-new-array {v12}, [Ljava/lang/Object;

    .line 907
    .line 908
    .line 909
    move-result-object v12

    .line 910
    invoke-virtual {v4, v11, v10, v12}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 911
    .line 912
    .line 913
    move-result-object v10

    .line 914
    long-to-int v6, v6

    .line 915
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 916
    .line 917
    .line 918
    move-result-object v7

    .line 919
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 920
    .line 921
    .line 922
    move-result-object v7

    .line 923
    invoke-virtual {v4, v15, v6, v7}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v6

    .line 927
    filled-new-array {v10, v6}, [Ljava/lang/Object;

    .line 928
    .line 929
    .line 930
    move-result-object v6

    .line 931
    invoke-virtual {v4, v9, v6}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 932
    .line 933
    .line 934
    move-result-object v4

    .line 935
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 936
    .line 937
    .line 938
    goto :goto_f

    .line 939
    :cond_1d
    long-to-int v6, v13

    .line 940
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 941
    .line 942
    .line 943
    move-result-object v7

    .line 944
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 945
    .line 946
    .line 947
    move-result-object v7

    .line 948
    invoke-virtual {v4, v11, v6, v7}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 949
    .line 950
    .line 951
    move-result-object v4

    .line 952
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 953
    .line 954
    .line 955
    goto :goto_f

    .line 956
    :cond_1e
    long-to-int v6, v6

    .line 957
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 958
    .line 959
    .line 960
    move-result-object v7

    .line 961
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 962
    .line 963
    .line 964
    move-result-object v7

    .line 965
    invoke-virtual {v4, v15, v6, v7}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 966
    .line 967
    .line 968
    move-result-object v4

    .line 969
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 970
    .line 971
    .line 972
    :goto_f
    filled-new-array {v1, v4}, [Ljava/lang/Object;

    .line 973
    .line 974
    .line 975
    move-result-object v1

    .line 976
    invoke-static {v9, v1, v8}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 977
    .line 978
    .line 979
    move-result-object v1

    .line 980
    const/4 v9, 0x0

    .line 981
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 982
    .line 983
    .line 984
    :goto_10
    invoke-static {v1, v0, v8, v9}, LD1/v;->b(Ljava/lang/String;LO0/i;Lz0/n;I)V

    .line 985
    .line 986
    .line 987
    goto :goto_11

    .line 988
    :cond_1f
    const/4 v9, 0x0

    .line 989
    :goto_11
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 990
    .line 991
    .line 992
    goto :goto_12

    .line 993
    :cond_20
    move v9, v1

    .line 994
    move-object v8, v4

    .line 995
    move-object v5, v10

    .line 996
    move-object v6, v12

    .line 997
    const v0, -0x5652a17c

    .line 998
    .line 999
    .line 1000
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 1001
    .line 1002
    .line 1003
    const/4 v0, 0x1

    .line 1004
    int-to-float v0, v0

    .line 1005
    invoke-static {v6, v0}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v0

    .line 1009
    invoke-static {v0, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 1010
    .line 1011
    .line 1012
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 1013
    .line 1014
    .line 1015
    :goto_12
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v8

    .line 1019
    if-eqz v8, :cond_21

    .line 1020
    .line 1021
    new-instance v0, Lw7/q;

    .line 1022
    .line 1023
    move-object/from16 v1, p0

    .line 1024
    .line 1025
    move-object/from16 v4, p3

    .line 1026
    .line 1027
    move/from16 v6, p5

    .line 1028
    .line 1029
    move/from16 v7, p7

    .line 1030
    .line 1031
    invoke-direct/range {v0 .. v7}, Lw7/q;-><init>(LH0/h;ILoi/l;LH0/h;Loi/l;ZI)V

    .line 1032
    .line 1033
    .line 1034
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 1035
    .line 1036
    :cond_21
    return-void

    .line 1037
    :cond_22
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1038
    .line 1039
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 1040
    .line 1041
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1042
    .line 1043
    .line 1044
    throw v0
.end method

.method public static final d(Lz0/n;I)V
    .locals 27

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    const v1, -0x574bdd0d    # -1.9999171E-14f

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p0

    .line 7
    .line 8
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 22
    .line 23
    .line 24
    move-object/from16 v23, v1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    const v2, 0x7f1407f2

    .line 28
    .line 29
    .line 30
    invoke-static {v1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 35
    .line 36
    invoke-virtual {v1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lbc/a;

    .line 41
    .line 42
    iget-wide v3, v3, Lbc/a;->l:J

    .line 43
    .line 44
    const v5, 0x3f19999a    # 0.6f

    .line 45
    .line 46
    .line 47
    invoke-static {v3, v4, v5}, LV0/y;->b(JF)J

    .line 48
    .line 49
    .line 50
    move-result-wide v4

    .line 51
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 52
    .line 53
    invoke-virtual {v1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Lbc/g;

    .line 58
    .line 59
    iget-object v3, v3, Lbc/g;->b:Lg8/a;

    .line 60
    .line 61
    invoke-virtual {v3, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 62
    .line 63
    .line 64
    move-result-object v22

    .line 65
    const/16 v21, 0x0

    .line 66
    .line 67
    const/16 v24, 0x0

    .line 68
    .line 69
    const/4 v3, 0x0

    .line 70
    const-wide/16 v6, 0x0

    .line 71
    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v9, 0x0

    .line 74
    const/4 v10, 0x0

    .line 75
    const-wide/16 v11, 0x0

    .line 76
    .line 77
    const/4 v13, 0x0

    .line 78
    const/4 v14, 0x0

    .line 79
    const-wide/16 v15, 0x0

    .line 80
    .line 81
    const/16 v17, 0x0

    .line 82
    .line 83
    const/16 v18, 0x0

    .line 84
    .line 85
    const/16 v19, 0x0

    .line 86
    .line 87
    const/16 v20, 0x0

    .line 88
    .line 89
    const/16 v25, 0x0

    .line 90
    .line 91
    const v26, 0x1fffa

    .line 92
    .line 93
    .line 94
    move-object/from16 v23, v1

    .line 95
    .line 96
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 97
    .line 98
    .line 99
    :goto_1
    invoke-virtual/range {v23 .. v23}, Lz0/q;->a0()Lz0/S0;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-eqz v1, :cond_2

    .line 104
    .line 105
    new-instance v2, LX2/x;

    .line 106
    .line 107
    invoke-direct {v2, v0}, LX2/x;-><init>(I)V

    .line 108
    .line 109
    .line 110
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 111
    .line 112
    :cond_2
    return-void
.end method
