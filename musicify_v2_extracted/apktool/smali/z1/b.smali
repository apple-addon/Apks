.class public final Lz1/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz1/b$a;
    }
.end annotation


# instance fields
.field public final a:LH1/d;

.field public final b:I

.field public final c:J

.field public final d:LA1/D;

.field public final e:Ljava/lang/CharSequence;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LH1/d;IIJ)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    move/from16 v4, p2

    .line 6
    .line 7
    move/from16 v11, p3

    .line 8
    .line 9
    const/4 v13, 0x2

    .line 10
    const/4 v15, 0x1

    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v10, v0, Lz1/b;->a:LH1/d;

    .line 15
    .line 16
    iput v4, v0, Lz1/b;->b:I

    .line 17
    .line 18
    move-wide/from16 v1, p4

    .line 19
    .line 20
    iput-wide v1, v0, Lz1/b;->c:J

    .line 21
    .line 22
    invoke-static {v1, v2}, LO1/a;->i(J)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    invoke-static {v1, v2}, LO1/a;->j(J)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const-string v3, "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."

    .line 36
    .line 37
    invoke-static {v3}, LF1/a;->a(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    if-lt v4, v15, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const-string v3, "maxLines should be greater than 0"

    .line 44
    .line 45
    invoke-static {v3}, LF1/a;->a(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    if-ne v11, v13, :cond_2

    .line 49
    .line 50
    move v3, v15

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/4 v3, 0x0

    .line 53
    :goto_2
    iget-object v5, v10, LH1/d;->b:Lz1/X;

    .line 54
    .line 55
    iget-object v6, v10, LH1/d;->h:Ljava/lang/CharSequence;

    .line 56
    .line 57
    const/16 v16, 0x0

    .line 58
    .line 59
    const/4 v7, 0x5

    .line 60
    const/4 v8, 0x4

    .line 61
    if-eqz v3, :cond_a

    .line 62
    .line 63
    iget-object v3, v5, Lz1/X;->a:Lz1/L;

    .line 64
    .line 65
    iget-wide v12, v3, Lz1/L;->h:J

    .line 66
    .line 67
    move/from16 v19, v15

    .line 68
    .line 69
    const/16 v18, 0x0

    .line 70
    .line 71
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 72
    .line 73
    .line 74
    move-result-wide v14

    .line 75
    invoke-static {v12, v13, v14, v15}, LO1/p;->a(JJ)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-nez v3, :cond_9

    .line 80
    .line 81
    iget-object v3, v5, Lz1/X;->a:Lz1/L;

    .line 82
    .line 83
    iget-wide v12, v3, Lz1/L;->h:J

    .line 84
    .line 85
    sget-wide v14, LO1/p;->c:J

    .line 86
    .line 87
    invoke-static {v12, v13, v14, v15}, LO1/p;->a(JJ)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-nez v3, :cond_9

    .line 92
    .line 93
    iget-object v3, v5, Lz1/X;->b:Lz1/y;

    .line 94
    .line 95
    iget v3, v3, Lz1/y;->a:I

    .line 96
    .line 97
    if-nez v3, :cond_3

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_3
    if-ne v3, v7, :cond_4

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_4
    if-ne v3, v8, :cond_5

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_5
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-nez v3, :cond_6

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_6
    instance-of v3, v6, Landroid/text/Spannable;

    .line 114
    .line 115
    if-eqz v3, :cond_7

    .line 116
    .line 117
    move-object v3, v6

    .line 118
    check-cast v3, Landroid/text/Spannable;

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_7
    move-object/from16 v3, v16

    .line 122
    .line 123
    :goto_3
    if-nez v3, :cond_8

    .line 124
    .line 125
    new-instance v3, Landroid/text/SpannableString;

    .line 126
    .line 127
    invoke-direct {v3, v6}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 128
    .line 129
    .line 130
    :cond_8
    move-object v6, v3

    .line 131
    const-class v3, LC1/c;

    .line 132
    .line 133
    invoke-static {v6, v3}, Lcom/apple/android/music/library3/librarypin/p;->j(Landroid/text/Spanned;Ljava/lang/Class;)Z

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-nez v3, :cond_9

    .line 138
    .line 139
    new-instance v3, LC1/c;

    .line 140
    .line 141
    invoke-direct {v3}, LC1/c;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 145
    .line 146
    .line 147
    move-result v9

    .line 148
    add-int/lit8 v9, v9, -0x1

    .line 149
    .line 150
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 151
    .line 152
    .line 153
    move-result v12

    .line 154
    add-int/lit8 v12, v12, -0x1

    .line 155
    .line 156
    const/16 v13, 0x21

    .line 157
    .line 158
    invoke-interface {v6, v3, v9, v12, v13}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 159
    .line 160
    .line 161
    :cond_9
    :goto_4
    move-object v9, v6

    .line 162
    goto :goto_5

    .line 163
    :cond_a
    move/from16 v19, v15

    .line 164
    .line 165
    const/16 v18, 0x0

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :goto_5
    iput-object v9, v0, Lz1/b;->e:Ljava/lang/CharSequence;

    .line 169
    .line 170
    iget-object v3, v5, Lz1/X;->b:Lz1/y;

    .line 171
    .line 172
    iget v6, v3, Lz1/y;->a:I

    .line 173
    .line 174
    move/from16 v12, v19

    .line 175
    .line 176
    if-ne v6, v12, :cond_b

    .line 177
    .line 178
    const/4 v1, 0x3

    .line 179
    goto :goto_7

    .line 180
    :cond_b
    const/4 v12, 0x2

    .line 181
    if-ne v6, v12, :cond_c

    .line 182
    .line 183
    move v1, v8

    .line 184
    goto :goto_7

    .line 185
    :cond_c
    const/4 v12, 0x3

    .line 186
    if-ne v6, v12, :cond_d

    .line 187
    .line 188
    const/4 v1, 0x2

    .line 189
    goto :goto_7

    .line 190
    :cond_d
    if-ne v6, v7, :cond_e

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_e
    const/4 v12, 0x6

    .line 194
    if-ne v6, v12, :cond_f

    .line 195
    .line 196
    const/4 v1, 0x1

    .line 197
    goto :goto_7

    .line 198
    :cond_f
    :goto_6
    move/from16 v1, v18

    .line 199
    .line 200
    :goto_7
    if-ne v6, v8, :cond_10

    .line 201
    .line 202
    const/4 v2, 0x1

    .line 203
    goto :goto_8

    .line 204
    :cond_10
    move/from16 v2, v18

    .line 205
    .line 206
    :goto_8
    iget v6, v3, Lz1/y;->h:I

    .line 207
    .line 208
    const/16 v12, 0x20

    .line 209
    .line 210
    const/4 v13, 0x2

    .line 211
    if-ne v6, v13, :cond_12

    .line 212
    .line 213
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 214
    .line 215
    if-gt v6, v12, :cond_11

    .line 216
    .line 217
    move-object v6, v5

    .line 218
    move v5, v13

    .line 219
    goto :goto_9

    .line 220
    :cond_11
    move-object v6, v5

    .line 221
    move v5, v8

    .line 222
    goto :goto_9

    .line 223
    :cond_12
    move-object v6, v5

    .line 224
    move/from16 v5, v18

    .line 225
    .line 226
    :goto_9
    iget v3, v3, Lz1/y;->g:I

    .line 227
    .line 228
    and-int/lit16 v14, v3, 0xff

    .line 229
    .line 230
    const/4 v15, 0x1

    .line 231
    if-ne v14, v15, :cond_13

    .line 232
    .line 233
    goto :goto_a

    .line 234
    :cond_13
    if-ne v14, v13, :cond_14

    .line 235
    .line 236
    move-object v13, v6

    .line 237
    const/4 v6, 0x1

    .line 238
    goto :goto_b

    .line 239
    :cond_14
    const/4 v13, 0x3

    .line 240
    if-ne v14, v13, :cond_15

    .line 241
    .line 242
    move-object v13, v6

    .line 243
    const/4 v6, 0x2

    .line 244
    goto :goto_b

    .line 245
    :cond_15
    :goto_a
    move-object v13, v6

    .line 246
    move/from16 v6, v18

    .line 247
    .line 248
    :goto_b
    shr-int/lit8 v14, v3, 0x8

    .line 249
    .line 250
    and-int/lit16 v14, v14, 0xff

    .line 251
    .line 252
    const/4 v15, 0x1

    .line 253
    if-ne v14, v15, :cond_16

    .line 254
    .line 255
    goto :goto_c

    .line 256
    :cond_16
    const/4 v15, 0x2

    .line 257
    if-ne v14, v15, :cond_17

    .line 258
    .line 259
    const/4 v14, 0x1

    .line 260
    goto :goto_d

    .line 261
    :cond_17
    const/4 v15, 0x3

    .line 262
    if-ne v14, v15, :cond_18

    .line 263
    .line 264
    const/4 v14, 0x2

    .line 265
    goto :goto_d

    .line 266
    :cond_18
    if-ne v14, v8, :cond_19

    .line 267
    .line 268
    const/4 v14, 0x3

    .line 269
    goto :goto_d

    .line 270
    :cond_19
    :goto_c
    move/from16 v14, v18

    .line 271
    .line 272
    :goto_d
    shr-int/lit8 v3, v3, 0x10

    .line 273
    .line 274
    and-int/lit16 v3, v3, 0xff

    .line 275
    .line 276
    const/4 v15, 0x1

    .line 277
    if-ne v3, v15, :cond_1a

    .line 278
    .line 279
    const/4 v15, 0x2

    .line 280
    goto :goto_e

    .line 281
    :cond_1a
    const/4 v15, 0x2

    .line 282
    if-ne v3, v15, :cond_1b

    .line 283
    .line 284
    const/4 v3, 0x1

    .line 285
    goto :goto_f

    .line 286
    :cond_1b
    :goto_e
    move/from16 v3, v18

    .line 287
    .line 288
    :goto_f
    if-ne v11, v15, :cond_1c

    .line 289
    .line 290
    sget-object v15, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 291
    .line 292
    :goto_10
    move/from16 v20, v8

    .line 293
    .line 294
    move v8, v3

    .line 295
    move-object v3, v15

    .line 296
    move/from16 v15, v20

    .line 297
    .line 298
    move/from16 v20, v14

    .line 299
    .line 300
    move v14, v7

    .line 301
    move/from16 v7, v20

    .line 302
    .line 303
    move/from16 v20, v12

    .line 304
    .line 305
    goto :goto_11

    .line 306
    :cond_1c
    if-ne v11, v7, :cond_1d

    .line 307
    .line 308
    sget-object v15, Landroid/text/TextUtils$TruncateAt;->MIDDLE:Landroid/text/TextUtils$TruncateAt;

    .line 309
    .line 310
    goto :goto_10

    .line 311
    :cond_1d
    if-ne v11, v8, :cond_1e

    .line 312
    .line 313
    sget-object v15, Landroid/text/TextUtils$TruncateAt;->START:Landroid/text/TextUtils$TruncateAt;

    .line 314
    .line 315
    goto :goto_10

    .line 316
    :cond_1e
    move v15, v14

    .line 317
    move v14, v7

    .line 318
    move v7, v15

    .line 319
    move v15, v8

    .line 320
    move/from16 v20, v12

    .line 321
    .line 322
    move v8, v3

    .line 323
    move-object/from16 v3, v16

    .line 324
    .line 325
    :goto_11
    invoke-virtual/range {v0 .. v9}, Lz1/b;->a(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)LA1/D;

    .line 326
    .line 327
    .line 328
    move-result-object v12

    .line 329
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 330
    .line 331
    const/16 v4, 0x23

    .line 332
    .line 333
    if-ge v0, v4, :cond_1f

    .line 334
    .line 335
    iget-object v0, v10, LH1/d;->g:LH1/g;

    .line 336
    .line 337
    invoke-virtual {v0}, Landroid/graphics/Paint;->getLetterSpacing()F

    .line 338
    .line 339
    .line 340
    move-result v0

    .line 341
    const/4 v4, 0x0

    .line 342
    cmpg-float v0, v0, v4

    .line 343
    .line 344
    if-nez v0, :cond_20

    .line 345
    .line 346
    :cond_1f
    const/4 v15, 0x2

    .line 347
    move-object/from16 v0, p0

    .line 348
    .line 349
    move/from16 v4, p2

    .line 350
    .line 351
    goto :goto_13

    .line 352
    :cond_20
    if-ne v11, v15, :cond_21

    .line 353
    .line 354
    goto :goto_12

    .line 355
    :cond_21
    if-ne v11, v14, :cond_1f

    .line 356
    .line 357
    :goto_12
    iget-object v0, v12, LA1/D;->f:Landroid/text/Layout;

    .line 358
    .line 359
    move/from16 v4, v18

    .line 360
    .line 361
    invoke-virtual {v0, v4}, Landroid/text/Layout;->getEllipsisCount(I)I

    .line 362
    .line 363
    .line 364
    move-result v10

    .line 365
    if-lez v10, :cond_1f

    .line 366
    .line 367
    invoke-virtual {v0, v4}, Landroid/text/Layout;->getEllipsisStart(I)I

    .line 368
    .line 369
    .line 370
    move-result v10

    .line 371
    invoke-virtual {v0, v4}, Landroid/text/Layout;->getEllipsisCount(I)I

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    add-int/2addr v0, v10

    .line 376
    invoke-interface {v9, v4, v10}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 377
    .line 378
    .line 379
    move-result-object v10

    .line 380
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    .line 381
    .line 382
    .line 383
    move-result v12

    .line 384
    invoke-interface {v9, v0, v12}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    const/4 v12, 0x3

    .line 389
    new-array v9, v12, [Ljava/lang/CharSequence;

    .line 390
    .line 391
    aput-object v10, v9, v4

    .line 392
    .line 393
    const-string v4, "\u2026"

    .line 394
    .line 395
    const/16 v19, 0x1

    .line 396
    .line 397
    aput-object v4, v9, v19

    .line 398
    .line 399
    const/4 v15, 0x2

    .line 400
    aput-object v0, v9, v15

    .line 401
    .line 402
    invoke-static {v9}, Landroid/text/TextUtils;->concat([Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 403
    .line 404
    .line 405
    move-result-object v9

    .line 406
    move-object/from16 v0, p0

    .line 407
    .line 408
    move/from16 v4, p2

    .line 409
    .line 410
    invoke-virtual/range {v0 .. v9}, Lz1/b;->a(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)LA1/D;

    .line 411
    .line 412
    .line 413
    move-result-object v12

    .line 414
    :goto_13
    if-ne v11, v15, :cond_26

    .line 415
    .line 416
    invoke-virtual {v12}, LA1/D;->a()I

    .line 417
    .line 418
    .line 419
    move-result v9

    .line 420
    invoke-static/range {p4 .. p5}, LO1/a;->g(J)I

    .line 421
    .line 422
    .line 423
    move-result v10

    .line 424
    if-le v9, v10, :cond_26

    .line 425
    .line 426
    const/4 v15, 0x1

    .line 427
    if-le v4, v15, :cond_26

    .line 428
    .line 429
    invoke-static/range {p4 .. p5}, LO1/a;->g(J)I

    .line 430
    .line 431
    .line 432
    move-result v4

    .line 433
    const/4 v9, 0x0

    .line 434
    :goto_14
    iget v10, v12, LA1/D;->g:I

    .line 435
    .line 436
    if-ge v9, v10, :cond_23

    .line 437
    .line 438
    invoke-virtual {v12, v9}, LA1/D;->e(I)F

    .line 439
    .line 440
    .line 441
    move-result v10

    .line 442
    int-to-float v11, v4

    .line 443
    cmpl-float v10, v10, v11

    .line 444
    .line 445
    if-lez v10, :cond_22

    .line 446
    .line 447
    move v10, v9

    .line 448
    goto :goto_15

    .line 449
    :cond_22
    add-int/2addr v9, v15

    .line 450
    goto :goto_14

    .line 451
    :cond_23
    :goto_15
    if-ltz v10, :cond_25

    .line 452
    .line 453
    iget v4, v0, Lz1/b;->b:I

    .line 454
    .line 455
    if-eq v10, v4, :cond_25

    .line 456
    .line 457
    if-ge v10, v15, :cond_24

    .line 458
    .line 459
    const/4 v4, 0x1

    .line 460
    goto :goto_16

    .line 461
    :cond_24
    move v4, v10

    .line 462
    :goto_16
    iget-object v9, v0, Lz1/b;->e:Ljava/lang/CharSequence;

    .line 463
    .line 464
    invoke-virtual/range {v0 .. v9}, Lz1/b;->a(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)LA1/D;

    .line 465
    .line 466
    .line 467
    move-result-object v12

    .line 468
    :cond_25
    iput-object v12, v0, Lz1/b;->d:LA1/D;

    .line 469
    .line 470
    goto :goto_17

    .line 471
    :cond_26
    iput-object v12, v0, Lz1/b;->d:LA1/D;

    .line 472
    .line 473
    :goto_17
    iget-object v1, v0, Lz1/b;->a:LH1/d;

    .line 474
    .line 475
    iget-object v2, v13, Lz1/X;->a:Lz1/L;

    .line 476
    .line 477
    iget-object v3, v2, Lz1/L;->a:LK1/k;

    .line 478
    .line 479
    invoke-interface {v3}, LK1/k;->d()LV0/v;

    .line 480
    .line 481
    .line 482
    move-result-object v3

    .line 483
    invoke-virtual {v0}, Lz1/b;->i()F

    .line 484
    .line 485
    .line 486
    move-result v4

    .line 487
    invoke-virtual {v0}, Lz1/b;->d()F

    .line 488
    .line 489
    .line 490
    move-result v5

    .line 491
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 492
    .line 493
    .line 494
    move-result v4

    .line 495
    int-to-long v6, v4

    .line 496
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 497
    .line 498
    .line 499
    move-result v4

    .line 500
    int-to-long v4, v4

    .line 501
    shl-long v6, v6, v20

    .line 502
    .line 503
    const-wide v8, 0xffffffffL

    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    and-long/2addr v4, v8

    .line 509
    or-long/2addr v4, v6

    .line 510
    iget-object v2, v2, Lz1/L;->a:LK1/k;

    .line 511
    .line 512
    invoke-interface {v2}, LK1/k;->getAlpha()F

    .line 513
    .line 514
    .line 515
    move-result v2

    .line 516
    iget-object v1, v1, LH1/d;->g:LH1/g;

    .line 517
    .line 518
    invoke-virtual {v1, v3, v4, v5, v2}, LH1/g;->c(LV0/v;JF)V

    .line 519
    .line 520
    .line 521
    iget-object v1, v0, Lz1/b;->d:LA1/D;

    .line 522
    .line 523
    iget-object v2, v1, LA1/D;->f:Landroid/text/Layout;

    .line 524
    .line 525
    invoke-virtual {v2}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 526
    .line 527
    .line 528
    move-result-object v2

    .line 529
    instance-of v2, v2, Landroid/text/Spanned;

    .line 530
    .line 531
    if-nez v2, :cond_28

    .line 532
    .line 533
    :cond_27
    move-object/from16 v1, v16

    .line 534
    .line 535
    goto :goto_18

    .line 536
    :cond_28
    iget-object v1, v1, LA1/D;->f:Landroid/text/Layout;

    .line 537
    .line 538
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 539
    .line 540
    .line 541
    move-result-object v2

    .line 542
    const-string v3, "null cannot be cast to non-null type android.text.Spanned"

    .line 543
    .line 544
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    check-cast v2, Landroid/text/Spanned;

    .line 548
    .line 549
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 550
    .line 551
    .line 552
    move-result v4

    .line 553
    const/4 v5, -0x1

    .line 554
    const-class v6, LJ1/d;

    .line 555
    .line 556
    invoke-interface {v2, v5, v4, v6}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    .line 557
    .line 558
    .line 559
    move-result v4

    .line 560
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 561
    .line 562
    .line 563
    move-result v2

    .line 564
    if-eq v4, v2, :cond_27

    .line 565
    .line 566
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 567
    .line 568
    .line 569
    move-result-object v2

    .line 570
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 571
    .line 572
    .line 573
    check-cast v2, Landroid/text/Spanned;

    .line 574
    .line 575
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 576
    .line 577
    .line 578
    move-result-object v1

    .line 579
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 580
    .line 581
    .line 582
    move-result v1

    .line 583
    const/4 v4, 0x0

    .line 584
    invoke-interface {v2, v4, v1, v6}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v1

    .line 588
    check-cast v1, [LJ1/d;

    .line 589
    .line 590
    :goto_18
    if-eqz v1, :cond_29

    .line 591
    .line 592
    array-length v2, v1

    .line 593
    const/4 v4, 0x0

    .line 594
    :goto_19
    if-ge v4, v2, :cond_29

    .line 595
    .line 596
    aget-object v3, v1, v4

    .line 597
    .line 598
    invoke-virtual {v0}, Lz1/b;->i()F

    .line 599
    .line 600
    .line 601
    move-result v5

    .line 602
    invoke-virtual {v0}, Lz1/b;->d()F

    .line 603
    .line 604
    .line 605
    move-result v6

    .line 606
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 607
    .line 608
    .line 609
    move-result v5

    .line 610
    int-to-long v10, v5

    .line 611
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 612
    .line 613
    .line 614
    move-result v5

    .line 615
    int-to-long v5, v5

    .line 616
    shl-long v10, v10, v20

    .line 617
    .line 618
    and-long/2addr v5, v8

    .line 619
    or-long/2addr v5, v10

    .line 620
    iget-object v3, v3, LJ1/d;->c:Lz0/C0;

    .line 621
    .line 622
    new-instance v7, LU0/f;

    .line 623
    .line 624
    invoke-direct {v7, v5, v6}, LU0/f;-><init>(J)V

    .line 625
    .line 626
    .line 627
    invoke-virtual {v3, v7}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 628
    .line 629
    .line 630
    const/16 v19, 0x1

    .line 631
    .line 632
    add-int/lit8 v4, v4, 0x1

    .line 633
    .line 634
    goto :goto_19

    .line 635
    :cond_29
    iget-object v1, v0, Lz1/b;->e:Ljava/lang/CharSequence;

    .line 636
    .line 637
    instance-of v2, v1, Landroid/text/Spanned;

    .line 638
    .line 639
    if-nez v2, :cond_2a

    .line 640
    .line 641
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 642
    .line 643
    goto/16 :goto_25

    .line 644
    .line 645
    :cond_2a
    move-object v2, v1

    .line 646
    check-cast v2, Landroid/text/Spanned;

    .line 647
    .line 648
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 649
    .line 650
    .line 651
    move-result v1

    .line 652
    const-class v3, LC1/i;

    .line 653
    .line 654
    const/4 v4, 0x0

    .line 655
    invoke-interface {v2, v4, v1, v3}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 656
    .line 657
    .line 658
    move-result-object v1

    .line 659
    new-instance v3, Ljava/util/ArrayList;

    .line 660
    .line 661
    array-length v5, v1

    .line 662
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 663
    .line 664
    .line 665
    array-length v5, v1

    .line 666
    move v6, v4

    .line 667
    :goto_1a
    if-ge v6, v5, :cond_34

    .line 668
    .line 669
    aget-object v7, v1, v6

    .line 670
    .line 671
    check-cast v7, LC1/i;

    .line 672
    .line 673
    invoke-interface {v2, v7}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 674
    .line 675
    .line 676
    move-result v8

    .line 677
    invoke-interface {v2, v7}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 678
    .line 679
    .line 680
    move-result v9

    .line 681
    iget-object v10, v0, Lz1/b;->d:LA1/D;

    .line 682
    .line 683
    iget-object v10, v10, LA1/D;->f:Landroid/text/Layout;

    .line 684
    .line 685
    invoke-virtual {v10, v8}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 686
    .line 687
    .line 688
    move-result v10

    .line 689
    iget v11, v0, Lz1/b;->b:I

    .line 690
    .line 691
    if-lt v10, v11, :cond_2b

    .line 692
    .line 693
    const/4 v11, 0x1

    .line 694
    goto :goto_1b

    .line 695
    :cond_2b
    move v11, v4

    .line 696
    :goto_1b
    iget-object v12, v0, Lz1/b;->d:LA1/D;

    .line 697
    .line 698
    iget-object v12, v12, LA1/D;->f:Landroid/text/Layout;

    .line 699
    .line 700
    invoke-virtual {v12, v10}, Landroid/text/Layout;->getEllipsisCount(I)I

    .line 701
    .line 702
    .line 703
    move-result v12

    .line 704
    if-lez v12, :cond_2c

    .line 705
    .line 706
    iget-object v12, v0, Lz1/b;->d:LA1/D;

    .line 707
    .line 708
    iget-object v12, v12, LA1/D;->f:Landroid/text/Layout;

    .line 709
    .line 710
    invoke-virtual {v12, v10}, Landroid/text/Layout;->getLineStart(I)I

    .line 711
    .line 712
    .line 713
    move-result v12

    .line 714
    iget-object v13, v0, Lz1/b;->d:LA1/D;

    .line 715
    .line 716
    iget-object v13, v13, LA1/D;->f:Landroid/text/Layout;

    .line 717
    .line 718
    invoke-virtual {v13, v10}, Landroid/text/Layout;->getEllipsisStart(I)I

    .line 719
    .line 720
    .line 721
    move-result v13

    .line 722
    add-int/2addr v13, v12

    .line 723
    if-le v9, v13, :cond_2c

    .line 724
    .line 725
    const/4 v12, 0x1

    .line 726
    goto :goto_1c

    .line 727
    :cond_2c
    move v12, v4

    .line 728
    :goto_1c
    iget-object v13, v0, Lz1/b;->d:LA1/D;

    .line 729
    .line 730
    invoke-virtual {v13, v10}, LA1/D;->f(I)I

    .line 731
    .line 732
    .line 733
    move-result v13

    .line 734
    if-le v9, v13, :cond_2d

    .line 735
    .line 736
    const/4 v9, 0x1

    .line 737
    goto :goto_1d

    .line 738
    :cond_2d
    move v9, v4

    .line 739
    :goto_1d
    if-nez v12, :cond_2e

    .line 740
    .line 741
    if-nez v9, :cond_2e

    .line 742
    .line 743
    if-eqz v11, :cond_2f

    .line 744
    .line 745
    :cond_2e
    const/4 v15, 0x2

    .line 746
    goto/16 :goto_23

    .line 747
    .line 748
    :cond_2f
    invoke-virtual {v0, v8}, Lz1/b;->b(I)LK1/g;

    .line 749
    .line 750
    .line 751
    move-result-object v9

    .line 752
    sget-object v11, Lz1/b$a;->a:[I

    .line 753
    .line 754
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 755
    .line 756
    .line 757
    move-result v9

    .line 758
    aget v9, v11, v9

    .line 759
    .line 760
    const-string v11, "PlaceholderSpan is not laid out yet."

    .line 761
    .line 762
    const/4 v15, 0x1

    .line 763
    if-eq v9, v15, :cond_32

    .line 764
    .line 765
    const/4 v12, 0x2

    .line 766
    if-ne v9, v12, :cond_31

    .line 767
    .line 768
    invoke-virtual {v0, v8, v15}, Lz1/b;->e(IZ)F

    .line 769
    .line 770
    .line 771
    move-result v8

    .line 772
    iget-boolean v9, v7, LC1/i;->l:Z

    .line 773
    .line 774
    if-nez v9, :cond_30

    .line 775
    .line 776
    invoke-static {v11}, LF1/a;->c(Ljava/lang/String;)V

    .line 777
    .line 778
    .line 779
    :cond_30
    iget v9, v7, LC1/i;->j:I

    .line 780
    .line 781
    int-to-float v9, v9

    .line 782
    sub-float/2addr v8, v9

    .line 783
    goto :goto_1e

    .line 784
    :cond_31
    new-instance v0, Lai/n;

    .line 785
    .line 786
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 787
    .line 788
    .line 789
    throw v0

    .line 790
    :cond_32
    invoke-virtual {v0, v8, v15}, Lz1/b;->e(IZ)F

    .line 791
    .line 792
    .line 793
    move-result v8

    .line 794
    :goto_1e
    iget-boolean v9, v7, LC1/i;->l:Z

    .line 795
    .line 796
    if-nez v9, :cond_33

    .line 797
    .line 798
    invoke-static {v11}, LF1/a;->c(Ljava/lang/String;)V

    .line 799
    .line 800
    .line 801
    :cond_33
    iget v9, v7, LC1/i;->j:I

    .line 802
    .line 803
    int-to-float v9, v9

    .line 804
    add-float/2addr v9, v8

    .line 805
    iget-object v11, v0, Lz1/b;->d:LA1/D;

    .line 806
    .line 807
    iget v12, v7, LC1/i;->g:I

    .line 808
    .line 809
    packed-switch v12, :pswitch_data_0

    .line 810
    .line 811
    .line 812
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 813
    .line 814
    const-string v1, "unexpected verticalAlignment"

    .line 815
    .line 816
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 817
    .line 818
    .line 819
    throw v0

    .line 820
    :pswitch_0
    invoke-virtual {v7}, LC1/i;->a()Landroid/graphics/Paint$FontMetricsInt;

    .line 821
    .line 822
    .line 823
    move-result-object v12

    .line 824
    iget v13, v12, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 825
    .line 826
    iget v12, v12, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    .line 827
    .line 828
    add-int/2addr v13, v12

    .line 829
    invoke-virtual {v7}, LC1/i;->b()I

    .line 830
    .line 831
    .line 832
    move-result v12

    .line 833
    sub-int/2addr v13, v12

    .line 834
    const/16 v17, 0x2

    .line 835
    .line 836
    div-int/lit8 v13, v13, 0x2

    .line 837
    .line 838
    int-to-float v12, v13

    .line 839
    invoke-virtual {v11, v10}, LA1/D;->d(I)F

    .line 840
    .line 841
    .line 842
    move-result v10

    .line 843
    :goto_1f
    add-float/2addr v10, v12

    .line 844
    :goto_20
    const/4 v15, 0x2

    .line 845
    goto :goto_22

    .line 846
    :pswitch_1
    invoke-virtual {v7}, LC1/i;->a()Landroid/graphics/Paint$FontMetricsInt;

    .line 847
    .line 848
    .line 849
    move-result-object v12

    .line 850
    iget v12, v12, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    .line 851
    .line 852
    int-to-float v12, v12

    .line 853
    invoke-virtual {v11, v10}, LA1/D;->d(I)F

    .line 854
    .line 855
    .line 856
    move-result v10

    .line 857
    add-float/2addr v10, v12

    .line 858
    invoke-virtual {v7}, LC1/i;->b()I

    .line 859
    .line 860
    .line 861
    move-result v11

    .line 862
    int-to-float v11, v11

    .line 863
    sub-float/2addr v10, v11

    .line 864
    goto :goto_20

    .line 865
    :pswitch_2
    invoke-virtual {v7}, LC1/i;->a()Landroid/graphics/Paint$FontMetricsInt;

    .line 866
    .line 867
    .line 868
    move-result-object v12

    .line 869
    iget v12, v12, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 870
    .line 871
    int-to-float v12, v12

    .line 872
    invoke-virtual {v11, v10}, LA1/D;->d(I)F

    .line 873
    .line 874
    .line 875
    move-result v10

    .line 876
    goto :goto_1f

    .line 877
    :pswitch_3
    invoke-virtual {v11, v10}, LA1/D;->g(I)F

    .line 878
    .line 879
    .line 880
    move-result v12

    .line 881
    invoke-virtual {v11, v10}, LA1/D;->e(I)F

    .line 882
    .line 883
    .line 884
    move-result v10

    .line 885
    add-float/2addr v10, v12

    .line 886
    invoke-virtual {v7}, LC1/i;->b()I

    .line 887
    .line 888
    .line 889
    move-result v11

    .line 890
    int-to-float v11, v11

    .line 891
    sub-float/2addr v10, v11

    .line 892
    const/4 v15, 0x2

    .line 893
    int-to-float v11, v15

    .line 894
    div-float/2addr v10, v11

    .line 895
    goto :goto_22

    .line 896
    :pswitch_4
    const/4 v15, 0x2

    .line 897
    invoke-virtual {v11, v10}, LA1/D;->e(I)F

    .line 898
    .line 899
    .line 900
    move-result v10

    .line 901
    invoke-virtual {v7}, LC1/i;->b()I

    .line 902
    .line 903
    .line 904
    move-result v11

    .line 905
    :goto_21
    int-to-float v11, v11

    .line 906
    sub-float/2addr v10, v11

    .line 907
    goto :goto_22

    .line 908
    :pswitch_5
    const/4 v15, 0x2

    .line 909
    invoke-virtual {v11, v10}, LA1/D;->g(I)F

    .line 910
    .line 911
    .line 912
    move-result v10

    .line 913
    goto :goto_22

    .line 914
    :pswitch_6
    const/4 v15, 0x2

    .line 915
    invoke-virtual {v11, v10}, LA1/D;->d(I)F

    .line 916
    .line 917
    .line 918
    move-result v10

    .line 919
    invoke-virtual {v7}, LC1/i;->b()I

    .line 920
    .line 921
    .line 922
    move-result v11

    .line 923
    goto :goto_21

    .line 924
    :goto_22
    invoke-virtual {v7}, LC1/i;->b()I

    .line 925
    .line 926
    .line 927
    move-result v7

    .line 928
    int-to-float v7, v7

    .line 929
    add-float/2addr v7, v10

    .line 930
    new-instance v11, LU0/d;

    .line 931
    .line 932
    invoke-direct {v11, v8, v10, v9, v7}, LU0/d;-><init>(FFFF)V

    .line 933
    .line 934
    .line 935
    goto :goto_24

    .line 936
    :goto_23
    move-object/from16 v11, v16

    .line 937
    .line 938
    :goto_24
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 939
    .line 940
    .line 941
    const/16 v19, 0x1

    .line 942
    .line 943
    add-int/lit8 v6, v6, 0x1

    .line 944
    .line 945
    goto/16 :goto_1a

    .line 946
    .line 947
    :cond_34
    move-object v1, v3

    .line 948
    :goto_25
    iput-object v1, v0, Lz1/b;->f:Ljava/lang/Object;

    .line 949
    .line 950
    return-void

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


# virtual methods
.method public final a(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)LA1/D;
    .locals 15

    .line 1
    invoke-virtual {p0}, Lz1/b;->i()F

    .line 2
    .line 3
    .line 4
    move-result v2

    .line 5
    iget-object p0, p0, Lz1/b;->a:LH1/d;

    .line 6
    .line 7
    sget-object v0, LH1/b;->a:LH1/b$a;

    .line 8
    .line 9
    iget-object v0, p0, LH1/d;->b:Lz1/X;

    .line 10
    .line 11
    iget-object v0, v0, Lz1/X;->c:Lz1/D;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lz1/D;->b:Lz1/B;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-boolean v0, v0, Lz1/B;->a:Z

    .line 20
    .line 21
    :goto_0
    move v7, v0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    goto :goto_0

    .line 25
    :goto_1
    new-instance v0, LA1/D;

    .line 26
    .line 27
    iget-object v3, p0, LH1/d;->g:LH1/g;

    .line 28
    .line 29
    iget v6, p0, LH1/d;->l:I

    .line 30
    .line 31
    iget-object v14, p0, LH1/d;->i:LA1/q;

    .line 32
    .line 33
    move/from16 v4, p1

    .line 34
    .line 35
    move/from16 v13, p2

    .line 36
    .line 37
    move-object/from16 v5, p3

    .line 38
    .line 39
    move/from16 v8, p4

    .line 40
    .line 41
    move/from16 v12, p5

    .line 42
    .line 43
    move/from16 v9, p6

    .line 44
    .line 45
    move/from16 v10, p7

    .line 46
    .line 47
    move/from16 v11, p8

    .line 48
    .line 49
    move-object/from16 v1, p9

    .line 50
    .line 51
    invoke-direct/range {v0 .. v14}, LA1/D;-><init>(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IZIIIIIILA1/q;)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method

.method public final b(I)LK1/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lz1/b;->d:LA1/D;

    .line 2
    .line 3
    iget-object p0, p0, LA1/D;->f:Landroid/text/Layout;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    sget-object p0, LK1/g;->Rtl:LK1/g;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, LK1/g;->Ltr:LK1/g;

    .line 15
    .line 16
    return-object p0
.end method

.method public final c()F
    .locals 1

    .line 1
    iget-object p0, p0, Lz1/b;->d:LA1/D;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, LA1/D;->d(I)F

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public final d()F
    .locals 0

    .line 1
    iget-object p0, p0, Lz1/b;->d:LA1/D;

    .line 2
    .line 3
    invoke-virtual {p0}, LA1/D;->a()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    int-to-float p0, p0

    .line 8
    return p0
.end method

.method public final e(IZ)F
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Lz1/b;->d:LA1/D;

    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, LA1/D;->h(IZ)F

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-virtual {p0, p1, v0}, LA1/D;->i(IZ)F

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final f()F
    .locals 1

    .line 1
    iget-object p0, p0, Lz1/b;->d:LA1/D;

    .line 2
    .line 3
    iget v0, p0, LA1/D;->g:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    invoke-virtual {p0, v0}, LA1/D;->d(I)F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final g()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LU0/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz1/b;->f:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(LU0/d;ILz1/O;)J
    .locals 10

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/q;->q(LU0/d;)Landroid/graphics/RectF;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    const/4 p1, 0x1

    .line 6
    const/4 v8, 0x0

    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    if-ne p2, p1, :cond_1

    .line 11
    .line 12
    move p2, p1

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    move p2, v8

    .line 15
    :goto_1
    new-instance v6, Lz1/a;

    .line 16
    .line 17
    invoke-direct {v6, p3}, Lz1/a;-><init>(Lz1/O;)V

    .line 18
    .line 19
    .line 20
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    .line 22
    iget-object v0, p0, Lz1/b;->d:LA1/D;

    .line 23
    .line 24
    iget-object p0, v0, LA1/D;->a:Landroid/text/TextPaint;

    .line 25
    .line 26
    const/16 v1, 0x22

    .line 27
    .line 28
    move v2, v1

    .line 29
    iget-object v1, v0, LA1/D;->f:Landroid/text/Layout;

    .line 30
    .line 31
    if-lt p3, v2, :cond_3

    .line 32
    .line 33
    if-ne p2, p1, :cond_2

    .line 34
    .line 35
    new-instance p0, LB1/e;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {v0}, LA1/D;->j()LB1/d;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    invoke-direct {p0, p2, p3}, LB1/e;-><init>(Ljava/lang/CharSequence;LB1/d;)V

    .line 46
    .line 47
    .line 48
    new-instance p2, LB1/a;

    .line 49
    .line 50
    invoke-direct {p2, p0}, LB1/a;-><init>(LB1/e;)V

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    invoke-static {}, LA1/d;->c()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-static {p2, p0}, LA1/c;->d(Ljava/lang/CharSequence;Landroid/text/TextPaint;)Landroid/text/GraphemeClusterSegmentFinder;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-static {p0}, LA1/a;->a(Ljava/lang/Object;)Landroid/text/SegmentFinder;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    :goto_2
    new-instance p0, LA1/e;

    .line 70
    .line 71
    invoke-direct {p0, v6}, LA1/e;-><init>(Lz1/a;)V

    .line 72
    .line 73
    .line 74
    invoke-static {v1, v4, p2, p0}, LA1/b;->c(Landroid/text/Layout;Landroid/graphics/RectF;Landroid/text/SegmentFinder;LA1/e;)[I

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    goto/16 :goto_7

    .line 79
    .line 80
    :cond_3
    invoke-virtual {v0}, LA1/D;->c()LA1/o;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    if-ne p2, p1, :cond_4

    .line 85
    .line 86
    new-instance p0, LB1/e;

    .line 87
    .line 88
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {v0}, LA1/D;->j()LB1/d;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    invoke-direct {p0, p2, p3}, LB1/e;-><init>(Ljava/lang/CharSequence;LB1/d;)V

    .line 97
    .line 98
    .line 99
    move-object v5, p0

    .line 100
    goto :goto_3

    .line 101
    :cond_4
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    new-instance p3, LB1/b;

    .line 106
    .line 107
    invoke-direct {p3, p2, p0}, LB1/b;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;)V

    .line 108
    .line 109
    .line 110
    move-object v5, p3

    .line 111
    :goto_3
    iget p0, v4, Landroid/graphics/RectF;->top:F

    .line 112
    .line 113
    float-to-int p0, p0

    .line 114
    invoke-virtual {v1, p0}, Landroid/text/Layout;->getLineForVertical(I)I

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    iget p2, v4, Landroid/graphics/RectF;->top:F

    .line 119
    .line 120
    invoke-virtual {v0, p0}, LA1/D;->e(I)F

    .line 121
    .line 122
    .line 123
    move-result p3

    .line 124
    cmpl-float p2, p2, p3

    .line 125
    .line 126
    if-lez p2, :cond_5

    .line 127
    .line 128
    add-int/lit8 p0, p0, 0x1

    .line 129
    .line 130
    iget p2, v0, LA1/D;->g:I

    .line 131
    .line 132
    if-lt p0, p2, :cond_5

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_5
    move v3, p0

    .line 136
    iget p0, v4, Landroid/graphics/RectF;->bottom:F

    .line 137
    .line 138
    float-to-int p0, p0

    .line 139
    invoke-virtual {v1, p0}, Landroid/text/Layout;->getLineForVertical(I)I

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    if-nez p0, :cond_6

    .line 144
    .line 145
    iget p2, v4, Landroid/graphics/RectF;->bottom:F

    .line 146
    .line 147
    invoke-virtual {v0, v8}, LA1/D;->g(I)F

    .line 148
    .line 149
    .line 150
    move-result p3

    .line 151
    cmpg-float p2, p2, p3

    .line 152
    .line 153
    if-gez p2, :cond_6

    .line 154
    .line 155
    goto :goto_6

    .line 156
    :cond_6
    const/4 v7, 0x1

    .line 157
    invoke-static/range {v0 .. v7}, LA1/E;->b(LA1/D;Landroid/text/Layout;LA1/o;ILandroid/graphics/RectF;LB1/c;Lz1/a;Z)I

    .line 158
    .line 159
    .line 160
    move-result p2

    .line 161
    :goto_4
    move p3, v3

    .line 162
    const/4 v9, -0x1

    .line 163
    if-ne p2, v9, :cond_7

    .line 164
    .line 165
    if-ge p3, p0, :cond_7

    .line 166
    .line 167
    add-int/lit8 v3, p3, 0x1

    .line 168
    .line 169
    const/4 v7, 0x1

    .line 170
    invoke-static/range {v0 .. v7}, LA1/E;->b(LA1/D;Landroid/text/Layout;LA1/o;ILandroid/graphics/RectF;LB1/c;Lz1/a;Z)I

    .line 171
    .line 172
    .line 173
    move-result p2

    .line 174
    goto :goto_4

    .line 175
    :cond_7
    if-ne p2, v9, :cond_8

    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_8
    const/4 v7, 0x0

    .line 179
    move v3, p0

    .line 180
    invoke-static/range {v0 .. v7}, LA1/E;->b(LA1/D;Landroid/text/Layout;LA1/o;ILandroid/graphics/RectF;LB1/c;Lz1/a;Z)I

    .line 181
    .line 182
    .line 183
    move-result p0

    .line 184
    :goto_5
    if-ne p0, v9, :cond_9

    .line 185
    .line 186
    if-ge p3, v3, :cond_9

    .line 187
    .line 188
    add-int/lit8 v3, v3, -0x1

    .line 189
    .line 190
    const/4 v7, 0x0

    .line 191
    invoke-static/range {v0 .. v7}, LA1/E;->b(LA1/D;Landroid/text/Layout;LA1/o;ILandroid/graphics/RectF;LB1/c;Lz1/a;Z)I

    .line 192
    .line 193
    .line 194
    move-result p0

    .line 195
    goto :goto_5

    .line 196
    :cond_9
    if-ne p0, v9, :cond_a

    .line 197
    .line 198
    :goto_6
    const/4 p0, 0x0

    .line 199
    goto :goto_7

    .line 200
    :cond_a
    add-int/2addr p2, p1

    .line 201
    invoke-interface {v5, p2}, LB1/c;->b(I)I

    .line 202
    .line 203
    .line 204
    move-result p2

    .line 205
    sub-int/2addr p0, p1

    .line 206
    invoke-interface {v5, p0}, LB1/c;->c(I)I

    .line 207
    .line 208
    .line 209
    move-result p0

    .line 210
    filled-new-array {p2, p0}, [I

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    :goto_7
    if-nez p0, :cond_b

    .line 215
    .line 216
    sget-wide p0, Lz1/W;->b:J

    .line 217
    .line 218
    return-wide p0

    .line 219
    :cond_b
    aget p2, p0, v8

    .line 220
    .line 221
    aget p0, p0, p1

    .line 222
    .line 223
    invoke-static {p2, p0}, LNj/u0;->d(II)J

    .line 224
    .line 225
    .line 226
    move-result-wide p0

    .line 227
    return-wide p0
.end method

.method public final i()F
    .locals 2

    .line 1
    iget-wide v0, p0, Lz1/b;->c:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LO1/a;->h(J)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    int-to-float p0, p0

    .line 8
    return p0
.end method

.method public final j(LV0/x;)V
    .locals 5

    .line 1
    invoke-static {p1}, LV0/c;->b(LV0/x;)Landroid/graphics/Canvas;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lz1/b;->d:LA1/D;

    .line 6
    .line 7
    iget-boolean v1, v0, LA1/D;->d:Z

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lz1/b;->i()F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {p0}, Lz1/b;->d()F

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-virtual {p1, v2, v2, v1, p0}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object p0, v0, LA1/D;->p:Landroid/graphics/Rect;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget p0, v0, LA1/D;->h:I

    .line 36
    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    int-to-float v1, p0

    .line 40
    invoke-virtual {p1, v2, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 41
    .line 42
    .line 43
    :cond_2
    sget-object v1, LA1/F;->a:Ljava/lang/ThreadLocal;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    if-nez v3, :cond_3

    .line 50
    .line 51
    new-instance v3, LA1/C;

    .line 52
    .line 53
    invoke-direct {v3}, LA1/C;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v3}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_3
    check-cast v3, LA1/C;

    .line 60
    .line 61
    iput-object p1, v3, LA1/C;->a:Landroid/graphics/Canvas;

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    :try_start_0
    iget-object v4, v0, LA1/D;->f:Landroid/text/Layout;

    .line 65
    .line 66
    invoke-virtual {v4, v3}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    .line 69
    iput-object v1, v3, LA1/C;->a:Landroid/graphics/Canvas;

    .line 70
    .line 71
    if-eqz p0, :cond_4

    .line 72
    .line 73
    const/4 v1, -0x1

    .line 74
    int-to-float v1, v1

    .line 75
    int-to-float p0, p0

    .line 76
    mul-float/2addr v1, p0

    .line 77
    invoke-virtual {p1, v2, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 78
    .line 79
    .line 80
    :cond_4
    :goto_0
    iget-boolean p0, v0, LA1/D;->d:Z

    .line 81
    .line 82
    if-eqz p0, :cond_5

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 85
    .line 86
    .line 87
    :cond_5
    return-void

    .line 88
    :catchall_0
    move-exception p0

    .line 89
    iput-object v1, v3, LA1/C;->a:Landroid/graphics/Canvas;

    .line 90
    .line 91
    throw p0
.end method

.method public final k(LV0/x;JLV0/e0;LK1/i;LX0/f;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz1/b;->a:LH1/d;

    .line 2
    .line 3
    iget-object v0, v0, LH1/d;->g:LH1/g;

    .line 4
    .line 5
    iget v1, v0, LH1/g;->c:I

    .line 6
    .line 7
    invoke-virtual {v0, p2, p3}, LH1/g;->d(J)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p4}, LH1/g;->f(LV0/e0;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p5}, LH1/g;->g(LK1/i;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p6}, LH1/g;->e(LX0/f;)V

    .line 17
    .line 18
    .line 19
    const/4 p2, 0x3

    .line 20
    invoke-virtual {v0, p2}, LH1/g;->b(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lz1/b;->j(LV0/x;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, LH1/g;->b(I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final l(LV0/x;LV0/v;FLV0/e0;LK1/i;LX0/f;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lz1/b;->a:LH1/d;

    .line 2
    .line 3
    iget-object v0, v0, LH1/d;->g:LH1/g;

    .line 4
    .line 5
    iget v1, v0, LH1/g;->c:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lz1/b;->i()F

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-virtual {p0}, Lz1/b;->d()F

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    int-to-long v4, v2

    .line 20
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    int-to-long v2, v2

    .line 25
    const/16 v6, 0x20

    .line 26
    .line 27
    shl-long/2addr v4, v6

    .line 28
    const-wide v6, 0xffffffffL

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    and-long/2addr v2, v6

    .line 34
    or-long/2addr v2, v4

    .line 35
    invoke-virtual {v0, p2, v2, v3, p3}, LH1/g;->c(LV0/v;JF)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p4}, LH1/g;->f(LV0/e0;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p5}, LH1/g;->g(LK1/i;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p6}, LH1/g;->e(LX0/f;)V

    .line 45
    .line 46
    .line 47
    const/4 p2, 0x3

    .line 48
    invoke-virtual {v0, p2}, LH1/g;->b(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lz1/b;->j(LV0/x;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, LH1/g;->b(I)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
