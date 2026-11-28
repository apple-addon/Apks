.class public final Loa/f;
.super LZb/f;
.source "MusicApp"


# instance fields
.field public final a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LZb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loa/f;->a:Loi/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
    .locals 53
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
    move-object/from16 v3, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move/from16 v5, p2

    .line 6
    .line 7
    move-object/from16 v8, p3

    .line 8
    .line 9
    move-object/from16 v9, p6

    .line 10
    .line 11
    move-object/from16 v2, p7

    .line 12
    .line 13
    move-object/from16 v10, p8

    .line 14
    .line 15
    move-object/from16 v11, p10

    .line 16
    .line 17
    const-string v0, "modifier"

    .line 18
    .line 19
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "entities"

    .line 23
    .line 24
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "gridType"

    .line 28
    .line 29
    move-object/from16 v12, p4

    .line 30
    .line 31
    invoke-static {v12, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v0, "onClicked"

    .line 35
    .line 36
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v0, "onLongClicked"

    .line 40
    .line 41
    invoke-static {v10, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const v0, -0x565e4c3b

    .line 45
    .line 46
    .line 47
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v8, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    move-object v13, v0

    .line 55
    check-cast v13, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialElementKind()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_0

    .line 68
    .line 69
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    move-object v6, v0

    .line 78
    goto :goto_0

    .line 79
    :cond_0
    const/4 v6, 0x0

    .line 80
    :goto_0
    sget-object v0, LRb/n;->i:Lz0/E1;

    .line 81
    .line 82
    invoke-interface {v11, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, LN8/q;

    .line 87
    .line 88
    invoke-interface {v0}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 89
    .line 90
    .line 91
    move-result-object v15

    .line 92
    const/16 v1, 0x140

    .line 93
    .line 94
    const/16 v4, 0x13d

    .line 95
    .line 96
    const/16 v14, 0x1e9

    .line 97
    .line 98
    if-nez v6, :cond_1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eq v0, v14, :cond_6

    .line 106
    .line 107
    :goto_1
    if-nez v6, :cond_2

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_2
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eq v0, v4, :cond_6

    .line 115
    .line 116
    :goto_2
    if-nez v6, :cond_3

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_3
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eq v0, v1, :cond_6

    .line 124
    .line 125
    :goto_3
    if-nez v6, :cond_4

    .line 126
    .line 127
    const/16 v1, 0x17f

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_4
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    const/16 v1, 0x17f

    .line 135
    .line 136
    if-ne v0, v1, :cond_5

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_5
    :goto_4
    move-object v4, v8

    .line 140
    goto :goto_8

    .line 141
    :cond_6
    const/16 v1, 0x17f

    .line 142
    .line 143
    :goto_5
    move-object v0, v8

    .line 144
    check-cast v0, Ljava/lang/Iterable;

    .line 145
    .line 146
    new-instance v1, Ljava/util/ArrayList;

    .line 147
    .line 148
    const/16 v4, 0xa

    .line 149
    .line 150
    invoke-static {v0, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 155
    .line 156
    .line 157
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    if-eqz v4, :cond_9

    .line 166
    .line 167
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 172
    .line 173
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 174
    .line 175
    .line 176
    move-result-object v14

    .line 177
    move-object/from16 v21, v0

    .line 178
    .line 179
    if-eqz v14, :cond_8

    .line 180
    .line 181
    const-string v0, "contents"

    .line 182
    .line 183
    invoke-interface {v14, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 188
    .line 189
    if-eqz v0, :cond_8

    .line 190
    .line 191
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    if-eqz v0, :cond_8

    .line 196
    .line 197
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 202
    .line 203
    if-nez v0, :cond_7

    .line 204
    .line 205
    goto :goto_7

    .line 206
    :cond_7
    move-object v4, v0

    .line 207
    :cond_8
    :goto_7
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-object/from16 v0, v21

    .line 211
    .line 212
    const/16 v14, 0x1e9

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_9
    move-object v4, v1

    .line 216
    :goto_8
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    move-object v14, v0

    .line 221
    check-cast v14, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 222
    .line 223
    sget-object v0, Lp1/o0;->l:Lz0/E1;

    .line 224
    .line 225
    invoke-interface {v11, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    check-cast v0, Ld1/a;

    .line 230
    .line 231
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v21

    .line 239
    if-eqz v21, :cond_a

    .line 240
    .line 241
    invoke-static/range {v21 .. v21}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 242
    .line 243
    .line 244
    move-result v21

    .line 245
    invoke-static/range {v21 .. v21}, LF3/m;->c(I)J

    .line 246
    .line 247
    .line 248
    move-result-wide v7

    .line 249
    new-instance v12, LV0/y;

    .line 250
    .line 251
    invoke-direct {v12, v7, v8}, LV0/y;-><init>(J)V

    .line 252
    .line 253
    .line 254
    move-object v8, v12

    .line 255
    goto :goto_9

    .line 256
    :cond_a
    const/4 v8, 0x0

    .line 257
    :goto_9
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    const/4 v12, 0x1

    .line 262
    const/16 v24, 0x0

    .line 263
    .line 264
    if-eqz v7, :cond_b

    .line 265
    .line 266
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    .line 267
    .line 268
    .line 269
    move-result-object v7

    .line 270
    if-eqz v7, :cond_b

    .line 271
    .line 272
    invoke-interface {v7}, Ljava/util/Map;->isEmpty()Z

    .line 273
    .line 274
    .line 275
    move-result v7

    .line 276
    xor-int/2addr v7, v12

    .line 277
    if-ne v7, v12, :cond_b

    .line 278
    .line 279
    move v7, v12

    .line 280
    goto :goto_a

    .line 281
    :cond_b
    move/from16 v7, v24

    .line 282
    .line 283
    :goto_a
    sget-object v25, LO0/i$a;->a:LO0/i$a;

    .line 284
    .line 285
    const v12, -0x176ea59b

    .line 286
    .line 287
    .line 288
    invoke-interface {v11, v12}, Lz0/n;->P(I)V

    .line 289
    .line 290
    .line 291
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v12

    .line 295
    move-object/from16 v22, v8

    .line 296
    .line 297
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 298
    .line 299
    if-ne v12, v8, :cond_c

    .line 300
    .line 301
    invoke-static {v11}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 302
    .line 303
    .line 304
    move-result-object v12

    .line 305
    :cond_c
    move-object/from16 v26, v12

    .line 306
    .line 307
    check-cast v26, LQ/k;

    .line 308
    .line 309
    invoke-interface {v11}, Lz0/n;->J()V

    .line 310
    .line 311
    .line 312
    const v12, -0x176ebe5e

    .line 313
    .line 314
    .line 315
    invoke-interface {v11, v12}, Lz0/n;->P(I)V

    .line 316
    .line 317
    .line 318
    invoke-interface {v11, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    move-result v12

    .line 322
    const/high16 v23, 0x1c00000

    .line 323
    .line 324
    and-int v23, p11, v23

    .line 325
    .line 326
    const/high16 v27, 0xc00000

    .line 327
    .line 328
    move/from16 v28, v12

    .line 329
    .line 330
    xor-int v12, v23, v27

    .line 331
    .line 332
    move-object/from16 v23, v13

    .line 333
    .line 334
    const/high16 v13, 0x800000

    .line 335
    .line 336
    if-le v12, v13, :cond_d

    .line 337
    .line 338
    invoke-interface {v11, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v12

    .line 342
    if-nez v12, :cond_e

    .line 343
    .line 344
    :cond_d
    and-int v12, p11, v27

    .line 345
    .line 346
    if-ne v12, v13, :cond_f

    .line 347
    .line 348
    :cond_e
    const/4 v12, 0x1

    .line 349
    goto :goto_b

    .line 350
    :cond_f
    move/from16 v12, v24

    .line 351
    .line 352
    :goto_b
    or-int v12, v28, v12

    .line 353
    .line 354
    and-int/lit8 v13, p11, 0x70

    .line 355
    .line 356
    xor-int/lit8 v13, v13, 0x30

    .line 357
    .line 358
    move/from16 v32, v7

    .line 359
    .line 360
    const/16 v7, 0x20

    .line 361
    .line 362
    if-le v13, v7, :cond_11

    .line 363
    .line 364
    invoke-interface {v11, v5}, Lz0/n;->e(I)Z

    .line 365
    .line 366
    .line 367
    move-result v27

    .line 368
    if-nez v27, :cond_10

    .line 369
    .line 370
    goto :goto_c

    .line 371
    :cond_10
    move/from16 v27, v12

    .line 372
    .line 373
    goto :goto_d

    .line 374
    :cond_11
    :goto_c
    move/from16 v27, v12

    .line 375
    .line 376
    and-int/lit8 v12, p11, 0x30

    .line 377
    .line 378
    if-ne v12, v7, :cond_12

    .line 379
    .line 380
    :goto_d
    const/4 v12, 0x1

    .line 381
    goto :goto_e

    .line 382
    :cond_12
    move/from16 v12, v24

    .line 383
    .line 384
    :goto_e
    or-int v12, v27, v12

    .line 385
    .line 386
    invoke-interface {v11, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v27

    .line 390
    or-int v12, v12, v27

    .line 391
    .line 392
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v7

    .line 396
    if-nez v12, :cond_13

    .line 397
    .line 398
    if-ne v7, v8, :cond_14

    .line 399
    .line 400
    :cond_13
    new-instance v7, Loa/c;

    .line 401
    .line 402
    invoke-direct {v7, v0, v10, v5, v4}, Loa/c;-><init>(Ld1/a;Loi/p;ILjava/util/List;)V

    .line 403
    .line 404
    .line 405
    invoke-interface {v11, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    :cond_14
    move-object/from16 v29, v7

    .line 409
    .line 410
    check-cast v29, Loi/a;

    .line 411
    .line 412
    invoke-interface {v11}, Lz0/n;->J()V

    .line 413
    .line 414
    .line 415
    const v0, -0x176ed9e5

    .line 416
    .line 417
    .line 418
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 419
    .line 420
    .line 421
    invoke-interface {v11, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v0

    .line 425
    const/high16 v7, 0x380000

    .line 426
    .line 427
    and-int v7, p11, v7

    .line 428
    .line 429
    const/high16 v12, 0x180000

    .line 430
    .line 431
    xor-int/2addr v7, v12

    .line 432
    move/from16 v27, v12

    .line 433
    .line 434
    const/high16 v12, 0x100000

    .line 435
    .line 436
    if-le v7, v12, :cond_15

    .line 437
    .line 438
    invoke-interface {v11, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    move-result v7

    .line 442
    if-nez v7, :cond_16

    .line 443
    .line 444
    :cond_15
    and-int v7, p11, v27

    .line 445
    .line 446
    if-ne v7, v12, :cond_17

    .line 447
    .line 448
    :cond_16
    const/4 v7, 0x1

    .line 449
    goto :goto_f

    .line 450
    :cond_17
    move/from16 v7, v24

    .line 451
    .line 452
    :goto_f
    or-int/2addr v0, v7

    .line 453
    const/16 v7, 0x20

    .line 454
    .line 455
    if-le v13, v7, :cond_18

    .line 456
    .line 457
    invoke-interface {v11, v5}, Lz0/n;->e(I)Z

    .line 458
    .line 459
    .line 460
    move-result v12

    .line 461
    if-nez v12, :cond_19

    .line 462
    .line 463
    :cond_18
    and-int/lit8 v12, p11, 0x30

    .line 464
    .line 465
    if-ne v12, v7, :cond_1a

    .line 466
    .line 467
    :cond_19
    const/4 v7, 0x1

    .line 468
    goto :goto_10

    .line 469
    :cond_1a
    move/from16 v7, v24

    .line 470
    .line 471
    :goto_10
    or-int/2addr v0, v7

    .line 472
    invoke-interface {v11, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v7

    .line 476
    or-int/2addr v0, v7

    .line 477
    const/high16 v7, 0x70000000

    .line 478
    .line 479
    and-int v7, p11, v7

    .line 480
    .line 481
    const/high16 v34, 0x30000000

    .line 482
    .line 483
    xor-int v7, v7, v34

    .line 484
    .line 485
    const/high16 v12, 0x20000000

    .line 486
    .line 487
    if-le v7, v12, :cond_1b

    .line 488
    .line 489
    invoke-interface {v11, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    move-result v27

    .line 493
    if-nez v27, :cond_1c

    .line 494
    .line 495
    :cond_1b
    move/from16 v27, v0

    .line 496
    .line 497
    goto :goto_11

    .line 498
    :cond_1c
    move/from16 v27, v0

    .line 499
    .line 500
    goto :goto_12

    .line 501
    :goto_11
    and-int v0, p11, v34

    .line 502
    .line 503
    if-ne v0, v12, :cond_1d

    .line 504
    .line 505
    :goto_12
    const/4 v0, 0x1

    .line 506
    goto :goto_13

    .line 507
    :cond_1d
    move/from16 v0, v24

    .line 508
    .line 509
    :goto_13
    or-int v0, v27, v0

    .line 510
    .line 511
    invoke-interface {v11, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 512
    .line 513
    .line 514
    move-result v27

    .line 515
    or-int v0, v0, v27

    .line 516
    .line 517
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v12

    .line 521
    if-nez v0, :cond_1f

    .line 522
    .line 523
    if-ne v12, v8, :cond_1e

    .line 524
    .line 525
    goto :goto_14

    .line 526
    :cond_1e
    move-object v2, v1

    .line 527
    move-object v1, v6

    .line 528
    move-object v0, v12

    .line 529
    const/16 v12, 0x13d

    .line 530
    .line 531
    move v6, v5

    .line 532
    goto :goto_15

    .line 533
    :cond_1f
    :goto_14
    new-instance v0, Loa/d;

    .line 534
    .line 535
    move v12, v5

    .line 536
    move-object v5, v3

    .line 537
    move v3, v12

    .line 538
    const/16 v12, 0x13d

    .line 539
    .line 540
    invoke-direct/range {v0 .. v6}, Loa/d;-><init>(Ljava/lang/String;Loi/q;ILjava/util/List;Loa/f;Ljava/lang/Integer;)V

    .line 541
    .line 542
    .line 543
    move-object v2, v1

    .line 544
    move-object v1, v6

    .line 545
    move v6, v3

    .line 546
    move-object v3, v5

    .line 547
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 548
    .line 549
    .line 550
    :goto_15
    move-object/from16 v30, v0

    .line 551
    .line 552
    check-cast v30, Loi/a;

    .line 553
    .line 554
    invoke-interface {v11}, Lz0/n;->J()V

    .line 555
    .line 556
    .line 557
    const/16 v27, 0x0

    .line 558
    .line 559
    const/16 v28, 0x0

    .line 560
    .line 561
    const/16 v31, 0x1bc

    .line 562
    .line 563
    invoke-static/range {v25 .. v31}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 564
    .line 565
    .line 566
    move-result-object v19

    .line 567
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v4

    .line 571
    const/high16 v25, 0x70000

    .line 572
    .line 573
    const/high16 v26, 0x30000

    .line 574
    .line 575
    if-nez v1, :cond_20

    .line 576
    .line 577
    goto :goto_16

    .line 578
    :cond_20
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 579
    .line 580
    .line 581
    move-result v0

    .line 582
    if-eq v0, v12, :cond_23

    .line 583
    .line 584
    :goto_16
    if-nez v1, :cond_21

    .line 585
    .line 586
    goto :goto_17

    .line 587
    :cond_21
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 588
    .line 589
    .line 590
    move-result v0

    .line 591
    const/16 v12, 0x140

    .line 592
    .line 593
    if-eq v0, v12, :cond_23

    .line 594
    .line 595
    :goto_17
    if-nez v1, :cond_22

    .line 596
    .line 597
    goto :goto_18

    .line 598
    :cond_22
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 599
    .line 600
    .line 601
    move-result v0

    .line 602
    const/16 v12, 0x17f

    .line 603
    .line 604
    if-ne v0, v12, :cond_24

    .line 605
    .line 606
    :cond_23
    move-object/from16 v20, v4

    .line 607
    .line 608
    move v3, v7

    .line 609
    move v5, v13

    .line 610
    move-object/from16 v39, v14

    .line 611
    .line 612
    move-object/from16 v10, v19

    .line 613
    .line 614
    move-object/from16 v2, v23

    .line 615
    .line 616
    const/high16 v1, 0x20000

    .line 617
    .line 618
    const/high16 v4, 0x20000000

    .line 619
    .line 620
    const/16 v6, 0x20

    .line 621
    .line 622
    const/16 v29, 0x1

    .line 623
    .line 624
    move-object/from16 v7, p1

    .line 625
    .line 626
    move-object v13, v8

    .line 627
    move-object v8, v15

    .line 628
    goto/16 :goto_3d

    .line 629
    .line 630
    :cond_24
    :goto_18
    if-nez v1, :cond_26

    .line 631
    .line 632
    :cond_25
    move-object/from16 v20, v4

    .line 633
    .line 634
    move-object/from16 v27, v8

    .line 635
    .line 636
    move v5, v13

    .line 637
    move-object v4, v14

    .line 638
    move-object v3, v15

    .line 639
    move-object/from16 v6, v19

    .line 640
    .line 641
    move-object/from16 v1, v23

    .line 642
    .line 643
    const/high16 v8, 0x20000

    .line 644
    .line 645
    const/high16 v14, 0x20000000

    .line 646
    .line 647
    const/16 v29, 0x1

    .line 648
    .line 649
    const/16 v33, 0x20

    .line 650
    .line 651
    goto/16 :goto_32

    .line 652
    .line 653
    :cond_26
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 654
    .line 655
    .line 656
    move-result v0

    .line 657
    const/16 v1, 0x1e9

    .line 658
    .line 659
    if-ne v0, v1, :cond_25

    .line 660
    .line 661
    const v0, 0x29aeac53

    .line 662
    .line 663
    .line 664
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 665
    .line 666
    .line 667
    const v0, -0x176e02d8

    .line 668
    .line 669
    .line 670
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 671
    .line 672
    .line 673
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v0

    .line 677
    if-ne v0, v8, :cond_27

    .line 678
    .line 679
    invoke-static {}, Ljava/time/Instant;->now()Ljava/time/Instant;

    .line 680
    .line 681
    .line 682
    move-result-object v0

    .line 683
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 684
    .line 685
    .line 686
    move-result-object v0

    .line 687
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 688
    .line 689
    .line 690
    :cond_27
    move-object v1, v0

    .line 691
    check-cast v1, Lz0/t0;

    .line 692
    .line 693
    invoke-interface {v11}, Lz0/n;->J()V

    .line 694
    .line 695
    .line 696
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 697
    .line 698
    .line 699
    move-result-object v0

    .line 700
    if-eqz v0, :cond_28

    .line 701
    .line 702
    const-string v2, "events"

    .line 703
    .line 704
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 705
    .line 706
    .line 707
    move-result-object v0

    .line 708
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 709
    .line 710
    if-eqz v0, :cond_28

    .line 711
    .line 712
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 713
    .line 714
    .line 715
    move-result-object v0

    .line 716
    move-object v2, v0

    .line 717
    goto :goto_19

    .line 718
    :cond_28
    const/4 v2, 0x0

    .line 719
    :goto_19
    if-eqz v2, :cond_2f

    .line 720
    .line 721
    array-length v10, v2

    .line 722
    move/from16 v12, v24

    .line 723
    .line 724
    :goto_1a
    if-ge v12, v10, :cond_2f

    .line 725
    .line 726
    aget-object v17, v2, v12

    .line 727
    .line 728
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 729
    .line 730
    .line 731
    move-result-object v0

    .line 732
    if-eqz v0, :cond_2a

    .line 733
    .line 734
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStartTime()Ljava/lang/String;

    .line 735
    .line 736
    .line 737
    move-result-object v0

    .line 738
    if-eqz v0, :cond_2a

    .line 739
    .line 740
    :try_start_0
    invoke-static {v0}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 741
    .line 742
    .line 743
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 744
    goto :goto_1b

    .line 745
    :catchall_0
    move-exception v0

    .line 746
    invoke-static {v0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 747
    .line 748
    .line 749
    move-result-object v0

    .line 750
    :goto_1b
    instance-of v5, v0, Lai/q$a;

    .line 751
    .line 752
    if-eqz v5, :cond_29

    .line 753
    .line 754
    const/4 v0, 0x0

    .line 755
    :cond_29
    check-cast v0, Ljava/time/Instant;

    .line 756
    .line 757
    move-object v5, v0

    .line 758
    goto :goto_1c

    .line 759
    :cond_2a
    const/4 v5, 0x0

    .line 760
    :goto_1c
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 761
    .line 762
    .line 763
    move-result-object v0

    .line 764
    if-eqz v0, :cond_2c

    .line 765
    .line 766
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEndTime()Ljava/lang/String;

    .line 767
    .line 768
    .line 769
    move-result-object v0

    .line 770
    if-eqz v0, :cond_2c

    .line 771
    .line 772
    :try_start_1
    invoke-static {v0}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 773
    .line 774
    .line 775
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 776
    :goto_1d
    move-object/from16 v20, v4

    .line 777
    .line 778
    goto :goto_1e

    .line 779
    :catchall_1
    move-exception v0

    .line 780
    invoke-static {v0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 781
    .line 782
    .line 783
    move-result-object v0

    .line 784
    goto :goto_1d

    .line 785
    :goto_1e
    instance-of v4, v0, Lai/q$a;

    .line 786
    .line 787
    if-eqz v4, :cond_2b

    .line 788
    .line 789
    const/4 v0, 0x0

    .line 790
    :cond_2b
    check-cast v0, Ljava/time/Instant;

    .line 791
    .line 792
    goto :goto_1f

    .line 793
    :cond_2c
    move-object/from16 v20, v4

    .line 794
    .line 795
    const/4 v0, 0x0

    .line 796
    :goto_1f
    if-eqz v5, :cond_2e

    .line 797
    .line 798
    if-eqz v0, :cond_2e

    .line 799
    .line 800
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 801
    .line 802
    .line 803
    move-result-object v4

    .line 804
    check-cast v4, Ljava/time/Instant;

    .line 805
    .line 806
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 807
    .line 808
    .line 809
    move-result v4

    .line 810
    if-nez v4, :cond_2d

    .line 811
    .line 812
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 813
    .line 814
    .line 815
    move-result-object v4

    .line 816
    check-cast v4, Ljava/time/Instant;

    .line 817
    .line 818
    invoke-virtual {v4, v5}, Ljava/time/Instant;->isAfter(Ljava/time/Instant;)Z

    .line 819
    .line 820
    .line 821
    move-result v4

    .line 822
    if-eqz v4, :cond_2e

    .line 823
    .line 824
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    move-result-object v4

    .line 828
    check-cast v4, Ljava/time/Instant;

    .line 829
    .line 830
    invoke-virtual {v4, v0}, Ljava/time/Instant;->isBefore(Ljava/time/Instant;)Z

    .line 831
    .line 832
    .line 833
    move-result v0

    .line 834
    if-eqz v0, :cond_2e

    .line 835
    .line 836
    :cond_2d
    move-object/from16 v0, v17

    .line 837
    .line 838
    goto :goto_20

    .line 839
    :cond_2e
    add-int/lit8 v12, v12, 0x1

    .line 840
    .line 841
    move-object/from16 v4, v20

    .line 842
    .line 843
    goto :goto_1a

    .line 844
    :cond_2f
    move-object/from16 v20, v4

    .line 845
    .line 846
    const/4 v0, 0x0

    .line 847
    :goto_20
    instance-of v4, v0, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 848
    .line 849
    if-eqz v4, :cond_30

    .line 850
    .line 851
    check-cast v0, Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 852
    .line 853
    goto :goto_21

    .line 854
    :cond_30
    const/4 v0, 0x0

    .line 855
    :goto_21
    if-eqz v0, :cond_32

    .line 856
    .line 857
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 858
    .line 859
    .line 860
    move-result-object v4

    .line 861
    if-nez v4, :cond_31

    .line 862
    .line 863
    goto :goto_23

    .line 864
    :cond_31
    :goto_22
    move-object v10, v4

    .line 865
    goto :goto_24

    .line 866
    :cond_32
    :goto_23
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 867
    .line 868
    .line 869
    move-result-object v4

    .line 870
    goto :goto_22

    .line 871
    :goto_24
    sget-object v4, Lq3/c;->a:Lz0/O0;

    .line 872
    .line 873
    invoke-interface {v11, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 874
    .line 875
    .line 876
    move-result-object v4

    .line 877
    check-cast v4, Landroidx/lifecycle/C;

    .line 878
    .line 879
    const v5, -0x176d9eb4

    .line 880
    .line 881
    .line 882
    invoke-interface {v11, v5}, Lz0/n;->P(I)V

    .line 883
    .line 884
    .line 885
    invoke-interface {v11, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 886
    .line 887
    .line 888
    move-result v5

    .line 889
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 890
    .line 891
    .line 892
    move-result-object v12

    .line 893
    if-nez v5, :cond_33

    .line 894
    .line 895
    if-ne v12, v8, :cond_34

    .line 896
    .line 897
    :cond_33
    new-instance v12, LW/u;

    .line 898
    .line 899
    const/4 v5, 0x4

    .line 900
    invoke-direct {v12, v4, v5, v1}, LW/u;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 901
    .line 902
    .line 903
    invoke-interface {v11, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 904
    .line 905
    .line 906
    :cond_34
    check-cast v12, Loi/l;

    .line 907
    .line 908
    invoke-interface {v11}, Lz0/n;->J()V

    .line 909
    .line 910
    .line 911
    invoke-static {v4, v12, v11}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 912
    .line 913
    .line 914
    if-eqz v0, :cond_35

    .line 915
    .line 916
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 917
    .line 918
    .line 919
    move-result-object v4

    .line 920
    move-object v12, v4

    .line 921
    goto :goto_25

    .line 922
    :cond_35
    const/4 v12, 0x0

    .line 923
    :goto_25
    const v4, -0x176d6090

    .line 924
    .line 925
    .line 926
    invoke-interface {v11, v4}, Lz0/n;->P(I)V

    .line 927
    .line 928
    .line 929
    invoke-interface {v11, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 930
    .line 931
    .line 932
    move-result v4

    .line 933
    invoke-interface {v11, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 934
    .line 935
    .line 936
    move-result v5

    .line 937
    or-int/2addr v4, v5

    .line 938
    const/high16 v5, 0x20000000

    .line 939
    .line 940
    if-le v7, v5, :cond_36

    .line 941
    .line 942
    invoke-interface {v11, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 943
    .line 944
    .line 945
    move-result v17

    .line 946
    if-nez v17, :cond_37

    .line 947
    .line 948
    :cond_36
    move-object/from16 p1, v0

    .line 949
    .line 950
    goto :goto_26

    .line 951
    :cond_37
    move-object/from16 p1, v0

    .line 952
    .line 953
    goto :goto_27

    .line 954
    :goto_26
    and-int v0, p11, v34

    .line 955
    .line 956
    if-ne v0, v5, :cond_38

    .line 957
    .line 958
    :goto_27
    const/4 v0, 0x1

    .line 959
    goto :goto_28

    .line 960
    :cond_38
    move/from16 v0, v24

    .line 961
    .line 962
    :goto_28
    or-int/2addr v0, v4

    .line 963
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 964
    .line 965
    .line 966
    move-result-object v4

    .line 967
    if-nez v0, :cond_3a

    .line 968
    .line 969
    if-ne v4, v8, :cond_39

    .line 970
    .line 971
    goto :goto_29

    .line 972
    :cond_39
    move-object/from16 v1, p1

    .line 973
    .line 974
    move/from16 v35, v5

    .line 975
    .line 976
    move-object/from16 v27, v8

    .line 977
    .line 978
    move-object/from16 v28, v20

    .line 979
    .line 980
    const/high16 v8, 0x20000

    .line 981
    .line 982
    goto :goto_2a

    .line 983
    :cond_3a
    :goto_29
    new-instance v0, Loa/f$b;

    .line 984
    .line 985
    move/from16 v35, v5

    .line 986
    .line 987
    const/4 v5, 0x0

    .line 988
    move-object v4, v1

    .line 989
    move-object/from16 v27, v8

    .line 990
    .line 991
    move-object/from16 v28, v20

    .line 992
    .line 993
    const/high16 v8, 0x20000

    .line 994
    .line 995
    move-object/from16 v1, p1

    .line 996
    .line 997
    invoke-direct/range {v0 .. v5}, Loa/f$b;-><init>(Lcom/apple/android/music/mediaapi/models/StationEvent;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loa/f;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 998
    .line 999
    .line 1000
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1001
    .line 1002
    .line 1003
    move-object v4, v0

    .line 1004
    :goto_2a
    check-cast v4, Loi/p;

    .line 1005
    .line 1006
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1007
    .line 1008
    .line 1009
    invoke-static {v12, v4, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1010
    .line 1011
    .line 1012
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v11

    .line 1016
    if-eqz v1, :cond_3b

    .line 1017
    .line 1018
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v0

    .line 1022
    move-object v12, v0

    .line 1023
    goto :goto_2b

    .line 1024
    :cond_3b
    const/4 v12, 0x0

    .line 1025
    :goto_2b
    if-eqz v1, :cond_3c

    .line 1026
    .line 1027
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v0

    .line 1031
    move v2, v13

    .line 1032
    move-object v13, v0

    .line 1033
    goto :goto_2c

    .line 1034
    :cond_3c
    move v2, v13

    .line 1035
    const/4 v13, 0x0

    .line 1036
    :goto_2c
    if-eqz v1, :cond_3d

    .line 1037
    .line 1038
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v0

    .line 1042
    if-nez v0, :cond_3e

    .line 1043
    .line 1044
    :cond_3d
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v0

    .line 1048
    :cond_3e
    if-eqz v1, :cond_40

    .line 1049
    .line 1050
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getHeroImageUrl()Ljava/lang/String;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v1

    .line 1054
    if-nez v1, :cond_3f

    .line 1055
    .line 1056
    goto :goto_2e

    .line 1057
    :cond_3f
    :goto_2d
    move-object/from16 v16, v1

    .line 1058
    .line 1059
    goto :goto_2f

    .line 1060
    :cond_40
    :goto_2e
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v1

    .line 1064
    goto :goto_2d

    .line 1065
    :goto_2f
    const/16 v20, 0x0

    .line 1066
    .line 1067
    const/16 v18, 0x0

    .line 1068
    .line 1069
    move v5, v2

    .line 1070
    move-object v4, v14

    .line 1071
    move-object v1, v15

    .line 1072
    move-object/from16 v17, v22

    .line 1073
    .line 1074
    move-object/from16 v2, v23

    .line 1075
    .line 1076
    const/16 v29, 0x1

    .line 1077
    .line 1078
    move-object v14, v0

    .line 1079
    move-object v15, v10

    .line 1080
    move-object/from16 v10, v19

    .line 1081
    .line 1082
    move-object/from16 v19, p10

    .line 1083
    .line 1084
    invoke-static/range {v10 .. v20}, LVb/m0;->a(LO0/i;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;Lj7/a;Lz0/n;I)V

    .line 1085
    .line 1086
    .line 1087
    move-object/from16 v11, v19

    .line 1088
    .line 1089
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v12

    .line 1093
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v13

    .line 1097
    const v0, -0x176cbaee

    .line 1098
    .line 1099
    .line 1100
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1101
    .line 1102
    .line 1103
    and-int v0, p11, v25

    .line 1104
    .line 1105
    xor-int v0, v0, v26

    .line 1106
    .line 1107
    if-le v0, v8, :cond_41

    .line 1108
    .line 1109
    invoke-interface {v11, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1110
    .line 1111
    .line 1112
    move-result v0

    .line 1113
    if-nez v0, :cond_42

    .line 1114
    .line 1115
    :cond_41
    and-int v0, p11, v26

    .line 1116
    .line 1117
    if-ne v0, v8, :cond_43

    .line 1118
    .line 1119
    :cond_42
    move/from16 v0, v29

    .line 1120
    .line 1121
    goto :goto_30

    .line 1122
    :cond_43
    move/from16 v0, v24

    .line 1123
    .line 1124
    :goto_30
    invoke-interface {v11, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1125
    .line 1126
    .line 1127
    move-result v8

    .line 1128
    or-int/2addr v0, v8

    .line 1129
    const/high16 v14, 0x20000000

    .line 1130
    .line 1131
    if-le v7, v14, :cond_44

    .line 1132
    .line 1133
    invoke-interface {v11, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1134
    .line 1135
    .line 1136
    move-result v7

    .line 1137
    if-nez v7, :cond_45

    .line 1138
    .line 1139
    :cond_44
    and-int v7, p11, v34

    .line 1140
    .line 1141
    if-ne v7, v14, :cond_46

    .line 1142
    .line 1143
    :cond_45
    move/from16 v7, v29

    .line 1144
    .line 1145
    goto :goto_31

    .line 1146
    :cond_46
    move/from16 v7, v24

    .line 1147
    .line 1148
    :goto_31
    or-int/2addr v0, v7

    .line 1149
    invoke-interface {v11, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1150
    .line 1151
    .line 1152
    move-result v7

    .line 1153
    or-int/2addr v0, v7

    .line 1154
    const/16 v7, 0x20

    .line 1155
    .line 1156
    if-le v5, v7, :cond_47

    .line 1157
    .line 1158
    invoke-interface {v11, v6}, Lz0/n;->e(I)Z

    .line 1159
    .line 1160
    .line 1161
    move-result v5

    .line 1162
    if-nez v5, :cond_48

    .line 1163
    .line 1164
    :cond_47
    and-int/lit8 v5, p11, 0x30

    .line 1165
    .line 1166
    if-ne v5, v7, :cond_49

    .line 1167
    .line 1168
    :cond_48
    move/from16 v24, v29

    .line 1169
    .line 1170
    :cond_49
    or-int v0, v0, v24

    .line 1171
    .line 1172
    move-object/from16 v5, v28

    .line 1173
    .line 1174
    invoke-interface {v11, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1175
    .line 1176
    .line 1177
    move-result v7

    .line 1178
    or-int/2addr v0, v7

    .line 1179
    move/from16 v7, v32

    .line 1180
    .line 1181
    invoke-interface {v11, v7}, Lz0/n;->c(Z)Z

    .line 1182
    .line 1183
    .line 1184
    move-result v8

    .line 1185
    or-int/2addr v0, v8

    .line 1186
    invoke-interface {v11, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1187
    .line 1188
    .line 1189
    move-result v8

    .line 1190
    or-int/2addr v0, v8

    .line 1191
    invoke-interface {v11, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1192
    .line 1193
    .line 1194
    move-result v8

    .line 1195
    or-int/2addr v0, v8

    .line 1196
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v8

    .line 1200
    if-nez v0, :cond_4a

    .line 1201
    .line 1202
    move-object/from16 v10, v27

    .line 1203
    .line 1204
    if-ne v8, v10, :cond_4b

    .line 1205
    .line 1206
    :cond_4a
    new-instance v0, Loa/f$c;

    .line 1207
    .line 1208
    const/4 v10, 0x0

    .line 1209
    move v8, v6

    .line 1210
    move-object v6, v5

    .line 1211
    move v5, v8

    .line 1212
    move-object v8, v1

    .line 1213
    move-object v1, v9

    .line 1214
    move-object v9, v15

    .line 1215
    invoke-direct/range {v0 .. v10}, Loa/f$c;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loa/f;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;ZLN8/d;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 1216
    .line 1217
    .line 1218
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1219
    .line 1220
    .line 1221
    move-object v8, v0

    .line 1222
    :cond_4b
    check-cast v8, Loi/p;

    .line 1223
    .line 1224
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1225
    .line 1226
    .line 1227
    invoke-static {v12, v13, v8, v11}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1228
    .line 1229
    .line 1230
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1231
    .line 1232
    .line 1233
    goto/16 :goto_42

    .line 1234
    .line 1235
    :goto_32
    const v0, 0x29e17097

    .line 1236
    .line 1237
    .line 1238
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1239
    .line 1240
    .line 1241
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->STATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 1242
    .line 1243
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v0

    .line 1247
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1248
    .line 1249
    .line 1250
    move-result v0

    .line 1251
    if-eqz v0, :cond_5d

    .line 1252
    .line 1253
    if-nez p9, :cond_5d

    .line 1254
    .line 1255
    const v0, 0x29e25def

    .line 1256
    .line 1257
    .line 1258
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1259
    .line 1260
    .line 1261
    move-object v2, v4

    .line 1262
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v4

    .line 1266
    const v0, 0x382d18f6

    .line 1267
    .line 1268
    .line 1269
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1270
    .line 1271
    .line 1272
    invoke-static {v1}, Loa/g;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 1273
    .line 1274
    .line 1275
    move-result-object v0

    .line 1276
    if-nez v0, :cond_51

    .line 1277
    .line 1278
    const v0, -0xde4e83f

    .line 1279
    .line 1280
    .line 1281
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1282
    .line 1283
    .line 1284
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v0

    .line 1288
    if-nez v0, :cond_50

    .line 1289
    .line 1290
    const v0, 0x72906026

    .line 1291
    .line 1292
    .line 1293
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1294
    .line 1295
    .line 1296
    instance-of v0, v1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 1297
    .line 1298
    if-eqz v0, :cond_4c

    .line 1299
    .line 1300
    move-object v13, v1

    .line 1301
    check-cast v13, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 1302
    .line 1303
    goto :goto_33

    .line 1304
    :cond_4c
    const/4 v13, 0x0

    .line 1305
    :goto_33
    if-eqz v13, :cond_4d

    .line 1306
    .line 1307
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1308
    .line 1309
    .line 1310
    move-result-object v0

    .line 1311
    if-eqz v0, :cond_4d

    .line 1312
    .line 1313
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v0

    .line 1317
    goto :goto_34

    .line 1318
    :cond_4d
    const/4 v0, 0x0

    .line 1319
    :goto_34
    if-eqz v0, :cond_4f

    .line 1320
    .line 1321
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1322
    .line 1323
    .line 1324
    move-result v0

    .line 1325
    if-nez v0, :cond_4e

    .line 1326
    .line 1327
    goto :goto_35

    .line 1328
    :cond_4e
    const/16 v16, 0x0

    .line 1329
    .line 1330
    goto :goto_36

    .line 1331
    :cond_4f
    :goto_35
    const v0, 0x7f14085a

    .line 1332
    .line 1333
    .line 1334
    invoke-static {v11, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v0

    .line 1338
    move-object/from16 v16, v0

    .line 1339
    .line 1340
    :goto_36
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1341
    .line 1342
    .line 1343
    move-object/from16 v0, v16

    .line 1344
    .line 1345
    :cond_50
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1346
    .line 1347
    .line 1348
    :cond_51
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1349
    .line 1350
    .line 1351
    move v9, v7

    .line 1352
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1353
    .line 1354
    .line 1355
    move-result-object v7

    .line 1356
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 1357
    .line 1358
    .line 1359
    move-result v10

    .line 1360
    move/from16 v35, v14

    .line 1361
    .line 1362
    invoke-static {v1}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1363
    .line 1364
    .line 1365
    move-result v14

    .line 1366
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 1367
    .line 1368
    .line 1369
    move-result v12

    .line 1370
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 1371
    .line 1372
    .line 1373
    move-result v13

    .line 1374
    const/16 v19, 0x0

    .line 1375
    .line 1376
    const/16 v21, 0x0

    .line 1377
    .line 1378
    move-object v15, v2

    .line 1379
    const/4 v2, 0x0

    .line 1380
    move-object/from16 v16, v3

    .line 1381
    .line 1382
    const/4 v3, 0x0

    .line 1383
    move-object/from16 v23, v1

    .line 1384
    .line 1385
    move-object v1, v6

    .line 1386
    const/4 v6, 0x0

    .line 1387
    move/from16 v18, v8

    .line 1388
    .line 1389
    const/4 v8, 0x0

    .line 1390
    const/4 v11, 0x0

    .line 1391
    move-object/from16 v17, v15

    .line 1392
    .line 1393
    const/4 v15, 0x0

    .line 1394
    move-object/from16 v28, v16

    .line 1395
    .line 1396
    const/16 v16, 0x0

    .line 1397
    .line 1398
    move-object/from16 v30, v17

    .line 1399
    .line 1400
    const/16 v17, 0x0

    .line 1401
    .line 1402
    move/from16 v31, v18

    .line 1403
    .line 1404
    const/16 v18, 0x0

    .line 1405
    .line 1406
    move/from16 v36, v9

    .line 1407
    .line 1408
    move-object/from16 v9, v22

    .line 1409
    .line 1410
    const/16 v22, 0x0

    .line 1411
    .line 1412
    move-object/from16 v37, v23

    .line 1413
    .line 1414
    const v23, 0x7c4a6

    .line 1415
    .line 1416
    .line 1417
    move/from16 v42, v5

    .line 1418
    .line 1419
    move-object/from16 v44, v20

    .line 1420
    .line 1421
    move-object/from16 v41, v27

    .line 1422
    .line 1423
    move-object/from16 v38, v28

    .line 1424
    .line 1425
    move-object/from16 v39, v30

    .line 1426
    .line 1427
    move/from16 v40, v32

    .line 1428
    .line 1429
    move/from16 v43, v36

    .line 1430
    .line 1431
    move-object/from16 v20, p10

    .line 1432
    .line 1433
    move-object v5, v0

    .line 1434
    invoke-static/range {v1 .. v23}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 1435
    .line 1436
    .line 1437
    move-object/from16 v11, v20

    .line 1438
    .line 1439
    invoke-virtual/range {v37 .. v37}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v10

    .line 1443
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v12

    .line 1447
    const v0, -0x176bf948

    .line 1448
    .line 1449
    .line 1450
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1451
    .line 1452
    .line 1453
    and-int v0, p11, v25

    .line 1454
    .line 1455
    xor-int v0, v0, v26

    .line 1456
    .line 1457
    const/high16 v1, 0x20000

    .line 1458
    .line 1459
    move-object/from16 v7, p6

    .line 1460
    .line 1461
    if-le v0, v1, :cond_52

    .line 1462
    .line 1463
    invoke-interface {v11, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1464
    .line 1465
    .line 1466
    move-result v0

    .line 1467
    if-nez v0, :cond_53

    .line 1468
    .line 1469
    :cond_52
    and-int v0, p11, v26

    .line 1470
    .line 1471
    if-ne v0, v1, :cond_54

    .line 1472
    .line 1473
    :cond_53
    move/from16 v0, v29

    .line 1474
    .line 1475
    :goto_37
    move-object/from16 v2, v37

    .line 1476
    .line 1477
    goto :goto_38

    .line 1478
    :cond_54
    move/from16 v0, v24

    .line 1479
    .line 1480
    goto :goto_37

    .line 1481
    :goto_38
    invoke-interface {v11, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1482
    .line 1483
    .line 1484
    move-result v1

    .line 1485
    or-int/2addr v0, v1

    .line 1486
    move/from16 v3, v43

    .line 1487
    .line 1488
    const/high16 v4, 0x20000000

    .line 1489
    .line 1490
    if-le v3, v4, :cond_55

    .line 1491
    .line 1492
    move-object/from16 v3, p0

    .line 1493
    .line 1494
    invoke-interface {v11, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1495
    .line 1496
    .line 1497
    move-result v1

    .line 1498
    if-nez v1, :cond_56

    .line 1499
    .line 1500
    goto :goto_39

    .line 1501
    :cond_55
    move-object/from16 v3, p0

    .line 1502
    .line 1503
    :goto_39
    and-int v1, p11, v34

    .line 1504
    .line 1505
    if-ne v1, v4, :cond_57

    .line 1506
    .line 1507
    :cond_56
    move/from16 v1, v29

    .line 1508
    .line 1509
    goto :goto_3a

    .line 1510
    :cond_57
    move/from16 v1, v24

    .line 1511
    .line 1512
    :goto_3a
    or-int/2addr v0, v1

    .line 1513
    move-object/from16 v4, v39

    .line 1514
    .line 1515
    invoke-interface {v11, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1516
    .line 1517
    .line 1518
    move-result v1

    .line 1519
    or-int/2addr v0, v1

    .line 1520
    move/from16 v5, v42

    .line 1521
    .line 1522
    const/16 v6, 0x20

    .line 1523
    .line 1524
    if-le v5, v6, :cond_58

    .line 1525
    .line 1526
    move/from16 v5, p2

    .line 1527
    .line 1528
    invoke-interface {v11, v5}, Lz0/n;->e(I)Z

    .line 1529
    .line 1530
    .line 1531
    move-result v1

    .line 1532
    if-nez v1, :cond_59

    .line 1533
    .line 1534
    goto :goto_3b

    .line 1535
    :cond_58
    move/from16 v5, p2

    .line 1536
    .line 1537
    :goto_3b
    and-int/lit8 v1, p11, 0x30

    .line 1538
    .line 1539
    if-ne v1, v6, :cond_5a

    .line 1540
    .line 1541
    :cond_59
    move/from16 v24, v29

    .line 1542
    .line 1543
    :cond_5a
    or-int v0, v0, v24

    .line 1544
    .line 1545
    move-object/from16 v6, v44

    .line 1546
    .line 1547
    invoke-interface {v11, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1548
    .line 1549
    .line 1550
    move-result v1

    .line 1551
    or-int/2addr v0, v1

    .line 1552
    move/from16 v1, v40

    .line 1553
    .line 1554
    invoke-interface {v11, v1}, Lz0/n;->c(Z)Z

    .line 1555
    .line 1556
    .line 1557
    move-result v8

    .line 1558
    or-int/2addr v0, v8

    .line 1559
    move-object/from16 v8, v38

    .line 1560
    .line 1561
    invoke-interface {v11, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1562
    .line 1563
    .line 1564
    move-result v9

    .line 1565
    or-int/2addr v0, v9

    .line 1566
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 1567
    .line 1568
    .line 1569
    move-result-object v9

    .line 1570
    if-nez v0, :cond_5b

    .line 1571
    .line 1572
    move-object/from16 v13, v41

    .line 1573
    .line 1574
    if-ne v9, v13, :cond_5c

    .line 1575
    .line 1576
    :cond_5b
    new-instance v0, Loa/f$d;

    .line 1577
    .line 1578
    const/4 v9, 0x0

    .line 1579
    move-object/from16 v52, v7

    .line 1580
    .line 1581
    move v7, v1

    .line 1582
    move-object/from16 v1, v52

    .line 1583
    .line 1584
    invoke-direct/range {v0 .. v9}, Loa/f$d;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loa/f;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;ZLN8/d;Lkotlin/coroutines/Continuation;)V

    .line 1585
    .line 1586
    .line 1587
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1588
    .line 1589
    .line 1590
    move-object v9, v0

    .line 1591
    :cond_5c
    check-cast v9, Loi/p;

    .line 1592
    .line 1593
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1594
    .line 1595
    .line 1596
    invoke-static {v10, v12, v9, v11}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1597
    .line 1598
    .line 1599
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1600
    .line 1601
    .line 1602
    goto :goto_3c

    .line 1603
    :cond_5d
    const v0, 0x29f812ed

    .line 1604
    .line 1605
    .line 1606
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1607
    .line 1608
    .line 1609
    const v0, 0x7ffffffe

    .line 1610
    .line 1611
    .line 1612
    and-int v12, p11, v0

    .line 1613
    .line 1614
    move-object/from16 v1, p0

    .line 1615
    .line 1616
    move-object/from16 v2, p1

    .line 1617
    .line 1618
    move/from16 v3, p2

    .line 1619
    .line 1620
    move-object/from16 v4, p3

    .line 1621
    .line 1622
    move-object/from16 v5, p4

    .line 1623
    .line 1624
    move/from16 v6, p5

    .line 1625
    .line 1626
    move-object/from16 v7, p6

    .line 1627
    .line 1628
    move-object/from16 v8, p7

    .line 1629
    .line 1630
    move-object v9, v10

    .line 1631
    move/from16 v10, p9

    .line 1632
    .line 1633
    invoke-super/range {v1 .. v12}, LZb/f;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 1634
    .line 1635
    .line 1636
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1637
    .line 1638
    .line 1639
    :goto_3c
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1640
    .line 1641
    .line 1642
    goto/16 :goto_42

    .line 1643
    .line 1644
    :goto_3d
    const v0, 0x299e05d3

    .line 1645
    .line 1646
    .line 1647
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1648
    .line 1649
    .line 1650
    invoke-interface {v7, v10}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 1651
    .line 1652
    .line 1653
    move-result-object v0

    .line 1654
    move/from16 v33, v6

    .line 1655
    .line 1656
    invoke-virtual/range {v39 .. v39}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1657
    .line 1658
    .line 1659
    move-result-object v6

    .line 1660
    const/16 v18, 0x0

    .line 1661
    .line 1662
    move-object/from16 v28, v20

    .line 1663
    .line 1664
    const/16 v20, 0x0

    .line 1665
    .line 1666
    move/from16 v31, v1

    .line 1667
    .line 1668
    const/4 v1, 0x0

    .line 1669
    move-object/from16 v37, v2

    .line 1670
    .line 1671
    const/4 v2, 0x0

    .line 1672
    move/from16 v36, v3

    .line 1673
    .line 1674
    const/4 v3, 0x0

    .line 1675
    move/from16 v35, v4

    .line 1676
    .line 1677
    const/4 v4, 0x0

    .line 1678
    move/from16 v42, v5

    .line 1679
    .line 1680
    const/4 v5, 0x0

    .line 1681
    const/4 v7, 0x0

    .line 1682
    const/4 v9, 0x0

    .line 1683
    const/4 v10, 0x0

    .line 1684
    const/4 v11, 0x0

    .line 1685
    const/4 v12, 0x0

    .line 1686
    move-object/from16 v27, v13

    .line 1687
    .line 1688
    const/4 v13, 0x0

    .line 1689
    const/4 v14, 0x0

    .line 1690
    const/4 v15, 0x0

    .line 1691
    const/16 v16, 0x0

    .line 1692
    .line 1693
    const/16 v17, 0x0

    .line 1694
    .line 1695
    const/16 v21, 0x0

    .line 1696
    .line 1697
    move-object/from16 v38, v8

    .line 1698
    .line 1699
    move-object/from16 v8, v22

    .line 1700
    .line 1701
    const v22, 0x7febe

    .line 1702
    .line 1703
    .line 1704
    move-object/from16 v19, p10

    .line 1705
    .line 1706
    move-object/from16 v48, v27

    .line 1707
    .line 1708
    move-object/from16 v51, v28

    .line 1709
    .line 1710
    move/from16 v47, v32

    .line 1711
    .line 1712
    move/from16 v50, v36

    .line 1713
    .line 1714
    move-object/from16 v23, v37

    .line 1715
    .line 1716
    move-object/from16 v45, v38

    .line 1717
    .line 1718
    move-object/from16 v46, v39

    .line 1719
    .line 1720
    move/from16 v49, v42

    .line 1721
    .line 1722
    invoke-static/range {v0 .. v22}, LVb/x0;->a(LO0/i;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;LV0/y;FLj7/a;ZZILH0/h;LVb/I;ILz1/X;ILz0/n;III)V

    .line 1723
    .line 1724
    .line 1725
    move-object/from16 v11, v19

    .line 1726
    .line 1727
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1728
    .line 1729
    .line 1730
    move-result-object v10

    .line 1731
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1732
    .line 1733
    .line 1734
    move-result-object v12

    .line 1735
    const v0, -0x176e6100

    .line 1736
    .line 1737
    .line 1738
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 1739
    .line 1740
    .line 1741
    and-int v0, p11, v25

    .line 1742
    .line 1743
    xor-int v0, v0, v26

    .line 1744
    .line 1745
    const/high16 v8, 0x20000

    .line 1746
    .line 1747
    move-object/from16 v1, p6

    .line 1748
    .line 1749
    if-le v0, v8, :cond_5e

    .line 1750
    .line 1751
    invoke-interface {v11, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1752
    .line 1753
    .line 1754
    move-result v0

    .line 1755
    if-nez v0, :cond_5f

    .line 1756
    .line 1757
    :cond_5e
    and-int v0, p11, v26

    .line 1758
    .line 1759
    if-ne v0, v8, :cond_60

    .line 1760
    .line 1761
    :cond_5f
    move/from16 v0, v29

    .line 1762
    .line 1763
    :goto_3e
    move-object/from16 v2, v23

    .line 1764
    .line 1765
    goto :goto_3f

    .line 1766
    :cond_60
    move/from16 v0, v24

    .line 1767
    .line 1768
    goto :goto_3e

    .line 1769
    :goto_3f
    invoke-interface {v11, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1770
    .line 1771
    .line 1772
    move-result v3

    .line 1773
    or-int/2addr v0, v3

    .line 1774
    move/from16 v9, v50

    .line 1775
    .line 1776
    const/high16 v4, 0x20000000

    .line 1777
    .line 1778
    move-object/from16 v3, p0

    .line 1779
    .line 1780
    if-le v9, v4, :cond_61

    .line 1781
    .line 1782
    invoke-interface {v11, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1783
    .line 1784
    .line 1785
    move-result v5

    .line 1786
    if-nez v5, :cond_62

    .line 1787
    .line 1788
    :cond_61
    and-int v5, p11, v34

    .line 1789
    .line 1790
    if-ne v5, v4, :cond_63

    .line 1791
    .line 1792
    :cond_62
    move/from16 v4, v29

    .line 1793
    .line 1794
    goto :goto_40

    .line 1795
    :cond_63
    move/from16 v4, v24

    .line 1796
    .line 1797
    :goto_40
    or-int/2addr v0, v4

    .line 1798
    move-object/from16 v4, v46

    .line 1799
    .line 1800
    invoke-interface {v11, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1801
    .line 1802
    .line 1803
    move-result v5

    .line 1804
    or-int/2addr v0, v5

    .line 1805
    move/from16 v5, v49

    .line 1806
    .line 1807
    const/16 v7, 0x20

    .line 1808
    .line 1809
    if-le v5, v7, :cond_64

    .line 1810
    .line 1811
    move/from16 v5, p2

    .line 1812
    .line 1813
    invoke-interface {v11, v5}, Lz0/n;->e(I)Z

    .line 1814
    .line 1815
    .line 1816
    move-result v6

    .line 1817
    if-nez v6, :cond_65

    .line 1818
    .line 1819
    goto :goto_41

    .line 1820
    :cond_64
    move/from16 v5, p2

    .line 1821
    .line 1822
    :goto_41
    and-int/lit8 v6, p11, 0x30

    .line 1823
    .line 1824
    if-ne v6, v7, :cond_66

    .line 1825
    .line 1826
    :cond_65
    move/from16 v24, v29

    .line 1827
    .line 1828
    :cond_66
    or-int v0, v0, v24

    .line 1829
    .line 1830
    move-object/from16 v6, v51

    .line 1831
    .line 1832
    invoke-interface {v11, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1833
    .line 1834
    .line 1835
    move-result v7

    .line 1836
    or-int/2addr v0, v7

    .line 1837
    move/from16 v7, v47

    .line 1838
    .line 1839
    invoke-interface {v11, v7}, Lz0/n;->c(Z)Z

    .line 1840
    .line 1841
    .line 1842
    move-result v8

    .line 1843
    or-int/2addr v0, v8

    .line 1844
    move-object/from16 v8, v45

    .line 1845
    .line 1846
    invoke-interface {v11, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 1847
    .line 1848
    .line 1849
    move-result v9

    .line 1850
    or-int/2addr v0, v9

    .line 1851
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 1852
    .line 1853
    .line 1854
    move-result-object v9

    .line 1855
    if-nez v0, :cond_67

    .line 1856
    .line 1857
    move-object/from16 v13, v48

    .line 1858
    .line 1859
    if-ne v9, v13, :cond_68

    .line 1860
    .line 1861
    :cond_67
    new-instance v0, Loa/f$a;

    .line 1862
    .line 1863
    const/4 v9, 0x0

    .line 1864
    invoke-direct/range {v0 .. v9}, Loa/f$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loa/f;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;ZLN8/d;Lkotlin/coroutines/Continuation;)V

    .line 1865
    .line 1866
    .line 1867
    invoke-interface {v11, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1868
    .line 1869
    .line 1870
    move-object v9, v0

    .line 1871
    :cond_68
    check-cast v9, Loi/p;

    .line 1872
    .line 1873
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1874
    .line 1875
    .line 1876
    invoke-static {v10, v12, v9, v11}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1877
    .line 1878
    .line 1879
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1880
    .line 1881
    .line 1882
    :goto_42
    invoke-interface {v11}, Lz0/n;->J()V

    .line 1883
    .line 1884
    .line 1885
    return-void
.end method
