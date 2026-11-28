.class public final LG4/J$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LG4/C;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG4/J;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final a:LC3/I;

.field public final b:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "LG4/K;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Landroid/util/SparseIntArray;

.field public final d:I

.field public final synthetic e:LG4/J;


# direct methods
.method public constructor <init>(LG4/J;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG4/J$b;->e:LG4/J;

    .line 5
    .line 6
    new-instance p1, LC3/I;

    .line 7
    .line 8
    const/4 v0, 0x5

    .line 9
    new-array v1, v0, [B

    .line 10
    .line 11
    invoke-direct {p1, v1, v0}, LC3/I;-><init>([BI)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LG4/J$b;->a:LC3/I;

    .line 15
    .line 16
    new-instance p1, Landroid/util/SparseArray;

    .line 17
    .line 18
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LG4/J$b;->b:Landroid/util/SparseArray;

    .line 22
    .line 23
    new-instance p1, Landroid/util/SparseIntArray;

    .line 24
    .line 25
    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, LG4/J$b;->c:Landroid/util/SparseIntArray;

    .line 29
    .line 30
    iput p2, p0, LG4/J$b;->d:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a(LC3/U;LZ3/p;LG4/K$c;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b(LC3/K;)V
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v1}, LC3/K;->A()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x2

    .line 10
    if-eq v2, v3, :cond_0

    .line 11
    .line 12
    goto/16 :goto_13

    .line 13
    .line 14
    :cond_0
    iget-object v2, v0, LG4/J$b;->e:LG4/J;

    .line 15
    .line 16
    iget v4, v2, LG4/J;->a:I

    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    const/4 v6, 0x0

    .line 20
    iget-object v7, v2, LG4/J;->c:Ljava/util/List;

    .line 21
    .line 22
    if-eq v4, v5, :cond_2

    .line 23
    .line 24
    if-eq v4, v3, :cond_2

    .line 25
    .line 26
    iget v4, v2, LG4/J;->n:I

    .line 27
    .line 28
    if-ne v4, v5, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance v4, LC3/U;

    .line 32
    .line 33
    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    check-cast v8, LC3/U;

    .line 38
    .line 39
    invoke-virtual {v8}, LC3/U;->d()J

    .line 40
    .line 41
    .line 42
    move-result-wide v8

    .line 43
    invoke-direct {v4, v8, v9}, LC3/U;-><init>(J)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v7, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    :goto_0
    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, LC3/U;

    .line 55
    .line 56
    :goto_1
    invoke-virtual {v1}, LC3/K;->A()I

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    and-int/lit16 v7, v7, 0x80

    .line 61
    .line 62
    if-nez v7, :cond_3

    .line 63
    .line 64
    goto/16 :goto_13

    .line 65
    .line 66
    :cond_3
    invoke-virtual {v1, v5}, LC3/K;->O(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, LC3/K;->H()I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    const/4 v8, 0x3

    .line 74
    invoke-virtual {v1, v8}, LC3/K;->O(I)V

    .line 75
    .line 76
    .line 77
    iget-object v9, v0, LG4/J$b;->a:LC3/I;

    .line 78
    .line 79
    iget-object v10, v9, LC3/I;->a:[B

    .line 80
    .line 81
    invoke-virtual {v1, v10, v6, v3}, LC3/K;->k([BII)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v9, v6}, LC3/I;->m(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v9, v8}, LC3/I;->o(I)V

    .line 88
    .line 89
    .line 90
    const/16 v10, 0xd

    .line 91
    .line 92
    invoke-virtual {v9, v10}, LC3/I;->g(I)I

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    iput v11, v2, LG4/J;->t:I

    .line 97
    .line 98
    iget-object v11, v9, LC3/I;->a:[B

    .line 99
    .line 100
    invoke-virtual {v1, v11, v6, v3}, LC3/K;->k([BII)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v9, v6}, LC3/I;->m(I)V

    .line 104
    .line 105
    .line 106
    const/4 v11, 0x4

    .line 107
    invoke-virtual {v9, v11}, LC3/I;->o(I)V

    .line 108
    .line 109
    .line 110
    const/16 v12, 0xc

    .line 111
    .line 112
    invoke-virtual {v9, v12}, LC3/I;->g(I)I

    .line 113
    .line 114
    .line 115
    move-result v13

    .line 116
    invoke-virtual {v1, v13}, LC3/K;->O(I)V

    .line 117
    .line 118
    .line 119
    iget-object v13, v2, LG4/J;->f:LG4/i;

    .line 120
    .line 121
    iget v14, v2, LG4/J;->a:I

    .line 122
    .line 123
    const/16 v15, 0x2000

    .line 124
    .line 125
    const/16 v5, 0x15

    .line 126
    .line 127
    if-ne v14, v3, :cond_4

    .line 128
    .line 129
    iget-object v3, v2, LG4/J;->r:LG4/K;

    .line 130
    .line 131
    if-nez v3, :cond_4

    .line 132
    .line 133
    new-instance v16, LG4/K$b;

    .line 134
    .line 135
    sget-object v21, LC3/d0;->f:[B

    .line 136
    .line 137
    const/16 v18, 0x0

    .line 138
    .line 139
    const/16 v19, 0x0

    .line 140
    .line 141
    const/16 v17, 0x15

    .line 142
    .line 143
    const/16 v20, 0x0

    .line 144
    .line 145
    invoke-direct/range {v16 .. v21}, LG4/K$b;-><init>(ILjava/lang/String;ILjava/util/ArrayList;[B)V

    .line 146
    .line 147
    .line 148
    move-object/from16 v3, v16

    .line 149
    .line 150
    invoke-virtual {v13, v5, v3}, LG4/i;->a(ILG4/K$b;)LG4/K;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    iput-object v3, v2, LG4/J;->r:LG4/K;

    .line 155
    .line 156
    if-eqz v3, :cond_4

    .line 157
    .line 158
    iget-object v12, v2, LG4/J;->m:LZ3/p;

    .line 159
    .line 160
    new-instance v11, LG4/K$c;

    .line 161
    .line 162
    invoke-direct {v11, v7, v5, v15}, LG4/K$c;-><init>(III)V

    .line 163
    .line 164
    .line 165
    invoke-interface {v3, v4, v12, v11}, LG4/K;->a(LC3/U;LZ3/p;LG4/K$c;)V

    .line 166
    .line 167
    .line 168
    :cond_4
    iget-object v3, v0, LG4/J$b;->b:Landroid/util/SparseArray;

    .line 169
    .line 170
    invoke-virtual {v3}, Landroid/util/SparseArray;->clear()V

    .line 171
    .line 172
    .line 173
    iget-object v11, v0, LG4/J$b;->c:Landroid/util/SparseIntArray;

    .line 174
    .line 175
    invoke-virtual {v11}, Landroid/util/SparseIntArray;->clear()V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1}, LC3/K;->a()I

    .line 179
    .line 180
    .line 181
    move-result v12

    .line 182
    :goto_2
    iget-object v15, v2, LG4/J;->i:Landroid/util/SparseBooleanArray;

    .line 183
    .line 184
    if-lez v12, :cond_1d

    .line 185
    .line 186
    iget-object v5, v9, LC3/I;->a:[B

    .line 187
    .line 188
    const/4 v10, 0x5

    .line 189
    invoke-virtual {v1, v5, v6, v10}, LC3/K;->k([BII)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v9, v6}, LC3/I;->m(I)V

    .line 193
    .line 194
    .line 195
    const/16 v5, 0x8

    .line 196
    .line 197
    invoke-virtual {v9, v5}, LC3/I;->g(I)I

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    invoke-virtual {v9, v8}, LC3/I;->o(I)V

    .line 202
    .line 203
    .line 204
    const/16 v6, 0xd

    .line 205
    .line 206
    invoke-virtual {v9, v6}, LC3/I;->g(I)I

    .line 207
    .line 208
    .line 209
    move-result v8

    .line 210
    const/4 v6, 0x4

    .line 211
    invoke-virtual {v9, v6}, LC3/I;->o(I)V

    .line 212
    .line 213
    .line 214
    const/16 v6, 0xc

    .line 215
    .line 216
    invoke-virtual {v9, v6}, LC3/I;->g(I)I

    .line 217
    .line 218
    .line 219
    move-result v16

    .line 220
    iget v6, v1, LC3/K;->b:I

    .line 221
    .line 222
    add-int v10, v6, v16

    .line 223
    .line 224
    const/16 v22, 0x0

    .line 225
    .line 226
    const/16 v23, -0x1

    .line 227
    .line 228
    move-object/from16 v26, v22

    .line 229
    .line 230
    move-object/from16 v28, v26

    .line 231
    .line 232
    move/from16 v25, v23

    .line 233
    .line 234
    const/16 v27, 0x0

    .line 235
    .line 236
    move-object/from16 v22, v9

    .line 237
    .line 238
    :goto_3
    iget v9, v1, LC3/K;->b:I

    .line 239
    .line 240
    if-ge v9, v10, :cond_15

    .line 241
    .line 242
    invoke-virtual {v1}, LC3/K;->A()I

    .line 243
    .line 244
    .line 245
    move-result v9

    .line 246
    invoke-virtual {v1}, LC3/K;->A()I

    .line 247
    .line 248
    .line 249
    move-result v23

    .line 250
    move/from16 v30, v12

    .line 251
    .line 252
    iget v12, v1, LC3/K;->b:I

    .line 253
    .line 254
    add-int v12, v12, v23

    .line 255
    .line 256
    if-le v12, v10, :cond_5

    .line 257
    .line 258
    :goto_4
    move-object/from16 v17, v4

    .line 259
    .line 260
    move/from16 v31, v7

    .line 261
    .line 262
    const/4 v12, 0x4

    .line 263
    goto/16 :goto_b

    .line 264
    .line 265
    :cond_5
    const/16 v23, 0xac

    .line 266
    .line 267
    const/16 v24, 0x87

    .line 268
    .line 269
    const/16 v29, 0x81

    .line 270
    .line 271
    const/4 v0, 0x5

    .line 272
    if-ne v9, v0, :cond_a

    .line 273
    .line 274
    invoke-virtual {v1}, LC3/K;->C()J

    .line 275
    .line 276
    .line 277
    move-result-wide v31

    .line 278
    const-wide/32 v33, 0x41432d33

    .line 279
    .line 280
    .line 281
    cmp-long v0, v31, v33

    .line 282
    .line 283
    if-nez v0, :cond_6

    .line 284
    .line 285
    move/from16 v25, v29

    .line 286
    .line 287
    goto :goto_6

    .line 288
    :cond_6
    const-wide/32 v33, 0x45414333

    .line 289
    .line 290
    .line 291
    cmp-long v0, v31, v33

    .line 292
    .line 293
    if-nez v0, :cond_7

    .line 294
    .line 295
    move/from16 v25, v24

    .line 296
    .line 297
    goto :goto_6

    .line 298
    :cond_7
    const-wide/32 v33, 0x41432d34

    .line 299
    .line 300
    .line 301
    cmp-long v0, v31, v33

    .line 302
    .line 303
    if-nez v0, :cond_8

    .line 304
    .line 305
    :goto_5
    move/from16 v25, v23

    .line 306
    .line 307
    goto :goto_6

    .line 308
    :cond_8
    const-wide/32 v23, 0x48455643

    .line 309
    .line 310
    .line 311
    cmp-long v0, v31, v23

    .line 312
    .line 313
    if-nez v0, :cond_9

    .line 314
    .line 315
    const/16 v25, 0x24

    .line 316
    .line 317
    :cond_9
    :goto_6
    move-object/from16 v17, v4

    .line 318
    .line 319
    move/from16 v31, v7

    .line 320
    .line 321
    :goto_7
    move/from16 v24, v12

    .line 322
    .line 323
    :goto_8
    const/4 v12, 0x4

    .line 324
    goto/16 :goto_a

    .line 325
    .line 326
    :cond_a
    const/16 v0, 0x6a

    .line 327
    .line 328
    if-ne v9, v0, :cond_b

    .line 329
    .line 330
    move-object/from16 v17, v4

    .line 331
    .line 332
    move/from16 v31, v7

    .line 333
    .line 334
    move/from16 v24, v12

    .line 335
    .line 336
    move/from16 v25, v29

    .line 337
    .line 338
    goto :goto_8

    .line 339
    :cond_b
    const/16 v0, 0x7a

    .line 340
    .line 341
    if-ne v9, v0, :cond_c

    .line 342
    .line 343
    move-object/from16 v17, v4

    .line 344
    .line 345
    move/from16 v31, v7

    .line 346
    .line 347
    move/from16 v25, v24

    .line 348
    .line 349
    goto :goto_7

    .line 350
    :cond_c
    const/16 v0, 0x7f

    .line 351
    .line 352
    if-ne v9, v0, :cond_f

    .line 353
    .line 354
    invoke-virtual {v1}, LC3/K;->A()I

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    const/16 v9, 0x15

    .line 359
    .line 360
    if-ne v0, v9, :cond_d

    .line 361
    .line 362
    goto :goto_5

    .line 363
    :cond_d
    const/16 v9, 0xe

    .line 364
    .line 365
    if-ne v0, v9, :cond_e

    .line 366
    .line 367
    const/16 v25, 0x88

    .line 368
    .line 369
    goto :goto_6

    .line 370
    :cond_e
    const/16 v9, 0x21

    .line 371
    .line 372
    if-ne v0, v9, :cond_9

    .line 373
    .line 374
    const/16 v25, 0x8b

    .line 375
    .line 376
    goto :goto_6

    .line 377
    :cond_f
    const/16 v0, 0x7b

    .line 378
    .line 379
    if-ne v9, v0, :cond_10

    .line 380
    .line 381
    const/16 v0, 0x8a

    .line 382
    .line 383
    move/from16 v25, v0

    .line 384
    .line 385
    goto :goto_6

    .line 386
    :cond_10
    const/16 v0, 0xa

    .line 387
    .line 388
    if-ne v9, v0, :cond_11

    .line 389
    .line 390
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 391
    .line 392
    const/4 v9, 0x3

    .line 393
    invoke-virtual {v1, v9, v0}, LC3/K;->y(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-virtual {v1}, LC3/K;->A()I

    .line 402
    .line 403
    .line 404
    move-result v27

    .line 405
    move-object/from16 v26, v0

    .line 406
    .line 407
    goto :goto_6

    .line 408
    :cond_11
    const/16 v0, 0x59

    .line 409
    .line 410
    if-ne v9, v0, :cond_13

    .line 411
    .line 412
    new-instance v9, Ljava/util/ArrayList;

    .line 413
    .line 414
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 415
    .line 416
    .line 417
    :goto_9
    iget v0, v1, LC3/K;->b:I

    .line 418
    .line 419
    if-ge v0, v12, :cond_12

    .line 420
    .line 421
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 422
    .line 423
    move/from16 v24, v12

    .line 424
    .line 425
    const/4 v12, 0x3

    .line 426
    invoke-virtual {v1, v12, v0}, LC3/K;->y(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    invoke-virtual {v1}, LC3/K;->A()I

    .line 435
    .line 436
    .line 437
    move-object/from16 v17, v4

    .line 438
    .line 439
    const/4 v12, 0x4

    .line 440
    new-array v4, v12, [B

    .line 441
    .line 442
    move/from16 v31, v7

    .line 443
    .line 444
    const/4 v7, 0x0

    .line 445
    invoke-virtual {v1, v4, v7, v12}, LC3/K;->k([BII)V

    .line 446
    .line 447
    .line 448
    new-instance v7, LG4/K$a;

    .line 449
    .line 450
    invoke-direct {v7, v0, v4}, LG4/K$a;-><init>(Ljava/lang/String;[B)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v9, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    move-object/from16 v4, v17

    .line 457
    .line 458
    move/from16 v12, v24

    .line 459
    .line 460
    move/from16 v7, v31

    .line 461
    .line 462
    goto :goto_9

    .line 463
    :cond_12
    move-object/from16 v17, v4

    .line 464
    .line 465
    move/from16 v31, v7

    .line 466
    .line 467
    move/from16 v24, v12

    .line 468
    .line 469
    const/4 v12, 0x4

    .line 470
    move-object/from16 v28, v9

    .line 471
    .line 472
    const/16 v25, 0x59

    .line 473
    .line 474
    goto :goto_a

    .line 475
    :cond_13
    move-object/from16 v17, v4

    .line 476
    .line 477
    move/from16 v31, v7

    .line 478
    .line 479
    move/from16 v24, v12

    .line 480
    .line 481
    const/4 v12, 0x4

    .line 482
    const/16 v0, 0x6f

    .line 483
    .line 484
    if-ne v9, v0, :cond_14

    .line 485
    .line 486
    const/16 v0, 0x101

    .line 487
    .line 488
    move/from16 v25, v0

    .line 489
    .line 490
    :cond_14
    :goto_a
    iget v0, v1, LC3/K;->b:I

    .line 491
    .line 492
    sub-int v0, v24, v0

    .line 493
    .line 494
    invoke-virtual {v1, v0}, LC3/K;->O(I)V

    .line 495
    .line 496
    .line 497
    move-object/from16 v0, p0

    .line 498
    .line 499
    move-object/from16 v4, v17

    .line 500
    .line 501
    move/from16 v12, v30

    .line 502
    .line 503
    move/from16 v7, v31

    .line 504
    .line 505
    goto/16 :goto_3

    .line 506
    .line 507
    :cond_15
    move/from16 v30, v12

    .line 508
    .line 509
    goto/16 :goto_4

    .line 510
    .line 511
    :goto_b
    invoke-virtual {v1, v10}, LC3/K;->N(I)V

    .line 512
    .line 513
    .line 514
    new-instance v24, LG4/K$b;

    .line 515
    .line 516
    iget-object v0, v1, LC3/K;->a:[B

    .line 517
    .line 518
    invoke-static {v0, v6, v10}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 519
    .line 520
    .line 521
    move-result-object v29

    .line 522
    invoke-direct/range {v24 .. v29}, LG4/K$b;-><init>(ILjava/lang/String;ILjava/util/ArrayList;[B)V

    .line 523
    .line 524
    .line 525
    move-object/from16 v0, v24

    .line 526
    .line 527
    const/4 v4, 0x6

    .line 528
    if-eq v5, v4, :cond_16

    .line 529
    .line 530
    const/4 v4, 0x5

    .line 531
    if-ne v5, v4, :cond_17

    .line 532
    .line 533
    :cond_16
    move/from16 v5, v25

    .line 534
    .line 535
    :cond_17
    add-int/lit8 v16, v16, 0x5

    .line 536
    .line 537
    sub-int v4, v30, v16

    .line 538
    .line 539
    const/4 v6, 0x2

    .line 540
    if-ne v14, v6, :cond_18

    .line 541
    .line 542
    move v7, v5

    .line 543
    goto :goto_c

    .line 544
    :cond_18
    move v7, v8

    .line 545
    :goto_c
    invoke-virtual {v15, v7}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 546
    .line 547
    .line 548
    move-result v9

    .line 549
    if-eqz v9, :cond_19

    .line 550
    .line 551
    const/16 v9, 0x15

    .line 552
    .line 553
    goto :goto_e

    .line 554
    :cond_19
    const/16 v9, 0x15

    .line 555
    .line 556
    if-ne v14, v6, :cond_1a

    .line 557
    .line 558
    if-ne v5, v9, :cond_1a

    .line 559
    .line 560
    iget-object v0, v2, LG4/J;->r:LG4/K;

    .line 561
    .line 562
    goto :goto_d

    .line 563
    :cond_1a
    invoke-virtual {v13, v5, v0}, LG4/i;->a(ILG4/K$b;)LG4/K;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    :goto_d
    if-ne v14, v6, :cond_1b

    .line 568
    .line 569
    const/16 v5, 0x2000

    .line 570
    .line 571
    invoke-virtual {v11, v7, v5}, Landroid/util/SparseIntArray;->get(II)I

    .line 572
    .line 573
    .line 574
    move-result v6

    .line 575
    if-ge v8, v6, :cond_1c

    .line 576
    .line 577
    :cond_1b
    invoke-virtual {v11, v7, v8}, Landroid/util/SparseIntArray;->put(II)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v3, v7, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 581
    .line 582
    .line 583
    :cond_1c
    :goto_e
    move-object/from16 v0, p0

    .line 584
    .line 585
    move v12, v4

    .line 586
    move v5, v9

    .line 587
    move-object/from16 v4, v17

    .line 588
    .line 589
    move-object/from16 v9, v22

    .line 590
    .line 591
    move/from16 v7, v31

    .line 592
    .line 593
    const/4 v6, 0x0

    .line 594
    const/4 v8, 0x3

    .line 595
    const/16 v10, 0xd

    .line 596
    .line 597
    goto/16 :goto_2

    .line 598
    .line 599
    :cond_1d
    move-object/from16 v17, v4

    .line 600
    .line 601
    move/from16 v31, v7

    .line 602
    .line 603
    invoke-virtual {v11}, Landroid/util/SparseIntArray;->size()I

    .line 604
    .line 605
    .line 606
    move-result v0

    .line 607
    const/4 v7, 0x0

    .line 608
    :goto_f
    iget-object v1, v2, LG4/J;->h:Landroid/util/SparseArray;

    .line 609
    .line 610
    if-ge v7, v0, :cond_20

    .line 611
    .line 612
    invoke-virtual {v11, v7}, Landroid/util/SparseIntArray;->keyAt(I)I

    .line 613
    .line 614
    .line 615
    move-result v4

    .line 616
    invoke-virtual {v11, v7}, Landroid/util/SparseIntArray;->valueAt(I)I

    .line 617
    .line 618
    .line 619
    move-result v5

    .line 620
    const/4 v6, 0x1

    .line 621
    invoke-virtual {v15, v4, v6}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 622
    .line 623
    .line 624
    iget-object v8, v2, LG4/J;->j:Landroid/util/SparseBooleanArray;

    .line 625
    .line 626
    invoke-virtual {v8, v5, v6}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 627
    .line 628
    .line 629
    invoke-virtual {v3, v7}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 630
    .line 631
    .line 632
    move-result-object v6

    .line 633
    check-cast v6, LG4/K;

    .line 634
    .line 635
    if-eqz v6, :cond_1f

    .line 636
    .line 637
    iget-object v8, v2, LG4/J;->r:LG4/K;

    .line 638
    .line 639
    if-eq v6, v8, :cond_1e

    .line 640
    .line 641
    iget-object v8, v2, LG4/J;->m:LZ3/p;

    .line 642
    .line 643
    new-instance v9, LG4/K$c;

    .line 644
    .line 645
    move/from16 v10, v31

    .line 646
    .line 647
    const/16 v12, 0x2000

    .line 648
    .line 649
    invoke-direct {v9, v10, v4, v12}, LG4/K$c;-><init>(III)V

    .line 650
    .line 651
    .line 652
    move-object/from16 v4, v17

    .line 653
    .line 654
    invoke-interface {v6, v4, v8, v9}, LG4/K;->a(LC3/U;LZ3/p;LG4/K$c;)V

    .line 655
    .line 656
    .line 657
    goto :goto_10

    .line 658
    :cond_1e
    move-object/from16 v4, v17

    .line 659
    .line 660
    move/from16 v10, v31

    .line 661
    .line 662
    const/16 v12, 0x2000

    .line 663
    .line 664
    :goto_10
    invoke-virtual {v1, v5, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 665
    .line 666
    .line 667
    goto :goto_11

    .line 668
    :cond_1f
    move-object/from16 v4, v17

    .line 669
    .line 670
    move/from16 v10, v31

    .line 671
    .line 672
    const/16 v12, 0x2000

    .line 673
    .line 674
    :goto_11
    add-int/lit8 v7, v7, 0x1

    .line 675
    .line 676
    move-object/from16 v17, v4

    .line 677
    .line 678
    move/from16 v31, v10

    .line 679
    .line 680
    goto :goto_f

    .line 681
    :cond_20
    const/4 v6, 0x2

    .line 682
    if-ne v14, v6, :cond_21

    .line 683
    .line 684
    iget-boolean v0, v2, LG4/J;->o:Z

    .line 685
    .line 686
    if-nez v0, :cond_23

    .line 687
    .line 688
    iget-object v0, v2, LG4/J;->m:LZ3/p;

    .line 689
    .line 690
    invoke-interface {v0}, LZ3/p;->endTracks()V

    .line 691
    .line 692
    .line 693
    const/4 v7, 0x0

    .line 694
    iput v7, v2, LG4/J;->n:I

    .line 695
    .line 696
    const/4 v6, 0x1

    .line 697
    iput-boolean v6, v2, LG4/J;->o:Z

    .line 698
    .line 699
    return-void

    .line 700
    :cond_21
    move-object/from16 v0, p0

    .line 701
    .line 702
    const/4 v6, 0x1

    .line 703
    const/4 v7, 0x0

    .line 704
    iget v0, v0, LG4/J$b;->d:I

    .line 705
    .line 706
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->remove(I)V

    .line 707
    .line 708
    .line 709
    if-ne v14, v6, :cond_22

    .line 710
    .line 711
    move v0, v7

    .line 712
    goto :goto_12

    .line 713
    :cond_22
    iget v0, v2, LG4/J;->n:I

    .line 714
    .line 715
    sub-int/2addr v0, v6

    .line 716
    :goto_12
    iput v0, v2, LG4/J;->n:I

    .line 717
    .line 718
    if-nez v0, :cond_23

    .line 719
    .line 720
    iget-object v0, v2, LG4/J;->m:LZ3/p;

    .line 721
    .line 722
    invoke-interface {v0}, LZ3/p;->endTracks()V

    .line 723
    .line 724
    .line 725
    iput-boolean v6, v2, LG4/J;->o:Z

    .line 726
    .line 727
    :cond_23
    :goto_13
    return-void
.end method
