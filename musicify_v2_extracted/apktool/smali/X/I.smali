.class public final LX/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/V;


# instance fields
.field public final synthetic a:LX/d;

.field public final synthetic b:LO/D0;

.field public final synthetic c:LS/T0;

.field public final synthetic d:F

.field public final synthetic e:LX/n;

.field public final synthetic f:Lvi/m;

.field public final synthetic g:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:LO0/e$b;

.field public final synthetic i:I

.field public final synthetic j:LP/o$a;

.field public final synthetic k:LNj/G;


# direct methods
.method public constructor <init>(LX/d;LO/D0;LS/T0;FLX/n;Lvi/m;Loi/a;LO0/e$b;ILP/o$a;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/I;->a:LX/d;

    .line 5
    .line 6
    iput-object p2, p0, LX/I;->b:LO/D0;

    .line 7
    .line 8
    iput-object p3, p0, LX/I;->c:LS/T0;

    .line 9
    .line 10
    iput p4, p0, LX/I;->d:F

    .line 11
    .line 12
    iput-object p5, p0, LX/I;->e:LX/n;

    .line 13
    .line 14
    iput-object p6, p0, LX/I;->f:Lvi/m;

    .line 15
    .line 16
    iput-object p7, p0, LX/I;->g:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, LX/I;->h:LO0/e$b;

    .line 19
    .line 20
    iput p9, p0, LX/I;->i:I

    .line 21
    .line 22
    iput-object p10, p0, LX/I;->j:LP/o$a;

    .line 23
    .line 24
    iput-object p11, p0, LX/I;->k:LNj/G;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final a(LW/X;J)Lm1/b0;
    .locals 52

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-wide/from16 v13, p2

    .line 6
    .line 7
    iget-object v3, v0, LX/I;->a:LX/d;

    .line 8
    .line 9
    iget-object v4, v3, LX/U;->E:Lz0/t0;

    .line 10
    .line 11
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    sget-object v4, LO/D0;->Vertical:LO/D0;

    .line 15
    .line 16
    iget-object v5, v0, LX/I;->b:LO/D0;

    .line 17
    .line 18
    if-ne v5, v4, :cond_0

    .line 19
    .line 20
    const/4 v6, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v6, 0x0

    .line 23
    :goto_0
    if-eqz v6, :cond_1

    .line 24
    .line 25
    move-object v7, v4

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    sget-object v7, LO/D0;->Horizontal:LO/D0;

    .line 28
    .line 29
    :goto_1
    invoke-static {v13, v14, v7}, Ls7/x;->c(JLO/D0;)V

    .line 30
    .line 31
    .line 32
    iget-object v7, v0, LX/I;->c:LS/T0;

    .line 33
    .line 34
    iget-object v8, v1, LW/X;->b:Lm1/N0;

    .line 35
    .line 36
    if-eqz v6, :cond_2

    .line 37
    .line 38
    invoke-interface {v8}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 39
    .line 40
    .line 41
    move-result-object v9

    .line 42
    invoke-virtual {v7, v9}, LS/T0;->c(LO1/n;)F

    .line 43
    .line 44
    .line 45
    move-result v9

    .line 46
    invoke-interface {v8, v9}, LO1/c;->x0(F)I

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-interface {v8}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    invoke-static {v7, v9}, LS/O0;->d(LS/R0;LO1/n;)F

    .line 56
    .line 57
    .line 58
    move-result v9

    .line 59
    invoke-interface {v8, v9}, LO1/c;->x0(F)I

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    :goto_2
    if-eqz v6, :cond_3

    .line 64
    .line 65
    invoke-interface {v8}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 66
    .line 67
    .line 68
    move-result-object v10

    .line 69
    invoke-virtual {v7, v10}, LS/T0;->b(LO1/n;)F

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    invoke-interface {v8, v10}, LO1/c;->x0(F)I

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    goto :goto_3

    .line 78
    :cond_3
    invoke-interface {v8}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    invoke-static {v7, v10}, LS/O0;->c(LS/R0;LO1/n;)F

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    invoke-interface {v8, v10}, LO1/c;->x0(F)I

    .line 87
    .line 88
    .line 89
    move-result v10

    .line 90
    :goto_3
    iget v11, v7, LS/T0;->c:F

    .line 91
    .line 92
    invoke-interface {v8, v11}, LO1/c;->x0(F)I

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    iget v7, v7, LS/T0;->e:F

    .line 97
    .line 98
    invoke-interface {v8, v7}, LO1/c;->x0(F)I

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    add-int/2addr v7, v11

    .line 103
    add-int v12, v9, v10

    .line 104
    .line 105
    if-eqz v6, :cond_4

    .line 106
    .line 107
    move/from16 v16, v7

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_4
    move/from16 v16, v12

    .line 111
    .line 112
    :goto_4
    if-eqz v6, :cond_5

    .line 113
    .line 114
    move v10, v11

    .line 115
    goto :goto_5

    .line 116
    :cond_5
    if-nez v6, :cond_6

    .line 117
    .line 118
    move v10, v9

    .line 119
    :cond_6
    :goto_5
    sub-int v16, v16, v10

    .line 120
    .line 121
    neg-int v2, v12

    .line 122
    neg-int v15, v7

    .line 123
    move/from16 v19, v6

    .line 124
    .line 125
    move/from16 v20, v7

    .line 126
    .line 127
    invoke-static {v2, v15, v13, v14}, LO1/b;->i(IIJ)J

    .line 128
    .line 129
    .line 130
    move-result-wide v6

    .line 131
    iput-object v1, v3, LX/U;->q:LO1/c;

    .line 132
    .line 133
    iget v2, v0, LX/I;->d:F

    .line 134
    .line 135
    invoke-interface {v8, v2}, LO1/c;->x0(F)I

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-eqz v19, :cond_7

    .line 140
    .line 141
    invoke-static {v13, v14}, LO1/a;->g(J)I

    .line 142
    .line 143
    .line 144
    move-result v15

    .line 145
    sub-int v15, v15, v20

    .line 146
    .line 147
    :goto_6
    move-wide/from16 v21, v6

    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_7
    invoke-static {v13, v14}, LO1/a;->h(J)I

    .line 151
    .line 152
    .line 153
    move-result v15

    .line 154
    sub-int/2addr v15, v12

    .line 155
    goto :goto_6

    .line 156
    :goto_7
    int-to-long v6, v9

    .line 157
    const/16 v9, 0x20

    .line 158
    .line 159
    shl-long/2addr v6, v9

    .line 160
    move-wide/from16 v23, v6

    .line 161
    .line 162
    int-to-long v6, v11

    .line 163
    const-wide v25, 0xffffffffL

    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    and-long v6, v6, v25

    .line 169
    .line 170
    or-long v6, v23, v6

    .line 171
    .line 172
    iget-object v9, v0, LX/I;->e:LX/n;

    .line 173
    .line 174
    invoke-interface {v9, v1, v15}, LX/n;->a(LW/W;I)I

    .line 175
    .line 176
    .line 177
    move-result v9

    .line 178
    if-gez v9, :cond_8

    .line 179
    .line 180
    const/4 v11, 0x0

    .line 181
    goto :goto_8

    .line 182
    :cond_8
    move v11, v9

    .line 183
    :goto_8
    if-ne v5, v4, :cond_9

    .line 184
    .line 185
    invoke-static/range {v21 .. v22}, LO1/a;->h(J)I

    .line 186
    .line 187
    .line 188
    move-result v9

    .line 189
    goto :goto_9

    .line 190
    :cond_9
    move v9, v11

    .line 191
    :goto_9
    if-eq v5, v4, :cond_a

    .line 192
    .line 193
    invoke-static/range {v21 .. v22}, LO1/a;->g(J)I

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    goto :goto_a

    .line 198
    :cond_a
    move v5, v11

    .line 199
    :goto_a
    const/4 v1, 0x5

    .line 200
    move-wide/from16 v23, v6

    .line 201
    .line 202
    invoke-static {v9, v5, v1}, LO1/b;->b(III)J

    .line 203
    .line 204
    .line 205
    move-result-wide v5

    .line 206
    iput-wide v5, v3, LX/U;->B:J

    .line 207
    .line 208
    iget-object v5, v0, LX/I;->f:Lvi/m;

    .line 209
    .line 210
    invoke-interface {v5}, Loi/a;->invoke()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    check-cast v5, LX/F;

    .line 215
    .line 216
    iget-object v6, v0, LX/I;->j:LP/o$a;

    .line 217
    .line 218
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    if-eqz v7, :cond_b

    .line 223
    .line 224
    invoke-virtual {v7}, LM0/g;->e()Loi/l;

    .line 225
    .line 226
    .line 227
    move-result-object v19

    .line 228
    move-object/from16 v9, v19

    .line 229
    .line 230
    goto :goto_b

    .line 231
    :cond_b
    const/4 v9, 0x0

    .line 232
    :goto_b
    invoke-static {v7}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    move/from16 v26, v2

    .line 237
    .line 238
    :try_start_0
    invoke-virtual {v3}, LX/U;->l()I

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    move-object/from16 v27, v6

    .line 243
    .line 244
    iget-object v6, v3, LX/U;->d:LX/M;

    .line 245
    .line 246
    move/from16 v28, v11

    .line 247
    .line 248
    iget-object v11, v6, LX/M;->e:Ljava/lang/Object;

    .line 249
    .line 250
    invoke-static {v2, v5, v11}, LG/b;->j(ILW/L;Ljava/lang/Object;)I

    .line 251
    .line 252
    .line 253
    move-result v11

    .line 254
    if-eq v2, v11, :cond_c

    .line 255
    .line 256
    move/from16 v29, v12

    .line 257
    .line 258
    iget-object v12, v6, LX/M;->b:Lz0/A0;

    .line 259
    .line 260
    invoke-virtual {v12, v11}, Lz0/q1;->f(I)V

    .line 261
    .line 262
    .line 263
    iget-object v6, v6, LX/M;->f:LW/a0;

    .line 264
    .line 265
    invoke-virtual {v6, v2}, LW/a0;->d(I)V

    .line 266
    .line 267
    .line 268
    goto :goto_c

    .line 269
    :cond_c
    move/from16 v29, v12

    .line 270
    .line 271
    :goto_c
    invoke-virtual {v3}, LX/U;->l()I

    .line 272
    .line 273
    .line 274
    invoke-virtual {v3}, LX/U;->m()F

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    invoke-virtual {v3}, LX/d;->o()I

    .line 279
    .line 280
    .line 281
    invoke-virtual/range {v27 .. v27}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 282
    .line 283
    .line 284
    const/4 v6, 0x0

    .line 285
    int-to-float v12, v6

    .line 286
    add-int v6, v28, v26

    .line 287
    .line 288
    move/from16 v27, v2

    .line 289
    .line 290
    int-to-float v2, v6

    .line 291
    mul-float v2, v2, v27

    .line 292
    .line 293
    sub-float v2, v12, v2

    .line 294
    .line 295
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    sget-object v27, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 300
    .line 301
    invoke-static {v7, v1, v9}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 302
    .line 303
    .line 304
    iget-object v1, v3, LX/U;->C:LW/e0;

    .line 305
    .line 306
    iget-object v7, v3, LX/U;->x:LW/k;

    .line 307
    .line 308
    invoke-static {v5, v1, v7}, LW/q;->a(LW/L;LW/e0;LW/k;)Ljava/util/List;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    sget-object v7, LF/l;->a:LF/B;

    .line 313
    .line 314
    move v7, v12

    .line 315
    new-instance v12, LF/B;

    .line 316
    .line 317
    invoke-direct {v12}, LF/B;-><init>()V

    .line 318
    .line 319
    .line 320
    iget-object v9, v0, LX/I;->g:Loi/a;

    .line 321
    .line 322
    invoke-interface {v9}, Loi/a;->invoke()Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v9

    .line 326
    check-cast v9, Ljava/lang/Number;

    .line 327
    .line 328
    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    .line 329
    .line 330
    .line 331
    move-result v9

    .line 332
    if-ltz v10, :cond_d

    .line 333
    .line 334
    goto :goto_d

    .line 335
    :cond_d
    const-string v27, "negative beforeContentPadding"

    .line 336
    .line 337
    invoke-static/range {v27 .. v27}, LR/d;->a(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    :goto_d
    if-ltz v16, :cond_e

    .line 341
    .line 342
    goto :goto_e

    .line 343
    :cond_e
    const-string v27, "negative afterContentPadding"

    .line 344
    .line 345
    invoke-static/range {v27 .. v27}, LR/d;->a(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    :goto_e
    move/from16 v27, v15

    .line 349
    .line 350
    if-gez v6, :cond_f

    .line 351
    .line 352
    const/4 v15, 0x0

    .line 353
    :goto_f
    move-object/from16 v30, v1

    .line 354
    .line 355
    goto :goto_10

    .line 356
    :cond_f
    move v15, v6

    .line 357
    goto :goto_f

    .line 358
    :goto_10
    iget v1, v0, LX/I;->i:I

    .line 359
    .line 360
    if-le v1, v9, :cond_10

    .line 361
    .line 362
    move/from16 v31, v9

    .line 363
    .line 364
    goto :goto_11

    .line 365
    :cond_10
    move/from16 v31, v1

    .line 366
    .line 367
    :goto_11
    iget-object v1, v0, LX/I;->b:LO/D0;

    .line 368
    .line 369
    if-ne v1, v4, :cond_11

    .line 370
    .line 371
    invoke-static/range {v21 .. v22}, LO1/a;->h(J)I

    .line 372
    .line 373
    .line 374
    move-result v32

    .line 375
    move/from16 v50, v32

    .line 376
    .line 377
    move/from16 v32, v2

    .line 378
    .line 379
    move/from16 v2, v50

    .line 380
    .line 381
    goto :goto_12

    .line 382
    :cond_11
    move/from16 v32, v2

    .line 383
    .line 384
    move/from16 v2, v28

    .line 385
    .line 386
    :goto_12
    if-eq v1, v4, :cond_12

    .line 387
    .line 388
    invoke-static/range {v21 .. v22}, LO1/a;->g(J)I

    .line 389
    .line 390
    .line 391
    move-result v4

    .line 392
    :goto_13
    move-object/from16 v25, v1

    .line 393
    .line 394
    const/4 v1, 0x5

    .line 395
    goto :goto_14

    .line 396
    :cond_12
    move/from16 v4, v28

    .line 397
    .line 398
    goto :goto_13

    .line 399
    :goto_14
    invoke-static {v2, v4, v1}, LO1/b;->b(III)J

    .line 400
    .line 401
    .line 402
    move-result-wide v1

    .line 403
    sget-object v33, Lbi/x;->a:Lbi/x;

    .line 404
    .line 405
    sget-object v4, Lbi/y;->a:Lbi/y;

    .line 406
    .line 407
    move-wide/from16 v34, v1

    .line 408
    .line 409
    iget-object v1, v0, LX/I;->j:LP/o$a;

    .line 410
    .line 411
    iget-object v2, v0, LX/I;->k:LNj/G;

    .line 412
    .line 413
    if-gtz v9, :cond_13

    .line 414
    .line 415
    neg-int v5, v10

    .line 416
    add-int v6, v27, v16

    .line 417
    .line 418
    invoke-static/range {v21 .. v22}, LO1/a;->j(J)I

    .line 419
    .line 420
    .line 421
    move-result v0

    .line 422
    invoke-static/range {v21 .. v22}, LO1/a;->i(J)I

    .line 423
    .line 424
    .line 425
    move-result v7

    .line 426
    new-instance v9, LI/V0;

    .line 427
    .line 428
    const/4 v10, 0x3

    .line 429
    invoke-direct {v9, v10}, LI/V0;-><init>(I)V

    .line 430
    .line 431
    .line 432
    add-int v0, v0, v29

    .line 433
    .line 434
    invoke-static {v0, v13, v14}, LO1/b;->g(IJ)I

    .line 435
    .line 436
    .line 437
    move-result v0

    .line 438
    add-int v7, v7, v20

    .line 439
    .line 440
    invoke-static {v7, v13, v14}, LO1/b;->f(IJ)I

    .line 441
    .line 442
    .line 443
    move-result v7

    .line 444
    invoke-interface {v8, v0, v7, v4, v9}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 445
    .line 446
    .line 447
    move-result-object v9

    .line 448
    new-instance v0, LX/J;

    .line 449
    .line 450
    move-object/from16 v11, p1

    .line 451
    .line 452
    move-object v10, v2

    .line 453
    move-object v14, v3

    .line 454
    move-object v15, v8

    .line 455
    move/from16 v3, v16

    .line 456
    .line 457
    move-object/from16 v4, v25

    .line 458
    .line 459
    move/from16 v2, v26

    .line 460
    .line 461
    move/from16 v7, v31

    .line 462
    .line 463
    move-wide/from16 v12, v34

    .line 464
    .line 465
    const/16 v17, 0x1

    .line 466
    .line 467
    move-object v8, v1

    .line 468
    move/from16 v1, v28

    .line 469
    .line 470
    invoke-direct/range {v0 .. v13}, LX/J;-><init>(IIILO/D0;IIILP/o$a;Lm1/b0;LNj/G;LO1/c;J)V

    .line 471
    .line 472
    .line 473
    move-object/from16 v1, p1

    .line 474
    .line 475
    move-object/from16 v49, v14

    .line 476
    .line 477
    move-object/from16 v23, v15

    .line 478
    .line 479
    move/from16 v31, v17

    .line 480
    .line 481
    goto/16 :goto_54

    .line 482
    .line 483
    :cond_13
    move-object/from16 v17, v1

    .line 484
    .line 485
    move-object/from16 v19, v2

    .line 486
    .line 487
    move-object v1, v3

    .line 488
    move-object v2, v8

    .line 489
    move/from16 v3, v26

    .line 490
    .line 491
    move/from16 v8, v31

    .line 492
    .line 493
    const/4 v13, 0x1

    .line 494
    const/16 v26, 0x0

    .line 495
    .line 496
    :goto_15
    if-lez v11, :cond_14

    .line 497
    .line 498
    if-lez v32, :cond_14

    .line 499
    .line 500
    add-int/lit8 v11, v11, -0x1

    .line 501
    .line 502
    sub-int v32, v32, v15

    .line 503
    .line 504
    goto :goto_15

    .line 505
    :cond_14
    mul-int/lit8 v14, v32, -0x1

    .line 506
    .line 507
    if-lt v11, v9, :cond_15

    .line 508
    .line 509
    add-int/lit8 v11, v9, -0x1

    .line 510
    .line 511
    const/4 v14, 0x0

    .line 512
    :cond_15
    move/from16 v31, v13

    .line 513
    .line 514
    new-instance v13, Lbi/l;

    .line 515
    .line 516
    invoke-direct {v13}, Lbi/l;-><init>()V

    .line 517
    .line 518
    .line 519
    move/from16 v32, v14

    .line 520
    .line 521
    neg-int v14, v10

    .line 522
    if-gez v3, :cond_16

    .line 523
    .line 524
    move/from16 v36, v3

    .line 525
    .line 526
    :goto_16
    move/from16 v37, v14

    .line 527
    .line 528
    goto :goto_17

    .line 529
    :cond_16
    const/16 v36, 0x0

    .line 530
    .line 531
    goto :goto_16

    .line 532
    :goto_17
    add-int v14, v37, v36

    .line 533
    .line 534
    add-int v32, v32, v14

    .line 535
    .line 536
    move/from16 v38, v9

    .line 537
    .line 538
    move/from16 v36, v14

    .line 539
    .line 540
    move/from16 v14, v32

    .line 541
    .line 542
    move/from16 v32, v15

    .line 543
    .line 544
    const/4 v15, 0x0

    .line 545
    :goto_18
    iget-object v9, v0, LX/I;->h:LO0/e$b;

    .line 546
    .line 547
    if-gez v14, :cond_17

    .line 548
    .line 549
    if-lez v11, :cond_17

    .line 550
    .line 551
    add-int/lit8 v11, v11, -0x1

    .line 552
    .line 553
    move/from16 v39, v10

    .line 554
    .line 555
    invoke-interface {v2}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 556
    .line 557
    .line 558
    move-result-object v10

    .line 559
    move-object/from16 v40, v1

    .line 560
    .line 561
    move/from16 v44, v3

    .line 562
    .line 563
    move-object/from16 v47, v4

    .line 564
    .line 565
    move/from16 v46, v8

    .line 566
    .line 567
    move-wide/from16 v42, v21

    .line 568
    .line 569
    move-object/from16 v8, v25

    .line 570
    .line 571
    move-object/from16 v45, v30

    .line 572
    .line 573
    move-wide/from16 v3, v34

    .line 574
    .line 575
    move/from16 v0, v38

    .line 576
    .line 577
    move/from16 v41, v39

    .line 578
    .line 579
    move-object/from16 v1, p1

    .line 580
    .line 581
    move/from16 v22, v6

    .line 582
    .line 583
    move/from16 v21, v7

    .line 584
    .line 585
    move-wide/from16 v6, v23

    .line 586
    .line 587
    move-object/from16 v23, v2

    .line 588
    .line 589
    move v2, v11

    .line 590
    move/from16 v11, v28

    .line 591
    .line 592
    invoke-static/range {v1 .. v12}, LX/H;->a(LW/X;IJLX/F;JLO/D0;LO0/e$b;LO1/n;ILF/B;)LX/l;

    .line 593
    .line 594
    .line 595
    move-result-object v9

    .line 596
    move-wide/from16 v34, v3

    .line 597
    .line 598
    move-object v4, v5

    .line 599
    move-wide v5, v6

    .line 600
    move-object v7, v8

    .line 601
    move v10, v11

    .line 602
    const/4 v1, 0x0

    .line 603
    invoke-virtual {v13, v1, v9}, Lbi/l;->add(ILjava/lang/Object;)V

    .line 604
    .line 605
    .line 606
    iget v1, v9, LX/l;->i:I

    .line 607
    .line 608
    invoke-static {v15, v1}, Ljava/lang/Math;->max(II)I

    .line 609
    .line 610
    .line 611
    move-result v15

    .line 612
    add-int v14, v14, v32

    .line 613
    .line 614
    move/from16 v38, v0

    .line 615
    .line 616
    move v11, v2

    .line 617
    move-object/from16 v25, v7

    .line 618
    .line 619
    move/from16 v28, v10

    .line 620
    .line 621
    move/from16 v7, v21

    .line 622
    .line 623
    move-object/from16 v2, v23

    .line 624
    .line 625
    move-object/from16 v1, v40

    .line 626
    .line 627
    move/from16 v10, v41

    .line 628
    .line 629
    move/from16 v3, v44

    .line 630
    .line 631
    move-object/from16 v30, v45

    .line 632
    .line 633
    move/from16 v8, v46

    .line 634
    .line 635
    const/16 v26, 0x0

    .line 636
    .line 637
    move-object/from16 v0, p0

    .line 638
    .line 639
    move-wide/from16 v23, v5

    .line 640
    .line 641
    move/from16 v6, v22

    .line 642
    .line 643
    move-wide/from16 v21, v42

    .line 644
    .line 645
    move-object v5, v4

    .line 646
    move-object/from16 v4, v47

    .line 647
    .line 648
    goto :goto_18

    .line 649
    :cond_17
    move-object/from16 v40, v1

    .line 650
    .line 651
    move/from16 v44, v3

    .line 652
    .line 653
    move-object/from16 v47, v4

    .line 654
    .line 655
    move-object v4, v5

    .line 656
    move/from16 v46, v8

    .line 657
    .line 658
    move-object v8, v9

    .line 659
    move/from16 v41, v10

    .line 660
    .line 661
    move-wide/from16 v42, v21

    .line 662
    .line 663
    move/from16 v10, v28

    .line 664
    .line 665
    move-object/from16 v45, v30

    .line 666
    .line 667
    move/from16 v0, v38

    .line 668
    .line 669
    move/from16 v22, v6

    .line 670
    .line 671
    move/from16 v21, v7

    .line 672
    .line 673
    move-wide/from16 v5, v23

    .line 674
    .line 675
    move-object/from16 v7, v25

    .line 676
    .line 677
    move-object/from16 v23, v2

    .line 678
    .line 679
    move/from16 v1, v36

    .line 680
    .line 681
    if-ge v14, v1, :cond_18

    .line 682
    .line 683
    move v14, v1

    .line 684
    :cond_18
    sub-int/2addr v14, v1

    .line 685
    add-int v24, v27, v16

    .line 686
    .line 687
    if-gez v24, :cond_19

    .line 688
    .line 689
    const/4 v2, 0x0

    .line 690
    goto :goto_19

    .line 691
    :cond_19
    move/from16 v2, v24

    .line 692
    .line 693
    :goto_19
    neg-int v3, v14

    .line 694
    move/from16 v36, v1

    .line 695
    .line 696
    move v9, v3

    .line 697
    move/from16 v25, v11

    .line 698
    .line 699
    const/16 p0, 0x0

    .line 700
    .line 701
    const/4 v1, 0x0

    .line 702
    :goto_1a
    iget v3, v13, Lbi/l;->c:I

    .line 703
    .line 704
    if-ge v1, v3, :cond_1b

    .line 705
    .line 706
    if-lt v9, v2, :cond_1a

    .line 707
    .line 708
    invoke-virtual {v13, v1}, Lbi/l;->e(I)Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 712
    .line 713
    move v3, v1

    .line 714
    move/from16 v1, v31

    .line 715
    .line 716
    goto :goto_1b

    .line 717
    :cond_1a
    add-int/lit8 v25, v25, 0x1

    .line 718
    .line 719
    add-int v9, v9, v32

    .line 720
    .line 721
    add-int/lit8 v1, v1, 0x1

    .line 722
    .line 723
    move v3, v1

    .line 724
    move/from16 v1, p0

    .line 725
    .line 726
    :goto_1b
    move/from16 p0, v1

    .line 727
    .line 728
    move v1, v3

    .line 729
    goto :goto_1a

    .line 730
    :cond_1b
    move/from16 v26, v14

    .line 731
    .line 732
    move v1, v15

    .line 733
    move/from16 v3, v25

    .line 734
    .line 735
    move/from16 v14, p0

    .line 736
    .line 737
    move v15, v9

    .line 738
    move/from16 v25, v11

    .line 739
    .line 740
    :goto_1c
    if-ge v3, v0, :cond_20

    .line 741
    .line 742
    if-lt v15, v2, :cond_1d

    .line 743
    .line 744
    if-lez v15, :cond_1d

    .line 745
    .line 746
    invoke-virtual {v13}, Lbi/l;->isEmpty()Z

    .line 747
    .line 748
    .line 749
    move-result v9

    .line 750
    if-eqz v9, :cond_1c

    .line 751
    .line 752
    goto :goto_1d

    .line 753
    :cond_1c
    move/from16 v38, v0

    .line 754
    .line 755
    move v0, v3

    .line 756
    move-object v11, v12

    .line 757
    move/from16 p0, v14

    .line 758
    .line 759
    move/from16 v14, v27

    .line 760
    .line 761
    move-wide/from16 v2, v34

    .line 762
    .line 763
    move v12, v1

    .line 764
    goto/16 :goto_20

    .line 765
    .line 766
    :cond_1d
    :goto_1d
    invoke-interface/range {v23 .. v23}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 767
    .line 768
    .line 769
    move-result-object v9

    .line 770
    move/from16 v38, v0

    .line 771
    .line 772
    move/from16 v28, v2

    .line 773
    .line 774
    move-object v11, v12

    .line 775
    move/from16 p0, v14

    .line 776
    .line 777
    move/from16 v14, v36

    .line 778
    .line 779
    move-object/from16 v0, p1

    .line 780
    .line 781
    move v12, v1

    .line 782
    move v1, v3

    .line 783
    move-wide/from16 v2, v34

    .line 784
    .line 785
    invoke-static/range {v0 .. v11}, LX/H;->a(LW/X;IJLX/F;JLO/D0;LO0/e$b;LO1/n;ILF/B;)LX/l;

    .line 786
    .line 787
    .line 788
    move-result-object v9

    .line 789
    move v0, v1

    .line 790
    add-int/lit8 v1, v38, -0x1

    .line 791
    .line 792
    if-ne v0, v1, :cond_1e

    .line 793
    .line 794
    move/from16 v30, v10

    .line 795
    .line 796
    goto :goto_1e

    .line 797
    :cond_1e
    move/from16 v30, v32

    .line 798
    .line 799
    :goto_1e
    add-int v15, v15, v30

    .line 800
    .line 801
    if-gt v15, v14, :cond_1f

    .line 802
    .line 803
    if-eq v0, v1, :cond_1f

    .line 804
    .line 805
    add-int/lit8 v1, v0, 0x1

    .line 806
    .line 807
    sub-int v26, v26, v32

    .line 808
    .line 809
    sget-object v9, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 810
    .line 811
    move/from16 v25, v1

    .line 812
    .line 813
    move v1, v12

    .line 814
    move/from16 v9, v31

    .line 815
    .line 816
    goto :goto_1f

    .line 817
    :cond_1f
    iget v1, v9, LX/l;->i:I

    .line 818
    .line 819
    invoke-static {v12, v1}, Ljava/lang/Math;->max(II)I

    .line 820
    .line 821
    .line 822
    move-result v1

    .line 823
    invoke-virtual {v13, v9}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 824
    .line 825
    .line 826
    move/from16 v9, p0

    .line 827
    .line 828
    :goto_1f
    add-int/lit8 v0, v0, 0x1

    .line 829
    .line 830
    move-wide/from16 v34, v2

    .line 831
    .line 832
    move-object v12, v11

    .line 833
    move/from16 v36, v14

    .line 834
    .line 835
    move/from16 v2, v28

    .line 836
    .line 837
    move v3, v0

    .line 838
    move v14, v9

    .line 839
    move/from16 v0, v38

    .line 840
    .line 841
    goto :goto_1c

    .line 842
    :cond_20
    move/from16 v38, v0

    .line 843
    .line 844
    move v0, v3

    .line 845
    move-object v11, v12

    .line 846
    move/from16 p0, v14

    .line 847
    .line 848
    move-wide/from16 v2, v34

    .line 849
    .line 850
    move v12, v1

    .line 851
    move/from16 v14, v27

    .line 852
    .line 853
    :goto_20
    if-ge v15, v14, :cond_23

    .line 854
    .line 855
    sub-int v1, v14, v15

    .line 856
    .line 857
    sub-int v26, v26, v1

    .line 858
    .line 859
    add-int/2addr v15, v1

    .line 860
    move/from16 v1, v26

    .line 861
    .line 862
    move/from16 v9, v41

    .line 863
    .line 864
    :goto_21
    if-ge v1, v9, :cond_21

    .line 865
    .line 866
    if-lez v25, :cond_21

    .line 867
    .line 868
    add-int/lit8 v25, v25, -0x1

    .line 869
    .line 870
    move/from16 v39, v9

    .line 871
    .line 872
    invoke-interface/range {v23 .. v23}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 873
    .line 874
    .line 875
    move-result-object v9

    .line 876
    move/from16 v27, v1

    .line 877
    .line 878
    move/from16 v26, v15

    .line 879
    .line 880
    move/from16 v1, v25

    .line 881
    .line 882
    move v15, v0

    .line 883
    move-object/from16 v0, p1

    .line 884
    .line 885
    invoke-static/range {v0 .. v11}, LX/H;->a(LW/X;IJLX/F;JLO/D0;LO0/e$b;LO1/n;ILF/B;)LX/l;

    .line 886
    .line 887
    .line 888
    move-result-object v9

    .line 889
    const/4 v0, 0x0

    .line 890
    invoke-virtual {v13, v0, v9}, Lbi/l;->add(ILjava/lang/Object;)V

    .line 891
    .line 892
    .line 893
    iget v0, v9, LX/l;->i:I

    .line 894
    .line 895
    invoke-static {v12, v0}, Ljava/lang/Math;->max(II)I

    .line 896
    .line 897
    .line 898
    move-result v12

    .line 899
    add-int v0, v27, v32

    .line 900
    .line 901
    move/from16 v25, v1

    .line 902
    .line 903
    move/from16 v9, v39

    .line 904
    .line 905
    move v1, v0

    .line 906
    move v0, v15

    .line 907
    move/from16 v15, v26

    .line 908
    .line 909
    goto :goto_21

    .line 910
    :cond_21
    move/from16 v27, v1

    .line 911
    .line 912
    move/from16 v39, v9

    .line 913
    .line 914
    move/from16 v26, v15

    .line 915
    .line 916
    move v15, v0

    .line 917
    if-gez v27, :cond_22

    .line 918
    .line 919
    add-int v0, v26, v27

    .line 920
    .line 921
    const/4 v1, 0x0

    .line 922
    goto :goto_22

    .line 923
    :cond_22
    move/from16 v0, v26

    .line 924
    .line 925
    move/from16 v1, v27

    .line 926
    .line 927
    goto :goto_22

    .line 928
    :cond_23
    move v9, v15

    .line 929
    move/from16 v39, v41

    .line 930
    .line 931
    move v15, v0

    .line 932
    move v0, v9

    .line 933
    move/from16 v1, v26

    .line 934
    .line 935
    :goto_22
    if-ltz v1, :cond_24

    .line 936
    .line 937
    goto :goto_23

    .line 938
    :cond_24
    const-string v9, "invalid currentFirstPageScrollOffset"

    .line 939
    .line 940
    invoke-static {v9}, LR/d;->a(Ljava/lang/String;)V

    .line 941
    .line 942
    .line 943
    :goto_23
    neg-int v9, v1

    .line 944
    invoke-virtual {v13}, Lbi/l;->first()Ljava/lang/Object;

    .line 945
    .line 946
    .line 947
    move-result-object v26

    .line 948
    check-cast v26, LX/l;

    .line 949
    .line 950
    move/from16 v27, v12

    .line 951
    .line 952
    move/from16 v12, v44

    .line 953
    .line 954
    move/from16 v28, v0

    .line 955
    .line 956
    if-gtz v39, :cond_28

    .line 957
    .line 958
    if-gez v12, :cond_25

    .line 959
    .line 960
    goto :goto_24

    .line 961
    :cond_25
    move-wide/from16 v34, v2

    .line 962
    .line 963
    :cond_26
    move/from16 v3, v32

    .line 964
    .line 965
    :cond_27
    move-object/from16 v0, v26

    .line 966
    .line 967
    move/from16 v26, v1

    .line 968
    .line 969
    goto :goto_26

    .line 970
    :cond_28
    :goto_24
    invoke-virtual {v13}, Lbi/l;->d()I

    .line 971
    .line 972
    .line 973
    move-result v0

    .line 974
    move-wide/from16 v34, v2

    .line 975
    .line 976
    const/4 v2, 0x0

    .line 977
    :goto_25
    if-ge v2, v0, :cond_26

    .line 978
    .line 979
    if-eqz v1, :cond_26

    .line 980
    .line 981
    move/from16 v3, v32

    .line 982
    .line 983
    if-gt v3, v1, :cond_27

    .line 984
    .line 985
    move/from16 v30, v0

    .line 986
    .line 987
    invoke-static {v13}, Lbi/o;->s(Ljava/util/List;)I

    .line 988
    .line 989
    .line 990
    move-result v0

    .line 991
    if-eq v2, v0, :cond_27

    .line 992
    .line 993
    sub-int/2addr v1, v3

    .line 994
    add-int/lit8 v2, v2, 0x1

    .line 995
    .line 996
    invoke-virtual {v13, v2}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 997
    .line 998
    .line 999
    move-result-object v0

    .line 1000
    move-object/from16 v26, v0

    .line 1001
    .line 1002
    check-cast v26, LX/l;

    .line 1003
    .line 1004
    move/from16 v32, v3

    .line 1005
    .line 1006
    move/from16 v0, v30

    .line 1007
    .line 1008
    goto :goto_25

    .line 1009
    :goto_26
    sub-int v1, v25, v46

    .line 1010
    .line 1011
    const/4 v2, 0x0

    .line 1012
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 1013
    .line 1014
    .line 1015
    move-result v1

    .line 1016
    add-int/lit8 v2, v25, -0x1

    .line 1017
    .line 1018
    if-gt v1, v2, :cond_2b

    .line 1019
    .line 1020
    const/16 v25, 0x0

    .line 1021
    .line 1022
    :goto_27
    if-nez v25, :cond_29

    .line 1023
    .line 1024
    new-instance v25, Ljava/util/ArrayList;

    .line 1025
    .line 1026
    invoke-direct/range {v25 .. v25}, Ljava/util/ArrayList;-><init>()V

    .line 1027
    .line 1028
    .line 1029
    :cond_29
    move/from16 v30, v15

    .line 1030
    .line 1031
    move-object/from16 v15, v25

    .line 1032
    .line 1033
    move/from16 v25, v9

    .line 1034
    .line 1035
    invoke-interface/range {v23 .. v23}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v9

    .line 1039
    move/from16 v48, v3

    .line 1040
    .line 1041
    move/from16 v44, v12

    .line 1042
    .line 1043
    move-object/from16 v32, v13

    .line 1044
    .line 1045
    move/from16 v12, v46

    .line 1046
    .line 1047
    move-object v13, v0

    .line 1048
    move-object/from16 v0, p1

    .line 1049
    .line 1050
    move/from16 v50, v14

    .line 1051
    .line 1052
    move v14, v1

    .line 1053
    move v1, v2

    .line 1054
    move-wide/from16 v2, v34

    .line 1055
    .line 1056
    move/from16 v34, v50

    .line 1057
    .line 1058
    invoke-static/range {v0 .. v11}, LX/H;->a(LW/X;IJLX/F;JLO/D0;LO0/e$b;LO1/n;ILF/B;)LX/l;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v9

    .line 1062
    invoke-interface {v15, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1063
    .line 1064
    .line 1065
    if-eq v1, v14, :cond_2a

    .line 1066
    .line 1067
    add-int/lit8 v0, v1, -0x1

    .line 1068
    .line 1069
    move/from16 v46, v12

    .line 1070
    .line 1071
    move v1, v14

    .line 1072
    move/from16 v9, v25

    .line 1073
    .line 1074
    move/from16 v14, v34

    .line 1075
    .line 1076
    move/from16 v12, v44

    .line 1077
    .line 1078
    move-wide/from16 v34, v2

    .line 1079
    .line 1080
    move-object/from16 v25, v15

    .line 1081
    .line 1082
    move/from16 v15, v30

    .line 1083
    .line 1084
    move/from16 v3, v48

    .line 1085
    .line 1086
    move v2, v0

    .line 1087
    move-object v0, v13

    .line 1088
    move-object/from16 v13, v32

    .line 1089
    .line 1090
    goto :goto_27

    .line 1091
    :cond_2a
    move-object v9, v15

    .line 1092
    :goto_28
    move-object/from16 v15, v45

    .line 1093
    .line 1094
    goto :goto_29

    .line 1095
    :cond_2b
    move/from16 v48, v3

    .line 1096
    .line 1097
    move/from16 v25, v9

    .line 1098
    .line 1099
    move/from16 v44, v12

    .line 1100
    .line 1101
    move-object/from16 v32, v13

    .line 1102
    .line 1103
    move/from16 v30, v15

    .line 1104
    .line 1105
    move-wide/from16 v2, v34

    .line 1106
    .line 1107
    move/from16 v12, v46

    .line 1108
    .line 1109
    move-object v13, v0

    .line 1110
    move/from16 v34, v14

    .line 1111
    .line 1112
    move v14, v1

    .line 1113
    const/4 v9, 0x0

    .line 1114
    goto :goto_28

    .line 1115
    :goto_29
    move-object/from16 v35, v15

    .line 1116
    .line 1117
    check-cast v35, Ljava/util/Collection;

    .line 1118
    .line 1119
    invoke-interface/range {v35 .. v35}, Ljava/util/Collection;->size()I

    .line 1120
    .line 1121
    .line 1122
    move-result v0

    .line 1123
    const/4 v1, 0x0

    .line 1124
    :goto_2a
    if-ge v1, v0, :cond_2e

    .line 1125
    .line 1126
    invoke-interface {v15, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v36

    .line 1130
    check-cast v36, Ljava/lang/Number;

    .line 1131
    .line 1132
    move/from16 v39, v0

    .line 1133
    .line 1134
    invoke-virtual/range {v36 .. v36}, Ljava/lang/Number;->intValue()I

    .line 1135
    .line 1136
    .line 1137
    move-result v0

    .line 1138
    if-ge v0, v14, :cond_2d

    .line 1139
    .line 1140
    if-nez v9, :cond_2c

    .line 1141
    .line 1142
    new-instance v9, Ljava/util/ArrayList;

    .line 1143
    .line 1144
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 1145
    .line 1146
    .line 1147
    :cond_2c
    invoke-interface/range {v23 .. v23}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 1148
    .line 1149
    .line 1150
    move-result-object v36

    .line 1151
    move/from16 v41, v14

    .line 1152
    .line 1153
    move-object v14, v9

    .line 1154
    move-object/from16 v9, v36

    .line 1155
    .line 1156
    move/from16 v36, v1

    .line 1157
    .line 1158
    move v1, v0

    .line 1159
    move-object/from16 v0, p1

    .line 1160
    .line 1161
    invoke-static/range {v0 .. v11}, LX/H;->a(LW/X;IJLX/F;JLO/D0;LO0/e$b;LO1/n;ILF/B;)LX/l;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v1

    .line 1165
    invoke-interface {v14, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1166
    .line 1167
    .line 1168
    move-object v9, v14

    .line 1169
    goto :goto_2b

    .line 1170
    :cond_2d
    move/from16 v36, v1

    .line 1171
    .line 1172
    move/from16 v41, v14

    .line 1173
    .line 1174
    :goto_2b
    add-int/lit8 v1, v36, 0x1

    .line 1175
    .line 1176
    move/from16 v0, v39

    .line 1177
    .line 1178
    move/from16 v14, v41

    .line 1179
    .line 1180
    goto :goto_2a

    .line 1181
    :cond_2e
    if-nez v9, :cond_2f

    .line 1182
    .line 1183
    move-object/from16 v14, v33

    .line 1184
    .line 1185
    goto :goto_2c

    .line 1186
    :cond_2f
    move-object v14, v9

    .line 1187
    :goto_2c
    move-object/from16 v36, v14

    .line 1188
    .line 1189
    check-cast v36, Ljava/util/Collection;

    .line 1190
    .line 1191
    invoke-interface/range {v36 .. v36}, Ljava/util/Collection;->size()I

    .line 1192
    .line 1193
    .line 1194
    move-result v0

    .line 1195
    move/from16 v1, v27

    .line 1196
    .line 1197
    const/4 v9, 0x0

    .line 1198
    :goto_2d
    if-ge v9, v0, :cond_30

    .line 1199
    .line 1200
    invoke-interface {v14, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v27

    .line 1204
    move/from16 v39, v0

    .line 1205
    .line 1206
    move-object/from16 v0, v27

    .line 1207
    .line 1208
    check-cast v0, LX/l;

    .line 1209
    .line 1210
    iget v0, v0, LX/l;->i:I

    .line 1211
    .line 1212
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 1213
    .line 1214
    .line 1215
    move-result v1

    .line 1216
    add-int/lit8 v9, v9, 0x1

    .line 1217
    .line 1218
    move/from16 v0, v39

    .line 1219
    .line 1220
    goto :goto_2d

    .line 1221
    :cond_30
    invoke-virtual/range {v32 .. v32}, Lbi/l;->last()Ljava/lang/Object;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v0

    .line 1225
    check-cast v0, LX/l;

    .line 1226
    .line 1227
    iget v0, v0, LX/l;->a:I

    .line 1228
    .line 1229
    sub-int v9, v38, v0

    .line 1230
    .line 1231
    add-int/lit8 v9, v9, -0x1

    .line 1232
    .line 1233
    invoke-static {v12, v9}, Ljava/lang/Math;->min(II)I

    .line 1234
    .line 1235
    .line 1236
    move-result v9

    .line 1237
    add-int/2addr v9, v0

    .line 1238
    add-int/lit8 v0, v0, 0x1

    .line 1239
    .line 1240
    if-gt v0, v9, :cond_33

    .line 1241
    .line 1242
    const/16 v27, 0x0

    .line 1243
    .line 1244
    :goto_2e
    if-nez v27, :cond_31

    .line 1245
    .line 1246
    new-instance v27, Ljava/util/ArrayList;

    .line 1247
    .line 1248
    invoke-direct/range {v27 .. v27}, Ljava/util/ArrayList;-><init>()V

    .line 1249
    .line 1250
    .line 1251
    :cond_31
    move/from16 v46, v12

    .line 1252
    .line 1253
    move-object/from16 v12, v27

    .line 1254
    .line 1255
    move/from16 v27, v9

    .line 1256
    .line 1257
    invoke-interface/range {v23 .. v23}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v9

    .line 1261
    move-object/from16 v39, v14

    .line 1262
    .line 1263
    move/from16 v14, v27

    .line 1264
    .line 1265
    move/from16 v27, v1

    .line 1266
    .line 1267
    move v1, v0

    .line 1268
    move-object/from16 v0, p1

    .line 1269
    .line 1270
    invoke-static/range {v0 .. v11}, LX/H;->a(LW/X;IJLX/F;JLO/D0;LO0/e$b;LO1/n;ILF/B;)LX/l;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v9

    .line 1274
    invoke-interface {v12, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1275
    .line 1276
    .line 1277
    if-eq v1, v14, :cond_32

    .line 1278
    .line 1279
    add-int/lit8 v0, v1, 0x1

    .line 1280
    .line 1281
    move v9, v14

    .line 1282
    move/from16 v1, v27

    .line 1283
    .line 1284
    move-object/from16 v14, v39

    .line 1285
    .line 1286
    move-object/from16 v27, v12

    .line 1287
    .line 1288
    move/from16 v12, v46

    .line 1289
    .line 1290
    goto :goto_2e

    .line 1291
    :cond_32
    move-object v9, v12

    .line 1292
    goto :goto_2f

    .line 1293
    :cond_33
    move/from16 v27, v1

    .line 1294
    .line 1295
    move/from16 v46, v12

    .line 1296
    .line 1297
    move-object/from16 v39, v14

    .line 1298
    .line 1299
    move v14, v9

    .line 1300
    const/4 v9, 0x0

    .line 1301
    :goto_2f
    invoke-interface/range {v35 .. v35}, Ljava/util/Collection;->size()I

    .line 1302
    .line 1303
    .line 1304
    move-result v12

    .line 1305
    const/4 v0, 0x0

    .line 1306
    :goto_30
    if-ge v0, v12, :cond_37

    .line 1307
    .line 1308
    invoke-interface {v15, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1309
    .line 1310
    .line 1311
    move-result-object v1

    .line 1312
    check-cast v1, Ljava/lang/Number;

    .line 1313
    .line 1314
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 1315
    .line 1316
    .line 1317
    move-result v1

    .line 1318
    move/from16 v35, v0

    .line 1319
    .line 1320
    add-int/lit8 v0, v14, 0x1

    .line 1321
    .line 1322
    if-gt v0, v1, :cond_36

    .line 1323
    .line 1324
    move/from16 v0, v38

    .line 1325
    .line 1326
    if-ge v1, v0, :cond_35

    .line 1327
    .line 1328
    if-nez v9, :cond_34

    .line 1329
    .line 1330
    new-instance v9, Ljava/util/ArrayList;

    .line 1331
    .line 1332
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 1333
    .line 1334
    .line 1335
    :cond_34
    invoke-interface/range {v23 .. v23}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 1336
    .line 1337
    .line 1338
    move-result-object v38

    .line 1339
    move/from16 v41, v14

    .line 1340
    .line 1341
    move-object v14, v9

    .line 1342
    move-object/from16 v9, v38

    .line 1343
    .line 1344
    move/from16 v38, v41

    .line 1345
    .line 1346
    move/from16 v41, v12

    .line 1347
    .line 1348
    move v12, v0

    .line 1349
    move-object/from16 v0, p1

    .line 1350
    .line 1351
    invoke-static/range {v0 .. v11}, LX/H;->a(LW/X;IJLX/F;JLO/D0;LO0/e$b;LO1/n;ILF/B;)LX/l;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v1

    .line 1355
    move-wide/from16 v50, v2

    .line 1356
    .line 1357
    move-object v3, v8

    .line 1358
    move/from16 v8, v21

    .line 1359
    .line 1360
    move/from16 v2, v22

    .line 1361
    .line 1362
    move-wide/from16 v21, v50

    .line 1363
    .line 1364
    invoke-interface {v14, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1365
    .line 1366
    .line 1367
    move-object v9, v14

    .line 1368
    goto :goto_32

    .line 1369
    :cond_35
    move/from16 v41, v12

    .line 1370
    .line 1371
    move v12, v0

    .line 1372
    move/from16 v38, v14

    .line 1373
    .line 1374
    move-object/from16 v0, p1

    .line 1375
    .line 1376
    :goto_31
    move-wide/from16 v50, v2

    .line 1377
    .line 1378
    move-object v3, v8

    .line 1379
    move/from16 v8, v21

    .line 1380
    .line 1381
    move/from16 v2, v22

    .line 1382
    .line 1383
    move-wide/from16 v21, v50

    .line 1384
    .line 1385
    goto :goto_32

    .line 1386
    :cond_36
    move/from16 v41, v12

    .line 1387
    .line 1388
    move/from16 v12, v38

    .line 1389
    .line 1390
    move-object/from16 v0, p1

    .line 1391
    .line 1392
    move/from16 v38, v14

    .line 1393
    .line 1394
    goto :goto_31

    .line 1395
    :goto_32
    add-int/lit8 v1, v35, 0x1

    .line 1396
    .line 1397
    move v0, v1

    .line 1398
    move/from16 v14, v38

    .line 1399
    .line 1400
    move/from16 v38, v12

    .line 1401
    .line 1402
    move/from16 v12, v41

    .line 1403
    .line 1404
    move-wide/from16 v50, v21

    .line 1405
    .line 1406
    move/from16 v22, v2

    .line 1407
    .line 1408
    move/from16 v21, v8

    .line 1409
    .line 1410
    move-object v8, v3

    .line 1411
    move-wide/from16 v2, v50

    .line 1412
    .line 1413
    goto :goto_30

    .line 1414
    :cond_37
    move-object/from16 v0, p1

    .line 1415
    .line 1416
    move/from16 v8, v21

    .line 1417
    .line 1418
    move/from16 v12, v38

    .line 1419
    .line 1420
    move-wide/from16 v50, v2

    .line 1421
    .line 1422
    move/from16 v2, v22

    .line 1423
    .line 1424
    move-wide/from16 v21, v50

    .line 1425
    .line 1426
    if-nez v9, :cond_38

    .line 1427
    .line 1428
    move-object/from16 v9, v33

    .line 1429
    .line 1430
    :cond_38
    move-object v1, v9

    .line 1431
    check-cast v1, Ljava/util/Collection;

    .line 1432
    .line 1433
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 1434
    .line 1435
    .line 1436
    move-result v3

    .line 1437
    move/from16 v4, v27

    .line 1438
    .line 1439
    const/4 v5, 0x0

    .line 1440
    :goto_33
    if-ge v5, v3, :cond_39

    .line 1441
    .line 1442
    invoke-interface {v9, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1443
    .line 1444
    .line 1445
    move-result-object v6

    .line 1446
    check-cast v6, LX/l;

    .line 1447
    .line 1448
    iget v6, v6, LX/l;->i:I

    .line 1449
    .line 1450
    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    .line 1451
    .line 1452
    .line 1453
    move-result v4

    .line 1454
    add-int/lit8 v5, v5, 0x1

    .line 1455
    .line 1456
    goto :goto_33

    .line 1457
    :cond_39
    invoke-virtual/range {v32 .. v32}, Lbi/l;->first()Ljava/lang/Object;

    .line 1458
    .line 1459
    .line 1460
    move-result-object v3

    .line 1461
    invoke-static {v13, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1462
    .line 1463
    .line 1464
    move-result v3

    .line 1465
    if-eqz v3, :cond_3a

    .line 1466
    .line 1467
    invoke-interface/range {v39 .. v39}, Ljava/util/List;->isEmpty()Z

    .line 1468
    .line 1469
    .line 1470
    move-result v3

    .line 1471
    if-eqz v3, :cond_3a

    .line 1472
    .line 1473
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 1474
    .line 1475
    .line 1476
    move-result v3

    .line 1477
    if-eqz v3, :cond_3a

    .line 1478
    .line 1479
    move/from16 v6, v31

    .line 1480
    .line 1481
    goto :goto_34

    .line 1482
    :cond_3a
    const/4 v6, 0x0

    .line 1483
    :goto_34
    sget-object v3, LO/D0;->Vertical:LO/D0;

    .line 1484
    .line 1485
    if-ne v7, v3, :cond_3b

    .line 1486
    .line 1487
    move v5, v4

    .line 1488
    :goto_35
    move-wide/from16 v14, v42

    .line 1489
    .line 1490
    goto :goto_36

    .line 1491
    :cond_3b
    move/from16 v5, v28

    .line 1492
    .line 1493
    goto :goto_35

    .line 1494
    :goto_36
    invoke-static {v5, v14, v15}, LO1/b;->g(IJ)I

    .line 1495
    .line 1496
    .line 1497
    move-result v11

    .line 1498
    if-ne v7, v3, :cond_3c

    .line 1499
    .line 1500
    move/from16 v4, v28

    .line 1501
    .line 1502
    :cond_3c
    invoke-static {v4, v14, v15}, LO1/b;->f(IJ)I

    .line 1503
    .line 1504
    .line 1505
    move-result v14

    .line 1506
    if-ne v7, v3, :cond_3d

    .line 1507
    .line 1508
    move v3, v2

    .line 1509
    move v2, v14

    .line 1510
    :goto_37
    move/from16 v15, v34

    .line 1511
    .line 1512
    goto :goto_38

    .line 1513
    :cond_3d
    move v3, v2

    .line 1514
    move v2, v11

    .line 1515
    goto :goto_37

    .line 1516
    :goto_38
    invoke-static {v2, v15}, Ljava/lang/Math;->min(II)I

    .line 1517
    .line 1518
    .line 1519
    move-result v4

    .line 1520
    move/from16 v5, v28

    .line 1521
    .line 1522
    if-ge v5, v4, :cond_3e

    .line 1523
    .line 1524
    move/from16 v4, v31

    .line 1525
    .line 1526
    goto :goto_39

    .line 1527
    :cond_3e
    const/4 v4, 0x0

    .line 1528
    :goto_39
    if-eqz v4, :cond_40

    .line 1529
    .line 1530
    if-nez v25, :cond_3f

    .line 1531
    .line 1532
    goto :goto_3a

    .line 1533
    :cond_3f
    move-object/from16 v27, v1

    .line 1534
    .line 1535
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1536
    .line 1537
    move/from16 v28, v3

    .line 1538
    .line 1539
    const-string v3, "non-zero pagesScrollOffset="

    .line 1540
    .line 1541
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1542
    .line 1543
    .line 1544
    move/from16 v3, v25

    .line 1545
    .line 1546
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1547
    .line 1548
    .line 1549
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1550
    .line 1551
    .line 1552
    move-result-object v1

    .line 1553
    invoke-static {v1}, LR/d;->c(Ljava/lang/String;)V

    .line 1554
    .line 1555
    .line 1556
    goto :goto_3b

    .line 1557
    :cond_40
    :goto_3a
    move-object/from16 v27, v1

    .line 1558
    .line 1559
    move/from16 v28, v3

    .line 1560
    .line 1561
    move/from16 v3, v25

    .line 1562
    .line 1563
    :goto_3b
    new-instance v1, Ljava/util/ArrayList;

    .line 1564
    .line 1565
    invoke-virtual/range {v32 .. v32}, Lbi/l;->d()I

    .line 1566
    .line 1567
    .line 1568
    move-result v25

    .line 1569
    invoke-interface/range {v39 .. v39}, Ljava/util/List;->size()I

    .line 1570
    .line 1571
    .line 1572
    move-result v34

    .line 1573
    add-int v34, v34, v25

    .line 1574
    .line 1575
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 1576
    .line 1577
    .line 1578
    move-result v25

    .line 1579
    move/from16 v35, v3

    .line 1580
    .line 1581
    add-int v3, v25, v34

    .line 1582
    .line 1583
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 1584
    .line 1585
    .line 1586
    if-eqz v4, :cond_48

    .line 1587
    .line 1588
    invoke-interface/range {v39 .. v39}, Ljava/util/List;->isEmpty()Z

    .line 1589
    .line 1590
    .line 1591
    move-result v3

    .line 1592
    if-eqz v3, :cond_41

    .line 1593
    .line 1594
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 1595
    .line 1596
    .line 1597
    move-result v3

    .line 1598
    if-eqz v3, :cond_41

    .line 1599
    .line 1600
    goto :goto_3c

    .line 1601
    :cond_41
    const-string v3, "No extra pages"

    .line 1602
    .line 1603
    invoke-static {v3}, LR/d;->a(Ljava/lang/String;)V

    .line 1604
    .line 1605
    .line 1606
    :goto_3c
    invoke-virtual/range {v32 .. v32}, Lbi/l;->d()I

    .line 1607
    .line 1608
    .line 1609
    move-result v3

    .line 1610
    new-array v4, v3, [I

    .line 1611
    .line 1612
    move-object/from16 v25, v1

    .line 1613
    .line 1614
    const/4 v1, 0x0

    .line 1615
    :goto_3d
    if-ge v1, v3, :cond_42

    .line 1616
    .line 1617
    aput v10, v4, v1

    .line 1618
    .line 1619
    add-int/lit8 v1, v1, 0x1

    .line 1620
    .line 1621
    goto :goto_3d

    .line 1622
    :cond_42
    new-array v1, v3, [I

    .line 1623
    .line 1624
    move/from16 v34, v5

    .line 1625
    .line 1626
    move-object/from16 v3, v23

    .line 1627
    .line 1628
    move/from16 v23, v6

    .line 1629
    .line 1630
    move/from16 v6, v44

    .line 1631
    .line 1632
    invoke-interface {v3, v6}, LO1/c;->q1(I)F

    .line 1633
    .line 1634
    .line 1635
    move-result v5

    .line 1636
    move-object/from16 v27, v3

    .line 1637
    .line 1638
    new-instance v3, LS/e$j;

    .line 1639
    .line 1640
    move/from16 v44, v6

    .line 1641
    .line 1642
    move/from16 v38, v8

    .line 1643
    .line 1644
    const/4 v6, 0x0

    .line 1645
    const/4 v8, 0x0

    .line 1646
    invoke-direct {v3, v5, v8, v6}, LS/e$j;-><init>(FZLoi/p;)V

    .line 1647
    .line 1648
    .line 1649
    sget-object v5, LO/D0;->Vertical:LO/D0;

    .line 1650
    .line 1651
    if-ne v7, v5, :cond_43

    .line 1652
    .line 1653
    invoke-virtual {v3, v0, v2, v4, v1}, LS/e$j;->b(LO1/c;I[I[I)V

    .line 1654
    .line 1655
    .line 1656
    move-object v5, v1

    .line 1657
    move-object/from16 v8, v25

    .line 1658
    .line 1659
    move-object/from16 v6, v27

    .line 1660
    .line 1661
    move-object/from16 v25, v7

    .line 1662
    .line 1663
    move/from16 v7, v34

    .line 1664
    .line 1665
    goto :goto_3e

    .line 1666
    :cond_43
    move-object v0, v3

    .line 1667
    move-object v3, v4

    .line 1668
    sget-object v4, LO1/n;->Ltr:LO1/n;

    .line 1669
    .line 1670
    move-object v5, v1

    .line 1671
    move-object/from16 v8, v25

    .line 1672
    .line 1673
    move-object/from16 v6, v27

    .line 1674
    .line 1675
    move-object/from16 v1, p1

    .line 1676
    .line 1677
    move-object/from16 v25, v7

    .line 1678
    .line 1679
    move/from16 v7, v34

    .line 1680
    .line 1681
    invoke-virtual/range {v0 .. v5}, LS/e$j;->c(LO1/c;I[ILO1/n;[I)V

    .line 1682
    .line 1683
    .line 1684
    :goto_3e
    invoke-static {v5}, Lbi/n;->T([I)Lui/f;

    .line 1685
    .line 1686
    .line 1687
    move-result-object v0

    .line 1688
    iget v1, v0, Lui/d;->a:I

    .line 1689
    .line 1690
    iget v2, v0, Lui/d;->b:I

    .line 1691
    .line 1692
    iget v0, v0, Lui/d;->c:I

    .line 1693
    .line 1694
    if-lez v0, :cond_44

    .line 1695
    .line 1696
    if-le v1, v2, :cond_45

    .line 1697
    .line 1698
    :cond_44
    if-gez v0, :cond_47

    .line 1699
    .line 1700
    if-gt v2, v1, :cond_47

    .line 1701
    .line 1702
    :cond_45
    :goto_3f
    aget v3, v5, v1

    .line 1703
    .line 1704
    move-object/from16 v4, v32

    .line 1705
    .line 1706
    invoke-virtual {v4, v1}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 1707
    .line 1708
    .line 1709
    move-result-object v27

    .line 1710
    move/from16 v28, v0

    .line 1711
    .line 1712
    move-object/from16 v0, v27

    .line 1713
    .line 1714
    check-cast v0, LX/l;

    .line 1715
    .line 1716
    invoke-virtual {v0, v3, v11, v14}, LX/l;->c(III)V

    .line 1717
    .line 1718
    .line 1719
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1720
    .line 1721
    .line 1722
    if-eq v1, v2, :cond_46

    .line 1723
    .line 1724
    add-int v1, v1, v28

    .line 1725
    .line 1726
    move-object/from16 v32, v4

    .line 1727
    .line 1728
    move/from16 v0, v28

    .line 1729
    .line 1730
    goto :goto_3f

    .line 1731
    :cond_46
    :goto_40
    move-object/from16 v3, v39

    .line 1732
    .line 1733
    goto :goto_44

    .line 1734
    :cond_47
    move-object/from16 v4, v32

    .line 1735
    .line 1736
    goto :goto_40

    .line 1737
    :cond_48
    move-object/from16 v4, v23

    .line 1738
    .line 1739
    move/from16 v23, v6

    .line 1740
    .line 1741
    move-object v6, v4

    .line 1742
    move-object/from16 v25, v7

    .line 1743
    .line 1744
    move/from16 v38, v8

    .line 1745
    .line 1746
    move-object/from16 v4, v32

    .line 1747
    .line 1748
    move-object v8, v1

    .line 1749
    move v7, v5

    .line 1750
    invoke-interface/range {v36 .. v36}, Ljava/util/Collection;->size()I

    .line 1751
    .line 1752
    .line 1753
    move-result v0

    .line 1754
    move/from16 v1, v35

    .line 1755
    .line 1756
    const/4 v2, 0x0

    .line 1757
    :goto_41
    if-ge v2, v0, :cond_49

    .line 1758
    .line 1759
    move-object/from16 v3, v39

    .line 1760
    .line 1761
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1762
    .line 1763
    .line 1764
    move-result-object v5

    .line 1765
    check-cast v5, LX/l;

    .line 1766
    .line 1767
    sub-int v1, v1, v28

    .line 1768
    .line 1769
    invoke-virtual {v5, v1, v11, v14}, LX/l;->c(III)V

    .line 1770
    .line 1771
    .line 1772
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1773
    .line 1774
    .line 1775
    add-int/lit8 v2, v2, 0x1

    .line 1776
    .line 1777
    goto :goto_41

    .line 1778
    :cond_49
    move-object/from16 v3, v39

    .line 1779
    .line 1780
    invoke-virtual {v4}, Lbi/l;->d()I

    .line 1781
    .line 1782
    .line 1783
    move-result v0

    .line 1784
    move/from16 v1, v35

    .line 1785
    .line 1786
    const/4 v2, 0x0

    .line 1787
    :goto_42
    if-ge v2, v0, :cond_4a

    .line 1788
    .line 1789
    invoke-virtual {v4, v2}, Lbi/l;->get(I)Ljava/lang/Object;

    .line 1790
    .line 1791
    .line 1792
    move-result-object v5

    .line 1793
    check-cast v5, LX/l;

    .line 1794
    .line 1795
    invoke-virtual {v5, v1, v11, v14}, LX/l;->c(III)V

    .line 1796
    .line 1797
    .line 1798
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1799
    .line 1800
    .line 1801
    add-int v1, v1, v28

    .line 1802
    .line 1803
    add-int/lit8 v2, v2, 0x1

    .line 1804
    .line 1805
    goto :goto_42

    .line 1806
    :cond_4a
    invoke-interface/range {v27 .. v27}, Ljava/util/Collection;->size()I

    .line 1807
    .line 1808
    .line 1809
    move-result v0

    .line 1810
    const/4 v2, 0x0

    .line 1811
    :goto_43
    if-ge v2, v0, :cond_4b

    .line 1812
    .line 1813
    invoke-interface {v9, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1814
    .line 1815
    .line 1816
    move-result-object v5

    .line 1817
    check-cast v5, LX/l;

    .line 1818
    .line 1819
    invoke-virtual {v5, v1, v11, v14}, LX/l;->c(III)V

    .line 1820
    .line 1821
    .line 1822
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1823
    .line 1824
    .line 1825
    add-int v1, v1, v28

    .line 1826
    .line 1827
    add-int/lit8 v2, v2, 0x1

    .line 1828
    .line 1829
    goto :goto_43

    .line 1830
    :cond_4b
    :goto_44
    if-eqz v23, :cond_4d

    .line 1831
    .line 1832
    move-object v1, v8

    .line 1833
    :cond_4c
    move-object/from16 v39, v3

    .line 1834
    .line 1835
    goto :goto_46

    .line 1836
    :cond_4d
    new-instance v1, Ljava/util/ArrayList;

    .line 1837
    .line 1838
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 1839
    .line 1840
    .line 1841
    move-result v0

    .line 1842
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 1843
    .line 1844
    .line 1845
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 1846
    .line 1847
    .line 1848
    move-result v0

    .line 1849
    const/4 v2, 0x0

    .line 1850
    :goto_45
    if-ge v2, v0, :cond_4c

    .line 1851
    .line 1852
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1853
    .line 1854
    .line 1855
    move-result-object v5

    .line 1856
    move/from16 v23, v0

    .line 1857
    .line 1858
    move-object v0, v5

    .line 1859
    check-cast v0, LX/l;

    .line 1860
    .line 1861
    move/from16 v27, v2

    .line 1862
    .line 1863
    iget v2, v0, LX/l;->a:I

    .line 1864
    .line 1865
    invoke-virtual {v4}, Lbi/l;->first()Ljava/lang/Object;

    .line 1866
    .line 1867
    .line 1868
    move-result-object v28

    .line 1869
    move-object/from16 v39, v3

    .line 1870
    .line 1871
    move-object/from16 v3, v28

    .line 1872
    .line 1873
    check-cast v3, LX/l;

    .line 1874
    .line 1875
    iget v3, v3, LX/l;->a:I

    .line 1876
    .line 1877
    if-lt v2, v3, :cond_4e

    .line 1878
    .line 1879
    invoke-virtual {v4}, Lbi/l;->last()Ljava/lang/Object;

    .line 1880
    .line 1881
    .line 1882
    move-result-object v2

    .line 1883
    check-cast v2, LX/l;

    .line 1884
    .line 1885
    iget v2, v2, LX/l;->a:I

    .line 1886
    .line 1887
    iget v0, v0, LX/l;->a:I

    .line 1888
    .line 1889
    if-gt v0, v2, :cond_4e

    .line 1890
    .line 1891
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1892
    .line 1893
    .line 1894
    :cond_4e
    add-int/lit8 v2, v27, 0x1

    .line 1895
    .line 1896
    move/from16 v0, v23

    .line 1897
    .line 1898
    move-object/from16 v3, v39

    .line 1899
    .line 1900
    goto :goto_45

    .line 1901
    :goto_46
    invoke-interface/range {v39 .. v39}, Ljava/util/List;->isEmpty()Z

    .line 1902
    .line 1903
    .line 1904
    move-result v0

    .line 1905
    if-eqz v0, :cond_4f

    .line 1906
    .line 1907
    move-object/from16 v0, v33

    .line 1908
    .line 1909
    goto :goto_48

    .line 1910
    :cond_4f
    new-instance v0, Ljava/util/ArrayList;

    .line 1911
    .line 1912
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 1913
    .line 1914
    .line 1915
    move-result v2

    .line 1916
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 1917
    .line 1918
    .line 1919
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 1920
    .line 1921
    .line 1922
    move-result v2

    .line 1923
    const/4 v3, 0x0

    .line 1924
    :goto_47
    if-ge v3, v2, :cond_51

    .line 1925
    .line 1926
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1927
    .line 1928
    .line 1929
    move-result-object v5

    .line 1930
    move/from16 v23, v2

    .line 1931
    .line 1932
    move-object v2, v5

    .line 1933
    check-cast v2, LX/l;

    .line 1934
    .line 1935
    iget v2, v2, LX/l;->a:I

    .line 1936
    .line 1937
    invoke-virtual {v4}, Lbi/l;->first()Ljava/lang/Object;

    .line 1938
    .line 1939
    .line 1940
    move-result-object v27

    .line 1941
    move/from16 v28, v3

    .line 1942
    .line 1943
    move-object/from16 v3, v27

    .line 1944
    .line 1945
    check-cast v3, LX/l;

    .line 1946
    .line 1947
    iget v3, v3, LX/l;->a:I

    .line 1948
    .line 1949
    if-ge v2, v3, :cond_50

    .line 1950
    .line 1951
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1952
    .line 1953
    .line 1954
    :cond_50
    add-int/lit8 v3, v28, 0x1

    .line 1955
    .line 1956
    move/from16 v2, v23

    .line 1957
    .line 1958
    goto :goto_47

    .line 1959
    :cond_51
    :goto_48
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 1960
    .line 1961
    .line 1962
    move-result v2

    .line 1963
    if-eqz v2, :cond_52

    .line 1964
    .line 1965
    :goto_49
    move-object/from16 v23, v0

    .line 1966
    .line 1967
    goto :goto_4b

    .line 1968
    :cond_52
    new-instance v2, Ljava/util/ArrayList;

    .line 1969
    .line 1970
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 1971
    .line 1972
    .line 1973
    move-result v3

    .line 1974
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 1975
    .line 1976
    .line 1977
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 1978
    .line 1979
    .line 1980
    move-result v3

    .line 1981
    const/4 v5, 0x0

    .line 1982
    :goto_4a
    if-ge v5, v3, :cond_54

    .line 1983
    .line 1984
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1985
    .line 1986
    .line 1987
    move-result-object v9

    .line 1988
    move-object/from16 v23, v0

    .line 1989
    .line 1990
    move-object v0, v9

    .line 1991
    check-cast v0, LX/l;

    .line 1992
    .line 1993
    iget v0, v0, LX/l;->a:I

    .line 1994
    .line 1995
    invoke-virtual {v4}, Lbi/l;->last()Ljava/lang/Object;

    .line 1996
    .line 1997
    .line 1998
    move-result-object v27

    .line 1999
    move/from16 v28, v3

    .line 2000
    .line 2001
    move-object/from16 v3, v27

    .line 2002
    .line 2003
    check-cast v3, LX/l;

    .line 2004
    .line 2005
    iget v3, v3, LX/l;->a:I

    .line 2006
    .line 2007
    if-le v0, v3, :cond_53

    .line 2008
    .line 2009
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2010
    .line 2011
    .line 2012
    :cond_53
    add-int/lit8 v5, v5, 0x1

    .line 2013
    .line 2014
    move-object/from16 v0, v23

    .line 2015
    .line 2016
    move/from16 v3, v28

    .line 2017
    .line 2018
    goto :goto_4a

    .line 2019
    :cond_54
    move-object/from16 v33, v2

    .line 2020
    .line 2021
    goto :goto_49

    .line 2022
    :goto_4b
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 2023
    .line 2024
    .line 2025
    move-result v0

    .line 2026
    if-eqz v0, :cond_55

    .line 2027
    .line 2028
    const/4 v9, 0x0

    .line 2029
    goto :goto_4d

    .line 2030
    :cond_55
    const/4 v0, 0x0

    .line 2031
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2032
    .line 2033
    .line 2034
    move-result-object v2

    .line 2035
    move-object v0, v2

    .line 2036
    check-cast v0, LX/l;

    .line 2037
    .line 2038
    iget v0, v0, LX/l;->k:I

    .line 2039
    .line 2040
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2041
    .line 2042
    .line 2043
    int-to-float v0, v0

    .line 2044
    sub-float v0, v0, v38

    .line 2045
    .line 2046
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 2047
    .line 2048
    .line 2049
    move-result v0

    .line 2050
    neg-float v0, v0

    .line 2051
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 2052
    .line 2053
    .line 2054
    move-result v3

    .line 2055
    move/from16 v4, v31

    .line 2056
    .line 2057
    if-gt v4, v3, :cond_58

    .line 2058
    .line 2059
    move-object v4, v2

    .line 2060
    const/4 v2, 0x1

    .line 2061
    :goto_4c
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2062
    .line 2063
    .line 2064
    move-result-object v5

    .line 2065
    move-object v9, v5

    .line 2066
    check-cast v9, LX/l;

    .line 2067
    .line 2068
    iget v9, v9, LX/l;->k:I

    .line 2069
    .line 2070
    int-to-float v9, v9

    .line 2071
    sub-float v9, v9, v38

    .line 2072
    .line 2073
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 2074
    .line 2075
    .line 2076
    move-result v9

    .line 2077
    neg-float v9, v9

    .line 2078
    invoke-static {v0, v9}, Ljava/lang/Float;->compare(FF)I

    .line 2079
    .line 2080
    .line 2081
    move-result v27

    .line 2082
    if-gez v27, :cond_56

    .line 2083
    .line 2084
    move-object v4, v5

    .line 2085
    move v0, v9

    .line 2086
    :cond_56
    const/16 v31, 0x1

    .line 2087
    .line 2088
    if-eq v2, v3, :cond_57

    .line 2089
    .line 2090
    add-int/lit8 v2, v2, 0x1

    .line 2091
    .line 2092
    goto :goto_4c

    .line 2093
    :cond_57
    move-object v9, v4

    .line 2094
    goto :goto_4d

    .line 2095
    :cond_58
    move/from16 v31, v4

    .line 2096
    .line 2097
    move-object v9, v2

    .line 2098
    :goto_4d
    check-cast v9, LX/l;

    .line 2099
    .line 2100
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2101
    .line 2102
    .line 2103
    if-eqz v9, :cond_59

    .line 2104
    .line 2105
    iget v0, v9, LX/l;->k:I

    .line 2106
    .line 2107
    :goto_4e
    move/from16 v3, v48

    .line 2108
    .line 2109
    goto :goto_4f

    .line 2110
    :cond_59
    const/4 v0, 0x0

    .line 2111
    goto :goto_4e

    .line 2112
    :goto_4f
    if-nez v3, :cond_5a

    .line 2113
    .line 2114
    const/4 v0, 0x0

    .line 2115
    const/4 v2, 0x0

    .line 2116
    goto :goto_50

    .line 2117
    :cond_5a
    const/4 v2, 0x0

    .line 2118
    rsub-int/lit8 v0, v0, 0x0

    .line 2119
    .line 2120
    int-to-float v0, v0

    .line 2121
    int-to-float v3, v3

    .line 2122
    div-float/2addr v0, v3

    .line 2123
    const/high16 v3, -0x41000000    # -0.5f

    .line 2124
    .line 2125
    const/high16 v4, 0x3f000000    # 0.5f

    .line 2126
    .line 2127
    invoke-static {v0, v3, v4}, Lui/j;->g(FFF)F

    .line 2128
    .line 2129
    .line 2130
    move-result v0

    .line 2131
    :goto_50
    new-instance v3, LX/G;

    .line 2132
    .line 2133
    move-object/from16 v4, v40

    .line 2134
    .line 2135
    iget-object v5, v4, LX/U;->D:Lz0/t0;

    .line 2136
    .line 2137
    invoke-direct {v3, v5, v2, v8}, LX/G;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 2138
    .line 2139
    .line 2140
    add-int v11, v11, v29

    .line 2141
    .line 2142
    move-object v5, v3

    .line 2143
    move-wide/from16 v2, p2

    .line 2144
    .line 2145
    invoke-static {v11, v2, v3}, LO1/b;->g(IJ)I

    .line 2146
    .line 2147
    .line 2148
    move-result v8

    .line 2149
    add-int v14, v14, v20

    .line 2150
    .line 2151
    invoke-static {v14, v2, v3}, LO1/b;->f(IJ)I

    .line 2152
    .line 2153
    .line 2154
    move-result v2

    .line 2155
    move-object/from16 v3, v47

    .line 2156
    .line 2157
    invoke-interface {v6, v8, v2, v3, v5}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 2158
    .line 2159
    .line 2160
    move-result-object v2

    .line 2161
    move/from16 v3, v30

    .line 2162
    .line 2163
    if-lt v3, v12, :cond_5c

    .line 2164
    .line 2165
    if-le v7, v15, :cond_5b

    .line 2166
    .line 2167
    goto :goto_52

    .line 2168
    :cond_5b
    move/from16 v28, v10

    .line 2169
    .line 2170
    move-object v10, v9

    .line 2171
    move-object v9, v13

    .line 2172
    const/4 v13, 0x0

    .line 2173
    :goto_51
    move v11, v0

    .line 2174
    goto :goto_53

    .line 2175
    :cond_5c
    :goto_52
    move/from16 v28, v10

    .line 2176
    .line 2177
    move-object v10, v9

    .line 2178
    move-object v9, v13

    .line 2179
    move/from16 v13, v31

    .line 2180
    .line 2181
    goto :goto_51

    .line 2182
    :goto_53
    new-instance v0, LX/J;

    .line 2183
    .line 2184
    move-object/from16 v20, p1

    .line 2185
    .line 2186
    move-object v15, v2

    .line 2187
    move-object/from16 v49, v4

    .line 2188
    .line 2189
    move/from16 v4, v16

    .line 2190
    .line 2191
    move-object/from16 v14, v17

    .line 2192
    .line 2193
    move-object/from16 v17, v23

    .line 2194
    .line 2195
    move/from16 v7, v24

    .line 2196
    .line 2197
    move-object/from16 v5, v25

    .line 2198
    .line 2199
    move/from16 v12, v26

    .line 2200
    .line 2201
    move/from16 v2, v28

    .line 2202
    .line 2203
    move-object/from16 v18, v33

    .line 2204
    .line 2205
    move/from16 v3, v44

    .line 2206
    .line 2207
    move/from16 v8, v46

    .line 2208
    .line 2209
    move/from16 v16, p0

    .line 2210
    .line 2211
    move-object/from16 v23, v6

    .line 2212
    .line 2213
    move/from16 v6, v37

    .line 2214
    .line 2215
    invoke-direct/range {v0 .. v22}, LX/J;-><init>(Ljava/util/List;IIILO/D0;IIILX/l;LX/l;FIZLP/o$a;Lm1/b0;ZLjava/util/List;Ljava/util/List;LNj/G;LO1/c;J)V

    .line 2216
    .line 2217
    .line 2218
    move-object/from16 v1, v20

    .line 2219
    .line 2220
    :goto_54
    invoke-interface/range {v23 .. v23}, Lm1/v;->k0()Z

    .line 2221
    .line 2222
    .line 2223
    move-result v2

    .line 2224
    move-object/from16 v14, v49

    .line 2225
    .line 2226
    const/4 v6, 0x0

    .line 2227
    invoke-virtual {v14, v0, v2, v6}, LX/U;->h(LX/J;ZZ)V

    .line 2228
    .line 2229
    .line 2230
    iget-object v2, v14, LX/U;->w:LX/q;

    .line 2231
    .line 2232
    iget-object v3, v0, LX/J;->a:Ljava/lang/Object;

    .line 2233
    .line 2234
    const-string v4, "compose:pager:cache_window:keepAroundItems"

    .line 2235
    .line 2236
    invoke-static {v4}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 2237
    .line 2238
    .line 2239
    :try_start_1
    invoke-virtual {v2}, LW/d;->a()Z

    .line 2240
    .line 2241
    .line 2242
    move-result v4

    .line 2243
    if-eqz v4, :cond_5e

    .line 2244
    .line 2245
    move-object v4, v3

    .line 2246
    check-cast v4, Ljava/util/Collection;

    .line 2247
    .line 2248
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 2249
    .line 2250
    .line 2251
    move-result v4

    .line 2252
    if-nez v4, :cond_5e

    .line 2253
    .line 2254
    invoke-static {v3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 2255
    .line 2256
    .line 2257
    move-result-object v4

    .line 2258
    check-cast v4, LX/m;

    .line 2259
    .line 2260
    invoke-interface {v4}, LX/m;->getIndex()I

    .line 2261
    .line 2262
    .line 2263
    move-result v4

    .line 2264
    invoke-static {v3}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 2265
    .line 2266
    .line 2267
    move-result-object v3

    .line 2268
    check-cast v3, LX/m;

    .line 2269
    .line 2270
    invoke-interface {v3}, LX/m;->getIndex()I

    .line 2271
    .line 2272
    .line 2273
    move-result v3

    .line 2274
    iget v5, v2, LW/d;->c:I

    .line 2275
    .line 2276
    :goto_55
    if-ge v5, v4, :cond_5d

    .line 2277
    .line 2278
    invoke-virtual {v1, v5}, LW/X;->b(I)Ljava/util/List;

    .line 2279
    .line 2280
    .line 2281
    add-int/lit8 v5, v5, 0x1

    .line 2282
    .line 2283
    goto :goto_55

    .line 2284
    :cond_5d
    add-int/lit8 v3, v3, 0x1

    .line 2285
    .line 2286
    iget v2, v2, LW/d;->d:I

    .line 2287
    .line 2288
    if-gt v3, v2, :cond_5e

    .line 2289
    .line 2290
    :goto_56
    invoke-virtual {v1, v3}, LW/X;->b(I)Ljava/util/List;

    .line 2291
    .line 2292
    .line 2293
    if-eq v3, v2, :cond_5e

    .line 2294
    .line 2295
    add-int/lit8 v3, v3, 0x1

    .line 2296
    .line 2297
    goto :goto_56

    .line 2298
    :cond_5e
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 2299
    .line 2300
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 2301
    .line 2302
    .line 2303
    return-object v0

    .line 2304
    :catchall_0
    move-exception v0

    .line 2305
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 2306
    .line 2307
    .line 2308
    throw v0

    .line 2309
    :catchall_1
    move-exception v0

    .line 2310
    invoke-static {v7, v1, v9}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 2311
    .line 2312
    .line 2313
    throw v0
.end method
