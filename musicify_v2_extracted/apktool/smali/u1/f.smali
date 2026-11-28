.class public final Lu1/f;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Lu1/b$a;
    .locals 53
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-static {v2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    new-instance v5, Lc1/a;

    .line 13
    .line 14
    invoke-direct {v5, v2}, Lc1/a;-><init>(Landroid/content/res/XmlResourceParser;)V

    .line 15
    .line 16
    .line 17
    sget-object v6, Lc1/b;->a:[I

    .line 18
    .line 19
    invoke-static {v1, v0, v4, v6}, Lm2/i;->e(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    invoke-virtual {v5, v7}, Lc1/a;->b(I)V

    .line 28
    .line 29
    .line 30
    const-string v7, "autoMirrored"

    .line 31
    .line 32
    invoke-static {v2, v7}, Lm2/i;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v7

    .line 36
    const/4 v8, 0x5

    .line 37
    const/4 v9, 0x0

    .line 38
    if-nez v7, :cond_0

    .line 39
    .line 40
    move/from16 v19, v9

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {v6, v8, v9}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    move/from16 v19, v7

    .line 48
    .line 49
    :goto_0
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    invoke-virtual {v5, v7}, Lc1/a;->b(I)V

    .line 54
    .line 55
    .line 56
    const-string v7, "viewportWidth"

    .line 57
    .line 58
    const/4 v10, 0x7

    .line 59
    const/4 v11, 0x0

    .line 60
    invoke-virtual {v5, v6, v7, v10, v11}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 61
    .line 62
    .line 63
    move-result v14

    .line 64
    const-string v7, "viewportHeight"

    .line 65
    .line 66
    const/16 v12, 0x8

    .line 67
    .line 68
    invoke-virtual {v5, v6, v7, v12, v11}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 69
    .line 70
    .line 71
    move-result v15

    .line 72
    cmpg-float v7, v14, v11

    .line 73
    .line 74
    if-lez v7, :cond_2e

    .line 75
    .line 76
    cmpg-float v7, v15, v11

    .line 77
    .line 78
    if-lez v7, :cond_2d

    .line 79
    .line 80
    const/4 v7, 0x3

    .line 81
    invoke-virtual {v6, v7, v11}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 82
    .line 83
    .line 84
    move-result v13

    .line 85
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 86
    .line 87
    .line 88
    move-result v10

    .line 89
    invoke-virtual {v5, v10}, Lc1/a;->b(I)V

    .line 90
    .line 91
    .line 92
    const/4 v10, 0x2

    .line 93
    invoke-virtual {v6, v10, v11}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 94
    .line 95
    .line 96
    move-result v17

    .line 97
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    invoke-virtual {v5, v11}, Lc1/a;->b(I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v6, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 105
    .line 106
    .line 107
    move-result v11

    .line 108
    if-eqz v11, :cond_3

    .line 109
    .line 110
    new-instance v11, Landroid/util/TypedValue;

    .line 111
    .line 112
    invoke-direct {v11}, Landroid/util/TypedValue;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v6, v3, v11}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 116
    .line 117
    .line 118
    iget v11, v11, Landroid/util/TypedValue;->type:I

    .line 119
    .line 120
    if-ne v11, v10, :cond_1

    .line 121
    .line 122
    sget-wide v20, LV0/y;->i:J

    .line 123
    .line 124
    move-wide/from16 v10, v20

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_1
    invoke-static {v6, v2, v0}, Lm2/i;->b(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList;

    .line 128
    .line 129
    .line 130
    move-result-object v11

    .line 131
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 132
    .line 133
    .line 134
    move-result v10

    .line 135
    invoke-virtual {v5, v10}, Lc1/a;->b(I)V

    .line 136
    .line 137
    .line 138
    if-eqz v11, :cond_2

    .line 139
    .line 140
    invoke-virtual {v11}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 141
    .line 142
    .line 143
    move-result v10

    .line 144
    invoke-static {v10}, LF3/m;->c(I)J

    .line 145
    .line 146
    .line 147
    move-result-wide v10

    .line 148
    goto :goto_1

    .line 149
    :cond_2
    sget-wide v10, LV0/y;->i:J

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_3
    sget-wide v10, LV0/y;->i:J

    .line 153
    .line 154
    :goto_1
    const/4 v9, 0x6

    .line 155
    const/4 v3, -0x1

    .line 156
    invoke-virtual {v6, v9, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 157
    .line 158
    .line 159
    move-result v12

    .line 160
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 161
    .line 162
    .line 163
    move-result v9

    .line 164
    invoke-virtual {v5, v9}, Lc1/a;->b(I)V

    .line 165
    .line 166
    .line 167
    const/16 v9, 0x9

    .line 168
    .line 169
    if-eq v12, v3, :cond_4

    .line 170
    .line 171
    if-eq v12, v7, :cond_6

    .line 172
    .line 173
    if-eq v12, v8, :cond_4

    .line 174
    .line 175
    if-eq v12, v9, :cond_5

    .line 176
    .line 177
    packed-switch v12, :pswitch_data_0

    .line 178
    .line 179
    .line 180
    :cond_4
    move v12, v8

    .line 181
    goto :goto_2

    .line 182
    :pswitch_0
    const/16 v12, 0xc

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :pswitch_1
    const/16 v12, 0xe

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :pswitch_2
    const/16 v12, 0xd

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_5
    move v12, v9

    .line 192
    goto :goto_2

    .line 193
    :cond_6
    move v12, v7

    .line 194
    :goto_2
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 195
    .line 196
    .line 197
    move-result-object v9

    .line 198
    iget v9, v9, Landroid/util/DisplayMetrics;->density:F

    .line 199
    .line 200
    div-float/2addr v13, v9

    .line 201
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 202
    .line 203
    .line 204
    move-result-object v9

    .line 205
    iget v9, v9, Landroid/util/DisplayMetrics;->density:F

    .line 206
    .line 207
    div-float v17, v17, v9

    .line 208
    .line 209
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->recycle()V

    .line 210
    .line 211
    .line 212
    move/from16 v18, v12

    .line 213
    .line 214
    move v12, v13

    .line 215
    move/from16 v13, v17

    .line 216
    .line 217
    const/4 v6, 0x7

    .line 218
    const/4 v9, 0x0

    .line 219
    move-wide/from16 v16, v10

    .line 220
    .line 221
    new-instance v10, Lb1/d$a;

    .line 222
    .line 223
    const/4 v11, 0x0

    .line 224
    const/16 v27, 0x2

    .line 225
    .line 226
    const/16 v20, 0x1

    .line 227
    .line 228
    move v3, v9

    .line 229
    move v9, v6

    .line 230
    move/from16 v6, v27

    .line 231
    .line 232
    invoke-direct/range {v10 .. v20}, Lb1/d$a;-><init>(Ljava/lang/String;FFFFJIZI)V

    .line 233
    .line 234
    .line 235
    const/4 v11, 0x0

    .line 236
    :goto_3
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 237
    .line 238
    .line 239
    move-result v12

    .line 240
    const/4 v13, 0x1

    .line 241
    if-eq v12, v13, :cond_2c

    .line 242
    .line 243
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 244
    .line 245
    .line 246
    move-result v12

    .line 247
    if-ge v12, v13, :cond_7

    .line 248
    .line 249
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 250
    .line 251
    .line 252
    move-result v12

    .line 253
    if-ne v12, v7, :cond_7

    .line 254
    .line 255
    goto/16 :goto_1e

    .line 256
    .line 257
    :cond_7
    iget-object v12, v5, Lc1/a;->a:Landroid/content/res/XmlResourceParser;

    .line 258
    .line 259
    invoke-interface {v12}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 260
    .line 261
    .line 262
    move-result v13

    .line 263
    const-string v14, "ImageVector.Builder is single use, create a new instance to create a new ImageVector"

    .line 264
    .line 265
    iget-object v15, v10, Lb1/d$a;->i:Ljava/util/ArrayList;

    .line 266
    .line 267
    const-string v9, "group"

    .line 268
    .line 269
    if-eq v13, v6, :cond_b

    .line 270
    .line 271
    if-eq v13, v7, :cond_8

    .line 272
    .line 273
    goto/16 :goto_7

    .line 274
    .line 275
    :cond_8
    invoke-interface {v12}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v12

    .line 279
    invoke-virtual {v9, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v9

    .line 283
    if-eqz v9, :cond_10

    .line 284
    .line 285
    const/4 v13, 0x1

    .line 286
    add-int/2addr v11, v13

    .line 287
    const/4 v9, 0x0

    .line 288
    :goto_4
    if-ge v9, v11, :cond_a

    .line 289
    .line 290
    iget-boolean v12, v10, Lb1/d$a;->k:Z

    .line 291
    .line 292
    if-eqz v12, :cond_9

    .line 293
    .line 294
    invoke-static {v14}, Ll1/a;->b(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    :cond_9
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 298
    .line 299
    .line 300
    move-result v12

    .line 301
    sub-int/2addr v12, v13

    .line 302
    invoke-virtual {v15, v12}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v12

    .line 306
    check-cast v12, Lb1/d$a$a;

    .line 307
    .line 308
    invoke-static {v13, v15}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v17

    .line 312
    move-object/from16 v13, v17

    .line 313
    .line 314
    check-cast v13, Lb1/d$a$a;

    .line 315
    .line 316
    iget-object v13, v13, Lb1/d$a$a;->j:Ljava/util/ArrayList;

    .line 317
    .line 318
    new-instance v28, Lb1/k;

    .line 319
    .line 320
    iget-object v7, v12, Lb1/d$a$a;->a:Ljava/lang/String;

    .line 321
    .line 322
    iget v6, v12, Lb1/d$a$a;->b:F

    .line 323
    .line 324
    iget v3, v12, Lb1/d$a$a;->c:F

    .line 325
    .line 326
    iget v8, v12, Lb1/d$a$a;->d:F

    .line 327
    .line 328
    iget v2, v12, Lb1/d$a$a;->e:F

    .line 329
    .line 330
    move/from16 v33, v2

    .line 331
    .line 332
    iget v2, v12, Lb1/d$a$a;->f:F

    .line 333
    .line 334
    move/from16 v34, v2

    .line 335
    .line 336
    iget v2, v12, Lb1/d$a$a;->g:F

    .line 337
    .line 338
    move/from16 v35, v2

    .line 339
    .line 340
    iget v2, v12, Lb1/d$a$a;->h:F

    .line 341
    .line 342
    move/from16 v36, v2

    .line 343
    .line 344
    iget-object v2, v12, Lb1/d$a$a;->i:Ljava/util/List;

    .line 345
    .line 346
    iget-object v12, v12, Lb1/d$a$a;->j:Ljava/util/ArrayList;

    .line 347
    .line 348
    move-object/from16 v37, v2

    .line 349
    .line 350
    move/from16 v31, v3

    .line 351
    .line 352
    move/from16 v30, v6

    .line 353
    .line 354
    move-object/from16 v29, v7

    .line 355
    .line 356
    move/from16 v32, v8

    .line 357
    .line 358
    move-object/from16 v38, v12

    .line 359
    .line 360
    invoke-direct/range {v28 .. v38}, Lb1/k;-><init>(Ljava/lang/String;FFFFFFFLjava/util/List;Ljava/util/List;)V

    .line 361
    .line 362
    .line 363
    move-object/from16 v2, v28

    .line 364
    .line 365
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    const/16 v22, 0x1

    .line 369
    .line 370
    add-int/lit8 v9, v9, 0x1

    .line 371
    .line 372
    move-object/from16 v2, p2

    .line 373
    .line 374
    const/4 v3, 0x0

    .line 375
    const/4 v6, 0x2

    .line 376
    const/4 v7, 0x3

    .line 377
    const/4 v8, 0x5

    .line 378
    const/4 v13, 0x1

    .line 379
    goto :goto_4

    .line 380
    :cond_a
    move/from16 v22, v13

    .line 381
    .line 382
    const/4 v8, 0x0

    .line 383
    const/4 v11, 0x0

    .line 384
    const/16 v12, 0xd

    .line 385
    .line 386
    const/4 v13, 0x7

    .line 387
    :goto_5
    const/16 v24, 0x6

    .line 388
    .line 389
    const/16 v25, -0x1

    .line 390
    .line 391
    const/16 v26, 0x9

    .line 392
    .line 393
    goto/16 :goto_1d

    .line 394
    .line 395
    :cond_b
    invoke-interface {v12}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    if-eqz v2, :cond_10

    .line 400
    .line 401
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 402
    .line 403
    .line 404
    move-result v3

    .line 405
    sget-object v37, Lbi/x;->a:Lbi/x;

    .line 406
    .line 407
    iget-object v6, v5, Lc1/a;->c:LJi/d;

    .line 408
    .line 409
    const v7, -0x624e8b7e

    .line 410
    .line 411
    .line 412
    const-string v8, ""

    .line 413
    .line 414
    if-eq v3, v7, :cond_27

    .line 415
    .line 416
    const v7, 0x346425

    .line 417
    .line 418
    .line 419
    const/high16 v13, 0x3f800000    # 1.0f

    .line 420
    .line 421
    if-eq v3, v7, :cond_11

    .line 422
    .line 423
    const v6, 0x5e0f67f

    .line 424
    .line 425
    .line 426
    if-eq v3, v6, :cond_c

    .line 427
    .line 428
    goto/16 :goto_7

    .line 429
    .line 430
    :cond_c
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 431
    .line 432
    .line 433
    move-result v2

    .line 434
    if-nez v2, :cond_d

    .line 435
    .line 436
    goto :goto_7

    .line 437
    :cond_d
    sget-object v2, Lc1/b;->b:[I

    .line 438
    .line 439
    invoke-static {v1, v0, v4, v2}, Lm2/i;->e(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 444
    .line 445
    .line 446
    move-result v3

    .line 447
    invoke-virtual {v5, v3}, Lc1/a;->b(I)V

    .line 448
    .line 449
    .line 450
    const-string v3, "rotation"

    .line 451
    .line 452
    const/4 v6, 0x5

    .line 453
    const/4 v9, 0x0

    .line 454
    invoke-virtual {v5, v2, v3, v6, v9}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 455
    .line 456
    .line 457
    move-result v30

    .line 458
    const/4 v3, 0x1

    .line 459
    invoke-virtual {v2, v3, v9}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 460
    .line 461
    .line 462
    move-result v31

    .line 463
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 464
    .line 465
    .line 466
    move-result v3

    .line 467
    invoke-virtual {v5, v3}, Lc1/a;->b(I)V

    .line 468
    .line 469
    .line 470
    const/4 v6, 0x2

    .line 471
    invoke-virtual {v2, v6, v9}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 472
    .line 473
    .line 474
    move-result v32

    .line 475
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 476
    .line 477
    .line 478
    move-result v3

    .line 479
    invoke-virtual {v5, v3}, Lc1/a;->b(I)V

    .line 480
    .line 481
    .line 482
    const-string v3, "scaleX"

    .line 483
    .line 484
    const/4 v6, 0x3

    .line 485
    invoke-virtual {v5, v2, v3, v6, v13}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 486
    .line 487
    .line 488
    move-result v33

    .line 489
    const-string v3, "scaleY"

    .line 490
    .line 491
    const/4 v6, 0x4

    .line 492
    invoke-virtual {v5, v2, v3, v6, v13}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 493
    .line 494
    .line 495
    move-result v34

    .line 496
    const-string v3, "translateX"

    .line 497
    .line 498
    const/4 v6, 0x6

    .line 499
    invoke-virtual {v5, v2, v3, v6, v9}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 500
    .line 501
    .line 502
    move-result v35

    .line 503
    const-string v3, "translateY"

    .line 504
    .line 505
    const/4 v6, 0x7

    .line 506
    invoke-virtual {v5, v2, v3, v6, v9}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 507
    .line 508
    .line 509
    move-result v36

    .line 510
    const/4 v3, 0x0

    .line 511
    invoke-virtual {v2, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v6

    .line 515
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 516
    .line 517
    .line 518
    move-result v3

    .line 519
    invoke-virtual {v5, v3}, Lc1/a;->b(I)V

    .line 520
    .line 521
    .line 522
    if-nez v6, :cond_e

    .line 523
    .line 524
    move-object/from16 v29, v8

    .line 525
    .line 526
    goto :goto_6

    .line 527
    :cond_e
    move-object/from16 v29, v6

    .line 528
    .line 529
    :goto_6
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 530
    .line 531
    .line 532
    sget v2, Lb1/l;->a:I

    .line 533
    .line 534
    iget-boolean v2, v10, Lb1/d$a;->k:Z

    .line 535
    .line 536
    if-eqz v2, :cond_f

    .line 537
    .line 538
    invoke-static {v14}, Ll1/a;->b(Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    :cond_f
    new-instance v28, Lb1/d$a$a;

    .line 542
    .line 543
    const/16 v38, 0x200

    .line 544
    .line 545
    invoke-direct/range {v28 .. v38}, Lb1/d$a$a;-><init>(Ljava/lang/String;FFFFFFFLjava/util/List;I)V

    .line 546
    .line 547
    .line 548
    move-object/from16 v2, v28

    .line 549
    .line 550
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 551
    .line 552
    .line 553
    :cond_10
    :goto_7
    const/4 v8, 0x0

    .line 554
    const/16 v12, 0xd

    .line 555
    .line 556
    const/4 v13, 0x7

    .line 557
    :goto_8
    const/16 v22, 0x1

    .line 558
    .line 559
    goto/16 :goto_5

    .line 560
    .line 561
    :cond_11
    const-string v3, "path"

    .line 562
    .line 563
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 564
    .line 565
    .line 566
    move-result v2

    .line 567
    if-nez v2, :cond_12

    .line 568
    .line 569
    goto :goto_7

    .line 570
    :cond_12
    sget-object v2, Lc1/b;->c:[I

    .line 571
    .line 572
    invoke-static {v1, v0, v4, v2}, Lm2/i;->e(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 573
    .line 574
    .line 575
    move-result-object v2

    .line 576
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 577
    .line 578
    .line 579
    move-result v3

    .line 580
    invoke-virtual {v5, v3}, Lc1/a;->b(I)V

    .line 581
    .line 582
    .line 583
    const-string v3, "http://schemas.android.com/apk/res/android"

    .line 584
    .line 585
    const-string v7, "pathData"

    .line 586
    .line 587
    invoke-interface {v12, v3, v7}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    move-result-object v3

    .line 591
    if-eqz v3, :cond_26

    .line 592
    .line 593
    const/4 v3, 0x0

    .line 594
    invoke-virtual {v2, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v7

    .line 598
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 599
    .line 600
    .line 601
    move-result v3

    .line 602
    invoke-virtual {v5, v3}, Lc1/a;->b(I)V

    .line 603
    .line 604
    .line 605
    if-nez v7, :cond_13

    .line 606
    .line 607
    move-object/from16 v39, v8

    .line 608
    .line 609
    :goto_9
    const/4 v3, 0x2

    .line 610
    goto :goto_a

    .line 611
    :cond_13
    move-object/from16 v39, v7

    .line 612
    .line 613
    goto :goto_9

    .line 614
    :goto_a
    invoke-virtual {v2, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v7

    .line 618
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 619
    .line 620
    .line 621
    move-result v3

    .line 622
    invoke-virtual {v5, v3}, Lc1/a;->b(I)V

    .line 623
    .line 624
    .line 625
    if-nez v7, :cond_14

    .line 626
    .line 627
    sget v3, Lb1/l;->a:I

    .line 628
    .line 629
    :goto_b
    move-object/from16 v40, v37

    .line 630
    .line 631
    goto :goto_c

    .line 632
    :cond_14
    invoke-static {v6, v7}, LJi/d;->d(LJi/d;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 633
    .line 634
    .line 635
    move-result-object v37

    .line 636
    goto :goto_b

    .line 637
    :goto_c
    const-string v3, "fillColor"

    .line 638
    .line 639
    const/4 v6, 0x1

    .line 640
    invoke-static {v2, v12, v0, v3, v6}, Lm2/i;->c(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;Ljava/lang/String;I)Lm2/d;

    .line 641
    .line 642
    .line 643
    move-result-object v3

    .line 644
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 645
    .line 646
    .line 647
    move-result v6

    .line 648
    invoke-virtual {v5, v6}, Lc1/a;->b(I)V

    .line 649
    .line 650
    .line 651
    const-string v6, "fillAlpha"

    .line 652
    .line 653
    const/16 v7, 0xc

    .line 654
    .line 655
    invoke-virtual {v5, v2, v6, v7, v13}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 656
    .line 657
    .line 658
    move-result v43

    .line 659
    const-string v6, "strokeLineCap"

    .line 660
    .line 661
    invoke-static {v12, v6}, Lm2/i;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 662
    .line 663
    .line 664
    move-result v6

    .line 665
    if-nez v6, :cond_15

    .line 666
    .line 667
    const/4 v6, -0x1

    .line 668
    const/16 v9, 0x8

    .line 669
    .line 670
    goto :goto_d

    .line 671
    :cond_15
    const/4 v6, -0x1

    .line 672
    const/16 v9, 0x8

    .line 673
    .line 674
    invoke-virtual {v2, v9, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 675
    .line 676
    .line 677
    move-result v8

    .line 678
    move v6, v8

    .line 679
    :goto_d
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 680
    .line 681
    .line 682
    move-result v8

    .line 683
    invoke-virtual {v5, v8}, Lc1/a;->b(I)V

    .line 684
    .line 685
    .line 686
    if-eqz v6, :cond_16

    .line 687
    .line 688
    const/4 v8, 0x1

    .line 689
    if-eq v6, v8, :cond_18

    .line 690
    .line 691
    const/4 v8, 0x2

    .line 692
    if-eq v6, v8, :cond_17

    .line 693
    .line 694
    :cond_16
    const/16 v47, 0x0

    .line 695
    .line 696
    goto :goto_e

    .line 697
    :cond_17
    const/16 v47, 0x2

    .line 698
    .line 699
    goto :goto_e

    .line 700
    :cond_18
    const/16 v47, 0x1

    .line 701
    .line 702
    :goto_e
    const-string v6, "strokeLineJoin"

    .line 703
    .line 704
    invoke-static {v12, v6}, Lm2/i;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 705
    .line 706
    .line 707
    move-result v6

    .line 708
    if-nez v6, :cond_19

    .line 709
    .line 710
    const/4 v6, -0x1

    .line 711
    const/16 v8, 0x9

    .line 712
    .line 713
    goto :goto_f

    .line 714
    :cond_19
    const/4 v6, -0x1

    .line 715
    const/16 v8, 0x9

    .line 716
    .line 717
    invoke-virtual {v2, v8, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 718
    .line 719
    .line 720
    move-result v23

    .line 721
    move/from16 v6, v23

    .line 722
    .line 723
    :goto_f
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 724
    .line 725
    .line 726
    move-result v7

    .line 727
    invoke-virtual {v5, v7}, Lc1/a;->b(I)V

    .line 728
    .line 729
    .line 730
    if-eqz v6, :cond_1c

    .line 731
    .line 732
    const/4 v7, 0x1

    .line 733
    if-eq v6, v7, :cond_1b

    .line 734
    .line 735
    const/4 v7, 0x2

    .line 736
    if-eq v6, v7, :cond_1a

    .line 737
    .line 738
    :goto_10
    const/16 v48, 0x0

    .line 739
    .line 740
    goto :goto_11

    .line 741
    :cond_1a
    move/from16 v48, v7

    .line 742
    .line 743
    goto :goto_11

    .line 744
    :cond_1b
    const/4 v7, 0x2

    .line 745
    const/16 v48, 0x1

    .line 746
    .line 747
    goto :goto_11

    .line 748
    :cond_1c
    const/4 v7, 0x2

    .line 749
    goto :goto_10

    .line 750
    :goto_11
    const/16 v6, 0xa

    .line 751
    .line 752
    const/high16 v7, 0x40800000    # 4.0f

    .line 753
    .line 754
    const-string v8, "strokeMiterLimit"

    .line 755
    .line 756
    invoke-virtual {v5, v2, v8, v6, v7}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 757
    .line 758
    .line 759
    move-result v49

    .line 760
    const-string v6, "strokeColor"

    .line 761
    .line 762
    const/4 v7, 0x3

    .line 763
    invoke-static {v2, v12, v0, v6, v7}, Lm2/i;->c(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;Ljava/lang/String;I)Lm2/d;

    .line 764
    .line 765
    .line 766
    move-result-object v6

    .line 767
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 768
    .line 769
    .line 770
    move-result v8

    .line 771
    invoke-virtual {v5, v8}, Lc1/a;->b(I)V

    .line 772
    .line 773
    .line 774
    const-string v8, "strokeAlpha"

    .line 775
    .line 776
    const/16 v7, 0xb

    .line 777
    .line 778
    invoke-virtual {v5, v2, v8, v7, v13}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 779
    .line 780
    .line 781
    move-result v45

    .line 782
    const-string v7, "strokeWidth"

    .line 783
    .line 784
    const/4 v8, 0x4

    .line 785
    invoke-virtual {v5, v2, v7, v8, v13}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 786
    .line 787
    .line 788
    move-result v46

    .line 789
    const-string v7, "trimPathEnd"

    .line 790
    .line 791
    const/4 v8, 0x6

    .line 792
    invoke-virtual {v5, v2, v7, v8, v13}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 793
    .line 794
    .line 795
    move-result v51

    .line 796
    const-string v7, "trimPathOffset"

    .line 797
    .line 798
    const/4 v8, 0x0

    .line 799
    const/4 v13, 0x7

    .line 800
    invoke-virtual {v5, v2, v7, v13, v8}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 801
    .line 802
    .line 803
    move-result v52

    .line 804
    const-string v7, "trimPathStart"

    .line 805
    .line 806
    const/4 v9, 0x5

    .line 807
    invoke-virtual {v5, v2, v7, v9, v8}, Lc1/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    .line 808
    .line 809
    .line 810
    move-result v50

    .line 811
    const-string v7, "fillType"

    .line 812
    .line 813
    invoke-static {v12, v7}, Lm2/i;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 814
    .line 815
    .line 816
    move-result v7

    .line 817
    if-nez v7, :cond_1d

    .line 818
    .line 819
    const/16 v12, 0xd

    .line 820
    .line 821
    const/16 v16, 0x0

    .line 822
    .line 823
    goto :goto_12

    .line 824
    :cond_1d
    const/4 v7, 0x0

    .line 825
    const/16 v12, 0xd

    .line 826
    .line 827
    invoke-virtual {v2, v12, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 828
    .line 829
    .line 830
    move-result v16

    .line 831
    :goto_12
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 832
    .line 833
    .line 834
    move-result v7

    .line 835
    invoke-virtual {v5, v7}, Lc1/a;->b(I)V

    .line 836
    .line 837
    .line 838
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 839
    .line 840
    .line 841
    iget-object v7, v3, Lm2/d;->a:Landroid/graphics/Shader;

    .line 842
    .line 843
    if-eqz v7, :cond_1e

    .line 844
    .line 845
    goto :goto_13

    .line 846
    :cond_1e
    iget v2, v3, Lm2/d;->c:I

    .line 847
    .line 848
    if-eqz v2, :cond_20

    .line 849
    .line 850
    :goto_13
    if-eqz v7, :cond_1f

    .line 851
    .line 852
    new-instance v2, LV0/w;

    .line 853
    .line 854
    invoke-direct {v2, v7}, LV0/w;-><init>(Landroid/graphics/Shader;)V

    .line 855
    .line 856
    .line 857
    :goto_14
    move-object/from16 v42, v2

    .line 858
    .line 859
    goto :goto_15

    .line 860
    :cond_1f
    new-instance v2, LV0/i0;

    .line 861
    .line 862
    iget v3, v3, Lm2/d;->c:I

    .line 863
    .line 864
    invoke-static {v3}, LF3/m;->c(I)J

    .line 865
    .line 866
    .line 867
    move-result-wide v8

    .line 868
    invoke-direct {v2, v8, v9}, LV0/i0;-><init>(J)V

    .line 869
    .line 870
    .line 871
    goto :goto_14

    .line 872
    :cond_20
    const/16 v42, 0x0

    .line 873
    .line 874
    :goto_15
    iget-object v2, v6, Lm2/d;->a:Landroid/graphics/Shader;

    .line 875
    .line 876
    if-eqz v2, :cond_21

    .line 877
    .line 878
    goto :goto_16

    .line 879
    :cond_21
    iget v3, v6, Lm2/d;->c:I

    .line 880
    .line 881
    if-eqz v3, :cond_23

    .line 882
    .line 883
    :goto_16
    if-eqz v2, :cond_22

    .line 884
    .line 885
    new-instance v3, LV0/w;

    .line 886
    .line 887
    invoke-direct {v3, v2}, LV0/w;-><init>(Landroid/graphics/Shader;)V

    .line 888
    .line 889
    .line 890
    move-object/from16 v44, v3

    .line 891
    .line 892
    goto :goto_17

    .line 893
    :cond_22
    new-instance v2, LV0/i0;

    .line 894
    .line 895
    iget v3, v6, Lm2/d;->c:I

    .line 896
    .line 897
    invoke-static {v3}, LF3/m;->c(I)J

    .line 898
    .line 899
    .line 900
    move-result-wide v8

    .line 901
    invoke-direct {v2, v8, v9}, LV0/i0;-><init>(J)V

    .line 902
    .line 903
    .line 904
    move-object/from16 v44, v2

    .line 905
    .line 906
    goto :goto_17

    .line 907
    :cond_23
    const/16 v44, 0x0

    .line 908
    .line 909
    :goto_17
    if-nez v16, :cond_24

    .line 910
    .line 911
    const/16 v41, 0x0

    .line 912
    .line 913
    goto :goto_18

    .line 914
    :cond_24
    const/16 v41, 0x1

    .line 915
    .line 916
    :goto_18
    iget-boolean v2, v10, Lb1/d$a;->k:Z

    .line 917
    .line 918
    if-eqz v2, :cond_25

    .line 919
    .line 920
    invoke-static {v14}, Ll1/a;->b(Ljava/lang/String;)V

    .line 921
    .line 922
    .line 923
    :cond_25
    const/4 v3, 0x1

    .line 924
    invoke-static {v3, v15}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 925
    .line 926
    .line 927
    move-result-object v2

    .line 928
    check-cast v2, Lb1/d$a$a;

    .line 929
    .line 930
    iget-object v2, v2, Lb1/d$a$a;->j:Ljava/util/ArrayList;

    .line 931
    .line 932
    new-instance v38, Lb1/p;

    .line 933
    .line 934
    invoke-direct/range {v38 .. v52}, Lb1/p;-><init>(Ljava/lang/String;Ljava/util/List;ILV0/v;FLV0/v;FFIIFFFF)V

    .line 935
    .line 936
    .line 937
    move-object/from16 v3, v38

    .line 938
    .line 939
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 940
    .line 941
    .line 942
    const/4 v8, 0x0

    .line 943
    goto/16 :goto_8

    .line 944
    .line 945
    :cond_26
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 946
    .line 947
    const-string v1, "No path data available"

    .line 948
    .line 949
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 950
    .line 951
    .line 952
    throw v0

    .line 953
    :cond_27
    move-object v3, v8

    .line 954
    const/16 v12, 0xd

    .line 955
    .line 956
    const/4 v13, 0x7

    .line 957
    const/16 v24, 0x6

    .line 958
    .line 959
    const/16 v25, -0x1

    .line 960
    .line 961
    const/16 v26, 0x9

    .line 962
    .line 963
    const-string v8, "clip-path"

    .line 964
    .line 965
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 966
    .line 967
    .line 968
    move-result v2

    .line 969
    if-nez v2, :cond_28

    .line 970
    .line 971
    const/4 v8, 0x0

    .line 972
    const/16 v22, 0x1

    .line 973
    .line 974
    goto :goto_1d

    .line 975
    :cond_28
    sget-object v2, Lc1/b;->d:[I

    .line 976
    .line 977
    invoke-static {v1, v0, v4, v2}, Lm2/i;->e(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 978
    .line 979
    .line 980
    move-result-object v2

    .line 981
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 982
    .line 983
    .line 984
    move-result v8

    .line 985
    invoke-virtual {v5, v8}, Lc1/a;->b(I)V

    .line 986
    .line 987
    .line 988
    const/4 v8, 0x0

    .line 989
    invoke-virtual {v2, v8}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 990
    .line 991
    .line 992
    move-result-object v9

    .line 993
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 994
    .line 995
    .line 996
    move-result v7

    .line 997
    invoke-virtual {v5, v7}, Lc1/a;->b(I)V

    .line 998
    .line 999
    .line 1000
    if-nez v9, :cond_29

    .line 1001
    .line 1002
    move-object/from16 v39, v3

    .line 1003
    .line 1004
    :goto_19
    const/4 v3, 0x1

    .line 1005
    goto :goto_1a

    .line 1006
    :cond_29
    move-object/from16 v39, v9

    .line 1007
    .line 1008
    goto :goto_19

    .line 1009
    :goto_1a
    invoke-virtual {v2, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v7

    .line 1013
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    .line 1014
    .line 1015
    .line 1016
    move-result v3

    .line 1017
    invoke-virtual {v5, v3}, Lc1/a;->b(I)V

    .line 1018
    .line 1019
    .line 1020
    if-nez v7, :cond_2a

    .line 1021
    .line 1022
    sget v3, Lb1/l;->a:I

    .line 1023
    .line 1024
    :goto_1b
    move-object/from16 v47, v37

    .line 1025
    .line 1026
    goto :goto_1c

    .line 1027
    :cond_2a
    invoke-static {v6, v7}, LJi/d;->d(LJi/d;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v37

    .line 1031
    goto :goto_1b

    .line 1032
    :goto_1c
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 1033
    .line 1034
    .line 1035
    iget-boolean v2, v10, Lb1/d$a;->k:Z

    .line 1036
    .line 1037
    if-eqz v2, :cond_2b

    .line 1038
    .line 1039
    invoke-static {v14}, Ll1/a;->b(Ljava/lang/String;)V

    .line 1040
    .line 1041
    .line 1042
    :cond_2b
    new-instance v38, Lb1/d$a$a;

    .line 1043
    .line 1044
    const/16 v48, 0x200

    .line 1045
    .line 1046
    const/16 v40, 0x0

    .line 1047
    .line 1048
    const/16 v41, 0x0

    .line 1049
    .line 1050
    const/16 v42, 0x0

    .line 1051
    .line 1052
    const/high16 v43, 0x3f800000    # 1.0f

    .line 1053
    .line 1054
    const/high16 v44, 0x3f800000    # 1.0f

    .line 1055
    .line 1056
    const/16 v45, 0x0

    .line 1057
    .line 1058
    const/16 v46, 0x0

    .line 1059
    .line 1060
    invoke-direct/range {v38 .. v48}, Lb1/d$a$a;-><init>(Ljava/lang/String;FFFFFFFLjava/util/List;I)V

    .line 1061
    .line 1062
    .line 1063
    move-object/from16 v2, v38

    .line 1064
    .line 1065
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1066
    .line 1067
    .line 1068
    const/16 v22, 0x1

    .line 1069
    .line 1070
    add-int/lit8 v11, v11, 0x1

    .line 1071
    .line 1072
    :goto_1d
    invoke-interface/range {p2 .. p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 1073
    .line 1074
    .line 1075
    move-object/from16 v2, p2

    .line 1076
    .line 1077
    move v9, v13

    .line 1078
    const/4 v3, 0x0

    .line 1079
    const/4 v6, 0x2

    .line 1080
    const/4 v7, 0x3

    .line 1081
    const/4 v8, 0x5

    .line 1082
    goto/16 :goto_3

    .line 1083
    .line 1084
    :cond_2c
    :goto_1e
    iget v0, v5, Lc1/a;->b:I

    .line 1085
    .line 1086
    or-int v0, p3, v0

    .line 1087
    .line 1088
    new-instance v1, Lu1/b$a;

    .line 1089
    .line 1090
    invoke-virtual {v10}, Lb1/d$a;->b()Lb1/d;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v2

    .line 1094
    invoke-direct {v1, v2, v0}, Lu1/b$a;-><init>(Lb1/d;I)V

    .line 1095
    .line 1096
    .line 1097
    return-object v1

    .line 1098
    :cond_2d
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 1099
    .line 1100
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1101
    .line 1102
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 1103
    .line 1104
    .line 1105
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->getPositionDescription()Ljava/lang/String;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v2

    .line 1109
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1110
    .line 1111
    .line 1112
    const-string v2, "<VectorGraphic> tag requires viewportHeight > 0"

    .line 1113
    .line 1114
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1115
    .line 1116
    .line 1117
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v1

    .line 1121
    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 1122
    .line 1123
    .line 1124
    throw v0

    .line 1125
    :cond_2e
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 1126
    .line 1127
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1128
    .line 1129
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 1130
    .line 1131
    .line 1132
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->getPositionDescription()Ljava/lang/String;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v2

    .line 1136
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1137
    .line 1138
    .line 1139
    const-string v2, "<VectorGraphic> tag requires viewportWidth > 0"

    .line 1140
    .line 1141
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1142
    .line 1143
    .line 1144
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v1

    .line 1148
    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 1149
    .line 1150
    .line 1151
    throw v0

    .line 1152
    nop

    .line 1153
    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final b(ILz0/n;I)Lb1/d;
    .locals 6

    .line 1
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 10
    .line 11
    invoke-interface {p1, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Landroid/content/res/Resources;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    and-int/lit8 v3, p2, 0x70

    .line 26
    .line 27
    xor-int/lit8 v3, v3, 0x30

    .line 28
    .line 29
    const/4 v4, 0x1

    .line 30
    const/16 v5, 0x20

    .line 31
    .line 32
    if-le v3, v5, :cond_0

    .line 33
    .line 34
    invoke-interface {p1, p0}, Lz0/n;->e(I)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    :cond_0
    and-int/lit8 p2, p2, 0x30

    .line 41
    .line 42
    if-ne p2, v5, :cond_2

    .line 43
    .line 44
    :cond_1
    move p2, v4

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/4 p2, 0x0

    .line 47
    :goto_0
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    or-int/2addr p2, v3

    .line 52
    invoke-interface {p1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    or-int/2addr p2, v3

    .line 57
    invoke-interface {p1, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    or-int/2addr p2, v2

    .line 62
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    if-nez p2, :cond_3

    .line 67
    .line 68
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 69
    .line 70
    if-ne v2, p2, :cond_5

    .line 71
    .line 72
    :cond_3
    new-instance p2, Landroid/util/TypedValue;

    .line 73
    .line 74
    invoke-direct {p2}, Landroid/util/TypedValue;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, p0, p2, v4}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, p0}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    :goto_1
    const/4 v3, 0x2

    .line 89
    if-eq v2, v3, :cond_4

    .line 90
    .line 91
    if-eq v2, v4, :cond_4

    .line 92
    .line 93
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    goto :goto_1

    .line 98
    :cond_4
    if-ne v2, v3, :cond_6

    .line 99
    .line 100
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    iget p2, p2, Landroid/util/TypedValue;->changingConfigurations:I

    .line 103
    .line 104
    invoke-static {v0, v1, p0, p2}, Lu1/f;->a(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Lu1/b$a;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    iget-object v2, p0, Lu1/b$a;->a:Lb1/d;

    .line 109
    .line 110
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    :cond_5
    check-cast v2, Lb1/d;

    .line 114
    .line 115
    return-object v2

    .line 116
    :cond_6
    new-instance p0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 117
    .line 118
    const-string p1, "No start tag found"

    .line 119
    .line 120
    invoke-direct {p0, p1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw p0
.end method
