.class public final LU/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/V;


# instance fields
.field public final synthetic a:LU/L;

.field public final synthetic b:Z

.field public final synthetic c:LS/T0;

.field public final synthetic d:Lvi/m;

.field public final synthetic e:LS/e$m;

.field public final synthetic f:LS/e$e;

.field public final synthetic g:LNj/G;

.field public final synthetic h:LV0/I;

.field public final synthetic i:LW/K0$a;

.field public final synthetic j:LO0/e$a;

.field public final synthetic k:LO0/e$b;


# direct methods
.method public constructor <init>(LU/L;ZLS/T0;Lvi/m;LS/e$m;LS/e$e;LNj/G;LV0/I;LW/K0$a;LO0/e$a;LO0/e$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU/u;->a:LU/L;

    .line 5
    .line 6
    iput-boolean p2, p0, LU/u;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LU/u;->c:LS/T0;

    .line 9
    .line 10
    iput-object p4, p0, LU/u;->d:Lvi/m;

    .line 11
    .line 12
    iput-object p5, p0, LU/u;->e:LS/e$m;

    .line 13
    .line 14
    iput-object p6, p0, LU/u;->f:LS/e$e;

    .line 15
    .line 16
    iput-object p7, p0, LU/u;->g:LNj/G;

    .line 17
    .line 18
    iput-object p8, p0, LU/u;->h:LV0/I;

    .line 19
    .line 20
    iput-object p9, p0, LU/u;->i:LW/K0$a;

    .line 21
    .line 22
    iput-object p10, p0, LU/u;->j:LO0/e$a;

    .line 23
    .line 24
    iput-object p11, p0, LU/u;->k:LO0/e$b;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final a(LW/X;J)Lm1/b0;
    .locals 58

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    move-wide/from16 v1, p2

    .line 6
    .line 7
    iget-object v5, v0, LU/u;->a:LU/L;

    .line 8
    .line 9
    iget-object v6, v5, LU/L;->s:Lz0/t0;

    .line 10
    .line 11
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    iget-boolean v6, v5, LU/L;->b:Z

    .line 15
    .line 16
    iget-object v7, v9, LW/X;->b:Lm1/N0;

    .line 17
    .line 18
    if-nez v6, :cond_1

    .line 19
    .line 20
    invoke-interface {v7}, Lm1/v;->k0()Z

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    if-eqz v6, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/16 v18, 0x0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/16 v18, 0x1

    .line 31
    .line 32
    :goto_1
    iget-boolean v6, v0, LU/u;->b:Z

    .line 33
    .line 34
    if-eqz v6, :cond_2

    .line 35
    .line 36
    sget-object v8, LO/D0;->Vertical:LO/D0;

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    sget-object v8, LO/D0;->Horizontal:LO/D0;

    .line 40
    .line 41
    :goto_2
    invoke-static {v1, v2, v8}, Ls7/x;->c(JLO/D0;)V

    .line 42
    .line 43
    .line 44
    iget-object v8, v0, LU/u;->c:LS/T0;

    .line 45
    .line 46
    if-eqz v6, :cond_3

    .line 47
    .line 48
    invoke-interface {v7}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 49
    .line 50
    .line 51
    move-result-object v10

    .line 52
    invoke-virtual {v8, v10}, LS/T0;->c(LO1/n;)F

    .line 53
    .line 54
    .line 55
    move-result v10

    .line 56
    invoke-interface {v7, v10}, LO1/c;->x0(F)I

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    goto :goto_3

    .line 61
    :cond_3
    invoke-interface {v7}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    invoke-static {v8, v10}, LS/O0;->d(LS/R0;LO1/n;)F

    .line 66
    .line 67
    .line 68
    move-result v10

    .line 69
    invoke-interface {v7, v10}, LO1/c;->x0(F)I

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    :goto_3
    if-eqz v6, :cond_4

    .line 74
    .line 75
    invoke-interface {v7}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 76
    .line 77
    .line 78
    move-result-object v11

    .line 79
    invoke-virtual {v8, v11}, LS/T0;->b(LO1/n;)F

    .line 80
    .line 81
    .line 82
    move-result v11

    .line 83
    invoke-interface {v7, v11}, LO1/c;->x0(F)I

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    goto :goto_4

    .line 88
    :cond_4
    invoke-interface {v7}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    invoke-static {v8, v11}, LS/O0;->c(LS/R0;LO1/n;)F

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    invoke-interface {v7, v11}, LO1/c;->x0(F)I

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    :goto_4
    iget v12, v8, LS/T0;->c:F

    .line 101
    .line 102
    invoke-interface {v7, v12}, LO1/c;->x0(F)I

    .line 103
    .line 104
    .line 105
    move-result v12

    .line 106
    iget v8, v8, LS/T0;->e:F

    .line 107
    .line 108
    invoke-interface {v7, v8}, LO1/c;->x0(F)I

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    add-int/2addr v8, v12

    .line 113
    add-int v13, v10, v11

    .line 114
    .line 115
    if-eqz v6, :cond_5

    .line 116
    .line 117
    move v14, v8

    .line 118
    goto :goto_5

    .line 119
    :cond_5
    move v14, v13

    .line 120
    :goto_5
    if-eqz v6, :cond_6

    .line 121
    .line 122
    move/from16 v24, v12

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_6
    if-nez v6, :cond_7

    .line 126
    .line 127
    move/from16 v24, v10

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_7
    move/from16 v24, v11

    .line 131
    .line 132
    :goto_6
    sub-int v17, v14, v24

    .line 133
    .line 134
    neg-int v11, v13

    .line 135
    neg-int v14, v8

    .line 136
    invoke-static {v11, v14, v1, v2}, LO1/b;->i(IIJ)J

    .line 137
    .line 138
    .line 139
    move-result-wide v14

    .line 140
    iget-object v11, v0, LU/u;->d:Lvi/m;

    .line 141
    .line 142
    invoke-interface {v11}, Loi/a;->invoke()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v11

    .line 146
    check-cast v11, LU/m;

    .line 147
    .line 148
    invoke-interface {v11}, LU/m;->e()LU/e;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-static {v14, v15}, LO1/a;->h(J)I

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    invoke-static {v14, v15}, LO1/a;->g(J)I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    iget-object v2, v3, LU/e;->a:Lz0/A0;

    .line 161
    .line 162
    invoke-virtual {v2, v4}, Lz0/q1;->f(I)V

    .line 163
    .line 164
    .line 165
    iget-object v2, v3, LU/e;->b:Lz0/A0;

    .line 166
    .line 167
    invoke-virtual {v2, v1}, Lz0/q1;->f(I)V

    .line 168
    .line 169
    .line 170
    iget-object v1, v0, LU/u;->f:LS/e$e;

    .line 171
    .line 172
    const-string v20, "null verticalArrangement when isVertical == true"

    .line 173
    .line 174
    iget-object v2, v0, LU/u;->e:LS/e$m;

    .line 175
    .line 176
    if-eqz v6, :cond_9

    .line 177
    .line 178
    if-eqz v2, :cond_8

    .line 179
    .line 180
    invoke-interface {v2}, LS/e$m;->a()F

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    goto :goto_7

    .line 185
    :cond_8
    invoke-static/range {v20 .. v20}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 186
    .line 187
    .line 188
    new-instance v0, Lai/h;

    .line 189
    .line 190
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 191
    .line 192
    .line 193
    throw v0

    .line 194
    :cond_9
    if-eqz v1, :cond_5f

    .line 195
    .line 196
    invoke-interface {v1}, LS/e$e;->a()F

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    :goto_7
    invoke-interface {v7, v3}, LO1/c;->x0(F)I

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    move-object v4, v7

    .line 205
    invoke-interface {v11}, LW/L;->getItemCount()I

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    if-eqz v6, :cond_a

    .line 210
    .line 211
    invoke-static/range {p2 .. p3}, LO1/a;->g(J)I

    .line 212
    .line 213
    .line 214
    move-result v6

    .line 215
    sub-int/2addr v6, v8

    .line 216
    :goto_8
    move-object/from16 v21, v1

    .line 217
    .line 218
    move-object/from16 v22, v2

    .line 219
    .line 220
    goto :goto_9

    .line 221
    :cond_a
    invoke-static/range {p2 .. p3}, LO1/a;->h(J)I

    .line 222
    .line 223
    .line 224
    move-result v6

    .line 225
    sub-int/2addr v6, v13

    .line 226
    goto :goto_8

    .line 227
    :goto_9
    int-to-long v1, v10

    .line 228
    const/16 v23, 0x20

    .line 229
    .line 230
    shl-long v1, v1, v23

    .line 231
    .line 232
    move-wide/from16 v25, v1

    .line 233
    .line 234
    int-to-long v1, v12

    .line 235
    const-wide v27, 0xffffffffL

    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    and-long v1, v1, v27

    .line 241
    .line 242
    or-long v1, v25, v1

    .line 243
    .line 244
    move v12, v8

    .line 245
    move v10, v13

    .line 246
    move v8, v3

    .line 247
    move-wide/from16 v56, v14

    .line 248
    .line 249
    move-wide v13, v1

    .line 250
    move-wide/from16 v2, v56

    .line 251
    .line 252
    new-instance v1, LU/t;

    .line 253
    .line 254
    move-object v15, v4

    .line 255
    iget-boolean v4, v0, LU/u;->b:Z

    .line 256
    .line 257
    iget-object v9, v0, LU/u;->j:LO0/e$a;

    .line 258
    .line 259
    move/from16 v25, v10

    .line 260
    .line 261
    iget-object v10, v0, LU/u;->k:LO0/e$b;

    .line 262
    .line 263
    move-object/from16 v26, v15

    .line 264
    .line 265
    iget-object v15, v0, LU/u;->a:LU/L;

    .line 266
    .line 267
    move-object/from16 v31, v5

    .line 268
    .line 269
    move/from16 v36, v6

    .line 270
    .line 271
    move-object v5, v11

    .line 272
    move/from16 v33, v12

    .line 273
    .line 274
    move/from16 v12, v17

    .line 275
    .line 276
    move-object/from16 v35, v22

    .line 277
    .line 278
    move/from16 v11, v24

    .line 279
    .line 280
    move/from16 v34, v25

    .line 281
    .line 282
    move-object/from16 v32, v26

    .line 283
    .line 284
    move-object/from16 v6, p1

    .line 285
    .line 286
    invoke-direct/range {v1 .. v15}, LU/t;-><init>(JZLU/m;LW/X;IILO0/e$a;LO0/e$b;IIJLU/L;)V

    .line 287
    .line 288
    .line 289
    move-object v14, v1

    .line 290
    move-wide v1, v2

    .line 291
    move v3, v8

    .line 292
    move/from16 v25, v12

    .line 293
    .line 294
    move v8, v7

    .line 295
    move v7, v11

    .line 296
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 297
    .line 298
    .line 299
    move-result-object v4

    .line 300
    const/16 v37, 0x0

    .line 301
    .line 302
    if-eqz v4, :cond_b

    .line 303
    .line 304
    invoke-virtual {v4}, LM0/g;->e()Loi/l;

    .line 305
    .line 306
    .line 307
    move-result-object v6

    .line 308
    goto :goto_a

    .line 309
    :cond_b
    move-object/from16 v6, v37

    .line 310
    .line 311
    :goto_a
    invoke-static {v4}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 312
    .line 313
    .line 314
    move-result-object v9

    .line 315
    :try_start_0
    invoke-virtual/range {v31 .. v31}, LU/L;->h()I

    .line 316
    .line 317
    .line 318
    move-result v10

    .line 319
    move-object/from16 v11, v31

    .line 320
    .line 321
    iget-object v12, v11, LU/L;->e:LU/F;

    .line 322
    .line 323
    iget-object v13, v12, LU/F;->d:Ljava/lang/Object;

    .line 324
    .line 325
    invoke-static {v10, v5, v13}, LG/b;->j(ILW/L;Ljava/lang/Object;)I

    .line 326
    .line 327
    .line 328
    move-result v13

    .line 329
    if-eq v10, v13, :cond_c

    .line 330
    .line 331
    iget-object v15, v12, LU/F;->a:Lz0/A0;

    .line 332
    .line 333
    invoke-virtual {v15, v13}, Lz0/q1;->f(I)V

    .line 334
    .line 335
    .line 336
    iget-object v12, v12, LU/F;->e:LW/a0;

    .line 337
    .line 338
    invoke-virtual {v12, v10}, LW/a0;->d(I)V

    .line 339
    .line 340
    .line 341
    :cond_c
    invoke-virtual {v11}, LU/L;->i()I

    .line 342
    .line 343
    .line 344
    move-result v10

    .line 345
    sget-object v12, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 346
    .line 347
    invoke-static {v4, v9, v6}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 348
    .line 349
    .line 350
    iget-object v4, v11, LU/L;->r:LW/e0;

    .line 351
    .line 352
    iget-object v6, v11, LU/L;->o:LW/k;

    .line 353
    .line 354
    invoke-static {v5, v4, v6}, LW/q;->a(LW/L;LW/e0;LW/k;)Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    invoke-interface/range {v32 .. v32}, Lm1/v;->k0()Z

    .line 359
    .line 360
    .line 361
    move-result v5

    .line 362
    if-nez v5, :cond_e

    .line 363
    .line 364
    if-nez v18, :cond_d

    .line 365
    .line 366
    goto :goto_b

    .line 367
    :cond_d
    iget-object v5, v11, LU/L;->w:LW/h0;

    .line 368
    .line 369
    iget-object v5, v5, LW/h0;->b:LI/n;

    .line 370
    .line 371
    iget-object v5, v5, LI/n;->b:Lz0/C0;

    .line 372
    .line 373
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v5

    .line 377
    check-cast v5, Ljava/lang/Number;

    .line 378
    .line 379
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 380
    .line 381
    .line 382
    move-result v5

    .line 383
    goto :goto_c

    .line 384
    :cond_e
    :goto_b
    iget v5, v11, LU/L;->h:F

    .line 385
    .line 386
    :goto_c
    invoke-interface/range {v32 .. v32}, Lm1/v;->k0()Z

    .line 387
    .line 388
    .line 389
    move-result v16

    .line 390
    if-ltz v7, :cond_f

    .line 391
    .line 392
    goto :goto_d

    .line 393
    :cond_f
    const-string v6, "invalid beforeContentPadding"

    .line 394
    .line 395
    invoke-static {v6}, LR/d;->a(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    :goto_d
    if-ltz v25, :cond_10

    .line 399
    .line 400
    goto :goto_e

    .line 401
    :cond_10
    const-string v6, "invalid afterContentPadding"

    .line 402
    .line 403
    invoke-static {v6}, LR/d;->a(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    :goto_e
    sget-object v6, Lbi/x;->a:Lbi/x;

    .line 407
    .line 408
    sget-object v9, Lbi/y;->a:Lbi/y;

    .line 409
    .line 410
    move v15, v8

    .line 411
    iget-object v8, v11, LU/L;->n:LW/A;

    .line 412
    .line 413
    iget-object v12, v14, LU/B;->b:LU/m;

    .line 414
    .line 415
    move-object/from16 v17, v8

    .line 416
    .line 417
    move v8, v15

    .line 418
    iget-boolean v15, v0, LU/u;->b:Z

    .line 419
    .line 420
    move/from16 v24, v3

    .line 421
    .line 422
    iget-object v3, v0, LU/u;->g:LNj/G;

    .line 423
    .line 424
    move-object/from16 v19, v3

    .line 425
    .line 426
    iget-object v3, v0, LU/u;->h:LV0/I;

    .line 427
    .line 428
    move-object/from16 v26, v9

    .line 429
    .line 430
    move/from16 v22, v10

    .line 431
    .line 432
    const-wide/16 v9, 0x0

    .line 433
    .line 434
    if-gtz v8, :cond_13

    .line 435
    .line 436
    move-wide/from16 v38, v9

    .line 437
    .line 438
    invoke-static {v1, v2}, LO1/a;->j(J)I

    .line 439
    .line 440
    .line 441
    move-result v10

    .line 442
    move-object/from16 v31, v11

    .line 443
    .line 444
    invoke-static {v1, v2}, LO1/a;->i(J)I

    .line 445
    .line 446
    .line 447
    move-result v11

    .line 448
    move-object v9, v12

    .line 449
    new-instance v12, Ljava/util/ArrayList;

    .line 450
    .line 451
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 452
    .line 453
    .line 454
    invoke-interface {v9}, LU/m;->a()LW/N;

    .line 455
    .line 456
    .line 457
    move-result-object v13

    .line 458
    move-object/from16 v21, v19

    .line 459
    .line 460
    const/16 v19, 0x0

    .line 461
    .line 462
    const/16 v20, 0x0

    .line 463
    .line 464
    const/4 v9, 0x0

    .line 465
    move-object/from16 v8, v17

    .line 466
    .line 467
    const/16 v17, 0x1

    .line 468
    .line 469
    move-object/from16 v22, v3

    .line 470
    .line 471
    move-object/from16 v3, v26

    .line 472
    .line 473
    move-wide/from16 v4, v38

    .line 474
    .line 475
    invoke-virtual/range {v8 .. v22}, LW/A;->d(IIILjava/util/ArrayList;LW/N;LI/Q0;ZZIZIILNj/G;LV0/I;)V

    .line 476
    .line 477
    .line 478
    move-object/from16 v17, v8

    .line 479
    .line 480
    if-nez v16, :cond_11

    .line 481
    .line 482
    invoke-virtual/range {v17 .. v17}, LW/A;->b()J

    .line 483
    .line 484
    .line 485
    move-result-wide v8

    .line 486
    invoke-static {v8, v9, v4, v5}, LO1/l;->b(JJ)Z

    .line 487
    .line 488
    .line 489
    move-result v0

    .line 490
    if-nez v0, :cond_11

    .line 491
    .line 492
    shr-long v4, v8, v23

    .line 493
    .line 494
    long-to-int v0, v4

    .line 495
    invoke-static {v0, v1, v2}, LO1/b;->g(IJ)I

    .line 496
    .line 497
    .line 498
    move-result v10

    .line 499
    and-long v4, v8, v27

    .line 500
    .line 501
    long-to-int v0, v4

    .line 502
    invoke-static {v0, v1, v2}, LO1/b;->f(IJ)I

    .line 503
    .line 504
    .line 505
    move-result v11

    .line 506
    :cond_11
    new-instance v0, LU/x;

    .line 507
    .line 508
    const/4 v1, 0x0

    .line 509
    invoke-direct {v0, v1}, LU/x;-><init>(I)V

    .line 510
    .line 511
    .line 512
    add-int v10, v10, v34

    .line 513
    .line 514
    move-wide/from16 v4, p2

    .line 515
    .line 516
    invoke-static {v10, v4, v5}, LO1/b;->g(IJ)I

    .line 517
    .line 518
    .line 519
    move-result v2

    .line 520
    add-int v11, v11, v33

    .line 521
    .line 522
    invoke-static {v11, v4, v5}, LO1/b;->f(IJ)I

    .line 523
    .line 524
    .line 525
    move-result v4

    .line 526
    move-object/from16 v5, v32

    .line 527
    .line 528
    invoke-interface {v5, v2, v4, v3, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    neg-int v13, v7

    .line 533
    move/from16 v10, v36

    .line 534
    .line 535
    add-int v2, v10, v25

    .line 536
    .line 537
    if-eqz v15, :cond_12

    .line 538
    .line 539
    sget-object v3, LO/D0;->Vertical:LO/D0;

    .line 540
    .line 541
    :goto_f
    move-object/from16 v16, v3

    .line 542
    .line 543
    move-object v15, v5

    .line 544
    move-object v5, v0

    .line 545
    goto :goto_10

    .line 546
    :cond_12
    sget-object v3, LO/D0;->Horizontal:LO/D0;

    .line 547
    .line 548
    goto :goto_f

    .line 549
    :goto_10
    new-instance v0, LU/z;

    .line 550
    .line 551
    move-object v12, v6

    .line 552
    const/4 v6, 0x0

    .line 553
    move-object/from16 v32, v15

    .line 554
    .line 555
    const/4 v15, 0x0

    .line 556
    move/from16 v29, v1

    .line 557
    .line 558
    const/4 v1, 0x0

    .line 559
    move v3, v2

    .line 560
    const/4 v2, 0x0

    .line 561
    move v4, v3

    .line 562
    const/4 v3, 0x0

    .line 563
    move v7, v4

    .line 564
    const/4 v4, 0x0

    .line 565
    move v8, v7

    .line 566
    const/4 v7, 0x0

    .line 567
    iget-wide v10, v14, LU/B;->d:J

    .line 568
    .line 569
    move-object/from16 v9, p1

    .line 570
    .line 571
    move v14, v8

    .line 572
    move-object/from16 v8, v21

    .line 573
    .line 574
    move/from16 v18, v24

    .line 575
    .line 576
    move/from16 v17, v25

    .line 577
    .line 578
    move-object/from16 v40, v31

    .line 579
    .line 580
    move-object/from16 v41, v32

    .line 581
    .line 582
    invoke-direct/range {v0 .. v18}, LU/z;-><init>(LU/A;IZFLm1/b0;FZLNj/G;LO1/c;JLjava/util/List;IIILO/D0;II)V

    .line 583
    .line 584
    .line 585
    move-object/from16 v55, v40

    .line 586
    .line 587
    goto/16 :goto_45

    .line 588
    .line 589
    :cond_13
    move-object/from16 v40, v11

    .line 590
    .line 591
    move-object v9, v12

    .line 592
    move/from16 v11, v22

    .line 593
    .line 594
    move/from16 v29, v24

    .line 595
    .line 596
    move-object/from16 v41, v32

    .line 597
    .line 598
    move/from16 v10, v36

    .line 599
    .line 600
    move-object/from16 v22, v3

    .line 601
    .line 602
    move-object v12, v6

    .line 603
    move-object/from16 v3, v26

    .line 604
    .line 605
    move-object/from16 v6, p1

    .line 606
    .line 607
    const/4 v0, 0x1

    .line 608
    if-lt v13, v8, :cond_14

    .line 609
    .line 610
    add-int/lit8 v13, v8, -0x1

    .line 611
    .line 612
    const/4 v11, 0x0

    .line 613
    :cond_14
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 614
    .line 615
    .line 616
    move-result v24

    .line 617
    sub-int v11, v11, v24

    .line 618
    .line 619
    if-nez v13, :cond_15

    .line 620
    .line 621
    if-gez v11, :cond_15

    .line 622
    .line 623
    add-int v24, v24, v11

    .line 624
    .line 625
    const/4 v11, 0x0

    .line 626
    :cond_15
    move/from16 v30, v0

    .line 627
    .line 628
    new-instance v0, Lbi/l;

    .line 629
    .line 630
    invoke-direct {v0}, Lbi/l;-><init>()V

    .line 631
    .line 632
    .line 633
    move-object/from16 v26, v9

    .line 634
    .line 635
    neg-int v9, v7

    .line 636
    if-gez v29, :cond_16

    .line 637
    .line 638
    move/from16 v31, v29

    .line 639
    .line 640
    :goto_11
    move-object/from16 v32, v3

    .line 641
    .line 642
    goto :goto_12

    .line 643
    :cond_16
    const/16 v31, 0x0

    .line 644
    .line 645
    goto :goto_11

    .line 646
    :goto_12
    add-int v3, v9, v31

    .line 647
    .line 648
    add-int/2addr v11, v3

    .line 649
    move/from16 v31, v13

    .line 650
    .line 651
    move v13, v11

    .line 652
    const/4 v11, 0x0

    .line 653
    :goto_13
    if-gez v13, :cond_17

    .line 654
    .line 655
    if-lez v31, :cond_17

    .line 656
    .line 657
    move/from16 v36, v5

    .line 658
    .line 659
    add-int/lit8 v5, v31, -0x1

    .line 660
    .line 661
    move/from16 v38, v9

    .line 662
    .line 663
    invoke-static {v14, v5}, LU/B;->F(LU/t;I)LU/A;

    .line 664
    .line 665
    .line 666
    move-result-object v9

    .line 667
    move-object/from16 v39, v12

    .line 668
    .line 669
    const/4 v12, 0x0

    .line 670
    invoke-virtual {v0, v12, v9}, Lbi/l;->add(ILjava/lang/Object;)V

    .line 671
    .line 672
    .line 673
    iget v12, v9, LU/A;->s:I

    .line 674
    .line 675
    invoke-static {v11, v12}, Ljava/lang/Math;->max(II)I

    .line 676
    .line 677
    .line 678
    move-result v11

    .line 679
    iget v9, v9, LU/A;->r:I

    .line 680
    .line 681
    add-int/2addr v13, v9

    .line 682
    move/from16 v31, v5

    .line 683
    .line 684
    move/from16 v5, v36

    .line 685
    .line 686
    move/from16 v9, v38

    .line 687
    .line 688
    move-object/from16 v12, v39

    .line 689
    .line 690
    goto :goto_13

    .line 691
    :cond_17
    move/from16 v36, v5

    .line 692
    .line 693
    move/from16 v38, v9

    .line 694
    .line 695
    move-object/from16 v39, v12

    .line 696
    .line 697
    if-ge v13, v3, :cond_18

    .line 698
    .line 699
    sub-int v5, v3, v13

    .line 700
    .line 701
    sub-int v24, v24, v5

    .line 702
    .line 703
    move v13, v3

    .line 704
    :cond_18
    move/from16 v5, v24

    .line 705
    .line 706
    sub-int/2addr v13, v3

    .line 707
    add-int v43, v10, v25

    .line 708
    .line 709
    if-gez v43, :cond_19

    .line 710
    .line 711
    const/4 v9, 0x0

    .line 712
    goto :goto_14

    .line 713
    :cond_19
    move/from16 v9, v43

    .line 714
    .line 715
    :goto_14
    neg-int v12, v13

    .line 716
    move/from16 v44, v11

    .line 717
    .line 718
    move v11, v12

    .line 719
    move/from16 v46, v13

    .line 720
    .line 721
    move/from16 v45, v31

    .line 722
    .line 723
    const/4 v12, 0x0

    .line 724
    const/16 v24, 0x0

    .line 725
    .line 726
    :goto_15
    iget v13, v0, Lbi/l;->c:I

    .line 727
    .line 728
    if-ge v12, v13, :cond_1b

    .line 729
    .line 730
    if-lt v11, v9, :cond_1a

    .line 731
    .line 732
    invoke-virtual {v0, v12}, Lbi/l;->e(I)Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    sget-object v13, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 736
    .line 737
    move/from16 v24, v30

    .line 738
    .line 739
    goto :goto_15

    .line 740
    :cond_1a
    add-int/lit8 v45, v45, 0x1

    .line 741
    .line 742
    invoke-virtual {v0, v12}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v13

    .line 746
    check-cast v13, LU/A;

    .line 747
    .line 748
    iget v13, v13, LU/A;->r:I

    .line 749
    .line 750
    add-int/2addr v11, v13

    .line 751
    add-int/lit8 v12, v12, 0x1

    .line 752
    .line 753
    goto :goto_15

    .line 754
    :cond_1b
    move/from16 v12, v31

    .line 755
    .line 756
    move/from16 v31, v24

    .line 757
    .line 758
    move/from16 v24, v12

    .line 759
    .line 760
    move/from16 v12, v44

    .line 761
    .line 762
    move/from16 v13, v45

    .line 763
    .line 764
    :goto_16
    if-ge v13, v8, :cond_1d

    .line 765
    .line 766
    if-lt v11, v9, :cond_1c

    .line 767
    .line 768
    if-lez v11, :cond_1c

    .line 769
    .line 770
    invoke-virtual {v0}, Lbi/l;->isEmpty()Z

    .line 771
    .line 772
    .line 773
    move-result v44

    .line 774
    if-eqz v44, :cond_1d

    .line 775
    .line 776
    :cond_1c
    move/from16 v44, v8

    .line 777
    .line 778
    goto :goto_17

    .line 779
    :cond_1d
    move/from16 v44, v8

    .line 780
    .line 781
    goto :goto_19

    .line 782
    :goto_17
    invoke-static {v14, v13}, LU/B;->F(LU/t;I)LU/A;

    .line 783
    .line 784
    .line 785
    move-result-object v8

    .line 786
    move/from16 v45, v9

    .line 787
    .line 788
    iget v9, v8, LU/A;->r:I

    .line 789
    .line 790
    add-int/2addr v11, v9

    .line 791
    move/from16 v47, v3

    .line 792
    .line 793
    if-gt v11, v3, :cond_1e

    .line 794
    .line 795
    add-int/lit8 v3, v44, -0x1

    .line 796
    .line 797
    if-eq v13, v3, :cond_1e

    .line 798
    .line 799
    add-int/lit8 v3, v13, 0x1

    .line 800
    .line 801
    sub-int v46, v46, v9

    .line 802
    .line 803
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 804
    .line 805
    move/from16 v24, v3

    .line 806
    .line 807
    move/from16 v31, v30

    .line 808
    .line 809
    goto :goto_18

    .line 810
    :cond_1e
    iget v3, v8, LU/A;->s:I

    .line 811
    .line 812
    invoke-static {v12, v3}, Ljava/lang/Math;->max(II)I

    .line 813
    .line 814
    .line 815
    move-result v3

    .line 816
    invoke-virtual {v0, v8}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 817
    .line 818
    .line 819
    move v12, v3

    .line 820
    :goto_18
    add-int/lit8 v13, v13, 0x1

    .line 821
    .line 822
    move/from16 v8, v44

    .line 823
    .line 824
    move/from16 v9, v45

    .line 825
    .line 826
    move/from16 v3, v47

    .line 827
    .line 828
    goto :goto_16

    .line 829
    :goto_19
    if-ge v11, v10, :cond_21

    .line 830
    .line 831
    sub-int v3, v10, v11

    .line 832
    .line 833
    sub-int v46, v46, v3

    .line 834
    .line 835
    add-int/2addr v11, v3

    .line 836
    move/from16 v8, v46

    .line 837
    .line 838
    :goto_1a
    if-ge v8, v7, :cond_1f

    .line 839
    .line 840
    if-lez v24, :cond_1f

    .line 841
    .line 842
    add-int/lit8 v9, v24, -0x1

    .line 843
    .line 844
    move/from16 v45, v3

    .line 845
    .line 846
    invoke-static {v14, v9}, LU/B;->F(LU/t;I)LU/A;

    .line 847
    .line 848
    .line 849
    move-result-object v3

    .line 850
    move/from16 v47, v7

    .line 851
    .line 852
    const/4 v7, 0x0

    .line 853
    invoke-virtual {v0, v7, v3}, Lbi/l;->add(ILjava/lang/Object;)V

    .line 854
    .line 855
    .line 856
    iget v7, v3, LU/A;->s:I

    .line 857
    .line 858
    invoke-static {v12, v7}, Ljava/lang/Math;->max(II)I

    .line 859
    .line 860
    .line 861
    move-result v12

    .line 862
    iget v3, v3, LU/A;->r:I

    .line 863
    .line 864
    add-int/2addr v8, v3

    .line 865
    move/from16 v24, v9

    .line 866
    .line 867
    move/from16 v3, v45

    .line 868
    .line 869
    move/from16 v7, v47

    .line 870
    .line 871
    goto :goto_1a

    .line 872
    :cond_1f
    move/from16 v45, v3

    .line 873
    .line 874
    move/from16 v47, v7

    .line 875
    .line 876
    add-int v3, v5, v45

    .line 877
    .line 878
    if-gez v8, :cond_20

    .line 879
    .line 880
    add-int/2addr v3, v8

    .line 881
    add-int/2addr v11, v8

    .line 882
    move/from16 v7, v24

    .line 883
    .line 884
    const/4 v8, 0x0

    .line 885
    goto :goto_1b

    .line 886
    :cond_20
    move/from16 v7, v24

    .line 887
    .line 888
    goto :goto_1b

    .line 889
    :cond_21
    move/from16 v47, v7

    .line 890
    .line 891
    move v3, v5

    .line 892
    move/from16 v7, v24

    .line 893
    .line 894
    move/from16 v8, v46

    .line 895
    .line 896
    :goto_1b
    invoke-static/range {v36 .. v36}, Ljava/lang/Math;->round(F)I

    .line 897
    .line 898
    .line 899
    move-result v9

    .line 900
    invoke-static {v9}, Ljava/lang/Integer;->signum(I)I

    .line 901
    .line 902
    .line 903
    move-result v9

    .line 904
    move/from16 v24, v12

    .line 905
    .line 906
    invoke-static {v3}, Ljava/lang/Integer;->signum(I)I

    .line 907
    .line 908
    .line 909
    move-result v12

    .line 910
    if-ne v9, v12, :cond_22

    .line 911
    .line 912
    invoke-static/range {v36 .. v36}, Ljava/lang/Math;->round(F)I

    .line 913
    .line 914
    .line 915
    move-result v9

    .line 916
    invoke-static {v9}, Ljava/lang/Math;->abs(I)I

    .line 917
    .line 918
    .line 919
    move-result v9

    .line 920
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    .line 921
    .line 922
    .line 923
    move-result v12

    .line 924
    if-lt v9, v12, :cond_22

    .line 925
    .line 926
    int-to-float v9, v3

    .line 927
    goto :goto_1c

    .line 928
    :cond_22
    move/from16 v9, v36

    .line 929
    .line 930
    :goto_1c
    sub-float v12, v36, v9

    .line 931
    .line 932
    const/16 v36, 0x0

    .line 933
    .line 934
    if-eqz v16, :cond_23

    .line 935
    .line 936
    if-le v3, v5, :cond_23

    .line 937
    .line 938
    cmpg-float v45, v12, v36

    .line 939
    .line 940
    if-gtz v45, :cond_23

    .line 941
    .line 942
    sub-int/2addr v3, v5

    .line 943
    int-to-float v3, v3

    .line 944
    add-float v36, v3, v12

    .line 945
    .line 946
    :cond_23
    if-ltz v8, :cond_24

    .line 947
    .line 948
    goto :goto_1d

    .line 949
    :cond_24
    const-string v3, "negative currentFirstItemScrollOffset"

    .line 950
    .line 951
    invoke-static {v3}, LR/d;->a(Ljava/lang/String;)V

    .line 952
    .line 953
    .line 954
    :goto_1d
    neg-int v3, v8

    .line 955
    invoke-virtual {v0}, Lbi/l;->first()Ljava/lang/Object;

    .line 956
    .line 957
    .line 958
    move-result-object v5

    .line 959
    check-cast v5, LU/A;

    .line 960
    .line 961
    if-gtz v47, :cond_26

    .line 962
    .line 963
    if-gez v29, :cond_25

    .line 964
    .line 965
    goto :goto_1f

    .line 966
    :cond_25
    move/from16 v45, v3

    .line 967
    .line 968
    move-object/from16 v3, v21

    .line 969
    .line 970
    move-object/from16 v21, v19

    .line 971
    .line 972
    move/from16 v19, v8

    .line 973
    .line 974
    move-object v8, v5

    .line 975
    :goto_1e
    const/4 v12, 0x0

    .line 976
    goto :goto_22

    .line 977
    :cond_26
    :goto_1f
    invoke-virtual {v0}, Lbi/l;->d()I

    .line 978
    .line 979
    .line 980
    move-result v12

    .line 981
    move/from16 v45, v3

    .line 982
    .line 983
    move v3, v8

    .line 984
    move-object v8, v5

    .line 985
    const/4 v5, 0x0

    .line 986
    :goto_20
    if-ge v5, v12, :cond_28

    .line 987
    .line 988
    invoke-virtual {v0, v5}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 989
    .line 990
    .line 991
    move-result-object v46

    .line 992
    move-object/from16 v48, v8

    .line 993
    .line 994
    move-object/from16 v8, v46

    .line 995
    .line 996
    check-cast v8, LU/A;

    .line 997
    .line 998
    iget v8, v8, LU/A;->r:I

    .line 999
    .line 1000
    if-eqz v3, :cond_27

    .line 1001
    .line 1002
    if-gt v8, v3, :cond_27

    .line 1003
    .line 1004
    move/from16 v46, v3

    .line 1005
    .line 1006
    invoke-static {v0}, Lbi/o;->s(Ljava/util/List;)I

    .line 1007
    .line 1008
    .line 1009
    move-result v3

    .line 1010
    if-eq v5, v3, :cond_29

    .line 1011
    .line 1012
    sub-int v3, v46, v8

    .line 1013
    .line 1014
    add-int/lit8 v5, v5, 0x1

    .line 1015
    .line 1016
    invoke-virtual {v0, v5}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v8

    .line 1020
    check-cast v8, LU/A;

    .line 1021
    .line 1022
    goto :goto_20

    .line 1023
    :cond_27
    move/from16 v46, v3

    .line 1024
    .line 1025
    goto :goto_21

    .line 1026
    :cond_28
    move/from16 v46, v3

    .line 1027
    .line 1028
    move-object/from16 v48, v8

    .line 1029
    .line 1030
    :cond_29
    :goto_21
    move-object/from16 v3, v21

    .line 1031
    .line 1032
    move-object/from16 v8, v48

    .line 1033
    .line 1034
    move-object/from16 v21, v19

    .line 1035
    .line 1036
    move/from16 v19, v46

    .line 1037
    .line 1038
    goto :goto_1e

    .line 1039
    :goto_22
    invoke-static {v12, v7}, Ljava/lang/Math;->max(II)I

    .line 1040
    .line 1041
    .line 1042
    move-result v5

    .line 1043
    add-int/lit8 v7, v7, -0x1

    .line 1044
    .line 1045
    if-gt v5, v7, :cond_2b

    .line 1046
    .line 1047
    move-object/from16 v42, v37

    .line 1048
    .line 1049
    :goto_23
    if-nez v42, :cond_2a

    .line 1050
    .line 1051
    new-instance v42, Ljava/util/ArrayList;

    .line 1052
    .line 1053
    invoke-direct/range {v42 .. v42}, Ljava/util/ArrayList;-><init>()V

    .line 1054
    .line 1055
    .line 1056
    :cond_2a
    move-object/from16 v12, v42

    .line 1057
    .line 1058
    move-object/from16 v42, v3

    .line 1059
    .line 1060
    invoke-static {v14, v7}, LU/B;->F(LU/t;I)LU/A;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v3

    .line 1064
    invoke-interface {v12, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1065
    .line 1066
    .line 1067
    if-eq v7, v5, :cond_2c

    .line 1068
    .line 1069
    add-int/lit8 v7, v7, -0x1

    .line 1070
    .line 1071
    move-object/from16 v3, v42

    .line 1072
    .line 1073
    move-object/from16 v42, v12

    .line 1074
    .line 1075
    const/4 v12, 0x0

    .line 1076
    goto :goto_23

    .line 1077
    :cond_2b
    move-object/from16 v42, v3

    .line 1078
    .line 1079
    move-object/from16 v12, v37

    .line 1080
    .line 1081
    :cond_2c
    move-object v3, v4

    .line 1082
    check-cast v3, Ljava/util/Collection;

    .line 1083
    .line 1084
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 1085
    .line 1086
    .line 1087
    move-result v7

    .line 1088
    add-int/lit8 v7, v7, -0x1

    .line 1089
    .line 1090
    if-ltz v7, :cond_30

    .line 1091
    .line 1092
    :goto_24
    add-int/lit8 v48, v7, -0x1

    .line 1093
    .line 1094
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v7

    .line 1098
    check-cast v7, Ljava/lang/Number;

    .line 1099
    .line 1100
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 1101
    .line 1102
    .line 1103
    move-result v7

    .line 1104
    if-ge v7, v5, :cond_2e

    .line 1105
    .line 1106
    if-nez v12, :cond_2d

    .line 1107
    .line 1108
    new-instance v12, Ljava/util/ArrayList;

    .line 1109
    .line 1110
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 1111
    .line 1112
    .line 1113
    :cond_2d
    invoke-static {v14, v7}, LU/B;->F(LU/t;I)LU/A;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v7

    .line 1117
    invoke-interface {v12, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1118
    .line 1119
    .line 1120
    :cond_2e
    if-gez v48, :cond_2f

    .line 1121
    .line 1122
    goto :goto_25

    .line 1123
    :cond_2f
    move/from16 v7, v48

    .line 1124
    .line 1125
    goto :goto_24

    .line 1126
    :cond_30
    :goto_25
    if-nez v12, :cond_31

    .line 1127
    .line 1128
    move-object/from16 v12, v39

    .line 1129
    .line 1130
    :cond_31
    move-object v5, v12

    .line 1131
    check-cast v5, Ljava/util/Collection;

    .line 1132
    .line 1133
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 1134
    .line 1135
    .line 1136
    move-result v7

    .line 1137
    move/from16 v48, v24

    .line 1138
    .line 1139
    move-object/from16 v24, v5

    .line 1140
    .line 1141
    move/from16 v5, v48

    .line 1142
    .line 1143
    move-object/from16 v48, v3

    .line 1144
    .line 1145
    const/4 v3, 0x0

    .line 1146
    :goto_26
    if-ge v3, v7, :cond_32

    .line 1147
    .line 1148
    invoke-interface {v12, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v49

    .line 1152
    move/from16 v50, v3

    .line 1153
    .line 1154
    move-object/from16 v3, v49

    .line 1155
    .line 1156
    check-cast v3, LU/A;

    .line 1157
    .line 1158
    iget v3, v3, LU/A;->s:I

    .line 1159
    .line 1160
    invoke-static {v5, v3}, Ljava/lang/Math;->max(II)I

    .line 1161
    .line 1162
    .line 1163
    move-result v5

    .line 1164
    add-int/lit8 v3, v50, 0x1

    .line 1165
    .line 1166
    goto :goto_26

    .line 1167
    :cond_32
    invoke-static {v0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1168
    .line 1169
    .line 1170
    move-result-object v3

    .line 1171
    check-cast v3, LU/A;

    .line 1172
    .line 1173
    iget v3, v3, LU/A;->a:I

    .line 1174
    .line 1175
    add-int/lit8 v7, v44, -0x1

    .line 1176
    .line 1177
    invoke-static {v3, v7}, Ljava/lang/Math;->min(II)I

    .line 1178
    .line 1179
    .line 1180
    move-result v3

    .line 1181
    invoke-static {v0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v7

    .line 1185
    check-cast v7, LU/A;

    .line 1186
    .line 1187
    iget v7, v7, LU/A;->a:I

    .line 1188
    .line 1189
    add-int/lit8 v7, v7, 0x1

    .line 1190
    .line 1191
    if-gt v7, v3, :cond_34

    .line 1192
    .line 1193
    move-object/from16 v49, v37

    .line 1194
    .line 1195
    :goto_27
    if-nez v49, :cond_33

    .line 1196
    .line 1197
    new-instance v49, Ljava/util/ArrayList;

    .line 1198
    .line 1199
    invoke-direct/range {v49 .. v49}, Ljava/util/ArrayList;-><init>()V

    .line 1200
    .line 1201
    .line 1202
    :cond_33
    move/from16 v50, v5

    .line 1203
    .line 1204
    move-object/from16 v5, v49

    .line 1205
    .line 1206
    move/from16 v49, v13

    .line 1207
    .line 1208
    invoke-static {v14, v7}, LU/B;->F(LU/t;I)LU/A;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v13

    .line 1212
    invoke-interface {v5, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1213
    .line 1214
    .line 1215
    if-eq v7, v3, :cond_35

    .line 1216
    .line 1217
    add-int/lit8 v7, v7, 0x1

    .line 1218
    .line 1219
    move/from16 v13, v49

    .line 1220
    .line 1221
    move-object/from16 v49, v5

    .line 1222
    .line 1223
    move/from16 v5, v50

    .line 1224
    .line 1225
    goto :goto_27

    .line 1226
    :cond_34
    move/from16 v50, v5

    .line 1227
    .line 1228
    move/from16 v49, v13

    .line 1229
    .line 1230
    move-object/from16 v5, v37

    .line 1231
    .line 1232
    :cond_35
    if-eqz v5, :cond_36

    .line 1233
    .line 1234
    invoke-static {v5}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v7

    .line 1238
    check-cast v7, LU/A;

    .line 1239
    .line 1240
    iget v7, v7, LU/A;->a:I

    .line 1241
    .line 1242
    if-le v7, v3, :cond_36

    .line 1243
    .line 1244
    invoke-static {v5}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v3

    .line 1248
    check-cast v3, LU/A;

    .line 1249
    .line 1250
    iget v3, v3, LU/A;->a:I

    .line 1251
    .line 1252
    :cond_36
    invoke-interface/range {v48 .. v48}, Ljava/util/Collection;->size()I

    .line 1253
    .line 1254
    .line 1255
    move-result v7

    .line 1256
    move-object v13, v5

    .line 1257
    const/4 v5, 0x0

    .line 1258
    :goto_28
    if-ge v5, v7, :cond_39

    .line 1259
    .line 1260
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1261
    .line 1262
    .line 1263
    move-result-object v48

    .line 1264
    check-cast v48, Ljava/lang/Number;

    .line 1265
    .line 1266
    move-object/from16 v51, v4

    .line 1267
    .line 1268
    invoke-virtual/range {v48 .. v48}, Ljava/lang/Number;->intValue()I

    .line 1269
    .line 1270
    .line 1271
    move-result v4

    .line 1272
    if-le v4, v3, :cond_38

    .line 1273
    .line 1274
    if-nez v13, :cond_37

    .line 1275
    .line 1276
    new-instance v13, Ljava/util/ArrayList;

    .line 1277
    .line 1278
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 1279
    .line 1280
    .line 1281
    :cond_37
    invoke-static {v14, v4}, LU/B;->F(LU/t;I)LU/A;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v4

    .line 1285
    invoke-interface {v13, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1286
    .line 1287
    .line 1288
    :cond_38
    add-int/lit8 v5, v5, 0x1

    .line 1289
    .line 1290
    move-object/from16 v4, v51

    .line 1291
    .line 1292
    goto :goto_28

    .line 1293
    :cond_39
    if-nez v13, :cond_3a

    .line 1294
    .line 1295
    move-object/from16 v13, v39

    .line 1296
    .line 1297
    :cond_3a
    move-object v3, v13

    .line 1298
    check-cast v3, Ljava/util/Collection;

    .line 1299
    .line 1300
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 1301
    .line 1302
    .line 1303
    move-result v4

    .line 1304
    move/from16 v7, v50

    .line 1305
    .line 1306
    const/4 v5, 0x0

    .line 1307
    :goto_29
    if-ge v5, v4, :cond_3b

    .line 1308
    .line 1309
    invoke-interface {v13, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1310
    .line 1311
    .line 1312
    move-result-object v39

    .line 1313
    move-object/from16 v48, v3

    .line 1314
    .line 1315
    move-object/from16 v3, v39

    .line 1316
    .line 1317
    check-cast v3, LU/A;

    .line 1318
    .line 1319
    iget v3, v3, LU/A;->s:I

    .line 1320
    .line 1321
    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    .line 1322
    .line 1323
    .line 1324
    move-result v7

    .line 1325
    add-int/lit8 v5, v5, 0x1

    .line 1326
    .line 1327
    move-object/from16 v3, v48

    .line 1328
    .line 1329
    goto :goto_29

    .line 1330
    :cond_3b
    move-object/from16 v48, v3

    .line 1331
    .line 1332
    invoke-virtual {v0}, Lbi/l;->first()Ljava/lang/Object;

    .line 1333
    .line 1334
    .line 1335
    move-result-object v3

    .line 1336
    invoke-static {v8, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1337
    .line 1338
    .line 1339
    move-result v3

    .line 1340
    if-eqz v3, :cond_3c

    .line 1341
    .line 1342
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 1343
    .line 1344
    .line 1345
    move-result v3

    .line 1346
    if-eqz v3, :cond_3c

    .line 1347
    .line 1348
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 1349
    .line 1350
    .line 1351
    move-result v3

    .line 1352
    if-eqz v3, :cond_3c

    .line 1353
    .line 1354
    move/from16 v39, v30

    .line 1355
    .line 1356
    goto :goto_2a

    .line 1357
    :cond_3c
    const/16 v39, 0x0

    .line 1358
    .line 1359
    :goto_2a
    if-eqz v15, :cond_3d

    .line 1360
    .line 1361
    move v3, v7

    .line 1362
    goto :goto_2b

    .line 1363
    :cond_3d
    move v3, v11

    .line 1364
    :goto_2b
    invoke-static {v3, v1, v2}, LO1/b;->g(IJ)I

    .line 1365
    .line 1366
    .line 1367
    move-result v3

    .line 1368
    if-eqz v15, :cond_3e

    .line 1369
    .line 1370
    move v7, v11

    .line 1371
    :cond_3e
    invoke-static {v7, v1, v2}, LO1/b;->f(IJ)I

    .line 1372
    .line 1373
    .line 1374
    move-result v7

    .line 1375
    move v4, v3

    .line 1376
    if-eqz v15, :cond_3f

    .line 1377
    .line 1378
    move v3, v7

    .line 1379
    :cond_3f
    invoke-static {v3, v10}, Ljava/lang/Math;->min(II)I

    .line 1380
    .line 1381
    .line 1382
    move-result v5

    .line 1383
    if-ge v11, v5, :cond_40

    .line 1384
    .line 1385
    move/from16 v5, v30

    .line 1386
    .line 1387
    goto :goto_2c

    .line 1388
    :cond_40
    const/4 v5, 0x0

    .line 1389
    :goto_2c
    if-eqz v5, :cond_42

    .line 1390
    .line 1391
    if-nez v45, :cond_41

    .line 1392
    .line 1393
    goto :goto_2d

    .line 1394
    :cond_41
    const-string v50, "non-zero itemsScrollOffset"

    .line 1395
    .line 1396
    invoke-static/range {v50 .. v50}, LR/d;->c(Ljava/lang/String;)V

    .line 1397
    .line 1398
    .line 1399
    :cond_42
    :goto_2d
    move-object/from16 v50, v8

    .line 1400
    .line 1401
    new-instance v8, Ljava/util/ArrayList;

    .line 1402
    .line 1403
    invoke-virtual {v0}, Lbi/l;->d()I

    .line 1404
    .line 1405
    .line 1406
    move-result v51

    .line 1407
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 1408
    .line 1409
    .line 1410
    move-result v52

    .line 1411
    add-int v52, v52, v51

    .line 1412
    .line 1413
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 1414
    .line 1415
    .line 1416
    move-result v51

    .line 1417
    move-wide/from16 v53, v1

    .line 1418
    .line 1419
    add-int v1, v51, v52

    .line 1420
    .line 1421
    invoke-direct {v8, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 1422
    .line 1423
    .line 1424
    if-eqz v5, :cond_4b

    .line 1425
    .line 1426
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 1427
    .line 1428
    .line 1429
    move-result v1

    .line 1430
    if-eqz v1, :cond_43

    .line 1431
    .line 1432
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 1433
    .line 1434
    .line 1435
    move-result v1

    .line 1436
    if-eqz v1, :cond_43

    .line 1437
    .line 1438
    goto :goto_2e

    .line 1439
    :cond_43
    const-string v1, "no extra items"

    .line 1440
    .line 1441
    invoke-static {v1}, LR/d;->a(Ljava/lang/String;)V

    .line 1442
    .line 1443
    .line 1444
    :goto_2e
    invoke-virtual {v0}, Lbi/l;->d()I

    .line 1445
    .line 1446
    .line 1447
    move-result v1

    .line 1448
    move v2, v4

    .line 1449
    new-array v4, v1, [I

    .line 1450
    .line 1451
    const/4 v5, 0x0

    .line 1452
    :goto_2f
    if-ge v5, v1, :cond_44

    .line 1453
    .line 1454
    invoke-virtual {v0, v5}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 1455
    .line 1456
    .line 1457
    move-result-object v12

    .line 1458
    check-cast v12, LU/A;

    .line 1459
    .line 1460
    iget v12, v12, LU/A;->p:I

    .line 1461
    .line 1462
    aput v12, v4, v5

    .line 1463
    .line 1464
    add-int/lit8 v5, v5, 0x1

    .line 1465
    .line 1466
    goto :goto_2f

    .line 1467
    :cond_44
    new-array v1, v1, [I

    .line 1468
    .line 1469
    if-eqz v15, :cond_46

    .line 1470
    .line 1471
    move-object/from16 v5, v35

    .line 1472
    .line 1473
    if-eqz v5, :cond_45

    .line 1474
    .line 1475
    invoke-interface {v5, v6, v3, v4, v1}, LS/e$m;->b(LO1/c;I[I[I)V

    .line 1476
    .line 1477
    .line 1478
    move-object v6, v1

    .line 1479
    move/from16 v20, v10

    .line 1480
    .line 1481
    move v10, v2

    .line 1482
    goto :goto_30

    .line 1483
    :cond_45
    invoke-static/range {v20 .. v20}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 1484
    .line 1485
    .line 1486
    new-instance v0, Lai/h;

    .line 1487
    .line 1488
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1489
    .line 1490
    .line 1491
    throw v0

    .line 1492
    :cond_46
    if-eqz v42, :cond_4a

    .line 1493
    .line 1494
    sget-object v5, LO1/n;->Ltr:LO1/n;

    .line 1495
    .line 1496
    move/from16 v20, v10

    .line 1497
    .line 1498
    move v10, v2

    .line 1499
    move-object v2, v6

    .line 1500
    move-object v6, v1

    .line 1501
    move-object/from16 v1, v42

    .line 1502
    .line 1503
    invoke-interface/range {v1 .. v6}, LS/e$e;->c(LO1/c;I[ILO1/n;[I)V

    .line 1504
    .line 1505
    .line 1506
    :goto_30
    invoke-static {v6}, Lbi/n;->T([I)Lui/f;

    .line 1507
    .line 1508
    .line 1509
    move-result-object v1

    .line 1510
    iget v2, v1, Lui/d;->a:I

    .line 1511
    .line 1512
    iget v3, v1, Lui/d;->b:I

    .line 1513
    .line 1514
    iget v1, v1, Lui/d;->c:I

    .line 1515
    .line 1516
    if-lez v1, :cond_47

    .line 1517
    .line 1518
    if-le v2, v3, :cond_48

    .line 1519
    .line 1520
    :cond_47
    if-gez v1, :cond_49

    .line 1521
    .line 1522
    if-gt v3, v2, :cond_49

    .line 1523
    .line 1524
    :cond_48
    :goto_31
    aget v4, v6, v2

    .line 1525
    .line 1526
    invoke-virtual {v0, v2}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 1527
    .line 1528
    .line 1529
    move-result-object v5

    .line 1530
    check-cast v5, LU/A;

    .line 1531
    .line 1532
    invoke-virtual {v5, v4, v10, v7}, LU/A;->h(III)V

    .line 1533
    .line 1534
    .line 1535
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1536
    .line 1537
    .line 1538
    if-eq v2, v3, :cond_49

    .line 1539
    .line 1540
    add-int/2addr v2, v1

    .line 1541
    goto :goto_31

    .line 1542
    :cond_49
    move v4, v9

    .line 1543
    move-object/from16 v1, v32

    .line 1544
    .line 1545
    move-wide/from16 v2, v53

    .line 1546
    .line 1547
    goto/16 :goto_35

    .line 1548
    .line 1549
    :cond_4a
    const-string v0, "null horizontalArrangement when isVertical == false"

    .line 1550
    .line 1551
    invoke-static {v0}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 1552
    .line 1553
    .line 1554
    new-instance v0, Lai/h;

    .line 1555
    .line 1556
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1557
    .line 1558
    .line 1559
    throw v0

    .line 1560
    :cond_4b
    move/from16 v20, v10

    .line 1561
    .line 1562
    move-object/from16 v1, v32

    .line 1563
    .line 1564
    move-wide/from16 v2, v53

    .line 1565
    .line 1566
    move v10, v4

    .line 1567
    invoke-interface/range {v24 .. v24}, Ljava/util/Collection;->size()I

    .line 1568
    .line 1569
    .line 1570
    move-result v4

    .line 1571
    move/from16 v6, v45

    .line 1572
    .line 1573
    const/4 v5, 0x0

    .line 1574
    :goto_32
    if-ge v5, v4, :cond_4c

    .line 1575
    .line 1576
    invoke-interface {v12, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1577
    .line 1578
    .line 1579
    move-result-object v24

    .line 1580
    move/from16 v32, v4

    .line 1581
    .line 1582
    move-object/from16 v4, v24

    .line 1583
    .line 1584
    check-cast v4, LU/A;

    .line 1585
    .line 1586
    move/from16 v24, v5

    .line 1587
    .line 1588
    iget v5, v4, LU/A;->r:I

    .line 1589
    .line 1590
    sub-int/2addr v6, v5

    .line 1591
    invoke-virtual {v4, v6, v10, v7}, LU/A;->h(III)V

    .line 1592
    .line 1593
    .line 1594
    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1595
    .line 1596
    .line 1597
    add-int/lit8 v5, v24, 0x1

    .line 1598
    .line 1599
    move/from16 v4, v32

    .line 1600
    .line 1601
    goto :goto_32

    .line 1602
    :cond_4c
    invoke-virtual {v0}, Lbi/l;->d()I

    .line 1603
    .line 1604
    .line 1605
    move-result v4

    .line 1606
    move/from16 v6, v45

    .line 1607
    .line 1608
    const/4 v5, 0x0

    .line 1609
    :goto_33
    if-ge v5, v4, :cond_4d

    .line 1610
    .line 1611
    invoke-virtual {v0, v5}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 1612
    .line 1613
    .line 1614
    move-result-object v12

    .line 1615
    check-cast v12, LU/A;

    .line 1616
    .line 1617
    invoke-virtual {v12, v6, v10, v7}, LU/A;->h(III)V

    .line 1618
    .line 1619
    .line 1620
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1621
    .line 1622
    .line 1623
    iget v12, v12, LU/A;->r:I

    .line 1624
    .line 1625
    add-int/2addr v6, v12

    .line 1626
    add-int/lit8 v5, v5, 0x1

    .line 1627
    .line 1628
    goto :goto_33

    .line 1629
    :cond_4d
    invoke-interface/range {v48 .. v48}, Ljava/util/Collection;->size()I

    .line 1630
    .line 1631
    .line 1632
    move-result v4

    .line 1633
    const/4 v5, 0x0

    .line 1634
    :goto_34
    if-ge v5, v4, :cond_4e

    .line 1635
    .line 1636
    invoke-interface {v13, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1637
    .line 1638
    .line 1639
    move-result-object v12

    .line 1640
    check-cast v12, LU/A;

    .line 1641
    .line 1642
    invoke-virtual {v12, v6, v10, v7}, LU/A;->h(III)V

    .line 1643
    .line 1644
    .line 1645
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1646
    .line 1647
    .line 1648
    iget v12, v12, LU/A;->r:I

    .line 1649
    .line 1650
    add-int/2addr v6, v12

    .line 1651
    add-int/lit8 v5, v5, 0x1

    .line 1652
    .line 1653
    goto :goto_34

    .line 1654
    :cond_4e
    move v4, v9

    .line 1655
    :goto_35
    float-to-int v9, v4

    .line 1656
    invoke-interface/range {v26 .. v26}, LU/m;->a()LW/N;

    .line 1657
    .line 1658
    .line 1659
    move-result-object v13

    .line 1660
    move-object v12, v8

    .line 1661
    move-object/from16 v8, v17

    .line 1662
    .line 1663
    const/16 v17, 0x1

    .line 1664
    .line 1665
    move v5, v4

    .line 1666
    move/from16 v6, v20

    .line 1667
    .line 1668
    move/from16 v4, v49

    .line 1669
    .line 1670
    move/from16 v20, v11

    .line 1671
    .line 1672
    move v11, v7

    .line 1673
    move/from16 v7, v44

    .line 1674
    .line 1675
    invoke-virtual/range {v8 .. v22}, LW/A;->d(IIILjava/util/ArrayList;LW/N;LI/Q0;ZZIZIILNj/G;LV0/I;)V

    .line 1676
    .line 1677
    .line 1678
    move-object/from16 v17, v8

    .line 1679
    .line 1680
    move-object v13, v12

    .line 1681
    move/from16 v8, v16

    .line 1682
    .line 1683
    move/from16 v46, v19

    .line 1684
    .line 1685
    move/from16 v12, v20

    .line 1686
    .line 1687
    move-object/from16 v9, v21

    .line 1688
    .line 1689
    move-object/from16 v16, v0

    .line 1690
    .line 1691
    move-object/from16 v32, v1

    .line 1692
    .line 1693
    if-nez v8, :cond_52

    .line 1694
    .line 1695
    invoke-virtual/range {v17 .. v17}, LW/A;->b()J

    .line 1696
    .line 1697
    .line 1698
    move-result-wide v0

    .line 1699
    move/from16 v17, v8

    .line 1700
    .line 1701
    move-object/from16 v18, v9

    .line 1702
    .line 1703
    const-wide/16 v8, 0x0

    .line 1704
    .line 1705
    invoke-static {v0, v1, v8, v9}, LO1/l;->b(JJ)Z

    .line 1706
    .line 1707
    .line 1708
    move-result v8

    .line 1709
    if-nez v8, :cond_53

    .line 1710
    .line 1711
    if-eqz v15, :cond_4f

    .line 1712
    .line 1713
    move v8, v11

    .line 1714
    :goto_36
    move-wide/from16 v19, v0

    .line 1715
    .line 1716
    goto :goto_37

    .line 1717
    :cond_4f
    move v8, v10

    .line 1718
    goto :goto_36

    .line 1719
    :goto_37
    shr-long v0, v19, v23

    .line 1720
    .line 1721
    long-to-int v0, v0

    .line 1722
    invoke-static {v10, v0}, Ljava/lang/Math;->max(II)I

    .line 1723
    .line 1724
    .line 1725
    move-result v0

    .line 1726
    invoke-static {v0, v2, v3}, LO1/b;->g(IJ)I

    .line 1727
    .line 1728
    .line 1729
    move-result v0

    .line 1730
    and-long v9, v19, v27

    .line 1731
    .line 1732
    long-to-int v1, v9

    .line 1733
    invoke-static {v11, v1}, Ljava/lang/Math;->max(II)I

    .line 1734
    .line 1735
    .line 1736
    move-result v1

    .line 1737
    invoke-static {v1, v2, v3}, LO1/b;->f(IJ)I

    .line 1738
    .line 1739
    .line 1740
    move-result v1

    .line 1741
    if-eqz v15, :cond_50

    .line 1742
    .line 1743
    move v2, v1

    .line 1744
    goto :goto_38

    .line 1745
    :cond_50
    move v2, v0

    .line 1746
    :goto_38
    if-eq v2, v8, :cond_51

    .line 1747
    .line 1748
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 1749
    .line 1750
    .line 1751
    move-result v3

    .line 1752
    const/4 v8, 0x0

    .line 1753
    :goto_39
    if-ge v8, v3, :cond_51

    .line 1754
    .line 1755
    invoke-virtual {v13, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1756
    .line 1757
    .line 1758
    move-result-object v9

    .line 1759
    check-cast v9, LU/A;

    .line 1760
    .line 1761
    iput v2, v9, LU/A;->u:I

    .line 1762
    .line 1763
    iget v10, v9, LU/A;->h:I

    .line 1764
    .line 1765
    add-int/2addr v10, v2

    .line 1766
    iput v10, v9, LU/A;->w:I

    .line 1767
    .line 1768
    add-int/lit8 v8, v8, 0x1

    .line 1769
    .line 1770
    goto :goto_39

    .line 1771
    :cond_51
    move v3, v0

    .line 1772
    move/from16 v27, v1

    .line 1773
    .line 1774
    goto :goto_3a

    .line 1775
    :cond_52
    move/from16 v17, v8

    .line 1776
    .line 1777
    move-object/from16 v18, v9

    .line 1778
    .line 1779
    :cond_53
    move v3, v10

    .line 1780
    move/from16 v27, v11

    .line 1781
    .line 1782
    :goto_3a
    invoke-virtual/range {v16 .. v16}, Lbi/l;->q()Ljava/lang/Object;

    .line 1783
    .line 1784
    .line 1785
    move-result-object v0

    .line 1786
    check-cast v0, LU/A;

    .line 1787
    .line 1788
    if-eqz v0, :cond_54

    .line 1789
    .line 1790
    iget v0, v0, LU/A;->a:I

    .line 1791
    .line 1792
    move/from16 v20, v0

    .line 1793
    .line 1794
    goto :goto_3b

    .line 1795
    :cond_54
    const/16 v20, 0x0

    .line 1796
    .line 1797
    :goto_3b
    invoke-virtual/range {v16 .. v16}, Lbi/l;->u()Ljava/lang/Object;

    .line 1798
    .line 1799
    .line 1800
    move-result-object v0

    .line 1801
    check-cast v0, LU/A;

    .line 1802
    .line 1803
    if-eqz v0, :cond_55

    .line 1804
    .line 1805
    iget v0, v0, LU/A;->a:I

    .line 1806
    .line 1807
    move/from16 v21, v0

    .line 1808
    .line 1809
    goto :goto_3c

    .line 1810
    :cond_55
    const/16 v21, 0x0

    .line 1811
    .line 1812
    :goto_3c
    invoke-interface/range {v26 .. v26}, LU/m;->c()LF/A;

    .line 1813
    .line 1814
    .line 1815
    move-result-object v23

    .line 1816
    new-instance v0, LSb/K1;

    .line 1817
    .line 1818
    move/from16 v1, v30

    .line 1819
    .line 1820
    invoke-direct {v0, v14, v1}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 1821
    .line 1822
    .line 1823
    move-object/from16 v2, p0

    .line 1824
    .line 1825
    iget-object v2, v2, LU/u;->i:LW/K0$a;

    .line 1826
    .line 1827
    move-object/from16 v28, v0

    .line 1828
    .line 1829
    move-object/from16 v19, v2

    .line 1830
    .line 1831
    move/from16 v26, v3

    .line 1832
    .line 1833
    move-object/from16 v22, v13

    .line 1834
    .line 1835
    move/from16 v24, v47

    .line 1836
    .line 1837
    invoke-static/range {v19 .. v28}, LE1/s;->d(LW/K0$a;IILjava/util/ArrayList;LF/i;IIIILoi/l;)Ljava/util/List;

    .line 1838
    .line 1839
    .line 1840
    move-result-object v0

    .line 1841
    if-eqz v39, :cond_57

    .line 1842
    .line 1843
    invoke-static {v13}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 1844
    .line 1845
    .line 1846
    move-result-object v2

    .line 1847
    check-cast v2, LU/A;

    .line 1848
    .line 1849
    if-eqz v2, :cond_56

    .line 1850
    .line 1851
    iget v2, v2, LU/A;->a:I

    .line 1852
    .line 1853
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1854
    .line 1855
    .line 1856
    move-result-object v2

    .line 1857
    goto :goto_3d

    .line 1858
    :cond_56
    move-object/from16 v2, v37

    .line 1859
    .line 1860
    goto :goto_3d

    .line 1861
    :cond_57
    invoke-virtual/range {v16 .. v16}, Lbi/l;->q()Ljava/lang/Object;

    .line 1862
    .line 1863
    .line 1864
    move-result-object v2

    .line 1865
    check-cast v2, LU/A;

    .line 1866
    .line 1867
    if-eqz v2, :cond_56

    .line 1868
    .line 1869
    iget v2, v2, LU/A;->a:I

    .line 1870
    .line 1871
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1872
    .line 1873
    .line 1874
    move-result-object v2

    .line 1875
    :goto_3d
    if-eqz v39, :cond_58

    .line 1876
    .line 1877
    invoke-static {v13}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 1878
    .line 1879
    .line 1880
    move-result-object v3

    .line 1881
    check-cast v3, LU/A;

    .line 1882
    .line 1883
    if-eqz v3, :cond_59

    .line 1884
    .line 1885
    iget v3, v3, LU/A;->a:I

    .line 1886
    .line 1887
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1888
    .line 1889
    .line 1890
    move-result-object v37

    .line 1891
    goto :goto_3e

    .line 1892
    :cond_58
    invoke-virtual/range {v16 .. v16}, Lbi/l;->u()Ljava/lang/Object;

    .line 1893
    .line 1894
    .line 1895
    move-result-object v3

    .line 1896
    check-cast v3, LU/A;

    .line 1897
    .line 1898
    if-eqz v3, :cond_59

    .line 1899
    .line 1900
    iget v3, v3, LU/A;->a:I

    .line 1901
    .line 1902
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1903
    .line 1904
    .line 1905
    move-result-object v37

    .line 1906
    :cond_59
    :goto_3e
    if-lt v4, v7, :cond_5b

    .line 1907
    .line 1908
    if-le v12, v6, :cond_5a

    .line 1909
    .line 1910
    goto :goto_3f

    .line 1911
    :cond_5a
    const/4 v3, 0x0

    .line 1912
    goto :goto_40

    .line 1913
    :cond_5b
    :goto_3f
    move v3, v1

    .line 1914
    :goto_40
    new-instance v1, LU/y;

    .line 1915
    .line 1916
    move-object/from16 v4, v40

    .line 1917
    .line 1918
    iget-object v6, v4, LU/L;->v:Lz0/t0;

    .line 1919
    .line 1920
    move/from16 v8, v17

    .line 1921
    .line 1922
    invoke-direct {v1, v6, v13, v0, v8}, LU/y;-><init>(Lz0/t0;Ljava/util/ArrayList;Ljava/util/List;Z)V

    .line 1923
    .line 1924
    .line 1925
    add-int v6, v26, v34

    .line 1926
    .line 1927
    move-wide/from16 v8, p2

    .line 1928
    .line 1929
    invoke-static {v6, v8, v9}, LO1/b;->g(IJ)I

    .line 1930
    .line 1931
    .line 1932
    move-result v6

    .line 1933
    add-int v10, v27, v33

    .line 1934
    .line 1935
    invoke-static {v10, v8, v9}, LO1/b;->f(IJ)I

    .line 1936
    .line 1937
    .line 1938
    move-result v8

    .line 1939
    move-object/from16 v10, v32

    .line 1940
    .line 1941
    move-object/from16 v9, v41

    .line 1942
    .line 1943
    invoke-interface {v9, v6, v8, v10, v1}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 1944
    .line 1945
    .line 1946
    move-result-object v1

    .line 1947
    if-eqz v2, :cond_5c

    .line 1948
    .line 1949
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 1950
    .line 1951
    .line 1952
    move-result v2

    .line 1953
    goto :goto_41

    .line 1954
    :cond_5c
    const/4 v2, 0x0

    .line 1955
    :goto_41
    if-eqz v37, :cond_5d

    .line 1956
    .line 1957
    invoke-virtual/range {v37 .. v37}, Ljava/lang/Integer;->intValue()I

    .line 1958
    .line 1959
    .line 1960
    move-result v6

    .line 1961
    goto :goto_42

    .line 1962
    :cond_5d
    const/4 v6, 0x0

    .line 1963
    :goto_42
    invoke-static {v2, v6, v13, v0}, LW/Z;->a(IILjava/util/ArrayList;Ljava/util/List;)Ljava/util/List;

    .line 1964
    .line 1965
    .line 1966
    move-result-object v12

    .line 1967
    if-eqz v15, :cond_5e

    .line 1968
    .line 1969
    sget-object v0, LO/D0;->Vertical:LO/D0;

    .line 1970
    .line 1971
    :goto_43
    move-object/from16 v16, v0

    .line 1972
    .line 1973
    goto :goto_44

    .line 1974
    :cond_5e
    sget-object v0, LO/D0;->Horizontal:LO/D0;

    .line 1975
    .line 1976
    goto :goto_43

    .line 1977
    :goto_44
    new-instance v0, LU/z;

    .line 1978
    .line 1979
    iget-wide v10, v14, LU/B;->d:J

    .line 1980
    .line 1981
    move-object/from16 v55, v4

    .line 1982
    .line 1983
    move v4, v5

    .line 1984
    move v15, v7

    .line 1985
    move-object/from16 v32, v9

    .line 1986
    .line 1987
    move-object/from16 v8, v18

    .line 1988
    .line 1989
    move/from16 v17, v25

    .line 1990
    .line 1991
    move/from16 v18, v29

    .line 1992
    .line 1993
    move/from16 v7, v31

    .line 1994
    .line 1995
    move/from16 v6, v36

    .line 1996
    .line 1997
    move/from16 v13, v38

    .line 1998
    .line 1999
    move/from16 v14, v43

    .line 2000
    .line 2001
    move/from16 v2, v46

    .line 2002
    .line 2003
    move-object/from16 v9, p1

    .line 2004
    .line 2005
    move-object v5, v1

    .line 2006
    move-object/from16 v1, v50

    .line 2007
    .line 2008
    invoke-direct/range {v0 .. v18}, LU/z;-><init>(LU/A;IZFLm1/b0;FZLNj/G;LO1/c;JLjava/util/List;IIILO/D0;II)V

    .line 2009
    .line 2010
    .line 2011
    :goto_45
    invoke-interface/range {v32 .. v32}, Lm1/v;->k0()Z

    .line 2012
    .line 2013
    .line 2014
    move-result v1

    .line 2015
    move-object/from16 v4, v55

    .line 2016
    .line 2017
    const/4 v12, 0x0

    .line 2018
    invoke-virtual {v4, v0, v1, v12}, LU/L;->g(LU/z;ZZ)V

    .line 2019
    .line 2020
    .line 2021
    iget-object v1, v4, LU/L;->a:LU/a;

    .line 2022
    .line 2023
    return-object v0

    .line 2024
    :catchall_0
    move-exception v0

    .line 2025
    invoke-static {v4, v9, v6}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 2026
    .line 2027
    .line 2028
    throw v0

    .line 2029
    :cond_5f
    const-string v0, "null horizontalAlignment when isVertical == false"

    .line 2030
    .line 2031
    invoke-static {v0}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 2032
    .line 2033
    .line 2034
    new-instance v0, Lai/h;

    .line 2035
    .line 2036
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 2037
    .line 2038
    .line 2039
    throw v0
.end method
