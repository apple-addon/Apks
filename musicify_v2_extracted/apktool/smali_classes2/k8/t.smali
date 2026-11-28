.class public final Lk8/t;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(IILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V
    .locals 22

    .line 1
    move-object/from16 v4, p3

    .line 2
    .line 3
    const v0, 0x10aed6d3

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p5

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    and-int/lit8 v1, p1, 0x1

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    or-int/lit8 v2, p0, 0x6

    .line 17
    .line 18
    move v3, v2

    .line 19
    move-object/from16 v2, p2

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    move-object/from16 v2, p2

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    const/4 v3, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v3, 0x2

    .line 33
    :goto_0
    or-int v3, p0, v3

    .line 34
    .line 35
    :goto_1
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-eqz v5, :cond_2

    .line 40
    .line 41
    const/16 v5, 0x20

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    const/16 v5, 0x10

    .line 45
    .line 46
    :goto_2
    or-int/2addr v3, v5

    .line 47
    move-object/from16 v5, p4

    .line 48
    .line 49
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_3

    .line 54
    .line 55
    const/16 v6, 0x100

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_3
    const/16 v6, 0x80

    .line 59
    .line 60
    :goto_3
    or-int/2addr v3, v6

    .line 61
    and-int/lit16 v6, v3, 0x93

    .line 62
    .line 63
    const/16 v7, 0x92

    .line 64
    .line 65
    if-ne v6, v7, :cond_5

    .line 66
    .line 67
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-nez v6, :cond_4

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_4
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 75
    .line 76
    .line 77
    move-object v1, v0

    .line 78
    move-object v3, v2

    .line 79
    goto/16 :goto_a

    .line 80
    .line 81
    :cond_5
    :goto_4
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 82
    .line 83
    if-eqz v1, :cond_6

    .line 84
    .line 85
    move-object v2, v6

    .line 86
    :cond_6
    const v1, -0x57d22807

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 90
    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    if-eqz v4, :cond_7

    .line 94
    .line 95
    invoke-static {v4}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    invoke-static {v7}, LF3/m;->c(I)J

    .line 100
    .line 101
    .line 102
    move-result-wide v7

    .line 103
    invoke-static {v4}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    move-result v9

    .line 107
    invoke-static {v9}, Ln2/a;->e(I)D

    .line 108
    .line 109
    .line 110
    move-result-wide v9

    .line 111
    double-to-float v9, v9

    .line 112
    const v10, 0x3ecccccd    # 0.4f

    .line 113
    .line 114
    .line 115
    mul-float/2addr v9, v10

    .line 116
    new-instance v10, Lkotlin/Pair;

    .line 117
    .line 118
    new-instance v11, LV0/y;

    .line 119
    .line 120
    invoke-direct {v11, v7, v8}, LV0/y;-><init>(J)V

    .line 121
    .line 122
    .line 123
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    invoke-direct {v10, v11, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    goto :goto_5

    .line 131
    :cond_7
    new-instance v10, Lkotlin/Pair;

    .line 132
    .line 133
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 134
    .line 135
    invoke-virtual {v0, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    check-cast v7, Lbc/a;

    .line 140
    .line 141
    iget-wide v7, v7, Lbc/a;->p:J

    .line 142
    .line 143
    new-instance v9, LV0/y;

    .line 144
    .line 145
    invoke-direct {v9, v7, v8}, LV0/y;-><init>(J)V

    .line 146
    .line 147
    .line 148
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-direct {v10, v9, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :goto_5
    const/4 v7, 0x0

    .line 156
    invoke-virtual {v0, v7}, Lz0/q;->Y(Z)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v10}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    check-cast v8, LV0/y;

    .line 164
    .line 165
    iget-wide v8, v8, LV0/y;->a:J

    .line 166
    .line 167
    invoke-virtual {v10}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    check-cast v10, Ljava/lang/Number;

    .line 172
    .line 173
    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    .line 174
    .line 175
    .line 176
    move-result v10

    .line 177
    const/high16 v11, 0x3f800000    # 1.0f

    .line 178
    .line 179
    invoke-static {v6, v11}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 180
    .line 181
    .line 182
    move-result-object v12

    .line 183
    invoke-interface {v12, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 184
    .line 185
    .line 186
    move-result-object v12

    .line 187
    const-string v13, "concert_details_background"

    .line 188
    .line 189
    invoke-static {v12, v13, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 190
    .line 191
    .line 192
    move-result-object v12

    .line 193
    sget-object v13, LO0/c$a;->a:LO0/e;

    .line 194
    .line 195
    invoke-static {v13, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 196
    .line 197
    .line 198
    move-result-object v14

    .line 199
    move-object/from16 p2, v2

    .line 200
    .line 201
    iget-wide v1, v0, Lz0/q;->T:J

    .line 202
    .line 203
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-static {v12, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 212
    .line 213
    .line 214
    move-result-object v12

    .line 215
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 216
    .line 217
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 221
    .line 222
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 223
    .line 224
    .line 225
    iget-boolean v11, v0, Lz0/q;->S:Z

    .line 226
    .line 227
    if-eqz v11, :cond_8

    .line 228
    .line 229
    invoke-virtual {v0, v15}, Lz0/q;->H(Loi/a;)V

    .line 230
    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_8
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 234
    .line 235
    .line 236
    :goto_6
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 237
    .line 238
    invoke-static {v14, v11, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 239
    .line 240
    .line 241
    sget-object v14, Lo1/g$a;->e:Lo1/g$a$e;

    .line 242
    .line 243
    invoke-static {v2, v14, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 244
    .line 245
    .line 246
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 251
    .line 252
    invoke-static {v0, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 253
    .line 254
    .line 255
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 256
    .line 257
    invoke-static {v0, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 258
    .line 259
    .line 260
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 261
    .line 262
    invoke-static {v12, v7, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 263
    .line 264
    .line 265
    invoke-static {v0}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 266
    .line 267
    .line 268
    move-result-object v12

    .line 269
    if-eqz v12, :cond_12

    .line 270
    .line 271
    instance-of v4, v12, Landroidx/lifecycle/q;

    .line 272
    .line 273
    if-eqz v4, :cond_9

    .line 274
    .line 275
    move-object v4, v12

    .line 276
    check-cast v4, Landroidx/lifecycle/q;

    .line 277
    .line 278
    invoke-interface {v4}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    goto :goto_7

    .line 283
    :cond_9
    sget-object v4, Ls3/a$a;->b:Ls3/a$a;

    .line 284
    .line 285
    :goto_7
    sget-object v5, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 286
    .line 287
    move/from16 v18, v3

    .line 288
    .line 289
    const-class v3, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 290
    .line 291
    invoke-virtual {v5, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    invoke-static {v3, v12, v4, v0}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    check-cast v3, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 300
    .line 301
    new-instance v4, LV0/y;

    .line 302
    .line 303
    invoke-direct {v4, v8, v9}, LV0/y;-><init>(J)V

    .line 304
    .line 305
    .line 306
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    const v12, 0x1de476b5

    .line 311
    .line 312
    .line 313
    invoke-virtual {v0, v12}, Lz0/q;->P(I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v12

    .line 320
    invoke-virtual {v0, v10}, Lz0/q;->d(F)Z

    .line 321
    .line 322
    .line 323
    move-result v19

    .line 324
    or-int v12, v12, v19

    .line 325
    .line 326
    invoke-virtual {v0, v8, v9}, Lz0/q;->f(J)Z

    .line 327
    .line 328
    .line 329
    move-result v19

    .line 330
    or-int v12, v12, v19

    .line 331
    .line 332
    move/from16 v19, v12

    .line 333
    .line 334
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v12

    .line 338
    move-object/from16 v20, v7

    .line 339
    .line 340
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 341
    .line 342
    if-nez v19, :cond_a

    .line 343
    .line 344
    if-ne v12, v7, :cond_b

    .line 345
    .line 346
    :cond_a
    new-instance v12, Lk8/q;

    .line 347
    .line 348
    invoke-direct {v12, v3, v10, v8, v9}, Lk8/q;-><init>(Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;FJ)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    :cond_b
    check-cast v12, Loi/l;

    .line 355
    .line 356
    const/4 v3, 0x0

    .line 357
    invoke-virtual {v0, v3}, Lz0/q;->Y(Z)V

    .line 358
    .line 359
    .line 360
    invoke-static {v4, v5, v12, v0}, Lz0/V;->a(Ljava/lang/Object;Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 361
    .line 362
    .line 363
    const/high16 v3, 0x3f800000    # 1.0f

    .line 364
    .line 365
    invoke-static {v6, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 366
    .line 367
    .line 368
    move-result-object v4

    .line 369
    const v3, 0x1de4aa9c

    .line 370
    .line 371
    .line 372
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    if-ne v3, v7, :cond_c

    .line 380
    .line 381
    new-instance v3, LI/W0;

    .line 382
    .line 383
    const/4 v5, 0x7

    .line 384
    invoke-direct {v3, v5}, LI/W0;-><init>(I)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v0, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    :cond_c
    check-cast v3, Loi/l;

    .line 391
    .line 392
    const/4 v5, 0x0

    .line 393
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 394
    .line 395
    .line 396
    invoke-static {v4, v3}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    const v4, 0x1de4b6d9

    .line 401
    .line 402
    .line 403
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v0, v8, v9}, Lz0/q;->f(J)Z

    .line 407
    .line 408
    .line 409
    move-result v4

    .line 410
    invoke-virtual {v0, v10}, Lz0/q;->d(F)Z

    .line 411
    .line 412
    .line 413
    move-result v5

    .line 414
    or-int/2addr v4, v5

    .line 415
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v5

    .line 419
    if-nez v4, :cond_d

    .line 420
    .line 421
    if-ne v5, v7, :cond_e

    .line 422
    .line 423
    :cond_d
    new-instance v5, Lk8/r;

    .line 424
    .line 425
    invoke-direct {v5, v8, v9, v10}, Lk8/r;-><init>(JF)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v0, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    :cond_e
    check-cast v5, Loi/l;

    .line 432
    .line 433
    const/4 v4, 0x0

    .line 434
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 435
    .line 436
    .line 437
    const/4 v4, 0x6

    .line 438
    invoke-static {v3, v5, v0, v4}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 439
    .line 440
    .line 441
    const v3, 0x1de4d5ce

    .line 442
    .line 443
    .line 444
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 445
    .line 446
    .line 447
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 448
    .line 449
    const/16 v4, 0x1f

    .line 450
    .line 451
    const/4 v5, 0x1

    .line 452
    if-lt v3, v4, :cond_10

    .line 453
    .line 454
    invoke-static {}, LV0/A;->a()[F

    .line 455
    .line 456
    .line 457
    move-result-object v3

    .line 458
    const v4, 0x3fb33333    # 1.4f

    .line 459
    .line 460
    .line 461
    invoke-static {v4, v3}, LV0/A;->b(F[F)V

    .line 462
    .line 463
    .line 464
    const/high16 v4, 0x3f800000    # 1.0f

    .line 465
    .line 466
    invoke-static {v6, v4}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 467
    .line 468
    .line 469
    move-result-object v4

    .line 470
    sget v7, Lk8/u;->b:F

    .line 471
    .line 472
    const/4 v8, 0x0

    .line 473
    invoke-static {v4, v7, v7, v8}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 474
    .line 475
    .line 476
    move-result-object v4

    .line 477
    const/4 v7, 0x0

    .line 478
    invoke-static {v13, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 479
    .line 480
    .line 481
    move-result-object v8

    .line 482
    iget-wide v9, v0, Lz0/q;->T:J

    .line 483
    .line 484
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 485
    .line 486
    .line 487
    move-result v9

    .line 488
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 489
    .line 490
    .line 491
    move-result-object v10

    .line 492
    invoke-static {v4, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 493
    .line 494
    .line 495
    move-result-object v4

    .line 496
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 497
    .line 498
    .line 499
    iget-boolean v12, v0, Lz0/q;->S:Z

    .line 500
    .line 501
    if-eqz v12, :cond_f

    .line 502
    .line 503
    invoke-virtual {v0, v15}, Lz0/q;->H(Loi/a;)V

    .line 504
    .line 505
    .line 506
    goto :goto_8

    .line 507
    :cond_f
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 508
    .line 509
    .line 510
    :goto_8
    invoke-static {v8, v11, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 511
    .line 512
    .line 513
    invoke-static {v10, v14, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 514
    .line 515
    .line 516
    invoke-static {v9, v0, v2, v0, v1}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 517
    .line 518
    .line 519
    move-object/from16 v1, v20

    .line 520
    .line 521
    invoke-static {v4, v1, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 522
    .line 523
    .line 524
    sget v1, Lk8/u;->c:F

    .line 525
    .line 526
    invoke-static {v6, v1}, LS/f1;->k(LO0/i;F)LO0/i;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    sget v2, Lk8/u;->a:F

    .line 531
    .line 532
    const/4 v4, 0x0

    .line 533
    invoke-static {v1, v4, v2, v5}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 534
    .line 535
    .line 536
    move-result-object v1

    .line 537
    const v2, 0x3e4ccccd    # 0.2f

    .line 538
    .line 539
    .line 540
    invoke-static {v1, v2}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 541
    .line 542
    .line 543
    move-result-object v1

    .line 544
    sget-object v2, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 545
    .line 546
    invoke-virtual {v2}, Lj7/a;->a()Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object v8

    .line 550
    new-instance v12, LV0/B;

    .line 551
    .line 552
    invoke-direct {v12, v3}, LV0/B;-><init>([F)V

    .line 553
    .line 554
    .line 555
    new-instance v2, Ll6/a;

    .line 556
    .line 557
    invoke-direct {v2}, Ll6/a;-><init>()V

    .line 558
    .line 559
    .line 560
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 561
    .line 562
    .line 563
    move-result-object v14

    .line 564
    move/from16 v2, v18

    .line 565
    .line 566
    and-int/lit16 v2, v2, 0x380

    .line 567
    .line 568
    or-int/lit8 v19, v2, 0x36

    .line 569
    .line 570
    const/16 v16, 0x0

    .line 571
    .line 572
    const/16 v17, 0x0

    .line 573
    .line 574
    const/high16 v6, 0x3f800000    # 1.0f

    .line 575
    .line 576
    const/4 v9, 0x0

    .line 577
    const/4 v10, 0x0

    .line 578
    const/4 v11, 0x0

    .line 579
    const/4 v13, 0x0

    .line 580
    const/4 v15, 0x0

    .line 581
    const/16 v20, 0x0

    .line 582
    .line 583
    const/16 v21, 0x1d70

    .line 584
    .line 585
    move-object/from16 v18, v0

    .line 586
    .line 587
    move v0, v5

    .line 588
    move v3, v7

    .line 589
    move-object/from16 v7, p4

    .line 590
    .line 591
    move-object v5, v1

    .line 592
    invoke-static/range {v5 .. v21}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 593
    .line 594
    .line 595
    move-object/from16 v1, v18

    .line 596
    .line 597
    invoke-virtual {v1, v0}, Lz0/q;->Y(Z)V

    .line 598
    .line 599
    .line 600
    goto :goto_9

    .line 601
    :cond_10
    move-object v1, v0

    .line 602
    move v0, v5

    .line 603
    const/4 v3, 0x0

    .line 604
    :goto_9
    invoke-virtual {v1, v3}, Lz0/q;->Y(Z)V

    .line 605
    .line 606
    .line 607
    invoke-virtual {v1, v0}, Lz0/q;->Y(Z)V

    .line 608
    .line 609
    .line 610
    move-object/from16 v3, p2

    .line 611
    .line 612
    :goto_a
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    .line 613
    .line 614
    .line 615
    move-result-object v6

    .line 616
    if-eqz v6, :cond_11

    .line 617
    .line 618
    new-instance v0, Lk8/s;

    .line 619
    .line 620
    move/from16 v1, p0

    .line 621
    .line 622
    move/from16 v2, p1

    .line 623
    .line 624
    move-object/from16 v4, p3

    .line 625
    .line 626
    move-object/from16 v5, p4

    .line 627
    .line 628
    invoke-direct/range {v0 .. v5}, Lk8/s;-><init>(IILO0/i;Ljava/lang/String;Ljava/lang/String;)V

    .line 629
    .line 630
    .line 631
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 632
    .line 633
    :cond_11
    return-void

    .line 634
    :cond_12
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 635
    .line 636
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 637
    .line 638
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 639
    .line 640
    .line 641
    throw v0
.end method
