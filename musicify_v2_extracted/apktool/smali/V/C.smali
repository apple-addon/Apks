.class public final LV/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/V;


# instance fields
.field public final synthetic a:LV/Z;

.field public final synthetic b:LS/T0;

.field public final synthetic c:Lvi/m;

.field public final synthetic d:LV/Q;

.field public final synthetic e:LS/e$m;

.field public final synthetic f:LNj/G;

.field public final synthetic g:LV0/I;

.field public final synthetic h:LW/K0$a;


# direct methods
.method public constructor <init>(LV/Z;LS/T0;Lvi/m;LV/Q;LS/e$m;LS/e$e;LNj/G;LV0/I;LW/K0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/C;->a:LV/Z;

    .line 5
    .line 6
    iput-object p2, p0, LV/C;->b:LS/T0;

    .line 7
    .line 8
    iput-object p3, p0, LV/C;->c:Lvi/m;

    .line 9
    .line 10
    iput-object p4, p0, LV/C;->d:LV/Q;

    .line 11
    .line 12
    iput-object p5, p0, LV/C;->e:LS/e$m;

    .line 13
    .line 14
    iput-object p7, p0, LV/C;->f:LNj/G;

    .line 15
    .line 16
    iput-object p8, p0, LV/C;->g:LV0/I;

    .line 17
    .line 18
    iput-object p9, p0, LV/C;->h:LW/K0$a;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(LW/X;J)Lm1/b0;
    .locals 66

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    move-wide/from16 v10, p2

    .line 6
    .line 7
    iget-object v1, v0, LV/C;->a:LV/Z;

    .line 8
    .line 9
    iget-object v2, v1, LV/Z;->s:Lz0/t0;

    .line 10
    .line 11
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    iget-boolean v2, v1, LV/Z;->b:Z

    .line 15
    .line 16
    iget-object v3, v9, LW/X;->b:Lm1/N0;

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v3}, Lm1/v;->k0()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/16 v26, 0x0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/16 v26, 0x1

    .line 31
    .line 32
    :goto_1
    sget-object v2, LO/D0;->Vertical:LO/D0;

    .line 33
    .line 34
    invoke-static {v10, v11, v2}, Ls7/x;->c(JLO/D0;)V

    .line 35
    .line 36
    .line 37
    iget-object v4, v0, LV/C;->b:LS/T0;

    .line 38
    .line 39
    invoke-interface {v3}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v4, v5}, LS/T0;->c(LO1/n;)F

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    invoke-interface {v3, v5}, LO1/c;->x0(F)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    invoke-interface {v3}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-virtual {v4, v6}, LS/T0;->b(LO1/n;)F

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    invoke-interface {v3, v6}, LO1/c;->x0(F)I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    iget v7, v4, LS/T0;->c:F

    .line 64
    .line 65
    invoke-interface {v3, v7}, LO1/c;->x0(F)I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    iget v4, v4, LS/T0;->e:F

    .line 70
    .line 71
    invoke-interface {v3, v4}, LO1/c;->x0(F)I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    add-int/2addr v4, v7

    .line 76
    add-int/2addr v6, v5

    .line 77
    sub-int v18, v4, v7

    .line 78
    .line 79
    neg-int v8, v6

    .line 80
    const/16 v31, 0x1

    .line 81
    .line 82
    neg-int v15, v4

    .line 83
    invoke-static {v8, v15, v10, v11}, LO1/b;->i(IIJ)J

    .line 84
    .line 85
    .line 86
    move-result-wide v12

    .line 87
    iget-object v8, v0, LV/C;->c:Lvi/m;

    .line 88
    .line 89
    invoke-interface {v8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    check-cast v8, LV/o;

    .line 94
    .line 95
    invoke-interface {v8}, LV/o;->g()LV/S;

    .line 96
    .line 97
    .line 98
    move-result-object v15

    .line 99
    iget-object v14, v0, LV/C;->d:LV/Q;

    .line 100
    .line 101
    invoke-interface {v14, v9, v12, v13}, LV/Q;->a(LW/W;J)LV/P;

    .line 102
    .line 103
    .line 104
    move-result-object v14

    .line 105
    move-object/from16 v17, v1

    .line 106
    .line 107
    iget-object v1, v14, LV/P;->a:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v1, [I

    .line 110
    .line 111
    array-length v1, v1

    .line 112
    move-object/from16 v19, v2

    .line 113
    .line 114
    iget v2, v15, LV/S;->i:I

    .line 115
    .line 116
    if-eq v1, v2, :cond_2

    .line 117
    .line 118
    iput v1, v15, LV/S;->i:I

    .line 119
    .line 120
    iget-object v2, v15, LV/S;->b:Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 123
    .line 124
    .line 125
    move/from16 v25, v1

    .line 126
    .line 127
    new-instance v1, LV/S$a;

    .line 128
    .line 129
    move/from16 v20, v4

    .line 130
    .line 131
    const/4 v4, 0x0

    .line 132
    invoke-direct {v1, v4, v4}, LV/S$a;-><init>(II)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    iput v4, v15, LV/S;->c:I

    .line 139
    .line 140
    iput v4, v15, LV/S;->d:I

    .line 141
    .line 142
    iput v4, v15, LV/S;->e:I

    .line 143
    .line 144
    const/4 v1, -0x1

    .line 145
    iput v1, v15, LV/S;->f:I

    .line 146
    .line 147
    iget-object v1, v15, LV/S;->g:Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_2
    move/from16 v25, v1

    .line 154
    .line 155
    move/from16 v20, v4

    .line 156
    .line 157
    :goto_2
    iget-object v1, v0, LV/C;->e:LS/e$m;

    .line 158
    .line 159
    if-eqz v1, :cond_56

    .line 160
    .line 161
    invoke-interface {v1}, LS/e$m;->a()F

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    invoke-interface {v3, v2}, LO1/c;->x0(F)I

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    invoke-interface {v8}, LW/L;->getItemCount()I

    .line 170
    .line 171
    .line 172
    move-result v21

    .line 173
    invoke-static {v10, v11}, LO1/a;->g(J)I

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    sub-int v2, v2, v20

    .line 178
    .line 179
    move-object/from16 v22, v1

    .line 180
    .line 181
    move/from16 v23, v2

    .line 182
    .line 183
    int-to-long v1, v5

    .line 184
    const/16 v34, 0x20

    .line 185
    .line 186
    shl-long v1, v1, v34

    .line 187
    .line 188
    move-wide/from16 v27, v1

    .line 189
    .line 190
    int-to-long v1, v7

    .line 191
    const-wide v35, 0xffffffffL

    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    and-long v1, v1, v35

    .line 197
    .line 198
    or-long v1, v27, v1

    .line 199
    .line 200
    new-instance v37, LV/A;

    .line 201
    .line 202
    iget-object v5, v0, LV/C;->a:LV/Z;

    .line 203
    .line 204
    move-object/from16 v45, v3

    .line 205
    .line 206
    move/from16 v47, v6

    .line 207
    .line 208
    move v6, v7

    .line 209
    move-object v3, v9

    .line 210
    move-object/from16 v24, v15

    .line 211
    .line 212
    move-object/from16 v44, v17

    .line 213
    .line 214
    move/from16 v7, v18

    .line 215
    .line 216
    move/from16 v46, v20

    .line 217
    .line 218
    move/from16 v15, v23

    .line 219
    .line 220
    move-object/from16 v20, v14

    .line 221
    .line 222
    move-object/from16 v14, v22

    .line 223
    .line 224
    move-wide/from16 v64, v1

    .line 225
    .line 226
    move-object v2, v8

    .line 227
    move-wide/from16 v8, v64

    .line 228
    .line 229
    move-object/from16 v1, v37

    .line 230
    .line 231
    move-object/from16 v37, v19

    .line 232
    .line 233
    invoke-direct/range {v1 .. v9}, LV/A;-><init>(LV/o;LW/X;ILV/Z;IIJ)V

    .line 234
    .line 235
    .line 236
    move-object/from16 v22, v1

    .line 237
    .line 238
    move/from16 v19, v4

    .line 239
    .line 240
    new-instance v1, LV/B;

    .line 241
    .line 242
    move-object/from16 v23, v22

    .line 243
    .line 244
    move/from16 v22, v19

    .line 245
    .line 246
    move-object/from16 v19, v1

    .line 247
    .line 248
    invoke-direct/range {v19 .. v24}, LV/B;-><init>(LV/P;IILV/A;LV/S;)V

    .line 249
    .line 250
    .line 251
    move-object/from16 v8, v19

    .line 252
    .line 253
    move/from16 v3, v21

    .line 254
    .line 255
    move/from16 v4, v22

    .line 256
    .line 257
    move-object/from16 v5, v23

    .line 258
    .line 259
    move-object/from16 v1, v24

    .line 260
    .line 261
    new-instance v9, LV/z;

    .line 262
    .line 263
    move/from16 v38, v4

    .line 264
    .line 265
    const/4 v4, 0x0

    .line 266
    invoke-direct {v9, v1, v4, v8}, LV/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    new-instance v4, LK/n1;

    .line 270
    .line 271
    move/from16 v39, v7

    .line 272
    .line 273
    const/4 v7, 0x2

    .line 274
    invoke-direct {v4, v1, v7}, LK/n1;-><init>(Ljava/lang/Object;I)V

    .line 275
    .line 276
    .line 277
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 278
    .line 279
    .line 280
    move-result-object v7

    .line 281
    const/16 v17, 0x0

    .line 282
    .line 283
    if-eqz v7, :cond_3

    .line 284
    .line 285
    invoke-virtual {v7}, LM0/g;->e()Loi/l;

    .line 286
    .line 287
    .line 288
    move-result-object v18

    .line 289
    move-object/from16 v40, v4

    .line 290
    .line 291
    move-object/from16 v4, v18

    .line 292
    .line 293
    :goto_3
    move-object/from16 v41, v9

    .line 294
    .line 295
    goto :goto_4

    .line 296
    :cond_3
    move-object/from16 v40, v4

    .line 297
    .line 298
    move-object/from16 v4, v17

    .line 299
    .line 300
    goto :goto_3

    .line 301
    :goto_4
    invoke-static {v7}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 302
    .line 303
    .line 304
    move-result-object v9

    .line 305
    move-object/from16 v22, v14

    .line 306
    .line 307
    :try_start_0
    invoke-virtual/range {v44 .. v44}, LV/Z;->g()I

    .line 308
    .line 309
    .line 310
    move-result v14

    .line 311
    move-object/from16 v48, v8

    .line 312
    .line 313
    move-object/from16 v8, v44

    .line 314
    .line 315
    move/from16 v44, v15

    .line 316
    .line 317
    iget-object v15, v8, LV/Z;->d:LV/N;

    .line 318
    .line 319
    move/from16 v49, v6

    .line 320
    .line 321
    iget-object v6, v15, LV/N;->d:Ljava/lang/Object;

    .line 322
    .line 323
    invoke-static {v14, v2, v6}, LG/b;->j(ILW/L;Ljava/lang/Object;)I

    .line 324
    .line 325
    .line 326
    move-result v6

    .line 327
    if-eq v14, v6, :cond_4

    .line 328
    .line 329
    iget-object v10, v15, LV/N;->a:Lz0/A0;

    .line 330
    .line 331
    invoke-virtual {v10, v6}, Lz0/q1;->f(I)V

    .line 332
    .line 333
    .line 334
    iget-object v10, v15, LV/N;->e:LW/a0;

    .line 335
    .line 336
    invoke-virtual {v10, v14}, LW/a0;->d(I)V

    .line 337
    .line 338
    .line 339
    :cond_4
    if-lt v6, v3, :cond_6

    .line 340
    .line 341
    if-gtz v3, :cond_5

    .line 342
    .line 343
    goto :goto_5

    .line 344
    :cond_5
    add-int/lit8 v6, v3, -0x1

    .line 345
    .line 346
    invoke-virtual {v1, v6}, LV/S;->c(I)I

    .line 347
    .line 348
    .line 349
    move-result v1

    .line 350
    const/4 v6, 0x0

    .line 351
    goto :goto_6

    .line 352
    :catchall_0
    move-exception v0

    .line 353
    goto/16 :goto_49

    .line 354
    .line 355
    :cond_6
    :goto_5
    invoke-virtual {v1, v6}, LV/S;->c(I)I

    .line 356
    .line 357
    .line 358
    move-result v1

    .line 359
    invoke-virtual {v8}, LV/Z;->h()I

    .line 360
    .line 361
    .line 362
    move-result v6

    .line 363
    :goto_6
    sget-object v10, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 364
    .line 365
    invoke-static {v7, v9, v4}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 366
    .line 367
    .line 368
    iget-object v4, v8, LV/Z;->q:LW/e0;

    .line 369
    .line 370
    iget-object v7, v8, LV/Z;->n:LW/k;

    .line 371
    .line 372
    invoke-static {v2, v4, v7}, LW/q;->a(LW/L;LW/e0;LW/k;)Ljava/util/List;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    invoke-interface/range {v45 .. v45}, Lm1/v;->k0()Z

    .line 377
    .line 378
    .line 379
    move-result v4

    .line 380
    if-nez v4, :cond_8

    .line 381
    .line 382
    if-nez v26, :cond_7

    .line 383
    .line 384
    goto :goto_7

    .line 385
    :cond_7
    iget-object v4, v8, LV/Z;->v:LW/h0;

    .line 386
    .line 387
    iget-object v4, v4, LW/h0;->b:LI/n;

    .line 388
    .line 389
    iget-object v4, v4, LI/n;->b:Lz0/C0;

    .line 390
    .line 391
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v4

    .line 395
    check-cast v4, Ljava/lang/Number;

    .line 396
    .line 397
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 398
    .line 399
    .line 400
    move-result v4

    .line 401
    goto :goto_8

    .line 402
    :cond_8
    :goto_7
    iget v4, v8, LV/Z;->g:F

    .line 403
    .line 404
    :goto_8
    invoke-interface/range {v45 .. v45}, Lm1/v;->k0()Z

    .line 405
    .line 406
    .line 407
    move-result v24

    .line 408
    iget-object v7, v8, LV/Z;->c:LV/H;

    .line 409
    .line 410
    if-ltz v49, :cond_9

    .line 411
    .line 412
    goto :goto_9

    .line 413
    :cond_9
    const-string v9, "negative beforeContentPadding"

    .line 414
    .line 415
    invoke-static {v9}, LR/d;->a(Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    :goto_9
    if-ltz v39, :cond_a

    .line 419
    .line 420
    goto :goto_a

    .line 421
    :cond_a
    const-string v9, "negative afterContentPadding"

    .line 422
    .line 423
    invoke-static {v9}, LR/d;->a(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    :goto_a
    sget-object v9, Lbi/x;->a:Lbi/x;

    .line 427
    .line 428
    sget-object v10, Lbi/y;->a:Lbi/y;

    .line 429
    .line 430
    iget-object v11, v8, LV/Z;->m:LW/A;

    .line 431
    .line 432
    iget-object v14, v5, LV/A;->b:LV/o;

    .line 433
    .line 434
    const/16 v23, 0x1

    .line 435
    .line 436
    iget-object v15, v0, LV/C;->f:LNj/G;

    .line 437
    .line 438
    move/from16 v18, v1

    .line 439
    .line 440
    iget-object v1, v0, LV/C;->g:LV0/I;

    .line 441
    .line 442
    move/from16 v20, v4

    .line 443
    .line 444
    move-object/from16 v19, v5

    .line 445
    .line 446
    const-wide/16 v4, 0x0

    .line 447
    .line 448
    if-gtz v3, :cond_c

    .line 449
    .line 450
    invoke-static {v12, v13}, LO1/a;->j(J)I

    .line 451
    .line 452
    .line 453
    move-result v18

    .line 454
    move-object/from16 v22, v19

    .line 455
    .line 456
    invoke-static {v12, v13}, LO1/a;->i(J)I

    .line 457
    .line 458
    .line 459
    move-result v19

    .line 460
    new-instance v20, Ljava/util/ArrayList;

    .line 461
    .line 462
    invoke-direct/range {v20 .. v20}, Ljava/util/ArrayList;-><init>()V

    .line 463
    .line 464
    .line 465
    invoke-interface {v14}, LV/o;->a()LW/N;

    .line 466
    .line 467
    .line 468
    move-result-object v21

    .line 469
    const/16 v17, 0x0

    .line 470
    .line 471
    const/16 v27, 0x0

    .line 472
    .line 473
    const/16 v28, 0x0

    .line 474
    .line 475
    move-object/from16 v30, v1

    .line 476
    .line 477
    move-object/from16 v16, v11

    .line 478
    .line 479
    move-object/from16 v29, v15

    .line 480
    .line 481
    invoke-virtual/range {v16 .. v30}, LW/A;->d(IIILjava/util/ArrayList;LW/N;LI/Q0;ZZIZIILNj/G;LV0/I;)V

    .line 482
    .line 483
    .line 484
    move-object/from16 v1, v16

    .line 485
    .line 486
    if-nez v24, :cond_b

    .line 487
    .line 488
    invoke-virtual {v1}, LW/A;->b()J

    .line 489
    .line 490
    .line 491
    move-result-wide v0

    .line 492
    invoke-static {v0, v1, v4, v5}, LO1/l;->b(JJ)Z

    .line 493
    .line 494
    .line 495
    move-result v2

    .line 496
    if-nez v2, :cond_b

    .line 497
    .line 498
    shr-long v2, v0, v34

    .line 499
    .line 500
    long-to-int v2, v2

    .line 501
    invoke-static {v2, v12, v13}, LO1/b;->g(IJ)I

    .line 502
    .line 503
    .line 504
    move-result v18

    .line 505
    and-long v0, v0, v35

    .line 506
    .line 507
    long-to-int v0, v0

    .line 508
    invoke-static {v0, v12, v13}, LO1/b;->f(IJ)I

    .line 509
    .line 510
    .line 511
    move-result v19

    .line 512
    :cond_b
    new-instance v0, LI/b1;

    .line 513
    .line 514
    const/4 v7, 0x2

    .line 515
    invoke-direct {v0, v7}, LI/b1;-><init>(I)V

    .line 516
    .line 517
    .line 518
    add-int v1, v18, v47

    .line 519
    .line 520
    move-wide/from16 v2, p2

    .line 521
    .line 522
    invoke-static {v1, v2, v3}, LO1/b;->g(IJ)I

    .line 523
    .line 524
    .line 525
    move-result v1

    .line 526
    add-int v4, v19, v46

    .line 527
    .line 528
    invoke-static {v4, v2, v3}, LO1/b;->f(IJ)I

    .line 529
    .line 530
    .line 531
    move-result v2

    .line 532
    move-object/from16 v3, v45

    .line 533
    .line 534
    invoke-interface {v3, v1, v2, v10, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 535
    .line 536
    .line 537
    move-result-object v5

    .line 538
    move/from16 v11, v49

    .line 539
    .line 540
    neg-int v14, v11

    .line 541
    add-int v15, v44, v39

    .line 542
    .line 543
    new-instance v0, LV/H;

    .line 544
    .line 545
    const/4 v7, 0x0

    .line 546
    const/16 v16, 0x0

    .line 547
    .line 548
    const/4 v1, 0x0

    .line 549
    const/4 v2, 0x0

    .line 550
    move-object/from16 v45, v3

    .line 551
    .line 552
    const/4 v3, 0x0

    .line 553
    const/4 v4, 0x0

    .line 554
    const/4 v6, 0x0

    .line 555
    move-object/from16 v50, v8

    .line 556
    .line 557
    move-object v13, v9

    .line 558
    move/from16 v10, v25

    .line 559
    .line 560
    move-object/from16 v8, v29

    .line 561
    .line 562
    move-object/from16 v17, v37

    .line 563
    .line 564
    move/from16 v19, v38

    .line 565
    .line 566
    move/from16 v18, v39

    .line 567
    .line 568
    move-object/from16 v12, v40

    .line 569
    .line 570
    move-object/from16 v11, v41

    .line 571
    .line 572
    move-object/from16 v51, v45

    .line 573
    .line 574
    move-object/from16 v9, p1

    .line 575
    .line 576
    invoke-direct/range {v0 .. v19}, LV/H;-><init>(LV/J;IZFLm1/b0;FZLNj/G;LO1/c;ILoi/l;Loi/l;Ljava/util/List;IIILO/D0;II)V

    .line 577
    .line 578
    .line 579
    move-object/from16 v63, v50

    .line 580
    .line 581
    goto/16 :goto_48

    .line 582
    .line 583
    :cond_c
    move-object/from16 v30, v1

    .line 584
    .line 585
    move-object/from16 v50, v8

    .line 586
    .line 587
    move-object v1, v11

    .line 588
    move-object/from16 v29, v15

    .line 589
    .line 590
    move-object/from16 v4, v19

    .line 591
    .line 592
    move/from16 v8, v38

    .line 593
    .line 594
    move/from16 v32, v39

    .line 595
    .line 596
    move-object/from16 v33, v40

    .line 597
    .line 598
    move-object/from16 v5, v41

    .line 599
    .line 600
    move-object/from16 v51, v45

    .line 601
    .line 602
    move/from16 v11, v49

    .line 603
    .line 604
    invoke-static/range {v20 .. v20}, Ljava/lang/Math;->round(F)I

    .line 605
    .line 606
    .line 607
    move-result v19

    .line 608
    sub-int v6, v6, v19

    .line 609
    .line 610
    if-nez v18, :cond_d

    .line 611
    .line 612
    if-gez v6, :cond_d

    .line 613
    .line 614
    add-int v19, v19, v6

    .line 615
    .line 616
    const/4 v6, 0x0

    .line 617
    :cond_d
    move-object/from16 v21, v1

    .line 618
    .line 619
    new-instance v1, Lbi/l;

    .line 620
    .line 621
    invoke-direct {v1}, Lbi/l;-><init>()V

    .line 622
    .line 623
    .line 624
    move-object/from16 v45, v14

    .line 625
    .line 626
    neg-int v14, v11

    .line 627
    if-gez v8, :cond_e

    .line 628
    .line 629
    move/from16 v27, v8

    .line 630
    .line 631
    :goto_b
    move-object/from16 v49, v5

    .line 632
    .line 633
    goto :goto_c

    .line 634
    :cond_e
    const/16 v27, 0x0

    .line 635
    .line 636
    goto :goto_b

    .line 637
    :goto_c
    add-int v5, v14, v27

    .line 638
    .line 639
    add-int/2addr v6, v5

    .line 640
    :goto_d
    if-gez v6, :cond_f

    .line 641
    .line 642
    if-lez v18, :cond_f

    .line 643
    .line 644
    move-object/from16 v27, v7

    .line 645
    .line 646
    add-int/lit8 v7, v18, -0x1

    .line 647
    .line 648
    move/from16 v52, v8

    .line 649
    .line 650
    move-object/from16 v28, v9

    .line 651
    .line 652
    move-object/from16 v8, v48

    .line 653
    .line 654
    invoke-virtual {v8, v7}, LV/K;->c(I)LV/J;

    .line 655
    .line 656
    .line 657
    move-result-object v9

    .line 658
    move/from16 v18, v7

    .line 659
    .line 660
    const/4 v7, 0x0

    .line 661
    invoke-virtual {v1, v7, v9}, Lbi/l;->add(ILjava/lang/Object;)V

    .line 662
    .line 663
    .line 664
    iget v9, v9, LV/J;->g:I

    .line 665
    .line 666
    add-int/2addr v6, v9

    .line 667
    move-object/from16 v48, v8

    .line 668
    .line 669
    move-object/from16 v7, v27

    .line 670
    .line 671
    move-object/from16 v9, v28

    .line 672
    .line 673
    move/from16 v8, v52

    .line 674
    .line 675
    goto :goto_d

    .line 676
    :cond_f
    move-object/from16 v27, v7

    .line 677
    .line 678
    move/from16 v52, v8

    .line 679
    .line 680
    move-object/from16 v28, v9

    .line 681
    .line 682
    move-object/from16 v8, v48

    .line 683
    .line 684
    const/4 v7, 0x0

    .line 685
    if-ge v6, v5, :cond_10

    .line 686
    .line 687
    sub-int v6, v5, v6

    .line 688
    .line 689
    sub-int v19, v19, v6

    .line 690
    .line 691
    move v6, v5

    .line 692
    :cond_10
    move/from16 v9, v19

    .line 693
    .line 694
    sub-int/2addr v6, v5

    .line 695
    add-int v48, v44, v32

    .line 696
    .line 697
    if-gez v48, :cond_11

    .line 698
    .line 699
    :goto_e
    move/from16 v53, v14

    .line 700
    .line 701
    goto :goto_f

    .line 702
    :cond_11
    move/from16 v7, v48

    .line 703
    .line 704
    goto :goto_e

    .line 705
    :goto_f
    neg-int v14, v6

    .line 706
    move/from16 v19, v6

    .line 707
    .line 708
    move-object/from16 v54, v10

    .line 709
    .line 710
    move v6, v14

    .line 711
    move/from16 v38, v18

    .line 712
    .line 713
    const/4 v14, 0x0

    .line 714
    const/16 v37, 0x0

    .line 715
    .line 716
    :goto_10
    iget v10, v1, Lbi/l;->c:I

    .line 717
    .line 718
    if-ge v14, v10, :cond_13

    .line 719
    .line 720
    if-lt v6, v7, :cond_12

    .line 721
    .line 722
    invoke-virtual {v1, v14}, Lbi/l;->e(I)Ljava/lang/Object;

    .line 723
    .line 724
    .line 725
    sget-object v10, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 726
    .line 727
    move/from16 v37, v31

    .line 728
    .line 729
    goto :goto_10

    .line 730
    :cond_12
    add-int/lit8 v38, v38, 0x1

    .line 731
    .line 732
    invoke-virtual {v1, v14}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v10

    .line 736
    check-cast v10, LV/J;

    .line 737
    .line 738
    iget v10, v10, LV/J;->g:I

    .line 739
    .line 740
    add-int/2addr v6, v10

    .line 741
    add-int/lit8 v14, v14, 0x1

    .line 742
    .line 743
    goto :goto_10

    .line 744
    :cond_13
    move/from16 v14, v19

    .line 745
    .line 746
    move/from16 v55, v37

    .line 747
    .line 748
    move/from16 v10, v38

    .line 749
    .line 750
    :goto_11
    if-ge v10, v3, :cond_15

    .line 751
    .line 752
    if-lt v6, v7, :cond_14

    .line 753
    .line 754
    if-lez v6, :cond_14

    .line 755
    .line 756
    invoke-virtual {v1}, Lbi/l;->isEmpty()Z

    .line 757
    .line 758
    .line 759
    move-result v19

    .line 760
    if-eqz v19, :cond_15

    .line 761
    .line 762
    :cond_14
    move/from16 v19, v7

    .line 763
    .line 764
    goto :goto_13

    .line 765
    :cond_15
    move/from16 v38, v14

    .line 766
    .line 767
    :goto_12
    move/from16 v5, v44

    .line 768
    .line 769
    goto :goto_15

    .line 770
    :goto_13
    invoke-virtual {v8, v10}, LV/K;->c(I)LV/J;

    .line 771
    .line 772
    .line 773
    move-result-object v7

    .line 774
    move/from16 v37, v10

    .line 775
    .line 776
    iget-object v10, v7, LV/J;->b:[LV/I;

    .line 777
    .line 778
    move/from16 v38, v14

    .line 779
    .line 780
    array-length v14, v10

    .line 781
    if-nez v14, :cond_16

    .line 782
    .line 783
    goto :goto_12

    .line 784
    :cond_16
    iget v14, v7, LV/J;->g:I

    .line 785
    .line 786
    add-int/2addr v6, v14

    .line 787
    if-gt v6, v5, :cond_17

    .line 788
    .line 789
    invoke-static {v10}, Lbi/n;->c0([Ljava/lang/Object;)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v10

    .line 793
    check-cast v10, LV/I;

    .line 794
    .line 795
    iget v10, v10, LV/I;->a:I

    .line 796
    .line 797
    move/from16 v39, v5

    .line 798
    .line 799
    add-int/lit8 v5, v3, -0x1

    .line 800
    .line 801
    if-eq v10, v5, :cond_18

    .line 802
    .line 803
    add-int/lit8 v10, v37, 0x1

    .line 804
    .line 805
    sub-int v14, v38, v14

    .line 806
    .line 807
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 808
    .line 809
    move/from16 v18, v10

    .line 810
    .line 811
    move/from16 v55, v31

    .line 812
    .line 813
    goto :goto_14

    .line 814
    :cond_17
    move/from16 v39, v5

    .line 815
    .line 816
    :cond_18
    invoke-virtual {v1, v7}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 817
    .line 818
    .line 819
    move/from16 v14, v38

    .line 820
    .line 821
    :goto_14
    add-int/lit8 v10, v37, 0x1

    .line 822
    .line 823
    move/from16 v7, v19

    .line 824
    .line 825
    move/from16 v5, v39

    .line 826
    .line 827
    goto :goto_11

    .line 828
    :goto_15
    if-ge v6, v5, :cond_1b

    .line 829
    .line 830
    sub-int v7, v5, v6

    .line 831
    .line 832
    sub-int v14, v38, v7

    .line 833
    .line 834
    add-int/2addr v6, v7

    .line 835
    :goto_16
    if-ge v14, v11, :cond_19

    .line 836
    .line 837
    if-lez v18, :cond_19

    .line 838
    .line 839
    add-int/lit8 v10, v18, -0x1

    .line 840
    .line 841
    move/from16 v18, v6

    .line 842
    .line 843
    invoke-virtual {v8, v10}, LV/K;->c(I)LV/J;

    .line 844
    .line 845
    .line 846
    move-result-object v6

    .line 847
    move/from16 v19, v7

    .line 848
    .line 849
    const/4 v7, 0x0

    .line 850
    invoke-virtual {v1, v7, v6}, Lbi/l;->add(ILjava/lang/Object;)V

    .line 851
    .line 852
    .line 853
    iget v6, v6, LV/J;->g:I

    .line 854
    .line 855
    add-int/2addr v14, v6

    .line 856
    move/from16 v6, v18

    .line 857
    .line 858
    move/from16 v7, v19

    .line 859
    .line 860
    move/from16 v18, v10

    .line 861
    .line 862
    goto :goto_16

    .line 863
    :cond_19
    move/from16 v18, v6

    .line 864
    .line 865
    move/from16 v19, v7

    .line 866
    .line 867
    add-int v7, v9, v19

    .line 868
    .line 869
    if-gez v14, :cond_1a

    .line 870
    .line 871
    add-int/2addr v7, v14

    .line 872
    add-int v6, v18, v14

    .line 873
    .line 874
    const/4 v14, 0x0

    .line 875
    goto :goto_17

    .line 876
    :cond_1a
    move/from16 v6, v18

    .line 877
    .line 878
    goto :goto_17

    .line 879
    :cond_1b
    move v7, v9

    .line 880
    move/from16 v14, v38

    .line 881
    .line 882
    :goto_17
    invoke-static/range {v20 .. v20}, Ljava/lang/Math;->round(F)I

    .line 883
    .line 884
    .line 885
    move-result v10

    .line 886
    invoke-static {v10}, Ljava/lang/Integer;->signum(I)I

    .line 887
    .line 888
    .line 889
    move-result v10

    .line 890
    move/from16 v44, v11

    .line 891
    .line 892
    invoke-static {v7}, Ljava/lang/Integer;->signum(I)I

    .line 893
    .line 894
    .line 895
    move-result v11

    .line 896
    if-ne v10, v11, :cond_1c

    .line 897
    .line 898
    invoke-static/range {v20 .. v20}, Ljava/lang/Math;->round(F)I

    .line 899
    .line 900
    .line 901
    move-result v10

    .line 902
    invoke-static {v10}, Ljava/lang/Math;->abs(I)I

    .line 903
    .line 904
    .line 905
    move-result v10

    .line 906
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 907
    .line 908
    .line 909
    move-result v11

    .line 910
    if-lt v10, v11, :cond_1c

    .line 911
    .line 912
    int-to-float v10, v7

    .line 913
    goto :goto_18

    .line 914
    :cond_1c
    move/from16 v10, v20

    .line 915
    .line 916
    :goto_18
    sub-float v11, v20, v10

    .line 917
    .line 918
    const/16 v18, 0x0

    .line 919
    .line 920
    if-eqz v24, :cond_1d

    .line 921
    .line 922
    if-le v7, v9, :cond_1d

    .line 923
    .line 924
    cmpg-float v19, v11, v18

    .line 925
    .line 926
    if-gtz v19, :cond_1d

    .line 927
    .line 928
    sub-int/2addr v7, v9

    .line 929
    int-to-float v7, v7

    .line 930
    add-float v18, v7, v11

    .line 931
    .line 932
    :cond_1d
    move/from16 v7, v18

    .line 933
    .line 934
    if-ltz v14, :cond_1e

    .line 935
    .line 936
    goto :goto_19

    .line 937
    :cond_1e
    const-string v9, "negative initial offset"

    .line 938
    .line 939
    invoke-static {v9}, LR/d;->a(Ljava/lang/String;)V

    .line 940
    .line 941
    .line 942
    :goto_19
    neg-int v9, v14

    .line 943
    invoke-virtual {v1}, Lbi/l;->q()Ljava/lang/Object;

    .line 944
    .line 945
    .line 946
    move-result-object v11

    .line 947
    check-cast v11, LV/J;

    .line 948
    .line 949
    move/from16 v56, v7

    .line 950
    .line 951
    if-eqz v11, :cond_1f

    .line 952
    .line 953
    iget-object v7, v11, LV/J;->b:[LV/I;

    .line 954
    .line 955
    invoke-static {v7}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 956
    .line 957
    .line 958
    move-result-object v7

    .line 959
    check-cast v7, LV/I;

    .line 960
    .line 961
    if-eqz v7, :cond_1f

    .line 962
    .line 963
    iget v7, v7, LV/I;->a:I

    .line 964
    .line 965
    goto :goto_1a

    .line 966
    :cond_1f
    const/4 v7, 0x0

    .line 967
    :goto_1a
    invoke-virtual {v1}, Lbi/l;->u()Ljava/lang/Object;

    .line 968
    .line 969
    .line 970
    move-result-object v18

    .line 971
    move/from16 v19, v9

    .line 972
    .line 973
    move-object/from16 v9, v18

    .line 974
    .line 975
    check-cast v9, LV/J;

    .line 976
    .line 977
    if-eqz v9, :cond_21

    .line 978
    .line 979
    iget-object v9, v9, LV/J;->b:[LV/I;

    .line 980
    .line 981
    move-object/from16 v18, v11

    .line 982
    .line 983
    array-length v11, v9

    .line 984
    if-nez v11, :cond_20

    .line 985
    .line 986
    move-object/from16 v9, v17

    .line 987
    .line 988
    goto :goto_1b

    .line 989
    :cond_20
    array-length v11, v9

    .line 990
    add-int/lit8 v11, v11, -0x1

    .line 991
    .line 992
    aget-object v9, v9, v11

    .line 993
    .line 994
    :goto_1b
    if-eqz v9, :cond_22

    .line 995
    .line 996
    iget v9, v9, LV/I;->a:I

    .line 997
    .line 998
    goto :goto_1c

    .line 999
    :cond_21
    move-object/from16 v18, v11

    .line 1000
    .line 1001
    :cond_22
    const/4 v9, 0x0

    .line 1002
    :goto_1c
    move-object v11, v2

    .line 1003
    check-cast v11, Ljava/util/Collection;

    .line 1004
    .line 1005
    move-object/from16 v20, v11

    .line 1006
    .line 1007
    invoke-interface/range {v20 .. v20}, Ljava/util/Collection;->size()I

    .line 1008
    .line 1009
    .line 1010
    move-result v11

    .line 1011
    move/from16 v58, v14

    .line 1012
    .line 1013
    move-object/from16 v57, v17

    .line 1014
    .line 1015
    const/4 v14, 0x0

    .line 1016
    :goto_1d
    iget-object v0, v8, LV/K;->e:LV/S;

    .line 1017
    .line 1018
    if-ge v14, v11, :cond_25

    .line 1019
    .line 1020
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v37

    .line 1024
    check-cast v37, Ljava/lang/Number;

    .line 1025
    .line 1026
    move/from16 v59, v11

    .line 1027
    .line 1028
    invoke-virtual/range {v37 .. v37}, Ljava/lang/Number;->intValue()I

    .line 1029
    .line 1030
    .line 1031
    move-result v11

    .line 1032
    if-ltz v11, :cond_24

    .line 1033
    .line 1034
    if-ge v11, v7, :cond_24

    .line 1035
    .line 1036
    invoke-virtual {v0, v11}, LV/S;->e(I)I

    .line 1037
    .line 1038
    .line 1039
    move-result v0

    .line 1040
    move/from16 v60, v7

    .line 1041
    .line 1042
    const/4 v7, 0x0

    .line 1043
    invoke-virtual {v8, v7, v0}, LV/K;->a(II)J

    .line 1044
    .line 1045
    .line 1046
    move-result-wide v42

    .line 1047
    iget v7, v4, LV/A;->d:I

    .line 1048
    .line 1049
    const/16 v39, 0x0

    .line 1050
    .line 1051
    move/from16 v40, v0

    .line 1052
    .line 1053
    move-object/from16 v37, v4

    .line 1054
    .line 1055
    move/from16 v41, v7

    .line 1056
    .line 1057
    move/from16 v38, v11

    .line 1058
    .line 1059
    invoke-virtual/range {v37 .. v43}, LV/A;->C(IIIIJ)LV/I;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v0

    .line 1063
    if-nez v57, :cond_23

    .line 1064
    .line 1065
    new-instance v57, Ljava/util/ArrayList;

    .line 1066
    .line 1067
    invoke-direct/range {v57 .. v57}, Ljava/util/ArrayList;-><init>()V

    .line 1068
    .line 1069
    .line 1070
    :cond_23
    move-object/from16 v7, v57

    .line 1071
    .line 1072
    invoke-interface {v7, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1073
    .line 1074
    .line 1075
    move-object/from16 v57, v7

    .line 1076
    .line 1077
    goto :goto_1e

    .line 1078
    :cond_24
    move/from16 v60, v7

    .line 1079
    .line 1080
    :goto_1e
    add-int/lit8 v14, v14, 0x1

    .line 1081
    .line 1082
    move/from16 v11, v59

    .line 1083
    .line 1084
    move/from16 v7, v60

    .line 1085
    .line 1086
    goto :goto_1d

    .line 1087
    :cond_25
    move/from16 v60, v7

    .line 1088
    .line 1089
    if-nez v57, :cond_26

    .line 1090
    .line 1091
    move-object/from16 v7, v28

    .line 1092
    .line 1093
    goto :goto_1f

    .line 1094
    :cond_26
    move-object/from16 v7, v57

    .line 1095
    .line 1096
    :goto_1f
    if-eqz v24, :cond_32

    .line 1097
    .line 1098
    if-eqz v27, :cond_32

    .line 1099
    .line 1100
    invoke-virtual/range {v27 .. v27}, LV/H;->h()Ljava/util/List;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v11

    .line 1104
    check-cast v11, Ljava/util/Collection;

    .line 1105
    .line 1106
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    .line 1107
    .line 1108
    .line 1109
    move-result v11

    .line 1110
    if-nez v11, :cond_32

    .line 1111
    .line 1112
    invoke-virtual/range {v27 .. v27}, LV/H;->h()Ljava/util/List;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v11

    .line 1116
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 1117
    .line 1118
    .line 1119
    move-result v14

    .line 1120
    add-int/lit8 v14, v14, -0x1

    .line 1121
    .line 1122
    move/from16 v57, v10

    .line 1123
    .line 1124
    :goto_20
    const/4 v10, -0x1

    .line 1125
    if-ge v10, v14, :cond_29

    .line 1126
    .line 1127
    invoke-interface {v11, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1128
    .line 1129
    .line 1130
    move-result-object v10

    .line 1131
    check-cast v10, LV/n;

    .line 1132
    .line 1133
    invoke-interface {v10}, LV/n;->getIndex()I

    .line 1134
    .line 1135
    .line 1136
    move-result v10

    .line 1137
    if-le v10, v9, :cond_27

    .line 1138
    .line 1139
    if-eqz v14, :cond_28

    .line 1140
    .line 1141
    add-int/lit8 v10, v14, -0x1

    .line 1142
    .line 1143
    invoke-interface {v11, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v10

    .line 1147
    check-cast v10, LV/n;

    .line 1148
    .line 1149
    invoke-interface {v10}, LV/n;->getIndex()I

    .line 1150
    .line 1151
    .line 1152
    move-result v10

    .line 1153
    if-gt v10, v9, :cond_27

    .line 1154
    .line 1155
    goto :goto_21

    .line 1156
    :cond_27
    const/16 v16, -0x1

    .line 1157
    .line 1158
    goto :goto_22

    .line 1159
    :cond_28
    :goto_21
    invoke-interface {v11, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v10

    .line 1163
    check-cast v10, LV/n;

    .line 1164
    .line 1165
    goto :goto_23

    .line 1166
    :goto_22
    add-int/lit8 v14, v14, -0x1

    .line 1167
    .line 1168
    goto :goto_20

    .line 1169
    :cond_29
    move-object/from16 v10, v17

    .line 1170
    .line 1171
    :goto_23
    invoke-virtual/range {v27 .. v27}, LV/H;->h()Ljava/util/List;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v11

    .line 1175
    invoke-static {v11}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v11

    .line 1179
    check-cast v11, LV/n;

    .line 1180
    .line 1181
    invoke-static {v1}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v14

    .line 1185
    check-cast v14, LV/J;

    .line 1186
    .line 1187
    if-eqz v14, :cond_2a

    .line 1188
    .line 1189
    iget v14, v14, LV/J;->a:I

    .line 1190
    .line 1191
    add-int/lit8 v14, v14, 0x1

    .line 1192
    .line 1193
    goto :goto_24

    .line 1194
    :cond_2a
    const/4 v14, 0x0

    .line 1195
    :goto_24
    if-eqz v10, :cond_31

    .line 1196
    .line 1197
    invoke-interface {v10}, LV/n;->getIndex()I

    .line 1198
    .line 1199
    .line 1200
    move-result v10

    .line 1201
    invoke-interface {v11}, LV/n;->getIndex()I

    .line 1202
    .line 1203
    .line 1204
    move-result v11

    .line 1205
    move/from16 v59, v9

    .line 1206
    .line 1207
    add-int/lit8 v9, v3, -0x1

    .line 1208
    .line 1209
    invoke-static {v11, v9}, Ljava/lang/Math;->min(II)I

    .line 1210
    .line 1211
    .line 1212
    move-result v9

    .line 1213
    if-gt v10, v9, :cond_30

    .line 1214
    .line 1215
    move-object/from16 v11, v17

    .line 1216
    .line 1217
    :goto_25
    move-object/from16 v27, v7

    .line 1218
    .line 1219
    if-eqz v11, :cond_2d

    .line 1220
    .line 1221
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 1222
    .line 1223
    .line 1224
    move-result v7

    .line 1225
    const/4 v15, 0x0

    .line 1226
    :goto_26
    if-ge v15, v7, :cond_2d

    .line 1227
    .line 1228
    invoke-interface {v11, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1229
    .line 1230
    .line 1231
    move-result-object v37

    .line 1232
    move/from16 v38, v7

    .line 1233
    .line 1234
    move-object/from16 v7, v37

    .line 1235
    .line 1236
    check-cast v7, LV/J;

    .line 1237
    .line 1238
    iget-object v7, v7, LV/J;->b:[LV/I;

    .line 1239
    .line 1240
    move-object/from16 v37, v11

    .line 1241
    .line 1242
    array-length v11, v7

    .line 1243
    move-object/from16 v39, v7

    .line 1244
    .line 1245
    const/4 v7, 0x0

    .line 1246
    :goto_27
    if-ge v7, v11, :cond_2c

    .line 1247
    .line 1248
    move/from16 v40, v7

    .line 1249
    .line 1250
    aget-object v7, v39, v40

    .line 1251
    .line 1252
    iget v7, v7, LV/I;->a:I

    .line 1253
    .line 1254
    if-ne v7, v10, :cond_2b

    .line 1255
    .line 1256
    move-object/from16 v11, v37

    .line 1257
    .line 1258
    goto :goto_29

    .line 1259
    :cond_2b
    add-int/lit8 v7, v40, 0x1

    .line 1260
    .line 1261
    goto :goto_27

    .line 1262
    :cond_2c
    add-int/lit8 v15, v15, 0x1

    .line 1263
    .line 1264
    move-object/from16 v11, v37

    .line 1265
    .line 1266
    move/from16 v7, v38

    .line 1267
    .line 1268
    goto :goto_26

    .line 1269
    :cond_2d
    move-object/from16 v37, v11

    .line 1270
    .line 1271
    if-nez v37, :cond_2e

    .line 1272
    .line 1273
    new-instance v11, Ljava/util/ArrayList;

    .line 1274
    .line 1275
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 1276
    .line 1277
    .line 1278
    goto :goto_28

    .line 1279
    :cond_2e
    move-object/from16 v11, v37

    .line 1280
    .line 1281
    :goto_28
    invoke-virtual {v8, v14}, LV/K;->c(I)LV/J;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v7

    .line 1285
    add-int/lit8 v14, v14, 0x1

    .line 1286
    .line 1287
    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1288
    .line 1289
    .line 1290
    :goto_29
    if-eq v10, v9, :cond_2f

    .line 1291
    .line 1292
    add-int/lit8 v10, v10, 0x1

    .line 1293
    .line 1294
    move-object/from16 v7, v27

    .line 1295
    .line 1296
    goto :goto_25

    .line 1297
    :cond_2f
    move-object v9, v11

    .line 1298
    goto :goto_2b

    .line 1299
    :cond_30
    move-object/from16 v27, v7

    .line 1300
    .line 1301
    goto :goto_2a

    .line 1302
    :cond_31
    move-object/from16 v27, v7

    .line 1303
    .line 1304
    move/from16 v59, v9

    .line 1305
    .line 1306
    goto :goto_2a

    .line 1307
    :cond_32
    move-object/from16 v27, v7

    .line 1308
    .line 1309
    move/from16 v59, v9

    .line 1310
    .line 1311
    move/from16 v57, v10

    .line 1312
    .line 1313
    :goto_2a
    move-object/from16 v9, v17

    .line 1314
    .line 1315
    :goto_2b
    if-nez v9, :cond_33

    .line 1316
    .line 1317
    move-object/from16 v9, v28

    .line 1318
    .line 1319
    :cond_33
    invoke-interface/range {v20 .. v20}, Ljava/util/Collection;->size()I

    .line 1320
    .line 1321
    .line 1322
    move-result v7

    .line 1323
    const/4 v14, 0x0

    .line 1324
    :goto_2c
    if-ge v14, v7, :cond_39

    .line 1325
    .line 1326
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1327
    .line 1328
    .line 1329
    move-result-object v10

    .line 1330
    check-cast v10, Ljava/lang/Number;

    .line 1331
    .line 1332
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 1333
    .line 1334
    .line 1335
    move-result v10

    .line 1336
    add-int/lit8 v11, v59, 0x1

    .line 1337
    .line 1338
    if-gt v11, v10, :cond_38

    .line 1339
    .line 1340
    if-ge v10, v3, :cond_38

    .line 1341
    .line 1342
    if-eqz v24, :cond_36

    .line 1343
    .line 1344
    move-object v11, v9

    .line 1345
    check-cast v11, Ljava/util/Collection;

    .line 1346
    .line 1347
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 1348
    .line 1349
    .line 1350
    move-result v11

    .line 1351
    const/4 v15, 0x0

    .line 1352
    :goto_2d
    if-ge v15, v11, :cond_36

    .line 1353
    .line 1354
    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v20

    .line 1358
    move-object/from16 v61, v2

    .line 1359
    .line 1360
    move-object/from16 v2, v20

    .line 1361
    .line 1362
    check-cast v2, LV/J;

    .line 1363
    .line 1364
    iget-object v2, v2, LV/J;->b:[LV/I;

    .line 1365
    .line 1366
    move/from16 v62, v3

    .line 1367
    .line 1368
    array-length v3, v2

    .line 1369
    move-object/from16 v20, v2

    .line 1370
    .line 1371
    const/4 v2, 0x0

    .line 1372
    :goto_2e
    if-ge v2, v3, :cond_35

    .line 1373
    .line 1374
    move/from16 v37, v2

    .line 1375
    .line 1376
    aget-object v2, v20, v37

    .line 1377
    .line 1378
    iget v2, v2, LV/I;->a:I

    .line 1379
    .line 1380
    if-ne v2, v10, :cond_34

    .line 1381
    .line 1382
    goto :goto_2f

    .line 1383
    :cond_34
    add-int/lit8 v2, v37, 0x1

    .line 1384
    .line 1385
    goto :goto_2e

    .line 1386
    :cond_35
    add-int/lit8 v15, v15, 0x1

    .line 1387
    .line 1388
    move-object/from16 v2, v61

    .line 1389
    .line 1390
    move/from16 v3, v62

    .line 1391
    .line 1392
    goto :goto_2d

    .line 1393
    :cond_36
    move-object/from16 v61, v2

    .line 1394
    .line 1395
    move/from16 v62, v3

    .line 1396
    .line 1397
    invoke-virtual {v0, v10}, LV/S;->e(I)I

    .line 1398
    .line 1399
    .line 1400
    move-result v2

    .line 1401
    const/4 v3, 0x0

    .line 1402
    invoke-virtual {v8, v3, v2}, LV/K;->a(II)J

    .line 1403
    .line 1404
    .line 1405
    move-result-wide v42

    .line 1406
    iget v3, v4, LV/A;->d:I

    .line 1407
    .line 1408
    const/16 v39, 0x0

    .line 1409
    .line 1410
    move/from16 v40, v2

    .line 1411
    .line 1412
    move/from16 v41, v3

    .line 1413
    .line 1414
    move-object/from16 v37, v4

    .line 1415
    .line 1416
    move/from16 v38, v10

    .line 1417
    .line 1418
    invoke-virtual/range {v37 .. v43}, LV/A;->C(IIIIJ)LV/I;

    .line 1419
    .line 1420
    .line 1421
    move-result-object v2

    .line 1422
    if-nez v17, :cond_37

    .line 1423
    .line 1424
    new-instance v17, Ljava/util/ArrayList;

    .line 1425
    .line 1426
    invoke-direct/range {v17 .. v17}, Ljava/util/ArrayList;-><init>()V

    .line 1427
    .line 1428
    .line 1429
    :cond_37
    move-object/from16 v3, v17

    .line 1430
    .line 1431
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1432
    .line 1433
    .line 1434
    move-object/from16 v17, v3

    .line 1435
    .line 1436
    goto :goto_2f

    .line 1437
    :cond_38
    move-object/from16 v61, v2

    .line 1438
    .line 1439
    move/from16 v62, v3

    .line 1440
    .line 1441
    :goto_2f
    add-int/lit8 v14, v14, 0x1

    .line 1442
    .line 1443
    move-object/from16 v2, v61

    .line 1444
    .line 1445
    move/from16 v3, v62

    .line 1446
    .line 1447
    goto :goto_2c

    .line 1448
    :cond_39
    move/from16 v62, v3

    .line 1449
    .line 1450
    if-nez v17, :cond_3a

    .line 1451
    .line 1452
    move-object/from16 v0, v28

    .line 1453
    .line 1454
    goto :goto_30

    .line 1455
    :cond_3a
    move-object/from16 v0, v17

    .line 1456
    .line 1457
    :goto_30
    if-gtz v44, :cond_3c

    .line 1458
    .line 1459
    if-gez v52, :cond_3b

    .line 1460
    .line 1461
    goto :goto_31

    .line 1462
    :cond_3b
    move-object/from16 v11, v18

    .line 1463
    .line 1464
    move/from16 v2, v58

    .line 1465
    .line 1466
    goto :goto_33

    .line 1467
    :cond_3c
    :goto_31
    invoke-virtual {v1}, Lbi/l;->d()I

    .line 1468
    .line 1469
    .line 1470
    move-result v2

    .line 1471
    move-object/from16 v11, v18

    .line 1472
    .line 1473
    move/from16 v3, v58

    .line 1474
    .line 1475
    const/4 v14, 0x0

    .line 1476
    :goto_32
    if-ge v14, v2, :cond_3d

    .line 1477
    .line 1478
    invoke-virtual {v1, v14}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 1479
    .line 1480
    .line 1481
    move-result-object v7

    .line 1482
    check-cast v7, LV/J;

    .line 1483
    .line 1484
    iget v7, v7, LV/J;->g:I

    .line 1485
    .line 1486
    if-eqz v3, :cond_3d

    .line 1487
    .line 1488
    if-gt v7, v3, :cond_3d

    .line 1489
    .line 1490
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 1491
    .line 1492
    .line 1493
    move-result v10

    .line 1494
    if-eq v14, v10, :cond_3d

    .line 1495
    .line 1496
    sub-int/2addr v3, v7

    .line 1497
    add-int/lit8 v14, v14, 0x1

    .line 1498
    .line 1499
    invoke-virtual {v1, v14}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v7

    .line 1503
    move-object v11, v7

    .line 1504
    check-cast v11, LV/J;

    .line 1505
    .line 1506
    goto :goto_32

    .line 1507
    :cond_3d
    move v2, v3

    .line 1508
    :goto_33
    invoke-static {v12, v13}, LO1/a;->h(J)I

    .line 1509
    .line 1510
    .line 1511
    move-result v3

    .line 1512
    invoke-static {v6, v12, v13}, LO1/b;->f(IJ)I

    .line 1513
    .line 1514
    .line 1515
    move-result v7

    .line 1516
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 1517
    .line 1518
    .line 1519
    move-result v10

    .line 1520
    if-eqz v10, :cond_3e

    .line 1521
    .line 1522
    goto :goto_34

    .line 1523
    :cond_3e
    check-cast v9, Ljava/lang/Iterable;

    .line 1524
    .line 1525
    invoke-static {v9, v1}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 1526
    .line 1527
    .line 1528
    move-result-object v1

    .line 1529
    :goto_34
    invoke-static {v7, v5}, Ljava/lang/Math;->min(II)I

    .line 1530
    .line 1531
    .line 1532
    move-result v9

    .line 1533
    if-ge v6, v9, :cond_3f

    .line 1534
    .line 1535
    move/from16 v14, v31

    .line 1536
    .line 1537
    goto :goto_35

    .line 1538
    :cond_3f
    const/4 v14, 0x0

    .line 1539
    :goto_35
    if-eqz v14, :cond_41

    .line 1540
    .line 1541
    if-nez v19, :cond_40

    .line 1542
    .line 1543
    goto :goto_36

    .line 1544
    :cond_40
    const-string v9, "non-zero firstLineScrollOffset"

    .line 1545
    .line 1546
    invoke-static {v9}, LR/d;->c(Ljava/lang/String;)V

    .line 1547
    .line 1548
    .line 1549
    :cond_41
    :goto_36
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 1550
    .line 1551
    .line 1552
    move-result v9

    .line 1553
    const/4 v10, 0x0

    .line 1554
    const/4 v15, 0x0

    .line 1555
    :goto_37
    if-ge v10, v9, :cond_42

    .line 1556
    .line 1557
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1558
    .line 1559
    .line 1560
    move-result-object v17

    .line 1561
    move/from16 v18, v2

    .line 1562
    .line 1563
    move-object/from16 v2, v17

    .line 1564
    .line 1565
    check-cast v2, LV/J;

    .line 1566
    .line 1567
    iget-object v2, v2, LV/J;->b:[LV/I;

    .line 1568
    .line 1569
    array-length v2, v2

    .line 1570
    add-int/2addr v15, v2

    .line 1571
    add-int/lit8 v10, v10, 0x1

    .line 1572
    .line 1573
    move/from16 v2, v18

    .line 1574
    .line 1575
    goto :goto_37

    .line 1576
    :cond_42
    move/from16 v18, v2

    .line 1577
    .line 1578
    new-instance v2, Ljava/util/ArrayList;

    .line 1579
    .line 1580
    invoke-direct {v2, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 1581
    .line 1582
    .line 1583
    if-eqz v14, :cond_4c

    .line 1584
    .line 1585
    invoke-interface/range {v27 .. v27}, Ljava/util/List;->isEmpty()Z

    .line 1586
    .line 1587
    .line 1588
    move-result v9

    .line 1589
    if-eqz v9, :cond_43

    .line 1590
    .line 1591
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 1592
    .line 1593
    .line 1594
    move-result v0

    .line 1595
    if-eqz v0, :cond_43

    .line 1596
    .line 1597
    goto :goto_38

    .line 1598
    :cond_43
    const-string v0, "no items"

    .line 1599
    .line 1600
    invoke-static {v0}, LR/d;->a(Ljava/lang/String;)V

    .line 1601
    .line 1602
    .line 1603
    :goto_38
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 1604
    .line 1605
    .line 1606
    move-result v0

    .line 1607
    new-array v9, v0, [I

    .line 1608
    .line 1609
    const/4 v14, 0x0

    .line 1610
    :goto_39
    if-ge v14, v0, :cond_44

    .line 1611
    .line 1612
    invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1613
    .line 1614
    .line 1615
    move-result-object v10

    .line 1616
    check-cast v10, LV/J;

    .line 1617
    .line 1618
    iget v10, v10, LV/J;->f:I

    .line 1619
    .line 1620
    aput v10, v9, v14

    .line 1621
    .line 1622
    add-int/lit8 v14, v14, 0x1

    .line 1623
    .line 1624
    goto :goto_39

    .line 1625
    :cond_44
    new-array v0, v0, [I

    .line 1626
    .line 1627
    if-eqz v22, :cond_4b

    .line 1628
    .line 1629
    move-object/from16 v15, p1

    .line 1630
    .line 1631
    move-object/from16 v14, v22

    .line 1632
    .line 1633
    invoke-interface {v14, v15, v7, v9, v0}, LS/e$m;->b(LO1/c;I[I[I)V

    .line 1634
    .line 1635
    .line 1636
    invoke-static {v0}, Lbi/n;->T([I)Lui/f;

    .line 1637
    .line 1638
    .line 1639
    move-result-object v9

    .line 1640
    iget v10, v9, Lui/d;->a:I

    .line 1641
    .line 1642
    iget v14, v9, Lui/d;->b:I

    .line 1643
    .line 1644
    iget v9, v9, Lui/d;->c:I

    .line 1645
    .line 1646
    if-lez v9, :cond_45

    .line 1647
    .line 1648
    if-le v10, v14, :cond_46

    .line 1649
    .line 1650
    :cond_45
    if-gez v9, :cond_4a

    .line 1651
    .line 1652
    if-gt v14, v10, :cond_4a

    .line 1653
    .line 1654
    :cond_46
    move-object/from16 v16, v0

    .line 1655
    .line 1656
    :goto_3a
    aget v0, v16, v10

    .line 1657
    .line 1658
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1659
    .line 1660
    .line 1661
    move-result-object v17

    .line 1662
    move-object/from16 v22, v4

    .line 1663
    .line 1664
    move-object/from16 v4, v17

    .line 1665
    .line 1666
    check-cast v4, LV/J;

    .line 1667
    .line 1668
    invoke-virtual {v4, v0, v3, v7}, LV/J;->a(III)[LV/I;

    .line 1669
    .line 1670
    .line 1671
    move-result-object v0

    .line 1672
    array-length v4, v0

    .line 1673
    move-object/from16 v17, v0

    .line 1674
    .line 1675
    const/4 v0, 0x0

    .line 1676
    :goto_3b
    if-ge v0, v4, :cond_47

    .line 1677
    .line 1678
    move/from16 v19, v0

    .line 1679
    .line 1680
    aget-object v0, v17, v19

    .line 1681
    .line 1682
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1683
    .line 1684
    .line 1685
    add-int/lit8 v0, v19, 0x1

    .line 1686
    .line 1687
    goto :goto_3b

    .line 1688
    :cond_47
    if-eq v10, v14, :cond_48

    .line 1689
    .line 1690
    add-int/2addr v10, v9

    .line 1691
    move-object/from16 v4, v22

    .line 1692
    .line 1693
    goto :goto_3a

    .line 1694
    :cond_48
    :goto_3c
    move/from16 v28, v6

    .line 1695
    .line 1696
    :cond_49
    move/from16 v4, v57

    .line 1697
    .line 1698
    goto/16 :goto_42

    .line 1699
    .line 1700
    :cond_4a
    move-object/from16 v22, v4

    .line 1701
    .line 1702
    goto :goto_3c

    .line 1703
    :cond_4b
    const-string v0, "null verticalArrangement"

    .line 1704
    .line 1705
    invoke-static {v0}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 1706
    .line 1707
    .line 1708
    new-instance v0, Lai/h;

    .line 1709
    .line 1710
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1711
    .line 1712
    .line 1713
    throw v0

    .line 1714
    :cond_4c
    move-object/from16 v15, p1

    .line 1715
    .line 1716
    move-object/from16 v22, v4

    .line 1717
    .line 1718
    move-object/from16 v4, v27

    .line 1719
    .line 1720
    check-cast v4, Ljava/util/Collection;

    .line 1721
    .line 1722
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 1723
    .line 1724
    .line 1725
    move-result v4

    .line 1726
    const/16 v16, -0x1

    .line 1727
    .line 1728
    add-int/lit8 v4, v4, -0x1

    .line 1729
    .line 1730
    if-ltz v4, :cond_4e

    .line 1731
    .line 1732
    move/from16 v9, v19

    .line 1733
    .line 1734
    :goto_3d
    add-int/lit8 v10, v4, -0x1

    .line 1735
    .line 1736
    move-object/from16 v14, v27

    .line 1737
    .line 1738
    invoke-interface {v14, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1739
    .line 1740
    .line 1741
    move-result-object v4

    .line 1742
    check-cast v4, LV/I;

    .line 1743
    .line 1744
    move/from16 v28, v6

    .line 1745
    .line 1746
    iget v6, v4, LV/I;->p:I

    .line 1747
    .line 1748
    sub-int/2addr v9, v6

    .line 1749
    const/4 v6, 0x0

    .line 1750
    invoke-virtual {v4, v9, v6, v3, v7}, LV/I;->i(IIII)V

    .line 1751
    .line 1752
    .line 1753
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1754
    .line 1755
    .line 1756
    if-gez v10, :cond_4d

    .line 1757
    .line 1758
    goto :goto_3e

    .line 1759
    :cond_4d
    move v4, v10

    .line 1760
    move-object/from16 v27, v14

    .line 1761
    .line 1762
    move/from16 v6, v28

    .line 1763
    .line 1764
    goto :goto_3d

    .line 1765
    :cond_4e
    move/from16 v28, v6

    .line 1766
    .line 1767
    :goto_3e
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 1768
    .line 1769
    .line 1770
    move-result v4

    .line 1771
    move/from16 v9, v19

    .line 1772
    .line 1773
    const/4 v14, 0x0

    .line 1774
    :goto_3f
    if-ge v14, v4, :cond_50

    .line 1775
    .line 1776
    invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1777
    .line 1778
    .line 1779
    move-result-object v6

    .line 1780
    check-cast v6, LV/J;

    .line 1781
    .line 1782
    invoke-virtual {v6, v9, v3, v7}, LV/J;->a(III)[LV/I;

    .line 1783
    .line 1784
    .line 1785
    move-result-object v10

    .line 1786
    move-object/from16 v16, v1

    .line 1787
    .line 1788
    array-length v1, v10

    .line 1789
    move/from16 v17, v4

    .line 1790
    .line 1791
    const/4 v4, 0x0

    .line 1792
    :goto_40
    if-ge v4, v1, :cond_4f

    .line 1793
    .line 1794
    move/from16 v19, v1

    .line 1795
    .line 1796
    aget-object v1, v10, v4

    .line 1797
    .line 1798
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1799
    .line 1800
    .line 1801
    add-int/lit8 v4, v4, 0x1

    .line 1802
    .line 1803
    move/from16 v1, v19

    .line 1804
    .line 1805
    goto :goto_40

    .line 1806
    :cond_4f
    iget v1, v6, LV/J;->g:I

    .line 1807
    .line 1808
    add-int/2addr v9, v1

    .line 1809
    add-int/lit8 v14, v14, 0x1

    .line 1810
    .line 1811
    move-object/from16 v1, v16

    .line 1812
    .line 1813
    move/from16 v4, v17

    .line 1814
    .line 1815
    goto :goto_3f

    .line 1816
    :cond_50
    move-object v1, v0

    .line 1817
    check-cast v1, Ljava/util/Collection;

    .line 1818
    .line 1819
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 1820
    .line 1821
    .line 1822
    move-result v1

    .line 1823
    const/4 v14, 0x0

    .line 1824
    :goto_41
    if-ge v14, v1, :cond_49

    .line 1825
    .line 1826
    invoke-interface {v0, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1827
    .line 1828
    .line 1829
    move-result-object v4

    .line 1830
    check-cast v4, LV/I;

    .line 1831
    .line 1832
    const/4 v6, 0x0

    .line 1833
    invoke-virtual {v4, v9, v6, v3, v7}, LV/I;->i(IIII)V

    .line 1834
    .line 1835
    .line 1836
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1837
    .line 1838
    .line 1839
    iget v4, v4, LV/I;->p:I

    .line 1840
    .line 1841
    add-int/2addr v9, v4

    .line 1842
    add-int/lit8 v14, v14, 0x1

    .line 1843
    .line 1844
    goto :goto_41

    .line 1845
    :goto_42
    float-to-int v0, v4

    .line 1846
    move-object/from16 v16, v21

    .line 1847
    .line 1848
    invoke-interface/range {v45 .. v45}, LV/o;->a()LW/N;

    .line 1849
    .line 1850
    .line 1851
    move-result-object v21

    .line 1852
    move/from16 v17, v0

    .line 1853
    .line 1854
    move-object/from16 v20, v2

    .line 1855
    .line 1856
    move/from16 v19, v7

    .line 1857
    .line 1858
    move/from16 v27, v18

    .line 1859
    .line 1860
    move/from16 v18, v3

    .line 1861
    .line 1862
    invoke-virtual/range {v16 .. v30}, LW/A;->d(IIILjava/util/ArrayList;LW/N;LI/Q0;ZZIZIILNj/G;LV0/I;)V

    .line 1863
    .line 1864
    .line 1865
    move/from16 v3, v18

    .line 1866
    .line 1867
    move/from16 v7, v19

    .line 1868
    .line 1869
    move-object/from16 v9, v20

    .line 1870
    .line 1871
    move-object/from16 v1, v22

    .line 1872
    .line 1873
    move/from16 v0, v24

    .line 1874
    .line 1875
    move/from16 v10, v25

    .line 1876
    .line 1877
    move/from16 v2, v27

    .line 1878
    .line 1879
    move/from16 v6, v28

    .line 1880
    .line 1881
    move/from16 v26, v10

    .line 1882
    .line 1883
    if-nez v0, :cond_52

    .line 1884
    .line 1885
    move-object v14, v11

    .line 1886
    invoke-virtual/range {v16 .. v16}, LW/A;->b()J

    .line 1887
    .line 1888
    .line 1889
    move-result-wide v10

    .line 1890
    move-object/from16 v27, v14

    .line 1891
    .line 1892
    const-wide/16 v14, 0x0

    .line 1893
    .line 1894
    invoke-static {v10, v11, v14, v15}, LO1/l;->b(JJ)Z

    .line 1895
    .line 1896
    .line 1897
    move-result v14

    .line 1898
    if-nez v14, :cond_53

    .line 1899
    .line 1900
    shr-long v14, v10, v34

    .line 1901
    .line 1902
    long-to-int v14, v14

    .line 1903
    invoke-static {v3, v14}, Ljava/lang/Math;->max(II)I

    .line 1904
    .line 1905
    .line 1906
    move-result v3

    .line 1907
    invoke-static {v3, v12, v13}, LO1/b;->g(IJ)I

    .line 1908
    .line 1909
    .line 1910
    move-result v3

    .line 1911
    and-long v10, v10, v35

    .line 1912
    .line 1913
    long-to-int v10, v10

    .line 1914
    invoke-static {v7, v10}, Ljava/lang/Math;->max(II)I

    .line 1915
    .line 1916
    .line 1917
    move-result v10

    .line 1918
    invoke-static {v10, v12, v13}, LO1/b;->f(IJ)I

    .line 1919
    .line 1920
    .line 1921
    move-result v10

    .line 1922
    if-eq v10, v7, :cond_51

    .line 1923
    .line 1924
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1925
    .line 1926
    .line 1927
    move-result v7

    .line 1928
    const/4 v14, 0x0

    .line 1929
    :goto_43
    if-ge v14, v7, :cond_51

    .line 1930
    .line 1931
    invoke-virtual {v9, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1932
    .line 1933
    .line 1934
    move-result-object v11

    .line 1935
    check-cast v11, LV/I;

    .line 1936
    .line 1937
    iput v10, v11, LV/I;->q:I

    .line 1938
    .line 1939
    iget v12, v11, LV/I;->g:I

    .line 1940
    .line 1941
    add-int/2addr v12, v10

    .line 1942
    iput v12, v11, LV/I;->s:I

    .line 1943
    .line 1944
    add-int/lit8 v14, v14, 0x1

    .line 1945
    .line 1946
    goto :goto_43

    .line 1947
    :cond_51
    move/from16 v24, v10

    .line 1948
    .line 1949
    :goto_44
    move/from16 v23, v3

    .line 1950
    .line 1951
    goto :goto_45

    .line 1952
    :cond_52
    move-object/from16 v27, v11

    .line 1953
    .line 1954
    :cond_53
    move/from16 v24, v7

    .line 1955
    .line 1956
    goto :goto_44

    .line 1957
    :goto_45
    invoke-interface/range {v45 .. v45}, LV/o;->c()LF/A;

    .line 1958
    .line 1959
    .line 1960
    move-result-object v20

    .line 1961
    new-instance v3, LV/F;

    .line 1962
    .line 1963
    const/4 v7, 0x0

    .line 1964
    invoke-direct {v3, v8, v7, v1}, LV/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1965
    .line 1966
    .line 1967
    move-object/from16 v1, p0

    .line 1968
    .line 1969
    iget-object v1, v1, LV/C;->h:LW/K0$a;

    .line 1970
    .line 1971
    move-object/from16 v16, v1

    .line 1972
    .line 1973
    move-object/from16 v25, v3

    .line 1974
    .line 1975
    move-object/from16 v19, v9

    .line 1976
    .line 1977
    move/from16 v22, v32

    .line 1978
    .line 1979
    move/from16 v21, v44

    .line 1980
    .line 1981
    move/from16 v18, v59

    .line 1982
    .line 1983
    move/from16 v17, v60

    .line 1984
    .line 1985
    invoke-static/range {v16 .. v25}, LE1/s;->d(LW/K0$a;IILjava/util/ArrayList;LF/i;IIIILoi/l;)Ljava/util/List;

    .line 1986
    .line 1987
    .line 1988
    move-result-object v1

    .line 1989
    move/from16 v3, v17

    .line 1990
    .line 1991
    move/from16 v9, v18

    .line 1992
    .line 1993
    move-object/from16 v8, v19

    .line 1994
    .line 1995
    move/from16 v18, v22

    .line 1996
    .line 1997
    add-int/lit8 v10, v62, -0x1

    .line 1998
    .line 1999
    if-ne v9, v10, :cond_55

    .line 2000
    .line 2001
    if-le v6, v5, :cond_54

    .line 2002
    .line 2003
    goto :goto_46

    .line 2004
    :cond_54
    move v14, v7

    .line 2005
    goto :goto_47

    .line 2006
    :cond_55
    :goto_46
    move/from16 v14, v31

    .line 2007
    .line 2008
    :goto_47
    new-instance v5, LV/G;

    .line 2009
    .line 2010
    move-object/from16 v6, v50

    .line 2011
    .line 2012
    iget-object v10, v6, LV/Z;->r:Lz0/t0;

    .line 2013
    .line 2014
    invoke-direct {v5, v10, v8, v1, v0}, LV/G;-><init>(Lz0/t0;Ljava/util/ArrayList;Ljava/util/List;Z)V

    .line 2015
    .line 2016
    .line 2017
    add-int v0, v23, v47

    .line 2018
    .line 2019
    move-wide/from16 v10, p2

    .line 2020
    .line 2021
    invoke-static {v0, v10, v11}, LO1/b;->g(IJ)I

    .line 2022
    .line 2023
    .line 2024
    move-result v0

    .line 2025
    add-int v12, v24, v46

    .line 2026
    .line 2027
    invoke-static {v12, v10, v11}, LO1/b;->f(IJ)I

    .line 2028
    .line 2029
    .line 2030
    move-result v10

    .line 2031
    move-object/from16 v11, v51

    .line 2032
    .line 2033
    move-object/from16 v12, v54

    .line 2034
    .line 2035
    invoke-interface {v11, v0, v10, v12, v5}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 2036
    .line 2037
    .line 2038
    move-result-object v5

    .line 2039
    invoke-static {v3, v9, v8, v1}, LW/Z;->a(IILjava/util/ArrayList;Ljava/util/List;)Ljava/util/List;

    .line 2040
    .line 2041
    .line 2042
    move-result-object v13

    .line 2043
    sget-object v17, LO/D0;->Vertical:LO/D0;

    .line 2044
    .line 2045
    new-instance v0, LV/H;

    .line 2046
    .line 2047
    move-object/from16 v9, p1

    .line 2048
    .line 2049
    move-object/from16 v63, v6

    .line 2050
    .line 2051
    move-object/from16 v45, v11

    .line 2052
    .line 2053
    move v3, v14

    .line 2054
    move/from16 v10, v26

    .line 2055
    .line 2056
    move-object/from16 v1, v27

    .line 2057
    .line 2058
    move-object/from16 v8, v29

    .line 2059
    .line 2060
    move-object/from16 v12, v33

    .line 2061
    .line 2062
    move/from16 v15, v48

    .line 2063
    .line 2064
    move-object/from16 v11, v49

    .line 2065
    .line 2066
    move/from16 v19, v52

    .line 2067
    .line 2068
    move/from16 v14, v53

    .line 2069
    .line 2070
    move/from16 v7, v55

    .line 2071
    .line 2072
    move/from16 v6, v56

    .line 2073
    .line 2074
    move/from16 v16, v62

    .line 2075
    .line 2076
    invoke-direct/range {v0 .. v19}, LV/H;-><init>(LV/J;IZFLm1/b0;FZLNj/G;LO1/c;ILoi/l;Loi/l;Ljava/util/List;IIILO/D0;II)V

    .line 2077
    .line 2078
    .line 2079
    :goto_48
    invoke-interface/range {v45 .. v45}, Lm1/v;->k0()Z

    .line 2080
    .line 2081
    .line 2082
    move-result v1

    .line 2083
    move-object/from16 v6, v63

    .line 2084
    .line 2085
    const/4 v7, 0x0

    .line 2086
    invoke-virtual {v6, v0, v1, v7}, LV/Z;->f(LV/H;ZZ)V

    .line 2087
    .line 2088
    .line 2089
    iget-object v1, v6, LV/Z;->a:LV/a;

    .line 2090
    .line 2091
    return-object v0

    .line 2092
    :goto_49
    invoke-static {v7, v9, v4}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 2093
    .line 2094
    .line 2095
    throw v0

    .line 2096
    :cond_56
    const-string v0, "null verticalArrangement when isVertical == true"

    .line 2097
    .line 2098
    invoke-static {v0}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 2099
    .line 2100
    .line 2101
    new-instance v0, Lai/h;

    .line 2102
    .line 2103
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 2104
    .line 2105
    .line 2106
    throw v0
.end method
