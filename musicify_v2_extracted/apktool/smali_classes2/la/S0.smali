.class public final Lla/S0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/v;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lla/v0;

.field public final synthetic c:J


# direct methods
.method public constructor <init>(Lla/j2;FLla/v0;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lla/S0;->a:F

    .line 5
    .line 6
    iput-object p3, p0, Lla/S0;->b:Lla/v0;

    .line 7
    .line 8
    iput-wide p4, p0, Lla/S0;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 43

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    check-cast v4, LS/v;

    .line 6
    .line 7
    move-object/from16 v12, p2

    .line 8
    .line 9
    check-cast v12, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v5, p3

    .line 12
    .line 13
    check-cast v5, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    const-string v6, "$this$BoxWithConstraints"

    .line 20
    .line 21
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v6, v5, 0x6

    .line 25
    .line 26
    if-nez v6, :cond_1

    .line 27
    .line 28
    invoke-interface {v12, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_0

    .line 33
    .line 34
    const/4 v6, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v6, 0x2

    .line 37
    :goto_0
    or-int/2addr v5, v6

    .line 38
    :cond_1
    and-int/lit8 v5, v5, 0x13

    .line 39
    .line 40
    const/16 v6, 0x12

    .line 41
    .line 42
    if-ne v5, v6, :cond_3

    .line 43
    .line 44
    invoke-interface {v12}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-nez v5, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {v12}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_b

    .line 55
    .line 56
    :cond_3
    :goto_1
    invoke-interface {v4}, LS/v;->d()F

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    const/4 v15, 0x0

    .line 61
    int-to-float v11, v15

    .line 62
    invoke-static {v4, v11}, LO1/f;->a(FF)I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-gtz v5, :cond_4

    .line 67
    .line 68
    goto/16 :goto_b

    .line 69
    .line 70
    :cond_4
    const/high16 v5, 0x3f000000    # 0.5f

    .line 71
    .line 72
    mul-float v14, v4, v5

    .line 73
    .line 74
    invoke-static {v12}, LRb/I;->e(Lz0/n;)Z

    .line 75
    .line 76
    .line 77
    move-result v18

    .line 78
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 79
    .line 80
    invoke-interface {v12, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    check-cast v5, Landroid/content/res/Configuration;

    .line 85
    .line 86
    iget v5, v5, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 87
    .line 88
    int-to-float v13, v5

    .line 89
    sget v16, Lla/h2;->b:F

    .line 90
    .line 91
    add-float v5, v13, v16

    .line 92
    .line 93
    const/high16 v6, 0x40400000    # 3.0f

    .line 94
    .line 95
    mul-float v7, v14, v6

    .line 96
    .line 97
    new-instance v8, LO1/f;

    .line 98
    .line 99
    invoke-direct {v8, v7}, LO1/f;-><init>(F)V

    .line 100
    .line 101
    .line 102
    new-instance v7, LO1/f;

    .line 103
    .line 104
    invoke-direct {v7, v5}, LO1/f;-><init>(F)V

    .line 105
    .line 106
    .line 107
    invoke-static {v8, v7}, Lcom/apple/android/music/library3/librarypin/o;->k(LO1/f;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    check-cast v7, LO1/f;

    .line 112
    .line 113
    const v8, -0xf18da74

    .line 114
    .line 115
    .line 116
    invoke-interface {v12, v8}, Lz0/n;->P(I)V

    .line 117
    .line 118
    .line 119
    iget v8, v0, Lla/S0;->a:F

    .line 120
    .line 121
    if-eqz v18, :cond_5

    .line 122
    .line 123
    iget v7, v7, LO1/f;->a:F

    .line 124
    .line 125
    invoke-static {v8, v7, v12}, Lla/p0;->h(FFLz0/n;)F

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    :cond_5
    move/from16 v20, v8

    .line 130
    .line 131
    invoke-interface {v12}, Lz0/n;->J()V

    .line 132
    .line 133
    .line 134
    mul-float v17, v14, v20

    .line 135
    .line 136
    mul-float v8, v17, v6

    .line 137
    .line 138
    add-float v6, v17, v8

    .line 139
    .line 140
    invoke-static {v12}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 141
    .line 142
    .line 143
    move-result-object v19

    .line 144
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 145
    .line 146
    const/high16 v9, 0x3f800000    # 1.0f

    .line 147
    .line 148
    invoke-static {v7, v9}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object v10

    .line 152
    invoke-static {v10, v6}, LS/f1;->i(LO0/i;F)LO0/i;

    .line 153
    .line 154
    .line 155
    move-result-object v10

    .line 156
    const/16 v21, 0x1

    .line 157
    .line 158
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 159
    .line 160
    invoke-static {v1, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 161
    .line 162
    .line 163
    move-result-object v9

    .line 164
    invoke-interface {v12}, Lz0/n;->m()J

    .line 165
    .line 166
    .line 167
    move-result-wide v22

    .line 168
    invoke-static/range {v22 .. v23}, Ljava/lang/Long;->hashCode(J)I

    .line 169
    .line 170
    .line 171
    move-result v22

    .line 172
    invoke-interface {v12}, Lz0/n;->q()Lz0/J0;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    invoke-static {v10, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 177
    .line 178
    .line 179
    move-result-object v10

    .line 180
    sget-object v24, Lo1/g;->I:Lo1/g$a;

    .line 181
    .line 182
    invoke-virtual/range {v24 .. v24}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    move/from16 v24, v13

    .line 186
    .line 187
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 188
    .line 189
    invoke-interface {v12}, Lz0/n;->k()Lz0/c;

    .line 190
    .line 191
    .line 192
    move-result-object v25

    .line 193
    const/16 v26, 0x0

    .line 194
    .line 195
    if-eqz v25, :cond_17

    .line 196
    .line 197
    invoke-interface {v12}, Lz0/n;->G()V

    .line 198
    .line 199
    .line 200
    invoke-interface {v12}, Lz0/n;->g()Z

    .line 201
    .line 202
    .line 203
    move-result v25

    .line 204
    if-eqz v25, :cond_6

    .line 205
    .line 206
    invoke-interface {v12, v13}, Lz0/n;->H(Loi/a;)V

    .line 207
    .line 208
    .line 209
    :goto_2
    move-object/from16 p2, v13

    .line 210
    .line 211
    goto :goto_3

    .line 212
    :cond_6
    invoke-interface {v12}, Lz0/n;->r()V

    .line 213
    .line 214
    .line 215
    goto :goto_2

    .line 216
    :goto_3
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 217
    .line 218
    invoke-static {v9, v13, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 219
    .line 220
    .line 221
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 222
    .line 223
    invoke-static {v3, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 224
    .line 225
    .line 226
    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    move-object/from16 p3, v13

    .line 231
    .line 232
    sget-object v13, Lo1/g$a;->g:Lo1/g$a$b;

    .line 233
    .line 234
    invoke-static {v12, v3, v13}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 235
    .line 236
    .line 237
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 238
    .line 239
    invoke-static {v12, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 240
    .line 241
    .line 242
    move-object/from16 v22, v13

    .line 243
    .line 244
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 245
    .line 246
    invoke-static {v10, v13, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 247
    .line 248
    .line 249
    iget-object v10, v0, Lla/S0;->b:Lla/v0;

    .line 250
    .line 251
    iget-object v2, v10, Lla/v0;->d:Ljava/lang/String;

    .line 252
    .line 253
    if-eqz v2, :cond_7

    .line 254
    .line 255
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 256
    .line 257
    .line 258
    move-result v27

    .line 259
    if-nez v27, :cond_7

    .line 260
    .line 261
    goto :goto_4

    .line 262
    :cond_7
    move-object/from16 v2, v26

    .line 263
    .line 264
    :goto_4
    const v15, -0x2aa4358a

    .line 265
    .line 266
    .line 267
    invoke-interface {v12, v15}, Lz0/n;->P(I)V

    .line 268
    .line 269
    .line 270
    invoke-interface {v12, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v15

    .line 274
    move/from16 v28, v4

    .line 275
    .line 276
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    move-object/from16 v29, v13

    .line 281
    .line 282
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 283
    .line 284
    if-nez v15, :cond_8

    .line 285
    .line 286
    if-ne v4, v13, :cond_9

    .line 287
    .line 288
    :cond_8
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 289
    .line 290
    invoke-static {v4}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 291
    .line 292
    .line 293
    move-result-object v4

    .line 294
    invoke-interface {v12, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    :cond_9
    check-cast v4, Lz0/t0;

    .line 298
    .line 299
    invoke-interface {v12}, Lz0/n;->J()V

    .line 300
    .line 301
    .line 302
    invoke-static {v12}, LV0/N;->a(Lz0/n;)LY0/e;

    .line 303
    .line 304
    .line 305
    move-result-object v15

    .line 306
    move/from16 v30, v16

    .line 307
    .line 308
    invoke-static {v12}, LV0/N;->a(Lz0/n;)LY0/e;

    .line 309
    .line 310
    .line 311
    move-result-object v16

    .line 312
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v31

    .line 316
    check-cast v31, Ljava/lang/Boolean;

    .line 317
    .line 318
    invoke-virtual/range {v31 .. v31}, Ljava/lang/Boolean;->booleanValue()Z

    .line 319
    .line 320
    .line 321
    move-result v31

    .line 322
    if-eqz v31, :cond_a

    .line 323
    .line 324
    const/16 v31, 0x0

    .line 325
    .line 326
    :goto_5
    move/from16 v32, v5

    .line 327
    .line 328
    goto :goto_6

    .line 329
    :cond_a
    const/high16 v31, 0x3f800000    # 1.0f

    .line 330
    .line 331
    goto :goto_5

    .line 332
    :goto_6
    sget-object v5, LI/D;->a:LI/w;

    .line 333
    .line 334
    move/from16 v33, v6

    .line 335
    .line 336
    const/16 v6, 0x190

    .line 337
    .line 338
    move-object/from16 v34, v7

    .line 339
    .line 340
    move/from16 v35, v8

    .line 341
    .line 342
    const/4 v7, 0x0

    .line 343
    const/4 v8, 0x2

    .line 344
    invoke-static {v6, v7, v5, v8}, LI/m;->f(IILI/B;I)LI/R0;

    .line 345
    .line 346
    .line 347
    move-result-object v6

    .line 348
    move-object v5, v9

    .line 349
    const/16 v9, 0xc00

    .line 350
    .line 351
    move-object v7, v10

    .line 352
    const/16 v10, 0x14

    .line 353
    .line 354
    move-object v8, v7

    .line 355
    const-string v7, "ArtistHeaderTabletPosterAlpha"

    .line 356
    .line 357
    move-object/from16 v36, v5

    .line 358
    .line 359
    move/from16 p1, v14

    .line 360
    .line 361
    move/from16 v5, v31

    .line 362
    .line 363
    move-object v14, v8

    .line 364
    move-object v8, v12

    .line 365
    const/high16 v12, 0x3f800000    # 1.0f

    .line 366
    .line 367
    invoke-static/range {v5 .. v10}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 368
    .line 369
    .line 370
    move-result-object v5

    .line 371
    move-object v6, v5

    .line 372
    iget-object v5, v14, Lla/v0;->b:Ljava/lang/String;

    .line 373
    .line 374
    move-object v10, v8

    .line 375
    const/high16 v8, 0x40000000    # 2.0f

    .line 376
    .line 377
    iget-object v9, v14, Lla/v0;->c:Ljava/lang/String;

    .line 378
    .line 379
    move/from16 v7, p1

    .line 380
    .line 381
    move-object v12, v6

    .line 382
    move/from16 v6, v28

    .line 383
    .line 384
    invoke-static/range {v5 .. v10}, LSb/V2;->b(Ljava/lang/String;FFFLjava/lang/String;Lz0/n;)LSb/R2;

    .line 385
    .line 386
    .line 387
    move-result-object v5

    .line 388
    move-object v8, v10

    .line 389
    const-string v6, "ArtistHeaderTabletStillReveal"

    .line 390
    .line 391
    invoke-static {v5, v6, v8}, LSb/V2;->c(LSb/R2;Ljava/lang/String;Lz0/n;)Lz0/D1;

    .line 392
    .line 393
    .line 394
    move-result-object v6

    .line 395
    const v9, -0x2aa2512e

    .line 396
    .line 397
    .line 398
    invoke-interface {v8, v9}, Lz0/n;->P(I)V

    .line 399
    .line 400
    .line 401
    invoke-interface {v8, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    move-result v9

    .line 405
    invoke-interface {v8, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v10

    .line 409
    or-int/2addr v9, v10

    .line 410
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v10

    .line 414
    if-nez v9, :cond_b

    .line 415
    .line 416
    if-ne v10, v13, :cond_c

    .line 417
    .line 418
    :cond_b
    new-instance v10, Lb0/D;

    .line 419
    .line 420
    const/4 v9, 0x2

    .line 421
    invoke-direct {v10, v12, v9, v6}, Lb0/D;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    invoke-interface {v8, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 425
    .line 426
    .line 427
    :cond_c
    move-object/from16 v25, v10

    .line 428
    .line 429
    check-cast v25, Loi/a;

    .line 430
    .line 431
    invoke-interface {v8}, Lz0/n;->J()V

    .line 432
    .line 433
    .line 434
    const v6, -0x2aa2307d

    .line 435
    .line 436
    .line 437
    invoke-interface {v8, v6}, Lz0/n;->P(I)V

    .line 438
    .line 439
    .line 440
    invoke-interface {v8, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    move-result v6

    .line 444
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v9

    .line 448
    if-nez v6, :cond_d

    .line 449
    .line 450
    if-ne v9, v13, :cond_e

    .line 451
    .line 452
    :cond_d
    new-instance v9, LSb/J4;

    .line 453
    .line 454
    const/4 v6, 0x4

    .line 455
    invoke-direct {v9, v4, v6}, LSb/J4;-><init>(Ljava/lang/Object;I)V

    .line 456
    .line 457
    .line 458
    invoke-interface {v8, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 459
    .line 460
    .line 461
    :cond_e
    move-object/from16 v37, v9

    .line 462
    .line 463
    check-cast v37, Loi/l;

    .line 464
    .line 465
    invoke-interface {v8}, Lz0/n;->J()V

    .line 466
    .line 467
    .line 468
    xor-int/lit8 v10, v18, 0x1

    .line 469
    .line 470
    move-object v6, v13

    .line 471
    move-object v9, v14

    .line 472
    iget-wide v13, v0, Lla/S0;->c:J

    .line 473
    .line 474
    move-object v0, v9

    .line 475
    const/4 v9, 0x0

    .line 476
    move-object/from16 v38, p2

    .line 477
    .line 478
    move-object/from16 v39, p3

    .line 479
    .line 480
    move-object/from16 p2, v4

    .line 481
    .line 482
    move-object/from16 v42, v6

    .line 483
    .line 484
    move-object v12, v8

    .line 485
    move-object/from16 p1, v15

    .line 486
    .line 487
    move/from16 v8, v17

    .line 488
    .line 489
    move-object/from16 v40, v22

    .line 490
    .line 491
    move-object/from16 v41, v29

    .line 492
    .line 493
    move/from16 v4, v33

    .line 494
    .line 495
    move/from16 v15, v35

    .line 496
    .line 497
    move-object/from16 v17, v2

    .line 498
    .line 499
    move-object/from16 v29, v5

    .line 500
    .line 501
    move/from16 v22, v11

    .line 502
    .line 503
    move/from16 v5, v24

    .line 504
    .line 505
    const/high16 v2, 0x3f800000    # 1.0f

    .line 506
    .line 507
    move-object/from16 v24, v0

    .line 508
    .line 509
    move v11, v7

    .line 510
    move-wide v6, v13

    .line 511
    move-object/from16 v0, v34

    .line 512
    .line 513
    const/16 v13, 0x180

    .line 514
    .line 515
    const/16 v14, 0x10

    .line 516
    .line 517
    invoke-static/range {v5 .. v14}, Lla/p0;->j(FJFZZFLz0/n;II)Lla/D1;

    .line 518
    .line 519
    .line 520
    move-result-object v5

    .line 521
    move-wide/from16 v33, v6

    .line 522
    .line 523
    move v14, v8

    .line 524
    move v7, v11

    .line 525
    move-object v8, v12

    .line 526
    invoke-static {v0, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    const-string v6, "$this$totalHeight"

    .line 531
    .line 532
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    invoke-static {v0, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 536
    .line 537
    .line 538
    move-result-object v0

    .line 539
    const v4, -0x2aa198fe

    .line 540
    .line 541
    .line 542
    invoke-interface {v8, v4}, Lz0/n;->P(I)V

    .line 543
    .line 544
    .line 545
    invoke-interface {v8, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    move-result v4

    .line 549
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v6

    .line 553
    if-nez v4, :cond_f

    .line 554
    .line 555
    move-object/from16 v4, v42

    .line 556
    .line 557
    if-ne v6, v4, :cond_10

    .line 558
    .line 559
    goto :goto_7

    .line 560
    :cond_f
    move-object/from16 v4, v42

    .line 561
    .line 562
    :goto_7
    new-instance v6, LG7/f;

    .line 563
    .line 564
    const/4 v9, 0x4

    .line 565
    invoke-direct {v6, v5, v9}, LG7/f;-><init>(Ljava/lang/Object;I)V

    .line 566
    .line 567
    .line 568
    invoke-interface {v8, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 569
    .line 570
    .line 571
    :cond_10
    check-cast v6, Loi/l;

    .line 572
    .line 573
    invoke-interface {v8}, Lz0/n;->J()V

    .line 574
    .line 575
    .line 576
    invoke-static {v0, v6}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 577
    .line 578
    .line 579
    move-result-object v0

    .line 580
    const/4 v6, 0x0

    .line 581
    invoke-static {v1, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 582
    .line 583
    .line 584
    move-result-object v1

    .line 585
    invoke-interface {v8}, Lz0/n;->m()J

    .line 586
    .line 587
    .line 588
    move-result-wide v9

    .line 589
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 590
    .line 591
    .line 592
    move-result v6

    .line 593
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 594
    .line 595
    .line 596
    move-result-object v9

    .line 597
    invoke-static {v0, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 602
    .line 603
    .line 604
    move-result-object v10

    .line 605
    if-eqz v10, :cond_16

    .line 606
    .line 607
    invoke-interface {v8}, Lz0/n;->G()V

    .line 608
    .line 609
    .line 610
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 611
    .line 612
    .line 613
    move-result v10

    .line 614
    if-eqz v10, :cond_11

    .line 615
    .line 616
    move-object/from16 v10, v38

    .line 617
    .line 618
    invoke-interface {v8, v10}, Lz0/n;->H(Loi/a;)V

    .line 619
    .line 620
    .line 621
    :goto_8
    move-object/from16 v10, v39

    .line 622
    .line 623
    goto :goto_9

    .line 624
    :cond_11
    invoke-interface {v8}, Lz0/n;->r()V

    .line 625
    .line 626
    .line 627
    goto :goto_8

    .line 628
    :goto_9
    invoke-static {v1, v10, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 629
    .line 630
    .line 631
    move-object/from16 v1, v36

    .line 632
    .line 633
    invoke-static {v9, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 634
    .line 635
    .line 636
    move-object/from16 v1, v40

    .line 637
    .line 638
    invoke-static {v6, v8, v1, v8, v3}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 639
    .line 640
    .line 641
    move-object/from16 v1, v41

    .line 642
    .line 643
    invoke-static {v0, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 644
    .line 645
    .line 646
    new-instance v0, LO1/f;

    .line 647
    .line 648
    invoke-direct {v0, v15}, LO1/f;-><init>(F)V

    .line 649
    .line 650
    .line 651
    iget v1, v5, Lla/D1;->b:F

    .line 652
    .line 653
    add-float v1, v1, v30

    .line 654
    .line 655
    sub-float/2addr v1, v14

    .line 656
    new-instance v3, LO1/f;

    .line 657
    .line 658
    invoke-direct {v3, v1}, LO1/f;-><init>(F)V

    .line 659
    .line 660
    .line 661
    new-instance v1, LO1/f;

    .line 662
    .line 663
    move/from16 v13, v32

    .line 664
    .line 665
    invoke-direct {v1, v13}, LO1/f;-><init>(F)V

    .line 666
    .line 667
    .line 668
    invoke-static {v3, v1}, Lcom/apple/android/music/library3/librarypin/o;->k(LO1/f;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 669
    .line 670
    .line 671
    move-result-object v1

    .line 672
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/librarypin/o;->k(LO1/f;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 673
    .line 674
    .line 675
    move-result-object v0

    .line 676
    new-instance v1, LO1/f;

    .line 677
    .line 678
    move/from16 v3, v22

    .line 679
    .line 680
    invoke-direct {v1, v3}, LO1/f;-><init>(F)V

    .line 681
    .line 682
    .line 683
    invoke-interface {v0, v1}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 684
    .line 685
    .line 686
    move-result v3

    .line 687
    if-gez v3, :cond_12

    .line 688
    .line 689
    move-object v0, v1

    .line 690
    :cond_12
    check-cast v0, LO1/f;

    .line 691
    .line 692
    cmpl-float v1, v20, v2

    .line 693
    .line 694
    if-lez v1, :cond_13

    .line 695
    .line 696
    sget-object v1, Lm1/k$a;->a:Lm1/k$a$a;

    .line 697
    .line 698
    goto :goto_a

    .line 699
    :cond_13
    sget-object v1, Lm1/k$a;->d:Lm1/k$a$d;

    .line 700
    .line 701
    :goto_a
    const v2, 0x4663a05b

    .line 702
    .line 703
    .line 704
    invoke-interface {v8, v2}, Lz0/n;->P(I)V

    .line 705
    .line 706
    .line 707
    move-object/from16 v2, p2

    .line 708
    .line 709
    invoke-interface {v8, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 710
    .line 711
    .line 712
    move-result v3

    .line 713
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 714
    .line 715
    .line 716
    move-result-object v6

    .line 717
    if-nez v3, :cond_14

    .line 718
    .line 719
    if-ne v6, v4, :cond_15

    .line 720
    .line 721
    :cond_14
    new-instance v6, Lk8/f1;

    .line 722
    .line 723
    move/from16 v3, v21

    .line 724
    .line 725
    invoke-direct {v6, v2, v3}, Lk8/f1;-><init>(Lz0/t0;I)V

    .line 726
    .line 727
    .line 728
    invoke-interface {v8, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 729
    .line 730
    .line 731
    :cond_15
    check-cast v6, Loi/a;

    .line 732
    .line 733
    invoke-interface {v8}, Lz0/n;->J()V

    .line 734
    .line 735
    .line 736
    sget-object v2, LY0/e;->y:LY0/i;

    .line 737
    .line 738
    iget v9, v0, LO1/f;->a:F

    .line 739
    .line 740
    const/16 v22, 0x0

    .line 741
    .line 742
    move-object/from16 v0, v17

    .line 743
    .line 744
    move-object/from16 v17, v6

    .line 745
    .line 746
    move-object v6, v0

    .line 747
    move v0, v14

    .line 748
    move v14, v7

    .line 749
    move v7, v0

    .line 750
    move-object v0, v5

    .line 751
    move-object/from16 v21, v8

    .line 752
    .line 753
    move v8, v15

    .line 754
    move-object/from16 v10, v19

    .line 755
    .line 756
    move-object/from16 v5, v24

    .line 757
    .line 758
    move-object/from16 v12, v25

    .line 759
    .line 760
    move-object/from16 v11, v29

    .line 761
    .line 762
    move-object/from16 v13, v37

    .line 763
    .line 764
    move-object/from16 v15, p1

    .line 765
    .line 766
    move-object/from16 v19, v1

    .line 767
    .line 768
    invoke-static/range {v5 .. v22}, Lla/T0;->i(Lla/v0;Ljava/lang/String;FFFLmh/w;LSb/R2;Loi/a;Loi/l;FLY0/e;LY0/e;Loi/a;ZLm1/k;FLz0/n;I)V

    .line 769
    .line 770
    .line 771
    move v5, v14

    .line 772
    move v14, v7

    .line 773
    move v7, v5

    .line 774
    move-object v5, v10

    .line 775
    move-object/from16 v8, v21

    .line 776
    .line 777
    invoke-static {v7, v14}, Lla/p0;->i(FF)F

    .line 778
    .line 779
    .line 780
    move-result v6

    .line 781
    iget v0, v0, Lla/D1;->b:F

    .line 782
    .line 783
    const/4 v12, 0x0

    .line 784
    move-object v11, v8

    .line 785
    move/from16 v7, v28

    .line 786
    .line 787
    move-wide/from16 v9, v33

    .line 788
    .line 789
    move v8, v0

    .line 790
    invoke-static/range {v5 .. v12}, Lla/T0;->f(Lmh/w;FFFJLz0/n;I)V

    .line 791
    .line 792
    .line 793
    move-object v8, v11

    .line 794
    invoke-interface {v8}, Lz0/n;->u()V

    .line 795
    .line 796
    .line 797
    invoke-interface {v8}, Lz0/n;->u()V

    .line 798
    .line 799
    .line 800
    :goto_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 801
    .line 802
    return-object v0

    .line 803
    :cond_16
    invoke-static {}, LNj/K;->g()V

    .line 804
    .line 805
    .line 806
    throw v26

    .line 807
    :cond_17
    invoke-static {}, LNj/K;->g()V

    .line 808
    .line 809
    .line 810
    throw v26
.end method
