.class public final LA1/D;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/text/TextPaint;

.field public final b:Landroid/text/TextUtils$TruncateAt;

.field public final c:Z

.field public final d:Z

.field public e:LB1/d;

.field public final f:Landroid/text/Layout;

.field public final g:I

.field public final h:I

.field public final i:I

.field public final j:F

.field public final k:F

.field public final l:Z

.field public final m:Landroid/graphics/Paint$FontMetricsInt;

.field public final n:I

.field public final o:[LC1/h;

.field public final p:Landroid/graphics/Rect;

.field public q:LA1/o;


# direct methods
.method public constructor <init>(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IZIIIIIILA1/q;)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    move/from16 v6, p7

    .line 10
    .line 11
    const/4 v12, 0x1

    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    move-object/from16 v4, p3

    .line 16
    .line 17
    iput-object v4, v0, LA1/D;->a:Landroid/text/TextPaint;

    .line 18
    .line 19
    move-object/from16 v7, p5

    .line 20
    .line 21
    iput-object v7, v0, LA1/D;->b:Landroid/text/TextUtils$TruncateAt;

    .line 22
    .line 23
    iput-boolean v6, v0, LA1/D;->c:Z

    .line 24
    .line 25
    new-instance v5, Landroid/graphics/Rect;

    .line 26
    .line 27
    invoke-direct {v5}, Landroid/graphics/Rect;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v5, v0, LA1/D;->p:Landroid/graphics/Rect;

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    invoke-static/range {p6 .. p6}, LA1/F;->b(I)Landroid/text/TextDirectionHeuristic;

    .line 37
    .line 38
    .line 39
    move-result-object v17

    .line 40
    sget-object v8, LA1/B;->a:Landroid/text/Layout$Alignment;

    .line 41
    .line 42
    const/4 v13, 0x2

    .line 43
    if-eqz v3, :cond_4

    .line 44
    .line 45
    if-eq v3, v12, :cond_3

    .line 46
    .line 47
    if-eq v3, v13, :cond_2

    .line 48
    .line 49
    const/4 v8, 0x3

    .line 50
    if-eq v3, v8, :cond_1

    .line 51
    .line 52
    const/4 v8, 0x4

    .line 53
    if-eq v3, v8, :cond_0

    .line 54
    .line 55
    sget-object v3, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    sget-object v3, LA1/B;->b:Landroid/text/Layout$Alignment;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    sget-object v3, LA1/B;->a:Landroid/text/Layout$Alignment;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    sget-object v3, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    sget-object v3, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    sget-object v3, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 71
    .line 72
    :goto_0
    instance-of v8, v1, Landroid/text/Spanned;

    .line 73
    .line 74
    if-eqz v8, :cond_5

    .line 75
    .line 76
    move-object v8, v1

    .line 77
    check-cast v8, Landroid/text/Spanned;

    .line 78
    .line 79
    const/4 v9, -0x1

    .line 80
    const-class v10, LC1/a;

    .line 81
    .line 82
    invoke-interface {v8, v9, v5, v10}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    if-ge v8, v5, :cond_5

    .line 87
    .line 88
    move v5, v12

    .line 89
    goto :goto_1

    .line 90
    :cond_5
    const/4 v5, 0x0

    .line 91
    :goto_1
    const-string v8, "TextLayout:initLayout"

    .line 92
    .line 93
    invoke-static {v8}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :try_start_0
    invoke-virtual/range {p14 .. p14}, LA1/q;->a()Landroid/text/BoringLayout$Metrics;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    float-to-double v9, v2

    .line 101
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 102
    .line 103
    .line 104
    move-result-wide v13

    .line 105
    double-to-float v11, v13

    .line 106
    float-to-int v11, v11

    .line 107
    const/16 v13, 0x21

    .line 108
    .line 109
    if-eqz v8, :cond_9

    .line 110
    .line 111
    invoke-virtual/range {p14 .. p14}, LA1/q;->c()F

    .line 112
    .line 113
    .line 114
    move-result v14

    .line 115
    cmpg-float v2, v14, v2

    .line 116
    .line 117
    if-gtz v2, :cond_9

    .line 118
    .line 119
    if-nez v5, :cond_9

    .line 120
    .line 121
    iput-boolean v12, v0, LA1/D;->l:Z

    .line 122
    .line 123
    if-ltz v11, :cond_6

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    const-string v2, "negative width"

    .line 127
    .line 128
    invoke-static {v2}, LF1/a;->a(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    :goto_2
    if-ltz v11, :cond_7

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_7
    const-string v2, "negative ellipsized width"

    .line 135
    .line 136
    invoke-static {v2}, LF1/a;->a(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :goto_3
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 140
    .line 141
    if-lt v2, v13, :cond_8

    .line 142
    .line 143
    move-object v5, v8

    .line 144
    move v8, v11

    .line 145
    move-object v2, v4

    .line 146
    move-object v4, v3

    .line 147
    move v3, v11

    .line 148
    invoke-static/range {v1 .. v8}, LA1/h;->a(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;Landroid/text/BoringLayout$Metrics;ZLandroid/text/TextUtils$TruncateAt;I)Landroid/text/BoringLayout;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    goto :goto_4

    .line 153
    :cond_8
    move-object v4, v3

    .line 154
    move-object v5, v8

    .line 155
    move v3, v11

    .line 156
    new-instance v1, Landroid/text/BoringLayout;

    .line 157
    .line 158
    const/high16 v6, 0x3f800000    # 1.0f

    .line 159
    .line 160
    const/4 v7, 0x0

    .line 161
    move v11, v3

    .line 162
    move-object/from16 v2, p1

    .line 163
    .line 164
    move-object/from16 v10, p5

    .line 165
    .line 166
    move/from16 v9, p7

    .line 167
    .line 168
    move-object v8, v5

    .line 169
    move-object v5, v4

    .line 170
    move v4, v3

    .line 171
    move-object/from16 v3, p3

    .line 172
    .line 173
    invoke-direct/range {v1 .. v11}, Landroid/text/BoringLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFLandroid/text/BoringLayout$Metrics;ZLandroid/text/TextUtils$TruncateAt;I)V

    .line 174
    .line 175
    .line 176
    move-object v2, v1

    .line 177
    :goto_4
    move/from16 v7, p8

    .line 178
    .line 179
    goto :goto_5

    .line 180
    :cond_9
    move-object v4, v3

    .line 181
    move v3, v11

    .line 182
    const/4 v1, 0x0

    .line 183
    iput-boolean v1, v0, LA1/D;->l:Z

    .line 184
    .line 185
    move-object v5, v4

    .line 186
    invoke-interface/range {p1 .. p1}, Ljava/lang/CharSequence;->length()I

    .line 187
    .line 188
    .line 189
    move-result v4

    .line 190
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 191
    .line 192
    .line 193
    move-result-wide v6

    .line 194
    double-to-float v2, v6

    .line 195
    float-to-int v9, v2

    .line 196
    move-object/from16 v1, p1

    .line 197
    .line 198
    move-object/from16 v2, p3

    .line 199
    .line 200
    move-object/from16 v8, p5

    .line 201
    .line 202
    move/from16 v11, p7

    .line 203
    .line 204
    move/from16 v7, p8

    .line 205
    .line 206
    move/from16 v12, p9

    .line 207
    .line 208
    move/from16 v13, p10

    .line 209
    .line 210
    move/from16 v14, p11

    .line 211
    .line 212
    move/from16 v15, p12

    .line 213
    .line 214
    move/from16 v10, p13

    .line 215
    .line 216
    move-object v6, v5

    .line 217
    move-object/from16 v5, v17

    .line 218
    .line 219
    invoke-static/range {v1 .. v15}, LA1/A;->a(Ljava/lang/CharSequence;Landroid/text/TextPaint;IILandroid/text/TextDirectionHeuristic;Landroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;IIZIIII)Landroid/text/StaticLayout;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    move-object/from16 v17, v5

    .line 224
    .line 225
    :goto_5
    iput-object v2, v0, LA1/D;->f:Landroid/text/Layout;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 226
    .line 227
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2}, Landroid/text/Layout;->getLineCount()I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    invoke-static {v1, v7}, Ljava/lang/Math;->min(II)I

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    iput v1, v0, LA1/D;->g:I

    .line 239
    .line 240
    const/4 v3, 0x1

    .line 241
    add-int/lit8 v4, v1, -0x1

    .line 242
    .line 243
    if-ge v1, v7, :cond_b

    .line 244
    .line 245
    :cond_a
    const/4 v12, 0x0

    .line 246
    goto :goto_6

    .line 247
    :cond_b
    invoke-virtual {v2, v4}, Landroid/text/Layout;->getEllipsisCount(I)I

    .line 248
    .line 249
    .line 250
    move-result v5

    .line 251
    if-gtz v5, :cond_c

    .line 252
    .line 253
    invoke-virtual {v2, v4}, Landroid/text/Layout;->getLineEnd(I)I

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    invoke-interface/range {p1 .. p1}, Ljava/lang/CharSequence;->length()I

    .line 258
    .line 259
    .line 260
    move-result v6

    .line 261
    if-eq v5, v6, :cond_a

    .line 262
    .line 263
    :cond_c
    move v12, v3

    .line 264
    :goto_6
    iput-boolean v12, v0, LA1/D;->d:Z

    .line 265
    .line 266
    invoke-virtual {v2}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 267
    .line 268
    .line 269
    move-result-object v5

    .line 270
    instance-of v5, v5, Landroid/text/Spanned;

    .line 271
    .line 272
    if-nez v5, :cond_d

    .line 273
    .line 274
    goto :goto_7

    .line 275
    :cond_d
    invoke-virtual {v2}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 276
    .line 277
    .line 278
    move-result-object v5

    .line 279
    const-string v7, "null cannot be cast to non-null type android.text.Spanned"

    .line 280
    .line 281
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    check-cast v5, Landroid/text/Spanned;

    .line 285
    .line 286
    const-class v8, LC1/h;

    .line 287
    .line 288
    invoke-static {v5, v8}, Lcom/apple/android/music/library3/librarypin/p;->j(Landroid/text/Spanned;Ljava/lang/Class;)Z

    .line 289
    .line 290
    .line 291
    move-result v5

    .line 292
    if-nez v5, :cond_e

    .line 293
    .line 294
    invoke-virtual {v2}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 295
    .line 296
    .line 297
    move-result-object v5

    .line 298
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    if-lez v5, :cond_e

    .line 303
    .line 304
    :goto_7
    const/4 v5, 0x0

    .line 305
    const/4 v9, 0x0

    .line 306
    goto :goto_8

    .line 307
    :cond_e
    invoke-virtual {v2}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    check-cast v5, Landroid/text/Spanned;

    .line 315
    .line 316
    invoke-virtual {v2}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 317
    .line 318
    .line 319
    move-result-object v7

    .line 320
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 321
    .line 322
    .line 323
    move-result v7

    .line 324
    const/4 v9, 0x0

    .line 325
    invoke-interface {v5, v9, v7, v8}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    check-cast v5, [LC1/h;

    .line 330
    .line 331
    :goto_8
    iput-object v5, v0, LA1/D;->o:[LC1/h;

    .line 332
    .line 333
    if-eqz v5, :cond_11

    .line 334
    .line 335
    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v7

    .line 339
    check-cast v7, LC1/h;

    .line 340
    .line 341
    if-eqz v7, :cond_11

    .line 342
    .line 343
    iget-boolean v8, v7, LC1/h;->c:Z

    .line 344
    .line 345
    if-eqz v8, :cond_f

    .line 346
    .line 347
    iget v7, v7, LC1/h;->f:I

    .line 348
    .line 349
    const/4 v8, 0x2

    .line 350
    if-ne v7, v8, :cond_10

    .line 351
    .line 352
    move v12, v3

    .line 353
    goto :goto_9

    .line 354
    :cond_f
    const/4 v8, 0x2

    .line 355
    :cond_10
    move v12, v9

    .line 356
    :goto_9
    move v14, v12

    .line 357
    goto :goto_a

    .line 358
    :cond_11
    const/4 v8, 0x2

    .line 359
    move v14, v9

    .line 360
    :goto_a
    if-eqz v5, :cond_12

    .line 361
    .line 362
    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v7

    .line 366
    check-cast v7, LC1/h;

    .line 367
    .line 368
    if-eqz v7, :cond_12

    .line 369
    .line 370
    iget-boolean v10, v7, LC1/h;->d:Z

    .line 371
    .line 372
    if-eqz v10, :cond_12

    .line 373
    .line 374
    iget v7, v7, LC1/h;->f:I

    .line 375
    .line 376
    if-ne v7, v8, :cond_12

    .line 377
    .line 378
    move v12, v3

    .line 379
    goto :goto_b

    .line 380
    :cond_12
    move v12, v9

    .line 381
    :goto_b
    if-eqz v14, :cond_13

    .line 382
    .line 383
    if-eqz v12, :cond_13

    .line 384
    .line 385
    sget-wide v1, LA1/F;->b:J

    .line 386
    .line 387
    const/16 p2, 0x20

    .line 388
    .line 389
    const-wide p3, 0xffffffffL

    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    const/16 v15, 0x21

    .line 395
    .line 396
    goto/16 :goto_14

    .line 397
    .line 398
    :cond_13
    if-nez p7, :cond_1c

    .line 399
    .line 400
    iget-boolean v8, v0, LA1/D;->l:Z

    .line 401
    .line 402
    if-eqz v8, :cond_15

    .line 403
    .line 404
    move-object v8, v2

    .line 405
    check-cast v8, Landroid/text/BoringLayout;

    .line 406
    .line 407
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 408
    .line 409
    const/16 v15, 0x21

    .line 410
    .line 411
    if-lt v13, v15, :cond_14

    .line 412
    .line 413
    invoke-static {v8}, LA1/g;->c(Landroid/text/BoringLayout;)Z

    .line 414
    .line 415
    .line 416
    move-result v8

    .line 417
    goto :goto_c

    .line 418
    :cond_14
    move v8, v9

    .line 419
    goto :goto_c

    .line 420
    :cond_15
    const/16 v15, 0x21

    .line 421
    .line 422
    move-object v8, v2

    .line 423
    check-cast v8, Landroid/text/StaticLayout;

    .line 424
    .line 425
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 426
    .line 427
    if-lt v13, v15, :cond_16

    .line 428
    .line 429
    invoke-static {v8}, LA1/t;->b(Landroid/text/StaticLayout;)Z

    .line 430
    .line 431
    .line 432
    move-result v8

    .line 433
    goto :goto_c

    .line 434
    :cond_16
    move v8, v3

    .line 435
    :goto_c
    if-eqz v8, :cond_17

    .line 436
    .line 437
    const/16 p2, 0x20

    .line 438
    .line 439
    const-wide p3, 0xffffffffL

    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    goto :goto_10

    .line 445
    :cond_17
    invoke-virtual {v2}, Landroid/text/Layout;->getPaint()Landroid/text/TextPaint;

    .line 446
    .line 447
    .line 448
    move-result-object v8

    .line 449
    invoke-virtual {v2}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 450
    .line 451
    .line 452
    move-result-object v13

    .line 453
    invoke-virtual {v2, v9}, Landroid/text/Layout;->getLineStart(I)I

    .line 454
    .line 455
    .line 456
    move-result v6

    .line 457
    const/16 p2, 0x20

    .line 458
    .line 459
    invoke-virtual {v2, v9}, Landroid/text/Layout;->getLineEnd(I)I

    .line 460
    .line 461
    .line 462
    move-result v7

    .line 463
    invoke-static {v8, v13, v6, v7}, LA1/r;->a(Landroid/text/TextPaint;Ljava/lang/CharSequence;II)Landroid/graphics/Rect;

    .line 464
    .line 465
    .line 466
    move-result-object v6

    .line 467
    invoke-virtual {v2, v9}, Landroid/text/Layout;->getLineAscent(I)I

    .line 468
    .line 469
    .line 470
    move-result v7

    .line 471
    const-wide p3, 0xffffffffL

    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    iget v10, v6, Landroid/graphics/Rect;->top:I

    .line 477
    .line 478
    if-ge v10, v7, :cond_18

    .line 479
    .line 480
    sub-int/2addr v7, v10

    .line 481
    goto :goto_d

    .line 482
    :cond_18
    invoke-virtual {v2}, Landroid/text/Layout;->getTopPadding()I

    .line 483
    .line 484
    .line 485
    move-result v7

    .line 486
    :goto_d
    if-ne v1, v3, :cond_19

    .line 487
    .line 488
    goto :goto_e

    .line 489
    :cond_19
    invoke-virtual {v2, v4}, Landroid/text/Layout;->getLineStart(I)I

    .line 490
    .line 491
    .line 492
    move-result v1

    .line 493
    invoke-virtual {v2, v4}, Landroid/text/Layout;->getLineEnd(I)I

    .line 494
    .line 495
    .line 496
    move-result v6

    .line 497
    invoke-static {v8, v13, v1, v6}, LA1/r;->a(Landroid/text/TextPaint;Ljava/lang/CharSequence;II)Landroid/graphics/Rect;

    .line 498
    .line 499
    .line 500
    move-result-object v6

    .line 501
    :goto_e
    invoke-virtual {v2, v4}, Landroid/text/Layout;->getLineDescent(I)I

    .line 502
    .line 503
    .line 504
    move-result v1

    .line 505
    iget v6, v6, Landroid/graphics/Rect;->bottom:I

    .line 506
    .line 507
    if-le v6, v1, :cond_1a

    .line 508
    .line 509
    sub-int/2addr v6, v1

    .line 510
    goto :goto_f

    .line 511
    :cond_1a
    invoke-virtual {v2}, Landroid/text/Layout;->getBottomPadding()I

    .line 512
    .line 513
    .line 514
    move-result v6

    .line 515
    :goto_f
    if-nez v7, :cond_1b

    .line 516
    .line 517
    if-nez v6, :cond_1b

    .line 518
    .line 519
    goto :goto_10

    .line 520
    :cond_1b
    invoke-static {v7, v6}, LA1/F;->a(II)J

    .line 521
    .line 522
    .line 523
    move-result-wide v1

    .line 524
    goto :goto_11

    .line 525
    :cond_1c
    const/16 p2, 0x20

    .line 526
    .line 527
    const-wide p3, 0xffffffffL

    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    const/16 v15, 0x21

    .line 533
    .line 534
    :goto_10
    sget-wide v1, LA1/F;->b:J

    .line 535
    .line 536
    :goto_11
    if-eqz v14, :cond_1d

    .line 537
    .line 538
    move v14, v9

    .line 539
    goto :goto_12

    .line 540
    :cond_1d
    shr-long v6, v1, p2

    .line 541
    .line 542
    long-to-int v14, v6

    .line 543
    :goto_12
    if-eqz v12, :cond_1e

    .line 544
    .line 545
    move v1, v9

    .line 546
    goto :goto_13

    .line 547
    :cond_1e
    and-long v1, v1, p3

    .line 548
    .line 549
    long-to-int v1, v1

    .line 550
    :goto_13
    invoke-static {v14, v1}, LA1/F;->a(II)J

    .line 551
    .line 552
    .line 553
    move-result-wide v1

    .line 554
    :goto_14
    if-eqz v5, :cond_23

    .line 555
    .line 556
    array-length v6, v5

    .line 557
    move v7, v9

    .line 558
    move v8, v7

    .line 559
    move v14, v8

    .line 560
    :goto_15
    if-ge v14, v6, :cond_21

    .line 561
    .line 562
    aget-object v10, v5, v14

    .line 563
    .line 564
    iget v11, v10, LC1/h;->k:I

    .line 565
    .line 566
    if-gez v11, :cond_1f

    .line 567
    .line 568
    invoke-static {v11}, Ljava/lang/Math;->abs(I)I

    .line 569
    .line 570
    .line 571
    move-result v11

    .line 572
    invoke-static {v7, v11}, Ljava/lang/Math;->max(II)I

    .line 573
    .line 574
    .line 575
    move-result v7

    .line 576
    :cond_1f
    iget v10, v10, LC1/h;->l:I

    .line 577
    .line 578
    if-gez v10, :cond_20

    .line 579
    .line 580
    invoke-static {v10}, Ljava/lang/Math;->abs(I)I

    .line 581
    .line 582
    .line 583
    move-result v8

    .line 584
    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    .line 585
    .line 586
    .line 587
    move-result v8

    .line 588
    :cond_20
    add-int/2addr v14, v3

    .line 589
    goto :goto_15

    .line 590
    :cond_21
    if-nez v7, :cond_22

    .line 591
    .line 592
    if-nez v8, :cond_22

    .line 593
    .line 594
    sget-wide v5, LA1/F;->b:J

    .line 595
    .line 596
    goto :goto_16

    .line 597
    :cond_22
    invoke-static {v7, v8}, LA1/F;->a(II)J

    .line 598
    .line 599
    .line 600
    move-result-wide v5

    .line 601
    goto :goto_16

    .line 602
    :cond_23
    sget-wide v5, LA1/F;->b:J

    .line 603
    .line 604
    :goto_16
    shr-long v7, v1, p2

    .line 605
    .line 606
    long-to-int v7, v7

    .line 607
    shr-long v10, v5, p2

    .line 608
    .line 609
    long-to-int v8, v10

    .line 610
    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    .line 611
    .line 612
    .line 613
    move-result v7

    .line 614
    iput v7, v0, LA1/D;->h:I

    .line 615
    .line 616
    and-long v1, v1, p3

    .line 617
    .line 618
    long-to-int v1, v1

    .line 619
    and-long v5, v5, p3

    .line 620
    .line 621
    long-to-int v2, v5

    .line 622
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 623
    .line 624
    .line 625
    move-result v1

    .line 626
    iput v1, v0, LA1/D;->i:I

    .line 627
    .line 628
    iget-object v14, v0, LA1/D;->a:Landroid/text/TextPaint;

    .line 629
    .line 630
    iget-object v1, v0, LA1/D;->o:[LC1/h;

    .line 631
    .line 632
    iget v2, v0, LA1/D;->g:I

    .line 633
    .line 634
    sub-int/2addr v2, v3

    .line 635
    iget-object v3, v0, LA1/D;->f:Landroid/text/Layout;

    .line 636
    .line 637
    invoke-virtual {v3, v2}, Landroid/text/Layout;->getLineStart(I)I

    .line 638
    .line 639
    .line 640
    move-result v5

    .line 641
    invoke-virtual {v3, v2}, Landroid/text/Layout;->getLineEnd(I)I

    .line 642
    .line 643
    .line 644
    move-result v3

    .line 645
    if-ne v5, v3, :cond_26

    .line 646
    .line 647
    if-eqz v1, :cond_26

    .line 648
    .line 649
    array-length v3, v1

    .line 650
    if-nez v3, :cond_24

    .line 651
    .line 652
    goto/16 :goto_18

    .line 653
    .line 654
    :cond_24
    new-instance v13, Landroid/text/SpannableString;

    .line 655
    .line 656
    const-string v3, "\u200b"

    .line 657
    .line 658
    invoke-direct {v13, v3}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 659
    .line 660
    .line 661
    invoke-static {v1}, Lbi/n;->Q([Ljava/lang/Object;)Ljava/lang/Object;

    .line 662
    .line 663
    .line 664
    move-result-object v1

    .line 665
    check-cast v1, LC1/h;

    .line 666
    .line 667
    invoke-virtual {v13}, Landroid/text/SpannableString;->length()I

    .line 668
    .line 669
    .line 670
    move-result v3

    .line 671
    if-eqz v2, :cond_25

    .line 672
    .line 673
    iget-boolean v2, v1, LC1/h;->d:Z

    .line 674
    .line 675
    if-eqz v2, :cond_25

    .line 676
    .line 677
    move v2, v9

    .line 678
    goto :goto_17

    .line 679
    :cond_25
    iget-boolean v2, v1, LC1/h;->d:Z

    .line 680
    .line 681
    :goto_17
    new-instance v5, LC1/h;

    .line 682
    .line 683
    iget v6, v1, LC1/h;->f:I

    .line 684
    .line 685
    iget-boolean v7, v1, LC1/h;->d:Z

    .line 686
    .line 687
    iget v8, v1, LC1/h;->e:F

    .line 688
    .line 689
    iget v1, v1, LC1/h;->a:F

    .line 690
    .line 691
    move/from16 p2, v1

    .line 692
    .line 693
    move/from16 p4, v2

    .line 694
    .line 695
    move/from16 p3, v3

    .line 696
    .line 697
    move-object/from16 p1, v5

    .line 698
    .line 699
    move/from16 p7, v6

    .line 700
    .line 701
    move/from16 p5, v7

    .line 702
    .line 703
    move/from16 p6, v8

    .line 704
    .line 705
    invoke-direct/range {p1 .. p7}, LC1/h;-><init>(FIZZFI)V

    .line 706
    .line 707
    .line 708
    move-object/from16 v1, p1

    .line 709
    .line 710
    invoke-virtual {v13}, Landroid/text/SpannableString;->length()I

    .line 711
    .line 712
    .line 713
    move-result v2

    .line 714
    invoke-virtual {v13, v1, v9, v2, v15}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 715
    .line 716
    .line 717
    invoke-virtual {v13}, Landroid/text/SpannableString;->length()I

    .line 718
    .line 719
    .line 720
    move-result v16

    .line 721
    sget-object v18, LA1/n;->a:Landroid/text/Layout$Alignment;

    .line 722
    .line 723
    iget-boolean v1, v0, LA1/D;->c:Z

    .line 724
    .line 725
    const/16 v26, 0x0

    .line 726
    .line 727
    const/16 v27, 0x0

    .line 728
    .line 729
    const v15, 0x7fffffff

    .line 730
    .line 731
    .line 732
    const v19, 0x7fffffff

    .line 733
    .line 734
    .line 735
    const/16 v20, 0x0

    .line 736
    .line 737
    const v21, 0x7fffffff

    .line 738
    .line 739
    .line 740
    const/16 v22, 0x0

    .line 741
    .line 742
    const/16 v24, 0x0

    .line 743
    .line 744
    const/16 v25, 0x0

    .line 745
    .line 746
    move/from16 v23, v1

    .line 747
    .line 748
    invoke-static/range {v13 .. v27}, LA1/A;->a(Ljava/lang/CharSequence;Landroid/text/TextPaint;IILandroid/text/TextDirectionHeuristic;Landroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;IIZIIII)Landroid/text/StaticLayout;

    .line 749
    .line 750
    .line 751
    move-result-object v1

    .line 752
    new-instance v6, Landroid/graphics/Paint$FontMetricsInt;

    .line 753
    .line 754
    invoke-direct {v6}, Landroid/graphics/Paint$FontMetricsInt;-><init>()V

    .line 755
    .line 756
    .line 757
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineAscent(I)I

    .line 758
    .line 759
    .line 760
    move-result v2

    .line 761
    iput v2, v6, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 762
    .line 763
    invoke-virtual {v1, v9}, Landroid/text/StaticLayout;->getLineDescent(I)I

    .line 764
    .line 765
    .line 766
    move-result v2

    .line 767
    iput v2, v6, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    .line 768
    .line 769
    invoke-virtual {v1, v9}, Landroid/text/StaticLayout;->getLineTop(I)I

    .line 770
    .line 771
    .line 772
    move-result v2

    .line 773
    iput v2, v6, Landroid/graphics/Paint$FontMetricsInt;->top:I

    .line 774
    .line 775
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineBottom(I)I

    .line 776
    .line 777
    .line 778
    move-result v1

    .line 779
    iput v1, v6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 780
    .line 781
    goto :goto_19

    .line 782
    :cond_26
    :goto_18
    const/4 v6, 0x0

    .line 783
    :goto_19
    if-eqz v6, :cond_27

    .line 784
    .line 785
    iget v1, v6, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 786
    .line 787
    invoke-virtual {v0, v4}, LA1/D;->e(I)F

    .line 788
    .line 789
    .line 790
    move-result v2

    .line 791
    invoke-virtual {v0, v4}, LA1/D;->g(I)F

    .line 792
    .line 793
    .line 794
    move-result v3

    .line 795
    sub-float/2addr v2, v3

    .line 796
    float-to-int v2, v2

    .line 797
    sub-int v14, v1, v2

    .line 798
    .line 799
    goto :goto_1a

    .line 800
    :cond_27
    move v14, v9

    .line 801
    :goto_1a
    iput v14, v0, LA1/D;->n:I

    .line 802
    .line 803
    iput-object v6, v0, LA1/D;->m:Landroid/graphics/Paint$FontMetricsInt;

    .line 804
    .line 805
    iget-object v1, v0, LA1/D;->f:Landroid/text/Layout;

    .line 806
    .line 807
    invoke-virtual {v1}, Landroid/text/Layout;->getPaint()Landroid/text/TextPaint;

    .line 808
    .line 809
    .line 810
    move-result-object v2

    .line 811
    invoke-static {v1, v4, v2}, LC1/d;->a(Landroid/text/Layout;ILandroid/graphics/Paint;)F

    .line 812
    .line 813
    .line 814
    move-result v1

    .line 815
    iput v1, v0, LA1/D;->j:F

    .line 816
    .line 817
    iget-object v1, v0, LA1/D;->f:Landroid/text/Layout;

    .line 818
    .line 819
    invoke-virtual {v1}, Landroid/text/Layout;->getPaint()Landroid/text/TextPaint;

    .line 820
    .line 821
    .line 822
    move-result-object v2

    .line 823
    invoke-static {v1, v4, v2}, LC1/d;->b(Landroid/text/Layout;ILandroid/graphics/Paint;)F

    .line 824
    .line 825
    .line 826
    move-result v1

    .line 827
    iput v1, v0, LA1/D;->k:F

    .line 828
    .line 829
    return-void

    .line 830
    :catchall_0
    move-exception v0

    .line 831
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 832
    .line 833
    .line 834
    throw v0
.end method


# virtual methods
.method public final a()I
    .locals 2

    .line 1
    iget-boolean v0, p0, LA1/D;->d:Z

    .line 2
    .line 3
    iget-object v1, p0, LA1/D;->f:Landroid/text/Layout;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, LA1/D;->g:I

    .line 8
    .line 9
    add-int/lit8 v0, v0, -0x1

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/text/Layout;->getLineBottom(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v1}, Landroid/text/Layout;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    iget v1, p0, LA1/D;->h:I

    .line 21
    .line 22
    add-int/2addr v0, v1

    .line 23
    iget v1, p0, LA1/D;->i:I

    .line 24
    .line 25
    add-int/2addr v0, v1

    .line 26
    iget p0, p0, LA1/D;->n:I

    .line 27
    .line 28
    add-int/2addr v0, p0

    .line 29
    return v0
.end method

.method public final b(I)F
    .locals 1

    .line 1
    iget v0, p0, LA1/D;->g:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    iget p1, p0, LA1/D;->j:F

    .line 8
    .line 9
    iget p0, p0, LA1/D;->k:F

    .line 10
    .line 11
    add-float/2addr p1, p0

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final c()LA1/o;
    .locals 2

    .line 1
    iget-object v0, p0, LA1/D;->q:LA1/o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LA1/o;

    .line 6
    .line 7
    iget-object v1, p0, LA1/D;->f:Landroid/text/Layout;

    .line 8
    .line 9
    invoke-direct {v0, v1}, LA1/o;-><init>(Landroid/text/Layout;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LA1/D;->q:LA1/o;

    .line 13
    .line 14
    :cond_0
    return-object v0
.end method

.method public final d(I)F
    .locals 2

    .line 1
    iget v0, p0, LA1/D;->h:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, LA1/D;->g:I

    .line 5
    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 7
    .line 8
    if-ne p1, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, LA1/D;->m:Landroid/graphics/Paint$FontMetricsInt;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1}, LA1/D;->g(I)F

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    iget p1, v1, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 19
    .line 20
    int-to-float p1, p1

    .line 21
    sub-float/2addr p0, p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p0, p0, LA1/D;->f:Landroid/text/Layout;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineBaseline(I)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    int-to-float p0, p0

    .line 30
    :goto_0
    add-float/2addr v0, p0

    .line 31
    return v0
.end method

.method public final e(I)F
    .locals 3

    .line 1
    iget v0, p0, LA1/D;->g:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, -0x1

    .line 4
    .line 5
    iget-object v2, p0, LA1/D;->f:Landroid/text/Layout;

    .line 6
    .line 7
    if-ne p1, v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LA1/D;->m:Landroid/graphics/Paint$FontMetricsInt;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    add-int/lit8 p1, p1, -0x1

    .line 14
    .line 15
    invoke-virtual {v2, p1}, Landroid/text/Layout;->getLineBottom(I)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    int-to-float p0, p0

    .line 20
    iget p1, v1, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 21
    .line 22
    int-to-float p1, p1

    .line 23
    add-float/2addr p0, p1

    .line 24
    return p0

    .line 25
    :cond_0
    iget v1, p0, LA1/D;->h:I

    .line 26
    .line 27
    int-to-float v1, v1

    .line 28
    invoke-virtual {v2, p1}, Landroid/text/Layout;->getLineBottom(I)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    int-to-float v2, v2

    .line 33
    add-float/2addr v1, v2

    .line 34
    add-int/lit8 v0, v0, -0x1

    .line 35
    .line 36
    if-ne p1, v0, :cond_1

    .line 37
    .line 38
    iget p0, p0, LA1/D;->i:I

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 p0, 0x0

    .line 42
    :goto_0
    int-to-float p0, p0

    .line 43
    add-float/2addr v1, p0

    .line 44
    return v1
.end method

.method public final f(I)I
    .locals 2

    .line 1
    sget-object v0, LA1/F;->a:Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    iget-object v0, p0, LA1/D;->f:Landroid/text/Layout;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getEllipsisCount(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LA1/D;->b:Landroid/text/TextUtils$TruncateAt;

    .line 12
    .line 13
    sget-object v1, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 14
    .line 15
    if-ne p0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0

    .line 26
    :cond_0
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineEnd(I)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0
.end method

.method public final g(I)F
    .locals 1

    .line 1
    iget-object v0, p0, LA1/D;->f:Landroid/text/Layout;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineTop(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget p0, p0, LA1/D;->h:I

    .line 13
    .line 14
    :goto_0
    int-to-float p0, p0

    .line 15
    add-float/2addr v0, p0

    .line 16
    return v0
.end method

.method public final h(IZ)F
    .locals 2

    .line 1
    invoke-virtual {p0}, LA1/D;->c()LA1/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, p1, v1, p2}, LA1/o;->c(IZZ)F

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    iget-object v0, p0, LA1/D;->f:Landroid/text/Layout;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, LA1/D;->b(I)F

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    add-float/2addr p0, p2

    .line 21
    return p0
.end method

.method public final i(IZ)F
    .locals 2

    .line 1
    invoke-virtual {p0}, LA1/D;->c()LA1/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1, p2}, LA1/o;->c(IZZ)F

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    iget-object v0, p0, LA1/D;->f:Landroid/text/Layout;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, LA1/D;->b(I)F

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    add-float/2addr p0, p2

    .line 21
    return p0
.end method

.method public final j()LB1/d;
    .locals 4

    .line 1
    iget-object v0, p0, LA1/D;->e:LB1/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, LB1/d;

    .line 7
    .line 8
    iget-object v1, p0, LA1/D;->f:Landroid/text/Layout;

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget-object v3, p0, LA1/D;->a:Landroid/text/TextPaint;

    .line 23
    .line 24
    invoke-virtual {v3}, Landroid/graphics/Paint;->getTextLocale()Ljava/util/Locale;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-direct {v0, v2, v1, v3}, LB1/d;-><init>(Ljava/lang/CharSequence;ILjava/util/Locale;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, LA1/D;->e:LB1/d;

    .line 32
    .line 33
    return-object v0
.end method
