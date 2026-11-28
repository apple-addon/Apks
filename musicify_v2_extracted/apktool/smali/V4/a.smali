.class public final LV4/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV4/a$b;
    }
.end annotation


# static fields
.field public static final f:LV4/a$a;


# instance fields
.field public final a:[I

.field public final b:[I

.field public final c:Ljava/util/ArrayList;

.field public final d:[LV4/b$c;

.field public final e:[F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LV4/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LV4/a;->f:LV4/a$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>([II[LV4/b$c;)V
    .locals 18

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
    const/4 v3, 0x5

    .line 8
    const/4 v4, 0x1

    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 v5, 0x3

    .line 13
    new-array v5, v5, [F

    .line 14
    .line 15
    iput-object v5, v0, LV4/a;->e:[F

    .line 16
    .line 17
    move-object/from16 v5, p3

    .line 18
    .line 19
    iput-object v5, v0, LV4/a;->d:[LV4/b$c;

    .line 20
    .line 21
    const v5, 0x8000

    .line 22
    .line 23
    .line 24
    new-array v6, v5, [I

    .line 25
    .line 26
    iput-object v6, v0, LV4/a;->b:[I

    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    move v8, v7

    .line 30
    :goto_0
    array-length v9, v1

    .line 31
    const/16 v10, 0x8

    .line 32
    .line 33
    if-ge v8, v9, :cond_0

    .line 34
    .line 35
    aget v9, v1, v8

    .line 36
    .line 37
    invoke-static {v9}, Landroid/graphics/Color;->red(I)I

    .line 38
    .line 39
    .line 40
    move-result v11

    .line 41
    invoke-static {v11, v10, v3}, LV4/a;->b(III)I

    .line 42
    .line 43
    .line 44
    move-result v11

    .line 45
    invoke-static {v9}, Landroid/graphics/Color;->green(I)I

    .line 46
    .line 47
    .line 48
    move-result v12

    .line 49
    invoke-static {v12, v10, v3}, LV4/a;->b(III)I

    .line 50
    .line 51
    .line 52
    move-result v12

    .line 53
    invoke-static {v9}, Landroid/graphics/Color;->blue(I)I

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    invoke-static {v9, v10, v3}, LV4/a;->b(III)I

    .line 58
    .line 59
    .line 60
    move-result v9

    .line 61
    shl-int/lit8 v10, v11, 0xa

    .line 62
    .line 63
    shl-int/lit8 v11, v12, 0x5

    .line 64
    .line 65
    or-int/2addr v10, v11

    .line 66
    or-int/2addr v9, v10

    .line 67
    aput v9, v1, v8

    .line 68
    .line 69
    aget v10, v6, v9

    .line 70
    .line 71
    add-int/2addr v10, v4

    .line 72
    aput v10, v6, v9

    .line 73
    .line 74
    add-int/2addr v8, v4

    .line 75
    goto :goto_0

    .line 76
    :cond_0
    move v1, v7

    .line 77
    move v8, v1

    .line 78
    :goto_1
    if-ge v1, v5, :cond_4

    .line 79
    .line 80
    aget v9, v6, v1

    .line 81
    .line 82
    if-lez v9, :cond_2

    .line 83
    .line 84
    shr-int/lit8 v9, v1, 0xa

    .line 85
    .line 86
    and-int/lit8 v9, v9, 0x1f

    .line 87
    .line 88
    shr-int/lit8 v11, v1, 0x5

    .line 89
    .line 90
    and-int/lit8 v11, v11, 0x1f

    .line 91
    .line 92
    and-int/lit8 v12, v1, 0x1f

    .line 93
    .line 94
    invoke-static {v9, v3, v10}, LV4/a;->b(III)I

    .line 95
    .line 96
    .line 97
    move-result v9

    .line 98
    invoke-static {v11, v3, v10}, LV4/a;->b(III)I

    .line 99
    .line 100
    .line 101
    move-result v11

    .line 102
    invoke-static {v12, v3, v10}, LV4/a;->b(III)I

    .line 103
    .line 104
    .line 105
    move-result v12

    .line 106
    invoke-static {v9, v11, v12}, Landroid/graphics/Color;->rgb(III)I

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    sget-object v11, Ln2/a;->a:Ljava/lang/ThreadLocal;

    .line 111
    .line 112
    invoke-static {v9}, Landroid/graphics/Color;->red(I)I

    .line 113
    .line 114
    .line 115
    move-result v11

    .line 116
    invoke-static {v9}, Landroid/graphics/Color;->green(I)I

    .line 117
    .line 118
    .line 119
    move-result v12

    .line 120
    invoke-static {v9}, Landroid/graphics/Color;->blue(I)I

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    iget-object v13, v0, LV4/a;->e:[F

    .line 125
    .line 126
    invoke-static {v11, v12, v9, v13}, Ln2/a;->a(III[F)V

    .line 127
    .line 128
    .line 129
    iget-object v9, v0, LV4/a;->d:[LV4/b$c;

    .line 130
    .line 131
    if-eqz v9, :cond_2

    .line 132
    .line 133
    array-length v11, v9

    .line 134
    if-lez v11, :cond_2

    .line 135
    .line 136
    array-length v11, v9

    .line 137
    move v12, v7

    .line 138
    :goto_2
    if-ge v12, v11, :cond_2

    .line 139
    .line 140
    aget-object v14, v9, v12

    .line 141
    .line 142
    invoke-interface {v14, v13}, LV4/b$c;->a([F)Z

    .line 143
    .line 144
    .line 145
    move-result v14

    .line 146
    if-nez v14, :cond_1

    .line 147
    .line 148
    aput v7, v6, v1

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_1
    add-int/2addr v12, v4

    .line 152
    goto :goto_2

    .line 153
    :cond_2
    :goto_3
    aget v9, v6, v1

    .line 154
    .line 155
    if-lez v9, :cond_3

    .line 156
    .line 157
    add-int/2addr v8, v4

    .line 158
    :cond_3
    add-int/2addr v1, v4

    .line 159
    goto :goto_1

    .line 160
    :cond_4
    new-array v1, v8, [I

    .line 161
    .line 162
    iput-object v1, v0, LV4/a;->a:[I

    .line 163
    .line 164
    move v9, v7

    .line 165
    move v11, v9

    .line 166
    :goto_4
    if-ge v9, v5, :cond_6

    .line 167
    .line 168
    aget v12, v6, v9

    .line 169
    .line 170
    if-lez v12, :cond_5

    .line 171
    .line 172
    add-int/lit8 v12, v11, 0x1

    .line 173
    .line 174
    aput v9, v1, v11

    .line 175
    .line 176
    move v11, v12

    .line 177
    :cond_5
    add-int/2addr v9, v4

    .line 178
    goto :goto_4

    .line 179
    :cond_6
    if-gt v8, v2, :cond_8

    .line 180
    .line 181
    new-instance v2, Ljava/util/ArrayList;

    .line 182
    .line 183
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 184
    .line 185
    .line 186
    iput-object v2, v0, LV4/a;->c:Ljava/util/ArrayList;

    .line 187
    .line 188
    :goto_5
    if-ge v7, v8, :cond_7

    .line 189
    .line 190
    aget v2, v1, v7

    .line 191
    .line 192
    iget-object v5, v0, LV4/a;->c:Ljava/util/ArrayList;

    .line 193
    .line 194
    new-instance v9, LV4/b$d;

    .line 195
    .line 196
    shr-int/lit8 v11, v2, 0xa

    .line 197
    .line 198
    and-int/lit8 v11, v11, 0x1f

    .line 199
    .line 200
    shr-int/lit8 v12, v2, 0x5

    .line 201
    .line 202
    and-int/lit8 v12, v12, 0x1f

    .line 203
    .line 204
    and-int/lit8 v13, v2, 0x1f

    .line 205
    .line 206
    invoke-static {v11, v3, v10}, LV4/a;->b(III)I

    .line 207
    .line 208
    .line 209
    move-result v11

    .line 210
    invoke-static {v12, v3, v10}, LV4/a;->b(III)I

    .line 211
    .line 212
    .line 213
    move-result v12

    .line 214
    invoke-static {v13, v3, v10}, LV4/a;->b(III)I

    .line 215
    .line 216
    .line 217
    move-result v13

    .line 218
    invoke-static {v11, v12, v13}, Landroid/graphics/Color;->rgb(III)I

    .line 219
    .line 220
    .line 221
    move-result v11

    .line 222
    aget v2, v6, v2

    .line 223
    .line 224
    invoke-direct {v9, v11, v2}, LV4/b$d;-><init>(II)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    add-int/2addr v7, v4

    .line 231
    goto :goto_5

    .line 232
    :cond_7
    return-void

    .line 233
    :cond_8
    new-instance v1, Ljava/util/PriorityQueue;

    .line 234
    .line 235
    sget-object v5, LV4/a;->f:LV4/a$a;

    .line 236
    .line 237
    invoke-direct {v1, v2, v5}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    .line 238
    .line 239
    .line 240
    new-instance v5, LV4/a$b;

    .line 241
    .line 242
    iget-object v6, v0, LV4/a;->a:[I

    .line 243
    .line 244
    array-length v6, v6

    .line 245
    sub-int/2addr v6, v4

    .line 246
    invoke-direct {v5, v0, v7, v6}, LV4/a$b;-><init>(LV4/a;II)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v1, v5}, Ljava/util/PriorityQueue;->offer(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    :goto_6
    invoke-virtual {v1}, Ljava/util/PriorityQueue;->size()I

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    if-ge v5, v2, :cond_e

    .line 257
    .line 258
    invoke-virtual {v1}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    check-cast v5, LV4/a$b;

    .line 263
    .line 264
    if-eqz v5, :cond_e

    .line 265
    .line 266
    iget v6, v5, LV4/a$b;->b:I

    .line 267
    .line 268
    add-int/lit8 v8, v6, 0x1

    .line 269
    .line 270
    iget v9, v5, LV4/a$b;->a:I

    .line 271
    .line 272
    sub-int/2addr v8, v9

    .line 273
    if-le v8, v4, :cond_e

    .line 274
    .line 275
    add-int/lit8 v8, v6, 0x1

    .line 276
    .line 277
    sub-int/2addr v8, v9

    .line 278
    if-le v8, v4, :cond_d

    .line 279
    .line 280
    iget v8, v5, LV4/a$b;->e:I

    .line 281
    .line 282
    iget v11, v5, LV4/a$b;->d:I

    .line 283
    .line 284
    sub-int/2addr v8, v11

    .line 285
    iget v11, v5, LV4/a$b;->g:I

    .line 286
    .line 287
    iget v12, v5, LV4/a$b;->f:I

    .line 288
    .line 289
    sub-int/2addr v11, v12

    .line 290
    iget v12, v5, LV4/a$b;->i:I

    .line 291
    .line 292
    iget v13, v5, LV4/a$b;->h:I

    .line 293
    .line 294
    sub-int/2addr v12, v13

    .line 295
    if-lt v8, v11, :cond_9

    .line 296
    .line 297
    if-lt v8, v12, :cond_9

    .line 298
    .line 299
    const/4 v8, -0x3

    .line 300
    goto :goto_7

    .line 301
    :cond_9
    if-lt v11, v8, :cond_a

    .line 302
    .line 303
    if-lt v11, v12, :cond_a

    .line 304
    .line 305
    const/4 v8, -0x2

    .line 306
    goto :goto_7

    .line 307
    :cond_a
    const/4 v8, -0x1

    .line 308
    :goto_7
    iget-object v11, v5, LV4/a$b;->j:LV4/a;

    .line 309
    .line 310
    iget-object v12, v11, LV4/a;->a:[I

    .line 311
    .line 312
    invoke-static {v8, v12, v9, v6}, LV4/a;->a(I[III)V

    .line 313
    .line 314
    .line 315
    iget v6, v5, LV4/a$b;->b:I

    .line 316
    .line 317
    add-int/2addr v6, v4

    .line 318
    invoke-static {v12, v9, v6}, Ljava/util/Arrays;->sort([III)V

    .line 319
    .line 320
    .line 321
    iget v6, v5, LV4/a$b;->b:I

    .line 322
    .line 323
    invoke-static {v8, v12, v9, v6}, LV4/a;->a(I[III)V

    .line 324
    .line 325
    .line 326
    iget v6, v5, LV4/a$b;->c:I

    .line 327
    .line 328
    div-int/lit8 v6, v6, 0x2

    .line 329
    .line 330
    move v13, v7

    .line 331
    move v8, v9

    .line 332
    :goto_8
    iget v14, v5, LV4/a$b;->b:I

    .line 333
    .line 334
    if-gt v8, v14, :cond_c

    .line 335
    .line 336
    aget v15, v12, v8

    .line 337
    .line 338
    move/from16 v16, v4

    .line 339
    .line 340
    iget-object v4, v11, LV4/a;->b:[I

    .line 341
    .line 342
    aget v4, v4, v15

    .line 343
    .line 344
    add-int/2addr v13, v4

    .line 345
    if-lt v13, v6, :cond_b

    .line 346
    .line 347
    add-int/lit8 v14, v14, -0x1

    .line 348
    .line 349
    invoke-static {v14, v8}, Ljava/lang/Math;->min(II)I

    .line 350
    .line 351
    .line 352
    move-result v9

    .line 353
    goto :goto_9

    .line 354
    :cond_b
    add-int/lit8 v8, v8, 0x1

    .line 355
    .line 356
    move/from16 v4, v16

    .line 357
    .line 358
    goto :goto_8

    .line 359
    :cond_c
    move/from16 v16, v4

    .line 360
    .line 361
    :goto_9
    new-instance v4, LV4/a$b;

    .line 362
    .line 363
    add-int/lit8 v6, v9, 0x1

    .line 364
    .line 365
    iget v8, v5, LV4/a$b;->b:I

    .line 366
    .line 367
    invoke-direct {v4, v11, v6, v8}, LV4/a$b;-><init>(LV4/a;II)V

    .line 368
    .line 369
    .line 370
    iput v9, v5, LV4/a$b;->b:I

    .line 371
    .line 372
    invoke-virtual {v5}, LV4/a$b;->a()V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v1, v4}, Ljava/util/PriorityQueue;->offer(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    invoke-virtual {v1, v5}, Ljava/util/PriorityQueue;->offer(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move/from16 v4, v16

    .line 382
    .line 383
    goto/16 :goto_6

    .line 384
    .line 385
    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 386
    .line 387
    const-string v1, "Can not split a box with only 1 color"

    .line 388
    .line 389
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    throw v0

    .line 393
    :cond_e
    move/from16 v16, v4

    .line 394
    .line 395
    new-instance v2, Ljava/util/ArrayList;

    .line 396
    .line 397
    invoke-virtual {v1}, Ljava/util/PriorityQueue;->size()I

    .line 398
    .line 399
    .line 400
    move-result v4

    .line 401
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v1}, Ljava/util/PriorityQueue;->iterator()Ljava/util/Iterator;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 409
    .line 410
    .line 411
    move-result v4

    .line 412
    if-eqz v4, :cond_12

    .line 413
    .line 414
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v4

    .line 418
    check-cast v4, LV4/a$b;

    .line 419
    .line 420
    iget-object v5, v4, LV4/a$b;->j:LV4/a;

    .line 421
    .line 422
    iget-object v6, v5, LV4/a;->a:[I

    .line 423
    .line 424
    iget v8, v4, LV4/a$b;->a:I

    .line 425
    .line 426
    move v9, v7

    .line 427
    move v11, v9

    .line 428
    move v12, v11

    .line 429
    move v13, v12

    .line 430
    :goto_b
    iget v14, v4, LV4/a$b;->b:I

    .line 431
    .line 432
    if-gt v8, v14, :cond_f

    .line 433
    .line 434
    aget v14, v6, v8

    .line 435
    .line 436
    iget-object v15, v5, LV4/a;->b:[I

    .line 437
    .line 438
    aget v15, v15, v14

    .line 439
    .line 440
    add-int/2addr v11, v15

    .line 441
    shr-int/lit8 v17, v14, 0xa

    .line 442
    .line 443
    and-int/lit8 v17, v17, 0x1f

    .line 444
    .line 445
    mul-int v17, v17, v15

    .line 446
    .line 447
    add-int v9, v17, v9

    .line 448
    .line 449
    shr-int/lit8 v17, v14, 0x5

    .line 450
    .line 451
    and-int/lit8 v17, v17, 0x1f

    .line 452
    .line 453
    mul-int v17, v17, v15

    .line 454
    .line 455
    add-int v12, v17, v12

    .line 456
    .line 457
    and-int/lit8 v14, v14, 0x1f

    .line 458
    .line 459
    mul-int/2addr v15, v14

    .line 460
    add-int/2addr v13, v15

    .line 461
    add-int/lit8 v8, v8, 0x1

    .line 462
    .line 463
    goto :goto_b

    .line 464
    :cond_f
    int-to-float v4, v9

    .line 465
    int-to-float v5, v11

    .line 466
    div-float/2addr v4, v5

    .line 467
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 468
    .line 469
    .line 470
    move-result v4

    .line 471
    int-to-float v6, v12

    .line 472
    div-float/2addr v6, v5

    .line 473
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 474
    .line 475
    .line 476
    move-result v6

    .line 477
    int-to-float v8, v13

    .line 478
    div-float/2addr v8, v5

    .line 479
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 480
    .line 481
    .line 482
    move-result v5

    .line 483
    new-instance v8, LV4/b$d;

    .line 484
    .line 485
    invoke-static {v4, v3, v10}, LV4/a;->b(III)I

    .line 486
    .line 487
    .line 488
    move-result v4

    .line 489
    invoke-static {v6, v3, v10}, LV4/a;->b(III)I

    .line 490
    .line 491
    .line 492
    move-result v6

    .line 493
    invoke-static {v5, v3, v10}, LV4/a;->b(III)I

    .line 494
    .line 495
    .line 496
    move-result v5

    .line 497
    invoke-static {v4, v6, v5}, Landroid/graphics/Color;->rgb(III)I

    .line 498
    .line 499
    .line 500
    move-result v4

    .line 501
    invoke-direct {v8, v4, v11}, LV4/b$d;-><init>(II)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v8}, LV4/b$d;->b()[F

    .line 505
    .line 506
    .line 507
    move-result-object v4

    .line 508
    iget-object v5, v0, LV4/a;->d:[LV4/b$c;

    .line 509
    .line 510
    if-eqz v5, :cond_11

    .line 511
    .line 512
    array-length v6, v5

    .line 513
    if-lez v6, :cond_11

    .line 514
    .line 515
    array-length v6, v5

    .line 516
    move v9, v7

    .line 517
    :goto_c
    if-ge v9, v6, :cond_11

    .line 518
    .line 519
    aget-object v11, v5, v9

    .line 520
    .line 521
    invoke-interface {v11, v4}, LV4/b$c;->a([F)Z

    .line 522
    .line 523
    .line 524
    move-result v11

    .line 525
    if-nez v11, :cond_10

    .line 526
    .line 527
    goto :goto_a

    .line 528
    :cond_10
    add-int/lit8 v9, v9, 0x1

    .line 529
    .line 530
    goto :goto_c

    .line 531
    :cond_11
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 532
    .line 533
    .line 534
    goto :goto_a

    .line 535
    :cond_12
    iput-object v2, v0, LV4/a;->c:Ljava/util/ArrayList;

    .line 536
    .line 537
    return-void
.end method

.method public static a(I[III)V
    .locals 2

    .line 1
    const/4 v0, -0x2

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    :goto_0
    if-gt p2, p3, :cond_2

    .line 9
    .line 10
    aget p0, p1, p2

    .line 11
    .line 12
    and-int/lit8 v0, p0, 0x1f

    .line 13
    .line 14
    shl-int/lit8 v0, v0, 0xa

    .line 15
    .line 16
    shr-int/lit8 v1, p0, 0x5

    .line 17
    .line 18
    and-int/lit8 v1, v1, 0x1f

    .line 19
    .line 20
    shl-int/lit8 v1, v1, 0x5

    .line 21
    .line 22
    or-int/2addr v0, v1

    .line 23
    shr-int/lit8 p0, p0, 0xa

    .line 24
    .line 25
    and-int/lit8 p0, p0, 0x1f

    .line 26
    .line 27
    or-int/2addr p0, v0

    .line 28
    aput p0, p1, p2

    .line 29
    .line 30
    add-int/lit8 p2, p2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    :goto_1
    if-gt p2, p3, :cond_2

    .line 34
    .line 35
    aget p0, p1, p2

    .line 36
    .line 37
    shr-int/lit8 v0, p0, 0x5

    .line 38
    .line 39
    and-int/lit8 v0, v0, 0x1f

    .line 40
    .line 41
    shl-int/lit8 v0, v0, 0xa

    .line 42
    .line 43
    shr-int/lit8 v1, p0, 0xa

    .line 44
    .line 45
    and-int/lit8 v1, v1, 0x1f

    .line 46
    .line 47
    shl-int/lit8 v1, v1, 0x5

    .line 48
    .line 49
    or-int/2addr v0, v1

    .line 50
    and-int/lit8 p0, p0, 0x1f

    .line 51
    .line 52
    or-int/2addr p0, v0

    .line 53
    aput p0, p1, p2

    .line 54
    .line 55
    add-int/lit8 p2, p2, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_2
    return-void
.end method

.method public static b(III)I
    .locals 0

    .line 1
    if-le p2, p1, :cond_0

    .line 2
    .line 3
    sub-int p1, p2, p1

    .line 4
    .line 5
    shl-int/2addr p0, p1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sub-int/2addr p1, p2

    .line 8
    shr-int/2addr p0, p1

    .line 9
    :goto_0
    const/4 p1, 0x1

    .line 10
    shl-int p2, p1, p2

    .line 11
    .line 12
    sub-int/2addr p2, p1

    .line 13
    and-int/2addr p0, p2

    .line 14
    return p0
.end method
