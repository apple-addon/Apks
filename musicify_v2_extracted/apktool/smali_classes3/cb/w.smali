.class public final Lcb/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcb/w;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcb/w;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v2, v0, Lcb/w;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v3, 0x2

    .line 6
    const/4 v4, 0x3

    .line 7
    iget v0, v0, Lcb/w;->a:I

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    move-object/from16 v10, p1

    .line 13
    .line 14
    check-cast v10, Lz0/n;

    .line 15
    .line 16
    move-object/from16 v0, p2

    .line 17
    .line 18
    check-cast v0, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    and-int/2addr v0, v4

    .line 25
    if-ne v0, v3, :cond_1

    .line 26
    .line 27
    invoke-interface {v10}, Lz0/n;->j()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-interface {v10}, Lz0/n;->I()V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_a

    .line 38
    .line 39
    :cond_1
    :goto_0
    sget-object v5, LBa/C;->a:LBa/C;

    .line 40
    .line 41
    sget-object v0, Lcom/apple/android/music/library/fragments/h;->a:Lcom/apple/android/music/library/fragments/h;

    .line 42
    .line 43
    const v0, -0x81e1b6c

    .line 44
    .line 45
    .line 46
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 47
    .line 48
    .line 49
    invoke-static {v10}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_f

    .line 54
    .line 55
    instance-of v6, v0, Landroidx/lifecycle/q;

    .line 56
    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    move-object v6, v0

    .line 60
    check-cast v6, Landroidx/lifecycle/q;

    .line 61
    .line 62
    invoke-interface {v6}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    sget-object v6, Ls3/a$a;->b:Ls3/a$a;

    .line 68
    .line 69
    :goto_1
    sget-object v7, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 70
    .line 71
    const-class v8, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 72
    .line 73
    invoke-virtual {v7, v8}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    invoke-static {v7, v0, v6, v10}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getInvalidateOptionMenuLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    invoke-static {v6, v10}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isFavoritedArtist()Z

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->shouldShowFavoriteMenuItemFiltersForLibrarySection()Z

    .line 104
    .line 105
    .line 106
    move-result v11

    .line 107
    sget-object v12, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 108
    .line 109
    invoke-interface {v10, v12}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v12

    .line 113
    check-cast v12, Landroid/content/res/Resources;

    .line 114
    .line 115
    sget-object v13, LRb/n;->d:Lz0/E1;

    .line 116
    .line 117
    invoke-interface {v10, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v14

    .line 121
    check-cast v14, Lbc/a;

    .line 122
    .line 123
    iget-wide v14, v14, Lbc/a;->j:J

    .line 124
    .line 125
    invoke-interface {v10, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v16

    .line 129
    move-object/from16 v3, v16

    .line 130
    .line 131
    check-cast v3, Lbc/a;

    .line 132
    .line 133
    move-object/from16 p0, v5

    .line 134
    .line 135
    iget-wide v4, v3, Lbc/a;->J:J

    .line 136
    .line 137
    invoke-interface {v10, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Lbc/a;

    .line 142
    .line 143
    move-object/from16 v18, v2

    .line 144
    .line 145
    iget-wide v1, v3, Lbc/a;->z:J

    .line 146
    .line 147
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isOnlyFavoriteFilterActive()Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    check-cast v6, Ljava/lang/Integer;

    .line 156
    .line 157
    const v13, 0x6ee31a04

    .line 158
    .line 159
    .line 160
    invoke-interface {v10, v13}, Lz0/n;->P(I)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v10, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    invoke-interface {v10, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v13

    .line 171
    or-int/2addr v6, v13

    .line 172
    invoke-interface {v10, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v13

    .line 176
    or-int/2addr v6, v13

    .line 177
    invoke-interface {v10, v9}, Lz0/n;->c(Z)Z

    .line 178
    .line 179
    .line 180
    move-result v13

    .line 181
    or-int/2addr v6, v13

    .line 182
    invoke-interface {v10, v11}, Lz0/n;->c(Z)Z

    .line 183
    .line 184
    .line 185
    move-result v13

    .line 186
    or-int/2addr v6, v13

    .line 187
    invoke-interface {v10, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v13

    .line 191
    or-int/2addr v6, v13

    .line 192
    invoke-interface {v10, v14, v15}, Lz0/n;->f(J)Z

    .line 193
    .line 194
    .line 195
    move-result v13

    .line 196
    or-int/2addr v6, v13

    .line 197
    invoke-interface {v10, v4, v5}, Lz0/n;->f(J)Z

    .line 198
    .line 199
    .line 200
    move-result v13

    .line 201
    or-int/2addr v6, v13

    .line 202
    invoke-interface {v10, v1, v2}, Lz0/n;->f(J)Z

    .line 203
    .line 204
    .line 205
    move-result v13

    .line 206
    or-int/2addr v6, v13

    .line 207
    invoke-interface {v10, v3}, Lz0/n;->c(Z)Z

    .line 208
    .line 209
    .line 210
    move-result v13

    .line 211
    or-int/2addr v6, v13

    .line 212
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v13

    .line 216
    move-object/from16 p2, v0

    .line 217
    .line 218
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 219
    .line 220
    move-wide/from16 v19, v1

    .line 221
    .line 222
    move-object/from16 v1, v18

    .line 223
    .line 224
    check-cast v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 225
    .line 226
    if-nez v6, :cond_3

    .line 227
    .line 228
    if-ne v13, v0, :cond_c

    .line 229
    .line 230
    :cond_3
    new-instance v6, Lcom/apple/android/music/library/fragments/g;

    .line 231
    .line 232
    const/4 v13, 0x0

    .line 233
    invoke-direct {v6, v13}, Lcom/apple/android/music/library/fragments/g;-><init>(I)V

    .line 234
    .line 235
    .line 236
    invoke-static {v6}, Lai/l;->b(Loi/a;)Lai/t;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    sget-object v13, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 241
    .line 242
    const-string v2, "getString(...)"

    .line 243
    .line 244
    if-ne v7, v13, :cond_4

    .line 245
    .line 246
    invoke-virtual {v6}, Lai/t;->getValue()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v7

    .line 250
    check-cast v7, Ljava/util/List;

    .line 251
    .line 252
    new-instance v21, LBa/C$d;

    .line 253
    .line 254
    const v13, 0x7f140784

    .line 255
    .line 256
    .line 257
    invoke-virtual {v12, v13}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v13

    .line 261
    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    move/from16 v28, v3

    .line 265
    .line 266
    new-instance v3, LBa/P;

    .line 267
    .line 268
    move-object/from16 v29, v6

    .line 269
    .line 270
    const/4 v6, 0x4

    .line 271
    invoke-direct {v3, v1, v6}, LBa/P;-><init>(Ljava/lang/Object;I)V

    .line 272
    .line 273
    .line 274
    move-object/from16 v22, v13

    .line 275
    .line 276
    const v23, 0x7f080855

    .line 277
    .line 278
    .line 279
    const/16 v27, 0xc

    .line 280
    .line 281
    const/16 v24, 0x0

    .line 282
    .line 283
    const/16 v25, 0x0

    .line 284
    .line 285
    move-object/from16 v26, v3

    .line 286
    .line 287
    invoke-direct/range {v21 .. v27}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 288
    .line 289
    .line 290
    move-object/from16 v3, v21

    .line 291
    .line 292
    invoke-interface {v7, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    goto :goto_2

    .line 296
    :cond_4
    move/from16 v28, v3

    .line 297
    .line 298
    move-object/from16 v29, v6

    .line 299
    .line 300
    :goto_2
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 301
    .line 302
    if-ne v8, v3, :cond_7

    .line 303
    .line 304
    invoke-virtual/range {v29 .. v29}, Lai/t;->getValue()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v3

    .line 308
    check-cast v3, Ljava/util/List;

    .line 309
    .line 310
    new-instance v21, LBa/C$d;

    .line 311
    .line 312
    if-eqz v9, :cond_5

    .line 313
    .line 314
    const v6, 0x7f140255

    .line 315
    .line 316
    .line 317
    invoke-virtual {v12, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v6

    .line 321
    :goto_3
    move-object/from16 v22, v6

    .line 322
    .line 323
    goto :goto_4

    .line 324
    :cond_5
    const v6, 0x7f140253

    .line 325
    .line 326
    .line 327
    invoke-virtual {v12, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v6

    .line 331
    goto :goto_3

    .line 332
    :goto_4
    invoke-static/range {v22 .. v22}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    if-eqz v9, :cond_6

    .line 336
    .line 337
    goto :goto_5

    .line 338
    :cond_6
    move-wide/from16 v14, v19

    .line 339
    .line 340
    :goto_5
    new-instance v6, LV0/y;

    .line 341
    .line 342
    invoke-direct {v6, v14, v15}, LV0/y;-><init>(J)V

    .line 343
    .line 344
    .line 345
    new-instance v7, LK/k1;

    .line 346
    .line 347
    const/4 v8, 0x3

    .line 348
    invoke-direct {v7, v1, v8}, LK/k1;-><init>(Ljava/lang/Object;I)V

    .line 349
    .line 350
    .line 351
    const/16 v25, 0x0

    .line 352
    .line 353
    const/16 v27, 0x8

    .line 354
    .line 355
    const v23, 0x7f0805e6

    .line 356
    .line 357
    .line 358
    move-object/from16 v24, v6

    .line 359
    .line 360
    move-object/from16 v26, v7

    .line 361
    .line 362
    invoke-direct/range {v21 .. v27}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 363
    .line 364
    .line 365
    move-object/from16 v6, v21

    .line 366
    .line 367
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    :cond_7
    if-eqz v11, :cond_a

    .line 371
    .line 372
    invoke-virtual/range {v29 .. v29}, Lai/t;->getValue()Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v3

    .line 376
    check-cast v3, Ljava/util/List;

    .line 377
    .line 378
    new-instance v19, LBa/C$d;

    .line 379
    .line 380
    const v6, 0x7f1405ea

    .line 381
    .line 382
    .line 383
    invoke-virtual {v12, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v6

    .line 387
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->resourceForFavoriteFilterStatus()I

    .line 391
    .line 392
    .line 393
    move-result v21

    .line 394
    if-eqz v28, :cond_8

    .line 395
    .line 396
    new-instance v2, LV0/y;

    .line 397
    .line 398
    invoke-direct {v2, v4, v5}, LV0/y;-><init>(J)V

    .line 399
    .line 400
    .line 401
    move-object/from16 v22, v2

    .line 402
    .line 403
    goto :goto_6

    .line 404
    :cond_8
    const/16 v22, 0x0

    .line 405
    .line 406
    :goto_6
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->N1()Z

    .line 407
    .line 408
    .line 409
    move-result v2

    .line 410
    if-eqz v2, :cond_9

    .line 411
    .line 412
    new-instance v2, LU5/N;

    .line 413
    .line 414
    const/4 v13, 0x4

    .line 415
    invoke-direct {v2, v1, v13}, LU5/N;-><init>(Ljava/lang/Object;I)V

    .line 416
    .line 417
    .line 418
    move-object/from16 v23, v2

    .line 419
    .line 420
    goto :goto_7

    .line 421
    :cond_9
    const/16 v23, 0x0

    .line 422
    .line 423
    :goto_7
    new-instance v2, LSa/e;

    .line 424
    .line 425
    const/4 v8, 0x3

    .line 426
    invoke-direct {v2, v8}, LSa/e;-><init>(I)V

    .line 427
    .line 428
    .line 429
    move-object/from16 v24, v2

    .line 430
    .line 431
    move-object/from16 v20, v6

    .line 432
    .line 433
    invoke-direct/range {v19 .. v24}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;)V

    .line 434
    .line 435
    .line 436
    move-object/from16 v2, v19

    .line 437
    .line 438
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    :cond_a
    invoke-virtual/range {v29 .. v29}, Lai/t;->isInitialized()Z

    .line 442
    .line 443
    .line 444
    move-result v2

    .line 445
    if-eqz v2, :cond_b

    .line 446
    .line 447
    invoke-virtual/range {v29 .. v29}, Lai/t;->getValue()Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v2

    .line 451
    check-cast v2, Ljava/util/List;

    .line 452
    .line 453
    move-object v13, v2

    .line 454
    goto :goto_8

    .line 455
    :cond_b
    const/4 v13, 0x0

    .line 456
    :goto_8
    invoke-interface {v10, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    :cond_c
    move-object v6, v13

    .line 460
    check-cast v6, Ljava/util/List;

    .line 461
    .line 462
    invoke-interface {v10}, Lz0/n;->J()V

    .line 463
    .line 464
    .line 465
    invoke-interface {v10}, Lz0/n;->J()V

    .line 466
    .line 467
    .line 468
    const v2, -0x7e48e8d5

    .line 469
    .line 470
    .line 471
    invoke-interface {v10, v2}, Lz0/n;->P(I)V

    .line 472
    .line 473
    .line 474
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/g0;->A1()Z

    .line 475
    .line 476
    .line 477
    move-result v1

    .line 478
    if-eqz v1, :cond_e

    .line 479
    .line 480
    const v1, -0x7e48e028

    .line 481
    .line 482
    .line 483
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 484
    .line 485
    .line 486
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v1

    .line 490
    if-ne v1, v0, :cond_d

    .line 491
    .line 492
    new-instance v1, LSa/n;

    .line 493
    .line 494
    const/4 v0, 0x2

    .line 495
    invoke-direct {v1, v0}, LSa/n;-><init>(I)V

    .line 496
    .line 497
    .line 498
    invoke-interface {v10, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 499
    .line 500
    .line 501
    :cond_d
    move-object v2, v1

    .line 502
    check-cast v2, Loi/a;

    .line 503
    .line 504
    invoke-interface {v10}, Lz0/n;->J()V

    .line 505
    .line 506
    .line 507
    move-object v7, v2

    .line 508
    goto :goto_9

    .line 509
    :cond_e
    const/4 v7, 0x0

    .line 510
    :goto_9
    invoke-interface {v10}, Lz0/n;->J()V

    .line 511
    .line 512
    .line 513
    const/16 v11, 0x6000

    .line 514
    .line 515
    const/16 v12, 0xc

    .line 516
    .line 517
    const/4 v8, 0x0

    .line 518
    const/4 v9, 0x0

    .line 519
    move-object/from16 v5, p0

    .line 520
    .line 521
    invoke-virtual/range {v5 .. v12}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 522
    .line 523
    .line 524
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 525
    .line 526
    return-object v0

    .line 527
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 528
    .line 529
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 530
    .line 531
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 532
    .line 533
    .line 534
    throw v0

    .line 535
    :pswitch_0
    move-object/from16 v18, v2

    .line 536
    .line 537
    move-object/from16 v23, p1

    .line 538
    .line 539
    check-cast v23, Lz0/n;

    .line 540
    .line 541
    move-object/from16 v0, p2

    .line 542
    .line 543
    check-cast v0, Ljava/lang/Number;

    .line 544
    .line 545
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 546
    .line 547
    .line 548
    move-result v0

    .line 549
    const/16 v16, 0x3

    .line 550
    .line 551
    and-int/lit8 v0, v0, 0x3

    .line 552
    .line 553
    const/4 v1, 0x2

    .line 554
    if-ne v0, v1, :cond_11

    .line 555
    .line 556
    invoke-interface/range {v23 .. v23}, Lz0/n;->j()Z

    .line 557
    .line 558
    .line 559
    move-result v0

    .line 560
    if-nez v0, :cond_10

    .line 561
    .line 562
    goto :goto_b

    .line 563
    :cond_10
    invoke-interface/range {v23 .. v23}, Lz0/n;->I()V

    .line 564
    .line 565
    .line 566
    goto :goto_c

    .line 567
    :cond_11
    :goto_b
    const/16 v25, 0x0

    .line 568
    .line 569
    const v26, 0x3fffe

    .line 570
    .line 571
    .line 572
    move-object/from16 v2, v18

    .line 573
    .line 574
    check-cast v2, Ljava/lang/String;

    .line 575
    .line 576
    const/4 v3, 0x0

    .line 577
    const-wide/16 v4, 0x0

    .line 578
    .line 579
    const-wide/16 v6, 0x0

    .line 580
    .line 581
    const/4 v8, 0x0

    .line 582
    const/4 v9, 0x0

    .line 583
    const/4 v10, 0x0

    .line 584
    const-wide/16 v11, 0x0

    .line 585
    .line 586
    const/4 v13, 0x0

    .line 587
    const/4 v14, 0x0

    .line 588
    const-wide/16 v15, 0x0

    .line 589
    .line 590
    const/16 v17, 0x0

    .line 591
    .line 592
    const/16 v18, 0x0

    .line 593
    .line 594
    const/16 v19, 0x0

    .line 595
    .line 596
    const/16 v20, 0x0

    .line 597
    .line 598
    const/16 v21, 0x0

    .line 599
    .line 600
    const/16 v22, 0x0

    .line 601
    .line 602
    const/16 v24, 0x0

    .line 603
    .line 604
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 605
    .line 606
    .line 607
    :goto_c
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 608
    .line 609
    return-object v0

    .line 610
    nop

    .line 611
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
