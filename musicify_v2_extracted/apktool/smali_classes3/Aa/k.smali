.class public final synthetic LAa/k;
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
    iput p2, p0, LAa/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LAa/k;->b:Ljava/lang/Object;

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
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "entities"

    .line 4
    .line 5
    iget-object v2, v0, LAa/k;->b:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget v0, v0, LAa/k;->a:I

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    move-object/from16 v0, p1

    .line 14
    .line 15
    check-cast v0, Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    move-object/from16 v4, p2

    .line 22
    .line 23
    check-cast v4, Ljava/util/List;

    .line 24
    .line 25
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget v1, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->c:I

    .line 29
    .line 30
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

    .line 31
    .line 32
    invoke-virtual {v2, v0, v4, v3}, LYb/i;->onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V

    .line 33
    .line 34
    .line 35
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object v0

    .line 38
    :pswitch_0
    move-object/from16 v0, p1

    .line 39
    .line 40
    check-cast v0, Li1/x;

    .line 41
    .line 42
    move-object/from16 v1, p2

    .line 43
    .line 44
    check-cast v1, LU0/c;

    .line 45
    .line 46
    const-string v5, "change"

    .line 47
    .line 48
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Li1/x;->a()V

    .line 52
    .line 53
    .line 54
    check-cast v2, LCk/t;

    .line 55
    .line 56
    iget-object v5, v2, LCk/t;->a:LCk/K;

    .line 57
    .line 58
    iget-wide v0, v1, LU0/c;->a:J

    .line 59
    .line 60
    iget-object v2, v5, LCk/K;->m:Lz0/C0;

    .line 61
    .line 62
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, LU0/c;

    .line 67
    .line 68
    iget-wide v6, v2, LU0/c;->a:J

    .line 69
    .line 70
    invoke-static {v6, v7, v0, v1}, LU0/c;->f(JJ)J

    .line 71
    .line 72
    .line 73
    move-result-wide v0

    .line 74
    new-instance v2, LU0/c;

    .line 75
    .line 76
    invoke-direct {v2, v0, v1}, LU0/c;-><init>(J)V

    .line 77
    .line 78
    .line 79
    iget-object v0, v5, LCk/K;->m:Lz0/C0;

    .line 80
    .line 81
    invoke-virtual {v0, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5}, LCk/K;->d()LCk/l;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-nez v0, :cond_0

    .line 89
    .line 90
    goto/16 :goto_5

    .line 91
    .line 92
    :cond_0
    invoke-virtual {v5}, LCk/K;->e()J

    .line 93
    .line 94
    .line 95
    move-result-wide v1

    .line 96
    invoke-virtual {v5, v1, v2}, LCk/K;->h(J)J

    .line 97
    .line 98
    .line 99
    move-result-wide v1

    .line 100
    invoke-virtual {v5, v1, v2}, LCk/K;->i(J)J

    .line 101
    .line 102
    .line 103
    invoke-interface {v0}, LCk/l;->d()J

    .line 104
    .line 105
    .line 106
    move-result-wide v6

    .line 107
    const/16 v8, 0x20

    .line 108
    .line 109
    shr-long v9, v6, v8

    .line 110
    .line 111
    long-to-int v9, v9

    .line 112
    int-to-float v9, v9

    .line 113
    const-wide v10, 0xffffffffL

    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    and-long/2addr v6, v10

    .line 119
    long-to-int v6, v6

    .line 120
    int-to-float v6, v6

    .line 121
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    int-to-long v12, v7

    .line 126
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    int-to-long v6, v6

    .line 131
    shl-long/2addr v12, v8

    .line 132
    and-long/2addr v6, v10

    .line 133
    or-long/2addr v6, v12

    .line 134
    invoke-static {v6, v7, v1, v2}, LU0/c;->f(JJ)J

    .line 135
    .line 136
    .line 137
    move-result-wide v1

    .line 138
    invoke-interface {v0}, LCk/l;->a()J

    .line 139
    .line 140
    .line 141
    move-result-wide v6

    .line 142
    invoke-static {v6, v7}, LO1/m;->c(J)J

    .line 143
    .line 144
    .line 145
    move-result-wide v6

    .line 146
    invoke-static {v1, v2, v6, v7}, LCk/A0;->c(JJ)J

    .line 147
    .line 148
    .line 149
    move-result-wide v6

    .line 150
    iget-object v9, v5, LCk/K;->a:LCk/n;

    .line 151
    .line 152
    invoke-interface {v9}, LCk/n;->n0()LCk/m;

    .line 153
    .line 154
    .line 155
    move-result-object v12

    .line 156
    iget-object v13, v5, LCk/K;->e:LCk/a;

    .line 157
    .line 158
    invoke-interface {v12, v13}, LCk/m;->l(LCk/a;)LCk/s0;

    .line 159
    .line 160
    .line 161
    move-result-object v12

    .line 162
    iget v13, v12, LCk/s0;->a:F

    .line 163
    .line 164
    invoke-interface {v9}, LCk/n;->n0()LCk/m;

    .line 165
    .line 166
    .line 167
    move-result-object v14

    .line 168
    invoke-interface {v14}, LCk/m;->b()Z

    .line 169
    .line 170
    .line 171
    move-result v14

    .line 172
    const/4 v15, 0x1

    .line 173
    if-nez v14, :cond_2

    .line 174
    .line 175
    iget-object v14, v5, LCk/K;->h:LO1/n;

    .line 176
    .line 177
    move/from16 p0, v8

    .line 178
    .line 179
    sget-object v8, LO1/n;->Rtl:LO1/n;

    .line 180
    .line 181
    if-ne v14, v8, :cond_1

    .line 182
    .line 183
    invoke-virtual {v5}, LCk/K;->f()LO/D0;

    .line 184
    .line 185
    .line 186
    move-result-object v8

    .line 187
    sget-object v14, LO/D0;->Horizontal:LO/D0;

    .line 188
    .line 189
    if-ne v8, v14, :cond_1

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_1
    const/4 v8, 0x0

    .line 193
    goto :goto_1

    .line 194
    :cond_2
    move/from16 p0, v8

    .line 195
    .line 196
    :goto_0
    move v8, v15

    .line 197
    :goto_1
    if-ne v8, v15, :cond_3

    .line 198
    .line 199
    move-wide/from16 p1, v10

    .line 200
    .line 201
    iget-wide v10, v5, LCk/K;->q:J

    .line 202
    .line 203
    invoke-static {v6, v7, v10, v11}, LU0/c;->e(JJ)J

    .line 204
    .line 205
    .line 206
    move-result-wide v10

    .line 207
    goto :goto_2

    .line 208
    :cond_3
    move-wide/from16 p1, v10

    .line 209
    .line 210
    if-nez v8, :cond_b

    .line 211
    .line 212
    iget-wide v10, v5, LCk/K;->q:J

    .line 213
    .line 214
    invoke-static {v1, v2, v10, v11}, LU0/c;->f(JJ)J

    .line 215
    .line 216
    .line 217
    move-result-wide v10

    .line 218
    :goto_2
    invoke-virtual {v5}, LCk/K;->f()LO/D0;

    .line 219
    .line 220
    .line 221
    move-result-object v8

    .line 222
    invoke-interface {v9}, LCk/n;->n0()LCk/m;

    .line 223
    .line 224
    .line 225
    move-result-object v14

    .line 226
    invoke-interface {v14}, LCk/m;->d()I

    .line 227
    .line 228
    .line 229
    move-result v14

    .line 230
    invoke-static {v8, v14}, LCk/A0;->a(LO/D0;I)J

    .line 231
    .line 232
    .line 233
    move-result-wide v16

    .line 234
    shr-long v3, v16, p0

    .line 235
    .line 236
    long-to-int v3, v3

    .line 237
    int-to-float v3, v3

    .line 238
    move-object v4, v9

    .line 239
    and-long v8, v16, p1

    .line 240
    .line 241
    long-to-int v8, v8

    .line 242
    int-to-float v8, v8

    .line 243
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 244
    .line 245
    .line 246
    move-result v3

    .line 247
    int-to-long v14, v3

    .line 248
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 249
    .line 250
    .line 251
    move-result v3

    .line 252
    move-wide/from16 v19, v10

    .line 253
    .line 254
    int-to-long v9, v3

    .line 255
    shl-long v14, v14, p0

    .line 256
    .line 257
    and-long v9, v9, p1

    .line 258
    .line 259
    or-long/2addr v9, v14

    .line 260
    move-wide/from16 v14, v19

    .line 261
    .line 262
    invoke-static {v14, v15, v9, v10}, LU0/c;->f(JJ)J

    .line 263
    .line 264
    .line 265
    move-result-wide v9

    .line 266
    invoke-virtual {v5}, LCk/K;->f()LO/D0;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    invoke-static {v9, v10, v3}, LCk/A0;->b(JLO/D0;)F

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    sub-float/2addr v3, v13

    .line 275
    const/4 v11, 0x0

    .line 276
    cmpg-float v13, v3, v11

    .line 277
    .line 278
    if-gez v13, :cond_4

    .line 279
    .line 280
    move v3, v11

    .line 281
    :cond_4
    invoke-virtual {v5}, LCk/K;->f()LO/D0;

    .line 282
    .line 283
    .line 284
    move-result-object v13

    .line 285
    invoke-static {v9, v10, v13}, LCk/A0;->b(JLO/D0;)F

    .line 286
    .line 287
    .line 288
    move-result v9

    .line 289
    iget v10, v12, LCk/s0;->b:F

    .line 290
    .line 291
    sub-float/2addr v10, v9

    .line 292
    cmpg-float v9, v10, v11

    .line 293
    .line 294
    if-gez v9, :cond_5

    .line 295
    .line 296
    move v10, v11

    .line 297
    :cond_5
    iget v12, v5, LCk/K;->d:F

    .line 298
    .line 299
    cmpg-float v9, v3, v12

    .line 300
    .line 301
    const/high16 v14, 0x3f800000    # 1.0f

    .line 302
    .line 303
    const/4 v8, 0x2

    .line 304
    iget-object v13, v5, LCk/K;->f:LCk/u0;

    .line 305
    .line 306
    if-gez v9, :cond_6

    .line 307
    .line 308
    sget-object v10, LCk/u0$a;->BACKWARD:LCk/u0$a;

    .line 309
    .line 310
    const/4 v9, 0x1

    .line 311
    int-to-float v15, v9

    .line 312
    add-float/2addr v3, v12

    .line 313
    int-to-float v8, v8

    .line 314
    mul-float/2addr v12, v8

    .line 315
    div-float/2addr v3, v12

    .line 316
    invoke-static {v3, v11, v14}, Lui/j;->g(FFF)F

    .line 317
    .line 318
    .line 319
    move-result v3

    .line 320
    sub-float/2addr v15, v3

    .line 321
    const/16 v3, 0xa

    .line 322
    .line 323
    int-to-float v3, v3

    .line 324
    mul-float/2addr v15, v3

    .line 325
    new-instance v3, LCk/F;

    .line 326
    .line 327
    const/4 v8, 0x0

    .line 328
    invoke-direct {v3, v5, v8}, LCk/F;-><init>(Ljava/lang/Object;I)V

    .line 329
    .line 330
    .line 331
    new-instance v8, LCk/Q;

    .line 332
    .line 333
    const/4 v14, 0x0

    .line 334
    invoke-direct {v8, v5, v14}, LCk/Q;-><init>(LCk/K;Lkotlin/coroutines/Continuation;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v13, v10, v15, v3, v8}, LCk/u0;->c(LCk/u0$a;FLoi/a;Loi/l;)Z

    .line 338
    .line 339
    .line 340
    move-result v8

    .line 341
    move/from16 v18, v8

    .line 342
    .line 343
    goto :goto_3

    .line 344
    :cond_6
    move v3, v14

    .line 345
    cmpg-float v15, v10, v12

    .line 346
    .line 347
    if-gez v15, :cond_7

    .line 348
    .line 349
    sget-object v15, LCk/u0$a;->FORWARD:LCk/u0$a;

    .line 350
    .line 351
    const/4 v9, 0x1

    .line 352
    int-to-float v14, v9

    .line 353
    add-float/2addr v10, v12

    .line 354
    int-to-float v8, v8

    .line 355
    mul-float/2addr v12, v8

    .line 356
    div-float/2addr v10, v12

    .line 357
    invoke-static {v10, v11, v3}, Lui/j;->g(FFF)F

    .line 358
    .line 359
    .line 360
    move-result v3

    .line 361
    sub-float/2addr v14, v3

    .line 362
    const/16 v3, 0xa

    .line 363
    .line 364
    int-to-float v3, v3

    .line 365
    mul-float/2addr v14, v3

    .line 366
    new-instance v3, LCk/G;

    .line 367
    .line 368
    const/4 v8, 0x0

    .line 369
    invoke-direct {v3, v5, v8}, LCk/G;-><init>(Ljava/lang/Object;I)V

    .line 370
    .line 371
    .line 372
    new-instance v10, LCk/S;

    .line 373
    .line 374
    const/4 v11, 0x0

    .line 375
    invoke-direct {v10, v5, v11}, LCk/S;-><init>(LCk/K;Lkotlin/coroutines/Continuation;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v13, v15, v14, v3, v10}, LCk/u0;->c(LCk/u0$a;FLoi/a;Loi/l;)Z

    .line 379
    .line 380
    .line 381
    move-result v18

    .line 382
    goto :goto_3

    .line 383
    :cond_7
    const/4 v11, 0x0

    .line 384
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 385
    .line 386
    .line 387
    new-instance v3, LCk/y0;

    .line 388
    .line 389
    invoke-direct {v3, v13, v11}, LCk/y0;-><init>(LCk/u0;Lkotlin/coroutines/Continuation;)V

    .line 390
    .line 391
    .line 392
    iget-object v10, v13, LCk/u0;->b:LNj/G;

    .line 393
    .line 394
    const/4 v12, 0x3

    .line 395
    invoke-static {v10, v11, v11, v3, v12}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 396
    .line 397
    .line 398
    const/16 v18, 0x0

    .line 399
    .line 400
    :goto_3
    iget-object v3, v5, LCk/K;->j:LZj/c;

    .line 401
    .line 402
    invoke-virtual {v3}, LZj/c;->f()Z

    .line 403
    .line 404
    .line 405
    move-result v10

    .line 406
    if-nez v10, :cond_8

    .line 407
    .line 408
    goto :goto_5

    .line 409
    :cond_8
    iget-object v10, v13, LCk/u0;->d:LNj/J0;

    .line 410
    .line 411
    if-eqz v10, :cond_a

    .line 412
    .line 413
    invoke-virtual {v10}, LNj/x0;->isActive()Z

    .line 414
    .line 415
    .line 416
    move-result v10

    .line 417
    const/4 v9, 0x1

    .line 418
    if-ne v10, v9, :cond_a

    .line 419
    .line 420
    :cond_9
    const/4 v14, 0x0

    .line 421
    goto :goto_4

    .line 422
    :cond_a
    if-nez v18, :cond_9

    .line 423
    .line 424
    invoke-static {v1, v2, v6, v7}, LL0/a;->d(JJ)LU0/d;

    .line 425
    .line 426
    .line 427
    move-result-object v6

    .line 428
    invoke-interface {v4}, LCk/n;->n0()LCk/m;

    .line 429
    .line 430
    .line 431
    move-result-object v1

    .line 432
    invoke-interface {v1}, LCk/m;->h()Ljava/util/ArrayList;

    .line 433
    .line 434
    .line 435
    move-result-object v7

    .line 436
    new-instance v9, LCk/H;

    .line 437
    .line 438
    const/4 v8, 0x0

    .line 439
    invoke-direct {v9, v0, v8}, LCk/H;-><init>(Ljava/lang/Object;I)V

    .line 440
    .line 441
    .line 442
    const/4 v10, 0x4

    .line 443
    const/4 v8, 0x0

    .line 444
    invoke-static/range {v5 .. v10}, LCk/K;->c(LCk/K;LU0/d;Ljava/util/List;LCk/u0$a;LCk/H;I)LCk/l;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    if-eqz v1, :cond_9

    .line 449
    .line 450
    new-instance v2, LCk/P;

    .line 451
    .line 452
    const/4 v14, 0x0

    .line 453
    invoke-direct {v2, v5, v0, v1, v14}, LCk/P;-><init>(LCk/K;LCk/l;LCk/l;Lkotlin/coroutines/Continuation;)V

    .line 454
    .line 455
    .line 456
    iget-object v0, v5, LCk/K;->b:LNj/G;

    .line 457
    .line 458
    const/4 v12, 0x3

    .line 459
    invoke-static {v0, v14, v14, v2, v12}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 460
    .line 461
    .line 462
    :goto_4
    invoke-virtual {v3, v14}, LZj/c;->b(Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 466
    .line 467
    return-object v0

    .line 468
    :cond_b
    new-instance v0, Lai/n;

    .line 469
    .line 470
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 471
    .line 472
    .line 473
    throw v0

    .line 474
    :pswitch_1
    move-object/from16 v0, p1

    .line 475
    .line 476
    check-cast v0, Ljava/lang/Integer;

    .line 477
    .line 478
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 479
    .line 480
    .line 481
    move-result v0

    .line 482
    move-object/from16 v3, p2

    .line 483
    .line 484
    check-cast v3, Ljava/util/List;

    .line 485
    .line 486
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    check-cast v2, Lcom/apple/android/music/room2/PathRoomFragment;

    .line 490
    .line 491
    const/4 v14, 0x0

    .line 492
    invoke-static {v2, v0, v3, v14}, Lcom/apple/android/music/room2/PathRoomFragment;->access$onLockupLongClicked(Lcom/apple/android/music/room2/PathRoomFragment;ILjava/util/List;Landroid/os/Bundle;)V

    .line 493
    .line 494
    .line 495
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 496
    .line 497
    return-object v0

    .line 498
    nop

    .line 499
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
