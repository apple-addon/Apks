.class public final LO9/d;
.super LZb/f;
.source "MusicApp"


# static fields
.field public static final synthetic a:I


# virtual methods
.method public final a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
    .locals 41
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
    move-object/from16 v2, p0

    .line 2
    .line 3
    move/from16 v4, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v7, p7

    .line 8
    .line 9
    move-object/from16 v8, p8

    .line 10
    .line 11
    move-object/from16 v10, p10

    .line 12
    .line 13
    const-string v0, "modifier"

    .line 14
    .line 15
    move-object/from16 v1, p1

    .line 16
    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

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
    move-object/from16 v5, p4

    .line 28
    .line 29
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "onClicked"

    .line 33
    .line 34
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v0, "onLongClicked"

    .line 38
    .line 39
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const v0, -0x47739d16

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
    move-object v9, v0

    .line 53
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    instance-of v0, v9, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 56
    .line 57
    if-eqz v0, :cond_58

    .line 58
    .line 59
    const v0, -0x2f34be19

    .line 60
    .line 61
    .line 62
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 63
    .line 64
    .line 65
    move-object v0, v3

    .line 66
    check-cast v0, Ljava/lang/Iterable;

    .line 67
    .line 68
    new-instance v3, Ljava/util/ArrayList;

    .line 69
    .line 70
    const/16 v1, 0xa

    .line 71
    .line 72
    invoke-static {v0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_2

    .line 88
    .line 89
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    if-eqz v5, :cond_1

    .line 100
    .line 101
    const-string v11, "contents"

    .line 102
    .line 103
    invoke-interface {v5, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 108
    .line 109
    if-eqz v5, :cond_1

    .line 110
    .line 111
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    if-eqz v5, :cond_1

    .line 116
    .line 117
    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 122
    .line 123
    if-nez v5, :cond_0

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_0
    move-object v1, v5

    .line 127
    :cond_1
    :goto_1
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_2
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    move-object v5, v0

    .line 136
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 137
    .line 138
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    const/4 v11, 0x2

    .line 143
    const/4 v12, 0x0

    .line 144
    const/4 v13, 0x0

    .line 145
    const/4 v14, 0x1

    .line 146
    if-nez v0, :cond_3

    .line 147
    .line 148
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_HERO:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 149
    .line 150
    invoke-static {v5, v0, v13, v11, v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    if-nez v0, :cond_3

    .line 155
    .line 156
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_COVER:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 157
    .line 158
    invoke-virtual {v5, v0, v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    :cond_3
    move-object v15, v0

    .line 163
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    if-eqz v0, :cond_4

    .line 168
    .line 169
    invoke-static {v0}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    invoke-static {v0}, LF3/m;->c(I)J

    .line 174
    .line 175
    .line 176
    move-result-wide v0

    .line 177
    new-instance v13, LV0/y;

    .line 178
    .line 179
    invoke-direct {v13, v0, v1}, LV0/y;-><init>(J)V

    .line 180
    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_4
    move-object v13, v12

    .line 184
    :goto_2
    sget-object v0, Lp1/o0;->l:Lz0/E1;

    .line 185
    .line 186
    invoke-interface {v10, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    check-cast v0, Ld1/a;

    .line 191
    .line 192
    sget-object v16, LO0/i$a;->a:LO0/i$a;

    .line 193
    .line 194
    const v1, 0x1f82fbfc

    .line 195
    .line 196
    .line 197
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 198
    .line 199
    .line 200
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    move-object/from16 v23, v9

    .line 205
    .line 206
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 207
    .line 208
    if-ne v1, v9, :cond_5

    .line 209
    .line 210
    invoke-static {v10}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    :cond_5
    move-object/from16 v17, v1

    .line 215
    .line 216
    check-cast v17, LQ/k;

    .line 217
    .line 218
    invoke-interface {v10}, Lz0/n;->J()V

    .line 219
    .line 220
    .line 221
    const v1, 0x1f82e145

    .line 222
    .line 223
    .line 224
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 225
    .line 226
    .line 227
    invoke-interface {v10, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    const/high16 v18, 0x1c00000

    .line 232
    .line 233
    and-int v18, p11, v18

    .line 234
    .line 235
    const/high16 v19, 0xc00000

    .line 236
    .line 237
    xor-int v12, v18, v19

    .line 238
    .line 239
    const/high16 v11, 0x800000

    .line 240
    .line 241
    if-le v12, v11, :cond_6

    .line 242
    .line 243
    invoke-interface {v10, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v12

    .line 247
    if-nez v12, :cond_7

    .line 248
    .line 249
    :cond_6
    and-int v12, p11, v19

    .line 250
    .line 251
    if-ne v12, v11, :cond_8

    .line 252
    .line 253
    :cond_7
    move v11, v14

    .line 254
    goto :goto_3

    .line 255
    :cond_8
    const/4 v11, 0x0

    .line 256
    :goto_3
    or-int/2addr v1, v11

    .line 257
    and-int/lit8 v11, p11, 0x70

    .line 258
    .line 259
    xor-int/lit8 v11, v11, 0x30

    .line 260
    .line 261
    const/16 v12, 0x20

    .line 262
    .line 263
    if-le v11, v12, :cond_9

    .line 264
    .line 265
    invoke-interface {v10, v4}, Lz0/n;->e(I)Z

    .line 266
    .line 267
    .line 268
    move-result v18

    .line 269
    if-nez v18, :cond_a

    .line 270
    .line 271
    :cond_9
    move/from16 p5, v14

    .line 272
    .line 273
    goto :goto_4

    .line 274
    :cond_a
    move/from16 p5, v14

    .line 275
    .line 276
    goto :goto_5

    .line 277
    :goto_4
    and-int/lit8 v14, p11, 0x30

    .line 278
    .line 279
    if-ne v14, v12, :cond_b

    .line 280
    .line 281
    :goto_5
    move/from16 v14, p5

    .line 282
    .line 283
    goto :goto_6

    .line 284
    :cond_b
    const/4 v14, 0x0

    .line 285
    :goto_6
    or-int/2addr v1, v14

    .line 286
    invoke-interface {v10, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v14

    .line 290
    or-int/2addr v1, v14

    .line 291
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v14

    .line 295
    if-nez v1, :cond_c

    .line 296
    .line 297
    if-ne v14, v9, :cond_d

    .line 298
    .line 299
    :cond_c
    new-instance v14, LO9/b;

    .line 300
    .line 301
    invoke-direct {v14, v0, v8, v4, v3}, LO9/b;-><init>(Ld1/a;Loi/p;ILjava/util/ArrayList;)V

    .line 302
    .line 303
    .line 304
    invoke-interface {v10, v14}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    :cond_d
    move-object/from16 v20, v14

    .line 308
    .line 309
    check-cast v20, Loi/a;

    .line 310
    .line 311
    invoke-interface {v10}, Lz0/n;->J()V

    .line 312
    .line 313
    .line 314
    const v0, 0x1f82cd30

    .line 315
    .line 316
    .line 317
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 318
    .line 319
    .line 320
    const/high16 v0, 0x380000

    .line 321
    .line 322
    and-int v0, p11, v0

    .line 323
    .line 324
    const/high16 v1, 0x180000

    .line 325
    .line 326
    xor-int/2addr v0, v1

    .line 327
    const/high16 v8, 0x100000

    .line 328
    .line 329
    if-le v0, v8, :cond_e

    .line 330
    .line 331
    invoke-interface {v10, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    if-nez v0, :cond_f

    .line 336
    .line 337
    :cond_e
    and-int v0, p11, v1

    .line 338
    .line 339
    if-ne v0, v8, :cond_10

    .line 340
    .line 341
    :cond_f
    move/from16 v0, p5

    .line 342
    .line 343
    goto :goto_7

    .line 344
    :cond_10
    const/4 v0, 0x0

    .line 345
    :goto_7
    if-le v11, v12, :cond_11

    .line 346
    .line 347
    invoke-interface {v10, v4}, Lz0/n;->e(I)Z

    .line 348
    .line 349
    .line 350
    move-result v1

    .line 351
    if-nez v1, :cond_12

    .line 352
    .line 353
    :cond_11
    and-int/lit8 v1, p11, 0x30

    .line 354
    .line 355
    if-ne v1, v12, :cond_13

    .line 356
    .line 357
    :cond_12
    move/from16 v1, p5

    .line 358
    .line 359
    goto :goto_8

    .line 360
    :cond_13
    const/4 v1, 0x0

    .line 361
    :goto_8
    or-int/2addr v0, v1

    .line 362
    invoke-interface {v10, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v1

    .line 366
    or-int/2addr v0, v1

    .line 367
    const/high16 v1, 0x70000000

    .line 368
    .line 369
    and-int v1, p11, v1

    .line 370
    .line 371
    const/high16 v30, 0x30000000

    .line 372
    .line 373
    xor-int v8, v1, v30

    .line 374
    .line 375
    const/high16 v14, 0x20000000

    .line 376
    .line 377
    if-le v8, v14, :cond_14

    .line 378
    .line 379
    invoke-interface {v10, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    if-nez v1, :cond_15

    .line 384
    .line 385
    :cond_14
    and-int v1, p11, v30

    .line 386
    .line 387
    if-ne v1, v14, :cond_16

    .line 388
    .line 389
    :cond_15
    move/from16 v1, p5

    .line 390
    .line 391
    goto :goto_9

    .line 392
    :cond_16
    const/4 v1, 0x0

    .line 393
    :goto_9
    or-int/2addr v0, v1

    .line 394
    invoke-interface {v10, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 395
    .line 396
    .line 397
    move-result v1

    .line 398
    or-int/2addr v0, v1

    .line 399
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    if-nez v0, :cond_18

    .line 404
    .line 405
    if-ne v1, v9, :cond_17

    .line 406
    .line 407
    goto :goto_a

    .line 408
    :cond_17
    move-object v3, v5

    .line 409
    goto :goto_b

    .line 410
    :cond_18
    :goto_a
    new-instance v0, LO9/c;

    .line 411
    .line 412
    move v1, v4

    .line 413
    move-object v4, v2

    .line 414
    move v2, v1

    .line 415
    move-object v1, v7

    .line 416
    invoke-direct/range {v0 .. v5}, LO9/c;-><init>(Loi/q;ILjava/util/ArrayList;LO9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 417
    .line 418
    .line 419
    move-object v3, v4

    .line 420
    move v4, v2

    .line 421
    move-object v2, v3

    .line 422
    move-object v3, v5

    .line 423
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 424
    .line 425
    .line 426
    move-object v1, v0

    .line 427
    :goto_b
    move-object/from16 v21, v1

    .line 428
    .line 429
    check-cast v21, Loi/a;

    .line 430
    .line 431
    invoke-interface {v10}, Lz0/n;->J()V

    .line 432
    .line 433
    .line 434
    const/16 v18, 0x0

    .line 435
    .line 436
    const/16 v19, 0x0

    .line 437
    .line 438
    const/16 v22, 0x1bc

    .line 439
    .line 440
    invoke-static/range {v16 .. v22}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 441
    .line 442
    .line 443
    move-result-object v7

    .line 444
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    if-eqz v0, :cond_19

    .line 449
    .line 450
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialElementKind()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    if-eqz v0, :cond_19

    .line 455
    .line 456
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    goto :goto_c

    .line 465
    :cond_19
    const/4 v0, 0x0

    .line 466
    :goto_c
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 467
    .line 468
    .line 469
    move-result-object v1

    .line 470
    if-eqz v1, :cond_1b

    .line 471
    .line 472
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    .line 473
    .line 474
    .line 475
    move-result-object v1

    .line 476
    if-eqz v1, :cond_1b

    .line 477
    .line 478
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 479
    .line 480
    .line 481
    move-result v1

    .line 482
    xor-int/lit8 v1, v1, 0x1

    .line 483
    .line 484
    move/from16 v5, p5

    .line 485
    .line 486
    if-ne v1, v5, :cond_1a

    .line 487
    .line 488
    move v1, v5

    .line 489
    goto :goto_e

    .line 490
    :cond_1a
    :goto_d
    const/4 v1, 0x0

    .line 491
    goto :goto_e

    .line 492
    :cond_1b
    move/from16 v5, p5

    .line 493
    .line 494
    goto :goto_d

    .line 495
    :goto_e
    sget-object v5, LRb/n;->i:Lz0/E1;

    .line 496
    .line 497
    invoke-interface {v10, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v5

    .line 501
    check-cast v5, LN8/q;

    .line 502
    .line 503
    invoke-interface {v5}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 504
    .line 505
    .line 506
    move-result-object v5

    .line 507
    const/high16 v31, 0x70000

    .line 508
    .line 509
    const/high16 v32, 0x30000

    .line 510
    .line 511
    move-object/from16 p9, v9

    .line 512
    .line 513
    if-nez v0, :cond_1c

    .line 514
    .line 515
    goto :goto_f

    .line 516
    :cond_1c
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 517
    .line 518
    .line 519
    move-result v9

    .line 520
    const/16 v12, 0x13d

    .line 521
    .line 522
    if-eq v9, v12, :cond_1e

    .line 523
    .line 524
    :goto_f
    if-nez v0, :cond_1d

    .line 525
    .line 526
    goto :goto_10

    .line 527
    :cond_1d
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 528
    .line 529
    .line 530
    move-result v9

    .line 531
    const/16 v12, 0x140

    .line 532
    .line 533
    if-ne v9, v12, :cond_1f

    .line 534
    .line 535
    :cond_1e
    move v0, v8

    .line 536
    move v8, v1

    .line 537
    move v1, v0

    .line 538
    move-object v9, v5

    .line 539
    move-object v0, v7

    .line 540
    move/from16 v21, v11

    .line 541
    .line 542
    move-object v6, v13

    .line 543
    move/from16 v24, v14

    .line 544
    .line 545
    move-object v5, v15

    .line 546
    const/16 v7, 0x20

    .line 547
    .line 548
    const/high16 v14, 0x20000

    .line 549
    .line 550
    const/16 v33, 0x0

    .line 551
    .line 552
    move-object/from16 v15, p9

    .line 553
    .line 554
    move-object v13, v2

    .line 555
    move-object v11, v10

    .line 556
    goto/16 :goto_17

    .line 557
    .line 558
    :cond_1f
    :goto_10
    if-nez v0, :cond_21

    .line 559
    .line 560
    :cond_20
    move-object v11, v10

    .line 561
    goto/16 :goto_16

    .line 562
    .line 563
    :cond_21
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 564
    .line 565
    .line 566
    move-result v0

    .line 567
    const/16 v9, 0x18a

    .line 568
    .line 569
    if-ne v0, v9, :cond_20

    .line 570
    .line 571
    const v0, -0x2f01c27e

    .line 572
    .line 573
    .line 574
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 575
    .line 576
    .line 577
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    if-eqz v0, :cond_22

    .line 582
    .line 583
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v0

    .line 587
    if-nez v0, :cond_23

    .line 588
    .line 589
    :cond_22
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getShortName()Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    if-nez v0, :cond_23

    .line 594
    .line 595
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v0

    .line 599
    :cond_23
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 600
    .line 601
    .line 602
    move-result-object v9

    .line 603
    if-eqz v9, :cond_24

    .line 604
    .line 605
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignBadge()Ljava/lang/String;

    .line 606
    .line 607
    .line 608
    move-result-object v12

    .line 609
    goto :goto_11

    .line 610
    :cond_24
    const/4 v12, 0x0

    .line 611
    :goto_11
    sget-object v9, LRb/n;->c:Lz0/E1;

    .line 612
    .line 613
    invoke-interface {v10, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 614
    .line 615
    .line 616
    move-result-object v9

    .line 617
    check-cast v9, Lbc/l;

    .line 618
    .line 619
    iget v9, v9, Lbc/l;->p:F

    .line 620
    .line 621
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 622
    .line 623
    .line 624
    move-result v18

    .line 625
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 626
    .line 627
    .line 628
    move-result v19

    .line 629
    invoke-static {v3}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 630
    .line 631
    .line 632
    move-result v20

    .line 633
    const/16 v25, 0x0

    .line 634
    .line 635
    const/16 v27, 0x0

    .line 636
    .line 637
    move/from16 v16, v9

    .line 638
    .line 639
    const/16 v17, 0x20

    .line 640
    .line 641
    const/4 v9, 0x0

    .line 642
    move/from16 v21, v11

    .line 643
    .line 644
    const/4 v11, 0x0

    .line 645
    move/from16 v22, v8

    .line 646
    .line 647
    move-object v8, v12

    .line 648
    const/4 v12, 0x0

    .line 649
    move/from16 v24, v14

    .line 650
    .line 651
    const/4 v14, 0x0

    .line 652
    move/from16 v26, v17

    .line 653
    .line 654
    const/16 v17, 0x0

    .line 655
    .line 656
    move/from16 v28, v21

    .line 657
    .line 658
    const/16 v21, 0x0

    .line 659
    .line 660
    move/from16 v29, v22

    .line 661
    .line 662
    const/16 v22, 0x0

    .line 663
    .line 664
    move-object/from16 v33, v23

    .line 665
    .line 666
    const/16 v23, 0x0

    .line 667
    .line 668
    move/from16 v34, v24

    .line 669
    .line 670
    const/16 v24, 0x0

    .line 671
    .line 672
    move/from16 v35, v28

    .line 673
    .line 674
    const/16 v28, 0x0

    .line 675
    .line 676
    move/from16 v36, v29

    .line 677
    .line 678
    const v29, 0x7c4b4

    .line 679
    .line 680
    .line 681
    move-object/from16 p1, v15

    .line 682
    .line 683
    move-object v15, v13

    .line 684
    move-object/from16 v13, p1

    .line 685
    .line 686
    move-object/from16 v38, p9

    .line 687
    .line 688
    move-object/from16 p1, v5

    .line 689
    .line 690
    move-object/from16 v26, v10

    .line 691
    .line 692
    move/from16 v6, v34

    .line 693
    .line 694
    move/from16 v5, v35

    .line 695
    .line 696
    move-object v10, v0

    .line 697
    move/from16 v34, v1

    .line 698
    .line 699
    move-object/from16 v0, v33

    .line 700
    .line 701
    move/from16 v1, v36

    .line 702
    .line 703
    const/16 v33, 0x0

    .line 704
    .line 705
    invoke-static/range {v7 .. v29}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 706
    .line 707
    .line 708
    move-object/from16 v11, v26

    .line 709
    .line 710
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 711
    .line 712
    .line 713
    move-result-object v12

    .line 714
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 715
    .line 716
    .line 717
    move-result-object v13

    .line 718
    const v7, 0x1f8474e1

    .line 719
    .line 720
    .line 721
    invoke-interface {v11, v7}, Lz0/n;->P(I)V

    .line 722
    .line 723
    .line 724
    invoke-interface {v11, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 725
    .line 726
    .line 727
    move-result v7

    .line 728
    if-le v1, v6, :cond_25

    .line 729
    .line 730
    invoke-interface {v11, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 731
    .line 732
    .line 733
    move-result v1

    .line 734
    if-nez v1, :cond_26

    .line 735
    .line 736
    :cond_25
    and-int v1, p11, v30

    .line 737
    .line 738
    if-ne v1, v6, :cond_27

    .line 739
    .line 740
    :cond_26
    const/4 v1, 0x1

    .line 741
    goto :goto_12

    .line 742
    :cond_27
    move/from16 v1, v33

    .line 743
    .line 744
    :goto_12
    or-int/2addr v1, v7

    .line 745
    invoke-interface {v11, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 746
    .line 747
    .line 748
    move-result v6

    .line 749
    or-int/2addr v1, v6

    .line 750
    const/16 v7, 0x20

    .line 751
    .line 752
    if-le v5, v7, :cond_28

    .line 753
    .line 754
    invoke-interface {v11, v4}, Lz0/n;->e(I)Z

    .line 755
    .line 756
    .line 757
    move-result v5

    .line 758
    if-nez v5, :cond_29

    .line 759
    .line 760
    :cond_28
    and-int/lit8 v5, p11, 0x30

    .line 761
    .line 762
    if-ne v5, v7, :cond_2a

    .line 763
    .line 764
    :cond_29
    const/4 v5, 0x1

    .line 765
    goto :goto_13

    .line 766
    :cond_2a
    move/from16 v5, v33

    .line 767
    .line 768
    :goto_13
    or-int/2addr v1, v5

    .line 769
    invoke-interface {v11, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 770
    .line 771
    .line 772
    move-result v5

    .line 773
    or-int/2addr v1, v5

    .line 774
    and-int v5, p11, v31

    .line 775
    .line 776
    xor-int v5, v5, v32

    .line 777
    .line 778
    const/high16 v14, 0x20000

    .line 779
    .line 780
    move-object/from16 v6, p6

    .line 781
    .line 782
    if-le v5, v14, :cond_2b

    .line 783
    .line 784
    invoke-interface {v11, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 785
    .line 786
    .line 787
    move-result v7

    .line 788
    if-nez v7, :cond_2c

    .line 789
    .line 790
    :cond_2b
    and-int v7, p11, v32

    .line 791
    .line 792
    if-ne v7, v14, :cond_2d

    .line 793
    .line 794
    :cond_2c
    const/4 v7, 0x1

    .line 795
    goto :goto_14

    .line 796
    :cond_2d
    move/from16 v7, v33

    .line 797
    .line 798
    :goto_14
    or-int/2addr v1, v7

    .line 799
    if-le v5, v14, :cond_2e

    .line 800
    .line 801
    invoke-interface {v11, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 802
    .line 803
    .line 804
    move-result v5

    .line 805
    if-nez v5, :cond_2f

    .line 806
    .line 807
    :cond_2e
    and-int v5, p11, v32

    .line 808
    .line 809
    if-ne v5, v14, :cond_30

    .line 810
    .line 811
    :cond_2f
    const/16 v37, 0x1

    .line 812
    .line 813
    goto :goto_15

    .line 814
    :cond_30
    move/from16 v37, v33

    .line 815
    .line 816
    :goto_15
    or-int v1, v1, v37

    .line 817
    .line 818
    move/from16 v8, v34

    .line 819
    .line 820
    invoke-interface {v11, v8}, Lz0/n;->c(Z)Z

    .line 821
    .line 822
    .line 823
    move-result v5

    .line 824
    or-int/2addr v1, v5

    .line 825
    move-object/from16 v9, p1

    .line 826
    .line 827
    invoke-interface {v11, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 828
    .line 829
    .line 830
    move-result v5

    .line 831
    or-int/2addr v1, v5

    .line 832
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 833
    .line 834
    .line 835
    move-result-object v5

    .line 836
    if-nez v1, :cond_31

    .line 837
    .line 838
    move-object/from16 v15, v38

    .line 839
    .line 840
    if-ne v5, v15, :cond_32

    .line 841
    .line 842
    :cond_31
    move-object/from16 v23, v0

    .line 843
    .line 844
    new-instance v0, LO9/d$b;

    .line 845
    .line 846
    move-object v5, v10

    .line 847
    const/4 v10, 0x0

    .line 848
    move-object/from16 v1, v23

    .line 849
    .line 850
    check-cast v1, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 851
    .line 852
    move-object/from16 v7, p6

    .line 853
    .line 854
    invoke-direct/range {v0 .. v10}, LO9/d$b;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;LO9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLN8/d;Lkotlin/coroutines/Continuation;)V

    .line 855
    .line 856
    .line 857
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 858
    .line 859
    .line 860
    move-object v5, v0

    .line 861
    :cond_32
    check-cast v5, Loi/p;

    .line 862
    .line 863
    invoke-interface {v11}, Lz0/n;->J()V

    .line 864
    .line 865
    .line 866
    invoke-static {v12, v13, v5, v11}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 867
    .line 868
    .line 869
    invoke-interface {v11}, Lz0/n;->J()V

    .line 870
    .line 871
    .line 872
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 873
    .line 874
    goto/16 :goto_2c

    .line 875
    .line 876
    :goto_16
    const v0, -0x2eeb1ce3

    .line 877
    .line 878
    .line 879
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 880
    .line 881
    .line 882
    invoke-interface {v11}, Lz0/n;->J()V

    .line 883
    .line 884
    .line 885
    goto/16 :goto_2c

    .line 886
    .line 887
    :goto_17
    const v2, -0x2f1b4e67

    .line 888
    .line 889
    .line 890
    invoke-interface {v11, v2}, Lz0/n;->P(I)V

    .line 891
    .line 892
    .line 893
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 894
    .line 895
    .line 896
    move-result v2

    .line 897
    const/4 v4, 0x3

    .line 898
    const/16 v10, 0x1b

    .line 899
    .line 900
    const/16 v12, 0xe

    .line 901
    .line 902
    if-eq v2, v4, :cond_33

    .line 903
    .line 904
    const/4 v4, 0x5

    .line 905
    if-eq v2, v4, :cond_33

    .line 906
    .line 907
    const/4 v4, 0x1

    .line 908
    if-eq v2, v4, :cond_33

    .line 909
    .line 910
    const/16 v4, 0x2a

    .line 911
    .line 912
    if-eq v2, v4, :cond_33

    .line 913
    .line 914
    const/4 v4, 0x2

    .line 915
    if-eq v2, v4, :cond_33

    .line 916
    .line 917
    if-eq v2, v12, :cond_33

    .line 918
    .line 919
    if-ne v2, v10, :cond_34

    .line 920
    .line 921
    :cond_33
    const/4 v4, 0x0

    .line 922
    goto :goto_18

    .line 923
    :cond_34
    new-instance v2, Lkotlin/Pair;

    .line 924
    .line 925
    const/4 v4, 0x0

    .line 926
    invoke-direct {v2, v4, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 927
    .line 928
    .line 929
    move-object/from16 p1, v5

    .line 930
    .line 931
    goto :goto_1a

    .line 932
    :goto_18
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 933
    .line 934
    .line 935
    move-result-object v2

    .line 936
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 937
    .line 938
    .line 939
    move-result-object v16

    .line 940
    if-eqz v16, :cond_35

    .line 941
    .line 942
    invoke-static/range {v16 .. v16}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 943
    .line 944
    .line 945
    move-result v16

    .line 946
    move-object/from16 p1, v5

    .line 947
    .line 948
    invoke-static/range {v16 .. v16}, LF3/m;->c(I)J

    .line 949
    .line 950
    .line 951
    move-result-wide v4

    .line 952
    new-instance v7, LV0/y;

    .line 953
    .line 954
    invoke-direct {v7, v4, v5}, LV0/y;-><init>(J)V

    .line 955
    .line 956
    .line 957
    goto :goto_19

    .line 958
    :cond_35
    move-object/from16 p1, v5

    .line 959
    .line 960
    const/4 v7, 0x0

    .line 961
    :goto_19
    new-instance v4, Lkotlin/Pair;

    .line 962
    .line 963
    invoke-direct {v4, v2, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 964
    .line 965
    .line 966
    move-object v2, v4

    .line 967
    :goto_1a
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 968
    .line 969
    .line 970
    move-result-object v4

    .line 971
    move-object v7, v4

    .line 972
    check-cast v7, Ljava/lang/String;

    .line 973
    .line 974
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 975
    .line 976
    .line 977
    move-result-object v2

    .line 978
    check-cast v2, LV0/y;

    .line 979
    .line 980
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 981
    .line 982
    .line 983
    move-result-object v4

    .line 984
    if-eqz v4, :cond_37

    .line 985
    .line 986
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 987
    .line 988
    .line 989
    move-result-object v4

    .line 990
    if-nez v4, :cond_36

    .line 991
    .line 992
    goto :goto_1c

    .line 993
    :cond_36
    :goto_1b
    move-object v5, v4

    .line 994
    goto :goto_1d

    .line 995
    :cond_37
    :goto_1c
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 996
    .line 997
    .line 998
    move-result-object v4

    .line 999
    goto :goto_1b

    .line 1000
    :goto_1d
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v4

    .line 1004
    if-eqz v4, :cond_38

    .line 1005
    .line 1006
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignBadge()Ljava/lang/String;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v4

    .line 1010
    goto :goto_1e

    .line 1011
    :cond_38
    const/4 v4, 0x0

    .line 1012
    :goto_1e
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1013
    .line 1014
    .line 1015
    move-result v14

    .line 1016
    const/16 v10, 0x1e

    .line 1017
    .line 1018
    if-ne v14, v10, :cond_3b

    .line 1019
    .line 1020
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v10

    .line 1024
    if-eqz v10, :cond_39

    .line 1025
    .line 1026
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v10

    .line 1030
    if-eqz v10, :cond_39

    .line 1031
    .line 1032
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getTagline()Ljava/lang/String;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v10

    .line 1036
    if-nez v10, :cond_48

    .line 1037
    .line 1038
    :cond_39
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v10

    .line 1042
    if-eqz v10, :cond_3a

    .line 1043
    .line 1044
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getGenreNames()[Ljava/lang/String;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v10

    .line 1048
    if-eqz v10, :cond_3a

    .line 1049
    .line 1050
    invoke-static {v10}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v10

    .line 1054
    check-cast v10, Ljava/lang/String;

    .line 1055
    .line 1056
    goto/16 :goto_22

    .line 1057
    .line 1058
    :cond_3a
    const/4 v10, 0x0

    .line 1059
    goto/16 :goto_22

    .line 1060
    .line 1061
    :cond_3b
    const/4 v10, 0x6

    .line 1062
    if-ne v14, v10, :cond_3c

    .line 1063
    .line 1064
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v10

    .line 1068
    if-eqz v10, :cond_3a

    .line 1069
    .line 1070
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getGenreNames()[Ljava/lang/String;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v10

    .line 1074
    if-eqz v10, :cond_3a

    .line 1075
    .line 1076
    invoke-static {v10}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v10

    .line 1080
    check-cast v10, Ljava/lang/String;

    .line 1081
    .line 1082
    goto/16 :goto_22

    .line 1083
    .line 1084
    :cond_3c
    const/16 v10, 0x9

    .line 1085
    .line 1086
    if-ne v14, v10, :cond_3e

    .line 1087
    .line 1088
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v10

    .line 1092
    if-eqz v10, :cond_3d

    .line 1093
    .line 1094
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v10

    .line 1098
    if-eqz v10, :cond_3d

    .line 1099
    .line 1100
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getTagline()Ljava/lang/String;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v10

    .line 1104
    if-nez v10, :cond_48

    .line 1105
    .line 1106
    :cond_3d
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v10

    .line 1110
    if-eqz v10, :cond_3a

    .line 1111
    .line 1112
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v10

    .line 1116
    if-eqz v10, :cond_3a

    .line 1117
    .line 1118
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v10

    .line 1122
    goto/16 :goto_22

    .line 1123
    .line 1124
    :cond_3e
    const/16 v10, 0x21

    .line 1125
    .line 1126
    if-ne v14, v10, :cond_40

    .line 1127
    .line 1128
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v10

    .line 1132
    if-eqz v10, :cond_3f

    .line 1133
    .line 1134
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v10

    .line 1138
    if-eqz v10, :cond_3f

    .line 1139
    .line 1140
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getTagline()Ljava/lang/String;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v10

    .line 1144
    if-nez v10, :cond_48

    .line 1145
    .line 1146
    :cond_3f
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v10

    .line 1150
    if-eqz v10, :cond_3a

    .line 1151
    .line 1152
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v10

    .line 1156
    if-eqz v10, :cond_3a

    .line 1157
    .line 1158
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v10

    .line 1162
    goto/16 :goto_22

    .line 1163
    .line 1164
    :cond_40
    const/16 v10, 0xb

    .line 1165
    .line 1166
    if-eq v14, v10, :cond_46

    .line 1167
    .line 1168
    const/16 v10, 0xc

    .line 1169
    .line 1170
    if-ne v14, v10, :cond_41

    .line 1171
    .line 1172
    goto :goto_21

    .line 1173
    :cond_41
    const/16 v10, 0x8

    .line 1174
    .line 1175
    if-eq v14, v10, :cond_43

    .line 1176
    .line 1177
    const/4 v10, 0x2

    .line 1178
    if-eq v14, v10, :cond_43

    .line 1179
    .line 1180
    if-eq v14, v12, :cond_43

    .line 1181
    .line 1182
    const/16 v10, 0x1b

    .line 1183
    .line 1184
    if-ne v14, v10, :cond_42

    .line 1185
    .line 1186
    goto :goto_1f

    .line 1187
    :cond_42
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v10

    .line 1191
    goto :goto_22

    .line 1192
    :cond_43
    :goto_1f
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v10

    .line 1196
    if-eqz v10, :cond_44

    .line 1197
    .line 1198
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v10

    .line 1202
    if-nez v10, :cond_48

    .line 1203
    .line 1204
    :cond_44
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v10

    .line 1208
    if-eqz v10, :cond_45

    .line 1209
    .line 1210
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getUploadingArtistName()Ljava/lang/String;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v10

    .line 1214
    goto :goto_20

    .line 1215
    :cond_45
    const/4 v10, 0x0

    .line 1216
    :goto_20
    if-nez v10, :cond_48

    .line 1217
    .line 1218
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v10

    .line 1222
    if-eqz v10, :cond_3a

    .line 1223
    .line 1224
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getUploadingBrandName()Ljava/lang/String;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v10

    .line 1228
    goto :goto_22

    .line 1229
    :cond_46
    :goto_21
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v10

    .line 1233
    if-eqz v10, :cond_47

    .line 1234
    .line 1235
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v10

    .line 1239
    if-eqz v10, :cond_47

    .line 1240
    .line 1241
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getTagline()Ljava/lang/String;

    .line 1242
    .line 1243
    .line 1244
    move-result-object v10

    .line 1245
    if-nez v10, :cond_48

    .line 1246
    .line 1247
    :cond_47
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v10

    .line 1251
    if-eqz v10, :cond_3a

    .line 1252
    .line 1253
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v10

    .line 1257
    if-eqz v10, :cond_3a

    .line 1258
    .line 1259
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 1260
    .line 1261
    .line 1262
    move-result-object v10

    .line 1263
    :cond_48
    :goto_22
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1264
    .line 1265
    .line 1266
    move-result-object v12

    .line 1267
    if-eqz v12, :cond_49

    .line 1268
    .line 1269
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v12

    .line 1273
    if-eqz v12, :cond_49

    .line 1274
    .line 1275
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 1276
    .line 1277
    .line 1278
    move-result-object v12

    .line 1279
    :goto_23
    move-object v14, v3

    .line 1280
    move-object v3, v10

    .line 1281
    goto :goto_24

    .line 1282
    :cond_49
    const/4 v12, 0x0

    .line 1283
    goto :goto_23

    .line 1284
    :goto_24
    invoke-static {v14}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1285
    .line 1286
    .line 1287
    move-result v10

    .line 1288
    move-object/from16 v17, v9

    .line 1289
    .line 1290
    const/4 v9, 0x0

    .line 1291
    move/from16 v36, v1

    .line 1292
    .line 1293
    move-object v1, v4

    .line 1294
    move-object v4, v12

    .line 1295
    const/4 v12, 0x0

    .line 1296
    move/from16 v39, v8

    .line 1297
    .line 1298
    move-object/from16 v16, v14

    .line 1299
    .line 1300
    move-object/from16 p9, v15

    .line 1301
    .line 1302
    move-object/from16 v40, v17

    .line 1303
    .line 1304
    move/from16 v15, v24

    .line 1305
    .line 1306
    move/from16 v14, v36

    .line 1307
    .line 1308
    const/16 v37, 0x1

    .line 1309
    .line 1310
    move-object v8, v2

    .line 1311
    move-object v2, v5

    .line 1312
    move-object/from16 v5, p1

    .line 1313
    .line 1314
    invoke-static/range {v0 .. v12}, LVb/q0;->b(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;Ljava/lang/String;LV0/y;Lj7/a;ILz0/n;I)V

    .line 1315
    .line 1316
    .line 1317
    move-object v5, v2

    .line 1318
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v12

    .line 1322
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1323
    .line 1324
    .line 1325
    move-result-object v0

    .line 1326
    const v1, 0x1f83b281

    .line 1327
    .line 1328
    .line 1329
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 1330
    .line 1331
    .line 1332
    move-object/from16 v1, v23

    .line 1333
    .line 1334
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1335
    .line 1336
    .line 1337
    move-result v2

    .line 1338
    if-le v14, v15, :cond_4a

    .line 1339
    .line 1340
    invoke-interface {v11, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1341
    .line 1342
    .line 1343
    move-result v3

    .line 1344
    if-nez v3, :cond_4b

    .line 1345
    .line 1346
    :cond_4a
    and-int v3, p11, v30

    .line 1347
    .line 1348
    if-ne v3, v15, :cond_4c

    .line 1349
    .line 1350
    :cond_4b
    move/from16 v3, v37

    .line 1351
    .line 1352
    goto :goto_25

    .line 1353
    :cond_4c
    move/from16 v3, v33

    .line 1354
    .line 1355
    :goto_25
    or-int/2addr v2, v3

    .line 1356
    move-object/from16 v3, v16

    .line 1357
    .line 1358
    invoke-interface {v11, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1359
    .line 1360
    .line 1361
    move-result v4

    .line 1362
    or-int/2addr v2, v4

    .line 1363
    move/from16 v4, v21

    .line 1364
    .line 1365
    const/16 v7, 0x20

    .line 1366
    .line 1367
    if-le v4, v7, :cond_4d

    .line 1368
    .line 1369
    move/from16 v4, p2

    .line 1370
    .line 1371
    invoke-interface {v11, v4}, Lz0/n;->e(I)Z

    .line 1372
    .line 1373
    .line 1374
    move-result v6

    .line 1375
    if-nez v6, :cond_4e

    .line 1376
    .line 1377
    goto :goto_26

    .line 1378
    :cond_4d
    move/from16 v4, p2

    .line 1379
    .line 1380
    :goto_26
    and-int/lit8 v6, p11, 0x30

    .line 1381
    .line 1382
    if-ne v6, v7, :cond_4f

    .line 1383
    .line 1384
    :cond_4e
    move/from16 v6, v37

    .line 1385
    .line 1386
    goto :goto_27

    .line 1387
    :cond_4f
    move/from16 v6, v33

    .line 1388
    .line 1389
    :goto_27
    or-int/2addr v2, v6

    .line 1390
    invoke-interface {v11, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1391
    .line 1392
    .line 1393
    move-result v6

    .line 1394
    or-int/2addr v2, v6

    .line 1395
    and-int v6, p11, v31

    .line 1396
    .line 1397
    xor-int v6, v6, v32

    .line 1398
    .line 1399
    const/high16 v14, 0x20000

    .line 1400
    .line 1401
    move-object/from16 v7, p6

    .line 1402
    .line 1403
    if-le v6, v14, :cond_50

    .line 1404
    .line 1405
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1406
    .line 1407
    .line 1408
    move-result v8

    .line 1409
    if-nez v8, :cond_51

    .line 1410
    .line 1411
    :cond_50
    and-int v8, p11, v32

    .line 1412
    .line 1413
    if-ne v8, v14, :cond_52

    .line 1414
    .line 1415
    :cond_51
    move/from16 v8, v37

    .line 1416
    .line 1417
    goto :goto_28

    .line 1418
    :cond_52
    move/from16 v8, v33

    .line 1419
    .line 1420
    :goto_28
    or-int/2addr v2, v8

    .line 1421
    if-le v6, v14, :cond_53

    .line 1422
    .line 1423
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1424
    .line 1425
    .line 1426
    move-result v6

    .line 1427
    if-nez v6, :cond_55

    .line 1428
    .line 1429
    :cond_53
    and-int v6, p11, v32

    .line 1430
    .line 1431
    if-ne v6, v14, :cond_54

    .line 1432
    .line 1433
    goto :goto_29

    .line 1434
    :cond_54
    move/from16 v37, v33

    .line 1435
    .line 1436
    :cond_55
    :goto_29
    or-int v2, v2, v37

    .line 1437
    .line 1438
    move/from16 v8, v39

    .line 1439
    .line 1440
    invoke-interface {v11, v8}, Lz0/n;->c(Z)Z

    .line 1441
    .line 1442
    .line 1443
    move-result v6

    .line 1444
    or-int/2addr v2, v6

    .line 1445
    move-object/from16 v9, v40

    .line 1446
    .line 1447
    invoke-interface {v11, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1448
    .line 1449
    .line 1450
    move-result v6

    .line 1451
    or-int/2addr v2, v6

    .line 1452
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 1453
    .line 1454
    .line 1455
    move-result-object v6

    .line 1456
    if-nez v2, :cond_56

    .line 1457
    .line 1458
    move-object/from16 v15, p9

    .line 1459
    .line 1460
    if-ne v6, v15, :cond_57

    .line 1461
    .line 1462
    :cond_56
    move-object v2, v0

    .line 1463
    goto :goto_2a

    .line 1464
    :cond_57
    move-object v13, v0

    .line 1465
    goto :goto_2b

    .line 1466
    :goto_2a
    new-instance v0, LO9/d$a;

    .line 1467
    .line 1468
    const/4 v10, 0x0

    .line 1469
    check-cast v1, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 1470
    .line 1471
    move-object/from16 v7, p6

    .line 1472
    .line 1473
    move-object v6, v13

    .line 1474
    move-object v13, v2

    .line 1475
    move-object v2, v6

    .line 1476
    move-object/from16 v6, p6

    .line 1477
    .line 1478
    invoke-direct/range {v0 .. v10}, LO9/d$a;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;LO9/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLN8/d;Lkotlin/coroutines/Continuation;)V

    .line 1479
    .line 1480
    .line 1481
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1482
    .line 1483
    .line 1484
    move-object v6, v0

    .line 1485
    :goto_2b
    check-cast v6, Loi/p;

    .line 1486
    .line 1487
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1488
    .line 1489
    .line 1490
    invoke-static {v12, v13, v6, v11}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1491
    .line 1492
    .line 1493
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1494
    .line 1495
    .line 1496
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1497
    .line 1498
    :goto_2c
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1499
    .line 1500
    .line 1501
    goto :goto_2d

    .line 1502
    :cond_58
    move-object v11, v10

    .line 1503
    const v0, -0x2ee8f1ac

    .line 1504
    .line 1505
    .line 1506
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1507
    .line 1508
    .line 1509
    const v0, 0x7ffffffe

    .line 1510
    .line 1511
    .line 1512
    and-int v0, p11, v0

    .line 1513
    .line 1514
    move/from16 v2, p2

    .line 1515
    .line 1516
    move-object/from16 v6, p6

    .line 1517
    .line 1518
    move-object/from16 v7, p7

    .line 1519
    .line 1520
    move/from16 v9, p9

    .line 1521
    .line 1522
    move-object v4, v5

    .line 1523
    move/from16 v5, p5

    .line 1524
    .line 1525
    move v11, v0

    .line 1526
    move-object/from16 v0, p0

    .line 1527
    .line 1528
    invoke-super/range {v0 .. v11}, LZb/f;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 1529
    .line 1530
    .line 1531
    invoke-interface/range {p10 .. p10}, Lz0/n;->J()V

    .line 1532
    .line 1533
    .line 1534
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1535
    .line 1536
    :goto_2d
    invoke-interface/range {p10 .. p10}, Lz0/n;->J()V

    .line 1537
    .line 1538
    .line 1539
    return-void
.end method
