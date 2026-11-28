.class public final LV4/b$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Landroid/graphics/Bitmap;

.field public final b:Ljava/util/ArrayList;

.field public c:I

.field public final d:I

.field public final e:I

.field public final f:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/graphics/Bitmap;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LV4/b$b;->b:Ljava/util/ArrayList;

    .line 10
    .line 11
    const/16 v1, 0x10

    .line 12
    .line 13
    iput v1, p0, LV4/b$b;->c:I

    .line 14
    .line 15
    const/16 v1, 0x3100

    .line 16
    .line 17
    iput v1, p0, LV4/b$b;->d:I

    .line 18
    .line 19
    const/4 v1, -0x1

    .line 20
    iput v1, p0, LV4/b$b;->e:I

    .line 21
    .line 22
    new-instance v1, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, LV4/b$b;->f:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_0

    .line 34
    .line 35
    sget-object v2, LV4/b;->e:LV4/b$a;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, LV4/b$b;->a:Landroid/graphics/Bitmap;

    .line 41
    .line 42
    sget-object p0, LV4/c;->d:LV4/c;

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    sget-object p0, LV4/c;->e:LV4/c;

    .line 48
    .line 49
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    sget-object p0, LV4/c;->f:LV4/c;

    .line 53
    .line 54
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    sget-object p0, LV4/c;->g:LV4/c;

    .line 58
    .line 59
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    sget-object p0, LV4/c;->h:LV4/c;

    .line 63
    .line 64
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    sget-object p0, LV4/c;->i:LV4/c;

    .line 68
    .line 69
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 74
    .line 75
    const-string p1, "Bitmap is not valid"

    .line 76
    .line 77
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p0
.end method


# virtual methods
.method public final a()LV4/b;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LV4/b$b;->a:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    if-eqz v1, :cond_14

    .line 6
    .line 7
    iget v2, v0, LV4/b$b;->d:I

    .line 8
    .line 9
    const-wide/high16 v3, -0x4010000000000000L    # -1.0

    .line 10
    .line 11
    if-lez v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    mul-int/2addr v6, v5

    .line 22
    if-le v6, v2, :cond_1

    .line 23
    .line 24
    int-to-double v2, v2

    .line 25
    int-to-double v4, v6

    .line 26
    div-double/2addr v2, v4

    .line 27
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 28
    .line 29
    .line 30
    move-result-wide v3

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget v2, v0, LV4/b$b;->e:I

    .line 33
    .line 34
    if-lez v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-le v5, v2, :cond_1

    .line 49
    .line 50
    int-to-double v2, v2

    .line 51
    int-to-double v4, v5

    .line 52
    div-double v3, v2, v4

    .line 53
    .line 54
    :cond_1
    :goto_0
    const-wide/16 v5, 0x0

    .line 55
    .line 56
    cmpg-double v2, v3, v5

    .line 57
    .line 58
    const/4 v5, 0x0

    .line 59
    if-gtz v2, :cond_2

    .line 60
    .line 61
    move-object v6, v1

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    int-to-double v6, v2

    .line 68
    mul-double/2addr v6, v3

    .line 69
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 70
    .line 71
    .line 72
    move-result-wide v6

    .line 73
    double-to-int v2, v6

    .line 74
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    int-to-double v6, v6

    .line 79
    mul-double/2addr v6, v3

    .line 80
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    double-to-int v3, v3

    .line 85
    invoke-static {v1, v2, v3, v5}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    move-object v6, v2

    .line 90
    :goto_1
    new-instance v2, LV4/a;

    .line 91
    .line 92
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getWidth()I

    .line 93
    .line 94
    .line 95
    move-result v9

    .line 96
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    .line 97
    .line 98
    .line 99
    move-result v13

    .line 100
    mul-int v3, v9, v13

    .line 101
    .line 102
    new-array v7, v3, [I

    .line 103
    .line 104
    const/4 v8, 0x0

    .line 105
    const/4 v10, 0x0

    .line 106
    const/4 v11, 0x0

    .line 107
    move v12, v9

    .line 108
    invoke-virtual/range {v6 .. v13}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 109
    .line 110
    .line 111
    iget v3, v0, LV4/b$b;->c:I

    .line 112
    .line 113
    iget-object v4, v0, LV4/b$b;->f:Ljava/util/ArrayList;

    .line 114
    .line 115
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    if-eqz v8, :cond_3

    .line 120
    .line 121
    const/4 v4, 0x0

    .line 122
    goto :goto_2

    .line 123
    :cond_3
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    new-array v8, v8, [LV4/b$c;

    .line 128
    .line 129
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    check-cast v4, [LV4/b$c;

    .line 134
    .line 135
    :goto_2
    invoke-direct {v2, v7, v3, v4}, LV4/a;-><init>([II[LV4/b$c;)V

    .line 136
    .line 137
    .line 138
    if-eq v6, v1, :cond_4

    .line 139
    .line 140
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->recycle()V

    .line 141
    .line 142
    .line 143
    :cond_4
    iget-object v1, v2, LV4/a;->c:Ljava/util/ArrayList;

    .line 144
    .line 145
    new-instance v2, LV4/b;

    .line 146
    .line 147
    iget-object v0, v0, LV4/b$b;->b:Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-direct {v2, v1, v0}, LV4/b;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    move v3, v5

    .line 157
    :goto_3
    iget-object v4, v2, LV4/b;->c:Landroid/util/SparseBooleanArray;

    .line 158
    .line 159
    if-ge v3, v1, :cond_13

    .line 160
    .line 161
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    check-cast v6, LV4/c;

    .line 166
    .line 167
    iget-object v7, v6, LV4/c;->c:[F

    .line 168
    .line 169
    array-length v8, v7

    .line 170
    const/4 v10, 0x0

    .line 171
    move v11, v5

    .line 172
    move v12, v10

    .line 173
    :goto_4
    if-ge v11, v8, :cond_6

    .line 174
    .line 175
    aget v13, v7, v11

    .line 176
    .line 177
    cmpl-float v14, v13, v10

    .line 178
    .line 179
    if-lez v14, :cond_5

    .line 180
    .line 181
    add-float/2addr v12, v13

    .line 182
    :cond_5
    add-int/lit8 v11, v11, 0x1

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_6
    cmpl-float v8, v12, v10

    .line 186
    .line 187
    if-eqz v8, :cond_8

    .line 188
    .line 189
    array-length v8, v7

    .line 190
    move v11, v5

    .line 191
    :goto_5
    if-ge v11, v8, :cond_8

    .line 192
    .line 193
    aget v13, v7, v11

    .line 194
    .line 195
    cmpl-float v14, v13, v10

    .line 196
    .line 197
    if-lez v14, :cond_7

    .line 198
    .line 199
    div-float/2addr v13, v12

    .line 200
    aput v13, v7, v11

    .line 201
    .line 202
    :cond_7
    add-int/lit8 v11, v11, 0x1

    .line 203
    .line 204
    goto :goto_5

    .line 205
    :cond_8
    iget-object v7, v2, LV4/b;->b:LF/a;

    .line 206
    .line 207
    iget-object v8, v2, LV4/b;->a:Ljava/util/ArrayList;

    .line 208
    .line 209
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 210
    .line 211
    .line 212
    move-result v11

    .line 213
    move v12, v5

    .line 214
    move v14, v10

    .line 215
    const/4 v13, 0x0

    .line 216
    :goto_6
    const/4 v15, 0x1

    .line 217
    if-ge v12, v11, :cond_11

    .line 218
    .line 219
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v16

    .line 223
    move/from16 v17, v5

    .line 224
    .line 225
    move-object/from16 v5, v16

    .line 226
    .line 227
    check-cast v5, LV4/b$d;

    .line 228
    .line 229
    invoke-virtual {v5}, LV4/b$d;->b()[F

    .line 230
    .line 231
    .line 232
    move-result-object v16

    .line 233
    aget v18, v16, v15

    .line 234
    .line 235
    iget-object v9, v6, LV4/c;->a:[F

    .line 236
    .line 237
    aget v19, v9, v17

    .line 238
    .line 239
    cmpl-float v19, v18, v19

    .line 240
    .line 241
    if-ltz v19, :cond_f

    .line 242
    .line 243
    const/16 v19, 0x2

    .line 244
    .line 245
    aget v20, v9, v19

    .line 246
    .line 247
    cmpg-float v18, v18, v20

    .line 248
    .line 249
    if-gtz v18, :cond_f

    .line 250
    .line 251
    aget v16, v16, v19

    .line 252
    .line 253
    move/from16 p0, v10

    .line 254
    .line 255
    iget-object v10, v6, LV4/c;->b:[F

    .line 256
    .line 257
    aget v18, v10, v17

    .line 258
    .line 259
    cmpl-float v18, v16, v18

    .line 260
    .line 261
    if-ltz v18, :cond_e

    .line 262
    .line 263
    aget v18, v10, v19

    .line 264
    .line 265
    cmpg-float v16, v16, v18

    .line 266
    .line 267
    if-gtz v16, :cond_e

    .line 268
    .line 269
    move/from16 v16, v15

    .line 270
    .line 271
    iget v15, v5, LV4/b$d;->d:I

    .line 272
    .line 273
    invoke-virtual {v4, v15}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 274
    .line 275
    .line 276
    move-result v15

    .line 277
    if-nez v15, :cond_e

    .line 278
    .line 279
    invoke-virtual {v5}, LV4/b$d;->b()[F

    .line 280
    .line 281
    .line 282
    move-result-object v15

    .line 283
    move-object/from16 v18, v0

    .line 284
    .line 285
    iget-object v0, v2, LV4/b;->d:LV4/b$d;

    .line 286
    .line 287
    if-eqz v0, :cond_9

    .line 288
    .line 289
    iget v0, v0, LV4/b$d;->e:I

    .line 290
    .line 291
    :goto_7
    move/from16 v20, v1

    .line 292
    .line 293
    goto :goto_8

    .line 294
    :cond_9
    move/from16 v0, v16

    .line 295
    .line 296
    goto :goto_7

    .line 297
    :goto_8
    iget-object v1, v6, LV4/c;->c:[F

    .line 298
    .line 299
    aget v21, v1, v17

    .line 300
    .line 301
    cmpl-float v22, v21, p0

    .line 302
    .line 303
    const/high16 v23, 0x3f800000    # 1.0f

    .line 304
    .line 305
    if-lez v22, :cond_a

    .line 306
    .line 307
    aget v22, v15, v16

    .line 308
    .line 309
    aget v9, v9, v16

    .line 310
    .line 311
    sub-float v22, v22, v9

    .line 312
    .line 313
    invoke-static/range {v22 .. v22}, Ljava/lang/Math;->abs(F)F

    .line 314
    .line 315
    .line 316
    move-result v9

    .line 317
    sub-float v9, v23, v9

    .line 318
    .line 319
    mul-float v9, v9, v21

    .line 320
    .line 321
    goto :goto_9

    .line 322
    :cond_a
    move/from16 v9, p0

    .line 323
    .line 324
    :goto_9
    aget v21, v1, v16

    .line 325
    .line 326
    cmpl-float v22, v21, p0

    .line 327
    .line 328
    if-lez v22, :cond_b

    .line 329
    .line 330
    aget v15, v15, v19

    .line 331
    .line 332
    aget v10, v10, v16

    .line 333
    .line 334
    sub-float/2addr v15, v10

    .line 335
    invoke-static {v15}, Ljava/lang/Math;->abs(F)F

    .line 336
    .line 337
    .line 338
    move-result v10

    .line 339
    sub-float v23, v23, v10

    .line 340
    .line 341
    mul-float v23, v23, v21

    .line 342
    .line 343
    goto :goto_a

    .line 344
    :cond_b
    move/from16 v23, p0

    .line 345
    .line 346
    :goto_a
    aget v1, v1, v19

    .line 347
    .line 348
    cmpl-float v10, v1, p0

    .line 349
    .line 350
    if-lez v10, :cond_c

    .line 351
    .line 352
    iget v10, v5, LV4/b$d;->e:I

    .line 353
    .line 354
    int-to-float v10, v10

    .line 355
    int-to-float v0, v0

    .line 356
    div-float/2addr v10, v0

    .line 357
    mul-float/2addr v10, v1

    .line 358
    goto :goto_b

    .line 359
    :cond_c
    move/from16 v10, p0

    .line 360
    .line 361
    :goto_b
    add-float v9, v9, v23

    .line 362
    .line 363
    add-float/2addr v9, v10

    .line 364
    if-eqz v13, :cond_d

    .line 365
    .line 366
    cmpl-float v0, v9, v14

    .line 367
    .line 368
    if-lez v0, :cond_10

    .line 369
    .line 370
    :cond_d
    move-object v13, v5

    .line 371
    move v14, v9

    .line 372
    goto :goto_c

    .line 373
    :cond_e
    move-object/from16 v18, v0

    .line 374
    .line 375
    move/from16 v20, v1

    .line 376
    .line 377
    goto :goto_c

    .line 378
    :cond_f
    move-object/from16 v18, v0

    .line 379
    .line 380
    move/from16 v20, v1

    .line 381
    .line 382
    move/from16 p0, v10

    .line 383
    .line 384
    :cond_10
    :goto_c
    add-int/lit8 v12, v12, 0x1

    .line 385
    .line 386
    move/from16 v10, p0

    .line 387
    .line 388
    move/from16 v5, v17

    .line 389
    .line 390
    move-object/from16 v0, v18

    .line 391
    .line 392
    move/from16 v1, v20

    .line 393
    .line 394
    goto/16 :goto_6

    .line 395
    .line 396
    :cond_11
    move-object/from16 v18, v0

    .line 397
    .line 398
    move/from16 v20, v1

    .line 399
    .line 400
    move/from16 v17, v5

    .line 401
    .line 402
    move/from16 v16, v15

    .line 403
    .line 404
    if-eqz v13, :cond_12

    .line 405
    .line 406
    iget v0, v13, LV4/b$d;->d:I

    .line 407
    .line 408
    move/from16 v1, v16

    .line 409
    .line 410
    invoke-virtual {v4, v0, v1}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 411
    .line 412
    .line 413
    :cond_12
    invoke-virtual {v7, v6, v13}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    add-int/lit8 v3, v3, 0x1

    .line 417
    .line 418
    move/from16 v5, v17

    .line 419
    .line 420
    move-object/from16 v0, v18

    .line 421
    .line 422
    move/from16 v1, v20

    .line 423
    .line 424
    goto/16 :goto_3

    .line 425
    .line 426
    :cond_13
    invoke-virtual {v4}, Landroid/util/SparseBooleanArray;->clear()V

    .line 427
    .line 428
    .line 429
    return-object v2

    .line 430
    :cond_14
    new-instance v0, Ljava/lang/AssertionError;

    .line 431
    .line 432
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 433
    .line 434
    .line 435
    throw v0
.end method
