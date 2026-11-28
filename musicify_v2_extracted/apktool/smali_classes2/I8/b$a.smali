.class public final LI8/b$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI8/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Lcom/apple/android/medialibrary/results/l;)LI8/c;
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-instance v2, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v4, 0x0

    .line 17
    :goto_0
    const/4 v5, 0x0

    .line 18
    :goto_1
    if-ge v5, v4, :cond_5

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0, v5}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    .line 25
    move-result-object v7

    .line 26
    goto :goto_2

    .line 27
    :cond_1
    const/4 v7, 0x0

    .line 28
    :goto_2
    instance-of v8, v7, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 29
    .line 30
    if-eqz v8, :cond_2

    .line 31
    .line 32
    move-object v6, v7

    .line 33
    check-cast v6, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 34
    .line 35
    goto :goto_3

    .line 36
    :cond_2
    const/4 v6, 0x0

    .line 37
    :goto_3
    if-eqz v6, :cond_3

    .line 38
    .line 39
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_4

    .line 43
    :cond_3
    if-eqz v7, :cond_4

    .line 44
    .line 45
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    const-string v7, " Playback is null but item at index has content "

    .line 50
    .line 51
    invoke-static {v6, v7}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    new-instance v8, Lcom/apple/android/music/download/v3/repair/AssetSanitizerException;

    .line 60
    .line 61
    invoke-direct {v8, v6}, Lcom/apple/android/music/download/v3/repair/AssetSanitizerException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v7, v8}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    :cond_4
    :goto_4
    add-int/2addr v5, v1

    .line 68
    goto :goto_1

    .line 69
    :cond_5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    new-instance v12, Ljava/util/LinkedList;

    .line 77
    .line 78
    invoke-direct {v12}, Ljava/util/LinkedList;-><init>()V

    .line 79
    .line 80
    .line 81
    new-instance v13, LI8/c;

    .line 82
    .line 83
    const/16 v0, 0x1f

    .line 84
    .line 85
    and-int/lit8 v0, v0, 0x20

    .line 86
    .line 87
    if-eqz v0, :cond_6

    .line 88
    .line 89
    new-instance v0, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 92
    .line 93
    .line 94
    move-object/from16 v19, v0

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_6
    move-object/from16 v19, v12

    .line 98
    .line 99
    :goto_5
    const/4 v14, 0x0

    .line 100
    const/4 v15, 0x0

    .line 101
    const/16 v16, 0x0

    .line 102
    .line 103
    const/16 v17, 0x0

    .line 104
    .line 105
    const/16 v18, 0x0

    .line 106
    .line 107
    invoke-direct/range {v13 .. v19}, LI8/c;-><init>(IIIIILjava/util/List;)V

    .line 108
    .line 109
    .line 110
    if-lez v7, :cond_34

    .line 111
    .line 112
    new-instance v4, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;

    .line 113
    .line 114
    new-instance v0, Lcom/apple/android/music/playback/player/AppMediaPlayerContext;

    .line 115
    .line 116
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/AppMediaPlayerContext;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-direct {v4, v0}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 120
    .line 121
    .line 122
    const-string v0, ""

    .line 123
    .line 124
    move-object v5, v0

    .line 125
    const/4 v8, 0x0

    .line 126
    const/4 v9, 0x0

    .line 127
    const/4 v10, 0x0

    .line 128
    const/4 v11, 0x0

    .line 129
    const/4 v13, 0x0

    .line 130
    :goto_6
    if-ge v8, v7, :cond_33

    .line 131
    .line 132
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    move-object v14, v0

    .line 137
    check-cast v14, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 138
    .line 139
    if-eqz v14, :cond_32

    .line 140
    .line 141
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    const/4 v15, 0x2

    .line 146
    if-eq v0, v15, :cond_32

    .line 147
    .line 148
    invoke-virtual {v14}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    const-string v3, "_HQ.m4a"

    .line 153
    .line 154
    if-eq v0, v1, :cond_8

    .line 155
    .line 156
    if-eq v0, v15, :cond_7

    .line 157
    .line 158
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    const-string v3, "_HQ.m4p"

    .line 163
    .line 164
    :goto_7
    invoke-static {v0, v3}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    goto :goto_8

    .line 169
    :cond_7
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    goto :goto_7

    .line 174
    :cond_8
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    goto :goto_7

    .line 179
    :goto_8
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    sget-object v17, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 184
    .line 185
    if-eq v3, v15, :cond_c

    .line 186
    .line 187
    const/16 v15, 0x1e

    .line 188
    .line 189
    if-eq v3, v15, :cond_c

    .line 190
    .line 191
    const/16 v15, 0x1b

    .line 192
    .line 193
    if-ne v3, v15, :cond_9

    .line 194
    .line 195
    goto :goto_a

    .line 196
    :cond_9
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 197
    .line 198
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    invoke-static {v3}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    if-eqz v3, :cond_a

    .line 207
    .line 208
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v15

    .line 212
    goto :goto_9

    .line 213
    :cond_a
    const/4 v15, 0x0

    .line 214
    :goto_9
    if-eqz v15, :cond_c

    .line 215
    .line 216
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 217
    .line 218
    .line 219
    move-result v15

    .line 220
    if-nez v15, :cond_b

    .line 221
    .line 222
    goto :goto_a

    .line 223
    :cond_b
    new-instance v15, Ljava/io/File;

    .line 224
    .line 225
    invoke-direct {v15, v3, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    goto :goto_b

    .line 229
    :cond_c
    :goto_a
    const/4 v15, 0x0

    .line 230
    :goto_b
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 231
    .line 232
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    invoke-static {v0}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    if-eqz v0, :cond_d

    .line 241
    .line 242
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    goto :goto_c

    .line 247
    :cond_d
    const/4 v3, 0x0

    .line 248
    :goto_c
    if-eqz v3, :cond_e

    .line 249
    .line 250
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    if-nez v3, :cond_f

    .line 255
    .line 256
    :cond_e
    move-object/from16 v19, v2

    .line 257
    .line 258
    goto :goto_d

    .line 259
    :cond_f
    new-instance v3, Ljava/io/File;

    .line 260
    .line 261
    sget-object v6, Ljava/io/File;->separator:Ljava/lang/String;

    .line 262
    .line 263
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 264
    .line 265
    move-object/from16 v19, v2

    .line 266
    .line 267
    const-string v2, "ROOT"

    .line 268
    .line 269
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    const-string v2, "HLS"

    .line 273
    .line 274
    invoke-virtual {v2, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    const-string v2, "toLowerCase(...)"

    .line 279
    .line 280
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-static {v6, v1, v6, v2}, LI3/d;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    invoke-direct {v3, v0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    goto :goto_e

    .line 295
    :goto_d
    const/4 v3, 0x0

    .line 296
    :goto_e
    if-nez v15, :cond_10

    .line 297
    .line 298
    if-nez v3, :cond_10

    .line 299
    .line 300
    goto/16 :goto_1d

    .line 301
    .line 302
    :cond_10
    invoke-virtual {v14}, Lcom/apple/android/music/model/BasePlaybackItem;->getFileSize()J

    .line 303
    .line 304
    .line 305
    move-result-wide v1

    .line 306
    const-wide/16 v20, 0x0

    .line 307
    .line 308
    if-eqz v15, :cond_11

    .line 309
    .line 310
    invoke-virtual {v15}, Ljava/io/File;->length()J

    .line 311
    .line 312
    .line 313
    move-result-wide v22

    .line 314
    goto :goto_f

    .line 315
    :cond_11
    move-wide/from16 v22, v20

    .line 316
    .line 317
    :goto_f
    const/16 v0, 0x400

    .line 318
    .line 319
    move-wide/from16 v24, v1

    .line 320
    .line 321
    int-to-long v0, v0

    .line 322
    div-long v0, v22, v0

    .line 323
    .line 324
    const/16 v2, 0x3e8

    .line 325
    .line 326
    move-wide/from16 v26, v0

    .line 327
    .line 328
    int-to-long v1, v2

    .line 329
    mul-long v26, v26, v1

    .line 330
    .line 331
    div-long v22, v22, v1

    .line 332
    .line 333
    mul-long v22, v22, v1

    .line 334
    .line 335
    if-eqz v15, :cond_15

    .line 336
    .line 337
    invoke-virtual {v15}, Ljava/io/File;->exists()Z

    .line 338
    .line 339
    .line 340
    move-result v0

    .line 341
    const/4 v6, 0x1

    .line 342
    if-ne v0, v6, :cond_15

    .line 343
    .line 344
    :try_start_0
    invoke-virtual {v15}, Ljava/io/File;->exists()Z

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    if-nez v0, :cond_12

    .line 349
    .line 350
    goto :goto_10

    .line 351
    :cond_12
    invoke-virtual {v15}, Ljava/io/File;->canRead()Z

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    if-nez v0, :cond_13

    .line 356
    .line 357
    goto :goto_10

    .line 358
    :cond_13
    invoke-virtual {v15}, Ljava/io/File;->length()J

    .line 359
    .line 360
    .line 361
    move-result-wide v28

    .line 362
    cmp-long v0, v28, v20

    .line 363
    .line 364
    if-gtz v0, :cond_14

    .line 365
    .line 366
    goto :goto_10

    .line 367
    :cond_14
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;

    .line 368
    .line 369
    invoke-direct {v0, v15}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;-><init>(Ljava/io/File;)V

    .line 370
    .line 371
    .line 372
    new-instance v6, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 373
    .line 374
    invoke-direct {v6}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>()V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v0, v6}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->extractSinfs(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 378
    .line 379
    .line 380
    goto :goto_11

    .line 381
    :catch_0
    move-exception v0

    .line 382
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 386
    .line 387
    .line 388
    :goto_10
    const/4 v6, 0x1

    .line 389
    goto :goto_12

    .line 390
    :cond_15
    :goto_11
    const/4 v6, 0x0

    .line 391
    :goto_12
    if-eqz v3, :cond_23

    .line 392
    .line 393
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 394
    .line 395
    .line 396
    move-result v0

    .line 397
    move-wide/from16 v20, v1

    .line 398
    .line 399
    const/4 v1, 0x1

    .line 400
    if-ne v0, v1, :cond_22

    .line 401
    .line 402
    :try_start_1
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 403
    .line 404
    .line 405
    move-result v0

    .line 406
    if-nez v0, :cond_17

    .line 407
    .line 408
    :cond_16
    :goto_13
    move-object/from16 v28, v3

    .line 409
    .line 410
    goto/16 :goto_15

    .line 411
    .line 412
    :cond_17
    invoke-virtual {v3}, Ljava/io/File;->canRead()Z

    .line 413
    .line 414
    .line 415
    move-result v0

    .line 416
    if-nez v0, :cond_18

    .line 417
    .line 418
    goto :goto_13

    .line 419
    :cond_18
    sget-object v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->Companion:Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;

    .line 420
    .line 421
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;->deserializing(Ljava/io/File;)Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->isValid()Z

    .line 426
    .line 427
    .line 428
    move-result v1

    .line 429
    if-nez v1, :cond_19

    .line 430
    .line 431
    goto :goto_13

    .line 432
    :cond_19
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getAssetFile()Ljava/io/File;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 437
    .line 438
    .line 439
    move-result v2

    .line 440
    if-eqz v2, :cond_16

    .line 441
    .line 442
    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    .line 443
    .line 444
    .line 445
    move-result v2

    .line 446
    if-nez v2, :cond_1a

    .line 447
    .line 448
    goto :goto_13

    .line 449
    :cond_1a
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 450
    .line 451
    .line 452
    move-result-wide v1

    .line 453
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getAssetSize()J

    .line 454
    .line 455
    .line 456
    move-result-wide v28

    .line 457
    cmp-long v1, v1, v28

    .line 458
    .line 459
    if-eqz v1, :cond_1b

    .line 460
    .line 461
    goto :goto_13

    .line 462
    :cond_1b
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getMasterManifestFile()Ljava/io/File;

    .line 463
    .line 464
    .line 465
    move-result-object v1

    .line 466
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 467
    .line 468
    .line 469
    move-result v2

    .line 470
    if-eqz v2, :cond_16

    .line 471
    .line 472
    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    .line 473
    .line 474
    .line 475
    move-result v2

    .line 476
    if-nez v2, :cond_1c

    .line 477
    .line 478
    goto :goto_13

    .line 479
    :cond_1c
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    move-object/from16 p0, v0

    .line 488
    .line 489
    sget-object v0, Lcom/apple/android/music/playback/player/ExoPlayerHlsParser;->Companion:Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;

    .line 490
    .line 491
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 492
    .line 493
    .line 494
    move-object/from16 v28, v3

    .line 495
    .line 496
    :try_start_2
    sget-object v3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 497
    .line 498
    invoke-static {v1, v3}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v1

    .line 502
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;->getVariantsFromHlsMasterPlaylist(Landroid/net/Uri;Ljava/lang/String;)Ljava/util/Map;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    :cond_1d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 515
    .line 516
    .line 517
    move-result v1

    .line 518
    if-eqz v1, :cond_21

    .line 519
    .line 520
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v1

    .line 524
    check-cast v1, Ljava/util/Map$Entry;

    .line 525
    .line 526
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    check-cast v1, Landroid/net/Uri;

    .line 531
    .line 532
    invoke-virtual {v1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v1

    .line 536
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getPlaylistManifest()Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v2

    .line 540
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    move-result v1

    .line 544
    if-eqz v1, :cond_1d

    .line 545
    .line 546
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getPlaylistManifestFile()Ljava/io/File;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 551
    .line 552
    .line 553
    move-result v1

    .line 554
    if-eqz v1, :cond_21

    .line 555
    .line 556
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 557
    .line 558
    .line 559
    move-result v1

    .line 560
    if-nez v1, :cond_1e

    .line 561
    .line 562
    goto :goto_15

    .line 563
    :cond_1e
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object v1

    .line 567
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 568
    .line 569
    .line 570
    move-result-object v1

    .line 571
    sget-object v2, Lcom/apple/android/music/playback/player/ExoPlayerHlsParser;->Companion:Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;

    .line 572
    .line 573
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 574
    .line 575
    .line 576
    sget-object v3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 577
    .line 578
    invoke-static {v0, v3}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    invoke-virtual {v2, v1, v0}, Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;->getPlaylistFromHlsPlaylist(Landroid/net/Uri;Ljava/lang/String;)Lcom/apple/android/music/playback/player/HlsPlaylistData;

    .line 583
    .line 584
    .line 585
    move-result-object v0

    .line 586
    if-nez v0, :cond_1f

    .line 587
    .line 588
    goto :goto_15

    .line 589
    :cond_1f
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v1

    .line 593
    const-string v2, "getId(...)"

    .line 594
    .line 595
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    invoke-virtual/range {v28 .. v28}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v2

    .line 602
    invoke-virtual {v4, v1, v2}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;->readContentLicenseKeyData(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 603
    .line 604
    .line 605
    move-result-object v1

    .line 606
    if-eqz v1, :cond_21

    .line 607
    .line 608
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v2

    .line 612
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 613
    .line 614
    .line 615
    move-result v2

    .line 616
    if-nez v2, :cond_20

    .line 617
    .line 618
    goto :goto_15

    .line 619
    :cond_20
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKeyUri()Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v1

    .line 623
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/HlsPlaylistData;->getEncryptionKeyUri()Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v0

    .line 627
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 628
    .line 629
    .line 630
    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 631
    if-nez v0, :cond_24

    .line 632
    .line 633
    goto :goto_15

    .line 634
    :catch_1
    move-exception v0

    .line 635
    goto :goto_14

    .line 636
    :catch_2
    move-exception v0

    .line 637
    move-object/from16 v28, v3

    .line 638
    .line 639
    :goto_14
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 640
    .line 641
    .line 642
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 643
    .line 644
    .line 645
    :cond_21
    :goto_15
    const/4 v0, 0x1

    .line 646
    goto :goto_18

    .line 647
    :cond_22
    :goto_16
    move-object/from16 v28, v3

    .line 648
    .line 649
    goto :goto_17

    .line 650
    :cond_23
    move-wide/from16 v20, v1

    .line 651
    .line 652
    goto :goto_16

    .line 653
    :cond_24
    :goto_17
    const/4 v0, 0x0

    .line 654
    :goto_18
    if-eqz v15, :cond_25

    .line 655
    .line 656
    invoke-virtual {v15}, Ljava/io/File;->exists()Z

    .line 657
    .line 658
    .line 659
    move-result v1

    .line 660
    if-nez v1, :cond_25

    .line 661
    .line 662
    if-eqz v28, :cond_25

    .line 663
    .line 664
    invoke-virtual/range {v28 .. v28}, Ljava/io/File;->exists()Z

    .line 665
    .line 666
    .line 667
    move-result v1

    .line 668
    if-nez v1, :cond_25

    .line 669
    .line 670
    const/4 v1, 0x1

    .line 671
    goto :goto_19

    .line 672
    :cond_25
    const/4 v1, 0x0

    .line 673
    :goto_19
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getDateDownloaded()Ljava/util/Date;

    .line 674
    .line 675
    .line 676
    move-result-object v2

    .line 677
    if-eqz v2, :cond_26

    .line 678
    .line 679
    invoke-virtual {v2}, Ljava/util/Date;->getTime()J

    .line 680
    .line 681
    .line 682
    move-result-wide v2

    .line 683
    const-wide v29, 0xe3c7a73400L

    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    cmp-long v2, v2, v29

    .line 689
    .line 690
    if-nez v2, :cond_26

    .line 691
    .line 692
    const/4 v2, 0x1

    .line 693
    goto :goto_1a

    .line 694
    :cond_26
    const/4 v2, 0x0

    .line 695
    :goto_1a
    div-long v26, v26, v20

    .line 696
    .line 697
    cmp-long v3, v26, v24

    .line 698
    .line 699
    if-eqz v3, :cond_27

    .line 700
    .line 701
    div-long v22, v22, v20

    .line 702
    .line 703
    div-long v20, v24, v20

    .line 704
    .line 705
    cmp-long v3, v22, v20

    .line 706
    .line 707
    if-eqz v3, :cond_27

    .line 708
    .line 709
    if-eqz v15, :cond_27

    .line 710
    .line 711
    invoke-virtual {v15}, Ljava/io/File;->exists()Z

    .line 712
    .line 713
    .line 714
    move-result v3

    .line 715
    const/4 v15, 0x1

    .line 716
    if-ne v3, v15, :cond_27

    .line 717
    .line 718
    const/4 v3, 0x1

    .line 719
    goto :goto_1b

    .line 720
    :cond_27
    const/4 v3, 0x0

    .line 721
    :goto_1b
    if-eqz v1, :cond_29

    .line 722
    .line 723
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    if-eqz v28, :cond_28

    .line 727
    .line 728
    invoke-virtual/range {v28 .. v28}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 729
    .line 730
    .line 731
    :cond_28
    const/16 v18, 0x1

    .line 732
    .line 733
    add-int/lit8 v9, v9, 0x1

    .line 734
    .line 735
    invoke-virtual {v12, v14}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 736
    .line 737
    .line 738
    goto :goto_1c

    .line 739
    :cond_29
    const/16 v18, 0x1

    .line 740
    .line 741
    if-nez v6, :cond_2a

    .line 742
    .line 743
    if-eqz v0, :cond_2b

    .line 744
    .line 745
    :cond_2a
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 746
    .line 747
    .line 748
    add-int/lit8 v10, v10, 0x1

    .line 749
    .line 750
    invoke-virtual {v12, v14}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 751
    .line 752
    .line 753
    :cond_2b
    :goto_1c
    if-eqz v2, :cond_2c

    .line 754
    .line 755
    add-int/lit8 v13, v13, 0x1

    .line 756
    .line 757
    :cond_2c
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    if-eqz v28, :cond_2d

    .line 761
    .line 762
    invoke-virtual/range {v28 .. v28}, Ljava/io/File;->length()J

    .line 763
    .line 764
    .line 765
    :cond_2d
    if-eqz v28, :cond_2e

    .line 766
    .line 767
    invoke-virtual/range {v28 .. v28}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 768
    .line 769
    .line 770
    :cond_2e
    if-eqz v3, :cond_2f

    .line 771
    .line 772
    if-nez v1, :cond_2f

    .line 773
    .line 774
    const/16 v18, 0x1

    .line 775
    .line 776
    add-int/lit8 v11, v11, 0x1

    .line 777
    .line 778
    :cond_2f
    if-nez v1, :cond_31

    .line 779
    .line 780
    if-nez v0, :cond_31

    .line 781
    .line 782
    if-eqz v6, :cond_30

    .line 783
    .line 784
    goto :goto_1e

    .line 785
    :cond_30
    :goto_1d
    const/16 v18, 0x1

    .line 786
    .line 787
    goto :goto_1f

    .line 788
    :cond_31
    :goto_1e
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 789
    .line 790
    .line 791
    move-result-object v0

    .line 792
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v1

    .line 796
    new-instance v2, Ljava/lang/StringBuilder;

    .line 797
    .line 798
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 799
    .line 800
    .line 801
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 802
    .line 803
    .line 804
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 805
    .line 806
    .line 807
    const-string v0, " ,  id: "

    .line 808
    .line 809
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 810
    .line 811
    .line 812
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 813
    .line 814
    .line 815
    const-string v0, " "

    .line 816
    .line 817
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 818
    .line 819
    .line 820
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 821
    .line 822
    .line 823
    move-result-object v0

    .line 824
    move-object v5, v0

    .line 825
    goto :goto_1d

    .line 826
    :cond_32
    move-object/from16 v19, v2

    .line 827
    .line 828
    goto :goto_1d

    .line 829
    :goto_1f
    add-int/lit8 v8, v8, 0x1

    .line 830
    .line 831
    move/from16 v1, v18

    .line 832
    .line 833
    move-object/from16 v2, v19

    .line 834
    .line 835
    goto/16 :goto_6

    .line 836
    .line 837
    :cond_33
    invoke-virtual {v12}, Ljava/util/LinkedList;->size()I

    .line 838
    .line 839
    .line 840
    new-instance v6, LI8/c;

    .line 841
    .line 842
    move v8, v9

    .line 843
    move v9, v10

    .line 844
    move v10, v13

    .line 845
    invoke-direct/range {v6 .. v12}, LI8/c;-><init>(IIIIILjava/util/List;)V

    .line 846
    .line 847
    .line 848
    return-object v6

    .line 849
    :cond_34
    return-object v13
.end method
