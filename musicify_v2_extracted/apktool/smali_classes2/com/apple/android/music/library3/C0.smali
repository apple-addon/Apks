.class public final Lcom/apple/android/music/library3/C0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:LU1/n;

.field public final synthetic c:Loi/a;

.field public final synthetic d:LQ7/e;


# direct methods
.method public constructor <init>(Lz0/t0;LU1/n;Loi/a;LQ7/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/C0;->a:Lz0/t0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library3/C0;->b:LU1/n;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library3/C0;->c:Loi/a;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/library3/C0;->d:LQ7/e;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 56

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    check-cast v8, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x3

    .line 16
    and-int/2addr v1, v2

    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v1, v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v8}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_8

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/apple/android/music/library3/C0;->a:Lz0/t0;

    .line 33
    .line 34
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    invoke-interface {v1, v3}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, v0, Lcom/apple/android/music/library3/C0;->b:LU1/n;

    .line 40
    .line 41
    iget v3, v1, LU1/j;->b:I

    .line 42
    .line 43
    invoke-virtual {v1}, LU1/n;->n()V

    .line 44
    .line 45
    .line 46
    const v4, 0x54c3a9c5

    .line 47
    .line 48
    .line 49
    invoke-interface {v8, v4}, Lz0/n;->P(I)V

    .line 50
    .line 51
    .line 52
    const v4, 0x7f0700e6

    .line 53
    .line 54
    .line 55
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    invoke-virtual {v1, v5}, LU1/j;->f(F)LU1/j$b;

    .line 60
    .line 61
    .line 62
    move-result-object v13

    .line 63
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    invoke-virtual {v1, v4}, LU1/j;->d(F)LU1/j$b;

    .line 68
    .line 69
    .line 70
    move-result-object v14

    .line 71
    const v4, 0x7f0703c4

    .line 72
    .line 73
    .line 74
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    invoke-virtual {v1, v5}, LU1/j;->g(F)LU1/j$a;

    .line 79
    .line 80
    .line 81
    move-result-object v12

    .line 82
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    invoke-virtual {v1, v4}, LU1/j;->c(F)LU1/j$a;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v1}, LU1/n;->m()LU1/n$b;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    iget-object v5, v5, LU1/n$b;->a:LU1/n;

    .line 95
    .line 96
    invoke-virtual {v5}, LU1/n;->l()LU1/g;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    invoke-virtual {v5}, LU1/n;->l()LU1/g;

    .line 101
    .line 102
    .line 103
    move-result-object v11

    .line 104
    invoke-virtual {v5}, LU1/n;->l()LU1/g;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    const v7, 0x7f0705a8

    .line 109
    .line 110
    .line 111
    invoke-static {v8, v7}, LE1/M;->f(Lz0/n;I)F

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    iget-object v7, v0, Lcom/apple/android/music/library3/C0;->d:LQ7/e;

    .line 116
    .line 117
    iget-object v9, v7, LQ7/e;->b:Ljava/lang/String;

    .line 118
    .line 119
    const-string v26, ""

    .line 120
    .line 121
    if-nez v9, :cond_2

    .line 122
    .line 123
    move-object/from16 v15, v26

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_2
    move-object v15, v9

    .line 127
    :goto_1
    sget-object v9, LRb/n;->e:Lz0/E1;

    .line 128
    .line 129
    invoke-interface {v8, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v16

    .line 133
    move-object/from16 v2, v16

    .line 134
    .line 135
    check-cast v2, Lbc/g;

    .line 136
    .line 137
    iget-object v2, v2, Lbc/g;->v:Lg8/a;

    .line 138
    .line 139
    invoke-virtual {v2, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 140
    .line 141
    .line 142
    move-result-object v21

    .line 143
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 144
    .line 145
    invoke-interface {v8, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v16

    .line 149
    move-object/from16 v17, v1

    .line 150
    .line 151
    move-object/from16 v1, v16

    .line 152
    .line 153
    check-cast v1, Lbc/a;

    .line 154
    .line 155
    move-object/from16 p2, v2

    .line 156
    .line 157
    iget-wide v1, v1, Lbc/a;->J:J

    .line 158
    .line 159
    move-object/from16 v16, v5

    .line 160
    .line 161
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 162
    .line 163
    move-wide/from16 v18, v1

    .line 164
    .line 165
    const v1, -0x70e08306

    .line 166
    .line 167
    .line 168
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 169
    .line 170
    .line 171
    invoke-interface {v8, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    invoke-interface {v8, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    or-int/2addr v1, v2

    .line 180
    invoke-interface {v8, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    or-int/2addr v1, v2

    .line 185
    invoke-interface {v8, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    or-int/2addr v1, v2

    .line 190
    invoke-interface {v8, v10}, Lz0/n;->d(F)Z

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    or-int/2addr v1, v2

    .line 195
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    move-object/from16 v20, v7

    .line 200
    .line 201
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 202
    .line 203
    if-nez v1, :cond_3

    .line 204
    .line 205
    if-ne v2, v7, :cond_4

    .line 206
    .line 207
    :cond_3
    move-object v1, v9

    .line 208
    goto :goto_2

    .line 209
    :cond_4
    move-object v1, v9

    .line 210
    goto :goto_3

    .line 211
    :goto_2
    new-instance v9, Lcom/apple/android/music/library3/x0;

    .line 212
    .line 213
    invoke-direct/range {v9 .. v14}, Lcom/apple/android/music/library3/x0;-><init>(FLU1/g;LU1/j$a;LU1/j$b;LU1/j$b;)V

    .line 214
    .line 215
    .line 216
    invoke-interface {v8, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    move-object v2, v9

    .line 220
    :goto_3
    check-cast v2, Loi/l;

    .line 221
    .line 222
    invoke-interface {v8}, Lz0/n;->J()V

    .line 223
    .line 224
    .line 225
    invoke-static {v5, v6, v2}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    move-object v10, v13

    .line 230
    new-instance v13, LK1/h;

    .line 231
    .line 232
    const/4 v9, 0x3

    .line 233
    invoke-direct {v13, v9}, LK1/h;-><init>(I)V

    .line 234
    .line 235
    .line 236
    const/16 v24, 0x0

    .line 237
    .line 238
    const v25, 0x1fbf8

    .line 239
    .line 240
    .line 241
    move-object/from16 v22, v5

    .line 242
    .line 243
    move-object v12, v6

    .line 244
    const-wide/16 v5, 0x0

    .line 245
    .line 246
    move-object/from16 v23, v7

    .line 247
    .line 248
    const/4 v7, 0x0

    .line 249
    move-object/from16 v27, v22

    .line 250
    .line 251
    move-object/from16 v22, v8

    .line 252
    .line 253
    const/4 v8, 0x0

    .line 254
    move/from16 v28, v9

    .line 255
    .line 256
    const/4 v9, 0x0

    .line 257
    move-object/from16 v29, v10

    .line 258
    .line 259
    move-object/from16 v30, v11

    .line 260
    .line 261
    const-wide/16 v10, 0x0

    .line 262
    .line 263
    move-object/from16 v31, v12

    .line 264
    .line 265
    const/4 v12, 0x0

    .line 266
    move-object/from16 v33, v1

    .line 267
    .line 268
    move-object/from16 v32, v14

    .line 269
    .line 270
    move-object v1, v15

    .line 271
    const-wide/16 v14, 0x0

    .line 272
    .line 273
    move-object/from16 v34, v16

    .line 274
    .line 275
    const/16 v16, 0x0

    .line 276
    .line 277
    move-object/from16 v35, v17

    .line 278
    .line 279
    const/16 v17, 0x0

    .line 280
    .line 281
    move-object/from16 v36, v4

    .line 282
    .line 283
    move-wide/from16 v54, v18

    .line 284
    .line 285
    move/from16 v19, v3

    .line 286
    .line 287
    move-wide/from16 v3, v54

    .line 288
    .line 289
    const/16 v18, 0x0

    .line 290
    .line 291
    move/from16 v37, v19

    .line 292
    .line 293
    const/16 v19, 0x0

    .line 294
    .line 295
    move-object/from16 v38, v20

    .line 296
    .line 297
    const/16 v20, 0x0

    .line 298
    .line 299
    move-object/from16 v39, v23

    .line 300
    .line 301
    const/16 v23, 0x0

    .line 302
    .line 303
    move-object/from16 v48, p2

    .line 304
    .line 305
    move-object/from16 v49, v27

    .line 306
    .line 307
    move-object/from16 v45, v30

    .line 308
    .line 309
    move-object/from16 v44, v31

    .line 310
    .line 311
    move-object/from16 v42, v32

    .line 312
    .line 313
    move-object/from16 v47, v33

    .line 314
    .line 315
    move-object/from16 v46, v34

    .line 316
    .line 317
    move-object/from16 v40, v35

    .line 318
    .line 319
    move-object/from16 v43, v36

    .line 320
    .line 321
    move/from16 v41, v37

    .line 322
    .line 323
    move-object/from16 v0, v38

    .line 324
    .line 325
    move-object/from16 v50, v39

    .line 326
    .line 327
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 328
    .line 329
    .line 330
    move-object/from16 v8, v22

    .line 331
    .line 332
    const v1, 0x7f0705a4

    .line 333
    .line 334
    .line 335
    invoke-static {v8, v1}, LE1/M;->f(Lz0/n;I)F

    .line 336
    .line 337
    .line 338
    move-result v14

    .line 339
    iget-object v0, v0, LQ7/e;->d:Ljava/lang/String;

    .line 340
    .line 341
    if-nez v0, :cond_5

    .line 342
    .line 343
    move-object/from16 v1, v26

    .line 344
    .line 345
    :goto_4
    move-object/from16 v0, v47

    .line 346
    .line 347
    goto :goto_5

    .line 348
    :cond_5
    move-object v1, v0

    .line 349
    goto :goto_4

    .line 350
    :goto_5
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    check-cast v0, Lbc/g;

    .line 355
    .line 356
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 357
    .line 358
    invoke-virtual {v0, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 359
    .line 360
    .line 361
    move-result-object v21

    .line 362
    move-object/from16 v0, v48

    .line 363
    .line 364
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    check-cast v0, Lbc/a;

    .line 369
    .line 370
    iget-wide v3, v0, Lbc/a;->z:J

    .line 371
    .line 372
    const v0, -0x70e016f3

    .line 373
    .line 374
    .line 375
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 376
    .line 377
    .line 378
    move-object/from16 v13, v29

    .line 379
    .line 380
    invoke-interface {v8, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    move-result v0

    .line 384
    move-object/from16 v11, v42

    .line 385
    .line 386
    invoke-interface {v8, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v2

    .line 390
    or-int/2addr v0, v2

    .line 391
    move-object/from16 v12, v44

    .line 392
    .line 393
    invoke-interface {v8, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v2

    .line 397
    or-int/2addr v0, v2

    .line 398
    move-object/from16 v2, v46

    .line 399
    .line 400
    invoke-interface {v8, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v5

    .line 404
    or-int/2addr v0, v5

    .line 405
    invoke-interface {v8, v14}, Lz0/n;->d(F)Z

    .line 406
    .line 407
    .line 408
    move-result v5

    .line 409
    or-int/2addr v0, v5

    .line 410
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v5

    .line 414
    if-nez v0, :cond_7

    .line 415
    .line 416
    move-object/from16 v0, v50

    .line 417
    .line 418
    if-ne v5, v0, :cond_6

    .line 419
    .line 420
    goto :goto_6

    .line 421
    :cond_6
    move-object/from16 v46, v2

    .line 422
    .line 423
    move-object v14, v11

    .line 424
    goto :goto_7

    .line 425
    :cond_7
    move-object/from16 v0, v50

    .line 426
    .line 427
    :goto_6
    new-instance v9, Lcom/apple/android/music/library3/y0;

    .line 428
    .line 429
    move-object v10, v13

    .line 430
    move-object v13, v2

    .line 431
    invoke-direct/range {v9 .. v14}, Lcom/apple/android/music/library3/y0;-><init>(LU1/j$b;LU1/j$b;LU1/g;LU1/g;F)V

    .line 432
    .line 433
    .line 434
    move-object v14, v11

    .line 435
    move-object/from16 v46, v13

    .line 436
    .line 437
    move-object v13, v10

    .line 438
    invoke-interface {v8, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 439
    .line 440
    .line 441
    move-object v5, v9

    .line 442
    :goto_7
    check-cast v5, Loi/l;

    .line 443
    .line 444
    invoke-interface {v8}, Lz0/n;->J()V

    .line 445
    .line 446
    .line 447
    move-object/from16 v2, v45

    .line 448
    .line 449
    move-object/from16 v6, v49

    .line 450
    .line 451
    invoke-static {v6, v2, v5}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 452
    .line 453
    .line 454
    move-result-object v5

    .line 455
    move-object/from16 v29, v13

    .line 456
    .line 457
    new-instance v13, LK1/h;

    .line 458
    .line 459
    const/4 v9, 0x3

    .line 460
    invoke-direct {v13, v9}, LK1/h;-><init>(I)V

    .line 461
    .line 462
    .line 463
    const/16 v24, 0x0

    .line 464
    .line 465
    const v25, 0x1fbf8

    .line 466
    .line 467
    .line 468
    move-object v11, v2

    .line 469
    move-object v2, v5

    .line 470
    move-object/from16 v49, v6

    .line 471
    .line 472
    const-wide/16 v5, 0x0

    .line 473
    .line 474
    const/4 v7, 0x0

    .line 475
    move-object/from16 v22, v8

    .line 476
    .line 477
    const/4 v8, 0x0

    .line 478
    const/4 v9, 0x0

    .line 479
    move-object/from16 v45, v11

    .line 480
    .line 481
    const-wide/16 v10, 0x0

    .line 482
    .line 483
    const/4 v12, 0x0

    .line 484
    move-object/from16 v32, v14

    .line 485
    .line 486
    const-wide/16 v14, 0x0

    .line 487
    .line 488
    const/16 v16, 0x0

    .line 489
    .line 490
    const/16 v17, 0x0

    .line 491
    .line 492
    const/16 v18, 0x0

    .line 493
    .line 494
    const/16 v19, 0x0

    .line 495
    .line 496
    const/16 v20, 0x0

    .line 497
    .line 498
    const/16 v23, 0x0

    .line 499
    .line 500
    move-object/from16 v39, v0

    .line 501
    .line 502
    move-object/from16 v51, v32

    .line 503
    .line 504
    move-object/from16 v52, v45

    .line 505
    .line 506
    move-object/from16 v53, v46

    .line 507
    .line 508
    move-object/from16 v0, v49

    .line 509
    .line 510
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 511
    .line 512
    .line 513
    move-object/from16 v8, v22

    .line 514
    .line 515
    const/high16 v1, 0x3f800000    # 1.0f

    .line 516
    .line 517
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    sget-object v1, LRb/n;->f:Lz0/E1;

    .line 522
    .line 523
    invoke-interface {v8, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    check-cast v1, Lbc/f;

    .line 528
    .line 529
    iget-object v1, v1, Lbc/f;->e:La0/g;

    .line 530
    .line 531
    invoke-static {v0, v1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    const v1, -0x70dfbdf2

    .line 536
    .line 537
    .line 538
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 539
    .line 540
    .line 541
    move-object/from16 v13, v29

    .line 542
    .line 543
    invoke-interface {v8, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 544
    .line 545
    .line 546
    move-result v1

    .line 547
    move-object/from16 v14, v51

    .line 548
    .line 549
    invoke-interface {v8, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 550
    .line 551
    .line 552
    move-result v2

    .line 553
    or-int/2addr v1, v2

    .line 554
    move-object/from16 v11, v52

    .line 555
    .line 556
    invoke-interface {v8, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 557
    .line 558
    .line 559
    move-result v2

    .line 560
    or-int/2addr v1, v2

    .line 561
    move-object/from16 v2, v43

    .line 562
    .line 563
    invoke-interface {v8, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 564
    .line 565
    .line 566
    move-result v3

    .line 567
    or-int/2addr v1, v3

    .line 568
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    move-result-object v3

    .line 572
    if-nez v1, :cond_8

    .line 573
    .line 574
    move-object/from16 v1, v39

    .line 575
    .line 576
    if-ne v3, v1, :cond_9

    .line 577
    .line 578
    :cond_8
    new-instance v3, Lcom/apple/android/music/library3/z0;

    .line 579
    .line 580
    invoke-direct {v3, v11, v2, v13, v14}, Lcom/apple/android/music/library3/z0;-><init>(LU1/g;LU1/j$a;LU1/j$b;LU1/j$b;)V

    .line 581
    .line 582
    .line 583
    invoke-interface {v8, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 584
    .line 585
    .line 586
    :cond_9
    check-cast v3, Loi/l;

    .line 587
    .line 588
    invoke-interface {v8}, Lz0/n;->J()V

    .line 589
    .line 590
    .line 591
    move-object/from16 v13, v53

    .line 592
    .line 593
    invoke-static {v0, v13, v3}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 594
    .line 595
    .line 596
    move-result-object v1

    .line 597
    const v0, 0x7f060448

    .line 598
    .line 599
    .line 600
    invoke-static {v8, v0}, Lu1/a;->a(Lz0/n;I)J

    .line 601
    .line 602
    .line 603
    move-result-wide v2

    .line 604
    const v0, 0x7f0603dc

    .line 605
    .line 606
    .line 607
    invoke-static {v8, v0}, Lu1/a;->a(Lz0/n;I)J

    .line 608
    .line 609
    .line 610
    move-result-wide v4

    .line 611
    const/4 v0, 0x0

    .line 612
    int-to-float v7, v0

    .line 613
    const/4 v6, 0x0

    .line 614
    const/16 v9, 0x6000

    .line 615
    .line 616
    const/16 v10, 0x8

    .line 617
    .line 618
    invoke-static/range {v1 .. v10}, Lw0/w3;->d(LO0/i;JJIFLz0/n;II)V

    .line 619
    .line 620
    .line 621
    invoke-interface {v8}, Lz0/n;->J()V

    .line 622
    .line 623
    .line 624
    move-object/from16 v0, v40

    .line 625
    .line 626
    iget v0, v0, LU1/j;->b:I

    .line 627
    .line 628
    move/from16 v1, v41

    .line 629
    .line 630
    if-eq v0, v1, :cond_a

    .line 631
    .line 632
    sget-object v0, Lz0/V;->a:Lz0/S;

    .line 633
    .line 634
    move-object/from16 v0, p0

    .line 635
    .line 636
    iget-object v0, v0, Lcom/apple/android/music/library3/C0;->c:Loi/a;

    .line 637
    .line 638
    invoke-interface {v8, v0}, Lz0/n;->D(Loi/a;)V

    .line 639
    .line 640
    .line 641
    :cond_a
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 642
    .line 643
    return-object v0
.end method
