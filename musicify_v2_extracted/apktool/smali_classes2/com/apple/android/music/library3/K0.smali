.class public final Lcom/apple/android/music/library3/K0;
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
    iput-object p1, p0, Lcom/apple/android/music/library3/K0;->a:Lz0/t0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library3/K0;->b:LU1/n;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library3/K0;->c:Loi/a;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/library3/K0;->d:LQ7/e;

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
    .locals 44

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
    goto/16 :goto_3

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/apple/android/music/library3/K0;->a:Lz0/t0;

    .line 33
    .line 34
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    invoke-interface {v1, v3}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, v0, Lcom/apple/android/music/library3/K0;->b:LU1/n;

    .line 40
    .line 41
    iget v3, v1, LU1/j;->b:I

    .line 42
    .line 43
    invoke-virtual {v1}, LU1/n;->n()V

    .line 44
    .line 45
    .line 46
    const v4, 0x400712bf

    .line 47
    .line 48
    .line 49
    invoke-interface {v8, v4}, Lz0/n;->P(I)V

    .line 50
    .line 51
    .line 52
    const v4, 0x7f0703c4

    .line 53
    .line 54
    .line 55
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    invoke-virtual {v1, v5}, LU1/j;->g(F)LU1/j$a;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    invoke-virtual {v1, v4}, LU1/j;->c(F)LU1/j$a;

    .line 68
    .line 69
    .line 70
    move-result-object v12

    .line 71
    const v4, 0x7f0700e6

    .line 72
    .line 73
    .line 74
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    invoke-virtual {v1, v6}, LU1/j;->f(F)LU1/j$b;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    invoke-virtual {v1, v4}, LU1/j;->d(F)LU1/j$b;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v1}, LU1/n;->m()LU1/n$b;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    iget-object v7, v7, LU1/n$b;->a:LU1/n;

    .line 95
    .line 96
    invoke-virtual {v7}, LU1/n;->l()LU1/g;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    invoke-virtual {v7}, LU1/n;->l()LU1/g;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    iget-object v10, v0, Lcom/apple/android/music/library3/K0;->d:LQ7/e;

    .line 105
    .line 106
    iget-object v11, v10, LQ7/e;->b:Ljava/lang/String;

    .line 107
    .line 108
    if-nez v11, :cond_2

    .line 109
    .line 110
    const-string v11, ""

    .line 111
    .line 112
    :cond_2
    sget-object v13, LRb/n;->e:Lz0/E1;

    .line 113
    .line 114
    invoke-interface {v8, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v13

    .line 118
    check-cast v13, Lbc/g;

    .line 119
    .line 120
    iget-object v13, v13, Lbc/g;->t:Lg8/a;

    .line 121
    .line 122
    invoke-virtual {v13, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 123
    .line 124
    .line 125
    move-result-object v21

    .line 126
    sget-object v13, LRb/n;->d:Lz0/E1;

    .line 127
    .line 128
    invoke-interface {v8, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v13

    .line 132
    check-cast v13, Lbc/a;

    .line 133
    .line 134
    iget-wide v13, v13, Lbc/a;->z:J

    .line 135
    .line 136
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 137
    .line 138
    const v2, 0x75adfb56

    .line 139
    .line 140
    .line 141
    invoke-interface {v8, v2}, Lz0/n;->P(I)V

    .line 142
    .line 143
    .line 144
    invoke-interface {v8, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    invoke-interface {v8, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v16

    .line 152
    or-int v2, v2, v16

    .line 153
    .line 154
    invoke-interface {v8, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v16

    .line 158
    or-int v2, v2, v16

    .line 159
    .line 160
    invoke-interface {v8, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v16

    .line 164
    or-int v2, v2, v16

    .line 165
    .line 166
    move-object/from16 v16, v1

    .line 167
    .line 168
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    move-object/from16 v17, v10

    .line 173
    .line 174
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 175
    .line 176
    if-nez v2, :cond_3

    .line 177
    .line 178
    if-ne v1, v10, :cond_4

    .line 179
    .line 180
    :cond_3
    new-instance v1, Lcom/apple/android/music/library3/D0;

    .line 181
    .line 182
    invoke-direct {v1, v7, v5, v6, v4}, Lcom/apple/android/music/library3/D0;-><init>(LU1/g;LU1/j$a;LU1/j$b;LU1/j$b;)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v8, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :cond_4
    check-cast v1, Loi/l;

    .line 189
    .line 190
    invoke-interface {v8}, Lz0/n;->J()V

    .line 191
    .line 192
    .line 193
    invoke-static {v15, v9, v1}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    move v1, v3

    .line 198
    move-wide/from16 v42, v13

    .line 199
    .line 200
    move-object v14, v4

    .line 201
    move-wide/from16 v3, v42

    .line 202
    .line 203
    new-instance v13, LK1/h;

    .line 204
    .line 205
    const/4 v5, 0x3

    .line 206
    invoke-direct {v13, v5}, LK1/h;-><init>(I)V

    .line 207
    .line 208
    .line 209
    const/16 v24, 0x0

    .line 210
    .line 211
    const v25, 0x1fbf8

    .line 212
    .line 213
    .line 214
    move-object/from16 v18, v6

    .line 215
    .line 216
    const-wide/16 v5, 0x0

    .line 217
    .line 218
    move-object/from16 v19, v7

    .line 219
    .line 220
    const/4 v7, 0x0

    .line 221
    move-object/from16 v22, v8

    .line 222
    .line 223
    const/4 v8, 0x0

    .line 224
    move-object/from16 v20, v9

    .line 225
    .line 226
    const/4 v9, 0x0

    .line 227
    move/from16 v23, v1

    .line 228
    .line 229
    move-object/from16 v26, v10

    .line 230
    .line 231
    move-object v1, v11

    .line 232
    const-wide/16 v10, 0x0

    .line 233
    .line 234
    move-object/from16 v27, v12

    .line 235
    .line 236
    const/4 v12, 0x0

    .line 237
    move-object/from16 v28, v14

    .line 238
    .line 239
    move-object/from16 v29, v15

    .line 240
    .line 241
    const-wide/16 v14, 0x0

    .line 242
    .line 243
    move-object/from16 v30, v16

    .line 244
    .line 245
    const/16 v16, 0x0

    .line 246
    .line 247
    move-object/from16 v31, v17

    .line 248
    .line 249
    const/16 v17, 0x0

    .line 250
    .line 251
    move-object/from16 v32, v18

    .line 252
    .line 253
    const/16 v18, 0x0

    .line 254
    .line 255
    move-object/from16 v33, v19

    .line 256
    .line 257
    const/16 v19, 0x0

    .line 258
    .line 259
    move-object/from16 v34, v20

    .line 260
    .line 261
    const/16 v20, 0x0

    .line 262
    .line 263
    move/from16 v35, v23

    .line 264
    .line 265
    const/16 v23, 0x0

    .line 266
    .line 267
    move-object/from16 v41, v26

    .line 268
    .line 269
    move-object/from16 v37, v28

    .line 270
    .line 271
    move-object/from16 v40, v29

    .line 272
    .line 273
    move-object/from16 v0, v31

    .line 274
    .line 275
    move-object/from16 v39, v33

    .line 276
    .line 277
    move-object/from16 v38, v34

    .line 278
    .line 279
    move/from16 v36, v35

    .line 280
    .line 281
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 282
    .line 283
    .line 284
    move-object/from16 v8, v22

    .line 285
    .line 286
    const v1, 0x7f0705a4

    .line 287
    .line 288
    .line 289
    invoke-static {v8, v1}, LE1/M;->f(Lz0/n;I)F

    .line 290
    .line 291
    .line 292
    move-result v10

    .line 293
    iget-object v1, v0, LQ7/e;->f:Ljava/lang/Float;

    .line 294
    .line 295
    if-eqz v1, :cond_5

    .line 296
    .line 297
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    goto :goto_1

    .line 302
    :cond_5
    const/high16 v1, -0x40800000    # -1.0f

    .line 303
    .line 304
    :goto_1
    const/4 v2, 0x0

    .line 305
    cmpg-float v1, v1, v2

    .line 306
    .line 307
    const/high16 v2, 0x3f800000    # 1.0f

    .line 308
    .line 309
    const/4 v3, 0x0

    .line 310
    const v4, 0x7f0603dc

    .line 311
    .line 312
    .line 313
    const v5, 0x7f06010f

    .line 314
    .line 315
    .line 316
    if-gtz v1, :cond_8

    .line 317
    .line 318
    const v0, 0x4017317f

    .line 319
    .line 320
    .line 321
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 322
    .line 323
    .line 324
    move-object/from16 v1, v40

    .line 325
    .line 326
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    sget-object v1, LRb/n;->f:Lz0/E1;

    .line 331
    .line 332
    invoke-interface {v8, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    check-cast v1, Lbc/f;

    .line 337
    .line 338
    iget-object v1, v1, Lbc/f;->e:La0/g;

    .line 339
    .line 340
    invoke-static {v0, v1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    const v1, 0x75ae4dad

    .line 345
    .line 346
    .line 347
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 348
    .line 349
    .line 350
    move-object/from16 v13, v32

    .line 351
    .line 352
    invoke-interface {v8, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    move-object/from16 v14, v37

    .line 357
    .line 358
    invoke-interface {v8, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v2

    .line 362
    or-int/2addr v1, v2

    .line 363
    move-object/from16 v11, v38

    .line 364
    .line 365
    invoke-interface {v8, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v2

    .line 369
    or-int/2addr v1, v2

    .line 370
    move-object/from16 v12, v27

    .line 371
    .line 372
    invoke-interface {v8, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v2

    .line 376
    or-int/2addr v1, v2

    .line 377
    invoke-interface {v8, v10}, Lz0/n;->d(F)Z

    .line 378
    .line 379
    .line 380
    move-result v2

    .line 381
    or-int/2addr v1, v2

    .line 382
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    if-nez v1, :cond_6

    .line 387
    .line 388
    move-object/from16 v6, v41

    .line 389
    .line 390
    if-ne v2, v6, :cond_7

    .line 391
    .line 392
    :cond_6
    new-instance v9, Lcom/apple/android/music/library3/E0;

    .line 393
    .line 394
    invoke-direct/range {v9 .. v14}, Lcom/apple/android/music/library3/E0;-><init>(FLU1/g;LU1/j$a;LU1/j$b;LU1/j$b;)V

    .line 395
    .line 396
    .line 397
    invoke-interface {v8, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    move-object v2, v9

    .line 401
    :cond_7
    check-cast v2, Loi/l;

    .line 402
    .line 403
    invoke-interface {v8}, Lz0/n;->J()V

    .line 404
    .line 405
    .line 406
    move-object/from16 v7, v39

    .line 407
    .line 408
    invoke-static {v0, v7, v2}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    invoke-static {v8, v5}, Lu1/a;->a(Lz0/n;I)J

    .line 413
    .line 414
    .line 415
    move-result-wide v5

    .line 416
    move-wide v6, v5

    .line 417
    invoke-static {v8, v4}, Lu1/a;->a(Lz0/n;I)J

    .line 418
    .line 419
    .line 420
    move-result-wide v4

    .line 421
    move-wide v9, v6

    .line 422
    int-to-float v7, v3

    .line 423
    const/4 v6, 0x0

    .line 424
    move-wide v2, v9

    .line 425
    const/16 v9, 0x6000

    .line 426
    .line 427
    const/16 v10, 0x8

    .line 428
    .line 429
    invoke-static/range {v1 .. v10}, Lw0/w3;->d(LO0/i;JJIFLz0/n;II)V

    .line 430
    .line 431
    .line 432
    invoke-interface {v8}, Lz0/n;->J()V

    .line 433
    .line 434
    .line 435
    goto/16 :goto_2

    .line 436
    .line 437
    :cond_8
    move-object/from16 v12, v27

    .line 438
    .line 439
    move-object/from16 v13, v32

    .line 440
    .line 441
    move-object/from16 v14, v37

    .line 442
    .line 443
    move-object/from16 v11, v38

    .line 444
    .line 445
    move-object/from16 v7, v39

    .line 446
    .line 447
    move-object/from16 v1, v40

    .line 448
    .line 449
    move-object/from16 v6, v41

    .line 450
    .line 451
    const v9, 0x40269222

    .line 452
    .line 453
    .line 454
    invoke-interface {v8, v9}, Lz0/n;->P(I)V

    .line 455
    .line 456
    .line 457
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    sget-object v2, LRb/n;->f:Lz0/E1;

    .line 462
    .line 463
    invoke-interface {v8, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v2

    .line 467
    check-cast v2, Lbc/f;

    .line 468
    .line 469
    iget-object v2, v2, Lbc/f;->e:La0/g;

    .line 470
    .line 471
    invoke-static {v1, v2}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 472
    .line 473
    .line 474
    move-result-object v1

    .line 475
    const v2, 0x75aec7ad

    .line 476
    .line 477
    .line 478
    invoke-interface {v8, v2}, Lz0/n;->P(I)V

    .line 479
    .line 480
    .line 481
    invoke-interface {v8, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 482
    .line 483
    .line 484
    move-result v2

    .line 485
    invoke-interface {v8, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 486
    .line 487
    .line 488
    move-result v9

    .line 489
    or-int/2addr v2, v9

    .line 490
    invoke-interface {v8, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    move-result v9

    .line 494
    or-int/2addr v2, v9

    .line 495
    invoke-interface {v8, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 496
    .line 497
    .line 498
    move-result v9

    .line 499
    or-int/2addr v2, v9

    .line 500
    invoke-interface {v8, v10}, Lz0/n;->d(F)Z

    .line 501
    .line 502
    .line 503
    move-result v9

    .line 504
    or-int/2addr v2, v9

    .line 505
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v9

    .line 509
    if-nez v2, :cond_9

    .line 510
    .line 511
    if-ne v9, v6, :cond_a

    .line 512
    .line 513
    :cond_9
    new-instance v9, Lcom/apple/android/music/library3/F0;

    .line 514
    .line 515
    invoke-direct/range {v9 .. v14}, Lcom/apple/android/music/library3/F0;-><init>(FLU1/g;LU1/j$a;LU1/j$b;LU1/j$b;)V

    .line 516
    .line 517
    .line 518
    invoke-interface {v8, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 519
    .line 520
    .line 521
    :cond_a
    check-cast v9, Loi/l;

    .line 522
    .line 523
    invoke-interface {v8}, Lz0/n;->J()V

    .line 524
    .line 525
    .line 526
    invoke-static {v1, v7, v9}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    invoke-static {v8, v5}, Lu1/a;->a(Lz0/n;I)J

    .line 531
    .line 532
    .line 533
    move-result-wide v9

    .line 534
    invoke-static {v8, v4}, Lu1/a;->a(Lz0/n;I)J

    .line 535
    .line 536
    .line 537
    move-result-wide v4

    .line 538
    int-to-float v1, v3

    .line 539
    const v3, 0x75af1aa9

    .line 540
    .line 541
    .line 542
    invoke-interface {v8, v3}, Lz0/n;->P(I)V

    .line 543
    .line 544
    .line 545
    invoke-interface {v8, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    move-result v3

    .line 549
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v7

    .line 553
    if-nez v3, :cond_b

    .line 554
    .line 555
    if-ne v7, v6, :cond_c

    .line 556
    .line 557
    :cond_b
    new-instance v7, Lcom/apple/android/music/library3/G0;

    .line 558
    .line 559
    invoke-direct {v7, v0}, Lcom/apple/android/music/library3/G0;-><init>(LQ7/e;)V

    .line 560
    .line 561
    .line 562
    invoke-interface {v8, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 563
    .line 564
    .line 565
    :cond_c
    check-cast v7, Loi/a;

    .line 566
    .line 567
    const v0, 0x75af2a17

    .line 568
    .line 569
    .line 570
    invoke-static {v8, v0}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v0

    .line 574
    if-ne v0, v6, :cond_d

    .line 575
    .line 576
    sget-object v0, Lcom/apple/android/music/library3/H0;->a:Lcom/apple/android/music/library3/H0;

    .line 577
    .line 578
    invoke-interface {v8, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 579
    .line 580
    .line 581
    :cond_d
    check-cast v0, Loi/l;

    .line 582
    .line 583
    invoke-interface {v8}, Lz0/n;->J()V

    .line 584
    .line 585
    .line 586
    move-object/from16 v22, v8

    .line 587
    .line 588
    move v8, v1

    .line 589
    move-object v1, v7

    .line 590
    const/4 v7, 0x0

    .line 591
    const/high16 v11, 0x1b0000

    .line 592
    .line 593
    move-wide v5, v4

    .line 594
    move-wide v3, v9

    .line 595
    move-object/from16 v10, v22

    .line 596
    .line 597
    move-object v9, v0

    .line 598
    invoke-static/range {v1 .. v11}, Lw0/w3;->c(Loi/a;LO0/i;JJIFLoi/l;Lz0/n;I)V

    .line 599
    .line 600
    .line 601
    move-object v8, v10

    .line 602
    invoke-interface {v8}, Lz0/n;->J()V

    .line 603
    .line 604
    .line 605
    :goto_2
    invoke-interface {v8}, Lz0/n;->J()V

    .line 606
    .line 607
    .line 608
    move-object/from16 v0, v30

    .line 609
    .line 610
    iget v0, v0, LU1/j;->b:I

    .line 611
    .line 612
    move/from16 v1, v36

    .line 613
    .line 614
    if-eq v0, v1, :cond_e

    .line 615
    .line 616
    sget-object v0, Lz0/V;->a:Lz0/S;

    .line 617
    .line 618
    move-object/from16 v0, p0

    .line 619
    .line 620
    iget-object v0, v0, Lcom/apple/android/music/library3/K0;->c:Loi/a;

    .line 621
    .line 622
    invoke-interface {v8, v0}, Lz0/n;->D(Loi/a;)V

    .line 623
    .line 624
    .line 625
    :cond_e
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 626
    .line 627
    return-object v0
.end method
