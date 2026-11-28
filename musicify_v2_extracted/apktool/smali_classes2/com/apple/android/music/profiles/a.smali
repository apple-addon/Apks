.class public final Lcom/apple/android/music/profiles/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lcom/apple/android/music/profiles/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/profiles/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/profiles/a;->a:Lcom/apple/android/music/profiles/a;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_29

    .line 17
    .line 18
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 23
    .line 24
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    invoke-static {v4}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v4, 0x0

    .line 36
    :goto_1
    const/4 v6, 0x2

    .line 37
    const/4 v7, 0x1

    .line 38
    const/4 v8, 0x0

    .line 39
    const-string v9, "shelf-"

    .line 40
    .line 41
    const-string v10, "contents"

    .line 42
    .line 43
    if-nez v4, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v11

    .line 50
    const/16 v12, 0x13d

    .line 51
    .line 52
    if-eq v11, v12, :cond_1d

    .line 53
    .line 54
    :goto_2
    if-nez v4, :cond_3

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_3
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    const/16 v11, 0x13c

    .line 62
    .line 63
    if-ne v4, v11, :cond_4

    .line 64
    .line 65
    goto/16 :goto_19

    .line 66
    .line 67
    :cond_4
    :goto_3
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    if-eqz v4, :cond_5

    .line 72
    .line 73
    invoke-interface {v4, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_5
    const/4 v4, 0x0

    .line 81
    :goto_4
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    if-eqz v10, :cond_6

    .line 86
    .line 87
    const-string v11, "room"

    .line 88
    .line 89
    invoke-interface {v10, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 94
    .line 95
    if-eqz v10, :cond_6

    .line 96
    .line 97
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 98
    .line 99
    .line 100
    move-result-object v10

    .line 101
    if-eqz v10, :cond_6

    .line 102
    .line 103
    invoke-static {v10}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v10

    .line 107
    check-cast v10, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_6
    const/4 v10, 0x0

    .line 111
    :goto_5
    if-eqz v4, :cond_7

    .line 112
    .line 113
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 114
    .line 115
    .line 116
    move-result-object v11

    .line 117
    if-eqz v11, :cond_7

    .line 118
    .line 119
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 120
    .line 121
    .line 122
    move-result-object v11

    .line 123
    if-eqz v11, :cond_7

    .line 124
    .line 125
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v11

    .line 129
    move-object/from16 v20, v11

    .line 130
    .line 131
    goto :goto_6

    .line 132
    :cond_7
    const/16 v20, 0x0

    .line 133
    .line 134
    :goto_6
    if-eqz v4, :cond_8

    .line 135
    .line 136
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    if-eqz v4, :cond_8

    .line 141
    .line 142
    invoke-static {v4}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    :goto_7
    move-object v15, v4

    .line 147
    goto :goto_8

    .line 148
    :cond_8
    sget-object v4, Lbi/x;->a:Lbi/x;

    .line 149
    .line 150
    goto :goto_7

    .line 151
    :goto_8
    if-eqz v10, :cond_9

    .line 152
    .line 153
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getNext()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    invoke-static {v4}, Lcom/apple/android/music/utils/q0;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    move-object/from16 v21, v4

    .line 162
    .line 163
    goto :goto_9

    .line 164
    :cond_9
    const/16 v21, 0x0

    .line 165
    .line 166
    :goto_9
    move-object v4, v15

    .line 167
    check-cast v4, Ljava/util/Collection;

    .line 168
    .line 169
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    if-nez v4, :cond_1c

    .line 174
    .line 175
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    if-eqz v4, :cond_b

    .line 180
    .line 181
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    if-nez v4, :cond_a

    .line 186
    .line 187
    goto :goto_b

    .line 188
    :cond_a
    :goto_a
    move-object v14, v4

    .line 189
    goto :goto_c

    .line 190
    :cond_b
    :goto_b
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    goto :goto_a

    .line 195
    :goto_c
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    if-eqz v4, :cond_c

    .line 200
    .line 201
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getResourceTypes()[Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    if-eqz v4, :cond_c

    .line 206
    .line 207
    array-length v4, v4

    .line 208
    goto :goto_d

    .line 209
    :cond_c
    move v4, v8

    .line 210
    :goto_d
    if-le v4, v7, :cond_d

    .line 211
    .line 212
    move/from16 v26, v7

    .line 213
    .line 214
    goto :goto_e

    .line 215
    :cond_d
    move/from16 v26, v8

    .line 216
    .line 217
    :goto_e
    invoke-static {v15}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 222
    .line 223
    invoke-static {v3, v4}, Lcom/apple/android/music/profiles/a;->e(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v11

    .line 231
    const-string v12, "expanded"

    .line 232
    .line 233
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v24

    .line 237
    if-eqz v24, :cond_f

    .line 238
    .line 239
    invoke-static {v15}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v11

    .line 243
    check-cast v11, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 244
    .line 245
    if-eqz v11, :cond_e

    .line 246
    .line 247
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 248
    .line 249
    .line 250
    move-result-object v11

    .line 251
    if-eqz v11, :cond_e

    .line 252
    .line 253
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v11

    .line 257
    goto :goto_f

    .line 258
    :cond_e
    const/4 v11, 0x0

    .line 259
    :goto_f
    const-string v13, "Episode"

    .line 260
    .line 261
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v11

    .line 265
    if-eqz v11, :cond_f

    .line 266
    .line 267
    move v11, v7

    .line 268
    goto :goto_10

    .line 269
    :cond_f
    move v11, v8

    .line 270
    :goto_10
    invoke-static {v15}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v13

    .line 274
    check-cast v13, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 275
    .line 276
    invoke-static {v3, v13}, Lcom/apple/android/music/profiles/a;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 277
    .line 278
    .line 279
    move-result v13

    .line 280
    invoke-static {v15}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v16

    .line 284
    move-object/from16 v7, v16

    .line 285
    .line 286
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 287
    .line 288
    invoke-static {v3, v7}, Loa/g;->f(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 289
    .line 290
    .line 291
    move-result v7

    .line 292
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v16

    .line 296
    if-nez v16, :cond_10

    .line 297
    .line 298
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    invoke-static {v5, v9}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v16

    .line 306
    :cond_10
    invoke-static {v15}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 311
    .line 312
    invoke-static {v3, v5}, Lcom/apple/android/music/profiles/a;->c(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)LW8/c;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    invoke-static {v15}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v9

    .line 320
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 321
    .line 322
    invoke-static {v3, v9}, Lcom/apple/android/music/profiles/a;->e(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 323
    .line 324
    .line 325
    move-result v19

    .line 326
    if-eqz v19, :cond_11

    .line 327
    .line 328
    const/4 v6, 0x4

    .line 329
    goto :goto_12

    .line 330
    :cond_11
    invoke-static {v3, v9}, Loa/g;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 331
    .line 332
    .line 333
    move-result v19

    .line 334
    if-nez v19, :cond_15

    .line 335
    .line 336
    invoke-static {v3, v9}, Loa/g;->f(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 337
    .line 338
    .line 339
    move-result v19

    .line 340
    if-nez v19, :cond_15

    .line 341
    .line 342
    invoke-static {v3, v9}, Lcom/apple/android/music/profiles/a;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 343
    .line 344
    .line 345
    move-result v19

    .line 346
    if-eqz v19, :cond_12

    .line 347
    .line 348
    goto :goto_11

    .line 349
    :cond_12
    invoke-static {v3, v9}, Loa/g;->e(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 350
    .line 351
    .line 352
    move-result v9

    .line 353
    if-eqz v9, :cond_14

    .line 354
    .line 355
    :cond_13
    const/4 v6, 0x1

    .line 356
    goto :goto_12

    .line 357
    :cond_14
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    if-eqz v3, :cond_13

    .line 366
    .line 367
    goto :goto_12

    .line 368
    :cond_15
    :goto_11
    const/4 v6, 0x3

    .line 369
    :goto_12
    if-eqz v10, :cond_16

    .line 370
    .line 371
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getHref()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    goto :goto_13

    .line 376
    :cond_16
    const/4 v3, 0x0

    .line 377
    :goto_13
    if-eqz v10, :cond_17

    .line 378
    .line 379
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getNext()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v9

    .line 383
    move-object/from16 v19, v9

    .line 384
    .line 385
    goto :goto_14

    .line 386
    :cond_17
    const/16 v19, 0x0

    .line 387
    .line 388
    :goto_14
    if-nez v4, :cond_19

    .line 389
    .line 390
    if-nez v11, :cond_19

    .line 391
    .line 392
    if-nez v13, :cond_19

    .line 393
    .line 394
    if-eqz v7, :cond_18

    .line 395
    .line 396
    goto :goto_15

    .line 397
    :cond_18
    move/from16 v23, v8

    .line 398
    .line 399
    goto :goto_16

    .line 400
    :cond_19
    :goto_15
    const/16 v23, 0x1

    .line 401
    .line 402
    :goto_16
    if-nez v4, :cond_1b

    .line 403
    .line 404
    if-eqz v13, :cond_1a

    .line 405
    .line 406
    goto :goto_17

    .line 407
    :cond_1a
    move/from16 v25, v8

    .line 408
    .line 409
    goto :goto_18

    .line 410
    :cond_1b
    :goto_17
    const/16 v25, 0x1

    .line 411
    .line 412
    :goto_18
    new-instance v12, Lcom/apple/android/music/profiles/o0;

    .line 413
    .line 414
    const/16 v22, 0x1

    .line 415
    .line 416
    move-object/from16 v18, v3

    .line 417
    .line 418
    move/from16 v17, v6

    .line 419
    .line 420
    move-object/from16 v13, v16

    .line 421
    .line 422
    move-object/from16 v16, v5

    .line 423
    .line 424
    invoke-direct/range {v12 .. v26}, Lcom/apple/android/music/profiles/o0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LW8/c;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZZZZZ)V

    .line 425
    .line 426
    .line 427
    move-object v5, v12

    .line 428
    goto/16 :goto_21

    .line 429
    .line 430
    :cond_1c
    const/4 v5, 0x0

    .line 431
    goto/16 :goto_21

    .line 432
    .line 433
    :cond_1d
    :goto_19
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 434
    .line 435
    .line 436
    move-result-object v4

    .line 437
    if-eqz v4, :cond_1e

    .line 438
    .line 439
    const-string v5, "children"

    .line 440
    .line 441
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v4

    .line 445
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 446
    .line 447
    if-eqz v4, :cond_1e

    .line 448
    .line 449
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 450
    .line 451
    .line 452
    move-result-object v4

    .line 453
    goto :goto_1a

    .line 454
    :cond_1e
    const/4 v4, 0x0

    .line 455
    :goto_1a
    new-instance v5, Ljava/util/ArrayList;

    .line 456
    .line 457
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 458
    .line 459
    .line 460
    if-eqz v4, :cond_24

    .line 461
    .line 462
    array-length v7, v4

    .line 463
    move v11, v8

    .line 464
    :goto_1b
    if-ge v11, v7, :cond_24

    .line 465
    .line 466
    aget-object v12, v4, v11

    .line 467
    .line 468
    instance-of v13, v12, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 469
    .line 470
    if-eqz v13, :cond_22

    .line 471
    .line 472
    move-object v13, v12

    .line 473
    check-cast v13, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 474
    .line 475
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 476
    .line 477
    .line 478
    move-result-object v14

    .line 479
    if-eqz v14, :cond_1f

    .line 480
    .line 481
    invoke-interface {v14, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v14

    .line 485
    check-cast v14, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 486
    .line 487
    if-eqz v14, :cond_1f

    .line 488
    .line 489
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 490
    .line 491
    .line 492
    move-result-object v14

    .line 493
    if-eqz v14, :cond_1f

    .line 494
    .line 495
    invoke-static {v14}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v14

    .line 499
    check-cast v14, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 500
    .line 501
    if-eqz v14, :cond_1f

    .line 502
    .line 503
    move-object v13, v14

    .line 504
    :cond_1f
    sget-object v14, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_HERO:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 505
    .line 506
    const/4 v15, 0x0

    .line 507
    invoke-static {v13, v14, v8, v6, v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v14

    .line 511
    if-nez v14, :cond_20

    .line 512
    .line 513
    sget-object v14, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_COVER:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 514
    .line 515
    invoke-static {v13, v14, v8, v6, v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v14

    .line 519
    :cond_20
    if-eqz v14, :cond_21

    .line 520
    .line 521
    const/4 v13, 0x1

    .line 522
    goto :goto_1c

    .line 523
    :cond_21
    move v13, v8

    .line 524
    :goto_1c
    if-eqz v13, :cond_23

    .line 525
    .line 526
    invoke-virtual {v5, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    goto :goto_1d

    .line 530
    :cond_22
    const/4 v15, 0x0

    .line 531
    :cond_23
    :goto_1d
    add-int/lit8 v11, v11, 0x1

    .line 532
    .line 533
    goto :goto_1b

    .line 534
    :cond_24
    const/4 v15, 0x0

    .line 535
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 536
    .line 537
    .line 538
    move-result v4

    .line 539
    if-nez v4, :cond_28

    .line 540
    .line 541
    new-instance v19, Lcom/apple/android/music/profiles/o0;

    .line 542
    .line 543
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v4

    .line 547
    if-nez v4, :cond_25

    .line 548
    .line 549
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 550
    .line 551
    .line 552
    move-result v4

    .line 553
    invoke-static {v4, v9}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v4

    .line 557
    :cond_25
    move-object/from16 v20, v4

    .line 558
    .line 559
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 560
    .line 561
    .line 562
    move-result-object v4

    .line 563
    if-eqz v4, :cond_27

    .line 564
    .line 565
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v4

    .line 569
    if-nez v4, :cond_26

    .line 570
    .line 571
    goto :goto_1f

    .line 572
    :cond_26
    :goto_1e
    move-object/from16 v21, v4

    .line 573
    .line 574
    goto :goto_20

    .line 575
    :cond_27
    :goto_1f
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object v4

    .line 579
    goto :goto_1e

    .line 580
    :goto_20
    invoke-static {v5}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 581
    .line 582
    .line 583
    move-result-object v4

    .line 584
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 585
    .line 586
    invoke-static {v3, v4}, Lcom/apple/android/music/profiles/a;->c(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)LW8/c;

    .line 587
    .line 588
    .line 589
    move-result-object v23

    .line 590
    const/16 v26, 0x0

    .line 591
    .line 592
    const/16 v27, 0x0

    .line 593
    .line 594
    const/16 v24, 0x1

    .line 595
    .line 596
    const/16 v25, 0x0

    .line 597
    .line 598
    const/16 v28, 0x3fe0

    .line 599
    .line 600
    move-object/from16 v22, v5

    .line 601
    .line 602
    invoke-direct/range {v19 .. v28}, Lcom/apple/android/music/profiles/o0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LW8/c;ILjava/lang/String;Ljava/lang/Integer;ZI)V

    .line 603
    .line 604
    .line 605
    move-object/from16 v5, v19

    .line 606
    .line 607
    goto :goto_21

    .line 608
    :cond_28
    move-object v5, v15

    .line 609
    :goto_21
    if-eqz v5, :cond_0

    .line 610
    .line 611
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 612
    .line 613
    .line 614
    goto/16 :goto_0

    .line 615
    .line 616
    :cond_29
    return-object v1
.end method

.method public static b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)Lcom/apple/android/music/profiles/d0;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->BANNER_UBER:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x0

    .line 8
    invoke-static {v0, v1, v2, v3, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_COVER:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 15
    .line 16
    invoke-static {v0, v1, v2, v3, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :cond_0
    instance-of v5, v0, Lcom/apple/android/music/mediaapi/models/AppleCurator;

    .line 21
    .line 22
    if-eqz v5, :cond_1

    .line 23
    .line 24
    move-object v5, v0

    .line 25
    check-cast v5, Lcom/apple/android/music/mediaapi/models/AppleCurator;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object v5, v4

    .line 29
    :goto_0
    if-eqz v5, :cond_2

    .line 30
    .line 31
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/AppleCurator;->getAppleCuratorKind()Lcom/apple/android/music/model/Editor$BrandType;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    move-object v5, v4

    .line 37
    :goto_1
    const/4 v6, 0x1

    .line 38
    if-eqz v5, :cond_3

    .line 39
    .line 40
    sget-object v7, Lcom/apple/android/music/model/Editor$BrandType;->GENRE:Lcom/apple/android/music/model/Editor$BrandType;

    .line 41
    .line 42
    if-eq v5, v7, :cond_3

    .line 43
    .line 44
    move v14, v6

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    move v14, v2

    .line 47
    :goto_2
    if-eqz v5, :cond_4

    .line 48
    .line 49
    sget-object v7, Lcom/apple/android/music/model/Editor$BrandType;->SHOW:Lcom/apple/android/music/model/Editor$BrandType;

    .line 50
    .line 51
    if-eq v5, v7, :cond_4

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    move v6, v2

    .line 55
    :goto_3
    if-eqz v14, :cond_5

    .line 56
    .line 57
    move-object/from16 v5, p1

    .line 58
    .line 59
    invoke-interface {v5, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    check-cast v5, Ljava/lang/Boolean;

    .line 64
    .line 65
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    move/from16 v16, v5

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_5
    move/from16 v16, v2

    .line 73
    .line 74
    :goto_4
    if-eqz v6, :cond_6

    .line 75
    .line 76
    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->BRAND_LOGO:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 77
    .line 78
    invoke-static {v0, v5, v2, v3, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    move-object v15, v2

    .line 83
    goto :goto_5

    .line 84
    :cond_6
    move-object v15, v4

    .line 85
    :goto_5
    new-instance v8, Lcom/apple/android/music/profiles/d0;

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v9

    .line 91
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getShortName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    if-nez v2, :cond_7

    .line 96
    .line 97
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    :cond_7
    move-object v10, v2

    .line 102
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-eqz v0, :cond_8

    .line 107
    .line 108
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-eqz v0, :cond_8

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-eqz v0, :cond_8

    .line 119
    .line 120
    invoke-static {v0}, Lcom/apple/android/music/utils/ExtensionsKt;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    move-object v11, v0

    .line 125
    goto :goto_6

    .line 126
    :cond_8
    move-object v11, v4

    .line 127
    :goto_6
    if-eqz v1, :cond_9

    .line 128
    .line 129
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    move-object v12, v0

    .line 134
    goto :goto_7

    .line 135
    :cond_9
    move-object v12, v4

    .line 136
    :goto_7
    if-eqz v1, :cond_a

    .line 137
    .line 138
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    :cond_a
    move-object v13, v4

    .line 143
    invoke-direct/range {v8 .. v16}, Lcom/apple/android/music/profiles/d0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V

    .line 144
    .line 145
    .line 146
    return-object v8
.end method

.method public static c(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)LW8/c;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/16 v2, 0x13c

    .line 21
    .line 22
    if-eq v1, v2, :cond_8

    .line 23
    .line 24
    :goto_1
    if-nez v0, :cond_2

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/16 v1, 0x147

    .line 32
    .line 33
    if-ne v0, v1, :cond_3

    .line 34
    .line 35
    goto :goto_4

    .line 36
    :cond_3
    :goto_2
    invoke-static {p0, p1}, Loa/g;->e(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_4

    .line 41
    .line 42
    sget-object p0, LW8/c;->edgeToEdge:LW8/c;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_4
    invoke-static {p0, p1}, Loa/g;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_7

    .line 50
    .line 51
    invoke-static {p0, p1}, Loa/g;->f(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_7

    .line 56
    .line 57
    invoke-static {p0, p1}, Lcom/apple/android/music/profiles/a;->e(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_7

    .line 62
    .line 63
    invoke-static {p0, p1}, Lcom/apple/android/music/profiles/a;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_5

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_6

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getResourceTypes()[Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    if-eqz p0, :cond_6

    .line 81
    .line 82
    array-length p0, p0

    .line 83
    const/4 v0, 0x1

    .line 84
    if-ne p0, v0, :cond_6

    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-eqz p0, :cond_6

    .line 101
    .line 102
    sget-object p0, LW8/c;->c:LW8/c;

    .line 103
    .line 104
    return-object p0

    .line 105
    :cond_6
    sget-object p0, LW8/c;->b:LW8/c;

    .line 106
    .line 107
    return-object p0

    .line 108
    :cond_7
    :goto_3
    sget-object p0, LW8/c;->a:LW8/c;

    .line 109
    .line 110
    return-object p0

    .line 111
    :cond_8
    :goto_4
    sget-object p0, LW8/c;->a:LW8/c;

    .line 112
    .line 113
    return-object p0
.end method

.method public static d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/mediaapi/models/Type;->APPLE_CURATORS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Type;->CURATORS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v0, v2

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    move v0, v1

    .line 39
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 44
    .line 45
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string v3, "expanded"

    .line 58
    .line 59
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_3

    .line 64
    .line 65
    if-nez v0, :cond_2

    .line 66
    .line 67
    if-eqz p1, :cond_3

    .line 68
    .line 69
    :cond_2
    return v1

    .line 70
    :cond_3
    return v2
.end method

.method public static e(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-static {v0}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/16 v1, 0x147

    .line 19
    .line 20
    if-ne v0, v1, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_3

    .line 28
    .line 29
    invoke-static {p0}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-nez p0, :cond_2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    const/16 v0, 0x146

    .line 41
    .line 42
    if-ne p0, v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-eqz p0, :cond_3

    .line 59
    .line 60
    :goto_1
    const/4 p0, 0x1

    .line 61
    return p0

    .line 62
    :cond_3
    :goto_2
    const/4 p0, 0x0

    .line 63
    return p0
.end method


# virtual methods
.method public final f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;
    .locals 5

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const-string v0, "tabs"

    .line 13
    .line 14
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    const-string v0, "children"

    .line 43
    .line 44
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 49
    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const/4 p1, 0x0

    .line 58
    :goto_0
    if-eqz p1, :cond_2

    .line 59
    .line 60
    array-length v0, p1

    .line 61
    const/4 v1, 0x0

    .line 62
    :goto_1
    if-ge v1, v0, :cond_2

    .line 63
    .line 64
    aget-object v2, p1, v1

    .line 65
    .line 66
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 67
    .line 68
    if-eqz v3, :cond_1

    .line 69
    .line 70
    move-object v3, v2

    .line 71
    check-cast v3, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 72
    .line 73
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->shouldExclude()Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-nez v4, :cond_1

    .line 78
    .line 79
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->hasUnresolvedContents()Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_1

    .line 84
    .line 85
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    return-object p0
.end method
