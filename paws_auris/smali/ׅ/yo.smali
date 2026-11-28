.class public final Lׅ/yo;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public X:I

.field public А:I

.field public final В:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public Х:I

.field public х:I


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/yo;->В:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В(Lׅ/hp;Lׅ/fg;)V
    .locals 21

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
    iget-object v3, v1, Lׅ/hp;->с:Lׅ/uo;

    .line 8
    .line 9
    iget-object v4, v1, Lׅ/hp;->С:Lׅ/uo;

    .line 10
    .line 11
    iget-object v5, v1, Lׅ/hp;->X:[I

    .line 12
    .line 13
    iget v6, v1, Lׅ/hp;->D:I

    .line 14
    .line 15
    const/16 v7, 0x8

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    if-ne v6, v7, :cond_0

    .line 19
    .line 20
    iput v8, v2, Lׅ/fg;->х:I

    .line 21
    .line 22
    iput v8, v2, Lׅ/fg;->Х:I

    .line 23
    .line 24
    iput v8, v2, Lׅ/fg;->X:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget v6, v2, Lׅ/fg;->В:I

    .line 28
    .line 29
    iget v7, v2, Lׅ/fg;->B:I

    .line 30
    .line 31
    iget v9, v2, Lׅ/fg;->А:I

    .line 32
    .line 33
    iget v10, v2, Lׅ/fg;->A:I

    .line 34
    .line 35
    iget v11, v0, Lׅ/yo;->B:I

    .line 36
    .line 37
    iget v12, v0, Lׅ/yo;->А:I

    .line 38
    .line 39
    add-int/2addr v11, v12

    .line 40
    iget v12, v0, Lׅ/yo;->A:I

    .line 41
    .line 42
    iget-object v13, v1, Lׅ/hp;->z:Landroid/view/View;

    .line 43
    .line 44
    invoke-static {v6}, Lׅ/fw1;->с(I)I

    .line 45
    .line 46
    .line 47
    move-result v14

    .line 48
    const/4 v15, 0x1

    .line 49
    const/16 v16, 0x0

    .line 50
    .line 51
    const/4 v8, 0x2

    .line 52
    if-eqz v14, :cond_b

    .line 53
    .line 54
    if-eq v14, v15, :cond_a

    .line 55
    .line 56
    if-eq v14, v8, :cond_4

    .line 57
    .line 58
    const/4 v9, 0x3

    .line 59
    if-eq v14, v9, :cond_1

    .line 60
    .line 61
    const/4 v8, 0x0

    .line 62
    const/4 v9, 0x0

    .line 63
    const/16 v19, 0x2

    .line 64
    .line 65
    goto/16 :goto_8

    .line 66
    .line 67
    :cond_1
    iget v9, v0, Lׅ/yo;->Х:I

    .line 68
    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    iget v14, v4, Lׅ/uo;->х:I

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    const/4 v14, 0x0

    .line 75
    :goto_0
    if-eqz v3, :cond_3

    .line 76
    .line 77
    const/16 v19, 0x2

    .line 78
    .line 79
    iget v8, v3, Lׅ/uo;->х:I

    .line 80
    .line 81
    add-int/2addr v14, v8

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    const/16 v19, 0x2

    .line 84
    .line 85
    :goto_1
    add-int/2addr v12, v14

    .line 86
    const/4 v8, -0x1

    .line 87
    invoke-static {v9, v12, v8}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 88
    .line 89
    .line 90
    move-result v9

    .line 91
    aput v8, v5, v19

    .line 92
    .line 93
    :goto_2
    const/4 v8, 0x0

    .line 94
    goto :goto_8

    .line 95
    :cond_4
    const/16 v19, 0x2

    .line 96
    .line 97
    iget v8, v0, Lׅ/yo;->Х:I

    .line 98
    .line 99
    const/4 v9, -0x2

    .line 100
    invoke-static {v8, v12, v9}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    iget v9, v1, Lׅ/hp;->у:I

    .line 105
    .line 106
    if-ne v9, v15, :cond_5

    .line 107
    .line 108
    const/4 v9, 0x1

    .line 109
    goto :goto_3

    .line 110
    :cond_5
    const/4 v9, 0x0

    .line 111
    :goto_3
    aput v16, v5, v19

    .line 112
    .line 113
    iget-boolean v12, v2, Lׅ/fg;->у:Z

    .line 114
    .line 115
    if-eqz v12, :cond_8

    .line 116
    .line 117
    if-eqz v9, :cond_7

    .line 118
    .line 119
    const/16 v18, 0x3

    .line 120
    .line 121
    aget v12, v5, v18

    .line 122
    .line 123
    if-eqz v12, :cond_7

    .line 124
    .line 125
    aget v12, v5, v16

    .line 126
    .line 127
    invoke-virtual {v1}, Lׅ/hp;->у()I

    .line 128
    .line 129
    .line 130
    move-result v14

    .line 131
    if-ne v12, v14, :cond_6

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_6
    const/4 v12, 0x1

    .line 135
    goto :goto_5

    .line 136
    :cond_7
    :goto_4
    const/4 v12, 0x0

    .line 137
    :goto_5
    if-eqz v9, :cond_9

    .line 138
    .line 139
    if-eqz v12, :cond_8

    .line 140
    .line 141
    goto :goto_6

    .line 142
    :cond_8
    const/high16 v14, 0x40000000    # 2.0f

    .line 143
    .line 144
    goto :goto_7

    .line 145
    :cond_9
    :goto_6
    invoke-virtual {v1}, Lׅ/hp;->у()I

    .line 146
    .line 147
    .line 148
    move-result v8

    .line 149
    const/high16 v14, 0x40000000    # 2.0f

    .line 150
    .line 151
    invoke-static {v8, v14}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 152
    .line 153
    .line 154
    move-result v9

    .line 155
    goto :goto_2

    .line 156
    :goto_7
    move v9, v8

    .line 157
    const/4 v8, 0x1

    .line 158
    goto :goto_8

    .line 159
    :cond_a
    const/high16 v14, 0x40000000    # 2.0f

    .line 160
    .line 161
    const/16 v19, 0x2

    .line 162
    .line 163
    iget v8, v0, Lׅ/yo;->Х:I

    .line 164
    .line 165
    const/4 v9, -0x2

    .line 166
    invoke-static {v8, v12, v9}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 167
    .line 168
    .line 169
    move-result v8

    .line 170
    aput v9, v5, v19

    .line 171
    .line 172
    goto :goto_7

    .line 173
    :cond_b
    const/high16 v14, 0x40000000    # 2.0f

    .line 174
    .line 175
    const/16 v19, 0x2

    .line 176
    .line 177
    invoke-static {v9, v14}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 178
    .line 179
    .line 180
    move-result v8

    .line 181
    aput v9, v5, v19

    .line 182
    .line 183
    move v9, v8

    .line 184
    goto :goto_2

    .line 185
    :goto_8
    invoke-static {v7}, Lׅ/fw1;->с(I)I

    .line 186
    .line 187
    .line 188
    move-result v12

    .line 189
    if-eqz v12, :cond_16

    .line 190
    .line 191
    if-eq v12, v15, :cond_15

    .line 192
    .line 193
    const/4 v10, 0x2

    .line 194
    if-eq v12, v10, :cond_f

    .line 195
    .line 196
    const/4 v10, 0x3

    .line 197
    if-eq v12, v10, :cond_c

    .line 198
    .line 199
    const/4 v3, 0x0

    .line 200
    const/4 v4, 0x0

    .line 201
    :goto_9
    const/4 v11, 0x3

    .line 202
    goto/16 :goto_11

    .line 203
    .line 204
    :cond_c
    iget v10, v0, Lׅ/yo;->X:I

    .line 205
    .line 206
    if-eqz v4, :cond_d

    .line 207
    .line 208
    iget-object v4, v1, Lׅ/hp;->c:Lׅ/uo;

    .line 209
    .line 210
    iget v4, v4, Lׅ/uo;->х:I

    .line 211
    .line 212
    goto :goto_a

    .line 213
    :cond_d
    const/4 v4, 0x0

    .line 214
    :goto_a
    if-eqz v3, :cond_e

    .line 215
    .line 216
    iget-object v3, v1, Lׅ/hp;->a:Lׅ/uo;

    .line 217
    .line 218
    iget v3, v3, Lׅ/uo;->х:I

    .line 219
    .line 220
    add-int/2addr v4, v3

    .line 221
    :cond_e
    add-int/2addr v11, v4

    .line 222
    const/4 v3, -0x1

    .line 223
    invoke-static {v10, v11, v3}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    const/16 v18, 0x3

    .line 228
    .line 229
    aput v3, v5, v18

    .line 230
    .line 231
    :goto_b
    const/4 v3, 0x0

    .line 232
    goto :goto_9

    .line 233
    :cond_f
    const/16 v18, 0x3

    .line 234
    .line 235
    iget v3, v0, Lׅ/yo;->X:I

    .line 236
    .line 237
    const/4 v4, -0x2

    .line 238
    invoke-static {v3, v11, v4}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    iget v3, v1, Lׅ/hp;->К:I

    .line 243
    .line 244
    if-ne v3, v15, :cond_10

    .line 245
    .line 246
    const/4 v3, 0x1

    .line 247
    goto :goto_c

    .line 248
    :cond_10
    const/4 v3, 0x0

    .line 249
    :goto_c
    aput v16, v5, v18

    .line 250
    .line 251
    iget-boolean v10, v2, Lׅ/fg;->у:Z

    .line 252
    .line 253
    if-eqz v10, :cond_13

    .line 254
    .line 255
    if-eqz v3, :cond_12

    .line 256
    .line 257
    const/16 v19, 0x2

    .line 258
    .line 259
    aget v10, v5, v19

    .line 260
    .line 261
    if-eqz v10, :cond_12

    .line 262
    .line 263
    aget v10, v5, v15

    .line 264
    .line 265
    invoke-virtual {v1}, Lׅ/hp;->X()I

    .line 266
    .line 267
    .line 268
    move-result v11

    .line 269
    if-ne v10, v11, :cond_11

    .line 270
    .line 271
    goto :goto_d

    .line 272
    :cond_11
    const/4 v10, 0x1

    .line 273
    goto :goto_e

    .line 274
    :cond_12
    :goto_d
    const/4 v10, 0x0

    .line 275
    :goto_e
    if-eqz v3, :cond_14

    .line 276
    .line 277
    if-eqz v10, :cond_13

    .line 278
    .line 279
    goto :goto_f

    .line 280
    :cond_13
    const/high16 v14, 0x40000000    # 2.0f

    .line 281
    .line 282
    goto :goto_10

    .line 283
    :cond_14
    :goto_f
    invoke-virtual {v1}, Lׅ/hp;->X()I

    .line 284
    .line 285
    .line 286
    move-result v3

    .line 287
    const/high16 v14, 0x40000000    # 2.0f

    .line 288
    .line 289
    invoke-static {v3, v14}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    goto :goto_b

    .line 294
    :goto_10
    const/4 v3, 0x1

    .line 295
    goto :goto_9

    .line 296
    :cond_15
    const/high16 v14, 0x40000000    # 2.0f

    .line 297
    .line 298
    iget v3, v0, Lׅ/yo;->X:I

    .line 299
    .line 300
    const/4 v4, -0x2

    .line 301
    invoke-static {v3, v11, v4}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 302
    .line 303
    .line 304
    move-result v3

    .line 305
    const/4 v11, 0x3

    .line 306
    aput v4, v5, v11

    .line 307
    .line 308
    move v4, v3

    .line 309
    const/4 v3, 0x1

    .line 310
    goto :goto_11

    .line 311
    :cond_16
    const/4 v11, 0x3

    .line 312
    const/high16 v14, 0x40000000    # 2.0f

    .line 313
    .line 314
    invoke-static {v10, v14}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 315
    .line 316
    .line 317
    move-result v4

    .line 318
    aput v10, v5, v11

    .line 319
    .line 320
    const/4 v3, 0x0

    .line 321
    :goto_11
    if-ne v6, v11, :cond_17

    .line 322
    .line 323
    const/4 v10, 0x1

    .line 324
    goto :goto_12

    .line 325
    :cond_17
    const/4 v10, 0x0

    .line 326
    :goto_12
    if-ne v7, v11, :cond_18

    .line 327
    .line 328
    const/4 v11, 0x1

    .line 329
    goto :goto_13

    .line 330
    :cond_18
    const/4 v11, 0x0

    .line 331
    :goto_13
    const/4 v12, 0x4

    .line 332
    if-eq v7, v12, :cond_1a

    .line 333
    .line 334
    if-ne v7, v15, :cond_19

    .line 335
    .line 336
    goto :goto_14

    .line 337
    :cond_19
    const/4 v7, 0x0

    .line 338
    goto :goto_15

    .line 339
    :cond_1a
    :goto_14
    const/4 v7, 0x1

    .line 340
    :goto_15
    if-eq v6, v12, :cond_1c

    .line 341
    .line 342
    if-ne v6, v15, :cond_1b

    .line 343
    .line 344
    goto :goto_16

    .line 345
    :cond_1b
    const/4 v6, 0x0

    .line 346
    goto :goto_17

    .line 347
    :cond_1c
    :goto_16
    const/4 v6, 0x1

    .line 348
    :goto_17
    const/4 v12, 0x0

    .line 349
    if-eqz v10, :cond_1d

    .line 350
    .line 351
    iget v14, v1, Lׅ/hp;->m:F

    .line 352
    .line 353
    cmpl-float v14, v14, v12

    .line 354
    .line 355
    if-lez v14, :cond_1d

    .line 356
    .line 357
    const/4 v14, 0x1

    .line 358
    goto :goto_18

    .line 359
    :cond_1d
    const/4 v14, 0x0

    .line 360
    :goto_18
    if-eqz v11, :cond_1e

    .line 361
    .line 362
    const/16 v17, 0x0

    .line 363
    .line 364
    iget v12, v1, Lׅ/hp;->m:F

    .line 365
    .line 366
    cmpl-float v12, v12, v17

    .line 367
    .line 368
    if-lez v12, :cond_1e

    .line 369
    .line 370
    const/4 v12, 0x1

    .line 371
    goto :goto_19

    .line 372
    :cond_1e
    const/4 v12, 0x0

    .line 373
    :goto_19
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 374
    .line 375
    .line 376
    move-result-object v17

    .line 377
    const/16 v20, 0x1

    .line 378
    .line 379
    move-object/from16 v15, v17

    .line 380
    .line 381
    check-cast v15, Lׅ/xo;

    .line 382
    .line 383
    iget-boolean v0, v2, Lׅ/fg;->у:Z

    .line 384
    .line 385
    if-nez v0, :cond_20

    .line 386
    .line 387
    if-eqz v10, :cond_20

    .line 388
    .line 389
    iget v0, v1, Lׅ/hp;->у:I

    .line 390
    .line 391
    if-nez v0, :cond_20

    .line 392
    .line 393
    if-eqz v11, :cond_20

    .line 394
    .line 395
    iget v0, v1, Lׅ/hp;->К:I

    .line 396
    .line 397
    if-eqz v0, :cond_1f

    .line 398
    .line 399
    goto :goto_1a

    .line 400
    :cond_1f
    const/4 v3, 0x0

    .line 401
    const/4 v5, 0x0

    .line 402
    const/4 v8, -0x1

    .line 403
    const/4 v11, 0x0

    .line 404
    goto/16 :goto_22

    .line 405
    .line 406
    :cond_20
    :goto_1a
    invoke-virtual {v13, v9, v4}, Landroid/view/View;->measure(II)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 410
    .line 411
    .line 412
    move-result v0

    .line 413
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 414
    .line 415
    .line 416
    move-result v10

    .line 417
    invoke-virtual {v13}, Landroid/view/View;->getBaseline()I

    .line 418
    .line 419
    .line 420
    move-result v11

    .line 421
    if-eqz v8, :cond_21

    .line 422
    .line 423
    aput v0, v5, v16

    .line 424
    .line 425
    const/16 v19, 0x2

    .line 426
    .line 427
    aput v10, v5, v19

    .line 428
    .line 429
    goto :goto_1b

    .line 430
    :cond_21
    const/16 v19, 0x2

    .line 431
    .line 432
    aput v16, v5, v16

    .line 433
    .line 434
    aput v16, v5, v19

    .line 435
    .line 436
    :goto_1b
    if-eqz v3, :cond_22

    .line 437
    .line 438
    aput v10, v5, v20

    .line 439
    .line 440
    const/16 v18, 0x3

    .line 441
    .line 442
    aput v0, v5, v18

    .line 443
    .line 444
    goto :goto_1c

    .line 445
    :cond_22
    const/16 v18, 0x3

    .line 446
    .line 447
    aput v16, v5, v20

    .line 448
    .line 449
    aput v16, v5, v18

    .line 450
    .line 451
    :goto_1c
    iget v3, v1, Lׅ/hp;->Н:I

    .line 452
    .line 453
    if-lez v3, :cond_23

    .line 454
    .line 455
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 456
    .line 457
    .line 458
    move-result v3

    .line 459
    goto :goto_1d

    .line 460
    :cond_23
    move v3, v0

    .line 461
    :goto_1d
    iget v5, v1, Lׅ/hp;->H:I

    .line 462
    .line 463
    if-lez v5, :cond_24

    .line 464
    .line 465
    invoke-static {v5, v3}, Ljava/lang/Math;->min(II)I

    .line 466
    .line 467
    .line 468
    move-result v3

    .line 469
    :cond_24
    iget v5, v1, Lׅ/hp;->P:I

    .line 470
    .line 471
    if-lez v5, :cond_25

    .line 472
    .line 473
    invoke-static {v5, v10}, Ljava/lang/Math;->max(II)I

    .line 474
    .line 475
    .line 476
    move-result v5

    .line 477
    goto :goto_1e

    .line 478
    :cond_25
    move v5, v10

    .line 479
    :goto_1e
    iget v8, v1, Lׅ/hp;->р:I

    .line 480
    .line 481
    if-lez v8, :cond_26

    .line 482
    .line 483
    invoke-static {v8, v5}, Ljava/lang/Math;->min(II)I

    .line 484
    .line 485
    .line 486
    move-result v5

    .line 487
    :cond_26
    const/high16 v8, 0x3f000000    # 0.5f

    .line 488
    .line 489
    if-eqz v14, :cond_27

    .line 490
    .line 491
    if-eqz v7, :cond_27

    .line 492
    .line 493
    iget v3, v1, Lׅ/hp;->m:F

    .line 494
    .line 495
    int-to-float v6, v5

    .line 496
    mul-float v6, v6, v3

    .line 497
    .line 498
    add-float/2addr v6, v8

    .line 499
    float-to-int v3, v6

    .line 500
    goto :goto_1f

    .line 501
    :cond_27
    if-eqz v12, :cond_28

    .line 502
    .line 503
    if-eqz v6, :cond_28

    .line 504
    .line 505
    iget v5, v1, Lׅ/hp;->m:F

    .line 506
    .line 507
    int-to-float v6, v3

    .line 508
    div-float/2addr v6, v5

    .line 509
    add-float/2addr v6, v8

    .line 510
    float-to-int v5, v6

    .line 511
    :cond_28
    :goto_1f
    if-ne v0, v3, :cond_2a

    .line 512
    .line 513
    if-eq v10, v5, :cond_29

    .line 514
    .line 515
    goto :goto_21

    .line 516
    :cond_29
    :goto_20
    const/4 v8, -0x1

    .line 517
    goto :goto_22

    .line 518
    :cond_2a
    :goto_21
    const/high16 v14, 0x40000000    # 2.0f

    .line 519
    .line 520
    if-eq v0, v3, :cond_2b

    .line 521
    .line 522
    invoke-static {v3, v14}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 523
    .line 524
    .line 525
    move-result v9

    .line 526
    :cond_2b
    if-eq v10, v5, :cond_2c

    .line 527
    .line 528
    invoke-static {v5, v14}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 529
    .line 530
    .line 531
    move-result v4

    .line 532
    :cond_2c
    invoke-virtual {v13, v9, v4}, Landroid/view/View;->measure(II)V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    .line 536
    .line 537
    .line 538
    move-result v3

    .line 539
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 540
    .line 541
    .line 542
    move-result v5

    .line 543
    invoke-virtual {v13}, Landroid/view/View;->getBaseline()I

    .line 544
    .line 545
    .line 546
    move-result v11

    .line 547
    goto :goto_20

    .line 548
    :goto_22
    if-eq v11, v8, :cond_2d

    .line 549
    .line 550
    const/4 v0, 0x1

    .line 551
    goto :goto_23

    .line 552
    :cond_2d
    const/4 v0, 0x0

    .line 553
    :goto_23
    iget v4, v2, Lׅ/fg;->А:I

    .line 554
    .line 555
    if-ne v3, v4, :cond_2f

    .line 556
    .line 557
    iget v4, v2, Lׅ/fg;->A:I

    .line 558
    .line 559
    if-eq v5, v4, :cond_2e

    .line 560
    .line 561
    goto :goto_24

    .line 562
    :cond_2e
    const/4 v8, 0x0

    .line 563
    goto :goto_25

    .line 564
    :cond_2f
    :goto_24
    const/4 v8, 0x1

    .line 565
    :goto_25
    iput-boolean v8, v2, Lׅ/fg;->y:Z

    .line 566
    .line 567
    iget-boolean v4, v15, Lׅ/xo;->F:Z

    .line 568
    .line 569
    if-eqz v4, :cond_30

    .line 570
    .line 571
    const/4 v0, 0x1

    .line 572
    :cond_30
    if-eqz v0, :cond_31

    .line 573
    .line 574
    const/4 v8, -0x1

    .line 575
    if-eq v11, v8, :cond_31

    .line 576
    .line 577
    iget v1, v1, Lׅ/hp;->s:I

    .line 578
    .line 579
    if-eq v1, v11, :cond_31

    .line 580
    .line 581
    const/4 v1, 0x1

    .line 582
    iput-boolean v1, v2, Lׅ/fg;->y:Z

    .line 583
    .line 584
    :cond_31
    iput v3, v2, Lׅ/fg;->х:I

    .line 585
    .line 586
    iput v5, v2, Lׅ/fg;->Х:I

    .line 587
    .line 588
    iput-boolean v0, v2, Lׅ/fg;->x:Z

    .line 589
    .line 590
    iput v11, v2, Lׅ/fg;->X:I

    .line 591
    .line 592
    return-void
.end method
