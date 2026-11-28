.class public final Loa/n;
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
    move-object/from16 v5, p0

    .line 2
    .line 3
    move/from16 v4, p2

    .line 4
    .line 5
    move-object/from16 v0, p3

    .line 6
    .line 7
    move-object/from16 v2, p7

    .line 8
    .line 9
    move-object/from16 v6, p8

    .line 10
    .line 11
    move-object/from16 v15, p10

    .line 12
    .line 13
    const-string v1, "modifier"

    .line 14
    .line 15
    move-object/from16 v7, p1

    .line 16
    .line 17
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v1, "entities"

    .line 21
    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v1, "gridType"

    .line 26
    .line 27
    move-object/from16 v3, p4

    .line 28
    .line 29
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "onClicked"

    .line 33
    .line 34
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v1, "onLongClicked"

    .line 38
    .line 39
    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const v1, 0x1ca98465

    .line 43
    .line 44
    .line 45
    invoke-interface {v15, v1}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    move-object v14, v1

    .line 53
    check-cast v14, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    sget-object v1, Lp1/o0;->l:Lz0/E1;

    .line 56
    .line 57
    invoke-interface {v15, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Ld1/a;

    .line 62
    .line 63
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    const/16 v16, 0x0

    .line 72
    .line 73
    if-eqz v8, :cond_0

    .line 74
    .line 75
    invoke-static {v8}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    invoke-static {v8}, LF3/m;->c(I)J

    .line 80
    .line 81
    .line 82
    move-result-wide v8

    .line 83
    new-instance v10, LV0/y;

    .line 84
    .line 85
    invoke-direct {v10, v8, v9}, LV0/y;-><init>(J)V

    .line 86
    .line 87
    .line 88
    move-object/from16 v17, v10

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_0
    move-object/from16 v17, v16

    .line 92
    .line 93
    :goto_0
    const v8, -0x8d265c4

    .line 94
    .line 95
    .line 96
    invoke-interface {v15, v8}, Lz0/n;->P(I)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 104
    .line 105
    if-ne v8, v9, :cond_1

    .line 106
    .line 107
    invoke-static {v15}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    :cond_1
    check-cast v8, LQ/k;

    .line 112
    .line 113
    invoke-interface {v15}, Lz0/n;->J()V

    .line 114
    .line 115
    .line 116
    const v10, -0x8d27dae

    .line 117
    .line 118
    .line 119
    invoke-interface {v15, v10}, Lz0/n;->P(I)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v15, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v10

    .line 126
    const/high16 v11, 0x1c00000

    .line 127
    .line 128
    and-int v11, p11, v11

    .line 129
    .line 130
    const/high16 v18, 0xc00000

    .line 131
    .line 132
    xor-int v11, v11, v18

    .line 133
    .line 134
    const/high16 v12, 0x800000

    .line 135
    .line 136
    const/16 v19, 0x0

    .line 137
    .line 138
    const/16 v20, 0x1

    .line 139
    .line 140
    if-le v11, v12, :cond_2

    .line 141
    .line 142
    invoke-interface {v15, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v13

    .line 146
    if-nez v13, :cond_3

    .line 147
    .line 148
    :cond_2
    and-int v13, p11, v18

    .line 149
    .line 150
    if-ne v13, v12, :cond_4

    .line 151
    .line 152
    :cond_3
    move/from16 v13, v20

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_4
    move/from16 v13, v19

    .line 156
    .line 157
    :goto_1
    or-int/2addr v10, v13

    .line 158
    and-int/lit8 v13, p11, 0x70

    .line 159
    .line 160
    xor-int/lit8 v13, v13, 0x30

    .line 161
    .line 162
    move/from16 p4, v10

    .line 163
    .line 164
    const/16 v10, 0x20

    .line 165
    .line 166
    if-le v13, v10, :cond_5

    .line 167
    .line 168
    invoke-interface {v15, v4}, Lz0/n;->e(I)Z

    .line 169
    .line 170
    .line 171
    move-result v21

    .line 172
    if-nez v21, :cond_6

    .line 173
    .line 174
    :cond_5
    and-int/lit8 v12, p11, 0x30

    .line 175
    .line 176
    if-ne v12, v10, :cond_7

    .line 177
    .line 178
    :cond_6
    move/from16 v12, v20

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_7
    move/from16 v12, v19

    .line 182
    .line 183
    :goto_2
    or-int v12, p4, v12

    .line 184
    .line 185
    invoke-interface {v15, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v21

    .line 189
    or-int v12, v12, v21

    .line 190
    .line 191
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v10

    .line 195
    if-nez v12, :cond_8

    .line 196
    .line 197
    if-ne v10, v9, :cond_9

    .line 198
    .line 199
    :cond_8
    new-instance v10, Loa/k;

    .line 200
    .line 201
    invoke-direct {v10, v1, v6, v4, v0}, Loa/k;-><init>(Ld1/a;Loi/p;ILjava/util/List;)V

    .line 202
    .line 203
    .line 204
    invoke-interface {v15, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    :cond_9
    check-cast v10, Loi/a;

    .line 208
    .line 209
    invoke-interface {v15}, Lz0/n;->J()V

    .line 210
    .line 211
    .line 212
    const v1, -0x8d295ab

    .line 213
    .line 214
    .line 215
    invoke-interface {v15, v1}, Lz0/n;->P(I)V

    .line 216
    .line 217
    .line 218
    invoke-interface {v15, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    const/high16 v12, 0x380000

    .line 223
    .line 224
    and-int v12, p11, v12

    .line 225
    .line 226
    const/high16 v21, 0x180000

    .line 227
    .line 228
    xor-int v12, v12, v21

    .line 229
    .line 230
    move/from16 v22, v1

    .line 231
    .line 232
    const/high16 v1, 0x100000

    .line 233
    .line 234
    if-le v12, v1, :cond_a

    .line 235
    .line 236
    invoke-interface {v15, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v12

    .line 240
    if-nez v12, :cond_b

    .line 241
    .line 242
    :cond_a
    and-int v12, p11, v21

    .line 243
    .line 244
    if-ne v12, v1, :cond_c

    .line 245
    .line 246
    :cond_b
    move/from16 v1, v20

    .line 247
    .line 248
    goto :goto_3

    .line 249
    :cond_c
    move/from16 v1, v19

    .line 250
    .line 251
    :goto_3
    or-int v1, v22, v1

    .line 252
    .line 253
    const/16 v12, 0x20

    .line 254
    .line 255
    if-le v13, v12, :cond_e

    .line 256
    .line 257
    invoke-interface {v15, v4}, Lz0/n;->e(I)Z

    .line 258
    .line 259
    .line 260
    move-result v21

    .line 261
    if-nez v21, :cond_d

    .line 262
    .line 263
    goto :goto_4

    .line 264
    :cond_d
    move/from16 p4, v1

    .line 265
    .line 266
    goto :goto_5

    .line 267
    :cond_e
    :goto_4
    move/from16 p4, v1

    .line 268
    .line 269
    and-int/lit8 v1, p11, 0x30

    .line 270
    .line 271
    if-ne v1, v12, :cond_f

    .line 272
    .line 273
    :goto_5
    move/from16 v1, v20

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_f
    move/from16 v1, v19

    .line 277
    .line 278
    :goto_6
    or-int v1, p4, v1

    .line 279
    .line 280
    invoke-interface {v15, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v21

    .line 284
    or-int v1, v1, v21

    .line 285
    .line 286
    const/high16 v21, 0x70000000

    .line 287
    .line 288
    and-int v22, p11, v21

    .line 289
    .line 290
    const/high16 v23, 0x30000000

    .line 291
    .line 292
    move-object/from16 p4, v10

    .line 293
    .line 294
    xor-int v10, v22, v23

    .line 295
    .line 296
    move/from16 v22, v13

    .line 297
    .line 298
    const/high16 v13, 0x20000000

    .line 299
    .line 300
    if-le v10, v13, :cond_10

    .line 301
    .line 302
    invoke-interface {v15, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v24

    .line 306
    if-nez v24, :cond_11

    .line 307
    .line 308
    :cond_10
    and-int v12, p11, v23

    .line 309
    .line 310
    if-ne v12, v13, :cond_12

    .line 311
    .line 312
    :cond_11
    move/from16 v12, v20

    .line 313
    .line 314
    goto :goto_7

    .line 315
    :cond_12
    move/from16 v12, v19

    .line 316
    .line 317
    :goto_7
    or-int/2addr v1, v12

    .line 318
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v12

    .line 322
    if-nez v1, :cond_14

    .line 323
    .line 324
    if-ne v12, v9, :cond_13

    .line 325
    .line 326
    goto :goto_8

    .line 327
    :cond_13
    move v1, v4

    .line 328
    move-object v4, v0

    .line 329
    goto :goto_9

    .line 330
    :cond_14
    :goto_8
    new-instance v0, Loa/l;

    .line 331
    .line 332
    move-object v1, v3

    .line 333
    move v3, v4

    .line 334
    move-object/from16 v4, p3

    .line 335
    .line 336
    invoke-direct/range {v0 .. v5}, Loa/l;-><init>(Ljava/lang/String;Loi/q;ILjava/util/List;Loa/n;)V

    .line 337
    .line 338
    .line 339
    move v1, v3

    .line 340
    invoke-interface {v15, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 341
    .line 342
    .line 343
    move-object v12, v0

    .line 344
    :goto_9
    check-cast v12, Loi/a;

    .line 345
    .line 346
    invoke-interface {v15}, Lz0/n;->J()V

    .line 347
    .line 348
    .line 349
    move-object v0, v9

    .line 350
    const/4 v9, 0x0

    .line 351
    move v2, v10

    .line 352
    const/4 v10, 0x0

    .line 353
    move v3, v13

    .line 354
    const/16 v13, 0x1bc

    .line 355
    .line 356
    move/from16 v25, v2

    .line 357
    .line 358
    move v2, v11

    .line 359
    move/from16 v5, v22

    .line 360
    .line 361
    const/high16 v3, 0x800000

    .line 362
    .line 363
    move-object/from16 v11, p4

    .line 364
    .line 365
    invoke-static/range {v7 .. v13}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 366
    .line 367
    .line 368
    move-result-object v26

    .line 369
    instance-of v7, v14, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 370
    .line 371
    if-eqz v7, :cond_15

    .line 372
    .line 373
    move-object v7, v14

    .line 374
    check-cast v7, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 375
    .line 376
    goto :goto_a

    .line 377
    :cond_15
    move-object/from16 v7, v16

    .line 378
    .line 379
    :goto_a
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 380
    .line 381
    .line 382
    move-result-object v8

    .line 383
    if-eqz v8, :cond_16

    .line 384
    .line 385
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStartTime()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v8

    .line 389
    if-eqz v8, :cond_16

    .line 390
    .line 391
    :try_start_0
    invoke-static {v8}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 392
    .line 393
    .line 394
    move-result-object v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 395
    goto :goto_b

    .line 396
    :catch_0
    :cond_16
    move-object/from16 v8, v16

    .line 397
    .line 398
    :goto_b
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 399
    .line 400
    .line 401
    move-result-object v9

    .line 402
    if-eqz v9, :cond_17

    .line 403
    .line 404
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEndTime()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v9

    .line 408
    if-eqz v9, :cond_17

    .line 409
    .line 410
    :try_start_1
    invoke-static {v9}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 411
    .line 412
    .line 413
    move-result-object v9
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 414
    goto :goto_c

    .line 415
    :catch_1
    :cond_17
    move-object/from16 v9, v16

    .line 416
    .line 417
    :goto_c
    invoke-static {}, Ljava/time/Instant;->now()Ljava/time/Instant;

    .line 418
    .line 419
    .line 420
    move-result-object v10

    .line 421
    if-eqz v7, :cond_18

    .line 422
    .line 423
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 424
    .line 425
    .line 426
    move-result-object v11

    .line 427
    goto :goto_d

    .line 428
    :cond_18
    move-object/from16 v11, v16

    .line 429
    .line 430
    :goto_d
    if-eqz v7, :cond_19

    .line 431
    .line 432
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 433
    .line 434
    .line 435
    move-result-object v7

    .line 436
    goto :goto_e

    .line 437
    :cond_19
    move-object/from16 v7, v16

    .line 438
    .line 439
    :goto_e
    if-eqz v8, :cond_1a

    .line 440
    .line 441
    if-eqz v9, :cond_1a

    .line 442
    .line 443
    if-eqz v11, :cond_1a

    .line 444
    .line 445
    if-eqz v7, :cond_1a

    .line 446
    .line 447
    invoke-virtual {v10, v8}, Ljava/time/Instant;->isBefore(Ljava/time/Instant;)Z

    .line 448
    .line 449
    .line 450
    move-result v8

    .line 451
    if-nez v8, :cond_1a

    .line 452
    .line 453
    invoke-virtual {v10, v9}, Ljava/time/Instant;->isBefore(Ljava/time/Instant;)Z

    .line 454
    .line 455
    .line 456
    move-result v8

    .line 457
    if-eqz v8, :cond_1a

    .line 458
    .line 459
    move/from16 v13, v20

    .line 460
    .line 461
    goto :goto_f

    .line 462
    :cond_1a
    move/from16 v13, v19

    .line 463
    .line 464
    :goto_f
    if-eqz v11, :cond_1b

    .line 465
    .line 466
    if-eqz v7, :cond_1b

    .line 467
    .line 468
    sget-object v8, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 469
    .line 470
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 471
    .line 472
    .line 473
    move-result-object v9

    .line 474
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v8

    .line 478
    const/16 v9, 0x4000

    .line 479
    .line 480
    filled-new-array {v9}, [I

    .line 481
    .line 482
    .line 483
    move-result-object v9

    .line 484
    invoke-static {v11, v7, v8, v9}, Lcom/apple/android/music/utils/L0;->d(Ljava/util/Date;Ljava/util/Date;Z[I)Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v16

    .line 488
    :cond_1b
    move-object/from16 v12, v16

    .line 489
    .line 490
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v7

    .line 494
    sget-object v8, LRb/n;->c:Lz0/E1;

    .line 495
    .line 496
    invoke-interface {v15, v8}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v8

    .line 500
    check-cast v8, Lbc/l;

    .line 501
    .line 502
    iget v8, v8, Lbc/l;->b:F

    .line 503
    .line 504
    const/16 v29, 0x0

    .line 505
    .line 506
    const/16 v30, 0x0

    .line 507
    .line 508
    const/16 v28, 0x0

    .line 509
    .line 510
    const/16 v31, 0xe

    .line 511
    .line 512
    move/from16 v27, v8

    .line 513
    .line 514
    invoke-static/range {v26 .. v31}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 515
    .line 516
    .line 517
    move-result-object v8

    .line 518
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v9

    .line 522
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v10

    .line 526
    move-object v11, v10

    .line 527
    invoke-static {v14}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 528
    .line 529
    .line 530
    move-result v10

    .line 531
    move-object/from16 v16, v14

    .line 532
    .line 533
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 534
    .line 535
    .line 536
    move-result v14

    .line 537
    move-object/from16 p1, v7

    .line 538
    .line 539
    const v7, -0x8d1a706

    .line 540
    .line 541
    .line 542
    invoke-interface {v15, v7}, Lz0/n;->P(I)V

    .line 543
    .line 544
    .line 545
    if-le v2, v3, :cond_1c

    .line 546
    .line 547
    invoke-interface {v15, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v2

    .line 551
    if-nez v2, :cond_1d

    .line 552
    .line 553
    :cond_1c
    and-int v2, p11, v18

    .line 554
    .line 555
    if-ne v2, v3, :cond_1e

    .line 556
    .line 557
    :cond_1d
    move/from16 v3, v20

    .line 558
    .line 559
    :goto_10
    const/16 v2, 0x20

    .line 560
    .line 561
    goto :goto_11

    .line 562
    :cond_1e
    move/from16 v3, v19

    .line 563
    .line 564
    goto :goto_10

    .line 565
    :goto_11
    if-le v5, v2, :cond_1f

    .line 566
    .line 567
    invoke-interface {v15, v1}, Lz0/n;->e(I)Z

    .line 568
    .line 569
    .line 570
    move-result v7

    .line 571
    if-nez v7, :cond_20

    .line 572
    .line 573
    :cond_1f
    and-int/lit8 v7, p11, 0x30

    .line 574
    .line 575
    if-ne v7, v2, :cond_21

    .line 576
    .line 577
    :cond_20
    move/from16 v7, v20

    .line 578
    .line 579
    goto :goto_12

    .line 580
    :cond_21
    move/from16 v7, v19

    .line 581
    .line 582
    :goto_12
    or-int/2addr v3, v7

    .line 583
    invoke-interface {v15, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    move-result v7

    .line 587
    or-int/2addr v3, v7

    .line 588
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 589
    .line 590
    .line 591
    move-result-object v7

    .line 592
    if-nez v3, :cond_22

    .line 593
    .line 594
    if-ne v7, v0, :cond_23

    .line 595
    .line 596
    :cond_22
    new-instance v7, Loa/m;

    .line 597
    .line 598
    invoke-direct {v7, v1, v4, v6}, Loa/m;-><init>(ILjava/util/List;Loi/p;)V

    .line 599
    .line 600
    .line 601
    invoke-interface {v15, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 602
    .line 603
    .line 604
    :cond_23
    check-cast v7, Loi/a;

    .line 605
    .line 606
    invoke-interface {v15}, Lz0/n;->J()V

    .line 607
    .line 608
    .line 609
    shl-int/lit8 v3, p11, 0xf

    .line 610
    .line 611
    and-int v3, v3, v21

    .line 612
    .line 613
    move-object v4, v11

    .line 614
    move-object v11, v7

    .line 615
    const/4 v7, 0x0

    .line 616
    move-object v6, v0

    .line 617
    move-object v0, v8

    .line 618
    const/4 v8, 0x0

    .line 619
    move-object/from16 v18, v16

    .line 620
    .line 621
    move/from16 v16, v3

    .line 622
    .line 623
    const/4 v3, 0x0

    .line 624
    move-object/from16 v21, v6

    .line 625
    .line 626
    const/4 v6, 0x0

    .line 627
    move/from16 v22, v5

    .line 628
    .line 629
    move-object/from16 v5, v17

    .line 630
    .line 631
    const/16 v17, 0x0

    .line 632
    .line 633
    move-object/from16 v24, v18

    .line 634
    .line 635
    const/16 v18, 0x1c8

    .line 636
    .line 637
    move-object/from16 v2, p1

    .line 638
    .line 639
    move-object v1, v9

    .line 640
    move-object/from16 v32, v21

    .line 641
    .line 642
    move/from16 v33, v22

    .line 643
    .line 644
    move/from16 v9, p5

    .line 645
    .line 646
    invoke-static/range {v0 .. v18}, LVb/D;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZILoi/a;Ljava/lang/String;ZZLz0/n;III)V

    .line 647
    .line 648
    .line 649
    move-object v7, v2

    .line 650
    move-object v6, v12

    .line 651
    sget-object v0, LRb/n;->i:Lz0/E1;

    .line 652
    .line 653
    invoke-interface {v15, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 654
    .line 655
    .line 656
    move-result-object v0

    .line 657
    check-cast v0, LN8/q;

    .line 658
    .line 659
    invoke-interface {v0}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 660
    .line 661
    .line 662
    move-result-object v5

    .line 663
    invoke-virtual/range {v24 .. v24}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 664
    .line 665
    .line 666
    move-result-object v9

    .line 667
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 668
    .line 669
    .line 670
    move-result-object v10

    .line 671
    const v0, -0x8d18953

    .line 672
    .line 673
    .line 674
    invoke-interface {v15, v0}, Lz0/n;->P(I)V

    .line 675
    .line 676
    .line 677
    const/high16 v0, 0x70000

    .line 678
    .line 679
    and-int v0, p11, v0

    .line 680
    .line 681
    const/high16 v1, 0x30000

    .line 682
    .line 683
    xor-int/2addr v0, v1

    .line 684
    const/high16 v2, 0x20000

    .line 685
    .line 686
    if-le v0, v2, :cond_24

    .line 687
    .line 688
    move-object/from16 v0, p6

    .line 689
    .line 690
    invoke-interface {v15, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 691
    .line 692
    .line 693
    move-result v3

    .line 694
    if-nez v3, :cond_25

    .line 695
    .line 696
    goto :goto_13

    .line 697
    :cond_24
    move-object/from16 v0, p6

    .line 698
    .line 699
    :goto_13
    and-int v1, p11, v1

    .line 700
    .line 701
    if-ne v1, v2, :cond_26

    .line 702
    .line 703
    :cond_25
    move/from16 v1, v20

    .line 704
    .line 705
    :goto_14
    move-object/from16 v2, v24

    .line 706
    .line 707
    goto :goto_15

    .line 708
    :cond_26
    move/from16 v1, v19

    .line 709
    .line 710
    goto :goto_14

    .line 711
    :goto_15
    invoke-interface {v15, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 712
    .line 713
    .line 714
    move-result v3

    .line 715
    or-int/2addr v1, v3

    .line 716
    move/from16 v3, v25

    .line 717
    .line 718
    const/high16 v4, 0x20000000

    .line 719
    .line 720
    if-le v3, v4, :cond_27

    .line 721
    .line 722
    move-object/from16 v3, p0

    .line 723
    .line 724
    invoke-interface {v15, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 725
    .line 726
    .line 727
    move-result v8

    .line 728
    if-nez v8, :cond_28

    .line 729
    .line 730
    goto :goto_16

    .line 731
    :cond_27
    move-object/from16 v3, p0

    .line 732
    .line 733
    :goto_16
    and-int v8, p11, v23

    .line 734
    .line 735
    if-ne v8, v4, :cond_29

    .line 736
    .line 737
    :cond_28
    move/from16 v4, v20

    .line 738
    .line 739
    goto :goto_17

    .line 740
    :cond_29
    move/from16 v4, v19

    .line 741
    .line 742
    :goto_17
    or-int/2addr v1, v4

    .line 743
    move/from16 v4, v33

    .line 744
    .line 745
    const/16 v12, 0x20

    .line 746
    .line 747
    if-le v4, v12, :cond_2a

    .line 748
    .line 749
    move/from16 v4, p2

    .line 750
    .line 751
    invoke-interface {v15, v4}, Lz0/n;->e(I)Z

    .line 752
    .line 753
    .line 754
    move-result v8

    .line 755
    if-nez v8, :cond_2b

    .line 756
    .line 757
    goto :goto_18

    .line 758
    :cond_2a
    move/from16 v4, p2

    .line 759
    .line 760
    :goto_18
    and-int/lit8 v8, p11, 0x30

    .line 761
    .line 762
    if-ne v8, v12, :cond_2c

    .line 763
    .line 764
    :cond_2b
    move/from16 v19, v20

    .line 765
    .line 766
    :cond_2c
    or-int v1, v1, v19

    .line 767
    .line 768
    invoke-interface {v15, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 769
    .line 770
    .line 771
    move-result v8

    .line 772
    or-int/2addr v1, v8

    .line 773
    invoke-interface {v15, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 774
    .line 775
    .line 776
    move-result v8

    .line 777
    or-int/2addr v1, v8

    .line 778
    invoke-interface {v15, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 779
    .line 780
    .line 781
    move-result v8

    .line 782
    or-int/2addr v1, v8

    .line 783
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v8

    .line 787
    if-nez v1, :cond_2d

    .line 788
    .line 789
    move-object/from16 v1, v32

    .line 790
    .line 791
    if-ne v8, v1, :cond_2e

    .line 792
    .line 793
    :cond_2d
    new-instance v0, Loa/n$a;

    .line 794
    .line 795
    const/4 v8, 0x0

    .line 796
    move-object/from16 v1, p6

    .line 797
    .line 798
    invoke-direct/range {v0 .. v8}, Loa/n$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loa/n;ILN8/d;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 799
    .line 800
    .line 801
    invoke-interface {v15, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 802
    .line 803
    .line 804
    move-object v8, v0

    .line 805
    :cond_2e
    check-cast v8, Loi/p;

    .line 806
    .line 807
    invoke-interface {v15}, Lz0/n;->J()V

    .line 808
    .line 809
    .line 810
    invoke-static {v9, v10, v8, v15}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 811
    .line 812
    .line 813
    invoke-interface {v15}, Lz0/n;->J()V

    .line 814
    .line 815
    .line 816
    return-void
.end method
