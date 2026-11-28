.class public final synthetic LS/B0;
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
    iput p2, p0, LS/B0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS/B0;->b:Ljava/lang/Object;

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
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    iget-object v4, v0, LS/B0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget v0, v0, LS/B0;->a:I

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    move-object/from16 v5, p1

    .line 14
    .line 15
    check-cast v5, LX0/e;

    .line 16
    .line 17
    const-string v0, "$this$onDrawBehind"

    .line 18
    .line 19
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v5}, LX0/e;->c()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    const/16 v2, 0x20

    .line 27
    .line 28
    shr-long/2addr v0, v2

    .line 29
    long-to-int v0, v0

    .line 30
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/high16 v1, 0x40000000    # 2.0f

    .line 35
    .line 36
    div-float v7, v0, v1

    .line 37
    .line 38
    move-object v6, v4

    .line 39
    check-cast v6, LV0/Z;

    .line 40
    .line 41
    const/4 v10, 0x0

    .line 42
    const/4 v11, 0x0

    .line 43
    const-wide/16 v8, 0x0

    .line 44
    .line 45
    const/16 v12, 0x7c

    .line 46
    .line 47
    invoke-static/range {v5 .. v12}, LX0/e;->M1(LX0/e;LV0/v;FJLX0/i;II)V

    .line 48
    .line 49
    .line 50
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object v0

    .line 53
    :pswitch_0
    move-object/from16 v0, p1

    .line 54
    .line 55
    check-cast v0, Ljava/lang/Throwable;

    .line 56
    .line 57
    sget v0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->U0:I

    .line 58
    .line 59
    check-cast v4, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;

    .line 60
    .line 61
    invoke-virtual {v4}, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->Z0()V

    .line 62
    .line 63
    .line 64
    invoke-static {v4}, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->Y0(Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;)V

    .line 65
    .line 66
    .line 67
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object v0

    .line 70
    :pswitch_1
    check-cast v4, LY7/d;

    .line 71
    .line 72
    move-object/from16 v0, p1

    .line 73
    .line 74
    check-cast v0, Landroid/view/View;

    .line 75
    .line 76
    invoke-static {v4, v0}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->J(LY7/d;Landroid/view/View;)Lkotlin/Unit;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    return-object v0

    .line 81
    :pswitch_2
    move-object/from16 v0, p1

    .line 82
    .line 83
    check-cast v0, Lw6/c;

    .line 84
    .line 85
    sget v1, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 86
    .line 87
    if-eqz v0, :cond_0

    .line 88
    .line 89
    iget-object v1, v0, Lw6/c;->a:Lw6/c$a;

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    move-object v1, v2

    .line 93
    :goto_0
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    if-eqz v0, :cond_1

    .line 97
    .line 98
    iget-object v2, v0, Lw6/c;->a:Lw6/c$a;

    .line 99
    .line 100
    :cond_1
    sget-object v0, Lw6/c$a;->ENTITY_CHANGE_EVENT:Lw6/c$a;

    .line 101
    .line 102
    if-ne v2, v0, :cond_2

    .line 103
    .line 104
    check-cast v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 105
    .line 106
    invoke-interface {v4, v3}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 107
    .line 108
    .line 109
    :cond_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    .line 111
    return-object v0

    .line 112
    :pswitch_3
    check-cast v4, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 113
    .line 114
    move-object/from16 v0, p1

    .line 115
    .line 116
    check-cast v0, Lcom/apple/android/music/common/v0;

    .line 117
    .line 118
    invoke-static {v4, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->f1(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/common/v0;)Lkotlin/Unit;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    return-object v0

    .line 123
    :pswitch_4
    move-object/from16 v0, p1

    .line 124
    .line 125
    check-cast v0, Lm1/y0$a;

    .line 126
    .line 127
    check-cast v4, Ljava/util/ArrayList;

    .line 128
    .line 129
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    move v5, v1

    .line 134
    :goto_1
    if-ge v5, v2, :cond_3

    .line 135
    .line 136
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    check-cast v6, Lm1/y0;

    .line 141
    .line 142
    invoke-static {v0, v6, v1, v1}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 143
    .line 144
    .line 145
    add-int/2addr v5, v3

    .line 146
    goto :goto_1

    .line 147
    :cond_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object v0

    .line 150
    :pswitch_5
    move-object/from16 v0, p1

    .line 151
    .line 152
    check-cast v0, Ljava/lang/Float;

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    neg-float v0, v0

    .line 159
    const/4 v5, 0x0

    .line 160
    cmpg-float v6, v0, v5

    .line 161
    .line 162
    check-cast v4, LU/L;

    .line 163
    .line 164
    if-gez v6, :cond_4

    .line 165
    .line 166
    invoke-virtual {v4}, LU/L;->d()Z

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    if-eqz v6, :cond_5

    .line 171
    .line 172
    :cond_4
    cmpl-float v6, v0, v5

    .line 173
    .line 174
    if-lez v6, :cond_6

    .line 175
    .line 176
    invoke-virtual {v4}, LU/L;->c()Z

    .line 177
    .line 178
    .line 179
    move-result v6

    .line 180
    if-nez v6, :cond_6

    .line 181
    .line 182
    :cond_5
    move v0, v5

    .line 183
    goto/16 :goto_9

    .line 184
    .line 185
    :cond_6
    iget v6, v4, LU/L;->h:F

    .line 186
    .line 187
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 188
    .line 189
    .line 190
    move-result v6

    .line 191
    const/high16 v7, 0x3f000000    # 0.5f

    .line 192
    .line 193
    cmpg-float v6, v6, v7

    .line 194
    .line 195
    if-gtz v6, :cond_7

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_7
    const-string v6, "entered drag with non-zero pending scroll"

    .line 199
    .line 200
    invoke-static {v6}, LR/d;->c(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    :goto_2
    iput-boolean v3, v4, LU/L;->d:Z

    .line 204
    .line 205
    iget v6, v4, LU/L;->h:F

    .line 206
    .line 207
    add-float/2addr v6, v0

    .line 208
    iput v6, v4, LU/L;->h:F

    .line 209
    .line 210
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    cmpl-float v6, v6, v7

    .line 215
    .line 216
    if-lez v6, :cond_1a

    .line 217
    .line 218
    iget v6, v4, LU/L;->h:F

    .line 219
    .line 220
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 221
    .line 222
    .line 223
    move-result v8

    .line 224
    iget-object v9, v4, LU/L;->f:Lz0/C0;

    .line 225
    .line 226
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v9

    .line 230
    check-cast v9, LU/z;

    .line 231
    .line 232
    iget-boolean v10, v4, LU/L;->b:Z

    .line 233
    .line 234
    xor-int/2addr v10, v3

    .line 235
    invoke-virtual {v9, v8, v10}, LU/z;->p(IZ)LU/z;

    .line 236
    .line 237
    .line 238
    move-result-object v9

    .line 239
    if-eqz v9, :cond_9

    .line 240
    .line 241
    iget-object v10, v4, LU/L;->c:LU/z;

    .line 242
    .line 243
    if-eqz v10, :cond_9

    .line 244
    .line 245
    invoke-virtual {v10, v8, v3}, LU/z;->p(IZ)LU/z;

    .line 246
    .line 247
    .line 248
    move-result-object v8

    .line 249
    if-eqz v8, :cond_8

    .line 250
    .line 251
    iput-object v8, v4, LU/L;->c:LU/z;

    .line 252
    .line 253
    goto :goto_3

    .line 254
    :cond_8
    move-object v9, v2

    .line 255
    :cond_9
    :goto_3
    const/4 v8, -0x1

    .line 256
    iget-object v10, v4, LU/L;->q:LU/J;

    .line 257
    .line 258
    iget-object v11, v4, LU/L;->a:LU/a;

    .line 259
    .line 260
    if-eqz v9, :cond_11

    .line 261
    .line 262
    iget-boolean v12, v4, LU/L;->b:Z

    .line 263
    .line 264
    invoke-virtual {v4, v9, v12, v3}, LU/L;->g(LU/z;ZZ)V

    .line 265
    .line 266
    .line 267
    iget-object v12, v4, LU/L;->v:Lz0/t0;

    .line 268
    .line 269
    invoke-static {v12}, LW/B0;->b(Lz0/t0;)V

    .line 270
    .line 271
    .line 272
    iget v12, v4, LU/L;->h:F

    .line 273
    .line 274
    sub-float/2addr v6, v12

    .line 275
    iget-boolean v12, v4, LU/L;->j:Z

    .line 276
    .line 277
    if-eqz v12, :cond_1a

    .line 278
    .line 279
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v9}, LU/z;->h()Ljava/util/List;

    .line 283
    .line 284
    .line 285
    move-result-object v12

    .line 286
    check-cast v12, Ljava/util/Collection;

    .line 287
    .line 288
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 289
    .line 290
    .line 291
    move-result v12

    .line 292
    if-nez v12, :cond_10

    .line 293
    .line 294
    cmpg-float v12, v6, v5

    .line 295
    .line 296
    if-gez v12, :cond_a

    .line 297
    .line 298
    move v1, v3

    .line 299
    :cond_a
    invoke-static {v9, v1}, LU/a;->a(LU/w;Z)I

    .line 300
    .line 301
    .line 302
    move-result v13

    .line 303
    if-ltz v13, :cond_10

    .line 304
    .line 305
    invoke-virtual {v9}, LU/z;->k()I

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    if-ge v13, v3, :cond_10

    .line 310
    .line 311
    iget v3, v11, LU/a;->a:I

    .line 312
    .line 313
    if-eq v13, v3, :cond_e

    .line 314
    .line 315
    iget-boolean v3, v11, LU/a;->c:Z

    .line 316
    .line 317
    if-eq v3, v1, :cond_c

    .line 318
    .line 319
    iput v8, v11, LU/a;->a:I

    .line 320
    .line 321
    iget-object v3, v11, LU/a;->b:LW/f0$b;

    .line 322
    .line 323
    if-eqz v3, :cond_b

    .line 324
    .line 325
    invoke-interface {v3}, LW/f0$b;->cancel()V

    .line 326
    .line 327
    .line 328
    :cond_b
    iput-object v2, v11, LU/a;->b:LW/f0$b;

    .line 329
    .line 330
    :cond_c
    iput-boolean v1, v11, LU/a;->c:Z

    .line 331
    .line 332
    iput v13, v11, LU/a;->a:I

    .line 333
    .line 334
    iget-object v3, v10, LU/J;->a:LU/L;

    .line 335
    .line 336
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 337
    .line 338
    .line 339
    move-result-object v8

    .line 340
    if-eqz v8, :cond_d

    .line 341
    .line 342
    invoke-virtual {v8}, LM0/g;->e()Loi/l;

    .line 343
    .line 344
    .line 345
    move-result-object v2

    .line 346
    :cond_d
    invoke-static {v8}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 347
    .line 348
    .line 349
    move-result-object v10

    .line 350
    :try_start_0
    iget-object v12, v3, LU/L;->f:Lz0/C0;

    .line 351
    .line 352
    invoke-virtual {v12}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v12

    .line 356
    check-cast v12, LU/z;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 357
    .line 358
    invoke-static {v8, v10, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 359
    .line 360
    .line 361
    iget-wide v14, v12, LU/z;->j:J

    .line 362
    .line 363
    iget-boolean v2, v3, LU/L;->d:Z

    .line 364
    .line 365
    new-instance v8, LK/f1;

    .line 366
    .line 367
    invoke-direct {v8, v13, v12}, LK/f1;-><init>(ILU/z;)V

    .line 368
    .line 369
    .line 370
    iget-object v12, v3, LU/L;->p:LW/f0;

    .line 371
    .line 372
    move/from16 v16, v2

    .line 373
    .line 374
    move-object/from16 v17, v8

    .line 375
    .line 376
    invoke-virtual/range {v12 .. v17}, LW/f0;->a(IJZLoi/l;)LW/f0$b;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    iput-object v2, v11, LU/a;->b:LW/f0$b;

    .line 381
    .line 382
    goto :goto_4

    .line 383
    :catchall_0
    move-exception v0

    .line 384
    invoke-static {v8, v10, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 385
    .line 386
    .line 387
    throw v0

    .line 388
    :cond_e
    :goto_4
    if-eqz v1, :cond_f

    .line 389
    .line 390
    invoke-virtual {v9}, LU/z;->h()Ljava/util/List;

    .line 391
    .line 392
    .line 393
    move-result-object v1

    .line 394
    invoke-static {v1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v1

    .line 398
    check-cast v1, LU/l;

    .line 399
    .line 400
    invoke-virtual {v9}, LU/z;->l()I

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    invoke-interface {v1}, LU/l;->a()I

    .line 405
    .line 406
    .line 407
    move-result v3

    .line 408
    invoke-interface {v1}, LU/l;->getSize()I

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    add-int/2addr v1, v3

    .line 413
    add-int/2addr v1, v2

    .line 414
    invoke-virtual {v9}, LU/z;->i()I

    .line 415
    .line 416
    .line 417
    move-result v2

    .line 418
    sub-int/2addr v1, v2

    .line 419
    int-to-float v1, v1

    .line 420
    neg-float v2, v6

    .line 421
    cmpg-float v1, v1, v2

    .line 422
    .line 423
    if-gez v1, :cond_10

    .line 424
    .line 425
    iget-object v1, v11, LU/a;->b:LW/f0$b;

    .line 426
    .line 427
    if-eqz v1, :cond_10

    .line 428
    .line 429
    invoke-interface {v1}, LW/f0$b;->c()V

    .line 430
    .line 431
    .line 432
    goto :goto_5

    .line 433
    :cond_f
    invoke-virtual {v9}, LU/z;->h()Ljava/util/List;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    invoke-static {v1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v1

    .line 441
    check-cast v1, LU/l;

    .line 442
    .line 443
    invoke-virtual {v9}, LU/z;->m()I

    .line 444
    .line 445
    .line 446
    move-result v2

    .line 447
    invoke-interface {v1}, LU/l;->a()I

    .line 448
    .line 449
    .line 450
    move-result v1

    .line 451
    sub-int/2addr v2, v1

    .line 452
    int-to-float v1, v2

    .line 453
    cmpg-float v1, v1, v6

    .line 454
    .line 455
    if-gez v1, :cond_10

    .line 456
    .line 457
    iget-object v1, v11, LU/a;->b:LW/f0$b;

    .line 458
    .line 459
    if-eqz v1, :cond_10

    .line 460
    .line 461
    invoke-interface {v1}, LW/f0$b;->c()V

    .line 462
    .line 463
    .line 464
    :cond_10
    :goto_5
    iput v6, v11, LU/a;->e:F

    .line 465
    .line 466
    goto/16 :goto_8

    .line 467
    .line 468
    :cond_11
    iget-object v9, v4, LU/L;->k:Lo1/E;

    .line 469
    .line 470
    if-eqz v9, :cond_12

    .line 471
    .line 472
    invoke-virtual {v9}, Lo1/E;->f()V

    .line 473
    .line 474
    .line 475
    :cond_12
    iget v9, v4, LU/L;->h:F

    .line 476
    .line 477
    sub-float/2addr v6, v9

    .line 478
    invoke-virtual {v4}, LU/L;->j()LU/w;

    .line 479
    .line 480
    .line 481
    move-result-object v9

    .line 482
    iget-boolean v12, v4, LU/L;->j:Z

    .line 483
    .line 484
    if-eqz v12, :cond_1a

    .line 485
    .line 486
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 487
    .line 488
    .line 489
    invoke-interface {v9}, LU/w;->h()Ljava/util/List;

    .line 490
    .line 491
    .line 492
    move-result-object v12

    .line 493
    check-cast v12, Ljava/util/Collection;

    .line 494
    .line 495
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 496
    .line 497
    .line 498
    move-result v12

    .line 499
    if-nez v12, :cond_19

    .line 500
    .line 501
    cmpg-float v12, v6, v5

    .line 502
    .line 503
    if-gez v12, :cond_13

    .line 504
    .line 505
    move v1, v3

    .line 506
    :cond_13
    invoke-static {v9, v1}, LU/a;->a(LU/w;Z)I

    .line 507
    .line 508
    .line 509
    move-result v13

    .line 510
    if-ltz v13, :cond_19

    .line 511
    .line 512
    invoke-interface {v9}, LU/w;->k()I

    .line 513
    .line 514
    .line 515
    move-result v3

    .line 516
    if-ge v13, v3, :cond_19

    .line 517
    .line 518
    iget v3, v11, LU/a;->a:I

    .line 519
    .line 520
    if-eq v13, v3, :cond_17

    .line 521
    .line 522
    iget-boolean v3, v11, LU/a;->c:Z

    .line 523
    .line 524
    if-eq v3, v1, :cond_15

    .line 525
    .line 526
    iput v8, v11, LU/a;->a:I

    .line 527
    .line 528
    iget-object v3, v11, LU/a;->b:LW/f0$b;

    .line 529
    .line 530
    if-eqz v3, :cond_14

    .line 531
    .line 532
    invoke-interface {v3}, LW/f0$b;->cancel()V

    .line 533
    .line 534
    .line 535
    :cond_14
    iput-object v2, v11, LU/a;->b:LW/f0$b;

    .line 536
    .line 537
    :cond_15
    iput-boolean v1, v11, LU/a;->c:Z

    .line 538
    .line 539
    iput v13, v11, LU/a;->a:I

    .line 540
    .line 541
    iget-object v3, v10, LU/J;->a:LU/L;

    .line 542
    .line 543
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 544
    .line 545
    .line 546
    move-result-object v8

    .line 547
    if-eqz v8, :cond_16

    .line 548
    .line 549
    invoke-virtual {v8}, LM0/g;->e()Loi/l;

    .line 550
    .line 551
    .line 552
    move-result-object v2

    .line 553
    :cond_16
    invoke-static {v8}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 554
    .line 555
    .line 556
    move-result-object v10

    .line 557
    :try_start_1
    iget-object v12, v3, LU/L;->f:Lz0/C0;

    .line 558
    .line 559
    invoke-virtual {v12}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 560
    .line 561
    .line 562
    move-result-object v12

    .line 563
    check-cast v12, LU/z;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 564
    .line 565
    invoke-static {v8, v10, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 566
    .line 567
    .line 568
    iget-wide v14, v12, LU/z;->j:J

    .line 569
    .line 570
    iget-boolean v2, v3, LU/L;->d:Z

    .line 571
    .line 572
    new-instance v8, LK/f1;

    .line 573
    .line 574
    invoke-direct {v8, v13, v12}, LK/f1;-><init>(ILU/z;)V

    .line 575
    .line 576
    .line 577
    iget-object v12, v3, LU/L;->p:LW/f0;

    .line 578
    .line 579
    move/from16 v16, v2

    .line 580
    .line 581
    move-object/from16 v17, v8

    .line 582
    .line 583
    invoke-virtual/range {v12 .. v17}, LW/f0;->a(IJZLoi/l;)LW/f0$b;

    .line 584
    .line 585
    .line 586
    move-result-object v2

    .line 587
    iput-object v2, v11, LU/a;->b:LW/f0$b;

    .line 588
    .line 589
    goto :goto_6

    .line 590
    :catchall_1
    move-exception v0

    .line 591
    invoke-static {v8, v10, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 592
    .line 593
    .line 594
    throw v0

    .line 595
    :cond_17
    :goto_6
    if-eqz v1, :cond_18

    .line 596
    .line 597
    invoke-interface {v9}, LU/w;->h()Ljava/util/List;

    .line 598
    .line 599
    .line 600
    move-result-object v1

    .line 601
    invoke-static {v1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 602
    .line 603
    .line 604
    move-result-object v1

    .line 605
    check-cast v1, LU/l;

    .line 606
    .line 607
    invoke-interface {v9}, LU/w;->l()I

    .line 608
    .line 609
    .line 610
    move-result v2

    .line 611
    invoke-interface {v1}, LU/l;->a()I

    .line 612
    .line 613
    .line 614
    move-result v3

    .line 615
    invoke-interface {v1}, LU/l;->getSize()I

    .line 616
    .line 617
    .line 618
    move-result v1

    .line 619
    add-int/2addr v1, v3

    .line 620
    add-int/2addr v1, v2

    .line 621
    invoke-interface {v9}, LU/w;->i()I

    .line 622
    .line 623
    .line 624
    move-result v2

    .line 625
    sub-int/2addr v1, v2

    .line 626
    int-to-float v1, v1

    .line 627
    neg-float v2, v6

    .line 628
    cmpg-float v1, v1, v2

    .line 629
    .line 630
    if-gez v1, :cond_19

    .line 631
    .line 632
    iget-object v1, v11, LU/a;->b:LW/f0$b;

    .line 633
    .line 634
    if-eqz v1, :cond_19

    .line 635
    .line 636
    invoke-interface {v1}, LW/f0$b;->c()V

    .line 637
    .line 638
    .line 639
    goto :goto_7

    .line 640
    :cond_18
    invoke-interface {v9}, LU/w;->h()Ljava/util/List;

    .line 641
    .line 642
    .line 643
    move-result-object v1

    .line 644
    invoke-static {v1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v1

    .line 648
    check-cast v1, LU/l;

    .line 649
    .line 650
    invoke-interface {v9}, LU/w;->m()I

    .line 651
    .line 652
    .line 653
    move-result v2

    .line 654
    invoke-interface {v1}, LU/l;->a()I

    .line 655
    .line 656
    .line 657
    move-result v1

    .line 658
    sub-int/2addr v2, v1

    .line 659
    int-to-float v1, v2

    .line 660
    cmpg-float v1, v1, v6

    .line 661
    .line 662
    if-gez v1, :cond_19

    .line 663
    .line 664
    iget-object v1, v11, LU/a;->b:LW/f0$b;

    .line 665
    .line 666
    if-eqz v1, :cond_19

    .line 667
    .line 668
    invoke-interface {v1}, LW/f0$b;->c()V

    .line 669
    .line 670
    .line 671
    :cond_19
    :goto_7
    iput v6, v11, LU/a;->e:F

    .line 672
    .line 673
    :cond_1a
    :goto_8
    iget v1, v4, LU/L;->h:F

    .line 674
    .line 675
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 676
    .line 677
    .line 678
    move-result v1

    .line 679
    cmpg-float v1, v1, v7

    .line 680
    .line 681
    if-gtz v1, :cond_1b

    .line 682
    .line 683
    goto :goto_9

    .line 684
    :cond_1b
    iget v1, v4, LU/L;->h:F

    .line 685
    .line 686
    sub-float/2addr v0, v1

    .line 687
    iput v5, v4, LU/L;->h:F

    .line 688
    .line 689
    :goto_9
    neg-float v0, v0

    .line 690
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    return-object v0

    .line 695
    :pswitch_6
    move-object/from16 v0, p1

    .line 696
    .line 697
    check-cast v0, Lp1/I0;

    .line 698
    .line 699
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 700
    .line 701
    .line 702
    const-string v1, "offset"

    .line 703
    .line 704
    iget-object v0, v0, Lp1/I0;->a:Lbi/u;

    .line 705
    .line 706
    check-cast v4, Loi/l;

    .line 707
    .line 708
    invoke-virtual {v0, v1, v4}, Lbi/u;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 709
    .line 710
    .line 711
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 712
    .line 713
    return-object v0

    .line 714
    nop

    .line 715
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
