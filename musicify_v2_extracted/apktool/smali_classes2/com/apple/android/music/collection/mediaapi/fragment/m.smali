.class public final Lcom/apple/android/music/collection/mediaapi/fragment/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/m;->a:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    const/4 v1, 0x0

    .line 2
    const/4 v2, 0x3

    .line 3
    const/4 v3, 0x2

    .line 4
    move-object/from16 v9, p1

    .line 5
    .line 6
    check-cast v9, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v4, p2

    .line 9
    .line 10
    check-cast v4, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    and-int/2addr v4, v2

    .line 17
    if-ne v4, v3, :cond_1

    .line 18
    .line 19
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-interface {v9}, Lz0/n;->I()V

    .line 27
    .line 28
    .line 29
    goto/16 :goto_e

    .line 30
    .line 31
    :cond_1
    :goto_0
    sget v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a0:I

    .line 32
    .line 33
    move-object/from16 v4, p0

    .line 34
    .line 35
    iget-object v4, v4, Lcom/apple/android/music/collection/mediaapi/fragment/m;->a:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 36
    .line 37
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getObservableAlbum()Landroidx/lifecycle/H;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-static {v5, v9}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const v6, -0x5cdda135

    .line 50
    .line 51
    .line 52
    invoke-interface {v9, v6}, Lz0/n;->P(I)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    check-cast v5, Lcom/apple/android/music/mediaapi/models/Album;

    .line 60
    .line 61
    if-eqz v5, :cond_2

    .line 62
    .line 63
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    const/4 v5, 0x0

    .line 69
    :goto_1
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 70
    .line 71
    if-eqz v5, :cond_6

    .line 72
    .line 73
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-nez v5, :cond_3

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    const v5, -0x5cdd91ee

    .line 81
    .line 82
    .line 83
    invoke-interface {v9, v5}, Lz0/n;->P(I)V

    .line 84
    .line 85
    .line 86
    invoke-interface {v9, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    if-nez v5, :cond_4

    .line 95
    .line 96
    if-ne v8, v7, :cond_5

    .line 97
    .line 98
    :cond_4
    new-instance v8, LBa/i;

    .line 99
    .line 100
    invoke-direct {v8, v4, v3}, LBa/i;-><init>(Ljava/lang/Object;I)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v9, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_5
    check-cast v8, Loi/a;

    .line 107
    .line 108
    invoke-interface {v9}, Lz0/n;->J()V

    .line 109
    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_6
    :goto_2
    const/4 v8, 0x0

    .line 113
    :goto_3
    invoke-interface {v9}, Lz0/n;->J()V

    .line 114
    .line 115
    .line 116
    sget-object v5, LBa/C;->a:LBa/C;

    .line 117
    .line 118
    const v10, 0x54037582

    .line 119
    .line 120
    .line 121
    invoke-interface {v9, v10}, Lz0/n;->P(I)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    invoke-virtual {v10}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getObservableAlbum()Landroidx/lifecycle/H;

    .line 129
    .line 130
    .line 131
    move-result-object v10

    .line 132
    invoke-static {v10, v9}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 133
    .line 134
    .line 135
    move-result-object v10

    .line 136
    sget-object v11, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 137
    .line 138
    invoke-interface {v9, v11}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v11

    .line 142
    check-cast v11, Landroid/content/Context;

    .line 143
    .line 144
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v12

    .line 148
    check-cast v12, Lcom/apple/android/music/mediaapi/models/Album;

    .line 149
    .line 150
    if-eqz v12, :cond_7

    .line 151
    .line 152
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 153
    .line 154
    .line 155
    move-result-object v12

    .line 156
    if-eqz v12, :cond_7

    .line 157
    .line 158
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getClassicalUrl()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v12

    .line 162
    goto :goto_4

    .line 163
    :cond_7
    const/4 v12, 0x0

    .line 164
    :goto_4
    iget-object v13, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->H:Lk7/e;

    .line 165
    .line 166
    if-eqz v13, :cond_19

    .line 167
    .line 168
    invoke-virtual {v13}, Lk7/e;->a()Z

    .line 169
    .line 170
    .line 171
    move-result v13

    .line 172
    if-eqz v13, :cond_8

    .line 173
    .line 174
    if-eqz v12, :cond_8

    .line 175
    .line 176
    const/4 v13, 0x1

    .line 177
    goto :goto_5

    .line 178
    :cond_8
    move v13, v1

    .line 179
    :goto_5
    sget-object v14, Lja/B;->a:Lja/B;

    .line 180
    .line 181
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 182
    .line 183
    .line 184
    move-result-object v14

    .line 185
    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 186
    .line 187
    const/16 p0, 0x0

    .line 188
    .line 189
    sget-object v6, Lja/B;->x:LO2/e$a;

    .line 190
    .line 191
    invoke-virtual {v14, v6, v15}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 192
    .line 193
    .line 194
    move-result-object v6

    .line 195
    const/16 v14, 0x30

    .line 196
    .line 197
    invoke-static {v6, v15, v9, v14}, Lq3/b;->b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 198
    .line 199
    .line 200
    sget-object v6, Lja/c;->a:Lja/c;

    .line 201
    .line 202
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    sget-object v14, Lja/c;->z:LO2/e$a;

    .line 210
    .line 211
    invoke-virtual {v6, v14, v15}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    invoke-static {}, Lja/c;->c()Z

    .line 216
    .line 217
    .line 218
    move-result v14

    .line 219
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 220
    .line 221
    .line 222
    move-result-object v14

    .line 223
    invoke-static {v6, v14, v9, v1}, Lq3/b;->b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    const v14, 0x3010382a

    .line 228
    .line 229
    .line 230
    invoke-interface {v9, v14}, Lz0/n;->P(I)V

    .line 231
    .line 232
    .line 233
    if-eqz v13, :cond_c

    .line 234
    .line 235
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v14

    .line 239
    check-cast v14, Lcom/apple/android/music/mediaapi/models/Album;

    .line 240
    .line 241
    if-eqz v14, :cond_9

    .line 242
    .line 243
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v14

    .line 247
    goto :goto_6

    .line 248
    :cond_9
    move-object/from16 v14, p0

    .line 249
    .line 250
    :goto_6
    const v15, 0x301044b8

    .line 251
    .line 252
    .line 253
    invoke-interface {v9, v15}, Lz0/n;->P(I)V

    .line 254
    .line 255
    .line 256
    invoke-interface {v9, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v15

    .line 260
    invoke-interface {v9, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v16

    .line 264
    or-int v15, v15, v16

    .line 265
    .line 266
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    if-nez v15, :cond_a

    .line 271
    .line 272
    if-ne v0, v7, :cond_b

    .line 273
    .line 274
    :cond_a
    new-instance v0, LO/b0;

    .line 275
    .line 276
    invoke-direct {v0, v4, v2, v6}, LO/b0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    invoke-interface {v9, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    :cond_b
    check-cast v0, Loi/l;

    .line 283
    .line 284
    invoke-interface {v9}, Lz0/n;->J()V

    .line 285
    .line 286
    .line 287
    invoke-static {v14, v0, v9}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 288
    .line 289
    .line 290
    :cond_c
    invoke-interface {v9}, Lz0/n;->J()V

    .line 291
    .line 292
    .line 293
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 294
    .line 295
    invoke-interface {v9, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    check-cast v0, Landroid/content/res/Resources;

    .line 300
    .line 301
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Album;

    .line 306
    .line 307
    if-eqz v2, :cond_d

    .line 308
    .line 309
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    goto :goto_7

    .line 314
    :cond_d
    move-object/from16 v2, p0

    .line 315
    .line 316
    :goto_7
    if-eqz v2, :cond_f

    .line 317
    .line 318
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    if-nez v2, :cond_e

    .line 323
    .line 324
    goto :goto_8

    .line 325
    :cond_e
    move v2, v1

    .line 326
    goto :goto_9

    .line 327
    :cond_f
    :goto_8
    const/4 v2, 0x1

    .line 328
    :goto_9
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v14

    .line 332
    check-cast v14, Ljava/lang/Boolean;

    .line 333
    .line 334
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 335
    .line 336
    .line 337
    move-result v14

    .line 338
    const v15, 0x3010ae51

    .line 339
    .line 340
    .line 341
    invoke-interface {v9, v15}, Lz0/n;->P(I)V

    .line 342
    .line 343
    .line 344
    invoke-interface {v9, v13}, Lz0/n;->c(Z)Z

    .line 345
    .line 346
    .line 347
    move-result v15

    .line 348
    invoke-interface {v9, v2}, Lz0/n;->c(Z)Z

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    or-int/2addr v2, v15

    .line 353
    invoke-interface {v9, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v15

    .line 357
    or-int/2addr v2, v15

    .line 358
    invoke-interface {v9, v14}, Lz0/n;->c(Z)Z

    .line 359
    .line 360
    .line 361
    move-result v14

    .line 362
    or-int/2addr v2, v14

    .line 363
    invoke-interface {v9, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result v14

    .line 367
    or-int/2addr v2, v14

    .line 368
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v14

    .line 372
    if-nez v2, :cond_10

    .line 373
    .line 374
    if-ne v14, v7, :cond_18

    .line 375
    .line 376
    :cond_10
    new-instance v2, LN5/U;

    .line 377
    .line 378
    invoke-direct {v2, v3}, LN5/U;-><init>(I)V

    .line 379
    .line 380
    .line 381
    invoke-static {v2}, Lai/l;->b(Loi/a;)Lai/t;

    .line 382
    .line 383
    .line 384
    move-result-object v2

    .line 385
    const-string v3, "getString(...)"

    .line 386
    .line 387
    if-eqz v13, :cond_14

    .line 388
    .line 389
    if-nez v12, :cond_12

    .line 390
    .line 391
    :cond_11
    move-object/from16 v6, p0

    .line 392
    .line 393
    goto/16 :goto_d

    .line 394
    .line 395
    :cond_12
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v7

    .line 399
    check-cast v7, Ljava/util/List;

    .line 400
    .line 401
    new-instance v17, LBa/C$d;

    .line 402
    .line 403
    const v13, 0x7f1407ab

    .line 404
    .line 405
    .line 406
    invoke-virtual {v0, v13}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v13

    .line 410
    invoke-static {v13, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 411
    .line 412
    .line 413
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v6

    .line 417
    check-cast v6, Ljava/lang/Boolean;

    .line 418
    .line 419
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 420
    .line 421
    .line 422
    move-result v6

    .line 423
    if-nez v6, :cond_13

    .line 424
    .line 425
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 426
    .line 427
    invoke-direct {v6, v4, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/g;-><init>(Ljava/lang/Object;I)V

    .line 428
    .line 429
    .line 430
    move-object/from16 v21, v6

    .line 431
    .line 432
    goto :goto_a

    .line 433
    :cond_13
    move-object/from16 v21, p0

    .line 434
    .line 435
    :goto_a
    new-instance v1, LSb/k5;

    .line 436
    .line 437
    const/4 v6, 0x1

    .line 438
    invoke-direct {v1, v4, v11, v12, v6}, LSb/k5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 439
    .line 440
    .line 441
    const/16 v20, 0x0

    .line 442
    .line 443
    const/16 v23, 0x4

    .line 444
    .line 445
    const v19, 0x7f0805e2

    .line 446
    .line 447
    .line 448
    move-object/from16 v22, v1

    .line 449
    .line 450
    move-object/from16 v18, v13

    .line 451
    .line 452
    invoke-direct/range {v17 .. v23}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 453
    .line 454
    .line 455
    move-object/from16 v1, v17

    .line 456
    .line 457
    invoke-interface {v7, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 458
    .line 459
    .line 460
    :cond_14
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v1

    .line 464
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 465
    .line 466
    if-eqz v1, :cond_15

    .line 467
    .line 468
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    goto :goto_b

    .line 473
    :cond_15
    move-object/from16 v1, p0

    .line 474
    .line 475
    :goto_b
    if-eqz v1, :cond_17

    .line 476
    .line 477
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 478
    .line 479
    .line 480
    move-result v1

    .line 481
    if-nez v1, :cond_16

    .line 482
    .line 483
    goto :goto_c

    .line 484
    :cond_16
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    check-cast v1, Ljava/util/List;

    .line 489
    .line 490
    new-instance v10, LBa/C$d;

    .line 491
    .line 492
    const v6, 0x7f1409a4

    .line 493
    .line 494
    .line 495
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v11

    .line 499
    invoke-static {v11, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    new-instance v15, LI/x0;

    .line 503
    .line 504
    const/4 v0, 0x4

    .line 505
    invoke-direct {v15, v4, v0}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 506
    .line 507
    .line 508
    const v12, 0x7f0804d5

    .line 509
    .line 510
    .line 511
    const/16 v16, 0xc

    .line 512
    .line 513
    const/4 v13, 0x0

    .line 514
    const/4 v14, 0x0

    .line 515
    invoke-direct/range {v10 .. v16}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 516
    .line 517
    .line 518
    invoke-interface {v1, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 519
    .line 520
    .line 521
    :cond_17
    :goto_c
    invoke-virtual {v2}, Lai/t;->isInitialized()Z

    .line 522
    .line 523
    .line 524
    move-result v0

    .line 525
    if-eqz v0, :cond_11

    .line 526
    .line 527
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    move-object v6, v0

    .line 532
    check-cast v6, Ljava/util/List;

    .line 533
    .line 534
    :goto_d
    invoke-interface {v9, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 535
    .line 536
    .line 537
    move-object v14, v6

    .line 538
    :cond_18
    check-cast v14, Ljava/util/List;

    .line 539
    .line 540
    invoke-interface {v9}, Lz0/n;->J()V

    .line 541
    .line 542
    .line 543
    invoke-interface {v9}, Lz0/n;->J()V

    .line 544
    .line 545
    .line 546
    const/16 v10, 0x6000

    .line 547
    .line 548
    const/16 v11, 0xc

    .line 549
    .line 550
    const/4 v7, 0x0

    .line 551
    move-object v6, v8

    .line 552
    const/4 v8, 0x0

    .line 553
    move-object v4, v5

    .line 554
    move-object v5, v14

    .line 555
    invoke-virtual/range {v4 .. v11}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 556
    .line 557
    .line 558
    :goto_e
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 559
    .line 560
    return-object v0

    .line 561
    :cond_19
    const/16 p0, 0x0

    .line 562
    .line 563
    const-string v0, "classicalHelper"

    .line 564
    .line 565
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    throw p0
.end method
