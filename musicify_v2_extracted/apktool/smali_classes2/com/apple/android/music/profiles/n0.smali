.class public final Lcom/apple/android/music/profiles/n0;
.super LZb/f;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "latest-releases"

    .line 2
    .line 3
    invoke-static {v0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/apple/android/music/profiles/n0;->a:Ljava/util/Set;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
    .locals 30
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
    move-object/from16 v3, p3

    .line 4
    .line 5
    move-object/from16 v7, p7

    .line 6
    .line 7
    move-object/from16 v8, p8

    .line 8
    .line 9
    move-object/from16 v10, p10

    .line 10
    .line 11
    const-string v0, "modifier"

    .line 12
    .line 13
    move-object/from16 v1, p1

    .line 14
    .line 15
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "entities"

    .line 19
    .line 20
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "gridType"

    .line 24
    .line 25
    move-object/from16 v4, p4

    .line 26
    .line 27
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "onClicked"

    .line 31
    .line 32
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "onLongClicked"

    .line 36
    .line 37
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const v0, 0x2b2840b3

    .line 41
    .line 42
    .line 43
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    move-object v13, v0

    .line 51
    check-cast v13, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    instance-of v14, v13, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 54
    .line 55
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 56
    .line 57
    const/high16 v16, 0x70000000

    .line 58
    .line 59
    const-string v0, "contents"

    .line 60
    .line 61
    const/high16 v17, 0x30000000

    .line 62
    .line 63
    if-eqz v14, :cond_2e

    .line 64
    .line 65
    const v11, 0x4b4accc0    # 1.3290688E7f

    .line 66
    .line 67
    .line 68
    invoke-interface {v10, v11}, Lz0/n;->P(I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 72
    .line 73
    .line 74
    move-result-object v11

    .line 75
    if-eqz v11, :cond_0

    .line 76
    .line 77
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialElementKind()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v11

    .line 81
    if-eqz v11, :cond_0

    .line 82
    .line 83
    invoke-static {v11}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v11

    .line 91
    goto :goto_0

    .line 92
    :cond_0
    const/4 v11, 0x0

    .line 93
    :goto_0
    check-cast v3, Ljava/lang/Iterable;

    .line 94
    .line 95
    new-instance v5, Ljava/util/ArrayList;

    .line 96
    .line 97
    const/16 v9, 0xa

    .line 98
    .line 99
    invoke-static {v3, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    invoke-direct {v5, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 104
    .line 105
    .line 106
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 111
    .line 112
    .line 113
    move-result v9

    .line 114
    if-eqz v9, :cond_4

    .line 115
    .line 116
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 121
    .line 122
    instance-of v6, v9, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 123
    .line 124
    if-eqz v6, :cond_1

    .line 125
    .line 126
    move-object v6, v9

    .line 127
    check-cast v6, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_1
    const/4 v6, 0x0

    .line 131
    :goto_2
    if-eqz v6, :cond_3

    .line 132
    .line 133
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    if-eqz v6, :cond_3

    .line 138
    .line 139
    invoke-interface {v6, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 144
    .line 145
    if-eqz v6, :cond_3

    .line 146
    .line 147
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    if-eqz v6, :cond_3

    .line 152
    .line 153
    invoke-static {v6}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 158
    .line 159
    if-nez v6, :cond_2

    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_2
    move-object v9, v6

    .line 163
    :cond_3
    :goto_3
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_4
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    move-object v6, v3

    .line 172
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 173
    .line 174
    const/16 v9, 0x140

    .line 175
    .line 176
    const/16 v3, 0x13d

    .line 177
    .line 178
    if-nez v11, :cond_5

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_5
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 182
    .line 183
    .line 184
    move-result v12

    .line 185
    if-eq v12, v3, :cond_7

    .line 186
    .line 187
    :goto_4
    if-nez v11, :cond_6

    .line 188
    .line 189
    goto :goto_5

    .line 190
    :cond_6
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 191
    .line 192
    .line 193
    move-result v12

    .line 194
    if-ne v12, v9, :cond_8

    .line 195
    .line 196
    :cond_7
    const/16 v12, 0x20

    .line 197
    .line 198
    move-object/from16 v21, v0

    .line 199
    .line 200
    move-object v4, v5

    .line 201
    move-object v0, v8

    .line 202
    move-object v8, v7

    .line 203
    move-object/from16 v7, p0

    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_8
    :goto_5
    const v3, 0x4b6f8ce3    # 1.5699171E7f

    .line 207
    .line 208
    .line 209
    invoke-interface {v10, v3}, Lz0/n;->P(I)V

    .line 210
    .line 211
    .line 212
    const v3, 0x7ffffc7e

    .line 213
    .line 214
    .line 215
    and-int v11, p11, v3

    .line 216
    .line 217
    move-object/from16 v6, p6

    .line 218
    .line 219
    move/from16 v9, p9

    .line 220
    .line 221
    move-object/from16 v21, v0

    .line 222
    .line 223
    move-object v3, v5

    .line 224
    const/16 v12, 0x20

    .line 225
    .line 226
    move-object/from16 v0, p0

    .line 227
    .line 228
    move/from16 v5, p5

    .line 229
    .line 230
    invoke-virtual/range {v0 .. v11}, Lcom/apple/android/music/profiles/n0;->f(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 231
    .line 232
    .line 233
    move-object v7, v0

    .line 234
    invoke-interface {v10}, Lz0/n;->J()V

    .line 235
    .line 236
    .line 237
    move-object/from16 v18, v13

    .line 238
    .line 239
    const/high16 v13, 0x20000000

    .line 240
    .line 241
    const/16 v19, 0x1

    .line 242
    .line 243
    const/16 v20, 0x0

    .line 244
    .line 245
    goto/16 :goto_1b

    .line 246
    .line 247
    :goto_6
    const v1, 0x4b525224    # 1.3783588E7f

    .line 248
    .line 249
    .line 250
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 251
    .line 252
    .line 253
    sget-object v1, Lp1/o0;->l:Lz0/E1;

    .line 254
    .line 255
    invoke-interface {v10, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    check-cast v1, Ld1/a;

    .line 260
    .line 261
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    if-eqz v5, :cond_9

    .line 266
    .line 267
    invoke-static {v5}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 268
    .line 269
    .line 270
    move-result v5

    .line 271
    move-object/from16 v18, v4

    .line 272
    .line 273
    invoke-static {v5}, LF3/m;->c(I)J

    .line 274
    .line 275
    .line 276
    move-result-wide v3

    .line 277
    new-instance v5, LV0/y;

    .line 278
    .line 279
    invoke-direct {v5, v3, v4}, LV0/y;-><init>(J)V

    .line 280
    .line 281
    .line 282
    move-object/from16 v22, v5

    .line 283
    .line 284
    goto :goto_7

    .line 285
    :cond_9
    move-object/from16 v18, v4

    .line 286
    .line 287
    const/16 v22, 0x0

    .line 288
    .line 289
    :goto_7
    sget-object v23, LO0/i$a;->a:LO0/i$a;

    .line 290
    .line 291
    const v3, -0xe15bf5b

    .line 292
    .line 293
    .line 294
    invoke-interface {v10, v3}, Lz0/n;->P(I)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    if-ne v3, v15, :cond_a

    .line 302
    .line 303
    invoke-static {v10}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    :cond_a
    move-object/from16 v24, v3

    .line 308
    .line 309
    check-cast v24, LQ/k;

    .line 310
    .line 311
    invoke-interface {v10}, Lz0/n;->J()V

    .line 312
    .line 313
    .line 314
    const v3, -0xe15ddfa

    .line 315
    .line 316
    .line 317
    invoke-interface {v10, v3}, Lz0/n;->P(I)V

    .line 318
    .line 319
    .line 320
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    const/high16 v4, 0x1c00000

    .line 325
    .line 326
    and-int v4, p11, v4

    .line 327
    .line 328
    const/high16 v5, 0xc00000

    .line 329
    .line 330
    xor-int/2addr v4, v5

    .line 331
    move/from16 p1, v5

    .line 332
    .line 333
    const/high16 v5, 0x800000

    .line 334
    .line 335
    if-le v4, v5, :cond_b

    .line 336
    .line 337
    invoke-interface {v10, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result v4

    .line 341
    if-nez v4, :cond_c

    .line 342
    .line 343
    :cond_b
    and-int v4, p11, p1

    .line 344
    .line 345
    if-ne v4, v5, :cond_d

    .line 346
    .line 347
    :cond_c
    const/4 v4, 0x1

    .line 348
    goto :goto_8

    .line 349
    :cond_d
    const/4 v4, 0x0

    .line 350
    :goto_8
    or-int/2addr v3, v4

    .line 351
    and-int/lit8 v4, p11, 0x70

    .line 352
    .line 353
    xor-int/lit8 v4, v4, 0x30

    .line 354
    .line 355
    if-le v4, v12, :cond_e

    .line 356
    .line 357
    invoke-interface {v10, v2}, Lz0/n;->e(I)Z

    .line 358
    .line 359
    .line 360
    move-result v5

    .line 361
    if-nez v5, :cond_f

    .line 362
    .line 363
    :cond_e
    and-int/lit8 v5, p11, 0x30

    .line 364
    .line 365
    if-ne v5, v12, :cond_10

    .line 366
    .line 367
    :cond_f
    const/4 v5, 0x1

    .line 368
    goto :goto_9

    .line 369
    :cond_10
    const/4 v5, 0x0

    .line 370
    :goto_9
    or-int/2addr v3, v5

    .line 371
    move-object/from16 v5, v18

    .line 372
    .line 373
    invoke-interface {v10, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result v18

    .line 377
    or-int v3, v3, v18

    .line 378
    .line 379
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v9

    .line 383
    if-nez v3, :cond_12

    .line 384
    .line 385
    if-ne v9, v15, :cond_11

    .line 386
    .line 387
    goto :goto_a

    .line 388
    :cond_11
    move-object v3, v5

    .line 389
    move-object v0, v9

    .line 390
    move v9, v4

    .line 391
    goto :goto_b

    .line 392
    :cond_12
    :goto_a
    new-instance v0, Lcom/apple/android/music/profiles/g0;

    .line 393
    .line 394
    move-object v3, v5

    .line 395
    const/4 v5, 0x0

    .line 396
    move v9, v4

    .line 397
    move-object v4, v3

    .line 398
    move v3, v2

    .line 399
    move-object/from16 v2, p8

    .line 400
    .line 401
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/g0;-><init>(Ld1/a;Loi/p;ILjava/util/List;I)V

    .line 402
    .line 403
    .line 404
    move v2, v3

    .line 405
    move-object v3, v4

    .line 406
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 407
    .line 408
    .line 409
    :goto_b
    move-object/from16 v27, v0

    .line 410
    .line 411
    check-cast v27, Loi/a;

    .line 412
    .line 413
    invoke-interface {v10}, Lz0/n;->J()V

    .line 414
    .line 415
    .line 416
    const v0, -0xe15f517

    .line 417
    .line 418
    .line 419
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 420
    .line 421
    .line 422
    const/high16 v0, 0x380000

    .line 423
    .line 424
    and-int v0, p11, v0

    .line 425
    .line 426
    const/high16 v1, 0x180000

    .line 427
    .line 428
    xor-int/2addr v0, v1

    .line 429
    const/high16 v4, 0x100000

    .line 430
    .line 431
    if-le v0, v4, :cond_13

    .line 432
    .line 433
    invoke-interface {v10, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-result v0

    .line 437
    if-nez v0, :cond_14

    .line 438
    .line 439
    :cond_13
    and-int v0, p11, v1

    .line 440
    .line 441
    if-ne v0, v4, :cond_15

    .line 442
    .line 443
    :cond_14
    const/4 v0, 0x1

    .line 444
    goto :goto_c

    .line 445
    :cond_15
    const/4 v0, 0x0

    .line 446
    :goto_c
    if-le v9, v12, :cond_16

    .line 447
    .line 448
    invoke-interface {v10, v2}, Lz0/n;->e(I)Z

    .line 449
    .line 450
    .line 451
    move-result v1

    .line 452
    if-nez v1, :cond_17

    .line 453
    .line 454
    :cond_16
    and-int/lit8 v1, p11, 0x30

    .line 455
    .line 456
    if-ne v1, v12, :cond_18

    .line 457
    .line 458
    :cond_17
    const/4 v9, 0x1

    .line 459
    goto :goto_d

    .line 460
    :cond_18
    const/4 v9, 0x0

    .line 461
    :goto_d
    or-int/2addr v0, v9

    .line 462
    invoke-interface {v10, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    move-result v1

    .line 466
    or-int/2addr v0, v1

    .line 467
    and-int v1, p11, v16

    .line 468
    .line 469
    xor-int v1, v1, v17

    .line 470
    .line 471
    const/high16 v9, 0x20000000

    .line 472
    .line 473
    if-le v1, v9, :cond_19

    .line 474
    .line 475
    invoke-interface {v10, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    move-result v1

    .line 479
    if-nez v1, :cond_1a

    .line 480
    .line 481
    :cond_19
    and-int v1, p11, v17

    .line 482
    .line 483
    if-ne v1, v9, :cond_1b

    .line 484
    .line 485
    :cond_1a
    const/4 v1, 0x1

    .line 486
    goto :goto_e

    .line 487
    :cond_1b
    const/4 v1, 0x0

    .line 488
    :goto_e
    or-int/2addr v0, v1

    .line 489
    invoke-interface {v10, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    move-result v1

    .line 493
    or-int/2addr v0, v1

    .line 494
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v1

    .line 498
    if-nez v0, :cond_1d

    .line 499
    .line 500
    if-ne v1, v15, :cond_1c

    .line 501
    .line 502
    goto :goto_f

    .line 503
    :cond_1c
    move-object v5, v6

    .line 504
    goto :goto_10

    .line 505
    :cond_1d
    :goto_f
    new-instance v0, Lcom/apple/android/music/profiles/h0;

    .line 506
    .line 507
    move-object v5, v6

    .line 508
    move-object v4, v7

    .line 509
    move-object v1, v8

    .line 510
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/h0;-><init>(Loi/q;ILjava/util/ArrayList;Lcom/apple/android/music/profiles/n0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 511
    .line 512
    .line 513
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 514
    .line 515
    .line 516
    move-object v1, v0

    .line 517
    :goto_10
    move-object/from16 v28, v1

    .line 518
    .line 519
    check-cast v28, Loi/a;

    .line 520
    .line 521
    invoke-interface {v10}, Lz0/n;->J()V

    .line 522
    .line 523
    .line 524
    const/16 v25, 0x0

    .line 525
    .line 526
    const/16 v26, 0x0

    .line 527
    .line 528
    const/16 v29, 0x1bc

    .line 529
    .line 530
    invoke-static/range {v23 .. v29}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 535
    .line 536
    .line 537
    move-result-object v1

    .line 538
    if-eqz v1, :cond_1e

    .line 539
    .line 540
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignBadge()Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v1

    .line 544
    goto :goto_11

    .line 545
    :cond_1e
    const/4 v1, 0x0

    .line 546
    :goto_11
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 547
    .line 548
    .line 549
    move-result-object v2

    .line 550
    if-eqz v2, :cond_1f

    .line 551
    .line 552
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v2

    .line 556
    if-nez v2, :cond_20

    .line 557
    .line 558
    :cond_1f
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v2

    .line 562
    :cond_20
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 563
    .line 564
    .line 565
    move-result-object v3

    .line 566
    if-eqz v3, :cond_21

    .line 567
    .line 568
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v3

    .line 572
    goto :goto_12

    .line 573
    :cond_21
    const/4 v3, 0x0

    .line 574
    :goto_12
    if-nez v3, :cond_22

    .line 575
    .line 576
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v3

    .line 580
    goto :goto_13

    .line 581
    :cond_22
    const/4 v3, 0x0

    .line 582
    :goto_13
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v4

    .line 586
    sget-object v6, Lcom/apple/android/music/mediaapi/models/Type;->STATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 587
    .line 588
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object v6

    .line 592
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 593
    .line 594
    .line 595
    move-result v4

    .line 596
    if-eqz v4, :cond_26

    .line 597
    .line 598
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 599
    .line 600
    .line 601
    move-result-object v4

    .line 602
    if-eqz v4, :cond_23

    .line 603
    .line 604
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v4

    .line 608
    goto :goto_14

    .line 609
    :cond_23
    const/4 v4, 0x0

    .line 610
    :goto_14
    if-nez v4, :cond_27

    .line 611
    .line 612
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 613
    .line 614
    .line 615
    move-result-object v4

    .line 616
    if-eqz v4, :cond_24

    .line 617
    .line 618
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 619
    .line 620
    .line 621
    move-result-object v4

    .line 622
    goto :goto_15

    .line 623
    :cond_24
    const/4 v4, 0x0

    .line 624
    :goto_15
    const-string v6, "editorial"

    .line 625
    .line 626
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 627
    .line 628
    .line 629
    move-result v4

    .line 630
    if-eqz v4, :cond_25

    .line 631
    .line 632
    goto :goto_16

    .line 633
    :cond_25
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 634
    .line 635
    .line 636
    move-result-object v4

    .line 637
    if-eqz v4, :cond_27

    .line 638
    .line 639
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 640
    .line 641
    .line 642
    move-result-object v4

    .line 643
    if-eqz v4, :cond_27

    .line 644
    .line 645
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 646
    .line 647
    .line 648
    move-result-object v4

    .line 649
    goto :goto_17

    .line 650
    :cond_26
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 651
    .line 652
    .line 653
    move-result-object v4

    .line 654
    if-eqz v4, :cond_27

    .line 655
    .line 656
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 657
    .line 658
    .line 659
    move-result-object v4

    .line 660
    if-eqz v4, :cond_27

    .line 661
    .line 662
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 663
    .line 664
    .line 665
    move-result-object v4

    .line 666
    goto :goto_17

    .line 667
    :cond_27
    :goto_16
    const/4 v4, 0x0

    .line 668
    :goto_17
    sget-object v6, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_HERO:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 669
    .line 670
    const/4 v7, 0x2

    .line 671
    const/4 v8, 0x0

    .line 672
    const/4 v9, 0x0

    .line 673
    invoke-static {v5, v6, v8, v7, v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 674
    .line 675
    .line 676
    move-result-object v6

    .line 677
    if-nez v6, :cond_28

    .line 678
    .line 679
    sget-object v6, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_COVER:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 680
    .line 681
    invoke-static {v5, v6, v8, v7, v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 682
    .line 683
    .line 684
    move-result-object v6

    .line 685
    :cond_28
    if-nez v11, :cond_29

    .line 686
    .line 687
    goto :goto_18

    .line 688
    :cond_29
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 689
    .line 690
    .line 691
    move-result v8

    .line 692
    const/16 v9, 0x13d

    .line 693
    .line 694
    if-eq v8, v9, :cond_2c

    .line 695
    .line 696
    :goto_18
    if-nez v11, :cond_2b

    .line 697
    .line 698
    :cond_2a
    const/4 v9, 0x1

    .line 699
    goto :goto_19

    .line 700
    :cond_2b
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 701
    .line 702
    .line 703
    move-result v8

    .line 704
    const/16 v9, 0x140

    .line 705
    .line 706
    if-ne v8, v9, :cond_2a

    .line 707
    .line 708
    :cond_2c
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 709
    .line 710
    .line 711
    move-result v8

    .line 712
    const/4 v9, 0x1

    .line 713
    if-eq v8, v9, :cond_2d

    .line 714
    .line 715
    if-eq v8, v7, :cond_2d

    .line 716
    .line 717
    const/4 v7, 0x3

    .line 718
    if-eq v8, v7, :cond_2d

    .line 719
    .line 720
    const/4 v7, 0x5

    .line 721
    if-eq v8, v7, :cond_2d

    .line 722
    .line 723
    const/16 v7, 0xe

    .line 724
    .line 725
    if-eq v8, v7, :cond_2d

    .line 726
    .line 727
    const/16 v7, 0x1b

    .line 728
    .line 729
    if-eq v8, v7, :cond_2d

    .line 730
    .line 731
    const/16 v7, 0x2a

    .line 732
    .line 733
    if-eq v8, v7, :cond_2d

    .line 734
    .line 735
    :goto_19
    const/4 v7, 0x0

    .line 736
    goto :goto_1a

    .line 737
    :cond_2d
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 738
    .line 739
    .line 740
    move-result-object v7

    .line 741
    :goto_1a
    invoke-static {v5}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 742
    .line 743
    .line 744
    move-result v5

    .line 745
    move/from16 v19, v9

    .line 746
    .line 747
    const/4 v9, 0x0

    .line 748
    move/from16 v18, v12

    .line 749
    .line 750
    const/4 v12, 0x0

    .line 751
    move-object/from16 v8, v22

    .line 752
    .line 753
    move-object v11, v10

    .line 754
    move-object/from16 v18, v13

    .line 755
    .line 756
    const/high16 v13, 0x20000000

    .line 757
    .line 758
    const/16 v20, 0x0

    .line 759
    .line 760
    move v10, v5

    .line 761
    move-object v5, v6

    .line 762
    move-object/from16 v6, v22

    .line 763
    .line 764
    invoke-static/range {v0 .. v12}, LVb/q0;->b(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;Ljava/lang/String;LV0/y;Lj7/a;ILz0/n;I)V

    .line 765
    .line 766
    .line 767
    move-object v10, v11

    .line 768
    invoke-interface {v10}, Lz0/n;->J()V

    .line 769
    .line 770
    .line 771
    :goto_1b
    invoke-interface {v10}, Lz0/n;->J()V

    .line 772
    .line 773
    .line 774
    move-object/from16 v0, p0

    .line 775
    .line 776
    move/from16 v2, p2

    .line 777
    .line 778
    goto :goto_1c

    .line 779
    :cond_2e
    move-object/from16 v21, v0

    .line 780
    .line 781
    move-object/from16 v18, v13

    .line 782
    .line 783
    const/high16 v13, 0x20000000

    .line 784
    .line 785
    const/16 v19, 0x1

    .line 786
    .line 787
    const/16 v20, 0x0

    .line 788
    .line 789
    const v0, 0x4b773e5b    # 1.6203355E7f

    .line 790
    .line 791
    .line 792
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 793
    .line 794
    .line 795
    const v0, 0x7ffffffe

    .line 796
    .line 797
    .line 798
    and-int v11, p11, v0

    .line 799
    .line 800
    move-object/from16 v0, p0

    .line 801
    .line 802
    move-object/from16 v1, p1

    .line 803
    .line 804
    move/from16 v2, p2

    .line 805
    .line 806
    move-object/from16 v4, p4

    .line 807
    .line 808
    move/from16 v5, p5

    .line 809
    .line 810
    move-object/from16 v6, p6

    .line 811
    .line 812
    move-object/from16 v7, p7

    .line 813
    .line 814
    move-object/from16 v8, p8

    .line 815
    .line 816
    move/from16 v9, p9

    .line 817
    .line 818
    invoke-virtual/range {v0 .. v11}, Lcom/apple/android/music/profiles/n0;->f(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 819
    .line 820
    .line 821
    invoke-interface {v10}, Lz0/n;->J()V

    .line 822
    .line 823
    .line 824
    :goto_1c
    sget-object v1, LRb/n;->i:Lz0/E1;

    .line 825
    .line 826
    invoke-interface {v10, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 827
    .line 828
    .line 829
    move-result-object v1

    .line 830
    check-cast v1, LN8/q;

    .line 831
    .line 832
    invoke-interface {v1}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 833
    .line 834
    .line 835
    move-result-object v5

    .line 836
    if-eqz v5, :cond_3c

    .line 837
    .line 838
    if-eqz v14, :cond_2f

    .line 839
    .line 840
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 841
    .line 842
    .line 843
    move-result-object v1

    .line 844
    if-eqz v1, :cond_2f

    .line 845
    .line 846
    move-object/from16 v3, v21

    .line 847
    .line 848
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 849
    .line 850
    .line 851
    move-result-object v1

    .line 852
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 853
    .line 854
    if-eqz v1, :cond_2f

    .line 855
    .line 856
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 857
    .line 858
    .line 859
    move-result-object v1

    .line 860
    if-eqz v1, :cond_2f

    .line 861
    .line 862
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 863
    .line 864
    .line 865
    move-result-object v1

    .line 866
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 867
    .line 868
    if-nez v1, :cond_30

    .line 869
    .line 870
    :cond_2f
    move-object/from16 v1, v18

    .line 871
    .line 872
    :cond_30
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v7

    .line 876
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 877
    .line 878
    .line 879
    move-result-object v8

    .line 880
    const v3, -0xe14756d

    .line 881
    .line 882
    .line 883
    invoke-interface {v10, v3}, Lz0/n;->P(I)V

    .line 884
    .line 885
    .line 886
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 887
    .line 888
    .line 889
    move-result v3

    .line 890
    and-int v4, p11, v16

    .line 891
    .line 892
    xor-int v4, v4, v17

    .line 893
    .line 894
    if-le v4, v13, :cond_31

    .line 895
    .line 896
    invoke-interface {v10, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 897
    .line 898
    .line 899
    move-result v4

    .line 900
    if-nez v4, :cond_32

    .line 901
    .line 902
    :cond_31
    and-int v4, p11, v17

    .line 903
    .line 904
    if-ne v4, v13, :cond_33

    .line 905
    .line 906
    :cond_32
    move/from16 v12, v19

    .line 907
    .line 908
    goto :goto_1d

    .line 909
    :cond_33
    move/from16 v12, v20

    .line 910
    .line 911
    :goto_1d
    or-int/2addr v3, v12

    .line 912
    and-int/lit8 v4, p11, 0x70

    .line 913
    .line 914
    xor-int/lit8 v4, v4, 0x30

    .line 915
    .line 916
    const/16 v12, 0x20

    .line 917
    .line 918
    if-le v4, v12, :cond_34

    .line 919
    .line 920
    invoke-interface {v10, v2}, Lz0/n;->e(I)Z

    .line 921
    .line 922
    .line 923
    move-result v4

    .line 924
    if-nez v4, :cond_35

    .line 925
    .line 926
    :cond_34
    and-int/lit8 v4, p11, 0x30

    .line 927
    .line 928
    if-ne v4, v12, :cond_36

    .line 929
    .line 930
    :cond_35
    move/from16 v12, v19

    .line 931
    .line 932
    goto :goto_1e

    .line 933
    :cond_36
    move/from16 v12, v20

    .line 934
    .line 935
    :goto_1e
    or-int/2addr v3, v12

    .line 936
    const/high16 v4, 0x70000

    .line 937
    .line 938
    and-int v4, p11, v4

    .line 939
    .line 940
    const/high16 v6, 0x30000

    .line 941
    .line 942
    xor-int/2addr v4, v6

    .line 943
    const/high16 v9, 0x20000

    .line 944
    .line 945
    if-le v4, v9, :cond_37

    .line 946
    .line 947
    move-object/from16 v4, p6

    .line 948
    .line 949
    invoke-interface {v10, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 950
    .line 951
    .line 952
    move-result v11

    .line 953
    if-nez v11, :cond_38

    .line 954
    .line 955
    goto :goto_1f

    .line 956
    :cond_37
    move-object/from16 v4, p6

    .line 957
    .line 958
    :goto_1f
    and-int v6, p11, v6

    .line 959
    .line 960
    if-ne v6, v9, :cond_39

    .line 961
    .line 962
    :cond_38
    move/from16 v12, v19

    .line 963
    .line 964
    goto :goto_20

    .line 965
    :cond_39
    move/from16 v12, v20

    .line 966
    .line 967
    :goto_20
    or-int/2addr v3, v12

    .line 968
    invoke-interface {v10, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 969
    .line 970
    .line 971
    move-result v6

    .line 972
    or-int/2addr v3, v6

    .line 973
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 974
    .line 975
    .line 976
    move-result-object v6

    .line 977
    if-nez v3, :cond_3a

    .line 978
    .line 979
    if-ne v6, v15, :cond_3b

    .line 980
    .line 981
    :cond_3a
    new-instance v0, Lcom/apple/android/music/profiles/n0$a;

    .line 982
    .line 983
    const/4 v6, 0x0

    .line 984
    move v3, v2

    .line 985
    move-object/from16 v2, p0

    .line 986
    .line 987
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/n0$a;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/n0;ILjava/lang/String;LN8/d;Lkotlin/coroutines/Continuation;)V

    .line 988
    .line 989
    .line 990
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 991
    .line 992
    .line 993
    move-object v6, v0

    .line 994
    :cond_3b
    check-cast v6, Loi/p;

    .line 995
    .line 996
    invoke-interface {v10}, Lz0/n;->J()V

    .line 997
    .line 998
    .line 999
    invoke-static {v7, v8, v6, v10}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1000
    .line 1001
    .line 1002
    :cond_3c
    invoke-interface {v10}, Lz0/n;->J()V

    .line 1003
    .line 1004
    .line 1005
    return-void
.end method

.method public final f(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
    .locals 36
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
    move-object/from16 v3, p3

    .line 4
    .line 5
    move-object/from16 v6, p6

    .line 6
    .line 7
    move-object/from16 v8, p8

    .line 8
    .line 9
    move/from16 v9, p9

    .line 10
    .line 11
    move/from16 v12, p11

    .line 12
    .line 13
    const v0, -0x7795e0e1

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
    move-result-object v10

    .line 22
    and-int/lit8 v0, v12, 0x6

    .line 23
    .line 24
    move-object/from16 v11, p1

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v10, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x2

    .line 37
    :goto_0
    or-int/2addr v0, v12

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v0, v12

    .line 40
    :goto_1
    and-int/lit8 v1, v12, 0x30

    .line 41
    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    invoke-virtual {v10, v2}, Lz0/q;->e(I)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    const/16 v1, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v1, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v0, v1

    .line 56
    :cond_3
    and-int/lit16 v1, v12, 0x180

    .line 57
    .line 58
    if-nez v1, :cond_5

    .line 59
    .line 60
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_4

    .line 65
    .line 66
    const/16 v1, 0x100

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v1, 0x80

    .line 70
    .line 71
    :goto_3
    or-int/2addr v0, v1

    .line 72
    :cond_5
    and-int/lit16 v1, v12, 0xc00

    .line 73
    .line 74
    move-object/from16 v14, p4

    .line 75
    .line 76
    if-nez v1, :cond_7

    .line 77
    .line 78
    invoke-virtual {v10, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_6

    .line 83
    .line 84
    const/16 v1, 0x800

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_6
    const/16 v1, 0x400

    .line 88
    .line 89
    :goto_4
    or-int/2addr v0, v1

    .line 90
    :cond_7
    and-int/lit16 v1, v12, 0x6000

    .line 91
    .line 92
    move/from16 v15, p5

    .line 93
    .line 94
    if-nez v1, :cond_9

    .line 95
    .line 96
    invoke-virtual {v10, v15}, Lz0/q;->c(Z)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_8

    .line 101
    .line 102
    const/16 v1, 0x4000

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_8
    const/16 v1, 0x2000

    .line 106
    .line 107
    :goto_5
    or-int/2addr v0, v1

    .line 108
    :cond_9
    const/high16 v1, 0x30000

    .line 109
    .line 110
    and-int/2addr v1, v12

    .line 111
    if-nez v1, :cond_b

    .line 112
    .line 113
    invoke-virtual {v10, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_a

    .line 118
    .line 119
    const/high16 v1, 0x20000

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_a
    const/high16 v1, 0x10000

    .line 123
    .line 124
    :goto_6
    or-int/2addr v0, v1

    .line 125
    :cond_b
    const/high16 v1, 0x180000

    .line 126
    .line 127
    and-int/2addr v1, v12

    .line 128
    if-nez v1, :cond_d

    .line 129
    .line 130
    move-object/from16 v1, p7

    .line 131
    .line 132
    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    if-eqz v5, :cond_c

    .line 137
    .line 138
    const/high16 v5, 0x100000

    .line 139
    .line 140
    goto :goto_7

    .line 141
    :cond_c
    const/high16 v5, 0x80000

    .line 142
    .line 143
    :goto_7
    or-int/2addr v0, v5

    .line 144
    goto :goto_8

    .line 145
    :cond_d
    move-object/from16 v1, p7

    .line 146
    .line 147
    :goto_8
    const/high16 v5, 0xc00000

    .line 148
    .line 149
    and-int/2addr v5, v12

    .line 150
    if-nez v5, :cond_f

    .line 151
    .line 152
    invoke-virtual {v10, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v5

    .line 156
    if-eqz v5, :cond_e

    .line 157
    .line 158
    const/high16 v5, 0x800000

    .line 159
    .line 160
    goto :goto_9

    .line 161
    :cond_e
    const/high16 v5, 0x400000

    .line 162
    .line 163
    :goto_9
    or-int/2addr v0, v5

    .line 164
    :cond_f
    const/high16 v5, 0x6000000

    .line 165
    .line 166
    and-int/2addr v5, v12

    .line 167
    if-nez v5, :cond_11

    .line 168
    .line 169
    invoke-virtual {v10, v9}, Lz0/q;->c(Z)Z

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    if-eqz v5, :cond_10

    .line 174
    .line 175
    const/high16 v5, 0x4000000

    .line 176
    .line 177
    goto :goto_a

    .line 178
    :cond_10
    const/high16 v5, 0x2000000

    .line 179
    .line 180
    :goto_a
    or-int/2addr v0, v5

    .line 181
    :cond_11
    const/high16 v5, 0x30000000

    .line 182
    .line 183
    and-int/2addr v5, v12

    .line 184
    if-nez v5, :cond_13

    .line 185
    .line 186
    move-object/from16 v5, p0

    .line 187
    .line 188
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v17

    .line 192
    if-eqz v17, :cond_12

    .line 193
    .line 194
    const/high16 v17, 0x20000000

    .line 195
    .line 196
    goto :goto_b

    .line 197
    :cond_12
    const/high16 v17, 0x10000000

    .line 198
    .line 199
    :goto_b
    or-int v0, v0, v17

    .line 200
    .line 201
    :goto_c
    move/from16 v17, v0

    .line 202
    .line 203
    goto :goto_d

    .line 204
    :cond_13
    move-object/from16 v5, p0

    .line 205
    .line 206
    goto :goto_c

    .line 207
    :goto_d
    const v0, 0x12492493

    .line 208
    .line 209
    .line 210
    and-int v0, v17, v0

    .line 211
    .line 212
    const v4, 0x12492492

    .line 213
    .line 214
    .line 215
    if-ne v0, v4, :cond_15

    .line 216
    .line 217
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-nez v0, :cond_14

    .line 222
    .line 223
    goto :goto_e

    .line 224
    :cond_14
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 225
    .line 226
    .line 227
    goto/16 :goto_23

    .line 228
    .line 229
    :cond_15
    :goto_e
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 234
    .line 235
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    sget-object v4, Lcom/apple/android/music/profiles/n0;->a:Ljava/util/Set;

    .line 240
    .line 241
    check-cast v4, Ljava/lang/Iterable;

    .line 242
    .line 243
    invoke-static {v4, v6}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v19

    .line 247
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    const/16 v20, 0x0

    .line 252
    .line 253
    if-eqz v4, :cond_16

    .line 254
    .line 255
    invoke-static {v4}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 256
    .line 257
    .line 258
    move-result v4

    .line 259
    invoke-static {v4}, LF3/m;->c(I)J

    .line 260
    .line 261
    .line 262
    move-result-wide v13

    .line 263
    new-instance v4, LV0/y;

    .line 264
    .line 265
    invoke-direct {v4, v13, v14}, LV0/y;-><init>(J)V

    .line 266
    .line 267
    .line 268
    move-object/from16 v18, v4

    .line 269
    .line 270
    :goto_f
    const/high16 v4, 0x20000000

    .line 271
    .line 272
    goto :goto_10

    .line 273
    :cond_16
    move-object/from16 v18, v20

    .line 274
    .line 275
    goto :goto_f

    .line 276
    :goto_10
    sget-object v13, Lp1/o0;->l:Lz0/E1;

    .line 277
    .line 278
    invoke-virtual {v10, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v13

    .line 282
    check-cast v13, Ld1/a;

    .line 283
    .line 284
    sget-object v14, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 285
    .line 286
    invoke-virtual {v10, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v14

    .line 290
    check-cast v14, Landroid/content/Context;

    .line 291
    .line 292
    sget-object v22, LO0/i$a;->a:LO0/i$a;

    .line 293
    .line 294
    const v14, 0x71bdf0dd

    .line 295
    .line 296
    .line 297
    invoke-virtual {v10, v14}, Lz0/q;->P(I)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v14

    .line 304
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 305
    .line 306
    if-ne v14, v7, :cond_17

    .line 307
    .line 308
    invoke-static {v10}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 309
    .line 310
    .line 311
    move-result-object v14

    .line 312
    :cond_17
    move-object/from16 v23, v14

    .line 313
    .line 314
    check-cast v23, LQ/k;

    .line 315
    .line 316
    const/4 v14, 0x0

    .line 317
    invoke-virtual {v10, v14}, Lz0/q;->Y(Z)V

    .line 318
    .line 319
    .line 320
    const v4, 0x71bdd8f3

    .line 321
    .line 322
    .line 323
    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v10, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v4

    .line 330
    const/high16 v25, 0x1c00000

    .line 331
    .line 332
    and-int v14, v17, v25

    .line 333
    .line 334
    const/16 v31, 0x1

    .line 335
    .line 336
    move-object/from16 v25, v0

    .line 337
    .line 338
    const/high16 v0, 0x800000

    .line 339
    .line 340
    if-ne v14, v0, :cond_18

    .line 341
    .line 342
    move/from16 v0, v31

    .line 343
    .line 344
    goto :goto_11

    .line 345
    :cond_18
    const/4 v0, 0x0

    .line 346
    :goto_11
    or-int/2addr v0, v4

    .line 347
    and-int/lit8 v4, v17, 0x70

    .line 348
    .line 349
    move/from16 v26, v0

    .line 350
    .line 351
    const/16 v0, 0x20

    .line 352
    .line 353
    if-ne v4, v0, :cond_19

    .line 354
    .line 355
    move/from16 v0, v31

    .line 356
    .line 357
    goto :goto_12

    .line 358
    :cond_19
    const/4 v0, 0x0

    .line 359
    :goto_12
    or-int v0, v26, v0

    .line 360
    .line 361
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v26

    .line 365
    or-int v0, v0, v26

    .line 366
    .line 367
    move/from16 v26, v0

    .line 368
    .line 369
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    if-nez v26, :cond_1a

    .line 374
    .line 375
    if-ne v0, v7, :cond_1b

    .line 376
    .line 377
    :cond_1a
    new-instance v0, Lcom/apple/android/music/profiles/i0;

    .line 378
    .line 379
    invoke-direct {v0, v13, v8, v2, v3}, Lcom/apple/android/music/profiles/i0;-><init>(Ld1/a;Loi/p;ILjava/util/List;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 383
    .line 384
    .line 385
    :cond_1b
    move-object/from16 v26, v0

    .line 386
    .line 387
    check-cast v26, Loi/a;

    .line 388
    .line 389
    const/4 v0, 0x0

    .line 390
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 391
    .line 392
    .line 393
    const v0, 0x71bdc8f4

    .line 394
    .line 395
    .line 396
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 397
    .line 398
    .line 399
    const/high16 v0, 0x380000

    .line 400
    .line 401
    and-int v0, v17, v0

    .line 402
    .line 403
    const/high16 v13, 0x100000

    .line 404
    .line 405
    if-ne v0, v13, :cond_1c

    .line 406
    .line 407
    move/from16 v0, v31

    .line 408
    .line 409
    :goto_13
    const/16 v13, 0x20

    .line 410
    .line 411
    goto :goto_14

    .line 412
    :cond_1c
    const/4 v0, 0x0

    .line 413
    goto :goto_13

    .line 414
    :goto_14
    if-ne v4, v13, :cond_1d

    .line 415
    .line 416
    move/from16 v13, v31

    .line 417
    .line 418
    goto :goto_15

    .line 419
    :cond_1d
    const/4 v13, 0x0

    .line 420
    :goto_15
    or-int/2addr v0, v13

    .line 421
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v13

    .line 425
    or-int/2addr v0, v13

    .line 426
    const/high16 v16, 0x70000000

    .line 427
    .line 428
    and-int v13, v17, v16

    .line 429
    .line 430
    move/from16 v27, v0

    .line 431
    .line 432
    const/high16 v0, 0x20000000

    .line 433
    .line 434
    if-ne v13, v0, :cond_1e

    .line 435
    .line 436
    move/from16 v0, v31

    .line 437
    .line 438
    goto :goto_16

    .line 439
    :cond_1e
    const/4 v0, 0x0

    .line 440
    :goto_16
    or-int v0, v27, v0

    .line 441
    .line 442
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    move-result v13

    .line 446
    or-int/2addr v0, v13

    .line 447
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v13

    .line 451
    if-nez v0, :cond_20

    .line 452
    .line 453
    if-ne v13, v7, :cond_1f

    .line 454
    .line 455
    goto :goto_17

    .line 456
    :cond_1f
    move v6, v4

    .line 457
    move-object v0, v13

    .line 458
    move-object/from16 v13, v25

    .line 459
    .line 460
    goto :goto_18

    .line 461
    :cond_20
    :goto_17
    new-instance v0, Lcom/apple/android/music/profiles/j0;

    .line 462
    .line 463
    move v6, v4

    .line 464
    move-object/from16 v13, v25

    .line 465
    .line 466
    move-object/from16 v4, p0

    .line 467
    .line 468
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/j0;-><init>(Loi/q;ILjava/util/List;Lcom/apple/android/music/profiles/n0;Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 472
    .line 473
    .line 474
    :goto_18
    move-object/from16 v27, v0

    .line 475
    .line 476
    check-cast v27, Loi/a;

    .line 477
    .line 478
    const/4 v0, 0x0

    .line 479
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 480
    .line 481
    .line 482
    const/16 v24, 0x0

    .line 483
    .line 484
    const/16 v25, 0x0

    .line 485
    .line 486
    const/16 v28, 0x1bc

    .line 487
    .line 488
    invoke-static/range {v22 .. v28}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 489
    .line 490
    .line 491
    move-result-object v0

    .line 492
    sget-object v1, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 493
    .line 494
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v1

    .line 498
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v1

    .line 502
    if-eqz v1, :cond_26

    .line 503
    .line 504
    const v1, -0x39fbf671

    .line 505
    .line 506
    .line 507
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 508
    .line 509
    .line 510
    if-eqz v19, :cond_25

    .line 511
    .line 512
    const v1, -0x39fa9ffd

    .line 513
    .line 514
    .line 515
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v1

    .line 522
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v15

    .line 526
    move/from16 v4, v17

    .line 527
    .line 528
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v17

    .line 532
    const/4 v5, 0x4

    .line 533
    int-to-float v5, v5

    .line 534
    invoke-static {v5}, La0/h;->a(F)La0/g;

    .line 535
    .line 536
    .line 537
    move-result-object v20

    .line 538
    invoke-static {v13}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 539
    .line 540
    .line 541
    move-result v23

    .line 542
    const v5, 0x71be6d93

    .line 543
    .line 544
    .line 545
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 546
    .line 547
    .line 548
    const/high16 v5, 0x800000

    .line 549
    .line 550
    if-ne v14, v5, :cond_21

    .line 551
    .line 552
    move/from16 v5, v31

    .line 553
    .line 554
    :goto_19
    const/16 v13, 0x20

    .line 555
    .line 556
    goto :goto_1a

    .line 557
    :cond_21
    const/4 v5, 0x0

    .line 558
    goto :goto_19

    .line 559
    :goto_1a
    if-ne v6, v13, :cond_22

    .line 560
    .line 561
    goto :goto_1b

    .line 562
    :cond_22
    const/16 v31, 0x0

    .line 563
    .line 564
    :goto_1b
    or-int v5, v5, v31

    .line 565
    .line 566
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 567
    .line 568
    .line 569
    move-result v6

    .line 570
    or-int/2addr v5, v6

    .line 571
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object v6

    .line 575
    if-nez v5, :cond_23

    .line 576
    .line 577
    if-ne v6, v7, :cond_24

    .line 578
    .line 579
    :cond_23
    new-instance v6, Lcom/apple/android/music/profiles/k0;

    .line 580
    .line 581
    const/4 v5, 0x0

    .line 582
    invoke-direct {v6, v2, v5, v8, v3}, Lcom/apple/android/music/profiles/k0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v10, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 586
    .line 587
    .line 588
    :cond_24
    move-object/from16 v24, v6

    .line 589
    .line 590
    check-cast v24, Loi/a;

    .line 591
    .line 592
    const/4 v5, 0x0

    .line 593
    invoke-virtual {v10, v5}, Lz0/q;->Y(Z)V

    .line 594
    .line 595
    .line 596
    shl-int/lit8 v4, v4, 0xf

    .line 597
    .line 598
    and-int v4, v4, v16

    .line 599
    .line 600
    or-int/lit16 v4, v4, 0xc00

    .line 601
    .line 602
    const/16 v26, 0x0

    .line 603
    .line 604
    const/16 v27, 0x0

    .line 605
    .line 606
    const-string v16, ""

    .line 607
    .line 608
    const/16 v19, 0x0

    .line 609
    .line 610
    const/16 v21, 0x0

    .line 611
    .line 612
    const/16 v25, 0x0

    .line 613
    .line 614
    const/16 v30, 0x0

    .line 615
    .line 616
    const/16 v31, 0x7140

    .line 617
    .line 618
    move/from16 v22, p5

    .line 619
    .line 620
    move-object v13, v0

    .line 621
    move-object v14, v1

    .line 622
    move/from16 v29, v4

    .line 623
    .line 624
    move v0, v5

    .line 625
    move-object/from16 v28, v10

    .line 626
    .line 627
    invoke-static/range {v13 .. v31}, LVb/D;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZILoi/a;Ljava/lang/String;ZZLz0/n;III)V

    .line 628
    .line 629
    .line 630
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 631
    .line 632
    .line 633
    goto :goto_1c

    .line 634
    :cond_25
    move-object v1, v13

    .line 635
    move-object/from16 v21, v18

    .line 636
    .line 637
    move-object v13, v0

    .line 638
    const/4 v0, 0x0

    .line 639
    const v4, -0x39ee58c2

    .line 640
    .line 641
    .line 642
    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    .line 643
    .line 644
    .line 645
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 646
    .line 647
    .line 648
    move-result-object v16

    .line 649
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v17

    .line 653
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 654
    .line 655
    .line 656
    move-result-object v19

    .line 657
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 658
    .line 659
    .line 660
    move-result v22

    .line 661
    invoke-static {v1}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 662
    .line 663
    .line 664
    move-result v26

    .line 665
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 666
    .line 667
    .line 668
    move-result v24

    .line 669
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 670
    .line 671
    .line 672
    move-result v25

    .line 673
    const/16 v31, 0x0

    .line 674
    .line 675
    const/16 v33, 0x0

    .line 676
    .line 677
    const/4 v14, 0x0

    .line 678
    const/4 v15, 0x0

    .line 679
    const/16 v18, 0x0

    .line 680
    .line 681
    const/16 v20, 0x0

    .line 682
    .line 683
    const/16 v23, 0x0

    .line 684
    .line 685
    const/16 v27, 0x0

    .line 686
    .line 687
    const/16 v28, 0x0

    .line 688
    .line 689
    const/16 v29, 0x0

    .line 690
    .line 691
    const/16 v30, 0x0

    .line 692
    .line 693
    const/16 v34, 0x0

    .line 694
    .line 695
    const v35, 0x7c4a6

    .line 696
    .line 697
    .line 698
    move-object/from16 v32, v10

    .line 699
    .line 700
    invoke-static/range {v13 .. v35}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 701
    .line 702
    .line 703
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 704
    .line 705
    .line 706
    :goto_1c
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 707
    .line 708
    .line 709
    goto/16 :goto_23

    .line 710
    .line 711
    :cond_26
    move-object v1, v13

    .line 712
    move/from16 v4, v17

    .line 713
    .line 714
    move-object v13, v0

    .line 715
    const/4 v0, 0x0

    .line 716
    sget-object v15, Lcom/apple/android/music/mediaapi/models/Type;->STATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 717
    .line 718
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 719
    .line 720
    .line 721
    move-result-object v15

    .line 722
    invoke-static {v5, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 723
    .line 724
    .line 725
    move-result v5

    .line 726
    if-eqz v5, :cond_32

    .line 727
    .line 728
    const v5, -0x39e2c769

    .line 729
    .line 730
    .line 731
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 732
    .line 733
    .line 734
    if-eqz v9, :cond_2b

    .line 735
    .line 736
    const v5, -0x39e26e2a

    .line 737
    .line 738
    .line 739
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 740
    .line 741
    .line 742
    invoke-static {v1}, Loa/g;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 743
    .line 744
    .line 745
    move-result-object v5

    .line 746
    invoke-static {v1}, Loa/g;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 747
    .line 748
    .line 749
    move-result-object v15

    .line 750
    invoke-static {v1}, Loa/g;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 751
    .line 752
    .line 753
    move-result-object v25

    .line 754
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 755
    .line 756
    .line 757
    move-result-object v17

    .line 758
    invoke-static {v1}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 759
    .line 760
    .line 761
    move-result v23

    .line 762
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 763
    .line 764
    .line 765
    move-result v27

    .line 766
    const v1, 0x71bf3e93

    .line 767
    .line 768
    .line 769
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 770
    .line 771
    .line 772
    const/high16 v1, 0x800000

    .line 773
    .line 774
    if-ne v14, v1, :cond_27

    .line 775
    .line 776
    move/from16 v14, v31

    .line 777
    .line 778
    :goto_1d
    const/16 v1, 0x20

    .line 779
    .line 780
    goto :goto_1e

    .line 781
    :cond_27
    move v14, v0

    .line 782
    goto :goto_1d

    .line 783
    :goto_1e
    if-ne v6, v1, :cond_28

    .line 784
    .line 785
    goto :goto_1f

    .line 786
    :cond_28
    move/from16 v31, v0

    .line 787
    .line 788
    :goto_1f
    or-int v1, v14, v31

    .line 789
    .line 790
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 791
    .line 792
    .line 793
    move-result v6

    .line 794
    or-int/2addr v1, v6

    .line 795
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 796
    .line 797
    .line 798
    move-result-object v6

    .line 799
    if-nez v1, :cond_29

    .line 800
    .line 801
    if-ne v6, v7, :cond_2a

    .line 802
    .line 803
    :cond_29
    new-instance v6, Lcom/apple/android/music/profiles/l0;

    .line 804
    .line 805
    invoke-direct {v6, v2, v3, v8}, Lcom/apple/android/music/profiles/l0;-><init>(ILjava/util/List;Loi/p;)V

    .line 806
    .line 807
    .line 808
    invoke-virtual {v10, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 809
    .line 810
    .line 811
    :cond_2a
    move-object/from16 v24, v6

    .line 812
    .line 813
    check-cast v24, Loi/a;

    .line 814
    .line 815
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 816
    .line 817
    .line 818
    shl-int/lit8 v1, v4, 0xf

    .line 819
    .line 820
    and-int v29, v1, v16

    .line 821
    .line 822
    const/16 v21, 0x0

    .line 823
    .line 824
    const/16 v26, 0x0

    .line 825
    .line 826
    const/16 v16, 0x0

    .line 827
    .line 828
    const/16 v19, 0x0

    .line 829
    .line 830
    const/16 v20, 0x0

    .line 831
    .line 832
    const/16 v30, 0xc00

    .line 833
    .line 834
    const/16 v31, 0x1c8

    .line 835
    .line 836
    move/from16 v22, p5

    .line 837
    .line 838
    move-object v14, v5

    .line 839
    move-object/from16 v28, v10

    .line 840
    .line 841
    invoke-static/range {v13 .. v31}, LVb/D;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZILoi/a;Ljava/lang/String;ZZLz0/n;III)V

    .line 842
    .line 843
    .line 844
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 845
    .line 846
    .line 847
    goto/16 :goto_22

    .line 848
    .line 849
    :cond_2b
    move-object/from16 v21, v18

    .line 850
    .line 851
    const v4, -0x39d507f1

    .line 852
    .line 853
    .line 854
    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    .line 855
    .line 856
    .line 857
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 858
    .line 859
    .line 860
    move-result-object v16

    .line 861
    const v4, 0x382d18f6

    .line 862
    .line 863
    .line 864
    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    .line 865
    .line 866
    .line 867
    invoke-static {v1}, Loa/g;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 868
    .line 869
    .line 870
    move-result-object v4

    .line 871
    if-nez v4, :cond_31

    .line 872
    .line 873
    const v4, -0xde4e83f

    .line 874
    .line 875
    .line 876
    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    .line 877
    .line 878
    .line 879
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    move-result-object v4

    .line 883
    if-nez v4, :cond_30

    .line 884
    .line 885
    const v4, 0x72906026

    .line 886
    .line 887
    .line 888
    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    .line 889
    .line 890
    .line 891
    instance-of v4, v1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 892
    .line 893
    if-eqz v4, :cond_2c

    .line 894
    .line 895
    move-object v4, v1

    .line 896
    check-cast v4, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 897
    .line 898
    goto :goto_20

    .line 899
    :cond_2c
    move-object/from16 v4, v20

    .line 900
    .line 901
    :goto_20
    if-eqz v4, :cond_2d

    .line 902
    .line 903
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 904
    .line 905
    .line 906
    move-result-object v4

    .line 907
    if-eqz v4, :cond_2d

    .line 908
    .line 909
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 910
    .line 911
    .line 912
    move-result-object v4

    .line 913
    goto :goto_21

    .line 914
    :cond_2d
    move-object/from16 v4, v20

    .line 915
    .line 916
    :goto_21
    if-eqz v4, :cond_2e

    .line 917
    .line 918
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 919
    .line 920
    .line 921
    move-result v4

    .line 922
    if-nez v4, :cond_2f

    .line 923
    .line 924
    :cond_2e
    const v4, 0x7f14085a

    .line 925
    .line 926
    .line 927
    invoke-static {v10, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 928
    .line 929
    .line 930
    move-result-object v20

    .line 931
    :cond_2f
    invoke-virtual {v10}, Lz0/q;->J()V

    .line 932
    .line 933
    .line 934
    move-object/from16 v4, v20

    .line 935
    .line 936
    :cond_30
    invoke-virtual {v10}, Lz0/q;->J()V

    .line 937
    .line 938
    .line 939
    :cond_31
    move-object/from16 v17, v4

    .line 940
    .line 941
    invoke-virtual {v10}, Lz0/q;->J()V

    .line 942
    .line 943
    .line 944
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 945
    .line 946
    .line 947
    move-result-object v19

    .line 948
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 949
    .line 950
    .line 951
    move-result v22

    .line 952
    invoke-static {v1}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 953
    .line 954
    .line 955
    move-result v26

    .line 956
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 957
    .line 958
    .line 959
    move-result v24

    .line 960
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 961
    .line 962
    .line 963
    move-result v25

    .line 964
    const/16 v31, 0x0

    .line 965
    .line 966
    const/16 v33, 0x0

    .line 967
    .line 968
    const/4 v14, 0x0

    .line 969
    const/4 v15, 0x0

    .line 970
    const/16 v18, 0x0

    .line 971
    .line 972
    const/16 v20, 0x0

    .line 973
    .line 974
    const/16 v23, 0x0

    .line 975
    .line 976
    const/16 v27, 0x0

    .line 977
    .line 978
    const/16 v28, 0x0

    .line 979
    .line 980
    const/16 v29, 0x0

    .line 981
    .line 982
    const/16 v30, 0x0

    .line 983
    .line 984
    const/16 v34, 0x0

    .line 985
    .line 986
    const v35, 0x7c4a6

    .line 987
    .line 988
    .line 989
    move-object/from16 v32, v10

    .line 990
    .line 991
    invoke-static/range {v13 .. v35}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 992
    .line 993
    .line 994
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 995
    .line 996
    .line 997
    :goto_22
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 998
    .line 999
    .line 1000
    goto :goto_23

    .line 1001
    :cond_32
    const v1, -0x39ca7a76

    .line 1002
    .line 1003
    .line 1004
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 1005
    .line 1006
    .line 1007
    const v1, 0x7ffffffe

    .line 1008
    .line 1009
    .line 1010
    and-int/2addr v1, v4

    .line 1011
    move-object v4, v11

    .line 1012
    move v11, v1

    .line 1013
    move-object v1, v4

    .line 1014
    move-object/from16 v4, p4

    .line 1015
    .line 1016
    move/from16 v5, p5

    .line 1017
    .line 1018
    move-object/from16 v6, p6

    .line 1019
    .line 1020
    move-object/from16 v7, p7

    .line 1021
    .line 1022
    move v13, v0

    .line 1023
    move-object/from16 v0, p0

    .line 1024
    .line 1025
    invoke-super/range {v0 .. v11}, LZb/f;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 1026
    .line 1027
    .line 1028
    invoke-virtual {v10, v13}, Lz0/q;->Y(Z)V

    .line 1029
    .line 1030
    .line 1031
    :goto_23
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 1032
    .line 1033
    .line 1034
    move-result-object v13

    .line 1035
    if-eqz v13, :cond_33

    .line 1036
    .line 1037
    new-instance v0, Lcom/apple/android/music/profiles/m0;

    .line 1038
    .line 1039
    move-object/from16 v1, p0

    .line 1040
    .line 1041
    move-object/from16 v2, p1

    .line 1042
    .line 1043
    move/from16 v3, p2

    .line 1044
    .line 1045
    move-object/from16 v4, p3

    .line 1046
    .line 1047
    move-object/from16 v5, p4

    .line 1048
    .line 1049
    move/from16 v6, p5

    .line 1050
    .line 1051
    move-object/from16 v7, p6

    .line 1052
    .line 1053
    move-object/from16 v8, p7

    .line 1054
    .line 1055
    move-object/from16 v9, p8

    .line 1056
    .line 1057
    move/from16 v10, p9

    .line 1058
    .line 1059
    move v11, v12

    .line 1060
    invoke-direct/range {v0 .. v11}, Lcom/apple/android/music/profiles/m0;-><init>(Lcom/apple/android/music/profiles/n0;LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZI)V

    .line 1061
    .line 1062
    .line 1063
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 1064
    .line 1065
    :cond_33
    return-void
.end method
