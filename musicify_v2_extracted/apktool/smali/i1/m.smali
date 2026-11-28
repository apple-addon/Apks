.class public final Li1/m;
.super Li1/n;
.source "MusicApp"


# instance fields
.field public final c:LO0/i$c;

.field public final d:Lj1/c;

.field public final e:LF/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/u<",
            "Li1/x;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lo1/d0;

.field public g:Li1/o;

.field public h:Z

.field public i:Z

.field public j:Z


# direct methods
.method public constructor <init>(LO0/i$c;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Li1/n;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li1/m;->c:LO0/i$c;

    .line 5
    .line 6
    new-instance p1, Lj1/c;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v1, v0, [J

    .line 13
    .line 14
    iput-object v1, p1, Lj1/c;->b:[J

    .line 15
    .line 16
    iput-object p1, p0, Li1/m;->d:Lj1/c;

    .line 17
    .line 18
    new-instance p1, LF/u;

    .line 19
    .line 20
    invoke-direct {p1, v0}, LF/u;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Li1/m;->e:LF/u;

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    iput-boolean p1, p0, Li1/m;->i:Z

    .line 27
    .line 28
    iput-boolean p1, p0, Li1/m;->j:Z

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final a(LF/u;Lm1/A;Li1/j;Z)Z
    .locals 51
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/u<",
            "Li1/x;",
            ">;",
            "Lm1/A;",
            "Li1/j;",
            "Z)Z"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    invoke-super/range {p0 .. p4}, Li1/n;->a(LF/u;Lm1/A;Li1/j;Z)Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    iget-object v5, v0, Li1/m;->c:LO0/i$c;

    .line 14
    .line 15
    iget-boolean v6, v5, LO0/i$c;->H:Z

    .line 16
    .line 17
    const/4 v7, 0x1

    .line 18
    if-nez v6, :cond_0

    .line 19
    .line 20
    goto :goto_4

    .line 21
    :cond_0
    const/4 v8, 0x0

    .line 22
    :goto_0
    const/4 v9, 0x0

    .line 23
    if-eqz v5, :cond_8

    .line 24
    .line 25
    instance-of v10, v5, Lo1/D0;

    .line 26
    .line 27
    const/16 v11, 0x10

    .line 28
    .line 29
    if-eqz v10, :cond_1

    .line 30
    .line 31
    check-cast v5, Lo1/D0;

    .line 32
    .line 33
    invoke-static {v5, v11}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    iput-object v5, v0, Li1/m;->f:Lo1/d0;

    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_1
    iget v10, v5, LO0/i$c;->c:I

    .line 41
    .line 42
    and-int/2addr v10, v11

    .line 43
    if-eqz v10, :cond_7

    .line 44
    .line 45
    instance-of v10, v5, Lo1/m;

    .line 46
    .line 47
    if-eqz v10, :cond_7

    .line 48
    .line 49
    move-object v10, v5

    .line 50
    check-cast v10, Lo1/m;

    .line 51
    .line 52
    iget-object v10, v10, Lo1/m;->M:LO0/i$c;

    .line 53
    .line 54
    move v12, v9

    .line 55
    :goto_1
    if-eqz v10, :cond_6

    .line 56
    .line 57
    iget v13, v10, LO0/i$c;->c:I

    .line 58
    .line 59
    and-int/2addr v13, v11

    .line 60
    if-eqz v13, :cond_5

    .line 61
    .line 62
    add-int/lit8 v12, v12, 0x1

    .line 63
    .line 64
    if-ne v12, v7, :cond_2

    .line 65
    .line 66
    move-object v5, v10

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    if-nez v8, :cond_3

    .line 69
    .line 70
    new-instance v8, LB0/c;

    .line 71
    .line 72
    new-array v13, v11, [LO0/i$c;

    .line 73
    .line 74
    invoke-direct {v8, v9, v13}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    if-eqz v5, :cond_4

    .line 78
    .line 79
    invoke-virtual {v8, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const/4 v5, 0x0

    .line 83
    :cond_4
    invoke-virtual {v8, v10}, LB0/c;->e(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_5
    :goto_2
    iget-object v10, v10, LO0/i$c;->f:LO0/i$c;

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_6
    if-ne v12, v7, :cond_7

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_7
    :goto_3
    invoke-static {v8}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    goto :goto_0

    .line 97
    :cond_8
    iget-object v5, v0, Li1/m;->f:Lo1/d0;

    .line 98
    .line 99
    if-nez v5, :cond_9

    .line 100
    .line 101
    :goto_4
    return v7

    .line 102
    :cond_9
    invoke-virtual {v1}, LF/u;->k()I

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    move v8, v9

    .line 107
    :goto_5
    iget-object v10, v0, Li1/m;->e:LF/u;

    .line 108
    .line 109
    iget-object v11, v0, Li1/m;->d:Lj1/c;

    .line 110
    .line 111
    if-ge v8, v5, :cond_12

    .line 112
    .line 113
    invoke-virtual {v1, v8}, LF/u;->h(I)J

    .line 114
    .line 115
    .line 116
    move-result-wide v12

    .line 117
    invoke-virtual {v1, v8}, LF/u;->l(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v14

    .line 121
    check-cast v14, Li1/x;

    .line 122
    .line 123
    invoke-virtual {v11, v12, v13}, Lj1/c;->b(J)Z

    .line 124
    .line 125
    .line 126
    move-result v11

    .line 127
    if-eqz v11, :cond_11

    .line 128
    .line 129
    move v15, v7

    .line 130
    iget-wide v6, v14, Li1/x;->g:J

    .line 131
    .line 132
    const-wide v16, 0x7fffffff7fffffffL

    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    and-long v18, v6, v16

    .line 138
    .line 139
    const-wide v20, 0x7fffff007fffffL

    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    add-long v18, v18, v20

    .line 145
    .line 146
    const-wide v22, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    and-long v18, v18, v22

    .line 152
    .line 153
    const-wide/16 v24, 0x0

    .line 154
    .line 155
    cmp-long v11, v18, v24

    .line 156
    .line 157
    if-nez v11, :cond_10

    .line 158
    .line 159
    move-object/from16 v19, v10

    .line 160
    .line 161
    iget-wide v9, v14, Li1/x;->c:J

    .line 162
    .line 163
    and-long v26, v9, v16

    .line 164
    .line 165
    add-long v26, v26, v20

    .line 166
    .line 167
    and-long v26, v26, v22

    .line 168
    .line 169
    cmp-long v11, v26, v24

    .line 170
    .line 171
    if-nez v11, :cond_10

    .line 172
    .line 173
    new-instance v11, Ljava/util/ArrayList;

    .line 174
    .line 175
    move/from16 v46, v15

    .line 176
    .line 177
    iget-object v15, v14, Li1/x;->k:Ljava/util/ArrayList;

    .line 178
    .line 179
    sget-object v26, Lbi/x;->a:Lbi/x;

    .line 180
    .line 181
    if-nez v15, :cond_a

    .line 182
    .line 183
    move-object/from16 v15, v26

    .line 184
    .line 185
    :cond_a
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 186
    .line 187
    .line 188
    move-result v15

    .line 189
    invoke-direct {v11, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 190
    .line 191
    .line 192
    iget-object v15, v14, Li1/x;->k:Ljava/util/ArrayList;

    .line 193
    .line 194
    if-nez v15, :cond_b

    .line 195
    .line 196
    move-object/from16 v15, v26

    .line 197
    .line 198
    :cond_b
    move-object/from16 v26, v15

    .line 199
    .line 200
    check-cast v26, Ljava/util/Collection;

    .line 201
    .line 202
    move/from16 v47, v4

    .line 203
    .line 204
    invoke-interface/range {v26 .. v26}, Ljava/util/Collection;->size()I

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    move/from16 v48, v5

    .line 209
    .line 210
    const/4 v5, 0x0

    .line 211
    :goto_6
    if-ge v5, v4, :cond_d

    .line 212
    .line 213
    invoke-interface {v15, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v26

    .line 217
    move/from16 v27, v4

    .line 218
    .line 219
    move-object/from16 v4, v26

    .line 220
    .line 221
    check-cast v4, Li1/e;

    .line 222
    .line 223
    move-wide/from16 v49, v12

    .line 224
    .line 225
    iget-wide v12, v4, Li1/e;->b:J

    .line 226
    .line 227
    and-long v28, v12, v16

    .line 228
    .line 229
    add-long v28, v28, v20

    .line 230
    .line 231
    and-long v28, v28, v22

    .line 232
    .line 233
    cmp-long v26, v28, v24

    .line 234
    .line 235
    if-nez v26, :cond_c

    .line 236
    .line 237
    new-instance v28, Li1/e;

    .line 238
    .line 239
    move/from16 v26, v5

    .line 240
    .line 241
    iget-object v5, v0, Li1/m;->f:Lo1/d0;

    .line 242
    .line 243
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v5, v2, v12, v13}, Lo1/d0;->H(Lm1/A;J)J

    .line 247
    .line 248
    .line 249
    move-result-wide v31

    .line 250
    iget-wide v12, v4, Li1/e;->a:J

    .line 251
    .line 252
    iget-wide v4, v4, Li1/e;->c:J

    .line 253
    .line 254
    move-wide/from16 v33, v4

    .line 255
    .line 256
    move-wide/from16 v29, v12

    .line 257
    .line 258
    invoke-direct/range {v28 .. v34}, Li1/e;-><init>(JJJ)V

    .line 259
    .line 260
    .line 261
    move-object/from16 v4, v28

    .line 262
    .line 263
    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    goto :goto_7

    .line 267
    :cond_c
    move/from16 v26, v5

    .line 268
    .line 269
    :goto_7
    add-int/lit8 v5, v26, 0x1

    .line 270
    .line 271
    move/from16 v4, v27

    .line 272
    .line 273
    move-wide/from16 v12, v49

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_d
    move-wide/from16 v49, v12

    .line 277
    .line 278
    iget-object v4, v0, Li1/m;->f:Lo1/d0;

    .line 279
    .line 280
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v4, v2, v6, v7}, Lo1/d0;->H(Lm1/A;J)J

    .line 284
    .line 285
    .line 286
    move-result-wide v37

    .line 287
    iget-object v4, v0, Li1/m;->f:Lo1/d0;

    .line 288
    .line 289
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v4, v2, v9, v10}, Lo1/d0;->H(Lm1/A;J)J

    .line 293
    .line 294
    .line 295
    move-result-wide v31

    .line 296
    new-instance v26, Li1/x;

    .line 297
    .line 298
    iget-wide v4, v14, Li1/x;->j:J

    .line 299
    .line 300
    iget-wide v6, v14, Li1/x;->l:J

    .line 301
    .line 302
    iget-wide v9, v14, Li1/x;->a:J

    .line 303
    .line 304
    iget-wide v12, v14, Li1/x;->b:J

    .line 305
    .line 306
    iget-boolean v15, v14, Li1/x;->d:Z

    .line 307
    .line 308
    iget v2, v14, Li1/x;->e:F

    .line 309
    .line 310
    move-wide/from16 v42, v4

    .line 311
    .line 312
    iget-wide v4, v14, Li1/x;->f:J

    .line 313
    .line 314
    move/from16 v34, v2

    .line 315
    .line 316
    iget-boolean v2, v14, Li1/x;->h:Z

    .line 317
    .line 318
    move/from16 v39, v2

    .line 319
    .line 320
    iget v2, v14, Li1/x;->i:I

    .line 321
    .line 322
    move/from16 v40, v2

    .line 323
    .line 324
    move-wide/from16 v35, v4

    .line 325
    .line 326
    move-wide/from16 v44, v6

    .line 327
    .line 328
    move-wide/from16 v27, v9

    .line 329
    .line 330
    move-object/from16 v41, v11

    .line 331
    .line 332
    move-wide/from16 v29, v12

    .line 333
    .line 334
    move/from16 v33, v15

    .line 335
    .line 336
    invoke-direct/range {v26 .. v45}, Li1/x;-><init>(JJJZFJJZILjava/util/ArrayList;JJ)V

    .line 337
    .line 338
    .line 339
    move-object/from16 v2, v26

    .line 340
    .line 341
    iget-object v4, v14, Li1/x;->o:Li1/x;

    .line 342
    .line 343
    if-nez v4, :cond_e

    .line 344
    .line 345
    move-object v4, v14

    .line 346
    :cond_e
    iput-object v4, v2, Li1/x;->o:Li1/x;

    .line 347
    .line 348
    iget-object v4, v14, Li1/x;->o:Li1/x;

    .line 349
    .line 350
    if-nez v4, :cond_f

    .line 351
    .line 352
    goto :goto_8

    .line 353
    :cond_f
    move-object v14, v4

    .line 354
    :goto_8
    iput-object v14, v2, Li1/x;->o:Li1/x;

    .line 355
    .line 356
    move-object/from16 v4, v19

    .line 357
    .line 358
    move-wide/from16 v5, v49

    .line 359
    .line 360
    invoke-virtual {v4, v5, v6, v2}, LF/u;->i(JLjava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    goto :goto_9

    .line 364
    :cond_10
    move/from16 v47, v4

    .line 365
    .line 366
    move/from16 v48, v5

    .line 367
    .line 368
    move/from16 v46, v15

    .line 369
    .line 370
    goto :goto_9

    .line 371
    :cond_11
    move/from16 v47, v4

    .line 372
    .line 373
    move/from16 v48, v5

    .line 374
    .line 375
    move/from16 v46, v7

    .line 376
    .line 377
    :goto_9
    add-int/lit8 v8, v8, 0x1

    .line 378
    .line 379
    move-object/from16 v2, p2

    .line 380
    .line 381
    move/from16 v7, v46

    .line 382
    .line 383
    move/from16 v4, v47

    .line 384
    .line 385
    move/from16 v5, v48

    .line 386
    .line 387
    const/4 v9, 0x0

    .line 388
    goto/16 :goto_5

    .line 389
    .line 390
    :cond_12
    move/from16 v47, v4

    .line 391
    .line 392
    move/from16 v46, v7

    .line 393
    .line 394
    move-object v4, v10

    .line 395
    invoke-virtual {v4}, LF/u;->f()Z

    .line 396
    .line 397
    .line 398
    move-result v2

    .line 399
    if-eqz v2, :cond_13

    .line 400
    .line 401
    const/4 v2, 0x0

    .line 402
    iput v2, v11, Lj1/c;->a:I

    .line 403
    .line 404
    iget-object v0, v0, Li1/n;->a:LB0/c;

    .line 405
    .line 406
    invoke-virtual {v0}, LB0/c;->o()V

    .line 407
    .line 408
    .line 409
    return v46

    .line 410
    :cond_13
    iget v2, v11, Lj1/c;->a:I

    .line 411
    .line 412
    add-int/lit8 v2, v2, -0x1

    .line 413
    .line 414
    :goto_a
    const/4 v5, -0x1

    .line 415
    if-ge v5, v2, :cond_17

    .line 416
    .line 417
    iget-object v6, v11, Lj1/c;->b:[J

    .line 418
    .line 419
    aget-wide v6, v6, v2

    .line 420
    .line 421
    invoke-virtual {v1, v6, v7}, LF/u;->c(J)I

    .line 422
    .line 423
    .line 424
    move-result v6

    .line 425
    if-ltz v6, :cond_14

    .line 426
    .line 427
    goto :goto_c

    .line 428
    :cond_14
    iget v6, v11, Lj1/c;->a:I

    .line 429
    .line 430
    if-ge v2, v6, :cond_16

    .line 431
    .line 432
    add-int/lit8 v6, v6, -0x1

    .line 433
    .line 434
    move v7, v2

    .line 435
    :goto_b
    if-ge v7, v6, :cond_15

    .line 436
    .line 437
    iget-object v8, v11, Lj1/c;->b:[J

    .line 438
    .line 439
    add-int/lit8 v9, v7, 0x1

    .line 440
    .line 441
    aget-wide v12, v8, v9

    .line 442
    .line 443
    aput-wide v12, v8, v7

    .line 444
    .line 445
    move v7, v9

    .line 446
    goto :goto_b

    .line 447
    :cond_15
    iget v6, v11, Lj1/c;->a:I

    .line 448
    .line 449
    add-int/2addr v6, v5

    .line 450
    iput v6, v11, Lj1/c;->a:I

    .line 451
    .line 452
    :cond_16
    :goto_c
    add-int/lit8 v2, v2, -0x1

    .line 453
    .line 454
    goto :goto_a

    .line 455
    :cond_17
    new-instance v1, Ljava/util/ArrayList;

    .line 456
    .line 457
    invoke-virtual {v4}, LF/u;->k()I

    .line 458
    .line 459
    .line 460
    move-result v2

    .line 461
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v4}, LF/u;->k()I

    .line 465
    .line 466
    .line 467
    move-result v2

    .line 468
    const/4 v5, 0x0

    .line 469
    :goto_d
    if-ge v5, v2, :cond_18

    .line 470
    .line 471
    invoke-virtual {v4, v5}, LF/u;->l(I)Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object v6

    .line 475
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    add-int/lit8 v5, v5, 0x1

    .line 479
    .line 480
    goto :goto_d

    .line 481
    :cond_18
    new-instance v2, Li1/o;

    .line 482
    .line 483
    invoke-direct {v2, v1, v3}, Li1/o;-><init>(Ljava/util/List;Li1/j;)V

    .line 484
    .line 485
    .line 486
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 487
    .line 488
    .line 489
    move-result v4

    .line 490
    const/4 v5, 0x0

    .line 491
    :goto_e
    if-ge v5, v4, :cond_1a

    .line 492
    .line 493
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v6

    .line 497
    move-object v7, v6

    .line 498
    check-cast v7, Li1/x;

    .line 499
    .line 500
    iget-wide v7, v7, Li1/x;->a:J

    .line 501
    .line 502
    invoke-virtual {v3, v7, v8}, Li1/j;->a(J)Z

    .line 503
    .line 504
    .line 505
    move-result v7

    .line 506
    if-eqz v7, :cond_19

    .line 507
    .line 508
    goto :goto_f

    .line 509
    :cond_19
    add-int/lit8 v5, v5, 0x1

    .line 510
    .line 511
    goto :goto_e

    .line 512
    :cond_1a
    const/4 v6, 0x0

    .line 513
    :goto_f
    check-cast v6, Li1/x;

    .line 514
    .line 515
    const/4 v1, 0x3

    .line 516
    if-eqz v6, :cond_27

    .line 517
    .line 518
    iget-boolean v3, v6, Li1/x;->d:Z

    .line 519
    .line 520
    if-nez p4, :cond_1b

    .line 521
    .line 522
    const/4 v4, 0x0

    .line 523
    iput-boolean v4, v0, Li1/m;->i:Z

    .line 524
    .line 525
    goto :goto_14

    .line 526
    :cond_1b
    const/4 v4, 0x0

    .line 527
    iget-boolean v5, v0, Li1/m;->i:Z

    .line 528
    .line 529
    if-nez v5, :cond_21

    .line 530
    .line 531
    if-nez v3, :cond_1c

    .line 532
    .line 533
    iget-boolean v5, v6, Li1/x;->h:Z

    .line 534
    .line 535
    if-eqz v5, :cond_21

    .line 536
    .line 537
    :cond_1c
    iget-object v5, v0, Li1/m;->f:Lo1/d0;

    .line 538
    .line 539
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 540
    .line 541
    .line 542
    iget-wide v7, v5, Lm1/y0;->c:J

    .line 543
    .line 544
    iget-wide v5, v6, Li1/x;->c:J

    .line 545
    .line 546
    const/16 v9, 0x20

    .line 547
    .line 548
    shr-long v10, v5, v9

    .line 549
    .line 550
    long-to-int v10, v10

    .line 551
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 552
    .line 553
    .line 554
    move-result v10

    .line 555
    const-wide v11, 0xffffffffL

    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    and-long/2addr v5, v11

    .line 561
    long-to-int v5, v5

    .line 562
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 563
    .line 564
    .line 565
    move-result v5

    .line 566
    shr-long v13, v7, v9

    .line 567
    .line 568
    long-to-int v6, v13

    .line 569
    and-long/2addr v7, v11

    .line 570
    long-to-int v7, v7

    .line 571
    const/4 v8, 0x0

    .line 572
    cmpg-float v9, v10, v8

    .line 573
    .line 574
    if-gez v9, :cond_1d

    .line 575
    .line 576
    move/from16 v9, v46

    .line 577
    .line 578
    goto :goto_10

    .line 579
    :cond_1d
    move v9, v4

    .line 580
    :goto_10
    int-to-float v6, v6

    .line 581
    cmpl-float v6, v10, v6

    .line 582
    .line 583
    if-lez v6, :cond_1e

    .line 584
    .line 585
    move/from16 v6, v46

    .line 586
    .line 587
    goto :goto_11

    .line 588
    :cond_1e
    move v6, v4

    .line 589
    :goto_11
    or-int/2addr v6, v9

    .line 590
    cmpg-float v8, v5, v8

    .line 591
    .line 592
    if-gez v8, :cond_1f

    .line 593
    .line 594
    move/from16 v8, v46

    .line 595
    .line 596
    goto :goto_12

    .line 597
    :cond_1f
    move v8, v4

    .line 598
    :goto_12
    or-int/2addr v6, v8

    .line 599
    int-to-float v7, v7

    .line 600
    cmpl-float v5, v5, v7

    .line 601
    .line 602
    if-lez v5, :cond_20

    .line 603
    .line 604
    move/from16 v5, v46

    .line 605
    .line 606
    goto :goto_13

    .line 607
    :cond_20
    move v5, v4

    .line 608
    :goto_13
    or-int/2addr v5, v6

    .line 609
    xor-int/lit8 v5, v5, 0x1

    .line 610
    .line 611
    iput-boolean v5, v0, Li1/m;->i:Z

    .line 612
    .line 613
    :cond_21
    :goto_14
    iget-boolean v5, v0, Li1/m;->i:Z

    .line 614
    .line 615
    iget-boolean v6, v0, Li1/m;->h:Z

    .line 616
    .line 617
    const/4 v7, 0x5

    .line 618
    const/4 v8, 0x4

    .line 619
    if-eq v5, v6, :cond_25

    .line 620
    .line 621
    iget v9, v2, Li1/o;->f:I

    .line 622
    .line 623
    if-ne v9, v1, :cond_22

    .line 624
    .line 625
    goto :goto_15

    .line 626
    :cond_22
    if-ne v9, v8, :cond_23

    .line 627
    .line 628
    goto :goto_15

    .line 629
    :cond_23
    if-ne v9, v7, :cond_25

    .line 630
    .line 631
    :goto_15
    if-eqz v5, :cond_24

    .line 632
    .line 633
    move v7, v8

    .line 634
    :cond_24
    iput v7, v2, Li1/o;->f:I

    .line 635
    .line 636
    goto :goto_16

    .line 637
    :cond_25
    iget v9, v2, Li1/o;->f:I

    .line 638
    .line 639
    if-ne v9, v8, :cond_26

    .line 640
    .line 641
    if-eqz v6, :cond_26

    .line 642
    .line 643
    iget-boolean v6, v0, Li1/m;->j:Z

    .line 644
    .line 645
    if-nez v6, :cond_26

    .line 646
    .line 647
    iput v1, v2, Li1/o;->f:I

    .line 648
    .line 649
    goto :goto_16

    .line 650
    :cond_26
    if-ne v9, v7, :cond_28

    .line 651
    .line 652
    if-eqz v5, :cond_28

    .line 653
    .line 654
    if-eqz v3, :cond_28

    .line 655
    .line 656
    iput v1, v2, Li1/o;->f:I

    .line 657
    .line 658
    goto :goto_16

    .line 659
    :cond_27
    const/4 v4, 0x0

    .line 660
    :cond_28
    :goto_16
    if-nez v47, :cond_2c

    .line 661
    .line 662
    iget v3, v2, Li1/o;->f:I

    .line 663
    .line 664
    if-ne v3, v1, :cond_2c

    .line 665
    .line 666
    iget-object v1, v0, Li1/m;->g:Li1/o;

    .line 667
    .line 668
    if-eqz v1, :cond_2c

    .line 669
    .line 670
    iget-object v1, v1, Li1/o;->a:Ljava/lang/Object;

    .line 671
    .line 672
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 673
    .line 674
    .line 675
    move-result v3

    .line 676
    iget-object v5, v2, Li1/o;->a:Ljava/lang/Object;

    .line 677
    .line 678
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 679
    .line 680
    .line 681
    move-result v6

    .line 682
    if-eq v3, v6, :cond_29

    .line 683
    .line 684
    goto :goto_18

    .line 685
    :cond_29
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 686
    .line 687
    .line 688
    move-result v3

    .line 689
    move v6, v4

    .line 690
    :goto_17
    if-ge v6, v3, :cond_2b

    .line 691
    .line 692
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 693
    .line 694
    .line 695
    move-result-object v7

    .line 696
    check-cast v7, Li1/x;

    .line 697
    .line 698
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 699
    .line 700
    .line 701
    move-result-object v8

    .line 702
    check-cast v8, Li1/x;

    .line 703
    .line 704
    iget-wide v9, v7, Li1/x;->c:J

    .line 705
    .line 706
    iget-wide v7, v8, Li1/x;->c:J

    .line 707
    .line 708
    invoke-static {v9, v10, v7, v8}, LU0/c;->b(JJ)Z

    .line 709
    .line 710
    .line 711
    move-result v7

    .line 712
    if-nez v7, :cond_2a

    .line 713
    .line 714
    goto :goto_18

    .line 715
    :cond_2a
    add-int/lit8 v6, v6, 0x1

    .line 716
    .line 717
    goto :goto_17

    .line 718
    :cond_2b
    move v7, v4

    .line 719
    goto :goto_19

    .line 720
    :cond_2c
    :goto_18
    move/from16 v7, v46

    .line 721
    .line 722
    :goto_19
    iput-object v2, v0, Li1/m;->g:Li1/o;

    .line 723
    .line 724
    return v7
.end method

.method public final b(Li1/j;)V
    .locals 10

    .line 1
    invoke-super {p0, p1}, Li1/n;->b(Li1/j;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Li1/m;->g:Li1/o;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-boolean v1, p0, Li1/m;->i:Z

    .line 10
    .line 11
    iput-boolean v1, p0, Li1/m;->h:Z

    .line 12
    .line 13
    iget-object v1, v0, Li1/o;->a:Ljava/lang/Object;

    .line 14
    .line 15
    move-object v2, v1

    .line 16
    check-cast v2, Ljava/util/Collection;

    .line 17
    .line 18
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x0

    .line 23
    move v4, v3

    .line 24
    :goto_0
    if-ge v4, v2, :cond_4

    .line 25
    .line 26
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Li1/x;

    .line 31
    .line 32
    iget-boolean v6, v5, Li1/x;->d:Z

    .line 33
    .line 34
    iget-wide v7, v5, Li1/x;->a:J

    .line 35
    .line 36
    invoke-virtual {p1, v7, v8}, Li1/j;->a(J)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    iget-boolean v9, p0, Li1/m;->i:Z

    .line 41
    .line 42
    if-nez v6, :cond_1

    .line 43
    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    :cond_1
    if-nez v6, :cond_3

    .line 47
    .line 48
    if-nez v9, :cond_3

    .line 49
    .line 50
    :cond_2
    iget-object v5, p0, Li1/m;->d:Lj1/c;

    .line 51
    .line 52
    invoke-virtual {v5, v7, v8}, Lj1/c;->c(J)V

    .line 53
    .line 54
    .line 55
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_4
    iput-boolean v3, p0, Li1/m;->i:Z

    .line 59
    .line 60
    iget p1, v0, Li1/o;->f:I

    .line 61
    .line 62
    const/4 v0, 0x5

    .line 63
    if-ne p1, v0, :cond_5

    .line 64
    .line 65
    const/4 v3, 0x1

    .line 66
    :cond_5
    iput-boolean v3, p0, Li1/m;->j:Z

    .line 67
    .line 68
    return-void
.end method

.method public final c()V
    .locals 8

    .line 1
    iget-object v0, p0, Li1/n;->a:LB0/c;

    .line 2
    .line 3
    iget-object v1, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 4
    .line 5
    iget v0, v0, LB0/c;->c:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-ge v3, v0, :cond_0

    .line 10
    .line 11
    aget-object v4, v1, v3

    .line 12
    .line 13
    check-cast v4, Li1/m;

    .line 14
    .line 15
    invoke-virtual {v4}, Li1/m;->c()V

    .line 16
    .line 17
    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    iget-object p0, p0, Li1/m;->c:LO0/i$c;

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    :goto_1
    if-eqz p0, :cond_8

    .line 26
    .line 27
    instance-of v3, p0, Lo1/D0;

    .line 28
    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    check-cast p0, Lo1/D0;

    .line 32
    .line 33
    invoke-interface {p0}, Lo1/D0;->m1()V

    .line 34
    .line 35
    .line 36
    goto :goto_4

    .line 37
    :cond_1
    iget v3, p0, LO0/i$c;->c:I

    .line 38
    .line 39
    const/16 v4, 0x10

    .line 40
    .line 41
    and-int/2addr v3, v4

    .line 42
    if-eqz v3, :cond_7

    .line 43
    .line 44
    instance-of v3, p0, Lo1/m;

    .line 45
    .line 46
    if-eqz v3, :cond_7

    .line 47
    .line 48
    move-object v3, p0

    .line 49
    check-cast v3, Lo1/m;

    .line 50
    .line 51
    iget-object v3, v3, Lo1/m;->M:LO0/i$c;

    .line 52
    .line 53
    move v5, v2

    .line 54
    :goto_2
    const/4 v6, 0x1

    .line 55
    if-eqz v3, :cond_6

    .line 56
    .line 57
    iget v7, v3, LO0/i$c;->c:I

    .line 58
    .line 59
    and-int/2addr v7, v4

    .line 60
    if-eqz v7, :cond_5

    .line 61
    .line 62
    add-int/lit8 v5, v5, 0x1

    .line 63
    .line 64
    if-ne v5, v6, :cond_2

    .line 65
    .line 66
    move-object p0, v3

    .line 67
    goto :goto_3

    .line 68
    :cond_2
    if-nez v1, :cond_3

    .line 69
    .line 70
    new-instance v1, LB0/c;

    .line 71
    .line 72
    new-array v6, v4, [LO0/i$c;

    .line 73
    .line 74
    invoke-direct {v1, v2, v6}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    if-eqz p0, :cond_4

    .line 78
    .line 79
    invoke-virtual {v1, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    move-object p0, v0

    .line 83
    :cond_4
    invoke-virtual {v1, v3}, LB0/c;->e(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_5
    :goto_3
    iget-object v3, v3, LO0/i$c;->f:LO0/i$c;

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_6
    if-ne v5, v6, :cond_7

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_7
    :goto_4
    invoke-static {v1}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    goto :goto_1

    .line 97
    :cond_8
    return-void
.end method

.method public final d(Li1/j;)Z
    .locals 14

    .line 1
    iget-object v0, p0, Li1/m;->e:LF/u;

    .line 2
    .line 3
    invoke-virtual {v0}, LF/u;->f()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_5

    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Li1/m;->c:LO0/i$c;

    .line 14
    .line 15
    iget-boolean v4, v1, LO0/i$c;->H:Z

    .line 16
    .line 17
    if-nez v4, :cond_1

    .line 18
    .line 19
    goto/16 :goto_5

    .line 20
    .line 21
    :cond_1
    iget-object v4, p0, Li1/m;->g:Li1/o;

    .line 22
    .line 23
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v5, p0, Li1/m;->f:Lo1/d0;

    .line 27
    .line 28
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-wide v5, v5, Lm1/y0;->c:J

    .line 32
    .line 33
    move-object v7, v1

    .line 34
    move-object v8, v2

    .line 35
    :goto_0
    const/4 v9, 0x1

    .line 36
    if-eqz v7, :cond_9

    .line 37
    .line 38
    instance-of v10, v7, Lo1/D0;

    .line 39
    .line 40
    if-eqz v10, :cond_2

    .line 41
    .line 42
    check-cast v7, Lo1/D0;

    .line 43
    .line 44
    sget-object v9, Li1/p;->Final:Li1/p;

    .line 45
    .line 46
    invoke-interface {v7, v4, v9, v5, v6}, Lo1/D0;->p0(Li1/o;Li1/p;J)V

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_2
    iget v10, v7, LO0/i$c;->c:I

    .line 51
    .line 52
    const/16 v11, 0x10

    .line 53
    .line 54
    and-int/2addr v10, v11

    .line 55
    if-eqz v10, :cond_8

    .line 56
    .line 57
    instance-of v10, v7, Lo1/m;

    .line 58
    .line 59
    if-eqz v10, :cond_8

    .line 60
    .line 61
    move-object v10, v7

    .line 62
    check-cast v10, Lo1/m;

    .line 63
    .line 64
    iget-object v10, v10, Lo1/m;->M:LO0/i$c;

    .line 65
    .line 66
    move v12, v3

    .line 67
    :goto_1
    if-eqz v10, :cond_7

    .line 68
    .line 69
    iget v13, v10, LO0/i$c;->c:I

    .line 70
    .line 71
    and-int/2addr v13, v11

    .line 72
    if-eqz v13, :cond_6

    .line 73
    .line 74
    add-int/lit8 v12, v12, 0x1

    .line 75
    .line 76
    if-ne v12, v9, :cond_3

    .line 77
    .line 78
    move-object v7, v10

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    if-nez v8, :cond_4

    .line 81
    .line 82
    new-instance v8, LB0/c;

    .line 83
    .line 84
    new-array v13, v11, [LO0/i$c;

    .line 85
    .line 86
    invoke-direct {v8, v3, v13}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    if-eqz v7, :cond_5

    .line 90
    .line 91
    invoke-virtual {v8, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    move-object v7, v2

    .line 95
    :cond_5
    invoke-virtual {v8, v10}, LB0/c;->e(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_6
    :goto_2
    iget-object v10, v10, LO0/i$c;->f:LO0/i$c;

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_7
    if-ne v12, v9, :cond_8

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_8
    :goto_3
    invoke-static {v8}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    goto :goto_0

    .line 109
    :cond_9
    iget-boolean v1, v1, LO0/i$c;->H:Z

    .line 110
    .line 111
    if-eqz v1, :cond_a

    .line 112
    .line 113
    iget-object v1, p0, Li1/n;->a:LB0/c;

    .line 114
    .line 115
    iget-object v4, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 116
    .line 117
    iget v1, v1, LB0/c;->c:I

    .line 118
    .line 119
    :goto_4
    if-ge v3, v1, :cond_a

    .line 120
    .line 121
    aget-object v5, v4, v3

    .line 122
    .line 123
    check-cast v5, Li1/m;

    .line 124
    .line 125
    invoke-virtual {v5, p1}, Li1/m;->d(Li1/j;)Z

    .line 126
    .line 127
    .line 128
    add-int/lit8 v3, v3, 0x1

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_a
    move v3, v9

    .line 132
    :goto_5
    invoke-virtual {p0, p1}, Li1/m;->b(Li1/j;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0}, LF/u;->a()V

    .line 136
    .line 137
    .line 138
    iput-object v2, p0, Li1/m;->f:Lo1/d0;

    .line 139
    .line 140
    return v3
.end method

.method public final e(Li1/j;Z)Z
    .locals 13

    .line 1
    iget-object v0, p0, Li1/m;->e:LF/u;

    .line 2
    .line 3
    invoke-virtual {v0}, LF/u;->f()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Li1/m;->c:LO0/i$c;

    .line 12
    .line 13
    iget-boolean v2, v0, LO0/i$c;->H:Z

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    :goto_0
    return v1

    .line 18
    :cond_1
    iget-object v2, p0, Li1/m;->g:Li1/o;

    .line 19
    .line 20
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object v3, p0, Li1/m;->f:Lo1/d0;

    .line 24
    .line 25
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-wide v3, v3, Lm1/y0;->c:J

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    move-object v6, v0

    .line 32
    move-object v7, v5

    .line 33
    :goto_1
    const/4 v8, 0x1

    .line 34
    const/16 v9, 0x10

    .line 35
    .line 36
    if-eqz v6, :cond_9

    .line 37
    .line 38
    instance-of v10, v6, Lo1/D0;

    .line 39
    .line 40
    if-eqz v10, :cond_2

    .line 41
    .line 42
    check-cast v6, Lo1/D0;

    .line 43
    .line 44
    sget-object v8, Li1/p;->Initial:Li1/p;

    .line 45
    .line 46
    invoke-interface {v6, v2, v8, v3, v4}, Lo1/D0;->p0(Li1/o;Li1/p;J)V

    .line 47
    .line 48
    .line 49
    goto :goto_4

    .line 50
    :cond_2
    iget v10, v6, LO0/i$c;->c:I

    .line 51
    .line 52
    and-int/2addr v10, v9

    .line 53
    if-eqz v10, :cond_8

    .line 54
    .line 55
    instance-of v10, v6, Lo1/m;

    .line 56
    .line 57
    if-eqz v10, :cond_8

    .line 58
    .line 59
    move-object v10, v6

    .line 60
    check-cast v10, Lo1/m;

    .line 61
    .line 62
    iget-object v10, v10, Lo1/m;->M:LO0/i$c;

    .line 63
    .line 64
    move v11, v1

    .line 65
    :goto_2
    if-eqz v10, :cond_7

    .line 66
    .line 67
    iget v12, v10, LO0/i$c;->c:I

    .line 68
    .line 69
    and-int/2addr v12, v9

    .line 70
    if-eqz v12, :cond_6

    .line 71
    .line 72
    add-int/lit8 v11, v11, 0x1

    .line 73
    .line 74
    if-ne v11, v8, :cond_3

    .line 75
    .line 76
    move-object v6, v10

    .line 77
    goto :goto_3

    .line 78
    :cond_3
    if-nez v7, :cond_4

    .line 79
    .line 80
    new-instance v7, LB0/c;

    .line 81
    .line 82
    new-array v12, v9, [LO0/i$c;

    .line 83
    .line 84
    invoke-direct {v7, v1, v12}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_4
    if-eqz v6, :cond_5

    .line 88
    .line 89
    invoke-virtual {v7, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    move-object v6, v5

    .line 93
    :cond_5
    invoke-virtual {v7, v10}, LB0/c;->e(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_6
    :goto_3
    iget-object v10, v10, LO0/i$c;->f:LO0/i$c;

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_7
    if-ne v11, v8, :cond_8

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_8
    :goto_4
    invoke-static {v7}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    goto :goto_1

    .line 107
    :cond_9
    iget-boolean v6, v0, LO0/i$c;->H:Z

    .line 108
    .line 109
    if-eqz v6, :cond_a

    .line 110
    .line 111
    iget-object v6, p0, Li1/n;->a:LB0/c;

    .line 112
    .line 113
    iget-object v7, v6, LB0/c;->a:[Ljava/lang/Object;

    .line 114
    .line 115
    iget v6, v6, LB0/c;->c:I

    .line 116
    .line 117
    move v10, v1

    .line 118
    :goto_5
    if-ge v10, v6, :cond_a

    .line 119
    .line 120
    aget-object v11, v7, v10

    .line 121
    .line 122
    check-cast v11, Li1/m;

    .line 123
    .line 124
    iget-object v12, p0, Li1/m;->f:Lo1/d0;

    .line 125
    .line 126
    invoke-static {v12}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v11, p1, p2}, Li1/m;->e(Li1/j;Z)Z

    .line 130
    .line 131
    .line 132
    add-int/lit8 v10, v10, 0x1

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :cond_a
    iget-boolean p0, v0, LO0/i$c;->H:Z

    .line 136
    .line 137
    if-eqz p0, :cond_12

    .line 138
    .line 139
    move-object p0, v5

    .line 140
    :goto_6
    if-eqz v0, :cond_12

    .line 141
    .line 142
    instance-of p1, v0, Lo1/D0;

    .line 143
    .line 144
    if-eqz p1, :cond_b

    .line 145
    .line 146
    check-cast v0, Lo1/D0;

    .line 147
    .line 148
    sget-object p1, Li1/p;->Main:Li1/p;

    .line 149
    .line 150
    invoke-interface {v0, v2, p1, v3, v4}, Lo1/D0;->p0(Li1/o;Li1/p;J)V

    .line 151
    .line 152
    .line 153
    goto :goto_9

    .line 154
    :cond_b
    iget p1, v0, LO0/i$c;->c:I

    .line 155
    .line 156
    and-int/2addr p1, v9

    .line 157
    if-eqz p1, :cond_11

    .line 158
    .line 159
    instance-of p1, v0, Lo1/m;

    .line 160
    .line 161
    if-eqz p1, :cond_11

    .line 162
    .line 163
    move-object p1, v0

    .line 164
    check-cast p1, Lo1/m;

    .line 165
    .line 166
    iget-object p1, p1, Lo1/m;->M:LO0/i$c;

    .line 167
    .line 168
    move p2, v1

    .line 169
    :goto_7
    if-eqz p1, :cond_10

    .line 170
    .line 171
    iget v6, p1, LO0/i$c;->c:I

    .line 172
    .line 173
    and-int/2addr v6, v9

    .line 174
    if-eqz v6, :cond_f

    .line 175
    .line 176
    add-int/lit8 p2, p2, 0x1

    .line 177
    .line 178
    if-ne p2, v8, :cond_c

    .line 179
    .line 180
    move-object v0, p1

    .line 181
    goto :goto_8

    .line 182
    :cond_c
    if-nez p0, :cond_d

    .line 183
    .line 184
    new-instance p0, LB0/c;

    .line 185
    .line 186
    new-array v6, v9, [LO0/i$c;

    .line 187
    .line 188
    invoke-direct {p0, v1, v6}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    :cond_d
    if-eqz v0, :cond_e

    .line 192
    .line 193
    invoke-virtual {p0, v0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    move-object v0, v5

    .line 197
    :cond_e
    invoke-virtual {p0, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    :cond_f
    :goto_8
    iget-object p1, p1, LO0/i$c;->f:LO0/i$c;

    .line 201
    .line 202
    goto :goto_7

    .line 203
    :cond_10
    if-ne p2, v8, :cond_11

    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_11
    :goto_9
    invoke-static {p0}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    goto :goto_6

    .line 211
    :cond_12
    return v8
.end method

.method public final f(JLF/H;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LF/H<",
            "Li1/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li1/m;->d:Lj1/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lj1/c;->b(J)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p3, p0}, LF/P;->c(Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ltz v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0, p1, p2}, Lj1/c;->c(J)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Li1/m;->e:LF/u;

    .line 20
    .line 21
    invoke-virtual {v0, p1, p2}, LF/u;->j(J)V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    iget-object p0, p0, Li1/n;->a:LB0/c;

    .line 25
    .line 26
    iget-object v0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 27
    .line 28
    iget p0, p0, LB0/c;->c:I

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_1
    if-ge v1, p0, :cond_2

    .line 32
    .line 33
    aget-object v2, v0, v1

    .line 34
    .line 35
    check-cast v2, Li1/m;

    .line 36
    .line 37
    invoke-virtual {v2, p1, p2, p3}, Li1/m;->f(JLF/H;)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v1, v1, 0x1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Node(modifierNode="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Li1/m;->c:LO0/i$c;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", children="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Li1/n;->a:LB0/c;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", pointerIds="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Li1/m;->d:Lj1/c;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const/16 p0, 0x29

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method
