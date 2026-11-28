.class public final synthetic LBa/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LX/Z;LO/i1$a;)V
    .locals 0

    .line 1
    const/4 p2, 0x4

    iput p2, p0, LBa/W;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/W;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LBa/W;->a:I

    iput-object p1, p0, LBa/W;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 3
    iput p2, p0, LBa/W;->a:I

    iput-object p3, p0, LBa/W;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-wide v3, 0xffffffffL

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    const-string v5, "it"

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x1

    .line 13
    iget-object v8, v0, LBa/W;->b:Ljava/lang/Object;

    .line 14
    .line 15
    iget v0, v0, LBa/W;->a:I

    .line 16
    .line 17
    packed-switch v0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    move-object/from16 v0, p1

    .line 21
    .line 22
    check-cast v0, Landroid/content/Context;

    .line 23
    .line 24
    const-string v1, "context"

    .line 25
    .line 26
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v1, 0x7f0d006f

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const v1, 0x7f0a00fe

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroid/widget/ImageView;

    .line 48
    .line 49
    check-cast v8, Lsc/k;

    .line 50
    .line 51
    iget-object v2, v8, Lsc/k;->f:Ljava/lang/Integer;

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 58
    .line 59
    .line 60
    return-object v0

    .line 61
    :pswitch_0
    move-object/from16 v0, p1

    .line 62
    .line 63
    check-cast v0, Ljava/lang/Boolean;

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    sget v1, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 70
    .line 71
    check-cast v8, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 72
    .line 73
    invoke-virtual {v8, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setToolbarCollapseViewVisible(Z)V

    .line 74
    .line 75
    .line 76
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object v0

    .line 79
    :pswitch_1
    move-object/from16 v0, p1

    .line 80
    .line 81
    check-cast v0, Lz1/c;

    .line 82
    .line 83
    check-cast v8, Ll0/t;

    .line 84
    .line 85
    iget-object v1, v8, Ll0/t;->U:Lb0/U0;

    .line 86
    .line 87
    iget-object v0, v0, Lz1/c;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-boolean v2, v8, Ll0/t;->V:Z

    .line 90
    .line 91
    invoke-static {v1, v0, v2}, Ll0/t;->u2(Lb0/U0;Ljava/lang/String;Z)V

    .line 92
    .line 93
    .line 94
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 95
    .line 96
    return-object v0

    .line 97
    :pswitch_2
    move-object/from16 v0, p1

    .line 98
    .line 99
    check-cast v0, Lm1/A;

    .line 100
    .line 101
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v0}, Lm1/A;->a()J

    .line 105
    .line 106
    .line 107
    move-result-wide v0

    .line 108
    and-long/2addr v0, v3

    .line 109
    long-to-int v0, v0

    .line 110
    int-to-float v0, v0

    .line 111
    check-cast v8, Lz0/q0;

    .line 112
    .line 113
    invoke-interface {v8, v0}, Lz0/q0;->o(F)V

    .line 114
    .line 115
    .line 116
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object v0

    .line 119
    :pswitch_3
    move-object/from16 v0, p1

    .line 120
    .line 121
    check-cast v0, Lgk/l;

    .line 122
    .line 123
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    check-cast v8, Ljava/util/Map$Entry;

    .line 127
    .line 128
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    check-cast v0, Lgk/l;

    .line 133
    .line 134
    instance-of v1, v0, Lgk/d;

    .line 135
    .line 136
    if-eqz v1, :cond_0

    .line 137
    .line 138
    check-cast v0, Lgk/d;

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_0
    move-object v0, v6

    .line 142
    :goto_0
    if-eqz v0, :cond_4

    .line 143
    .line 144
    iget-object v0, v0, Lgk/d;->a:Ljava/util/List;

    .line 145
    .line 146
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_2

    .line 151
    .line 152
    :cond_1
    const/4 v2, 0x0

    .line 153
    goto :goto_1

    .line 154
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    if-eqz v1, :cond_1

    .line 163
    .line 164
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    check-cast v1, Lgk/l;

    .line 169
    .line 170
    invoke-static {v1}, Le7/e;->a(Lgk/l;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    if-eqz v1, :cond_3

    .line 175
    .line 176
    sget-object v3, Le7/a;->b:Le7/a$a;

    .line 177
    .line 178
    invoke-interface {v3}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getAccountClientIdentifier()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    const-string v4, "getAccountClientIdentifier(...)"

    .line 183
    .line 184
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v1, v3}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-nez v1, :cond_3

    .line 192
    .line 193
    move v2, v7

    .line 194
    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    :cond_4
    return-object v6

    .line 199
    :pswitch_4
    move-object/from16 v0, p1

    .line 200
    .line 201
    check-cast v0, Lw1/L;

    .line 202
    .line 203
    const-string v1, "$this$semantics"

    .line 204
    .line 205
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    check-cast v8, Ljava/lang/String;

    .line 209
    .line 210
    invoke-static {v8, v0}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 211
    .line 212
    .line 213
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 214
    .line 215
    return-object v0

    .line 216
    :pswitch_5
    move-object/from16 v0, p1

    .line 217
    .line 218
    check-cast v0, Lcom/apple/android/music/player/a;

    .line 219
    .line 220
    check-cast v8, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;

    .line 221
    .line 222
    iget-object v1, v8, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 223
    .line 224
    instance-of v2, v1, Lya/l;

    .line 225
    .line 226
    if-eqz v2, :cond_5

    .line 227
    .line 228
    move-object v6, v1

    .line 229
    check-cast v6, Lya/l;

    .line 230
    .line 231
    :cond_5
    if-eqz v6, :cond_6

    .line 232
    .line 233
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    invoke-interface {v6, v0}, Lya/l;->setPlaybackState(Lcom/apple/android/music/player/a;)V

    .line 237
    .line 238
    .line 239
    :cond_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 240
    .line 241
    return-object v0

    .line 242
    :pswitch_6
    move-object/from16 v0, p1

    .line 243
    .line 244
    check-cast v0, Ljava/lang/Throwable;

    .line 245
    .line 246
    if-eqz v0, :cond_7

    .line 247
    .line 248
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    goto :goto_2

    .line 252
    :cond_7
    check-cast v8, Lcom/apple/android/music/model/Song;

    .line 253
    .line 254
    invoke-virtual {v8}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 258
    .line 259
    return-object v0

    .line 260
    :pswitch_7
    move-object/from16 v0, p1

    .line 261
    .line 262
    check-cast v0, Ljava/util/List;

    .line 263
    .line 264
    if-eqz v0, :cond_8

    .line 265
    .line 266
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->x:Ljava/util/HashMap;

    .line 267
    .line 268
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 269
    .line 270
    .line 271
    :cond_8
    check-cast v8, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

    .line 272
    .line 273
    iget-object v1, v8, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->b:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;

    .line 274
    .line 275
    if-eqz v1, :cond_9

    .line 276
    .line 277
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getLibraryUserPlaylistWithAddToPlaylistItem()Landroidx/lifecycle/H;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-virtual {v2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    invoke-virtual {v1, v6, v6, v0, v2}, Lcom/airbnb/epoxy/Typed4EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    :cond_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 293
    .line 294
    return-object v0

    .line 295
    :pswitch_8
    move-object/from16 v0, p1

    .line 296
    .line 297
    check-cast v0, Ljava/lang/Float;

    .line 298
    .line 299
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 300
    .line 301
    .line 302
    move-result v0

    .line 303
    check-cast v8, LX/Z;

    .line 304
    .line 305
    iget-object v2, v8, LX/Z;->b:LX/d;

    .line 306
    .line 307
    invoke-virtual {v2}, LX/U;->q()I

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    iget-object v3, v8, LX/Z;->b:LX/d;

    .line 312
    .line 313
    if-eqz v2, :cond_a

    .line 314
    .line 315
    invoke-virtual {v3}, LX/U;->q()I

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    int-to-float v1, v1

    .line 320
    div-float v1, v0, v1

    .line 321
    .line 322
    :cond_a
    invoke-static {v1}, Lqi/a;->b(F)I

    .line 323
    .line 324
    .line 325
    move-result v0

    .line 326
    invoke-virtual {v3}, LX/U;->l()I

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    add-int/2addr v1, v0

    .line 331
    invoke-virtual {v3, v1}, LX/U;->k(I)I

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    iget-object v1, v3, LX/U;->s:Lz0/A0;

    .line 336
    .line 337
    invoke-virtual {v1, v0}, Lz0/q1;->f(I)V

    .line 338
    .line 339
    .line 340
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 341
    .line 342
    return-object v0

    .line 343
    :pswitch_9
    move-object/from16 v0, p1

    .line 344
    .line 345
    check-cast v0, Ljava/lang/Float;

    .line 346
    .line 347
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    neg-float v0, v0

    .line 352
    cmpg-float v5, v0, v1

    .line 353
    .line 354
    check-cast v8, LV/Z;

    .line 355
    .line 356
    if-gez v5, :cond_b

    .line 357
    .line 358
    invoke-virtual {v8}, LV/Z;->d()Z

    .line 359
    .line 360
    .line 361
    move-result v5

    .line 362
    if-eqz v5, :cond_21

    .line 363
    .line 364
    :cond_b
    cmpl-float v5, v0, v1

    .line 365
    .line 366
    if-lez v5, :cond_c

    .line 367
    .line 368
    invoke-virtual {v8}, LV/Z;->c()Z

    .line 369
    .line 370
    .line 371
    move-result v5

    .line 372
    if-nez v5, :cond_c

    .line 373
    .line 374
    goto/16 :goto_13

    .line 375
    .line 376
    :cond_c
    iget v5, v8, LV/Z;->g:F

    .line 377
    .line 378
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 379
    .line 380
    .line 381
    move-result v5

    .line 382
    const/high16 v9, 0x3f000000    # 0.5f

    .line 383
    .line 384
    cmpg-float v5, v5, v9

    .line 385
    .line 386
    if-gtz v5, :cond_d

    .line 387
    .line 388
    goto :goto_3

    .line 389
    :cond_d
    const-string v5, "entered drag with non-zero pending scroll"

    .line 390
    .line 391
    invoke-static {v5}, LR/d;->c(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    :goto_3
    iget v5, v8, LV/Z;->g:F

    .line 395
    .line 396
    add-float/2addr v5, v0

    .line 397
    iput v5, v8, LV/Z;->g:F

    .line 398
    .line 399
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 400
    .line 401
    .line 402
    move-result v5

    .line 403
    cmpl-float v5, v5, v9

    .line 404
    .line 405
    if-lez v5, :cond_1f

    .line 406
    .line 407
    iget v5, v8, LV/Z;->g:F

    .line 408
    .line 409
    invoke-static {v5}, Lqi/a;->b(F)I

    .line 410
    .line 411
    .line 412
    move-result v10

    .line 413
    iget-object v11, v8, LV/Z;->e:Lz0/C0;

    .line 414
    .line 415
    invoke-virtual {v11}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v11

    .line 419
    check-cast v11, LV/H;

    .line 420
    .line 421
    iget-boolean v12, v8, LV/Z;->b:Z

    .line 422
    .line 423
    xor-int/2addr v12, v7

    .line 424
    invoke-virtual {v11, v10, v12}, LV/H;->p(IZ)LV/H;

    .line 425
    .line 426
    .line 427
    move-result-object v11

    .line 428
    if-eqz v11, :cond_e

    .line 429
    .line 430
    iget-object v12, v8, LV/Z;->c:LV/H;

    .line 431
    .line 432
    if-eqz v12, :cond_e

    .line 433
    .line 434
    invoke-virtual {v12, v10, v7}, LV/H;->p(IZ)LV/H;

    .line 435
    .line 436
    .line 437
    move-result-object v10

    .line 438
    if-eqz v10, :cond_f

    .line 439
    .line 440
    iput-object v10, v8, LV/Z;->c:LV/H;

    .line 441
    .line 442
    :cond_e
    move-object v6, v11

    .line 443
    :cond_f
    const/16 v10, 0x20

    .line 444
    .line 445
    iget-object v11, v8, LV/Z;->p:LV/W;

    .line 446
    .line 447
    iget-object v12, v8, LV/Z;->a:LV/a;

    .line 448
    .line 449
    if-eqz v6, :cond_17

    .line 450
    .line 451
    iget-boolean v13, v8, LV/Z;->b:Z

    .line 452
    .line 453
    invoke-virtual {v8, v6, v13, v7}, LV/Z;->f(LV/H;ZZ)V

    .line 454
    .line 455
    .line 456
    iget-object v13, v8, LV/Z;->r:Lz0/t0;

    .line 457
    .line 458
    invoke-static {v13}, LW/B0;->b(Lz0/t0;)V

    .line 459
    .line 460
    .line 461
    iget v13, v8, LV/Z;->g:F

    .line 462
    .line 463
    sub-float/2addr v5, v13

    .line 464
    iget-boolean v13, v8, LV/Z;->i:Z

    .line 465
    .line 466
    if-eqz v13, :cond_1f

    .line 467
    .line 468
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 469
    .line 470
    .line 471
    invoke-virtual {v6}, LV/H;->h()Ljava/util/List;

    .line 472
    .line 473
    .line 474
    move-result-object v13

    .line 475
    check-cast v13, Ljava/util/Collection;

    .line 476
    .line 477
    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    .line 478
    .line 479
    .line 480
    move-result v13

    .line 481
    if-nez v13, :cond_16

    .line 482
    .line 483
    cmpg-float v13, v5, v1

    .line 484
    .line 485
    if-gez v13, :cond_10

    .line 486
    .line 487
    move v13, v7

    .line 488
    goto :goto_4

    .line 489
    :cond_10
    const/4 v13, 0x0

    .line 490
    :goto_4
    invoke-static {v6, v13}, LV/a;->b(LV/E;Z)I

    .line 491
    .line 492
    .line 493
    move-result v14

    .line 494
    invoke-static {v6, v13}, LV/a;->a(LV/E;Z)I

    .line 495
    .line 496
    .line 497
    move-result v15

    .line 498
    if-ltz v15, :cond_16

    .line 499
    .line 500
    invoke-virtual {v6}, LV/H;->k()I

    .line 501
    .line 502
    .line 503
    move-result v2

    .line 504
    if-ge v15, v2, :cond_16

    .line 505
    .line 506
    iget v2, v12, LV/a;->a:I

    .line 507
    .line 508
    iget-object v15, v12, LV/a;->b:LB0/c;

    .line 509
    .line 510
    if-eq v14, v2, :cond_13

    .line 511
    .line 512
    if-ltz v14, :cond_13

    .line 513
    .line 514
    iget-boolean v2, v12, LV/a;->c:Z

    .line 515
    .line 516
    if-eq v2, v13, :cond_11

    .line 517
    .line 518
    iget-object v2, v15, LB0/c;->a:[Ljava/lang/Object;

    .line 519
    .line 520
    move-wide/from16 v16, v3

    .line 521
    .line 522
    iget v3, v15, LB0/c;->c:I

    .line 523
    .line 524
    const/4 v4, 0x0

    .line 525
    :goto_5
    if-ge v4, v3, :cond_12

    .line 526
    .line 527
    aget-object v18, v2, v4

    .line 528
    .line 529
    check-cast v18, LW/f0$b;

    .line 530
    .line 531
    invoke-interface/range {v18 .. v18}, LW/f0$b;->cancel()V

    .line 532
    .line 533
    .line 534
    add-int/2addr v4, v7

    .line 535
    goto :goto_5

    .line 536
    :cond_11
    move-wide/from16 v16, v3

    .line 537
    .line 538
    :cond_12
    iput-boolean v13, v12, LV/a;->c:Z

    .line 539
    .line 540
    iput v14, v12, LV/a;->a:I

    .line 541
    .line 542
    invoke-virtual {v15}, LB0/c;->o()V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v11, v14}, LV/W;->a(I)Ljava/util/ArrayList;

    .line 546
    .line 547
    .line 548
    move-result-object v2

    .line 549
    iget v3, v15, LB0/c;->c:I

    .line 550
    .line 551
    invoke-virtual {v15, v3, v2}, LB0/c;->g(ILjava/util/List;)V

    .line 552
    .line 553
    .line 554
    goto :goto_6

    .line 555
    :cond_13
    move-wide/from16 v16, v3

    .line 556
    .line 557
    :goto_6
    if-eqz v13, :cond_15

    .line 558
    .line 559
    invoke-virtual {v6}, LV/H;->h()Ljava/util/List;

    .line 560
    .line 561
    .line 562
    move-result-object v2

    .line 563
    invoke-static {v2}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v2

    .line 567
    check-cast v2, LV/n;

    .line 568
    .line 569
    invoke-virtual {v6}, LV/H;->a()LO/D0;

    .line 570
    .line 571
    .line 572
    move-result-object v3

    .line 573
    sget-object v4, LO/D0;->Vertical:LO/D0;

    .line 574
    .line 575
    if-ne v3, v4, :cond_14

    .line 576
    .line 577
    invoke-interface {v2}, LV/n;->a()J

    .line 578
    .line 579
    .line 580
    move-result-wide v3

    .line 581
    and-long v3, v3, v16

    .line 582
    .line 583
    :goto_7
    long-to-int v3, v3

    .line 584
    goto :goto_8

    .line 585
    :cond_14
    invoke-interface {v2}, LV/n;->a()J

    .line 586
    .line 587
    .line 588
    move-result-wide v3

    .line 589
    shr-long/2addr v3, v10

    .line 590
    goto :goto_7

    .line 591
    :goto_8
    invoke-virtual {v6}, LV/H;->l()I

    .line 592
    .line 593
    .line 594
    move-result v4

    .line 595
    invoke-virtual {v6}, LV/H;->a()LO/D0;

    .line 596
    .line 597
    .line 598
    move-result-object v10

    .line 599
    invoke-static {v2, v10}, LJi/e;->f(LV/n;LO/D0;)I

    .line 600
    .line 601
    .line 602
    move-result v2

    .line 603
    add-int/2addr v2, v3

    .line 604
    add-int/2addr v2, v4

    .line 605
    invoke-virtual {v6}, LV/H;->i()I

    .line 606
    .line 607
    .line 608
    move-result v3

    .line 609
    sub-int/2addr v2, v3

    .line 610
    int-to-float v2, v2

    .line 611
    neg-float v3, v5

    .line 612
    cmpg-float v2, v2, v3

    .line 613
    .line 614
    if-gez v2, :cond_16

    .line 615
    .line 616
    iget-object v2, v15, LB0/c;->a:[Ljava/lang/Object;

    .line 617
    .line 618
    iget v3, v15, LB0/c;->c:I

    .line 619
    .line 620
    const/4 v4, 0x0

    .line 621
    :goto_9
    if-ge v4, v3, :cond_16

    .line 622
    .line 623
    aget-object v6, v2, v4

    .line 624
    .line 625
    check-cast v6, LW/f0$b;

    .line 626
    .line 627
    invoke-interface {v6}, LW/f0$b;->c()V

    .line 628
    .line 629
    .line 630
    add-int/2addr v4, v7

    .line 631
    goto :goto_9

    .line 632
    :cond_15
    invoke-virtual {v6}, LV/H;->h()Ljava/util/List;

    .line 633
    .line 634
    .line 635
    move-result-object v2

    .line 636
    invoke-static {v2}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    move-result-object v2

    .line 640
    check-cast v2, LV/n;

    .line 641
    .line 642
    invoke-virtual {v6}, LV/H;->m()I

    .line 643
    .line 644
    .line 645
    move-result v3

    .line 646
    invoke-virtual {v6}, LV/H;->a()LO/D0;

    .line 647
    .line 648
    .line 649
    move-result-object v4

    .line 650
    invoke-static {v2, v4}, LJi/e;->f(LV/n;LO/D0;)I

    .line 651
    .line 652
    .line 653
    move-result v2

    .line 654
    sub-int/2addr v3, v2

    .line 655
    int-to-float v2, v3

    .line 656
    cmpg-float v2, v2, v5

    .line 657
    .line 658
    if-gez v2, :cond_16

    .line 659
    .line 660
    iget-object v2, v15, LB0/c;->a:[Ljava/lang/Object;

    .line 661
    .line 662
    iget v3, v15, LB0/c;->c:I

    .line 663
    .line 664
    const/4 v4, 0x0

    .line 665
    :goto_a
    if-ge v4, v3, :cond_16

    .line 666
    .line 667
    aget-object v6, v2, v4

    .line 668
    .line 669
    check-cast v6, LW/f0$b;

    .line 670
    .line 671
    invoke-interface {v6}, LW/f0$b;->c()V

    .line 672
    .line 673
    .line 674
    add-int/2addr v4, v7

    .line 675
    goto :goto_a

    .line 676
    :cond_16
    iput v5, v12, LV/a;->e:F

    .line 677
    .line 678
    goto/16 :goto_11

    .line 679
    .line 680
    :cond_17
    move-wide/from16 v16, v3

    .line 681
    .line 682
    iget-object v2, v8, LV/Z;->j:Lo1/E;

    .line 683
    .line 684
    if-eqz v2, :cond_18

    .line 685
    .line 686
    invoke-virtual {v2}, Lo1/E;->f()V

    .line 687
    .line 688
    .line 689
    :cond_18
    iget v2, v8, LV/Z;->g:F

    .line 690
    .line 691
    sub-float/2addr v5, v2

    .line 692
    invoke-virtual {v8}, LV/Z;->i()LV/E;

    .line 693
    .line 694
    .line 695
    move-result-object v2

    .line 696
    iget-boolean v3, v8, LV/Z;->i:Z

    .line 697
    .line 698
    if-eqz v3, :cond_1f

    .line 699
    .line 700
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 701
    .line 702
    .line 703
    invoke-interface {v2}, LV/E;->h()Ljava/util/List;

    .line 704
    .line 705
    .line 706
    move-result-object v3

    .line 707
    check-cast v3, Ljava/util/Collection;

    .line 708
    .line 709
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 710
    .line 711
    .line 712
    move-result v3

    .line 713
    if-nez v3, :cond_1e

    .line 714
    .line 715
    cmpg-float v3, v5, v1

    .line 716
    .line 717
    if-gez v3, :cond_19

    .line 718
    .line 719
    move v3, v7

    .line 720
    goto :goto_b

    .line 721
    :cond_19
    const/4 v3, 0x0

    .line 722
    :goto_b
    invoke-static {v2, v3}, LV/a;->b(LV/E;Z)I

    .line 723
    .line 724
    .line 725
    move-result v4

    .line 726
    invoke-static {v2, v3}, LV/a;->a(LV/E;Z)I

    .line 727
    .line 728
    .line 729
    move-result v6

    .line 730
    if-ltz v6, :cond_1e

    .line 731
    .line 732
    invoke-interface {v2}, LV/E;->k()I

    .line 733
    .line 734
    .line 735
    move-result v13

    .line 736
    if-ge v6, v13, :cond_1e

    .line 737
    .line 738
    iget v6, v12, LV/a;->a:I

    .line 739
    .line 740
    iget-object v13, v12, LV/a;->b:LB0/c;

    .line 741
    .line 742
    if-eq v4, v6, :cond_1b

    .line 743
    .line 744
    if-ltz v4, :cond_1b

    .line 745
    .line 746
    iget-boolean v6, v12, LV/a;->c:Z

    .line 747
    .line 748
    if-eq v6, v3, :cond_1a

    .line 749
    .line 750
    iget-object v6, v13, LB0/c;->a:[Ljava/lang/Object;

    .line 751
    .line 752
    iget v14, v13, LB0/c;->c:I

    .line 753
    .line 754
    const/4 v15, 0x0

    .line 755
    :goto_c
    if-ge v15, v14, :cond_1a

    .line 756
    .line 757
    aget-object v18, v6, v15

    .line 758
    .line 759
    check-cast v18, LW/f0$b;

    .line 760
    .line 761
    invoke-interface/range {v18 .. v18}, LW/f0$b;->cancel()V

    .line 762
    .line 763
    .line 764
    add-int/2addr v15, v7

    .line 765
    goto :goto_c

    .line 766
    :cond_1a
    iput-boolean v3, v12, LV/a;->c:Z

    .line 767
    .line 768
    iput v4, v12, LV/a;->a:I

    .line 769
    .line 770
    invoke-virtual {v13}, LB0/c;->o()V

    .line 771
    .line 772
    .line 773
    invoke-virtual {v11, v4}, LV/W;->a(I)Ljava/util/ArrayList;

    .line 774
    .line 775
    .line 776
    move-result-object v4

    .line 777
    iget v6, v13, LB0/c;->c:I

    .line 778
    .line 779
    invoke-virtual {v13, v6, v4}, LB0/c;->g(ILjava/util/List;)V

    .line 780
    .line 781
    .line 782
    :cond_1b
    if-eqz v3, :cond_1d

    .line 783
    .line 784
    invoke-interface {v2}, LV/E;->h()Ljava/util/List;

    .line 785
    .line 786
    .line 787
    move-result-object v3

    .line 788
    invoke-static {v3}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 789
    .line 790
    .line 791
    move-result-object v3

    .line 792
    check-cast v3, LV/n;

    .line 793
    .line 794
    invoke-interface {v2}, LV/E;->a()LO/D0;

    .line 795
    .line 796
    .line 797
    move-result-object v4

    .line 798
    sget-object v6, LO/D0;->Vertical:LO/D0;

    .line 799
    .line 800
    if-ne v4, v6, :cond_1c

    .line 801
    .line 802
    invoke-interface {v3}, LV/n;->a()J

    .line 803
    .line 804
    .line 805
    move-result-wide v10

    .line 806
    and-long v10, v10, v16

    .line 807
    .line 808
    :goto_d
    long-to-int v4, v10

    .line 809
    goto :goto_e

    .line 810
    :cond_1c
    invoke-interface {v3}, LV/n;->a()J

    .line 811
    .line 812
    .line 813
    move-result-wide v14

    .line 814
    shr-long v10, v14, v10

    .line 815
    .line 816
    goto :goto_d

    .line 817
    :goto_e
    invoke-interface {v2}, LV/E;->l()I

    .line 818
    .line 819
    .line 820
    move-result v6

    .line 821
    invoke-interface {v2}, LV/E;->a()LO/D0;

    .line 822
    .line 823
    .line 824
    move-result-object v10

    .line 825
    invoke-static {v3, v10}, LJi/e;->f(LV/n;LO/D0;)I

    .line 826
    .line 827
    .line 828
    move-result v3

    .line 829
    add-int/2addr v3, v4

    .line 830
    add-int/2addr v3, v6

    .line 831
    invoke-interface {v2}, LV/E;->i()I

    .line 832
    .line 833
    .line 834
    move-result v2

    .line 835
    sub-int/2addr v3, v2

    .line 836
    int-to-float v2, v3

    .line 837
    neg-float v3, v5

    .line 838
    cmpg-float v2, v2, v3

    .line 839
    .line 840
    if-gez v2, :cond_1e

    .line 841
    .line 842
    iget-object v2, v13, LB0/c;->a:[Ljava/lang/Object;

    .line 843
    .line 844
    iget v3, v13, LB0/c;->c:I

    .line 845
    .line 846
    const/4 v4, 0x0

    .line 847
    :goto_f
    if-ge v4, v3, :cond_1e

    .line 848
    .line 849
    aget-object v6, v2, v4

    .line 850
    .line 851
    check-cast v6, LW/f0$b;

    .line 852
    .line 853
    invoke-interface {v6}, LW/f0$b;->c()V

    .line 854
    .line 855
    .line 856
    add-int/2addr v4, v7

    .line 857
    goto :goto_f

    .line 858
    :cond_1d
    invoke-interface {v2}, LV/E;->h()Ljava/util/List;

    .line 859
    .line 860
    .line 861
    move-result-object v3

    .line 862
    invoke-static {v3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 863
    .line 864
    .line 865
    move-result-object v3

    .line 866
    check-cast v3, LV/n;

    .line 867
    .line 868
    invoke-interface {v2}, LV/E;->m()I

    .line 869
    .line 870
    .line 871
    move-result v4

    .line 872
    invoke-interface {v2}, LV/E;->a()LO/D0;

    .line 873
    .line 874
    .line 875
    move-result-object v2

    .line 876
    invoke-static {v3, v2}, LJi/e;->f(LV/n;LO/D0;)I

    .line 877
    .line 878
    .line 879
    move-result v2

    .line 880
    sub-int/2addr v4, v2

    .line 881
    int-to-float v2, v4

    .line 882
    cmpg-float v2, v2, v5

    .line 883
    .line 884
    if-gez v2, :cond_1e

    .line 885
    .line 886
    iget-object v2, v13, LB0/c;->a:[Ljava/lang/Object;

    .line 887
    .line 888
    iget v3, v13, LB0/c;->c:I

    .line 889
    .line 890
    const/4 v4, 0x0

    .line 891
    :goto_10
    if-ge v4, v3, :cond_1e

    .line 892
    .line 893
    aget-object v6, v2, v4

    .line 894
    .line 895
    check-cast v6, LW/f0$b;

    .line 896
    .line 897
    invoke-interface {v6}, LW/f0$b;->c()V

    .line 898
    .line 899
    .line 900
    add-int/2addr v4, v7

    .line 901
    goto :goto_10

    .line 902
    :cond_1e
    iput v5, v12, LV/a;->e:F

    .line 903
    .line 904
    :cond_1f
    :goto_11
    iget v2, v8, LV/Z;->g:F

    .line 905
    .line 906
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 907
    .line 908
    .line 909
    move-result v2

    .line 910
    cmpg-float v2, v2, v9

    .line 911
    .line 912
    if-gtz v2, :cond_20

    .line 913
    .line 914
    :goto_12
    move v1, v0

    .line 915
    goto :goto_13

    .line 916
    :cond_20
    iget v2, v8, LV/Z;->g:F

    .line 917
    .line 918
    sub-float/2addr v0, v2

    .line 919
    iput v1, v8, LV/Z;->g:F

    .line 920
    .line 921
    goto :goto_12

    .line 922
    :cond_21
    :goto_13
    neg-float v0, v1

    .line 923
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 924
    .line 925
    .line 926
    move-result-object v0

    .line 927
    return-object v0

    .line 928
    :pswitch_a
    move-object/from16 v0, p1

    .line 929
    .line 930
    check-cast v0, LH/q;

    .line 931
    .line 932
    const-string v1, "$this$AnimatedContent"

    .line 933
    .line 934
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 935
    .line 936
    .line 937
    check-cast v8, LH/b0;

    .line 938
    .line 939
    return-object v8

    .line 940
    :pswitch_b
    move-object/from16 v0, p1

    .line 941
    .line 942
    check-cast v0, LY5/b$b$b;

    .line 943
    .line 944
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 945
    .line 946
    .line 947
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 948
    .line 949
    check-cast v8, Lz0/t0;

    .line 950
    .line 951
    invoke-interface {v8, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 952
    .line 953
    .line 954
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 955
    .line 956
    return-object v0

    .line 957
    :pswitch_c
    move-object/from16 v0, p1

    .line 958
    .line 959
    check-cast v0, LV0/M;

    .line 960
    .line 961
    const-string v1, "$this$graphicsLayer"

    .line 962
    .line 963
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 964
    .line 965
    .line 966
    check-cast v8, Lz0/D1;

    .line 967
    .line 968
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 969
    .line 970
    .line 971
    move-result-object v1

    .line 972
    check-cast v1, Ljava/lang/Number;

    .line 973
    .line 974
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 975
    .line 976
    .line 977
    move-result v1

    .line 978
    invoke-interface {v0, v1}, LV0/M;->r(F)V

    .line 979
    .line 980
    .line 981
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 982
    .line 983
    return-object v0

    .line 984
    nop

    .line 985
    :pswitch_data_0
    .packed-switch 0x0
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
