.class public final Lׅ/d41;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:[F

.field public В:C


# direct methods
.method public constructor <init>(C[F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-char p1, p0, Lׅ/d41;->В:C

    .line 3
    iput-object p2, p0, Lׅ/d41;->B:[F

    return-void
.end method

.method public constructor <init>(Lׅ/d41;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iget-char v0, p1, Lׅ/d41;->В:C

    iput-char v0, p0, Lׅ/d41;->В:C

    .line 6
    iget-object p1, p1, Lׅ/d41;->B:[F

    array-length v0, p1

    invoke-static {v0, p1}, Lׅ/cm2;->Н(I[F)[F

    move-result-object p1

    iput-object p1, p0, Lׅ/d41;->B:[F

    return-void
.end method

.method public static В(Landroid/graphics/Path;FFFFFFFZZ)V
    .locals 53

    .line 1
    move/from16 v1, p1

    .line 2
    .line 3
    move/from16 v3, p3

    .line 4
    .line 5
    move/from16 v0, p5

    .line 6
    .line 7
    move/from16 v2, p6

    .line 8
    .line 9
    move/from16 v7, p7

    .line 10
    .line 11
    float-to-double v4, v7

    .line 12
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 13
    .line 14
    .line 15
    move-result-wide v4

    .line 16
    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    .line 17
    .line 18
    .line 19
    move-result-wide v8

    .line 20
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 21
    .line 22
    .line 23
    move-result-wide v10

    .line 24
    float-to-double v12, v1

    .line 25
    mul-double v14, v12, v8

    .line 26
    .line 27
    move/from16 v6, p2

    .line 28
    .line 29
    move-wide/from16 v16, v4

    .line 30
    .line 31
    float-to-double v4, v6

    .line 32
    mul-double v18, v4, v10

    .line 33
    .line 34
    add-double v18, v18, v14

    .line 35
    .line 36
    float-to-double v14, v0

    .line 37
    div-double v18, v18, v14

    .line 38
    .line 39
    neg-float v0, v1

    .line 40
    float-to-double v0, v0

    .line 41
    mul-double v0, v0, v10

    .line 42
    .line 43
    mul-double v20, v4, v8

    .line 44
    .line 45
    add-double v20, v20, v0

    .line 46
    .line 47
    float-to-double v0, v2

    .line 48
    div-double v20, v20, v0

    .line 49
    .line 50
    move-wide/from16 v22, v0

    .line 51
    .line 52
    float-to-double v0, v3

    .line 53
    mul-double v0, v0, v8

    .line 54
    .line 55
    move-wide/from16 v24, v0

    .line 56
    .line 57
    move/from16 v0, p4

    .line 58
    .line 59
    float-to-double v1, v0

    .line 60
    mul-double v26, v1, v10

    .line 61
    .line 62
    add-double v26, v26, v24

    .line 63
    .line 64
    div-double v26, v26, v14

    .line 65
    .line 66
    neg-float v0, v3

    .line 67
    move-wide/from16 v24, v1

    .line 68
    .line 69
    float-to-double v0, v0

    .line 70
    mul-double v0, v0, v10

    .line 71
    .line 72
    mul-double v24, v24, v8

    .line 73
    .line 74
    add-double v24, v24, v0

    .line 75
    .line 76
    div-double v24, v24, v22

    .line 77
    .line 78
    sub-double v0, v18, v26

    .line 79
    .line 80
    sub-double v28, v20, v24

    .line 81
    .line 82
    add-double v30, v18, v26

    .line 83
    .line 84
    const-wide/high16 v32, 0x4000000000000000L    # 2.0

    .line 85
    .line 86
    div-double v30, v30, v32

    .line 87
    .line 88
    add-double v34, v20, v24

    .line 89
    .line 90
    div-double v34, v34, v32

    .line 91
    .line 92
    mul-double v36, v0, v0

    .line 93
    .line 94
    mul-double v38, v28, v28

    .line 95
    .line 96
    move-wide/from16 v40, v0

    .line 97
    .line 98
    add-double v0, v38, v36

    .line 99
    .line 100
    const-string v2, "PathParser"

    .line 101
    .line 102
    const-wide/16 v36, 0x0

    .line 103
    .line 104
    cmpl-double v38, v0, v36

    .line 105
    .line 106
    if-nez v38, :cond_0

    .line 107
    .line 108
    const-string v0, " Points are coincident"

    .line 109
    .line 110
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_0
    const-wide/high16 v38, 0x3ff0000000000000L    # 1.0

    .line 115
    .line 116
    div-double v42, v38, v0

    .line 117
    .line 118
    const-wide/high16 v44, 0x3fd0000000000000L    # 0.25

    .line 119
    .line 120
    sub-double v42, v42, v44

    .line 121
    .line 122
    cmpg-double v44, v42, v36

    .line 123
    .line 124
    if-gez v44, :cond_1

    .line 125
    .line 126
    new-instance v4, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    const-string v5, "Points are too far apart "

    .line 129
    .line 130
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-static {v2, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 141
    .line 142
    .line 143
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 144
    .line 145
    .line 146
    move-result-wide v0

    .line 147
    const-wide v4, 0x3ffffff583a53b8eL    # 1.99999

    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    div-double/2addr v0, v4

    .line 153
    double-to-float v0, v0

    .line 154
    mul-float v5, p5, v0

    .line 155
    .line 156
    mul-float v0, v0, p6

    .line 157
    .line 158
    move/from16 v1, p1

    .line 159
    .line 160
    move/from16 v4, p4

    .line 161
    .line 162
    move/from16 v8, p8

    .line 163
    .line 164
    move/from16 v9, p9

    .line 165
    .line 166
    move v2, v6

    .line 167
    move v6, v0

    .line 168
    move-object/from16 v0, p0

    .line 169
    .line 170
    invoke-static/range {v0 .. v9}, Lׅ/d41;->В(Landroid/graphics/Path;FFFFFFFZZ)V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :cond_1
    move/from16 v0, p9

    .line 175
    .line 176
    invoke-static/range {v42 .. v43}, Ljava/lang/Math;->sqrt(D)D

    .line 177
    .line 178
    .line 179
    move-result-wide v1

    .line 180
    mul-double v6, v1, v40

    .line 181
    .line 182
    mul-double v1, v1, v28

    .line 183
    .line 184
    move/from16 v3, p8

    .line 185
    .line 186
    if-ne v3, v0, :cond_2

    .line 187
    .line 188
    sub-double v30, v30, v1

    .line 189
    .line 190
    add-double v34, v34, v6

    .line 191
    .line 192
    goto :goto_0

    .line 193
    :cond_2
    add-double v30, v30, v1

    .line 194
    .line 195
    sub-double v34, v34, v6

    .line 196
    .line 197
    :goto_0
    sub-double v1, v20, v34

    .line 198
    .line 199
    sub-double v6, v18, v30

    .line 200
    .line 201
    invoke-static {v1, v2, v6, v7}, Ljava/lang/Math;->atan2(DD)D

    .line 202
    .line 203
    .line 204
    move-result-wide v1

    .line 205
    sub-double v6, v24, v34

    .line 206
    .line 207
    move-wide/from16 p1, v1

    .line 208
    .line 209
    sub-double v1, v26, v30

    .line 210
    .line 211
    invoke-static {v6, v7, v1, v2}, Ljava/lang/Math;->atan2(DD)D

    .line 212
    .line 213
    .line 214
    move-result-wide v1

    .line 215
    sub-double v1, v1, p1

    .line 216
    .line 217
    cmpl-double v6, v1, v36

    .line 218
    .line 219
    if-ltz v6, :cond_3

    .line 220
    .line 221
    const/4 v7, 0x1

    .line 222
    goto :goto_1

    .line 223
    :cond_3
    const/4 v7, 0x0

    .line 224
    :goto_1
    if-eq v0, v7, :cond_5

    .line 225
    .line 226
    const-wide v18, 0x401921fb54442d18L    # 6.283185307179586

    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    if-lez v6, :cond_4

    .line 232
    .line 233
    sub-double v1, v1, v18

    .line 234
    .line 235
    goto :goto_2

    .line 236
    :cond_4
    add-double v1, v1, v18

    .line 237
    .line 238
    :cond_5
    :goto_2
    mul-double v30, v30, v14

    .line 239
    .line 240
    mul-double v34, v34, v22

    .line 241
    .line 242
    mul-double v6, v30, v8

    .line 243
    .line 244
    mul-double v18, v34, v10

    .line 245
    .line 246
    sub-double v6, v6, v18

    .line 247
    .line 248
    mul-double v30, v30, v10

    .line 249
    .line 250
    mul-double v34, v34, v8

    .line 251
    .line 252
    add-double v34, v34, v30

    .line 253
    .line 254
    const-wide/high16 v8, 0x4010000000000000L    # 4.0

    .line 255
    .line 256
    mul-double v10, v1, v8

    .line 257
    .line 258
    const-wide v18, 0x400921fb54442d18L    # Math.PI

    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    div-double v10, v10, v18

    .line 264
    .line 265
    invoke-static {v10, v11}, Ljava/lang/Math;->abs(D)D

    .line 266
    .line 267
    .line 268
    move-result-wide v10

    .line 269
    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    .line 270
    .line 271
    .line 272
    move-result-wide v10

    .line 273
    double-to-int v0, v10

    .line 274
    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->cos(D)D

    .line 275
    .line 276
    .line 277
    move-result-wide v10

    .line 278
    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->sin(D)D

    .line 279
    .line 280
    .line 281
    move-result-wide v16

    .line 282
    invoke-static/range {p1 .. p2}, Ljava/lang/Math;->cos(D)D

    .line 283
    .line 284
    .line 285
    move-result-wide v18

    .line 286
    invoke-static/range {p1 .. p2}, Ljava/lang/Math;->sin(D)D

    .line 287
    .line 288
    .line 289
    move-result-wide v20

    .line 290
    move-wide/from16 v24, v4

    .line 291
    .line 292
    neg-double v3, v14

    .line 293
    mul-double v26, v3, v10

    .line 294
    .line 295
    mul-double v28, v26, v20

    .line 296
    .line 297
    mul-double v30, v22, v16

    .line 298
    .line 299
    mul-double v36, v30, v18

    .line 300
    .line 301
    sub-double v28, v28, v36

    .line 302
    .line 303
    mul-double v3, v3, v16

    .line 304
    .line 305
    mul-double v20, v20, v3

    .line 306
    .line 307
    mul-double v22, v22, v10

    .line 308
    .line 309
    mul-double v18, v18, v22

    .line 310
    .line 311
    add-double v18, v18, v20

    .line 312
    .line 313
    move-wide/from16 p8, v8

    .line 314
    .line 315
    int-to-double v8, v0

    .line 316
    div-double/2addr v1, v8

    .line 317
    move-wide/from16 v8, p1

    .line 318
    .line 319
    const/4 v5, 0x0

    .line 320
    :goto_3
    if-ge v5, v0, :cond_6

    .line 321
    .line 322
    add-double v20, v8, v1

    .line 323
    .line 324
    invoke-static/range {v20 .. v21}, Ljava/lang/Math;->sin(D)D

    .line 325
    .line 326
    .line 327
    move-result-wide v36

    .line 328
    invoke-static/range {v20 .. v21}, Ljava/lang/Math;->cos(D)D

    .line 329
    .line 330
    .line 331
    move-result-wide v40

    .line 332
    mul-double v42, v14, v10

    .line 333
    .line 334
    mul-double v42, v42, v40

    .line 335
    .line 336
    add-double v42, v42, v6

    .line 337
    .line 338
    mul-double v44, v30, v36

    .line 339
    .line 340
    move/from16 v46, v0

    .line 341
    .line 342
    move-wide/from16 v47, v1

    .line 343
    .line 344
    sub-double v0, v42, v44

    .line 345
    .line 346
    mul-double v42, v14, v16

    .line 347
    .line 348
    mul-double v42, v42, v40

    .line 349
    .line 350
    add-double v42, v42, v34

    .line 351
    .line 352
    mul-double v44, v22, v36

    .line 353
    .line 354
    move-wide/from16 v49, v3

    .line 355
    .line 356
    add-double v2, v44, v42

    .line 357
    .line 358
    mul-double v42, v26, v36

    .line 359
    .line 360
    mul-double v44, v30, v40

    .line 361
    .line 362
    sub-double v42, v42, v44

    .line 363
    .line 364
    mul-double v36, v36, v49

    .line 365
    .line 366
    mul-double v40, v40, v22

    .line 367
    .line 368
    add-double v36, v40, v36

    .line 369
    .line 370
    sub-double v8, v20, v8

    .line 371
    .line 372
    div-double v40, v8, v32

    .line 373
    .line 374
    invoke-static/range {v40 .. v41}, Ljava/lang/Math;->tan(D)D

    .line 375
    .line 376
    .line 377
    move-result-wide v40

    .line 378
    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    .line 379
    .line 380
    .line 381
    move-result-wide v8

    .line 382
    const-wide/high16 v44, 0x4008000000000000L    # 3.0

    .line 383
    .line 384
    mul-double v51, v40, v44

    .line 385
    .line 386
    mul-double v51, v51, v40

    .line 387
    .line 388
    add-double v51, v51, p8

    .line 389
    .line 390
    invoke-static/range {v51 .. v52}, Ljava/lang/Math;->sqrt(D)D

    .line 391
    .line 392
    .line 393
    move-result-wide v40

    .line 394
    sub-double v40, v40, v38

    .line 395
    .line 396
    mul-double v40, v40, v8

    .line 397
    .line 398
    div-double v40, v40, v44

    .line 399
    .line 400
    mul-double v28, v28, v40

    .line 401
    .line 402
    add-double v8, v28, v12

    .line 403
    .line 404
    mul-double v18, v18, v40

    .line 405
    .line 406
    add-double v12, v18, v24

    .line 407
    .line 408
    mul-double v18, v40, v42

    .line 409
    .line 410
    move/from16 v24, v5

    .line 411
    .line 412
    sub-double v4, v0, v18

    .line 413
    .line 414
    mul-double v40, v40, v36

    .line 415
    .line 416
    move-wide/from16 v18, v6

    .line 417
    .line 418
    sub-double v6, v2, v40

    .line 419
    .line 420
    move-wide/from16 v28, v10

    .line 421
    .line 422
    const/4 v10, 0x0

    .line 423
    move-object/from16 v11, p0

    .line 424
    .line 425
    invoke-virtual {v11, v10, v10}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 426
    .line 427
    .line 428
    double-to-float v8, v8

    .line 429
    double-to-float v9, v12

    .line 430
    double-to-float v4, v4

    .line 431
    double-to-float v5, v6

    .line 432
    double-to-float v6, v0

    .line 433
    double-to-float v7, v2

    .line 434
    move/from16 p4, v4

    .line 435
    .line 436
    move/from16 p5, v5

    .line 437
    .line 438
    move/from16 p6, v6

    .line 439
    .line 440
    move/from16 p7, v7

    .line 441
    .line 442
    move/from16 p2, v8

    .line 443
    .line 444
    move/from16 p3, v9

    .line 445
    .line 446
    move-object/from16 p1, v11

    .line 447
    .line 448
    invoke-virtual/range {p1 .. p7}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 449
    .line 450
    .line 451
    add-int/lit8 v5, v24, 0x1

    .line 452
    .line 453
    move-wide v12, v0

    .line 454
    move-wide/from16 v24, v2

    .line 455
    .line 456
    move-wide/from16 v6, v18

    .line 457
    .line 458
    move-wide/from16 v8, v20

    .line 459
    .line 460
    move-wide/from16 v10, v28

    .line 461
    .line 462
    move-wide/from16 v18, v36

    .line 463
    .line 464
    move-wide/from16 v28, v42

    .line 465
    .line 466
    move/from16 v0, v46

    .line 467
    .line 468
    move-wide/from16 v1, v47

    .line 469
    .line 470
    move-wide/from16 v3, v49

    .line 471
    .line 472
    goto/16 :goto_3

    .line 473
    .line 474
    :cond_6
    return-void
.end method
