.class public Lcom/auraudio/music/tools/MenuListTool;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "MenuListTool"

.field static mInstance:Lcom/auraudio/music/tools/MenuListTool;


# instance fields
.field private listNeedRefresh:Z

.field private localNeedRefresh:Z

.field mLIst_OnlineSourceMenuString:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field mList_ListMenuString:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field mList_LocalMenuString:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/tools/MenuListTool;->localNeedRefresh:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/tools/MenuListTool;->listNeedRefresh:Z

    .line 8
    .line 9
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/MenuListTool;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/MenuListTool;->mInstance:Lcom/auraudio/music/tools/MenuListTool;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/MenuListTool;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/tools/MenuListTool;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/MenuListTool;->mInstance:Lcom/auraudio/music/tools/MenuListTool;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/MenuListTool;->mInstance:Lcom/auraudio/music/tools/MenuListTool;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public getFragmentList(Ljava/util/List;Landroid/view/View$OnClickListener;)Ljava/util/List;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/view/View$OnClickListener;",
            ")",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    if-ge v3, v4, :cond_16

    .line 15
    .line 16
    move-object/from16 v4, p1

    .line 17
    .line 18
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    check-cast v5, Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 25
    .line 26
    .line 27
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    const-string v7, "Artist_NoSong"

    .line 32
    .line 33
    const-string v8, "ALl_NoSong"

    .line 34
    .line 35
    const-string v9, "Alblum_NoSong"

    .line 36
    .line 37
    const-string v10, "Genre_NoSong"

    .line 38
    .line 39
    const-string v11, "AlbumArtist_NoSong"

    .line 40
    .line 41
    const/4 v12, 0x5

    .line 42
    const/4 v13, 0x4

    .line 43
    const/4 v14, 0x3

    .line 44
    const/4 v15, 0x2

    .line 45
    const/16 v16, -0x1

    .line 46
    .line 47
    sparse-switch v6, :sswitch_data_0

    .line 48
    .line 49
    .line 50
    goto/16 :goto_1

    .line 51
    .line 52
    :sswitch_0
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-nez v5, :cond_0

    .line 57
    .line 58
    goto/16 :goto_1

    .line 59
    .line 60
    :cond_0
    const/16 v16, 0x15

    .line 61
    .line 62
    goto/16 :goto_1

    .line 63
    .line 64
    :sswitch_1
    const-string v6, "Folder"

    .line 65
    .line 66
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    if-nez v5, :cond_1

    .line 71
    .line 72
    goto/16 :goto_1

    .line 73
    .line 74
    :cond_1
    const/16 v16, 0x14

    .line 75
    .line 76
    goto/16 :goto_1

    .line 77
    .line 78
    :sswitch_2
    const-string v6, "Artist"

    .line 79
    .line 80
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-nez v5, :cond_2

    .line 85
    .line 86
    goto/16 :goto_1

    .line 87
    .line 88
    :cond_2
    const/16 v16, 0x13

    .line 89
    .line 90
    goto/16 :goto_1

    .line 91
    .line 92
    :sswitch_3
    const-string v6, "Playlist"

    .line 93
    .line 94
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    if-nez v5, :cond_3

    .line 99
    .line 100
    goto/16 :goto_1

    .line 101
    .line 102
    :cond_3
    const/16 v16, 0x12

    .line 103
    .line 104
    goto/16 :goto_1

    .line 105
    .line 106
    :sswitch_4
    const-string v6, "Statistics"

    .line 107
    .line 108
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    if-nez v5, :cond_4

    .line 113
    .line 114
    goto/16 :goto_1

    .line 115
    .line 116
    :cond_4
    const/16 v16, 0x11

    .line 117
    .line 118
    goto/16 :goto_1

    .line 119
    .line 120
    :sswitch_5
    const-string v6, "SonyMall"

    .line 121
    .line 122
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    if-nez v5, :cond_5

    .line 127
    .line 128
    goto/16 :goto_1

    .line 129
    .line 130
    :cond_5
    const/16 v16, 0x10

    .line 131
    .line 132
    goto/16 :goto_1

    .line 133
    .line 134
    :sswitch_6
    const-string v6, "RecentAddFile"

    .line 135
    .line 136
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    if-nez v5, :cond_6

    .line 141
    .line 142
    goto/16 :goto_1

    .line 143
    .line 144
    :cond_6
    const/16 v16, 0xf

    .line 145
    .line 146
    goto/16 :goto_1

    .line 147
    .line 148
    :sswitch_7
    const-string v6, "PrivateCloud"

    .line 149
    .line 150
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    if-nez v5, :cond_7

    .line 155
    .line 156
    goto/16 :goto_1

    .line 157
    .line 158
    :cond_7
    const/16 v16, 0xe

    .line 159
    .line 160
    goto/16 :goto_1

    .line 161
    .line 162
    :sswitch_8
    const-string v6, "FavoriteList"

    .line 163
    .line 164
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    if-nez v5, :cond_8

    .line 169
    .line 170
    goto/16 :goto_1

    .line 171
    .line 172
    :cond_8
    const/16 v16, 0xd

    .line 173
    .line 174
    goto/16 :goto_1

    .line 175
    .line 176
    :sswitch_9
    const-string v6, "AlbumArtist"

    .line 177
    .line 178
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-nez v5, :cond_9

    .line 183
    .line 184
    goto/16 :goto_1

    .line 185
    .line 186
    :cond_9
    const/16 v16, 0xc

    .line 187
    .line 188
    goto/16 :goto_1

    .line 189
    .line 190
    :sswitch_a
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    if-nez v5, :cond_a

    .line 195
    .line 196
    goto/16 :goto_1

    .line 197
    .line 198
    :cond_a
    const/16 v16, 0xb

    .line 199
    .line 200
    goto/16 :goto_1

    .line 201
    .line 202
    :sswitch_b
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    if-nez v5, :cond_b

    .line 207
    .line 208
    goto/16 :goto_1

    .line 209
    .line 210
    :cond_b
    const/16 v16, 0xa

    .line 211
    .line 212
    goto/16 :goto_1

    .line 213
    .line 214
    :sswitch_c
    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v5

    .line 218
    if-nez v5, :cond_c

    .line 219
    .line 220
    goto/16 :goto_1

    .line 221
    .line 222
    :cond_c
    const/16 v16, 0x9

    .line 223
    .line 224
    goto/16 :goto_1

    .line 225
    .line 226
    :sswitch_d
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    if-nez v5, :cond_d

    .line 231
    .line 232
    goto/16 :goto_1

    .line 233
    .line 234
    :cond_d
    const/16 v16, 0x8

    .line 235
    .line 236
    goto/16 :goto_1

    .line 237
    .line 238
    :sswitch_e
    const-string v6, "Tidal"

    .line 239
    .line 240
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v5

    .line 244
    if-nez v5, :cond_e

    .line 245
    .line 246
    goto :goto_1

    .line 247
    :cond_e
    const/16 v16, 0x7

    .line 248
    .line 249
    goto :goto_1

    .line 250
    :sswitch_f
    const-string v6, "Qobuz"

    .line 251
    .line 252
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    if-nez v5, :cond_f

    .line 257
    .line 258
    goto :goto_1

    .line 259
    :cond_f
    const/16 v16, 0x6

    .line 260
    .line 261
    goto :goto_1

    .line 262
    :sswitch_10
    const-string v6, "Genre"

    .line 263
    .line 264
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    if-nez v5, :cond_10

    .line 269
    .line 270
    goto :goto_1

    .line 271
    :cond_10
    const/16 v16, 0x5

    .line 272
    .line 273
    goto :goto_1

    .line 274
    :sswitch_11
    const-string v6, "Album"

    .line 275
    .line 276
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v5

    .line 280
    if-nez v5, :cond_11

    .line 281
    .line 282
    goto :goto_1

    .line 283
    :cond_11
    const/16 v16, 0x4

    .line 284
    .line 285
    goto :goto_1

    .line 286
    :sswitch_12
    const-string v6, "Sony"

    .line 287
    .line 288
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result v5

    .line 292
    if-nez v5, :cond_12

    .line 293
    .line 294
    goto :goto_1

    .line 295
    :cond_12
    const/16 v16, 0x3

    .line 296
    .line 297
    goto :goto_1

    .line 298
    :sswitch_13
    const-string v6, "All"

    .line 299
    .line 300
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v5

    .line 304
    if-nez v5, :cond_13

    .line 305
    .line 306
    goto :goto_1

    .line 307
    :cond_13
    const/16 v16, 0x2

    .line 308
    .line 309
    goto :goto_1

    .line 310
    :sswitch_14
    const-string v6, "DingFan"

    .line 311
    .line 312
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v5

    .line 316
    if-nez v5, :cond_14

    .line 317
    .line 318
    goto :goto_1

    .line 319
    :cond_14
    const/16 v16, 0x1

    .line 320
    .line 321
    goto :goto_1

    .line 322
    :sswitch_15
    const-string v6, "RecentlyList"

    .line 323
    .line 324
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v5

    .line 328
    if-nez v5, :cond_15

    .line 329
    .line 330
    goto :goto_1

    .line 331
    :cond_15
    const/16 v16, 0x0

    .line 332
    .line 333
    :goto_1
    packed-switch v16, :pswitch_data_0

    .line 334
    .line 335
    .line 336
    goto/16 :goto_2

    .line 337
    .line 338
    :pswitch_0
    invoke-static {v7}, Lcom/auraudio/music/ui/fragment/T0;->x1(Ljava/lang/String;)Lcom/auraudio/music/ui/fragment/T0;

    .line 339
    .line 340
    .line 341
    move-result-object v5

    .line 342
    invoke-virtual {v5, v0}, Lcom/auraudio/music/ui/fragment/T0;->setOnClickScanButtonListener(Landroid/view/View$OnClickListener;)V

    .line 343
    .line 344
    .line 345
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    goto/16 :goto_2

    .line 349
    .line 350
    :pswitch_1
    new-instance v5, LM6/B0;

    .line 351
    .line 352
    invoke-direct {v5}, LM6/B0;-><init>()V

    .line 353
    .line 354
    .line 355
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    goto/16 :goto_2

    .line 359
    .line 360
    :pswitch_2
    new-instance v5, Lcom/auraudio/music/ui/fragment/H0;

    .line 361
    .line 362
    invoke-direct {v5}, Lcom/auraudio/music/ui/fragment/H0;-><init>()V

    .line 363
    .line 364
    .line 365
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    goto/16 :goto_2

    .line 369
    .line 370
    :pswitch_3
    new-instance v5, Lcom/auraudio/music/ui/fragment/Z0;

    .line 371
    .line 372
    invoke-direct {v5}, Lcom/auraudio/music/ui/fragment/Z0;-><init>()V

    .line 373
    .line 374
    .line 375
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    goto/16 :goto_2

    .line 379
    .line 380
    :pswitch_4
    new-instance v5, LM6/m2;

    .line 381
    .line 382
    invoke-direct {v5}, LM6/m2;-><init>()V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v5, v13}, LM6/l2;->o2(I)V

    .line 386
    .line 387
    .line 388
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    goto/16 :goto_2

    .line 392
    .line 393
    :pswitch_5
    new-instance v5, Lcom/auraudio/music/onlinesource/sonyhires/a;

    .line 394
    .line 395
    invoke-direct {v5}, Lcom/auraudio/music/onlinesource/sonyhires/a;-><init>()V

    .line 396
    .line 397
    .line 398
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    goto/16 :goto_2

    .line 402
    .line 403
    :pswitch_6
    new-instance v5, LM6/B1;

    .line 404
    .line 405
    invoke-direct {v5}, LM6/B1;-><init>()V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v5, v12}, LM6/l2;->o2(I)V

    .line 409
    .line 410
    .line 411
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    goto/16 :goto_2

    .line 415
    .line 416
    :pswitch_7
    new-instance v5, LM6/w1;

    .line 417
    .line 418
    invoke-direct {v5}, LM6/w1;-><init>()V

    .line 419
    .line 420
    .line 421
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    goto/16 :goto_2

    .line 425
    .line 426
    :pswitch_8
    new-instance v5, LM6/x0;

    .line 427
    .line 428
    invoke-direct {v5}, LM6/x0;-><init>()V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v5, v15}, LM6/l2;->o2(I)V

    .line 432
    .line 433
    .line 434
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    goto/16 :goto_2

    .line 438
    .line 439
    :pswitch_9
    new-instance v5, Lcom/auraudio/music/ui/fragment/M;

    .line 440
    .line 441
    invoke-direct {v5}, Lcom/auraudio/music/ui/fragment/M;-><init>()V

    .line 442
    .line 443
    .line 444
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    goto/16 :goto_2

    .line 448
    .line 449
    :pswitch_a
    invoke-static {v8}, Lcom/auraudio/music/ui/fragment/T0;->x1(Ljava/lang/String;)Lcom/auraudio/music/ui/fragment/T0;

    .line 450
    .line 451
    .line 452
    move-result-object v5

    .line 453
    invoke-virtual {v5, v0}, Lcom/auraudio/music/ui/fragment/T0;->setOnClickScanButtonListener(Landroid/view/View$OnClickListener;)V

    .line 454
    .line 455
    .line 456
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    goto/16 :goto_2

    .line 460
    .line 461
    :pswitch_b
    invoke-static {v9}, Lcom/auraudio/music/ui/fragment/T0;->x1(Ljava/lang/String;)Lcom/auraudio/music/ui/fragment/T0;

    .line 462
    .line 463
    .line 464
    move-result-object v5

    .line 465
    invoke-virtual {v5, v0}, Lcom/auraudio/music/ui/fragment/T0;->setOnClickScanButtonListener(Landroid/view/View$OnClickListener;)V

    .line 466
    .line 467
    .line 468
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    goto :goto_2

    .line 472
    :pswitch_c
    invoke-static {v10}, Lcom/auraudio/music/ui/fragment/T0;->x1(Ljava/lang/String;)Lcom/auraudio/music/ui/fragment/T0;

    .line 473
    .line 474
    .line 475
    move-result-object v5

    .line 476
    invoke-virtual {v5, v0}, Lcom/auraudio/music/ui/fragment/T0;->setOnClickScanButtonListener(Landroid/view/View$OnClickListener;)V

    .line 477
    .line 478
    .line 479
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    goto :goto_2

    .line 483
    :pswitch_d
    invoke-static {v11}, Lcom/auraudio/music/ui/fragment/T0;->x1(Ljava/lang/String;)Lcom/auraudio/music/ui/fragment/T0;

    .line 484
    .line 485
    .line 486
    move-result-object v5

    .line 487
    invoke-virtual {v5, v0}, Lcom/auraudio/music/ui/fragment/T0;->setOnClickScanButtonListener(Landroid/view/View$OnClickListener;)V

    .line 488
    .line 489
    .line 490
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    goto :goto_2

    .line 494
    :pswitch_e
    new-instance v5, Lm6/s;

    .line 495
    .line 496
    invoke-direct {v5}, Lm6/s;-><init>()V

    .line 497
    .line 498
    .line 499
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 500
    .line 501
    .line 502
    goto :goto_2

    .line 503
    :pswitch_f
    new-instance v5, Le6/p;

    .line 504
    .line 505
    invoke-direct {v5}, Le6/p;-><init>()V

    .line 506
    .line 507
    .line 508
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    goto :goto_2

    .line 512
    :pswitch_10
    new-instance v5, Lcom/auraudio/music/ui/fragment/P1;

    .line 513
    .line 514
    invoke-direct {v5}, Lcom/auraudio/music/ui/fragment/P1;-><init>()V

    .line 515
    .line 516
    .line 517
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 518
    .line 519
    .line 520
    goto :goto_2

    .line 521
    :pswitch_11
    new-instance v5, Lcom/auraudio/music/ui/fragment/S;

    .line 522
    .line 523
    invoke-direct {v5}, Lcom/auraudio/music/ui/fragment/S;-><init>()V

    .line 524
    .line 525
    .line 526
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    goto :goto_2

    .line 530
    :pswitch_12
    new-instance v5, Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 531
    .line 532
    invoke-direct {v5}, Lcom/auraudio/music/onlinesource/sonyhires/b;-><init>()V

    .line 533
    .line 534
    .line 535
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 536
    .line 537
    .line 538
    goto :goto_2

    .line 539
    :pswitch_13
    new-instance v5, Lcom/auraudio/music/ui/fragment/E0;

    .line 540
    .line 541
    invoke-direct {v5}, Lcom/auraudio/music/ui/fragment/E0;-><init>()V

    .line 542
    .line 543
    .line 544
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 545
    .line 546
    .line 547
    goto :goto_2

    .line 548
    :pswitch_14
    new-instance v5, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 549
    .line 550
    invoke-direct {v5}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;-><init>()V

    .line 551
    .line 552
    .line 553
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 554
    .line 555
    .line 556
    goto :goto_2

    .line 557
    :pswitch_15
    new-instance v5, LM6/C1;

    .line 558
    .line 559
    invoke-direct {v5}, LM6/C1;-><init>()V

    .line 560
    .line 561
    .line 562
    invoke-virtual {v5, v14}, LM6/l2;->o2(I)V

    .line 563
    .line 564
    .line 565
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 566
    .line 567
    .line 568
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 569
    .line 570
    goto/16 :goto_0

    .line 571
    .line 572
    :cond_16
    return-object v1

    .line 573
    :sswitch_data_0
    .sparse-switch
        -0x794b31fa -> :sswitch_15
        -0x396d6aeb -> :sswitch_14
        0x10181 -> :sswitch_13
        0x276947 -> :sswitch_12
        0x3c68e4f -> :sswitch_11
        0x4181963 -> :sswitch_10
        0x4a96389 -> :sswitch_f
        0x4d0f4da -> :sswitch_e
        0x6f5e47f -> :sswitch_d
        0x72bb8f2 -> :sswitch_c
        0x7b2ffe8 -> :sswitch_b
        0xac332f4 -> :sswitch_a
        0x14982276 -> :sswitch_9
        0x291b147a -> :sswitch_8
        0x43e71692 -> :sswitch_7
        0x4aa55ec2 -> :sswitch_6
        0x6057e7fb -> :sswitch_5
        0x712e8d43 -> :sswitch_4
        0x73e0e5f2 -> :sswitch_3
        0x7567cb67 -> :sswitch_2
        0x7dc2088e -> :sswitch_1
        0x7fb47a6e -> :sswitch_0
    .end sparse-switch

    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public getListMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/tools/MenuListTool$2;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/MenuListTool$2;-><init>(Lcom/auraudio/music/tools/MenuListTool;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getListMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public getLocalAudioMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/tools/MenuListTool$1;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/MenuListTool$1;-><init>(Lcom/auraudio/music/tools/MenuListTool;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getLocalAudioMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public getOnlineSourceMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/tools/MenuListTool$3;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/MenuListTool$3;-><init>(Lcom/auraudio/music/tools/MenuListTool;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getOnlineSourceMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public integerList2StringList(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 12
    .line 13
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/lang/Integer;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    sparse-switch v2, :sswitch_data_0

    .line 24
    .line 25
    .line 26
    goto/16 :goto_1

    .line 27
    .line 28
    :sswitch_0
    const-string v2, "Tidal"

    .line 29
    .line 30
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto/16 :goto_1

    .line 34
    .line 35
    :sswitch_1
    const-string v2, "Genre"

    .line 36
    .line 37
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :sswitch_2
    const-string v2, "Sony"

    .line 43
    .line 44
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto/16 :goto_1

    .line 48
    .line 49
    :sswitch_3
    const-string v2, "SonyMall"

    .line 50
    .line 51
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto/16 :goto_1

    .line 55
    .line 56
    :sswitch_4
    const-string v2, "Playlist"

    .line 57
    .line 58
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    goto/16 :goto_1

    .line 62
    .line 63
    :sswitch_5
    const-string v2, "All"

    .line 64
    .line 65
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :sswitch_6
    const-string v2, "RecentlyList"

    .line 70
    .line 71
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :sswitch_7
    const-string v2, "RecentAddFile"

    .line 76
    .line 77
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :sswitch_8
    const-string v2, "Qobuz"

    .line 82
    .line 83
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :sswitch_9
    const-string v2, "PrivateCloud"

    .line 88
    .line 89
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :sswitch_a
    const-string v2, "FavoriteList"

    .line 94
    .line 95
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :sswitch_b
    const-string v2, "Lan"

    .line 100
    .line 101
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :sswitch_c
    const-string v2, "DingFan"

    .line 106
    .line 107
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :sswitch_d
    const-string v2, "Folder"

    .line 112
    .line 113
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :sswitch_e
    const-string v2, "Dropbox"

    .line 118
    .line 119
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :sswitch_f
    const-string v2, "DLNA"

    .line 124
    .line 125
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :sswitch_10
    const-string v2, "Artist"

    .line 130
    .line 131
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :sswitch_11
    const-string v2, "AlbumArtist"

    .line 136
    .line 137
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :sswitch_12
    const-string v2, "Album"

    .line 142
    .line 143
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :sswitch_13
    const-string v2, "Statistics"

    .line 148
    .line 149
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :sswitch_14
    const-string v2, "Baidu"

    .line 154
    .line 155
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 159
    .line 160
    goto/16 :goto_0

    .line 161
    .line 162
    :cond_0
    return-object v0

    .line 163
    :sswitch_data_0
    .sparse-switch
        0x7f130000 -> :sswitch_14
        0x7f130003 -> :sswitch_13
        0x7f130065 -> :sswitch_12
        0x7f130068 -> :sswitch_11
        0x7f130091 -> :sswitch_10
        0x7f130203 -> :sswitch_f
        0x7f13022d -> :sswitch_e
        0x7f1302d1 -> :sswitch_d
        0x7f130315 -> :sswitch_c
        0x7f130349 -> :sswitch_b
        0x7f130448 -> :sswitch_a
        0x7f130553 -> :sswitch_9
        0x7f130559 -> :sswitch_8
        0x7f13056c -> :sswitch_7
        0x7f13056f -> :sswitch_6
        0x7f130628 -> :sswitch_5
        0x7f130633 -> :sswitch_4
        0x7f130643 -> :sswitch_3
        0x7f13064a -> :sswitch_2
        0x7f130692 -> :sswitch_1
        0x7f1306ce -> :sswitch_0
    .end sparse-switch
.end method

.method public isListNeedRefresh()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/MenuListTool;->listNeedRefresh:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lcom/auraudio/music/tools/MenuListTool;->listNeedRefresh:Z

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    return v1
.end method

.method public isLocalNeedRefresh()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/MenuListTool;->localNeedRefresh:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lcom/auraudio/music/tools/MenuListTool;->localNeedRefresh:Z

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    return v1
.end method

.method public saveListMenuStringList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->saveListMenuList(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public saveListMenuStringListForIntegerList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/MenuListTool;->integerList2StringList(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->saveListMenuList(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lcom/auraudio/music/tools/MenuListTool;->listNeedRefresh:Z

    .line 14
    .line 15
    return-void
.end method

.method public saveLocalMenuStringList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->saveLocalAudioMenuList(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public saveLocalMenuStringListForIntegerList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/MenuListTool;->integerList2StringList(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->saveLocalAudioMenuList(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lcom/auraudio/music/tools/MenuListTool;->localNeedRefresh:Z

    .line 14
    .line 15
    return-void
.end method

.method public saveOnlineSrouceMenuStringList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->saveOnlieSrouceMenuList(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public saveOnlineSrouceMenuStringListForIntegerList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/MenuListTool;->integerList2StringList(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->saveOnlieSrouceMenuList(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public stringList2BooleanList(Ljava/util/List;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-ge v2, v3, :cond_14

    .line 13
    .line 14
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    const/4 v5, -0x1

    .line 28
    sparse-switch v4, :sswitch_data_0

    .line 29
    .line 30
    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :sswitch_0
    const-string v4, "Artist_NoSong"

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    goto/16 :goto_1

    .line 42
    .line 43
    :cond_0
    const/16 v5, 0x13

    .line 44
    .line 45
    goto/16 :goto_1

    .line 46
    .line 47
    :sswitch_1
    const-string v4, "Folder"

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_1

    .line 54
    .line 55
    goto/16 :goto_1

    .line 56
    .line 57
    :cond_1
    const/16 v5, 0x12

    .line 58
    .line 59
    goto/16 :goto_1

    .line 60
    .line 61
    :sswitch_2
    const-string v4, "Artist"

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-nez v3, :cond_2

    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :cond_2
    const/16 v5, 0x11

    .line 72
    .line 73
    goto/16 :goto_1

    .line 74
    .line 75
    :sswitch_3
    const-string v4, "Playlist"

    .line 76
    .line 77
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-nez v3, :cond_3

    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :cond_3
    const/16 v5, 0x10

    .line 86
    .line 87
    goto/16 :goto_1

    .line 88
    .line 89
    :sswitch_4
    const-string v4, "RecentAddFile"

    .line 90
    .line 91
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-nez v3, :cond_4

    .line 96
    .line 97
    goto/16 :goto_1

    .line 98
    .line 99
    :cond_4
    const/16 v5, 0xf

    .line 100
    .line 101
    goto/16 :goto_1

    .line 102
    .line 103
    :sswitch_5
    const-string v4, "PrivateCloud"

    .line 104
    .line 105
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-nez v3, :cond_5

    .line 110
    .line 111
    goto/16 :goto_1

    .line 112
    .line 113
    :cond_5
    const/16 v5, 0xe

    .line 114
    .line 115
    goto/16 :goto_1

    .line 116
    .line 117
    :sswitch_6
    const-string v4, "FavoriteList"

    .line 118
    .line 119
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    if-nez v3, :cond_6

    .line 124
    .line 125
    goto/16 :goto_1

    .line 126
    .line 127
    :cond_6
    const/16 v5, 0xd

    .line 128
    .line 129
    goto/16 :goto_1

    .line 130
    .line 131
    :sswitch_7
    const-string v4, "AlbumArtist"

    .line 132
    .line 133
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-nez v3, :cond_7

    .line 138
    .line 139
    goto/16 :goto_1

    .line 140
    .line 141
    :cond_7
    const/16 v5, 0xc

    .line 142
    .line 143
    goto/16 :goto_1

    .line 144
    .line 145
    :sswitch_8
    const-string v4, "ALl_NoSong"

    .line 146
    .line 147
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    if-nez v3, :cond_8

    .line 152
    .line 153
    goto/16 :goto_1

    .line 154
    .line 155
    :cond_8
    const/16 v5, 0xb

    .line 156
    .line 157
    goto/16 :goto_1

    .line 158
    .line 159
    :sswitch_9
    const-string v4, "Alblum_NoSong"

    .line 160
    .line 161
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    if-nez v3, :cond_9

    .line 166
    .line 167
    goto/16 :goto_1

    .line 168
    .line 169
    :cond_9
    const/16 v5, 0xa

    .line 170
    .line 171
    goto/16 :goto_1

    .line 172
    .line 173
    :sswitch_a
    const-string v4, "Genre_NoSong"

    .line 174
    .line 175
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    if-nez v3, :cond_a

    .line 180
    .line 181
    goto/16 :goto_1

    .line 182
    .line 183
    :cond_a
    const/16 v5, 0x9

    .line 184
    .line 185
    goto/16 :goto_1

    .line 186
    .line 187
    :sswitch_b
    const-string v4, "AlbumArtist_NoSong"

    .line 188
    .line 189
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-nez v3, :cond_b

    .line 194
    .line 195
    goto/16 :goto_1

    .line 196
    .line 197
    :cond_b
    const/16 v5, 0x8

    .line 198
    .line 199
    goto/16 :goto_1

    .line 200
    .line 201
    :sswitch_c
    const-string v4, "Genre"

    .line 202
    .line 203
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v3

    .line 207
    if-nez v3, :cond_c

    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_c
    const/4 v5, 0x7

    .line 211
    goto :goto_1

    .line 212
    :sswitch_d
    const-string v4, "Baidu"

    .line 213
    .line 214
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    if-nez v3, :cond_d

    .line 219
    .line 220
    goto :goto_1

    .line 221
    :cond_d
    const/4 v5, 0x6

    .line 222
    goto :goto_1

    .line 223
    :sswitch_e
    const-string v4, "Album"

    .line 224
    .line 225
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v3

    .line 229
    if-nez v3, :cond_e

    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_e
    const/4 v5, 0x5

    .line 233
    goto :goto_1

    .line 234
    :sswitch_f
    const-string v4, "DLNA"

    .line 235
    .line 236
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    if-nez v3, :cond_f

    .line 241
    .line 242
    goto :goto_1

    .line 243
    :cond_f
    const/4 v5, 0x4

    .line 244
    goto :goto_1

    .line 245
    :sswitch_10
    const-string v4, "Lan"

    .line 246
    .line 247
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v3

    .line 251
    if-nez v3, :cond_10

    .line 252
    .line 253
    goto :goto_1

    .line 254
    :cond_10
    const/4 v5, 0x3

    .line 255
    goto :goto_1

    .line 256
    :sswitch_11
    const-string v4, "All"

    .line 257
    .line 258
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    if-nez v3, :cond_11

    .line 263
    .line 264
    goto :goto_1

    .line 265
    :cond_11
    const/4 v5, 0x2

    .line 266
    goto :goto_1

    .line 267
    :sswitch_12
    const-string v4, "Dropbox"

    .line 268
    .line 269
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v3

    .line 273
    if-nez v3, :cond_12

    .line 274
    .line 275
    goto :goto_1

    .line 276
    :cond_12
    const/4 v5, 0x1

    .line 277
    goto :goto_1

    .line 278
    :sswitch_13
    const-string v4, "RecentlyList"

    .line 279
    .line 280
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v3

    .line 284
    if-nez v3, :cond_13

    .line 285
    .line 286
    goto :goto_1

    .line 287
    :cond_13
    const/4 v5, 0x0

    .line 288
    :goto_1
    packed-switch v5, :pswitch_data_0

    .line 289
    .line 290
    .line 291
    goto :goto_2

    .line 292
    :pswitch_0
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 293
    .line 294
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    goto :goto_2

    .line 298
    :pswitch_1
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 299
    .line 300
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 304
    .line 305
    goto/16 :goto_0

    .line 306
    .line 307
    :cond_14
    return-object v0

    .line 308
    nop

    .line 309
    :sswitch_data_0
    .sparse-switch
        -0x794b31fa -> :sswitch_13
        -0x29ff33a4 -> :sswitch_12
        0x10181 -> :sswitch_11
        0x12979 -> :sswitch_10
        0x20103b -> :sswitch_f
        0x3c68e4f -> :sswitch_e
        0x3cfbdfb -> :sswitch_d
        0x4181963 -> :sswitch_c
        0x6f5e47f -> :sswitch_b
        0x72bb8f2 -> :sswitch_a
        0x7b2ffe8 -> :sswitch_9
        0xac332f4 -> :sswitch_8
        0x14982276 -> :sswitch_7
        0x291b147a -> :sswitch_6
        0x43e71692 -> :sswitch_5
        0x4aa55ec2 -> :sswitch_4
        0x73e0e5f2 -> :sswitch_3
        0x7567cb67 -> :sswitch_2
        0x7dc2088e -> :sswitch_1
        0x7fb47a6e -> :sswitch_0
    .end sparse-switch

    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public stringList2IntegerList(Ljava/util/List;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-ge v2, v3, :cond_1a

    .line 13
    .line 14
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    const/4 v5, -0x1

    .line 28
    sparse-switch v4, :sswitch_data_0

    .line 29
    .line 30
    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :sswitch_0
    const-string v4, "Artist_NoSong"

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    goto/16 :goto_1

    .line 42
    .line 43
    :cond_0
    const/16 v5, 0x19

    .line 44
    .line 45
    goto/16 :goto_1

    .line 46
    .line 47
    :sswitch_1
    const-string v4, "Folder"

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_1

    .line 54
    .line 55
    goto/16 :goto_1

    .line 56
    .line 57
    :cond_1
    const/16 v5, 0x18

    .line 58
    .line 59
    goto/16 :goto_1

    .line 60
    .line 61
    :sswitch_2
    const-string v4, "Artist"

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-nez v3, :cond_2

    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :cond_2
    const/16 v5, 0x17

    .line 72
    .line 73
    goto/16 :goto_1

    .line 74
    .line 75
    :sswitch_3
    const-string v4, "Playlist"

    .line 76
    .line 77
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-nez v3, :cond_3

    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :cond_3
    const/16 v5, 0x16

    .line 86
    .line 87
    goto/16 :goto_1

    .line 88
    .line 89
    :sswitch_4
    const-string v4, "Statistics"

    .line 90
    .line 91
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-nez v3, :cond_4

    .line 96
    .line 97
    goto/16 :goto_1

    .line 98
    .line 99
    :cond_4
    const/16 v5, 0x15

    .line 100
    .line 101
    goto/16 :goto_1

    .line 102
    .line 103
    :sswitch_5
    const-string v4, "SonyMall"

    .line 104
    .line 105
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-nez v3, :cond_5

    .line 110
    .line 111
    goto/16 :goto_1

    .line 112
    .line 113
    :cond_5
    const/16 v5, 0x14

    .line 114
    .line 115
    goto/16 :goto_1

    .line 116
    .line 117
    :sswitch_6
    const-string v4, "RecentAddFile"

    .line 118
    .line 119
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    if-nez v3, :cond_6

    .line 124
    .line 125
    goto/16 :goto_1

    .line 126
    .line 127
    :cond_6
    const/16 v5, 0x13

    .line 128
    .line 129
    goto/16 :goto_1

    .line 130
    .line 131
    :sswitch_7
    const-string v4, "PrivateCloud"

    .line 132
    .line 133
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-nez v3, :cond_7

    .line 138
    .line 139
    goto/16 :goto_1

    .line 140
    .line 141
    :cond_7
    const/16 v5, 0x12

    .line 142
    .line 143
    goto/16 :goto_1

    .line 144
    .line 145
    :sswitch_8
    const-string v4, "FavoriteList"

    .line 146
    .line 147
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    if-nez v3, :cond_8

    .line 152
    .line 153
    goto/16 :goto_1

    .line 154
    .line 155
    :cond_8
    const/16 v5, 0x11

    .line 156
    .line 157
    goto/16 :goto_1

    .line 158
    .line 159
    :sswitch_9
    const-string v4, "AlbumArtist"

    .line 160
    .line 161
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    if-nez v3, :cond_9

    .line 166
    .line 167
    goto/16 :goto_1

    .line 168
    .line 169
    :cond_9
    const/16 v5, 0x10

    .line 170
    .line 171
    goto/16 :goto_1

    .line 172
    .line 173
    :sswitch_a
    const-string v4, "ALl_NoSong"

    .line 174
    .line 175
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    if-nez v3, :cond_a

    .line 180
    .line 181
    goto/16 :goto_1

    .line 182
    .line 183
    :cond_a
    const/16 v5, 0xf

    .line 184
    .line 185
    goto/16 :goto_1

    .line 186
    .line 187
    :sswitch_b
    const-string v4, "Alblum_NoSong"

    .line 188
    .line 189
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-nez v3, :cond_b

    .line 194
    .line 195
    goto/16 :goto_1

    .line 196
    .line 197
    :cond_b
    const/16 v5, 0xe

    .line 198
    .line 199
    goto/16 :goto_1

    .line 200
    .line 201
    :sswitch_c
    const-string v4, "Genre_NoSong"

    .line 202
    .line 203
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v3

    .line 207
    if-nez v3, :cond_c

    .line 208
    .line 209
    goto/16 :goto_1

    .line 210
    .line 211
    :cond_c
    const/16 v5, 0xd

    .line 212
    .line 213
    goto/16 :goto_1

    .line 214
    .line 215
    :sswitch_d
    const-string v4, "AlbumArtist_NoSong"

    .line 216
    .line 217
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v3

    .line 221
    if-nez v3, :cond_d

    .line 222
    .line 223
    goto/16 :goto_1

    .line 224
    .line 225
    :cond_d
    const/16 v5, 0xc

    .line 226
    .line 227
    goto/16 :goto_1

    .line 228
    .line 229
    :sswitch_e
    const-string v4, "Tidal"

    .line 230
    .line 231
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v3

    .line 235
    if-nez v3, :cond_e

    .line 236
    .line 237
    goto/16 :goto_1

    .line 238
    .line 239
    :cond_e
    const/16 v5, 0xb

    .line 240
    .line 241
    goto/16 :goto_1

    .line 242
    .line 243
    :sswitch_f
    const-string v4, "Qobuz"

    .line 244
    .line 245
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    if-nez v3, :cond_f

    .line 250
    .line 251
    goto/16 :goto_1

    .line 252
    .line 253
    :cond_f
    const/16 v5, 0xa

    .line 254
    .line 255
    goto/16 :goto_1

    .line 256
    .line 257
    :sswitch_10
    const-string v4, "Genre"

    .line 258
    .line 259
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v3

    .line 263
    if-nez v3, :cond_10

    .line 264
    .line 265
    goto/16 :goto_1

    .line 266
    .line 267
    :cond_10
    const/16 v5, 0x9

    .line 268
    .line 269
    goto/16 :goto_1

    .line 270
    .line 271
    :sswitch_11
    const-string v4, "Baidu"

    .line 272
    .line 273
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v3

    .line 277
    if-nez v3, :cond_11

    .line 278
    .line 279
    goto/16 :goto_1

    .line 280
    .line 281
    :cond_11
    const/16 v5, 0x8

    .line 282
    .line 283
    goto/16 :goto_1

    .line 284
    .line 285
    :sswitch_12
    const-string v4, "Album"

    .line 286
    .line 287
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v3

    .line 291
    if-nez v3, :cond_12

    .line 292
    .line 293
    goto :goto_1

    .line 294
    :cond_12
    const/4 v5, 0x7

    .line 295
    goto :goto_1

    .line 296
    :sswitch_13
    const-string v4, "Sony"

    .line 297
    .line 298
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    if-nez v3, :cond_13

    .line 303
    .line 304
    goto :goto_1

    .line 305
    :cond_13
    const/4 v5, 0x6

    .line 306
    goto :goto_1

    .line 307
    :sswitch_14
    const-string v4, "DLNA"

    .line 308
    .line 309
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v3

    .line 313
    if-nez v3, :cond_14

    .line 314
    .line 315
    goto :goto_1

    .line 316
    :cond_14
    const/4 v5, 0x5

    .line 317
    goto :goto_1

    .line 318
    :sswitch_15
    const-string v4, "Lan"

    .line 319
    .line 320
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    if-nez v3, :cond_15

    .line 325
    .line 326
    goto :goto_1

    .line 327
    :cond_15
    const/4 v5, 0x4

    .line 328
    goto :goto_1

    .line 329
    :sswitch_16
    const-string v4, "All"

    .line 330
    .line 331
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v3

    .line 335
    if-nez v3, :cond_16

    .line 336
    .line 337
    goto :goto_1

    .line 338
    :cond_16
    const/4 v5, 0x3

    .line 339
    goto :goto_1

    .line 340
    :sswitch_17
    const-string v4, "Dropbox"

    .line 341
    .line 342
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result v3

    .line 346
    if-nez v3, :cond_17

    .line 347
    .line 348
    goto :goto_1

    .line 349
    :cond_17
    const/4 v5, 0x2

    .line 350
    goto :goto_1

    .line 351
    :sswitch_18
    const-string v4, "DingFan"

    .line 352
    .line 353
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v3

    .line 357
    if-nez v3, :cond_18

    .line 358
    .line 359
    goto :goto_1

    .line 360
    :cond_18
    const/4 v5, 0x1

    .line 361
    goto :goto_1

    .line 362
    :sswitch_19
    const-string v4, "RecentlyList"

    .line 363
    .line 364
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v3

    .line 368
    if-nez v3, :cond_19

    .line 369
    .line 370
    goto :goto_1

    .line 371
    :cond_19
    const/4 v5, 0x0

    .line 372
    :goto_1
    packed-switch v5, :pswitch_data_0

    .line 373
    .line 374
    .line 375
    goto/16 :goto_2

    .line 376
    .line 377
    :pswitch_0
    const v3, 0x7f1302d1

    .line 378
    .line 379
    .line 380
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    goto/16 :goto_2

    .line 388
    .line 389
    :pswitch_1
    const v3, 0x7f130091

    .line 390
    .line 391
    .line 392
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    goto/16 :goto_2

    .line 400
    .line 401
    :pswitch_2
    const v3, 0x7f130633

    .line 402
    .line 403
    .line 404
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 405
    .line 406
    .line 407
    move-result-object v3

    .line 408
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    goto/16 :goto_2

    .line 412
    .line 413
    :pswitch_3
    const v3, 0x7f130003

    .line 414
    .line 415
    .line 416
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 417
    .line 418
    .line 419
    move-result-object v3

    .line 420
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    goto/16 :goto_2

    .line 424
    .line 425
    :pswitch_4
    const v3, 0x7f130643

    .line 426
    .line 427
    .line 428
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 429
    .line 430
    .line 431
    move-result-object v3

    .line 432
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 433
    .line 434
    .line 435
    goto/16 :goto_2

    .line 436
    .line 437
    :pswitch_5
    const v3, 0x7f13056c

    .line 438
    .line 439
    .line 440
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 441
    .line 442
    .line 443
    move-result-object v3

    .line 444
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    goto/16 :goto_2

    .line 448
    .line 449
    :pswitch_6
    const v3, 0x7f130553

    .line 450
    .line 451
    .line 452
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 453
    .line 454
    .line 455
    move-result-object v3

    .line 456
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    goto/16 :goto_2

    .line 460
    .line 461
    :pswitch_7
    const v3, 0x7f130448

    .line 462
    .line 463
    .line 464
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 465
    .line 466
    .line 467
    move-result-object v3

    .line 468
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    goto/16 :goto_2

    .line 472
    .line 473
    :pswitch_8
    const v3, 0x7f130068

    .line 474
    .line 475
    .line 476
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 477
    .line 478
    .line 479
    move-result-object v3

    .line 480
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    goto/16 :goto_2

    .line 484
    .line 485
    :pswitch_9
    const v3, 0x7f1306ce

    .line 486
    .line 487
    .line 488
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 489
    .line 490
    .line 491
    move-result-object v3

    .line 492
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    goto/16 :goto_2

    .line 496
    .line 497
    :pswitch_a
    const v3, 0x7f130559

    .line 498
    .line 499
    .line 500
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 501
    .line 502
    .line 503
    move-result-object v3

    .line 504
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 505
    .line 506
    .line 507
    goto/16 :goto_2

    .line 508
    .line 509
    :pswitch_b
    const v3, 0x7f130692

    .line 510
    .line 511
    .line 512
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 513
    .line 514
    .line 515
    move-result-object v3

    .line 516
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    goto :goto_2

    .line 520
    :pswitch_c
    const/high16 v3, 0x7f130000

    .line 521
    .line 522
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 523
    .line 524
    .line 525
    move-result-object v3

    .line 526
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    goto :goto_2

    .line 530
    :pswitch_d
    const v3, 0x7f130065

    .line 531
    .line 532
    .line 533
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 534
    .line 535
    .line 536
    move-result-object v3

    .line 537
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 538
    .line 539
    .line 540
    goto :goto_2

    .line 541
    :pswitch_e
    const v3, 0x7f13064a

    .line 542
    .line 543
    .line 544
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 545
    .line 546
    .line 547
    move-result-object v3

    .line 548
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 549
    .line 550
    .line 551
    goto :goto_2

    .line 552
    :pswitch_f
    const v3, 0x7f130203

    .line 553
    .line 554
    .line 555
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 556
    .line 557
    .line 558
    move-result-object v3

    .line 559
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 560
    .line 561
    .line 562
    goto :goto_2

    .line 563
    :pswitch_10
    const v3, 0x7f130349

    .line 564
    .line 565
    .line 566
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 567
    .line 568
    .line 569
    move-result-object v3

    .line 570
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 571
    .line 572
    .line 573
    goto :goto_2

    .line 574
    :pswitch_11
    const v3, 0x7f130628

    .line 575
    .line 576
    .line 577
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 578
    .line 579
    .line 580
    move-result-object v3

    .line 581
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    goto :goto_2

    .line 585
    :pswitch_12
    const v3, 0x7f13022d

    .line 586
    .line 587
    .line 588
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 589
    .line 590
    .line 591
    move-result-object v3

    .line 592
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 593
    .line 594
    .line 595
    goto :goto_2

    .line 596
    :pswitch_13
    const v3, 0x7f130315

    .line 597
    .line 598
    .line 599
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 600
    .line 601
    .line 602
    move-result-object v3

    .line 603
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 604
    .line 605
    .line 606
    goto :goto_2

    .line 607
    :pswitch_14
    const v3, 0x7f13056f

    .line 608
    .line 609
    .line 610
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 611
    .line 612
    .line 613
    move-result-object v3

    .line 614
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 615
    .line 616
    .line 617
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 618
    .line 619
    goto/16 :goto_0

    .line 620
    .line 621
    :cond_1a
    return-object v0

    .line 622
    nop

    .line 623
    :sswitch_data_0
    .sparse-switch
        -0x794b31fa -> :sswitch_19
        -0x396d6aeb -> :sswitch_18
        -0x29ff33a4 -> :sswitch_17
        0x10181 -> :sswitch_16
        0x12979 -> :sswitch_15
        0x20103b -> :sswitch_14
        0x276947 -> :sswitch_13
        0x3c68e4f -> :sswitch_12
        0x3cfbdfb -> :sswitch_11
        0x4181963 -> :sswitch_10
        0x4a96389 -> :sswitch_f
        0x4d0f4da -> :sswitch_e
        0x6f5e47f -> :sswitch_d
        0x72bb8f2 -> :sswitch_c
        0x7b2ffe8 -> :sswitch_b
        0xac332f4 -> :sswitch_a
        0x14982276 -> :sswitch_9
        0x291b147a -> :sswitch_8
        0x43e71692 -> :sswitch_7
        0x4aa55ec2 -> :sswitch_6
        0x6057e7fb -> :sswitch_5
        0x712e8d43 -> :sswitch_4
        0x73e0e5f2 -> :sswitch_3
        0x7567cb67 -> :sswitch_2
        0x7dc2088e -> :sswitch_1
        0x7fb47a6e -> :sswitch_0
    .end sparse-switch

    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_b
        :pswitch_d
        :pswitch_11
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
