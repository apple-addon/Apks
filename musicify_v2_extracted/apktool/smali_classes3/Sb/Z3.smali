.class public final LSb/Z3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;LSb/U3;ZLoi/a;Lz0/n;II)V
    .locals 36

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move/from16 v4, p3

    .line 4
    .line 5
    move/from16 v6, p6

    .line 6
    .line 7
    const/16 v1, 0x20

    .line 8
    .line 9
    const/4 v3, 0x4

    .line 10
    const-string v5, "title"

    .line 11
    .line 12
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const v5, -0x37594266

    .line 16
    .line 17
    .line 18
    move-object/from16 v7, p5

    .line 19
    .line 20
    invoke-interface {v7, v5}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    const/4 v7, 0x1

    .line 25
    and-int/lit8 v8, p7, 0x1

    .line 26
    .line 27
    if-eqz v8, :cond_0

    .line 28
    .line 29
    or-int/lit8 v9, v6, 0x6

    .line 30
    .line 31
    move v10, v9

    .line 32
    move-object/from16 v9, p0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    and-int/lit8 v9, v6, 0x6

    .line 36
    .line 37
    if-nez v9, :cond_2

    .line 38
    .line 39
    move-object/from16 v9, p0

    .line 40
    .line 41
    invoke-virtual {v5, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v10

    .line 45
    if-eqz v10, :cond_1

    .line 46
    .line 47
    move v10, v3

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v10, 0x2

    .line 50
    :goto_0
    or-int/2addr v10, v6

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    move-object/from16 v9, p0

    .line 53
    .line 54
    move v10, v6

    .line 55
    :goto_1
    and-int/lit8 v11, v6, 0x30

    .line 56
    .line 57
    if-nez v11, :cond_4

    .line 58
    .line 59
    invoke-virtual {v5, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v11

    .line 63
    if-eqz v11, :cond_3

    .line 64
    .line 65
    move v11, v1

    .line 66
    goto :goto_2

    .line 67
    :cond_3
    const/16 v11, 0x10

    .line 68
    .line 69
    :goto_2
    or-int/2addr v10, v11

    .line 70
    :cond_4
    and-int/lit8 v3, p7, 0x4

    .line 71
    .line 72
    const/4 v11, 0x0

    .line 73
    if-eqz v3, :cond_5

    .line 74
    .line 75
    or-int/lit16 v10, v10, 0x180

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_5
    and-int/lit16 v3, v6, 0x180

    .line 79
    .line 80
    if-nez v3, :cond_7

    .line 81
    .line 82
    invoke-virtual {v5, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_6

    .line 87
    .line 88
    const/16 v3, 0x100

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_6
    const/16 v3, 0x80

    .line 92
    .line 93
    :goto_3
    or-int/2addr v10, v3

    .line 94
    :cond_7
    :goto_4
    and-int/lit16 v3, v6, 0xc00

    .line 95
    .line 96
    if-nez v3, :cond_a

    .line 97
    .line 98
    and-int/lit8 v3, p7, 0x8

    .line 99
    .line 100
    if-nez v3, :cond_8

    .line 101
    .line 102
    move-object/from16 v3, p2

    .line 103
    .line 104
    invoke-virtual {v5, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v12

    .line 108
    if-eqz v12, :cond_9

    .line 109
    .line 110
    const/16 v12, 0x800

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_8
    move-object/from16 v3, p2

    .line 114
    .line 115
    :cond_9
    const/16 v12, 0x400

    .line 116
    .line 117
    :goto_5
    or-int/2addr v10, v12

    .line 118
    goto :goto_6

    .line 119
    :cond_a
    move-object/from16 v3, p2

    .line 120
    .line 121
    :goto_6
    and-int/lit16 v12, v6, 0x6000

    .line 122
    .line 123
    if-nez v12, :cond_c

    .line 124
    .line 125
    invoke-virtual {v5, v4}, Lz0/q;->c(Z)Z

    .line 126
    .line 127
    .line 128
    move-result v12

    .line 129
    if-eqz v12, :cond_b

    .line 130
    .line 131
    const/16 v12, 0x4000

    .line 132
    .line 133
    goto :goto_7

    .line 134
    :cond_b
    const/16 v12, 0x2000

    .line 135
    .line 136
    :goto_7
    or-int/2addr v10, v12

    .line 137
    :cond_c
    and-int/lit8 v1, p7, 0x20

    .line 138
    .line 139
    const/high16 v13, 0x30000

    .line 140
    .line 141
    if-eqz v1, :cond_e

    .line 142
    .line 143
    or-int/2addr v10, v13

    .line 144
    :cond_d
    move-object/from16 v13, p4

    .line 145
    .line 146
    goto :goto_9

    .line 147
    :cond_e
    and-int/2addr v13, v6

    .line 148
    if-nez v13, :cond_d

    .line 149
    .line 150
    move-object/from16 v13, p4

    .line 151
    .line 152
    invoke-virtual {v5, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v14

    .line 156
    if-eqz v14, :cond_f

    .line 157
    .line 158
    const/high16 v14, 0x20000

    .line 159
    .line 160
    goto :goto_8

    .line 161
    :cond_f
    const/high16 v14, 0x10000

    .line 162
    .line 163
    :goto_8
    or-int/2addr v10, v14

    .line 164
    :goto_9
    const v14, 0x12493

    .line 165
    .line 166
    .line 167
    and-int/2addr v14, v10

    .line 168
    const v15, 0x12492

    .line 169
    .line 170
    .line 171
    if-ne v14, v15, :cond_11

    .line 172
    .line 173
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 174
    .line 175
    .line 176
    move-result v14

    .line 177
    if-nez v14, :cond_10

    .line 178
    .line 179
    goto :goto_a

    .line 180
    :cond_10
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 181
    .line 182
    .line 183
    move-object v7, v5

    .line 184
    move-object v1, v9

    .line 185
    move-object v5, v13

    .line 186
    goto/16 :goto_13

    .line 187
    .line 188
    :cond_11
    :goto_a
    invoke-virtual {v5}, Lz0/q;->z0()V

    .line 189
    .line 190
    .line 191
    and-int/lit8 v14, v6, 0x1

    .line 192
    .line 193
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 194
    .line 195
    if-eqz v14, :cond_14

    .line 196
    .line 197
    invoke-virtual {v5}, Lz0/q;->g0()Z

    .line 198
    .line 199
    .line 200
    move-result v14

    .line 201
    if-eqz v14, :cond_12

    .line 202
    .line 203
    goto :goto_b

    .line 204
    :cond_12
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 205
    .line 206
    .line 207
    and-int/lit8 v1, p7, 0x8

    .line 208
    .line 209
    if-eqz v1, :cond_13

    .line 210
    .line 211
    and-int/lit16 v10, v10, -0x1c01

    .line 212
    .line 213
    :cond_13
    move-object/from16 v16, v9

    .line 214
    .line 215
    move-object v1, v13

    .line 216
    goto :goto_c

    .line 217
    :cond_14
    :goto_b
    if-eqz v8, :cond_15

    .line 218
    .line 219
    move-object v9, v15

    .line 220
    :cond_15
    and-int/lit8 v8, p7, 0x8

    .line 221
    .line 222
    if-eqz v8, :cond_16

    .line 223
    .line 224
    invoke-static {v5}, LSb/V3;->a(Lz0/n;)LSb/U3;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    and-int/lit16 v10, v10, -0x1c01

    .line 229
    .line 230
    :cond_16
    if-eqz v1, :cond_13

    .line 231
    .line 232
    move-object/from16 v16, v9

    .line 233
    .line 234
    move-object v1, v11

    .line 235
    :goto_c
    invoke-virtual {v5}, Lz0/q;->Z()V

    .line 236
    .line 237
    .line 238
    new-instance v8, Lz1/c$b;

    .line 239
    .line 240
    invoke-direct {v8}, Lz1/c$b;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v8, v2}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    sget-object v9, Lbi/y;->a:Lbi/y;

    .line 247
    .line 248
    const v11, -0x3e74aed2

    .line 249
    .line 250
    .line 251
    invoke-virtual {v5, v11}, Lz0/q;->P(I)V

    .line 252
    .line 253
    .line 254
    if-eqz v4, :cond_17

    .line 255
    .line 256
    sget v9, LSb/a4;->a:F

    .line 257
    .line 258
    const/16 v9, 0x202f

    .line 259
    .line 260
    iget-object v11, v8, Lz1/c$b;->a:Ljava/lang/StringBuilder;

    .line 261
    .line 262
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    sget-object v9, Lp1/o0;->h:Lz0/E1;

    .line 266
    .line 267
    invoke-virtual {v5, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v9

    .line 271
    check-cast v9, LO1/c;

    .line 272
    .line 273
    invoke-interface {v9}, LO1/c;->y1()F

    .line 274
    .line 275
    .line 276
    move-result v9

    .line 277
    iget-wide v13, v3, LSb/U3;->b:J

    .line 278
    .line 279
    new-instance v11, Lb0/L0;

    .line 280
    .line 281
    new-instance v17, Lz1/A;

    .line 282
    .line 283
    int-to-float v12, v7

    .line 284
    move-object/from16 p0, v1

    .line 285
    .line 286
    const-wide v0, 0x200000000L

    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    invoke-static {v0, v1, v12}, LO1/q;->p(JF)J

    .line 292
    .line 293
    .line 294
    move-result-wide v19

    .line 295
    invoke-static {v0, v1, v12}, LO1/q;->p(JF)J

    .line 296
    .line 297
    .line 298
    move-result-wide v21

    .line 299
    const/16 v18, 0x1

    .line 300
    .line 301
    invoke-direct/range {v17 .. v22}, Lz1/A;-><init>(IJJ)V

    .line 302
    .line 303
    .line 304
    move-object/from16 v0, v17

    .line 305
    .line 306
    new-instance v1, LSb/Y3;

    .line 307
    .line 308
    invoke-direct {v1, v13, v14, v9}, LSb/Y3;-><init>(JF)V

    .line 309
    .line 310
    .line 311
    new-instance v9, LH0/h;

    .line 312
    .line 313
    const v12, -0x2b9b6e60

    .line 314
    .line 315
    .line 316
    invoke-direct {v9, v12, v1, v7}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 317
    .line 318
    .line 319
    invoke-direct {v11, v0, v9}, Lb0/L0;-><init>(Lz1/A;LH0/h;)V

    .line 320
    .line 321
    .line 322
    new-instance v0, Lkotlin/Pair;

    .line 323
    .line 324
    const-string v1, "chevron-id"

    .line 325
    .line 326
    invoke-direct {v0, v1, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    invoke-static {v0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 330
    .line 331
    .line 332
    move-result-object v9

    .line 333
    invoke-static {v8, v1}, Lb0/M0;->a(Lz1/c$b;Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    :goto_d
    move-object/from16 v22, v9

    .line 337
    .line 338
    const/4 v0, 0x0

    .line 339
    goto :goto_e

    .line 340
    :cond_17
    move-object/from16 p0, v1

    .line 341
    .line 342
    goto :goto_d

    .line 343
    :goto_e
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 344
    .line 345
    .line 346
    sget v18, LSb/a4;->a:F

    .line 347
    .line 348
    const/16 v19, 0x0

    .line 349
    .line 350
    const/16 v20, 0x0

    .line 351
    .line 352
    const/16 v17, 0x0

    .line 353
    .line 354
    const/16 v21, 0xd

    .line 355
    .line 356
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 357
    .line 358
    .line 359
    move-result-object v29

    .line 360
    move-object/from16 v0, v16

    .line 361
    .line 362
    const v1, -0x3e746101

    .line 363
    .line 364
    .line 365
    invoke-virtual {v5, v1}, Lz0/q;->P(I)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 373
    .line 374
    if-ne v1, v9, :cond_18

    .line 375
    .line 376
    invoke-static {v5}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    :cond_18
    move-object/from16 v30, v1

    .line 381
    .line 382
    check-cast v30, LQ/k;

    .line 383
    .line 384
    const/4 v1, 0x0

    .line 385
    invoke-virtual {v5, v1}, Lz0/q;->Y(Z)V

    .line 386
    .line 387
    .line 388
    const v1, -0x3e7455af

    .line 389
    .line 390
    .line 391
    invoke-virtual {v5, v1}, Lz0/q;->P(I)V

    .line 392
    .line 393
    .line 394
    const/high16 v1, 0x70000

    .line 395
    .line 396
    and-int/2addr v1, v10

    .line 397
    const/high16 v10, 0x20000

    .line 398
    .line 399
    if-ne v1, v10, :cond_19

    .line 400
    .line 401
    move v1, v7

    .line 402
    goto :goto_f

    .line 403
    :cond_19
    const/4 v1, 0x0

    .line 404
    :goto_f
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v10

    .line 408
    if-nez v1, :cond_1b

    .line 409
    .line 410
    if-ne v10, v9, :cond_1a

    .line 411
    .line 412
    goto :goto_10

    .line 413
    :cond_1a
    const/4 v9, 0x0

    .line 414
    move-object/from16 v1, p0

    .line 415
    .line 416
    goto :goto_11

    .line 417
    :cond_1b
    :goto_10
    new-instance v10, LSb/W3;

    .line 418
    .line 419
    move-object/from16 v1, p0

    .line 420
    .line 421
    const/4 v9, 0x0

    .line 422
    invoke-direct {v10, v9, v1}, LSb/W3;-><init>(ILoi/a;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v5, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 426
    .line 427
    .line 428
    :goto_11
    move-object/from16 v34, v10

    .line 429
    .line 430
    check-cast v34, Loi/a;

    .line 431
    .line 432
    invoke-virtual {v5, v9}, Lz0/q;->Y(Z)V

    .line 433
    .line 434
    .line 435
    const/16 v32, 0x0

    .line 436
    .line 437
    const/16 v33, 0x0

    .line 438
    .line 439
    const/16 v31, 0x0

    .line 440
    .line 441
    const/16 v35, 0x1c

    .line 442
    .line 443
    invoke-static/range {v29 .. v35}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 444
    .line 445
    .line 446
    move-result-object v10

    .line 447
    sget-object v11, LS/e;->c:LS/e$l;

    .line 448
    .line 449
    sget-object v12, LO0/c$a;->m:LO0/e$a;

    .line 450
    .line 451
    invoke-static {v11, v12, v5, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 452
    .line 453
    .line 454
    move-result-object v11

    .line 455
    iget-wide v12, v5, Lz0/q;->T:J

    .line 456
    .line 457
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 458
    .line 459
    .line 460
    move-result v9

    .line 461
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 462
    .line 463
    .line 464
    move-result-object v12

    .line 465
    invoke-static {v10, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 466
    .line 467
    .line 468
    move-result-object v10

    .line 469
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 470
    .line 471
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 472
    .line 473
    .line 474
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 475
    .line 476
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 477
    .line 478
    .line 479
    iget-boolean v14, v5, Lz0/q;->S:Z

    .line 480
    .line 481
    if-eqz v14, :cond_1c

    .line 482
    .line 483
    invoke-virtual {v5, v13}, Lz0/q;->H(Loi/a;)V

    .line 484
    .line 485
    .line 486
    goto :goto_12

    .line 487
    :cond_1c
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 488
    .line 489
    .line 490
    :goto_12
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 491
    .line 492
    invoke-static {v11, v13, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 493
    .line 494
    .line 495
    sget-object v11, Lo1/g$a;->e:Lo1/g$a$e;

    .line 496
    .line 497
    invoke-static {v12, v11, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 498
    .line 499
    .line 500
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 501
    .line 502
    .line 503
    move-result-object v9

    .line 504
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 505
    .line 506
    invoke-static {v5, v9, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 507
    .line 508
    .line 509
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 510
    .line 511
    invoke-static {v5, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 512
    .line 513
    .line 514
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 515
    .line 516
    invoke-static {v10, v9, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 517
    .line 518
    .line 519
    invoke-virtual {v8}, Lz1/c$b;->i()Lz1/c;

    .line 520
    .line 521
    .line 522
    move-result-object v8

    .line 523
    iget-wide v9, v3, LSb/U3;->a:J

    .line 524
    .line 525
    sget-object v11, LRb/n;->e:Lz0/E1;

    .line 526
    .line 527
    invoke-virtual {v5, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v11

    .line 531
    check-cast v11, Lbc/g;

    .line 532
    .line 533
    iget-object v11, v11, Lbc/g;->f:Lg8/a;

    .line 534
    .line 535
    invoke-virtual {v11, v5}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 536
    .line 537
    .line 538
    move-result-object v24

    .line 539
    const/16 v23, 0x0

    .line 540
    .line 541
    const/16 v26, 0x0

    .line 542
    .line 543
    move v11, v7

    .line 544
    move-object v7, v8

    .line 545
    const/4 v8, 0x0

    .line 546
    move v13, v11

    .line 547
    const-wide/16 v11, 0x0

    .line 548
    .line 549
    move/from16 v16, v13

    .line 550
    .line 551
    const-wide/16 v13, 0x0

    .line 552
    .line 553
    move-object/from16 v17, v15

    .line 554
    .line 555
    const/4 v15, 0x0

    .line 556
    move/from16 v18, v16

    .line 557
    .line 558
    move-object/from16 v19, v17

    .line 559
    .line 560
    const-wide/16 v16, 0x0

    .line 561
    .line 562
    move/from16 v20, v18

    .line 563
    .line 564
    const/16 v18, 0x0

    .line 565
    .line 566
    move-object/from16 v21, v19

    .line 567
    .line 568
    const/16 v19, 0x0

    .line 569
    .line 570
    move/from16 v25, v20

    .line 571
    .line 572
    const/16 v20, 0x0

    .line 573
    .line 574
    move-object/from16 v27, v21

    .line 575
    .line 576
    const/16 v21, 0x0

    .line 577
    .line 578
    move-object/from16 v28, v27

    .line 579
    .line 580
    const/16 v27, 0x0

    .line 581
    .line 582
    move-object/from16 v29, v28

    .line 583
    .line 584
    const v28, 0x2fffa

    .line 585
    .line 586
    .line 587
    move-object/from16 v25, v5

    .line 588
    .line 589
    move-object/from16 v5, v29

    .line 590
    .line 591
    invoke-static/range {v7 .. v28}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 592
    .line 593
    .line 594
    move-object/from16 v7, v25

    .line 595
    .line 596
    const v8, 0xc22d049

    .line 597
    .line 598
    .line 599
    invoke-virtual {v7, v8}, Lz0/q;->P(I)V

    .line 600
    .line 601
    .line 602
    sget v8, LSb/a4;->b:F

    .line 603
    .line 604
    invoke-static {v5, v8}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 605
    .line 606
    .line 607
    move-result-object v5

    .line 608
    invoke-static {v5, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 609
    .line 610
    .line 611
    const/4 v9, 0x0

    .line 612
    invoke-virtual {v7, v9}, Lz0/q;->Y(Z)V

    .line 613
    .line 614
    .line 615
    const/4 v11, 0x1

    .line 616
    invoke-virtual {v7, v11}, Lz0/q;->Y(Z)V

    .line 617
    .line 618
    .line 619
    move-object v5, v1

    .line 620
    move-object v1, v0

    .line 621
    :goto_13
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 622
    .line 623
    .line 624
    move-result-object v8

    .line 625
    if-eqz v8, :cond_1d

    .line 626
    .line 627
    new-instance v0, LSb/X3;

    .line 628
    .line 629
    move/from16 v7, p7

    .line 630
    .line 631
    invoke-direct/range {v0 .. v7}, LSb/X3;-><init>(LO0/i;Ljava/lang/String;LSb/U3;ZLoi/a;II)V

    .line 632
    .line 633
    .line 634
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 635
    .line 636
    :cond_1d
    return-void
.end method
