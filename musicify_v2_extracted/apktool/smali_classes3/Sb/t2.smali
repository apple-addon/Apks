.class public final LSb/t2;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSb/t2$a;
    }
.end annotation


# direct methods
.method public static final a(Lcom/apple/android/music/library/model/LibraryState;ZLN8/q;Lz0/n;I)V
    .locals 21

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
    move/from16 v3, p4

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x2

    .line 11
    const v6, 0x29d55089

    .line 12
    .line 13
    .line 14
    move-object/from16 v7, p3

    .line 15
    .line 16
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    invoke-virtual {v6, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    const/4 v8, 0x4

    .line 25
    if-eqz v7, :cond_0

    .line 26
    .line 27
    move v7, v8

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v7, v5

    .line 30
    :goto_0
    or-int/2addr v7, v3

    .line 31
    invoke-virtual {v6, v1}, Lz0/q;->c(Z)Z

    .line 32
    .line 33
    .line 34
    move-result v9

    .line 35
    if-eqz v9, :cond_1

    .line 36
    .line 37
    const/16 v9, 0x20

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/16 v9, 0x10

    .line 41
    .line 42
    :goto_1
    or-int/2addr v7, v9

    .line 43
    invoke-virtual {v6, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v9

    .line 47
    if-eqz v9, :cond_2

    .line 48
    .line 49
    const/16 v9, 0x100

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v9, 0x80

    .line 53
    .line 54
    :goto_2
    or-int/2addr v7, v9

    .line 55
    and-int/lit16 v7, v7, 0x93

    .line 56
    .line 57
    const/16 v9, 0x92

    .line 58
    .line 59
    if-ne v7, v9, :cond_5

    .line 60
    .line 61
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    if-nez v7, :cond_3

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 69
    .line 70
    .line 71
    :cond_4
    move-object/from16 v18, v6

    .line 72
    .line 73
    goto/16 :goto_9

    .line 74
    .line 75
    :cond_5
    :goto_3
    const v7, -0x54d1fcde

    .line 76
    .line 77
    .line 78
    invoke-virtual {v6, v7}, Lz0/q;->P(I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 86
    .line 87
    if-ne v7, v9, :cond_6

    .line 88
    .line 89
    new-instance v7, LSa/j;

    .line 90
    .line 91
    invoke-direct {v7, v5}, LSa/j;-><init>(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v6, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_6
    check-cast v7, Loi/a;

    .line 98
    .line 99
    const/4 v10, 0x0

    .line 100
    const v11, -0x54d1ea9d

    .line 101
    .line 102
    .line 103
    invoke-static {v11, v6, v10}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    const-string v12, ""

    .line 108
    .line 109
    if-ne v11, v9, :cond_c

    .line 110
    .line 111
    sget-object v11, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 112
    .line 113
    if-ne v0, v11, :cond_a

    .line 114
    .line 115
    sget-object v11, Lja/c;->a:Lja/c;

    .line 116
    .line 117
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 121
    .line 122
    .line 123
    move-result-object v14

    .line 124
    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 125
    .line 126
    sget-object v13, Lja/c;->C:LO2/e$a;

    .line 127
    .line 128
    invoke-virtual {v14, v13, v15}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v13

    .line 132
    check-cast v13, Ljava/lang/Boolean;

    .line 133
    .line 134
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 135
    .line 136
    .line 137
    move-result v13

    .line 138
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    sget-object v14, Lja/c;->D:LO2/e$a;

    .line 146
    .line 147
    invoke-virtual {v11, v14, v12}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v11

    .line 151
    check-cast v11, Ljava/lang/CharSequence;

    .line 152
    .line 153
    invoke-interface {v11}, Ljava/lang/CharSequence;->length()I

    .line 154
    .line 155
    .line 156
    move-result v14

    .line 157
    if-nez v14, :cond_7

    .line 158
    .line 159
    const/4 v11, 0x0

    .line 160
    :cond_7
    check-cast v11, Ljava/lang/String;

    .line 161
    .line 162
    if-nez v11, :cond_8

    .line 163
    .line 164
    move-object v11, v12

    .line 165
    :cond_8
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 166
    .line 167
    .line 168
    move-result v14

    .line 169
    if-lez v14, :cond_9

    .line 170
    .line 171
    :try_start_0
    invoke-static {v11}, Ljava/time/LocalDate;->parse(Ljava/lang/CharSequence;)Ljava/time/LocalDate;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    invoke-static {}, Ljava/time/LocalDate;->now()Ljava/time/LocalDate;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    invoke-virtual {v11, v14}, Ljava/time/LocalDate;->isAfter(Ljava/time/chrono/ChronoLocalDate;)Z

    .line 180
    .line 181
    .line 182
    move-result v11
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 183
    xor-int/2addr v11, v4

    .line 184
    goto :goto_4

    .line 185
    :catch_0
    :cond_9
    move v11, v10

    .line 186
    :goto_4
    sget-object v14, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 187
    .line 188
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 192
    .line 193
    .line 194
    move-result-object v14

    .line 195
    invoke-virtual {v14}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 196
    .line 197
    .line 198
    move-result-object v14

    .line 199
    invoke-virtual {v14}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 200
    .line 201
    .line 202
    move-result-object v14

    .line 203
    if-eqz v14, :cond_a

    .line 204
    .line 205
    invoke-virtual {v14}, Lcom/apple/android/music/storeapi/model/BagConfig;->isAnthemEnabled()Z

    .line 206
    .line 207
    .line 208
    move-result v14

    .line 209
    if-eqz v14, :cond_a

    .line 210
    .line 211
    sget-object v14, LQb/a;->a:LQb/a;

    .line 212
    .line 213
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 214
    .line 215
    .line 216
    invoke-static {}, LQb/a;->h()Z

    .line 217
    .line 218
    .line 219
    move-result v14

    .line 220
    if-eqz v14, :cond_a

    .line 221
    .line 222
    sget-object v14, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 223
    .line 224
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 225
    .line 226
    .line 227
    move-result-object v14

    .line 228
    invoke-static {v14}, Lcom/apple/android/music/utils/i;->y(Landroid/content/Context;)Z

    .line 229
    .line 230
    .line 231
    move-result v14

    .line 232
    if-nez v14, :cond_a

    .line 233
    .line 234
    if-nez v13, :cond_a

    .line 235
    .line 236
    if-nez v11, :cond_a

    .line 237
    .line 238
    sget-object v11, LSb/T4;->PLAYLIST_PLAYGROUND:LSb/T4;

    .line 239
    .line 240
    goto :goto_5

    .line 241
    :cond_a
    if-eqz v1, :cond_b

    .line 242
    .line 243
    sget-object v11, LSb/T4;->PINS:LSb/T4;

    .line 244
    .line 245
    goto :goto_5

    .line 246
    :cond_b
    sget-object v11, LSb/T4;->NONE:LSb/T4;

    .line 247
    .line 248
    :goto_5
    invoke-static {v11}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 249
    .line 250
    .line 251
    move-result-object v11

    .line 252
    invoke-virtual {v6, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    :cond_c
    check-cast v11, Lz0/t0;

    .line 256
    .line 257
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 258
    .line 259
    .line 260
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v13

    .line 264
    check-cast v13, LSb/T4;

    .line 265
    .line 266
    sget-object v14, LSb/t2$a;->a:[I

    .line 267
    .line 268
    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    .line 269
    .line 270
    .line 271
    move-result v13

    .line 272
    aget v13, v14, v13

    .line 273
    .line 274
    const v15, 0x7f140609

    .line 275
    .line 276
    .line 277
    const v16, 0x7f0803a2

    .line 278
    .line 279
    .line 280
    const v14, 0x7f14060a

    .line 281
    .line 282
    .line 283
    if-eq v13, v4, :cond_17

    .line 284
    .line 285
    if-eq v13, v5, :cond_11

    .line 286
    .line 287
    const/4 v5, 0x3

    .line 288
    if-eq v13, v5, :cond_e

    .line 289
    .line 290
    if-ne v13, v8, :cond_d

    .line 291
    .line 292
    const v5, -0x4542c789

    .line 293
    .line 294
    .line 295
    invoke-virtual {v6, v5}, Lz0/q;->P(I)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 299
    .line 300
    .line 301
    const/4 v8, 0x0

    .line 302
    const/4 v9, 0x0

    .line 303
    const/4 v10, 0x0

    .line 304
    goto/16 :goto_8

    .line 305
    .line 306
    :cond_d
    const v0, -0x54d19f2b

    .line 307
    .line 308
    .line 309
    invoke-static {v0, v6, v10}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    throw v0

    .line 314
    :cond_e
    const v5, -0x454e6273

    .line 315
    .line 316
    .line 317
    invoke-virtual {v6, v5}, Lz0/q;->P(I)V

    .line 318
    .line 319
    .line 320
    const v5, -0x54d0f7fd

    .line 321
    .line 322
    .line 323
    invoke-virtual {v6, v5}, Lz0/q;->P(I)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v6, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v5

    .line 330
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v7

    .line 334
    if-nez v5, :cond_f

    .line 335
    .line 336
    if-ne v7, v9, :cond_10

    .line 337
    .line 338
    :cond_f
    new-instance v7, LG5/k;

    .line 339
    .line 340
    invoke-direct {v7, v2, v4, v11}, LG5/k;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v6, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    :cond_10
    check-cast v7, Loi/a;

    .line 347
    .line 348
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 349
    .line 350
    .line 351
    invoke-static {v6, v14}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v13

    .line 355
    invoke-static {v6, v15}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v5

    .line 359
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 360
    .line 361
    .line 362
    move-result-object v8

    .line 363
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 364
    .line 365
    .line 366
    :goto_6
    move-object v9, v5

    .line 367
    move-object v10, v8

    .line 368
    move-object v8, v13

    .line 369
    goto/16 :goto_8

    .line 370
    .line 371
    :cond_11
    const v7, -0x455c8708

    .line 372
    .line 373
    .line 374
    invoke-virtual {v6, v7}, Lz0/q;->P(I)V

    .line 375
    .line 376
    .line 377
    const v7, -0x54d15e6c

    .line 378
    .line 379
    .line 380
    invoke-virtual {v6, v7}, Lz0/q;->P(I)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v7

    .line 387
    if-ne v7, v9, :cond_15

    .line 388
    .line 389
    sget-object v7, Lja/c;->a:Lja/c;

    .line 390
    .line 391
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 392
    .line 393
    .line 394
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 395
    .line 396
    .line 397
    move-result-object v8

    .line 398
    sget-object v13, Lja/c;->D:LO2/e$a;

    .line 399
    .line 400
    invoke-virtual {v8, v13, v12}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v8

    .line 404
    check-cast v8, Ljava/lang/CharSequence;

    .line 405
    .line 406
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 407
    .line 408
    .line 409
    move-result v14

    .line 410
    if-nez v14, :cond_12

    .line 411
    .line 412
    const/4 v8, 0x0

    .line 413
    :cond_12
    check-cast v8, Ljava/lang/String;

    .line 414
    .line 415
    if-nez v8, :cond_13

    .line 416
    .line 417
    goto :goto_7

    .line 418
    :cond_13
    move-object v12, v8

    .line 419
    :goto_7
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 420
    .line 421
    .line 422
    move-result v8

    .line 423
    if-nez v8, :cond_14

    .line 424
    .line 425
    invoke-static {}, Ljava/time/LocalDate;->now()Ljava/time/LocalDate;

    .line 426
    .line 427
    .line 428
    move-result-object v8

    .line 429
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v12

    .line 433
    check-cast v12, LSb/T4;

    .line 434
    .line 435
    invoke-virtual {v12}, LSb/T4;->a()J

    .line 436
    .line 437
    .line 438
    move-result-wide v14

    .line 439
    invoke-virtual {v8, v14, v15}, Ljava/time/LocalDate;->plusDays(J)Ljava/time/LocalDate;

    .line 440
    .line 441
    .line 442
    move-result-object v8

    .line 443
    invoke-virtual {v8}, Ljava/time/LocalDate;->toString()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v8

    .line 447
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 448
    .line 449
    .line 450
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 451
    .line 452
    .line 453
    move-result-object v7

    .line 454
    invoke-virtual {v7, v13, v8}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 455
    .line 456
    .line 457
    :cond_14
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 458
    .line 459
    invoke-virtual {v6, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    :cond_15
    const v7, -0x54d130ec

    .line 463
    .line 464
    .line 465
    invoke-static {v7, v6, v10}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v7

    .line 469
    if-ne v7, v9, :cond_16

    .line 470
    .line 471
    new-instance v7, LBa/N;

    .line 472
    .line 473
    invoke-direct {v7, v11, v5}, LBa/N;-><init>(Ljava/lang/Object;I)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v6, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 477
    .line 478
    .line 479
    :cond_16
    check-cast v7, Loi/a;

    .line 480
    .line 481
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 482
    .line 483
    .line 484
    const v5, 0x7f1407f1

    .line 485
    .line 486
    .line 487
    invoke-static {v6, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v13

    .line 491
    const v5, 0x7f1407f0

    .line 492
    .line 493
    .line 494
    invoke-static {v6, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v5

    .line 498
    const v8, 0x7f0803a1

    .line 499
    .line 500
    .line 501
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 502
    .line 503
    .line 504
    move-result-object v8

    .line 505
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 506
    .line 507
    .line 508
    goto/16 :goto_6

    .line 509
    .line 510
    :cond_17
    const v5, -0x45623a74

    .line 511
    .line 512
    .line 513
    invoke-virtual {v6, v5}, Lz0/q;->P(I)V

    .line 514
    .line 515
    .line 516
    const v5, -0x54d19bdc

    .line 517
    .line 518
    .line 519
    invoke-virtual {v6, v5}, Lz0/q;->P(I)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    move-result-object v5

    .line 526
    if-ne v5, v9, :cond_18

    .line 527
    .line 528
    new-instance v5, LCk/w;

    .line 529
    .line 530
    invoke-direct {v5, v11, v4}, LCk/w;-><init>(Lz0/t0;I)V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v6, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 534
    .line 535
    .line 536
    :cond_18
    move-object v7, v5

    .line 537
    check-cast v7, Loi/a;

    .line 538
    .line 539
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 540
    .line 541
    .line 542
    invoke-static {v6, v14}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v13

    .line 546
    invoke-static {v6, v15}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object v5

    .line 550
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 551
    .line 552
    .line 553
    move-result-object v8

    .line 554
    invoke-virtual {v6, v10}, Lz0/q;->Y(Z)V

    .line 555
    .line 556
    .line 557
    goto/16 :goto_6

    .line 558
    .line 559
    :goto_8
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 560
    .line 561
    .line 562
    move-result-object v5

    .line 563
    check-cast v5, LSb/T4;

    .line 564
    .line 565
    sget-object v11, LSb/T4;->NONE:LSb/T4;

    .line 566
    .line 567
    if-eq v5, v11, :cond_4

    .line 568
    .line 569
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 570
    .line 571
    const v11, 0x7f07013a

    .line 572
    .line 573
    .line 574
    invoke-static {v6, v11}, LE1/M;->f(Lz0/n;I)F

    .line 575
    .line 576
    .line 577
    move-result v11

    .line 578
    const/4 v12, 0x0

    .line 579
    invoke-static {v5, v12, v11, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 580
    .line 581
    .line 582
    move-result-object v11

    .line 583
    const/16 v17, 0x0

    .line 584
    .line 585
    const/16 v19, 0x0

    .line 586
    .line 587
    const/4 v12, 0x0

    .line 588
    const/4 v13, 0x0

    .line 589
    const/4 v14, 0x0

    .line 590
    const/4 v15, 0x0

    .line 591
    const/16 v16, 0x0

    .line 592
    .line 593
    const/16 v20, 0x7e0

    .line 594
    .line 595
    move-object/from16 v18, v6

    .line 596
    .line 597
    invoke-static/range {v7 .. v20}, LSb/D0;->a(Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LO0/i;LV0/f0;LS/T0;LV0/y;LO1/h;La0/g;LSb/U4;Lz0/n;II)V

    .line 598
    .line 599
    .line 600
    :goto_9
    invoke-virtual/range {v18 .. v18}, Lz0/q;->a0()Lz0/S0;

    .line 601
    .line 602
    .line 603
    move-result-object v4

    .line 604
    if-eqz v4, :cond_19

    .line 605
    .line 606
    new-instance v5, LSb/s2;

    .line 607
    .line 608
    invoke-direct {v5, v0, v1, v2, v3}, LSb/s2;-><init>(Lcom/apple/android/music/library/model/LibraryState;ZLN8/q;I)V

    .line 609
    .line 610
    .line 611
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 612
    .line 613
    :cond_19
    return-void
.end method
