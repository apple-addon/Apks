.class public LM4/j;
.super LM4/p;
.source "SourceFile"


# instance fields
.field public g:LM4/k;


# direct methods
.method public constructor <init>(LN4/a;LO4/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM4/p;-><init>(LN4/a;LO4/b;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LM4/k;

    .line 5
    .line 6
    invoke-direct {p1}, LM4/k;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LM4/j;->g:LM4/k;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public b(Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;)V
    .locals 35

    .line 1
    move-object/from16 v14, p0

    .line 2
    .line 3
    move-object/from16 v12, p6

    .line 4
    .line 5
    iget-object v0, v14, LM4/p;->b:LO4/b;

    .line 6
    .line 7
    invoke-virtual {v0}, LO4/b;->z()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 15
    .line 16
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, v14, LM4/p;->b:LO4/b;

    .line 20
    .line 21
    invoke-virtual {v0}, LO4/b;->i()F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 26
    .line 27
    .line 28
    iget-object v0, v14, LM4/p;->b:LO4/b;

    .line 29
    .line 30
    div-int/lit8 v1, p5, 0x5

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {v14, v0, v1, v2}, LM4/a;->n(LO4/b;IF)I

    .line 34
    .line 35
    .line 36
    move-result v9

    .line 37
    add-int v17, p2, p4

    .line 38
    .line 39
    iget-object v0, v14, LM4/p;->a:LN4/a;

    .line 40
    .line 41
    invoke-virtual {v0}, LN4/a;->e()I

    .line 42
    .line 43
    .line 44
    move-result v15

    .line 45
    new-array v13, v15, [Ljava/lang/String;

    .line 46
    .line 47
    const-wide/16 v0, 0x0

    .line 48
    .line 49
    const/16 v16, 0x0

    .line 50
    .line 51
    move-wide/from16 v18, v0

    .line 52
    .line 53
    const/4 v0, 0x0

    .line 54
    :goto_0
    if-ge v0, v15, :cond_0

    .line 55
    .line 56
    iget-object v1, v14, LM4/p;->a:LN4/a;

    .line 57
    .line 58
    invoke-virtual {v1, v0}, LN4/a;->g(I)D

    .line 59
    .line 60
    .line 61
    move-result-wide v1

    .line 62
    add-double v18, v18, v1

    .line 63
    .line 64
    iget-object v1, v14, LM4/p;->a:LN4/a;

    .line 65
    .line 66
    invoke-virtual {v1, v0}, LN4/a;->d(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    aput-object v1, v13, v0

    .line 71
    .line 72
    add-int/lit8 v0, v0, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    iget-object v0, v14, LM4/p;->b:LO4/b;

    .line 76
    .line 77
    invoke-virtual {v0}, LO4/b;->E()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_1

    .line 82
    .line 83
    iget-object v2, v14, LM4/p;->b:LO4/b;

    .line 84
    .line 85
    const/4 v11, 0x1

    .line 86
    move-object/from16 v0, p0

    .line 87
    .line 88
    move-object/from16 v1, p1

    .line 89
    .line 90
    move-object v3, v13

    .line 91
    move/from16 v4, p2

    .line 92
    .line 93
    move/from16 v5, v17

    .line 94
    .line 95
    move/from16 v6, p3

    .line 96
    .line 97
    move/from16 v7, p4

    .line 98
    .line 99
    move/from16 v8, p5

    .line 100
    .line 101
    move-object/from16 v10, p6

    .line 102
    .line 103
    invoke-virtual/range {v0 .. v11}, LM4/a;->e(Landroid/graphics/Canvas;LO4/b;[Ljava/lang/String;IIIIIILandroid/graphics/Paint;Z)I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    move/from16 v20, v0

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_1
    move/from16 v20, v9

    .line 111
    .line 112
    :goto_1
    add-int v0, p3, p5

    .line 113
    .line 114
    sub-int v10, v0, v20

    .line 115
    .line 116
    iget-object v1, v14, LM4/p;->b:LO4/b;

    .line 117
    .line 118
    const/4 v8, 0x0

    .line 119
    const/4 v9, 0x0

    .line 120
    move-object/from16 v0, p0

    .line 121
    .line 122
    move-object/from16 v2, p1

    .line 123
    .line 124
    move/from16 v3, p2

    .line 125
    .line 126
    move/from16 v4, p3

    .line 127
    .line 128
    move/from16 v5, p4

    .line 129
    .line 130
    move/from16 v6, p5

    .line 131
    .line 132
    move-object/from16 v7, p6

    .line 133
    .line 134
    invoke-virtual/range {v0 .. v9}, LM4/a;->c(LO4/b;Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;ZI)V

    .line 135
    .line 136
    .line 137
    iget-object v0, v14, LM4/p;->b:LO4/b;

    .line 138
    .line 139
    invoke-virtual {v0}, LO4/b;->s()F

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    sub-int v1, v17, p2

    .line 144
    .line 145
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    sub-int v2, v10, p3

    .line 150
    .line 151
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    int-to-double v1, v1

    .line 160
    const-wide v3, 0x3fd6666666666666L    # 0.35

    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    mul-double v1, v1, v3

    .line 166
    .line 167
    iget-object v3, v14, LM4/p;->b:LO4/b;

    .line 168
    .line 169
    invoke-virtual {v3}, LO4/b;->n()F

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    float-to-double v3, v3

    .line 174
    mul-double v1, v1, v3

    .line 175
    .line 176
    double-to-int v11, v1

    .line 177
    iget v1, v14, LM4/p;->c:I

    .line 178
    .line 179
    const v2, 0x7fffffff

    .line 180
    .line 181
    .line 182
    if-ne v1, v2, :cond_2

    .line 183
    .line 184
    add-int v1, p2, v17

    .line 185
    .line 186
    div-int/lit8 v1, v1, 0x2

    .line 187
    .line 188
    iput v1, v14, LM4/p;->c:I

    .line 189
    .line 190
    :cond_2
    iget v1, v14, LM4/p;->d:I

    .line 191
    .line 192
    if-ne v1, v2, :cond_3

    .line 193
    .line 194
    add-int v10, v10, p3

    .line 195
    .line 196
    div-int/lit8 v10, v10, 0x2

    .line 197
    .line 198
    iput v10, v14, LM4/p;->d:I

    .line 199
    .line 200
    :cond_3
    iget-object v1, v14, LM4/j;->g:LM4/k;

    .line 201
    .line 202
    iget v2, v14, LM4/p;->c:I

    .line 203
    .line 204
    iget v3, v14, LM4/p;->d:I

    .line 205
    .line 206
    invoke-virtual {v1, v11, v2, v3}, LM4/k;->g(III)V

    .line 207
    .line 208
    .line 209
    iget-object v1, v14, LM4/j;->g:LM4/k;

    .line 210
    .line 211
    invoke-virtual {v1, v15}, LM4/k;->b(I)Z

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    xor-int/lit8 v21, v1, 0x1

    .line 216
    .line 217
    if-eqz v21, :cond_4

    .line 218
    .line 219
    iget-object v1, v14, LM4/j;->g:LM4/k;

    .line 220
    .line 221
    invoke-virtual {v1}, LM4/k;->c()V

    .line 222
    .line 223
    .line 224
    :cond_4
    int-to-float v1, v11

    .line 225
    const v2, 0x3f666666    # 0.9f

    .line 226
    .line 227
    .line 228
    mul-float v22, v1, v2

    .line 229
    .line 230
    const v2, 0x3f8ccccd    # 1.1f

    .line 231
    .line 232
    .line 233
    mul-float v23, v1, v2

    .line 234
    .line 235
    new-instance v10, Landroid/graphics/RectF;

    .line 236
    .line 237
    iget v1, v14, LM4/p;->c:I

    .line 238
    .line 239
    sub-int v2, v1, v11

    .line 240
    .line 241
    int-to-float v2, v2

    .line 242
    iget v3, v14, LM4/p;->d:I

    .line 243
    .line 244
    sub-int v4, v3, v11

    .line 245
    .line 246
    int-to-float v4, v4

    .line 247
    add-int/2addr v1, v11

    .line 248
    int-to-float v1, v1

    .line 249
    add-int/2addr v3, v11

    .line 250
    int-to-float v3, v3

    .line 251
    invoke-direct {v10, v2, v4, v1, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 252
    .line 253
    .line 254
    new-instance v24, Ljava/util/ArrayList;

    .line 255
    .line 256
    invoke-direct/range {v24 .. v24}, Ljava/util/ArrayList;-><init>()V

    .line 257
    .line 258
    .line 259
    move v2, v0

    .line 260
    const/4 v1, 0x0

    .line 261
    :goto_2
    if-ge v1, v15, :cond_9

    .line 262
    .line 263
    iget-object v0, v14, LM4/p;->b:LO4/b;

    .line 264
    .line 265
    invoke-virtual {v0, v1}, LO4/b;->p(I)LO4/d;

    .line 266
    .line 267
    .line 268
    move-result-object v16

    .line 269
    invoke-virtual/range {v16 .. v16}, LO4/d;->i()Z

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    if-eqz v0, :cond_5

    .line 274
    .line 275
    new-instance v0, Landroid/graphics/RadialGradient;

    .line 276
    .line 277
    iget v3, v14, LM4/p;->c:I

    .line 278
    .line 279
    int-to-float v4, v3

    .line 280
    iget v3, v14, LM4/p;->d:I

    .line 281
    .line 282
    int-to-float v5, v3

    .line 283
    invoke-virtual/range {v16 .. v16}, LO4/d;->c()I

    .line 284
    .line 285
    .line 286
    move-result v7

    .line 287
    invoke-virtual/range {v16 .. v16}, LO4/d;->e()I

    .line 288
    .line 289
    .line 290
    move-result v8

    .line 291
    sget-object v9, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 292
    .line 293
    move-object v3, v0

    .line 294
    move/from16 v6, v23

    .line 295
    .line 296
    invoke-direct/range {v3 .. v9}, Landroid/graphics/RadialGradient;-><init>(FFFIILandroid/graphics/Shader$TileMode;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 300
    .line 301
    .line 302
    goto :goto_3

    .line 303
    :cond_5
    invoke-virtual/range {v16 .. v16}, LO4/d;->b()I

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 308
    .line 309
    .line 310
    :goto_3
    iget-object v0, v14, LM4/p;->a:LN4/a;

    .line 311
    .line 312
    invoke-virtual {v0, v1}, LN4/a;->g(I)D

    .line 313
    .line 314
    .line 315
    move-result-wide v3

    .line 316
    double-to-float v9, v3

    .line 317
    float-to-double v3, v9

    .line 318
    div-double v3, v3, v18

    .line 319
    .line 320
    const-wide v5, 0x4076800000000000L    # 360.0

    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    mul-double v3, v3, v5

    .line 326
    .line 327
    double-to-float v8, v3

    .line 328
    invoke-virtual/range {v16 .. v16}, LO4/d;->j()Z

    .line 329
    .line 330
    .line 331
    move-result v0

    .line 332
    const/high16 v25, 0x40000000    # 2.0f

    .line 333
    .line 334
    if-eqz v0, :cond_6

    .line 335
    .line 336
    div-float v0, v8, v25

    .line 337
    .line 338
    add-float/2addr v0, v2

    .line 339
    const/high16 v3, 0x42b40000    # 90.0f

    .line 340
    .line 341
    sub-float/2addr v3, v0

    .line 342
    float-to-double v3, v3

    .line 343
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    .line 344
    .line 345
    .line 346
    move-result-wide v3

    .line 347
    int-to-double v5, v11

    .line 348
    const-wide v26, 0x3fb999999999999aL    # 0.1

    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    mul-double v5, v5, v26

    .line 354
    .line 355
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    .line 356
    .line 357
    .line 358
    move-result-wide v26

    .line 359
    move v7, v1

    .line 360
    mul-double v0, v5, v26

    .line 361
    .line 362
    double-to-float v1, v0

    .line 363
    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    .line 364
    .line 365
    .line 366
    move-result-wide v3

    .line 367
    mul-double v5, v5, v3

    .line 368
    .line 369
    double-to-float v6, v5

    .line 370
    invoke-virtual {v10, v1, v6}, Landroid/graphics/RectF;->offset(FF)V

    .line 371
    .line 372
    .line 373
    const/4 v4, 0x1

    .line 374
    move-object/from16 v0, p1

    .line 375
    .line 376
    move v5, v1

    .line 377
    move-object v1, v10

    .line 378
    move v3, v2

    .line 379
    move/from16 v26, v3

    .line 380
    .line 381
    move v3, v8

    .line 382
    move/from16 v27, v9

    .line 383
    .line 384
    move v9, v5

    .line 385
    move-object/from16 v5, p6

    .line 386
    .line 387
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 388
    .line 389
    .line 390
    neg-float v0, v9

    .line 391
    neg-float v1, v6

    .line 392
    invoke-virtual {v10, v0, v1}, Landroid/graphics/RectF;->offset(FF)V

    .line 393
    .line 394
    .line 395
    goto :goto_4

    .line 396
    :cond_6
    move v7, v1

    .line 397
    move/from16 v26, v2

    .line 398
    .line 399
    move/from16 v27, v9

    .line 400
    .line 401
    const/4 v4, 0x1

    .line 402
    move-object/from16 v0, p1

    .line 403
    .line 404
    move-object v1, v10

    .line 405
    move v3, v8

    .line 406
    move-object/from16 v5, p6

    .line 407
    .line 408
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 409
    .line 410
    .line 411
    :goto_4
    invoke-virtual/range {v16 .. v16}, LO4/d;->b()I

    .line 412
    .line 413
    .line 414
    move-result v0

    .line 415
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 416
    .line 417
    .line 418
    const/4 v0, 0x0

    .line 419
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 420
    .line 421
    .line 422
    iget-object v0, v14, LM4/p;->a:LN4/a;

    .line 423
    .line 424
    invoke-virtual {v0, v7}, LN4/a;->d(I)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    iget-object v0, v14, LM4/p;->b:LO4/b;

    .line 429
    .line 430
    move-object v3, v0

    .line 431
    iget v5, v14, LM4/p;->c:I

    .line 432
    .line 433
    iget v6, v14, LM4/p;->d:I

    .line 434
    .line 435
    invoke-virtual {v0}, LO4/b;->h()I

    .line 436
    .line 437
    .line 438
    move-result v0

    .line 439
    move-object/from16 v28, v13

    .line 440
    .line 441
    move v13, v0

    .line 442
    const/4 v0, 0x1

    .line 443
    move/from16 v29, v15

    .line 444
    .line 445
    move v15, v0

    .line 446
    const/16 v16, 0x0

    .line 447
    .line 448
    move-object/from16 v0, p0

    .line 449
    .line 450
    move-object/from16 v1, p1

    .line 451
    .line 452
    move-object/from16 v4, v24

    .line 453
    .line 454
    move v9, v7

    .line 455
    move/from16 v7, v22

    .line 456
    .line 457
    move/from16 v30, v8

    .line 458
    .line 459
    move/from16 v8, v23

    .line 460
    .line 461
    move/from16 v31, v9

    .line 462
    .line 463
    move/from16 v32, v27

    .line 464
    .line 465
    move/from16 v9, v26

    .line 466
    .line 467
    move-object/from16 v27, v10

    .line 468
    .line 469
    move/from16 v10, v30

    .line 470
    .line 471
    move/from16 v33, v11

    .line 472
    .line 473
    move/from16 v11, p2

    .line 474
    .line 475
    move/from16 v12, v17

    .line 476
    .line 477
    move-object/from16 v14, p6

    .line 478
    .line 479
    invoke-virtual/range {v0 .. v16}, LM4/a;->d(Landroid/graphics/Canvas;Ljava/lang/String;LO4/b;Ljava/util/List;IIFFFFIIILandroid/graphics/Paint;ZZ)V

    .line 480
    .line 481
    .line 482
    move-object/from16 v14, p0

    .line 483
    .line 484
    iget-object v0, v14, LM4/p;->b:LO4/b;

    .line 485
    .line 486
    invoke-virtual {v0}, LO4/b;->C()Z

    .line 487
    .line 488
    .line 489
    move-result v0

    .line 490
    if-eqz v0, :cond_7

    .line 491
    .line 492
    iget-object v0, v14, LM4/p;->b:LO4/b;

    .line 493
    .line 494
    move/from16 v12, v31

    .line 495
    .line 496
    invoke-virtual {v0, v12}, LO4/b;->p(I)LO4/d;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    invoke-virtual {v0}, LO4/d;->a()Ljava/text/NumberFormat;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    iget-object v1, v14, LM4/p;->a:LN4/a;

    .line 505
    .line 506
    invoke-virtual {v1, v12}, LN4/a;->g(I)D

    .line 507
    .line 508
    .line 509
    move-result-wide v1

    .line 510
    invoke-virtual {v14, v0, v1, v2}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    iget-object v0, v14, LM4/p;->b:LO4/b;

    .line 515
    .line 516
    move-object v3, v0

    .line 517
    iget v5, v14, LM4/p;->c:I

    .line 518
    .line 519
    iget v6, v14, LM4/p;->d:I

    .line 520
    .line 521
    div-float v7, v22, v25

    .line 522
    .line 523
    div-float v8, v23, v25

    .line 524
    .line 525
    invoke-virtual {v0}, LO4/b;->h()I

    .line 526
    .line 527
    .line 528
    move-result v13

    .line 529
    const/4 v15, 0x0

    .line 530
    const/16 v16, 0x1

    .line 531
    .line 532
    move-object/from16 v0, p0

    .line 533
    .line 534
    move-object/from16 v1, p1

    .line 535
    .line 536
    move-object/from16 v4, v24

    .line 537
    .line 538
    move/from16 v9, v26

    .line 539
    .line 540
    move/from16 v10, v30

    .line 541
    .line 542
    move/from16 v11, p2

    .line 543
    .line 544
    move/from16 v34, v12

    .line 545
    .line 546
    move/from16 v12, v17

    .line 547
    .line 548
    move-object/from16 v14, p6

    .line 549
    .line 550
    invoke-virtual/range {v0 .. v16}, LM4/a;->d(Landroid/graphics/Canvas;Ljava/lang/String;LO4/b;Ljava/util/List;IIFFFFIIILandroid/graphics/Paint;ZZ)V

    .line 551
    .line 552
    .line 553
    goto :goto_5

    .line 554
    :cond_7
    move/from16 v34, v31

    .line 555
    .line 556
    :goto_5
    move-object/from16 v12, p0

    .line 557
    .line 558
    if-eqz v21, :cond_8

    .line 559
    .line 560
    iget-object v0, v12, LM4/j;->g:LM4/k;

    .line 561
    .line 562
    move/from16 v2, v26

    .line 563
    .line 564
    move/from16 v4, v30

    .line 565
    .line 566
    move/from16 v3, v32

    .line 567
    .line 568
    move/from16 v1, v34

    .line 569
    .line 570
    invoke-virtual {v0, v1, v3, v2, v4}, LM4/k;->a(IFFF)V

    .line 571
    .line 572
    .line 573
    goto :goto_6

    .line 574
    :cond_8
    move/from16 v2, v26

    .line 575
    .line 576
    move/from16 v4, v30

    .line 577
    .line 578
    move/from16 v1, v34

    .line 579
    .line 580
    :goto_6
    add-float/2addr v2, v4

    .line 581
    add-int/lit8 v1, v1, 0x1

    .line 582
    .line 583
    move-object v14, v12

    .line 584
    move-object/from16 v10, v27

    .line 585
    .line 586
    move-object/from16 v13, v28

    .line 587
    .line 588
    move/from16 v15, v29

    .line 589
    .line 590
    move/from16 v11, v33

    .line 591
    .line 592
    move-object/from16 v12, p6

    .line 593
    .line 594
    goto/16 :goto_2

    .line 595
    .line 596
    :cond_9
    move-object/from16 v28, v13

    .line 597
    .line 598
    move-object v12, v14

    .line 599
    invoke-interface/range {v24 .. v24}, Ljava/util/List;->clear()V

    .line 600
    .line 601
    .line 602
    iget-object v2, v12, LM4/p;->b:LO4/b;

    .line 603
    .line 604
    const/4 v11, 0x0

    .line 605
    move-object/from16 v0, p0

    .line 606
    .line 607
    move-object/from16 v1, p1

    .line 608
    .line 609
    move-object/from16 v3, v28

    .line 610
    .line 611
    move/from16 v4, p2

    .line 612
    .line 613
    move/from16 v5, v17

    .line 614
    .line 615
    move/from16 v6, p3

    .line 616
    .line 617
    move/from16 v7, p4

    .line 618
    .line 619
    move/from16 v8, p5

    .line 620
    .line 621
    move/from16 v9, v20

    .line 622
    .line 623
    move-object/from16 v10, p6

    .line 624
    .line 625
    invoke-virtual/range {v0 .. v11}, LM4/a;->e(Landroid/graphics/Canvas;LO4/b;[Ljava/lang/String;IIIIIILandroid/graphics/Paint;Z)I

    .line 626
    .line 627
    .line 628
    move/from16 v2, p2

    .line 629
    .line 630
    move/from16 v3, p3

    .line 631
    .line 632
    move/from16 v4, p4

    .line 633
    .line 634
    move-object/from16 v5, p6

    .line 635
    .line 636
    invoke-virtual/range {v0 .. v5}, LM4/p;->r(Landroid/graphics/Canvas;IIILandroid/graphics/Paint;)V

    .line 637
    .line 638
    .line 639
    return-void
.end method

.method public o(LN4/c;)LN4/e;
    .locals 1

    .line 1
    iget-object v0, p0, LM4/j;->g:LM4/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LM4/k;->e(LN4/c;)LN4/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
