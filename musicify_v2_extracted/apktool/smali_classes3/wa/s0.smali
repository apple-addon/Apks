.class public final Lwa/s0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZb/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/s0$b;
    }
.end annotation


# virtual methods
.method public final a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
    .locals 31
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
    move/from16 v4, p2

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    move-object/from16 v6, p6

    .line 6
    .line 7
    move-object/from16 v7, p7

    .line 8
    .line 9
    move-object/from16 v2, p8

    .line 10
    .line 11
    move-object/from16 v14, p10

    .line 12
    .line 13
    const/16 v8, 0xa

    .line 14
    .line 15
    const/4 v9, 0x1

    .line 16
    const-string v1, "modifier"

    .line 17
    .line 18
    move-object/from16 v3, p1

    .line 19
    .line 20
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "entities"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "gridType"

    .line 29
    .line 30
    move-object/from16 v10, p4

    .line 31
    .line 32
    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v1, "onClicked"

    .line 36
    .line 37
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string v1, "onLongClicked"

    .line 41
    .line 42
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const v1, 0x51abed54

    .line 46
    .line 47
    .line 48
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    move-object v11, v1

    .line 56
    check-cast v11, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 57
    .line 58
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v12

    .line 62
    instance-of v1, v11, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    check-cast v0, Ljava/lang/Iterable;

    .line 67
    .line 68
    new-instance v1, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_1

    .line 82
    .line 83
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    instance-of v5, v3, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 88
    .line 89
    if-eqz v5, :cond_0

    .line 90
    .line 91
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-static {v1, v8}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_2

    .line 113
    .line 114
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 119
    .line 120
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_2
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    move-object v13, v1

    .line 133
    check-cast v13, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 134
    .line 135
    sget-object v1, Lp1/o0;->l:Lz0/E1;

    .line 136
    .line 137
    invoke-interface {v14, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    check-cast v1, Ld1/a;

    .line 142
    .line 143
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 144
    .line 145
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    const/16 v22, 0x0

    .line 150
    .line 151
    if-eqz v3, :cond_3

    .line 152
    .line 153
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStatus()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    goto :goto_2

    .line 158
    :cond_3
    move-object/from16 v3, v22

    .line 159
    .line 160
    :goto_2
    sget-object v23, Lcom/apple/android/music/mediaapi/models/MilestoneStatus;->IN_PROGRESS:Lcom/apple/android/music/mediaapi/models/MilestoneStatus;

    .line 161
    .line 162
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MilestoneStatus;->getKey()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    xor-int/lit8 v18, v3, 0x1

    .line 171
    .line 172
    const v3, -0x275892d7

    .line 173
    .line 174
    .line 175
    invoke-interface {v14, v3}, Lz0/n;->P(I)V

    .line 176
    .line 177
    .line 178
    instance-of v3, v11, Lcom/apple/android/music/mediaapi/models/MusicSummariesMilestones;

    .line 179
    .line 180
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 181
    .line 182
    const/high16 v24, 0x1c00000

    .line 183
    .line 184
    const/high16 v8, 0x800000

    .line 185
    .line 186
    const/high16 v25, 0xc00000

    .line 187
    .line 188
    const/16 v26, 0x0

    .line 189
    .line 190
    if-eqz v3, :cond_4

    .line 191
    .line 192
    move-object v1, v0

    .line 193
    move-object v8, v5

    .line 194
    move-object/from16 v19, v22

    .line 195
    .line 196
    goto/16 :goto_7

    .line 197
    .line 198
    :cond_4
    const v3, -0x275883e9

    .line 199
    .line 200
    .line 201
    invoke-interface {v14, v3}, Lz0/n;->P(I)V

    .line 202
    .line 203
    .line 204
    invoke-interface {v14, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    and-int v16, p11, v24

    .line 209
    .line 210
    xor-int v9, v16, v25

    .line 211
    .line 212
    if-le v9, v8, :cond_5

    .line 213
    .line 214
    invoke-interface {v14, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v9

    .line 218
    if-nez v9, :cond_6

    .line 219
    .line 220
    :cond_5
    and-int v9, p11, v25

    .line 221
    .line 222
    if-ne v9, v8, :cond_7

    .line 223
    .line 224
    :cond_6
    const/4 v9, 0x1

    .line 225
    goto :goto_3

    .line 226
    :cond_7
    move/from16 v9, v26

    .line 227
    .line 228
    :goto_3
    or-int/2addr v3, v9

    .line 229
    and-int/lit8 v9, p11, 0x70

    .line 230
    .line 231
    xor-int/lit8 v9, v9, 0x30

    .line 232
    .line 233
    const/16 v8, 0x20

    .line 234
    .line 235
    if-le v9, v8, :cond_8

    .line 236
    .line 237
    invoke-interface {v14, v4}, Lz0/n;->e(I)Z

    .line 238
    .line 239
    .line 240
    move-result v9

    .line 241
    if-nez v9, :cond_9

    .line 242
    .line 243
    :cond_8
    and-int/lit8 v9, p11, 0x30

    .line 244
    .line 245
    if-ne v9, v8, :cond_a

    .line 246
    .line 247
    :cond_9
    const/4 v8, 0x1

    .line 248
    goto :goto_4

    .line 249
    :cond_a
    move/from16 v8, v26

    .line 250
    .line 251
    :goto_4
    or-int/2addr v3, v8

    .line 252
    invoke-interface {v14, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v8

    .line 256
    or-int/2addr v3, v8

    .line 257
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v8

    .line 261
    if-nez v3, :cond_b

    .line 262
    .line 263
    if-ne v8, v5, :cond_c

    .line 264
    .line 265
    :cond_b
    move-object v4, v0

    .line 266
    goto :goto_5

    .line 267
    :cond_c
    move-object v1, v0

    .line 268
    move-object v0, v8

    .line 269
    move-object v8, v5

    .line 270
    goto :goto_6

    .line 271
    :goto_5
    new-instance v0, Lcom/apple/android/music/profiles/g0;

    .line 272
    .line 273
    move-object v3, v5

    .line 274
    const/4 v5, 0x1

    .line 275
    move-object v8, v3

    .line 276
    move/from16 v3, p2

    .line 277
    .line 278
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/g0;-><init>(Ld1/a;Loi/p;ILjava/util/List;I)V

    .line 279
    .line 280
    .line 281
    move-object v1, v4

    .line 282
    move v4, v3

    .line 283
    invoke-interface {v14, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    :goto_6
    check-cast v0, Loi/a;

    .line 287
    .line 288
    invoke-interface {v14}, Lz0/n;->J()V

    .line 289
    .line 290
    .line 291
    move-object/from16 v19, v0

    .line 292
    .line 293
    :goto_7
    const v0, -0x27586520

    .line 294
    .line 295
    .line 296
    invoke-static {v14, v0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    if-ne v0, v8, :cond_d

    .line 301
    .line 302
    invoke-static {v14}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    :cond_d
    move-object/from16 v16, v0

    .line 307
    .line 308
    check-cast v16, LQ/k;

    .line 309
    .line 310
    invoke-interface {v14}, Lz0/n;->J()V

    .line 311
    .line 312
    .line 313
    const v0, -0x2758af1e

    .line 314
    .line 315
    .line 316
    invoke-interface {v14, v0}, Lz0/n;->P(I)V

    .line 317
    .line 318
    .line 319
    invoke-interface {v14, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v0

    .line 323
    const/high16 v3, 0x380000

    .line 324
    .line 325
    and-int v3, p11, v3

    .line 326
    .line 327
    const/high16 v5, 0x180000

    .line 328
    .line 329
    xor-int/2addr v3, v5

    .line 330
    const/high16 v9, 0x100000

    .line 331
    .line 332
    if-le v3, v9, :cond_e

    .line 333
    .line 334
    invoke-interface {v14, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v3

    .line 338
    if-nez v3, :cond_f

    .line 339
    .line 340
    :cond_e
    and-int v3, p11, v5

    .line 341
    .line 342
    if-ne v3, v9, :cond_10

    .line 343
    .line 344
    :cond_f
    const/4 v3, 0x1

    .line 345
    goto :goto_8

    .line 346
    :cond_10
    move/from16 v3, v26

    .line 347
    .line 348
    :goto_8
    or-int/2addr v0, v3

    .line 349
    and-int/lit8 v3, p11, 0x70

    .line 350
    .line 351
    xor-int/lit8 v3, v3, 0x30

    .line 352
    .line 353
    const/16 v5, 0x20

    .line 354
    .line 355
    if-le v3, v5, :cond_11

    .line 356
    .line 357
    invoke-interface {v14, v4}, Lz0/n;->e(I)Z

    .line 358
    .line 359
    .line 360
    move-result v9

    .line 361
    if-nez v9, :cond_12

    .line 362
    .line 363
    :cond_11
    and-int/lit8 v9, p11, 0x30

    .line 364
    .line 365
    if-ne v9, v5, :cond_13

    .line 366
    .line 367
    :cond_12
    const/4 v5, 0x1

    .line 368
    goto :goto_9

    .line 369
    :cond_13
    move/from16 v5, v26

    .line 370
    .line 371
    :goto_9
    or-int/2addr v0, v5

    .line 372
    invoke-interface {v14, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v5

    .line 376
    or-int/2addr v0, v5

    .line 377
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v5

    .line 381
    if-nez v0, :cond_14

    .line 382
    .line 383
    if-ne v5, v8, :cond_15

    .line 384
    .line 385
    :cond_14
    new-instance v5, Lwa/o0;

    .line 386
    .line 387
    invoke-direct {v5, v12, v7, v4, v1}, Lwa/o0;-><init>(Ljava/lang/String;Loi/q;ILjava/util/List;)V

    .line 388
    .line 389
    .line 390
    invoke-interface {v14, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    :cond_15
    move-object/from16 v20, v5

    .line 394
    .line 395
    check-cast v20, Loi/a;

    .line 396
    .line 397
    invoke-interface {v14}, Lz0/n;->J()V

    .line 398
    .line 399
    .line 400
    const/16 v21, 0x1b8

    .line 401
    .line 402
    const/16 v17, 0x0

    .line 403
    .line 404
    invoke-static/range {v15 .. v21}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 405
    .line 406
    .line 407
    move-result-object v7

    .line 408
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    if-eqz v0, :cond_16

    .line 413
    .line 414
    invoke-static {v0}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 415
    .line 416
    .line 417
    move-result v0

    .line 418
    invoke-static {v0}, LF3/m;->c(I)J

    .line 419
    .line 420
    .line 421
    move-result-wide v9

    .line 422
    new-instance v0, LV0/y;

    .line 423
    .line 424
    invoke-direct {v0, v9, v10}, LV0/y;-><init>(J)V

    .line 425
    .line 426
    .line 427
    move-object v15, v0

    .line 428
    goto :goto_a

    .line 429
    :cond_16
    move-object/from16 v15, v22

    .line 430
    .line 431
    :goto_a
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 432
    .line 433
    invoke-direct {v0}, Lkotlin/jvm/internal/B;-><init>()V

    .line 434
    .line 435
    .line 436
    sget-object v5, Lcom/apple/android/music/mediaapi/models/Type;->SONG_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 437
    .line 438
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v5

    .line 442
    invoke-static {v12, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    move-result v5

    .line 446
    if-nez v5, :cond_17

    .line 447
    .line 448
    sget-object v5, Lcom/apple/android/music/mediaapi/models/Type;->MONTHLY_SONG_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 449
    .line 450
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v5

    .line 454
    invoke-static {v12, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v5

    .line 458
    if-eqz v5, :cond_18

    .line 459
    .line 460
    :cond_17
    move-object/from16 p0, v0

    .line 461
    .line 462
    move-object/from16 v30, v11

    .line 463
    .line 464
    move-object v0, v12

    .line 465
    move-object v5, v13

    .line 466
    goto/16 :goto_2e

    .line 467
    .line 468
    :cond_18
    sget-object v5, Lcom/apple/android/music/mediaapi/models/Type;->ARTIST_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 469
    .line 470
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v5

    .line 474
    invoke-static {v12, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v5

    .line 478
    const v9, 0x7f120013

    .line 479
    .line 480
    .line 481
    const/4 v10, 0x2

    .line 482
    if-eqz v5, :cond_21

    .line 483
    .line 484
    const v1, 0x3c69afd3

    .line 485
    .line 486
    .line 487
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 491
    .line 492
    .line 493
    move-result-object v1

    .line 494
    if-eqz v1, :cond_19

    .line 495
    .line 496
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getListenTimeInMinutes()Ljava/lang/Integer;

    .line 497
    .line 498
    .line 499
    move-result-object v1

    .line 500
    goto :goto_b

    .line 501
    :cond_19
    move-object/from16 v1, v22

    .line 502
    .line 503
    :goto_b
    const v2, -0x27576e9b

    .line 504
    .line 505
    .line 506
    invoke-interface {v14, v2}, Lz0/n;->P(I)V

    .line 507
    .line 508
    .line 509
    if-nez v1, :cond_1a

    .line 510
    .line 511
    move-object/from16 v9, v22

    .line 512
    .line 513
    goto :goto_c

    .line 514
    :cond_1a
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 515
    .line 516
    .line 517
    move-result v1

    .line 518
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 519
    .line 520
    .line 521
    move-result-object v2

    .line 522
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    move-result-object v2

    .line 526
    invoke-static {v9, v1, v2, v14}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    move-object v9, v1

    .line 531
    :goto_c
    invoke-interface {v14}, Lz0/n;->J()V

    .line 532
    .line 533
    .line 534
    sget-object v1, Lwa/s0$b;->a:[I

    .line 535
    .line 536
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Enum;->ordinal()I

    .line 537
    .line 538
    .line 539
    move-result v2

    .line 540
    aget v1, v1, v2

    .line 541
    .line 542
    const/4 v2, 0x1

    .line 543
    if-eq v1, v2, :cond_1c

    .line 544
    .line 545
    if-ne v1, v10, :cond_1b

    .line 546
    .line 547
    const v1, -0x2756864b

    .line 548
    .line 549
    .line 550
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v8

    .line 557
    add-int/lit8 v1, v4, 0x1

    .line 558
    .line 559
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 560
    .line 561
    .line 562
    move-result-object v10

    .line 563
    move-object v1, v11

    .line 564
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object v11

    .line 568
    sget-object v14, La0/h;->a:La0/g;

    .line 569
    .line 570
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 571
    .line 572
    .line 573
    move-result v17

    .line 574
    invoke-static {v13}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 575
    .line 576
    .line 577
    move-result v18

    .line 578
    const/16 v19, 0x0

    .line 579
    .line 580
    const/high16 v21, 0x30000000

    .line 581
    .line 582
    move-object v2, v13

    .line 583
    const/4 v13, 0x0

    .line 584
    move-object v3, v12

    .line 585
    move-object v12, v15

    .line 586
    const/4 v15, 0x0

    .line 587
    const/16 v16, 0x0

    .line 588
    .line 589
    const/16 v22, 0x0

    .line 590
    .line 591
    const/16 v23, 0x1140

    .line 592
    .line 593
    move-object/from16 v20, p10

    .line 594
    .line 595
    move-object v5, v1

    .line 596
    move-object v1, v2

    .line 597
    move-object v2, v3

    .line 598
    invoke-static/range {v7 .. v23}, LVb/L;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZZIZLz0/n;III)V

    .line 599
    .line 600
    .line 601
    move-object/from16 v14, v20

    .line 602
    .line 603
    invoke-interface {v14}, Lz0/n;->J()V

    .line 604
    .line 605
    .line 606
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 607
    .line 608
    goto/16 :goto_10

    .line 609
    .line 610
    :cond_1b
    const v0, -0x27575605

    .line 611
    .line 612
    .line 613
    invoke-interface {v14, v0}, Lz0/n;->P(I)V

    .line 614
    .line 615
    .line 616
    invoke-interface {v14}, Lz0/n;->J()V

    .line 617
    .line 618
    .line 619
    new-instance v0, Lai/n;

    .line 620
    .line 621
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 622
    .line 623
    .line 624
    throw v0

    .line 625
    :cond_1c
    move-object v5, v11

    .line 626
    move-object v2, v12

    .line 627
    move-object v1, v13

    .line 628
    const v3, 0x3c6d144f

    .line 629
    .line 630
    .line 631
    invoke-interface {v14, v3}, Lz0/n;->P(I)V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 635
    .line 636
    .line 637
    move-result-object v3

    .line 638
    if-eqz v3, :cond_1d

    .line 639
    .line 640
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHero()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 641
    .line 642
    .line 643
    move-result-object v3

    .line 644
    goto :goto_d

    .line 645
    :cond_1d
    move-object/from16 v3, v22

    .line 646
    .line 647
    :goto_d
    if-eqz v3, :cond_1e

    .line 648
    .line 649
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v22

    .line 653
    :cond_1e
    if-eqz v22, :cond_1f

    .line 654
    .line 655
    new-instance v8, Lkotlin/Pair;

    .line 656
    .line 657
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 658
    .line 659
    .line 660
    move-result-object v3

    .line 661
    sget-object v10, Lj7/a;->FLIP_BLUR_HERO:Lj7/a;

    .line 662
    .line 663
    invoke-direct {v8, v3, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 664
    .line 665
    .line 666
    goto :goto_e

    .line 667
    :cond_1f
    new-instance v8, Lkotlin/Pair;

    .line 668
    .line 669
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 670
    .line 671
    .line 672
    move-result-object v3

    .line 673
    sget-object v10, Lj7/a;->FLIP_BLUR_NON_HERO:Lj7/a;

    .line 674
    .line 675
    invoke-direct {v8, v3, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 676
    .line 677
    .line 678
    :goto_e
    invoke-virtual {v8}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 679
    .line 680
    .line 681
    move-result-object v3

    .line 682
    move-object v12, v3

    .line 683
    check-cast v12, Ljava/lang/String;

    .line 684
    .line 685
    invoke-virtual {v8}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 686
    .line 687
    .line 688
    move-result-object v3

    .line 689
    move-object/from16 v18, v3

    .line 690
    .line 691
    check-cast v18, Lj7/a;

    .line 692
    .line 693
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 694
    .line 695
    .line 696
    move-result-object v8

    .line 697
    const/4 v3, 0x1

    .line 698
    add-int/2addr v3, v4

    .line 699
    const v10, -0x2756f0c2

    .line 700
    .line 701
    .line 702
    invoke-interface {v14, v10}, Lz0/n;->P(I)V

    .line 703
    .line 704
    .line 705
    if-eqz v12, :cond_20

    .line 706
    .line 707
    if-eqz v15, :cond_20

    .line 708
    .line 709
    iget-wide v10, v15, LV0/y;->a:J

    .line 710
    .line 711
    goto :goto_f

    .line 712
    :cond_20
    const v10, 0x7f06002e

    .line 713
    .line 714
    .line 715
    invoke-static {v14, v10}, Lu1/a;->a(Lz0/n;I)J

    .line 716
    .line 717
    .line 718
    move-result-wide v10

    .line 719
    :goto_f
    invoke-interface {v14}, Lz0/n;->J()V

    .line 720
    .line 721
    .line 722
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 723
    .line 724
    .line 725
    move-result-object v3

    .line 726
    new-instance v13, LV0/y;

    .line 727
    .line 728
    invoke-direct {v13, v10, v11}, LV0/y;-><init>(J)V

    .line 729
    .line 730
    .line 731
    sget-object v19, Lwa/d;->a:LH0/h;

    .line 732
    .line 733
    const/16 v17, 0x0

    .line 734
    .line 735
    const/high16 v21, 0x36c00000

    .line 736
    .line 737
    const/4 v10, 0x0

    .line 738
    const/4 v14, 0x1

    .line 739
    const v15, 0x7f080786

    .line 740
    .line 741
    .line 742
    const/16 v16, 0x1

    .line 743
    .line 744
    const/16 v22, 0x180

    .line 745
    .line 746
    const/16 v23, 0x408

    .line 747
    .line 748
    move-object/from16 v20, p10

    .line 749
    .line 750
    move-object v11, v3

    .line 751
    invoke-static/range {v7 .. v23}, LVb/e0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;ZIZZLj7/a;LH0/h;Lz0/n;III)V

    .line 752
    .line 753
    .line 754
    move-object/from16 v14, v20

    .line 755
    .line 756
    invoke-interface {v14}, Lz0/n;->J()V

    .line 757
    .line 758
    .line 759
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 760
    .line 761
    :goto_10
    invoke-interface {v14}, Lz0/n;->J()V

    .line 762
    .line 763
    .line 764
    move-object/from16 p0, v0

    .line 765
    .line 766
    move-object/from16 v29, v2

    .line 767
    .line 768
    :goto_11
    move-object/from16 v30, v5

    .line 769
    .line 770
    move-object v5, v1

    .line 771
    goto/16 :goto_35

    .line 772
    .line 773
    :cond_21
    move-object v5, v12

    .line 774
    move-object v12, v7

    .line 775
    move-object v7, v5

    .line 776
    move-object v5, v11

    .line 777
    move-object v11, v13

    .line 778
    sget-object v13, Lcom/apple/android/music/mediaapi/models/Type;->ALBUM_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 779
    .line 780
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 781
    .line 782
    .line 783
    move-result-object v9

    .line 784
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 785
    .line 786
    .line 787
    move-result v9

    .line 788
    if-nez v9, :cond_22

    .line 789
    .line 790
    sget-object v9, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLIST_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 791
    .line 792
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v9

    .line 796
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 797
    .line 798
    .line 799
    move-result v9

    .line 800
    if-nez v9, :cond_22

    .line 801
    .line 802
    sget-object v9, Lcom/apple/android/music/mediaapi/models/Type;->STATION_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 803
    .line 804
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 805
    .line 806
    .line 807
    move-result-object v9

    .line 808
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 809
    .line 810
    .line 811
    move-result v9

    .line 812
    if-eqz v9, :cond_23

    .line 813
    .line 814
    :cond_22
    move-object/from16 p0, v0

    .line 815
    .line 816
    move-object/from16 v30, v5

    .line 817
    .line 818
    move-object v0, v7

    .line 819
    move-object v5, v11

    .line 820
    move-object v7, v12

    .line 821
    goto/16 :goto_27

    .line 822
    .line 823
    :cond_23
    sget-object v9, Lcom/apple/android/music/mediaapi/models/Type;->MUSIC_SUMMARIES_MILESTONES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 824
    .line 825
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object v9

    .line 829
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 830
    .line 831
    .line 832
    move-result v9

    .line 833
    if-eqz v9, :cond_3b

    .line 834
    .line 835
    const v1, 0x3cbb3617

    .line 836
    .line 837
    .line 838
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 839
    .line 840
    .line 841
    invoke-static {v14}, LB3/h;->m(Lz0/n;)Z

    .line 842
    .line 843
    .line 844
    move-result v1

    .line 845
    if-eqz v1, :cond_25

    .line 846
    .line 847
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 848
    .line 849
    .line 850
    move-result-object v1

    .line 851
    if-eqz v1, :cond_24

    .line 852
    .line 853
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 854
    .line 855
    .line 856
    move-result-object v1

    .line 857
    if-eqz v1, :cond_24

    .line 858
    .line 859
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getDarkFlavor()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 860
    .line 861
    .line 862
    move-result-object v1

    .line 863
    goto :goto_12

    .line 864
    :cond_24
    move-object/from16 v1, v22

    .line 865
    .line 866
    goto :goto_12

    .line 867
    :cond_25
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 868
    .line 869
    .line 870
    move-result-object v1

    .line 871
    if-eqz v1, :cond_24

    .line 872
    .line 873
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 874
    .line 875
    .line 876
    move-result-object v1

    .line 877
    if-eqz v1, :cond_24

    .line 878
    .line 879
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getLightFlavor()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 880
    .line 881
    .line 882
    move-result-object v1

    .line 883
    :goto_12
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 884
    .line 885
    .line 886
    move-result-object v2

    .line 887
    if-eqz v2, :cond_26

    .line 888
    .line 889
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDateReached()Ljava/lang/String;

    .line 890
    .line 891
    .line 892
    move-result-object v2

    .line 893
    if-eqz v2, :cond_26

    .line 894
    .line 895
    invoke-static {v2}, Lcom/apple/android/music/utils/i;->h(Ljava/lang/String;)Ljava/time/LocalDate;

    .line 896
    .line 897
    .line 898
    move-result-object v2

    .line 899
    invoke-static {v2}, Lcom/apple/android/music/utils/i;->m(Ljava/time/LocalDate;)Ljava/lang/String;

    .line 900
    .line 901
    .line 902
    move-result-object v2

    .line 903
    goto :goto_13

    .line 904
    :cond_26
    move-object/from16 v2, v22

    .line 905
    .line 906
    :goto_13
    sget-object v3, Lwa/s0$b;->a:[I

    .line 907
    .line 908
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Enum;->ordinal()I

    .line 909
    .line 910
    .line 911
    move-result v9

    .line 912
    aget v3, v3, v9

    .line 913
    .line 914
    const v9, 0x7f140896

    .line 915
    .line 916
    .line 917
    const/4 v13, 0x1

    .line 918
    if-eq v3, v13, :cond_2f

    .line 919
    .line 920
    if-ne v3, v10, :cond_2e

    .line 921
    .line 922
    const v3, 0x3cddd4f1

    .line 923
    .line 924
    .line 925
    invoke-interface {v14, v3}, Lz0/n;->P(I)V

    .line 926
    .line 927
    .line 928
    const v3, -0x2753a98e

    .line 929
    .line 930
    .line 931
    invoke-interface {v14, v3}, Lz0/n;->P(I)V

    .line 932
    .line 933
    .line 934
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 935
    .line 936
    .line 937
    move-result-object v3

    .line 938
    if-eqz v3, :cond_27

    .line 939
    .line 940
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 941
    .line 942
    .line 943
    move-result-object v3

    .line 944
    goto :goto_14

    .line 945
    :cond_27
    move-object/from16 v3, v22

    .line 946
    .line 947
    :goto_14
    sget-object v8, Lcom/apple/android/music/mediaapi/models/MilestoneType;->SONG:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 948
    .line 949
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 950
    .line 951
    .line 952
    move-result-object v8

    .line 953
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 954
    .line 955
    .line 956
    move-result v8

    .line 957
    if-eqz v8, :cond_28

    .line 958
    .line 959
    const v3, -0x65fac9a5

    .line 960
    .line 961
    .line 962
    const v8, 0x7f140ab4

    .line 963
    .line 964
    .line 965
    invoke-static {v14, v3, v8, v14}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 966
    .line 967
    .line 968
    move-result-object v3

    .line 969
    goto :goto_15

    .line 970
    :cond_28
    sget-object v8, Lcom/apple/android/music/mediaapi/models/MilestoneType;->ARTIST:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 971
    .line 972
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 973
    .line 974
    .line 975
    move-result-object v8

    .line 976
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 977
    .line 978
    .line 979
    move-result v8

    .line 980
    if-eqz v8, :cond_29

    .line 981
    .line 982
    const v3, -0x65fabda3

    .line 983
    .line 984
    .line 985
    const v8, 0x7f14020f

    .line 986
    .line 987
    .line 988
    invoke-static {v14, v3, v8, v14}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 989
    .line 990
    .line 991
    move-result-object v3

    .line 992
    goto :goto_15

    .line 993
    :cond_29
    sget-object v8, Lcom/apple/android/music/mediaapi/models/MilestoneType;->LISTEN_TIME:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 994
    .line 995
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 996
    .line 997
    .line 998
    move-result-object v8

    .line 999
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1000
    .line 1001
    .line 1002
    move-result v3

    .line 1003
    if-eqz v3, :cond_2a

    .line 1004
    .line 1005
    const v3, -0x65fab0c3

    .line 1006
    .line 1007
    .line 1008
    const v8, 0x7f1406e4

    .line 1009
    .line 1010
    .line 1011
    invoke-static {v14, v3, v8, v14}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v3

    .line 1015
    goto :goto_15

    .line 1016
    :cond_2a
    const v3, -0x595a3d5b

    .line 1017
    .line 1018
    .line 1019
    invoke-interface {v14, v3}, Lz0/n;->P(I)V

    .line 1020
    .line 1021
    .line 1022
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1023
    .line 1024
    .line 1025
    move-object/from16 v3, v22

    .line 1026
    .line 1027
    :goto_15
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1028
    .line 1029
    .line 1030
    const v8, -0x27536ab8

    .line 1031
    .line 1032
    .line 1033
    invoke-interface {v14, v8}, Lz0/n;->P(I)V

    .line 1034
    .line 1035
    .line 1036
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v8

    .line 1040
    if-eqz v8, :cond_2b

    .line 1041
    .line 1042
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStatus()Ljava/lang/String;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v8

    .line 1046
    goto :goto_16

    .line 1047
    :cond_2b
    move-object/from16 v8, v22

    .line 1048
    .line 1049
    :goto_16
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MilestoneStatus;->getKey()Ljava/lang/String;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v10

    .line 1053
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1054
    .line 1055
    .line 1056
    move-result v8

    .line 1057
    if-eqz v8, :cond_2c

    .line 1058
    .line 1059
    invoke-static {v14, v9}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v2

    .line 1063
    :cond_2c
    move-object v8, v2

    .line 1064
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1065
    .line 1066
    .line 1067
    if-eqz v1, :cond_2d

    .line 1068
    .line 1069
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v22

    .line 1073
    :cond_2d
    move-object/from16 v10, v22

    .line 1074
    .line 1075
    invoke-static {v11}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1076
    .line 1077
    .line 1078
    move-result v14

    .line 1079
    const/16 v19, 0x0

    .line 1080
    .line 1081
    const/high16 v21, 0x30000

    .line 1082
    .line 1083
    move-object v2, v7

    .line 1084
    move-object v7, v12

    .line 1085
    const/4 v12, 0x0

    .line 1086
    const/4 v13, 0x0

    .line 1087
    move-object v1, v11

    .line 1088
    move-object v11, v15

    .line 1089
    const/4 v15, 0x0

    .line 1090
    const/16 v16, 0x0

    .line 1091
    .line 1092
    const/16 v17, 0x0

    .line 1093
    .line 1094
    const/16 v18, 0x0

    .line 1095
    .line 1096
    const/16 v22, 0x1f40

    .line 1097
    .line 1098
    move-object/from16 v20, p10

    .line 1099
    .line 1100
    move-object v9, v3

    .line 1101
    move-object v3, v2

    .line 1102
    invoke-static/range {v7 .. v22}, LVb/b;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;ZLj7/a;IZLa0/g;LVb/I;Lz1/X;ILz0/n;II)V

    .line 1103
    .line 1104
    .line 1105
    move-object/from16 v14, v20

    .line 1106
    .line 1107
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1108
    .line 1109
    .line 1110
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1111
    .line 1112
    goto/16 :goto_1c

    .line 1113
    .line 1114
    :cond_2e
    const v0, -0x27548cf2

    .line 1115
    .line 1116
    .line 1117
    invoke-interface {v14, v0}, Lz0/n;->P(I)V

    .line 1118
    .line 1119
    .line 1120
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1121
    .line 1122
    .line 1123
    new-instance v0, Lai/n;

    .line 1124
    .line 1125
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1126
    .line 1127
    .line 1128
    throw v0

    .line 1129
    :cond_2f
    move-object v3, v7

    .line 1130
    move-object v7, v11

    .line 1131
    const v10, 0x3cc31f81

    .line 1132
    .line 1133
    .line 1134
    invoke-interface {v14, v10}, Lz0/n;->P(I)V

    .line 1135
    .line 1136
    .line 1137
    const v10, -0x27548709

    .line 1138
    .line 1139
    .line 1140
    invoke-interface {v14, v10}, Lz0/n;->P(I)V

    .line 1141
    .line 1142
    .line 1143
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v10

    .line 1147
    if-eqz v10, :cond_30

    .line 1148
    .line 1149
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v10

    .line 1153
    goto :goto_17

    .line 1154
    :cond_30
    move-object/from16 v10, v22

    .line 1155
    .line 1156
    :goto_17
    sget-object v11, Lcom/apple/android/music/mediaapi/models/MilestoneType;->SONG:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 1157
    .line 1158
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v11

    .line 1162
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1163
    .line 1164
    .line 1165
    move-result v11

    .line 1166
    if-eqz v11, :cond_31

    .line 1167
    .line 1168
    const v10, -0x65fba74e

    .line 1169
    .line 1170
    .line 1171
    const v11, 0x7f14089b

    .line 1172
    .line 1173
    .line 1174
    invoke-static {v14, v10, v11, v14}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v10

    .line 1178
    goto :goto_18

    .line 1179
    :cond_31
    sget-object v11, Lcom/apple/android/music/mediaapi/models/MilestoneType;->ARTIST:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 1180
    .line 1181
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v11

    .line 1185
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1186
    .line 1187
    .line 1188
    move-result v11

    .line 1189
    if-eqz v11, :cond_32

    .line 1190
    .line 1191
    const v10, -0x65fb986c

    .line 1192
    .line 1193
    .line 1194
    const v11, 0x7f140899

    .line 1195
    .line 1196
    .line 1197
    invoke-static {v14, v10, v11, v14}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 1198
    .line 1199
    .line 1200
    move-result-object v10

    .line 1201
    goto :goto_18

    .line 1202
    :cond_32
    sget-object v11, Lcom/apple/android/music/mediaapi/models/MilestoneType;->LISTEN_TIME:Lcom/apple/android/music/mediaapi/models/MilestoneType;

    .line 1203
    .line 1204
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MilestoneType;->getKey()Ljava/lang/String;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v11

    .line 1208
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1209
    .line 1210
    .line 1211
    move-result v10

    .line 1212
    if-eqz v10, :cond_33

    .line 1213
    .line 1214
    const v10, -0x65fb88ac

    .line 1215
    .line 1216
    .line 1217
    const v11, 0x7f14089a

    .line 1218
    .line 1219
    .line 1220
    invoke-static {v14, v10, v11, v14}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 1221
    .line 1222
    .line 1223
    move-result-object v10

    .line 1224
    goto :goto_18

    .line 1225
    :cond_33
    const v10, -0x59740c3b

    .line 1226
    .line 1227
    .line 1228
    invoke-interface {v14, v10}, Lz0/n;->P(I)V

    .line 1229
    .line 1230
    .line 1231
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1232
    .line 1233
    .line 1234
    move-object/from16 v10, v22

    .line 1235
    .line 1236
    :goto_18
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1237
    .line 1238
    .line 1239
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1240
    .line 1241
    .line 1242
    move-result-object v11

    .line 1243
    if-eqz v11, :cond_34

    .line 1244
    .line 1245
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStatus()Ljava/lang/String;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v11

    .line 1249
    goto :goto_19

    .line 1250
    :cond_34
    move-object/from16 v11, v22

    .line 1251
    .line 1252
    :goto_19
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MilestoneStatus;->getKey()Ljava/lang/String;

    .line 1253
    .line 1254
    .line 1255
    move-result-object v13

    .line 1256
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1257
    .line 1258
    .line 1259
    move-result v11

    .line 1260
    if-eqz v11, :cond_35

    .line 1261
    .line 1262
    const v2, 0x3ccd594f    # 0.025067f

    .line 1263
    .line 1264
    .line 1265
    invoke-static {v14, v2, v9, v14}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 1266
    .line 1267
    .line 1268
    move-result-object v2

    .line 1269
    goto :goto_1b

    .line 1270
    :cond_35
    const v9, 0x3ccf4b20

    .line 1271
    .line 1272
    .line 1273
    invoke-interface {v14, v9}, Lz0/n;->P(I)V

    .line 1274
    .line 1275
    .line 1276
    if-nez v2, :cond_36

    .line 1277
    .line 1278
    move-object/from16 v2, v22

    .line 1279
    .line 1280
    goto :goto_1a

    .line 1281
    :cond_36
    const v9, 0x7f140898

    .line 1282
    .line 1283
    .line 1284
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v2

    .line 1288
    invoke-static {v9, v2, v14}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 1289
    .line 1290
    .line 1291
    move-result-object v2

    .line 1292
    :goto_1a
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1293
    .line 1294
    .line 1295
    :goto_1b
    const v9, -0x2753ffc4

    .line 1296
    .line 1297
    .line 1298
    invoke-interface {v14, v9}, Lz0/n;->P(I)V

    .line 1299
    .line 1300
    .line 1301
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v9

    .line 1305
    if-ne v9, v8, :cond_37

    .line 1306
    .line 1307
    new-instance v9, LDc/a;

    .line 1308
    .line 1309
    const/16 v11, 0xa

    .line 1310
    .line 1311
    invoke-direct {v9, v11}, LDc/a;-><init>(I)V

    .line 1312
    .line 1313
    .line 1314
    invoke-interface {v14, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1315
    .line 1316
    .line 1317
    :cond_37
    check-cast v9, Loi/l;

    .line 1318
    .line 1319
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1320
    .line 1321
    .line 1322
    const/4 v13, 0x1

    .line 1323
    invoke-static {v12, v13, v9}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v9

    .line 1327
    const v11, -0x2753f7c9

    .line 1328
    .line 1329
    .line 1330
    invoke-interface {v14, v11}, Lz0/n;->P(I)V

    .line 1331
    .line 1332
    .line 1333
    invoke-interface {v14, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1334
    .line 1335
    .line 1336
    move-result v11

    .line 1337
    invoke-interface {v14, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1338
    .line 1339
    .line 1340
    move-result v12

    .line 1341
    or-int/2addr v11, v12

    .line 1342
    invoke-interface {v14, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1343
    .line 1344
    .line 1345
    move-result v12

    .line 1346
    or-int/2addr v11, v12

    .line 1347
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v12

    .line 1351
    if-nez v11, :cond_38

    .line 1352
    .line 1353
    if-ne v12, v8, :cond_39

    .line 1354
    .line 1355
    :cond_38
    new-instance v12, LY9/c;

    .line 1356
    .line 1357
    const/4 v8, 0x3

    .line 1358
    invoke-direct {v12, v7, v10, v2, v8}, LY9/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1359
    .line 1360
    .line 1361
    invoke-interface {v14, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1362
    .line 1363
    .line 1364
    :cond_39
    check-cast v12, Loi/l;

    .line 1365
    .line 1366
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1367
    .line 1368
    .line 1369
    invoke-static {v9, v12}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v8

    .line 1373
    move-object v11, v7

    .line 1374
    move-object v7, v8

    .line 1375
    sget-object v8, La0/h;->a:La0/g;

    .line 1376
    .line 1377
    if-eqz v1, :cond_3a

    .line 1378
    .line 1379
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 1380
    .line 1381
    .line 1382
    move-result-object v22

    .line 1383
    :cond_3a
    move-object v12, v15

    .line 1384
    const/4 v15, 0x0

    .line 1385
    const/4 v13, 0x0

    .line 1386
    move-object v9, v10

    .line 1387
    move-object v1, v11

    .line 1388
    move-object/from16 v11, v22

    .line 1389
    .line 1390
    move-object v10, v2

    .line 1391
    invoke-static/range {v7 .. v15}, LVb/i0;->a(LO0/i;La0/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;Lj7/a;Lz0/n;I)V

    .line 1392
    .line 1393
    .line 1394
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1395
    .line 1396
    .line 1397
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1398
    .line 1399
    :goto_1c
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1400
    .line 1401
    .line 1402
    move-object/from16 p0, v0

    .line 1403
    .line 1404
    move-object/from16 v29, v3

    .line 1405
    .line 1406
    goto/16 :goto_11

    .line 1407
    .line 1408
    :cond_3b
    move-object v9, v11

    .line 1409
    sget-object v10, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 1410
    .line 1411
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v10

    .line 1415
    invoke-static {v7, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1416
    .line 1417
    .line 1418
    move-result v10

    .line 1419
    if-eqz v10, :cond_44

    .line 1420
    .line 1421
    const v1, 0x3cf2fbe4

    .line 1422
    .line 1423
    .line 1424
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 1425
    .line 1426
    .line 1427
    sget-object v1, LRb/n;->i:Lz0/E1;

    .line 1428
    .line 1429
    invoke-interface {v14, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 1430
    .line 1431
    .line 1432
    move-result-object v1

    .line 1433
    check-cast v1, LN8/q;

    .line 1434
    .line 1435
    invoke-interface {v1}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 1436
    .line 1437
    .line 1438
    move-result-object v1

    .line 1439
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v2

    .line 1443
    if-eqz v2, :cond_3c

    .line 1444
    .line 1445
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v2

    .line 1449
    if-eqz v2, :cond_3c

    .line 1450
    .line 1451
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 1452
    .line 1453
    .line 1454
    move-result v2

    .line 1455
    const/4 v13, 0x1

    .line 1456
    xor-int/2addr v2, v13

    .line 1457
    if-ne v2, v13, :cond_3c

    .line 1458
    .line 1459
    const/4 v2, 0x1

    .line 1460
    goto :goto_1d

    .line 1461
    :cond_3c
    move/from16 v2, v26

    .line 1462
    .line 1463
    :goto_1d
    iput-boolean v2, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 1464
    .line 1465
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1466
    .line 1467
    .line 1468
    move-result-object v2

    .line 1469
    if-eqz v2, :cond_3d

    .line 1470
    .line 1471
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialArtwork()Ljava/util/Map;

    .line 1472
    .line 1473
    .line 1474
    move-result-object v2

    .line 1475
    move-object v10, v2

    .line 1476
    goto :goto_1e

    .line 1477
    :cond_3d
    move-object/from16 v10, v22

    .line 1478
    .line 1479
    :goto_1e
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1480
    .line 1481
    .line 1482
    move-result-object v2

    .line 1483
    if-eqz v2, :cond_3e

    .line 1484
    .line 1485
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    .line 1486
    .line 1487
    .line 1488
    move-result-object v22

    .line 1489
    :cond_3e
    move-object/from16 v11, v22

    .line 1490
    .line 1491
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1492
    .line 1493
    .line 1494
    move-result-object v2

    .line 1495
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getDescription()Ljava/lang/String;

    .line 1496
    .line 1497
    .line 1498
    move-result-object v3

    .line 1499
    const v13, -0x2752b79a

    .line 1500
    .line 1501
    .line 1502
    invoke-interface {v14, v13}, Lz0/n;->P(I)V

    .line 1503
    .line 1504
    .line 1505
    invoke-interface {v14, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1506
    .line 1507
    .line 1508
    move-result v13

    .line 1509
    invoke-interface {v14, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1510
    .line 1511
    .line 1512
    move-result v15

    .line 1513
    or-int/2addr v13, v15

    .line 1514
    const/high16 v15, 0x70000

    .line 1515
    .line 1516
    and-int v15, p11, v15

    .line 1517
    .line 1518
    const/high16 v16, 0x30000

    .line 1519
    .line 1520
    xor-int v15, v15, v16

    .line 1521
    .line 1522
    move-object/from16 p0, v0

    .line 1523
    .line 1524
    const/high16 v0, 0x20000

    .line 1525
    .line 1526
    if-le v15, v0, :cond_3f

    .line 1527
    .line 1528
    invoke-interface {v14, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1529
    .line 1530
    .line 1531
    move-result v15

    .line 1532
    if-nez v15, :cond_40

    .line 1533
    .line 1534
    :cond_3f
    and-int v15, p11, v16

    .line 1535
    .line 1536
    if-ne v15, v0, :cond_41

    .line 1537
    .line 1538
    :cond_40
    const/16 v26, 0x1

    .line 1539
    .line 1540
    :cond_41
    or-int v0, v13, v26

    .line 1541
    .line 1542
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 1543
    .line 1544
    .line 1545
    move-result-object v13

    .line 1546
    if-nez v0, :cond_42

    .line 1547
    .line 1548
    if-ne v13, v8, :cond_43

    .line 1549
    .line 1550
    :cond_42
    new-instance v13, Lwa/q0;

    .line 1551
    .line 1552
    invoke-direct {v13, v1, v9, v6}, Lwa/q0;-><init>(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 1553
    .line 1554
    .line 1555
    invoke-interface {v14, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1556
    .line 1557
    .line 1558
    :cond_43
    check-cast v13, Loi/l;

    .line 1559
    .line 1560
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1561
    .line 1562
    .line 1563
    const/4 v15, 0x0

    .line 1564
    move-object v0, v7

    .line 1565
    move-object v7, v12

    .line 1566
    const/4 v12, 0x0

    .line 1567
    move-object v8, v3

    .line 1568
    move-object v1, v9

    .line 1569
    move-object v9, v2

    .line 1570
    invoke-static/range {v7 .. v15}, LVb/F0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lj7/a;Loi/l;Lz0/n;I)V

    .line 1571
    .line 1572
    .line 1573
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1574
    .line 1575
    .line 1576
    :goto_1f
    move-object/from16 v29, v0

    .line 1577
    .line 1578
    goto/16 :goto_11

    .line 1579
    .line 1580
    :cond_44
    move-object/from16 p0, v0

    .line 1581
    .line 1582
    move-object v0, v7

    .line 1583
    move-object v11, v9

    .line 1584
    move-object v7, v12

    .line 1585
    sget-object v9, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 1586
    .line 1587
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 1588
    .line 1589
    .line 1590
    move-result-object v9

    .line 1591
    invoke-static {v0, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1592
    .line 1593
    .line 1594
    move-result v9

    .line 1595
    const-string v10, "toUpperCase(...)"

    .line 1596
    .line 1597
    const-string v12, "getDefault(...)"

    .line 1598
    .line 1599
    if-eqz v9, :cond_46

    .line 1600
    .line 1601
    const v1, 0x3d04536e

    .line 1602
    .line 1603
    .line 1604
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 1605
    .line 1606
    .line 1607
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAssociatedMonth()Ljava/lang/Integer;

    .line 1608
    .line 1609
    .line 1610
    move-result-object v1

    .line 1611
    if-eqz v1, :cond_45

    .line 1612
    .line 1613
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 1614
    .line 1615
    .line 1616
    move-result v1

    .line 1617
    sget-object v2, Ljava/time/format/TextStyle;->FULL_STANDALONE:Ljava/time/format/TextStyle;

    .line 1618
    .line 1619
    invoke-static {v1, v2}, Lcom/apple/android/music/utils/i;->n(ILjava/time/format/TextStyle;)Ljava/lang/String;

    .line 1620
    .line 1621
    .line 1622
    move-result-object v1

    .line 1623
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 1624
    .line 1625
    .line 1626
    move-result-object v2

    .line 1627
    invoke-static {v2, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1628
    .line 1629
    .line 1630
    invoke-virtual {v1, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1631
    .line 1632
    .line 1633
    move-result-object v1

    .line 1634
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1635
    .line 1636
    .line 1637
    move-object v8, v1

    .line 1638
    goto :goto_20

    .line 1639
    :cond_45
    move-object/from16 v8, v22

    .line 1640
    .line 1641
    :goto_20
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1642
    .line 1643
    .line 1644
    move-result-object v9

    .line 1645
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1646
    .line 1647
    .line 1648
    move-result-object v10

    .line 1649
    invoke-static {v11}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1650
    .line 1651
    .line 1652
    move-result v14

    .line 1653
    const/16 v19, 0x0

    .line 1654
    .line 1655
    const/16 v21, 0x0

    .line 1656
    .line 1657
    const/4 v12, 0x0

    .line 1658
    const/4 v13, 0x0

    .line 1659
    move-object v1, v11

    .line 1660
    move-object v11, v15

    .line 1661
    const/4 v15, 0x0

    .line 1662
    const/16 v16, 0x0

    .line 1663
    .line 1664
    const/16 v17, 0x0

    .line 1665
    .line 1666
    const/16 v18, 0x0

    .line 1667
    .line 1668
    const/16 v22, 0x1f60

    .line 1669
    .line 1670
    move-object/from16 v20, p10

    .line 1671
    .line 1672
    invoke-static/range {v7 .. v22}, LVb/b;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;ZLj7/a;IZLa0/g;LVb/I;Lz1/X;ILz0/n;II)V

    .line 1673
    .line 1674
    .line 1675
    move-object/from16 v14, v20

    .line 1676
    .line 1677
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1678
    .line 1679
    .line 1680
    goto :goto_1f

    .line 1681
    :cond_46
    sget-object v9, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 1682
    .line 1683
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 1684
    .line 1685
    .line 1686
    move-result-object v9

    .line 1687
    invoke-static {v0, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1688
    .line 1689
    .line 1690
    move-result v9

    .line 1691
    if-eqz v9, :cond_49

    .line 1692
    .line 1693
    const v1, 0x3d0f0654

    .line 1694
    .line 1695
    .line 1696
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 1697
    .line 1698
    .line 1699
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAssociatedMonth()Ljava/lang/Integer;

    .line 1700
    .line 1701
    .line 1702
    move-result-object v1

    .line 1703
    if-eqz v1, :cond_47

    .line 1704
    .line 1705
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 1706
    .line 1707
    .line 1708
    move-result v1

    .line 1709
    sget-object v2, Ljava/time/format/TextStyle;->FULL_STANDALONE:Ljava/time/format/TextStyle;

    .line 1710
    .line 1711
    invoke-static {v1, v2}, Lcom/apple/android/music/utils/i;->n(ILjava/time/format/TextStyle;)Ljava/lang/String;

    .line 1712
    .line 1713
    .line 1714
    move-result-object v1

    .line 1715
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 1716
    .line 1717
    .line 1718
    move-result-object v2

    .line 1719
    invoke-static {v2, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1720
    .line 1721
    .line 1722
    invoke-virtual {v1, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1723
    .line 1724
    .line 1725
    move-result-object v1

    .line 1726
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1727
    .line 1728
    .line 1729
    move-object v8, v1

    .line 1730
    goto :goto_21

    .line 1731
    :cond_47
    move-object/from16 v8, v22

    .line 1732
    .line 1733
    :goto_21
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1734
    .line 1735
    .line 1736
    move-result-object v1

    .line 1737
    if-eqz v1, :cond_48

    .line 1738
    .line 1739
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 1740
    .line 1741
    .line 1742
    move-result-object v22

    .line 1743
    :cond_48
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1744
    .line 1745
    .line 1746
    move-result-object v10

    .line 1747
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1748
    .line 1749
    .line 1750
    move-result-object v13

    .line 1751
    invoke-static {v11}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1752
    .line 1753
    .line 1754
    move-result v20

    .line 1755
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1756
    .line 1757
    .line 1758
    move-result v18

    .line 1759
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1760
    .line 1761
    .line 1762
    move-result v19

    .line 1763
    const/16 v25, 0x0

    .line 1764
    .line 1765
    const/16 v27, 0x0

    .line 1766
    .line 1767
    const/4 v9, 0x0

    .line 1768
    const/4 v12, 0x0

    .line 1769
    const/4 v14, 0x0

    .line 1770
    const/16 v16, 0x0

    .line 1771
    .line 1772
    const/16 v17, 0x0

    .line 1773
    .line 1774
    const/16 v21, 0x0

    .line 1775
    .line 1776
    move-object v1, v11

    .line 1777
    move-object/from16 v11, v22

    .line 1778
    .line 1779
    const/16 v22, 0x0

    .line 1780
    .line 1781
    const/16 v23, 0x0

    .line 1782
    .line 1783
    const/16 v24, 0x0

    .line 1784
    .line 1785
    const/16 v28, 0x0

    .line 1786
    .line 1787
    const v29, 0x7c6a4

    .line 1788
    .line 1789
    .line 1790
    move-object/from16 v26, p10

    .line 1791
    .line 1792
    invoke-static/range {v7 .. v29}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 1793
    .line 1794
    .line 1795
    move-object/from16 v14, v26

    .line 1796
    .line 1797
    invoke-interface {v14}, Lz0/n;->J()V

    .line 1798
    .line 1799
    .line 1800
    goto/16 :goto_1f

    .line 1801
    .line 1802
    :cond_49
    move-object v9, v7

    .line 1803
    move-object v7, v11

    .line 1804
    sget-object v11, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 1805
    .line 1806
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 1807
    .line 1808
    .line 1809
    move-result-object v11

    .line 1810
    invoke-static {v0, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1811
    .line 1812
    .line 1813
    move-result v11

    .line 1814
    if-eqz v11, :cond_55

    .line 1815
    .line 1816
    const v11, 0x3d1d1be5

    .line 1817
    .line 1818
    .line 1819
    invoke-interface {v14, v11}, Lz0/n;->P(I)V

    .line 1820
    .line 1821
    .line 1822
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAssociatedMonth()Ljava/lang/Integer;

    .line 1823
    .line 1824
    .line 1825
    move-result-object v11

    .line 1826
    if-eqz v11, :cond_4a

    .line 1827
    .line 1828
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 1829
    .line 1830
    .line 1831
    move-result v11

    .line 1832
    sget-object v13, Ljava/time/format/TextStyle;->FULL_STANDALONE:Ljava/time/format/TextStyle;

    .line 1833
    .line 1834
    invoke-static {v11, v13}, Lcom/apple/android/music/utils/i;->n(ILjava/time/format/TextStyle;)Ljava/lang/String;

    .line 1835
    .line 1836
    .line 1837
    move-result-object v11

    .line 1838
    goto :goto_22

    .line 1839
    :cond_4a
    move-object/from16 v11, v22

    .line 1840
    .line 1841
    :goto_22
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1842
    .line 1843
    .line 1844
    move-result-object v13

    .line 1845
    if-eqz v13, :cond_4b

    .line 1846
    .line 1847
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 1848
    .line 1849
    .line 1850
    move-result-object v13

    .line 1851
    goto :goto_23

    .line 1852
    :cond_4b
    move-object/from16 v13, v22

    .line 1853
    .line 1854
    :goto_23
    move-object/from16 v30, v5

    .line 1855
    .line 1856
    if-eqz v11, :cond_4c

    .line 1857
    .line 1858
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 1859
    .line 1860
    .line 1861
    move-result-object v5

    .line 1862
    invoke-static {v5, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1863
    .line 1864
    .line 1865
    invoke-virtual {v11, v5}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1866
    .line 1867
    .line 1868
    move-result-object v5

    .line 1869
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1870
    .line 1871
    .line 1872
    move-object/from16 v22, v5

    .line 1873
    .line 1874
    :cond_4c
    move-object v12, v9

    .line 1875
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1876
    .line 1877
    .line 1878
    move-result-object v9

    .line 1879
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1880
    .line 1881
    .line 1882
    move-result-object v10

    .line 1883
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1884
    .line 1885
    .line 1886
    move-result-object v5

    .line 1887
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1888
    .line 1889
    .line 1890
    move-result v19

    .line 1891
    move-object/from16 v11, v22

    .line 1892
    .line 1893
    invoke-static {v7}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1894
    .line 1895
    .line 1896
    move-result v22

    .line 1897
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1898
    .line 1899
    .line 1900
    move-result v20

    .line 1901
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 1902
    .line 1903
    .line 1904
    move-result-object v16

    .line 1905
    invoke-virtual/range {v16 .. v16}, Llb/a;->f()Lmb/a;

    .line 1906
    .line 1907
    .line 1908
    move-result-object v16

    .line 1909
    move-object/from16 p4, v5

    .line 1910
    .line 1911
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 1912
    .line 1913
    invoke-interface {v14, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 1914
    .line 1915
    .line 1916
    move-result-object v5

    .line 1917
    check-cast v5, Landroid/content/Context;

    .line 1918
    .line 1919
    move-object/from16 v6, v16

    .line 1920
    .line 1921
    check-cast v6, Lmb/b;

    .line 1922
    .line 1923
    invoke-virtual {v6, v5}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 1924
    .line 1925
    .line 1926
    move-result v5

    .line 1927
    const/4 v6, 0x1

    .line 1928
    xor-int/2addr v5, v6

    .line 1929
    invoke-static {v7, v5}, Lq8/G0;->F(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Z

    .line 1930
    .line 1931
    .line 1932
    move-result v21

    .line 1933
    const v5, -0x27511469

    .line 1934
    .line 1935
    .line 1936
    invoke-interface {v14, v5}, Lz0/n;->P(I)V

    .line 1937
    .line 1938
    .line 1939
    and-int v5, p11, v24

    .line 1940
    .line 1941
    xor-int v5, v5, v25

    .line 1942
    .line 1943
    const/high16 v6, 0x800000

    .line 1944
    .line 1945
    if-le v5, v6, :cond_4d

    .line 1946
    .line 1947
    invoke-interface {v14, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1948
    .line 1949
    .line 1950
    move-result v5

    .line 1951
    if-nez v5, :cond_4e

    .line 1952
    .line 1953
    :cond_4d
    and-int v5, p11, v25

    .line 1954
    .line 1955
    if-ne v5, v6, :cond_4f

    .line 1956
    .line 1957
    :cond_4e
    const/4 v5, 0x1

    .line 1958
    :goto_24
    const/16 v6, 0x20

    .line 1959
    .line 1960
    goto :goto_25

    .line 1961
    :cond_4f
    move/from16 v5, v26

    .line 1962
    .line 1963
    goto :goto_24

    .line 1964
    :goto_25
    if-le v3, v6, :cond_50

    .line 1965
    .line 1966
    invoke-interface {v14, v4}, Lz0/n;->e(I)Z

    .line 1967
    .line 1968
    .line 1969
    move-result v3

    .line 1970
    if-nez v3, :cond_51

    .line 1971
    .line 1972
    :cond_50
    and-int/lit8 v3, p11, 0x30

    .line 1973
    .line 1974
    if-ne v3, v6, :cond_52

    .line 1975
    .line 1976
    :cond_51
    const/16 v26, 0x1

    .line 1977
    .line 1978
    :cond_52
    or-int v3, v5, v26

    .line 1979
    .line 1980
    invoke-interface {v14, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1981
    .line 1982
    .line 1983
    move-result v5

    .line 1984
    or-int/2addr v3, v5

    .line 1985
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 1986
    .line 1987
    .line 1988
    move-result-object v5

    .line 1989
    if-nez v3, :cond_53

    .line 1990
    .line 1991
    if-ne v5, v8, :cond_54

    .line 1992
    .line 1993
    :cond_53
    new-instance v5, Lwa/r0;

    .line 1994
    .line 1995
    invoke-direct {v5, v4, v1, v2}, Lwa/r0;-><init>(ILjava/util/List;Loi/p;)V

    .line 1996
    .line 1997
    .line 1998
    invoke-interface {v14, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1999
    .line 2000
    .line 2001
    :cond_54
    move-object/from16 v23, v5

    .line 2002
    .line 2003
    check-cast v23, Loi/a;

    .line 2004
    .line 2005
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2006
    .line 2007
    .line 2008
    shr-int/lit8 v1, p11, 0x9

    .line 2009
    .line 2010
    and-int/lit8 v27, v1, 0x70

    .line 2011
    .line 2012
    const/16 v24, 0x0

    .line 2013
    .line 2014
    const/16 v26, 0x0

    .line 2015
    .line 2016
    move-object v1, v7

    .line 2017
    move-object v7, v12

    .line 2018
    const/4 v12, 0x0

    .line 2019
    move-object v8, v11

    .line 2020
    move-object v11, v13

    .line 2021
    const/4 v13, 0x0

    .line 2022
    const/16 v16, 0x0

    .line 2023
    .line 2024
    const/16 v17, 0x0

    .line 2025
    .line 2026
    const v28, 0x60660

    .line 2027
    .line 2028
    .line 2029
    move/from16 v18, p5

    .line 2030
    .line 2031
    move-object v5, v1

    .line 2032
    move-object/from16 v25, v14

    .line 2033
    .line 2034
    move-object/from16 v14, p4

    .line 2035
    .line 2036
    invoke-static/range {v7 .. v28}, LVb/J0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLj7/a;ZZZZILoi/a;LSb/W4;Lz0/n;III)V

    .line 2037
    .line 2038
    .line 2039
    move-object/from16 v14, v25

    .line 2040
    .line 2041
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2042
    .line 2043
    .line 2044
    :goto_26
    move-object/from16 v29, v0

    .line 2045
    .line 2046
    goto/16 :goto_35

    .line 2047
    .line 2048
    :cond_55
    move-object/from16 v30, v5

    .line 2049
    .line 2050
    move-object v5, v7

    .line 2051
    const v1, 0x3d308ec9

    .line 2052
    .line 2053
    .line 2054
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 2055
    .line 2056
    .line 2057
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2058
    .line 2059
    .line 2060
    goto :goto_26

    .line 2061
    :goto_27
    const v1, 0x3c931729

    .line 2062
    .line 2063
    .line 2064
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 2065
    .line 2066
    .line 2067
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 2068
    .line 2069
    .line 2070
    move-result-object v1

    .line 2071
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2072
    .line 2073
    .line 2074
    move-result v1

    .line 2075
    if-eqz v1, :cond_57

    .line 2076
    .line 2077
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2078
    .line 2079
    .line 2080
    move-result-object v1

    .line 2081
    if-eqz v1, :cond_56

    .line 2082
    .line 2083
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 2084
    .line 2085
    .line 2086
    move-result-object v1

    .line 2087
    :goto_28
    move-object v11, v1

    .line 2088
    goto :goto_29

    .line 2089
    :cond_56
    move-object/from16 v11, v22

    .line 2090
    .line 2091
    goto :goto_29

    .line 2092
    :cond_57
    sget-object v1, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLIST_PERIOD_SUMMARIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 2093
    .line 2094
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 2095
    .line 2096
    .line 2097
    move-result-object v1

    .line 2098
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2099
    .line 2100
    .line 2101
    move-result v1

    .line 2102
    if-eqz v1, :cond_56

    .line 2103
    .line 2104
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2105
    .line 2106
    .line 2107
    move-result-object v1

    .line 2108
    if-eqz v1, :cond_56

    .line 2109
    .line 2110
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCuratorName()Ljava/lang/String;

    .line 2111
    .line 2112
    .line 2113
    move-result-object v1

    .line 2114
    goto :goto_28

    .line 2115
    :goto_29
    invoke-virtual/range {v30 .. v30}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2116
    .line 2117
    .line 2118
    move-result-object v1

    .line 2119
    if-eqz v1, :cond_58

    .line 2120
    .line 2121
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getListenTimeInMinutes()Ljava/lang/Integer;

    .line 2122
    .line 2123
    .line 2124
    move-result-object v1

    .line 2125
    goto :goto_2a

    .line 2126
    :cond_58
    move-object/from16 v1, v22

    .line 2127
    .line 2128
    :goto_2a
    const v2, -0x2755ef1b

    .line 2129
    .line 2130
    .line 2131
    invoke-interface {v14, v2}, Lz0/n;->P(I)V

    .line 2132
    .line 2133
    .line 2134
    if-nez v1, :cond_59

    .line 2135
    .line 2136
    move-object/from16 v12, v22

    .line 2137
    .line 2138
    goto :goto_2b

    .line 2139
    :cond_59
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 2140
    .line 2141
    .line 2142
    move-result v1

    .line 2143
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2144
    .line 2145
    .line 2146
    move-result-object v2

    .line 2147
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 2148
    .line 2149
    .line 2150
    move-result-object v2

    .line 2151
    const v3, 0x7f120013

    .line 2152
    .line 2153
    .line 2154
    invoke-static {v3, v1, v2, v14}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 2155
    .line 2156
    .line 2157
    move-result-object v1

    .line 2158
    move-object v12, v1

    .line 2159
    :goto_2b
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2160
    .line 2161
    .line 2162
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 2163
    .line 2164
    .line 2165
    move-result-object v1

    .line 2166
    if-nez v1, :cond_5c

    .line 2167
    .line 2168
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 2169
    .line 2170
    .line 2171
    move-result-object v1

    .line 2172
    if-nez v1, :cond_5a

    .line 2173
    .line 2174
    goto :goto_2c

    .line 2175
    :cond_5a
    const v1, 0x3ca66cde

    .line 2176
    .line 2177
    .line 2178
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 2179
    .line 2180
    .line 2181
    const v1, -0x27556c71

    .line 2182
    .line 2183
    .line 2184
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 2185
    .line 2186
    .line 2187
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 2188
    .line 2189
    .line 2190
    move-result-object v1

    .line 2191
    if-ne v1, v8, :cond_5b

    .line 2192
    .line 2193
    invoke-static/range {v22 .. v22}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 2194
    .line 2195
    .line 2196
    move-result-object v1

    .line 2197
    invoke-interface {v14, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 2198
    .line 2199
    .line 2200
    :cond_5b
    check-cast v1, Lz0/t0;

    .line 2201
    .line 2202
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2203
    .line 2204
    .line 2205
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 2206
    .line 2207
    invoke-interface {v14, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 2208
    .line 2209
    .line 2210
    move-result-object v2

    .line 2211
    check-cast v2, Landroid/content/Context;

    .line 2212
    .line 2213
    const/16 v3, 0x6c00

    .line 2214
    .line 2215
    invoke-static {v2, v5, v1, v14, v3}, Lcom/apple/android/music/common/coil/ImageUtilKt;->b(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Lz0/n;I)V

    .line 2216
    .line 2217
    .line 2218
    const/4 v13, 0x1

    .line 2219
    add-int/lit8 v2, v4, 0x1

    .line 2220
    .line 2221
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 2222
    .line 2223
    .line 2224
    move-result-object v10

    .line 2225
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 2226
    .line 2227
    .line 2228
    move-result-object v1

    .line 2229
    check-cast v1, Landroid/graphics/Bitmap;

    .line 2230
    .line 2231
    invoke-static {v5}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 2232
    .line 2233
    .line 2234
    move-result v20

    .line 2235
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 2236
    .line 2237
    .line 2238
    move-result v18

    .line 2239
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 2240
    .line 2241
    .line 2242
    move-result v19

    .line 2243
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2244
    .line 2245
    .line 2246
    move-result-object v9

    .line 2247
    const/16 v25, 0x0

    .line 2248
    .line 2249
    const/16 v27, 0x0

    .line 2250
    .line 2251
    const/4 v8, 0x0

    .line 2252
    const/4 v13, 0x0

    .line 2253
    const/16 v16, 0x0

    .line 2254
    .line 2255
    const/16 v17, 0x0

    .line 2256
    .line 2257
    const/16 v21, 0x0

    .line 2258
    .line 2259
    const/16 v22, 0x0

    .line 2260
    .line 2261
    const/16 v23, 0x0

    .line 2262
    .line 2263
    const/16 v24, 0x0

    .line 2264
    .line 2265
    const/16 v28, 0x0

    .line 2266
    .line 2267
    const v29, 0x7c642

    .line 2268
    .line 2269
    .line 2270
    move-object/from16 v26, v14

    .line 2271
    .line 2272
    move-object v14, v1

    .line 2273
    invoke-static/range {v7 .. v29}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 2274
    .line 2275
    .line 2276
    move-object/from16 v14, v26

    .line 2277
    .line 2278
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2279
    .line 2280
    .line 2281
    goto :goto_2d

    .line 2282
    :cond_5c
    :goto_2c
    const v1, 0x3c9b9012

    .line 2283
    .line 2284
    .line 2285
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 2286
    .line 2287
    .line 2288
    const/4 v13, 0x1

    .line 2289
    add-int/lit8 v1, v4, 0x1

    .line 2290
    .line 2291
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 2292
    .line 2293
    .line 2294
    move-result-object v10

    .line 2295
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 2296
    .line 2297
    .line 2298
    move-result-object v13

    .line 2299
    invoke-static {v5}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 2300
    .line 2301
    .line 2302
    move-result v20

    .line 2303
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 2304
    .line 2305
    .line 2306
    move-result v18

    .line 2307
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 2308
    .line 2309
    .line 2310
    move-result v19

    .line 2311
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2312
    .line 2313
    .line 2314
    move-result-object v9

    .line 2315
    const/16 v25, 0x0

    .line 2316
    .line 2317
    const/16 v27, 0x0

    .line 2318
    .line 2319
    const/4 v8, 0x0

    .line 2320
    const/4 v14, 0x0

    .line 2321
    const/16 v16, 0x0

    .line 2322
    .line 2323
    const/16 v17, 0x0

    .line 2324
    .line 2325
    const/16 v21, 0x0

    .line 2326
    .line 2327
    const/16 v22, 0x0

    .line 2328
    .line 2329
    const/16 v23, 0x0

    .line 2330
    .line 2331
    const/16 v24, 0x0

    .line 2332
    .line 2333
    const/16 v28, 0x0

    .line 2334
    .line 2335
    const v29, 0x7c682

    .line 2336
    .line 2337
    .line 2338
    move-object/from16 v26, p10

    .line 2339
    .line 2340
    invoke-static/range {v7 .. v29}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 2341
    .line 2342
    .line 2343
    move-object/from16 v14, v26

    .line 2344
    .line 2345
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2346
    .line 2347
    .line 2348
    :goto_2d
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2349
    .line 2350
    .line 2351
    goto/16 :goto_26

    .line 2352
    .line 2353
    :goto_2e
    const v6, 0x3c541a32

    .line 2354
    .line 2355
    .line 2356
    invoke-interface {v14, v6}, Lz0/n;->P(I)V

    .line 2357
    .line 2358
    .line 2359
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2360
    .line 2361
    .line 2362
    move-result-object v6

    .line 2363
    if-eqz v6, :cond_5d

    .line 2364
    .line 2365
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 2366
    .line 2367
    .line 2368
    move-result-object v6

    .line 2369
    move-object v11, v6

    .line 2370
    goto :goto_2f

    .line 2371
    :cond_5d
    move-object/from16 v11, v22

    .line 2372
    .line 2373
    :goto_2f
    invoke-virtual/range {v30 .. v30}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2374
    .line 2375
    .line 2376
    move-result-object v6

    .line 2377
    if-eqz v6, :cond_5e

    .line 2378
    .line 2379
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayCount()Ljava/lang/Integer;

    .line 2380
    .line 2381
    .line 2382
    move-result-object v6

    .line 2383
    goto :goto_30

    .line 2384
    :cond_5e
    move-object/from16 v6, v22

    .line 2385
    .line 2386
    :goto_30
    const v9, -0x27581404

    .line 2387
    .line 2388
    .line 2389
    invoke-interface {v14, v9}, Lz0/n;->P(I)V

    .line 2390
    .line 2391
    .line 2392
    if-nez v6, :cond_5f

    .line 2393
    .line 2394
    :goto_31
    move-object/from16 v12, v22

    .line 2395
    .line 2396
    goto :goto_32

    .line 2397
    :cond_5f
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 2398
    .line 2399
    .line 2400
    move-result v6

    .line 2401
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2402
    .line 2403
    .line 2404
    move-result-object v9

    .line 2405
    filled-new-array {v9}, [Ljava/lang/Object;

    .line 2406
    .line 2407
    .line 2408
    move-result-object v9

    .line 2409
    const v10, 0x7f12001f

    .line 2410
    .line 2411
    .line 2412
    invoke-static {v10, v6, v9, v14}, LO1/q;->q(II[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 2413
    .line 2414
    .line 2415
    move-result-object v22

    .line 2416
    goto :goto_31

    .line 2417
    :goto_32
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2418
    .line 2419
    .line 2420
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 2421
    .line 2422
    .line 2423
    move-result-object v9

    .line 2424
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 2425
    .line 2426
    .line 2427
    move-result-object v10

    .line 2428
    const/4 v13, 0x1

    .line 2429
    add-int/lit8 v6, v4, 0x1

    .line 2430
    .line 2431
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 2432
    .line 2433
    .line 2434
    move-result-object v13

    .line 2435
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 2436
    .line 2437
    .line 2438
    move-result v19

    .line 2439
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 2440
    .line 2441
    .line 2442
    move-result v20

    .line 2443
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2444
    .line 2445
    .line 2446
    move-result-object v16

    .line 2447
    invoke-virtual/range {v16 .. v16}, Llb/a;->f()Lmb/a;

    .line 2448
    .line 2449
    .line 2450
    move-result-object v16

    .line 2451
    move-object/from16 v29, v0

    .line 2452
    .line 2453
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 2454
    .line 2455
    invoke-interface {v14, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 2456
    .line 2457
    .line 2458
    move-result-object v0

    .line 2459
    check-cast v0, Landroid/content/Context;

    .line 2460
    .line 2461
    move/from16 p4, v6

    .line 2462
    .line 2463
    move-object/from16 v6, v16

    .line 2464
    .line 2465
    check-cast v6, Lmb/b;

    .line 2466
    .line 2467
    invoke-virtual {v6, v0}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 2468
    .line 2469
    .line 2470
    move-result v0

    .line 2471
    const/4 v6, 0x1

    .line 2472
    xor-int/2addr v0, v6

    .line 2473
    invoke-static {v5, v0}, Lq8/G0;->F(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Z

    .line 2474
    .line 2475
    .line 2476
    move-result v21

    .line 2477
    invoke-static {v5}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 2478
    .line 2479
    .line 2480
    move-result v22

    .line 2481
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2482
    .line 2483
    .line 2484
    move-result-object v0

    .line 2485
    const v6, -0x275797e9

    .line 2486
    .line 2487
    .line 2488
    invoke-interface {v14, v6}, Lz0/n;->P(I)V

    .line 2489
    .line 2490
    .line 2491
    and-int v6, p11, v24

    .line 2492
    .line 2493
    xor-int v6, v6, v25

    .line 2494
    .line 2495
    move-object/from16 p4, v0

    .line 2496
    .line 2497
    const/high16 v0, 0x800000

    .line 2498
    .line 2499
    if-le v6, v0, :cond_60

    .line 2500
    .line 2501
    invoke-interface {v14, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 2502
    .line 2503
    .line 2504
    move-result v6

    .line 2505
    if-nez v6, :cond_61

    .line 2506
    .line 2507
    :cond_60
    and-int v6, p11, v25

    .line 2508
    .line 2509
    if-ne v6, v0, :cond_62

    .line 2510
    .line 2511
    :cond_61
    const/4 v0, 0x1

    .line 2512
    :goto_33
    const/16 v6, 0x20

    .line 2513
    .line 2514
    goto :goto_34

    .line 2515
    :cond_62
    move/from16 v0, v26

    .line 2516
    .line 2517
    goto :goto_33

    .line 2518
    :goto_34
    if-le v3, v6, :cond_63

    .line 2519
    .line 2520
    invoke-interface {v14, v4}, Lz0/n;->e(I)Z

    .line 2521
    .line 2522
    .line 2523
    move-result v3

    .line 2524
    if-nez v3, :cond_64

    .line 2525
    .line 2526
    :cond_63
    and-int/lit8 v3, p11, 0x30

    .line 2527
    .line 2528
    if-ne v3, v6, :cond_65

    .line 2529
    .line 2530
    :cond_64
    const/16 v26, 0x1

    .line 2531
    .line 2532
    :cond_65
    or-int v0, v0, v26

    .line 2533
    .line 2534
    invoke-interface {v14, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 2535
    .line 2536
    .line 2537
    move-result v3

    .line 2538
    or-int/2addr v0, v3

    .line 2539
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 2540
    .line 2541
    .line 2542
    move-result-object v3

    .line 2543
    if-nez v0, :cond_66

    .line 2544
    .line 2545
    if-ne v3, v8, :cond_67

    .line 2546
    .line 2547
    :cond_66
    new-instance v3, Lwa/p0;

    .line 2548
    .line 2549
    invoke-direct {v3, v4, v1, v2}, Lwa/p0;-><init>(ILjava/util/List;Loi/p;)V

    .line 2550
    .line 2551
    .line 2552
    invoke-interface {v14, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 2553
    .line 2554
    .line 2555
    :cond_67
    move-object/from16 v23, v3

    .line 2556
    .line 2557
    check-cast v23, Loi/a;

    .line 2558
    .line 2559
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2560
    .line 2561
    .line 2562
    shr-int/lit8 v0, p11, 0x9

    .line 2563
    .line 2564
    and-int/lit8 v27, v0, 0x70

    .line 2565
    .line 2566
    const/16 v24, 0x0

    .line 2567
    .line 2568
    const/16 v26, 0x0

    .line 2569
    .line 2570
    const/4 v8, 0x0

    .line 2571
    const/16 v16, 0x0

    .line 2572
    .line 2573
    const/16 v17, 0x0

    .line 2574
    .line 2575
    const v28, 0x60602

    .line 2576
    .line 2577
    .line 2578
    move/from16 v18, p5

    .line 2579
    .line 2580
    move-object/from16 v25, v14

    .line 2581
    .line 2582
    move-object v14, v13

    .line 2583
    move-object/from16 v13, p4

    .line 2584
    .line 2585
    invoke-static/range {v7 .. v28}, LVb/J0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLj7/a;ZZZZILoi/a;LSb/W4;Lz0/n;III)V

    .line 2586
    .line 2587
    .line 2588
    move-object/from16 v14, v25

    .line 2589
    .line 2590
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2591
    .line 2592
    .line 2593
    :goto_35
    if-eqz v29, :cond_68

    .line 2594
    .line 2595
    sget-object v0, LRb/n;->i:Lz0/E1;

    .line 2596
    .line 2597
    invoke-interface {v14, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 2598
    .line 2599
    .line 2600
    move-result-object v0

    .line 2601
    check-cast v0, LN8/q;

    .line 2602
    .line 2603
    invoke-interface {v0}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 2604
    .line 2605
    .line 2606
    move-result-object v6

    .line 2607
    invoke-virtual/range {v30 .. v30}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 2608
    .line 2609
    .line 2610
    move-result-object v8

    .line 2611
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2612
    .line 2613
    .line 2614
    move-result-object v9

    .line 2615
    new-instance v0, Lwa/s0$a;

    .line 2616
    .line 2617
    const/4 v7, 0x0

    .line 2618
    move-object/from16 v3, p0

    .line 2619
    .line 2620
    move-object v1, v5

    .line 2621
    move-object/from16 v2, v29

    .line 2622
    .line 2623
    move-object/from16 v5, p6

    .line 2624
    .line 2625
    invoke-direct/range {v0 .. v7}, Lwa/s0$a;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lkotlin/jvm/internal/B;ILjava/lang/String;LN8/d;Lkotlin/coroutines/Continuation;)V

    .line 2626
    .line 2627
    .line 2628
    invoke-static {v8, v9, v0, v14}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 2629
    .line 2630
    .line 2631
    :cond_68
    invoke-interface {v14}, Lz0/n;->J()V

    .line 2632
    .line 2633
    .line 2634
    return-void
.end method
