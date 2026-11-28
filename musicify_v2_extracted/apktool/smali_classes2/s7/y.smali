.class public final Ls7/y;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;FLz0/n;I)V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v4, p3

    .line 8
    .line 9
    move/from16 v5, p5

    .line 10
    .line 11
    const v0, -0x56a21264

    .line 12
    .line 13
    .line 14
    move-object/from16 v6, p4

    .line 15
    .line 16
    invoke-interface {v6, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v14

    .line 20
    and-int/lit8 v0, v5, 0x6

    .line 21
    .line 22
    const/4 v6, 0x4

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    move v0, v6

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v0, 0x2

    .line 34
    :goto_0
    or-int/2addr v0, v5

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v0, v5

    .line 37
    :goto_1
    and-int/lit8 v7, v5, 0x30

    .line 38
    .line 39
    if-nez v7, :cond_3

    .line 40
    .line 41
    invoke-virtual {v14, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    if-eqz v7, :cond_2

    .line 46
    .line 47
    const/16 v7, 0x20

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v7, 0x10

    .line 51
    .line 52
    :goto_2
    or-int/2addr v0, v7

    .line 53
    :cond_3
    and-int/lit16 v7, v5, 0x180

    .line 54
    .line 55
    if-nez v7, :cond_5

    .line 56
    .line 57
    invoke-virtual {v14, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_4

    .line 62
    .line 63
    const/16 v7, 0x100

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    const/16 v7, 0x80

    .line 67
    .line 68
    :goto_3
    or-int/2addr v0, v7

    .line 69
    :cond_5
    and-int/lit16 v7, v5, 0xc00

    .line 70
    .line 71
    if-nez v7, :cond_7

    .line 72
    .line 73
    invoke-virtual {v14, v4}, Lz0/q;->d(F)Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    if-eqz v7, :cond_6

    .line 78
    .line 79
    const/16 v7, 0x800

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_6
    const/16 v7, 0x400

    .line 83
    .line 84
    :goto_4
    or-int/2addr v0, v7

    .line 85
    :cond_7
    and-int/lit16 v0, v0, 0x493

    .line 86
    .line 87
    const/16 v7, 0x492

    .line 88
    .line 89
    if-ne v0, v7, :cond_9

    .line 90
    .line 91
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_8

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_8
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 99
    .line 100
    .line 101
    goto/16 :goto_9

    .line 102
    .line 103
    :cond_9
    :goto_5
    const v0, 0x25c47f5f

    .line 104
    .line 105
    .line 106
    invoke-virtual {v14, v0}, Lz0/q;->P(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 114
    .line 115
    if-ne v0, v7, :cond_b

    .line 116
    .line 117
    const-class v0, Ls7/x;

    .line 118
    .line 119
    invoke-virtual {v0}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    if-eqz v0, :cond_a

    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    goto :goto_6

    .line 130
    :cond_a
    const/4 v0, 0x0

    .line 131
    :goto_6
    invoke-virtual {v14, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    :cond_b
    check-cast v0, Ljava/lang/String;

    .line 135
    .line 136
    const/4 v0, 0x0

    .line 137
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 138
    .line 139
    .line 140
    if-nez v2, :cond_f

    .line 141
    .line 142
    const v11, -0x6d329cb5

    .line 143
    .line 144
    .line 145
    invoke-virtual {v14, v11}, Lz0/q;->P(I)V

    .line 146
    .line 147
    .line 148
    const v11, 0x25c49199

    .line 149
    .line 150
    .line 151
    invoke-virtual {v14, v11}, Lz0/q;->P(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v11

    .line 158
    if-ne v11, v7, :cond_d

    .line 159
    .line 160
    if-nez v3, :cond_c

    .line 161
    .line 162
    const-string v7, ""

    .line 163
    .line 164
    goto :goto_7

    .line 165
    :cond_c
    move-object v7, v3

    .line 166
    :goto_7
    invoke-static {v7}, Lcom/apple/android/music/utils/i;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v11

    .line 170
    invoke-virtual {v14, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    :cond_d
    check-cast v11, Ljava/lang/String;

    .line 174
    .line 175
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 176
    .line 177
    .line 178
    const/16 v7, 0x1e

    .line 179
    .line 180
    int-to-float v7, v7

    .line 181
    invoke-static {v1, v7}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    sget-object v12, LRb/n;->d:Lz0/E1;

    .line 186
    .line 187
    invoke-virtual {v14, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v13

    .line 191
    check-cast v13, Lbc/a;

    .line 192
    .line 193
    move-object v15, v11

    .line 194
    iget-wide v10, v13, Lbc/a;->N:J

    .line 195
    .line 196
    new-instance v13, LV0/y;

    .line 197
    .line 198
    invoke-direct {v13, v10, v11}, LV0/y;-><init>(J)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v14, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v10

    .line 205
    check-cast v10, Lbc/a;

    .line 206
    .line 207
    iget-wide v10, v10, Lbc/a;->O:J

    .line 208
    .line 209
    const/16 v16, 0x20

    .line 210
    .line 211
    new-instance v8, LV0/y;

    .line 212
    .line 213
    invoke-direct {v8, v10, v11}, LV0/y;-><init>(J)V

    .line 214
    .line 215
    .line 216
    filled-new-array {v13, v8}, [LV0/y;

    .line 217
    .line 218
    .line 219
    move-result-object v8

    .line 220
    invoke-static {v8}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object v18

    .line 224
    const/4 v8, 0x0

    .line 225
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 226
    .line 227
    .line 228
    move-result v10

    .line 229
    int-to-long v10, v10

    .line 230
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 231
    .line 232
    .line 233
    move-result v13

    .line 234
    move/from16 v17, v8

    .line 235
    .line 236
    int-to-long v8, v13

    .line 237
    shl-long v10, v10, v16

    .line 238
    .line 239
    const-wide v19, 0xffffffffL

    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    and-long v8, v8, v19

    .line 245
    .line 246
    or-long/2addr v8, v10

    .line 247
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 248
    .line 249
    .line 250
    move-result v10

    .line 251
    int-to-long v10, v10

    .line 252
    const/high16 v13, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 253
    .line 254
    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 255
    .line 256
    .line 257
    move-result v13

    .line 258
    int-to-long v0, v13

    .line 259
    shl-long v10, v10, v16

    .line 260
    .line 261
    and-long v0, v0, v19

    .line 262
    .line 263
    or-long v22, v10, v0

    .line 264
    .line 265
    new-instance v17, LV0/S;

    .line 266
    .line 267
    const/16 v19, 0x0

    .line 268
    .line 269
    const/16 v24, 0x0

    .line 270
    .line 271
    move-wide/from16 v20, v8

    .line 272
    .line 273
    invoke-direct/range {v17 .. v24}, LV0/S;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    .line 274
    .line 275
    .line 276
    move-object/from16 v0, v17

    .line 277
    .line 278
    sget-object v1, La0/h;->a:La0/g;

    .line 279
    .line 280
    invoke-static {v7, v0, v1, v6}, LK/w;->a(LO0/i;LV0/S;La0/g;I)LO0/i;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 285
    .line 286
    const/4 v6, 0x0

    .line 287
    invoke-static {v1, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    iget-wide v6, v14, Lz0/q;->T:J

    .line 292
    .line 293
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 294
    .line 295
    .line 296
    move-result v6

    .line 297
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 298
    .line 299
    .line 300
    move-result-object v7

    .line 301
    invoke-static {v0, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 306
    .line 307
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 308
    .line 309
    .line 310
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 311
    .line 312
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 313
    .line 314
    .line 315
    iget-boolean v9, v14, Lz0/q;->S:Z

    .line 316
    .line 317
    if-eqz v9, :cond_e

    .line 318
    .line 319
    invoke-virtual {v14, v8}, Lz0/q;->H(Loi/a;)V

    .line 320
    .line 321
    .line 322
    goto :goto_8

    .line 323
    :cond_e
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 324
    .line 325
    .line 326
    :goto_8
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 327
    .line 328
    invoke-static {v1, v8, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 329
    .line 330
    .line 331
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 332
    .line 333
    invoke-static {v7, v1, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 334
    .line 335
    .line 336
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 341
    .line 342
    invoke-static {v14, v1, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 343
    .line 344
    .line 345
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 346
    .line 347
    invoke-static {v14, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 348
    .line 349
    .line 350
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 351
    .line 352
    invoke-static {v0, v1, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 353
    .line 354
    .line 355
    sget-object v0, LS/q;->a:LS/q;

    .line 356
    .line 357
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 358
    .line 359
    const/4 v6, 0x3

    .line 360
    const/4 v7, 0x0

    .line 361
    invoke-static {v1, v7, v6}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    sget-object v6, LO0/c$a;->e:LO0/e;

    .line 366
    .line 367
    invoke-virtual {v0, v1, v6}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 368
    .line 369
    .line 370
    move-result-object v7

    .line 371
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 372
    .line 373
    invoke-virtual {v14, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    check-cast v0, Lbc/g;

    .line 378
    .line 379
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 380
    .line 381
    invoke-virtual {v0, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 382
    .line 383
    .line 384
    move-result-object v26

    .line 385
    invoke-virtual {v14, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    check-cast v0, Lbc/a;

    .line 390
    .line 391
    iget-wide v8, v0, Lbc/a;->z:J

    .line 392
    .line 393
    const/16 v25, 0x0

    .line 394
    .line 395
    const/16 v28, 0x6

    .line 396
    .line 397
    const-wide/16 v10, 0x0

    .line 398
    .line 399
    const/4 v12, 0x0

    .line 400
    const/4 v13, 0x0

    .line 401
    move-object/from16 v27, v14

    .line 402
    .line 403
    const/4 v14, 0x0

    .line 404
    move-object v6, v15

    .line 405
    const-wide/16 v15, 0x0

    .line 406
    .line 407
    const/16 v17, 0x0

    .line 408
    .line 409
    const/16 v18, 0x0

    .line 410
    .line 411
    const-wide/16 v19, 0x0

    .line 412
    .line 413
    const/16 v21, 0x0

    .line 414
    .line 415
    const/16 v22, 0x0

    .line 416
    .line 417
    const/16 v23, 0x0

    .line 418
    .line 419
    const/16 v24, 0x0

    .line 420
    .line 421
    const/16 v29, 0x0

    .line 422
    .line 423
    const v30, 0x1fff8

    .line 424
    .line 425
    .line 426
    const/4 v0, 0x1

    .line 427
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 428
    .line 429
    .line 430
    move-object/from16 v14, v27

    .line 431
    .line 432
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 433
    .line 434
    .line 435
    const/4 v6, 0x0

    .line 436
    invoke-virtual {v14, v6}, Lz0/q;->Y(Z)V

    .line 437
    .line 438
    .line 439
    move-object/from16 v1, p0

    .line 440
    .line 441
    goto :goto_9

    .line 442
    :cond_f
    const/4 v0, 0x1

    .line 443
    const v1, -0x6d259f5a

    .line 444
    .line 445
    .line 446
    invoke-virtual {v14, v1}, Lz0/q;->P(I)V

    .line 447
    .line 448
    .line 449
    move-object/from16 v1, p0

    .line 450
    .line 451
    invoke-static {v1, v4}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 452
    .line 453
    .line 454
    move-result-object v6

    .line 455
    sget-object v8, La0/h;->a:La0/g;

    .line 456
    .line 457
    int-to-float v0, v0

    .line 458
    sget-wide v9, LV0/y;->e:J

    .line 459
    .line 460
    invoke-static {v0, v9, v10, v6, v8}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    invoke-static {v0, v8}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    new-instance v6, Li6/g$a;

    .line 469
    .line 470
    sget-object v8, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 471
    .line 472
    invoke-virtual {v14, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v8

    .line 476
    check-cast v8, Landroid/content/Context;

    .line 477
    .line 478
    invoke-direct {v6, v8}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 479
    .line 480
    .line 481
    iput-object v2, v6, Li6/g$a;->c:Ljava/lang/Object;

    .line 482
    .line 483
    invoke-virtual {v6}, Li6/g$a;->a()Li6/g;

    .line 484
    .line 485
    .line 486
    move-result-object v6

    .line 487
    const v8, 0x25c526b8

    .line 488
    .line 489
    .line 490
    invoke-virtual {v14, v8}, Lz0/q;->P(I)V

    .line 491
    .line 492
    .line 493
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v8

    .line 497
    if-ne v8, v7, :cond_10

    .line 498
    .line 499
    new-instance v8, LPb/c;

    .line 500
    .line 501
    const/4 v7, 0x5

    .line 502
    invoke-direct {v8, v7}, LPb/c;-><init>(I)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v14, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 506
    .line 507
    .line 508
    :cond_10
    move-object v10, v8

    .line 509
    check-cast v10, Loi/l;

    .line 510
    .line 511
    const/4 v7, 0x0

    .line 512
    invoke-virtual {v14, v7}, Lz0/q;->Y(Z)V

    .line 513
    .line 514
    .line 515
    const/4 v13, 0x0

    .line 516
    const v15, 0x6000030

    .line 517
    .line 518
    .line 519
    const/4 v8, 0x0

    .line 520
    const/4 v9, 0x0

    .line 521
    const/4 v11, 0x0

    .line 522
    const/4 v12, 0x0

    .line 523
    const/16 v16, 0x0

    .line 524
    .line 525
    const v17, 0xfef8

    .line 526
    .line 527
    .line 528
    move-object v7, v0

    .line 529
    invoke-static/range {v6 .. v17}, LY5/r;->a(Ljava/lang/Object;LO0/i;LZ0/c;LZ0/c;Loi/l;Lm1/k;LV0/B;ILz0/n;III)V

    .line 530
    .line 531
    .line 532
    const/4 v6, 0x0

    .line 533
    invoke-virtual {v14, v6}, Lz0/q;->Y(Z)V

    .line 534
    .line 535
    .line 536
    :goto_9
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 537
    .line 538
    .line 539
    move-result-object v6

    .line 540
    if-eqz v6, :cond_11

    .line 541
    .line 542
    new-instance v0, Ls7/w;

    .line 543
    .line 544
    invoke-direct/range {v0 .. v5}, Ls7/w;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;FI)V

    .line 545
    .line 546
    .line 547
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 548
    .line 549
    :cond_11
    return-void
.end method
