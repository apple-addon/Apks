.class public final synthetic Lbb/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LCk/I;Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    const/4 p2, 0x3

    iput p2, p0, Lbb/a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbb/a;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, Lbb/a;->a:I

    iput-object p1, p0, Lbb/a;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
    const-wide v2, 0xffffffffL

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x1

    .line 12
    iget-object v7, v0, Lbb/a;->b:Ljava/lang/Object;

    .line 13
    .line 14
    iget v0, v0, Lbb/a;->a:I

    .line 15
    .line 16
    packed-switch v0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    move-object/from16 v0, p1

    .line 20
    .line 21
    check-cast v0, Ljava/lang/String;

    .line 22
    .line 23
    const-string v1, "it"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Lwc/b$b;->INITIALIZED:Lwc/b$b;

    .line 29
    .line 30
    check-cast v7, Lxc/d;

    .line 31
    .line 32
    invoke-virtual {v7, v0}, Lxc/d;->g(Lwc/b$b;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v7}, Lxc/d;->e()V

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
    check-cast v0, Lwa/B0;

    .line 44
    .line 45
    const-string v1, "tab"

    .line 46
    .line 47
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    sget v1, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 51
    .line 52
    check-cast v7, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 53
    .line 54
    invoke-virtual {v7}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1, v0}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->onTabSelected(Lwa/B0;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v7}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 66
    .line 67
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 68
    .line 69
    invoke-interface {v0}, Lwa/B0;->getDisplayName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v1, v2, v3, v0, v5}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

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
    check-cast v0, Ljava/lang/Float;

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 84
    .line 85
    .line 86
    check-cast v7, Loi/a;

    .line 87
    .line 88
    invoke-interface {v7}, Loi/a;->invoke()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Ljava/lang/Number;

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    return-object v0

    .line 103
    :pswitch_2
    move-object/from16 v0, p1

    .line 104
    .line 105
    check-cast v0, LV0/M;

    .line 106
    .line 107
    check-cast v7, Lw0/n4;

    .line 108
    .line 109
    iget-object v1, v7, Lw0/n4;->d:Lx0/v;

    .line 110
    .line 111
    iget-object v1, v1, Lx0/v;->j:Lz0/z0;

    .line 112
    .line 113
    invoke-virtual {v1}, Lz0/p1;->a()F

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    iget-object v5, v7, Lw0/n4;->d:Lx0/v;

    .line 118
    .line 119
    invoke-virtual {v5}, Lx0/v;->e()Lx0/V;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    invoke-interface {v5}, Lx0/V;->d()F

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    cmpg-float v7, v1, v5

    .line 128
    .line 129
    if-gez v7, :cond_0

    .line 130
    .line 131
    sub-float/2addr v5, v1

    .line 132
    goto :goto_0

    .line 133
    :cond_0
    move v5, v4

    .line 134
    :goto_0
    cmpl-float v1, v5, v4

    .line 135
    .line 136
    if-lez v1, :cond_1

    .line 137
    .line 138
    int-to-float v1, v6

    .line 139
    invoke-interface {v0}, LV0/M;->c()J

    .line 140
    .line 141
    .line 142
    move-result-wide v6

    .line 143
    and-long/2addr v6, v2

    .line 144
    long-to-int v6, v6

    .line 145
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    add-float/2addr v6, v5

    .line 150
    invoke-interface {v0}, LV0/M;->c()J

    .line 151
    .line 152
    .line 153
    move-result-wide v7

    .line 154
    and-long/2addr v2, v7

    .line 155
    long-to-int v2, v2

    .line 156
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    div-float/2addr v6, v2

    .line 161
    div-float/2addr v1, v6

    .line 162
    goto :goto_1

    .line 163
    :cond_1
    const/high16 v1, 0x3f800000    # 1.0f

    .line 164
    .line 165
    :goto_1
    invoke-interface {v0, v1}, LV0/M;->f1(F)V

    .line 166
    .line 167
    .line 168
    const/high16 v1, 0x3f000000    # 0.5f

    .line 169
    .line 170
    invoke-static {v1, v4}, LV0/q;->a(FF)J

    .line 171
    .line 172
    .line 173
    move-result-wide v1

    .line 174
    invoke-interface {v0, v1, v2}, LV0/M;->y0(J)V

    .line 175
    .line 176
    .line 177
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object v0

    .line 180
    :pswitch_3
    move-object/from16 v0, p1

    .line 181
    .line 182
    check-cast v0, Lm1/A;

    .line 183
    .line 184
    check-cast v7, Lp0/p0;

    .line 185
    .line 186
    iget-object v8, v7, Lp0/p0;->d:Lb0/U0;

    .line 187
    .line 188
    if-eqz v8, :cond_9

    .line 189
    .line 190
    iget-boolean v9, v8, Lb0/U0;->p:Z

    .line 191
    .line 192
    if-nez v9, :cond_2

    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_2
    move-object v8, v5

    .line 196
    :goto_2
    if-eqz v8, :cond_9

    .line 197
    .line 198
    iget-object v9, v7, Lp0/p0;->b:LE1/B;

    .line 199
    .line 200
    invoke-virtual {v7}, Lp0/p0;->n()LE1/L;

    .line 201
    .line 202
    .line 203
    move-result-object v10

    .line 204
    iget-wide v10, v10, LE1/L;->b:J

    .line 205
    .line 206
    sget v12, Lz1/W;->c:I

    .line 207
    .line 208
    const/16 v12, 0x20

    .line 209
    .line 210
    shr-long/2addr v10, v12

    .line 211
    long-to-int v10, v10

    .line 212
    invoke-interface {v9, v10}, LE1/B;->b(I)I

    .line 213
    .line 214
    .line 215
    move-result v9

    .line 216
    iget-object v10, v7, Lp0/p0;->b:LE1/B;

    .line 217
    .line 218
    invoke-virtual {v7}, Lp0/p0;->n()LE1/L;

    .line 219
    .line 220
    .line 221
    move-result-object v11

    .line 222
    iget-wide v13, v11, LE1/L;->b:J

    .line 223
    .line 224
    and-long/2addr v13, v2

    .line 225
    long-to-int v11, v13

    .line 226
    invoke-interface {v10, v11}, LE1/B;->b(I)I

    .line 227
    .line 228
    .line 229
    move-result v10

    .line 230
    iget-object v11, v7, Lp0/p0;->d:Lb0/U0;

    .line 231
    .line 232
    const-wide/16 v13, 0x0

    .line 233
    .line 234
    if-eqz v11, :cond_3

    .line 235
    .line 236
    invoke-virtual {v11}, Lb0/U0;->c()Lm1/A;

    .line 237
    .line 238
    .line 239
    move-result-object v11

    .line 240
    if-eqz v11, :cond_3

    .line 241
    .line 242
    move-wide v15, v2

    .line 243
    invoke-virtual {v7, v6}, Lp0/p0;->l(Z)J

    .line 244
    .line 245
    .line 246
    move-result-wide v2

    .line 247
    invoke-interface {v11, v2, v3}, Lm1/A;->I(J)J

    .line 248
    .line 249
    .line 250
    move-result-wide v2

    .line 251
    goto :goto_3

    .line 252
    :cond_3
    move-wide v15, v2

    .line 253
    move-wide v2, v13

    .line 254
    :goto_3
    iget-object v6, v7, Lp0/p0;->d:Lb0/U0;

    .line 255
    .line 256
    if-eqz v6, :cond_4

    .line 257
    .line 258
    invoke-virtual {v6}, Lb0/U0;->c()Lm1/A;

    .line 259
    .line 260
    .line 261
    move-result-object v6

    .line 262
    if-eqz v6, :cond_4

    .line 263
    .line 264
    invoke-virtual {v7, v1}, Lp0/p0;->l(Z)J

    .line 265
    .line 266
    .line 267
    move-result-wide v13

    .line 268
    invoke-interface {v6, v13, v14}, Lm1/A;->I(J)J

    .line 269
    .line 270
    .line 271
    move-result-wide v13

    .line 272
    :cond_4
    iget-object v1, v7, Lp0/p0;->d:Lb0/U0;

    .line 273
    .line 274
    if-eqz v1, :cond_6

    .line 275
    .line 276
    invoke-virtual {v1}, Lb0/U0;->c()Lm1/A;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    if-eqz v1, :cond_6

    .line 281
    .line 282
    invoke-virtual {v8}, Lb0/U0;->d()Lb0/O1;

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    if-eqz v6, :cond_5

    .line 287
    .line 288
    iget-object v6, v6, Lb0/O1;->a:Lz1/Q;

    .line 289
    .line 290
    invoke-virtual {v6, v9}, Lz1/Q;->c(I)LU0/d;

    .line 291
    .line 292
    .line 293
    move-result-object v6

    .line 294
    iget v6, v6, LU0/d;->b:F

    .line 295
    .line 296
    goto :goto_4

    .line 297
    :cond_5
    move v6, v4

    .line 298
    :goto_4
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 299
    .line 300
    .line 301
    move-result v9

    .line 302
    move/from16 v17, v4

    .line 303
    .line 304
    move-object v11, v5

    .line 305
    int-to-long v4, v9

    .line 306
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 307
    .line 308
    .line 309
    move-result v6

    .line 310
    move-object v9, v11

    .line 311
    move/from16 p0, v12

    .line 312
    .line 313
    int-to-long v11, v6

    .line 314
    shl-long v4, v4, p0

    .line 315
    .line 316
    and-long/2addr v11, v15

    .line 317
    or-long/2addr v4, v11

    .line 318
    invoke-interface {v1, v4, v5}, Lm1/A;->I(J)J

    .line 319
    .line 320
    .line 321
    move-result-wide v4

    .line 322
    and-long/2addr v4, v15

    .line 323
    long-to-int v1, v4

    .line 324
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    goto :goto_5

    .line 329
    :cond_6
    move/from16 v17, v4

    .line 330
    .line 331
    move-object v9, v5

    .line 332
    move/from16 p0, v12

    .line 333
    .line 334
    move/from16 v1, v17

    .line 335
    .line 336
    :goto_5
    iget-object v4, v7, Lp0/p0;->d:Lb0/U0;

    .line 337
    .line 338
    if-eqz v4, :cond_8

    .line 339
    .line 340
    invoke-virtual {v4}, Lb0/U0;->c()Lm1/A;

    .line 341
    .line 342
    .line 343
    move-result-object v4

    .line 344
    if-eqz v4, :cond_8

    .line 345
    .line 346
    invoke-virtual {v8}, Lb0/U0;->d()Lb0/O1;

    .line 347
    .line 348
    .line 349
    move-result-object v5

    .line 350
    if-eqz v5, :cond_7

    .line 351
    .line 352
    iget-object v5, v5, Lb0/O1;->a:Lz1/Q;

    .line 353
    .line 354
    invoke-virtual {v5, v10}, Lz1/Q;->c(I)LU0/d;

    .line 355
    .line 356
    .line 357
    move-result-object v5

    .line 358
    iget v5, v5, LU0/d;->b:F

    .line 359
    .line 360
    goto :goto_6

    .line 361
    :cond_7
    move/from16 v5, v17

    .line 362
    .line 363
    :goto_6
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 364
    .line 365
    .line 366
    move-result v6

    .line 367
    int-to-long v10, v6

    .line 368
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 369
    .line 370
    .line 371
    move-result v5

    .line 372
    int-to-long v5, v5

    .line 373
    shl-long v10, v10, p0

    .line 374
    .line 375
    and-long/2addr v5, v15

    .line 376
    or-long/2addr v5, v10

    .line 377
    invoke-interface {v4, v5, v6}, Lm1/A;->I(J)J

    .line 378
    .line 379
    .line 380
    move-result-wide v4

    .line 381
    and-long/2addr v4, v15

    .line 382
    long-to-int v4, v4

    .line 383
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 384
    .line 385
    .line 386
    move-result v4

    .line 387
    goto :goto_7

    .line 388
    :cond_8
    move/from16 v4, v17

    .line 389
    .line 390
    :goto_7
    shr-long v5, v2, p0

    .line 391
    .line 392
    long-to-int v5, v5

    .line 393
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 394
    .line 395
    .line 396
    move-result v6

    .line 397
    shr-long v10, v13, p0

    .line 398
    .line 399
    long-to-int v10, v10

    .line 400
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 401
    .line 402
    .line 403
    move-result v11

    .line 404
    invoke-static {v6, v11}, Ljava/lang/Math;->min(FF)F

    .line 405
    .line 406
    .line 407
    move-result v6

    .line 408
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 409
    .line 410
    .line 411
    move-result v5

    .line 412
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 413
    .line 414
    .line 415
    move-result v10

    .line 416
    invoke-static {v5, v10}, Ljava/lang/Math;->max(FF)F

    .line 417
    .line 418
    .line 419
    move-result v5

    .line 420
    invoke-static {v1, v4}, Ljava/lang/Math;->min(FF)F

    .line 421
    .line 422
    .line 423
    move-result v1

    .line 424
    and-long/2addr v2, v15

    .line 425
    long-to-int v2, v2

    .line 426
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 427
    .line 428
    .line 429
    move-result v2

    .line 430
    and-long v3, v13, v15

    .line 431
    .line 432
    long-to-int v3, v3

    .line 433
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 434
    .line 435
    .line 436
    move-result v3

    .line 437
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 438
    .line 439
    .line 440
    move-result v2

    .line 441
    const/16 v3, 0x19

    .line 442
    .line 443
    int-to-float v3, v3

    .line 444
    iget-object v4, v8, Lb0/U0;->a:Lb0/k1;

    .line 445
    .line 446
    iget-object v4, v4, Lb0/k1;->g:LO1/c;

    .line 447
    .line 448
    invoke-interface {v4}, LO1/c;->getDensity()F

    .line 449
    .line 450
    .line 451
    move-result v4

    .line 452
    mul-float/2addr v4, v3

    .line 453
    add-float/2addr v4, v2

    .line 454
    new-instance v2, LU0/d;

    .line 455
    .line 456
    invoke-direct {v2, v6, v1, v5, v4}, LU0/d;-><init>(FFFF)V

    .line 457
    .line 458
    .line 459
    goto :goto_8

    .line 460
    :cond_9
    move-object v9, v5

    .line 461
    sget-object v2, LU0/d;->e:LU0/d;

    .line 462
    .line 463
    :goto_8
    iget-object v1, v7, Lp0/p0;->d:Lb0/U0;

    .line 464
    .line 465
    if-eqz v1, :cond_b

    .line 466
    .line 467
    invoke-virtual {v1}, Lb0/U0;->c()Lm1/A;

    .line 468
    .line 469
    .line 470
    move-result-object v1

    .line 471
    if-nez v1, :cond_a

    .line 472
    .line 473
    goto :goto_9

    .line 474
    :cond_a
    invoke-static {v2, v1, v0}, Lh0/m;->b(LU0/d;Lm1/A;Lm1/A;)LU0/d;

    .line 475
    .line 476
    .line 477
    move-result-object v5

    .line 478
    goto :goto_a

    .line 479
    :cond_b
    :goto_9
    move-object v5, v9

    .line 480
    :goto_a
    return-object v5

    .line 481
    :pswitch_4
    move-object/from16 v0, p1

    .line 482
    .line 483
    check-cast v0, LO1/c;

    .line 484
    .line 485
    check-cast v7, Lm0/i;

    .line 486
    .line 487
    iget-object v0, v7, Lm0/i;->X:LI/c;

    .line 488
    .line 489
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    check-cast v0, LU0/c;

    .line 494
    .line 495
    return-object v0

    .line 496
    :pswitch_5
    move-object/from16 v0, p1

    .line 497
    .line 498
    check-cast v0, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 499
    .line 500
    sget v2, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 501
    .line 502
    if-eqz v0, :cond_c

    .line 503
    .line 504
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getConsumptionOnlyMode()Z

    .line 505
    .line 506
    .line 507
    move-result v1

    .line 508
    :cond_c
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 509
    .line 510
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    check-cast v7, LCk/I;

    .line 515
    .line 516
    invoke-virtual {v7, v0}, LCk/I;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 520
    .line 521
    return-object v0

    .line 522
    :pswitch_6
    move-object v9, v5

    .line 523
    move-object/from16 v0, p1

    .line 524
    .line 525
    check-cast v0, Ljava/lang/Throwable;

    .line 526
    .line 527
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 528
    .line 529
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    if-eqz v0, :cond_e

    .line 533
    .line 534
    check-cast v7, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 535
    .line 536
    iget-object v0, v7, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 537
    .line 538
    if-eqz v0, :cond_d

    .line 539
    .line 540
    iget-object v0, v0, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 541
    .line 542
    const-string v1, "collapsingSearchAppBar"

    .line 543
    .line 544
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    invoke-static {v0, v6}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->N1(Lcom/google/android/material/appbar/AppBarLayout;Z)V

    .line 548
    .line 549
    .line 550
    goto :goto_b

    .line 551
    :cond_d
    const-string v0, "mBinding"

    .line 552
    .line 553
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    throw v9

    .line 557
    :cond_e
    :goto_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 558
    .line 559
    return-object v0

    .line 560
    :pswitch_7
    move-object/from16 v0, p1

    .line 561
    .line 562
    check-cast v0, LJ9/a;

    .line 563
    .line 564
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 565
    .line 566
    const/16 v1, 0x39

    .line 567
    .line 568
    check-cast v7, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 569
    .line 570
    invoke-virtual {v7, v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 571
    .line 572
    .line 573
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 574
    .line 575
    return-object v0

    .line 576
    :pswitch_8
    move-object/from16 v0, p1

    .line 577
    .line 578
    check-cast v0, Landroid/net/Uri;

    .line 579
    .line 580
    const-string v1, "uri"

    .line 581
    .line 582
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 583
    .line 584
    .line 585
    check-cast v7, Lcom/apple/android/music/social/lightidentity/a;

    .line 586
    .line 587
    iput-boolean v6, v7, Lcom/apple/android/music/social/lightidentity/a;->c:Z

    .line 588
    .line 589
    iget-object v1, v7, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 590
    .line 591
    if-eqz v1, :cond_f

    .line 592
    .line 593
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v0

    .line 597
    invoke-virtual {v1, v0}, Lq8/i7;->o0(Ljava/lang/String;)V

    .line 598
    .line 599
    .line 600
    :cond_f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 601
    .line 602
    return-object v0

    .line 603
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
