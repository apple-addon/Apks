.class public LZb/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZb/g;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of p0, p0, Lcom/apple/android/music/mediaapi/models/LinkMediaEntity;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const-string p0, "link"

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "ShelfItem"

    .line 14
    .line 15
    return-object p0
.end method


# virtual methods
.method public a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
    .locals 32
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
    move/from16 v6, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v2, p7

    .line 8
    .line 9
    move-object/from16 v7, p8

    .line 10
    .line 11
    move-object/from16 v13, p10

    .line 12
    .line 13
    const-string v0, "modifier"

    .line 14
    .line 15
    move-object/from16 v14, p1

    .line 16
    .line 17
    invoke-static {v14, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "entities"

    .line 21
    .line 22
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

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
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const v0, 0x73630717

    .line 43
    .line 44
    .line 45
    invoke-interface {v13, v0}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    move-object v8, v0

    .line 53
    check-cast v8, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    sget-object v0, Lp1/o0;->l:Lz0/E1;

    .line 56
    .line 57
    invoke-interface {v13, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Ld1/a;

    .line 62
    .line 63
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    if-eqz v3, :cond_0

    .line 72
    .line 73
    invoke-static {v3}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    invoke-static {v3}, LF3/m;->c(I)J

    .line 78
    .line 79
    .line 80
    move-result-wide v10

    .line 81
    new-instance v3, LV0/y;

    .line 82
    .line 83
    invoke-direct {v3, v10, v11}, LV0/y;-><init>(J)V

    .line 84
    .line 85
    .line 86
    move-object v10, v3

    .line 87
    goto :goto_0

    .line 88
    :cond_0
    const/4 v10, 0x0

    .line 89
    :goto_0
    new-instance v11, Lkotlin/jvm/internal/F;

    .line 90
    .line 91
    invoke-direct {v11}, Lkotlin/jvm/internal/F;-><init>()V

    .line 92
    .line 93
    .line 94
    new-instance v12, Lkotlin/jvm/internal/F;

    .line 95
    .line 96
    invoke-direct {v12}, Lkotlin/jvm/internal/F;-><init>()V

    .line 97
    .line 98
    .line 99
    const v3, -0x5172d79d

    .line 100
    .line 101
    .line 102
    invoke-interface {v13, v3}, Lz0/n;->P(I)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 110
    .line 111
    if-ne v3, v15, :cond_1

    .line 112
    .line 113
    invoke-static {v13}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    :cond_1
    move-object/from16 v16, v3

    .line 118
    .line 119
    check-cast v16, LQ/k;

    .line 120
    .line 121
    invoke-interface {v13}, Lz0/n;->J()V

    .line 122
    .line 123
    .line 124
    const v3, -0x5172ef87

    .line 125
    .line 126
    .line 127
    invoke-interface {v13, v3}, Lz0/n;->P(I)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v13, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    const/high16 v17, 0x1c00000

    .line 135
    .line 136
    and-int v17, p11, v17

    .line 137
    .line 138
    const/high16 v21, 0xc00000

    .line 139
    .line 140
    xor-int v9, v17, v21

    .line 141
    .line 142
    move-object/from16 v22, v8

    .line 143
    .line 144
    const/high16 v8, 0x800000

    .line 145
    .line 146
    const/16 v24, 0x1

    .line 147
    .line 148
    if-le v9, v8, :cond_2

    .line 149
    .line 150
    invoke-interface {v13, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v17

    .line 154
    if-nez v17, :cond_3

    .line 155
    .line 156
    :cond_2
    move/from16 v17, v3

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_3
    move/from16 v17, v3

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :goto_1
    and-int v3, p11, v21

    .line 163
    .line 164
    if-ne v3, v8, :cond_4

    .line 165
    .line 166
    :goto_2
    move/from16 v3, v24

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_4
    const/4 v3, 0x0

    .line 170
    :goto_3
    or-int v3, v17, v3

    .line 171
    .line 172
    and-int/lit8 v17, p11, 0x70

    .line 173
    .line 174
    xor-int/lit8 v8, v17, 0x30

    .line 175
    .line 176
    move-object/from16 v25, v10

    .line 177
    .line 178
    const/16 v10, 0x20

    .line 179
    .line 180
    if-le v8, v10, :cond_6

    .line 181
    .line 182
    invoke-interface {v13, v6}, Lz0/n;->e(I)Z

    .line 183
    .line 184
    .line 185
    move-result v17

    .line 186
    if-nez v17, :cond_5

    .line 187
    .line 188
    goto :goto_4

    .line 189
    :cond_5
    move/from16 v17, v3

    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_6
    :goto_4
    move/from16 v17, v3

    .line 193
    .line 194
    and-int/lit8 v3, p11, 0x30

    .line 195
    .line 196
    if-ne v3, v10, :cond_7

    .line 197
    .line 198
    :goto_5
    move/from16 v3, v24

    .line 199
    .line 200
    goto :goto_6

    .line 201
    :cond_7
    const/4 v3, 0x0

    .line 202
    :goto_6
    or-int v3, v17, v3

    .line 203
    .line 204
    invoke-interface {v13, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v17

    .line 208
    or-int v3, v3, v17

    .line 209
    .line 210
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v10

    .line 214
    if-nez v3, :cond_8

    .line 215
    .line 216
    if-ne v10, v15, :cond_9

    .line 217
    .line 218
    :cond_8
    new-instance v10, LZb/a;

    .line 219
    .line 220
    invoke-direct {v10, v0, v7, v6, v4}, LZb/a;-><init>(Ld1/a;Loi/p;ILjava/util/List;)V

    .line 221
    .line 222
    .line 223
    invoke-interface {v13, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    :cond_9
    move-object/from16 v18, v10

    .line 227
    .line 228
    check-cast v18, Loi/a;

    .line 229
    .line 230
    invoke-interface {v13}, Lz0/n;->J()V

    .line 231
    .line 232
    .line 233
    const v0, -0x51730784

    .line 234
    .line 235
    .line 236
    invoke-interface {v13, v0}, Lz0/n;->P(I)V

    .line 237
    .line 238
    .line 239
    invoke-interface {v13, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    const/high16 v10, 0x380000

    .line 244
    .line 245
    and-int v3, p11, v10

    .line 246
    .line 247
    const/high16 v17, 0x180000

    .line 248
    .line 249
    xor-int v3, v3, v17

    .line 250
    .line 251
    move/from16 v26, v10

    .line 252
    .line 253
    const/high16 v10, 0x100000

    .line 254
    .line 255
    if-le v3, v10, :cond_a

    .line 256
    .line 257
    invoke-interface {v13, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    if-nez v3, :cond_b

    .line 262
    .line 263
    :cond_a
    and-int v3, p11, v17

    .line 264
    .line 265
    if-ne v3, v10, :cond_c

    .line 266
    .line 267
    :cond_b
    move/from16 v3, v24

    .line 268
    .line 269
    goto :goto_7

    .line 270
    :cond_c
    const/4 v3, 0x0

    .line 271
    :goto_7
    or-int/2addr v0, v3

    .line 272
    const/16 v3, 0x20

    .line 273
    .line 274
    if-le v8, v3, :cond_d

    .line 275
    .line 276
    invoke-interface {v13, v6}, Lz0/n;->e(I)Z

    .line 277
    .line 278
    .line 279
    move-result v10

    .line 280
    if-nez v10, :cond_e

    .line 281
    .line 282
    :cond_d
    and-int/lit8 v10, p11, 0x30

    .line 283
    .line 284
    if-ne v10, v3, :cond_f

    .line 285
    .line 286
    :cond_e
    move/from16 v3, v24

    .line 287
    .line 288
    goto :goto_8

    .line 289
    :cond_f
    const/4 v3, 0x0

    .line 290
    :goto_8
    or-int/2addr v0, v3

    .line 291
    invoke-interface {v13, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v3

    .line 295
    or-int/2addr v0, v3

    .line 296
    const/high16 v10, 0x70000000

    .line 297
    .line 298
    and-int v3, p11, v10

    .line 299
    .line 300
    const/high16 v17, 0x30000000

    .line 301
    .line 302
    xor-int v3, v3, v17

    .line 303
    .line 304
    move/from16 v27, v10

    .line 305
    .line 306
    const/high16 v10, 0x20000000

    .line 307
    .line 308
    if-le v3, v10, :cond_10

    .line 309
    .line 310
    invoke-interface {v13, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v3

    .line 314
    if-nez v3, :cond_11

    .line 315
    .line 316
    :cond_10
    and-int v3, p11, v17

    .line 317
    .line 318
    if-ne v3, v10, :cond_12

    .line 319
    .line 320
    :cond_11
    move/from16 v3, v24

    .line 321
    .line 322
    goto :goto_9

    .line 323
    :cond_12
    const/4 v3, 0x0

    .line 324
    :goto_9
    or-int/2addr v0, v3

    .line 325
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    if-nez v0, :cond_13

    .line 330
    .line 331
    if-ne v3, v15, :cond_14

    .line 332
    .line 333
    :cond_13
    new-instance v0, LZb/b;

    .line 334
    .line 335
    move v3, v6

    .line 336
    invoke-direct/range {v0 .. v5}, LZb/b;-><init>(Ljava/lang/String;Loi/q;ILjava/util/List;LZb/f;)V

    .line 337
    .line 338
    .line 339
    invoke-interface {v13, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    move-object v3, v0

    .line 343
    :cond_14
    move-object/from16 v19, v3

    .line 344
    .line 345
    check-cast v19, Loi/a;

    .line 346
    .line 347
    invoke-interface {v13}, Lz0/n;->J()V

    .line 348
    .line 349
    .line 350
    move-object/from16 v3, v16

    .line 351
    .line 352
    const/16 v16, 0x0

    .line 353
    .line 354
    const/16 v17, 0x0

    .line 355
    .line 356
    const/16 v20, 0x1bc

    .line 357
    .line 358
    move-object v0, v15

    .line 359
    move-object v15, v3

    .line 360
    invoke-static/range {v14 .. v20}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 365
    .line 366
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v3

    .line 374
    if-eqz v3, :cond_16

    .line 375
    .line 376
    const v0, 0x231a96d6

    .line 377
    .line 378
    .line 379
    invoke-interface {v13, v0}, Lz0/n;->P(I)V

    .line 380
    .line 381
    .line 382
    if-eqz p9, :cond_15

    .line 383
    .line 384
    const v0, 0x231b0d06

    .line 385
    .line 386
    .line 387
    invoke-interface {v13, v0}, Lz0/n;->P(I)V

    .line 388
    .line 389
    .line 390
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v1

    .line 394
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    sget-object v7, La0/h;->a:La0/g;

    .line 399
    .line 400
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 401
    .line 402
    .line 403
    move-result v10

    .line 404
    move-object v0, v11

    .line 405
    invoke-static/range {v22 .. v22}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 406
    .line 407
    .line 408
    move-result v11

    .line 409
    shl-int/lit8 v3, p11, 0xf

    .line 410
    .line 411
    and-int v14, v3, v27

    .line 412
    .line 413
    const/4 v8, 0x0

    .line 414
    move-object v5, v12

    .line 415
    const/4 v12, 0x1

    .line 416
    move-object v3, v0

    .line 417
    move-object v0, v2

    .line 418
    const/4 v2, 0x0

    .line 419
    move-object v6, v3

    .line 420
    const/4 v3, 0x0

    .line 421
    move-object v9, v6

    .line 422
    const/4 v6, 0x0

    .line 423
    const/16 v15, 0x180

    .line 424
    .line 425
    const/16 v16, 0x14c

    .line 426
    .line 427
    move-object/from16 v29, v5

    .line 428
    .line 429
    move-object/from16 v28, v9

    .line 430
    .line 431
    move-object/from16 p1, v22

    .line 432
    .line 433
    move-object/from16 v5, v25

    .line 434
    .line 435
    move/from16 v9, p5

    .line 436
    .line 437
    invoke-static/range {v0 .. v16}, LVb/L;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZZIZLz0/n;III)V

    .line 438
    .line 439
    .line 440
    invoke-interface {v13}, Lz0/n;->J()V

    .line 441
    .line 442
    .line 443
    goto :goto_a

    .line 444
    :cond_15
    move-object v0, v2

    .line 445
    move-object/from16 v28, v11

    .line 446
    .line 447
    move-object/from16 v29, v12

    .line 448
    .line 449
    move-object/from16 p1, v22

    .line 450
    .line 451
    move-object/from16 v8, v25

    .line 452
    .line 453
    const v1, 0x2323ca98

    .line 454
    .line 455
    .line 456
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 457
    .line 458
    .line 459
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v2

    .line 463
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v3

    .line 467
    invoke-static/range {p1 .. p1}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 468
    .line 469
    .line 470
    move-result v7

    .line 471
    move-object v5, v8

    .line 472
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 473
    .line 474
    .line 475
    move-result v8

    .line 476
    const/4 v12, 0x0

    .line 477
    const/4 v14, 0x0

    .line 478
    const/4 v1, 0x0

    .line 479
    move-object v4, v5

    .line 480
    const/4 v5, 0x0

    .line 481
    const/4 v6, 0x0

    .line 482
    const/4 v9, 0x0

    .line 483
    const/4 v10, 0x0

    .line 484
    const/4 v11, 0x0

    .line 485
    const/16 v15, 0x1e62

    .line 486
    .line 487
    invoke-static/range {v0 .. v15}, LVb/b;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;ZLj7/a;IZLa0/g;LVb/I;Lz1/X;ILz0/n;II)V

    .line 488
    .line 489
    .line 490
    invoke-interface {v13}, Lz0/n;->J()V

    .line 491
    .line 492
    .line 493
    :goto_a
    invoke-interface {v13}, Lz0/n;->J()V

    .line 494
    .line 495
    .line 496
    :goto_b
    move-object/from16 v30, p1

    .line 497
    .line 498
    goto/16 :goto_21

    .line 499
    .line 500
    :cond_16
    move-object/from16 v28, v11

    .line 501
    .line 502
    move-object/from16 v29, v12

    .line 503
    .line 504
    move-object/from16 p1, v22

    .line 505
    .line 506
    move-object/from16 v5, v25

    .line 507
    .line 508
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 509
    .line 510
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object v3

    .line 514
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 515
    .line 516
    .line 517
    move-result v3

    .line 518
    if-eqz v3, :cond_1f

    .line 519
    .line 520
    const v1, 0x232b5a09

    .line 521
    .line 522
    .line 523
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 524
    .line 525
    .line 526
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v3

    .line 530
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v1

    .line 534
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v10

    .line 538
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 539
    .line 540
    .line 541
    move-result v12

    .line 542
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 543
    .line 544
    .line 545
    move-result v11

    .line 546
    move-object v14, v2

    .line 547
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 552
    .line 553
    .line 554
    move-result-object v15

    .line 555
    sget-object v6, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 556
    .line 557
    invoke-interface {v13, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v6

    .line 561
    check-cast v6, Landroid/content/Context;

    .line 562
    .line 563
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 564
    .line 565
    .line 566
    invoke-static {v6}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 567
    .line 568
    .line 569
    move-result v6

    .line 570
    xor-int/lit8 v6, v6, 0x1

    .line 571
    .line 572
    move-object/from16 v15, p1

    .line 573
    .line 574
    invoke-static {v15, v6}, Lq8/G0;->F(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Z

    .line 575
    .line 576
    .line 577
    move-result v6

    .line 578
    invoke-static {v15}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 579
    .line 580
    .line 581
    move-result v16

    .line 582
    move-object/from16 p1, v1

    .line 583
    .line 584
    new-instance v1, LSb/W4;

    .line 585
    .line 586
    move-object/from16 p4, v2

    .line 587
    .line 588
    move-object/from16 p7, v3

    .line 589
    .line 590
    const/4 v2, 0x0

    .line 591
    const/4 v3, 0x6

    .line 592
    invoke-static {v15, v2, v13, v2, v3}, Lue/a;->l(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILz0/n;II)LSb/i5;

    .line 593
    .line 594
    .line 595
    move-result-object v3

    .line 596
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    invoke-direct {v1, v3, v2}, LSb/W4;-><init>(LSb/i5;I)V

    .line 601
    .line 602
    .line 603
    const v2, -0x5171dc4f

    .line 604
    .line 605
    .line 606
    invoke-interface {v13, v2}, Lz0/n;->P(I)V

    .line 607
    .line 608
    .line 609
    const/high16 v2, 0x800000

    .line 610
    .line 611
    if-le v9, v2, :cond_17

    .line 612
    .line 613
    invoke-interface {v13, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 614
    .line 615
    .line 616
    move-result v3

    .line 617
    if-nez v3, :cond_18

    .line 618
    .line 619
    :cond_17
    and-int v3, p11, v21

    .line 620
    .line 621
    if-ne v3, v2, :cond_19

    .line 622
    .line 623
    :cond_18
    move/from16 v2, v24

    .line 624
    .line 625
    :goto_c
    const/16 v3, 0x20

    .line 626
    .line 627
    goto :goto_d

    .line 628
    :cond_19
    const/4 v2, 0x0

    .line 629
    goto :goto_c

    .line 630
    :goto_d
    if-le v8, v3, :cond_1a

    .line 631
    .line 632
    move/from16 v8, p2

    .line 633
    .line 634
    invoke-interface {v13, v8}, Lz0/n;->e(I)Z

    .line 635
    .line 636
    .line 637
    move-result v9

    .line 638
    if-nez v9, :cond_1b

    .line 639
    .line 640
    goto :goto_e

    .line 641
    :cond_1a
    move/from16 v8, p2

    .line 642
    .line 643
    :goto_e
    and-int/lit8 v9, p11, 0x30

    .line 644
    .line 645
    if-ne v9, v3, :cond_1c

    .line 646
    .line 647
    :cond_1b
    move/from16 v23, v24

    .line 648
    .line 649
    goto :goto_f

    .line 650
    :cond_1c
    const/16 v23, 0x0

    .line 651
    .line 652
    :goto_f
    or-int v2, v2, v23

    .line 653
    .line 654
    invoke-interface {v13, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 655
    .line 656
    .line 657
    move-result v3

    .line 658
    or-int/2addr v2, v3

    .line 659
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    move-result-object v3

    .line 663
    if-nez v2, :cond_1d

    .line 664
    .line 665
    if-ne v3, v0, :cond_1e

    .line 666
    .line 667
    :cond_1d
    new-instance v3, LZb/c;

    .line 668
    .line 669
    invoke-direct {v3, v8, v4, v7}, LZb/c;-><init>(ILjava/util/List;Loi/p;)V

    .line 670
    .line 671
    .line 672
    invoke-interface {v13, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 673
    .line 674
    .line 675
    :cond_1e
    check-cast v3, Loi/a;

    .line 676
    .line 677
    invoke-interface {v13}, Lz0/n;->J()V

    .line 678
    .line 679
    .line 680
    shr-int/lit8 v0, p11, 0x9

    .line 681
    .line 682
    and-int/lit8 v20, v0, 0x70

    .line 683
    .line 684
    move-object v7, v10

    .line 685
    const/4 v10, 0x0

    .line 686
    const/16 v19, 0x0

    .line 687
    .line 688
    move-object/from16 v17, v1

    .line 689
    .line 690
    const/4 v1, 0x0

    .line 691
    move-object v4, v5

    .line 692
    const/4 v5, 0x0

    .line 693
    move-object v0, v14

    .line 694
    move v14, v6

    .line 695
    const/4 v6, 0x0

    .line 696
    const/4 v9, 0x0

    .line 697
    const v21, 0x40662

    .line 698
    .line 699
    .line 700
    move-object/from16 v2, p4

    .line 701
    .line 702
    move-object v8, v4

    .line 703
    move-object/from16 v18, v13

    .line 704
    .line 705
    move-object/from16 v30, v15

    .line 706
    .line 707
    move/from16 v15, v16

    .line 708
    .line 709
    move-object/from16 v4, p1

    .line 710
    .line 711
    move-object/from16 v16, v3

    .line 712
    .line 713
    move v13, v11

    .line 714
    move/from16 v11, p5

    .line 715
    .line 716
    move-object/from16 v3, p7

    .line 717
    .line 718
    invoke-static/range {v0 .. v21}, LVb/J0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLj7/a;ZZZZILoi/a;LSb/W4;Lz0/n;III)V

    .line 719
    .line 720
    .line 721
    move-object/from16 v13, v18

    .line 722
    .line 723
    invoke-interface {v13}, Lz0/n;->J()V

    .line 724
    .line 725
    .line 726
    goto/16 :goto_21

    .line 727
    .line 728
    :cond_1f
    move-object/from16 v30, p1

    .line 729
    .line 730
    move-object v14, v2

    .line 731
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->CONCERTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 732
    .line 733
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 734
    .line 735
    .line 736
    move-result-object v2

    .line 737
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 738
    .line 739
    .line 740
    move-result v2

    .line 741
    if-eqz v2, :cond_2c

    .line 742
    .line 743
    const v1, 0x233dad16

    .line 744
    .line 745
    .line 746
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 747
    .line 748
    .line 749
    move-object/from16 v11, v30

    .line 750
    .line 751
    instance-of v1, v11, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 752
    .line 753
    if-nez v1, :cond_20

    .line 754
    .line 755
    invoke-interface {v13}, Lz0/n;->J()V

    .line 756
    .line 757
    .line 758
    invoke-interface {v13}, Lz0/n;->J()V

    .line 759
    .line 760
    .line 761
    return-void

    .line 762
    :cond_20
    move-object v1, v11

    .line 763
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 764
    .line 765
    move-object v2, v1

    .line 766
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Concert;->getStartLocalDateTime()Ljava/time/LocalDateTime;

    .line 767
    .line 768
    .line 769
    move-result-object v1

    .line 770
    if-nez v1, :cond_21

    .line 771
    .line 772
    invoke-interface {v13}, Lz0/n;->J()V

    .line 773
    .line 774
    .line 775
    invoke-interface {v13}, Lz0/n;->J()V

    .line 776
    .line 777
    .line 778
    return-void

    .line 779
    :cond_21
    invoke-virtual {v1}, Ljava/time/LocalDateTime;->getDayOfWeek()Ljava/time/DayOfWeek;

    .line 780
    .line 781
    .line 782
    move-result-object v3

    .line 783
    sget-object v5, Ljava/time/format/TextStyle;->FULL_STANDALONE:Ljava/time/format/TextStyle;

    .line 784
    .line 785
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 786
    .line 787
    .line 788
    move-result-object v6

    .line 789
    invoke-virtual {v3, v5, v6}, Ljava/time/DayOfWeek;->getDisplayName(Ljava/time/format/TextStyle;Ljava/util/Locale;)Ljava/lang/String;

    .line 790
    .line 791
    .line 792
    move-result-object v3

    .line 793
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 794
    .line 795
    invoke-interface {v13, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 796
    .line 797
    .line 798
    move-result-object v5

    .line 799
    check-cast v5, Landroid/content/Context;

    .line 800
    .line 801
    const/4 v6, 0x0

    .line 802
    invoke-static {v5, v1, v6}, Lcom/apple/android/music/utils/i;->o(Landroid/content/Context;Ljava/time/LocalDateTime;Z)Ljava/lang/String;

    .line 803
    .line 804
    .line 805
    move-result-object v5

    .line 806
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Concert;->getVenue()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 807
    .line 808
    .line 809
    move-result-object v10

    .line 810
    if-eqz v10, :cond_22

    .line 811
    .line 812
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 813
    .line 814
    .line 815
    move-result-object v10

    .line 816
    if-eqz v10, :cond_22

    .line 817
    .line 818
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStructuredAddress()Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;

    .line 819
    .line 820
    .line 821
    move-result-object v10

    .line 822
    if-eqz v10, :cond_22

    .line 823
    .line 824
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;->getCity()Ljava/lang/String;

    .line 825
    .line 826
    .line 827
    move-result-object v10

    .line 828
    goto :goto_10

    .line 829
    :cond_22
    const/4 v10, 0x0

    .line 830
    :goto_10
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Concert;->getVenue()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 831
    .line 832
    .line 833
    move-result-object v2

    .line 834
    if-eqz v2, :cond_23

    .line 835
    .line 836
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 837
    .line 838
    .line 839
    move-result-object v2

    .line 840
    move-object/from16 v31, v3

    .line 841
    .line 842
    move-object v3, v2

    .line 843
    move-object/from16 v2, v31

    .line 844
    .line 845
    goto :goto_11

    .line 846
    :cond_23
    move-object v2, v3

    .line 847
    const/4 v3, 0x0

    .line 848
    :goto_11
    invoke-virtual/range {p0 .. p0}, LZb/f;->b()Z

    .line 849
    .line 850
    .line 851
    move-result v12

    .line 852
    const v15, -0x517133cf

    .line 853
    .line 854
    .line 855
    invoke-interface {v13, v15}, Lz0/n;->P(I)V

    .line 856
    .line 857
    .line 858
    const/high16 v15, 0x800000

    .line 859
    .line 860
    if-le v9, v15, :cond_24

    .line 861
    .line 862
    invoke-interface {v13, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 863
    .line 864
    .line 865
    move-result v9

    .line 866
    if-nez v9, :cond_25

    .line 867
    .line 868
    :cond_24
    and-int v9, p11, v21

    .line 869
    .line 870
    if-ne v9, v15, :cond_26

    .line 871
    .line 872
    :cond_25
    move/from16 v9, v24

    .line 873
    .line 874
    :goto_12
    const/16 v15, 0x20

    .line 875
    .line 876
    goto :goto_13

    .line 877
    :cond_26
    move v9, v6

    .line 878
    goto :goto_12

    .line 879
    :goto_13
    if-le v8, v15, :cond_27

    .line 880
    .line 881
    move/from16 v8, p2

    .line 882
    .line 883
    invoke-interface {v13, v8}, Lz0/n;->e(I)Z

    .line 884
    .line 885
    .line 886
    move-result v16

    .line 887
    if-nez v16, :cond_28

    .line 888
    .line 889
    goto :goto_14

    .line 890
    :cond_27
    move/from16 v8, p2

    .line 891
    .line 892
    :goto_14
    and-int/lit8 v6, p11, 0x30

    .line 893
    .line 894
    if-ne v6, v15, :cond_29

    .line 895
    .line 896
    :cond_28
    move/from16 v23, v24

    .line 897
    .line 898
    goto :goto_15

    .line 899
    :cond_29
    const/16 v23, 0x0

    .line 900
    .line 901
    :goto_15
    or-int v6, v9, v23

    .line 902
    .line 903
    invoke-interface {v13, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 904
    .line 905
    .line 906
    move-result v9

    .line 907
    or-int/2addr v6, v9

    .line 908
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 909
    .line 910
    .line 911
    move-result-object v9

    .line 912
    if-nez v6, :cond_2a

    .line 913
    .line 914
    if-ne v9, v0, :cond_2b

    .line 915
    .line 916
    :cond_2a
    new-instance v9, LZb/d;

    .line 917
    .line 918
    const/4 v0, 0x0

    .line 919
    invoke-direct {v9, v7, v8, v4, v0}, LZb/d;-><init>(Loi/p;ILjava/util/List;I)V

    .line 920
    .line 921
    .line 922
    invoke-interface {v13, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 923
    .line 924
    .line 925
    :cond_2b
    check-cast v9, Loi/a;

    .line 926
    .line 927
    invoke-interface {v13}, Lz0/n;->J()V

    .line 928
    .line 929
    .line 930
    const/4 v0, 0x6

    .line 931
    shl-int/lit8 v0, p11, 0x6

    .line 932
    .line 933
    and-int v0, v0, v26

    .line 934
    .line 935
    move/from16 v6, p5

    .line 936
    .line 937
    move-object v4, v2

    .line 938
    move-object v2, v10

    .line 939
    move v7, v12

    .line 940
    move v10, v0

    .line 941
    move v12, v8

    .line 942
    move-object v8, v9

    .line 943
    move-object v9, v13

    .line 944
    move-object v0, v14

    .line 945
    invoke-static/range {v0 .. v10}, Lk8/Z1;->a(LO0/i;Ljava/time/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLoi/a;Lz0/n;I)V

    .line 946
    .line 947
    .line 948
    invoke-interface {v13}, Lz0/n;->J()V

    .line 949
    .line 950
    .line 951
    move-object/from16 v30, v11

    .line 952
    .line 953
    goto/16 :goto_21

    .line 954
    .line 955
    :cond_2c
    move/from16 v12, p2

    .line 956
    .line 957
    move-object/from16 v11, v30

    .line 958
    .line 959
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->STATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 960
    .line 961
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 962
    .line 963
    .line 964
    move-result-object v2

    .line 965
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 966
    .line 967
    .line 968
    move-result v2

    .line 969
    if-eqz v2, :cond_3b

    .line 970
    .line 971
    const v1, 0x234dca06

    .line 972
    .line 973
    .line 974
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 975
    .line 976
    .line 977
    if-eqz p9, :cond_35

    .line 978
    .line 979
    const v1, 0x234e245c

    .line 980
    .line 981
    .line 982
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 983
    .line 984
    .line 985
    invoke-static {v11}, Loa/g;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 986
    .line 987
    .line 988
    move-result-object v1

    .line 989
    move-object/from16 v2, v28

    .line 990
    .line 991
    iput-object v1, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 992
    .line 993
    invoke-static {v11}, Loa/g;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 994
    .line 995
    .line 996
    move-result-object v1

    .line 997
    move-object/from16 v3, v29

    .line 998
    .line 999
    iput-object v1, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1000
    .line 1001
    invoke-static {v11}, Loa/g;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v1

    .line 1005
    iget-object v6, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1006
    .line 1007
    check-cast v6, Ljava/lang/String;

    .line 1008
    .line 1009
    iget-object v10, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1010
    .line 1011
    check-cast v10, Ljava/lang/String;

    .line 1012
    .line 1013
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v15

    .line 1017
    move-object/from16 v16, v10

    .line 1018
    .line 1019
    invoke-static {v11}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1020
    .line 1021
    .line 1022
    move-result v10

    .line 1023
    move-object/from16 v17, v14

    .line 1024
    .line 1025
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1026
    .line 1027
    .line 1028
    move-result v14

    .line 1029
    move-object/from16 p1, v1

    .line 1030
    .line 1031
    const v1, -0x5170b287

    .line 1032
    .line 1033
    .line 1034
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 1035
    .line 1036
    .line 1037
    const/high16 v1, 0x800000

    .line 1038
    .line 1039
    if-le v9, v1, :cond_2d

    .line 1040
    .line 1041
    invoke-interface {v13, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1042
    .line 1043
    .line 1044
    move-result v9

    .line 1045
    if-nez v9, :cond_2e

    .line 1046
    .line 1047
    :cond_2d
    and-int v9, p11, v21

    .line 1048
    .line 1049
    if-ne v9, v1, :cond_2f

    .line 1050
    .line 1051
    :cond_2e
    move/from16 v1, v24

    .line 1052
    .line 1053
    :goto_16
    const/16 v9, 0x20

    .line 1054
    .line 1055
    goto :goto_17

    .line 1056
    :cond_2f
    const/4 v1, 0x0

    .line 1057
    goto :goto_16

    .line 1058
    :goto_17
    if-le v8, v9, :cond_30

    .line 1059
    .line 1060
    invoke-interface {v13, v12}, Lz0/n;->e(I)Z

    .line 1061
    .line 1062
    .line 1063
    move-result v8

    .line 1064
    if-nez v8, :cond_31

    .line 1065
    .line 1066
    :cond_30
    and-int/lit8 v8, p11, 0x30

    .line 1067
    .line 1068
    if-ne v8, v9, :cond_32

    .line 1069
    .line 1070
    :cond_31
    move/from16 v8, v24

    .line 1071
    .line 1072
    goto :goto_18

    .line 1073
    :cond_32
    const/4 v8, 0x0

    .line 1074
    :goto_18
    or-int/2addr v1, v8

    .line 1075
    invoke-interface {v13, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1076
    .line 1077
    .line 1078
    move-result v8

    .line 1079
    or-int/2addr v1, v8

    .line 1080
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v8

    .line 1084
    if-nez v1, :cond_33

    .line 1085
    .line 1086
    if-ne v8, v0, :cond_34

    .line 1087
    .line 1088
    :cond_33
    new-instance v8, LZb/e;

    .line 1089
    .line 1090
    const/4 v0, 0x0

    .line 1091
    invoke-direct {v8, v7, v12, v4, v0}, LZb/e;-><init>(Loi/p;ILjava/util/List;I)V

    .line 1092
    .line 1093
    .line 1094
    invoke-interface {v13, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1095
    .line 1096
    .line 1097
    :cond_34
    check-cast v8, Loi/a;

    .line 1098
    .line 1099
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1100
    .line 1101
    .line 1102
    shl-int/lit8 v0, p11, 0xf

    .line 1103
    .line 1104
    and-int v0, v0, v27

    .line 1105
    .line 1106
    move-object/from16 v22, v11

    .line 1107
    .line 1108
    move-object v11, v8

    .line 1109
    const/4 v8, 0x0

    .line 1110
    const/4 v13, 0x0

    .line 1111
    move-object/from16 v29, v3

    .line 1112
    .line 1113
    const/4 v3, 0x0

    .line 1114
    move-object v4, v2

    .line 1115
    move-object v2, v6

    .line 1116
    const/4 v6, 0x0

    .line 1117
    const/4 v7, 0x0

    .line 1118
    move-object/from16 v12, v16

    .line 1119
    .line 1120
    move/from16 v16, v0

    .line 1121
    .line 1122
    move-object/from16 v0, v17

    .line 1123
    .line 1124
    const/16 v17, 0xc00

    .line 1125
    .line 1126
    const/16 v18, 0x1c8

    .line 1127
    .line 1128
    move-object/from16 v1, p1

    .line 1129
    .line 1130
    move/from16 v9, p5

    .line 1131
    .line 1132
    move-object/from16 v28, v4

    .line 1133
    .line 1134
    move-object v4, v15

    .line 1135
    move-object/from16 p1, v22

    .line 1136
    .line 1137
    move-object/from16 v15, p10

    .line 1138
    .line 1139
    invoke-static/range {v0 .. v18}, LVb/D;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZILoi/a;Ljava/lang/String;ZZLz0/n;III)V

    .line 1140
    .line 1141
    .line 1142
    move-object v13, v15

    .line 1143
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1144
    .line 1145
    .line 1146
    goto/16 :goto_1e

    .line 1147
    .line 1148
    :cond_35
    move-object/from16 p1, v11

    .line 1149
    .line 1150
    move-object v0, v14

    .line 1151
    const v1, 0x235cc4d2

    .line 1152
    .line 1153
    .line 1154
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 1155
    .line 1156
    .line 1157
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v3

    .line 1161
    const v1, -0xde4e83f

    .line 1162
    .line 1163
    .line 1164
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 1165
    .line 1166
    .line 1167
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 1168
    .line 1169
    .line 1170
    move-result-object v1

    .line 1171
    if-nez v1, :cond_3a

    .line 1172
    .line 1173
    const v1, 0x72906026

    .line 1174
    .line 1175
    .line 1176
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 1177
    .line 1178
    .line 1179
    move-object/from16 v2, p1

    .line 1180
    .line 1181
    instance-of v1, v2, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 1182
    .line 1183
    if-eqz v1, :cond_36

    .line 1184
    .line 1185
    move-object v8, v2

    .line 1186
    check-cast v8, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 1187
    .line 1188
    goto :goto_19

    .line 1189
    :cond_36
    const/4 v8, 0x0

    .line 1190
    :goto_19
    if-eqz v8, :cond_37

    .line 1191
    .line 1192
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v1

    .line 1196
    if-eqz v1, :cond_37

    .line 1197
    .line 1198
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v1

    .line 1202
    goto :goto_1a

    .line 1203
    :cond_37
    const/4 v1, 0x0

    .line 1204
    :goto_1a
    if-eqz v1, :cond_39

    .line 1205
    .line 1206
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 1207
    .line 1208
    .line 1209
    move-result v1

    .line 1210
    if-nez v1, :cond_38

    .line 1211
    .line 1212
    goto :goto_1b

    .line 1213
    :cond_38
    const/4 v9, 0x0

    .line 1214
    goto :goto_1c

    .line 1215
    :cond_39
    :goto_1b
    const v1, 0x7f14085a

    .line 1216
    .line 1217
    .line 1218
    invoke-static {v13, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v9

    .line 1222
    :goto_1c
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1223
    .line 1224
    .line 1225
    move-object v4, v9

    .line 1226
    goto :goto_1d

    .line 1227
    :cond_3a
    move-object/from16 v2, p1

    .line 1228
    .line 1229
    move-object v4, v1

    .line 1230
    :goto_1d
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1231
    .line 1232
    .line 1233
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1234
    .line 1235
    .line 1236
    move-result-object v6

    .line 1237
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 1238
    .line 1239
    .line 1240
    move-result v9

    .line 1241
    invoke-static {v2}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1242
    .line 1243
    .line 1244
    move-result v13

    .line 1245
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1246
    .line 1247
    .line 1248
    move-result v11

    .line 1249
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1250
    .line 1251
    .line 1252
    move-result v12

    .line 1253
    const/16 v18, 0x0

    .line 1254
    .line 1255
    const/16 v20, 0x0

    .line 1256
    .line 1257
    const/4 v1, 0x0

    .line 1258
    move-object/from16 v22, v2

    .line 1259
    .line 1260
    const/4 v2, 0x0

    .line 1261
    move-object v8, v5

    .line 1262
    const/4 v5, 0x0

    .line 1263
    const/4 v7, 0x0

    .line 1264
    const/4 v10, 0x0

    .line 1265
    const/4 v14, 0x0

    .line 1266
    const/4 v15, 0x0

    .line 1267
    const/16 v16, 0x0

    .line 1268
    .line 1269
    const/16 v17, 0x0

    .line 1270
    .line 1271
    const/16 v21, 0x0

    .line 1272
    .line 1273
    move-object/from16 v30, v22

    .line 1274
    .line 1275
    const v22, 0x7c4a6

    .line 1276
    .line 1277
    .line 1278
    move-object/from16 v19, p10

    .line 1279
    .line 1280
    move-object/from16 p1, v30

    .line 1281
    .line 1282
    invoke-static/range {v0 .. v22}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 1283
    .line 1284
    .line 1285
    move-object/from16 v13, v19

    .line 1286
    .line 1287
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1288
    .line 1289
    .line 1290
    :goto_1e
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1291
    .line 1292
    .line 1293
    goto/16 :goto_b

    .line 1294
    .line 1295
    :cond_3b
    move-object/from16 p1, v11

    .line 1296
    .line 1297
    move-object v0, v14

    .line 1298
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->APPLE_CURATORS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 1299
    .line 1300
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v2

    .line 1304
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1305
    .line 1306
    .line 1307
    move-result v2

    .line 1308
    if-nez v2, :cond_3d

    .line 1309
    .line 1310
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->CURATORS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 1311
    .line 1312
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 1313
    .line 1314
    .line 1315
    move-result-object v2

    .line 1316
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1317
    .line 1318
    .line 1319
    move-result v1

    .line 1320
    if-eqz v1, :cond_3c

    .line 1321
    .line 1322
    goto :goto_1f

    .line 1323
    :cond_3c
    const v1, 0x237ba85d

    .line 1324
    .line 1325
    .line 1326
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 1327
    .line 1328
    .line 1329
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1330
    .line 1331
    .line 1332
    move-result-object v3

    .line 1333
    move-object/from16 v1, p0

    .line 1334
    .line 1335
    move-object/from16 v2, p1

    .line 1336
    .line 1337
    invoke-virtual {v1, v2}, LZb/f;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 1338
    .line 1339
    .line 1340
    move-result-object v4

    .line 1341
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v6

    .line 1345
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 1346
    .line 1347
    .line 1348
    move-result v9

    .line 1349
    invoke-static {v2}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1350
    .line 1351
    .line 1352
    move-result v13

    .line 1353
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1354
    .line 1355
    .line 1356
    move-result v11

    .line 1357
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1358
    .line 1359
    .line 1360
    move-result v12

    .line 1361
    const/16 v18, 0x0

    .line 1362
    .line 1363
    const/16 v20, 0x0

    .line 1364
    .line 1365
    const/4 v1, 0x0

    .line 1366
    move-object/from16 v22, v2

    .line 1367
    .line 1368
    const/4 v2, 0x0

    .line 1369
    move-object v8, v5

    .line 1370
    const/4 v5, 0x0

    .line 1371
    const/4 v7, 0x0

    .line 1372
    const/4 v10, 0x0

    .line 1373
    const/4 v14, 0x0

    .line 1374
    const/4 v15, 0x0

    .line 1375
    const/16 v16, 0x0

    .line 1376
    .line 1377
    const/16 v17, 0x0

    .line 1378
    .line 1379
    const/16 v21, 0x0

    .line 1380
    .line 1381
    move-object/from16 v30, v22

    .line 1382
    .line 1383
    const v22, 0x7c4a6

    .line 1384
    .line 1385
    .line 1386
    move-object/from16 v19, p10

    .line 1387
    .line 1388
    move-object/from16 p1, v30

    .line 1389
    .line 1390
    invoke-static/range {v0 .. v22}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 1391
    .line 1392
    .line 1393
    move-object/from16 v13, v19

    .line 1394
    .line 1395
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1396
    .line 1397
    .line 1398
    goto/16 :goto_21

    .line 1399
    .line 1400
    :cond_3d
    :goto_1f
    const v1, 0x23685deb

    .line 1401
    .line 1402
    .line 1403
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 1404
    .line 1405
    .line 1406
    if-eqz p9, :cond_3e

    .line 1407
    .line 1408
    const v1, 0x2368bb86

    .line 1409
    .line 1410
    .line 1411
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 1412
    .line 1413
    .line 1414
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1415
    .line 1416
    .line 1417
    move-result-object v1

    .line 1418
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1419
    .line 1420
    .line 1421
    move-result-object v4

    .line 1422
    sget-object v7, La0/h;->a:La0/g;

    .line 1423
    .line 1424
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1425
    .line 1426
    .line 1427
    move-result v10

    .line 1428
    invoke-static/range {p1 .. p1}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1429
    .line 1430
    .line 1431
    move-result v11

    .line 1432
    shl-int/lit8 v2, p11, 0xf

    .line 1433
    .line 1434
    and-int v14, v2, v27

    .line 1435
    .line 1436
    const/4 v8, 0x0

    .line 1437
    const/4 v12, 0x1

    .line 1438
    const/4 v2, 0x0

    .line 1439
    const/4 v3, 0x0

    .line 1440
    const/4 v6, 0x0

    .line 1441
    const/16 v15, 0x180

    .line 1442
    .line 1443
    const/16 v16, 0x14c

    .line 1444
    .line 1445
    move/from16 v9, p5

    .line 1446
    .line 1447
    invoke-static/range {v0 .. v16}, LVb/L;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZZIZLz0/n;III)V

    .line 1448
    .line 1449
    .line 1450
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1451
    .line 1452
    .line 1453
    move-object/from16 v30, p1

    .line 1454
    .line 1455
    goto :goto_20

    .line 1456
    :cond_3e
    const v1, 0x237191ad

    .line 1457
    .line 1458
    .line 1459
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 1460
    .line 1461
    .line 1462
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1463
    .line 1464
    .line 1465
    move-result-object v3

    .line 1466
    move-object/from16 v1, p0

    .line 1467
    .line 1468
    move-object/from16 v2, p1

    .line 1469
    .line 1470
    invoke-virtual {v1, v2}, LZb/f;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 1471
    .line 1472
    .line 1473
    move-result-object v4

    .line 1474
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v6

    .line 1478
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 1479
    .line 1480
    .line 1481
    move-result v9

    .line 1482
    invoke-static {v2}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1483
    .line 1484
    .line 1485
    move-result v13

    .line 1486
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1487
    .line 1488
    .line 1489
    move-result v11

    .line 1490
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1491
    .line 1492
    .line 1493
    move-result v12

    .line 1494
    const/16 v18, 0x0

    .line 1495
    .line 1496
    const/16 v20, 0x0

    .line 1497
    .line 1498
    const/4 v1, 0x0

    .line 1499
    move-object/from16 v22, v2

    .line 1500
    .line 1501
    const/4 v2, 0x0

    .line 1502
    move-object v8, v5

    .line 1503
    const/4 v5, 0x0

    .line 1504
    const/4 v7, 0x0

    .line 1505
    const/4 v10, 0x0

    .line 1506
    const/4 v14, 0x0

    .line 1507
    const/4 v15, 0x0

    .line 1508
    const/16 v16, 0x0

    .line 1509
    .line 1510
    const/16 v17, 0x0

    .line 1511
    .line 1512
    const/16 v21, 0x0

    .line 1513
    .line 1514
    move-object/from16 v30, v22

    .line 1515
    .line 1516
    const v22, 0x7c4a6

    .line 1517
    .line 1518
    .line 1519
    move-object/from16 v19, p10

    .line 1520
    .line 1521
    invoke-static/range {v0 .. v22}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 1522
    .line 1523
    .line 1524
    move-object/from16 v13, v19

    .line 1525
    .line 1526
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1527
    .line 1528
    .line 1529
    :goto_20
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1530
    .line 1531
    .line 1532
    :goto_21
    invoke-virtual/range {p0 .. p0}, LZb/f;->e()Z

    .line 1533
    .line 1534
    .line 1535
    move-result v0

    .line 1536
    if-eqz v0, :cond_3f

    .line 1537
    .line 1538
    sget-object v0, LRb/n;->i:Lz0/E1;

    .line 1539
    .line 1540
    invoke-interface {v13, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 1541
    .line 1542
    .line 1543
    move-result-object v0

    .line 1544
    check-cast v0, LN8/q;

    .line 1545
    .line 1546
    invoke-interface {v0}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 1547
    .line 1548
    .line 1549
    move-result-object v7

    .line 1550
    invoke-virtual/range {v30 .. v30}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1551
    .line 1552
    .line 1553
    move-result-object v9

    .line 1554
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1555
    .line 1556
    .line 1557
    move-result-object v10

    .line 1558
    invoke-static/range {p9 .. p9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1559
    .line 1560
    .line 1561
    move-result-object v11

    .line 1562
    new-instance v0, LZb/f$a;

    .line 1563
    .line 1564
    const/4 v8, 0x0

    .line 1565
    move-object/from16 v3, p0

    .line 1566
    .line 1567
    move/from16 v6, p2

    .line 1568
    .line 1569
    move-object/from16 v1, p6

    .line 1570
    .line 1571
    move-object/from16 v4, v28

    .line 1572
    .line 1573
    move-object/from16 v5, v29

    .line 1574
    .line 1575
    move-object/from16 v2, v30

    .line 1576
    .line 1577
    invoke-direct/range {v0 .. v8}, LZb/f$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;LZb/f;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;ILN8/d;Lkotlin/coroutines/Continuation;)V

    .line 1578
    .line 1579
    .line 1580
    invoke-static {v9, v10, v11, v0, v13}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1581
    .line 1582
    .line 1583
    :cond_3f
    invoke-interface {v13}, Lz0/n;->J()V

    .line 1584
    .line 1585
    .line 1586
    return-void
.end method

.method public b()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public e()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
