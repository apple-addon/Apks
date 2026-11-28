.class public Lla/t1;
.super LZb/f;
.source "MusicApp"


# instance fields
.field public final a:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lla/t1;->a:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
    .locals 27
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
    move/from16 v2, p2

    .line 2
    .line 3
    move-object/from16 v6, p3

    .line 4
    .line 5
    move-object/from16 v7, p4

    .line 6
    .line 7
    move-object/from16 v8, p7

    .line 8
    .line 9
    move-object/from16 v9, p8

    .line 10
    .line 11
    move-object/from16 v11, p10

    .line 12
    .line 13
    const-string v0, "modifier"

    .line 14
    .line 15
    move-object/from16 v12, p1

    .line 16
    .line 17
    invoke-static {v12, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "entities"

    .line 21
    .line 22
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "gridType"

    .line 26
    .line 27
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "onClicked"

    .line 31
    .line 32
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "onLongClicked"

    .line 36
    .line 37
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const v0, 0x3b418dc7

    .line 41
    .line 42
    .line 43
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    move-object v1, v0

    .line 51
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    sget-object v0, Lp1/o0;->l:Lz0/E1;

    .line 54
    .line 55
    invoke-interface {v11, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    move-object v13, v0

    .line 60
    check-cast v13, Ld1/a;

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v14

    .line 66
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->CONCERTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v14, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_1

    .line 77
    .line 78
    instance-of v0, v1, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 79
    .line 80
    if-eqz v0, :cond_0

    .line 81
    .line 82
    move-object v0, v1

    .line 83
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Concert;->getStartLocalDateTime()Ljava/time/LocalDateTime;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-eqz v0, :cond_0

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    const/4 v0, 0x0

    .line 93
    goto :goto_1

    .line 94
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 95
    :goto_1
    const v3, 0x62c6476f

    .line 96
    .line 97
    .line 98
    invoke-interface {v11, v3}, Lz0/n;->P(I)V

    .line 99
    .line 100
    .line 101
    if-eqz v0, :cond_2

    .line 102
    .line 103
    and-int/lit8 v0, p11, 0x70

    .line 104
    .line 105
    shr-int/lit8 v3, p11, 0x9

    .line 106
    .line 107
    and-int/lit16 v3, v3, 0x380

    .line 108
    .line 109
    or-int/2addr v0, v3

    .line 110
    shr-int/lit8 v3, p11, 0x12

    .line 111
    .line 112
    and-int/lit16 v3, v3, 0x1c00

    .line 113
    .line 114
    or-int v5, v0, v3

    .line 115
    .line 116
    move-object/from16 v0, p0

    .line 117
    .line 118
    move-object/from16 v3, p6

    .line 119
    .line 120
    move-object v4, v11

    .line 121
    invoke-virtual/range {v0 .. v5}, Lla/t1;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;Lz0/n;I)V

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_2
    move-object/from16 v0, p0

    .line 126
    .line 127
    :goto_2
    invoke-interface {v11}, Lz0/n;->J()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    const/16 v18, 0x0

    .line 135
    .line 136
    if-eqz v3, :cond_3

    .line 137
    .line 138
    invoke-static {v3}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    invoke-static {v3}, LF3/m;->c(I)J

    .line 143
    .line 144
    .line 145
    move-result-wide v3

    .line 146
    new-instance v5, LV0/y;

    .line 147
    .line 148
    invoke-direct {v5, v3, v4}, LV0/y;-><init>(J)V

    .line 149
    .line 150
    .line 151
    move-object/from16 v19, v5

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_3
    move-object/from16 v19, v18

    .line 155
    .line 156
    :goto_3
    const v3, 0x62c6a72d

    .line 157
    .line 158
    .line 159
    invoke-interface {v11, v3}, Lz0/n;->P(I)V

    .line 160
    .line 161
    .line 162
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 167
    .line 168
    if-ne v3, v4, :cond_4

    .line 169
    .line 170
    invoke-static {v11}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    :cond_4
    move-object/from16 v16, v3

    .line 175
    .line 176
    check-cast v16, LQ/k;

    .line 177
    .line 178
    invoke-interface {v11}, Lz0/n;->J()V

    .line 179
    .line 180
    .line 181
    const v3, 0x62c68f43

    .line 182
    .line 183
    .line 184
    invoke-interface {v11, v3}, Lz0/n;->P(I)V

    .line 185
    .line 186
    .line 187
    invoke-interface {v11, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    const/high16 v20, 0x1c00000

    .line 192
    .line 193
    and-int v5, p11, v20

    .line 194
    .line 195
    const/high16 v21, 0xc00000

    .line 196
    .line 197
    xor-int v5, v5, v21

    .line 198
    .line 199
    const/16 v22, 0x1

    .line 200
    .line 201
    const/high16 v10, 0x800000

    .line 202
    .line 203
    if-le v5, v10, :cond_5

    .line 204
    .line 205
    invoke-interface {v11, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v17

    .line 209
    if-nez v17, :cond_6

    .line 210
    .line 211
    :cond_5
    and-int v15, p11, v21

    .line 212
    .line 213
    if-ne v15, v10, :cond_7

    .line 214
    .line 215
    :cond_6
    move/from16 v15, v22

    .line 216
    .line 217
    goto :goto_4

    .line 218
    :cond_7
    const/4 v15, 0x0

    .line 219
    :goto_4
    or-int/2addr v3, v15

    .line 220
    and-int/lit8 v15, p11, 0x70

    .line 221
    .line 222
    xor-int/lit8 v15, v15, 0x30

    .line 223
    .line 224
    const/16 v10, 0x20

    .line 225
    .line 226
    if-le v15, v10, :cond_8

    .line 227
    .line 228
    invoke-interface {v11, v2}, Lz0/n;->e(I)Z

    .line 229
    .line 230
    .line 231
    move-result v23

    .line 232
    if-nez v23, :cond_9

    .line 233
    .line 234
    :cond_8
    move-object/from16 v23, v1

    .line 235
    .line 236
    goto :goto_5

    .line 237
    :cond_9
    move-object/from16 v23, v1

    .line 238
    .line 239
    goto :goto_6

    .line 240
    :goto_5
    and-int/lit8 v1, p11, 0x30

    .line 241
    .line 242
    if-ne v1, v10, :cond_a

    .line 243
    .line 244
    :goto_6
    move/from16 v1, v22

    .line 245
    .line 246
    goto :goto_7

    .line 247
    :cond_a
    const/4 v1, 0x0

    .line 248
    :goto_7
    or-int/2addr v1, v3

    .line 249
    invoke-interface {v11, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v3

    .line 253
    or-int/2addr v1, v3

    .line 254
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    if-nez v1, :cond_b

    .line 259
    .line 260
    if-ne v3, v4, :cond_c

    .line 261
    .line 262
    :cond_b
    new-instance v3, LUa/E;

    .line 263
    .line 264
    invoke-direct {v3, v13, v9, v2, v6}, LUa/E;-><init>(Ld1/a;Loi/p;ILjava/util/List;)V

    .line 265
    .line 266
    .line 267
    invoke-interface {v11, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    :cond_c
    move-object v13, v3

    .line 271
    check-cast v13, Loi/a;

    .line 272
    .line 273
    invoke-interface {v11}, Lz0/n;->J()V

    .line 274
    .line 275
    .line 276
    const v1, 0x62c67746

    .line 277
    .line 278
    .line 279
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 280
    .line 281
    .line 282
    invoke-interface {v11, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    const/high16 v3, 0x380000

    .line 287
    .line 288
    and-int v3, p11, v3

    .line 289
    .line 290
    const/high16 v24, 0x180000

    .line 291
    .line 292
    xor-int v3, v3, v24

    .line 293
    .line 294
    const/high16 v10, 0x100000

    .line 295
    .line 296
    if-le v3, v10, :cond_d

    .line 297
    .line 298
    invoke-interface {v11, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    if-nez v3, :cond_e

    .line 303
    .line 304
    :cond_d
    and-int v3, p11, v24

    .line 305
    .line 306
    if-ne v3, v10, :cond_f

    .line 307
    .line 308
    :cond_e
    move/from16 v3, v22

    .line 309
    .line 310
    goto :goto_8

    .line 311
    :cond_f
    const/4 v3, 0x0

    .line 312
    :goto_8
    or-int/2addr v1, v3

    .line 313
    const/16 v3, 0x20

    .line 314
    .line 315
    if-le v15, v3, :cond_10

    .line 316
    .line 317
    invoke-interface {v11, v2}, Lz0/n;->e(I)Z

    .line 318
    .line 319
    .line 320
    move-result v10

    .line 321
    if-nez v10, :cond_11

    .line 322
    .line 323
    :cond_10
    and-int/lit8 v10, p11, 0x30

    .line 324
    .line 325
    if-ne v10, v3, :cond_12

    .line 326
    .line 327
    :cond_11
    move/from16 v3, v22

    .line 328
    .line 329
    goto :goto_9

    .line 330
    :cond_12
    const/4 v3, 0x0

    .line 331
    :goto_9
    or-int/2addr v1, v3

    .line 332
    invoke-interface {v11, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v3

    .line 336
    or-int/2addr v1, v3

    .line 337
    const/high16 v3, 0x70000000

    .line 338
    .line 339
    and-int v3, p11, v3

    .line 340
    .line 341
    const/high16 v10, 0x30000000

    .line 342
    .line 343
    xor-int/2addr v3, v10

    .line 344
    move/from16 v25, v10

    .line 345
    .line 346
    const/high16 v10, 0x20000000

    .line 347
    .line 348
    if-le v3, v10, :cond_13

    .line 349
    .line 350
    invoke-interface {v11, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v3

    .line 354
    if-nez v3, :cond_14

    .line 355
    .line 356
    :cond_13
    and-int v3, p11, v25

    .line 357
    .line 358
    if-ne v3, v10, :cond_15

    .line 359
    .line 360
    :cond_14
    move/from16 v3, v22

    .line 361
    .line 362
    goto :goto_a

    .line 363
    :cond_15
    const/4 v3, 0x0

    .line 364
    :goto_a
    or-int/2addr v1, v3

    .line 365
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    if-nez v1, :cond_17

    .line 370
    .line 371
    if-ne v3, v4, :cond_16

    .line 372
    .line 373
    goto :goto_b

    .line 374
    :cond_16
    move-object v0, v3

    .line 375
    move-object v8, v4

    .line 376
    move v10, v5

    .line 377
    move-object v3, v6

    .line 378
    move-object v1, v14

    .line 379
    move-object/from16 v6, v23

    .line 380
    .line 381
    goto :goto_c

    .line 382
    :cond_17
    :goto_b
    new-instance v0, Lla/o1;

    .line 383
    .line 384
    move v3, v2

    .line 385
    move v10, v5

    .line 386
    move-object v2, v8

    .line 387
    move-object v1, v14

    .line 388
    move-object/from16 v5, p0

    .line 389
    .line 390
    move-object v8, v4

    .line 391
    move-object v4, v6

    .line 392
    move-object/from16 v6, v23

    .line 393
    .line 394
    invoke-direct/range {v0 .. v5}, Lla/o1;-><init>(Ljava/lang/String;Loi/q;ILjava/util/List;Lla/t1;)V

    .line 395
    .line 396
    .line 397
    move v2, v3

    .line 398
    move-object v3, v4

    .line 399
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 400
    .line 401
    .line 402
    :goto_c
    check-cast v0, Loi/a;

    .line 403
    .line 404
    invoke-interface {v11}, Lz0/n;->J()V

    .line 405
    .line 406
    .line 407
    move v4, v15

    .line 408
    move-object v15, v13

    .line 409
    const/4 v13, 0x0

    .line 410
    const/4 v14, 0x0

    .line 411
    const/4 v5, 0x0

    .line 412
    const/16 v17, 0x1bc

    .line 413
    .line 414
    move-object/from16 v26, v16

    .line 415
    .line 416
    move-object/from16 v16, v0

    .line 417
    .line 418
    move v0, v4

    .line 419
    move-object v4, v11

    .line 420
    move-object v11, v12

    .line 421
    move-object/from16 v12, v26

    .line 422
    .line 423
    invoke-static/range {v11 .. v17}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 424
    .line 425
    .line 426
    move-result-object v12

    .line 427
    sget-object v11, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 428
    .line 429
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v11

    .line 433
    invoke-static {v1, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-result v11

    .line 437
    if-eqz v11, :cond_22

    .line 438
    .line 439
    const v1, -0x9eef185

    .line 440
    .line 441
    .line 442
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 443
    .line 444
    .line 445
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 446
    .line 447
    invoke-interface {v4, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v1

    .line 451
    check-cast v1, Landroid/content/Context;

    .line 452
    .line 453
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v7

    .line 457
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 458
    .line 459
    .line 460
    move-result-object v11

    .line 461
    const v13, 0x62c6c4f3

    .line 462
    .line 463
    .line 464
    invoke-interface {v4, v13}, Lz0/n;->P(I)V

    .line 465
    .line 466
    .line 467
    invoke-interface {v4, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    move-result v7

    .line 471
    invoke-interface {v4, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 472
    .line 473
    .line 474
    move-result v11

    .line 475
    or-int/2addr v7, v11

    .line 476
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v11

    .line 480
    if-nez v7, :cond_18

    .line 481
    .line 482
    if-ne v11, v8, :cond_19

    .line 483
    .line 484
    :cond_18
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 485
    .line 486
    .line 487
    move-result-object v7

    .line 488
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 489
    .line 490
    .line 491
    invoke-static {v1}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 492
    .line 493
    .line 494
    move-result v1

    .line 495
    xor-int/lit8 v1, v1, 0x1

    .line 496
    .line 497
    invoke-static {v6, v1}, Lq8/G0;->F(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Z

    .line 498
    .line 499
    .line 500
    move-result v1

    .line 501
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 502
    .line 503
    .line 504
    move-result-object v11

    .line 505
    invoke-interface {v4, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 506
    .line 507
    .line 508
    :cond_19
    check-cast v11, Ljava/lang/Boolean;

    .line 509
    .line 510
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 511
    .line 512
    .line 513
    move-result v14

    .line 514
    invoke-interface {v4}, Lz0/n;->J()V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    sget-object v7, Lka/d;->a:Lai/t;

    .line 522
    .line 523
    invoke-static {v6}, Lka/d$a;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v7

    .line 527
    move-object v11, v7

    .line 528
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v7

    .line 532
    move-object v13, v12

    .line 533
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 534
    .line 535
    .line 536
    move-result v12

    .line 537
    move-object v15, v13

    .line 538
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 539
    .line 540
    .line 541
    move-result v13

    .line 542
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v16

    .line 546
    move-object/from16 v17, v15

    .line 547
    .line 548
    invoke-static {v6}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 549
    .line 550
    .line 551
    move-result v15

    .line 552
    move-object/from16 p0, v1

    .line 553
    .line 554
    new-instance v1, LSb/W4;

    .line 555
    .line 556
    move-object/from16 p1, v7

    .line 557
    .line 558
    const/4 v7, 0x6

    .line 559
    invoke-static {v6, v5, v4, v5, v7}, Lue/a;->l(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILz0/n;II)LSb/i5;

    .line 560
    .line 561
    .line 562
    move-result-object v7

    .line 563
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 564
    .line 565
    .line 566
    move-result v6

    .line 567
    invoke-direct {v1, v7, v6}, LSb/W4;-><init>(LSb/i5;I)V

    .line 568
    .line 569
    .line 570
    const v6, 0x62c730db

    .line 571
    .line 572
    .line 573
    invoke-interface {v4, v6}, Lz0/n;->P(I)V

    .line 574
    .line 575
    .line 576
    const/high16 v6, 0x800000

    .line 577
    .line 578
    if-le v10, v6, :cond_1a

    .line 579
    .line 580
    invoke-interface {v4, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 581
    .line 582
    .line 583
    move-result v7

    .line 584
    if-nez v7, :cond_1b

    .line 585
    .line 586
    :cond_1a
    and-int v7, p11, v21

    .line 587
    .line 588
    if-ne v7, v6, :cond_1c

    .line 589
    .line 590
    :cond_1b
    move/from16 v6, v22

    .line 591
    .line 592
    :goto_d
    const/16 v7, 0x20

    .line 593
    .line 594
    goto :goto_e

    .line 595
    :cond_1c
    move v6, v5

    .line 596
    goto :goto_d

    .line 597
    :goto_e
    if-le v0, v7, :cond_1d

    .line 598
    .line 599
    invoke-interface {v4, v2}, Lz0/n;->e(I)Z

    .line 600
    .line 601
    .line 602
    move-result v0

    .line 603
    if-nez v0, :cond_1e

    .line 604
    .line 605
    :cond_1d
    and-int/lit8 v0, p11, 0x30

    .line 606
    .line 607
    if-ne v0, v7, :cond_1f

    .line 608
    .line 609
    :cond_1e
    move/from16 v5, v22

    .line 610
    .line 611
    :cond_1f
    or-int v0, v6, v5

    .line 612
    .line 613
    invoke-interface {v4, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 614
    .line 615
    .line 616
    move-result v5

    .line 617
    or-int/2addr v0, v5

    .line 618
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    move-result-object v5

    .line 622
    if-nez v0, :cond_20

    .line 623
    .line 624
    if-ne v5, v8, :cond_21

    .line 625
    .line 626
    :cond_20
    new-instance v5, LZb/d;

    .line 627
    .line 628
    move/from16 v0, v22

    .line 629
    .line 630
    invoke-direct {v5, v9, v2, v3, v0}, LZb/d;-><init>(Loi/p;ILjava/util/List;I)V

    .line 631
    .line 632
    .line 633
    invoke-interface {v4, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 634
    .line 635
    .line 636
    :cond_21
    check-cast v5, Loi/a;

    .line 637
    .line 638
    invoke-interface {v4}, Lz0/n;->J()V

    .line 639
    .line 640
    .line 641
    shr-int/lit8 v0, p11, 0x9

    .line 642
    .line 643
    and-int/lit8 v20, v0, 0x70

    .line 644
    .line 645
    const/4 v10, 0x0

    .line 646
    move-object/from16 v8, v19

    .line 647
    .line 648
    const/16 v19, 0x0

    .line 649
    .line 650
    move-object/from16 v0, v17

    .line 651
    .line 652
    move-object/from16 v17, v1

    .line 653
    .line 654
    const/4 v1, 0x0

    .line 655
    move-object/from16 v2, v16

    .line 656
    .line 657
    move-object/from16 v16, v5

    .line 658
    .line 659
    const/4 v5, 0x0

    .line 660
    const/4 v6, 0x0

    .line 661
    const/4 v9, 0x0

    .line 662
    const v21, 0x40662

    .line 663
    .line 664
    .line 665
    move-object/from16 v3, p0

    .line 666
    .line 667
    move-object/from16 v7, p1

    .line 668
    .line 669
    move-object/from16 v18, v4

    .line 670
    .line 671
    move-object v4, v11

    .line 672
    move/from16 v11, p5

    .line 673
    .line 674
    invoke-static/range {v0 .. v21}, LVb/J0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLj7/a;ZZZZILoi/a;LSb/W4;Lz0/n;III)V

    .line 675
    .line 676
    .line 677
    move-object/from16 v11, v18

    .line 678
    .line 679
    invoke-interface {v11}, Lz0/n;->J()V

    .line 680
    .line 681
    .line 682
    goto/16 :goto_17

    .line 683
    .line 684
    :cond_22
    move-object v11, v4

    .line 685
    move-object v13, v12

    .line 686
    move-object/from16 v4, v19

    .line 687
    .line 688
    sget-object v12, Lcom/apple/android/music/mediaapi/models/Type;->MOVIES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 689
    .line 690
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 691
    .line 692
    .line 693
    move-result-object v12

    .line 694
    invoke-static {v1, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 695
    .line 696
    .line 697
    move-result v12

    .line 698
    if-nez v12, :cond_23

    .line 699
    .line 700
    sget-object v12, Lcom/apple/android/music/mediaapi/models/Type;->UPLOADED_VIDEOS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 701
    .line 702
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 703
    .line 704
    .line 705
    move-result-object v12

    .line 706
    invoke-static {v1, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 707
    .line 708
    .line 709
    move-result v12

    .line 710
    if-eqz v12, :cond_24

    .line 711
    .line 712
    :cond_23
    move-object/from16 v23, v6

    .line 713
    .line 714
    move-object v0, v13

    .line 715
    goto/16 :goto_16

    .line 716
    .line 717
    :cond_24
    sget-object v12, Lcom/apple/android/music/mediaapi/models/Type;->MUSIC_VIDEOS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 718
    .line 719
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v12

    .line 723
    invoke-static {v1, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 724
    .line 725
    .line 726
    move-result v12

    .line 727
    const/4 v14, 0x2

    .line 728
    if-eqz v12, :cond_27

    .line 729
    .line 730
    const v0, -0x9cf7e3d

    .line 731
    .line 732
    .line 733
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 734
    .line 735
    .line 736
    sget-object v0, Lka/d;->a:Lai/t;

    .line 737
    .line 738
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 739
    .line 740
    .line 741
    move-result-object v0

    .line 742
    if-eqz v0, :cond_25

    .line 743
    .line 744
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 745
    .line 746
    .line 747
    move-result-object v18

    .line 748
    :cond_25
    invoke-static/range {v18 .. v18}, Lka/d$a;->f(Ljava/util/Date;)Ljava/lang/String;

    .line 749
    .line 750
    .line 751
    move-result-object v2

    .line 752
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 753
    .line 754
    .line 755
    move-result-object v1

    .line 756
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 757
    .line 758
    .line 759
    move-result-object v3

    .line 760
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 761
    .line 762
    .line 763
    move-result v5

    .line 764
    invoke-static {v6}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 765
    .line 766
    .line 767
    move-result v10

    .line 768
    move-object/from16 v23, v6

    .line 769
    .line 770
    sget-object v6, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 771
    .line 772
    if-nez v2, :cond_26

    .line 773
    .line 774
    move v7, v14

    .line 775
    goto :goto_f

    .line 776
    :cond_26
    const/4 v7, 0x1

    .line 777
    :goto_f
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 778
    .line 779
    .line 780
    move-result v8

    .line 781
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 782
    .line 783
    .line 784
    move-result v9

    .line 785
    move-object v0, v13

    .line 786
    const/16 v13, 0x10

    .line 787
    .line 788
    const/high16 v12, 0xc00000

    .line 789
    .line 790
    invoke-static/range {v0 .. v13}, Lla/O1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;IZZILz0/n;II)V

    .line 791
    .line 792
    .line 793
    invoke-interface {v11}, Lz0/n;->J()V

    .line 794
    .line 795
    .line 796
    goto/16 :goto_17

    .line 797
    .line 798
    :cond_27
    move-object/from16 v23, v6

    .line 799
    .line 800
    sget-object v6, Lcom/apple/android/music/mediaapi/models/Type;->STATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 801
    .line 802
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 803
    .line 804
    .line 805
    move-result-object v6

    .line 806
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 807
    .line 808
    .line 809
    move-result v6

    .line 810
    const v12, 0x7ffffffe

    .line 811
    .line 812
    .line 813
    if-eqz v6, :cond_32

    .line 814
    .line 815
    const v1, -0x9c27f8d

    .line 816
    .line 817
    .line 818
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 819
    .line 820
    .line 821
    sget-object v1, Lla/u1;->a:Ljava/util/Set;

    .line 822
    .line 823
    check-cast v1, Ljava/lang/Iterable;

    .line 824
    .line 825
    sget-object v6, LRb/n;->o:Lz0/E1;

    .line 826
    .line 827
    invoke-interface {v11, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 828
    .line 829
    .line 830
    move-result-object v6

    .line 831
    check-cast v6, LRb/A;

    .line 832
    .line 833
    iget-object v6, v6, LRb/A;->a:Ljava/lang/String;

    .line 834
    .line 835
    invoke-static {v1, v6}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 836
    .line 837
    .line 838
    move-result v1

    .line 839
    if-eqz v1, :cond_31

    .line 840
    .line 841
    const v1, -0x9c1acd9

    .line 842
    .line 843
    .line 844
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 845
    .line 846
    .line 847
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 848
    .line 849
    .line 850
    move-result-object v1

    .line 851
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 852
    .line 853
    .line 854
    move-result-object v6

    .line 855
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 856
    .line 857
    .line 858
    move-result-object v7

    .line 859
    if-eqz v7, :cond_28

    .line 860
    .line 861
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 862
    .line 863
    .line 864
    move-result-object v7

    .line 865
    if-eqz v7, :cond_28

    .line 866
    .line 867
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 868
    .line 869
    .line 870
    move-result-object v18

    .line 871
    :cond_28
    move/from16 v17, v5

    .line 872
    .line 873
    move-object v5, v4

    .line 874
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 875
    .line 876
    .line 877
    move-result-object v4

    .line 878
    move-object v7, v6

    .line 879
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 880
    .line 881
    .line 882
    move-result v6

    .line 883
    invoke-static/range {v23 .. v23}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 884
    .line 885
    .line 886
    move-result v12

    .line 887
    move-object v14, v7

    .line 888
    sget-object v7, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 889
    .line 890
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 891
    .line 892
    .line 893
    move-result v15

    .line 894
    move-object/from16 p0, v1

    .line 895
    .line 896
    const v1, 0x62c8aa23

    .line 897
    .line 898
    .line 899
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 900
    .line 901
    .line 902
    const/high16 v1, 0x800000

    .line 903
    .line 904
    if-le v10, v1, :cond_29

    .line 905
    .line 906
    invoke-interface {v11, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 907
    .line 908
    .line 909
    move-result v10

    .line 910
    if-nez v10, :cond_2a

    .line 911
    .line 912
    :cond_29
    and-int v10, p11, v21

    .line 913
    .line 914
    if-ne v10, v1, :cond_2b

    .line 915
    .line 916
    :cond_2a
    const/4 v1, 0x1

    .line 917
    :goto_10
    const/16 v10, 0x20

    .line 918
    .line 919
    goto :goto_11

    .line 920
    :cond_2b
    move/from16 v1, v17

    .line 921
    .line 922
    goto :goto_10

    .line 923
    :goto_11
    if-le v0, v10, :cond_2c

    .line 924
    .line 925
    invoke-interface {v11, v2}, Lz0/n;->e(I)Z

    .line 926
    .line 927
    .line 928
    move-result v0

    .line 929
    if-nez v0, :cond_2d

    .line 930
    .line 931
    :cond_2c
    and-int/lit8 v0, p11, 0x30

    .line 932
    .line 933
    if-ne v0, v10, :cond_2e

    .line 934
    .line 935
    :cond_2d
    const/16 v17, 0x1

    .line 936
    .line 937
    :cond_2e
    or-int v0, v1, v17

    .line 938
    .line 939
    invoke-interface {v11, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 940
    .line 941
    .line 942
    move-result v1

    .line 943
    or-int/2addr v0, v1

    .line 944
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 945
    .line 946
    .line 947
    move-result-object v1

    .line 948
    if-nez v0, :cond_2f

    .line 949
    .line 950
    if-ne v1, v8, :cond_30

    .line 951
    .line 952
    :cond_2f
    new-instance v1, LZb/e;

    .line 953
    .line 954
    const/4 v0, 0x1

    .line 955
    invoke-direct {v1, v9, v2, v3, v0}, LZb/e;-><init>(Loi/p;ILjava/util/List;I)V

    .line 956
    .line 957
    .line 958
    invoke-interface {v11, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 959
    .line 960
    .line 961
    :cond_30
    check-cast v1, Loi/a;

    .line 962
    .line 963
    invoke-interface {v11}, Lz0/n;->J()V

    .line 964
    .line 965
    .line 966
    shl-int/lit8 v0, p11, 0xc

    .line 967
    .line 968
    const/high16 v2, 0xe000000

    .line 969
    .line 970
    and-int/2addr v0, v2

    .line 971
    or-int v0, v0, v21

    .line 972
    .line 973
    move-object v2, v13

    .line 974
    move v13, v0

    .line 975
    move-object v0, v2

    .line 976
    move/from16 v8, p5

    .line 977
    .line 978
    move v10, v12

    .line 979
    move-object v2, v14

    .line 980
    move v9, v15

    .line 981
    move-object/from16 v3, v18

    .line 982
    .line 983
    move-object v12, v11

    .line 984
    move-object v11, v1

    .line 985
    move-object/from16 v1, p0

    .line 986
    .line 987
    invoke-static/range {v0 .. v13}, LVb/C0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;ZZILoi/a;Lz0/n;I)V

    .line 988
    .line 989
    .line 990
    move-object v11, v12

    .line 991
    invoke-interface {v11}, Lz0/n;->J()V

    .line 992
    .line 993
    .line 994
    goto :goto_12

    .line 995
    :cond_31
    const v0, -0x9b111da

    .line 996
    .line 997
    .line 998
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 999
    .line 1000
    .line 1001
    and-int v11, p11, v12

    .line 1002
    .line 1003
    move-object/from16 v0, p0

    .line 1004
    .line 1005
    move-object/from16 v1, p1

    .line 1006
    .line 1007
    move/from16 v5, p5

    .line 1008
    .line 1009
    move-object/from16 v6, p6

    .line 1010
    .line 1011
    move-object/from16 v10, p10

    .line 1012
    .line 1013
    move-object v4, v7

    .line 1014
    move-object v8, v9

    .line 1015
    move-object/from16 v7, p7

    .line 1016
    .line 1017
    move/from16 v9, p9

    .line 1018
    .line 1019
    invoke-super/range {v0 .. v11}, LZb/f;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 1020
    .line 1021
    .line 1022
    move-object v11, v10

    .line 1023
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1024
    .line 1025
    .line 1026
    :goto_12
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1027
    .line 1028
    .line 1029
    goto/16 :goto_17

    .line 1030
    .line 1031
    :cond_32
    move-object/from16 v5, p0

    .line 1032
    .line 1033
    move-object v8, v4

    .line 1034
    move-object v4, v7

    .line 1035
    const/4 v0, 0x1

    .line 1036
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 1037
    .line 1038
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v2

    .line 1042
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1043
    .line 1044
    .line 1045
    move-result v1

    .line 1046
    if-eqz v1, :cond_3b

    .line 1047
    .line 1048
    const v1, -0x9a78e89

    .line 1049
    .line 1050
    .line 1051
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 1052
    .line 1053
    .line 1054
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v1

    .line 1058
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v6

    .line 1062
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 1063
    .line 1064
    .line 1065
    move-result v9

    .line 1066
    move v2, v9

    .line 1067
    invoke-static/range {v23 .. v23}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1068
    .line 1069
    .line 1070
    move-result v9

    .line 1071
    move-object v3, v8

    .line 1072
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1073
    .line 1074
    .line 1075
    move-result v8

    .line 1076
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1077
    .line 1078
    .line 1079
    move-result v10

    .line 1080
    sget-object v7, LRb/n;->o:Lz0/E1;

    .line 1081
    .line 1082
    invoke-interface {v11, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v7

    .line 1086
    check-cast v7, LRb/A;

    .line 1087
    .line 1088
    iget-boolean v5, v5, Lla/t1;->a:Z

    .line 1089
    .line 1090
    if-eqz v5, :cond_34

    .line 1091
    .line 1092
    sget-object v12, LW8/d;->Swiping:LW8/d;

    .line 1093
    .line 1094
    if-eq v4, v12, :cond_34

    .line 1095
    .line 1096
    const v0, -0x9a1004c

    .line 1097
    .line 1098
    .line 1099
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1100
    .line 1101
    .line 1102
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1103
    .line 1104
    .line 1105
    move-result-object v0

    .line 1106
    if-eqz v0, :cond_33

    .line 1107
    .line 1108
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 1109
    .line 1110
    .line 1111
    move-result-object v0

    .line 1112
    if-eqz v0, :cond_33

    .line 1113
    .line 1114
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v18

    .line 1118
    :cond_33
    move-object v4, v3

    .line 1119
    move-object v3, v6

    .line 1120
    sget-object v6, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 1121
    .line 1122
    shl-int/lit8 v0, p11, 0x9

    .line 1123
    .line 1124
    and-int v0, v0, v20

    .line 1125
    .line 1126
    or-int v12, v0, v24

    .line 1127
    .line 1128
    move/from16 v7, p5

    .line 1129
    .line 1130
    move v5, v2

    .line 1131
    move-object v0, v13

    .line 1132
    move-object/from16 v2, v18

    .line 1133
    .line 1134
    invoke-static/range {v0 .. v12}, LVb/y;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;ZZIZLz0/n;I)V

    .line 1135
    .line 1136
    .line 1137
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1138
    .line 1139
    .line 1140
    goto/16 :goto_15

    .line 1141
    .line 1142
    :cond_34
    move v4, v9

    .line 1143
    move v9, v2

    .line 1144
    move v2, v4

    .line 1145
    move-object v4, v3

    .line 1146
    move-object v3, v6

    .line 1147
    const v6, -0x99689f2

    .line 1148
    .line 1149
    .line 1150
    invoke-interface {v11, v6}, Lz0/n;->P(I)V

    .line 1151
    .line 1152
    .line 1153
    const-string v6, "ESSENTIALS"

    .line 1154
    .line 1155
    if-nez v5, :cond_35

    .line 1156
    .line 1157
    iget-object v12, v7, LRb/A;->a:Ljava/lang/String;

    .line 1158
    .line 1159
    invoke-static {v12, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1160
    .line 1161
    .line 1162
    move-result v12

    .line 1163
    if-eqz v12, :cond_35

    .line 1164
    .line 1165
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1166
    .line 1167
    .line 1168
    move-result-object v12

    .line 1169
    if-eqz v12, :cond_39

    .line 1170
    .line 1171
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v12

    .line 1175
    if-eqz v12, :cond_39

    .line 1176
    .line 1177
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 1178
    .line 1179
    .line 1180
    move-result-object v18

    .line 1181
    goto :goto_13

    .line 1182
    :cond_35
    iget-object v12, v7, LRb/A;->a:Ljava/lang/String;

    .line 1183
    .line 1184
    const-string v15, "MORE_TO_HEAR"

    .line 1185
    .line 1186
    invoke-static {v12, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1187
    .line 1188
    .line 1189
    move-result v12

    .line 1190
    if-eqz v12, :cond_36

    .line 1191
    .line 1192
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v12

    .line 1196
    if-eqz v12, :cond_39

    .line 1197
    .line 1198
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v12

    .line 1202
    if-eqz v12, :cond_39

    .line 1203
    .line 1204
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v18

    .line 1208
    goto :goto_13

    .line 1209
    :cond_36
    invoke-static {v7}, Lla/u1;->a(LRb/A;)Z

    .line 1210
    .line 1211
    .line 1212
    move-result v12

    .line 1213
    if-eqz v12, :cond_38

    .line 1214
    .line 1215
    sget-object v12, Lka/d;->a:Lai/t;

    .line 1216
    .line 1217
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v12

    .line 1221
    if-eqz v12, :cond_37

    .line 1222
    .line 1223
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v18

    .line 1227
    :cond_37
    invoke-static/range {v18 .. v18}, Lka/d$a;->f(Ljava/util/Date;)Ljava/lang/String;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v18

    .line 1231
    goto :goto_13

    .line 1232
    :cond_38
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v18

    .line 1236
    :cond_39
    :goto_13
    if-nez v5, :cond_3a

    .line 1237
    .line 1238
    iget-object v5, v7, LRb/A;->a:Ljava/lang/String;

    .line 1239
    .line 1240
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1241
    .line 1242
    .line 1243
    move-result v5

    .line 1244
    if-eqz v5, :cond_3a

    .line 1245
    .line 1246
    goto :goto_14

    .line 1247
    :cond_3a
    move v14, v0

    .line 1248
    :goto_14
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 1249
    .line 1250
    invoke-interface {v11, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v0

    .line 1254
    check-cast v0, Lbc/g;

    .line 1255
    .line 1256
    iget-object v0, v0, Lbc/g;->G:Lg8/a;

    .line 1257
    .line 1258
    invoke-virtual {v0, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v17

    .line 1262
    invoke-static {v11}, LVb/J;->a(Lz0/n;)LVb/I;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v15

    .line 1266
    const/16 v16, 0x0

    .line 1267
    .line 1268
    const/16 v20, 0x0

    .line 1269
    .line 1270
    move-object v6, v3

    .line 1271
    move-object v3, v1

    .line 1272
    const/4 v1, 0x0

    .line 1273
    move-object v0, v13

    .line 1274
    move v13, v2

    .line 1275
    const/4 v2, 0x0

    .line 1276
    const/4 v5, 0x0

    .line 1277
    const/4 v7, 0x0

    .line 1278
    move v12, v10

    .line 1279
    const/4 v10, 0x0

    .line 1280
    move v11, v8

    .line 1281
    move-object v8, v4

    .line 1282
    move-object/from16 v4, v18

    .line 1283
    .line 1284
    move/from16 v18, v14

    .line 1285
    .line 1286
    const/4 v14, 0x0

    .line 1287
    const/16 v21, 0x0

    .line 1288
    .line 1289
    const v22, 0x144a6

    .line 1290
    .line 1291
    .line 1292
    move-object/from16 v19, p10

    .line 1293
    .line 1294
    invoke-static/range {v0 .. v22}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 1295
    .line 1296
    .line 1297
    move-object/from16 v11, v19

    .line 1298
    .line 1299
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1300
    .line 1301
    .line 1302
    :goto_15
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1303
    .line 1304
    .line 1305
    goto :goto_17

    .line 1306
    :cond_3b
    const v0, -0x9895bca

    .line 1307
    .line 1308
    .line 1309
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1310
    .line 1311
    .line 1312
    and-int v0, p11, v12

    .line 1313
    .line 1314
    move-object/from16 v1, p1

    .line 1315
    .line 1316
    move/from16 v2, p2

    .line 1317
    .line 1318
    move-object/from16 v3, p3

    .line 1319
    .line 1320
    move-object/from16 v6, p6

    .line 1321
    .line 1322
    move-object/from16 v7, p7

    .line 1323
    .line 1324
    move-object/from16 v8, p8

    .line 1325
    .line 1326
    move/from16 v9, p9

    .line 1327
    .line 1328
    move-object v10, v11

    .line 1329
    move v11, v0

    .line 1330
    move-object v0, v5

    .line 1331
    move/from16 v5, p5

    .line 1332
    .line 1333
    invoke-super/range {v0 .. v11}, LZb/f;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 1334
    .line 1335
    .line 1336
    move-object v11, v10

    .line 1337
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1338
    .line 1339
    .line 1340
    goto :goto_17

    .line 1341
    :goto_16
    const v1, -0x9d95c22

    .line 1342
    .line 1343
    .line 1344
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 1345
    .line 1346
    .line 1347
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v1

    .line 1351
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v2

    .line 1355
    if-eqz v2, :cond_3c

    .line 1356
    .line 1357
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMilliseconds()Ljava/lang/Long;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v18

    .line 1361
    :cond_3c
    invoke-static/range {v18 .. v18}, Lla/B1;->f(Ljava/lang/Long;)Ljava/lang/String;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v2

    .line 1365
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v3

    .line 1369
    invoke-static/range {v23 .. v23}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1370
    .line 1371
    .line 1372
    move-result v10

    .line 1373
    sget-object v6, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 1374
    .line 1375
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1376
    .line 1377
    .line 1378
    move-result v8

    .line 1379
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1380
    .line 1381
    .line 1382
    move-result v9

    .line 1383
    const/4 v7, 0x0

    .line 1384
    const/high16 v12, 0xc00000

    .line 1385
    .line 1386
    const/4 v5, 0x0

    .line 1387
    const/16 v13, 0x150

    .line 1388
    .line 1389
    invoke-static/range {v0 .. v13}, Lla/O1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;IZZILz0/n;II)V

    .line 1390
    .line 1391
    .line 1392
    invoke-interface/range {p10 .. p10}, Lz0/n;->J()V

    .line 1393
    .line 1394
    .line 1395
    :goto_17
    invoke-interface/range {p10 .. p10}, Lz0/n;->J()V

    .line 1396
    .line 1397
    .line 1398
    return-void
.end method

.method public final b()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final f(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;Lz0/n;I)V
    .locals 18

    .line 1
    move/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move/from16 v5, p5

    .line 6
    .line 7
    const v0, -0x1c0568c8

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p4

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v9

    .line 16
    and-int/lit8 v0, v5, 0x6

    .line 17
    .line 18
    move-object/from16 v2, p1

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v9, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x2

    .line 31
    :goto_0
    or-int/2addr v0, v5

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v5

    .line 34
    :goto_1
    and-int/lit8 v1, v5, 0x30

    .line 35
    .line 36
    const/16 v6, 0x20

    .line 37
    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    invoke-virtual {v9, v3}, Lz0/q;->e(I)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    move v1, v6

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v1, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v0, v1

    .line 51
    :cond_3
    and-int/lit16 v1, v5, 0x180

    .line 52
    .line 53
    if-nez v1, :cond_5

    .line 54
    .line 55
    invoke-virtual {v9, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_4

    .line 60
    .line 61
    const/16 v1, 0x100

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/16 v1, 0x80

    .line 65
    .line 66
    :goto_3
    or-int/2addr v0, v1

    .line 67
    :cond_5
    and-int/lit16 v1, v5, 0xc00

    .line 68
    .line 69
    if-nez v1, :cond_7

    .line 70
    .line 71
    move-object/from16 v1, p0

    .line 72
    .line 73
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    if-eqz v8, :cond_6

    .line 78
    .line 79
    const/16 v8, 0x800

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_6
    const/16 v8, 0x400

    .line 83
    .line 84
    :goto_4
    or-int/2addr v0, v8

    .line 85
    goto :goto_5

    .line 86
    :cond_7
    move-object/from16 v1, p0

    .line 87
    .line 88
    :goto_5
    and-int/lit16 v8, v0, 0x493

    .line 89
    .line 90
    const/16 v10, 0x492

    .line 91
    .line 92
    if-ne v8, v10, :cond_9

    .line 93
    .line 94
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    if-nez v8, :cond_8

    .line 99
    .line 100
    goto :goto_6

    .line 101
    :cond_8
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 102
    .line 103
    .line 104
    move-object v7, v9

    .line 105
    goto/16 :goto_d

    .line 106
    .line 107
    :cond_9
    :goto_6
    sget-object v8, LRb/n;->i:Lz0/E1;

    .line 108
    .line 109
    invoke-virtual {v9, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    check-cast v8, LN8/q;

    .line 114
    .line 115
    invoke-interface {v8}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    if-nez v1, :cond_a

    .line 124
    .line 125
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    if-eqz v6, :cond_15

    .line 130
    .line 131
    new-instance v0, Lla/p1;

    .line 132
    .line 133
    move-object/from16 v1, p0

    .line 134
    .line 135
    invoke-direct/range {v0 .. v5}, Lla/p1;-><init>(Lla/t1;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 136
    .line 137
    .line 138
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 139
    .line 140
    return-void

    .line 141
    :cond_a
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v10

    .line 153
    invoke-static/range {p1 .. p1}, LZb/f;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v11

    .line 157
    if-eqz v4, :cond_b

    .line 158
    .line 159
    invoke-virtual {v1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v12

    .line 163
    goto :goto_7

    .line 164
    :cond_b
    move-object v12, v1

    .line 165
    :goto_7
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object v13

    .line 169
    new-instance v14, Lkotlin/Pair;

    .line 170
    .line 171
    invoke-direct {v14, v13, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    const v13, -0xabba90e

    .line 175
    .line 176
    .line 177
    invoke-virtual {v9, v13}, Lz0/q;->P(I)V

    .line 178
    .line 179
    .line 180
    and-int/lit8 v13, v0, 0x70

    .line 181
    .line 182
    const/4 v15, 0x0

    .line 183
    const/16 v16, 0x1

    .line 184
    .line 185
    if-ne v13, v6, :cond_c

    .line 186
    .line 187
    move/from16 v17, v16

    .line 188
    .line 189
    goto :goto_8

    .line 190
    :cond_c
    move/from16 v17, v15

    .line 191
    .line 192
    :goto_8
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 197
    .line 198
    if-nez v17, :cond_d

    .line 199
    .line 200
    if-ne v7, v6, :cond_e

    .line 201
    .line 202
    :cond_d
    new-instance v7, Lla/q1;

    .line 203
    .line 204
    invoke-direct {v7, v3}, Lla/q1;-><init>(I)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v9, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    :cond_e
    move-object/from16 v17, v7

    .line 211
    .line 212
    check-cast v17, Loi/a;

    .line 213
    .line 214
    invoke-virtual {v9, v15}, Lz0/q;->Y(Z)V

    .line 215
    .line 216
    .line 217
    const v7, -0xabb9f8a

    .line 218
    .line 219
    .line 220
    invoke-virtual {v9, v7}, Lz0/q;->P(I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v7

    .line 227
    const/16 v15, 0x20

    .line 228
    .line 229
    if-ne v13, v15, :cond_f

    .line 230
    .line 231
    move/from16 v13, v16

    .line 232
    .line 233
    goto :goto_9

    .line 234
    :cond_f
    const/4 v13, 0x0

    .line 235
    :goto_9
    or-int/2addr v7, v13

    .line 236
    invoke-virtual {v9, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v13

    .line 240
    or-int/2addr v7, v13

    .line 241
    invoke-virtual {v9, v2}, Lz0/q;->e(I)Z

    .line 242
    .line 243
    .line 244
    move-result v13

    .line 245
    or-int/2addr v7, v13

    .line 246
    invoke-virtual {v9, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v13

    .line 250
    or-int/2addr v7, v13

    .line 251
    invoke-virtual {v9, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v13

    .line 255
    or-int/2addr v7, v13

    .line 256
    and-int/lit16 v0, v0, 0x380

    .line 257
    .line 258
    const/16 v13, 0x100

    .line 259
    .line 260
    if-ne v0, v13, :cond_10

    .line 261
    .line 262
    goto :goto_a

    .line 263
    :cond_10
    const/16 v16, 0x0

    .line 264
    .line 265
    :goto_a
    or-int v0, v7, v16

    .line 266
    .line 267
    invoke-virtual {v9, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v7

    .line 271
    or-int/2addr v0, v7

    .line 272
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v7

    .line 276
    if-nez v0, :cond_12

    .line 277
    .line 278
    if-ne v7, v6, :cond_11

    .line 279
    .line 280
    goto :goto_b

    .line 281
    :cond_11
    move-object v2, v1

    .line 282
    move-object v10, v6

    .line 283
    move-object v1, v8

    .line 284
    goto :goto_c

    .line 285
    :cond_12
    :goto_b
    new-instance v0, Lla/r1;

    .line 286
    .line 287
    move-object v7, v10

    .line 288
    move-object v10, v6

    .line 289
    move-object v6, v7

    .line 290
    move-object v7, v4

    .line 291
    move v4, v2

    .line 292
    move v2, v3

    .line 293
    move-object v3, v11

    .line 294
    invoke-direct/range {v0 .. v8}, Lla/r1;-><init>(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LN8/d;)V

    .line 295
    .line 296
    .line 297
    move-object v2, v1

    .line 298
    move-object v1, v8

    .line 299
    invoke-virtual {v9, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    move-object v7, v0

    .line 303
    :goto_c
    move-object v5, v7

    .line 304
    check-cast v5, Loi/a;

    .line 305
    .line 306
    const/4 v0, 0x0

    .line 307
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 308
    .line 309
    .line 310
    const v0, -0xabb58ae

    .line 311
    .line 312
    .line 313
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v9, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    invoke-virtual {v9, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    or-int/2addr v0, v3

    .line 325
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    if-nez v0, :cond_13

    .line 330
    .line 331
    if-ne v3, v10, :cond_14

    .line 332
    .line 333
    :cond_13
    new-instance v3, LVb/V;

    .line 334
    .line 335
    invoke-direct {v3, v1, v12}, LVb/V;-><init>(LN8/d;Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v9, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    :cond_14
    move-object v6, v3

    .line 342
    check-cast v6, Loi/a;

    .line 343
    .line 344
    const/4 v0, 0x0

    .line 345
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 346
    .line 347
    .line 348
    const/4 v8, 0x0

    .line 349
    move-object v7, v9

    .line 350
    const/4 v9, 0x0

    .line 351
    move-object v3, v14

    .line 352
    move-object/from16 v4, v17

    .line 353
    .line 354
    invoke-static/range {v1 .. v9}, LG/b;->b(LN8/d;Ljava/lang/String;Ljava/lang/Object;Loi/a;Loi/a;Loi/a;Lz0/n;II)V

    .line 355
    .line 356
    .line 357
    :goto_d
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 358
    .line 359
    .line 360
    move-result-object v6

    .line 361
    if-eqz v6, :cond_15

    .line 362
    .line 363
    new-instance v0, Lla/s1;

    .line 364
    .line 365
    move-object/from16 v1, p0

    .line 366
    .line 367
    move-object/from16 v2, p1

    .line 368
    .line 369
    move/from16 v3, p2

    .line 370
    .line 371
    move-object/from16 v4, p3

    .line 372
    .line 373
    move/from16 v5, p5

    .line 374
    .line 375
    invoke-direct/range {v0 .. v5}, Lla/s1;-><init>(Lla/t1;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 376
    .line 377
    .line 378
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 379
    .line 380
    :cond_15
    return-void
.end method
