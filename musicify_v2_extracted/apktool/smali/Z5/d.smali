.class public final LZ5/d;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "LZ5/g;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LZ5/b;


# direct methods
.method public constructor <init>(LZ5/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ5/d;->a:LZ5/b;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 23

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Landroid/graphics/BitmapFactory$Options;

    .line 3
    .line 4
    invoke-direct {v1}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 5
    .line 6
    .line 7
    new-instance v2, LZ5/b$a;

    .line 8
    .line 9
    move-object/from16 v3, p0

    .line 10
    .line 11
    iget-object v3, v3, LZ5/d;->a:LZ5/b;

    .line 12
    .line 13
    iget-object v4, v3, LZ5/b;->a:LZ5/p;

    .line 14
    .line 15
    invoke-virtual {v4}, LZ5/p;->b()Lwk/h;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    invoke-direct {v2, v5}, Lwk/n;-><init>(Lwk/I;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    iput-boolean v0, v1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 27
    .line 28
    new-instance v6, Lwk/A;

    .line 29
    .line 30
    invoke-direct {v6, v5}, Lwk/A;-><init>(Lwk/h;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v6}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    new-instance v7, Lwk/C$a;

    .line 38
    .line 39
    invoke-direct {v7, v6}, Lwk/C$a;-><init>(Lwk/C;)V

    .line 40
    .line 41
    .line 42
    const/4 v6, 0x0

    .line 43
    invoke-static {v7, v6, v1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 44
    .line 45
    .line 46
    iget-object v7, v2, LZ5/b$a;->b:Ljava/lang/Exception;

    .line 47
    .line 48
    if-nez v7, :cond_2a

    .line 49
    .line 50
    const/4 v7, 0x0

    .line 51
    iput-boolean v7, v1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 52
    .line 53
    sget-object v8, LZ5/m;->a:Landroid/graphics/Paint;

    .line 54
    .line 55
    iget-object v8, v1, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 56
    .line 57
    sget-object v9, LZ5/n;->a:Ljava/util/Set;

    .line 58
    .line 59
    sget-object v9, LZ5/n$a;->a:[I

    .line 60
    .line 61
    iget-object v10, v3, LZ5/b;->d:LZ5/l;

    .line 62
    .line 63
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 64
    .line 65
    .line 66
    move-result v10

    .line 67
    aget v9, v9, v10

    .line 68
    .line 69
    const/16 v10, 0x10e

    .line 70
    .line 71
    const/16 v11, 0x5a

    .line 72
    .line 73
    const/4 v12, 0x2

    .line 74
    if-eq v9, v0, :cond_1

    .line 75
    .line 76
    if-eq v9, v12, :cond_3

    .line 77
    .line 78
    const/4 v8, 0x3

    .line 79
    if-ne v9, v8, :cond_0

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_0
    new-instance v0, Lai/n;

    .line 83
    .line 84
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 85
    .line 86
    .line 87
    throw v0

    .line 88
    :cond_1
    if-eqz v8, :cond_3

    .line 89
    .line 90
    sget-object v9, LZ5/n;->a:Ljava/util/Set;

    .line 91
    .line 92
    invoke-interface {v9, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-eqz v8, :cond_3

    .line 97
    .line 98
    :goto_0
    new-instance v8, LU2/a;

    .line 99
    .line 100
    new-instance v9, LZ5/k;

    .line 101
    .line 102
    new-instance v13, Lwk/A;

    .line 103
    .line 104
    invoke-direct {v13, v5}, Lwk/A;-><init>(Lwk/h;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v13}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 108
    .line 109
    .line 110
    move-result-object v13

    .line 111
    new-instance v14, Lwk/C$a;

    .line 112
    .line 113
    invoke-direct {v14, v13}, Lwk/C$a;-><init>(Lwk/C;)V

    .line 114
    .line 115
    .line 116
    invoke-direct {v9, v14}, LZ5/k;-><init>(Ljava/io/InputStream;)V

    .line 117
    .line 118
    .line 119
    invoke-direct {v8, v9}, LU2/a;-><init>(Ljava/io/InputStream;)V

    .line 120
    .line 121
    .line 122
    new-instance v9, LZ5/j;

    .line 123
    .line 124
    invoke-virtual {v8}, LU2/a;->c()I

    .line 125
    .line 126
    .line 127
    move-result v13

    .line 128
    if-eq v13, v12, :cond_2

    .line 129
    .line 130
    const/4 v14, 0x7

    .line 131
    if-eq v13, v14, :cond_2

    .line 132
    .line 133
    const/4 v14, 0x4

    .line 134
    if-eq v13, v14, :cond_2

    .line 135
    .line 136
    const/4 v14, 0x5

    .line 137
    if-eq v13, v14, :cond_2

    .line 138
    .line 139
    move v13, v7

    .line 140
    goto :goto_1

    .line 141
    :cond_2
    move v13, v0

    .line 142
    :goto_1
    invoke-virtual {v8}, LU2/a;->c()I

    .line 143
    .line 144
    .line 145
    move-result v8

    .line 146
    packed-switch v8, :pswitch_data_0

    .line 147
    .line 148
    .line 149
    move v8, v7

    .line 150
    goto :goto_2

    .line 151
    :pswitch_0
    move v8, v11

    .line 152
    goto :goto_2

    .line 153
    :pswitch_1
    move v8, v10

    .line 154
    goto :goto_2

    .line 155
    :pswitch_2
    const/16 v8, 0xb4

    .line 156
    .line 157
    :goto_2
    invoke-direct {v9, v13, v8}, LZ5/j;-><init>(ZI)V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_3
    sget-object v9, LZ5/j;->c:LZ5/j;

    .line 162
    .line 163
    :goto_3
    iget-object v8, v2, LZ5/b$a;->b:Ljava/lang/Exception;

    .line 164
    .line 165
    if-nez v8, :cond_29

    .line 166
    .line 167
    iput-boolean v7, v1, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    .line 168
    .line 169
    iget-object v3, v3, LZ5/b;->b:Li6/k;

    .line 170
    .line 171
    iget-object v8, v3, Li6/k;->c:Landroid/graphics/ColorSpace;

    .line 172
    .line 173
    if-eqz v8, :cond_4

    .line 174
    .line 175
    iput-object v8, v1, Landroid/graphics/BitmapFactory$Options;->inPreferredColorSpace:Landroid/graphics/ColorSpace;

    .line 176
    .line 177
    :cond_4
    iget-boolean v8, v3, Li6/k;->h:Z

    .line 178
    .line 179
    iput-boolean v8, v1, Landroid/graphics/BitmapFactory$Options;->inPremultiplied:Z

    .line 180
    .line 181
    iget v8, v9, LZ5/j;->b:I

    .line 182
    .line 183
    iget-object v13, v3, Li6/k;->b:Landroid/graphics/Bitmap$Config;

    .line 184
    .line 185
    iget-boolean v9, v9, LZ5/j;->a:Z

    .line 186
    .line 187
    if-nez v9, :cond_5

    .line 188
    .line 189
    if-lez v8, :cond_7

    .line 190
    .line 191
    :cond_5
    if-eqz v13, :cond_6

    .line 192
    .line 193
    sget-object v14, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 194
    .line 195
    if-ne v13, v14, :cond_7

    .line 196
    .line 197
    :cond_6
    sget-object v13, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 198
    .line 199
    :cond_7
    iget-boolean v14, v3, Li6/k;->g:Z

    .line 200
    .line 201
    if-eqz v14, :cond_8

    .line 202
    .line 203
    sget-object v14, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 204
    .line 205
    if-ne v13, v14, :cond_8

    .line 206
    .line 207
    iget-object v14, v1, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 208
    .line 209
    const-string v15, "image/jpeg"

    .line 210
    .line 211
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v14

    .line 215
    if-eqz v14, :cond_8

    .line 216
    .line 217
    sget-object v13, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 218
    .line 219
    :cond_8
    iget-object v14, v1, Landroid/graphics/BitmapFactory$Options;->outConfig:Landroid/graphics/Bitmap$Config;

    .line 220
    .line 221
    sget-object v15, Landroid/graphics/Bitmap$Config;->RGBA_F16:Landroid/graphics/Bitmap$Config;

    .line 222
    .line 223
    if-ne v14, v15, :cond_9

    .line 224
    .line 225
    sget-object v14, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 226
    .line 227
    if-eq v13, v14, :cond_9

    .line 228
    .line 229
    move-object v13, v15

    .line 230
    :cond_9
    iput-object v13, v1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 231
    .line 232
    invoke-virtual {v4}, LZ5/p;->a()LZ5/p$a;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    instance-of v13, v4, LZ5/s;

    .line 237
    .line 238
    iget-object v14, v3, Li6/k;->a:Landroid/content/Context;

    .line 239
    .line 240
    iget-object v15, v3, Li6/k;->d:Lj6/g;

    .line 241
    .line 242
    if-eqz v13, :cond_a

    .line 243
    .line 244
    sget-object v13, Lj6/g;->c:Lj6/g;

    .line 245
    .line 246
    invoke-static {v15, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v13

    .line 250
    if-eqz v13, :cond_a

    .line 251
    .line 252
    iput v0, v1, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 253
    .line 254
    iput-boolean v0, v1, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 255
    .line 256
    check-cast v4, LZ5/s;

    .line 257
    .line 258
    iget v3, v4, LZ5/s;->a:I

    .line 259
    .line 260
    iput v3, v1, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 261
    .line 262
    invoke-virtual {v14}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    iget v3, v3, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 271
    .line 272
    iput v3, v1, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 273
    .line 274
    move v0, v7

    .line 275
    goto/16 :goto_10

    .line 276
    .line 277
    :cond_a
    iget v4, v1, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 278
    .line 279
    if-lez v4, :cond_b

    .line 280
    .line 281
    iget v13, v1, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 282
    .line 283
    if-gtz v13, :cond_c

    .line 284
    .line 285
    :cond_b
    move v4, v0

    .line 286
    goto/16 :goto_f

    .line 287
    .line 288
    :cond_c
    if-eq v8, v11, :cond_e

    .line 289
    .line 290
    if-ne v8, v10, :cond_d

    .line 291
    .line 292
    goto :goto_4

    .line 293
    :cond_d
    move v6, v4

    .line 294
    goto :goto_5

    .line 295
    :cond_e
    :goto_4
    move v6, v13

    .line 296
    :goto_5
    if-eq v8, v11, :cond_10

    .line 297
    .line 298
    if-ne v8, v10, :cond_f

    .line 299
    .line 300
    goto :goto_6

    .line 301
    :cond_f
    move v4, v13

    .line 302
    :cond_10
    :goto_6
    sget-object v13, Lj6/g;->c:Lj6/g;

    .line 303
    .line 304
    invoke-static {v15, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v16

    .line 308
    iget-object v10, v3, Li6/k;->e:Lj6/f;

    .line 309
    .line 310
    if-eqz v16, :cond_11

    .line 311
    .line 312
    move v11, v6

    .line 313
    goto :goto_7

    .line 314
    :cond_11
    iget-object v11, v15, Lj6/g;->a:Lj6/a;

    .line 315
    .line 316
    invoke-static {v11, v10}, Ln6/g;->e(Lj6/a;Lj6/f;)I

    .line 317
    .line 318
    .line 319
    move-result v11

    .line 320
    :goto_7
    invoke-static {v15, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v13

    .line 324
    if-eqz v13, :cond_12

    .line 325
    .line 326
    move v13, v4

    .line 327
    goto :goto_8

    .line 328
    :cond_12
    iget-object v13, v15, Lj6/g;->b:Lj6/a;

    .line 329
    .line 330
    invoke-static {v13, v10}, Ln6/g;->e(Lj6/a;Lj6/f;)I

    .line 331
    .line 332
    .line 333
    move-result v13

    .line 334
    :goto_8
    div-int v15, v6, v11

    .line 335
    .line 336
    invoke-static {v15}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 337
    .line 338
    .line 339
    move-result v15

    .line 340
    div-int v17, v4, v13

    .line 341
    .line 342
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 343
    .line 344
    .line 345
    move-result v7

    .line 346
    sget-object v17, LZ5/h$a;->a:[I

    .line 347
    .line 348
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 349
    .line 350
    .line 351
    move-result v18

    .line 352
    aget v12, v17, v18

    .line 353
    .line 354
    if-eq v12, v0, :cond_14

    .line 355
    .line 356
    const/4 v0, 0x2

    .line 357
    if-ne v12, v0, :cond_13

    .line 358
    .line 359
    invoke-static {v15, v7}, Ljava/lang/Math;->max(II)I

    .line 360
    .line 361
    .line 362
    move-result v0

    .line 363
    :goto_9
    const/4 v7, 0x1

    .line 364
    goto :goto_a

    .line 365
    :cond_13
    new-instance v0, Lai/n;

    .line 366
    .line 367
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 368
    .line 369
    .line 370
    throw v0

    .line 371
    :cond_14
    invoke-static {v15, v7}, Ljava/lang/Math;->min(II)I

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    goto :goto_9

    .line 376
    :goto_a
    if-ge v0, v7, :cond_15

    .line 377
    .line 378
    const/4 v0, 0x1

    .line 379
    :cond_15
    iput v0, v1, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 380
    .line 381
    int-to-double v6, v6

    .line 382
    move-wide/from16 v19, v6

    .line 383
    .line 384
    int-to-double v6, v0

    .line 385
    div-double v19, v19, v6

    .line 386
    .line 387
    move-wide/from16 v21, v6

    .line 388
    .line 389
    int-to-double v6, v4

    .line 390
    div-double v6, v6, v21

    .line 391
    .line 392
    int-to-double v11, v11

    .line 393
    move-wide/from16 v21, v6

    .line 394
    .line 395
    int-to-double v6, v13

    .line 396
    div-double v11, v11, v19

    .line 397
    .line 398
    div-double v6, v6, v21

    .line 399
    .line 400
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    aget v0, v17, v0

    .line 405
    .line 406
    const/4 v4, 0x1

    .line 407
    if-eq v0, v4, :cond_17

    .line 408
    .line 409
    const/4 v4, 0x2

    .line 410
    if-ne v0, v4, :cond_16

    .line 411
    .line 412
    invoke-static {v11, v12, v6, v7}, Ljava/lang/Math;->min(DD)D

    .line 413
    .line 414
    .line 415
    move-result-wide v6

    .line 416
    goto :goto_b

    .line 417
    :cond_16
    new-instance v0, Lai/n;

    .line 418
    .line 419
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 420
    .line 421
    .line 422
    throw v0

    .line 423
    :cond_17
    invoke-static {v11, v12, v6, v7}, Ljava/lang/Math;->max(DD)D

    .line 424
    .line 425
    .line 426
    move-result-wide v6

    .line 427
    :goto_b
    iget-boolean v0, v3, Li6/k;->f:Z

    .line 428
    .line 429
    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    .line 430
    .line 431
    if-eqz v0, :cond_18

    .line 432
    .line 433
    cmpl-double v0, v6, v3

    .line 434
    .line 435
    if-lez v0, :cond_18

    .line 436
    .line 437
    move-wide v6, v3

    .line 438
    :cond_18
    cmpg-double v0, v6, v3

    .line 439
    .line 440
    if-nez v0, :cond_19

    .line 441
    .line 442
    const/4 v0, 0x1

    .line 443
    :goto_c
    const/16 v18, 0x1

    .line 444
    .line 445
    goto :goto_d

    .line 446
    :cond_19
    const/4 v0, 0x0

    .line 447
    goto :goto_c

    .line 448
    :goto_d
    xor-int/lit8 v10, v0, 0x1

    .line 449
    .line 450
    iput-boolean v10, v1, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 451
    .line 452
    if-nez v0, :cond_1a

    .line 453
    .line 454
    cmpl-double v0, v6, v3

    .line 455
    .line 456
    const v3, 0x7fffffff

    .line 457
    .line 458
    .line 459
    if-lez v0, :cond_1b

    .line 460
    .line 461
    int-to-double v10, v3

    .line 462
    div-double/2addr v10, v6

    .line 463
    invoke-static {v10, v11}, Lqi/a;->a(D)I

    .line 464
    .line 465
    .line 466
    move-result v0

    .line 467
    iput v0, v1, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 468
    .line 469
    iput v3, v1, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 470
    .line 471
    :cond_1a
    :goto_e
    const/4 v0, 0x0

    .line 472
    goto :goto_10

    .line 473
    :cond_1b
    iput v3, v1, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 474
    .line 475
    int-to-double v3, v3

    .line 476
    mul-double/2addr v3, v6

    .line 477
    invoke-static {v3, v4}, Lqi/a;->a(D)I

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    iput v0, v1, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 482
    .line 483
    goto :goto_e

    .line 484
    :goto_f
    iput v4, v1, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 485
    .line 486
    const/4 v0, 0x0

    .line 487
    iput-boolean v0, v1, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 488
    .line 489
    :goto_10
    :try_start_0
    new-instance v3, Lwk/C$a;

    .line 490
    .line 491
    invoke-direct {v3, v5}, Lwk/C$a;-><init>(Lwk/C;)V

    .line 492
    .line 493
    .line 494
    const/4 v4, 0x0

    .line 495
    invoke-static {v3, v4, v1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 496
    .line 497
    .line 498
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 499
    invoke-virtual {v5}, Lwk/C;->close()V

    .line 500
    .line 501
    .line 502
    iget-object v2, v2, LZ5/b$a;->b:Ljava/lang/Exception;

    .line 503
    .line 504
    if-nez v2, :cond_28

    .line 505
    .line 506
    if-eqz v3, :cond_27

    .line 507
    .line 508
    invoke-virtual {v14}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 509
    .line 510
    .line 511
    move-result-object v2

    .line 512
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 513
    .line 514
    .line 515
    move-result-object v2

    .line 516
    iget v2, v2, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 517
    .line 518
    invoke-virtual {v3, v2}, Landroid/graphics/Bitmap;->setDensity(I)V

    .line 519
    .line 520
    .line 521
    if-nez v9, :cond_1c

    .line 522
    .line 523
    if-lez v8, :cond_24

    .line 524
    .line 525
    :cond_1c
    new-instance v2, Landroid/graphics/Matrix;

    .line 526
    .line 527
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 531
    .line 532
    .line 533
    move-result v4

    .line 534
    int-to-float v4, v4

    .line 535
    const/high16 v5, 0x40000000    # 2.0f

    .line 536
    .line 537
    div-float/2addr v4, v5

    .line 538
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 539
    .line 540
    .line 541
    move-result v6

    .line 542
    int-to-float v6, v6

    .line 543
    div-float/2addr v6, v5

    .line 544
    if-eqz v9, :cond_1d

    .line 545
    .line 546
    const/high16 v5, -0x40800000    # -1.0f

    .line 547
    .line 548
    const/high16 v7, 0x3f800000    # 1.0f

    .line 549
    .line 550
    invoke-virtual {v2, v5, v7, v4, v6}, Landroid/graphics/Matrix;->postScale(FFFF)Z

    .line 551
    .line 552
    .line 553
    :cond_1d
    if-lez v8, :cond_1e

    .line 554
    .line 555
    int-to-float v5, v8

    .line 556
    invoke-virtual {v2, v5, v4, v6}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 557
    .line 558
    .line 559
    :cond_1e
    new-instance v4, Landroid/graphics/RectF;

    .line 560
    .line 561
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 562
    .line 563
    .line 564
    move-result v5

    .line 565
    int-to-float v5, v5

    .line 566
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 567
    .line 568
    .line 569
    move-result v6

    .line 570
    int-to-float v6, v6

    .line 571
    const/4 v7, 0x0

    .line 572
    invoke-direct {v4, v7, v7, v5, v6}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 573
    .line 574
    .line 575
    invoke-virtual {v2, v4}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 576
    .line 577
    .line 578
    iget v5, v4, Landroid/graphics/RectF;->left:F

    .line 579
    .line 580
    cmpg-float v6, v5, v7

    .line 581
    .line 582
    if-nez v6, :cond_1f

    .line 583
    .line 584
    iget v6, v4, Landroid/graphics/RectF;->top:F

    .line 585
    .line 586
    cmpg-float v6, v6, v7

    .line 587
    .line 588
    if-nez v6, :cond_1f

    .line 589
    .line 590
    :goto_11
    const/16 v4, 0x5a

    .line 591
    .line 592
    goto :goto_12

    .line 593
    :cond_1f
    neg-float v5, v5

    .line 594
    iget v4, v4, Landroid/graphics/RectF;->top:F

    .line 595
    .line 596
    neg-float v4, v4

    .line 597
    invoke-virtual {v2, v5, v4}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 598
    .line 599
    .line 600
    goto :goto_11

    .line 601
    :goto_12
    if-eq v8, v4, :cond_22

    .line 602
    .line 603
    const/16 v4, 0x10e

    .line 604
    .line 605
    if-ne v8, v4, :cond_20

    .line 606
    .line 607
    goto :goto_13

    .line 608
    :cond_20
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 609
    .line 610
    .line 611
    move-result v4

    .line 612
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 613
    .line 614
    .line 615
    move-result v5

    .line 616
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 617
    .line 618
    .line 619
    move-result-object v6

    .line 620
    if-nez v6, :cond_21

    .line 621
    .line 622
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 623
    .line 624
    :cond_21
    invoke-static {v4, v5, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 625
    .line 626
    .line 627
    move-result-object v4

    .line 628
    goto :goto_14

    .line 629
    :cond_22
    :goto_13
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 630
    .line 631
    .line 632
    move-result v4

    .line 633
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 634
    .line 635
    .line 636
    move-result v5

    .line 637
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 638
    .line 639
    .line 640
    move-result-object v6

    .line 641
    if-nez v6, :cond_23

    .line 642
    .line 643
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 644
    .line 645
    :cond_23
    invoke-static {v4, v5, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 646
    .line 647
    .line 648
    move-result-object v4

    .line 649
    :goto_14
    new-instance v5, Landroid/graphics/Canvas;

    .line 650
    .line 651
    invoke-direct {v5, v4}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 652
    .line 653
    .line 654
    sget-object v6, LZ5/m;->a:Landroid/graphics/Paint;

    .line 655
    .line 656
    invoke-virtual {v5, v3, v2, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 657
    .line 658
    .line 659
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    .line 660
    .line 661
    .line 662
    move-object v3, v4

    .line 663
    :cond_24
    new-instance v2, LZ5/g;

    .line 664
    .line 665
    invoke-virtual {v14}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 666
    .line 667
    .line 668
    move-result-object v4

    .line 669
    new-instance v5, Landroid/graphics/drawable/BitmapDrawable;

    .line 670
    .line 671
    invoke-direct {v5, v4, v3}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 672
    .line 673
    .line 674
    iget v3, v1, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 675
    .line 676
    const/4 v4, 0x1

    .line 677
    if-gt v3, v4, :cond_25

    .line 678
    .line 679
    iget-boolean v1, v1, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 680
    .line 681
    if-eqz v1, :cond_26

    .line 682
    .line 683
    :cond_25
    move v0, v4

    .line 684
    :cond_26
    invoke-direct {v2, v5, v0}, LZ5/g;-><init>(Landroid/graphics/drawable/BitmapDrawable;Z)V

    .line 685
    .line 686
    .line 687
    return-object v2

    .line 688
    :cond_27
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 689
    .line 690
    const-string v1, "BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it\'s not encoded as a valid image format."

    .line 691
    .line 692
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 693
    .line 694
    .line 695
    throw v0

    .line 696
    :cond_28
    throw v2

    .line 697
    :catchall_0
    move-exception v0

    .line 698
    move-object v1, v0

    .line 699
    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 700
    :catchall_1
    move-exception v0

    .line 701
    invoke-static {v5, v1}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 702
    .line 703
    .line 704
    throw v0

    .line 705
    :cond_29
    throw v8

    .line 706
    :cond_2a
    throw v7

    .line 707
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
