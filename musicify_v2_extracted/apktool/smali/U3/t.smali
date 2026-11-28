.class public abstract LU3/t;
.super LU3/v;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU3/t$a;
    }
.end annotation


# virtual methods
.method public final c(LU3/t$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e([Landroidx/media3/exoplayer/k;LR3/T;LR3/v$b;Lz3/M;)LU3/w;
    .locals 34
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v4, 0x5

    .line 6
    array-length v5, v0

    .line 7
    const/4 v6, 0x1

    .line 8
    add-int/2addr v5, v6

    .line 9
    new-array v5, v5, [I

    .line 10
    .line 11
    array-length v7, v0

    .line 12
    add-int/2addr v7, v6

    .line 13
    new-array v8, v7, [[Lz3/N;

    .line 14
    .line 15
    array-length v9, v0

    .line 16
    add-int/2addr v9, v6

    .line 17
    new-array v14, v9, [[[I

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    invoke-static {v9, v9, v9, v9}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 21
    .line 22
    .line 23
    move-result v10

    .line 24
    move v11, v9

    .line 25
    :goto_0
    if-ge v11, v7, :cond_0

    .line 26
    .line 27
    iget v12, v1, LR3/T;->a:I

    .line 28
    .line 29
    new-array v13, v12, [Lz3/N;

    .line 30
    .line 31
    aput-object v13, v8, v11

    .line 32
    .line 33
    new-array v12, v12, [[I

    .line 34
    .line 35
    aput-object v12, v14, v11

    .line 36
    .line 37
    add-int/2addr v11, v6

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    array-length v7, v0

    .line 40
    new-array v13, v7, [I

    .line 41
    .line 42
    move v11, v9

    .line 43
    :goto_1
    if-ge v11, v7, :cond_1

    .line 44
    .line 45
    aget-object v12, v0, v11

    .line 46
    .line 47
    invoke-interface {v12}, Landroidx/media3/exoplayer/k;->supportsMixedMimeTypeAdaptation()I

    .line 48
    .line 49
    .line 50
    move-result v12

    .line 51
    aput v12, v13, v11

    .line 52
    .line 53
    add-int/2addr v11, v6

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move v7, v9

    .line 56
    :goto_2
    iget v11, v1, LR3/T;->a:I

    .line 57
    .line 58
    if-ge v7, v11, :cond_a

    .line 59
    .line 60
    invoke-virtual {v1, v7}, LR3/T;->a(I)Lz3/N;

    .line 61
    .line 62
    .line 63
    move-result-object v11

    .line 64
    iget v12, v11, Lz3/N;->c:I

    .line 65
    .line 66
    if-ne v12, v4, :cond_2

    .line 67
    .line 68
    move v12, v6

    .line 69
    goto :goto_3

    .line 70
    :cond_2
    move v12, v9

    .line 71
    :goto_3
    array-length v15, v0

    .line 72
    move/from16 v16, v6

    .line 73
    .line 74
    move v2, v9

    .line 75
    move v4, v2

    .line 76
    :goto_4
    array-length v3, v0

    .line 77
    if-ge v2, v3, :cond_7

    .line 78
    .line 79
    aget-object v3, v0, v2

    .line 80
    .line 81
    move/from16 v18, v6

    .line 82
    .line 83
    move v6, v9

    .line 84
    :goto_5
    iget v1, v11, Lz3/N;->a:I

    .line 85
    .line 86
    if-ge v6, v1, :cond_3

    .line 87
    .line 88
    iget-object v1, v11, Lz3/N;->d:[Lz3/r;

    .line 89
    .line 90
    aget-object v1, v1, v6

    .line 91
    .line 92
    invoke-interface {v3, v1}, Landroidx/media3/exoplayer/k;->a(Lz3/r;)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    and-int/lit8 v1, v1, 0x7

    .line 97
    .line 98
    invoke-static {v9, v1}, Ljava/lang/Math;->max(II)I

    .line 99
    .line 100
    .line 101
    move-result v9

    .line 102
    add-int/lit8 v6, v6, 0x1

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_3
    aget v1, v5, v2

    .line 106
    .line 107
    if-nez v1, :cond_4

    .line 108
    .line 109
    move/from16 v1, v18

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_4
    const/4 v1, 0x0

    .line 113
    :goto_6
    if-gt v9, v4, :cond_5

    .line 114
    .line 115
    if-ne v9, v4, :cond_6

    .line 116
    .line 117
    if-eqz v12, :cond_6

    .line 118
    .line 119
    if-nez v16, :cond_6

    .line 120
    .line 121
    if-eqz v1, :cond_6

    .line 122
    .line 123
    :cond_5
    move/from16 v16, v1

    .line 124
    .line 125
    move v15, v2

    .line 126
    move v4, v9

    .line 127
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 128
    .line 129
    move-object/from16 v1, p2

    .line 130
    .line 131
    move/from16 v6, v18

    .line 132
    .line 133
    const/4 v9, 0x0

    .line 134
    goto :goto_4

    .line 135
    :cond_7
    move/from16 v18, v6

    .line 136
    .line 137
    array-length v1, v0

    .line 138
    if-ne v15, v1, :cond_8

    .line 139
    .line 140
    iget v1, v11, Lz3/N;->a:I

    .line 141
    .line 142
    new-array v1, v1, [I

    .line 143
    .line 144
    goto :goto_8

    .line 145
    :cond_8
    aget-object v1, v0, v15

    .line 146
    .line 147
    iget v2, v11, Lz3/N;->a:I

    .line 148
    .line 149
    new-array v2, v2, [I

    .line 150
    .line 151
    const/4 v3, 0x0

    .line 152
    :goto_7
    iget v4, v11, Lz3/N;->a:I

    .line 153
    .line 154
    if-ge v3, v4, :cond_9

    .line 155
    .line 156
    iget-object v4, v11, Lz3/N;->d:[Lz3/r;

    .line 157
    .line 158
    aget-object v4, v4, v3

    .line 159
    .line 160
    invoke-interface {v1, v4}, Landroidx/media3/exoplayer/k;->a(Lz3/r;)I

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    aput v4, v2, v3

    .line 165
    .line 166
    add-int/lit8 v3, v3, 0x1

    .line 167
    .line 168
    goto :goto_7

    .line 169
    :cond_9
    move-object v1, v2

    .line 170
    :goto_8
    aget v2, v5, v15

    .line 171
    .line 172
    aget-object v3, v8, v15

    .line 173
    .line 174
    aput-object v11, v3, v2

    .line 175
    .line 176
    aget-object v3, v14, v15

    .line 177
    .line 178
    aput-object v1, v3, v2

    .line 179
    .line 180
    add-int/lit8 v2, v2, 0x1

    .line 181
    .line 182
    aput v2, v5, v15

    .line 183
    .line 184
    add-int/lit8 v7, v7, 0x1

    .line 185
    .line 186
    move-object/from16 v1, p2

    .line 187
    .line 188
    move/from16 v6, v18

    .line 189
    .line 190
    const/4 v4, 0x5

    .line 191
    const/4 v9, 0x0

    .line 192
    goto/16 :goto_2

    .line 193
    .line 194
    :cond_a
    move/from16 v18, v6

    .line 195
    .line 196
    array-length v1, v0

    .line 197
    new-array v12, v1, [LR3/T;

    .line 198
    .line 199
    array-length v1, v0

    .line 200
    new-array v1, v1, [Ljava/lang/String;

    .line 201
    .line 202
    array-length v2, v0

    .line 203
    new-array v11, v2, [I

    .line 204
    .line 205
    const/4 v2, 0x0

    .line 206
    :goto_9
    array-length v3, v0

    .line 207
    if-ge v2, v3, :cond_b

    .line 208
    .line 209
    aget v3, v5, v2

    .line 210
    .line 211
    new-instance v4, LR3/T;

    .line 212
    .line 213
    aget-object v6, v8, v2

    .line 214
    .line 215
    invoke-static {v6, v3}, LC3/d0;->P([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    check-cast v6, [Lz3/N;

    .line 220
    .line 221
    invoke-direct {v4, v6}, LR3/T;-><init>([Lz3/N;)V

    .line 222
    .line 223
    .line 224
    aput-object v4, v12, v2

    .line 225
    .line 226
    aget-object v4, v14, v2

    .line 227
    .line 228
    invoke-static {v4, v3}, LC3/d0;->P([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    check-cast v3, [[I

    .line 233
    .line 234
    aput-object v3, v14, v2

    .line 235
    .line 236
    aget-object v3, v0, v2

    .line 237
    .line 238
    invoke-interface {v3}, Landroidx/media3/exoplayer/k;->getName()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    aput-object v3, v1, v2

    .line 243
    .line 244
    aget-object v3, v0, v2

    .line 245
    .line 246
    check-cast v3, Landroidx/media3/exoplayer/a;

    .line 247
    .line 248
    iget v3, v3, Landroidx/media3/exoplayer/a;->b:I

    .line 249
    .line 250
    aput v3, v11, v2

    .line 251
    .line 252
    add-int/lit8 v2, v2, 0x1

    .line 253
    .line 254
    goto :goto_9

    .line 255
    :cond_b
    array-length v1, v0

    .line 256
    aget v1, v5, v1

    .line 257
    .line 258
    new-instance v15, LR3/T;

    .line 259
    .line 260
    array-length v0, v0

    .line 261
    aget-object v0, v8, v0

    .line 262
    .line 263
    invoke-static {v0, v1}, LC3/d0;->P([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    check-cast v0, [Lz3/N;

    .line 268
    .line 269
    invoke-direct {v15, v0}, LR3/T;-><init>([Lz3/N;)V

    .line 270
    .line 271
    .line 272
    move v0, v10

    .line 273
    new-instance v10, LU3/t$a;

    .line 274
    .line 275
    invoke-direct/range {v10 .. v15}, LU3/t$a;-><init>([I[LR3/T;[I[[[ILR3/T;)V

    .line 276
    .line 277
    .line 278
    move-object/from16 v1, p0

    .line 279
    .line 280
    check-cast v1, LU3/n;

    .line 281
    .line 282
    iget-object v2, v1, LU3/n;->c:Ljava/lang/Object;

    .line 283
    .line 284
    monitor-enter v2

    .line 285
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    iput-object v3, v1, LU3/n;->g:Ljava/lang/Thread;

    .line 290
    .line 291
    iget-object v3, v1, LU3/n;->f:LU3/n$d;

    .line 292
    .line 293
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 294
    iget-object v2, v1, LU3/n;->j:Ljava/lang/Boolean;

    .line 295
    .line 296
    if-nez v2, :cond_c

    .line 297
    .line 298
    iget-object v2, v1, LU3/n;->d:Landroid/content/Context;

    .line 299
    .line 300
    if-eqz v2, :cond_c

    .line 301
    .line 302
    invoke-static {v2}, LC3/d0;->L(Landroid/content/Context;)Z

    .line 303
    .line 304
    .line 305
    move-result v2

    .line 306
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    iput-object v2, v1, LU3/n;->j:Ljava/lang/Boolean;

    .line 311
    .line 312
    :cond_c
    iget-boolean v2, v3, LU3/n$d;->A0:Z

    .line 313
    .line 314
    if-eqz v2, :cond_d

    .line 315
    .line 316
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 317
    .line 318
    const/16 v4, 0x20

    .line 319
    .line 320
    if-lt v2, v4, :cond_d

    .line 321
    .line 322
    iget-object v2, v1, LU3/n;->h:LW3/j;

    .line 323
    .line 324
    if-nez v2, :cond_d

    .line 325
    .line 326
    new-instance v2, LW3/j;

    .line 327
    .line 328
    iget-object v4, v1, LU3/n;->d:Landroid/content/Context;

    .line 329
    .line 330
    new-instance v5, LU3/f;

    .line 331
    .line 332
    const/4 v6, 0x0

    .line 333
    invoke-direct {v5, v1, v6}, LU3/f;-><init>(Ljava/lang/Object;I)V

    .line 334
    .line 335
    .line 336
    iget-object v6, v1, LU3/n;->j:Ljava/lang/Boolean;

    .line 337
    .line 338
    invoke-direct {v2, v4, v5, v6}, LW3/j;-><init>(Landroid/content/Context;Ljava/lang/Runnable;Ljava/lang/Boolean;)V

    .line 339
    .line 340
    .line 341
    iput-object v2, v1, LU3/n;->h:LW3/j;

    .line 342
    .line 343
    :cond_d
    iget v2, v10, LU3/t$a;->a:I

    .line 344
    .line 345
    new-array v4, v2, [LU3/q$a;

    .line 346
    .line 347
    invoke-static {v10, v3, v4}, LU3/n;->k(LU3/t$a;LU3/n$d;[LU3/q$a;)V

    .line 348
    .line 349
    .line 350
    invoke-static {v10, v3, v4}, LU3/n;->i(LU3/t$a;LU3/n$d;[LU3/q$a;)V

    .line 351
    .line 352
    .line 353
    invoke-static {v10, v3, v4}, LU3/n;->j(LU3/t$a;LU3/n$d;[LU3/q$a;)V

    .line 354
    .line 355
    .line 356
    iget v5, v10, LU3/t$a;->a:I

    .line 357
    .line 358
    move/from16 v6, v18

    .line 359
    .line 360
    invoke-static {v4, v6}, LU3/n;->m([LU3/q$a;I)Landroid/util/Pair;

    .line 361
    .line 362
    .line 363
    move-result-object v7

    .line 364
    iget v6, v10, LU3/t$a;->a:I

    .line 365
    .line 366
    if-nez v7, :cond_10

    .line 367
    .line 368
    const/4 v7, 0x0

    .line 369
    :goto_a
    if-ge v7, v6, :cond_f

    .line 370
    .line 371
    aget v8, v11, v7

    .line 372
    .line 373
    const/4 v9, 0x2

    .line 374
    if-ne v9, v8, :cond_e

    .line 375
    .line 376
    aget-object v8, v12, v7

    .line 377
    .line 378
    iget v8, v8, LR3/T;->a:I

    .line 379
    .line 380
    if-lez v8, :cond_e

    .line 381
    .line 382
    const/4 v7, 0x1

    .line 383
    :goto_b
    const/4 v8, 0x1

    .line 384
    goto :goto_c

    .line 385
    :cond_e
    const/4 v8, 0x1

    .line 386
    add-int/2addr v7, v8

    .line 387
    goto :goto_a

    .line 388
    :cond_f
    const/4 v7, 0x0

    .line 389
    goto :goto_b

    .line 390
    :goto_c
    new-instance v9, LU3/j;

    .line 391
    .line 392
    invoke-direct {v9, v1, v3, v7, v13}, LU3/j;-><init>(LU3/n;LU3/n$d;Z[I)V

    .line 393
    .line 394
    .line 395
    new-instance v7, LU3/k;

    .line 396
    .line 397
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 398
    .line 399
    .line 400
    invoke-static {v8, v10, v14, v9, v7}, LU3/n;->s(ILU3/t$a;[[[ILU3/n$g$a;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 401
    .line 402
    .line 403
    move-result-object v7

    .line 404
    if-eqz v7, :cond_10

    .line 405
    .line 406
    iget-object v8, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 407
    .line 408
    check-cast v8, Ljava/lang/Integer;

    .line 409
    .line 410
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 411
    .line 412
    .line 413
    move-result v8

    .line 414
    iget-object v9, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 415
    .line 416
    check-cast v9, LU3/q$a;

    .line 417
    .line 418
    aput-object v9, v4, v8

    .line 419
    .line 420
    :cond_10
    if-nez v7, :cond_11

    .line 421
    .line 422
    const/4 v7, 0x0

    .line 423
    :goto_d
    const/4 v9, 0x2

    .line 424
    goto :goto_e

    .line 425
    :cond_11
    iget-object v7, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 426
    .line 427
    check-cast v7, LU3/q$a;

    .line 428
    .line 429
    iget-object v8, v7, LU3/q$a;->a:Lz3/N;

    .line 430
    .line 431
    iget-object v7, v7, LU3/q$a;->b:[I

    .line 432
    .line 433
    const/16 v19, 0x0

    .line 434
    .line 435
    aget v7, v7, v19

    .line 436
    .line 437
    iget-object v8, v8, Lz3/N;->d:[Lz3/r;

    .line 438
    .line 439
    aget-object v7, v8, v7

    .line 440
    .line 441
    iget-object v7, v7, Lz3/r;->d:Ljava/lang/String;

    .line 442
    .line 443
    goto :goto_d

    .line 444
    :goto_e
    invoke-static {v4, v9}, LU3/n;->m([LU3/q$a;I)Landroid/util/Pair;

    .line 445
    .line 446
    .line 447
    move-result-object v8

    .line 448
    const/4 v15, 0x4

    .line 449
    invoke-static {v4, v15}, LU3/n;->m([LU3/q$a;I)Landroid/util/Pair;

    .line 450
    .line 451
    .line 452
    move-result-object v16

    .line 453
    iget-object v15, v1, LU3/n;->d:Landroid/content/Context;

    .line 454
    .line 455
    if-nez v8, :cond_18

    .line 456
    .line 457
    if-nez v16, :cond_18

    .line 458
    .line 459
    iget-object v8, v3, Lz3/P;->w:Lz3/P$a;

    .line 460
    .line 461
    iget v8, v8, Lz3/P$a;->a:I

    .line 462
    .line 463
    if-ne v8, v9, :cond_12

    .line 464
    .line 465
    move v13, v9

    .line 466
    const/4 v8, 0x0

    .line 467
    goto :goto_10

    .line 468
    :cond_12
    iget-boolean v8, v3, Lz3/P;->k:Z

    .line 469
    .line 470
    if-eqz v8, :cond_13

    .line 471
    .line 472
    if-eqz v15, :cond_13

    .line 473
    .line 474
    invoke-static {v15}, LC3/d0;->v(Landroid/content/Context;)Landroid/graphics/Point;

    .line 475
    .line 476
    .line 477
    move-result-object v8

    .line 478
    goto :goto_f

    .line 479
    :cond_13
    const/4 v8, 0x0

    .line 480
    :goto_f
    new-instance v9, LU3/h;

    .line 481
    .line 482
    invoke-direct {v9, v3, v7, v13, v8}, LU3/h;-><init>(LU3/n$d;Ljava/lang/String;[ILandroid/graphics/Point;)V

    .line 483
    .line 484
    .line 485
    new-instance v8, LU3/i;

    .line 486
    .line 487
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 488
    .line 489
    .line 490
    const/4 v13, 0x2

    .line 491
    invoke-static {v13, v10, v14, v9, v8}, LU3/n;->s(ILU3/t$a;[[[ILU3/n$g$a;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 492
    .line 493
    .line 494
    move-result-object v8

    .line 495
    :goto_10
    iget-boolean v9, v3, Lz3/P;->E:Z

    .line 496
    .line 497
    if-nez v9, :cond_15

    .line 498
    .line 499
    if-nez v8, :cond_14

    .line 500
    .line 501
    goto :goto_12

    .line 502
    :cond_14
    :goto_11
    move-object/from16 p1, v11

    .line 503
    .line 504
    const/4 v9, 0x0

    .line 505
    goto :goto_13

    .line 506
    :cond_15
    :goto_12
    iget-object v9, v3, Lz3/P;->w:Lz3/P$a;

    .line 507
    .line 508
    iget v9, v9, Lz3/P$a;->a:I

    .line 509
    .line 510
    if-ne v9, v13, :cond_16

    .line 511
    .line 512
    goto :goto_11

    .line 513
    :cond_16
    new-instance v9, LFd/b;

    .line 514
    .line 515
    const/4 v13, 0x5

    .line 516
    invoke-direct {v9, v3, v13}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 517
    .line 518
    .line 519
    new-instance v13, LU3/g;

    .line 520
    .line 521
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 522
    .line 523
    .line 524
    move-object/from16 p1, v11

    .line 525
    .line 526
    const/4 v11, 0x4

    .line 527
    invoke-static {v11, v10, v14, v9, v13}, LU3/n;->s(ILU3/t$a;[[[ILU3/n$g$a;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 528
    .line 529
    .line 530
    move-result-object v9

    .line 531
    :goto_13
    if-eqz v9, :cond_17

    .line 532
    .line 533
    iget-object v8, v9, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 534
    .line 535
    check-cast v8, Ljava/lang/Integer;

    .line 536
    .line 537
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 538
    .line 539
    .line 540
    move-result v8

    .line 541
    iget-object v9, v9, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 542
    .line 543
    check-cast v9, LU3/q$a;

    .line 544
    .line 545
    aput-object v9, v4, v8

    .line 546
    .line 547
    goto :goto_14

    .line 548
    :cond_17
    if-eqz v8, :cond_19

    .line 549
    .line 550
    iget-object v9, v8, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 551
    .line 552
    check-cast v9, Ljava/lang/Integer;

    .line 553
    .line 554
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 555
    .line 556
    .line 557
    move-result v9

    .line 558
    iget-object v8, v8, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 559
    .line 560
    check-cast v8, LU3/q$a;

    .line 561
    .line 562
    aput-object v8, v4, v9

    .line 563
    .line 564
    goto :goto_14

    .line 565
    :cond_18
    move-object/from16 p1, v11

    .line 566
    .line 567
    :cond_19
    :goto_14
    const/4 v8, 0x3

    .line 568
    invoke-static {v4, v8}, LU3/n;->m([LU3/q$a;I)Landroid/util/Pair;

    .line 569
    .line 570
    .line 571
    move-result-object v9

    .line 572
    if-nez v9, :cond_1f

    .line 573
    .line 574
    iget-object v9, v3, Lz3/P;->w:Lz3/P$a;

    .line 575
    .line 576
    iget v9, v9, Lz3/P$a;->a:I

    .line 577
    .line 578
    const/4 v13, 0x2

    .line 579
    if-ne v9, v13, :cond_1a

    .line 580
    .line 581
    const/4 v7, 0x0

    .line 582
    goto :goto_17

    .line 583
    :cond_1a
    iget-boolean v9, v3, Lz3/P;->B:Z

    .line 584
    .line 585
    if-eqz v9, :cond_1e

    .line 586
    .line 587
    if-nez v15, :cond_1b

    .line 588
    .line 589
    goto :goto_15

    .line 590
    :cond_1b
    const-string v9, "captioning"

    .line 591
    .line 592
    invoke-virtual {v15, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v9

    .line 596
    check-cast v9, Landroid/view/accessibility/CaptioningManager;

    .line 597
    .line 598
    if-eqz v9, :cond_1e

    .line 599
    .line 600
    invoke-virtual {v9}, Landroid/view/accessibility/CaptioningManager;->isEnabled()Z

    .line 601
    .line 602
    .line 603
    move-result v11

    .line 604
    if-nez v11, :cond_1c

    .line 605
    .line 606
    goto :goto_15

    .line 607
    :cond_1c
    invoke-virtual {v9}, Landroid/view/accessibility/CaptioningManager;->getLocale()Ljava/util/Locale;

    .line 608
    .line 609
    .line 610
    move-result-object v9

    .line 611
    if-nez v9, :cond_1d

    .line 612
    .line 613
    goto :goto_15

    .line 614
    :cond_1d
    sget v11, LC3/d0;->a:I

    .line 615
    .line 616
    invoke-virtual {v9}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v9

    .line 620
    goto :goto_16

    .line 621
    :cond_1e
    :goto_15
    const/4 v9, 0x0

    .line 622
    :goto_16
    new-instance v11, LU3/l;

    .line 623
    .line 624
    invoke-direct {v11, v3, v7, v9}, LU3/l;-><init>(LU3/n$d;Ljava/lang/String;Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    new-instance v7, LU3/m;

    .line 628
    .line 629
    const/4 v9, 0x0

    .line 630
    invoke-direct {v7, v9}, LU3/m;-><init>(I)V

    .line 631
    .line 632
    .line 633
    invoke-static {v8, v10, v14, v11, v7}, LU3/n;->s(ILU3/t$a;[[[ILU3/n$g$a;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 634
    .line 635
    .line 636
    move-result-object v7

    .line 637
    :goto_17
    if-eqz v7, :cond_1f

    .line 638
    .line 639
    iget-object v9, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 640
    .line 641
    check-cast v9, Ljava/lang/Integer;

    .line 642
    .line 643
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 644
    .line 645
    .line 646
    move-result v9

    .line 647
    iget-object v7, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 648
    .line 649
    check-cast v7, LU3/q$a;

    .line 650
    .line 651
    aput-object v7, v4, v9

    .line 652
    .line 653
    :cond_1f
    iget-object v7, v3, Lz3/P;->w:Lz3/P$a;

    .line 654
    .line 655
    iget v7, v7, Lz3/P$a;->a:I

    .line 656
    .line 657
    const/4 v13, 0x2

    .line 658
    if-ne v7, v13, :cond_21

    .line 659
    .line 660
    move-object/from16 v21, v12

    .line 661
    .line 662
    move-object/from16 v22, v14

    .line 663
    .line 664
    :cond_20
    const/4 v9, 0x1

    .line 665
    goto/16 :goto_25

    .line 666
    .line 667
    :cond_21
    sget v7, LUf/L;->c:I

    .line 668
    .line 669
    new-instance v7, LUf/L$a;

    .line 670
    .line 671
    const/4 v11, 0x4

    .line 672
    invoke-direct {v7, v11}, LUf/C$a;-><init>(I)V

    .line 673
    .line 674
    .line 675
    const/4 v9, 0x0

    .line 676
    :goto_18
    if-ge v9, v2, :cond_25

    .line 677
    .line 678
    aget-object v11, v4, v9

    .line 679
    .line 680
    if-eqz v11, :cond_24

    .line 681
    .line 682
    iget-object v13, v3, LU3/n$d;->E0:Landroid/util/SparseBooleanArray;

    .line 683
    .line 684
    invoke-virtual {v13, v9}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 685
    .line 686
    .line 687
    move-result v13

    .line 688
    if-nez v13, :cond_24

    .line 689
    .line 690
    iget-object v13, v11, LU3/q$a;->a:Lz3/N;

    .line 691
    .line 692
    iget v15, v13, Lz3/N;->c:I

    .line 693
    .line 694
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 695
    .line 696
    .line 697
    move-result-object v15

    .line 698
    iget-object v8, v3, Lz3/P;->I:LUf/L;

    .line 699
    .line 700
    invoke-virtual {v8, v15}, LUf/C;->contains(Ljava/lang/Object;)Z

    .line 701
    .line 702
    .line 703
    move-result v8

    .line 704
    if-nez v8, :cond_24

    .line 705
    .line 706
    iget-object v8, v13, Lz3/N;->b:Ljava/lang/String;

    .line 707
    .line 708
    invoke-virtual {v7, v8}, LUf/L$a;->g(Ljava/lang/Object;)LUf/L$a;

    .line 709
    .line 710
    .line 711
    const/4 v8, 0x0

    .line 712
    :goto_19
    iget-object v15, v11, LU3/q$a;->b:[I

    .line 713
    .line 714
    move/from16 v16, v9

    .line 715
    .line 716
    array-length v9, v15

    .line 717
    if-ge v8, v9, :cond_23

    .line 718
    .line 719
    aget v9, v15, v8

    .line 720
    .line 721
    iget-object v15, v13, Lz3/N;->d:[Lz3/r;

    .line 722
    .line 723
    aget-object v9, v15, v9

    .line 724
    .line 725
    iget-object v9, v9, Lz3/r;->m:Ljava/lang/String;

    .line 726
    .line 727
    if-eqz v9, :cond_22

    .line 728
    .line 729
    invoke-virtual {v7, v9}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 730
    .line 731
    .line 732
    :cond_22
    const/16 v18, 0x1

    .line 733
    .line 734
    add-int/lit8 v8, v8, 0x1

    .line 735
    .line 736
    move/from16 v9, v16

    .line 737
    .line 738
    goto :goto_19

    .line 739
    :cond_23
    :goto_1a
    const/16 v18, 0x1

    .line 740
    .line 741
    goto :goto_1b

    .line 742
    :cond_24
    move/from16 v16, v9

    .line 743
    .line 744
    goto :goto_1a

    .line 745
    :goto_1b
    add-int/lit8 v9, v16, 0x1

    .line 746
    .line 747
    const/4 v8, 0x3

    .line 748
    goto :goto_18

    .line 749
    :cond_25
    invoke-virtual {v7}, LUf/L$a;->h()LUf/L;

    .line 750
    .line 751
    .line 752
    move-result-object v7

    .line 753
    new-instance v8, Ljava/util/ArrayList;

    .line 754
    .line 755
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 756
    .line 757
    .line 758
    new-instance v9, Ljava/util/ArrayList;

    .line 759
    .line 760
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 761
    .line 762
    .line 763
    const/4 v11, 0x0

    .line 764
    :goto_1c
    if-ge v11, v6, :cond_2a

    .line 765
    .line 766
    aget v13, p1, v11

    .line 767
    .line 768
    const/4 v15, 0x5

    .line 769
    if-eq v13, v15, :cond_27

    .line 770
    .line 771
    move/from16 v16, v11

    .line 772
    .line 773
    :cond_26
    move-object/from16 v21, v12

    .line 774
    .line 775
    move-object/from16 v22, v14

    .line 776
    .line 777
    const/16 v18, 0x1

    .line 778
    .line 779
    goto :goto_1f

    .line 780
    :cond_27
    aget-object v13, v12, v11

    .line 781
    .line 782
    move/from16 v16, v11

    .line 783
    .line 784
    const/4 v15, 0x0

    .line 785
    :goto_1d
    iget v11, v13, LR3/T;->a:I

    .line 786
    .line 787
    if-ge v15, v11, :cond_26

    .line 788
    .line 789
    invoke-virtual {v13, v15}, LR3/T;->a(I)Lz3/N;

    .line 790
    .line 791
    .line 792
    move-result-object v11

    .line 793
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 794
    .line 795
    .line 796
    aget-object v20, v14, v16

    .line 797
    .line 798
    aget-object v20, v20, v15

    .line 799
    .line 800
    invoke-virtual/range {v20 .. v20}, [I->clone()Ljava/lang/Object;

    .line 801
    .line 802
    .line 803
    move-result-object v20

    .line 804
    move-object/from16 v21, v12

    .line 805
    .line 806
    move-object/from16 v12, v20

    .line 807
    .line 808
    check-cast v12, [I

    .line 809
    .line 810
    move-object/from16 v20, v13

    .line 811
    .line 812
    move-object/from16 v22, v14

    .line 813
    .line 814
    const/4 v13, 0x0

    .line 815
    :goto_1e
    array-length v14, v12

    .line 816
    if-ge v13, v14, :cond_29

    .line 817
    .line 818
    iget-object v14, v11, Lz3/N;->d:[Lz3/r;

    .line 819
    .line 820
    aget-object v14, v14, v13

    .line 821
    .line 822
    iget-object v14, v14, Lz3/r;->m:Ljava/lang/String;

    .line 823
    .line 824
    if-eqz v14, :cond_28

    .line 825
    .line 826
    invoke-virtual {v7, v14}, LUf/C;->contains(Ljava/lang/Object;)Z

    .line 827
    .line 828
    .line 829
    move-result v14

    .line 830
    if-nez v14, :cond_28

    .line 831
    .line 832
    aput v0, v12, v13

    .line 833
    .line 834
    :cond_28
    const/16 v18, 0x1

    .line 835
    .line 836
    add-int/lit8 v13, v13, 0x1

    .line 837
    .line 838
    goto :goto_1e

    .line 839
    :cond_29
    const/16 v18, 0x1

    .line 840
    .line 841
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 842
    .line 843
    .line 844
    add-int/lit8 v15, v15, 0x1

    .line 845
    .line 846
    move-object/from16 v13, v20

    .line 847
    .line 848
    move-object/from16 v12, v21

    .line 849
    .line 850
    move-object/from16 v14, v22

    .line 851
    .line 852
    goto :goto_1d

    .line 853
    :goto_1f
    add-int/lit8 v11, v16, 0x1

    .line 854
    .line 855
    move-object/from16 v12, v21

    .line 856
    .line 857
    move-object/from16 v14, v22

    .line 858
    .line 859
    goto :goto_1c

    .line 860
    :cond_2a
    move-object/from16 v21, v12

    .line 861
    .line 862
    move-object/from16 v22, v14

    .line 863
    .line 864
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 865
    .line 866
    .line 867
    move-result v7

    .line 868
    new-array v11, v7, [Lz3/N;

    .line 869
    .line 870
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 871
    .line 872
    .line 873
    move-result v12

    .line 874
    if-ne v12, v7, :cond_2b

    .line 875
    .line 876
    const/4 v7, 0x1

    .line 877
    goto :goto_20

    .line 878
    :cond_2b
    const/4 v7, 0x0

    .line 879
    :goto_20
    invoke-static {v7}, LF3/m;->y(Z)V

    .line 880
    .line 881
    .line 882
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 883
    .line 884
    .line 885
    new-instance v7, LR3/T;

    .line 886
    .line 887
    invoke-direct {v7, v11}, LR3/T;-><init>([Lz3/N;)V

    .line 888
    .line 889
    .line 890
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 891
    .line 892
    .line 893
    move-result v8

    .line 894
    new-array v11, v8, [[I

    .line 895
    .line 896
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 897
    .line 898
    .line 899
    move-result v12

    .line 900
    if-ne v12, v8, :cond_2c

    .line 901
    .line 902
    const/4 v8, 0x1

    .line 903
    goto :goto_21

    .line 904
    :cond_2c
    const/4 v8, 0x0

    .line 905
    :goto_21
    invoke-static {v8}, LF3/m;->y(Z)V

    .line 906
    .line 907
    .line 908
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 909
    .line 910
    .line 911
    const/4 v8, 0x0

    .line 912
    :goto_22
    if-ge v8, v6, :cond_20

    .line 913
    .line 914
    aget v9, p1, v8

    .line 915
    .line 916
    const/4 v13, 0x5

    .line 917
    if-eq v9, v13, :cond_2d

    .line 918
    .line 919
    :goto_23
    const/4 v9, 0x1

    .line 920
    goto :goto_24

    .line 921
    :cond_2d
    invoke-static {v7, v11, v3}, LU3/n;->r(LR3/T;[[ILU3/n$d;)LU3/q$a;

    .line 922
    .line 923
    .line 924
    move-result-object v9

    .line 925
    aput-object v9, v4, v8

    .line 926
    .line 927
    if-eqz v9, :cond_20

    .line 928
    .line 929
    iget-object v9, v9, LU3/q$a;->a:Lz3/N;

    .line 930
    .line 931
    invoke-virtual {v7, v9}, LR3/T;->b(Lz3/N;)I

    .line 932
    .line 933
    .line 934
    move-result v9

    .line 935
    aget-object v9, v11, v9

    .line 936
    .line 937
    invoke-static {v9, v0}, Ljava/util/Arrays;->fill([II)V

    .line 938
    .line 939
    .line 940
    goto :goto_23

    .line 941
    :goto_24
    add-int/2addr v8, v9

    .line 942
    goto :goto_22

    .line 943
    :goto_25
    const/4 v0, 0x0

    .line 944
    :goto_26
    if-ge v0, v5, :cond_31

    .line 945
    .line 946
    aget v6, p1, v0

    .line 947
    .line 948
    const/4 v13, 0x2

    .line 949
    if-eq v6, v13, :cond_30

    .line 950
    .line 951
    if-eq v6, v9, :cond_30

    .line 952
    .line 953
    const/4 v7, 0x3

    .line 954
    if-eq v6, v7, :cond_2f

    .line 955
    .line 956
    const/4 v11, 0x4

    .line 957
    if-eq v6, v11, :cond_2f

    .line 958
    .line 959
    const/4 v13, 0x5

    .line 960
    if-eq v6, v13, :cond_2e

    .line 961
    .line 962
    aget-object v6, v4, v0

    .line 963
    .line 964
    if-nez v6, :cond_2e

    .line 965
    .line 966
    aget-object v6, v21, v0

    .line 967
    .line 968
    aget-object v8, v22, v0

    .line 969
    .line 970
    invoke-static {v6, v8, v3}, LU3/n;->r(LR3/T;[[ILU3/n$d;)LU3/q$a;

    .line 971
    .line 972
    .line 973
    move-result-object v6

    .line 974
    aput-object v6, v4, v0

    .line 975
    .line 976
    :cond_2e
    :goto_27
    const/16 v18, 0x1

    .line 977
    .line 978
    goto :goto_28

    .line 979
    :cond_2f
    const/4 v13, 0x5

    .line 980
    goto :goto_27

    .line 981
    :cond_30
    const/4 v7, 0x3

    .line 982
    const/4 v13, 0x5

    .line 983
    move/from16 v18, v9

    .line 984
    .line 985
    :goto_28
    add-int/lit8 v0, v0, 0x1

    .line 986
    .line 987
    const/4 v9, 0x1

    .line 988
    goto :goto_26

    .line 989
    :cond_31
    invoke-static {v10, v3, v4}, LU3/n;->k(LU3/t$a;LU3/n$d;[LU3/q$a;)V

    .line 990
    .line 991
    .line 992
    invoke-static {v10, v3, v4}, LU3/n;->i(LU3/t$a;LU3/n$d;[LU3/q$a;)V

    .line 993
    .line 994
    .line 995
    invoke-static {v10, v3, v4}, LU3/n;->j(LU3/t$a;LU3/n$d;[LU3/q$a;)V

    .line 996
    .line 997
    .line 998
    iget-object v0, v1, LU3/n;->e:LU3/a$b;

    .line 999
    .line 1000
    iget-object v1, v1, LU3/v;->b:LV3/d;

    .line 1001
    .line 1002
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1003
    .line 1004
    .line 1005
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1006
    .line 1007
    .line 1008
    new-instance v0, Ljava/util/ArrayList;

    .line 1009
    .line 1010
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1011
    .line 1012
    .line 1013
    const/4 v5, 0x0

    .line 1014
    :goto_29
    array-length v6, v4

    .line 1015
    const-wide/16 v7, 0x0

    .line 1016
    .line 1017
    if-ge v5, v6, :cond_33

    .line 1018
    .line 1019
    aget-object v6, v4, v5

    .line 1020
    .line 1021
    if-eqz v6, :cond_32

    .line 1022
    .line 1023
    iget-object v6, v6, LU3/q$a;->b:[I

    .line 1024
    .line 1025
    array-length v6, v6

    .line 1026
    const/4 v9, 0x1

    .line 1027
    if-le v6, v9, :cond_32

    .line 1028
    .line 1029
    sget-object v6, LUf/E;->b:LUf/E$b;

    .line 1030
    .line 1031
    new-instance v6, LUf/E$a;

    .line 1032
    .line 1033
    invoke-direct {v6}, LUf/E$a;-><init>()V

    .line 1034
    .line 1035
    .line 1036
    new-instance v9, LU3/a$a;

    .line 1037
    .line 1038
    invoke-direct {v9, v7, v8, v7, v8}, LU3/a$a;-><init>(JJ)V

    .line 1039
    .line 1040
    .line 1041
    invoke-virtual {v6, v9}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 1042
    .line 1043
    .line 1044
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1045
    .line 1046
    .line 1047
    const/4 v6, 0x0

    .line 1048
    :goto_2a
    const/16 v18, 0x1

    .line 1049
    .line 1050
    goto :goto_2b

    .line 1051
    :cond_32
    const/4 v6, 0x0

    .line 1052
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1053
    .line 1054
    .line 1055
    goto :goto_2a

    .line 1056
    :goto_2b
    add-int/lit8 v5, v5, 0x1

    .line 1057
    .line 1058
    goto :goto_29

    .line 1059
    :cond_33
    const/4 v6, 0x0

    .line 1060
    array-length v5, v4

    .line 1061
    new-array v9, v5, [[J

    .line 1062
    .line 1063
    const/4 v11, 0x0

    .line 1064
    :goto_2c
    array-length v12, v4

    .line 1065
    const-wide/16 v13, -0x1

    .line 1066
    .line 1067
    if-ge v11, v12, :cond_37

    .line 1068
    .line 1069
    aget-object v12, v4, v11

    .line 1070
    .line 1071
    if-nez v12, :cond_34

    .line 1072
    .line 1073
    const/4 v15, 0x0

    .line 1074
    new-array v12, v15, [J

    .line 1075
    .line 1076
    aput-object v12, v9, v11

    .line 1077
    .line 1078
    const/16 v18, 0x1

    .line 1079
    .line 1080
    goto :goto_2e

    .line 1081
    :cond_34
    iget-object v15, v12, LU3/q$a;->b:[I

    .line 1082
    .line 1083
    array-length v6, v15

    .line 1084
    new-array v6, v6, [J

    .line 1085
    .line 1086
    aput-object v6, v9, v11

    .line 1087
    .line 1088
    const/4 v6, 0x0

    .line 1089
    :goto_2d
    array-length v7, v15

    .line 1090
    if-ge v6, v7, :cond_36

    .line 1091
    .line 1092
    aget v7, v15, v6

    .line 1093
    .line 1094
    iget-object v8, v12, LU3/q$a;->a:Lz3/N;

    .line 1095
    .line 1096
    iget-object v8, v8, Lz3/N;->d:[Lz3/r;

    .line 1097
    .line 1098
    aget-object v7, v8, v7

    .line 1099
    .line 1100
    iget v7, v7, Lz3/r;->j:I

    .line 1101
    .line 1102
    int-to-long v7, v7

    .line 1103
    aget-object v16, v9, v11

    .line 1104
    .line 1105
    cmp-long v20, v7, v13

    .line 1106
    .line 1107
    if-nez v20, :cond_35

    .line 1108
    .line 1109
    const-wide/16 v7, 0x0

    .line 1110
    .line 1111
    :cond_35
    aput-wide v7, v16, v6

    .line 1112
    .line 1113
    const/16 v18, 0x1

    .line 1114
    .line 1115
    add-int/lit8 v6, v6, 0x1

    .line 1116
    .line 1117
    goto :goto_2d

    .line 1118
    :cond_36
    const/16 v18, 0x1

    .line 1119
    .line 1120
    aget-object v6, v9, v11

    .line 1121
    .line 1122
    invoke-static {v6}, Ljava/util/Arrays;->sort([J)V

    .line 1123
    .line 1124
    .line 1125
    :goto_2e
    add-int/lit8 v11, v11, 0x1

    .line 1126
    .line 1127
    const/4 v6, 0x0

    .line 1128
    const-wide/16 v7, 0x0

    .line 1129
    .line 1130
    goto :goto_2c

    .line 1131
    :cond_37
    new-array v6, v5, [I

    .line 1132
    .line 1133
    new-array v7, v5, [J

    .line 1134
    .line 1135
    const/4 v8, 0x0

    .line 1136
    :goto_2f
    if-ge v8, v5, :cond_39

    .line 1137
    .line 1138
    aget-object v11, v9, v8

    .line 1139
    .line 1140
    array-length v12, v11

    .line 1141
    if-nez v12, :cond_38

    .line 1142
    .line 1143
    const-wide/16 v11, 0x0

    .line 1144
    .line 1145
    goto :goto_30

    .line 1146
    :cond_38
    const/16 v19, 0x0

    .line 1147
    .line 1148
    aget-wide v11, v11, v19

    .line 1149
    .line 1150
    :goto_30
    aput-wide v11, v7, v8

    .line 1151
    .line 1152
    const/16 v18, 0x1

    .line 1153
    .line 1154
    add-int/lit8 v8, v8, 0x1

    .line 1155
    .line 1156
    goto :goto_2f

    .line 1157
    :cond_39
    invoke-static {v0, v7}, LU3/a;->g(Ljava/util/ArrayList;[J)V

    .line 1158
    .line 1159
    .line 1160
    sget-object v8, LUf/h0;->a:LUf/h0;

    .line 1161
    .line 1162
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1163
    .line 1164
    .line 1165
    const-string v11, "expectedValuesPerKey"

    .line 1166
    .line 1167
    const/4 v12, 0x2

    .line 1168
    invoke-static {v12, v11}, LFi/i;->d(ILjava/lang/String;)V

    .line 1169
    .line 1170
    .line 1171
    new-instance v11, Ljava/util/TreeMap;

    .line 1172
    .line 1173
    invoke-direct {v11, v8}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    .line 1174
    .line 1175
    .line 1176
    new-instance v8, LUf/a0;

    .line 1177
    .line 1178
    invoke-direct {v8}, LUf/a0;-><init>()V

    .line 1179
    .line 1180
    .line 1181
    new-instance v15, LUf/b0;

    .line 1182
    .line 1183
    invoke-direct {v15, v11}, LUf/e;-><init>(Ljava/util/Map;)V

    .line 1184
    .line 1185
    .line 1186
    iput-object v8, v15, LUf/b0;->g:LTf/r;

    .line 1187
    .line 1188
    const/4 v8, 0x0

    .line 1189
    :goto_31
    if-ge v8, v5, :cond_3f

    .line 1190
    .line 1191
    aget-object v11, v9, v8

    .line 1192
    .line 1193
    array-length v12, v11

    .line 1194
    move-wide/from16 p1, v13

    .line 1195
    .line 1196
    const/4 v13, 0x1

    .line 1197
    if-gt v12, v13, :cond_3a

    .line 1198
    .line 1199
    move-object/from16 v26, v1

    .line 1200
    .line 1201
    move/from16 p4, v5

    .line 1202
    .line 1203
    move-object/from16 v16, v6

    .line 1204
    .line 1205
    move/from16 v18, v13

    .line 1206
    .line 1207
    goto/16 :goto_36

    .line 1208
    .line 1209
    :cond_3a
    array-length v11, v11

    .line 1210
    new-array v12, v11, [D

    .line 1211
    .line 1212
    const/4 v13, 0x0

    .line 1213
    :goto_32
    aget-object v14, v9, v8

    .line 1214
    .line 1215
    move-object/from16 v26, v1

    .line 1216
    .line 1217
    array-length v1, v14

    .line 1218
    const-wide/16 v20, 0x0

    .line 1219
    .line 1220
    if-ge v13, v1, :cond_3c

    .line 1221
    .line 1222
    move v1, v5

    .line 1223
    move-object/from16 v16, v6

    .line 1224
    .line 1225
    aget-wide v5, v14, v13

    .line 1226
    .line 1227
    cmp-long v14, v5, p1

    .line 1228
    .line 1229
    if-nez v14, :cond_3b

    .line 1230
    .line 1231
    goto :goto_33

    .line 1232
    :cond_3b
    long-to-double v5, v5

    .line 1233
    invoke-static {v5, v6}, Ljava/lang/Math;->log(D)D

    .line 1234
    .line 1235
    .line 1236
    move-result-wide v20

    .line 1237
    :goto_33
    aput-wide v20, v12, v13

    .line 1238
    .line 1239
    const/16 v18, 0x1

    .line 1240
    .line 1241
    add-int/lit8 v13, v13, 0x1

    .line 1242
    .line 1243
    move v5, v1

    .line 1244
    move-object/from16 v6, v16

    .line 1245
    .line 1246
    move-object/from16 v1, v26

    .line 1247
    .line 1248
    goto :goto_32

    .line 1249
    :cond_3c
    move v1, v5

    .line 1250
    move-object/from16 v16, v6

    .line 1251
    .line 1252
    const/16 v18, 0x1

    .line 1253
    .line 1254
    add-int/lit8 v11, v11, -0x1

    .line 1255
    .line 1256
    aget-wide v5, v12, v11

    .line 1257
    .line 1258
    const/16 v19, 0x0

    .line 1259
    .line 1260
    aget-wide v13, v12, v19

    .line 1261
    .line 1262
    sub-double/2addr v5, v13

    .line 1263
    const/4 v13, 0x0

    .line 1264
    :goto_34
    if-ge v13, v11, :cond_3e

    .line 1265
    .line 1266
    aget-wide v23, v12, v13

    .line 1267
    .line 1268
    add-int/lit8 v13, v13, 0x1

    .line 1269
    .line 1270
    aget-wide v27, v12, v13

    .line 1271
    .line 1272
    add-double v23, v23, v27

    .line 1273
    .line 1274
    const-wide/high16 v27, 0x3fe0000000000000L    # 0.5

    .line 1275
    .line 1276
    mul-double v23, v23, v27

    .line 1277
    .line 1278
    cmpl-double v14, v5, v20

    .line 1279
    .line 1280
    if-nez v14, :cond_3d

    .line 1281
    .line 1282
    const-wide/high16 v23, 0x3ff0000000000000L    # 1.0

    .line 1283
    .line 1284
    goto :goto_35

    .line 1285
    :cond_3d
    const/16 v19, 0x0

    .line 1286
    .line 1287
    aget-wide v27, v12, v19

    .line 1288
    .line 1289
    sub-double v23, v23, v27

    .line 1290
    .line 1291
    div-double v23, v23, v5

    .line 1292
    .line 1293
    :goto_35
    invoke-static/range {v23 .. v24}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 1294
    .line 1295
    .line 1296
    move-result-object v14

    .line 1297
    move/from16 p4, v1

    .line 1298
    .line 1299
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v1

    .line 1303
    invoke-virtual {v15, v14, v1}, LUf/e;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1304
    .line 1305
    .line 1306
    move/from16 v1, p4

    .line 1307
    .line 1308
    const/16 v18, 0x1

    .line 1309
    .line 1310
    goto :goto_34

    .line 1311
    :cond_3e
    move/from16 p4, v1

    .line 1312
    .line 1313
    const/16 v18, 0x1

    .line 1314
    .line 1315
    :goto_36
    add-int/lit8 v8, v8, 0x1

    .line 1316
    .line 1317
    move-wide/from16 v13, p1

    .line 1318
    .line 1319
    move/from16 v5, p4

    .line 1320
    .line 1321
    move-object/from16 v6, v16

    .line 1322
    .line 1323
    move-object/from16 v1, v26

    .line 1324
    .line 1325
    const/4 v12, 0x2

    .line 1326
    goto/16 :goto_31

    .line 1327
    .line 1328
    :cond_3f
    move-object/from16 v26, v1

    .line 1329
    .line 1330
    move-object/from16 v16, v6

    .line 1331
    .line 1332
    iget-object v1, v15, LUf/j;->c:Ljava/util/Collection;

    .line 1333
    .line 1334
    if-nez v1, :cond_40

    .line 1335
    .line 1336
    new-instance v1, LUf/j$c;

    .line 1337
    .line 1338
    invoke-direct {v1, v15}, LUf/j$c;-><init>(LUf/e;)V

    .line 1339
    .line 1340
    .line 1341
    iput-object v1, v15, LUf/j;->c:Ljava/util/Collection;

    .line 1342
    .line 1343
    :cond_40
    invoke-static {v1}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 1344
    .line 1345
    .line 1346
    move-result-object v1

    .line 1347
    const/4 v5, 0x0

    .line 1348
    :goto_37
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 1349
    .line 1350
    .line 1351
    move-result v6

    .line 1352
    if-ge v5, v6, :cond_41

    .line 1353
    .line 1354
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v6

    .line 1358
    check-cast v6, Ljava/lang/Integer;

    .line 1359
    .line 1360
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 1361
    .line 1362
    .line 1363
    move-result v6

    .line 1364
    aget v8, v16, v6

    .line 1365
    .line 1366
    const/16 v18, 0x1

    .line 1367
    .line 1368
    add-int/lit8 v8, v8, 0x1

    .line 1369
    .line 1370
    aput v8, v16, v6

    .line 1371
    .line 1372
    aget-object v11, v9, v6

    .line 1373
    .line 1374
    aget-wide v11, v11, v8

    .line 1375
    .line 1376
    aput-wide v11, v7, v6

    .line 1377
    .line 1378
    invoke-static {v0, v7}, LU3/a;->g(Ljava/util/ArrayList;[J)V

    .line 1379
    .line 1380
    .line 1381
    add-int/lit8 v5, v5, 0x1

    .line 1382
    .line 1383
    goto :goto_37

    .line 1384
    :cond_41
    const/4 v1, 0x0

    .line 1385
    :goto_38
    array-length v5, v4

    .line 1386
    if-ge v1, v5, :cond_43

    .line 1387
    .line 1388
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1389
    .line 1390
    .line 1391
    move-result-object v5

    .line 1392
    if-eqz v5, :cond_42

    .line 1393
    .line 1394
    aget-wide v5, v7, v1

    .line 1395
    .line 1396
    const-wide/16 v8, 0x2

    .line 1397
    .line 1398
    mul-long/2addr v5, v8

    .line 1399
    aput-wide v5, v7, v1

    .line 1400
    .line 1401
    :cond_42
    const/16 v18, 0x1

    .line 1402
    .line 1403
    add-int/lit8 v1, v1, 0x1

    .line 1404
    .line 1405
    goto :goto_38

    .line 1406
    :cond_43
    invoke-static {v0, v7}, LU3/a;->g(Ljava/util/ArrayList;[J)V

    .line 1407
    .line 1408
    .line 1409
    new-instance v1, LUf/E$a;

    .line 1410
    .line 1411
    invoke-direct {v1}, LUf/E$a;-><init>()V

    .line 1412
    .line 1413
    .line 1414
    const/4 v5, 0x0

    .line 1415
    :goto_39
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 1416
    .line 1417
    .line 1418
    move-result v6

    .line 1419
    if-ge v5, v6, :cond_45

    .line 1420
    .line 1421
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1422
    .line 1423
    .line 1424
    move-result-object v6

    .line 1425
    check-cast v6, LUf/E$a;

    .line 1426
    .line 1427
    if-nez v6, :cond_44

    .line 1428
    .line 1429
    sget-object v6, LUf/l0;->e:LUf/l0;

    .line 1430
    .line 1431
    goto :goto_3a

    .line 1432
    :cond_44
    invoke-virtual {v6}, LUf/E$a;->g()LUf/l0;

    .line 1433
    .line 1434
    .line 1435
    move-result-object v6

    .line 1436
    :goto_3a
    invoke-virtual {v1, v6}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 1437
    .line 1438
    .line 1439
    const/16 v18, 0x1

    .line 1440
    .line 1441
    add-int/lit8 v5, v5, 0x1

    .line 1442
    .line 1443
    goto :goto_39

    .line 1444
    :cond_45
    invoke-virtual {v1}, LUf/E$a;->g()LUf/l0;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v0

    .line 1448
    array-length v1, v4

    .line 1449
    new-array v1, v1, [LU3/q;

    .line 1450
    .line 1451
    const/4 v5, 0x0

    .line 1452
    :goto_3b
    array-length v6, v4

    .line 1453
    if-ge v5, v6, :cond_49

    .line 1454
    .line 1455
    aget-object v6, v4, v5

    .line 1456
    .line 1457
    if-eqz v6, :cond_46

    .line 1458
    .line 1459
    iget-object v7, v6, LU3/q$a;->b:[I

    .line 1460
    .line 1461
    array-length v8, v7

    .line 1462
    if-nez v8, :cond_47

    .line 1463
    .line 1464
    :cond_46
    :goto_3c
    const/16 v18, 0x1

    .line 1465
    .line 1466
    goto :goto_3e

    .line 1467
    :cond_47
    array-length v8, v7

    .line 1468
    const/4 v9, 0x1

    .line 1469
    if-ne v8, v9, :cond_48

    .line 1470
    .line 1471
    new-instance v8, LU3/r;

    .line 1472
    .line 1473
    const/16 v19, 0x0

    .line 1474
    .line 1475
    aget v7, v7, v19

    .line 1476
    .line 1477
    filled-new-array {v7}, [I

    .line 1478
    .line 1479
    .line 1480
    move-result-object v7

    .line 1481
    iget-object v6, v6, LU3/q$a;->a:Lz3/N;

    .line 1482
    .line 1483
    invoke-direct {v8, v6, v7}, LU3/c;-><init>(Lz3/N;[I)V

    .line 1484
    .line 1485
    .line 1486
    goto :goto_3d

    .line 1487
    :cond_48
    invoke-virtual {v0, v5}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v8

    .line 1491
    move-object/from16 v33, v8

    .line 1492
    .line 1493
    check-cast v33, LUf/E;

    .line 1494
    .line 1495
    new-instance v23, LU3/a;

    .line 1496
    .line 1497
    const/16 v8, 0x2710

    .line 1498
    .line 1499
    int-to-long v8, v8

    .line 1500
    const/16 v11, 0x61a8

    .line 1501
    .line 1502
    int-to-long v11, v11

    .line 1503
    iget-object v6, v6, LU3/q$a;->a:Lz3/N;

    .line 1504
    .line 1505
    move-wide/from16 v31, v11

    .line 1506
    .line 1507
    move-object/from16 v24, v6

    .line 1508
    .line 1509
    move-object/from16 v25, v7

    .line 1510
    .line 1511
    move-wide/from16 v27, v8

    .line 1512
    .line 1513
    move-wide/from16 v29, v11

    .line 1514
    .line 1515
    invoke-direct/range {v23 .. v33}, LU3/a;-><init>(Lz3/N;[ILV3/d;JJJLUf/E;)V

    .line 1516
    .line 1517
    .line 1518
    move-object/from16 v8, v23

    .line 1519
    .line 1520
    :goto_3d
    aput-object v8, v1, v5

    .line 1521
    .line 1522
    goto :goto_3c

    .line 1523
    :goto_3e
    add-int/lit8 v5, v5, 0x1

    .line 1524
    .line 1525
    goto :goto_3b

    .line 1526
    :cond_49
    new-array v0, v2, [LI3/w0;

    .line 1527
    .line 1528
    const/4 v4, 0x0

    .line 1529
    :goto_3f
    if-ge v4, v2, :cond_4d

    .line 1530
    .line 1531
    iget-object v5, v10, LU3/t$a;->b:[I

    .line 1532
    .line 1533
    aget v5, v5, v4

    .line 1534
    .line 1535
    iget-object v6, v3, LU3/n$d;->E0:Landroid/util/SparseBooleanArray;

    .line 1536
    .line 1537
    invoke-virtual {v6, v4}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 1538
    .line 1539
    .line 1540
    move-result v6

    .line 1541
    if-nez v6, :cond_4c

    .line 1542
    .line 1543
    iget-object v6, v3, Lz3/P;->I:LUf/L;

    .line 1544
    .line 1545
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1546
    .line 1547
    .line 1548
    move-result-object v5

    .line 1549
    invoke-virtual {v6, v5}, LUf/C;->contains(Ljava/lang/Object;)Z

    .line 1550
    .line 1551
    .line 1552
    move-result v5

    .line 1553
    if-eqz v5, :cond_4a

    .line 1554
    .line 1555
    goto :goto_40

    .line 1556
    :cond_4a
    iget-object v5, v10, LU3/t$a;->b:[I

    .line 1557
    .line 1558
    aget v5, v5, v4

    .line 1559
    .line 1560
    const/4 v6, -0x2

    .line 1561
    if-eq v5, v6, :cond_4b

    .line 1562
    .line 1563
    aget-object v5, v1, v4

    .line 1564
    .line 1565
    if-eqz v5, :cond_4c

    .line 1566
    .line 1567
    :cond_4b
    sget-object v5, LI3/w0;->c:LI3/w0;

    .line 1568
    .line 1569
    goto :goto_41

    .line 1570
    :cond_4c
    :goto_40
    const/4 v5, 0x0

    .line 1571
    :goto_41
    aput-object v5, v0, v4

    .line 1572
    .line 1573
    const/16 v18, 0x1

    .line 1574
    .line 1575
    add-int/lit8 v4, v4, 0x1

    .line 1576
    .line 1577
    goto :goto_3f

    .line 1578
    :cond_4d
    iget-object v4, v3, Lz3/P;->w:Lz3/P$a;

    .line 1579
    .line 1580
    iget v4, v4, Lz3/P$a;->a:I

    .line 1581
    .line 1582
    if-eqz v4, :cond_54

    .line 1583
    .line 1584
    const/4 v4, 0x0

    .line 1585
    const/4 v6, 0x0

    .line 1586
    const/4 v7, -0x1

    .line 1587
    :goto_42
    iget v8, v10, LU3/t$a;->a:I

    .line 1588
    .line 1589
    if-ge v6, v8, :cond_51

    .line 1590
    .line 1591
    iget-object v8, v10, LU3/t$a;->b:[I

    .line 1592
    .line 1593
    aget v8, v8, v6

    .line 1594
    .line 1595
    aget-object v9, v1, v6

    .line 1596
    .line 1597
    const/4 v13, 0x1

    .line 1598
    if-eq v8, v13, :cond_4e

    .line 1599
    .line 1600
    if-eqz v9, :cond_4e

    .line 1601
    .line 1602
    goto :goto_46

    .line 1603
    :cond_4e
    if-ne v8, v13, :cond_4f

    .line 1604
    .line 1605
    if-eqz v9, :cond_4f

    .line 1606
    .line 1607
    invoke-interface {v9}, LU3/u;->length()I

    .line 1608
    .line 1609
    .line 1610
    move-result v8

    .line 1611
    if-ne v8, v13, :cond_4f

    .line 1612
    .line 1613
    iget-object v8, v10, LU3/t$a;->c:[LR3/T;

    .line 1614
    .line 1615
    aget-object v8, v8, v6

    .line 1616
    .line 1617
    invoke-interface {v9}, LU3/u;->getTrackGroup()Lz3/N;

    .line 1618
    .line 1619
    .line 1620
    move-result-object v11

    .line 1621
    invoke-virtual {v8, v11}, LR3/T;->b(Lz3/N;)I

    .line 1622
    .line 1623
    .line 1624
    move-result v8

    .line 1625
    aget-object v11, v22, v6

    .line 1626
    .line 1627
    aget-object v8, v11, v8

    .line 1628
    .line 1629
    const/4 v15, 0x0

    .line 1630
    invoke-interface {v9, v15}, LU3/u;->getIndexInTrackGroup(I)I

    .line 1631
    .line 1632
    .line 1633
    move-result v11

    .line 1634
    aget v8, v8, v11

    .line 1635
    .line 1636
    invoke-interface {v9}, LU3/q;->getSelectedFormat()Lz3/r;

    .line 1637
    .line 1638
    .line 1639
    move-result-object v9

    .line 1640
    invoke-static {v3, v8, v9}, LU3/n;->q(LU3/n$d;ILz3/r;)Z

    .line 1641
    .line 1642
    .line 1643
    move-result v8

    .line 1644
    const/4 v9, 0x1

    .line 1645
    if-eqz v8, :cond_50

    .line 1646
    .line 1647
    add-int/2addr v4, v9

    .line 1648
    move v7, v6

    .line 1649
    goto :goto_43

    .line 1650
    :cond_4f
    move v9, v13

    .line 1651
    :cond_50
    :goto_43
    add-int/2addr v6, v9

    .line 1652
    goto :goto_42

    .line 1653
    :cond_51
    const/4 v9, 0x1

    .line 1654
    if-ne v4, v9, :cond_54

    .line 1655
    .line 1656
    new-instance v4, LI3/w0;

    .line 1657
    .line 1658
    iget-object v3, v3, Lz3/P;->w:Lz3/P$a;

    .line 1659
    .line 1660
    iget-boolean v3, v3, Lz3/P$a;->b:Z

    .line 1661
    .line 1662
    if-eqz v3, :cond_52

    .line 1663
    .line 1664
    const/4 v3, 0x1

    .line 1665
    goto :goto_44

    .line 1666
    :cond_52
    const/4 v3, 0x2

    .line 1667
    :goto_44
    aget-object v6, v0, v7

    .line 1668
    .line 1669
    if-eqz v6, :cond_53

    .line 1670
    .line 1671
    iget-boolean v6, v6, LI3/w0;->b:Z

    .line 1672
    .line 1673
    if-eqz v6, :cond_53

    .line 1674
    .line 1675
    const/4 v6, 0x1

    .line 1676
    goto :goto_45

    .line 1677
    :cond_53
    const/4 v6, 0x0

    .line 1678
    :goto_45
    invoke-direct {v4, v3, v6}, LI3/w0;-><init>(IZ)V

    .line 1679
    .line 1680
    .line 1681
    aput-object v4, v0, v7

    .line 1682
    .line 1683
    :cond_54
    :goto_46
    const-string v3, "selectTracks() numOfRendererConfig: "

    .line 1684
    .line 1685
    const-string v4, " numOfRendererTrackSelections: "

    .line 1686
    .line 1687
    invoke-static {v2, v3, v4}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1688
    .line 1689
    .line 1690
    move-result-object v2

    .line 1691
    array-length v3, v1

    .line 1692
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1693
    .line 1694
    .line 1695
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1696
    .line 1697
    .line 1698
    move-result-object v2

    .line 1699
    invoke-static {v2}, LC3/x;->b(Ljava/lang/String;)V

    .line 1700
    .line 1701
    .line 1702
    array-length v2, v1

    .line 1703
    const/4 v6, 0x0

    .line 1704
    :goto_47
    if-ge v6, v2, :cond_56

    .line 1705
    .line 1706
    aget-object v3, v1, v6

    .line 1707
    .line 1708
    if-eqz v3, :cond_55

    .line 1709
    .line 1710
    invoke-interface {v3}, LU3/q;->getSelectedFormat()Lz3/r;

    .line 1711
    .line 1712
    .line 1713
    move-result-object v4

    .line 1714
    invoke-interface {v3}, LU3/q;->getSelectionReason()I

    .line 1715
    .line 1716
    .line 1717
    move-result v3

    .line 1718
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1719
    .line 1720
    const-string v8, "selectTracks() selectionReason: "

    .line 1721
    .line 1722
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1723
    .line 1724
    .line 1725
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1726
    .line 1727
    .line 1728
    const-string v3, " selectedFormat: "

    .line 1729
    .line 1730
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1731
    .line 1732
    .line 1733
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1734
    .line 1735
    .line 1736
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1737
    .line 1738
    .line 1739
    move-result-object v3

    .line 1740
    invoke-static {v3}, LC3/x;->b(Ljava/lang/String;)V

    .line 1741
    .line 1742
    .line 1743
    :cond_55
    const/16 v18, 0x1

    .line 1744
    .line 1745
    add-int/lit8 v6, v6, 0x1

    .line 1746
    .line 1747
    goto :goto_47

    .line 1748
    :cond_56
    invoke-static {v0, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 1749
    .line 1750
    .line 1751
    move-result-object v0

    .line 1752
    iget-object v1, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1753
    .line 1754
    check-cast v1, [LU3/u;

    .line 1755
    .line 1756
    array-length v2, v1

    .line 1757
    new-array v3, v2, [Ljava/util/List;

    .line 1758
    .line 1759
    const/4 v6, 0x0

    .line 1760
    :goto_48
    array-length v4, v1

    .line 1761
    if-ge v6, v4, :cond_58

    .line 1762
    .line 1763
    aget-object v4, v1, v6

    .line 1764
    .line 1765
    if-eqz v4, :cond_57

    .line 1766
    .line 1767
    invoke-static {v4}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 1768
    .line 1769
    .line 1770
    move-result-object v4

    .line 1771
    goto :goto_49

    .line 1772
    :cond_57
    sget-object v4, LUf/E;->b:LUf/E$b;

    .line 1773
    .line 1774
    sget-object v4, LUf/l0;->e:LUf/l0;

    .line 1775
    .line 1776
    :goto_49
    aput-object v4, v3, v6

    .line 1777
    .line 1778
    const/16 v18, 0x1

    .line 1779
    .line 1780
    add-int/lit8 v6, v6, 0x1

    .line 1781
    .line 1782
    goto :goto_48

    .line 1783
    :cond_58
    new-instance v1, LUf/E$a;

    .line 1784
    .line 1785
    invoke-direct {v1}, LUf/E$a;-><init>()V

    .line 1786
    .line 1787
    .line 1788
    const/4 v6, 0x0

    .line 1789
    :goto_4a
    iget v4, v10, LU3/t$a;->a:I

    .line 1790
    .line 1791
    if-ge v6, v4, :cond_65

    .line 1792
    .line 1793
    iget-object v4, v10, LU3/t$a;->c:[LR3/T;

    .line 1794
    .line 1795
    aget-object v7, v4, v6

    .line 1796
    .line 1797
    const/4 v8, 0x0

    .line 1798
    :goto_4b
    iget v9, v7, LR3/T;->a:I

    .line 1799
    .line 1800
    if-ge v8, v9, :cond_64

    .line 1801
    .line 1802
    invoke-virtual {v7, v8}, LR3/T;->a(I)Lz3/N;

    .line 1803
    .line 1804
    .line 1805
    move-result-object v9

    .line 1806
    aget-object v11, v4, v6

    .line 1807
    .line 1808
    invoke-virtual {v11, v8}, LR3/T;->a(I)Lz3/N;

    .line 1809
    .line 1810
    .line 1811
    move-result-object v11

    .line 1812
    iget v11, v11, Lz3/N;->a:I

    .line 1813
    .line 1814
    new-array v12, v11, [I

    .line 1815
    .line 1816
    const/4 v13, 0x0

    .line 1817
    const/4 v14, 0x0

    .line 1818
    :goto_4c
    if-ge v13, v11, :cond_5a

    .line 1819
    .line 1820
    iget-object v15, v10, LU3/t$a;->e:[[[I

    .line 1821
    .line 1822
    aget-object v15, v15, v6

    .line 1823
    .line 1824
    aget-object v15, v15, v8

    .line 1825
    .line 1826
    aget v15, v15, v13

    .line 1827
    .line 1828
    and-int/lit8 v15, v15, 0x7

    .line 1829
    .line 1830
    const/4 v5, 0x4

    .line 1831
    if-eq v15, v5, :cond_59

    .line 1832
    .line 1833
    const/16 v18, 0x1

    .line 1834
    .line 1835
    goto :goto_4d

    .line 1836
    :cond_59
    const/16 v18, 0x1

    .line 1837
    .line 1838
    add-int/lit8 v15, v14, 0x1

    .line 1839
    .line 1840
    aput v13, v12, v14

    .line 1841
    .line 1842
    move v14, v15

    .line 1843
    :goto_4d
    add-int/lit8 v13, v13, 0x1

    .line 1844
    .line 1845
    goto :goto_4c

    .line 1846
    :cond_5a
    const/4 v5, 0x4

    .line 1847
    invoke-static {v12, v14}, Ljava/util/Arrays;->copyOf([II)[I

    .line 1848
    .line 1849
    .line 1850
    move-result-object v11

    .line 1851
    const/16 v12, 0x10

    .line 1852
    .line 1853
    move-object/from16 v16, v3

    .line 1854
    .line 1855
    move v15, v12

    .line 1856
    const/4 v5, 0x0

    .line 1857
    const/4 v12, 0x0

    .line 1858
    const/4 v13, 0x0

    .line 1859
    const/4 v14, 0x0

    .line 1860
    :goto_4e
    array-length v3, v11

    .line 1861
    if-ge v12, v3, :cond_5c

    .line 1862
    .line 1863
    aget v3, v11, v12

    .line 1864
    .line 1865
    move/from16 p2, v3

    .line 1866
    .line 1867
    aget-object v3, v4, v6

    .line 1868
    .line 1869
    invoke-virtual {v3, v8}, LR3/T;->a(I)Lz3/N;

    .line 1870
    .line 1871
    .line 1872
    move-result-object v3

    .line 1873
    iget-object v3, v3, Lz3/N;->d:[Lz3/r;

    .line 1874
    .line 1875
    aget-object v3, v3, p2

    .line 1876
    .line 1877
    iget-object v3, v3, Lz3/r;->o:Ljava/lang/String;

    .line 1878
    .line 1879
    const/16 v18, 0x1

    .line 1880
    .line 1881
    add-int/lit8 v17, v14, 0x1

    .line 1882
    .line 1883
    if-nez v14, :cond_5b

    .line 1884
    .line 1885
    move-object v5, v3

    .line 1886
    goto :goto_4f

    .line 1887
    :cond_5b
    invoke-static {v5, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1888
    .line 1889
    .line 1890
    move-result v3

    .line 1891
    xor-int/lit8 v3, v3, 0x1

    .line 1892
    .line 1893
    or-int/2addr v3, v13

    .line 1894
    move v13, v3

    .line 1895
    :goto_4f
    iget-object v3, v10, LU3/t$a;->e:[[[I

    .line 1896
    .line 1897
    aget-object v3, v3, v6

    .line 1898
    .line 1899
    aget-object v3, v3, v8

    .line 1900
    .line 1901
    aget v3, v3, v12

    .line 1902
    .line 1903
    and-int/lit8 v3, v3, 0x18

    .line 1904
    .line 1905
    invoke-static {v15, v3}, Ljava/lang/Math;->min(II)I

    .line 1906
    .line 1907
    .line 1908
    move-result v15

    .line 1909
    const/16 v18, 0x1

    .line 1910
    .line 1911
    add-int/lit8 v12, v12, 0x1

    .line 1912
    .line 1913
    move/from16 v14, v17

    .line 1914
    .line 1915
    goto :goto_4e

    .line 1916
    :cond_5c
    if-eqz v13, :cond_5d

    .line 1917
    .line 1918
    iget-object v3, v10, LU3/t$a;->d:[I

    .line 1919
    .line 1920
    aget v3, v3, v6

    .line 1921
    .line 1922
    invoke-static {v15, v3}, Ljava/lang/Math;->min(II)I

    .line 1923
    .line 1924
    .line 1925
    move-result v15

    .line 1926
    :cond_5d
    if-eqz v15, :cond_5e

    .line 1927
    .line 1928
    const/4 v3, 0x1

    .line 1929
    goto :goto_50

    .line 1930
    :cond_5e
    const/4 v3, 0x0

    .line 1931
    :goto_50
    iget v5, v9, Lz3/N;->a:I

    .line 1932
    .line 1933
    new-array v11, v5, [I

    .line 1934
    .line 1935
    new-array v5, v5, [Z

    .line 1936
    .line 1937
    const/4 v12, 0x0

    .line 1938
    :goto_51
    iget v13, v9, Lz3/N;->a:I

    .line 1939
    .line 1940
    if-ge v12, v13, :cond_63

    .line 1941
    .line 1942
    iget-object v13, v10, LU3/t$a;->e:[[[I

    .line 1943
    .line 1944
    aget-object v13, v13, v6

    .line 1945
    .line 1946
    aget-object v13, v13, v8

    .line 1947
    .line 1948
    aget v13, v13, v12

    .line 1949
    .line 1950
    and-int/lit8 v13, v13, 0x7

    .line 1951
    .line 1952
    aput v13, v11, v12

    .line 1953
    .line 1954
    const/4 v13, 0x0

    .line 1955
    const/4 v14, 0x0

    .line 1956
    :goto_52
    if-ge v13, v2, :cond_62

    .line 1957
    .line 1958
    aget-object v15, v16, v13

    .line 1959
    .line 1960
    move/from16 v17, v2

    .line 1961
    .line 1962
    move-object/from16 v20, v4

    .line 1963
    .line 1964
    const/4 v2, 0x0

    .line 1965
    :goto_53
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 1966
    .line 1967
    .line 1968
    move-result v4

    .line 1969
    if-ge v2, v4, :cond_61

    .line 1970
    .line 1971
    invoke-interface {v15, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1972
    .line 1973
    .line 1974
    move-result-object v4

    .line 1975
    check-cast v4, LU3/u;

    .line 1976
    .line 1977
    move/from16 v21, v2

    .line 1978
    .line 1979
    invoke-interface {v4}, LU3/u;->getTrackGroup()Lz3/N;

    .line 1980
    .line 1981
    .line 1982
    move-result-object v2

    .line 1983
    invoke-virtual {v2, v9}, Lz3/N;->equals(Ljava/lang/Object;)Z

    .line 1984
    .line 1985
    .line 1986
    move-result v2

    .line 1987
    if-eqz v2, :cond_60

    .line 1988
    .line 1989
    invoke-interface {v4, v12}, LU3/u;->indexOf(I)I

    .line 1990
    .line 1991
    .line 1992
    move-result v2

    .line 1993
    const/4 v4, -0x1

    .line 1994
    if-eq v2, v4, :cond_5f

    .line 1995
    .line 1996
    const/4 v14, 0x1

    .line 1997
    :goto_54
    const/16 v18, 0x1

    .line 1998
    .line 1999
    goto :goto_57

    .line 2000
    :cond_5f
    :goto_55
    const/16 v18, 0x1

    .line 2001
    .line 2002
    goto :goto_56

    .line 2003
    :cond_60
    const/4 v4, -0x1

    .line 2004
    goto :goto_55

    .line 2005
    :goto_56
    add-int/lit8 v2, v21, 0x1

    .line 2006
    .line 2007
    goto :goto_53

    .line 2008
    :cond_61
    const/4 v4, -0x1

    .line 2009
    goto :goto_54

    .line 2010
    :goto_57
    add-int/lit8 v13, v13, 0x1

    .line 2011
    .line 2012
    move/from16 v2, v17

    .line 2013
    .line 2014
    move-object/from16 v4, v20

    .line 2015
    .line 2016
    goto :goto_52

    .line 2017
    :cond_62
    move/from16 v17, v2

    .line 2018
    .line 2019
    move-object/from16 v20, v4

    .line 2020
    .line 2021
    const/4 v4, -0x1

    .line 2022
    const/16 v18, 0x1

    .line 2023
    .line 2024
    aput-boolean v14, v5, v12

    .line 2025
    .line 2026
    add-int/lit8 v12, v12, 0x1

    .line 2027
    .line 2028
    move-object/from16 v4, v20

    .line 2029
    .line 2030
    goto :goto_51

    .line 2031
    :cond_63
    move/from16 v17, v2

    .line 2032
    .line 2033
    move-object/from16 v20, v4

    .line 2034
    .line 2035
    const/4 v4, -0x1

    .line 2036
    const/16 v18, 0x1

    .line 2037
    .line 2038
    new-instance v2, Lz3/Q$a;

    .line 2039
    .line 2040
    invoke-direct {v2, v9, v3, v11, v5}, Lz3/Q$a;-><init>(Lz3/N;Z[I[Z)V

    .line 2041
    .line 2042
    .line 2043
    invoke-virtual {v1, v2}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 2044
    .line 2045
    .line 2046
    add-int/lit8 v8, v8, 0x1

    .line 2047
    .line 2048
    move-object/from16 v3, v16

    .line 2049
    .line 2050
    move/from16 v2, v17

    .line 2051
    .line 2052
    move-object/from16 v4, v20

    .line 2053
    .line 2054
    goto/16 :goto_4b

    .line 2055
    .line 2056
    :cond_64
    move/from16 v17, v2

    .line 2057
    .line 2058
    move-object/from16 v16, v3

    .line 2059
    .line 2060
    const/4 v4, -0x1

    .line 2061
    const/16 v18, 0x1

    .line 2062
    .line 2063
    add-int/lit8 v6, v6, 0x1

    .line 2064
    .line 2065
    goto/16 :goto_4a

    .line 2066
    .line 2067
    :cond_65
    const/4 v6, 0x0

    .line 2068
    :goto_58
    iget-object v2, v10, LU3/t$a;->f:LR3/T;

    .line 2069
    .line 2070
    iget v3, v2, LR3/T;->a:I

    .line 2071
    .line 2072
    if-ge v6, v3, :cond_66

    .line 2073
    .line 2074
    invoke-virtual {v2, v6}, LR3/T;->a(I)Lz3/N;

    .line 2075
    .line 2076
    .line 2077
    move-result-object v2

    .line 2078
    iget v3, v2, Lz3/N;->a:I

    .line 2079
    .line 2080
    new-array v3, v3, [I

    .line 2081
    .line 2082
    const/4 v15, 0x0

    .line 2083
    invoke-static {v3, v15}, Ljava/util/Arrays;->fill([II)V

    .line 2084
    .line 2085
    .line 2086
    iget v4, v2, Lz3/N;->a:I

    .line 2087
    .line 2088
    new-array v4, v4, [Z

    .line 2089
    .line 2090
    new-instance v5, Lz3/Q$a;

    .line 2091
    .line 2092
    invoke-direct {v5, v2, v15, v3, v4}, Lz3/Q$a;-><init>(Lz3/N;Z[I[Z)V

    .line 2093
    .line 2094
    .line 2095
    invoke-virtual {v1, v5}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 2096
    .line 2097
    .line 2098
    const/16 v18, 0x1

    .line 2099
    .line 2100
    add-int/lit8 v6, v6, 0x1

    .line 2101
    .line 2102
    goto :goto_58

    .line 2103
    :cond_66
    new-instance v2, Lz3/Q;

    .line 2104
    .line 2105
    invoke-virtual {v1}, LUf/E$a;->g()LUf/l0;

    .line 2106
    .line 2107
    .line 2108
    move-result-object v1

    .line 2109
    invoke-direct {v2, v1}, Lz3/Q;-><init>(LUf/E;)V

    .line 2110
    .line 2111
    .line 2112
    new-instance v1, LU3/w;

    .line 2113
    .line 2114
    iget-object v3, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 2115
    .line 2116
    check-cast v3, [LI3/w0;

    .line 2117
    .line 2118
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 2119
    .line 2120
    check-cast v0, [LU3/q;

    .line 2121
    .line 2122
    invoke-direct {v1, v3, v0, v2, v10}, LU3/w;-><init>([LI3/w0;[LU3/q;Lz3/Q;LU3/t$a;)V

    .line 2123
    .line 2124
    .line 2125
    return-object v1

    .line 2126
    :catchall_0
    move-exception v0

    .line 2127
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 2128
    throw v0
.end method
