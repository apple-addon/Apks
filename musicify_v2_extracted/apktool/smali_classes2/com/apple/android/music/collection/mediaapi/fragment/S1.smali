.class public final Lcom/apple/android/music/collection/mediaapi/fragment/S1;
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
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/S1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x3

    .line 4
    move-object/from16 v8, p1

    .line 5
    .line 6
    check-cast v8, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    check-cast v3, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    and-int/2addr v3, v2

    .line 17
    const/4 v4, 0x2

    .line 18
    if-ne v3, v4, :cond_1

    .line 19
    .line 20
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v8}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_d

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 33
    .line 34
    move-object/from16 v3, p0

    .line 35
    .line 36
    iget-object v3, v3, Lcom/apple/android/music/collection/mediaapi/fragment/S1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 37
    .line 38
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getObservablePlaylist()Landroidx/lifecycle/H;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-static {v4, v8}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    const v5, 0x6837c767

    .line 51
    .line 52
    .line 53
    invoke-interface {v8, v5}, Lz0/n;->P(I)V

    .line 54
    .line 55
    .line 56
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    check-cast v5, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 61
    .line 62
    const/4 v6, 0x0

    .line 63
    if-eqz v5, :cond_2

    .line 64
    .line 65
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    move-object v5, v6

    .line 71
    :goto_1
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 72
    .line 73
    if-eqz v5, :cond_3

    .line 74
    .line 75
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-nez v5, :cond_5

    .line 80
    .line 81
    :cond_3
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 86
    .line 87
    if-eqz v4, :cond_4

    .line 88
    .line 89
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    move-object v4, v6

    .line 95
    :goto_2
    if-nez v4, :cond_5

    .line 96
    .line 97
    move-object v5, v6

    .line 98
    goto :goto_3

    .line 99
    :cond_5
    const v4, 0x6837dd34

    .line 100
    .line 101
    .line 102
    invoke-interface {v8, v4}, Lz0/n;->P(I)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v8, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    if-nez v4, :cond_6

    .line 114
    .line 115
    if-ne v5, v7, :cond_7

    .line 116
    .line 117
    :cond_6
    new-instance v5, LG5/f;

    .line 118
    .line 119
    const/4 v4, 0x6

    .line 120
    invoke-direct {v5, v3, v4}, LG5/f;-><init>(Ljava/lang/Object;I)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v8, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    :cond_7
    check-cast v5, Loi/a;

    .line 127
    .line 128
    invoke-interface {v8}, Lz0/n;->J()V

    .line 129
    .line 130
    .line 131
    :goto_3
    invoke-interface {v8}, Lz0/n;->J()V

    .line 132
    .line 133
    .line 134
    sget-object v4, LBa/C;->a:LBa/C;

    .line 135
    .line 136
    const v9, -0x4a535686

    .line 137
    .line 138
    .line 139
    invoke-interface {v8, v9}, Lz0/n;->P(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 143
    .line 144
    .line 145
    move-result-object v9

    .line 146
    invoke-virtual {v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getObservablePlaylist()Landroidx/lifecycle/H;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    invoke-static {v9, v8}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v10

    .line 158
    check-cast v10, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 159
    .line 160
    if-eqz v10, :cond_8

    .line 161
    .line 162
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 163
    .line 164
    .line 165
    move-result-object v10

    .line 166
    goto :goto_4

    .line 167
    :cond_8
    move-object v10, v6

    .line 168
    :goto_4
    instance-of v11, v10, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 169
    .line 170
    if-eqz v11, :cond_9

    .line 171
    .line 172
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_9
    move-object v10, v6

    .line 176
    :goto_5
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v11

    .line 180
    check-cast v11, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 181
    .line 182
    if-eqz v11, :cond_a

    .line 183
    .line 184
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    :cond_a
    if-eqz v10, :cond_b

    .line 188
    .line 189
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isOwner()Z

    .line 190
    .line 191
    .line 192
    :cond_b
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v11

    .line 196
    check-cast v11, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 197
    .line 198
    if-eqz v11, :cond_c

    .line 199
    .line 200
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/Playlist;->isCollaborated()Z

    .line 201
    .line 202
    .line 203
    :cond_c
    invoke-static {}, Lcom/apple/android/music/utils/i;->t()Z

    .line 204
    .line 205
    .line 206
    move-result v11

    .line 207
    if-eqz v11, :cond_f

    .line 208
    .line 209
    invoke-virtual {v3}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 210
    .line 211
    .line 212
    move-result-object v11

    .line 213
    const-string v12, "requireContext(...)"

    .line 214
    .line 215
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    invoke-static {v11}, Lcom/apple/android/music/utils/i;->y(Landroid/content/Context;)Z

    .line 219
    .line 220
    .line 221
    move-result v11

    .line 222
    if-nez v11, :cond_f

    .line 223
    .line 224
    if-eqz v10, :cond_d

    .line 225
    .line 226
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isOwner()Z

    .line 227
    .line 228
    .line 229
    move-result v11

    .line 230
    if-ne v11, v0, :cond_d

    .line 231
    .line 232
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    .line 233
    .line 234
    .line 235
    move-result v11

    .line 236
    if-nez v11, :cond_d

    .line 237
    .line 238
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmartGenius()Z

    .line 239
    .line 240
    .line 241
    move-result v10

    .line 242
    if-eqz v10, :cond_e

    .line 243
    .line 244
    :cond_d
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v10

    .line 248
    check-cast v10, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 249
    .line 250
    if-eqz v10, :cond_f

    .line 251
    .line 252
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/Playlist;->hasValidCollaboration()Z

    .line 253
    .line 254
    .line 255
    move-result v10

    .line 256
    if-ne v10, v0, :cond_f

    .line 257
    .line 258
    :cond_e
    move v10, v0

    .line 259
    goto :goto_6

    .line 260
    :cond_f
    move v10, v1

    .line 261
    :goto_6
    const v11, 0x53f5d741

    .line 262
    .line 263
    .line 264
    invoke-interface {v8, v11}, Lz0/n;->P(I)V

    .line 265
    .line 266
    .line 267
    if-eqz v10, :cond_13

    .line 268
    .line 269
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v11

    .line 273
    check-cast v11, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 274
    .line 275
    if-eqz v11, :cond_10

    .line 276
    .line 277
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v11

    .line 281
    goto :goto_7

    .line 282
    :cond_10
    move-object v11, v6

    .line 283
    :goto_7
    const v12, 0x53f5df35

    .line 284
    .line 285
    .line 286
    invoke-interface {v8, v12}, Lz0/n;->P(I)V

    .line 287
    .line 288
    .line 289
    invoke-interface {v8, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v12

    .line 293
    invoke-interface {v8, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v13

    .line 297
    or-int/2addr v12, v13

    .line 298
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v13

    .line 302
    if-nez v12, :cond_11

    .line 303
    .line 304
    if-ne v13, v7, :cond_12

    .line 305
    .line 306
    :cond_11
    new-instance v13, Lcom/apple/android/music/collection/mediaapi/fragment/J1;

    .line 307
    .line 308
    invoke-direct {v13, v3, v1, v9}, Lcom/apple/android/music/collection/mediaapi/fragment/J1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    invoke-interface {v8, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    :cond_12
    check-cast v13, Loi/l;

    .line 315
    .line 316
    invoke-interface {v8}, Lz0/n;->J()V

    .line 317
    .line 318
    .line 319
    invoke-static {v11, v13, v8}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 320
    .line 321
    .line 322
    :cond_13
    invoke-interface {v8}, Lz0/n;->J()V

    .line 323
    .line 324
    .line 325
    sget-object v11, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 326
    .line 327
    invoke-interface {v8, v11}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v11

    .line 331
    check-cast v11, Landroid/content/res/Resources;

    .line 332
    .line 333
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v12

    .line 337
    check-cast v12, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 338
    .line 339
    if-eqz v12, :cond_14

    .line 340
    .line 341
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v12

    .line 345
    goto :goto_8

    .line 346
    :cond_14
    move-object v12, v6

    .line 347
    :goto_8
    if-eqz v12, :cond_15

    .line 348
    .line 349
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 350
    .line 351
    .line 352
    move-result v12

    .line 353
    if-nez v12, :cond_16

    .line 354
    .line 355
    :cond_15
    move v1, v0

    .line 356
    :cond_16
    const v12, 0x53f61f4c

    .line 357
    .line 358
    .line 359
    invoke-interface {v8, v12}, Lz0/n;->P(I)V

    .line 360
    .line 361
    .line 362
    invoke-interface {v8, v10}, Lz0/n;->c(Z)Z

    .line 363
    .line 364
    .line 365
    move-result v12

    .line 366
    invoke-interface {v8, v1}, Lz0/n;->c(Z)Z

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    or-int/2addr v1, v12

    .line 371
    invoke-interface {v8, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v12

    .line 375
    or-int/2addr v1, v12

    .line 376
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v12

    .line 380
    if-nez v1, :cond_17

    .line 381
    .line 382
    if-ne v12, v7, :cond_20

    .line 383
    .line 384
    :cond_17
    new-instance v1, LF7/k;

    .line 385
    .line 386
    invoke-direct {v1, v2}, LF7/k;-><init>(I)V

    .line 387
    .line 388
    .line 389
    invoke-static {v1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    const-string v7, "getString(...)"

    .line 394
    .line 395
    if-eqz v10, :cond_1b

    .line 396
    .line 397
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v10

    .line 401
    check-cast v10, Ljava/util/List;

    .line 402
    .line 403
    new-instance v12, LBa/C$d;

    .line 404
    .line 405
    const v13, 0x7f140333

    .line 406
    .line 407
    .line 408
    invoke-virtual {v11, v13}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v13

    .line 412
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 416
    .line 417
    .line 418
    move-result-object v14

    .line 419
    invoke-virtual {v14}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getHasPendingInvitees()Z

    .line 420
    .line 421
    .line 422
    move-result v15

    .line 423
    if-eqz v15, :cond_18

    .line 424
    .line 425
    const v14, 0x7f080400

    .line 426
    .line 427
    .line 428
    goto :goto_9

    .line 429
    :cond_18
    invoke-virtual {v14}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 430
    .line 431
    .line 432
    move-result-object v14

    .line 433
    if-eqz v14, :cond_19

    .line 434
    .line 435
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Playlist;->isCollaborated()Z

    .line 436
    .line 437
    .line 438
    move-result v14

    .line 439
    if-nez v14, :cond_19

    .line 440
    .line 441
    const v14, 0x7f080401

    .line 442
    .line 443
    .line 444
    goto :goto_9

    .line 445
    :cond_19
    const v14, 0x7f0803ff

    .line 446
    .line 447
    .line 448
    :goto_9
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->O1()Z

    .line 449
    .line 450
    .line 451
    move-result v15

    .line 452
    if-eqz v15, :cond_1a

    .line 453
    .line 454
    new-instance v15, LU5/G;

    .line 455
    .line 456
    invoke-direct {v15, v3, v0}, LU5/G;-><init>(Ljava/lang/Object;I)V

    .line 457
    .line 458
    .line 459
    move-object/from16 v16, v15

    .line 460
    .line 461
    goto :goto_a

    .line 462
    :cond_1a
    move-object/from16 v16, v6

    .line 463
    .line 464
    :goto_a
    new-instance v0, LF7/m;

    .line 465
    .line 466
    const/4 v15, 0x5

    .line 467
    invoke-direct {v0, v3, v15}, LF7/m;-><init>(Ljava/lang/Object;I)V

    .line 468
    .line 469
    .line 470
    const/16 v18, 0x4

    .line 471
    .line 472
    const/4 v15, 0x0

    .line 473
    move-object/from16 v17, v0

    .line 474
    .line 475
    invoke-direct/range {v12 .. v18}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 476
    .line 477
    .line 478
    invoke-interface {v10, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    :cond_1b
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 486
    .line 487
    if-eqz v0, :cond_1c

    .line 488
    .line 489
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    goto :goto_b

    .line 494
    :cond_1c
    move-object v0, v6

    .line 495
    :goto_b
    if-eqz v0, :cond_1e

    .line 496
    .line 497
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 498
    .line 499
    .line 500
    move-result v0

    .line 501
    if-nez v0, :cond_1d

    .line 502
    .line 503
    goto :goto_c

    .line 504
    :cond_1d
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    move-result-object v0

    .line 508
    check-cast v0, Ljava/util/List;

    .line 509
    .line 510
    new-instance v12, LBa/C$d;

    .line 511
    .line 512
    const v9, 0x7f1409a4

    .line 513
    .line 514
    .line 515
    invoke-virtual {v11, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v13

    .line 519
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    new-instance v7, LF7/n;

    .line 523
    .line 524
    invoke-direct {v7, v3, v2}, LF7/n;-><init>(Ljava/lang/Object;I)V

    .line 525
    .line 526
    .line 527
    const v14, 0x7f0804d5

    .line 528
    .line 529
    .line 530
    const/16 v18, 0xc

    .line 531
    .line 532
    const/4 v15, 0x0

    .line 533
    const/16 v16, 0x0

    .line 534
    .line 535
    move-object/from16 v17, v7

    .line 536
    .line 537
    invoke-direct/range {v12 .. v18}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 538
    .line 539
    .line 540
    invoke-interface {v0, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    :cond_1e
    :goto_c
    invoke-virtual {v1}, Lai/t;->isInitialized()Z

    .line 544
    .line 545
    .line 546
    move-result v0

    .line 547
    if-eqz v0, :cond_1f

    .line 548
    .line 549
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    move-object v6, v0

    .line 554
    check-cast v6, Ljava/util/List;

    .line 555
    .line 556
    :cond_1f
    invoke-interface {v8, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 557
    .line 558
    .line 559
    move-object v12, v6

    .line 560
    :cond_20
    check-cast v12, Ljava/util/List;

    .line 561
    .line 562
    invoke-interface {v8}, Lz0/n;->J()V

    .line 563
    .line 564
    .line 565
    invoke-interface {v8}, Lz0/n;->J()V

    .line 566
    .line 567
    .line 568
    const/16 v9, 0x6000

    .line 569
    .line 570
    const/16 v10, 0xc

    .line 571
    .line 572
    const/4 v6, 0x0

    .line 573
    const/4 v7, 0x0

    .line 574
    move-object v3, v4

    .line 575
    move-object v4, v12

    .line 576
    invoke-virtual/range {v3 .. v10}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 577
    .line 578
    .line 579
    :goto_d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 580
    .line 581
    return-object v0
.end method
