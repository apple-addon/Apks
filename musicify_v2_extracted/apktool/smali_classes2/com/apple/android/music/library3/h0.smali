.class public final Lcom/apple/android/music/library3/h0;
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

.field public final synthetic e:LX/g;

.field public final synthetic f:LU5/x;


# direct methods
.method public constructor <init>(Lz0/t0;LU1/n;Loi/a;LQ7/e;LX/g;LU5/x;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/h0;->a:Lz0/t0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library3/h0;->b:LU1/n;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library3/h0;->c:Loi/a;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/library3/h0;->d:LQ7/e;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/library3/h0;->e:LX/g;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/library3/h0;->f:LU5/x;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 61

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    check-cast v2, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v3, p2

    .line 8
    .line 9
    check-cast v3, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const/4 v4, 0x3

    .line 16
    and-int/2addr v3, v4

    .line 17
    const/4 v5, 0x2

    .line 18
    if-ne v3, v5, :cond_1

    .line 19
    .line 20
    invoke-interface {v2}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v2}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object v3, v0, Lcom/apple/android/music/library3/h0;->a:Lz0/t0;

    .line 33
    .line 34
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    invoke-interface {v3, v5}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v3, v0, Lcom/apple/android/music/library3/h0;->b:LU1/n;

    .line 40
    .line 41
    iget v5, v3, LU1/j;->b:I

    .line 42
    .line 43
    invoke-virtual {v3}, LU1/n;->n()V

    .line 44
    .line 45
    .line 46
    const v6, 0x8b0cda

    .line 47
    .line 48
    .line 49
    invoke-interface {v2, v6}, Lz0/n;->P(I)V

    .line 50
    .line 51
    .line 52
    const v6, 0x7f0705a5

    .line 53
    .line 54
    .line 55
    invoke-static {v2, v6}, LE1/M;->f(Lz0/n;I)F

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    invoke-virtual {v3, v7}, LU1/j;->g(F)LU1/j$a;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    invoke-static {v2, v6}, LE1/M;->f(Lz0/n;I)F

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    invoke-virtual {v3, v6}, LU1/j;->c(F)LU1/j$a;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    const v8, 0x7f0700cb

    .line 72
    .line 73
    .line 74
    invoke-static {v2, v8}, LE1/M;->f(Lz0/n;I)F

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    invoke-virtual {v3, v9}, LU1/j;->f(F)LU1/j$b;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    invoke-static {v2, v8}, LE1/M;->f(Lz0/n;I)F

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    invoke-virtual {v3, v8}, LU1/j;->d(F)LU1/j$b;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-virtual {v3}, LU1/n;->m()LU1/n$b;

    .line 91
    .line 92
    .line 93
    move-result-object v10

    .line 94
    iget-object v10, v10, LU1/n$b;->a:LU1/n;

    .line 95
    .line 96
    invoke-virtual {v10}, LU1/n;->l()LU1/g;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    invoke-virtual {v10}, LU1/n;->l()LU1/g;

    .line 101
    .line 102
    .line 103
    move-result-object v12

    .line 104
    invoke-virtual {v10}, LU1/n;->l()LU1/g;

    .line 105
    .line 106
    .line 107
    move-result-object v13

    .line 108
    invoke-virtual {v10}, LU1/n;->l()LU1/g;

    .line 109
    .line 110
    .line 111
    move-result-object v10

    .line 112
    iget-object v14, v0, Lcom/apple/android/music/library3/h0;->d:LQ7/e;

    .line 113
    .line 114
    iget-object v15, v14, LQ7/e;->b:Ljava/lang/String;

    .line 115
    .line 116
    const-string v27, ""

    .line 117
    .line 118
    if-nez v15, :cond_2

    .line 119
    .line 120
    move-object/from16 v15, v27

    .line 121
    .line 122
    :cond_2
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 123
    .line 124
    invoke-interface {v2, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v16

    .line 128
    move-object/from16 v4, v16

    .line 129
    .line 130
    check-cast v4, Lbc/g;

    .line 131
    .line 132
    iget-object v4, v4, Lbc/g;->u:Lg8/a;

    .line 133
    .line 134
    invoke-virtual {v4, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 135
    .line 136
    .line 137
    move-result-object v22

    .line 138
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 139
    .line 140
    invoke-interface {v2, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v16

    .line 144
    move-object/from16 v17, v3

    .line 145
    .line 146
    move-object/from16 v3, v16

    .line 147
    .line 148
    check-cast v3, Lbc/a;

    .line 149
    .line 150
    move-object/from16 p2, v4

    .line 151
    .line 152
    iget-wide v3, v3, Lbc/a;->z:J

    .line 153
    .line 154
    move-object/from16 v16, v6

    .line 155
    .line 156
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 157
    .line 158
    move-wide/from16 v18, v3

    .line 159
    .line 160
    const v3, 0x4e90e

    .line 161
    .line 162
    .line 163
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 164
    .line 165
    .line 166
    invoke-interface {v2, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    invoke-interface {v2, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    or-int/2addr v3, v4

    .line 175
    invoke-interface {v2, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    or-int/2addr v3, v4

    .line 180
    invoke-interface {v2, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    or-int/2addr v3, v4

    .line 185
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    move-object/from16 v20, v10

    .line 190
    .line 191
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 192
    .line 193
    if-nez v3, :cond_3

    .line 194
    .line 195
    if-ne v4, v10, :cond_4

    .line 196
    .line 197
    :cond_3
    new-instance v4, Lcom/apple/android/music/library3/Y;

    .line 198
    .line 199
    invoke-direct {v4, v12, v7, v9, v8}, Lcom/apple/android/music/library3/Y;-><init>(LU1/g;LU1/j$a;LU1/j$b;LU1/j$b;)V

    .line 200
    .line 201
    .line 202
    invoke-interface {v2, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_4
    check-cast v4, Loi/l;

    .line 206
    .line 207
    invoke-interface {v2}, Lz0/n;->J()V

    .line 208
    .line 209
    .line 210
    invoke-static {v6, v11, v4}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    move-object v4, v14

    .line 215
    new-instance v14, LK1/h;

    .line 216
    .line 217
    const/4 v7, 0x3

    .line 218
    invoke-direct {v14, v7}, LK1/h;-><init>(I)V

    .line 219
    .line 220
    .line 221
    const/16 v25, 0x0

    .line 222
    .line 223
    const v26, 0x1fbf8

    .line 224
    .line 225
    .line 226
    move-object/from16 v23, v6

    .line 227
    .line 228
    move/from16 v21, v7

    .line 229
    .line 230
    const-wide/16 v6, 0x0

    .line 231
    .line 232
    move-object/from16 v24, v8

    .line 233
    .line 234
    const/4 v8, 0x0

    .line 235
    move-object/from16 v28, v9

    .line 236
    .line 237
    const/4 v9, 0x0

    .line 238
    move-object/from16 v29, v10

    .line 239
    .line 240
    const/4 v10, 0x0

    .line 241
    move-object/from16 v30, v11

    .line 242
    .line 243
    move-object/from16 v31, v12

    .line 244
    .line 245
    const-wide/16 v11, 0x0

    .line 246
    .line 247
    move-object/from16 v32, v13

    .line 248
    .line 249
    const/4 v13, 0x0

    .line 250
    move-object/from16 v33, v16

    .line 251
    .line 252
    move-object/from16 v34, v23

    .line 253
    .line 254
    move-object/from16 v23, v2

    .line 255
    .line 256
    move-object v2, v15

    .line 257
    const-wide/16 v15, 0x0

    .line 258
    .line 259
    move-object/from16 v35, v17

    .line 260
    .line 261
    const/16 v17, 0x0

    .line 262
    .line 263
    move-object/from16 v36, v4

    .line 264
    .line 265
    move-wide/from16 v59, v18

    .line 266
    .line 267
    move/from16 v19, v5

    .line 268
    .line 269
    move-wide/from16 v4, v59

    .line 270
    .line 271
    const/16 v18, 0x0

    .line 272
    .line 273
    move/from16 v37, v19

    .line 274
    .line 275
    const/16 v19, 0x0

    .line 276
    .line 277
    move-object/from16 v38, v20

    .line 278
    .line 279
    const/16 v20, 0x0

    .line 280
    .line 281
    move/from16 v39, v21

    .line 282
    .line 283
    const/16 v21, 0x0

    .line 284
    .line 285
    move-object/from16 v40, v24

    .line 286
    .line 287
    const/16 v24, 0x0

    .line 288
    .line 289
    move-object/from16 v49, p2

    .line 290
    .line 291
    move-object/from16 v51, v29

    .line 292
    .line 293
    move-object/from16 v45, v30

    .line 294
    .line 295
    move-object/from16 v46, v31

    .line 296
    .line 297
    move-object/from16 v47, v32

    .line 298
    .line 299
    move-object/from16 v43, v33

    .line 300
    .line 301
    move-object/from16 v50, v34

    .line 302
    .line 303
    move-object/from16 v41, v35

    .line 304
    .line 305
    move-object/from16 v0, v36

    .line 306
    .line 307
    move/from16 v42, v37

    .line 308
    .line 309
    move-object/from16 v48, v38

    .line 310
    .line 311
    move-object/from16 v44, v40

    .line 312
    .line 313
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 314
    .line 315
    .line 316
    move-object/from16 v2, v23

    .line 317
    .line 318
    iget-object v3, v0, LQ7/e;->d:Ljava/lang/String;

    .line 319
    .line 320
    if-nez v3, :cond_5

    .line 321
    .line 322
    move-object/from16 v3, v27

    .line 323
    .line 324
    :cond_5
    invoke-interface {v2, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    check-cast v4, Lbc/g;

    .line 329
    .line 330
    iget-object v4, v4, Lbc/g;->t:Lg8/a;

    .line 331
    .line 332
    invoke-virtual {v4, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 333
    .line 334
    .line 335
    move-result-object v22

    .line 336
    move-object/from16 v4, v49

    .line 337
    .line 338
    invoke-interface {v2, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    check-cast v4, Lbc/a;

    .line 343
    .line 344
    iget-wide v4, v4, Lbc/a;->z:J

    .line 345
    .line 346
    const v6, 0x5349a

    .line 347
    .line 348
    .line 349
    invoke-interface {v2, v6}, Lz0/n;->P(I)V

    .line 350
    .line 351
    .line 352
    move-object/from16 v6, v28

    .line 353
    .line 354
    invoke-interface {v2, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v7

    .line 358
    move-object/from16 v8, v44

    .line 359
    .line 360
    invoke-interface {v2, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v9

    .line 364
    or-int/2addr v7, v9

    .line 365
    move-object/from16 v9, v45

    .line 366
    .line 367
    invoke-interface {v2, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v10

    .line 371
    or-int/2addr v7, v10

    .line 372
    move-object/from16 v10, v47

    .line 373
    .line 374
    invoke-interface {v2, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result v11

    .line 378
    or-int/2addr v7, v11

    .line 379
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v11

    .line 383
    if-nez v7, :cond_6

    .line 384
    .line 385
    move-object/from16 v7, v51

    .line 386
    .line 387
    if-ne v11, v7, :cond_7

    .line 388
    .line 389
    goto :goto_1

    .line 390
    :cond_6
    move-object/from16 v7, v51

    .line 391
    .line 392
    :goto_1
    new-instance v11, Lcom/apple/android/music/library3/Z;

    .line 393
    .line 394
    invoke-direct {v11, v6, v8, v9, v10}, Lcom/apple/android/music/library3/Z;-><init>(LU1/j$b;LU1/j$b;LU1/g;LU1/g;)V

    .line 395
    .line 396
    .line 397
    invoke-interface {v2, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    :cond_7
    check-cast v11, Loi/l;

    .line 401
    .line 402
    invoke-interface {v2}, Lz0/n;->J()V

    .line 403
    .line 404
    .line 405
    move-object/from16 v9, v46

    .line 406
    .line 407
    move-object/from16 v12, v50

    .line 408
    .line 409
    invoke-static {v12, v9, v11}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 410
    .line 411
    .line 412
    move-result-object v11

    .line 413
    new-instance v14, LK1/h;

    .line 414
    .line 415
    const/4 v13, 0x3

    .line 416
    invoke-direct {v14, v13}, LK1/h;-><init>(I)V

    .line 417
    .line 418
    .line 419
    const/16 v25, 0x0

    .line 420
    .line 421
    const v26, 0x1fbf8

    .line 422
    .line 423
    .line 424
    move-object/from16 v28, v6

    .line 425
    .line 426
    move-object/from16 v29, v7

    .line 427
    .line 428
    const-wide/16 v6, 0x0

    .line 429
    .line 430
    move-object/from16 v44, v8

    .line 431
    .line 432
    const/4 v8, 0x0

    .line 433
    move-object/from16 v46, v9

    .line 434
    .line 435
    const/4 v9, 0x0

    .line 436
    move-object/from16 v47, v10

    .line 437
    .line 438
    const/4 v10, 0x0

    .line 439
    move-object/from16 v23, v2

    .line 440
    .line 441
    move-object v2, v3

    .line 442
    move-object v3, v11

    .line 443
    move-object/from16 v34, v12

    .line 444
    .line 445
    const-wide/16 v11, 0x0

    .line 446
    .line 447
    const/4 v13, 0x0

    .line 448
    const-wide/16 v15, 0x0

    .line 449
    .line 450
    const/16 v17, 0x0

    .line 451
    .line 452
    const/16 v18, 0x0

    .line 453
    .line 454
    const/16 v19, 0x0

    .line 455
    .line 456
    const/16 v20, 0x0

    .line 457
    .line 458
    const/16 v21, 0x0

    .line 459
    .line 460
    const/16 v24, 0x0

    .line 461
    .line 462
    move-object/from16 v52, v28

    .line 463
    .line 464
    move-object/from16 v57, v29

    .line 465
    .line 466
    move-object/from16 v56, v34

    .line 467
    .line 468
    move-object/from16 v53, v44

    .line 469
    .line 470
    move-object/from16 v54, v46

    .line 471
    .line 472
    move-object/from16 v55, v47

    .line 473
    .line 474
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 475
    .line 476
    .line 477
    move-object/from16 v2, v23

    .line 478
    .line 479
    iget-object v3, v0, LQ7/e;->e:Ljava/lang/String;

    .line 480
    .line 481
    if-nez v3, :cond_8

    .line 482
    .line 483
    goto :goto_2

    .line 484
    :cond_8
    move-object/from16 v27, v3

    .line 485
    .line 486
    :goto_2
    invoke-interface {v2, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v1

    .line 490
    check-cast v1, Lbc/g;

    .line 491
    .line 492
    iget-object v1, v1, Lbc/g;->u:Lg8/a;

    .line 493
    .line 494
    invoke-virtual {v1, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 495
    .line 496
    .line 497
    move-result-object v22

    .line 498
    const v1, 0x7f06010b

    .line 499
    .line 500
    .line 501
    invoke-static {v2, v1}, Lu1/a;->a(Lz0/n;I)J

    .line 502
    .line 503
    .line 504
    move-result-wide v4

    .line 505
    move-object/from16 v1, v56

    .line 506
    .line 507
    const/4 v13, 0x3

    .line 508
    invoke-static {v1, v13}, LS/f1;->x(LO0/i;I)LO0/i;

    .line 509
    .line 510
    .line 511
    move-result-object v3

    .line 512
    const v6, 0x5a4d8

    .line 513
    .line 514
    .line 515
    invoke-interface {v2, v6}, Lz0/n;->P(I)V

    .line 516
    .line 517
    .line 518
    move-object/from16 v6, v52

    .line 519
    .line 520
    invoke-interface {v2, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 521
    .line 522
    .line 523
    move-result v7

    .line 524
    move-object/from16 v8, v53

    .line 525
    .line 526
    invoke-interface {v2, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    move-result v9

    .line 530
    or-int/2addr v7, v9

    .line 531
    move-object/from16 v9, v54

    .line 532
    .line 533
    invoke-interface {v2, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result v10

    .line 537
    or-int/2addr v7, v10

    .line 538
    move-object/from16 v10, v43

    .line 539
    .line 540
    invoke-interface {v2, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    move-result v11

    .line 544
    or-int/2addr v7, v11

    .line 545
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v11

    .line 549
    if-nez v7, :cond_9

    .line 550
    .line 551
    move-object/from16 v7, v57

    .line 552
    .line 553
    if-ne v11, v7, :cond_a

    .line 554
    .line 555
    goto :goto_3

    .line 556
    :cond_9
    move-object/from16 v7, v57

    .line 557
    .line 558
    :goto_3
    new-instance v11, Lcom/apple/android/music/library3/a0;

    .line 559
    .line 560
    invoke-direct {v11, v9, v10, v6, v8}, Lcom/apple/android/music/library3/a0;-><init>(LU1/g;LU1/j$a;LU1/j$b;LU1/j$b;)V

    .line 561
    .line 562
    .line 563
    invoke-interface {v2, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 564
    .line 565
    .line 566
    :cond_a
    check-cast v11, Loi/l;

    .line 567
    .line 568
    invoke-interface {v2}, Lz0/n;->J()V

    .line 569
    .line 570
    .line 571
    move-object/from16 v10, v55

    .line 572
    .line 573
    invoke-static {v3, v10, v11}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 574
    .line 575
    .line 576
    move-result-object v12

    .line 577
    const v3, 0x5ee12

    .line 578
    .line 579
    .line 580
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 581
    .line 582
    .line 583
    move-object/from16 v3, p0

    .line 584
    .line 585
    iget-object v6, v3, Lcom/apple/android/music/library3/h0;->e:LX/g;

    .line 586
    .line 587
    invoke-interface {v2, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 588
    .line 589
    .line 590
    move-result v8

    .line 591
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 592
    .line 593
    .line 594
    move-result-object v9

    .line 595
    if-nez v8, :cond_b

    .line 596
    .line 597
    if-ne v9, v7, :cond_c

    .line 598
    .line 599
    :cond_b
    new-instance v9, Lcom/apple/android/music/library3/b0;

    .line 600
    .line 601
    const/4 v8, 0x0

    .line 602
    invoke-direct {v9, v6, v8}, Lcom/apple/android/music/library3/b0;-><init>(Ljava/lang/Object;I)V

    .line 603
    .line 604
    .line 605
    invoke-interface {v2, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 606
    .line 607
    .line 608
    :cond_c
    move-object/from16 v16, v9

    .line 609
    .line 610
    check-cast v16, Loi/a;

    .line 611
    .line 612
    invoke-interface {v2}, Lz0/n;->J()V

    .line 613
    .line 614
    .line 615
    const/4 v14, 0x0

    .line 616
    const/16 v17, 0xf

    .line 617
    .line 618
    const/4 v13, 0x0

    .line 619
    const/4 v15, 0x0

    .line 620
    invoke-static/range {v12 .. v17}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 621
    .line 622
    .line 623
    move-result-object v6

    .line 624
    new-instance v14, LK1/h;

    .line 625
    .line 626
    const/4 v13, 0x3

    .line 627
    invoke-direct {v14, v13}, LK1/h;-><init>(I)V

    .line 628
    .line 629
    .line 630
    const/16 v25, 0x0

    .line 631
    .line 632
    const v26, 0x1fbf8

    .line 633
    .line 634
    .line 635
    move-object v3, v6

    .line 636
    move-object/from16 v29, v7

    .line 637
    .line 638
    const-wide/16 v6, 0x0

    .line 639
    .line 640
    const/4 v8, 0x0

    .line 641
    const/4 v9, 0x0

    .line 642
    const/4 v10, 0x0

    .line 643
    const-wide/16 v11, 0x0

    .line 644
    .line 645
    const/4 v13, 0x0

    .line 646
    const-wide/16 v15, 0x0

    .line 647
    .line 648
    const/16 v17, 0x0

    .line 649
    .line 650
    const/16 v18, 0x0

    .line 651
    .line 652
    const/16 v19, 0x0

    .line 653
    .line 654
    const/16 v20, 0x0

    .line 655
    .line 656
    const/16 v21, 0x0

    .line 657
    .line 658
    const/16 v24, 0x0

    .line 659
    .line 660
    move-object/from16 v36, v0

    .line 661
    .line 662
    move-object/from16 v23, v2

    .line 663
    .line 664
    move-object/from16 v2, v27

    .line 665
    .line 666
    move-object/from16 v58, v29

    .line 667
    .line 668
    move-object/from16 v0, p0

    .line 669
    .line 670
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 671
    .line 672
    .line 673
    move-object/from16 v2, v23

    .line 674
    .line 675
    const/4 v3, 0x0

    .line 676
    const/4 v13, 0x3

    .line 677
    invoke-static {v1, v3, v13}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 678
    .line 679
    .line 680
    move-result-object v4

    .line 681
    const v1, 0x60ce2

    .line 682
    .line 683
    .line 684
    invoke-interface {v2, v1}, Lz0/n;->P(I)V

    .line 685
    .line 686
    .line 687
    iget-object v1, v0, Lcom/apple/android/music/library3/h0;->f:LU5/x;

    .line 688
    .line 689
    invoke-interface {v2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 690
    .line 691
    .line 692
    move-result v3

    .line 693
    move-object/from16 v5, v36

    .line 694
    .line 695
    invoke-interface {v2, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 696
    .line 697
    .line 698
    move-result v6

    .line 699
    or-int/2addr v3, v6

    .line 700
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    move-result-object v6

    .line 704
    if-nez v3, :cond_d

    .line 705
    .line 706
    move-object/from16 v3, v58

    .line 707
    .line 708
    if-ne v6, v3, :cond_e

    .line 709
    .line 710
    goto :goto_4

    .line 711
    :cond_d
    move-object/from16 v3, v58

    .line 712
    .line 713
    :goto_4
    new-instance v6, Lcom/apple/android/music/library3/c0;

    .line 714
    .line 715
    invoke-direct {v6, v1, v5}, Lcom/apple/android/music/library3/c0;-><init>(LU5/x;LQ7/e;)V

    .line 716
    .line 717
    .line 718
    invoke-interface {v2, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 719
    .line 720
    .line 721
    :cond_e
    move-object v8, v6

    .line 722
    check-cast v8, Loi/a;

    .line 723
    .line 724
    invoke-interface {v2}, Lz0/n;->J()V

    .line 725
    .line 726
    .line 727
    const/4 v6, 0x0

    .line 728
    const/16 v9, 0xf

    .line 729
    .line 730
    const/4 v5, 0x0

    .line 731
    const/4 v7, 0x0

    .line 732
    invoke-static/range {v4 .. v9}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 733
    .line 734
    .line 735
    move-result-object v1

    .line 736
    const v4, 0x61d92

    .line 737
    .line 738
    .line 739
    invoke-interface {v2, v4}, Lz0/n;->P(I)V

    .line 740
    .line 741
    .line 742
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v4

    .line 746
    if-ne v4, v3, :cond_f

    .line 747
    .line 748
    sget-object v4, Lcom/apple/android/music/library3/d0;->a:Lcom/apple/android/music/library3/d0;

    .line 749
    .line 750
    invoke-interface {v2, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 751
    .line 752
    .line 753
    :cond_f
    check-cast v4, Loi/l;

    .line 754
    .line 755
    invoke-interface {v2}, Lz0/n;->J()V

    .line 756
    .line 757
    .line 758
    move-object/from16 v3, v48

    .line 759
    .line 760
    invoke-static {v1, v3, v4}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 761
    .line 762
    .line 763
    move-result-object v1

    .line 764
    const/4 v8, 0x0

    .line 765
    invoke-static {v1, v2, v8}, Lcom/apple/android/music/library3/v0;->a(LO0/i;Lz0/n;I)V

    .line 766
    .line 767
    .line 768
    invoke-interface {v2}, Lz0/n;->J()V

    .line 769
    .line 770
    .line 771
    move-object/from16 v1, v41

    .line 772
    .line 773
    iget v1, v1, LU1/j;->b:I

    .line 774
    .line 775
    move/from16 v3, v42

    .line 776
    .line 777
    if-eq v1, v3, :cond_10

    .line 778
    .line 779
    sget-object v1, Lz0/V;->a:Lz0/S;

    .line 780
    .line 781
    iget-object v0, v0, Lcom/apple/android/music/library3/h0;->c:Loi/a;

    .line 782
    .line 783
    invoke-interface {v2, v0}, Lz0/n;->D(Loi/a;)V

    .line 784
    .line 785
    .line 786
    :cond_10
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 787
    .line 788
    return-object v0
.end method
