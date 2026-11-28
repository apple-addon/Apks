.class public final LUa/F;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LUa/F$g;
    }
.end annotation


# direct methods
.method public static final a(Lz0/n;I)V
    .locals 20

    .line 1
    const v1, 0xbdf42b6

    .line 2
    .line 3
    .line 4
    move-object/from16 v2, p0

    .line 5
    .line 6
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v11

    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_b

    .line 23
    .line 24
    :cond_1
    :goto_0
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 25
    .line 26
    invoke-virtual {v11, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroid/content/Context;

    .line 31
    .line 32
    sget-object v2, LTa/T;->a:Lz0/E1;

    .line 33
    .line 34
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, LTa/m0;

    .line 39
    .line 40
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    iget v4, v3, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 49
    .line 50
    iget v3, v3, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 51
    .line 52
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-static {v11}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    if-eqz v4, :cond_29

    .line 61
    .line 62
    instance-of v5, v4, Landroidx/lifecycle/q;

    .line 63
    .line 64
    if-eqz v5, :cond_2

    .line 65
    .line 66
    move-object v5, v4

    .line 67
    check-cast v5, Landroidx/lifecycle/q;

    .line 68
    .line 69
    invoke-interface {v5}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    sget-object v5, Ls3/a$a;->b:Ls3/a$a;

    .line 75
    .line 76
    :goto_1
    sget-object v6, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 77
    .line 78
    const-class v7, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 79
    .line 80
    invoke-virtual {v6, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-static {v6, v4, v5, v11}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 89
    .line 90
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getEditState()LQj/x0;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-static {v5, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 95
    .line 96
    .line 97
    move-result-object v15

    .line 98
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getTypingSpeed()LQj/x0;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    invoke-static {v5, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getCpuLoadState()LQj/x0;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-static {v4, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    sget-object v6, LTa/s;->a:LTa/s;

    .line 115
    .line 116
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    sget-object v6, LTa/s;->h:LQj/l0;

    .line 120
    .line 121
    invoke-static {v6, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    check-cast v7, LTa/a;

    .line 130
    .line 131
    iget-object v7, v7, LTa/a;->a:Ljava/lang/Enum;

    .line 132
    .line 133
    check-cast v7, LTa/e;

    .line 134
    .line 135
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    check-cast v6, LTa/a;

    .line 140
    .line 141
    iget-object v6, v6, LTa/a;->b:LTa/c;

    .line 142
    .line 143
    const v8, -0x5318ca81

    .line 144
    .line 145
    .line 146
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 154
    .line 155
    if-ne v8, v9, :cond_3

    .line 156
    .line 157
    const/high16 v8, 0x3f800000    # 1.0f

    .line 158
    .line 159
    invoke-static {v8}, LI/e;->a(F)LI/c;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    invoke-virtual {v11, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_3
    check-cast v8, LI/c;

    .line 167
    .line 168
    const/4 v10, 0x0

    .line 169
    const v12, -0x5318c498

    .line 170
    .line 171
    .line 172
    invoke-static {v12, v11, v10}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v12

    .line 176
    const/4 v13, 0x0

    .line 177
    if-ne v12, v9, :cond_4

    .line 178
    .line 179
    new-instance v12, Lz0/z0;

    .line 180
    .line 181
    invoke-direct {v12, v13}, Lz0/z0;-><init>(F)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_4
    move-object/from16 v18, v12

    .line 188
    .line 189
    check-cast v18, Lz0/q0;

    .line 190
    .line 191
    const v12, -0x5318bd18

    .line 192
    .line 193
    .line 194
    invoke-static {v12, v11, v10}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v12

    .line 198
    if-ne v12, v9, :cond_5

    .line 199
    .line 200
    new-instance v12, Lz0/z0;

    .line 201
    .line 202
    invoke-direct {v12, v13}, Lz0/z0;-><init>(F)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    :cond_5
    check-cast v12, Lz0/q0;

    .line 209
    .line 210
    const v13, -0x5318b649

    .line 211
    .line 212
    .line 213
    invoke-static {v13, v11, v10}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v13

    .line 217
    const/4 v10, 0x2

    .line 218
    const/4 v14, 0x1

    .line 219
    if-ne v13, v9, :cond_9

    .line 220
    .line 221
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v13

    .line 225
    check-cast v13, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 226
    .line 227
    sget-object v17, LUa/F$g;->b:[I

    .line 228
    .line 229
    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    .line 230
    .line 231
    .line 232
    move-result v13

    .line 233
    aget v13, v17, v13

    .line 234
    .line 235
    if-eq v13, v14, :cond_8

    .line 236
    .line 237
    if-eq v13, v10, :cond_7

    .line 238
    .line 239
    const/4 v10, 0x3

    .line 240
    if-eq v13, v10, :cond_6

    .line 241
    .line 242
    const/high16 v10, 0x40a00000    # 5.0f

    .line 243
    .line 244
    goto :goto_2

    .line 245
    :cond_6
    const v10, 0x40166666    # 2.35f

    .line 246
    .line 247
    .line 248
    goto :goto_2

    .line 249
    :cond_7
    const/high16 v10, 0x40000000    # 2.0f

    .line 250
    .line 251
    goto :goto_2

    .line 252
    :cond_8
    const v10, 0x3fa66666    # 1.3f

    .line 253
    .line 254
    .line 255
    :goto_2
    new-instance v13, Lz0/z0;

    .line 256
    .line 257
    invoke-direct {v13, v10}, Lz0/z0;-><init>(F)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    :cond_9
    check-cast v13, Lz0/q0;

    .line 264
    .line 265
    const v10, -0x5318a927

    .line 266
    .line 267
    .line 268
    const/4 v14, 0x0

    .line 269
    invoke-static {v10, v11, v14}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v10

    .line 273
    if-ne v10, v9, :cond_d

    .line 274
    .line 275
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v10

    .line 279
    check-cast v10, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 280
    .line 281
    sget-object v14, LUa/F$g;->b:[I

    .line 282
    .line 283
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 284
    .line 285
    .line 286
    move-result v10

    .line 287
    aget v10, v14, v10

    .line 288
    .line 289
    const/4 v14, 0x1

    .line 290
    if-eq v10, v14, :cond_c

    .line 291
    .line 292
    const/4 v14, 0x2

    .line 293
    if-eq v10, v14, :cond_b

    .line 294
    .line 295
    const/4 v14, 0x3

    .line 296
    if-eq v10, v14, :cond_a

    .line 297
    .line 298
    const v14, 0x3fd9999a    # 1.7f

    .line 299
    .line 300
    .line 301
    goto :goto_3

    .line 302
    :cond_a
    const v14, 0x3fcccccd    # 1.6f

    .line 303
    .line 304
    .line 305
    goto :goto_3

    .line 306
    :cond_b
    const v14, 0x3fb33333    # 1.4f

    .line 307
    .line 308
    .line 309
    goto :goto_3

    .line 310
    :cond_c
    const/high16 v14, 0x40000000    # 2.0f

    .line 311
    .line 312
    :goto_3
    new-instance v10, Lz0/z0;

    .line 313
    .line 314
    invoke-direct {v10, v14}, Lz0/z0;-><init>(F)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v11, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    :cond_d
    move-object v14, v10

    .line 321
    check-cast v14, Lz0/q0;

    .line 322
    .line 323
    const/4 v10, 0x0

    .line 324
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 325
    .line 326
    .line 327
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 328
    .line 329
    .line 330
    move-result-object v10

    .line 331
    move-object/from16 p0, v13

    .line 332
    .line 333
    const v13, -0x5318906c

    .line 334
    .line 335
    .line 336
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v11, v3}, Lz0/q;->e(I)Z

    .line 340
    .line 341
    .line 342
    move-result v13

    .line 343
    move/from16 v16, v13

    .line 344
    .line 345
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v13

    .line 349
    const/4 v0, 0x0

    .line 350
    if-nez v16, :cond_e

    .line 351
    .line 352
    if-ne v13, v9, :cond_f

    .line 353
    .line 354
    :cond_e
    new-instance v13, LUa/F$a;

    .line 355
    .line 356
    invoke-direct {v13, v3, v12, v0}, LUa/F$a;-><init>(ILz0/q0;Lkotlin/coroutines/Continuation;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 360
    .line 361
    .line 362
    :cond_f
    check-cast v13, Loi/p;

    .line 363
    .line 364
    const/4 v0, 0x0

    .line 365
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 366
    .line 367
    .line 368
    invoke-static {v10, v13, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 369
    .line 370
    .line 371
    const v0, -0x147190a4

    .line 372
    .line 373
    .line 374
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 375
    .line 376
    .line 377
    const v0, 0x7a4df955

    .line 378
    .line 379
    .line 380
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    if-ne v0, v9, :cond_10

    .line 388
    .line 389
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 390
    .line 391
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v11, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 395
    .line 396
    .line 397
    :cond_10
    check-cast v0, Ljava/util/Map;

    .line 398
    .line 399
    const/4 v10, 0x0

    .line 400
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 401
    .line 402
    .line 403
    const v10, 0x7a4e029e

    .line 404
    .line 405
    .line 406
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v11, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v10

    .line 413
    invoke-virtual {v11, v3}, Lz0/q;->e(I)Z

    .line 414
    .line 415
    .line 416
    move-result v13

    .line 417
    or-int/2addr v10, v13

    .line 418
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v13

    .line 422
    if-nez v10, :cond_11

    .line 423
    .line 424
    if-ne v13, v9, :cond_12

    .line 425
    .line 426
    :cond_11
    new-instance v10, LUa/E;

    .line 427
    .line 428
    invoke-direct {v10, v7, v0, v1, v3}, LUa/E;-><init>(LTa/e;Ljava/util/Map;Landroid/content/Context;I)V

    .line 429
    .line 430
    .line 431
    invoke-static {v10}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 432
    .line 433
    .line 434
    move-result-object v13

    .line 435
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 436
    .line 437
    .line 438
    :cond_12
    check-cast v13, Lz0/D1;

    .line 439
    .line 440
    const/4 v10, 0x0

    .line 441
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 442
    .line 443
    .line 444
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 445
    .line 446
    const v3, 0x7a4e46c8

    .line 447
    .line 448
    .line 449
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 453
    .line 454
    .line 455
    move-result v3

    .line 456
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v10

    .line 460
    if-nez v3, :cond_13

    .line 461
    .line 462
    if-ne v10, v9, :cond_14

    .line 463
    .line 464
    :cond_13
    new-instance v10, LI/E0;

    .line 465
    .line 466
    const/4 v3, 0x1

    .line 467
    invoke-direct {v10, v0, v3}, LI/E0;-><init>(Ljava/lang/Object;I)V

    .line 468
    .line 469
    .line 470
    invoke-virtual {v11, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    :cond_14
    check-cast v10, Loi/l;

    .line 474
    .line 475
    const/4 v0, 0x0

    .line 476
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 477
    .line 478
    .line 479
    invoke-static {v1, v10, v11}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 480
    .line 481
    .line 482
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v1

    .line 486
    check-cast v1, Landroid/graphics/Bitmap;

    .line 487
    .line 488
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 489
    .line 490
    .line 491
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 496
    .line 497
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v3

    .line 501
    check-cast v3, Ljava/lang/Number;

    .line 502
    .line 503
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 504
    .line 505
    .line 506
    move-result v3

    .line 507
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 508
    .line 509
    .line 510
    move-result-object v3

    .line 511
    const v10, -0x531854db

    .line 512
    .line 513
    .line 514
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v11, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 518
    .line 519
    .line 520
    move-result v10

    .line 521
    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    move-result v13

    .line 525
    or-int/2addr v10, v13

    .line 526
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v13

    .line 530
    if-nez v10, :cond_15

    .line 531
    .line 532
    if-ne v13, v9, :cond_16

    .line 533
    .line 534
    :cond_15
    move-object/from16 v16, v12

    .line 535
    .line 536
    goto :goto_4

    .line 537
    :cond_16
    move-object v5, v12

    .line 538
    move-object v12, v13

    .line 539
    move-object v10, v14

    .line 540
    const/16 v19, 0x1

    .line 541
    .line 542
    move-object/from16 v13, p0

    .line 543
    .line 544
    goto :goto_5

    .line 545
    :goto_4
    new-instance v12, LUa/F$b;

    .line 546
    .line 547
    const/16 v17, 0x0

    .line 548
    .line 549
    move-object/from16 v13, v16

    .line 550
    .line 551
    move-object/from16 v16, v5

    .line 552
    .line 553
    move-object v5, v13

    .line 554
    move-object/from16 v13, p0

    .line 555
    .line 556
    const/16 v19, 0x1

    .line 557
    .line 558
    invoke-direct/range {v12 .. v17}, LUa/F$b;-><init>(Lz0/q0;Lz0/q0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 559
    .line 560
    .line 561
    move-object v10, v14

    .line 562
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 563
    .line 564
    .line 565
    :goto_5
    check-cast v12, Loi/p;

    .line 566
    .line 567
    const/4 v14, 0x0

    .line 568
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 569
    .line 570
    .line 571
    invoke-static {v0, v3, v12, v11}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 572
    .line 573
    .line 574
    sget-object v0, LTa/c;->RUNNING:LTa/c;

    .line 575
    .line 576
    if-ne v6, v0, :cond_17

    .line 577
    .line 578
    move-object v0, v13

    .line 579
    move/from16 v13, v19

    .line 580
    .line 581
    goto :goto_6

    .line 582
    :cond_17
    move-object v0, v13

    .line 583
    const/4 v13, 0x0

    .line 584
    :goto_6
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 585
    .line 586
    .line 587
    move-result-object v3

    .line 588
    const v6, -0x5317df2d

    .line 589
    .line 590
    .line 591
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v11, v13}, Lz0/q;->c(Z)Z

    .line 595
    .line 596
    .line 597
    move-result v6

    .line 598
    invoke-virtual {v11, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 599
    .line 600
    .line 601
    move-result v12

    .line 602
    or-int/2addr v6, v12

    .line 603
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 604
    .line 605
    .line 606
    move-result-object v12

    .line 607
    if-nez v6, :cond_18

    .line 608
    .line 609
    if-ne v12, v9, :cond_19

    .line 610
    .line 611
    :cond_18
    new-instance v12, LUa/F$c;

    .line 612
    .line 613
    const/4 v6, 0x0

    .line 614
    invoke-direct {v12, v8, v6, v13}, LUa/F$c;-><init>(LI/c;Lkotlin/coroutines/Continuation;Z)V

    .line 615
    .line 616
    .line 617
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 618
    .line 619
    .line 620
    :cond_19
    check-cast v12, Loi/p;

    .line 621
    .line 622
    const/4 v14, 0x0

    .line 623
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 624
    .line 625
    .line 626
    invoke-static {v3, v12, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 627
    .line 628
    .line 629
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 630
    .line 631
    .line 632
    move-result-object v3

    .line 633
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 634
    .line 635
    .line 636
    move-result-object v6

    .line 637
    check-cast v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 638
    .line 639
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v12

    .line 643
    check-cast v12, LUa/e;

    .line 644
    .line 645
    const v14, -0x53179e1b

    .line 646
    .line 647
    .line 648
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    .line 649
    .line 650
    .line 651
    invoke-virtual {v11, v13}, Lz0/q;->c(Z)Z

    .line 652
    .line 653
    .line 654
    move-result v14

    .line 655
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 656
    .line 657
    .line 658
    move-result v16

    .line 659
    or-int v14, v14, v16

    .line 660
    .line 661
    invoke-virtual {v11, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 662
    .line 663
    .line 664
    move-result v16

    .line 665
    or-int v14, v14, v16

    .line 666
    .line 667
    move-object/from16 p0, v0

    .line 668
    .line 669
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    if-nez v14, :cond_1a

    .line 674
    .line 675
    if-ne v0, v9, :cond_1b

    .line 676
    .line 677
    :cond_1a
    move-object v0, v12

    .line 678
    goto :goto_7

    .line 679
    :cond_1b
    move v14, v13

    .line 680
    move-object/from16 v13, p0

    .line 681
    .line 682
    move/from16 p0, v14

    .line 683
    .line 684
    move-object v14, v12

    .line 685
    move-object v12, v0

    .line 686
    move-object v0, v14

    .line 687
    move-object v14, v4

    .line 688
    move-object/from16 v4, v18

    .line 689
    .line 690
    goto :goto_8

    .line 691
    :goto_7
    new-instance v12, LUa/F$d;

    .line 692
    .line 693
    move-object/from16 v16, v18

    .line 694
    .line 695
    const/16 v18, 0x0

    .line 696
    .line 697
    move-object v14, v4

    .line 698
    move-object/from16 v17, v15

    .line 699
    .line 700
    move-object/from16 v15, p0

    .line 701
    .line 702
    invoke-direct/range {v12 .. v18}, LUa/F$d;-><init>(ZLz0/t0;Lz0/q0;Lz0/q0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 703
    .line 704
    .line 705
    move/from16 p0, v13

    .line 706
    .line 707
    move-object v13, v15

    .line 708
    move-object/from16 v4, v16

    .line 709
    .line 710
    move-object/from16 v15, v17

    .line 711
    .line 712
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 713
    .line 714
    .line 715
    :goto_8
    check-cast v12, Loi/p;

    .line 716
    .line 717
    move-object/from16 v16, v5

    .line 718
    .line 719
    const/4 v5, 0x0

    .line 720
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 721
    .line 722
    .line 723
    invoke-static {v3, v6, v0, v12, v11}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 724
    .line 725
    .line 726
    invoke-static/range {p0 .. p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 727
    .line 728
    .line 729
    move-result-object v0

    .line 730
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 731
    .line 732
    .line 733
    move-result-object v3

    .line 734
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 735
    .line 736
    invoke-interface {v14}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 737
    .line 738
    .line 739
    move-result-object v5

    .line 740
    check-cast v5, LUa/e;

    .line 741
    .line 742
    const v6, -0x5316e48d

    .line 743
    .line 744
    .line 745
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 746
    .line 747
    .line 748
    move/from16 v6, p0

    .line 749
    .line 750
    invoke-virtual {v11, v6}, Lz0/q;->c(Z)Z

    .line 751
    .line 752
    .line 753
    move-result v12

    .line 754
    invoke-virtual {v11, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 755
    .line 756
    .line 757
    move-result v17

    .line 758
    or-int v12, v12, v17

    .line 759
    .line 760
    invoke-virtual {v11, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 761
    .line 762
    .line 763
    move-result v17

    .line 764
    or-int v12, v12, v17

    .line 765
    .line 766
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 767
    .line 768
    .line 769
    move-result-object v6

    .line 770
    if-nez v12, :cond_1d

    .line 771
    .line 772
    if-ne v6, v9, :cond_1c

    .line 773
    .line 774
    goto :goto_9

    .line 775
    :cond_1c
    move-object v12, v6

    .line 776
    move-object/from16 v6, v16

    .line 777
    .line 778
    goto :goto_a

    .line 779
    :cond_1d
    :goto_9
    new-instance v12, LUa/F$e;

    .line 780
    .line 781
    const/16 v18, 0x0

    .line 782
    .line 783
    move-object/from16 v17, v15

    .line 784
    .line 785
    move-object v15, v13

    .line 786
    move/from16 v13, p0

    .line 787
    .line 788
    invoke-direct/range {v12 .. v18}, LUa/F$e;-><init>(ZLz0/t0;Lz0/q0;Lz0/q0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 789
    .line 790
    .line 791
    move-object/from16 v6, v16

    .line 792
    .line 793
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 794
    .line 795
    .line 796
    :goto_a
    check-cast v12, Loi/p;

    .line 797
    .line 798
    const/4 v14, 0x0

    .line 799
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 800
    .line 801
    .line 802
    invoke-static {v0, v3, v5, v12, v11}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 803
    .line 804
    .line 805
    invoke-interface {v10}, Lz0/q0;->a()F

    .line 806
    .line 807
    .line 808
    move-result v0

    .line 809
    const v3, -0x53160047

    .line 810
    .line 811
    .line 812
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 813
    .line 814
    .line 815
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 816
    .line 817
    .line 818
    move-result v3

    .line 819
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    move-result-object v5

    .line 823
    if-nez v3, :cond_1e

    .line 824
    .line 825
    if-ne v5, v9, :cond_1f

    .line 826
    .line 827
    :cond_1e
    new-instance v5, LUa/F$f;

    .line 828
    .line 829
    invoke-direct {v5, v2}, LUa/F$f;-><init>(LTa/m0;)V

    .line 830
    .line 831
    .line 832
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 833
    .line 834
    .line 835
    :cond_1f
    move-object v2, v5

    .line 836
    check-cast v2, Loi/a;

    .line 837
    .line 838
    const/4 v14, 0x0

    .line 839
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 840
    .line 841
    .line 842
    const v3, -0x5315fb32

    .line 843
    .line 844
    .line 845
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 846
    .line 847
    .line 848
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 849
    .line 850
    .line 851
    move-result v3

    .line 852
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 853
    .line 854
    .line 855
    move-result-object v5

    .line 856
    if-nez v3, :cond_20

    .line 857
    .line 858
    if-ne v5, v9, :cond_21

    .line 859
    .line 860
    :cond_20
    new-instance v5, LN5/Y;

    .line 861
    .line 862
    const/4 v3, 0x1

    .line 863
    invoke-direct {v5, v1, v3}, LN5/Y;-><init>(Ljava/lang/Object;I)V

    .line 864
    .line 865
    .line 866
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 867
    .line 868
    .line 869
    :cond_21
    move-object v3, v5

    .line 870
    check-cast v3, Loi/a;

    .line 871
    .line 872
    const/4 v14, 0x0

    .line 873
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 874
    .line 875
    .line 876
    const v1, -0x53160736

    .line 877
    .line 878
    .line 879
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 880
    .line 881
    .line 882
    invoke-virtual {v11, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 883
    .line 884
    .line 885
    move-result v1

    .line 886
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    move-result-object v5

    .line 890
    if-nez v1, :cond_22

    .line 891
    .line 892
    if-ne v5, v9, :cond_23

    .line 893
    .line 894
    :cond_22
    new-instance v5, LI/x0;

    .line 895
    .line 896
    const/4 v1, 0x2

    .line 897
    invoke-direct {v5, v7, v1}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 898
    .line 899
    .line 900
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 901
    .line 902
    .line 903
    :cond_23
    check-cast v5, Loi/a;

    .line 904
    .line 905
    const v1, -0x5315f745

    .line 906
    .line 907
    .line 908
    const/4 v14, 0x0

    .line 909
    invoke-static {v1, v11, v14}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 910
    .line 911
    .line 912
    move-result-object v1

    .line 913
    if-ne v1, v9, :cond_24

    .line 914
    .line 915
    new-instance v1, LUa/C;

    .line 916
    .line 917
    const/4 v7, 0x0

    .line 918
    invoke-direct {v1, v4, v7}, LUa/C;-><init>(Lz0/q0;I)V

    .line 919
    .line 920
    .line 921
    invoke-virtual {v11, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 922
    .line 923
    .line 924
    :cond_24
    check-cast v1, Loi/a;

    .line 925
    .line 926
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 927
    .line 928
    .line 929
    const v4, -0x5315f22d

    .line 930
    .line 931
    .line 932
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 933
    .line 934
    .line 935
    invoke-virtual {v11, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 936
    .line 937
    .line 938
    move-result v4

    .line 939
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 940
    .line 941
    .line 942
    move-result-object v7

    .line 943
    if-nez v4, :cond_25

    .line 944
    .line 945
    if-ne v7, v9, :cond_26

    .line 946
    .line 947
    :cond_25
    new-instance v7, LF7/c;

    .line 948
    .line 949
    const/4 v4, 0x2

    .line 950
    invoke-direct {v7, v8, v4}, LF7/c;-><init>(Ljava/lang/Object;I)V

    .line 951
    .line 952
    .line 953
    invoke-virtual {v11, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 954
    .line 955
    .line 956
    :cond_26
    check-cast v7, Loi/a;

    .line 957
    .line 958
    const v4, -0x5315ed21

    .line 959
    .line 960
    .line 961
    const/4 v14, 0x0

    .line 962
    invoke-static {v4, v11, v14}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 963
    .line 964
    .line 965
    move-result-object v4

    .line 966
    if-ne v4, v9, :cond_27

    .line 967
    .line 968
    new-instance v4, LI/A0;

    .line 969
    .line 970
    const/4 v8, 0x1

    .line 971
    invoke-direct {v4, v6, v8}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 972
    .line 973
    .line 974
    invoke-virtual {v11, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 975
    .line 976
    .line 977
    :cond_27
    check-cast v4, Loi/a;

    .line 978
    .line 979
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 980
    .line 981
    .line 982
    const/4 v9, 0x0

    .line 983
    const/4 v10, 0x0

    .line 984
    const v12, 0x30c00

    .line 985
    .line 986
    .line 987
    const/16 v13, 0x180

    .line 988
    .line 989
    move v8, v0

    .line 990
    move-object v6, v7

    .line 991
    move-object v7, v4

    .line 992
    move-object v4, v5

    .line 993
    move-object v5, v1

    .line 994
    invoke-static/range {v2 .. v13}, LUa/X;->a(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;FIILz0/n;II)V

    .line 995
    .line 996
    .line 997
    :goto_b
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 998
    .line 999
    .line 1000
    move-result-object v0

    .line 1001
    if-eqz v0, :cond_28

    .line 1002
    .line 1003
    new-instance v1, LUa/D;

    .line 1004
    .line 1005
    move/from16 v2, p1

    .line 1006
    .line 1007
    invoke-direct {v1, v2}, LUa/D;-><init>(I)V

    .line 1008
    .line 1009
    .line 1010
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 1011
    .line 1012
    :cond_28
    return-void

    .line 1013
    :cond_29
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1014
    .line 1015
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 1016
    .line 1017
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1018
    .line 1019
    .line 1020
    throw v0
.end method
