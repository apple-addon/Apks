.class public final Lr4/b$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lr4/b;


# direct methods
.method public constructor <init>(Lr4/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr4/b$a;->a:Lr4/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(IILZ3/j;)V
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p0

    .line 8
    .line 9
    iget-object v3, v3, Lr4/b$a;->a:Lr4/b;

    .line 10
    .line 11
    iget-object v4, v3, Lr4/b;->c:Landroid/util/SparseArray;

    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x2

    .line 15
    const/4 v10, 0x1

    .line 16
    const/4 v11, 0x0

    .line 17
    const/16 v7, 0xa1

    .line 18
    .line 19
    const/16 v8, 0xa3

    .line 20
    .line 21
    const/4 v9, 0x0

    .line 22
    if-eq v0, v7, :cond_b

    .line 23
    .line 24
    if-eq v0, v8, :cond_b

    .line 25
    .line 26
    const/16 v7, 0xa5

    .line 27
    .line 28
    if-eq v0, v7, :cond_8

    .line 29
    .line 30
    const/16 v4, 0x41ed

    .line 31
    .line 32
    if-eq v0, v4, :cond_5

    .line 33
    .line 34
    const/16 v4, 0x4255

    .line 35
    .line 36
    if-eq v0, v4, :cond_4

    .line 37
    .line 38
    const/16 v4, 0x47e2

    .line 39
    .line 40
    if-eq v0, v4, :cond_3

    .line 41
    .line 42
    const/16 v4, 0x53ab

    .line 43
    .line 44
    if-eq v0, v4, :cond_2

    .line 45
    .line 46
    const/16 v4, 0x63a2

    .line 47
    .line 48
    if-eq v0, v4, :cond_1

    .line 49
    .line 50
    const/16 v4, 0x7672

    .line 51
    .line 52
    if-ne v0, v4, :cond_0

    .line 53
    .line 54
    invoke-virtual {v3, v0}, Lr4/b;->g(I)V

    .line 55
    .line 56
    .line 57
    iget-object v0, v3, Lr4/b;->y:Lr4/b$c;

    .line 58
    .line 59
    new-array v3, v1, [B

    .line 60
    .line 61
    iput-object v3, v0, Lr4/b$c;->x:[B

    .line 62
    .line 63
    invoke-virtual {v2, v3, v11, v1, v11}, LZ3/j;->readFully([BIIZ)Z

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v2, "Unexpected id: "

    .line 70
    .line 71
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v9, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    throw v0

    .line 86
    :cond_1
    invoke-virtual {v3, v0}, Lr4/b;->g(I)V

    .line 87
    .line 88
    .line 89
    iget-object v0, v3, Lr4/b;->y:Lr4/b$c;

    .line 90
    .line 91
    new-array v3, v1, [B

    .line 92
    .line 93
    iput-object v3, v0, Lr4/b$c;->l:[B

    .line 94
    .line 95
    invoke-virtual {v2, v3, v11, v1, v11}, LZ3/j;->readFully([BIIZ)Z

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_2
    iget-object v0, v3, Lr4/b;->k:LC3/K;

    .line 100
    .line 101
    iget-object v4, v0, LC3/K;->a:[B

    .line 102
    .line 103
    invoke-static {v4, v11}, Ljava/util/Arrays;->fill([BB)V

    .line 104
    .line 105
    .line 106
    iget-object v4, v0, LC3/K;->a:[B

    .line 107
    .line 108
    rsub-int/lit8 v5, v1, 0x4

    .line 109
    .line 110
    invoke-virtual {v2, v4, v5, v1, v11}, LZ3/j;->readFully([BIIZ)Z

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v11}, LC3/K;->N(I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, LC3/K;->C()J

    .line 117
    .line 118
    .line 119
    move-result-wide v0

    .line 120
    long-to-int v0, v0

    .line 121
    iput v0, v3, Lr4/b;->A:I

    .line 122
    .line 123
    return-void

    .line 124
    :cond_3
    new-array v4, v1, [B

    .line 125
    .line 126
    invoke-virtual {v2, v4, v11, v1, v11}, LZ3/j;->readFully([BIIZ)Z

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3, v0}, Lr4/b;->g(I)V

    .line 130
    .line 131
    .line 132
    iget-object v0, v3, Lr4/b;->y:Lr4/b$c;

    .line 133
    .line 134
    new-instance v1, LZ3/M$a;

    .line 135
    .line 136
    invoke-direct {v1, v10, v4, v11, v11}, LZ3/M$a;-><init>(I[BII)V

    .line 137
    .line 138
    .line 139
    iput-object v1, v0, Lr4/b$c;->k:LZ3/M$a;

    .line 140
    .line 141
    return-void

    .line 142
    :cond_4
    invoke-virtual {v3, v0}, Lr4/b;->g(I)V

    .line 143
    .line 144
    .line 145
    iget-object v0, v3, Lr4/b;->y:Lr4/b$c;

    .line 146
    .line 147
    new-array v3, v1, [B

    .line 148
    .line 149
    iput-object v3, v0, Lr4/b$c;->j:[B

    .line 150
    .line 151
    invoke-virtual {v2, v3, v11, v1, v11}, LZ3/j;->readFully([BIIZ)Z

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_5
    invoke-virtual {v3, v0}, Lr4/b;->g(I)V

    .line 156
    .line 157
    .line 158
    iget-object v0, v3, Lr4/b;->y:Lr4/b$c;

    .line 159
    .line 160
    iget v3, v0, Lr4/b$c;->h:I

    .line 161
    .line 162
    const v4, 0x64767643

    .line 163
    .line 164
    .line 165
    if-eq v3, v4, :cond_7

    .line 166
    .line 167
    const v4, 0x64766343

    .line 168
    .line 169
    .line 170
    if-ne v3, v4, :cond_6

    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_6
    invoke-virtual {v2, v1, v11}, LZ3/j;->h(IZ)Z

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_7
    :goto_0
    new-array v3, v1, [B

    .line 178
    .line 179
    iput-object v3, v0, Lr4/b$c;->P:[B

    .line 180
    .line 181
    invoke-virtual {v2, v3, v11, v1, v11}, LZ3/j;->readFully([BIIZ)Z

    .line 182
    .line 183
    .line 184
    return-void

    .line 185
    :cond_8
    iget v0, v3, Lr4/b;->O:I

    .line 186
    .line 187
    if-eq v0, v6, :cond_9

    .line 188
    .line 189
    goto/16 :goto_11

    .line 190
    .line 191
    :cond_9
    iget v0, v3, Lr4/b;->U:I

    .line 192
    .line 193
    invoke-virtual {v4, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    check-cast v0, Lr4/b$c;

    .line 198
    .line 199
    iget v4, v3, Lr4/b;->X:I

    .line 200
    .line 201
    if-ne v4, v5, :cond_a

    .line 202
    .line 203
    const-string v4, "V_VP9"

    .line 204
    .line 205
    iget-object v0, v0, Lr4/b$c;->c:Ljava/lang/String;

    .line 206
    .line 207
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    if-eqz v0, :cond_a

    .line 212
    .line 213
    iget-object v0, v3, Lr4/b;->p:LC3/K;

    .line 214
    .line 215
    invoke-virtual {v0, v1}, LC3/K;->K(I)V

    .line 216
    .line 217
    .line 218
    iget-object v0, v0, LC3/K;->a:[B

    .line 219
    .line 220
    invoke-virtual {v2, v0, v11, v1, v11}, LZ3/j;->readFully([BIIZ)Z

    .line 221
    .line 222
    .line 223
    return-void

    .line 224
    :cond_a
    invoke-virtual {v2, v1, v11}, LZ3/j;->h(IZ)Z

    .line 225
    .line 226
    .line 227
    return-void

    .line 228
    :cond_b
    iget v7, v3, Lr4/b;->O:I

    .line 229
    .line 230
    const/16 v12, 0x8

    .line 231
    .line 232
    iget-object v13, v3, Lr4/b;->i:LC3/K;

    .line 233
    .line 234
    if-nez v7, :cond_c

    .line 235
    .line 236
    iget-object v7, v3, Lr4/b;->b:Lr4/d;

    .line 237
    .line 238
    invoke-virtual {v7, v2, v11, v10, v12}, Lr4/d;->c(LZ3/j;ZZI)J

    .line 239
    .line 240
    .line 241
    move-result-wide v14

    .line 242
    long-to-int v14, v14

    .line 243
    iput v14, v3, Lr4/b;->U:I

    .line 244
    .line 245
    iget v7, v7, Lr4/d;->c:I

    .line 246
    .line 247
    iput v7, v3, Lr4/b;->V:I

    .line 248
    .line 249
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    iput-wide v14, v3, Lr4/b;->Q:J

    .line 255
    .line 256
    iput v10, v3, Lr4/b;->O:I

    .line 257
    .line 258
    invoke-virtual {v13, v11}, LC3/K;->K(I)V

    .line 259
    .line 260
    .line 261
    :cond_c
    iget v7, v3, Lr4/b;->U:I

    .line 262
    .line 263
    invoke-virtual {v4, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    check-cast v4, Lr4/b$c;

    .line 268
    .line 269
    if-nez v4, :cond_d

    .line 270
    .line 271
    iget v0, v3, Lr4/b;->V:I

    .line 272
    .line 273
    sub-int v0, v1, v0

    .line 274
    .line 275
    invoke-virtual {v2, v0, v11}, LZ3/j;->h(IZ)Z

    .line 276
    .line 277
    .line 278
    iput v11, v3, Lr4/b;->O:I

    .line 279
    .line 280
    return-void

    .line 281
    :cond_d
    iget-object v7, v4, Lr4/b$c;->a0:LZ3/M;

    .line 282
    .line 283
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 284
    .line 285
    .line 286
    iget v7, v3, Lr4/b;->O:I

    .line 287
    .line 288
    if-ne v7, v10, :cond_22

    .line 289
    .line 290
    const/4 v7, 0x3

    .line 291
    invoke-virtual {v3, v2, v7}, Lr4/b;->k(LZ3/j;I)V

    .line 292
    .line 293
    .line 294
    iget-object v14, v13, LC3/K;->a:[B

    .line 295
    .line 296
    aget-byte v14, v14, v6

    .line 297
    .line 298
    and-int/lit8 v14, v14, 0x6

    .line 299
    .line 300
    shr-int/2addr v14, v10

    .line 301
    const/16 v15, 0xff

    .line 302
    .line 303
    if-nez v14, :cond_10

    .line 304
    .line 305
    iput v10, v3, Lr4/b;->S:I

    .line 306
    .line 307
    iget-object v5, v3, Lr4/b;->T:[I

    .line 308
    .line 309
    if-nez v5, :cond_e

    .line 310
    .line 311
    new-array v5, v10, [I

    .line 312
    .line 313
    goto :goto_1

    .line 314
    :cond_e
    array-length v9, v5

    .line 315
    if-lt v9, v10, :cond_f

    .line 316
    .line 317
    goto :goto_1

    .line 318
    :cond_f
    array-length v5, v5

    .line 319
    mul-int/2addr v5, v6

    .line 320
    invoke-static {v5, v10}, Ljava/lang/Math;->max(II)I

    .line 321
    .line 322
    .line 323
    move-result v5

    .line 324
    new-array v5, v5, [I

    .line 325
    .line 326
    :goto_1
    iput-object v5, v3, Lr4/b;->T:[I

    .line 327
    .line 328
    iget v9, v3, Lr4/b;->V:I

    .line 329
    .line 330
    sub-int/2addr v1, v9

    .line 331
    sub-int/2addr v1, v7

    .line 332
    aput v1, v5, v11

    .line 333
    .line 334
    :goto_2
    move/from16 v18, v6

    .line 335
    .line 336
    move/from16 v17, v11

    .line 337
    .line 338
    move/from16 p0, v12

    .line 339
    .line 340
    move v12, v10

    .line 341
    goto/16 :goto_b

    .line 342
    .line 343
    :cond_10
    invoke-virtual {v3, v2, v5}, Lr4/b;->k(LZ3/j;I)V

    .line 344
    .line 345
    .line 346
    move/from16 p0, v5

    .line 347
    .line 348
    iget-object v5, v13, LC3/K;->a:[B

    .line 349
    .line 350
    aget-byte v5, v5, v7

    .line 351
    .line 352
    and-int/2addr v5, v15

    .line 353
    add-int/2addr v5, v10

    .line 354
    iput v5, v3, Lr4/b;->S:I

    .line 355
    .line 356
    iget-object v8, v3, Lr4/b;->T:[I

    .line 357
    .line 358
    if-nez v8, :cond_11

    .line 359
    .line 360
    new-array v8, v5, [I

    .line 361
    .line 362
    goto :goto_3

    .line 363
    :cond_11
    array-length v9, v8

    .line 364
    if-lt v9, v5, :cond_12

    .line 365
    .line 366
    goto :goto_3

    .line 367
    :cond_12
    array-length v8, v8

    .line 368
    mul-int/2addr v8, v6

    .line 369
    invoke-static {v8, v5}, Ljava/lang/Math;->max(II)I

    .line 370
    .line 371
    .line 372
    move-result v5

    .line 373
    new-array v8, v5, [I

    .line 374
    .line 375
    :goto_3
    iput-object v8, v3, Lr4/b;->T:[I

    .line 376
    .line 377
    if-ne v14, v6, :cond_13

    .line 378
    .line 379
    iget v5, v3, Lr4/b;->V:I

    .line 380
    .line 381
    sub-int/2addr v1, v5

    .line 382
    add-int/lit8 v1, v1, -0x4

    .line 383
    .line 384
    iget v5, v3, Lr4/b;->S:I

    .line 385
    .line 386
    div-int/2addr v1, v5

    .line 387
    invoke-static {v8, v11, v5, v1}, Ljava/util/Arrays;->fill([IIII)V

    .line 388
    .line 389
    .line 390
    goto :goto_2

    .line 391
    :cond_13
    if-ne v14, v10, :cond_16

    .line 392
    .line 393
    move/from16 v5, p0

    .line 394
    .line 395
    move v7, v11

    .line 396
    move v8, v7

    .line 397
    :goto_4
    iget v9, v3, Lr4/b;->S:I

    .line 398
    .line 399
    sub-int/2addr v9, v10

    .line 400
    if-ge v7, v9, :cond_15

    .line 401
    .line 402
    iget-object v9, v3, Lr4/b;->T:[I

    .line 403
    .line 404
    aput v11, v9, v7

    .line 405
    .line 406
    :goto_5
    add-int/lit8 v9, v5, 0x1

    .line 407
    .line 408
    invoke-virtual {v3, v2, v9}, Lr4/b;->k(LZ3/j;I)V

    .line 409
    .line 410
    .line 411
    iget-object v14, v13, LC3/K;->a:[B

    .line 412
    .line 413
    aget-byte v5, v14, v5

    .line 414
    .line 415
    and-int/2addr v5, v15

    .line 416
    iget-object v14, v3, Lr4/b;->T:[I

    .line 417
    .line 418
    aget v16, v14, v7

    .line 419
    .line 420
    add-int v16, v16, v5

    .line 421
    .line 422
    aput v16, v14, v7

    .line 423
    .line 424
    if-eq v5, v15, :cond_14

    .line 425
    .line 426
    add-int v8, v8, v16

    .line 427
    .line 428
    add-int/lit8 v7, v7, 0x1

    .line 429
    .line 430
    move v5, v9

    .line 431
    goto :goto_4

    .line 432
    :cond_14
    move v5, v9

    .line 433
    goto :goto_5

    .line 434
    :cond_15
    iget-object v7, v3, Lr4/b;->T:[I

    .line 435
    .line 436
    iget v14, v3, Lr4/b;->V:I

    .line 437
    .line 438
    sub-int/2addr v1, v14

    .line 439
    sub-int/2addr v1, v5

    .line 440
    sub-int/2addr v1, v8

    .line 441
    aput v1, v7, v9

    .line 442
    .line 443
    goto :goto_2

    .line 444
    :cond_16
    if-ne v14, v7, :cond_21

    .line 445
    .line 446
    move/from16 v5, p0

    .line 447
    .line 448
    move v7, v11

    .line 449
    move v8, v7

    .line 450
    :goto_6
    iget v9, v3, Lr4/b;->S:I

    .line 451
    .line 452
    sub-int/2addr v9, v10

    .line 453
    if-ge v7, v9, :cond_1e

    .line 454
    .line 455
    iget-object v9, v3, Lr4/b;->T:[I

    .line 456
    .line 457
    aput v11, v9, v7

    .line 458
    .line 459
    add-int/lit8 v9, v5, 0x1

    .line 460
    .line 461
    invoke-virtual {v3, v2, v9}, Lr4/b;->k(LZ3/j;I)V

    .line 462
    .line 463
    .line 464
    iget-object v14, v13, LC3/K;->a:[B

    .line 465
    .line 466
    aget-byte v14, v14, v5

    .line 467
    .line 468
    if-eqz v14, :cond_1d

    .line 469
    .line 470
    move v14, v11

    .line 471
    :goto_7
    if-ge v14, v12, :cond_19

    .line 472
    .line 473
    rsub-int/lit8 v17, v14, 0x7

    .line 474
    .line 475
    move/from16 p0, v12

    .line 476
    .line 477
    shl-int v12, v10, v17

    .line 478
    .line 479
    move/from16 v17, v11

    .line 480
    .line 481
    iget-object v11, v13, LC3/K;->a:[B

    .line 482
    .line 483
    aget-byte v11, v11, v5

    .line 484
    .line 485
    and-int/2addr v11, v12

    .line 486
    if-eqz v11, :cond_18

    .line 487
    .line 488
    add-int v11, v9, v14

    .line 489
    .line 490
    invoke-virtual {v3, v2, v11}, Lr4/b;->k(LZ3/j;I)V

    .line 491
    .line 492
    .line 493
    move/from16 v18, v6

    .line 494
    .line 495
    iget-object v6, v13, LC3/K;->a:[B

    .line 496
    .line 497
    aget-byte v5, v6, v5

    .line 498
    .line 499
    and-int/2addr v5, v15

    .line 500
    not-int v6, v12

    .line 501
    and-int/2addr v5, v6

    .line 502
    int-to-long v5, v5

    .line 503
    :goto_8
    if-ge v9, v11, :cond_17

    .line 504
    .line 505
    shl-long v5, v5, p0

    .line 506
    .line 507
    iget-object v12, v13, LC3/K;->a:[B

    .line 508
    .line 509
    add-int/lit8 v19, v9, 0x1

    .line 510
    .line 511
    aget-byte v9, v12, v9

    .line 512
    .line 513
    and-int/2addr v9, v15

    .line 514
    move v12, v10

    .line 515
    move/from16 v20, v11

    .line 516
    .line 517
    int-to-long v10, v9

    .line 518
    or-long/2addr v5, v10

    .line 519
    move v10, v12

    .line 520
    move/from16 v9, v19

    .line 521
    .line 522
    move/from16 v11, v20

    .line 523
    .line 524
    goto :goto_8

    .line 525
    :cond_17
    move v12, v10

    .line 526
    move/from16 v20, v11

    .line 527
    .line 528
    if-lez v7, :cond_1a

    .line 529
    .line 530
    mul-int/lit8 v14, v14, 0x7

    .line 531
    .line 532
    add-int/lit8 v14, v14, 0x6

    .line 533
    .line 534
    const-wide/16 v9, 0x1

    .line 535
    .line 536
    shl-long v21, v9, v14

    .line 537
    .line 538
    sub-long v21, v21, v9

    .line 539
    .line 540
    sub-long v5, v5, v21

    .line 541
    .line 542
    goto :goto_9

    .line 543
    :cond_18
    move/from16 v18, v6

    .line 544
    .line 545
    move v12, v10

    .line 546
    add-int/lit8 v14, v14, 0x1

    .line 547
    .line 548
    move/from16 v11, v17

    .line 549
    .line 550
    move/from16 v12, p0

    .line 551
    .line 552
    goto :goto_7

    .line 553
    :cond_19
    move/from16 v18, v6

    .line 554
    .line 555
    move/from16 v17, v11

    .line 556
    .line 557
    move/from16 p0, v12

    .line 558
    .line 559
    move v12, v10

    .line 560
    const-wide/16 v5, 0x0

    .line 561
    .line 562
    move/from16 v20, v9

    .line 563
    .line 564
    :cond_1a
    :goto_9
    const-wide/32 v9, -0x80000000

    .line 565
    .line 566
    .line 567
    cmp-long v9, v5, v9

    .line 568
    .line 569
    if-ltz v9, :cond_1c

    .line 570
    .line 571
    const-wide/32 v9, 0x7fffffff

    .line 572
    .line 573
    .line 574
    cmp-long v9, v5, v9

    .line 575
    .line 576
    if-gtz v9, :cond_1c

    .line 577
    .line 578
    long-to-int v5, v5

    .line 579
    iget-object v6, v3, Lr4/b;->T:[I

    .line 580
    .line 581
    if-nez v7, :cond_1b

    .line 582
    .line 583
    goto :goto_a

    .line 584
    :cond_1b
    add-int/lit8 v9, v7, -0x1

    .line 585
    .line 586
    aget v9, v6, v9

    .line 587
    .line 588
    add-int/2addr v5, v9

    .line 589
    :goto_a
    aput v5, v6, v7

    .line 590
    .line 591
    add-int/2addr v8, v5

    .line 592
    add-int/lit8 v7, v7, 0x1

    .line 593
    .line 594
    move v10, v12

    .line 595
    move/from16 v11, v17

    .line 596
    .line 597
    move/from16 v6, v18

    .line 598
    .line 599
    move/from16 v5, v20

    .line 600
    .line 601
    move/from16 v12, p0

    .line 602
    .line 603
    goto/16 :goto_6

    .line 604
    .line 605
    :cond_1c
    const-string v0, "EBML lacing sample size out of range."

    .line 606
    .line 607
    const/4 v1, 0x0

    .line 608
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 609
    .line 610
    .line 611
    move-result-object v0

    .line 612
    throw v0

    .line 613
    :cond_1d
    const/4 v1, 0x0

    .line 614
    const-string v0, "No valid varint length mask found"

    .line 615
    .line 616
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    throw v0

    .line 621
    :cond_1e
    move/from16 v18, v6

    .line 622
    .line 623
    move/from16 v17, v11

    .line 624
    .line 625
    move/from16 p0, v12

    .line 626
    .line 627
    move v12, v10

    .line 628
    iget-object v6, v3, Lr4/b;->T:[I

    .line 629
    .line 630
    iget v7, v3, Lr4/b;->V:I

    .line 631
    .line 632
    sub-int/2addr v1, v7

    .line 633
    sub-int/2addr v1, v5

    .line 634
    sub-int/2addr v1, v8

    .line 635
    aput v1, v6, v9

    .line 636
    .line 637
    :goto_b
    iget-object v1, v13, LC3/K;->a:[B

    .line 638
    .line 639
    aget-byte v5, v1, v17

    .line 640
    .line 641
    shl-int/lit8 v5, v5, 0x8

    .line 642
    .line 643
    aget-byte v1, v1, v12

    .line 644
    .line 645
    and-int/2addr v1, v15

    .line 646
    or-int/2addr v1, v5

    .line 647
    iget-wide v5, v3, Lr4/b;->M:J

    .line 648
    .line 649
    int-to-long v7, v1

    .line 650
    invoke-virtual {v3, v7, v8}, Lr4/b;->m(J)J

    .line 651
    .line 652
    .line 653
    move-result-wide v7

    .line 654
    add-long/2addr v7, v5

    .line 655
    iput-wide v7, v3, Lr4/b;->P:J

    .line 656
    .line 657
    iget v1, v4, Lr4/b$c;->e:I

    .line 658
    .line 659
    if-eq v1, v12, :cond_20

    .line 660
    .line 661
    const/16 v1, 0xa3

    .line 662
    .line 663
    if-ne v0, v1, :cond_1f

    .line 664
    .line 665
    iget-object v1, v13, LC3/K;->a:[B

    .line 666
    .line 667
    aget-byte v1, v1, v18

    .line 668
    .line 669
    const/16 v5, 0x80

    .line 670
    .line 671
    and-int/2addr v1, v5

    .line 672
    if-ne v1, v5, :cond_1f

    .line 673
    .line 674
    goto :goto_c

    .line 675
    :cond_1f
    move/from16 v1, v17

    .line 676
    .line 677
    goto :goto_d

    .line 678
    :cond_20
    :goto_c
    const/4 v1, 0x1

    .line 679
    :goto_d
    iput v1, v3, Lr4/b;->W:I

    .line 680
    .line 681
    move/from16 v1, v18

    .line 682
    .line 683
    iput v1, v3, Lr4/b;->O:I

    .line 684
    .line 685
    move/from16 v1, v17

    .line 686
    .line 687
    iput v1, v3, Lr4/b;->R:I

    .line 688
    .line 689
    const/16 v1, 0xa3

    .line 690
    .line 691
    goto :goto_e

    .line 692
    :cond_21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 693
    .line 694
    const-string v1, "Unexpected lacing value: "

    .line 695
    .line 696
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 697
    .line 698
    .line 699
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 700
    .line 701
    .line 702
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 703
    .line 704
    .line 705
    move-result-object v0

    .line 706
    const/4 v1, 0x0

    .line 707
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 708
    .line 709
    .line 710
    move-result-object v0

    .line 711
    throw v0

    .line 712
    :cond_22
    move v1, v8

    .line 713
    :goto_e
    if-ne v0, v1, :cond_24

    .line 714
    .line 715
    :goto_f
    iget v0, v3, Lr4/b;->R:I

    .line 716
    .line 717
    iget v1, v3, Lr4/b;->S:I

    .line 718
    .line 719
    if-ge v0, v1, :cond_23

    .line 720
    .line 721
    iget-object v1, v3, Lr4/b;->T:[I

    .line 722
    .line 723
    aget v0, v1, v0

    .line 724
    .line 725
    const/4 v1, 0x0

    .line 726
    invoke-virtual {v3, v2, v4, v0, v1}, Lr4/b;->n(LZ3/j;Lr4/b$c;IZ)I

    .line 727
    .line 728
    .line 729
    move-result v8

    .line 730
    iget-wide v0, v3, Lr4/b;->P:J

    .line 731
    .line 732
    iget v5, v3, Lr4/b;->R:I

    .line 733
    .line 734
    iget v6, v4, Lr4/b$c;->f:I

    .line 735
    .line 736
    mul-int/2addr v5, v6

    .line 737
    div-int/lit16 v5, v5, 0x3e8

    .line 738
    .line 739
    int-to-long v5, v5

    .line 740
    add-long/2addr v5, v0

    .line 741
    iget v7, v3, Lr4/b;->W:I

    .line 742
    .line 743
    const/4 v9, 0x0

    .line 744
    invoke-virtual/range {v3 .. v9}, Lr4/b;->h(Lr4/b$c;JIII)V

    .line 745
    .line 746
    .line 747
    iget v0, v3, Lr4/b;->R:I

    .line 748
    .line 749
    const/4 v12, 0x1

    .line 750
    add-int/2addr v0, v12

    .line 751
    iput v0, v3, Lr4/b;->R:I

    .line 752
    .line 753
    goto :goto_f

    .line 754
    :cond_23
    const/4 v1, 0x0

    .line 755
    iput v1, v3, Lr4/b;->O:I

    .line 756
    .line 757
    return-void

    .line 758
    :cond_24
    const/4 v12, 0x1

    .line 759
    :goto_10
    iget v0, v3, Lr4/b;->R:I

    .line 760
    .line 761
    iget v1, v3, Lr4/b;->S:I

    .line 762
    .line 763
    if-ge v0, v1, :cond_25

    .line 764
    .line 765
    iget-object v1, v3, Lr4/b;->T:[I

    .line 766
    .line 767
    aget v5, v1, v0

    .line 768
    .line 769
    invoke-virtual {v3, v2, v4, v5, v12}, Lr4/b;->n(LZ3/j;Lr4/b$c;IZ)I

    .line 770
    .line 771
    .line 772
    move-result v5

    .line 773
    aput v5, v1, v0

    .line 774
    .line 775
    iget v0, v3, Lr4/b;->R:I

    .line 776
    .line 777
    add-int/2addr v0, v12

    .line 778
    iput v0, v3, Lr4/b;->R:I

    .line 779
    .line 780
    goto :goto_10

    .line 781
    :cond_25
    :goto_11
    return-void
.end method

.method public final b(ID)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    const/16 v0, 0xb5

    .line 2
    .line 3
    iget-object p0, p0, Lr4/b$a;->a:Lr4/b;

    .line 4
    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    const/16 v0, 0x4489

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    packed-switch p1, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    packed-switch p1, :pswitch_data_1

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 25
    .line 26
    double-to-float p1, p2

    .line 27
    iput p1, p0, Lr4/b$c;->w:F

    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_1
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 34
    .line 35
    double-to-float p1, p2

    .line 36
    iput p1, p0, Lr4/b$c;->v:F

    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_2
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 43
    .line 44
    double-to-float p1, p2

    .line 45
    iput p1, p0, Lr4/b$c;->u:F

    .line 46
    .line 47
    return-void

    .line 48
    :pswitch_3
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 52
    .line 53
    double-to-float p1, p2

    .line 54
    iput p1, p0, Lr4/b$c;->O:F

    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_4
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 58
    .line 59
    .line 60
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 61
    .line 62
    double-to-float p1, p2

    .line 63
    iput p1, p0, Lr4/b$c;->N:F

    .line 64
    .line 65
    return-void

    .line 66
    :pswitch_5
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 70
    .line 71
    double-to-float p1, p2

    .line 72
    iput p1, p0, Lr4/b$c;->M:F

    .line 73
    .line 74
    return-void

    .line 75
    :pswitch_6
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 79
    .line 80
    double-to-float p1, p2

    .line 81
    iput p1, p0, Lr4/b$c;->L:F

    .line 82
    .line 83
    return-void

    .line 84
    :pswitch_7
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 85
    .line 86
    .line 87
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 88
    .line 89
    double-to-float p1, p2

    .line 90
    iput p1, p0, Lr4/b$c;->K:F

    .line 91
    .line 92
    return-void

    .line 93
    :pswitch_8
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 97
    .line 98
    double-to-float p1, p2

    .line 99
    iput p1, p0, Lr4/b$c;->J:F

    .line 100
    .line 101
    return-void

    .line 102
    :pswitch_9
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 103
    .line 104
    .line 105
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 106
    .line 107
    double-to-float p1, p2

    .line 108
    iput p1, p0, Lr4/b$c;->I:F

    .line 109
    .line 110
    return-void

    .line 111
    :pswitch_a
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 112
    .line 113
    .line 114
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 115
    .line 116
    double-to-float p1, p2

    .line 117
    iput p1, p0, Lr4/b$c;->H:F

    .line 118
    .line 119
    return-void

    .line 120
    :pswitch_b
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 121
    .line 122
    .line 123
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 124
    .line 125
    double-to-float p1, p2

    .line 126
    iput p1, p0, Lr4/b$c;->G:F

    .line 127
    .line 128
    return-void

    .line 129
    :pswitch_c
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 130
    .line 131
    .line 132
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 133
    .line 134
    double-to-float p1, p2

    .line 135
    iput p1, p0, Lr4/b$c;->F:F

    .line 136
    .line 137
    return-void

    .line 138
    :cond_0
    double-to-long p1, p2

    .line 139
    iput-wide p1, p0, Lr4/b;->u:J

    .line 140
    .line 141
    return-void

    .line 142
    :cond_1
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 143
    .line 144
    .line 145
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 146
    .line 147
    double-to-int p1, p2

    .line 148
    iput p1, p0, Lr4/b$c;->S:I

    .line 149
    .line 150
    return-void

    .line 151
    :pswitch_data_0
    .packed-switch 0x55d1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    :pswitch_data_1
    .packed-switch 0x7673
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c(IJ)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lr4/b$a;->a:Lr4/b;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/16 v0, 0xf0

    .line 7
    .line 8
    const-wide/16 v1, -0x1

    .line 9
    .line 10
    if-eq p1, v0, :cond_1a

    .line 11
    .line 12
    const/16 v0, 0xf1

    .line 13
    .line 14
    if-eq p1, v0, :cond_19

    .line 15
    .line 16
    const/16 v0, 0x5031

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    const-string v2, " not supported"

    .line 20
    .line 21
    if-eq p1, v0, :cond_17

    .line 22
    .line 23
    const/16 v0, 0x5032

    .line 24
    .line 25
    const-wide/16 v3, 0x1

    .line 26
    .line 27
    if-eq p1, v0, :cond_15

    .line 28
    .line 29
    const/4 v0, -0x1

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x3

    .line 32
    const/4 v7, 0x2

    .line 33
    const/4 v8, 0x1

    .line 34
    sparse-switch p1, :sswitch_data_0

    .line 35
    .line 36
    .line 37
    packed-switch p1, :pswitch_data_0

    .line 38
    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :pswitch_0
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 46
    .line 47
    long-to-int p1, p2

    .line 48
    iput p1, p0, Lr4/b$c;->E:I

    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_1
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 55
    .line 56
    long-to-int p1, p2

    .line 57
    iput p1, p0, Lr4/b$c;->D:I

    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_2
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lr4/b;->y:Lr4/b$c;

    .line 64
    .line 65
    iput-boolean v8, p1, Lr4/b$c;->z:Z

    .line 66
    .line 67
    long-to-int p1, p2

    .line 68
    invoke-static {p1}, Lz3/l;->f(I)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eq p1, v0, :cond_1b

    .line 73
    .line 74
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 75
    .line 76
    iput p1, p0, Lr4/b$c;->A:I

    .line 77
    .line 78
    return-void

    .line 79
    :pswitch_3
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 80
    .line 81
    .line 82
    long-to-int p1, p2

    .line 83
    invoke-static {p1}, Lz3/l;->g(I)I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eq p1, v0, :cond_1b

    .line 88
    .line 89
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 90
    .line 91
    iput p1, p0, Lr4/b$c;->B:I

    .line 92
    .line 93
    return-void

    .line 94
    :pswitch_4
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 95
    .line 96
    .line 97
    long-to-int p1, p2

    .line 98
    if-eq p1, v8, :cond_1

    .line 99
    .line 100
    if-eq p1, v7, :cond_0

    .line 101
    .line 102
    goto/16 :goto_0

    .line 103
    .line 104
    :cond_0
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 105
    .line 106
    iput v8, p0, Lr4/b$c;->C:I

    .line 107
    .line 108
    return-void

    .line 109
    :cond_1
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 110
    .line 111
    iput v7, p0, Lr4/b$c;->C:I

    .line 112
    .line 113
    return-void

    .line 114
    :sswitch_0
    iput-wide p2, p0, Lr4/b;->t:J

    .line 115
    .line 116
    return-void

    .line 117
    :sswitch_1
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 118
    .line 119
    .line 120
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 121
    .line 122
    long-to-int p1, p2

    .line 123
    iput p1, p0, Lr4/b$c;->f:I

    .line 124
    .line 125
    return-void

    .line 126
    :sswitch_2
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 127
    .line 128
    .line 129
    long-to-int p1, p2

    .line 130
    if-eqz p1, :cond_5

    .line 131
    .line 132
    if-eq p1, v8, :cond_4

    .line 133
    .line 134
    if-eq p1, v7, :cond_3

    .line 135
    .line 136
    if-eq p1, v6, :cond_2

    .line 137
    .line 138
    goto/16 :goto_0

    .line 139
    .line 140
    :cond_2
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 141
    .line 142
    iput v6, p0, Lr4/b$c;->t:I

    .line 143
    .line 144
    return-void

    .line 145
    :cond_3
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 146
    .line 147
    iput v7, p0, Lr4/b$c;->t:I

    .line 148
    .line 149
    return-void

    .line 150
    :cond_4
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 151
    .line 152
    iput v8, p0, Lr4/b$c;->t:I

    .line 153
    .line 154
    return-void

    .line 155
    :cond_5
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 156
    .line 157
    iput v5, p0, Lr4/b$c;->t:I

    .line 158
    .line 159
    return-void

    .line 160
    :sswitch_3
    iput-wide p2, p0, Lr4/b;->Z:J

    .line 161
    .line 162
    return-void

    .line 163
    :sswitch_4
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 164
    .line 165
    .line 166
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 167
    .line 168
    long-to-int p1, p2

    .line 169
    iput p1, p0, Lr4/b$c;->R:I

    .line 170
    .line 171
    return-void

    .line 172
    :sswitch_5
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 173
    .line 174
    .line 175
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 176
    .line 177
    iput-wide p2, p0, Lr4/b$c;->U:J

    .line 178
    .line 179
    return-void

    .line 180
    :sswitch_6
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 181
    .line 182
    .line 183
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 184
    .line 185
    iput-wide p2, p0, Lr4/b$c;->T:J

    .line 186
    .line 187
    return-void

    .line 188
    :sswitch_7
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 189
    .line 190
    .line 191
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 192
    .line 193
    long-to-int p1, p2

    .line 194
    iput p1, p0, Lr4/b$c;->g:I

    .line 195
    .line 196
    return-void

    .line 197
    :sswitch_8
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 198
    .line 199
    .line 200
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 201
    .line 202
    iput-boolean v8, p0, Lr4/b$c;->z:Z

    .line 203
    .line 204
    long-to-int p1, p2

    .line 205
    iput p1, p0, Lr4/b$c;->p:I

    .line 206
    .line 207
    return-void

    .line 208
    :sswitch_9
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 209
    .line 210
    .line 211
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 212
    .line 213
    cmp-long p1, p2, v3

    .line 214
    .line 215
    if-nez p1, :cond_6

    .line 216
    .line 217
    move v5, v8

    .line 218
    :cond_6
    iput-boolean v5, p0, Lr4/b$c;->X:Z

    .line 219
    .line 220
    return-void

    .line 221
    :sswitch_a
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 222
    .line 223
    .line 224
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 225
    .line 226
    long-to-int p1, p2

    .line 227
    iput p1, p0, Lr4/b$c;->r:I

    .line 228
    .line 229
    return-void

    .line 230
    :sswitch_b
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 231
    .line 232
    .line 233
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 234
    .line 235
    long-to-int p1, p2

    .line 236
    iput p1, p0, Lr4/b$c;->s:I

    .line 237
    .line 238
    return-void

    .line 239
    :sswitch_c
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 240
    .line 241
    .line 242
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 243
    .line 244
    long-to-int p1, p2

    .line 245
    iput p1, p0, Lr4/b$c;->q:I

    .line 246
    .line 247
    return-void

    .line 248
    :sswitch_d
    long-to-int p2, p2

    .line 249
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 250
    .line 251
    .line 252
    if-eqz p2, :cond_a

    .line 253
    .line 254
    if-eq p2, v8, :cond_9

    .line 255
    .line 256
    if-eq p2, v6, :cond_8

    .line 257
    .line 258
    const/16 p1, 0xf

    .line 259
    .line 260
    if-eq p2, p1, :cond_7

    .line 261
    .line 262
    goto/16 :goto_0

    .line 263
    .line 264
    :cond_7
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 265
    .line 266
    iput v6, p0, Lr4/b$c;->y:I

    .line 267
    .line 268
    return-void

    .line 269
    :cond_8
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 270
    .line 271
    iput v8, p0, Lr4/b$c;->y:I

    .line 272
    .line 273
    return-void

    .line 274
    :cond_9
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 275
    .line 276
    iput v7, p0, Lr4/b$c;->y:I

    .line 277
    .line 278
    return-void

    .line 279
    :cond_a
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 280
    .line 281
    iput v5, p0, Lr4/b$c;->y:I

    .line 282
    .line 283
    return-void

    .line 284
    :sswitch_e
    iget-wide v0, p0, Lr4/b;->s:J

    .line 285
    .line 286
    add-long/2addr p2, v0

    .line 287
    iput-wide p2, p0, Lr4/b;->B:J

    .line 288
    .line 289
    return-void

    .line 290
    :sswitch_f
    cmp-long p0, p2, v3

    .line 291
    .line 292
    if-nez p0, :cond_b

    .line 293
    .line 294
    goto/16 :goto_0

    .line 295
    .line 296
    :cond_b
    new-instance p0, Ljava/lang/StringBuilder;

    .line 297
    .line 298
    const-string p1, "AESSettingsCipherMode "

    .line 299
    .line 300
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {p0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    invoke-static {v1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    throw p0

    .line 318
    :sswitch_10
    const-wide/16 p0, 0x5

    .line 319
    .line 320
    cmp-long p0, p2, p0

    .line 321
    .line 322
    if-nez p0, :cond_c

    .line 323
    .line 324
    goto/16 :goto_0

    .line 325
    .line 326
    :cond_c
    new-instance p0, Ljava/lang/StringBuilder;

    .line 327
    .line 328
    const-string p1, "ContentEncAlgo "

    .line 329
    .line 330
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {p0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object p0

    .line 343
    invoke-static {v1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 344
    .line 345
    .line 346
    move-result-object p0

    .line 347
    throw p0

    .line 348
    :sswitch_11
    cmp-long p0, p2, v3

    .line 349
    .line 350
    if-nez p0, :cond_d

    .line 351
    .line 352
    goto/16 :goto_0

    .line 353
    .line 354
    :cond_d
    new-instance p0, Ljava/lang/StringBuilder;

    .line 355
    .line 356
    const-string p1, "EBMLReadVersion "

    .line 357
    .line 358
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {p0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object p0

    .line 371
    invoke-static {v1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 372
    .line 373
    .line 374
    move-result-object p0

    .line 375
    throw p0

    .line 376
    :sswitch_12
    cmp-long p0, p2, v3

    .line 377
    .line 378
    if-ltz p0, :cond_e

    .line 379
    .line 380
    const-wide/16 p0, 0x2

    .line 381
    .line 382
    cmp-long p0, p2, p0

    .line 383
    .line 384
    if-gtz p0, :cond_e

    .line 385
    .line 386
    goto/16 :goto_0

    .line 387
    .line 388
    :cond_e
    new-instance p0, Ljava/lang/StringBuilder;

    .line 389
    .line 390
    const-string p1, "DocTypeReadVersion "

    .line 391
    .line 392
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {p0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 399
    .line 400
    .line 401
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object p0

    .line 405
    invoke-static {v1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 406
    .line 407
    .line 408
    move-result-object p0

    .line 409
    throw p0

    .line 410
    :sswitch_13
    const-wide/16 p0, 0x3

    .line 411
    .line 412
    cmp-long p0, p2, p0

    .line 413
    .line 414
    if-nez p0, :cond_f

    .line 415
    .line 416
    goto/16 :goto_0

    .line 417
    .line 418
    :cond_f
    new-instance p0, Ljava/lang/StringBuilder;

    .line 419
    .line 420
    const-string p1, "ContentCompAlgo "

    .line 421
    .line 422
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {p0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 426
    .line 427
    .line 428
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 429
    .line 430
    .line 431
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object p0

    .line 435
    invoke-static {v1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 436
    .line 437
    .line 438
    move-result-object p0

    .line 439
    throw p0

    .line 440
    :sswitch_14
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 441
    .line 442
    .line 443
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 444
    .line 445
    long-to-int p1, p2

    .line 446
    iput p1, p0, Lr4/b$c;->h:I

    .line 447
    .line 448
    return-void

    .line 449
    :sswitch_15
    iput-boolean v8, p0, Lr4/b;->Y:Z

    .line 450
    .line 451
    return-void

    .line 452
    :sswitch_16
    iget-boolean v0, p0, Lr4/b;->z:Z

    .line 453
    .line 454
    if-nez v0, :cond_1b

    .line 455
    .line 456
    invoke-virtual {p0, p1}, Lr4/b;->f(I)V

    .line 457
    .line 458
    .line 459
    long-to-int p1, p2

    .line 460
    iput p1, p0, Lr4/b;->F:I

    .line 461
    .line 462
    return-void

    .line 463
    :sswitch_17
    long-to-int p1, p2

    .line 464
    iput p1, p0, Lr4/b;->X:I

    .line 465
    .line 466
    return-void

    .line 467
    :sswitch_18
    invoke-virtual {p0, p2, p3}, Lr4/b;->m(J)J

    .line 468
    .line 469
    .line 470
    move-result-wide p1

    .line 471
    iput-wide p1, p0, Lr4/b;->M:J

    .line 472
    .line 473
    return-void

    .line 474
    :sswitch_19
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 475
    .line 476
    .line 477
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 478
    .line 479
    long-to-int p1, p2

    .line 480
    iput p1, p0, Lr4/b$c;->d:I

    .line 481
    .line 482
    return-void

    .line 483
    :sswitch_1a
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 484
    .line 485
    .line 486
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 487
    .line 488
    long-to-int p1, p2

    .line 489
    iput p1, p0, Lr4/b$c;->o:I

    .line 490
    .line 491
    return-void

    .line 492
    :sswitch_1b
    iget-boolean v0, p0, Lr4/b;->z:Z

    .line 493
    .line 494
    if-nez v0, :cond_1b

    .line 495
    .line 496
    invoke-virtual {p0, p1}, Lr4/b;->f(I)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {p0, p2, p3}, Lr4/b;->m(J)J

    .line 500
    .line 501
    .line 502
    move-result-wide p1

    .line 503
    iput-wide p1, p0, Lr4/b;->E:J

    .line 504
    .line 505
    return-void

    .line 506
    :sswitch_1c
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 507
    .line 508
    .line 509
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 510
    .line 511
    long-to-int p1, p2

    .line 512
    iput p1, p0, Lr4/b$c;->n:I

    .line 513
    .line 514
    return-void

    .line 515
    :sswitch_1d
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 516
    .line 517
    .line 518
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 519
    .line 520
    long-to-int p1, p2

    .line 521
    iput p1, p0, Lr4/b$c;->Q:I

    .line 522
    .line 523
    return-void

    .line 524
    :sswitch_1e
    invoke-virtual {p0, p2, p3}, Lr4/b;->m(J)J

    .line 525
    .line 526
    .line 527
    move-result-wide p1

    .line 528
    iput-wide p1, p0, Lr4/b;->Q:J

    .line 529
    .line 530
    return-void

    .line 531
    :sswitch_1f
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 532
    .line 533
    .line 534
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 535
    .line 536
    cmp-long p1, p2, v3

    .line 537
    .line 538
    if-nez p1, :cond_10

    .line 539
    .line 540
    move v5, v8

    .line 541
    :cond_10
    iput-boolean v5, p0, Lr4/b$c;->Y:Z

    .line 542
    .line 543
    return-void

    .line 544
    :sswitch_20
    long-to-int p2, p2

    .line 545
    if-eq p2, v8, :cond_14

    .line 546
    .line 547
    if-eq p2, v7, :cond_13

    .line 548
    .line 549
    const/16 p3, 0x11

    .line 550
    .line 551
    if-eq p2, p3, :cond_12

    .line 552
    .line 553
    const/16 p3, 0x21

    .line 554
    .line 555
    if-eq p2, p3, :cond_11

    .line 556
    .line 557
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 558
    .line 559
    .line 560
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 561
    .line 562
    iput v0, p0, Lr4/b$c;->e:I

    .line 563
    .line 564
    return-void

    .line 565
    :cond_11
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 566
    .line 567
    .line 568
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 569
    .line 570
    const/4 p1, 0x5

    .line 571
    iput p1, p0, Lr4/b$c;->e:I

    .line 572
    .line 573
    return-void

    .line 574
    :cond_12
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 575
    .line 576
    .line 577
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 578
    .line 579
    iput v6, p0, Lr4/b$c;->e:I

    .line 580
    .line 581
    return-void

    .line 582
    :cond_13
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 583
    .line 584
    .line 585
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 586
    .line 587
    iput v8, p0, Lr4/b$c;->e:I

    .line 588
    .line 589
    return-void

    .line 590
    :cond_14
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 591
    .line 592
    .line 593
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 594
    .line 595
    iput v7, p0, Lr4/b$c;->e:I

    .line 596
    .line 597
    return-void

    .line 598
    :cond_15
    cmp-long p0, p2, v3

    .line 599
    .line 600
    if-nez p0, :cond_16

    .line 601
    .line 602
    goto :goto_0

    .line 603
    :cond_16
    new-instance p0, Ljava/lang/StringBuilder;

    .line 604
    .line 605
    const-string p1, "ContentEncodingScope "

    .line 606
    .line 607
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {p0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 611
    .line 612
    .line 613
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 614
    .line 615
    .line 616
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object p0

    .line 620
    invoke-static {v1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 621
    .line 622
    .line 623
    move-result-object p0

    .line 624
    throw p0

    .line 625
    :cond_17
    const-wide/16 p0, 0x0

    .line 626
    .line 627
    cmp-long p0, p2, p0

    .line 628
    .line 629
    if-nez p0, :cond_18

    .line 630
    .line 631
    goto :goto_0

    .line 632
    :cond_18
    new-instance p0, Ljava/lang/StringBuilder;

    .line 633
    .line 634
    const-string p1, "ContentEncodingOrder "

    .line 635
    .line 636
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 637
    .line 638
    .line 639
    invoke-virtual {p0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 640
    .line 641
    .line 642
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 643
    .line 644
    .line 645
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 646
    .line 647
    .line 648
    move-result-object p0

    .line 649
    invoke-static {v1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 650
    .line 651
    .line 652
    move-result-object p0

    .line 653
    throw p0

    .line 654
    :cond_19
    iget-boolean v0, p0, Lr4/b;->z:Z

    .line 655
    .line 656
    if-nez v0, :cond_1b

    .line 657
    .line 658
    invoke-virtual {p0, p1}, Lr4/b;->f(I)V

    .line 659
    .line 660
    .line 661
    iget-wide v3, p0, Lr4/b;->G:J

    .line 662
    .line 663
    cmp-long p1, v3, v1

    .line 664
    .line 665
    if-nez p1, :cond_1b

    .line 666
    .line 667
    iput-wide p2, p0, Lr4/b;->G:J

    .line 668
    .line 669
    return-void

    .line 670
    :cond_1a
    iget-boolean v0, p0, Lr4/b;->z:Z

    .line 671
    .line 672
    if-nez v0, :cond_1b

    .line 673
    .line 674
    invoke-virtual {p0, p1}, Lr4/b;->f(I)V

    .line 675
    .line 676
    .line 677
    iget-wide v3, p0, Lr4/b;->H:J

    .line 678
    .line 679
    cmp-long p1, v3, v1

    .line 680
    .line 681
    if-nez p1, :cond_1b

    .line 682
    .line 683
    iput-wide p2, p0, Lr4/b;->H:J

    .line 684
    .line 685
    :cond_1b
    :goto_0
    return-void

    .line 686
    nop

    .line 687
    :sswitch_data_0
    .sparse-switch
        0x83 -> :sswitch_20
        0x88 -> :sswitch_1f
        0x9b -> :sswitch_1e
        0x9f -> :sswitch_1d
        0xb0 -> :sswitch_1c
        0xb3 -> :sswitch_1b
        0xba -> :sswitch_1a
        0xd7 -> :sswitch_19
        0xe7 -> :sswitch_18
        0xee -> :sswitch_17
        0xf7 -> :sswitch_16
        0xfb -> :sswitch_15
        0x41e7 -> :sswitch_14
        0x4254 -> :sswitch_13
        0x4285 -> :sswitch_12
        0x42f7 -> :sswitch_11
        0x47e1 -> :sswitch_10
        0x47e8 -> :sswitch_f
        0x53ac -> :sswitch_e
        0x53b8 -> :sswitch_d
        0x54b0 -> :sswitch_c
        0x54b2 -> :sswitch_b
        0x54ba -> :sswitch_a
        0x55aa -> :sswitch_9
        0x55b2 -> :sswitch_8
        0x55ee -> :sswitch_7
        0x56aa -> :sswitch_6
        0x56bb -> :sswitch_5
        0x6264 -> :sswitch_4
        0x75a2 -> :sswitch_3
        0x7671 -> :sswitch_2
        0x23e383 -> :sswitch_1
        0x2ad7b1 -> :sswitch_0
    .end sparse-switch

    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    :pswitch_data_0
    .packed-switch 0x55b9
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(IJJ)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lr4/b$a;->a:Lr4/b;

    .line 2
    .line 3
    iget-object v0, p0, Lr4/b;->j0:LZ3/p;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/16 v0, 0xa0

    .line 9
    .line 10
    if-eq p1, v0, :cond_d

    .line 11
    .line 12
    const/16 v0, 0xae

    .line 13
    .line 14
    if-eq p1, v0, :cond_c

    .line 15
    .line 16
    const/16 v0, 0xb7

    .line 17
    .line 18
    const/4 v1, -0x1

    .line 19
    const-wide/16 v2, -0x1

    .line 20
    .line 21
    if-eq p1, v0, :cond_a

    .line 22
    .line 23
    const/16 v0, 0xbb

    .line 24
    .line 25
    if-eq p1, v0, :cond_9

    .line 26
    .line 27
    const/16 v0, 0x4dbb

    .line 28
    .line 29
    if-eq p1, v0, :cond_8

    .line 30
    .line 31
    const/16 v0, 0x5035

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    if-eq p1, v0, :cond_7

    .line 35
    .line 36
    const/16 v0, 0x55d0

    .line 37
    .line 38
    if-eq p1, v0, :cond_6

    .line 39
    .line 40
    const v0, 0x18538067

    .line 41
    .line 42
    .line 43
    if-eq p1, v0, :cond_3

    .line 44
    .line 45
    const p2, 0x1c53bb6b

    .line 46
    .line 47
    .line 48
    if-eq p1, p2, :cond_2

    .line 49
    .line 50
    const p2, 0x1f43b675

    .line 51
    .line 52
    .line 53
    if-eq p1, p2, :cond_0

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    iget-boolean p1, p0, Lr4/b;->z:Z

    .line 57
    .line 58
    if-nez p1, :cond_b

    .line 59
    .line 60
    iget-boolean p1, p0, Lr4/b;->d:Z

    .line 61
    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    iget-wide p1, p0, Lr4/b;->K:J

    .line 65
    .line 66
    cmp-long p1, p1, v2

    .line 67
    .line 68
    if-eqz p1, :cond_1

    .line 69
    .line 70
    iput-boolean v1, p0, Lr4/b;->J:Z

    .line 71
    .line 72
    return-void

    .line 73
    :cond_1
    iget-object p1, p0, Lr4/b;->j0:LZ3/p;

    .line 74
    .line 75
    new-instance p2, LZ3/F$b;

    .line 76
    .line 77
    iget-wide p3, p0, Lr4/b;->v:J

    .line 78
    .line 79
    invoke-direct {p2, p3, p4}, LZ3/F$b;-><init>(J)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p1, p2}, LZ3/p;->b(LZ3/F;)V

    .line 83
    .line 84
    .line 85
    iput-boolean v1, p0, Lr4/b;->z:Z

    .line 86
    .line 87
    return-void

    .line 88
    :cond_2
    iget-boolean p1, p0, Lr4/b;->z:Z

    .line 89
    .line 90
    if-nez p1, :cond_b

    .line 91
    .line 92
    iput-boolean v1, p0, Lr4/b;->D:Z

    .line 93
    .line 94
    return-void

    .line 95
    :cond_3
    iget-wide v0, p0, Lr4/b;->s:J

    .line 96
    .line 97
    cmp-long p1, v0, v2

    .line 98
    .line 99
    if-eqz p1, :cond_5

    .line 100
    .line 101
    cmp-long p1, v0, p2

    .line 102
    .line 103
    if-nez p1, :cond_4

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_4
    const-string p0, "Multiple Segment elements not supported"

    .line 107
    .line 108
    const/4 p1, 0x0

    .line 109
    invoke-static {p1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    throw p0

    .line 114
    :cond_5
    :goto_0
    iput-wide p2, p0, Lr4/b;->s:J

    .line 115
    .line 116
    iput-wide p4, p0, Lr4/b;->r:J

    .line 117
    .line 118
    return-void

    .line 119
    :cond_6
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 120
    .line 121
    .line 122
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 123
    .line 124
    iput-boolean v1, p0, Lr4/b$c;->z:Z

    .line 125
    .line 126
    return-void

    .line 127
    :cond_7
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 128
    .line 129
    .line 130
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 131
    .line 132
    iput-boolean v1, p0, Lr4/b$c;->i:Z

    .line 133
    .line 134
    return-void

    .line 135
    :cond_8
    iput v1, p0, Lr4/b;->A:I

    .line 136
    .line 137
    iput-wide v2, p0, Lr4/b;->B:J

    .line 138
    .line 139
    return-void

    .line 140
    :cond_9
    iget-boolean p2, p0, Lr4/b;->z:Z

    .line 141
    .line 142
    if-nez p2, :cond_b

    .line 143
    .line 144
    invoke-virtual {p0, p1}, Lr4/b;->f(I)V

    .line 145
    .line 146
    .line 147
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    iput-wide p1, p0, Lr4/b;->E:J

    .line 153
    .line 154
    return-void

    .line 155
    :cond_a
    iget-boolean p2, p0, Lr4/b;->z:Z

    .line 156
    .line 157
    if-nez p2, :cond_b

    .line 158
    .line 159
    invoke-virtual {p0, p1}, Lr4/b;->f(I)V

    .line 160
    .line 161
    .line 162
    iput v1, p0, Lr4/b;->F:I

    .line 163
    .line 164
    iput-wide v2, p0, Lr4/b;->G:J

    .line 165
    .line 166
    iput-wide v2, p0, Lr4/b;->H:J

    .line 167
    .line 168
    :cond_b
    :goto_1
    return-void

    .line 169
    :cond_c
    new-instance p1, Lr4/b$c;

    .line 170
    .line 171
    invoke-direct {p1}, Lr4/b$c;-><init>()V

    .line 172
    .line 173
    .line 174
    iput-object p1, p0, Lr4/b;->y:Lr4/b$c;

    .line 175
    .line 176
    iget-boolean p0, p0, Lr4/b;->w:Z

    .line 177
    .line 178
    iput-boolean p0, p1, Lr4/b$c;->a:Z

    .line 179
    .line 180
    return-void

    .line 181
    :cond_d
    const/4 p1, 0x0

    .line 182
    iput-boolean p1, p0, Lr4/b;->Y:Z

    .line 183
    .line 184
    const-wide/16 p1, 0x0

    .line 185
    .line 186
    iput-wide p1, p0, Lr4/b;->Z:J

    .line 187
    .line 188
    return-void
.end method

.method public final e(ILjava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lr4/b$a;->a:Lr4/b;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/16 v0, 0x86

    .line 7
    .line 8
    if-eq p1, v0, :cond_5

    .line 9
    .line 10
    const/16 v0, 0x4282

    .line 11
    .line 12
    if-eq p1, v0, :cond_2

    .line 13
    .line 14
    const/16 v0, 0x536e

    .line 15
    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const v0, 0x22b59c

    .line 19
    .line 20
    .line 21
    if-eq p1, v0, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 28
    .line 29
    iput-object p2, p0, Lr4/b$c;->Z:Ljava/lang/String;

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 36
    .line 37
    iput-object p2, p0, Lr4/b$c;->b:Ljava/lang/String;

    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    const-string p1, "webm"

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_4

    .line 47
    .line 48
    const-string v0, "matroska"

    .line 49
    .line 50
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string p1, "DocType "

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string p1, " not supported"

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    const/4 p1, 0x0

    .line 77
    invoke-static {p1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    throw p0

    .line 82
    :cond_4
    :goto_0
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    iput-boolean p1, p0, Lr4/b;->w:Z

    .line 87
    .line 88
    return-void

    .line 89
    :cond_5
    invoke-virtual {p0, p1}, Lr4/b;->g(I)V

    .line 90
    .line 91
    .line 92
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 93
    .line 94
    iput-object p2, p0, Lr4/b$c;->c:Ljava/lang/String;

    .line 95
    .line 96
    return-void
.end method
