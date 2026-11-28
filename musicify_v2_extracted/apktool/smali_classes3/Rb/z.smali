.class public final LRb/z;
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
    iput-boolean p1, p0, LRb/z;->a:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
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
    move-object/from16 v9, p4

    .line 28
    .line 29
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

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
    const v0, 0x6214b1df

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
    move-object v11, v0

    .line 53
    check-cast v11, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 56
    .line 57
    invoke-interface {v10, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    move-object v12, v0

    .line 62
    check-cast v12, Landroid/content/Context;

    .line 63
    .line 64
    sget-object v0, Lp1/o0;->l:Lz0/E1;

    .line 65
    .line 66
    invoke-interface {v10, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Ld1/a;

    .line 71
    .line 72
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    if-eqz v2, :cond_0

    .line 81
    .line 82
    invoke-static {v2}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    invoke-static {v2}, LF3/m;->c(I)J

    .line 87
    .line 88
    .line 89
    move-result-wide v14

    .line 90
    new-instance v2, LV0/y;

    .line 91
    .line 92
    invoke-direct {v2, v14, v15}, LV0/y;-><init>(J)V

    .line 93
    .line 94
    .line 95
    move-object v14, v2

    .line 96
    goto :goto_0

    .line 97
    :cond_0
    const/4 v14, 0x0

    .line 98
    :goto_0
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 99
    .line 100
    const v2, -0x89f11d8

    .line 101
    .line 102
    .line 103
    invoke-interface {v10, v2}, Lz0/n;->P(I)V

    .line 104
    .line 105
    .line 106
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 111
    .line 112
    if-ne v2, v6, :cond_1

    .line 113
    .line 114
    invoke-static {v10}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    :cond_1
    move-object/from16 v16, v2

    .line 119
    .line 120
    check-cast v16, LQ/k;

    .line 121
    .line 122
    invoke-interface {v10}, Lz0/n;->J()V

    .line 123
    .line 124
    .line 125
    const v2, -0x89f29c2

    .line 126
    .line 127
    .line 128
    invoke-interface {v10, v2}, Lz0/n;->P(I)V

    .line 129
    .line 130
    .line 131
    invoke-interface {v10, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    const/high16 v17, 0x1c00000

    .line 136
    .line 137
    and-int v17, p11, v17

    .line 138
    .line 139
    const/high16 v22, 0xc00000

    .line 140
    .line 141
    xor-int v13, v17, v22

    .line 142
    .line 143
    const/high16 v9, 0x800000

    .line 144
    .line 145
    move-object/from16 v23, v14

    .line 146
    .line 147
    if-le v13, v9, :cond_2

    .line 148
    .line 149
    invoke-interface {v10, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v17

    .line 153
    if-nez v17, :cond_3

    .line 154
    .line 155
    :cond_2
    and-int v14, p11, v22

    .line 156
    .line 157
    if-ne v14, v9, :cond_4

    .line 158
    .line 159
    :cond_3
    const/4 v14, 0x1

    .line 160
    goto :goto_1

    .line 161
    :cond_4
    const/4 v14, 0x0

    .line 162
    :goto_1
    or-int/2addr v2, v14

    .line 163
    and-int/lit8 v14, p11, 0x70

    .line 164
    .line 165
    xor-int/lit8 v14, v14, 0x30

    .line 166
    .line 167
    const/16 v9, 0x20

    .line 168
    .line 169
    if-le v14, v9, :cond_5

    .line 170
    .line 171
    invoke-interface {v10, v4}, Lz0/n;->e(I)Z

    .line 172
    .line 173
    .line 174
    move-result v17

    .line 175
    if-nez v17, :cond_6

    .line 176
    .line 177
    :cond_5
    move/from16 v17, v2

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_6
    move/from16 v17, v2

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :goto_2
    and-int/lit8 v2, p11, 0x30

    .line 184
    .line 185
    if-ne v2, v9, :cond_7

    .line 186
    .line 187
    :goto_3
    const/4 v2, 0x1

    .line 188
    goto :goto_4

    .line 189
    :cond_7
    const/4 v2, 0x0

    .line 190
    :goto_4
    or-int v2, v17, v2

    .line 191
    .line 192
    invoke-interface {v10, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v17

    .line 196
    or-int v2, v2, v17

    .line 197
    .line 198
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v9

    .line 202
    if-nez v2, :cond_8

    .line 203
    .line 204
    if-ne v9, v6, :cond_9

    .line 205
    .line 206
    :cond_8
    new-instance v9, LRb/w;

    .line 207
    .line 208
    invoke-direct {v9, v0, v8, v4, v3}, LRb/w;-><init>(Ld1/a;Loi/p;ILjava/util/List;)V

    .line 209
    .line 210
    .line 211
    invoke-interface {v10, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    :cond_9
    move-object/from16 v19, v9

    .line 215
    .line 216
    check-cast v19, Loi/a;

    .line 217
    .line 218
    invoke-interface {v10}, Lz0/n;->J()V

    .line 219
    .line 220
    .line 221
    const v0, -0x89f41bf

    .line 222
    .line 223
    .line 224
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 225
    .line 226
    .line 227
    invoke-interface {v10, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    const/high16 v2, 0x380000

    .line 232
    .line 233
    and-int v2, p11, v2

    .line 234
    .line 235
    const/high16 v9, 0x180000

    .line 236
    .line 237
    xor-int/2addr v2, v9

    .line 238
    move/from16 v17, v9

    .line 239
    .line 240
    const/high16 v9, 0x100000

    .line 241
    .line 242
    if-le v2, v9, :cond_a

    .line 243
    .line 244
    invoke-interface {v10, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-nez v2, :cond_b

    .line 249
    .line 250
    :cond_a
    and-int v2, p11, v17

    .line 251
    .line 252
    if-ne v2, v9, :cond_c

    .line 253
    .line 254
    :cond_b
    const/4 v2, 0x1

    .line 255
    goto :goto_5

    .line 256
    :cond_c
    const/4 v2, 0x0

    .line 257
    :goto_5
    or-int/2addr v0, v2

    .line 258
    const/16 v2, 0x20

    .line 259
    .line 260
    if-le v14, v2, :cond_d

    .line 261
    .line 262
    invoke-interface {v10, v4}, Lz0/n;->e(I)Z

    .line 263
    .line 264
    .line 265
    move-result v9

    .line 266
    if-nez v9, :cond_e

    .line 267
    .line 268
    :cond_d
    and-int/lit8 v9, p11, 0x30

    .line 269
    .line 270
    if-ne v9, v2, :cond_f

    .line 271
    .line 272
    :cond_e
    const/4 v2, 0x1

    .line 273
    goto :goto_6

    .line 274
    :cond_f
    const/4 v2, 0x0

    .line 275
    :goto_6
    or-int/2addr v0, v2

    .line 276
    invoke-interface {v10, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    or-int/2addr v0, v2

    .line 281
    const/high16 v9, 0x70000000

    .line 282
    .line 283
    and-int v2, p11, v9

    .line 284
    .line 285
    const/high16 v27, 0x30000000

    .line 286
    .line 287
    xor-int v2, v2, v27

    .line 288
    .line 289
    const/high16 v7, 0x20000000

    .line 290
    .line 291
    if-le v2, v7, :cond_10

    .line 292
    .line 293
    invoke-interface {v10, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v17

    .line 297
    if-nez v17, :cond_11

    .line 298
    .line 299
    :cond_10
    move/from16 v28, v9

    .line 300
    .line 301
    goto :goto_7

    .line 302
    :cond_11
    move/from16 v28, v9

    .line 303
    .line 304
    goto :goto_8

    .line 305
    :goto_7
    and-int v9, p11, v27

    .line 306
    .line 307
    if-ne v9, v7, :cond_12

    .line 308
    .line 309
    :goto_8
    const/4 v9, 0x1

    .line 310
    goto :goto_9

    .line 311
    :cond_12
    const/4 v9, 0x0

    .line 312
    :goto_9
    or-int/2addr v0, v9

    .line 313
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v9

    .line 317
    if-nez v0, :cond_14

    .line 318
    .line 319
    if-ne v9, v6, :cond_13

    .line 320
    .line 321
    goto :goto_a

    .line 322
    :cond_13
    move-object v0, v9

    .line 323
    move v9, v2

    .line 324
    goto :goto_b

    .line 325
    :cond_14
    :goto_a
    new-instance v0, LRb/x;

    .line 326
    .line 327
    move v9, v4

    .line 328
    move-object v4, v3

    .line 329
    move v3, v9

    .line 330
    move v9, v2

    .line 331
    move-object/from16 v2, p7

    .line 332
    .line 333
    invoke-direct/range {v0 .. v5}, LRb/x;-><init>(Ljava/lang/String;Loi/q;ILjava/util/List;LRb/z;)V

    .line 334
    .line 335
    .line 336
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    :goto_b
    move-object/from16 v20, v0

    .line 340
    .line 341
    check-cast v20, Loi/a;

    .line 342
    .line 343
    invoke-interface {v10}, Lz0/n;->J()V

    .line 344
    .line 345
    .line 346
    const/16 v17, 0x0

    .line 347
    .line 348
    const/16 v18, 0x0

    .line 349
    .line 350
    const/16 v21, 0x1bc

    .line 351
    .line 352
    invoke-static/range {v15 .. v21}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->STATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 361
    .line 362
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    if-eqz v1, :cond_33

    .line 371
    .line 372
    const v1, -0xb3fef0c

    .line 373
    .line 374
    .line 375
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 376
    .line 377
    .line 378
    invoke-static {v11}, Loa/g;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v15

    .line 382
    const-string v1, "context"

    .line 383
    .line 384
    invoke-static {v12, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    if-eqz p9, :cond_15

    .line 388
    .line 389
    invoke-static {v11}, Loa/g;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    :goto_c
    move-object v7, v1

    .line 394
    :goto_d
    const/4 v12, 0x0

    .line 395
    goto/16 :goto_14

    .line 396
    .line 397
    :cond_15
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    if-eqz v1, :cond_16

    .line 402
    .line 403
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    goto :goto_e

    .line 408
    :cond_16
    const/4 v1, 0x0

    .line 409
    :goto_e
    const-string v2, "Episode"

    .line 410
    .line 411
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    move-result v1

    .line 415
    if-eqz v1, :cond_1e

    .line 416
    .line 417
    const/4 v1, 0x0

    .line 418
    const/4 v2, 0x1

    .line 419
    invoke-static {v11, v1, v2, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 420
    .line 421
    .line 422
    move-result-object v3

    .line 423
    instance-of v1, v3, Lcom/apple/android/music/model/RadioShow;

    .line 424
    .line 425
    if-eqz v1, :cond_17

    .line 426
    .line 427
    check-cast v3, Lcom/apple/android/music/model/RadioShow;

    .line 428
    .line 429
    invoke-virtual {v3}, Lcom/apple/android/music/model/RadioShow;->getStartTime()Ljava/util/Date;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-virtual {v3}, Lcom/apple/android/music/model/RadioShow;->getEndTime()Ljava/util/Date;

    .line 434
    .line 435
    .line 436
    move-result-object v3

    .line 437
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 438
    .line 439
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 440
    .line 441
    .line 442
    move-result-object v5

    .line 443
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v4

    .line 447
    const/16 v5, 0x4000

    .line 448
    .line 449
    filled-new-array {v5}, [I

    .line 450
    .line 451
    .line 452
    move-result-object v5

    .line 453
    invoke-static {v1, v3, v4, v5}, Lcom/apple/android/music/utils/L0;->d(Ljava/util/Date;Ljava/util/Date;Z[I)Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    goto :goto_c

    .line 458
    :cond_17
    instance-of v1, v3, Lcom/apple/android/music/model/RadioStation;

    .line 459
    .line 460
    if-eqz v1, :cond_1d

    .line 461
    .line 462
    move-object v1, v3

    .line 463
    check-cast v1, Lcom/apple/android/music/model/RadioStation;

    .line 464
    .line 465
    invoke-virtual {v1}, Lcom/apple/android/music/model/RadioStation;->getAirTime()Lcom/apple/android/music/model/AirTime;

    .line 466
    .line 467
    .line 468
    move-result-object v4

    .line 469
    if-eqz v4, :cond_19

    .line 470
    .line 471
    invoke-virtual {v1}, Lcom/apple/android/music/model/RadioStation;->getAirTime()Lcom/apple/android/music/model/AirTime;

    .line 472
    .line 473
    .line 474
    move-result-object v4

    .line 475
    sget v5, Lcom/apple/android/music/utils/J;->b:I

    .line 476
    .line 477
    if-eqz v4, :cond_18

    .line 478
    .line 479
    :try_start_0
    invoke-virtual {v4}, Lcom/apple/android/music/model/AirTime;->getStart()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v5

    .line 483
    goto :goto_f

    .line 484
    :cond_18
    const/4 v5, 0x0

    .line 485
    :goto_f
    invoke-static {v5}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 486
    .line 487
    .line 488
    move-result-object v5

    .line 489
    invoke-static {v5}, Ljava/util/Date;->from(Ljava/time/Instant;)Ljava/util/Date;

    .line 490
    .line 491
    .line 492
    move-result-object v5

    .line 493
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 494
    .line 495
    .line 496
    goto :goto_10

    .line 497
    :catch_0
    if-eqz v4, :cond_19

    .line 498
    .line 499
    invoke-virtual {v4}, Lcom/apple/android/music/model/AirTime;->getStart()Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    :cond_19
    const/4 v5, 0x0

    .line 503
    :goto_10
    invoke-virtual {v1}, Lcom/apple/android/music/model/RadioStation;->getDescription()Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v4

    .line 507
    invoke-virtual {v1}, Lcom/apple/android/music/model/RadioStation;->getEpisodeNumber()I

    .line 508
    .line 509
    .line 510
    move-result v2

    .line 511
    const/4 v7, -0x1

    .line 512
    move-object/from16 p4, v1

    .line 513
    .line 514
    const-string v1, "toUpperCase(...)"

    .line 515
    .line 516
    move-object/from16 p7, v3

    .line 517
    .line 518
    const-string v3, "getDefault(...)"

    .line 519
    .line 520
    if-eq v2, v7, :cond_1a

    .line 521
    .line 522
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/model/RadioStation;->getEpisodeNumber()I

    .line 523
    .line 524
    .line 525
    move-result v2

    .line 526
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    const v4, 0x7f1404ab

    .line 535
    .line 536
    .line 537
    invoke-virtual {v12, v4, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v2

    .line 541
    const-string v4, "getString(...)"

    .line 542
    .line 543
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 544
    .line 545
    .line 546
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 547
    .line 548
    .line 549
    move-result-object v4

    .line 550
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v2, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v2

    .line 557
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    :goto_11
    move-object v7, v2

    .line 561
    goto/16 :goto_d

    .line 562
    .line 563
    :cond_1a
    if-eqz v5, :cond_1b

    .line 564
    .line 565
    sget-object v2, Lcom/apple/android/music/utils/J$a;->MONTH_DAY_YEAR:Lcom/apple/android/music/utils/J$a;

    .line 566
    .line 567
    const/4 v7, 0x0

    .line 568
    invoke-static {v12, v5, v2, v7}, Lcom/apple/android/music/utils/J;->s(Landroid/content/Context;Ljava/util/Date;Lcom/apple/android/music/utils/J$a;Ljava/time/ZoneId;)Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v2

    .line 572
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 573
    .line 574
    .line 575
    move-result-object v4

    .line 576
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v2, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v2

    .line 583
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    goto :goto_11

    .line 587
    :cond_1b
    const/4 v7, 0x0

    .line 588
    if-eqz v4, :cond_1c

    .line 589
    .line 590
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 591
    .line 592
    .line 593
    move-result v2

    .line 594
    if-nez v2, :cond_1c

    .line 595
    .line 596
    sget-object v2, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 597
    .line 598
    const/4 v12, 0x0

    .line 599
    invoke-static {v4, v12}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 600
    .line 601
    .line 602
    move-result-object v2

    .line 603
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v2

    .line 607
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 608
    .line 609
    .line 610
    move-result-object v4

    .line 611
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v2, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v2

    .line 618
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 619
    .line 620
    .line 621
    move-object v7, v2

    .line 622
    goto :goto_14

    .line 623
    :cond_1c
    :goto_12
    const/4 v12, 0x0

    .line 624
    goto :goto_13

    .line 625
    :cond_1d
    move-object/from16 p7, v3

    .line 626
    .line 627
    const/4 v7, 0x0

    .line 628
    goto :goto_12

    .line 629
    :goto_13
    if-eqz p7, :cond_1f

    .line 630
    .line 631
    invoke-interface/range {p7 .. p7}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v1

    .line 635
    move-object v7, v1

    .line 636
    goto :goto_14

    .line 637
    :cond_1e
    const/4 v7, 0x0

    .line 638
    goto/16 :goto_d

    .line 639
    .line 640
    :cond_1f
    :goto_14
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 641
    .line 642
    invoke-interface {v10, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v1

    .line 646
    check-cast v1, Lbc/l;

    .line 647
    .line 648
    iget v2, v1, Lbc/l;->b:F

    .line 649
    .line 650
    const/4 v4, 0x0

    .line 651
    const/4 v5, 0x0

    .line 652
    const/4 v3, 0x0

    .line 653
    move-object v1, v6

    .line 654
    const/16 v6, 0xe

    .line 655
    .line 656
    move-object/from16 v12, p3

    .line 657
    .line 658
    move-object/from16 p4, v7

    .line 659
    .line 660
    move/from16 v17, v9

    .line 661
    .line 662
    const/16 v25, 0x1

    .line 663
    .line 664
    move/from16 v7, p2

    .line 665
    .line 666
    move-object v9, v1

    .line 667
    move-object/from16 v1, p1

    .line 668
    .line 669
    invoke-static/range {v1 .. v6}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 670
    .line 671
    .line 672
    move-result-object v1

    .line 673
    invoke-interface {v1, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 674
    .line 675
    .line 676
    move-result-object v0

    .line 677
    invoke-static {v11}, Loa/g;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v1

    .line 681
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 682
    .line 683
    .line 684
    move-result-object v4

    .line 685
    invoke-static {v11}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 686
    .line 687
    .line 688
    move-result v2

    .line 689
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 690
    .line 691
    .line 692
    move-result v3

    .line 693
    const v5, -0x89e8d4a

    .line 694
    .line 695
    .line 696
    invoke-interface {v10, v5}, Lz0/n;->P(I)V

    .line 697
    .line 698
    .line 699
    const/high16 v5, 0x800000

    .line 700
    .line 701
    if-le v13, v5, :cond_20

    .line 702
    .line 703
    invoke-interface {v10, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 704
    .line 705
    .line 706
    move-result v6

    .line 707
    if-nez v6, :cond_21

    .line 708
    .line 709
    :cond_20
    and-int v6, p11, v22

    .line 710
    .line 711
    if-ne v6, v5, :cond_22

    .line 712
    .line 713
    :cond_21
    move/from16 v5, v25

    .line 714
    .line 715
    :goto_15
    const/16 v6, 0x20

    .line 716
    .line 717
    goto :goto_16

    .line 718
    :cond_22
    const/4 v5, 0x0

    .line 719
    goto :goto_15

    .line 720
    :goto_16
    if-le v14, v6, :cond_23

    .line 721
    .line 722
    invoke-interface {v10, v7}, Lz0/n;->e(I)Z

    .line 723
    .line 724
    .line 725
    move-result v13

    .line 726
    if-nez v13, :cond_24

    .line 727
    .line 728
    :cond_23
    and-int/lit8 v13, p11, 0x30

    .line 729
    .line 730
    if-ne v13, v6, :cond_25

    .line 731
    .line 732
    :cond_24
    move/from16 v13, v25

    .line 733
    .line 734
    goto :goto_17

    .line 735
    :cond_25
    const/4 v13, 0x0

    .line 736
    :goto_17
    or-int/2addr v5, v13

    .line 737
    invoke-interface {v10, v12}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 738
    .line 739
    .line 740
    move-result v13

    .line 741
    or-int/2addr v5, v13

    .line 742
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v13

    .line 746
    if-nez v5, :cond_26

    .line 747
    .line 748
    if-ne v13, v9, :cond_27

    .line 749
    .line 750
    :cond_26
    new-instance v13, LRb/y;

    .line 751
    .line 752
    invoke-direct {v13, v7, v12, v8}, LRb/y;-><init>(ILjava/util/List;Loi/p;)V

    .line 753
    .line 754
    .line 755
    invoke-interface {v10, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 756
    .line 757
    .line 758
    :cond_27
    check-cast v13, Loi/a;

    .line 759
    .line 760
    invoke-interface {v10}, Lz0/n;->J()V

    .line 761
    .line 762
    .line 763
    shl-int/lit8 v5, p11, 0xf

    .line 764
    .line 765
    and-int v5, v5, v28

    .line 766
    .line 767
    const/4 v8, 0x0

    .line 768
    move-object v12, v11

    .line 769
    move-object v11, v13

    .line 770
    const/4 v13, 0x0

    .line 771
    move/from16 v18, v14

    .line 772
    .line 773
    move v14, v3

    .line 774
    const/4 v3, 0x0

    .line 775
    move/from16 v26, v6

    .line 776
    .line 777
    const/4 v6, 0x0

    .line 778
    const/4 v7, 0x0

    .line 779
    move/from16 v19, v17

    .line 780
    .line 781
    const/16 v17, 0x0

    .line 782
    .line 783
    move/from16 v20, v18

    .line 784
    .line 785
    const/16 v18, 0x21c8

    .line 786
    .line 787
    move-object/from16 p1, v10

    .line 788
    .line 789
    move v10, v2

    .line 790
    move-object v2, v15

    .line 791
    move-object/from16 v15, p1

    .line 792
    .line 793
    move/from16 v16, v5

    .line 794
    .line 795
    move-object/from16 v29, v9

    .line 796
    .line 797
    move-object/from16 p1, v12

    .line 798
    .line 799
    move/from16 v31, v19

    .line 800
    .line 801
    move/from16 v30, v20

    .line 802
    .line 803
    move-object/from16 v5, v23

    .line 804
    .line 805
    const/16 v24, 0x0

    .line 806
    .line 807
    move-object/from16 v12, p4

    .line 808
    .line 809
    move/from16 v9, p5

    .line 810
    .line 811
    invoke-static/range {v0 .. v18}, LVb/D;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ZILoi/a;Ljava/lang/String;ZZLz0/n;III)V

    .line 812
    .line 813
    .line 814
    move-object v7, v2

    .line 815
    move-object v6, v12

    .line 816
    move-object v10, v15

    .line 817
    sget-object v0, LRb/n;->i:Lz0/E1;

    .line 818
    .line 819
    invoke-interface {v10, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    move-result-object v0

    .line 823
    check-cast v0, LN8/q;

    .line 824
    .line 825
    invoke-interface {v0}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 826
    .line 827
    .line 828
    move-result-object v5

    .line 829
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 830
    .line 831
    .line 832
    move-result-object v9

    .line 833
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 834
    .line 835
    .line 836
    move-result-object v11

    .line 837
    invoke-static/range {p9 .. p9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 838
    .line 839
    .line 840
    move-result-object v12

    .line 841
    const v0, -0x89e6726

    .line 842
    .line 843
    .line 844
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 845
    .line 846
    .line 847
    const/high16 v0, 0x70000

    .line 848
    .line 849
    and-int v0, p11, v0

    .line 850
    .line 851
    const/high16 v1, 0x30000

    .line 852
    .line 853
    xor-int/2addr v0, v1

    .line 854
    const/high16 v2, 0x20000

    .line 855
    .line 856
    if-le v0, v2, :cond_28

    .line 857
    .line 858
    move-object/from16 v0, p6

    .line 859
    .line 860
    invoke-interface {v10, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 861
    .line 862
    .line 863
    move-result v3

    .line 864
    if-nez v3, :cond_29

    .line 865
    .line 866
    goto :goto_18

    .line 867
    :cond_28
    move-object/from16 v0, p6

    .line 868
    .line 869
    :goto_18
    and-int v1, p11, v1

    .line 870
    .line 871
    if-ne v1, v2, :cond_2a

    .line 872
    .line 873
    :cond_29
    move/from16 v14, v25

    .line 874
    .line 875
    :goto_19
    move-object/from16 v2, p1

    .line 876
    .line 877
    goto :goto_1a

    .line 878
    :cond_2a
    move/from16 v14, v24

    .line 879
    .line 880
    goto :goto_19

    .line 881
    :goto_1a
    invoke-interface {v10, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 882
    .line 883
    .line 884
    move-result v1

    .line 885
    or-int/2addr v1, v14

    .line 886
    move/from16 v3, v31

    .line 887
    .line 888
    const/high16 v4, 0x20000000

    .line 889
    .line 890
    if-le v3, v4, :cond_2b

    .line 891
    .line 892
    move-object/from16 v3, p0

    .line 893
    .line 894
    invoke-interface {v10, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 895
    .line 896
    .line 897
    move-result v8

    .line 898
    if-nez v8, :cond_2c

    .line 899
    .line 900
    goto :goto_1b

    .line 901
    :cond_2b
    move-object/from16 v3, p0

    .line 902
    .line 903
    :goto_1b
    and-int v8, p11, v27

    .line 904
    .line 905
    if-ne v8, v4, :cond_2d

    .line 906
    .line 907
    :cond_2c
    move/from16 v14, v25

    .line 908
    .line 909
    goto :goto_1c

    .line 910
    :cond_2d
    move/from16 v14, v24

    .line 911
    .line 912
    :goto_1c
    or-int/2addr v1, v14

    .line 913
    move/from16 v4, v30

    .line 914
    .line 915
    const/16 v8, 0x20

    .line 916
    .line 917
    if-le v4, v8, :cond_2e

    .line 918
    .line 919
    move/from16 v4, p2

    .line 920
    .line 921
    invoke-interface {v10, v4}, Lz0/n;->e(I)Z

    .line 922
    .line 923
    .line 924
    move-result v13

    .line 925
    if-nez v13, :cond_2f

    .line 926
    .line 927
    goto :goto_1d

    .line 928
    :cond_2e
    move/from16 v4, p2

    .line 929
    .line 930
    :goto_1d
    and-int/lit8 v13, p11, 0x30

    .line 931
    .line 932
    if-ne v13, v8, :cond_30

    .line 933
    .line 934
    :cond_2f
    move/from16 v14, v25

    .line 935
    .line 936
    goto :goto_1e

    .line 937
    :cond_30
    move/from16 v14, v24

    .line 938
    .line 939
    :goto_1e
    or-int/2addr v1, v14

    .line 940
    invoke-interface {v10, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 941
    .line 942
    .line 943
    move-result v8

    .line 944
    or-int/2addr v1, v8

    .line 945
    invoke-interface {v10, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 946
    .line 947
    .line 948
    move-result v8

    .line 949
    or-int/2addr v1, v8

    .line 950
    invoke-interface {v10, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 951
    .line 952
    .line 953
    move-result v8

    .line 954
    or-int/2addr v1, v8

    .line 955
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 956
    .line 957
    .line 958
    move-result-object v8

    .line 959
    if-nez v1, :cond_31

    .line 960
    .line 961
    move-object/from16 v1, v29

    .line 962
    .line 963
    if-ne v8, v1, :cond_32

    .line 964
    .line 965
    :cond_31
    new-instance v0, LRb/z$a;

    .line 966
    .line 967
    const/4 v8, 0x0

    .line 968
    move-object/from16 v1, p6

    .line 969
    .line 970
    invoke-direct/range {v0 .. v8}, LRb/z$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;LRb/z;ILN8/d;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 971
    .line 972
    .line 973
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 974
    .line 975
    .line 976
    move-object v8, v0

    .line 977
    :cond_32
    check-cast v8, Loi/p;

    .line 978
    .line 979
    invoke-interface {v10}, Lz0/n;->J()V

    .line 980
    .line 981
    .line 982
    invoke-static {v9, v11, v12, v8, v10}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 983
    .line 984
    .line 985
    invoke-interface {v10}, Lz0/n;->J()V

    .line 986
    .line 987
    .line 988
    goto :goto_1f

    .line 989
    :cond_33
    move-object/from16 v12, p3

    .line 990
    .line 991
    const v0, -0xb22a1c6

    .line 992
    .line 993
    .line 994
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 995
    .line 996
    .line 997
    const v0, 0x7ffffffe

    .line 998
    .line 999
    .line 1000
    and-int v11, p11, v0

    .line 1001
    .line 1002
    move-object/from16 v0, p0

    .line 1003
    .line 1004
    move-object/from16 v1, p1

    .line 1005
    .line 1006
    move/from16 v2, p2

    .line 1007
    .line 1008
    move-object/from16 v4, p4

    .line 1009
    .line 1010
    move/from16 v5, p5

    .line 1011
    .line 1012
    move-object/from16 v6, p6

    .line 1013
    .line 1014
    move-object/from16 v7, p7

    .line 1015
    .line 1016
    move/from16 v9, p9

    .line 1017
    .line 1018
    move-object v3, v12

    .line 1019
    invoke-super/range {v0 .. v11}, LZb/f;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 1020
    .line 1021
    .line 1022
    invoke-interface/range {p10 .. p10}, Lz0/n;->J()V

    .line 1023
    .line 1024
    .line 1025
    :goto_1f
    invoke-interface/range {p10 .. p10}, Lz0/n;->J()V

    .line 1026
    .line 1027
    .line 1028
    return-void
.end method

.method public final d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-boolean p0, p0, LRb/z;->a:Z

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    sget-object p0, Lka/d;->a:Lai/t;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    :goto_0
    invoke-static {p0}, Lka/d$a;->f(Ljava/util/Date;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
