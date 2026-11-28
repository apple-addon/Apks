.class public final synthetic LK/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LK/F;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/F;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 46

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const-string v2, "it"

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    iget-object v4, v0, LK/F;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget v0, v0, LK/F;->a:I

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    move-object/from16 v0, p1

    .line 15
    .line 16
    check-cast v0, LX0/c;

    .line 17
    .line 18
    const-string v1, "$this$drawWithContent"

    .line 19
    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, LM0/s;

    .line 24
    .line 25
    const/16 v2, 0xc

    .line 26
    .line 27
    invoke-direct {v1, v0, v2}, LM0/s;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    check-cast v4, LY0/e;

    .line 31
    .line 32
    invoke-static {v0, v4, v1}, LX0/e;->t0(LX0/c;LY0/e;Loi/l;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0, v4}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 36
    .line 37
    .line 38
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object v0

    .line 41
    :pswitch_0
    move-object/from16 v0, p1

    .line 42
    .line 43
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 44
    .line 45
    sget v1, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 46
    .line 47
    const-string v1, "entity"

    .line 48
    .line 49
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast v4, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 53
    .line 54
    invoke-virtual {v4}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_0

    .line 59
    .line 60
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {v4}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    new-instance v2, Landroid/os/Bundle;

    .line 68
    .line 69
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v4}, Lcom/apple/android/music/profiles2/ArtistFragment;->v1()Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v1, v2, v0}, Lcom/apple/android/music/common/r;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 81
    .line 82
    .line 83
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    :goto_0
    return-object v0

    .line 86
    :pswitch_1
    move-object/from16 v0, p1

    .line 87
    .line 88
    check-cast v0, Lcom/apple/android/music/library/model/LibrarySections;

    .line 89
    .line 90
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v4, Lcom/apple/android/music/library/model/LibrarySections;

    .line 103
    .line 104
    invoke-static {v4}, Lja/Y;->c(Lcom/apple/android/music/library/model/LibrarySections;)LO2/e$a;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 109
    .line 110
    invoke-virtual {v0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Ljava/lang/Boolean;

    .line 115
    .line 116
    return-object v0

    .line 117
    :pswitch_2
    move-object/from16 v0, p1

    .line 118
    .line 119
    check-cast v0, Lgk/l;

    .line 120
    .line 121
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    check-cast v4, Lkotlin/jvm/internal/F;

    .line 125
    .line 126
    iput-object v0, v4, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 127
    .line 128
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object v0

    .line 131
    :pswitch_3
    move-object/from16 v0, p1

    .line 132
    .line 133
    check-cast v0, Loi/l;

    .line 134
    .line 135
    check-cast v4, Ld0/a;

    .line 136
    .line 137
    invoke-interface {v0, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object v0

    .line 143
    :pswitch_4
    move-object/from16 v0, p1

    .line 144
    .line 145
    check-cast v0, Landroid/content/Intent;

    .line 146
    .line 147
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object v0

    .line 150
    :pswitch_5
    move-object/from16 v0, p1

    .line 151
    .line 152
    check-cast v0, Ljava/lang/Integer;

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    check-cast v4, Ljava/util/List;

    .line 159
    .line 160
    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    check-cast v0, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 165
    .line 166
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getId()I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    return-object v0

    .line 175
    :pswitch_6
    move-object/from16 v0, p1

    .line 176
    .line 177
    check-cast v0, Ljava/lang/Throwable;

    .line 178
    .line 179
    sget v2, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 180
    .line 181
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    check-cast v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 185
    .line 186
    iget-object v0, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 187
    .line 188
    iget-object v0, v0, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Landroid/view/View;->setActivated(Z)V

    .line 191
    .line 192
    .line 193
    iget-object v0, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 194
    .line 195
    iget-object v0, v0, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 196
    .line 197
    invoke-virtual {v0, v1}, Landroid/view/View;->setActivated(Z)V

    .line 198
    .line 199
    .line 200
    iget-object v0, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl$b;

    .line 201
    .line 202
    if-eqz v0, :cond_1

    .line 203
    .line 204
    sget-object v1, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->OFF:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 205
    .line 206
    check-cast v0, Lcom/apple/android/music/player/fragment/V;

    .line 207
    .line 208
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/fragment/V;->a(Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V

    .line 209
    .line 210
    .line 211
    :cond_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 212
    .line 213
    return-object v0

    .line 214
    :pswitch_7
    move-object/from16 v0, p1

    .line 215
    .line 216
    check-cast v0, Ljava/lang/Boolean;

    .line 217
    .line 218
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 219
    .line 220
    .line 221
    check-cast v4, Loi/l;

    .line 222
    .line 223
    invoke-interface {v4, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 227
    .line 228
    return-object v0

    .line 229
    :pswitch_8
    move-object/from16 v0, p1

    .line 230
    .line 231
    check-cast v0, LS0/f;

    .line 232
    .line 233
    check-cast v4, LK/K;

    .line 234
    .line 235
    iget v2, v4, LK/K;->T:F

    .line 236
    .line 237
    invoke-virtual {v0}, LS0/f;->getDensity()F

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    mul-float/2addr v5, v2

    .line 242
    const/4 v2, 0x0

    .line 243
    cmpl-float v5, v5, v2

    .line 244
    .line 245
    if-ltz v5, :cond_1c

    .line 246
    .line 247
    iget-object v5, v0, LS0/f;->a:LS0/b;

    .line 248
    .line 249
    invoke-interface {v5}, LS0/b;->c()J

    .line 250
    .line 251
    .line 252
    move-result-wide v5

    .line 253
    invoke-static {v5, v6}, LU0/f;->c(J)F

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    cmpl-float v5, v5, v2

    .line 258
    .line 259
    if-lez v5, :cond_1c

    .line 260
    .line 261
    iget v5, v4, LK/K;->T:F

    .line 262
    .line 263
    invoke-static {v5, v2}, LO1/f;->e(FF)Z

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    const/high16 v5, 0x3f800000    # 1.0f

    .line 268
    .line 269
    if-eqz v2, :cond_2

    .line 270
    .line 271
    move v2, v5

    .line 272
    goto :goto_1

    .line 273
    :cond_2
    iget v2, v4, LK/K;->T:F

    .line 274
    .line 275
    invoke-virtual {v0}, LS0/f;->getDensity()F

    .line 276
    .line 277
    .line 278
    move-result v6

    .line 279
    mul-float/2addr v6, v2

    .line 280
    float-to-double v6, v6

    .line 281
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 282
    .line 283
    .line 284
    move-result-wide v6

    .line 285
    double-to-float v2, v6

    .line 286
    :goto_1
    iget-object v6, v0, LS0/f;->a:LS0/b;

    .line 287
    .line 288
    invoke-interface {v6}, LS0/b;->c()J

    .line 289
    .line 290
    .line 291
    move-result-wide v6

    .line 292
    invoke-static {v6, v7}, LU0/f;->c(J)F

    .line 293
    .line 294
    .line 295
    move-result v6

    .line 296
    const/4 v7, 0x2

    .line 297
    int-to-float v7, v7

    .line 298
    div-float/2addr v6, v7

    .line 299
    float-to-double v8, v6

    .line 300
    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    .line 301
    .line 302
    .line 303
    move-result-wide v8

    .line 304
    double-to-float v6, v8

    .line 305
    invoke-static {v2, v6}, Ljava/lang/Math;->min(FF)F

    .line 306
    .line 307
    .line 308
    move-result v11

    .line 309
    div-float v2, v11, v7

    .line 310
    .line 311
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 312
    .line 313
    .line 314
    move-result v6

    .line 315
    int-to-long v8, v6

    .line 316
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 317
    .line 318
    .line 319
    move-result v6

    .line 320
    int-to-long v12, v6

    .line 321
    const/16 v6, 0x20

    .line 322
    .line 323
    shl-long/2addr v8, v6

    .line 324
    const-wide v14, 0xffffffffL

    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    and-long/2addr v12, v14

    .line 330
    or-long v16, v8, v12

    .line 331
    .line 332
    iget-object v8, v0, LS0/f;->a:LS0/b;

    .line 333
    .line 334
    invoke-interface {v8}, LS0/b;->c()J

    .line 335
    .line 336
    .line 337
    move-result-wide v8

    .line 338
    shr-long/2addr v8, v6

    .line 339
    long-to-int v8, v8

    .line 340
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 341
    .line 342
    .line 343
    move-result v8

    .line 344
    sub-float/2addr v8, v11

    .line 345
    iget-object v9, v0, LS0/f;->a:LS0/b;

    .line 346
    .line 347
    invoke-interface {v9}, LS0/b;->c()J

    .line 348
    .line 349
    .line 350
    move-result-wide v9

    .line 351
    and-long/2addr v9, v14

    .line 352
    long-to-int v9, v9

    .line 353
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 354
    .line 355
    .line 356
    move-result v9

    .line 357
    sub-float/2addr v9, v11

    .line 358
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 359
    .line 360
    .line 361
    move-result v8

    .line 362
    int-to-long v12, v8

    .line 363
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 364
    .line 365
    .line 366
    move-result v8

    .line 367
    int-to-long v8, v8

    .line 368
    shl-long/2addr v12, v6

    .line 369
    and-long/2addr v8, v14

    .line 370
    or-long v18, v12, v8

    .line 371
    .line 372
    mul-float v23, v11, v7

    .line 373
    .line 374
    iget-object v7, v0, LS0/f;->a:LS0/b;

    .line 375
    .line 376
    invoke-interface {v7}, LS0/b;->c()J

    .line 377
    .line 378
    .line 379
    move-result-wide v7

    .line 380
    invoke-static {v7, v8}, LU0/f;->c(J)F

    .line 381
    .line 382
    .line 383
    move-result v7

    .line 384
    cmpl-float v7, v23, v7

    .line 385
    .line 386
    if-lez v7, :cond_3

    .line 387
    .line 388
    move v7, v1

    .line 389
    goto :goto_2

    .line 390
    :cond_3
    move v7, v3

    .line 391
    :goto_2
    iget-object v8, v4, LK/K;->V:LV0/f0;

    .line 392
    .line 393
    iget-object v9, v0, LS0/f;->a:LS0/b;

    .line 394
    .line 395
    invoke-interface {v9}, LS0/b;->c()J

    .line 396
    .line 397
    .line 398
    move-result-wide v9

    .line 399
    iget-object v12, v0, LS0/f;->a:LS0/b;

    .line 400
    .line 401
    invoke-interface {v12}, LS0/b;->getLayoutDirection()LO1/n;

    .line 402
    .line 403
    .line 404
    move-result-object v12

    .line 405
    invoke-interface {v8, v9, v10, v12, v0}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 406
    .line 407
    .line 408
    move-result-object v8

    .line 409
    instance-of v9, v8, LV0/U$a;

    .line 410
    .line 411
    if-eqz v9, :cond_12

    .line 412
    .line 413
    iget-object v2, v4, LK/K;->U:LV0/i0;

    .line 414
    .line 415
    check-cast v8, LV0/U$a;

    .line 416
    .line 417
    if-eqz v7, :cond_4

    .line 418
    .line 419
    new-instance v1, LK/I;

    .line 420
    .line 421
    invoke-direct {v1, v8, v3, v2}, LK/I;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v0, v1}, LS0/f;->d(Loi/l;)Llh/f;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    goto/16 :goto_10

    .line 429
    .line 430
    :cond_4
    if-eqz v2, :cond_5

    .line 431
    .line 432
    iget-wide v9, v2, LV0/i0;->a:J

    .line 433
    .line 434
    invoke-static {v9, v10, v5}, LV0/y;->b(JF)J

    .line 435
    .line 436
    .line 437
    move-result-wide v9

    .line 438
    new-instance v5, LV0/r;

    .line 439
    .line 440
    const/4 v11, 0x5

    .line 441
    invoke-direct {v5, v9, v10, v11}, LV0/r;-><init>(JI)V

    .line 442
    .line 443
    .line 444
    move v9, v1

    .line 445
    goto :goto_3

    .line 446
    :cond_5
    move v9, v3

    .line 447
    const/4 v5, 0x0

    .line 448
    :goto_3
    iget-object v10, v8, LV0/U$a;->a:LV0/k;

    .line 449
    .line 450
    invoke-virtual {v10}, LV0/k;->a()LU0/d;

    .line 451
    .line 452
    .line 453
    move-result-object v10

    .line 454
    iget-object v11, v4, LK/K;->Q:LK/B;

    .line 455
    .line 456
    if-nez v11, :cond_6

    .line 457
    .line 458
    new-instance v11, LK/B;

    .line 459
    .line 460
    invoke-direct {v11, v3}, LK/B;-><init>(I)V

    .line 461
    .line 462
    .line 463
    iput-object v11, v4, LK/K;->Q:LK/B;

    .line 464
    .line 465
    :cond_6
    iget-object v11, v4, LK/K;->Q:LK/B;

    .line 466
    .line 467
    invoke-static {v11}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 468
    .line 469
    .line 470
    iget-object v12, v11, LK/B;->d:LV0/k;

    .line 471
    .line 472
    if-nez v12, :cond_7

    .line 473
    .line 474
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 475
    .line 476
    .line 477
    move-result-object v12

    .line 478
    iput-object v12, v11, LK/B;->d:LV0/k;

    .line 479
    .line 480
    :cond_7
    invoke-virtual {v12}, LV0/k;->reset()V

    .line 481
    .line 482
    .line 483
    invoke-static {v12, v10}, LV0/X;->H(LV0/X;LU0/d;)V

    .line 484
    .line 485
    .line 486
    iget-object v11, v8, LV0/U$a;->a:LV0/k;

    .line 487
    .line 488
    invoke-virtual {v12, v12, v11, v3}, LV0/k;->b(LV0/X;LV0/X;I)Z

    .line 489
    .line 490
    .line 491
    new-instance v11, Lkotlin/jvm/internal/F;

    .line 492
    .line 493
    invoke-direct {v11}, Lkotlin/jvm/internal/F;-><init>()V

    .line 494
    .line 495
    .line 496
    iget v13, v10, LU0/d;->c:F

    .line 497
    .line 498
    move/from16 p0, v6

    .line 499
    .line 500
    iget v6, v10, LU0/d;->a:F

    .line 501
    .line 502
    sub-float/2addr v13, v6

    .line 503
    move-wide/from16 v32, v14

    .line 504
    .line 505
    float-to-double v14, v13

    .line 506
    invoke-static {v14, v15}, Ljava/lang/Math;->ceil(D)D

    .line 507
    .line 508
    .line 509
    move-result-wide v13

    .line 510
    double-to-float v13, v13

    .line 511
    float-to-int v13, v13

    .line 512
    iget v14, v10, LU0/d;->d:F

    .line 513
    .line 514
    iget v15, v10, LU0/d;->b:F

    .line 515
    .line 516
    sub-float/2addr v14, v15

    .line 517
    move-object/from16 v26, v2

    .line 518
    .line 519
    float-to-double v1, v14

    .line 520
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 521
    .line 522
    .line 523
    move-result-wide v1

    .line 524
    double-to-float v1, v1

    .line 525
    float-to-int v1, v1

    .line 526
    int-to-long v13, v13

    .line 527
    shl-long v13, v13, p0

    .line 528
    .line 529
    int-to-long v1, v1

    .line 530
    and-long v1, v1, v32

    .line 531
    .line 532
    or-long/2addr v1, v13

    .line 533
    iget-object v4, v4, LK/K;->Q:LK/B;

    .line 534
    .line 535
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 536
    .line 537
    .line 538
    iget-object v13, v4, LK/B;->a:LV0/g;

    .line 539
    .line 540
    iget-object v14, v4, LK/B;->b:LV0/b;

    .line 541
    .line 542
    if-eqz v13, :cond_8

    .line 543
    .line 544
    invoke-virtual {v13}, LV0/g;->a()I

    .line 545
    .line 546
    .line 547
    move-result v7

    .line 548
    new-instance v3, LV0/P;

    .line 549
    .line 550
    invoke-direct {v3, v7}, LV0/P;-><init>(I)V

    .line 551
    .line 552
    .line 553
    goto :goto_4

    .line 554
    :cond_8
    const/4 v3, 0x0

    .line 555
    :goto_4
    if-nez v3, :cond_9

    .line 556
    .line 557
    goto :goto_5

    .line 558
    :cond_9
    iget v3, v3, LV0/P;->a:I

    .line 559
    .line 560
    if-nez v3, :cond_a

    .line 561
    .line 562
    goto :goto_8

    .line 563
    :cond_a
    :goto_5
    if-eqz v13, :cond_b

    .line 564
    .line 565
    invoke-virtual {v13}, LV0/g;->a()I

    .line 566
    .line 567
    .line 568
    move-result v3

    .line 569
    new-instance v7, LV0/P;

    .line 570
    .line 571
    invoke-direct {v7, v3}, LV0/P;-><init>(I)V

    .line 572
    .line 573
    .line 574
    goto :goto_6

    .line 575
    :cond_b
    const/4 v7, 0x0

    .line 576
    :goto_6
    if-nez v7, :cond_c

    .line 577
    .line 578
    goto :goto_7

    .line 579
    :cond_c
    iget v3, v7, LV0/P;->a:I

    .line 580
    .line 581
    if-eq v9, v3, :cond_d

    .line 582
    .line 583
    :goto_7
    const/4 v3, 0x0

    .line 584
    goto :goto_9

    .line 585
    :cond_d
    :goto_8
    const/4 v3, 0x1

    .line 586
    :goto_9
    if-eqz v13, :cond_e

    .line 587
    .line 588
    if-eqz v14, :cond_e

    .line 589
    .line 590
    iget-object v7, v0, LS0/f;->a:LS0/b;

    .line 591
    .line 592
    invoke-interface {v7}, LS0/b;->c()J

    .line 593
    .line 594
    .line 595
    move-result-wide v16

    .line 596
    move-wide/from16 v34, v1

    .line 597
    .line 598
    shr-long v1, v16, p0

    .line 599
    .line 600
    long-to-int v1, v1

    .line 601
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 602
    .line 603
    .line 604
    move-result v1

    .line 605
    iget-object v2, v13, LV0/g;->a:Landroid/graphics/Bitmap;

    .line 606
    .line 607
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 608
    .line 609
    .line 610
    move-result v7

    .line 611
    int-to-float v7, v7

    .line 612
    cmpl-float v1, v1, v7

    .line 613
    .line 614
    if-gtz v1, :cond_f

    .line 615
    .line 616
    iget-object v1, v0, LS0/f;->a:LS0/b;

    .line 617
    .line 618
    invoke-interface {v1}, LS0/b;->c()J

    .line 619
    .line 620
    .line 621
    move-result-wide v16

    .line 622
    move-object v7, v2

    .line 623
    and-long v1, v16, v32

    .line 624
    .line 625
    long-to-int v1, v1

    .line 626
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 627
    .line 628
    .line 629
    move-result v1

    .line 630
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    .line 631
    .line 632
    .line 633
    move-result v2

    .line 634
    int-to-float v2, v2

    .line 635
    cmpl-float v1, v1, v2

    .line 636
    .line 637
    if-gtz v1, :cond_f

    .line 638
    .line 639
    if-nez v3, :cond_10

    .line 640
    .line 641
    goto :goto_a

    .line 642
    :cond_e
    move-wide/from16 v34, v1

    .line 643
    .line 644
    :cond_f
    :goto_a
    shr-long v1, v34, p0

    .line 645
    .line 646
    long-to-int v1, v1

    .line 647
    and-long v2, v34, v32

    .line 648
    .line 649
    long-to-int v2, v2

    .line 650
    invoke-static {v1, v2, v9}, Lcom/apple/android/music/library3/librarypin/o;->b(III)LV0/g;

    .line 651
    .line 652
    .line 653
    move-result-object v13

    .line 654
    iput-object v13, v4, LK/B;->a:LV0/g;

    .line 655
    .line 656
    invoke-static {v13}, Lla/f0;->b(LV0/g;)LV0/b;

    .line 657
    .line 658
    .line 659
    move-result-object v14

    .line 660
    iput-object v14, v4, LK/B;->b:LV0/b;

    .line 661
    .line 662
    :cond_10
    iget-object v1, v4, LK/B;->c:LX0/a;

    .line 663
    .line 664
    if-nez v1, :cond_11

    .line 665
    .line 666
    new-instance v1, LX0/a;

    .line 667
    .line 668
    invoke-direct {v1}, LX0/a;-><init>()V

    .line 669
    .line 670
    .line 671
    iput-object v1, v4, LK/B;->c:LX0/a;

    .line 672
    .line 673
    :cond_11
    invoke-static/range {v34 .. v35}, LO1/m;->c(J)J

    .line 674
    .line 675
    .line 676
    move-result-wide v2

    .line 677
    iget-object v4, v0, LS0/f;->a:LS0/b;

    .line 678
    .line 679
    invoke-interface {v4}, LS0/b;->getLayoutDirection()LO1/n;

    .line 680
    .line 681
    .line 682
    move-result-object v4

    .line 683
    iget-object v7, v1, LX0/a;->a:LX0/a$a;

    .line 684
    .line 685
    iget-object v9, v7, LX0/a$a;->a:LO1/c;

    .line 686
    .line 687
    move-object/from16 v36, v1

    .line 688
    .line 689
    iget-object v1, v7, LX0/a$a;->b:LO1/n;

    .line 690
    .line 691
    move-object/from16 p1, v5

    .line 692
    .line 693
    iget-object v5, v7, LX0/a$a;->c:LV0/x;

    .line 694
    .line 695
    move-object/from16 v17, v10

    .line 696
    .line 697
    move-object/from16 v18, v11

    .line 698
    .line 699
    iget-wide v10, v7, LX0/a$a;->d:J

    .line 700
    .line 701
    iput-object v0, v7, LX0/a$a;->a:LO1/c;

    .line 702
    .line 703
    iput-object v4, v7, LX0/a$a;->b:LO1/n;

    .line 704
    .line 705
    iput-object v14, v7, LX0/a$a;->c:LV0/x;

    .line 706
    .line 707
    iput-wide v2, v7, LX0/a$a;->d:J

    .line 708
    .line 709
    invoke-virtual {v14}, LV0/b;->save()V

    .line 710
    .line 711
    .line 712
    sget-wide v37, LV0/y;->b:J

    .line 713
    .line 714
    const/16 v43, 0x0

    .line 715
    .line 716
    const/16 v45, 0x3a

    .line 717
    .line 718
    const-wide/16 v39, 0x0

    .line 719
    .line 720
    const/16 v44, 0x0

    .line 721
    .line 722
    move-wide/from16 v41, v2

    .line 723
    .line 724
    invoke-static/range {v36 .. v45}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 725
    .line 726
    .line 727
    move-object/from16 v2, v36

    .line 728
    .line 729
    neg-float v3, v6

    .line 730
    neg-float v4, v15

    .line 731
    iget-object v6, v2, LX0/a;->b:LX0/a$b;

    .line 732
    .line 733
    iget-object v15, v6, LX0/a$b;->a:LX0/b;

    .line 734
    .line 735
    invoke-virtual {v15, v3, v4}, LX0/b;->a(FF)V

    .line 736
    .line 737
    .line 738
    :try_start_0
    iget-object v8, v8, LV0/U$a;->a:LV0/k;

    .line 739
    .line 740
    new-instance v20, LX0/j;

    .line 741
    .line 742
    const/16 v21, 0x0

    .line 743
    .line 744
    const/16 v22, 0x0

    .line 745
    .line 746
    const/16 v25, 0x1e

    .line 747
    .line 748
    const/16 v24, 0x0

    .line 749
    .line 750
    invoke-direct/range {v20 .. v25}, LX0/j;-><init>(IIFFI)V

    .line 751
    .line 752
    .line 753
    const/16 v27, 0x0

    .line 754
    .line 755
    const/16 v29, 0x0

    .line 756
    .line 757
    const/16 v30, 0x0

    .line 758
    .line 759
    const/16 v31, 0x34

    .line 760
    .line 761
    move-object/from16 v24, v2

    .line 762
    .line 763
    move-object/from16 v25, v8

    .line 764
    .line 765
    move-object/from16 v28, v20

    .line 766
    .line 767
    invoke-static/range {v24 .. v31}, LX0/e;->A(LX0/e;LV0/X;LV0/v;FLX0/f;LV0/z;II)V

    .line 768
    .line 769
    .line 770
    move-object/from16 v36, v24

    .line 771
    .line 772
    invoke-interface/range {v36 .. v36}, LX0/e;->c()J

    .line 773
    .line 774
    .line 775
    move-result-wide v15

    .line 776
    move-object v2, v14

    .line 777
    shr-long v14, v15, p0

    .line 778
    .line 779
    long-to-int v8, v14

    .line 780
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 781
    .line 782
    .line 783
    move-result v8

    .line 784
    const/4 v14, 0x1

    .line 785
    int-to-float v14, v14

    .line 786
    add-float/2addr v8, v14

    .line 787
    invoke-interface/range {v36 .. v36}, LX0/e;->c()J

    .line 788
    .line 789
    .line 790
    move-result-wide v15

    .line 791
    move/from16 v19, v14

    .line 792
    .line 793
    shr-long v14, v15, p0

    .line 794
    .line 795
    long-to-int v14, v14

    .line 796
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 797
    .line 798
    .line 799
    move-result v14

    .line 800
    div-float/2addr v8, v14

    .line 801
    invoke-interface/range {v36 .. v36}, LX0/e;->c()J

    .line 802
    .line 803
    .line 804
    move-result-wide v14

    .line 805
    and-long v14, v14, v32

    .line 806
    .line 807
    long-to-int v14, v14

    .line 808
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 809
    .line 810
    .line 811
    move-result v14

    .line 812
    add-float v14, v14, v19

    .line 813
    .line 814
    invoke-interface/range {v36 .. v36}, LX0/e;->c()J

    .line 815
    .line 816
    .line 817
    move-result-wide v15

    .line 818
    move/from16 p0, v14

    .line 819
    .line 820
    and-long v14, v15, v32

    .line 821
    .line 822
    long-to-int v14, v14

    .line 823
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 824
    .line 825
    .line 826
    move-result v14

    .line 827
    div-float v14, p0, v14

    .line 828
    .line 829
    move-object/from16 v25, v12

    .line 830
    .line 831
    move-object/from16 p0, v13

    .line 832
    .line 833
    invoke-interface/range {v36 .. v36}, LX0/e;->t()J

    .line 834
    .line 835
    .line 836
    move-result-wide v12

    .line 837
    move-wide v15, v10

    .line 838
    invoke-virtual {v6}, LX0/a$b;->d()J

    .line 839
    .line 840
    .line 841
    move-result-wide v10

    .line 842
    invoke-virtual {v6}, LX0/a$b;->a()LV0/x;

    .line 843
    .line 844
    .line 845
    move-result-object v19

    .line 846
    invoke-interface/range {v19 .. v19}, LV0/x;->save()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 847
    .line 848
    .line 849
    move-object/from16 v19, v2

    .line 850
    .line 851
    :try_start_1
    iget-object v2, v6, LX0/a$b;->a:LX0/b;

    .line 852
    .line 853
    invoke-virtual {v2, v8, v14, v12, v13}, LX0/b;->b(FFJ)V

    .line 854
    .line 855
    .line 856
    const/16 v29, 0x0

    .line 857
    .line 858
    const/16 v30, 0x0

    .line 859
    .line 860
    const/16 v31, 0x1c

    .line 861
    .line 862
    const/16 v27, 0x0

    .line 863
    .line 864
    const/16 v28, 0x0

    .line 865
    .line 866
    move-object/from16 v24, v36

    .line 867
    .line 868
    invoke-static/range {v24 .. v31}, LX0/e;->A(LX0/e;LV0/X;LV0/v;FLX0/f;LV0/z;II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 869
    .line 870
    .line 871
    :try_start_2
    invoke-virtual {v6}, LX0/a$b;->a()LV0/x;

    .line 872
    .line 873
    .line 874
    move-result-object v2

    .line 875
    invoke-interface {v2}, LV0/x;->g()V

    .line 876
    .line 877
    .line 878
    invoke-virtual {v6, v10, v11}, LX0/a$b;->h(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 879
    .line 880
    .line 881
    iget-object v2, v6, LX0/a$b;->a:LX0/b;

    .line 882
    .line 883
    neg-float v3, v3

    .line 884
    neg-float v4, v4

    .line 885
    invoke-virtual {v2, v3, v4}, LX0/b;->a(FF)V

    .line 886
    .line 887
    .line 888
    invoke-virtual/range {v19 .. v19}, LV0/b;->g()V

    .line 889
    .line 890
    .line 891
    iput-object v9, v7, LX0/a$a;->a:LO1/c;

    .line 892
    .line 893
    iput-object v1, v7, LX0/a$a;->b:LO1/n;

    .line 894
    .line 895
    iput-object v5, v7, LX0/a$a;->c:LV0/x;

    .line 896
    .line 897
    move-wide v1, v15

    .line 898
    iput-wide v1, v7, LX0/a$a;->d:J

    .line 899
    .line 900
    invoke-virtual/range {p0 .. p0}, LV0/g;->b()V

    .line 901
    .line 902
    .line 903
    move-object/from16 v13, p0

    .line 904
    .line 905
    move-object/from16 v1, v18

    .line 906
    .line 907
    iput-object v13, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 908
    .line 909
    new-instance v16, LK/J;

    .line 910
    .line 911
    move-object/from16 v21, p1

    .line 912
    .line 913
    move-wide/from16 v19, v34

    .line 914
    .line 915
    invoke-direct/range {v16 .. v21}, LK/J;-><init>(LU0/d;Lkotlin/jvm/internal/F;JLV0/r;)V

    .line 916
    .line 917
    .line 918
    move-object/from16 v1, v16

    .line 919
    .line 920
    invoke-virtual {v0, v1}, LS0/f;->d(Loi/l;)Llh/f;

    .line 921
    .line 922
    .line 923
    move-result-object v0

    .line 924
    goto/16 :goto_10

    .line 925
    .line 926
    :catchall_0
    move-exception v0

    .line 927
    goto :goto_b

    .line 928
    :catchall_1
    move-exception v0

    .line 929
    :try_start_3
    invoke-virtual {v6}, LX0/a$b;->a()LV0/x;

    .line 930
    .line 931
    .line 932
    move-result-object v1

    .line 933
    invoke-interface {v1}, LV0/x;->g()V

    .line 934
    .line 935
    .line 936
    invoke-virtual {v6, v10, v11}, LX0/a$b;->h(J)V

    .line 937
    .line 938
    .line 939
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 940
    :goto_b
    iget-object v1, v6, LX0/a$b;->a:LX0/b;

    .line 941
    .line 942
    neg-float v2, v3

    .line 943
    neg-float v3, v4

    .line 944
    invoke-virtual {v1, v2, v3}, LX0/b;->a(FF)V

    .line 945
    .line 946
    .line 947
    throw v0

    .line 948
    :cond_12
    instance-of v1, v8, LV0/U$c;

    .line 949
    .line 950
    if-eqz v1, :cond_17

    .line 951
    .line 952
    iget-object v1, v4, LK/K;->U:LV0/i0;

    .line 953
    .line 954
    check-cast v8, LV0/U$c;

    .line 955
    .line 956
    iget-object v3, v8, LV0/U$c;->a:LU0/e;

    .line 957
    .line 958
    invoke-static {v3}, LEi/N;->f(LU0/e;)Z

    .line 959
    .line 960
    .line 961
    move-result v3

    .line 962
    iget-object v5, v8, LV0/U$c;->a:LU0/e;

    .line 963
    .line 964
    if-eqz v3, :cond_13

    .line 965
    .line 966
    iget-wide v3, v5, LU0/e;->e:J

    .line 967
    .line 968
    new-instance v8, LX0/j;

    .line 969
    .line 970
    const/4 v9, 0x0

    .line 971
    const/16 v13, 0x1e

    .line 972
    .line 973
    const/4 v12, 0x0

    .line 974
    const/4 v10, 0x0

    .line 975
    invoke-direct/range {v8 .. v13}, LX0/j;-><init>(IIFFI)V

    .line 976
    .line 977
    .line 978
    new-instance v5, LK/G;

    .line 979
    .line 980
    move-object v10, v1

    .line 981
    move v13, v2

    .line 982
    move v9, v7

    .line 983
    move v14, v11

    .line 984
    move-wide/from16 v15, v16

    .line 985
    .line 986
    move-wide/from16 v17, v18

    .line 987
    .line 988
    move-wide v11, v3

    .line 989
    move-object/from16 v19, v8

    .line 990
    .line 991
    move-object v8, v5

    .line 992
    invoke-direct/range {v8 .. v19}, LK/G;-><init>(ZLV0/i0;JFFJJLX0/j;)V

    .line 993
    .line 994
    .line 995
    invoke-virtual {v0, v8}, LS0/f;->d(Loi/l;)Llh/f;

    .line 996
    .line 997
    .line 998
    move-result-object v0

    .line 999
    goto/16 :goto_10

    .line 1000
    .line 1001
    :cond_13
    move v9, v7

    .line 1002
    iget-object v2, v4, LK/K;->Q:LK/B;

    .line 1003
    .line 1004
    if-nez v2, :cond_14

    .line 1005
    .line 1006
    new-instance v2, LK/B;

    .line 1007
    .line 1008
    const/4 v3, 0x0

    .line 1009
    invoke-direct {v2, v3}, LK/B;-><init>(I)V

    .line 1010
    .line 1011
    .line 1012
    iput-object v2, v4, LK/K;->Q:LK/B;

    .line 1013
    .line 1014
    :cond_14
    iget-object v2, v4, LK/K;->Q:LK/B;

    .line 1015
    .line 1016
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1017
    .line 1018
    .line 1019
    iget-object v3, v2, LK/B;->d:LV0/k;

    .line 1020
    .line 1021
    if-nez v3, :cond_15

    .line 1022
    .line 1023
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v3

    .line 1027
    iput-object v3, v2, LK/B;->d:LV0/k;

    .line 1028
    .line 1029
    :cond_15
    invoke-virtual {v3}, LV0/k;->reset()V

    .line 1030
    .line 1031
    .line 1032
    invoke-static {v3, v5}, LV0/X;->F(LV0/X;LU0/e;)V

    .line 1033
    .line 1034
    .line 1035
    if-nez v9, :cond_16

    .line 1036
    .line 1037
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v2

    .line 1041
    invoke-virtual {v5}, LU0/e;->b()F

    .line 1042
    .line 1043
    .line 1044
    move-result v4

    .line 1045
    sub-float/2addr v4, v11

    .line 1046
    invoke-virtual {v5}, LU0/e;->a()F

    .line 1047
    .line 1048
    .line 1049
    move-result v6

    .line 1050
    sub-float v12, v6, v11

    .line 1051
    .line 1052
    iget-wide v6, v5, LU0/e;->e:J

    .line 1053
    .line 1054
    invoke-static {v6, v7, v11}, LK/E;->b(JF)J

    .line 1055
    .line 1056
    .line 1057
    move-result-wide v13

    .line 1058
    iget-wide v6, v5, LU0/e;->f:J

    .line 1059
    .line 1060
    invoke-static {v6, v7, v11}, LK/E;->b(JF)J

    .line 1061
    .line 1062
    .line 1063
    move-result-wide v15

    .line 1064
    iget-wide v6, v5, LU0/e;->h:J

    .line 1065
    .line 1066
    invoke-static {v6, v7, v11}, LK/E;->b(JF)J

    .line 1067
    .line 1068
    .line 1069
    move-result-wide v19

    .line 1070
    iget-wide v5, v5, LU0/e;->g:J

    .line 1071
    .line 1072
    invoke-static {v5, v6, v11}, LK/E;->b(JF)J

    .line 1073
    .line 1074
    .line 1075
    move-result-wide v17

    .line 1076
    new-instance v8, LU0/e;

    .line 1077
    .line 1078
    move v10, v11

    .line 1079
    move v9, v11

    .line 1080
    move v11, v4

    .line 1081
    invoke-direct/range {v8 .. v20}, LU0/e;-><init>(FFFFJJJJ)V

    .line 1082
    .line 1083
    .line 1084
    invoke-static {v2, v8}, LV0/X;->F(LV0/X;LU0/e;)V

    .line 1085
    .line 1086
    .line 1087
    const/4 v4, 0x0

    .line 1088
    invoke-virtual {v3, v3, v2, v4}, LV0/k;->b(LV0/X;LV0/X;I)Z

    .line 1089
    .line 1090
    .line 1091
    goto :goto_c

    .line 1092
    :cond_16
    const/4 v4, 0x0

    .line 1093
    :goto_c
    new-instance v2, LK/H;

    .line 1094
    .line 1095
    invoke-direct {v2, v3, v4, v1}, LK/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1096
    .line 1097
    .line 1098
    invoke-virtual {v0, v2}, LS0/f;->d(Loi/l;)Llh/f;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v0

    .line 1102
    goto :goto_10

    .line 1103
    :cond_17
    move v9, v7

    .line 1104
    move-wide/from16 v15, v16

    .line 1105
    .line 1106
    move-wide/from16 v17, v18

    .line 1107
    .line 1108
    instance-of v1, v8, LV0/U$b;

    .line 1109
    .line 1110
    if-eqz v1, :cond_1b

    .line 1111
    .line 1112
    iget-object v1, v4, LK/K;->U:LV0/i0;

    .line 1113
    .line 1114
    if-eqz v9, :cond_18

    .line 1115
    .line 1116
    const-wide/16 v2, 0x0

    .line 1117
    .line 1118
    move-wide/from16 v21, v2

    .line 1119
    .line 1120
    goto :goto_d

    .line 1121
    :cond_18
    move-wide/from16 v21, v15

    .line 1122
    .line 1123
    :goto_d
    if-eqz v9, :cond_19

    .line 1124
    .line 1125
    iget-object v2, v0, LS0/f;->a:LS0/b;

    .line 1126
    .line 1127
    invoke-interface {v2}, LS0/b;->c()J

    .line 1128
    .line 1129
    .line 1130
    move-result-wide v18

    .line 1131
    move-wide/from16 v23, v18

    .line 1132
    .line 1133
    goto :goto_e

    .line 1134
    :cond_19
    move-wide/from16 v23, v17

    .line 1135
    .line 1136
    :goto_e
    if-eqz v9, :cond_1a

    .line 1137
    .line 1138
    sget-object v2, LX0/i;->a:LX0/i;

    .line 1139
    .line 1140
    move-object/from16 v25, v2

    .line 1141
    .line 1142
    goto :goto_f

    .line 1143
    :cond_1a
    new-instance v8, LX0/j;

    .line 1144
    .line 1145
    const/4 v9, 0x0

    .line 1146
    const/4 v10, 0x0

    .line 1147
    const/4 v12, 0x0

    .line 1148
    const/16 v13, 0x1e

    .line 1149
    .line 1150
    invoke-direct/range {v8 .. v13}, LX0/j;-><init>(IIFFI)V

    .line 1151
    .line 1152
    .line 1153
    move-object/from16 v25, v8

    .line 1154
    .line 1155
    :goto_f
    new-instance v19, LK/C;

    .line 1156
    .line 1157
    move-object/from16 v20, v1

    .line 1158
    .line 1159
    invoke-direct/range {v19 .. v25}, LK/C;-><init>(LV0/i0;JJLX0/f;)V

    .line 1160
    .line 1161
    .line 1162
    move-object/from16 v1, v19

    .line 1163
    .line 1164
    invoke-virtual {v0, v1}, LS0/f;->d(Loi/l;)Llh/f;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v0

    .line 1168
    goto :goto_10

    .line 1169
    :cond_1b
    new-instance v0, Lai/n;

    .line 1170
    .line 1171
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1172
    .line 1173
    .line 1174
    throw v0

    .line 1175
    :cond_1c
    new-instance v1, LK/D;

    .line 1176
    .line 1177
    const/4 v3, 0x0

    .line 1178
    invoke-direct {v1, v3}, LK/D;-><init>(I)V

    .line 1179
    .line 1180
    .line 1181
    invoke-virtual {v0, v1}, LS0/f;->d(Loi/l;)Llh/f;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v0

    .line 1185
    :goto_10
    return-object v0

    .line 1186
    nop

    .line 1187
    :pswitch_data_0
    .packed-switch 0x0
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
