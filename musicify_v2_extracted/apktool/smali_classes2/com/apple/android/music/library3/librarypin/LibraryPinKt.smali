.class public final Lcom/apple/android/music/library3/librarypin/LibraryPinKt;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/n;I)V
    .locals 21

    .line 1
    move-object/from16 v3, p0

    .line 2
    .line 3
    move/from16 v8, p2

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const v0, -0x14957536

    .line 7
    .line 8
    .line 9
    move-object/from16 v1, p1

    .line 10
    .line 11
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 12
    .line 13
    .line 14
    move-result-object v14

    .line 15
    const/4 v0, 0x6

    .line 16
    and-int/lit8 v1, v8, 0x6

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v14, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v1, v2

    .line 30
    :goto_0
    or-int/2addr v1, v8

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v1, v8

    .line 33
    :goto_1
    and-int/lit8 v1, v1, 0x3

    .line 34
    .line 35
    if-ne v1, v2, :cond_3

    .line 36
    .line 37
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_9

    .line 48
    .line 49
    :cond_3
    :goto_2
    const v1, -0x3cdb1b11

    .line 50
    .line 51
    .line 52
    invoke-virtual {v14, v1}, Lz0/q;->P(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    if-ne v1, v4, :cond_5

    .line 63
    .line 64
    const-class v1, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$b;

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-eqz v1, :cond_4

    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    goto :goto_3

    .line 77
    :cond_4
    move-object v1, v5

    .line 78
    :goto_3
    invoke-virtual {v14, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :cond_5
    check-cast v1, Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v14, v9}, Lz0/q;->Y(Z)V

    .line 84
    .line 85
    .line 86
    sget-object v6, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 87
    .line 88
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    invoke-static {v3}, Lcom/apple/android/music/common/N;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    sget-object v10, Lq3/c;->a:Lz0/O0;

    .line 96
    .line 97
    invoke-virtual {v14, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v10

    .line 101
    check-cast v10, Landroidx/lifecycle/C;

    .line 102
    .line 103
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 113
    .line 114
    .line 115
    move-result-object v11

    .line 116
    if-eqz v11, :cond_6

    .line 117
    .line 118
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 119
    .line 120
    .line 121
    :cond_6
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getFetchableArtworkToken()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v11

    .line 128
    const v12, -0x3cdad55e

    .line 129
    .line 130
    .line 131
    invoke-virtual {v14, v12}, Lz0/q;->P(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v14, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v11

    .line 138
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v12

    .line 142
    if-nez v11, :cond_7

    .line 143
    .line 144
    if-ne v12, v4, :cond_8

    .line 145
    .line 146
    :cond_7
    invoke-static {v7}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 147
    .line 148
    .line 149
    move-result-object v12

    .line 150
    invoke-virtual {v14, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    :cond_8
    move-object v11, v12

    .line 154
    check-cast v11, Lz0/t0;

    .line 155
    .line 156
    invoke-virtual {v14, v9}, Lz0/q;->Y(Z)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isUserCreatedPlaylist()Z

    .line 160
    .line 161
    .line 162
    move-result v17

    .line 163
    const v12, -0x3cdac10a

    .line 164
    .line 165
    .line 166
    invoke-virtual {v14, v12}, Lz0/q;->P(I)V

    .line 167
    .line 168
    .line 169
    if-eqz v7, :cond_9

    .line 170
    .line 171
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 172
    .line 173
    .line 174
    move-result v12

    .line 175
    if-nez v12, :cond_e

    .line 176
    .line 177
    :cond_9
    invoke-virtual {v3, v5, v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    if-nez v5, :cond_a

    .line 182
    .line 183
    goto :goto_5

    .line 184
    :cond_a
    new-instance v12, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 185
    .line 186
    invoke-direct {v12, v5}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAllArtworkTokens()Ljava/util/Map;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    sget-object v13, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 194
    .line 195
    invoke-interface {v5, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    if-eqz v5, :cond_b

    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_b
    sget-object v13, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 203
    .line 204
    :goto_4
    invoke-virtual {v6, v12, v13}, Lcom/apple/android/music/common/N;->x(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v12}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    const v6, -0x39ec304f

    .line 212
    .line 213
    .line 214
    invoke-virtual {v14, v6}, Lz0/q;->P(I)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v14, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v13

    .line 225
    if-nez v6, :cond_c

    .line 226
    .line 227
    if-ne v13, v4, :cond_d

    .line 228
    .line 229
    :cond_c
    new-instance v4, LW/n;

    .line 230
    .line 231
    const/4 v6, 0x7

    .line 232
    invoke-direct {v4, v11, v6}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 233
    .line 234
    .line 235
    new-instance v13, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$sam$androidx_lifecycle_Observer$0;

    .line 236
    .line 237
    invoke-direct {v13, v4}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v14, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    :cond_d
    check-cast v13, Landroidx/lifecycle/K;

    .line 244
    .line 245
    invoke-virtual {v14, v9}, Lz0/q;->Y(Z)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v5, v10, v13}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v12}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyInitialImageUrl()V

    .line 252
    .line 253
    .line 254
    :cond_e
    :goto_5
    invoke-virtual {v14, v9}, Lz0/q;->Y(Z)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    const v5, 0x5c7f3850

    .line 262
    .line 263
    .line 264
    invoke-virtual {v14, v5}, Lz0/q;->P(I)V

    .line 265
    .line 266
    .line 267
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 268
    .line 269
    invoke-virtual {v14, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    check-cast v5, Landroid/content/res/Configuration;

    .line 274
    .line 275
    iget v5, v5, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 276
    .line 277
    int-to-float v5, v5

    .line 278
    invoke-static {v5, v14}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 279
    .line 280
    .line 281
    move-result v5

    .line 282
    const v6, -0x1d7a33a4

    .line 283
    .line 284
    .line 285
    invoke-virtual {v14, v6}, Lz0/q;->P(I)V

    .line 286
    .line 287
    .line 288
    sget-object v6, LRb/n;->c:Lz0/E1;

    .line 289
    .line 290
    invoke-virtual {v14, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v6

    .line 294
    check-cast v6, Lbc/l;

    .line 295
    .line 296
    iget-object v6, v6, Lbc/l;->a:Loi/q;

    .line 297
    .line 298
    sget-object v10, LW8/c;->lsm6:LW8/c;

    .line 299
    .line 300
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 301
    .line 302
    .line 303
    move-result-object v12

    .line 304
    invoke-interface {v6, v10, v14, v12}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v6

    .line 308
    check-cast v6, LW8/b;

    .line 309
    .line 310
    iget v6, v6, LW8/b;->c:F

    .line 311
    .line 312
    float-to-int v6, v6

    .line 313
    invoke-virtual {v14, v9}, Lz0/q;->Y(Z)V

    .line 314
    .line 315
    .line 316
    int-to-float v6, v6

    .line 317
    div-float/2addr v5, v6

    .line 318
    float-to-int v5, v5

    .line 319
    sget-object v6, Li7/e;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 320
    .line 321
    rem-int/lit8 v6, v5, 0x32

    .line 322
    .line 323
    if-eqz v6, :cond_f

    .line 324
    .line 325
    rsub-int/lit8 v6, v6, 0x32

    .line 326
    .line 327
    add-int/2addr v5, v6

    .line 328
    :cond_f
    if-ne v4, v2, :cond_10

    .line 329
    .line 330
    div-int/lit8 v2, v5, 0x2

    .line 331
    .line 332
    goto :goto_6

    .line 333
    :cond_10
    move v2, v5

    .line 334
    :goto_6
    int-to-float v4, v5

    .line 335
    int-to-float v2, v2

    .line 336
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 337
    .line 338
    .line 339
    move-result v4

    .line 340
    int-to-long v4, v4

    .line 341
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    int-to-long v12, v2

    .line 346
    const/16 v2, 0x20

    .line 347
    .line 348
    shl-long/2addr v4, v2

    .line 349
    const-wide v15, 0xffffffffL

    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    and-long/2addr v12, v15

    .line 355
    or-long v5, v4, v12

    .line 356
    .line 357
    invoke-virtual {v14, v9}, Lz0/q;->Y(Z)V

    .line 358
    .line 359
    .line 360
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 361
    .line 362
    const/high16 v4, 0x3f800000    # 1.0f

    .line 363
    .line 364
    invoke-static {v2, v4, v9}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 365
    .line 366
    .line 367
    move-result-object v18

    .line 368
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 369
    .line 370
    invoke-virtual {v14, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v4

    .line 374
    check-cast v4, Lbc/a;

    .line 375
    .line 376
    iget-wide v12, v4, Lbc/a;->W:J

    .line 377
    .line 378
    invoke-virtual {v14, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v4

    .line 382
    check-cast v4, Lbc/a;

    .line 383
    .line 384
    iget-wide v9, v4, Lbc/a;->W:J

    .line 385
    .line 386
    const/4 v15, 0x0

    .line 387
    const/16 v16, 0xc

    .line 388
    .line 389
    move-object v4, v11

    .line 390
    move-wide/from16 v19, v12

    .line 391
    .line 392
    move-wide v12, v9

    .line 393
    move-wide/from16 v10, v19

    .line 394
    .line 395
    invoke-static/range {v10 .. v16}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 396
    .line 397
    .line 398
    move-result-object v12

    .line 399
    const v9, 0x7f0701d5

    .line 400
    .line 401
    .line 402
    invoke-static {v14, v9}, LE1/M;->f(Lz0/n;I)F

    .line 403
    .line 404
    .line 405
    move-result v9

    .line 406
    invoke-virtual {v14, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    check-cast v2, Lbc/a;

    .line 411
    .line 412
    iget-wide v10, v2, Lbc/a;->P:J

    .line 413
    .line 414
    invoke-static {v10, v11, v9}, LBd/c;->b(JF)LK/M;

    .line 415
    .line 416
    .line 417
    move-result-object v9

    .line 418
    const v2, -0x3cd9e68c

    .line 419
    .line 420
    .line 421
    invoke-virtual {v14, v2}, Lz0/q;->P(I)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 425
    .line 426
    .line 427
    move-result v2

    .line 428
    if-ne v2, v0, :cond_11

    .line 429
    .line 430
    sget-object v0, La0/h;->a:La0/g;

    .line 431
    .line 432
    :goto_7
    move-object v11, v0

    .line 433
    const/4 v0, 0x0

    .line 434
    goto :goto_8

    .line 435
    :cond_11
    sget-object v0, LRb/n;->f:Lz0/E1;

    .line 436
    .line 437
    invoke-virtual {v14, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    check-cast v0, Lbc/f;

    .line 442
    .line 443
    iget-object v0, v0, Lbc/f;->g:La0/g;

    .line 444
    .line 445
    goto :goto_7

    .line 446
    :goto_8
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 447
    .line 448
    .line 449
    new-instance v0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$a;

    .line 450
    .line 451
    move-object v2, v7

    .line 452
    move-object v7, v4

    .line 453
    move/from16 v4, v17

    .line 454
    .line 455
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$a;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZJLz0/t0;)V

    .line 456
    .line 457
    .line 458
    const v1, 0x7c8d318

    .line 459
    .line 460
    .line 461
    const/4 v2, 0x1

    .line 462
    invoke-static {v1, v2, v0, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 463
    .line 464
    .line 465
    move-result-object v15

    .line 466
    move-object/from16 v10, v18

    .line 467
    .line 468
    const/16 v18, 0x8

    .line 469
    .line 470
    const/4 v13, 0x0

    .line 471
    const v17, 0x30006

    .line 472
    .line 473
    .line 474
    move-object/from16 v16, v14

    .line 475
    .line 476
    move-object v14, v9

    .line 477
    invoke-static/range {v10 .. v18}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 478
    .line 479
    .line 480
    move-object/from16 v14, v16

    .line 481
    .line 482
    :goto_9
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 483
    .line 484
    .line 485
    move-result-object v0

    .line 486
    if-eqz v0, :cond_12

    .line 487
    .line 488
    new-instance v1, Lcom/apple/android/music/library3/librarypin/n;

    .line 489
    .line 490
    const/4 v2, 0x0

    .line 491
    invoke-direct {v1, v8, v2, v3}, Lcom/apple/android/music/library3/librarypin/n;-><init>(IILjava/lang/Object;)V

    .line 492
    .line 493
    .line 494
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 495
    .line 496
    :cond_12
    return-void
.end method

.method public static final b(LCk/q;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Loi/a;ZLoi/l;Lz0/n;I)V
    .locals 48
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LCk/q;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;Z",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move-object/from16 v7, p2

    .line 6
    .line 7
    move-object/from16 v8, p3

    .line 8
    .line 9
    move-object/from16 v9, p4

    .line 10
    .line 11
    move/from16 v2, p5

    .line 12
    .line 13
    move-object/from16 v10, p6

    .line 14
    .line 15
    move/from16 v11, p8

    .line 16
    .line 17
    const/16 v13, 0x30

    .line 18
    .line 19
    const-string v1, "<this>"

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "saveNewItemPositions"

    .line 25
    .line 26
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v1, "onClickItem"

    .line 30
    .line 31
    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v1, "onLongClickItem"

    .line 35
    .line 36
    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v1, "onUnpinItem"

    .line 40
    .line 41
    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const v1, 0x663c439

    .line 45
    .line 46
    .line 47
    move-object/from16 v3, p7

    .line 48
    .line 49
    invoke-interface {v3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const/4 v3, 0x6

    .line 54
    and-int/lit8 v4, v11, 0x6

    .line 55
    .line 56
    if-nez v4, :cond_1

    .line 57
    .line 58
    invoke-virtual {v1, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_0

    .line 63
    .line 64
    const/4 v4, 0x4

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    const/4 v4, 0x2

    .line 67
    :goto_0
    or-int/2addr v4, v11

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    move v4, v11

    .line 70
    :goto_1
    and-int/lit8 v14, v11, 0x30

    .line 71
    .line 72
    if-nez v14, :cond_3

    .line 73
    .line 74
    invoke-virtual {v1, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v14

    .line 78
    if-eqz v14, :cond_2

    .line 79
    .line 80
    const/16 v14, 0x20

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    const/16 v14, 0x10

    .line 84
    .line 85
    :goto_2
    or-int/2addr v4, v14

    .line 86
    :cond_3
    and-int/lit16 v14, v11, 0x180

    .line 87
    .line 88
    if-nez v14, :cond_5

    .line 89
    .line 90
    invoke-virtual {v1, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v14

    .line 94
    if-eqz v14, :cond_4

    .line 95
    .line 96
    const/16 v14, 0x100

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    const/16 v14, 0x80

    .line 100
    .line 101
    :goto_3
    or-int/2addr v4, v14

    .line 102
    :cond_5
    and-int/lit16 v14, v11, 0xc00

    .line 103
    .line 104
    if-nez v14, :cond_7

    .line 105
    .line 106
    invoke-virtual {v1, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v14

    .line 110
    if-eqz v14, :cond_6

    .line 111
    .line 112
    const/16 v14, 0x800

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_6
    const/16 v14, 0x400

    .line 116
    .line 117
    :goto_4
    or-int/2addr v4, v14

    .line 118
    :cond_7
    and-int/lit16 v14, v11, 0x6000

    .line 119
    .line 120
    const/16 v20, 0x3

    .line 121
    .line 122
    if-nez v14, :cond_9

    .line 123
    .line 124
    invoke-virtual {v1, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v14

    .line 128
    if-eqz v14, :cond_8

    .line 129
    .line 130
    const/16 v14, 0x4000

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_8
    const/16 v14, 0x2000

    .line 134
    .line 135
    :goto_5
    or-int/2addr v4, v14

    .line 136
    :cond_9
    const/high16 v14, 0x30000

    .line 137
    .line 138
    and-int/2addr v14, v11

    .line 139
    if-nez v14, :cond_b

    .line 140
    .line 141
    invoke-virtual {v1, v2}, Lz0/q;->c(Z)Z

    .line 142
    .line 143
    .line 144
    move-result v14

    .line 145
    if-eqz v14, :cond_a

    .line 146
    .line 147
    const/high16 v14, 0x20000

    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_a
    const/high16 v14, 0x10000

    .line 151
    .line 152
    :goto_6
    or-int/2addr v4, v14

    .line 153
    :cond_b
    const/high16 v14, 0x180000

    .line 154
    .line 155
    and-int/2addr v14, v11

    .line 156
    if-nez v14, :cond_d

    .line 157
    .line 158
    invoke-virtual {v1, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v14

    .line 162
    if-eqz v14, :cond_c

    .line 163
    .line 164
    const/high16 v14, 0x100000

    .line 165
    .line 166
    goto :goto_7

    .line 167
    :cond_c
    const/high16 v14, 0x80000

    .line 168
    .line 169
    :goto_7
    or-int/2addr v4, v14

    .line 170
    :cond_d
    const v14, 0x92493

    .line 171
    .line 172
    .line 173
    and-int/2addr v14, v4

    .line 174
    const v15, 0x92492

    .line 175
    .line 176
    .line 177
    if-ne v14, v15, :cond_f

    .line 178
    .line 179
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 180
    .line 181
    .line 182
    move-result v14

    .line 183
    if-nez v14, :cond_e

    .line 184
    .line 185
    goto :goto_8

    .line 186
    :cond_e
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 187
    .line 188
    .line 189
    move-object v15, v1

    .line 190
    move-object v7, v10

    .line 191
    goto/16 :goto_26

    .line 192
    .line 193
    :cond_f
    :goto_8
    const v14, -0x5c6677dd

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1, v14}, Lz0/q;->P(I)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v14

    .line 203
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 204
    .line 205
    if-ne v14, v15, :cond_11

    .line 206
    .line 207
    const-class v14, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$d;

    .line 208
    .line 209
    invoke-virtual {v14}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 210
    .line 211
    .line 212
    move-result-object v14

    .line 213
    if-eqz v14, :cond_10

    .line 214
    .line 215
    invoke-virtual {v14}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v14

    .line 219
    goto :goto_9

    .line 220
    :cond_10
    const/4 v14, 0x0

    .line 221
    :goto_9
    invoke-virtual {v1, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    :cond_11
    check-cast v14, Ljava/lang/String;

    .line 225
    .line 226
    const/4 v13, 0x0

    .line 227
    invoke-virtual {v1, v13}, Lz0/q;->Y(Z)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 237
    .line 238
    .line 239
    move-result-object v17

    .line 240
    if-eqz v17, :cond_12

    .line 241
    .line 242
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 243
    .line 244
    .line 245
    :cond_12
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 246
    .line 247
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 248
    .line 249
    invoke-static {v3, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    move-object/from16 v17, v14

    .line 254
    .line 255
    iget-wide v13, v1, Lz0/q;->T:J

    .line 256
    .line 257
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 258
    .line 259
    .line 260
    move-result v13

    .line 261
    invoke-virtual {v1}, Lz0/q;->T()Lz0/J0;

    .line 262
    .line 263
    .line 264
    move-result-object v14

    .line 265
    invoke-static {v5, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 266
    .line 267
    .line 268
    move-result-object v12

    .line 269
    sget-object v18, Lo1/g;->I:Lo1/g$a;

    .line 270
    .line 271
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 272
    .line 273
    .line 274
    move-object/from16 v18, v15

    .line 275
    .line 276
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 277
    .line 278
    invoke-virtual {v1}, Lz0/q;->G()V

    .line 279
    .line 280
    .line 281
    iget-boolean v0, v1, Lz0/q;->S:Z

    .line 282
    .line 283
    if-eqz v0, :cond_13

    .line 284
    .line 285
    invoke-virtual {v1, v15}, Lz0/q;->H(Loi/a;)V

    .line 286
    .line 287
    .line 288
    goto :goto_a

    .line 289
    :cond_13
    invoke-virtual {v1}, Lz0/q;->r()V

    .line 290
    .line 291
    .line 292
    :goto_a
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 293
    .line 294
    invoke-static {v3, v0, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 295
    .line 296
    .line 297
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 298
    .line 299
    invoke-static {v14, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 300
    .line 301
    .line 302
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 303
    .line 304
    .line 305
    move-result-object v13

    .line 306
    sget-object v14, Lo1/g$a;->g:Lo1/g$a$b;

    .line 307
    .line 308
    invoke-static {v1, v13, v14}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 309
    .line 310
    .line 311
    sget-object v13, Lo1/g$a;->h:Lo1/g$a$a;

    .line 312
    .line 313
    invoke-static {v1, v13}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 314
    .line 315
    .line 316
    move-object/from16 v19, v15

    .line 317
    .line 318
    sget-object v15, Lo1/g$a;->d:Lo1/g$a$d;

    .line 319
    .line 320
    invoke-static {v12, v15, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 321
    .line 322
    .line 323
    if-eqz v2, :cond_14

    .line 324
    .line 325
    sget v26, Lcom/apple/android/music/library3/librarypin/l;->a:F

    .line 326
    .line 327
    const v26, 0x3f5eb852    # 0.87f

    .line 328
    .line 329
    .line 330
    :goto_b
    move-object/from16 v27, v15

    .line 331
    .line 332
    goto :goto_c

    .line 333
    :cond_14
    sget v26, Lcom/apple/android/music/library3/librarypin/l;->a:F

    .line 334
    .line 335
    const/high16 v26, 0x3f800000    # 1.0f

    .line 336
    .line 337
    goto :goto_b

    .line 338
    :goto_c
    const/4 v15, 0x0

    .line 339
    const/16 v28, 0x100

    .line 340
    .line 341
    const-string v16, "scale"

    .line 342
    .line 343
    move-object/from16 v29, v18

    .line 344
    .line 345
    const/16 v18, 0xc00

    .line 346
    .line 347
    move-object/from16 v30, v19

    .line 348
    .line 349
    const/16 v19, 0x16

    .line 350
    .line 351
    move-object/from16 v41, v14

    .line 352
    .line 353
    move-object/from16 v39, v17

    .line 354
    .line 355
    move/from16 v14, v26

    .line 356
    .line 357
    move-object/from16 v42, v27

    .line 358
    .line 359
    move-object/from16 v12, v29

    .line 360
    .line 361
    move-object/from16 v40, v30

    .line 362
    .line 363
    move-object/from16 v17, v1

    .line 364
    .line 365
    move/from16 v1, v28

    .line 366
    .line 367
    invoke-static/range {v14 .. v19}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 368
    .line 369
    .line 370
    move-result-object v14

    .line 371
    move-object/from16 v15, v17

    .line 372
    .line 373
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 378
    .line 379
    .line 380
    move-result-object v17

    .line 381
    if-eqz v17, :cond_15

    .line 382
    .line 383
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 384
    .line 385
    .line 386
    move-result v17

    .line 387
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 388
    .line 389
    .line 390
    move-result-object v17

    .line 391
    move-object/from16 v47, v17

    .line 392
    .line 393
    move-object/from16 v17, v0

    .line 394
    .line 395
    move-object/from16 v0, v47

    .line 396
    .line 397
    goto :goto_d

    .line 398
    :cond_15
    move-object/from16 v17, v0

    .line 399
    .line 400
    const/4 v0, 0x0

    .line 401
    :goto_d
    new-instance v2, Ljava/lang/StringBuilder;

    .line 402
    .line 403
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    const-string v1, "-"

    .line 410
    .line 411
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    const v1, -0x59487afd

    .line 422
    .line 423
    .line 424
    invoke-virtual {v15, v1}, Lz0/q;->P(I)V

    .line 425
    .line 426
    .line 427
    const v1, 0xe000

    .line 428
    .line 429
    .line 430
    and-int/2addr v1, v4

    .line 431
    const/16 v2, 0x4000

    .line 432
    .line 433
    if-ne v1, v2, :cond_16

    .line 434
    .line 435
    const/4 v1, 0x1

    .line 436
    goto :goto_e

    .line 437
    :cond_16
    const/4 v1, 0x0

    .line 438
    :goto_e
    and-int/lit16 v2, v4, 0x1c00

    .line 439
    .line 440
    move/from16 v19, v1

    .line 441
    .line 442
    const/16 v1, 0x800

    .line 443
    .line 444
    if-ne v2, v1, :cond_17

    .line 445
    .line 446
    const/4 v1, 0x1

    .line 447
    goto :goto_f

    .line 448
    :cond_17
    const/4 v1, 0x0

    .line 449
    :goto_f
    or-int v1, v19, v1

    .line 450
    .line 451
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    move-result-object v2

    .line 455
    if-nez v1, :cond_18

    .line 456
    .line 457
    if-ne v2, v12, :cond_19

    .line 458
    .line 459
    :cond_18
    new-instance v2, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$c;

    .line 460
    .line 461
    invoke-direct {v2, v9, v8}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$c;-><init>(Loi/a;Loi/a;)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v15, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    :cond_19
    check-cast v2, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 468
    .line 469
    const/4 v1, 0x0

    .line 470
    invoke-virtual {v15, v1}, Lz0/q;->Y(Z)V

    .line 471
    .line 472
    .line 473
    invoke-static {v5, v0, v2}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 474
    .line 475
    .line 476
    move-result-object v1

    .line 477
    const v0, -0x594854ab

    .line 478
    .line 479
    .line 480
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    if-ne v0, v12, :cond_1a

    .line 488
    .line 489
    new-instance v0, LSb/O4;

    .line 490
    .line 491
    const/4 v2, 0x2

    .line 492
    invoke-direct {v0, v2}, LSb/O4;-><init>(I)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v15, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 496
    .line 497
    .line 498
    goto :goto_10

    .line 499
    :cond_1a
    const/4 v2, 0x2

    .line 500
    :goto_10
    check-cast v0, Loi/l;

    .line 501
    .line 502
    const/4 v2, 0x0

    .line 503
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 504
    .line 505
    .line 506
    const v2, -0x59484f7b

    .line 507
    .line 508
    .line 509
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 510
    .line 511
    .line 512
    and-int/lit16 v2, v4, 0x380

    .line 513
    .line 514
    move-object/from16 v19, v0

    .line 515
    .line 516
    const/16 v0, 0x100

    .line 517
    .line 518
    if-ne v2, v0, :cond_1b

    .line 519
    .line 520
    const/4 v0, 0x1

    .line 521
    goto :goto_11

    .line 522
    :cond_1b
    const/4 v0, 0x0

    .line 523
    :goto_11
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v2

    .line 527
    if-nez v0, :cond_1c

    .line 528
    .line 529
    if-ne v2, v12, :cond_1d

    .line 530
    .line 531
    :cond_1c
    new-instance v2, LCk/d0;

    .line 532
    .line 533
    move-object/from16 v0, v39

    .line 534
    .line 535
    invoke-direct {v2, v0, v7}, LCk/d0;-><init>(Ljava/lang/String;Loi/a;)V

    .line 536
    .line 537
    .line 538
    invoke-virtual {v15, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 539
    .line 540
    .line 541
    :cond_1d
    check-cast v2, Loi/a;

    .line 542
    .line 543
    const/4 v0, 0x0

    .line 544
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 545
    .line 546
    .line 547
    move-object v0, v5

    .line 548
    const/16 v5, 0x10

    .line 549
    .line 550
    const/4 v7, 0x2

    .line 551
    move-object/from16 v44, v0

    .line 552
    .line 553
    move-object/from16 v46, v3

    .line 554
    .line 555
    move/from16 v43, v4

    .line 556
    .line 557
    move-object/from16 v45, v17

    .line 558
    .line 559
    move-object/from16 v3, v19

    .line 560
    .line 561
    move-object/from16 v0, p0

    .line 562
    .line 563
    move-object v4, v2

    .line 564
    move/from16 v2, p5

    .line 565
    .line 566
    invoke-static/range {v0 .. v5}, LCk/q$a;->a(LCk/q;LO0/i;ZLoi/l;Loi/a;I)LO0/i;

    .line 567
    .line 568
    .line 569
    move-result-object v1

    .line 570
    const v0, -0x59483d1d    # -1.2751E-15f

    .line 571
    .line 572
    .line 573
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 574
    .line 575
    .line 576
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 577
    .line 578
    .line 579
    move-result-object v0

    .line 580
    if-ne v0, v12, :cond_1e

    .line 581
    .line 582
    new-instance v0, LBc/b;

    .line 583
    .line 584
    invoke-direct {v0, v7}, LBc/b;-><init>(I)V

    .line 585
    .line 586
    .line 587
    invoke-virtual {v15, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 588
    .line 589
    .line 590
    :cond_1e
    check-cast v0, Loi/l;

    .line 591
    .line 592
    const/4 v2, 0x0

    .line 593
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 594
    .line 595
    .line 596
    invoke-static {v1, v0}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 597
    .line 598
    .line 599
    move-result-object v0

    .line 600
    sget-object v1, LO0/c$a;->n:LO0/e$a;

    .line 601
    .line 602
    invoke-interface {v14}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    check-cast v2, Ljava/lang/Number;

    .line 607
    .line 608
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 609
    .line 610
    .line 611
    move-result v2

    .line 612
    invoke-static {v0, v2, v2}, LF3/m;->I(LO0/i;FF)LO0/i;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    sget-object v2, LS/e;->c:LS/e$l;

    .line 617
    .line 618
    const/16 v3, 0x30

    .line 619
    .line 620
    invoke-static {v2, v1, v15, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    iget-wide v3, v15, Lz0/q;->T:J

    .line 625
    .line 626
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 627
    .line 628
    .line 629
    move-result v3

    .line 630
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 631
    .line 632
    .line 633
    move-result-object v4

    .line 634
    invoke-static {v0, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 635
    .line 636
    .line 637
    move-result-object v0

    .line 638
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 639
    .line 640
    .line 641
    iget-boolean v5, v15, Lz0/q;->S:Z

    .line 642
    .line 643
    if-eqz v5, :cond_1f

    .line 644
    .line 645
    move-object/from16 v5, v40

    .line 646
    .line 647
    invoke-virtual {v15, v5}, Lz0/q;->H(Loi/a;)V

    .line 648
    .line 649
    .line 650
    :goto_12
    move-object/from16 v14, v45

    .line 651
    .line 652
    goto :goto_13

    .line 653
    :cond_1f
    move-object/from16 v5, v40

    .line 654
    .line 655
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 656
    .line 657
    .line 658
    goto :goto_12

    .line 659
    :goto_13
    invoke-static {v2, v14, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 660
    .line 661
    .line 662
    move-object/from16 v2, v46

    .line 663
    .line 664
    invoke-static {v4, v2, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 665
    .line 666
    .line 667
    move-object/from16 v4, v41

    .line 668
    .line 669
    invoke-static {v3, v15, v4, v15, v13}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 670
    .line 671
    .line 672
    move-object/from16 v3, v42

    .line 673
    .line 674
    invoke-static {v0, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 675
    .line 676
    .line 677
    shr-int/lit8 v0, v43, 0x3

    .line 678
    .line 679
    and-int/lit8 v0, v0, 0xe

    .line 680
    .line 681
    invoke-static {v6, v15, v0}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/n;I)V

    .line 682
    .line 683
    .line 684
    const v0, 0x7f0701e0

    .line 685
    .line 686
    .line 687
    invoke-static {v15, v0}, LE1/M;->f(Lz0/n;I)F

    .line 688
    .line 689
    .line 690
    move-result v0

    .line 691
    move-object/from16 v7, v44

    .line 692
    .line 693
    invoke-static {v7, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 694
    .line 695
    .line 696
    move-result-object v0

    .line 697
    const/high16 v8, 0x3f800000    # 1.0f

    .line 698
    .line 699
    invoke-static {v0, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 700
    .line 701
    .line 702
    move-result-object v0

    .line 703
    invoke-static {v0, v15}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 704
    .line 705
    .line 706
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 707
    .line 708
    .line 709
    move-result-object v0

    .line 710
    if-eqz v0, :cond_20

    .line 711
    .line 712
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 713
    .line 714
    .line 715
    move-result v0

    .line 716
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 717
    .line 718
    .line 719
    move-result-object v0

    .line 720
    goto :goto_14

    .line 721
    :cond_20
    const/4 v0, 0x0

    .line 722
    :goto_14
    if-nez v0, :cond_21

    .line 723
    .line 724
    move-object/from16 v16, v0

    .line 725
    .line 726
    goto :goto_15

    .line 727
    :cond_21
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 728
    .line 729
    .line 730
    move-result v8

    .line 731
    move-object/from16 v16, v0

    .line 732
    .line 733
    const/4 v0, 0x1

    .line 734
    if-ne v8, v0, :cond_22

    .line 735
    .line 736
    const v0, 0x7f08067d

    .line 737
    .line 738
    .line 739
    goto :goto_17

    .line 740
    :cond_22
    :goto_15
    if-nez v16, :cond_23

    .line 741
    .line 742
    goto :goto_16

    .line 743
    :cond_23
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 744
    .line 745
    .line 746
    move-result v0

    .line 747
    const/4 v8, 0x2

    .line 748
    if-ne v0, v8, :cond_24

    .line 749
    .line 750
    const v0, 0x7f08067e

    .line 751
    .line 752
    .line 753
    goto :goto_17

    .line 754
    :cond_24
    :goto_16
    const/4 v0, -0x1

    .line 755
    :goto_17
    const-class v8, Lcom/apple/android/music/library3/librarypin/q;

    .line 756
    .line 757
    invoke-virtual {v8}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 758
    .line 759
    .line 760
    move-result-object v8

    .line 761
    if-eqz v8, :cond_25

    .line 762
    .line 763
    invoke-virtual {v8}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    :cond_25
    invoke-static {v6}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 767
    .line 768
    .line 769
    move-result v8

    .line 770
    if-eqz v8, :cond_26

    .line 771
    .line 772
    invoke-static {v6}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 773
    .line 774
    .line 775
    move-result v8

    .line 776
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 777
    .line 778
    .line 779
    if-eqz v8, :cond_27

    .line 780
    .line 781
    :cond_26
    const/4 v8, 0x1

    .line 782
    goto :goto_19

    .line 783
    :cond_27
    instance-of v8, v6, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 784
    .line 785
    if-eqz v8, :cond_28

    .line 786
    .line 787
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 788
    .line 789
    .line 790
    move-result-object v8

    .line 791
    if-eqz v8, :cond_28

    .line 792
    .line 793
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 794
    .line 795
    .line 796
    move-result v8

    .line 797
    move/from16 v9, v20

    .line 798
    .line 799
    if-ne v8, v9, :cond_28

    .line 800
    .line 801
    invoke-static {v6}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 802
    .line 803
    .line 804
    move-result v8

    .line 805
    if-eqz v8, :cond_28

    .line 806
    .line 807
    const/4 v8, 0x1

    .line 808
    goto :goto_18

    .line 809
    :cond_28
    const/4 v8, 0x0

    .line 810
    :goto_18
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    :goto_19
    new-instance v9, LS/e0;

    .line 814
    .line 815
    invoke-direct {v9, v1}, LS/e0;-><init>(LO0/e$a;)V

    .line 816
    .line 817
    .line 818
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    .line 819
    .line 820
    move/from16 v23, v8

    .line 821
    .line 822
    sget-object v8, LS/e;->a:LS/e$k;

    .line 823
    .line 824
    const/16 v11, 0x30

    .line 825
    .line 826
    invoke-static {v8, v1, v15, v11}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 827
    .line 828
    .line 829
    move-result-object v1

    .line 830
    iget-wide v10, v15, Lz0/q;->T:J

    .line 831
    .line 832
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 833
    .line 834
    .line 835
    move-result v8

    .line 836
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 837
    .line 838
    .line 839
    move-result-object v10

    .line 840
    invoke-static {v9, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 841
    .line 842
    .line 843
    move-result-object v9

    .line 844
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 845
    .line 846
    .line 847
    iget-boolean v11, v15, Lz0/q;->S:Z

    .line 848
    .line 849
    if-eqz v11, :cond_29

    .line 850
    .line 851
    invoke-virtual {v15, v5}, Lz0/q;->H(Loi/a;)V

    .line 852
    .line 853
    .line 854
    goto :goto_1a

    .line 855
    :cond_29
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 856
    .line 857
    .line 858
    :goto_1a
    invoke-static {v1, v14, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 859
    .line 860
    .line 861
    invoke-static {v10, v2, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 862
    .line 863
    .line 864
    invoke-static {v8, v15, v4, v15, v13}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 865
    .line 866
    .line 867
    invoke-static {v9, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 868
    .line 869
    .line 870
    const v1, 0x3835da72

    .line 871
    .line 872
    .line 873
    invoke-virtual {v15, v1}, Lz0/q;->P(I)V

    .line 874
    .line 875
    .line 876
    const/4 v1, -0x1

    .line 877
    if-eq v0, v1, :cond_2a

    .line 878
    .line 879
    const/4 v1, 0x6

    .line 880
    invoke-static {v0, v15, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 881
    .line 882
    .line 883
    move-result-object v14

    .line 884
    const/4 v0, 0x0

    .line 885
    const/4 v9, 0x3

    .line 886
    invoke-static {v7, v0, v9}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 887
    .line 888
    .line 889
    move-result-object v16

    .line 890
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 891
    .line 892
    invoke-virtual {v15, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 893
    .line 894
    .line 895
    move-result-object v0

    .line 896
    check-cast v0, Lbc/a;

    .line 897
    .line 898
    iget-wide v2, v0, Lbc/a;->b:J

    .line 899
    .line 900
    new-instance v0, LV0/r;

    .line 901
    .line 902
    const/4 v4, 0x5

    .line 903
    invoke-direct {v0, v2, v3, v4}, LV0/r;-><init>(JI)V

    .line 904
    .line 905
    .line 906
    const/16 v20, 0x30

    .line 907
    .line 908
    move-object/from16 v17, v15

    .line 909
    .line 910
    const-string v15, ""

    .line 911
    .line 912
    const/16 v19, 0xdb0

    .line 913
    .line 914
    move-object/from16 v18, v17

    .line 915
    .line 916
    move-object/from16 v17, v0

    .line 917
    .line 918
    invoke-static/range {v14 .. v20}, LK/A0;->b(Lb1/d;Ljava/lang/String;LO0/i;LV0/r;Lz0/n;II)V

    .line 919
    .line 920
    .line 921
    move-object/from16 v15, v18

    .line 922
    .line 923
    :goto_1b
    const/4 v2, 0x0

    .line 924
    goto :goto_1c

    .line 925
    :cond_2a
    const/4 v1, 0x6

    .line 926
    goto :goto_1b

    .line 927
    :goto_1c
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 928
    .line 929
    .line 930
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 931
    .line 932
    .line 933
    move-result-object v14

    .line 934
    const v0, 0x38362a38

    .line 935
    .line 936
    .line 937
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 938
    .line 939
    .line 940
    if-eqz v14, :cond_2e

    .line 941
    .line 942
    invoke-static {v14}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 943
    .line 944
    .line 945
    move-result v0

    .line 946
    if-eqz v0, :cond_2b

    .line 947
    .line 948
    goto/16 :goto_20

    .line 949
    .line 950
    :cond_2b
    const/high16 v8, 0x3f800000    # 1.0f

    .line 951
    .line 952
    float-to-double v2, v8

    .line 953
    const-wide/16 v4, 0x0

    .line 954
    .line 955
    cmpl-double v0, v2, v4

    .line 956
    .line 957
    if-lez v0, :cond_2c

    .line 958
    .line 959
    goto :goto_1d

    .line 960
    :cond_2c
    const-string v0, "invalid weight; must be greater than zero"

    .line 961
    .line 962
    invoke-static {v0}, LT/a;->a(Ljava/lang/String;)V

    .line 963
    .line 964
    .line 965
    :goto_1d
    new-instance v0, LS/x0;

    .line 966
    .line 967
    const/4 v2, 0x0

    .line 968
    invoke-direct {v0, v8, v2}, LS/x0;-><init>(FZ)V

    .line 969
    .line 970
    .line 971
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 972
    .line 973
    invoke-virtual {v15, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 974
    .line 975
    .line 976
    move-result-object v2

    .line 977
    check-cast v2, Lbc/g;

    .line 978
    .line 979
    iget-object v2, v2, Lbc/g;->A:Lg8/a;

    .line 980
    .line 981
    invoke-virtual {v2, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 982
    .line 983
    .line 984
    move-result-object v34

    .line 985
    if-eqz v23, :cond_2d

    .line 986
    .line 987
    const v2, -0x316b03d5

    .line 988
    .line 989
    .line 990
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 991
    .line 992
    .line 993
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 994
    .line 995
    invoke-virtual {v15, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 996
    .line 997
    .line 998
    move-result-object v2

    .line 999
    check-cast v2, Lbc/a;

    .line 1000
    .line 1001
    iget-wide v2, v2, Lbc/a;->z:J

    .line 1002
    .line 1003
    const/4 v4, 0x0

    .line 1004
    invoke-virtual {v15, v4}, Lz0/q;->Y(Z)V

    .line 1005
    .line 1006
    .line 1007
    :goto_1e
    move-wide/from16 v16, v2

    .line 1008
    .line 1009
    goto :goto_1f

    .line 1010
    :cond_2d
    const v2, -0x3169931a

    .line 1011
    .line 1012
    .line 1013
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 1014
    .line 1015
    .line 1016
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 1017
    .line 1018
    invoke-virtual {v15, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v2

    .line 1022
    check-cast v2, Lbc/a;

    .line 1023
    .line 1024
    iget-wide v2, v2, Lbc/a;->b:J

    .line 1025
    .line 1026
    const/4 v4, 0x0

    .line 1027
    invoke-virtual {v15, v4}, Lz0/q;->Y(Z)V

    .line 1028
    .line 1029
    .line 1030
    goto :goto_1e

    .line 1031
    :goto_1f
    const/16 v33, 0x0

    .line 1032
    .line 1033
    const/16 v36, 0x0

    .line 1034
    .line 1035
    const-wide/16 v18, 0x0

    .line 1036
    .line 1037
    const/16 v20, 0x0

    .line 1038
    .line 1039
    const/16 v21, 0x0

    .line 1040
    .line 1041
    const/16 v22, 0x0

    .line 1042
    .line 1043
    const-wide/16 v23, 0x0

    .line 1044
    .line 1045
    const/16 v25, 0x0

    .line 1046
    .line 1047
    const/16 v26, 0x0

    .line 1048
    .line 1049
    const-wide/16 v27, 0x0

    .line 1050
    .line 1051
    const/16 v29, 0x2

    .line 1052
    .line 1053
    const/16 v30, 0x0

    .line 1054
    .line 1055
    const/16 v31, 0x1

    .line 1056
    .line 1057
    const/16 v32, 0x0

    .line 1058
    .line 1059
    const/16 v37, 0x6180

    .line 1060
    .line 1061
    const v38, 0x1aff8

    .line 1062
    .line 1063
    .line 1064
    move-object/from16 v35, v15

    .line 1065
    .line 1066
    move-object v15, v0

    .line 1067
    invoke-static/range {v14 .. v38}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 1068
    .line 1069
    .line 1070
    move-object/from16 v15, v35

    .line 1071
    .line 1072
    :cond_2e
    :goto_20
    const/4 v2, 0x0

    .line 1073
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 1074
    .line 1075
    .line 1076
    const/4 v0, 0x1

    .line 1077
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 1078
    .line 1079
    .line 1080
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 1081
    .line 1082
    .line 1083
    const v0, -0x59473fd0

    .line 1084
    .line 1085
    .line 1086
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 1087
    .line 1088
    .line 1089
    if-eqz p5, :cond_32

    .line 1090
    .line 1091
    const v0, 0x7f08067c

    .line 1092
    .line 1093
    .line 1094
    invoke-static {v0, v15, v1}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v14

    .line 1098
    const v0, 0x7f140231

    .line 1099
    .line 1100
    .line 1101
    invoke-static {v15, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v0

    .line 1105
    sget v1, Lcom/apple/android/music/library3/librarypin/l;->a:F

    .line 1106
    .line 1107
    invoke-static {v7, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v1

    .line 1111
    sget-object v2, La0/h;->a:La0/g;

    .line 1112
    .line 1113
    invoke-static {v1, v2}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v16

    .line 1117
    const v1, -0x59471618

    .line 1118
    .line 1119
    .line 1120
    invoke-virtual {v15, v1}, Lz0/q;->P(I)V

    .line 1121
    .line 1122
    .line 1123
    const/high16 v1, 0x380000

    .line 1124
    .line 1125
    and-int v1, v43, v1

    .line 1126
    .line 1127
    const/high16 v3, 0x100000

    .line 1128
    .line 1129
    if-ne v1, v3, :cond_2f

    .line 1130
    .line 1131
    const/4 v1, 0x1

    .line 1132
    goto :goto_21

    .line 1133
    :cond_2f
    const/4 v1, 0x0

    .line 1134
    :goto_21
    invoke-virtual {v15, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1135
    .line 1136
    .line 1137
    move-result v3

    .line 1138
    or-int/2addr v1, v3

    .line 1139
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v3

    .line 1143
    if-nez v1, :cond_31

    .line 1144
    .line 1145
    if-ne v3, v12, :cond_30

    .line 1146
    .line 1147
    goto :goto_22

    .line 1148
    :cond_30
    move-object/from16 v7, p6

    .line 1149
    .line 1150
    goto :goto_23

    .line 1151
    :cond_31
    :goto_22
    new-instance v3, Lcb/H0;

    .line 1152
    .line 1153
    move-object/from16 v7, p6

    .line 1154
    .line 1155
    invoke-direct {v3, v6, v7}, Lcb/H0;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)V

    .line 1156
    .line 1157
    .line 1158
    invoke-virtual {v15, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1159
    .line 1160
    .line 1161
    :goto_23
    move-object/from16 v20, v3

    .line 1162
    .line 1163
    check-cast v20, Loi/a;

    .line 1164
    .line 1165
    const/4 v4, 0x0

    .line 1166
    invoke-virtual {v15, v4}, Lz0/q;->Y(Z)V

    .line 1167
    .line 1168
    .line 1169
    const/16 v18, 0x0

    .line 1170
    .line 1171
    const/16 v19, 0x0

    .line 1172
    .line 1173
    const/16 v17, 0x0

    .line 1174
    .line 1175
    const/16 v21, 0xf

    .line 1176
    .line 1177
    invoke-static/range {v16 .. v21}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 1178
    .line 1179
    .line 1180
    move-result-object v16

    .line 1181
    const v1, 0x7f0701dc

    .line 1182
    .line 1183
    .line 1184
    invoke-static {v15, v1}, LE1/M;->f(Lz0/n;I)F

    .line 1185
    .line 1186
    .line 1187
    move-result v17

    .line 1188
    const/16 v19, 0x0

    .line 1189
    .line 1190
    const-wide/16 v20, 0x0

    .line 1191
    .line 1192
    const/16 v22, 0x1c

    .line 1193
    .line 1194
    move-object/from16 v18, v2

    .line 1195
    .line 1196
    invoke-static/range {v16 .. v22}, LS0/w;->a(LO0/i;FLV0/f0;ZJI)LO0/i;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v16

    .line 1200
    const/16 v19, 0x0

    .line 1201
    .line 1202
    const/16 v20, 0x0

    .line 1203
    .line 1204
    const/16 v17, 0x0

    .line 1205
    .line 1206
    const/16 v18, 0x0

    .line 1207
    .line 1208
    const/16 v22, 0x8

    .line 1209
    .line 1210
    const/16 v23, 0x78

    .line 1211
    .line 1212
    move-object/from16 v21, v15

    .line 1213
    .line 1214
    move-object v15, v0

    .line 1215
    invoke-static/range {v14 .. v23}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 1216
    .line 1217
    .line 1218
    move-object/from16 v15, v21

    .line 1219
    .line 1220
    :goto_24
    const/4 v2, 0x0

    .line 1221
    goto :goto_25

    .line 1222
    :cond_32
    move-object/from16 v7, p6

    .line 1223
    .line 1224
    goto :goto_24

    .line 1225
    :goto_25
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 1226
    .line 1227
    .line 1228
    const/4 v0, 0x1

    .line 1229
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 1230
    .line 1231
    .line 1232
    :goto_26
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v9

    .line 1236
    if-eqz v9, :cond_33

    .line 1237
    .line 1238
    new-instance v0, Lcom/apple/android/music/library3/librarypin/m;

    .line 1239
    .line 1240
    move-object/from16 v1, p0

    .line 1241
    .line 1242
    move-object/from16 v3, p2

    .line 1243
    .line 1244
    move-object/from16 v4, p3

    .line 1245
    .line 1246
    move-object/from16 v5, p4

    .line 1247
    .line 1248
    move/from16 v8, p8

    .line 1249
    .line 1250
    move-object v2, v6

    .line 1251
    move/from16 v6, p5

    .line 1252
    .line 1253
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/library3/librarypin/m;-><init>(LCk/q;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Loi/a;ZLoi/l;I)V

    .line 1254
    .line 1255
    .line 1256
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 1257
    .line 1258
    :cond_33
    return-void
.end method

.method public static final c(Lcom/apple/android/music/library/model/LibraryState;)LF9/a;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    move p0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    :goto_0
    new-instance v0, LF9/a$b;

    .line 10
    .line 11
    invoke-direct {v0}, LF9/a$b;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-boolean p0, v0, LF9/a$b;->a:Z

    .line 15
    .line 16
    iput-boolean v1, v0, LF9/a$b;->e:Z

    .line 17
    .line 18
    new-instance p0, LF9/a;

    .line 19
    .line 20
    invoke-direct {p0, v0}, LF9/a;-><init>(LF9/a$b;)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public static final d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;Landroid/content/Context;ILjava/util/List;)V
    .locals 9

    .line 1
    const-string v0, "pins"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-static {p0, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v3, v0

    .line 20
    :goto_0
    if-nez v3, :cond_1

    .line 21
    .line 22
    move-object v3, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    new-instance v3, Lcom/apple/android/music/mediaapi/models/Album;

    .line 25
    .line 26
    invoke-direct {v3}, Lcom/apple/android/music/mediaapi/models/Album;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v3, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-eqz v4, :cond_2

    .line 41
    .line 42
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    invoke-virtual {v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setUrl(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    invoke-virtual {v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 60
    .line 61
    .line 62
    :cond_3
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_4

    .line 67
    .line 68
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    if-eqz v4, :cond_4

    .line 73
    .line 74
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    .line 75
    .line 76
    .line 77
    move-result-wide v5

    .line 78
    invoke-virtual {v4, v5, v6}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPersistentId(J)V

    .line 79
    .line 80
    .line 81
    :cond_4
    :goto_1
    new-instance v2, Landroid/view/View;

    .line 82
    .line 83
    invoke-direct {v2, p2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 84
    .line 85
    .line 86
    if-eqz v3, :cond_6

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    if-eqz p1, :cond_5

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    iput-object v4, p1, Lcom/apple/android/music/common/r;->M:Ljava/lang/String;

    .line 98
    .line 99
    :cond_5
    if-eqz p1, :cond_7

    .line 100
    .line 101
    invoke-static {v3, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {p1, v1, v2, p3, v0}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_6
    if-eqz p1, :cond_7

    .line 110
    .line 111
    invoke-static {p0, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {p1, v1, v2, p3, v0}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 116
    .line 117
    .line 118
    :cond_7
    :goto_2
    if-eqz v3, :cond_8

    .line 119
    .line 120
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 121
    .line 122
    :goto_3
    move-object v2, p1

    .line 123
    goto :goto_4

    .line 124
    :cond_8
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :goto_4
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->pin:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-static {p0, p3, p4}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/List;)Ljava/util/ArrayList;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    const-string v8, "contextualAction"

    .line 146
    .line 147
    const/4 v4, 0x0

    .line 148
    const/4 v7, 0x0

    .line 149
    move-object v0, p2

    .line 150
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    return-void
.end method

.method public static final e(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/List;)Ljava/util/ArrayList;
    .locals 10

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "originalList"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const-string v3, "id"

    .line 26
    .line 27
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    const-string v2, "locationType"

    .line 31
    .line 32
    const-string v4, "pin"

    .line 33
    .line 34
    invoke-virtual {v1, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const-string v5, "locationPosition"

    .line 42
    .line 43
    invoke-virtual {v1, v5, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const-string v6, "name"

    .line 51
    .line 52
    invoke-virtual {v1, v6, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    sget-object p1, LN8/c;->Companion:LN8/c$c;

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {v7}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const-string v7, "kind"

    .line 69
    .line 70
    invoke-virtual {v1, v7, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    check-cast p2, Ljava/util/Collection;

    .line 77
    .line 78
    invoke-static {p2}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const/4 p2, 0x0

    .line 90
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_1

    .line 95
    .line 96
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    add-int/lit8 v8, p2, 0x1

    .line 101
    .line 102
    if-ltz p2, :cond_0

    .line 103
    .line 104
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 105
    .line 106
    new-instance p2, Ljava/util/HashMap;

    .line 107
    .line 108
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v9

    .line 115
    invoke-virtual {p2, v3, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    invoke-virtual {p2, v5, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    invoke-virtual {p2, v6, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    sget-object v9, LN8/c;->Companion:LN8/c$c;

    .line 136
    .line 137
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    invoke-static {v1}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-virtual {p2, v7, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move p2, v8

    .line 155
    goto :goto_0

    .line 156
    :cond_0
    invoke-static {}, Lbi/o;->z()V

    .line 157
    .line 158
    .line 159
    const/4 p0, 0x0

    .line 160
    throw p0

    .line 161
    :cond_1
    return-object v0
.end method

.method public static final f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x3

    .line 6
    if-eq p0, v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x4

    .line 9
    if-eq p0, v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x5

    .line 12
    if-eq p0, v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x6

    .line 15
    if-eq p0, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x1

    .line 20
    return p0
.end method

.method public static final g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 3

    .line 1
    const-class v0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    :cond_0
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Artist;->getLibraryItemCount()I

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Artist;->getLibraryItemCount()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-lez p0, :cond_1

    .line 34
    .line 35
    return v1

    .line 36
    :cond_1
    return v2

    .line 37
    :cond_2
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 38
    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Playlist;->getItemCount()I

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Playlist;->getItemCount()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-lez p0, :cond_3

    .line 57
    .line 58
    return v1

    .line 59
    :cond_3
    return v2

    .line 60
    :cond_4
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 61
    .line 62
    if-eqz v0, :cond_5

    .line 63
    .line 64
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Album;->getLibraryItemCount()I

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Album;->getLibraryItemCount()I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    if-lez p0, :cond_5

    .line 80
    .line 81
    return v1

    .line 82
    :cond_5
    return v2
.end method

.method public static final h(Lcom/apple/android/music/model/CollectionItemView;ZLandroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LF9/a$b;

    .line 7
    .line 8
    invoke-direct {v0}, LF9/a$b;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, v0, LF9/a$b;->e:Z

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-wide/16 v2, 0x0

    .line 22
    .line 23
    :goto_0
    const/4 p0, 0x6

    .line 24
    iput p0, v0, LF9/a$b;->b:I

    .line 25
    .line 26
    iput-wide v2, v0, LF9/a$b;->d:J

    .line 27
    .line 28
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    if-ne p3, p0, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v1, v2

    .line 35
    :goto_1
    iput-boolean v1, v0, LF9/a$b;->a:Z

    .line 36
    .line 37
    iput-boolean v2, v0, LF9/a$b;->g:Z

    .line 38
    .line 39
    iput v2, v0, LF9/a$b;->c:I

    .line 40
    .line 41
    new-instance p0, LF9/a;

    .line 42
    .line 43
    invoke-direct {p0, v0}, LF9/a;-><init>(LF9/a$b;)V

    .line 44
    .line 45
    .line 46
    const-string p3, "library / pins"

    .line 47
    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    sget p1, Lcom/apple/android/music/library3/librarypin/l;->a:F

    .line 51
    .line 52
    invoke-static {p0, p2, p3}, Lcom/apple/android/music/player/L0;->L(LF9/a;Landroid/content/Context;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    sget p1, Lcom/apple/android/music/library3/librarypin/l;->a:F

    .line 57
    .line 58
    invoke-static {p0, p2, p3}, Lcom/apple/android/music/player/L0;->z(LF9/a;Landroid/content/Context;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
