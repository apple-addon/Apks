.class public final Lr7/e;
.super LZb/f;
.source "MusicApp"


# virtual methods
.method public final a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
    .locals 34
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
    move-object/from16 v4, p0

    .line 2
    .line 3
    move/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v6, p6

    .line 8
    .line 9
    move-object/from16 v1, p7

    .line 10
    .line 11
    move-object/from16 v0, p8

    .line 12
    .line 13
    move-object/from16 v7, p10

    .line 14
    .line 15
    const-string v5, "modifier"

    .line 16
    .line 17
    move-object/from16 v8, p1

    .line 18
    .line 19
    invoke-static {v8, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v5, "entities"

    .line 23
    .line 24
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v5, "gridType"

    .line 28
    .line 29
    move-object/from16 v9, p4

    .line 30
    .line 31
    invoke-static {v9, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v5, "onClicked"

    .line 35
    .line 36
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v5, "onLongClicked"

    .line 40
    .line 41
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const v5, -0x79eef66d

    .line 45
    .line 46
    .line 47
    invoke-interface {v7, v5}, Lz0/n;->P(I)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    move-object v15, v5

    .line 55
    check-cast v15, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    if-nez v5, :cond_0

    .line 62
    .line 63
    invoke-interface {v7}, Lz0/n;->J()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_0
    sget-object v9, Lp1/o0;->l:Lz0/E1;

    .line 68
    .line 69
    invoke-interface {v7, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    check-cast v9, Ld1/a;

    .line 74
    .line 75
    sget-object v16, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 76
    .line 77
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v10

    .line 81
    invoke-virtual {v5, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    const/16 v11, 0x25

    .line 86
    .line 87
    if-nez v10, :cond_1

    .line 88
    .line 89
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    :cond_1
    invoke-static {v7}, LVb/J;->a(Lz0/n;)LVb/I;

    .line 94
    .line 95
    .line 96
    move-result-object v22

    .line 97
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v10

    .line 101
    if-eqz v10, :cond_2

    .line 102
    .line 103
    invoke-static {v10}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    invoke-static {v10}, LF3/m;->c(I)J

    .line 108
    .line 109
    .line 110
    move-result-wide v12

    .line 111
    new-instance v10, LV0/y;

    .line 112
    .line 113
    invoke-direct {v10, v12, v13}, LV0/y;-><init>(J)V

    .line 114
    .line 115
    .line 116
    :goto_0
    move-object/from16 v17, v10

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_2
    const/4 v10, 0x0

    .line 120
    goto :goto_0

    .line 121
    :goto_1
    const v10, 0x629b28c7

    .line 122
    .line 123
    .line 124
    invoke-interface {v7, v10}, Lz0/n;->P(I)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v10

    .line 131
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 132
    .line 133
    if-ne v10, v12, :cond_3

    .line 134
    .line 135
    invoke-static {v7}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 136
    .line 137
    .line 138
    move-result-object v10

    .line 139
    :cond_3
    check-cast v10, LQ/k;

    .line 140
    .line 141
    invoke-interface {v7}, Lz0/n;->J()V

    .line 142
    .line 143
    .line 144
    const v13, 0x629b12d1

    .line 145
    .line 146
    .line 147
    invoke-interface {v7, v13}, Lz0/n;->P(I)V

    .line 148
    .line 149
    .line 150
    invoke-interface {v7, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v13

    .line 154
    const/high16 v14, 0x1c00000

    .line 155
    .line 156
    and-int v14, p11, v14

    .line 157
    .line 158
    const/high16 v18, 0xc00000

    .line 159
    .line 160
    xor-int v14, v14, v18

    .line 161
    .line 162
    const/high16 v11, 0x800000

    .line 163
    .line 164
    const/16 v30, 0x1

    .line 165
    .line 166
    const/16 v31, 0x0

    .line 167
    .line 168
    if-le v14, v11, :cond_4

    .line 169
    .line 170
    invoke-interface {v7, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v14

    .line 174
    if-nez v14, :cond_5

    .line 175
    .line 176
    :cond_4
    and-int v14, p11, v18

    .line 177
    .line 178
    if-ne v14, v11, :cond_6

    .line 179
    .line 180
    :cond_5
    move/from16 v11, v30

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_6
    move/from16 v11, v31

    .line 184
    .line 185
    :goto_2
    or-int/2addr v11, v13

    .line 186
    and-int/lit8 v13, p11, 0x70

    .line 187
    .line 188
    xor-int/lit8 v13, v13, 0x30

    .line 189
    .line 190
    const/16 v14, 0x20

    .line 191
    .line 192
    if-le v13, v14, :cond_7

    .line 193
    .line 194
    invoke-interface {v7, v2}, Lz0/n;->e(I)Z

    .line 195
    .line 196
    .line 197
    move-result v18

    .line 198
    if-nez v18, :cond_8

    .line 199
    .line 200
    :cond_7
    and-int/lit8 v8, p11, 0x30

    .line 201
    .line 202
    if-ne v8, v14, :cond_9

    .line 203
    .line 204
    :cond_8
    move/from16 v8, v30

    .line 205
    .line 206
    goto :goto_3

    .line 207
    :cond_9
    move/from16 v8, v31

    .line 208
    .line 209
    :goto_3
    or-int/2addr v8, v11

    .line 210
    invoke-interface {v7, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v11

    .line 214
    or-int/2addr v8, v11

    .line 215
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v11

    .line 219
    if-nez v8, :cond_a

    .line 220
    .line 221
    if-ne v11, v12, :cond_b

    .line 222
    .line 223
    :cond_a
    new-instance v11, Lr7/a;

    .line 224
    .line 225
    invoke-direct {v11, v9, v0, v2, v3}, Lr7/a;-><init>(Ld1/a;Loi/p;ILjava/util/List;)V

    .line 226
    .line 227
    .line 228
    invoke-interface {v7, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    :cond_b
    check-cast v11, Loi/a;

    .line 232
    .line 233
    invoke-interface {v7}, Lz0/n;->J()V

    .line 234
    .line 235
    .line 236
    const v0, 0x629b0456

    .line 237
    .line 238
    .line 239
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 240
    .line 241
    .line 242
    const/high16 v0, 0x380000

    .line 243
    .line 244
    and-int v0, p11, v0

    .line 245
    .line 246
    const/high16 v8, 0x180000

    .line 247
    .line 248
    xor-int/2addr v0, v8

    .line 249
    const/high16 v9, 0x100000

    .line 250
    .line 251
    if-le v0, v9, :cond_c

    .line 252
    .line 253
    invoke-interface {v7, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-nez v0, :cond_d

    .line 258
    .line 259
    :cond_c
    and-int v0, p11, v8

    .line 260
    .line 261
    if-ne v0, v9, :cond_e

    .line 262
    .line 263
    :cond_d
    move/from16 v0, v30

    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_e
    move/from16 v0, v31

    .line 267
    .line 268
    :goto_4
    if-le v13, v14, :cond_f

    .line 269
    .line 270
    invoke-interface {v7, v2}, Lz0/n;->e(I)Z

    .line 271
    .line 272
    .line 273
    move-result v8

    .line 274
    if-nez v8, :cond_10

    .line 275
    .line 276
    :cond_f
    and-int/lit8 v8, p11, 0x30

    .line 277
    .line 278
    if-ne v8, v14, :cond_11

    .line 279
    .line 280
    :cond_10
    move/from16 v8, v30

    .line 281
    .line 282
    goto :goto_5

    .line 283
    :cond_11
    move/from16 v8, v31

    .line 284
    .line 285
    :goto_5
    or-int/2addr v0, v8

    .line 286
    invoke-interface {v7, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v8

    .line 290
    or-int/2addr v0, v8

    .line 291
    const/high16 v8, 0x70000000

    .line 292
    .line 293
    and-int v8, p11, v8

    .line 294
    .line 295
    const/high16 v32, 0x30000000

    .line 296
    .line 297
    xor-int v8, v8, v32

    .line 298
    .line 299
    const/high16 v9, 0x20000000

    .line 300
    .line 301
    if-le v8, v9, :cond_12

    .line 302
    .line 303
    invoke-interface {v7, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v18

    .line 307
    if-nez v18, :cond_13

    .line 308
    .line 309
    :cond_12
    and-int v14, p11, v32

    .line 310
    .line 311
    if-ne v14, v9, :cond_14

    .line 312
    .line 313
    :cond_13
    move/from16 v14, v30

    .line 314
    .line 315
    goto :goto_6

    .line 316
    :cond_14
    move/from16 v14, v31

    .line 317
    .line 318
    :goto_6
    or-int/2addr v0, v14

    .line 319
    invoke-interface {v7, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v14

    .line 323
    or-int/2addr v0, v14

    .line 324
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v14

    .line 328
    if-nez v0, :cond_15

    .line 329
    .line 330
    if-ne v14, v12, :cond_16

    .line 331
    .line 332
    :cond_15
    new-instance v0, Lr7/b;

    .line 333
    .line 334
    invoke-direct/range {v0 .. v5}, Lr7/b;-><init>(Loi/q;ILjava/util/List;Lr7/e;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    move-object v14, v0

    .line 341
    :cond_16
    check-cast v14, Loi/a;

    .line 342
    .line 343
    invoke-interface {v7}, Lz0/n;->J()V

    .line 344
    .line 345
    .line 346
    move v0, v9

    .line 347
    move-object v9, v10

    .line 348
    const/4 v10, 0x0

    .line 349
    move-object v1, v12

    .line 350
    move-object v12, v11

    .line 351
    const/4 v11, 0x0

    .line 352
    move v2, v13

    .line 353
    move-object v13, v14

    .line 354
    const/16 v14, 0x1bc

    .line 355
    .line 356
    move v4, v8

    .line 357
    const/16 v0, 0x25

    .line 358
    .line 359
    const/16 v3, 0x20

    .line 360
    .line 361
    move-object/from16 v8, p1

    .line 362
    .line 363
    invoke-static/range {v8 .. v14}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 364
    .line 365
    .line 366
    move-result-object v8

    .line 367
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v9

    .line 371
    invoke-virtual {v5, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v5

    .line 375
    if-eqz v5, :cond_17

    .line 376
    .line 377
    const v0, -0xf33c5ae

    .line 378
    .line 379
    .line 380
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v9

    .line 387
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v10

    .line 391
    invoke-static {v15}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 392
    .line 393
    .line 394
    move-result v14

    .line 395
    move-object v5, v15

    .line 396
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 397
    .line 398
    .line 399
    move-result v15

    .line 400
    const/16 v19, 0x0

    .line 401
    .line 402
    const/16 v21, 0x0

    .line 403
    .line 404
    move-object v0, v8

    .line 405
    const/4 v8, 0x0

    .line 406
    const/4 v12, 0x0

    .line 407
    const/4 v13, 0x0

    .line 408
    const/16 v16, 0x0

    .line 409
    .line 410
    const/16 v18, 0x0

    .line 411
    .line 412
    move-object/from16 v11, v17

    .line 413
    .line 414
    move-object/from16 v17, v22

    .line 415
    .line 416
    const/16 v22, 0x1a62

    .line 417
    .line 418
    move-object/from16 v20, v7

    .line 419
    .line 420
    move-object v7, v0

    .line 421
    invoke-static/range {v7 .. v22}, LVb/b;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;ZLj7/a;IZLa0/g;LVb/I;Lz1/X;ILz0/n;II)V

    .line 422
    .line 423
    .line 424
    move-object/from16 v7, v20

    .line 425
    .line 426
    invoke-interface {v7}, Lz0/n;->J()V

    .line 427
    .line 428
    .line 429
    move-object v0, v1

    .line 430
    move v1, v2

    .line 431
    move/from16 v33, v4

    .line 432
    .line 433
    move-object/from16 v4, p0

    .line 434
    .line 435
    move/from16 v2, p2

    .line 436
    .line 437
    goto/16 :goto_9

    .line 438
    .line 439
    :cond_17
    move-object v5, v15

    .line 440
    move-object/from16 v11, v17

    .line 441
    .line 442
    move-object/from16 v17, v22

    .line 443
    .line 444
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 445
    .line 446
    .line 447
    move-result v9

    .line 448
    if-ne v9, v0, :cond_19

    .line 449
    .line 450
    const v0, -0xf2c4522

    .line 451
    .line 452
    .line 453
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    if-nez v0, :cond_18

    .line 461
    .line 462
    const-string v0, ""

    .line 463
    .line 464
    :cond_18
    move v9, v2

    .line 465
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v2

    .line 469
    move-object v10, v5

    .line 470
    const/4 v5, 0x0

    .line 471
    move v11, v3

    .line 472
    const/4 v3, 0x0

    .line 473
    move v12, v4

    .line 474
    move-object v4, v7

    .line 475
    move-object v7, v1

    .line 476
    move-object v1, v0

    .line 477
    move-object v0, v8

    .line 478
    move v8, v11

    .line 479
    invoke-static/range {v0 .. v5}, LVb/u0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;LVb/I;Lz0/n;I)V

    .line 480
    .line 481
    .line 482
    invoke-interface {v4}, Lz0/n;->J()V

    .line 483
    .line 484
    .line 485
    move/from16 v2, p2

    .line 486
    .line 487
    move-object v0, v7

    .line 488
    move v3, v8

    .line 489
    move v1, v9

    .line 490
    move-object v5, v10

    .line 491
    move/from16 v33, v12

    .line 492
    .line 493
    move-object v7, v4

    .line 494
    move-object/from16 v4, p0

    .line 495
    .line 496
    goto/16 :goto_9

    .line 497
    .line 498
    :cond_19
    move v9, v2

    .line 499
    move v12, v4

    .line 500
    move-object v10, v5

    .line 501
    move-object v4, v7

    .line 502
    move-object v0, v8

    .line 503
    move-object v7, v1

    .line 504
    move v8, v3

    .line 505
    const v1, -0xf2822a7

    .line 506
    .line 507
    .line 508
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 509
    .line 510
    .line 511
    const v1, 0x629b9ddd

    .line 512
    .line 513
    .line 514
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 515
    .line 516
    .line 517
    sget-object v1, LRb/n;->o:Lz0/E1;

    .line 518
    .line 519
    invoke-interface {v4, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v1

    .line 523
    check-cast v1, LRb/A;

    .line 524
    .line 525
    iget-object v1, v1, LRb/A;->a:Ljava/lang/String;

    .line 526
    .line 527
    const-string v2, "other-versions"

    .line 528
    .line 529
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v1

    .line 533
    if-eqz v1, :cond_1b

    .line 534
    .line 535
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    if-eqz v1, :cond_1a

    .line 540
    .line 541
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 542
    .line 543
    .line 544
    move-result-object v1

    .line 545
    if-eqz v1, :cond_1a

    .line 546
    .line 547
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 548
    .line 549
    .line 550
    move-result v1

    .line 551
    goto :goto_7

    .line 552
    :cond_1a
    move/from16 v1, v31

    .line 553
    .line 554
    :goto_7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 555
    .line 556
    .line 557
    move-result-object v2

    .line 558
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v2

    .line 562
    const v3, 0x7f120030

    .line 563
    .line 564
    .line 565
    invoke-static {v3, v1, v2, v4}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v1

    .line 569
    goto :goto_8

    .line 570
    :cond_1b
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v1

    .line 574
    :goto_8
    invoke-interface {v4}, Lz0/n;->J()V

    .line 575
    .line 576
    .line 577
    move-object v5, v10

    .line 578
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v10

    .line 582
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v13

    .line 586
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 587
    .line 588
    .line 589
    move-result v16

    .line 590
    invoke-static {v5}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 591
    .line 592
    .line 593
    move-result v20

    .line 594
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 595
    .line 596
    .line 597
    move-result v18

    .line 598
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 599
    .line 600
    .line 601
    move-result v19

    .line 602
    const/16 v25, 0x0

    .line 603
    .line 604
    const/16 v27, 0x0

    .line 605
    .line 606
    move v3, v8

    .line 607
    const/4 v8, 0x0

    .line 608
    move v2, v9

    .line 609
    const/4 v9, 0x0

    .line 610
    move v14, v12

    .line 611
    const/4 v12, 0x0

    .line 612
    move v15, v14

    .line 613
    const/4 v14, 0x0

    .line 614
    move-object/from16 v22, v17

    .line 615
    .line 616
    const/16 v17, 0x0

    .line 617
    .line 618
    const/16 v21, 0x0

    .line 619
    .line 620
    const/16 v23, 0x2

    .line 621
    .line 622
    const/16 v24, 0x0

    .line 623
    .line 624
    const/high16 v28, 0x180000

    .line 625
    .line 626
    const v29, 0x644a6

    .line 627
    .line 628
    .line 629
    move-object/from16 v26, v7

    .line 630
    .line 631
    move-object v7, v0

    .line 632
    move-object/from16 v0, v26

    .line 633
    .line 634
    move-object/from16 v26, v4

    .line 635
    .line 636
    move/from16 v33, v15

    .line 637
    .line 638
    move-object/from16 v4, p0

    .line 639
    .line 640
    move-object v15, v11

    .line 641
    move-object v11, v1

    .line 642
    move v1, v2

    .line 643
    move/from16 v2, p2

    .line 644
    .line 645
    invoke-static/range {v7 .. v29}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 646
    .line 647
    .line 648
    move-object/from16 v7, v26

    .line 649
    .line 650
    invoke-interface {v7}, Lz0/n;->J()V

    .line 651
    .line 652
    .line 653
    :goto_9
    sget-object v8, LRb/n;->i:Lz0/E1;

    .line 654
    .line 655
    invoke-interface {v7, v8}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 656
    .line 657
    .line 658
    move-result-object v8

    .line 659
    check-cast v8, LN8/q;

    .line 660
    .line 661
    invoke-interface {v8}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 662
    .line 663
    .line 664
    move-result-object v8

    .line 665
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 666
    .line 667
    .line 668
    move-result-object v9

    .line 669
    if-eqz v9, :cond_2f

    .line 670
    .line 671
    if-eqz v6, :cond_1c

    .line 672
    .line 673
    const-string v10, "#"

    .line 674
    .line 675
    invoke-static {v9, v10, v6}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 676
    .line 677
    .line 678
    move-result-object v10

    .line 679
    goto :goto_a

    .line 680
    :cond_1c
    move-object v10, v9

    .line 681
    :goto_a
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 682
    .line 683
    .line 684
    move-result-object v11

    .line 685
    new-instance v12, Lkotlin/Pair;

    .line 686
    .line 687
    invoke-direct {v12, v11, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 688
    .line 689
    .line 690
    const v11, 0x629c66de

    .line 691
    .line 692
    .line 693
    invoke-interface {v7, v11}, Lz0/n;->P(I)V

    .line 694
    .line 695
    .line 696
    if-le v1, v3, :cond_1d

    .line 697
    .line 698
    invoke-interface {v7, v2}, Lz0/n;->e(I)Z

    .line 699
    .line 700
    .line 701
    move-result v11

    .line 702
    if-nez v11, :cond_1e

    .line 703
    .line 704
    :cond_1d
    and-int/lit8 v11, p11, 0x30

    .line 705
    .line 706
    if-ne v11, v3, :cond_1f

    .line 707
    .line 708
    :cond_1e
    move/from16 v11, v30

    .line 709
    .line 710
    goto :goto_b

    .line 711
    :cond_1f
    move/from16 v11, v31

    .line 712
    .line 713
    :goto_b
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 714
    .line 715
    .line 716
    move-result-object v13

    .line 717
    if-nez v11, :cond_20

    .line 718
    .line 719
    if-ne v13, v0, :cond_21

    .line 720
    .line 721
    :cond_20
    new-instance v13, Lr7/c;

    .line 722
    .line 723
    invoke-direct {v13, v2}, Lr7/c;-><init>(I)V

    .line 724
    .line 725
    .line 726
    invoke-interface {v7, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 727
    .line 728
    .line 729
    :cond_21
    check-cast v13, Loi/a;

    .line 730
    .line 731
    invoke-interface {v7}, Lz0/n;->J()V

    .line 732
    .line 733
    .line 734
    const v11, 0x629c7354

    .line 735
    .line 736
    .line 737
    invoke-interface {v7, v11}, Lz0/n;->P(I)V

    .line 738
    .line 739
    .line 740
    invoke-interface {v7, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 741
    .line 742
    .line 743
    move-result v11

    .line 744
    invoke-interface {v7, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 745
    .line 746
    .line 747
    move-result v14

    .line 748
    or-int/2addr v11, v14

    .line 749
    const/high16 v14, 0x70000

    .line 750
    .line 751
    and-int v14, p11, v14

    .line 752
    .line 753
    const/high16 v15, 0x30000

    .line 754
    .line 755
    xor-int/2addr v14, v15

    .line 756
    move/from16 p1, v15

    .line 757
    .line 758
    const/high16 v15, 0x20000

    .line 759
    .line 760
    if-le v14, v15, :cond_22

    .line 761
    .line 762
    invoke-interface {v7, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 763
    .line 764
    .line 765
    move-result v14

    .line 766
    if-nez v14, :cond_23

    .line 767
    .line 768
    :cond_22
    and-int v14, p11, p1

    .line 769
    .line 770
    if-ne v14, v15, :cond_24

    .line 771
    .line 772
    :cond_23
    move/from16 v14, v30

    .line 773
    .line 774
    goto :goto_c

    .line 775
    :cond_24
    move/from16 v14, v31

    .line 776
    .line 777
    :goto_c
    or-int/2addr v11, v14

    .line 778
    if-le v1, v3, :cond_25

    .line 779
    .line 780
    invoke-interface {v7, v2}, Lz0/n;->e(I)Z

    .line 781
    .line 782
    .line 783
    move-result v1

    .line 784
    if-nez v1, :cond_26

    .line 785
    .line 786
    :cond_25
    and-int/lit8 v1, p11, 0x30

    .line 787
    .line 788
    if-ne v1, v3, :cond_27

    .line 789
    .line 790
    :cond_26
    move/from16 v1, v30

    .line 791
    .line 792
    goto :goto_d

    .line 793
    :cond_27
    move/from16 v1, v31

    .line 794
    .line 795
    :goto_d
    or-int/2addr v1, v11

    .line 796
    invoke-interface {v7, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 797
    .line 798
    .line 799
    move-result v3

    .line 800
    or-int/2addr v1, v3

    .line 801
    move/from16 v14, v33

    .line 802
    .line 803
    const/high16 v3, 0x20000000

    .line 804
    .line 805
    if-le v14, v3, :cond_28

    .line 806
    .line 807
    invoke-interface {v7, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 808
    .line 809
    .line 810
    move-result v11

    .line 811
    if-nez v11, :cond_2a

    .line 812
    .line 813
    :cond_28
    and-int v11, p11, v32

    .line 814
    .line 815
    if-ne v11, v3, :cond_29

    .line 816
    .line 817
    goto :goto_e

    .line 818
    :cond_29
    move/from16 v30, v31

    .line 819
    .line 820
    :cond_2a
    :goto_e
    or-int v1, v1, v30

    .line 821
    .line 822
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 823
    .line 824
    .line 825
    move-result-object v3

    .line 826
    if-nez v1, :cond_2b

    .line 827
    .line 828
    if-ne v3, v0, :cond_2c

    .line 829
    .line 830
    :cond_2b
    move-object v1, v0

    .line 831
    goto :goto_f

    .line 832
    :cond_2c
    move-object v5, v8

    .line 833
    move-object v2, v9

    .line 834
    move-object v8, v0

    .line 835
    goto :goto_10

    .line 836
    :goto_f
    new-instance v0, Lr7/d;

    .line 837
    .line 838
    move-object v3, v8

    .line 839
    move-object v8, v1

    .line 840
    move-object v1, v5

    .line 841
    move-object v5, v3

    .line 842
    move-object v3, v6

    .line 843
    move-object v6, v4

    .line 844
    move v4, v2

    .line 845
    move-object v2, v9

    .line 846
    invoke-direct/range {v0 .. v6}, Lr7/d;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ILN8/d;Lr7/e;)V

    .line 847
    .line 848
    .line 849
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 850
    .line 851
    .line 852
    move-object v3, v0

    .line 853
    :goto_10
    check-cast v3, Loi/a;

    .line 854
    .line 855
    invoke-interface {v7}, Lz0/n;->J()V

    .line 856
    .line 857
    .line 858
    const v0, 0x629cf7aa

    .line 859
    .line 860
    .line 861
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 862
    .line 863
    .line 864
    invoke-interface {v7, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 865
    .line 866
    .line 867
    move-result v0

    .line 868
    invoke-interface {v7, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 869
    .line 870
    .line 871
    move-result v1

    .line 872
    or-int/2addr v0, v1

    .line 873
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 874
    .line 875
    .line 876
    move-result-object v1

    .line 877
    if-nez v0, :cond_2d

    .line 878
    .line 879
    if-ne v1, v8, :cond_2e

    .line 880
    .line 881
    :cond_2d
    new-instance v1, LK/x;

    .line 882
    .line 883
    const/4 v0, 0x4

    .line 884
    invoke-direct {v1, v5, v0, v10}, LK/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 885
    .line 886
    .line 887
    invoke-interface {v7, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 888
    .line 889
    .line 890
    :cond_2e
    check-cast v1, Loi/a;

    .line 891
    .line 892
    invoke-interface {v7}, Lz0/n;->J()V

    .line 893
    .line 894
    .line 895
    const/4 v0, 0x0

    .line 896
    const/4 v4, 0x0

    .line 897
    move/from16 p7, v0

    .line 898
    .line 899
    move-object/from16 p5, v1

    .line 900
    .line 901
    move-object/from16 p1, v2

    .line 902
    .line 903
    move-object/from16 p4, v3

    .line 904
    .line 905
    move/from16 p8, v4

    .line 906
    .line 907
    move-object/from16 p0, v5

    .line 908
    .line 909
    move-object/from16 p6, v7

    .line 910
    .line 911
    move-object/from16 p2, v12

    .line 912
    .line 913
    move-object/from16 p3, v13

    .line 914
    .line 915
    invoke-static/range {p0 .. p8}, LG/b;->b(LN8/d;Ljava/lang/String;Ljava/lang/Object;Loi/a;Loi/a;Loi/a;Lz0/n;II)V

    .line 916
    .line 917
    .line 918
    :cond_2f
    invoke-interface/range {p10 .. p10}, Lz0/n;->J()V

    .line 919
    .line 920
    .line 921
    return-void
.end method
