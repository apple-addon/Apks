.class public final LZb/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZb/g;


# virtual methods
.method public final a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
    .locals 33
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "I",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "LW8/d;",
            "Z",
            "Ljava/lang/String;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;Z",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    move/from16 v4, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v2, p7

    .line 8
    .line 9
    move-object/from16 v9, p8

    .line 10
    .line 11
    move-object/from16 v10, p10

    .line 12
    .line 13
    const-string v0, "modifier"

    .line 14
    .line 15
    move-object/from16 v6, p1

    .line 16
    .line 17
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "entities"

    .line 21
    .line 22
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "gridType"

    .line 26
    .line 27
    move-object/from16 v1, p4

    .line 28
    .line 29
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "onClicked"

    .line 33
    .line 34
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v0, "onLongClicked"

    .line 38
    .line 39
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const v0, -0x1a79320f

    .line 43
    .line 44
    .line 45
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    move-object/from16 v19, v0

    .line 53
    .line 54
    check-cast v19, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 55
    .line 56
    sget-object v0, Lp1/o0;->l:Lz0/E1;

    .line 57
    .line 58
    invoke-interface {v10, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ld1/a;

    .line 63
    .line 64
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    if-eqz v7, :cond_0

    .line 73
    .line 74
    invoke-static {v7}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    invoke-static {v7}, LF3/m;->c(I)J

    .line 79
    .line 80
    .line 81
    move-result-wide v11

    .line 82
    new-instance v7, LV0/y;

    .line 83
    .line 84
    invoke-direct {v7, v11, v12}, LV0/y;-><init>(J)V

    .line 85
    .line 86
    .line 87
    move-object v11, v7

    .line 88
    goto :goto_0

    .line 89
    :cond_0
    const/4 v11, 0x0

    .line 90
    :goto_0
    const v7, -0x73266c30

    .line 91
    .line 92
    .line 93
    invoke-interface {v10, v7}, Lz0/n;->P(I)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 101
    .line 102
    if-ne v7, v12, :cond_1

    .line 103
    .line 104
    invoke-static {v10}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    :cond_1
    check-cast v7, LQ/k;

    .line 109
    .line 110
    invoke-interface {v10}, Lz0/n;->J()V

    .line 111
    .line 112
    .line 113
    const v13, -0x7326841a

    .line 114
    .line 115
    .line 116
    invoke-interface {v10, v13}, Lz0/n;->P(I)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v10, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v13

    .line 123
    const/high16 v14, 0x1c00000

    .line 124
    .line 125
    and-int v15, p11, v14

    .line 126
    .line 127
    const/high16 v16, 0xc00000

    .line 128
    .line 129
    xor-int v15, v15, v16

    .line 130
    .line 131
    const/high16 v8, 0x800000

    .line 132
    .line 133
    const/16 v23, 0x1

    .line 134
    .line 135
    const/16 v24, 0x0

    .line 136
    .line 137
    if-le v15, v8, :cond_2

    .line 138
    .line 139
    invoke-interface {v10, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v17

    .line 143
    if-nez v17, :cond_3

    .line 144
    .line 145
    :cond_2
    move/from16 v17, v14

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_3
    move/from16 v17, v14

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :goto_1
    and-int v14, p11, v16

    .line 152
    .line 153
    if-ne v14, v8, :cond_4

    .line 154
    .line 155
    :goto_2
    move/from16 v14, v23

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_4
    move/from16 v14, v24

    .line 159
    .line 160
    :goto_3
    or-int/2addr v13, v14

    .line 161
    and-int/lit8 v14, p11, 0x70

    .line 162
    .line 163
    xor-int/lit8 v14, v14, 0x30

    .line 164
    .line 165
    move/from16 v18, v13

    .line 166
    .line 167
    const/16 v13, 0x20

    .line 168
    .line 169
    if-le v14, v13, :cond_5

    .line 170
    .line 171
    invoke-interface {v10, v4}, Lz0/n;->e(I)Z

    .line 172
    .line 173
    .line 174
    move-result v20

    .line 175
    if-nez v20, :cond_6

    .line 176
    .line 177
    :cond_5
    and-int/lit8 v8, p11, 0x30

    .line 178
    .line 179
    if-ne v8, v13, :cond_7

    .line 180
    .line 181
    :cond_6
    move/from16 v8, v23

    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_7
    move/from16 v8, v24

    .line 185
    .line 186
    :goto_4
    or-int v8, v18, v8

    .line 187
    .line 188
    invoke-interface {v10, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v18

    .line 192
    or-int v8, v8, v18

    .line 193
    .line 194
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v13

    .line 198
    if-nez v8, :cond_8

    .line 199
    .line 200
    if-ne v13, v12, :cond_9

    .line 201
    .line 202
    :cond_8
    new-instance v13, LZb/h;

    .line 203
    .line 204
    invoke-direct {v13, v0, v9, v4, v3}, LZb/h;-><init>(Ld1/a;Loi/p;ILjava/util/List;)V

    .line 205
    .line 206
    .line 207
    invoke-interface {v10, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    :cond_9
    check-cast v13, Loi/a;

    .line 211
    .line 212
    invoke-interface {v10}, Lz0/n;->J()V

    .line 213
    .line 214
    .line 215
    const v0, -0x73269c17

    .line 216
    .line 217
    .line 218
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 219
    .line 220
    .line 221
    invoke-interface {v10, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    const/high16 v8, 0x380000

    .line 226
    .line 227
    and-int v21, p11, v8

    .line 228
    .line 229
    const/high16 v22, 0x180000

    .line 230
    .line 231
    move/from16 v25, v8

    .line 232
    .line 233
    xor-int v8, v21, v22

    .line 234
    .line 235
    move/from16 v21, v0

    .line 236
    .line 237
    const/high16 v0, 0x100000

    .line 238
    .line 239
    if-le v8, v0, :cond_a

    .line 240
    .line 241
    invoke-interface {v10, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v8

    .line 245
    if-nez v8, :cond_b

    .line 246
    .line 247
    :cond_a
    and-int v8, p11, v22

    .line 248
    .line 249
    if-ne v8, v0, :cond_c

    .line 250
    .line 251
    :cond_b
    move/from16 v0, v23

    .line 252
    .line 253
    goto :goto_5

    .line 254
    :cond_c
    move/from16 v0, v24

    .line 255
    .line 256
    :goto_5
    or-int v0, v21, v0

    .line 257
    .line 258
    const/16 v8, 0x20

    .line 259
    .line 260
    if-le v14, v8, :cond_e

    .line 261
    .line 262
    invoke-interface {v10, v4}, Lz0/n;->e(I)Z

    .line 263
    .line 264
    .line 265
    move-result v18

    .line 266
    if-nez v18, :cond_d

    .line 267
    .line 268
    goto :goto_6

    .line 269
    :cond_d
    move/from16 v21, v0

    .line 270
    .line 271
    goto :goto_7

    .line 272
    :cond_e
    :goto_6
    move/from16 v21, v0

    .line 273
    .line 274
    and-int/lit8 v0, p11, 0x30

    .line 275
    .line 276
    if-ne v0, v8, :cond_f

    .line 277
    .line 278
    :goto_7
    move/from16 v0, v23

    .line 279
    .line 280
    goto :goto_8

    .line 281
    :cond_f
    move/from16 v0, v24

    .line 282
    .line 283
    :goto_8
    or-int v0, v21, v0

    .line 284
    .line 285
    invoke-interface {v10, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v8

    .line 289
    or-int/2addr v0, v8

    .line 290
    const/high16 v8, 0x70000000

    .line 291
    .line 292
    and-int v21, p11, v8

    .line 293
    .line 294
    const/high16 v26, 0x30000000

    .line 295
    .line 296
    move/from16 v22, v8

    .line 297
    .line 298
    xor-int v8, v21, v26

    .line 299
    .line 300
    move-object/from16 v27, v13

    .line 301
    .line 302
    const/high16 v13, 0x20000000

    .line 303
    .line 304
    if-le v8, v13, :cond_10

    .line 305
    .line 306
    invoke-interface {v10, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v28

    .line 310
    if-nez v28, :cond_11

    .line 311
    .line 312
    :cond_10
    move/from16 v28, v0

    .line 313
    .line 314
    goto :goto_9

    .line 315
    :cond_11
    move/from16 v28, v0

    .line 316
    .line 317
    goto :goto_a

    .line 318
    :goto_9
    and-int v0, p11, v26

    .line 319
    .line 320
    if-ne v0, v13, :cond_12

    .line 321
    .line 322
    :goto_a
    move/from16 v0, v23

    .line 323
    .line 324
    goto :goto_b

    .line 325
    :cond_12
    move/from16 v0, v24

    .line 326
    .line 327
    :goto_b
    or-int v0, v28, v0

    .line 328
    .line 329
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v13

    .line 333
    if-nez v0, :cond_14

    .line 334
    .line 335
    if-ne v13, v12, :cond_13

    .line 336
    .line 337
    goto :goto_c

    .line 338
    :cond_13
    move-object v0, v13

    .line 339
    move v13, v4

    .line 340
    goto :goto_d

    .line 341
    :cond_14
    :goto_c
    new-instance v0, LZb/i;

    .line 342
    .line 343
    move/from16 v32, v4

    .line 344
    .line 345
    move-object v4, v3

    .line 346
    move/from16 v3, v32

    .line 347
    .line 348
    invoke-direct/range {v0 .. v5}, LZb/i;-><init>(Ljava/lang/String;Loi/q;ILjava/util/List;LZb/n;)V

    .line 349
    .line 350
    .line 351
    move v13, v3

    .line 352
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    :goto_d
    check-cast v0, Loi/a;

    .line 356
    .line 357
    invoke-interface {v10}, Lz0/n;->J()V

    .line 358
    .line 359
    .line 360
    const/4 v3, 0x0

    .line 361
    const/4 v4, 0x0

    .line 362
    move-object v2, v7

    .line 363
    const/16 v7, 0x1bc

    .line 364
    .line 365
    move-object v1, v6

    .line 366
    move-object/from16 v5, v27

    .line 367
    .line 368
    move-object v6, v0

    .line 369
    move-object/from16 v0, p3

    .line 370
    .line 371
    invoke-static/range {v1 .. v7}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    move-object v2, v0

    .line 376
    check-cast v2, Ljava/lang/Iterable;

    .line 377
    .line 378
    new-instance v3, Ljava/util/ArrayList;

    .line 379
    .line 380
    const/16 v4, 0xa

    .line 381
    .line 382
    invoke-static {v2, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 383
    .line 384
    .line 385
    move-result v4

    .line 386
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 387
    .line 388
    .line 389
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    :goto_e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 394
    .line 395
    .line 396
    move-result v4

    .line 397
    if-eqz v4, :cond_15

    .line 398
    .line 399
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 404
    .line 405
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v4

    .line 409
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    goto :goto_e

    .line 413
    :cond_15
    invoke-static {v3}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Type;->STATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 418
    .line 419
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 424
    .line 425
    .line 426
    move-result v4

    .line 427
    if-eqz v4, :cond_16

    .line 428
    .line 429
    sget-object v4, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 430
    .line 431
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v4

    .line 435
    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-result v4

    .line 439
    if-eqz v4, :cond_16

    .line 440
    .line 441
    move/from16 v4, v23

    .line 442
    .line 443
    goto :goto_f

    .line 444
    :cond_16
    move/from16 v4, v24

    .line 445
    .line 446
    :goto_f
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v5

    .line 450
    invoke-interface {v2, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    move-result v5

    .line 454
    if-eqz v5, :cond_17

    .line 455
    .line 456
    sget-object v5, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 457
    .line 458
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v5

    .line 462
    invoke-interface {v2, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    move-result v5

    .line 466
    if-eqz v5, :cond_17

    .line 467
    .line 468
    move/from16 v5, v23

    .line 469
    .line 470
    goto :goto_10

    .line 471
    :cond_17
    move/from16 v5, v24

    .line 472
    .line 473
    :goto_10
    sget-object v6, Lcom/apple/android/music/mediaapi/models/Type;->CURATORS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 474
    .line 475
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v6

    .line 479
    invoke-interface {v2, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v6

    .line 483
    if-eqz v6, :cond_18

    .line 484
    .line 485
    sget-object v6, Lcom/apple/android/music/mediaapi/models/Type;->APPLE_CURATORS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 486
    .line 487
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v6

    .line 491
    invoke-interface {v2, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 492
    .line 493
    .line 494
    move-result v6

    .line 495
    if-eqz v6, :cond_18

    .line 496
    .line 497
    move/from16 v6, v23

    .line 498
    .line 499
    goto :goto_11

    .line 500
    :cond_18
    move/from16 v6, v24

    .line 501
    .line 502
    :goto_11
    sget-object v7, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 503
    .line 504
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v7

    .line 508
    invoke-interface {v2, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    move-result v7

    .line 512
    if-eqz v7, :cond_19

    .line 513
    .line 514
    sget-object v7, Lcom/apple/android/music/mediaapi/models/Type;->APPLE_CURATORS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 515
    .line 516
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v7

    .line 520
    invoke-interface {v2, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 521
    .line 522
    .line 523
    move-result v7

    .line 524
    if-eqz v7, :cond_19

    .line 525
    .line 526
    move/from16 v7, v23

    .line 527
    .line 528
    goto :goto_12

    .line 529
    :cond_19
    move/from16 v7, v24

    .line 530
    .line 531
    :goto_12
    sget-object v27, Lcom/apple/android/music/mediaapi/models/Type;->UPLOADED_VIDEOS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 532
    .line 533
    move-object/from16 p1, v1

    .line 534
    .line 535
    invoke-virtual/range {v27 .. v27}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    invoke-interface {v2, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    move-result v1

    .line 543
    if-eqz v1, :cond_1a

    .line 544
    .line 545
    sget-object v1, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 546
    .line 547
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v1

    .line 551
    invoke-interface {v2, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    move-result v1

    .line 555
    if-eqz v1, :cond_1a

    .line 556
    .line 557
    move/from16 v1, v23

    .line 558
    .line 559
    goto :goto_13

    .line 560
    :cond_1a
    move/from16 v1, v24

    .line 561
    .line 562
    :goto_13
    if-nez v4, :cond_1c

    .line 563
    .line 564
    if-eqz v5, :cond_1b

    .line 565
    .line 566
    goto :goto_14

    .line 567
    :cond_1b
    move-object/from16 v0, p1

    .line 568
    .line 569
    move/from16 v31, v8

    .line 570
    .line 571
    move-object v4, v11

    .line 572
    move-object/from16 v29, v12

    .line 573
    .line 574
    move/from16 v30, v14

    .line 575
    .line 576
    goto/16 :goto_20

    .line 577
    .line 578
    :cond_1c
    :goto_14
    if-eqz p9, :cond_1b

    .line 579
    .line 580
    const v1, 0xe660cf7

    .line 581
    .line 582
    .line 583
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 584
    .line 585
    .line 586
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v1

    .line 590
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v2

    .line 594
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 595
    .line 596
    .line 597
    move-result v1

    .line 598
    if-eqz v1, :cond_20

    .line 599
    .line 600
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 601
    .line 602
    .line 603
    move-result-object v2

    .line 604
    if-eqz v2, :cond_1d

    .line 605
    .line 606
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v2

    .line 610
    goto :goto_15

    .line 611
    :cond_1d
    const/4 v2, 0x0

    .line 612
    :goto_15
    const-string v3, "Episode"

    .line 613
    .line 614
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 615
    .line 616
    .line 617
    move-result v2

    .line 618
    if-eqz v2, :cond_1f

    .line 619
    .line 620
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    if-eqz v2, :cond_1e

    .line 625
    .line 626
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 627
    .line 628
    .line 629
    move-result-object v2

    .line 630
    if-eqz v2, :cond_1e

    .line 631
    .line 632
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getName()Ljava/lang/String;

    .line 633
    .line 634
    .line 635
    move-result-object v2

    .line 636
    if-nez v2, :cond_21

    .line 637
    .line 638
    :cond_1e
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v2

    .line 642
    goto :goto_16

    .line 643
    :cond_1f
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v2

    .line 647
    goto :goto_16

    .line 648
    :cond_20
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v2

    .line 652
    :cond_21
    :goto_16
    if-eqz v1, :cond_25

    .line 653
    .line 654
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 655
    .line 656
    .line 657
    move-result-object v3

    .line 658
    if-eqz v3, :cond_22

    .line 659
    .line 660
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isLive()Ljava/lang/Boolean;

    .line 661
    .line 662
    .line 663
    move-result-object v3

    .line 664
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 665
    .line 666
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 667
    .line 668
    .line 669
    move-result v3

    .line 670
    goto :goto_17

    .line 671
    :cond_22
    move/from16 v3, v24

    .line 672
    .line 673
    :goto_17
    if-eqz v3, :cond_23

    .line 674
    .line 675
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 676
    .line 677
    .line 678
    move-result-object v3

    .line 679
    goto :goto_18

    .line 680
    :cond_23
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 681
    .line 682
    .line 683
    move-result-object v3

    .line 684
    if-eqz v3, :cond_24

    .line 685
    .line 686
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 687
    .line 688
    .line 689
    move-result-object v3

    .line 690
    if-eqz v3, :cond_24

    .line 691
    .line 692
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    move-result-object v3

    .line 696
    goto :goto_18

    .line 697
    :cond_24
    const/4 v3, 0x0

    .line 698
    goto :goto_18

    .line 699
    :cond_25
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v3

    .line 703
    :goto_18
    if-eqz v1, :cond_26

    .line 704
    .line 705
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 706
    .line 707
    .line 708
    move-result-object v1

    .line 709
    if-eqz v1, :cond_26

    .line 710
    .line 711
    invoke-static/range {v19 .. v19}, Loa/g;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 712
    .line 713
    .line 714
    move-result-object v4

    .line 715
    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 716
    .line 717
    .line 718
    move-result v4

    .line 719
    if-nez v4, :cond_26

    .line 720
    .line 721
    goto :goto_19

    .line 722
    :cond_26
    const/4 v1, 0x0

    .line 723
    :goto_19
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object v4

    .line 727
    invoke-static/range {v19 .. v19}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 728
    .line 729
    .line 730
    move-result v5

    .line 731
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 732
    .line 733
    .line 734
    move-result v6

    .line 735
    const v7, -0x732595a2

    .line 736
    .line 737
    .line 738
    invoke-interface {v10, v7}, Lz0/n;->P(I)V

    .line 739
    .line 740
    .line 741
    const/high16 v7, 0x800000

    .line 742
    .line 743
    if-le v15, v7, :cond_27

    .line 744
    .line 745
    invoke-interface {v10, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 746
    .line 747
    .line 748
    move-result v15

    .line 749
    if-nez v15, :cond_28

    .line 750
    .line 751
    :cond_27
    and-int v15, p11, v16

    .line 752
    .line 753
    if-ne v15, v7, :cond_29

    .line 754
    .line 755
    :cond_28
    move/from16 v15, v23

    .line 756
    .line 757
    :goto_1a
    const/16 v7, 0x20

    .line 758
    .line 759
    goto :goto_1b

    .line 760
    :cond_29
    move/from16 v15, v24

    .line 761
    .line 762
    goto :goto_1a

    .line 763
    :goto_1b
    if-le v14, v7, :cond_2b

    .line 764
    .line 765
    invoke-interface {v10, v13}, Lz0/n;->e(I)Z

    .line 766
    .line 767
    .line 768
    move-result v16

    .line 769
    if-nez v16, :cond_2a

    .line 770
    .line 771
    goto :goto_1c

    .line 772
    :cond_2a
    move-object/from16 p4, v1

    .line 773
    .line 774
    goto :goto_1d

    .line 775
    :cond_2b
    :goto_1c
    move-object/from16 p4, v1

    .line 776
    .line 777
    and-int/lit8 v1, p11, 0x30

    .line 778
    .line 779
    if-ne v1, v7, :cond_2c

    .line 780
    .line 781
    :goto_1d
    move/from16 v1, v23

    .line 782
    .line 783
    goto :goto_1e

    .line 784
    :cond_2c
    move/from16 v1, v24

    .line 785
    .line 786
    :goto_1e
    or-int/2addr v1, v15

    .line 787
    invoke-interface {v10, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 788
    .line 789
    .line 790
    move-result v15

    .line 791
    or-int/2addr v1, v15

    .line 792
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-result-object v15

    .line 796
    if-nez v1, :cond_2d

    .line 797
    .line 798
    if-ne v15, v12, :cond_2e

    .line 799
    .line 800
    :cond_2d
    new-instance v15, LZb/j;

    .line 801
    .line 802
    invoke-direct {v15, v13, v0, v9}, LZb/j;-><init>(ILjava/util/List;Loi/p;)V

    .line 803
    .line 804
    .line 805
    invoke-interface {v10, v15}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 806
    .line 807
    .line 808
    :cond_2e
    check-cast v15, Loi/a;

    .line 809
    .line 810
    invoke-interface {v10}, Lz0/n;->J()V

    .line 811
    .line 812
    .line 813
    shl-int/lit8 v0, p11, 0xf

    .line 814
    .line 815
    and-int v16, v0, v22

    .line 816
    .line 817
    move v0, v8

    .line 818
    const/4 v8, 0x0

    .line 819
    const/4 v13, 0x0

    .line 820
    move-object v1, v2

    .line 821
    move-object v2, v3

    .line 822
    const/4 v3, 0x0

    .line 823
    move v9, v14

    .line 824
    move v14, v6

    .line 825
    const/4 v6, 0x0

    .line 826
    move/from16 v18, v7

    .line 827
    .line 828
    const/4 v7, 0x0

    .line 829
    const/16 v17, 0xc00

    .line 830
    .line 831
    move/from16 v20, v18

    .line 832
    .line 833
    const/16 v18, 0x1c8

    .line 834
    .line 835
    move-object/from16 v29, v10

    .line 836
    .line 837
    move v10, v5

    .line 838
    move-object v5, v11

    .line 839
    move-object v11, v15

    .line 840
    move-object/from16 v15, v29

    .line 841
    .line 842
    move/from16 v31, v0

    .line 843
    .line 844
    move/from16 v30, v9

    .line 845
    .line 846
    move-object/from16 v29, v12

    .line 847
    .line 848
    move-object/from16 v0, p1

    .line 849
    .line 850
    move-object/from16 v12, p4

    .line 851
    .line 852
    move/from16 v9, p5

    .line 853
    .line 854
    invoke-static/range {v0 .. v18}, LVb/D;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZILoi/a;Ljava/lang/String;ZZLz0/n;III)V

    .line 855
    .line 856
    .line 857
    move-object v10, v15

    .line 858
    invoke-interface {v10}, Lz0/n;->J()V

    .line 859
    .line 860
    .line 861
    :goto_1f
    move-object/from16 p1, v19

    .line 862
    .line 863
    goto/16 :goto_23

    .line 864
    .line 865
    :goto_20
    if-eqz v6, :cond_2f

    .line 866
    .line 867
    if-nez p9, :cond_2f

    .line 868
    .line 869
    const v1, 0xe75e32f

    .line 870
    .line 871
    .line 872
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 873
    .line 874
    .line 875
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 876
    .line 877
    .line 878
    move-result-object v2

    .line 879
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    move-result-object v3

    .line 883
    invoke-static/range {v19 .. v19}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 884
    .line 885
    .line 886
    move-result v7

    .line 887
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 888
    .line 889
    .line 890
    move-result v8

    .line 891
    const/4 v12, 0x0

    .line 892
    const/4 v14, 0x0

    .line 893
    const/4 v1, 0x0

    .line 894
    const/4 v5, 0x0

    .line 895
    const/4 v6, 0x0

    .line 896
    const/4 v9, 0x0

    .line 897
    const/4 v10, 0x0

    .line 898
    const/4 v11, 0x0

    .line 899
    const/16 v15, 0x1e62

    .line 900
    .line 901
    move-object/from16 v13, p10

    .line 902
    .line 903
    invoke-static/range {v0 .. v15}, LVb/b;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;ZLj7/a;IZLa0/g;LVb/I;Lz1/X;ILz0/n;II)V

    .line 904
    .line 905
    .line 906
    move-object v10, v13

    .line 907
    invoke-interface {v10}, Lz0/n;->J()V

    .line 908
    .line 909
    .line 910
    goto :goto_1f

    .line 911
    :cond_2f
    if-nez v7, :cond_30

    .line 912
    .line 913
    if-eqz v1, :cond_31

    .line 914
    .line 915
    :cond_30
    move/from16 v12, p11

    .line 916
    .line 917
    move-object/from16 v5, v19

    .line 918
    .line 919
    goto :goto_22

    .line 920
    :cond_31
    const v1, 0xe85c3b2

    .line 921
    .line 922
    .line 923
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 924
    .line 925
    .line 926
    invoke-static/range {p3 .. p3}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 927
    .line 928
    .line 929
    move-result-object v1

    .line 930
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 931
    .line 932
    if-nez v1, :cond_32

    .line 933
    .line 934
    move-object/from16 v6, v19

    .line 935
    .line 936
    goto :goto_21

    .line 937
    :cond_32
    move-object v6, v1

    .line 938
    :goto_21
    move/from16 v12, p11

    .line 939
    .line 940
    and-int/lit16 v1, v12, 0x3f0

    .line 941
    .line 942
    shr-int/lit8 v2, v12, 0x6

    .line 943
    .line 944
    and-int v2, v2, v25

    .line 945
    .line 946
    or-int/2addr v1, v2

    .line 947
    shl-int/lit8 v2, v12, 0x9

    .line 948
    .line 949
    and-int v2, v2, v17

    .line 950
    .line 951
    or-int/2addr v1, v2

    .line 952
    shl-int/lit8 v2, v12, 0x3

    .line 953
    .line 954
    const/high16 v3, 0xe000000

    .line 955
    .line 956
    and-int/2addr v2, v3

    .line 957
    or-int/2addr v1, v2

    .line 958
    or-int v11, v1, v21

    .line 959
    .line 960
    move/from16 v2, p2

    .line 961
    .line 962
    move-object/from16 v3, p3

    .line 963
    .line 964
    move/from16 v8, p5

    .line 965
    .line 966
    move/from16 v7, p9

    .line 967
    .line 968
    move-object v1, v0

    .line 969
    move-object/from16 v5, v19

    .line 970
    .line 971
    move-object/from16 v0, p0

    .line 972
    .line 973
    invoke-virtual/range {v0 .. v11}, LZb/n;->b(LO0/i;ILjava/util/List;LV0/y;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLoi/p;Lz0/n;I)V

    .line 974
    .line 975
    .line 976
    invoke-interface {v10}, Lz0/n;->J()V

    .line 977
    .line 978
    .line 979
    move-object/from16 p1, v5

    .line 980
    .line 981
    goto :goto_23

    .line 982
    :goto_22
    const v1, 0xe7d1391

    .line 983
    .line 984
    .line 985
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 986
    .line 987
    .line 988
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 989
    .line 990
    .line 991
    move-result-object v3

    .line 992
    move-object v8, v4

    .line 993
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 994
    .line 995
    .line 996
    move-result-object v4

    .line 997
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object v6

    .line 1001
    invoke-static {v5}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1002
    .line 1003
    .line 1004
    move-result v13

    .line 1005
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1006
    .line 1007
    .line 1008
    move-result v11

    .line 1009
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1010
    .line 1011
    .line 1012
    move-result v12

    .line 1013
    const/16 v18, 0x0

    .line 1014
    .line 1015
    const/high16 v20, 0x30000000

    .line 1016
    .line 1017
    const/4 v1, 0x0

    .line 1018
    const/4 v2, 0x0

    .line 1019
    move-object v7, v5

    .line 1020
    const/4 v5, 0x0

    .line 1021
    move-object v9, v7

    .line 1022
    const/4 v7, 0x0

    .line 1023
    move-object v14, v9

    .line 1024
    const/high16 v9, 0x3f800000    # 1.0f

    .line 1025
    .line 1026
    const/4 v10, 0x0

    .line 1027
    move-object v15, v14

    .line 1028
    const/4 v14, 0x0

    .line 1029
    move-object/from16 v16, v15

    .line 1030
    .line 1031
    const/4 v15, 0x0

    .line 1032
    move-object/from16 v17, v16

    .line 1033
    .line 1034
    const/16 v16, 0x0

    .line 1035
    .line 1036
    move-object/from16 v19, v17

    .line 1037
    .line 1038
    const/16 v17, 0x0

    .line 1039
    .line 1040
    const/16 v21, 0x0

    .line 1041
    .line 1042
    const v22, 0x7c4a6

    .line 1043
    .line 1044
    .line 1045
    move-object/from16 p1, v19

    .line 1046
    .line 1047
    move-object/from16 v19, p10

    .line 1048
    .line 1049
    invoke-static/range {v0 .. v22}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 1050
    .line 1051
    .line 1052
    move-object/from16 v10, v19

    .line 1053
    .line 1054
    invoke-interface {v10}, Lz0/n;->J()V

    .line 1055
    .line 1056
    .line 1057
    :goto_23
    sget-object v0, LRb/n;->i:Lz0/E1;

    .line 1058
    .line 1059
    invoke-interface {v10, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v0

    .line 1063
    check-cast v0, LN8/q;

    .line 1064
    .line 1065
    invoke-interface {v0}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v5

    .line 1069
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v7

    .line 1073
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v8

    .line 1077
    invoke-static/range {p9 .. p9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v9

    .line 1081
    const v0, -0x73249b2c

    .line 1082
    .line 1083
    .line 1084
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 1085
    .line 1086
    .line 1087
    const/high16 v0, 0x70000

    .line 1088
    .line 1089
    and-int v0, p11, v0

    .line 1090
    .line 1091
    const/high16 v1, 0x30000

    .line 1092
    .line 1093
    xor-int/2addr v0, v1

    .line 1094
    const/high16 v2, 0x20000

    .line 1095
    .line 1096
    if-le v0, v2, :cond_33

    .line 1097
    .line 1098
    move-object/from16 v0, p6

    .line 1099
    .line 1100
    invoke-interface {v10, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1101
    .line 1102
    .line 1103
    move-result v3

    .line 1104
    if-nez v3, :cond_34

    .line 1105
    .line 1106
    goto :goto_24

    .line 1107
    :cond_33
    move-object/from16 v0, p6

    .line 1108
    .line 1109
    :goto_24
    and-int v1, p11, v1

    .line 1110
    .line 1111
    if-ne v1, v2, :cond_35

    .line 1112
    .line 1113
    :cond_34
    move/from16 v1, v23

    .line 1114
    .line 1115
    :goto_25
    move-object/from16 v14, p1

    .line 1116
    .line 1117
    goto :goto_26

    .line 1118
    :cond_35
    move/from16 v1, v24

    .line 1119
    .line 1120
    goto :goto_25

    .line 1121
    :goto_26
    invoke-interface {v10, v14}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1122
    .line 1123
    .line 1124
    move-result v2

    .line 1125
    or-int/2addr v1, v2

    .line 1126
    move/from16 v2, v31

    .line 1127
    .line 1128
    const/high16 v3, 0x20000000

    .line 1129
    .line 1130
    if-le v2, v3, :cond_36

    .line 1131
    .line 1132
    move-object/from16 v2, p0

    .line 1133
    .line 1134
    invoke-interface {v10, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1135
    .line 1136
    .line 1137
    move-result v4

    .line 1138
    if-nez v4, :cond_37

    .line 1139
    .line 1140
    goto :goto_27

    .line 1141
    :cond_36
    move-object/from16 v2, p0

    .line 1142
    .line 1143
    :goto_27
    and-int v4, p11, v26

    .line 1144
    .line 1145
    if-ne v4, v3, :cond_38

    .line 1146
    .line 1147
    :cond_37
    move/from16 v3, v23

    .line 1148
    .line 1149
    goto :goto_28

    .line 1150
    :cond_38
    move/from16 v3, v24

    .line 1151
    .line 1152
    :goto_28
    or-int/2addr v1, v3

    .line 1153
    move/from16 v3, v30

    .line 1154
    .line 1155
    const/16 v4, 0x20

    .line 1156
    .line 1157
    move/from16 v13, p2

    .line 1158
    .line 1159
    if-le v3, v4, :cond_39

    .line 1160
    .line 1161
    invoke-interface {v10, v13}, Lz0/n;->e(I)Z

    .line 1162
    .line 1163
    .line 1164
    move-result v3

    .line 1165
    if-nez v3, :cond_3b

    .line 1166
    .line 1167
    :cond_39
    and-int/lit8 v3, p11, 0x30

    .line 1168
    .line 1169
    if-ne v3, v4, :cond_3a

    .line 1170
    .line 1171
    goto :goto_29

    .line 1172
    :cond_3a
    move/from16 v23, v24

    .line 1173
    .line 1174
    :cond_3b
    :goto_29
    or-int v1, v1, v23

    .line 1175
    .line 1176
    invoke-interface {v10, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1177
    .line 1178
    .line 1179
    move-result v3

    .line 1180
    or-int/2addr v1, v3

    .line 1181
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v3

    .line 1185
    if-nez v1, :cond_3c

    .line 1186
    .line 1187
    move-object/from16 v1, v29

    .line 1188
    .line 1189
    if-ne v3, v1, :cond_3d

    .line 1190
    .line 1191
    :cond_3c
    new-instance v0, LZb/n$a;

    .line 1192
    .line 1193
    const/4 v6, 0x0

    .line 1194
    move-object/from16 v1, p6

    .line 1195
    .line 1196
    move-object v3, v2

    .line 1197
    move v4, v13

    .line 1198
    move-object v2, v14

    .line 1199
    invoke-direct/range {v0 .. v6}, LZb/n$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;LZb/n;ILN8/d;Lkotlin/coroutines/Continuation;)V

    .line 1200
    .line 1201
    .line 1202
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1203
    .line 1204
    .line 1205
    move-object v3, v0

    .line 1206
    :cond_3d
    check-cast v3, Loi/p;

    .line 1207
    .line 1208
    invoke-interface {v10}, Lz0/n;->J()V

    .line 1209
    .line 1210
    .line 1211
    invoke-static {v7, v8, v9, v3, v10}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1212
    .line 1213
    .line 1214
    invoke-interface {v10}, Lz0/n;->J()V

    .line 1215
    .line 1216
    .line 1217
    return-void
.end method

.method public final b(LO0/i;ILjava/util/List;LV0/y;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLoi/p;Lz0/n;I)V
    .locals 35

    .line 1
    move/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move-object/from16 v6, p5

    .line 6
    .line 7
    move/from16 v8, p7

    .line 8
    .line 9
    move-object/from16 v10, p9

    .line 10
    .line 11
    move/from16 v11, p11

    .line 12
    .line 13
    const v0, 0x216f2a62

    .line 14
    .line 15
    .line 16
    move-object/from16 v1, p10

    .line 17
    .line 18
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    and-int/lit8 v1, v11, 0x6

    .line 23
    .line 24
    move-object/from16 v12, p1

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const/4 v1, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v1, 0x2

    .line 37
    :goto_0
    or-int/2addr v1, v11

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v1, v11

    .line 40
    :goto_1
    and-int/lit8 v2, v11, 0x30

    .line 41
    .line 42
    if-nez v2, :cond_3

    .line 43
    .line 44
    invoke-virtual {v0, v3}, Lz0/q;->e(I)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    const/16 v2, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v2, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v1, v2

    .line 56
    :cond_3
    and-int/lit16 v2, v11, 0x180

    .line 57
    .line 58
    if-nez v2, :cond_5

    .line 59
    .line 60
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_4

    .line 65
    .line 66
    const/16 v2, 0x100

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v2, 0x80

    .line 70
    .line 71
    :goto_3
    or-int/2addr v1, v2

    .line 72
    :cond_5
    and-int/lit16 v2, v11, 0xc00

    .line 73
    .line 74
    if-nez v2, :cond_7

    .line 75
    .line 76
    move-object/from16 v2, p4

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-eqz v7, :cond_6

    .line 83
    .line 84
    const/16 v7, 0x800

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_6
    const/16 v7, 0x400

    .line 88
    .line 89
    :goto_4
    or-int/2addr v1, v7

    .line 90
    goto :goto_5

    .line 91
    :cond_7
    move-object/from16 v2, p4

    .line 92
    .line 93
    :goto_5
    and-int/lit16 v7, v11, 0x6000

    .line 94
    .line 95
    if-nez v7, :cond_9

    .line 96
    .line 97
    invoke-virtual {v0, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    if-eqz v7, :cond_8

    .line 102
    .line 103
    const/16 v7, 0x4000

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_8
    const/16 v7, 0x2000

    .line 107
    .line 108
    :goto_6
    or-int/2addr v1, v7

    .line 109
    :cond_9
    const/high16 v7, 0x30000

    .line 110
    .line 111
    and-int/2addr v7, v11

    .line 112
    if-nez v7, :cond_b

    .line 113
    .line 114
    move-object/from16 v7, p6

    .line 115
    .line 116
    invoke-virtual {v0, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v9

    .line 120
    if-eqz v9, :cond_a

    .line 121
    .line 122
    const/high16 v9, 0x20000

    .line 123
    .line 124
    goto :goto_7

    .line 125
    :cond_a
    const/high16 v9, 0x10000

    .line 126
    .line 127
    :goto_7
    or-int/2addr v1, v9

    .line 128
    goto :goto_8

    .line 129
    :cond_b
    move-object/from16 v7, p6

    .line 130
    .line 131
    :goto_8
    const/high16 v9, 0x180000

    .line 132
    .line 133
    and-int/2addr v9, v11

    .line 134
    if-nez v9, :cond_d

    .line 135
    .line 136
    invoke-virtual {v0, v8}, Lz0/q;->c(Z)Z

    .line 137
    .line 138
    .line 139
    move-result v9

    .line 140
    if-eqz v9, :cond_c

    .line 141
    .line 142
    const/high16 v9, 0x100000

    .line 143
    .line 144
    goto :goto_9

    .line 145
    :cond_c
    const/high16 v9, 0x80000

    .line 146
    .line 147
    :goto_9
    or-int/2addr v1, v9

    .line 148
    :cond_d
    const/high16 v9, 0xc00000

    .line 149
    .line 150
    and-int/2addr v9, v11

    .line 151
    if-nez v9, :cond_f

    .line 152
    .line 153
    move/from16 v9, p8

    .line 154
    .line 155
    invoke-virtual {v0, v9}, Lz0/q;->c(Z)Z

    .line 156
    .line 157
    .line 158
    move-result v13

    .line 159
    if-eqz v13, :cond_e

    .line 160
    .line 161
    const/high16 v13, 0x800000

    .line 162
    .line 163
    goto :goto_a

    .line 164
    :cond_e
    const/high16 v13, 0x400000

    .line 165
    .line 166
    :goto_a
    or-int/2addr v1, v13

    .line 167
    goto :goto_b

    .line 168
    :cond_f
    move/from16 v9, p8

    .line 169
    .line 170
    :goto_b
    const/high16 v13, 0x6000000

    .line 171
    .line 172
    and-int/2addr v13, v11

    .line 173
    const/high16 v14, 0x4000000

    .line 174
    .line 175
    if-nez v13, :cond_11

    .line 176
    .line 177
    invoke-virtual {v0, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v13

    .line 181
    if-eqz v13, :cond_10

    .line 182
    .line 183
    move v13, v14

    .line 184
    goto :goto_c

    .line 185
    :cond_10
    const/high16 v13, 0x2000000

    .line 186
    .line 187
    :goto_c
    or-int/2addr v1, v13

    .line 188
    :cond_11
    const v13, 0x2492493

    .line 189
    .line 190
    .line 191
    and-int/2addr v13, v1

    .line 192
    const v15, 0x2492492

    .line 193
    .line 194
    .line 195
    if-ne v13, v15, :cond_13

    .line 196
    .line 197
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 198
    .line 199
    .line 200
    move-result v13

    .line 201
    if-nez v13, :cond_12

    .line 202
    .line 203
    goto :goto_d

    .line 204
    :cond_12
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 205
    .line 206
    .line 207
    goto/16 :goto_22

    .line 208
    .line 209
    :cond_13
    :goto_d
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v13

    .line 213
    sget-object v15, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 214
    .line 215
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v15

    .line 219
    invoke-static {v13, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v15

    .line 223
    const/4 v5, 0x0

    .line 224
    const/high16 v16, 0x70000000

    .line 225
    .line 226
    const/high16 v17, 0x70000

    .line 227
    .line 228
    if-eqz v15, :cond_15

    .line 229
    .line 230
    const v13, -0x4d6d0951

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 234
    .line 235
    .line 236
    if-eqz v8, :cond_14

    .line 237
    .line 238
    const v13, -0x4d6c920a

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v13

    .line 248
    move/from16 v15, v16

    .line 249
    .line 250
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v16

    .line 254
    sget-object v19, La0/h;->a:La0/g;

    .line 255
    .line 256
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 257
    .line 258
    .line 259
    move-result v22

    .line 260
    invoke-static {v6}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 261
    .line 262
    .line 263
    move-result v23

    .line 264
    and-int/lit8 v14, v1, 0xe

    .line 265
    .line 266
    shl-int/lit8 v1, v1, 0x6

    .line 267
    .line 268
    and-int v17, v1, v17

    .line 269
    .line 270
    or-int v14, v14, v17

    .line 271
    .line 272
    and-int/2addr v1, v15

    .line 273
    or-int v26, v14, v1

    .line 274
    .line 275
    const/16 v20, 0x0

    .line 276
    .line 277
    const/16 v24, 0x1

    .line 278
    .line 279
    const/4 v14, 0x0

    .line 280
    const/4 v15, 0x0

    .line 281
    const/16 v18, 0x0

    .line 282
    .line 283
    const/16 v27, 0x180

    .line 284
    .line 285
    const/16 v28, 0x14c

    .line 286
    .line 287
    move-object/from16 v25, v0

    .line 288
    .line 289
    move-object/from16 v17, v2

    .line 290
    .line 291
    move/from16 v21, v9

    .line 292
    .line 293
    invoke-static/range {v12 .. v28}, LVb/L;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZZIZLz0/n;III)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 297
    .line 298
    .line 299
    goto :goto_e

    .line 300
    :cond_14
    const v2, -0x4d63f758

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v14

    .line 310
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v15

    .line 314
    invoke-static {v6}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 315
    .line 316
    .line 317
    move-result v19

    .line 318
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 319
    .line 320
    .line 321
    move-result v20

    .line 322
    and-int/lit8 v2, v1, 0xe

    .line 323
    .line 324
    shl-int/lit8 v1, v1, 0x3

    .line 325
    .line 326
    const v9, 0xe000

    .line 327
    .line 328
    .line 329
    and-int/2addr v1, v9

    .line 330
    or-int v26, v2, v1

    .line 331
    .line 332
    const/16 v23, 0x0

    .line 333
    .line 334
    const/16 v24, 0x0

    .line 335
    .line 336
    const/4 v13, 0x0

    .line 337
    const/16 v17, 0x0

    .line 338
    .line 339
    const/16 v18, 0x0

    .line 340
    .line 341
    const/16 v21, 0x0

    .line 342
    .line 343
    const/16 v22, 0x0

    .line 344
    .line 345
    const/16 v27, 0x1e62

    .line 346
    .line 347
    move-object/from16 v12, p1

    .line 348
    .line 349
    move-object/from16 v16, p4

    .line 350
    .line 351
    move-object/from16 v25, v0

    .line 352
    .line 353
    invoke-static/range {v12 .. v27}, LVb/b;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;ZLj7/a;IZLa0/g;LVb/I;Lz1/X;ILz0/n;II)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 357
    .line 358
    .line 359
    :goto_e
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 360
    .line 361
    .line 362
    goto/16 :goto_22

    .line 363
    .line 364
    :cond_15
    move/from16 v15, v16

    .line 365
    .line 366
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 367
    .line 368
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v2

    .line 372
    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v2

    .line 376
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 377
    .line 378
    const/high16 v12, 0xe000000

    .line 379
    .line 380
    const/16 v16, 0x1

    .line 381
    .line 382
    if-eqz v2, :cond_1a

    .line 383
    .line 384
    const v2, -0x4d5ca71d

    .line 385
    .line 386
    .line 387
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v15

    .line 394
    move/from16 v2, v16

    .line 395
    .line 396
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v16

    .line 400
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v19

    .line 404
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 405
    .line 406
    .line 407
    move-result v24

    .line 408
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 409
    .line 410
    .line 411
    move-result v25

    .line 412
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v13

    .line 416
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 417
    .line 418
    .line 419
    move-result-object v17

    .line 420
    move/from16 v18, v2

    .line 421
    .line 422
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 423
    .line 424
    invoke-virtual {v0, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    check-cast v2, Landroid/content/Context;

    .line 429
    .line 430
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 431
    .line 432
    .line 433
    invoke-static {v2}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 434
    .line 435
    .line 436
    move-result v2

    .line 437
    xor-int/lit8 v2, v2, 0x1

    .line 438
    .line 439
    invoke-static {v6, v2}, Lq8/G0;->F(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Z

    .line 440
    .line 441
    .line 442
    move-result v26

    .line 443
    invoke-static {v6}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 444
    .line 445
    .line 446
    move-result v27

    .line 447
    const v2, 0x2f0de16a

    .line 448
    .line 449
    .line 450
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 451
    .line 452
    .line 453
    and-int v2, v1, v12

    .line 454
    .line 455
    if-ne v2, v14, :cond_16

    .line 456
    .line 457
    move/from16 v2, v18

    .line 458
    .line 459
    goto :goto_f

    .line 460
    :cond_16
    move v2, v5

    .line 461
    :goto_f
    and-int/lit8 v14, v1, 0x70

    .line 462
    .line 463
    move/from16 v20, v12

    .line 464
    .line 465
    const/16 v12, 0x20

    .line 466
    .line 467
    if-ne v14, v12, :cond_17

    .line 468
    .line 469
    goto :goto_10

    .line 470
    :cond_17
    move/from16 v18, v5

    .line 471
    .line 472
    :goto_10
    or-int v2, v2, v18

    .line 473
    .line 474
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v12

    .line 478
    or-int/2addr v2, v12

    .line 479
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v12

    .line 483
    if-nez v2, :cond_18

    .line 484
    .line 485
    if-ne v12, v9, :cond_19

    .line 486
    .line 487
    :cond_18
    new-instance v12, LZb/k;

    .line 488
    .line 489
    invoke-direct {v12, v3, v4, v10}, LZb/k;-><init>(ILjava/util/List;Loi/p;)V

    .line 490
    .line 491
    .line 492
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 493
    .line 494
    .line 495
    :cond_19
    move-object/from16 v28, v12

    .line 496
    .line 497
    check-cast v28, Loi/a;

    .line 498
    .line 499
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 500
    .line 501
    .line 502
    and-int/lit8 v2, v1, 0xe

    .line 503
    .line 504
    shl-int/lit8 v9, v1, 0xf

    .line 505
    .line 506
    and-int v9, v9, v20

    .line 507
    .line 508
    or-int v31, v2, v9

    .line 509
    .line 510
    shr-int/lit8 v1, v1, 0x12

    .line 511
    .line 512
    and-int/lit8 v32, v1, 0x70

    .line 513
    .line 514
    const/16 v22, 0x0

    .line 515
    .line 516
    const/16 v29, 0x0

    .line 517
    .line 518
    move-object v14, v13

    .line 519
    const/4 v13, 0x0

    .line 520
    const/16 v17, 0x0

    .line 521
    .line 522
    const/16 v18, 0x0

    .line 523
    .line 524
    const/16 v21, 0x0

    .line 525
    .line 526
    const v33, 0x60662

    .line 527
    .line 528
    .line 529
    move-object/from16 v12, p1

    .line 530
    .line 531
    move-object/from16 v20, p4

    .line 532
    .line 533
    move/from16 v23, p8

    .line 534
    .line 535
    move-object/from16 v30, v0

    .line 536
    .line 537
    invoke-static/range {v12 .. v33}, LVb/J0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLj7/a;ZZZZILoi/a;LSb/W4;Lz0/n;III)V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 541
    .line 542
    .line 543
    goto/16 :goto_22

    .line 544
    .line 545
    :cond_1a
    move/from16 v20, v12

    .line 546
    .line 547
    move/from16 v18, v16

    .line 548
    .line 549
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->STATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 550
    .line 551
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v12

    .line 555
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 556
    .line 557
    .line 558
    move-result v12

    .line 559
    if-eqz v12, :cond_30

    .line 560
    .line 561
    const v12, -0x4d4d883b

    .line 562
    .line 563
    .line 564
    invoke-virtual {v0, v12}, Lz0/q;->P(I)V

    .line 565
    .line 566
    .line 567
    if-eqz v8, :cond_2a

    .line 568
    .line 569
    const v13, -0x4d4d2cce

    .line 570
    .line 571
    .line 572
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 573
    .line 574
    .line 575
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object v13

    .line 579
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v2

    .line 583
    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    move-result v2

    .line 587
    if-eqz v2, :cond_1f

    .line 588
    .line 589
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 590
    .line 591
    .line 592
    move-result-object v13

    .line 593
    if-eqz v13, :cond_1b

    .line 594
    .line 595
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v13

    .line 599
    goto :goto_11

    .line 600
    :cond_1b
    const/4 v13, 0x0

    .line 601
    :goto_11
    const-string v12, "Episode"

    .line 602
    .line 603
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 604
    .line 605
    .line 606
    move-result v12

    .line 607
    if-eqz v12, :cond_1d

    .line 608
    .line 609
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 610
    .line 611
    .line 612
    move-result-object v12

    .line 613
    if-eqz v12, :cond_1c

    .line 614
    .line 615
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 616
    .line 617
    .line 618
    move-result-object v12

    .line 619
    if-eqz v12, :cond_1c

    .line 620
    .line 621
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getName()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v12

    .line 625
    if-nez v12, :cond_1e

    .line 626
    .line 627
    :cond_1c
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v12

    .line 631
    goto :goto_12

    .line 632
    :cond_1d
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 633
    .line 634
    .line 635
    move-result-object v12

    .line 636
    :cond_1e
    :goto_12
    move-object v13, v12

    .line 637
    goto :goto_13

    .line 638
    :cond_1f
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v12

    .line 642
    goto :goto_12

    .line 643
    :goto_13
    if-eqz v2, :cond_23

    .line 644
    .line 645
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 646
    .line 647
    .line 648
    move-result-object v12

    .line 649
    if-eqz v12, :cond_20

    .line 650
    .line 651
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isLive()Ljava/lang/Boolean;

    .line 652
    .line 653
    .line 654
    move-result-object v12

    .line 655
    move/from16 v19, v15

    .line 656
    .line 657
    sget-object v15, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 658
    .line 659
    invoke-static {v12, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 660
    .line 661
    .line 662
    move-result v12

    .line 663
    goto :goto_14

    .line 664
    :cond_20
    move/from16 v19, v15

    .line 665
    .line 666
    move v12, v5

    .line 667
    :goto_14
    if-eqz v12, :cond_21

    .line 668
    .line 669
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 670
    .line 671
    .line 672
    move-result-object v12

    .line 673
    goto :goto_15

    .line 674
    :cond_21
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 675
    .line 676
    .line 677
    move-result-object v12

    .line 678
    if-eqz v12, :cond_22

    .line 679
    .line 680
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 681
    .line 682
    .line 683
    move-result-object v12

    .line 684
    if-eqz v12, :cond_22

    .line 685
    .line 686
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v12

    .line 690
    goto :goto_15

    .line 691
    :cond_22
    const/4 v12, 0x0

    .line 692
    goto :goto_15

    .line 693
    :cond_23
    move/from16 v19, v15

    .line 694
    .line 695
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 696
    .line 697
    .line 698
    move-result-object v12

    .line 699
    :goto_15
    if-eqz v2, :cond_25

    .line 700
    .line 701
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 702
    .line 703
    .line 704
    move-result-object v2

    .line 705
    if-eqz v2, :cond_24

    .line 706
    .line 707
    invoke-static {v6}, Loa/g;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 708
    .line 709
    .line 710
    move-result-object v15

    .line 711
    invoke-virtual {v2, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 712
    .line 713
    .line 714
    move-result v15

    .line 715
    if-nez v15, :cond_24

    .line 716
    .line 717
    move-object/from16 v16, v2

    .line 718
    .line 719
    goto :goto_16

    .line 720
    :cond_24
    const/16 v16, 0x0

    .line 721
    .line 722
    :goto_16
    move-object/from16 v24, v16

    .line 723
    .line 724
    goto :goto_17

    .line 725
    :cond_25
    const/16 v24, 0x0

    .line 726
    .line 727
    :goto_17
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 728
    .line 729
    .line 730
    move-result-object v16

    .line 731
    invoke-static {v6}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 732
    .line 733
    .line 734
    move-result v22

    .line 735
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 736
    .line 737
    .line 738
    move-result v26

    .line 739
    const v2, 0x2f0e75b2

    .line 740
    .line 741
    .line 742
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 743
    .line 744
    .line 745
    and-int v2, v1, v20

    .line 746
    .line 747
    if-ne v2, v14, :cond_26

    .line 748
    .line 749
    move/from16 v2, v18

    .line 750
    .line 751
    goto :goto_18

    .line 752
    :cond_26
    move v2, v5

    .line 753
    :goto_18
    and-int/lit8 v14, v1, 0x70

    .line 754
    .line 755
    const/16 v15, 0x20

    .line 756
    .line 757
    if-ne v14, v15, :cond_27

    .line 758
    .line 759
    goto :goto_19

    .line 760
    :cond_27
    move/from16 v18, v5

    .line 761
    .line 762
    :goto_19
    or-int v2, v2, v18

    .line 763
    .line 764
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 765
    .line 766
    .line 767
    move-result v14

    .line 768
    or-int/2addr v2, v14

    .line 769
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 770
    .line 771
    .line 772
    move-result-object v14

    .line 773
    if-nez v2, :cond_28

    .line 774
    .line 775
    if-ne v14, v9, :cond_29

    .line 776
    .line 777
    :cond_28
    new-instance v14, LZb/l;

    .line 778
    .line 779
    invoke-direct {v14, v3, v4, v10}, LZb/l;-><init>(ILjava/util/List;Loi/p;)V

    .line 780
    .line 781
    .line 782
    invoke-virtual {v0, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 783
    .line 784
    .line 785
    :cond_29
    move-object/from16 v23, v14

    .line 786
    .line 787
    check-cast v23, Loi/a;

    .line 788
    .line 789
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 790
    .line 791
    .line 792
    and-int/lit8 v2, v1, 0xe

    .line 793
    .line 794
    shl-int/lit8 v1, v1, 0x6

    .line 795
    .line 796
    and-int v9, v1, v17

    .line 797
    .line 798
    or-int/2addr v2, v9

    .line 799
    and-int v1, v1, v19

    .line 800
    .line 801
    or-int v28, v2, v1

    .line 802
    .line 803
    const/16 v20, 0x0

    .line 804
    .line 805
    const/16 v25, 0x0

    .line 806
    .line 807
    const/4 v15, 0x0

    .line 808
    const/16 v18, 0x0

    .line 809
    .line 810
    const/16 v19, 0x0

    .line 811
    .line 812
    const/16 v29, 0xc00

    .line 813
    .line 814
    const/16 v30, 0x1c8

    .line 815
    .line 816
    move-object/from16 v17, p4

    .line 817
    .line 818
    move/from16 v21, p8

    .line 819
    .line 820
    move-object/from16 v27, v0

    .line 821
    .line 822
    move-object v14, v12

    .line 823
    move-object/from16 v12, p1

    .line 824
    .line 825
    invoke-static/range {v12 .. v30}, LVb/D;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZILoi/a;Ljava/lang/String;ZZLz0/n;III)V

    .line 826
    .line 827
    .line 828
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 829
    .line 830
    .line 831
    goto/16 :goto_1f

    .line 832
    .line 833
    :cond_2a
    const v2, -0x4d3d5d5e

    .line 834
    .line 835
    .line 836
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 837
    .line 838
    .line 839
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 840
    .line 841
    .line 842
    move-result-object v15

    .line 843
    const v2, -0xde4e83f

    .line 844
    .line 845
    .line 846
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 847
    .line 848
    .line 849
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 850
    .line 851
    .line 852
    move-result-object v2

    .line 853
    if-nez v2, :cond_2f

    .line 854
    .line 855
    const v2, 0x72906026

    .line 856
    .line 857
    .line 858
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 859
    .line 860
    .line 861
    instance-of v2, v6, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 862
    .line 863
    if-eqz v2, :cond_2b

    .line 864
    .line 865
    move-object v2, v6

    .line 866
    check-cast v2, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 867
    .line 868
    goto :goto_1a

    .line 869
    :cond_2b
    const/4 v2, 0x0

    .line 870
    :goto_1a
    if-eqz v2, :cond_2c

    .line 871
    .line 872
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 873
    .line 874
    .line 875
    move-result-object v2

    .line 876
    if-eqz v2, :cond_2c

    .line 877
    .line 878
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 879
    .line 880
    .line 881
    move-result-object v2

    .line 882
    goto :goto_1b

    .line 883
    :cond_2c
    const/4 v2, 0x0

    .line 884
    :goto_1b
    if-eqz v2, :cond_2e

    .line 885
    .line 886
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 887
    .line 888
    .line 889
    move-result v2

    .line 890
    if-nez v2, :cond_2d

    .line 891
    .line 892
    goto :goto_1c

    .line 893
    :cond_2d
    const/4 v12, 0x0

    .line 894
    goto :goto_1d

    .line 895
    :cond_2e
    :goto_1c
    const v2, 0x7f14085a

    .line 896
    .line 897
    .line 898
    invoke-static {v0, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 899
    .line 900
    .line 901
    move-result-object v12

    .line 902
    :goto_1d
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 903
    .line 904
    .line 905
    move-object/from16 v16, v12

    .line 906
    .line 907
    goto :goto_1e

    .line 908
    :cond_2f
    move-object/from16 v16, v2

    .line 909
    .line 910
    :goto_1e
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 911
    .line 912
    .line 913
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 914
    .line 915
    .line 916
    move-result-object v18

    .line 917
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 918
    .line 919
    .line 920
    move-result v21

    .line 921
    invoke-static {v6}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 922
    .line 923
    .line 924
    move-result v25

    .line 925
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 926
    .line 927
    .line 928
    move-result v23

    .line 929
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 930
    .line 931
    .line 932
    move-result v24

    .line 933
    and-int/lit8 v2, v1, 0xe

    .line 934
    .line 935
    shl-int/lit8 v1, v1, 0xf

    .line 936
    .line 937
    and-int v1, v1, v20

    .line 938
    .line 939
    or-int v32, v2, v1

    .line 940
    .line 941
    const/16 v29, 0x0

    .line 942
    .line 943
    const/16 v30, 0x0

    .line 944
    .line 945
    const/4 v13, 0x0

    .line 946
    const/4 v14, 0x0

    .line 947
    const/16 v17, 0x0

    .line 948
    .line 949
    const/16 v19, 0x0

    .line 950
    .line 951
    const/16 v22, 0x0

    .line 952
    .line 953
    const/16 v26, 0x0

    .line 954
    .line 955
    const/16 v27, 0x0

    .line 956
    .line 957
    const/16 v28, 0x0

    .line 958
    .line 959
    const/16 v33, 0x0

    .line 960
    .line 961
    const v34, 0x7c4a6

    .line 962
    .line 963
    .line 964
    move-object/from16 v12, p1

    .line 965
    .line 966
    move-object/from16 v20, p4

    .line 967
    .line 968
    move-object/from16 v31, v0

    .line 969
    .line 970
    invoke-static/range {v12 .. v34}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 971
    .line 972
    .line 973
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 974
    .line 975
    .line 976
    :goto_1f
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 977
    .line 978
    .line 979
    goto/16 :goto_22

    .line 980
    .line 981
    :cond_30
    move/from16 v19, v15

    .line 982
    .line 983
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->APPLE_CURATORS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 984
    .line 985
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 986
    .line 987
    .line 988
    move-result-object v2

    .line 989
    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 990
    .line 991
    .line 992
    move-result v2

    .line 993
    if-nez v2, :cond_32

    .line 994
    .line 995
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->CURATORS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 996
    .line 997
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object v2

    .line 1001
    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1002
    .line 1003
    .line 1004
    move-result v2

    .line 1005
    if-eqz v2, :cond_31

    .line 1006
    .line 1007
    goto :goto_20

    .line 1008
    :cond_31
    const v2, -0x4d1efe6c

    .line 1009
    .line 1010
    .line 1011
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 1012
    .line 1013
    .line 1014
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v15

    .line 1018
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v16

    .line 1022
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v18

    .line 1026
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 1027
    .line 1028
    .line 1029
    move-result v21

    .line 1030
    invoke-static {v6}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1031
    .line 1032
    .line 1033
    move-result v25

    .line 1034
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1035
    .line 1036
    .line 1037
    move-result v23

    .line 1038
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1039
    .line 1040
    .line 1041
    move-result v24

    .line 1042
    and-int/lit8 v2, v1, 0xe

    .line 1043
    .line 1044
    shl-int/lit8 v1, v1, 0xf

    .line 1045
    .line 1046
    and-int v1, v1, v20

    .line 1047
    .line 1048
    or-int v32, v2, v1

    .line 1049
    .line 1050
    const/16 v29, 0x0

    .line 1051
    .line 1052
    const/16 v30, 0x0

    .line 1053
    .line 1054
    const/4 v13, 0x0

    .line 1055
    const/4 v14, 0x0

    .line 1056
    const/16 v17, 0x0

    .line 1057
    .line 1058
    const/16 v19, 0x0

    .line 1059
    .line 1060
    const/16 v22, 0x0

    .line 1061
    .line 1062
    const/16 v26, 0x0

    .line 1063
    .line 1064
    const/16 v27, 0x0

    .line 1065
    .line 1066
    const/16 v28, 0x0

    .line 1067
    .line 1068
    const/16 v33, 0x0

    .line 1069
    .line 1070
    const v34, 0x7c4a6

    .line 1071
    .line 1072
    .line 1073
    move-object/from16 v12, p1

    .line 1074
    .line 1075
    move-object/from16 v20, p4

    .line 1076
    .line 1077
    move-object/from16 v31, v0

    .line 1078
    .line 1079
    invoke-static/range {v12 .. v34}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 1080
    .line 1081
    .line 1082
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 1083
    .line 1084
    .line 1085
    goto/16 :goto_22

    .line 1086
    .line 1087
    :cond_32
    :goto_20
    const v2, -0x4d31e915

    .line 1088
    .line 1089
    .line 1090
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 1091
    .line 1092
    .line 1093
    if-eqz v8, :cond_33

    .line 1094
    .line 1095
    const v2, -0x4d31898a

    .line 1096
    .line 1097
    .line 1098
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 1099
    .line 1100
    .line 1101
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v13

    .line 1105
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v16

    .line 1109
    move/from16 v15, v19

    .line 1110
    .line 1111
    sget-object v19, La0/h;->a:La0/g;

    .line 1112
    .line 1113
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1114
    .line 1115
    .line 1116
    move-result v22

    .line 1117
    invoke-static {v6}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1118
    .line 1119
    .line 1120
    move-result v23

    .line 1121
    and-int/lit8 v2, v1, 0xe

    .line 1122
    .line 1123
    shl-int/lit8 v1, v1, 0x6

    .line 1124
    .line 1125
    and-int v9, v1, v17

    .line 1126
    .line 1127
    or-int/2addr v2, v9

    .line 1128
    and-int/2addr v1, v15

    .line 1129
    or-int v26, v2, v1

    .line 1130
    .line 1131
    const/16 v20, 0x0

    .line 1132
    .line 1133
    const/16 v24, 0x1

    .line 1134
    .line 1135
    const/4 v14, 0x0

    .line 1136
    const/4 v15, 0x0

    .line 1137
    const/16 v18, 0x0

    .line 1138
    .line 1139
    const/16 v27, 0x180

    .line 1140
    .line 1141
    const/16 v28, 0x14c

    .line 1142
    .line 1143
    move-object/from16 v12, p1

    .line 1144
    .line 1145
    move-object/from16 v17, p4

    .line 1146
    .line 1147
    move/from16 v21, p8

    .line 1148
    .line 1149
    move-object/from16 v25, v0

    .line 1150
    .line 1151
    invoke-static/range {v12 .. v28}, LVb/L;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZZIZLz0/n;III)V

    .line 1152
    .line 1153
    .line 1154
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 1155
    .line 1156
    .line 1157
    goto :goto_21

    .line 1158
    :cond_33
    const v2, -0x4d28d71c

    .line 1159
    .line 1160
    .line 1161
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 1162
    .line 1163
    .line 1164
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v15

    .line 1168
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v16

    .line 1172
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v18

    .line 1176
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 1177
    .line 1178
    .line 1179
    move-result v21

    .line 1180
    invoke-static {v6}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1181
    .line 1182
    .line 1183
    move-result v25

    .line 1184
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1185
    .line 1186
    .line 1187
    move-result v23

    .line 1188
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1189
    .line 1190
    .line 1191
    move-result v24

    .line 1192
    and-int/lit8 v2, v1, 0xe

    .line 1193
    .line 1194
    shl-int/lit8 v1, v1, 0xf

    .line 1195
    .line 1196
    and-int v1, v1, v20

    .line 1197
    .line 1198
    or-int v32, v2, v1

    .line 1199
    .line 1200
    const/16 v29, 0x0

    .line 1201
    .line 1202
    const/16 v30, 0x0

    .line 1203
    .line 1204
    const/4 v13, 0x0

    .line 1205
    const/4 v14, 0x0

    .line 1206
    const/16 v17, 0x0

    .line 1207
    .line 1208
    const/16 v19, 0x0

    .line 1209
    .line 1210
    const/16 v22, 0x0

    .line 1211
    .line 1212
    const/16 v26, 0x0

    .line 1213
    .line 1214
    const/16 v27, 0x0

    .line 1215
    .line 1216
    const/16 v28, 0x0

    .line 1217
    .line 1218
    const/16 v33, 0x0

    .line 1219
    .line 1220
    const v34, 0x7c4a6

    .line 1221
    .line 1222
    .line 1223
    move-object/from16 v12, p1

    .line 1224
    .line 1225
    move-object/from16 v20, p4

    .line 1226
    .line 1227
    move-object/from16 v31, v0

    .line 1228
    .line 1229
    invoke-static/range {v12 .. v34}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 1230
    .line 1231
    .line 1232
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 1233
    .line 1234
    .line 1235
    :goto_21
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 1236
    .line 1237
    .line 1238
    :goto_22
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v12

    .line 1242
    if-eqz v12, :cond_34

    .line 1243
    .line 1244
    new-instance v0, LZb/m;

    .line 1245
    .line 1246
    move-object/from16 v1, p0

    .line 1247
    .line 1248
    move-object/from16 v2, p1

    .line 1249
    .line 1250
    move-object/from16 v5, p4

    .line 1251
    .line 1252
    move/from16 v9, p8

    .line 1253
    .line 1254
    invoke-direct/range {v0 .. v11}, LZb/m;-><init>(LZb/n;LO0/i;ILjava/util/List;LV0/y;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLoi/p;I)V

    .line 1255
    .line 1256
    .line 1257
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 1258
    .line 1259
    :cond_34
    return-void
.end method
