.class public final LSb/f3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;ILui/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLoi/l;Lz0/n;I)V
    .locals 60

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v0, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move/from16 v10, p11

    .line 22
    .line 23
    const/4 v11, 0x0

    .line 24
    const/4 v13, 0x6

    .line 25
    const-string v14, "valueRange"

    .line 26
    .line 27
    invoke-static {v3, v14}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v14, "onValueChanged"

    .line 31
    .line 32
    invoke-static {v9, v14}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const v14, -0x61295eb

    .line 36
    .line 37
    .line 38
    move-object/from16 v15, p10

    .line 39
    .line 40
    invoke-interface {v15, v14}, Lz0/n;->i(I)Lz0/q;

    .line 41
    .line 42
    .line 43
    move-result-object v15

    .line 44
    and-int/lit8 v14, v10, 0x6

    .line 45
    .line 46
    const/16 v16, 0x30

    .line 47
    .line 48
    const/4 v12, 0x2

    .line 49
    if-nez v14, :cond_1

    .line 50
    .line 51
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v14

    .line 55
    if-eqz v14, :cond_0

    .line 56
    .line 57
    const/4 v14, 0x4

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    move v14, v12

    .line 60
    :goto_0
    or-int/2addr v14, v10

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    move v14, v10

    .line 63
    :goto_1
    and-int/lit8 v17, v10, 0x30

    .line 64
    .line 65
    if-nez v17, :cond_3

    .line 66
    .line 67
    invoke-virtual {v15, v2}, Lz0/q;->e(I)Z

    .line 68
    .line 69
    .line 70
    move-result v17

    .line 71
    if-eqz v17, :cond_2

    .line 72
    .line 73
    const/16 v17, 0x20

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_2
    const/16 v17, 0x10

    .line 77
    .line 78
    :goto_2
    or-int v14, v14, v17

    .line 79
    .line 80
    :cond_3
    and-int/lit16 v13, v10, 0x180

    .line 81
    .line 82
    if-nez v13, :cond_5

    .line 83
    .line 84
    invoke-virtual {v15, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v13

    .line 88
    if-eqz v13, :cond_4

    .line 89
    .line 90
    const/16 v13, 0x100

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_4
    const/16 v13, 0x80

    .line 94
    .line 95
    :goto_3
    or-int/2addr v14, v13

    .line 96
    :cond_5
    and-int/lit16 v13, v10, 0xc00

    .line 97
    .line 98
    if-nez v13, :cond_7

    .line 99
    .line 100
    invoke-virtual {v15, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v13

    .line 104
    if-eqz v13, :cond_6

    .line 105
    .line 106
    const/16 v13, 0x800

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_6
    const/16 v13, 0x400

    .line 110
    .line 111
    :goto_4
    or-int/2addr v14, v13

    .line 112
    :cond_7
    and-int/lit16 v13, v10, 0x6000

    .line 113
    .line 114
    if-nez v13, :cond_9

    .line 115
    .line 116
    const/4 v13, 0x0

    .line 117
    invoke-virtual {v15, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v13

    .line 121
    if-eqz v13, :cond_8

    .line 122
    .line 123
    const/16 v13, 0x4000

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_8
    const/16 v13, 0x2000

    .line 127
    .line 128
    :goto_5
    or-int/2addr v14, v13

    .line 129
    :cond_9
    const/high16 v13, 0x30000

    .line 130
    .line 131
    and-int/2addr v13, v10

    .line 132
    if-nez v13, :cond_b

    .line 133
    .line 134
    invoke-virtual {v15, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v13

    .line 138
    if-eqz v13, :cond_a

    .line 139
    .line 140
    const/high16 v13, 0x20000

    .line 141
    .line 142
    goto :goto_6

    .line 143
    :cond_a
    const/high16 v13, 0x10000

    .line 144
    .line 145
    :goto_6
    or-int/2addr v14, v13

    .line 146
    :cond_b
    const/high16 v13, 0x180000

    .line 147
    .line 148
    and-int/2addr v13, v10

    .line 149
    if-nez v13, :cond_d

    .line 150
    .line 151
    invoke-virtual {v15, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v13

    .line 155
    if-eqz v13, :cond_c

    .line 156
    .line 157
    const/high16 v13, 0x100000

    .line 158
    .line 159
    goto :goto_7

    .line 160
    :cond_c
    const/high16 v13, 0x80000

    .line 161
    .line 162
    :goto_7
    or-int/2addr v14, v13

    .line 163
    :cond_d
    const/high16 v13, 0xc00000

    .line 164
    .line 165
    and-int/2addr v13, v10

    .line 166
    if-nez v13, :cond_f

    .line 167
    .line 168
    invoke-virtual {v15, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v13

    .line 172
    if-eqz v13, :cond_e

    .line 173
    .line 174
    const/high16 v13, 0x800000

    .line 175
    .line 176
    goto :goto_8

    .line 177
    :cond_e
    const/high16 v13, 0x400000

    .line 178
    .line 179
    :goto_8
    or-int/2addr v14, v13

    .line 180
    :cond_f
    const/high16 v13, 0x6000000

    .line 181
    .line 182
    and-int v13, p11, v13

    .line 183
    .line 184
    if-nez v13, :cond_11

    .line 185
    .line 186
    invoke-virtual {v15, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v13

    .line 190
    if-eqz v13, :cond_10

    .line 191
    .line 192
    const/high16 v13, 0x4000000

    .line 193
    .line 194
    goto :goto_9

    .line 195
    :cond_10
    const/high16 v13, 0x2000000

    .line 196
    .line 197
    :goto_9
    or-int/2addr v14, v13

    .line 198
    :cond_11
    const/high16 v13, 0x30000000

    .line 199
    .line 200
    and-int v13, p11, v13

    .line 201
    .line 202
    if-nez v13, :cond_13

    .line 203
    .line 204
    invoke-virtual {v15, v8}, Lz0/q;->c(Z)Z

    .line 205
    .line 206
    .line 207
    move-result v13

    .line 208
    if-eqz v13, :cond_12

    .line 209
    .line 210
    const/high16 v13, 0x20000000

    .line 211
    .line 212
    goto :goto_a

    .line 213
    :cond_12
    const/high16 v13, 0x10000000

    .line 214
    .line 215
    :goto_a
    or-int/2addr v14, v13

    .line 216
    :cond_13
    move/from16 v37, v14

    .line 217
    .line 218
    invoke-virtual {v15, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v13

    .line 222
    if-eqz v13, :cond_14

    .line 223
    .line 224
    const/16 v38, 0x4

    .line 225
    .line 226
    goto :goto_b

    .line 227
    :cond_14
    move/from16 v38, v12

    .line 228
    .line 229
    :goto_b
    const v13, 0x12492493

    .line 230
    .line 231
    .line 232
    and-int v13, v37, v13

    .line 233
    .line 234
    const v14, 0x12492492

    .line 235
    .line 236
    .line 237
    if-ne v13, v14, :cond_16

    .line 238
    .line 239
    and-int/lit8 v13, v38, 0x3

    .line 240
    .line 241
    if-ne v13, v12, :cond_16

    .line 242
    .line 243
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 244
    .line 245
    .line 246
    move-result v13

    .line 247
    if-nez v13, :cond_15

    .line 248
    .line 249
    goto :goto_c

    .line 250
    :cond_15
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 251
    .line 252
    .line 253
    move-object v3, v9

    .line 254
    goto/16 :goto_1c

    .line 255
    .line 256
    :cond_16
    :goto_c
    iget v13, v3, Lui/d;->a:I

    .line 257
    .line 258
    iget v14, v3, Lui/d;->b:I

    .line 259
    .line 260
    invoke-static {v2, v13, v14}, Lui/j;->h(III)I

    .line 261
    .line 262
    .line 263
    move-result v8

    .line 264
    const v10, -0x30306616

    .line 265
    .line 266
    .line 267
    invoke-virtual {v15, v10}, Lz0/q;->P(I)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v10

    .line 274
    move/from16 v20, v8

    .line 275
    .line 276
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 277
    .line 278
    if-ne v10, v8, :cond_17

    .line 279
    .line 280
    invoke-static {v15}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 281
    .line 282
    .line 283
    move-result-object v10

    .line 284
    :cond_17
    check-cast v10, LQ/k;

    .line 285
    .line 286
    invoke-virtual {v15, v11}, Lz0/q;->Y(Z)V

    .line 287
    .line 288
    .line 289
    move-object/from16 v21, v8

    .line 290
    .line 291
    const/high16 v8, 0x3f800000    # 1.0f

    .line 292
    .line 293
    invoke-static {v1, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 294
    .line 295
    .line 296
    move-result-object v11

    .line 297
    const v8, 0x7f070543

    .line 298
    .line 299
    .line 300
    invoke-static {v15, v8}, LE1/M;->f(Lz0/n;I)F

    .line 301
    .line 302
    .line 303
    move-result v8

    .line 304
    const/4 v9, 0x0

    .line 305
    invoke-static {v11, v8, v9, v12}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 306
    .line 307
    .line 308
    move-result-object v8

    .line 309
    if-eqz p8, :cond_18

    .line 310
    .line 311
    const/high16 v11, 0x3f800000    # 1.0f

    .line 312
    .line 313
    goto :goto_d

    .line 314
    :cond_18
    const v11, 0x3ec28f5c    # 0.38f

    .line 315
    .line 316
    .line 317
    :goto_d
    invoke-static {v8, v11}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 318
    .line 319
    .line 320
    move-result-object v8

    .line 321
    const v11, 0x7f070585

    .line 322
    .line 323
    .line 324
    invoke-static {v15, v11}, LE1/M;->f(Lz0/n;I)F

    .line 325
    .line 326
    .line 327
    move-result v11

    .line 328
    const v9, 0x7f070586

    .line 329
    .line 330
    .line 331
    invoke-static {v15, v9}, LE1/M;->f(Lz0/n;I)F

    .line 332
    .line 333
    .line 334
    move-result v9

    .line 335
    invoke-static {v8, v11, v9}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 336
    .line 337
    .line 338
    move-result-object v8

    .line 339
    sget-object v9, LS/e;->e:LS/e$c;

    .line 340
    .line 341
    sget-object v11, LO0/c$a;->m:LO0/e$a;

    .line 342
    .line 343
    const/4 v12, 0x6

    .line 344
    invoke-static {v9, v11, v15, v12}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 345
    .line 346
    .line 347
    move-result-object v9

    .line 348
    iget-wide v11, v15, Lz0/q;->T:J

    .line 349
    .line 350
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 351
    .line 352
    .line 353
    move-result v11

    .line 354
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 355
    .line 356
    .line 357
    move-result-object v12

    .line 358
    invoke-static {v8, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 359
    .line 360
    .line 361
    move-result-object v8

    .line 362
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 363
    .line 364
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 365
    .line 366
    .line 367
    move-object/from16 v17, v10

    .line 368
    .line 369
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 370
    .line 371
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 372
    .line 373
    .line 374
    iget-boolean v1, v15, Lz0/q;->S:Z

    .line 375
    .line 376
    if-eqz v1, :cond_19

    .line 377
    .line 378
    invoke-virtual {v15, v10}, Lz0/q;->H(Loi/a;)V

    .line 379
    .line 380
    .line 381
    goto :goto_e

    .line 382
    :cond_19
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 383
    .line 384
    .line 385
    :goto_e
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 386
    .line 387
    invoke-static {v9, v1, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 388
    .line 389
    .line 390
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 391
    .line 392
    invoke-static {v12, v9, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 393
    .line 394
    .line 395
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 396
    .line 397
    .line 398
    move-result-object v11

    .line 399
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 400
    .line 401
    invoke-static {v15, v11, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 402
    .line 403
    .line 404
    sget-object v11, Lo1/g$a;->h:Lo1/g$a$a;

    .line 405
    .line 406
    invoke-static {v15, v11}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 407
    .line 408
    .line 409
    move-object/from16 v26, v9

    .line 410
    .line 411
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 412
    .line 413
    invoke-static {v8, v9, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 414
    .line 415
    .line 416
    const v8, -0x152a5ab5

    .line 417
    .line 418
    .line 419
    invoke-virtual {v15, v8}, Lz0/q;->P(I)V

    .line 420
    .line 421
    .line 422
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 423
    .line 424
    if-eqz v4, :cond_1a

    .line 425
    .line 426
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 427
    .line 428
    .line 429
    move-result v27

    .line 430
    if-nez v27, :cond_1b

    .line 431
    .line 432
    :cond_1a
    move-object/from16 v59, v8

    .line 433
    .line 434
    move-object/from16 v58, v9

    .line 435
    .line 436
    move-object/from16 v54, v10

    .line 437
    .line 438
    move-object/from16 v57, v11

    .line 439
    .line 440
    move-object/from16 v56, v12

    .line 441
    .line 442
    move/from16 v49, v13

    .line 443
    .line 444
    move/from16 v50, v14

    .line 445
    .line 446
    move-object/from16 v53, v17

    .line 447
    .line 448
    move/from16 v51, v20

    .line 449
    .line 450
    move-object/from16 v52, v21

    .line 451
    .line 452
    move-object/from16 v55, v26

    .line 453
    .line 454
    const/4 v2, 0x0

    .line 455
    goto/16 :goto_f

    .line 456
    .line 457
    :cond_1b
    const-string v2, "basic_preference"

    .line 458
    .line 459
    invoke-static {v8, v2, v15}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 460
    .line 461
    .line 462
    move-result-object v2

    .line 463
    move-object/from16 v27, v2

    .line 464
    .line 465
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 466
    .line 467
    invoke-virtual {v15, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v2

    .line 471
    check-cast v2, Lbc/g;

    .line 472
    .line 473
    iget-object v2, v2, Lbc/g;->l:Lg8/a;

    .line 474
    .line 475
    invoke-virtual {v2, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 476
    .line 477
    .line 478
    move-result-object v2

    .line 479
    move-object/from16 v28, v2

    .line 480
    .line 481
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 482
    .line 483
    invoke-virtual {v15, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    check-cast v2, Lbc/a;

    .line 488
    .line 489
    iget-wide v2, v2, Lbc/a;->z:J

    .line 490
    .line 491
    shr-int/lit8 v29, v37, 0x9

    .line 492
    .line 493
    and-int/lit8 v29, v29, 0xe

    .line 494
    .line 495
    const/16 v30, 0x0

    .line 496
    .line 497
    const/16 v22, 0x0

    .line 498
    .line 499
    const/high16 v31, 0x3f800000    # 1.0f

    .line 500
    .line 501
    const/16 v23, 0x0

    .line 502
    .line 503
    move-object/from16 v33, v8

    .line 504
    .line 505
    move-object/from16 v32, v9

    .line 506
    .line 507
    const-wide/16 v8, 0x0

    .line 508
    .line 509
    move-object/from16 v34, v10

    .line 510
    .line 511
    const/4 v10, 0x0

    .line 512
    move-object/from16 v35, v11

    .line 513
    .line 514
    const/4 v11, 0x0

    .line 515
    move-object/from16 v36, v12

    .line 516
    .line 517
    const/4 v12, 0x0

    .line 518
    move/from16 v39, v13

    .line 519
    .line 520
    move/from16 v40, v14

    .line 521
    .line 522
    const-wide/16 v13, 0x0

    .line 523
    .line 524
    move-object/from16 v25, v15

    .line 525
    .line 526
    const/16 v41, 0x2

    .line 527
    .line 528
    const/4 v15, 0x0

    .line 529
    move/from16 v42, v16

    .line 530
    .line 531
    const/16 v16, 0x0

    .line 532
    .line 533
    move-object/from16 v44, v17

    .line 534
    .line 535
    const/high16 v43, 0x800000

    .line 536
    .line 537
    const-wide/16 v17, 0x0

    .line 538
    .line 539
    const/high16 v45, 0x4000000

    .line 540
    .line 541
    const/16 v19, 0x0

    .line 542
    .line 543
    move/from16 v46, v20

    .line 544
    .line 545
    const/16 v20, 0x0

    .line 546
    .line 547
    move-object/from16 v47, v21

    .line 548
    .line 549
    const/16 v21, 0x0

    .line 550
    .line 551
    move-object/from16 v5, v27

    .line 552
    .line 553
    const/16 v27, 0x0

    .line 554
    .line 555
    move-object/from16 v24, v28

    .line 556
    .line 557
    const/16 v48, 0x0

    .line 558
    .line 559
    const v28, 0x1fff8

    .line 560
    .line 561
    .line 562
    move-wide v6, v2

    .line 563
    move-object/from16 v55, v26

    .line 564
    .line 565
    move/from16 v26, v29

    .line 566
    .line 567
    move/from16 v2, v30

    .line 568
    .line 569
    move-object/from16 v58, v32

    .line 570
    .line 571
    move-object/from16 v59, v33

    .line 572
    .line 573
    move-object/from16 v54, v34

    .line 574
    .line 575
    move-object/from16 v57, v35

    .line 576
    .line 577
    move-object/from16 v56, v36

    .line 578
    .line 579
    move/from16 v49, v39

    .line 580
    .line 581
    move/from16 v50, v40

    .line 582
    .line 583
    move-object/from16 v53, v44

    .line 584
    .line 585
    move/from16 v51, v46

    .line 586
    .line 587
    move-object/from16 v52, v47

    .line 588
    .line 589
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 590
    .line 591
    .line 592
    move-object/from16 v15, v25

    .line 593
    .line 594
    :goto_f
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 595
    .line 596
    .line 597
    const v4, -0x152a3062

    .line 598
    .line 599
    .line 600
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 601
    .line 602
    .line 603
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 604
    .line 605
    .line 606
    const v4, -0x152a047a

    .line 607
    .line 608
    .line 609
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 610
    .line 611
    .line 612
    if-eqz p3, :cond_1c

    .line 613
    .line 614
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->length()I

    .line 615
    .line 616
    .line 617
    move-result v4

    .line 618
    if-nez v4, :cond_1d

    .line 619
    .line 620
    :cond_1c
    move-object/from16 v5, v59

    .line 621
    .line 622
    goto :goto_10

    .line 623
    :cond_1d
    const v4, 0x7f0705a8

    .line 624
    .line 625
    .line 626
    invoke-static {v15, v4}, LE1/M;->f(Lz0/n;I)F

    .line 627
    .line 628
    .line 629
    move-result v4

    .line 630
    move-object/from16 v5, v59

    .line 631
    .line 632
    invoke-static {v5, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 633
    .line 634
    .line 635
    move-result-object v4

    .line 636
    invoke-static {v4, v15}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 637
    .line 638
    .line 639
    :goto_10
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 640
    .line 641
    .line 642
    sget-object v4, LO0/c$a;->k:LO0/e$b;

    .line 643
    .line 644
    sget-object v6, LS/e;->a:LS/e$k;

    .line 645
    .line 646
    const/16 v7, 0x30

    .line 647
    .line 648
    invoke-static {v6, v4, v15, v7}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 649
    .line 650
    .line 651
    move-result-object v4

    .line 652
    iget-wide v6, v15, Lz0/q;->T:J

    .line 653
    .line 654
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 655
    .line 656
    .line 657
    move-result v6

    .line 658
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 659
    .line 660
    .line 661
    move-result-object v7

    .line 662
    invoke-static {v5, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 663
    .line 664
    .line 665
    move-result-object v5

    .line 666
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 667
    .line 668
    .line 669
    iget-boolean v8, v15, Lz0/q;->S:Z

    .line 670
    .line 671
    if-eqz v8, :cond_1e

    .line 672
    .line 673
    move-object/from16 v8, v54

    .line 674
    .line 675
    invoke-virtual {v15, v8}, Lz0/q;->H(Loi/a;)V

    .line 676
    .line 677
    .line 678
    goto :goto_11

    .line 679
    :cond_1e
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 680
    .line 681
    .line 682
    :goto_11
    invoke-static {v4, v1, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 683
    .line 684
    .line 685
    move-object/from16 v1, v55

    .line 686
    .line 687
    invoke-static {v7, v1, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 688
    .line 689
    .line 690
    move-object/from16 v1, v56

    .line 691
    .line 692
    move-object/from16 v4, v57

    .line 693
    .line 694
    invoke-static {v6, v15, v1, v15, v4}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 695
    .line 696
    .line 697
    move-object/from16 v1, v58

    .line 698
    .line 699
    invoke-static {v5, v1, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 700
    .line 701
    .line 702
    const v1, -0x32a365f7

    .line 703
    .line 704
    .line 705
    invoke-virtual {v15, v1}, Lz0/q;->P(I)V

    .line 706
    .line 707
    .line 708
    if-nez v0, :cond_1f

    .line 709
    .line 710
    goto :goto_12

    .line 711
    :cond_1f
    invoke-static {v0, v15, v2}, LSb/f3;->b(Ljava/lang/String;Lz0/n;I)V

    .line 712
    .line 713
    .line 714
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 715
    .line 716
    :goto_12
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 717
    .line 718
    .line 719
    const/high16 v1, 0x3f800000    # 1.0f

    .line 720
    .line 721
    float-to-double v4, v1

    .line 722
    const-wide/16 v6, 0x0

    .line 723
    .line 724
    cmpl-double v4, v4, v6

    .line 725
    .line 726
    if-lez v4, :cond_20

    .line 727
    .line 728
    goto :goto_13

    .line 729
    :cond_20
    const-string v4, "invalid weight; must be greater than zero"

    .line 730
    .line 731
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 732
    .line 733
    .line 734
    :goto_13
    new-instance v4, LS/x0;

    .line 735
    .line 736
    const/4 v5, 0x1

    .line 737
    invoke-direct {v4, v1, v5}, LS/x0;-><init>(FZ)V

    .line 738
    .line 739
    .line 740
    const v1, 0x7f07050d

    .line 741
    .line 742
    .line 743
    invoke-static {v15, v1}, LE1/M;->f(Lz0/n;I)F

    .line 744
    .line 745
    .line 746
    move-result v1

    .line 747
    const/4 v6, 0x2

    .line 748
    const/4 v7, 0x0

    .line 749
    invoke-static {v4, v1, v7, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 750
    .line 751
    .line 752
    move-result-object v1

    .line 753
    const-string v4, "preference_slider"

    .line 754
    .line 755
    invoke-static {v1, v4, v15}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 756
    .line 757
    .line 758
    move-result-object v1

    .line 759
    const v4, -0x32a33876

    .line 760
    .line 761
    .line 762
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 763
    .line 764
    .line 765
    const/high16 v4, 0x1c00000

    .line 766
    .line 767
    and-int v4, v37, v4

    .line 768
    .line 769
    const/high16 v6, 0x800000

    .line 770
    .line 771
    if-ne v4, v6, :cond_21

    .line 772
    .line 773
    move v11, v5

    .line 774
    goto :goto_14

    .line 775
    :cond_21
    move v11, v2

    .line 776
    :goto_14
    const/high16 v4, 0xe000000

    .line 777
    .line 778
    and-int v4, v37, v4

    .line 779
    .line 780
    const/high16 v6, 0x4000000

    .line 781
    .line 782
    if-ne v4, v6, :cond_22

    .line 783
    .line 784
    move v4, v5

    .line 785
    goto :goto_15

    .line 786
    :cond_22
    move v4, v2

    .line 787
    :goto_15
    or-int/2addr v4, v11

    .line 788
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 789
    .line 790
    .line 791
    move-result-object v6

    .line 792
    if-nez v4, :cond_24

    .line 793
    .line 794
    move-object/from16 v4, v52

    .line 795
    .line 796
    if-ne v6, v4, :cond_23

    .line 797
    .line 798
    goto :goto_16

    .line 799
    :cond_23
    move-object/from16 v7, p6

    .line 800
    .line 801
    move-object/from16 v8, p7

    .line 802
    .line 803
    goto :goto_17

    .line 804
    :cond_24
    move-object/from16 v4, v52

    .line 805
    .line 806
    :goto_16
    new-instance v6, LSb/Y2;

    .line 807
    .line 808
    move-object/from16 v7, p6

    .line 809
    .line 810
    move-object/from16 v8, p7

    .line 811
    .line 812
    invoke-direct {v6, v7, v2, v8}, LSb/Y2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 813
    .line 814
    .line 815
    invoke-virtual {v15, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 816
    .line 817
    .line 818
    :goto_17
    check-cast v6, Loi/l;

    .line 819
    .line 820
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 821
    .line 822
    .line 823
    invoke-static {v1, v2, v6}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 824
    .line 825
    .line 826
    move-result-object v6

    .line 827
    move/from16 v1, v51

    .line 828
    .line 829
    int-to-float v9, v1

    .line 830
    move/from16 v10, v49

    .line 831
    .line 832
    int-to-float v11, v10

    .line 833
    move/from16 v12, v50

    .line 834
    .line 835
    int-to-float v13, v12

    .line 836
    new-instance v14, Lui/a;

    .line 837
    .line 838
    invoke-direct {v14, v11, v13}, Lui/a;-><init>(FF)V

    .line 839
    .line 840
    .line 841
    sub-int v10, v12, v10

    .line 842
    .line 843
    add-int/lit8 v11, v10, -0x1

    .line 844
    .line 845
    if-gez v11, :cond_25

    .line 846
    .line 847
    move v11, v2

    .line 848
    :cond_25
    sget-object v10, Lw0/y4;->a:Lw0/y4;

    .line 849
    .line 850
    sget-object v10, LRb/n;->d:Lz0/E1;

    .line 851
    .line 852
    invoke-virtual {v15, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 853
    .line 854
    .line 855
    move-result-object v12

    .line 856
    check-cast v12, Lbc/a;

    .line 857
    .line 858
    iget-wide v12, v12, Lbc/a;->J:J

    .line 859
    .line 860
    invoke-virtual {v15, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 861
    .line 862
    .line 863
    move-result-object v16

    .line 864
    move-object/from16 v5, v16

    .line 865
    .line 866
    check-cast v5, Lbc/a;

    .line 867
    .line 868
    iget-wide v2, v5, Lbc/a;->J:J

    .line 869
    .line 870
    invoke-virtual {v15, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 871
    .line 872
    .line 873
    move-result-object v5

    .line 874
    check-cast v5, Lbc/a;

    .line 875
    .line 876
    move-wide/from16 v17, v2

    .line 877
    .line 878
    iget-wide v2, v5, Lbc/a;->w:J

    .line 879
    .line 880
    invoke-virtual {v15, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 881
    .line 882
    .line 883
    move-result-object v5

    .line 884
    check-cast v5, Lbc/a;

    .line 885
    .line 886
    move-wide/from16 v21, v2

    .line 887
    .line 888
    iget-wide v2, v5, Lbc/a;->w:J

    .line 889
    .line 890
    invoke-virtual {v15, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 891
    .line 892
    .line 893
    move-result-object v5

    .line 894
    check-cast v5, Lbc/a;

    .line 895
    .line 896
    move-wide/from16 v25, v2

    .line 897
    .line 898
    iget-wide v2, v5, Lbc/a;->w:J

    .line 899
    .line 900
    invoke-virtual {v15, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 901
    .line 902
    .line 903
    move-result-object v5

    .line 904
    check-cast v5, Lbc/a;

    .line 905
    .line 906
    move-wide/from16 v27, v2

    .line 907
    .line 908
    iget-wide v2, v5, Lbc/a;->w:J

    .line 909
    .line 910
    sget-wide v19, LV0/y;->h:J

    .line 911
    .line 912
    const/16 v36, 0x0

    .line 913
    .line 914
    move-wide/from16 v23, v19

    .line 915
    .line 916
    move-wide/from16 v29, v19

    .line 917
    .line 918
    move-wide/from16 v33, v19

    .line 919
    .line 920
    move-wide/from16 v31, v2

    .line 921
    .line 922
    move-object/from16 v35, v15

    .line 923
    .line 924
    move-wide v15, v12

    .line 925
    invoke-static/range {v15 .. v36}, Lw0/y4;->e(JJJJJJJJJJLz0/n;I)Lw0/r4;

    .line 926
    .line 927
    .line 928
    move-result-object v2

    .line 929
    move-object/from16 v15, v35

    .line 930
    .line 931
    const v3, -0x32a2d01d    # -2.3193144E8f

    .line 932
    .line 933
    .line 934
    invoke-virtual {v15, v3}, Lz0/q;->P(I)V

    .line 935
    .line 936
    .line 937
    invoke-virtual {v15, v1}, Lz0/q;->e(I)Z

    .line 938
    .line 939
    .line 940
    move-result v3

    .line 941
    and-int/lit8 v5, v38, 0xe

    .line 942
    .line 943
    const/4 v10, 0x4

    .line 944
    if-ne v5, v10, :cond_26

    .line 945
    .line 946
    const/4 v5, 0x1

    .line 947
    goto :goto_18

    .line 948
    :cond_26
    const/4 v5, 0x0

    .line 949
    :goto_18
    or-int/2addr v3, v5

    .line 950
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 951
    .line 952
    .line 953
    move-result-object v5

    .line 954
    if-nez v3, :cond_28

    .line 955
    .line 956
    if-ne v5, v4, :cond_27

    .line 957
    .line 958
    goto :goto_19

    .line 959
    :cond_27
    move-object/from16 v3, p9

    .line 960
    .line 961
    goto :goto_1a

    .line 962
    :cond_28
    :goto_19
    new-instance v5, LSb/Z2;

    .line 963
    .line 964
    move-object/from16 v3, p9

    .line 965
    .line 966
    invoke-direct {v5, v3, v1}, LSb/Z2;-><init>(Loi/l;I)V

    .line 967
    .line 968
    .line 969
    invoke-virtual {v15, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 970
    .line 971
    .line 972
    :goto_1a
    check-cast v5, Loi/l;

    .line 973
    .line 974
    const/4 v1, 0x0

    .line 975
    invoke-virtual {v15, v1}, Lz0/q;->Y(Z)V

    .line 976
    .line 977
    .line 978
    new-instance v1, LSb/c3;

    .line 979
    .line 980
    move-object/from16 v10, v53

    .line 981
    .line 982
    invoke-direct {v1, v10}, LSb/c3;-><init>(LQ/k;)V

    .line 983
    .line 984
    .line 985
    const v4, 0x5cdcc12b

    .line 986
    .line 987
    .line 988
    const/4 v12, 0x1

    .line 989
    invoke-static {v4, v12, v1, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 990
    .line 991
    .line 992
    move-result-object v1

    .line 993
    new-instance v4, LSb/e3;

    .line 994
    .line 995
    move/from16 v13, p8

    .line 996
    .line 997
    invoke-direct {v4, v13}, LSb/e3;-><init>(Z)V

    .line 998
    .line 999
    .line 1000
    const v0, 0x779274ac    # 5.940951E33f

    .line 1001
    .line 1002
    .line 1003
    invoke-static {v0, v12, v4, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v0

    .line 1007
    shr-int/lit8 v4, v37, 0x12

    .line 1008
    .line 1009
    and-int/lit16 v4, v4, 0x1c00

    .line 1010
    .line 1011
    const/high16 v16, 0x36180000

    .line 1012
    .line 1013
    or-int v16, v4, v16

    .line 1014
    .line 1015
    const/16 v18, 0x10

    .line 1016
    .line 1017
    const/4 v8, 0x0

    .line 1018
    const/16 v17, 0x0

    .line 1019
    .line 1020
    move v4, v9

    .line 1021
    move v7, v13

    .line 1022
    move-object v13, v0

    .line 1023
    move-object v9, v2

    .line 1024
    move v0, v12

    .line 1025
    move-object v12, v1

    .line 1026
    invoke-static/range {v4 .. v18}, Lw0/D4;->a(FLoi/l;LO0/i;ZLoi/a;Lw0/r4;LQ/k;ILH0/h;LH0/h;Lui/b;Lz0/n;III)V

    .line 1027
    .line 1028
    .line 1029
    const v1, -0x32a16f37

    .line 1030
    .line 1031
    .line 1032
    invoke-virtual {v15, v1}, Lz0/q;->P(I)V

    .line 1033
    .line 1034
    .line 1035
    if-nez p5, :cond_29

    .line 1036
    .line 1037
    move-object/from16 v5, p5

    .line 1038
    .line 1039
    const/4 v1, 0x0

    .line 1040
    goto :goto_1b

    .line 1041
    :cond_29
    move-object/from16 v5, p5

    .line 1042
    .line 1043
    const/4 v1, 0x0

    .line 1044
    invoke-static {v5, v15, v1}, LSb/f3;->b(Ljava/lang/String;Lz0/n;I)V

    .line 1045
    .line 1046
    .line 1047
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1048
    .line 1049
    :goto_1b
    invoke-static {v15, v1, v0, v0}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 1050
    .line 1051
    .line 1052
    :goto_1c
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v12

    .line 1056
    if-eqz v12, :cond_2a

    .line 1057
    .line 1058
    new-instance v0, LSb/a3;

    .line 1059
    .line 1060
    move-object/from16 v1, p0

    .line 1061
    .line 1062
    move/from16 v2, p1

    .line 1063
    .line 1064
    move-object/from16 v4, p3

    .line 1065
    .line 1066
    move-object/from16 v7, p6

    .line 1067
    .line 1068
    move-object/from16 v8, p7

    .line 1069
    .line 1070
    move/from16 v9, p8

    .line 1071
    .line 1072
    move/from16 v11, p11

    .line 1073
    .line 1074
    move-object v10, v3

    .line 1075
    move-object v6, v5

    .line 1076
    move-object/from16 v3, p2

    .line 1077
    .line 1078
    move-object/from16 v5, p4

    .line 1079
    .line 1080
    invoke-direct/range {v0 .. v11}, LSb/a3;-><init>(LO0/i;ILui/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 1081
    .line 1082
    .line 1083
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 1084
    .line 1085
    :cond_2a
    return-void
.end method

.method public static final b(Ljava/lang/String;Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v1, -0x43dbb35e

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p1

    .line 7
    .line 8
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v2, v3

    .line 22
    :goto_0
    or-int v2, p2, v2

    .line 23
    .line 24
    and-int/lit8 v4, v2, 0x3

    .line 25
    .line 26
    if-ne v4, v3, :cond_2

    .line 27
    .line 28
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    move-object/from16 v21, v1

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    :goto_1
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 42
    .line 43
    invoke-virtual {v1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Lbc/g;

    .line 48
    .line 49
    iget-object v3, v3, Lbc/g;->w:Lg8/a;

    .line 50
    .line 51
    invoke-virtual {v3, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 52
    .line 53
    .line 54
    move-result-object v20

    .line 55
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 56
    .line 57
    invoke-virtual {v1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Lbc/a;

    .line 62
    .line 63
    iget-wide v3, v3, Lbc/a;->A:J

    .line 64
    .line 65
    and-int/lit8 v22, v2, 0xe

    .line 66
    .line 67
    const/16 v18, 0x0

    .line 68
    .line 69
    const/16 v19, 0x0

    .line 70
    .line 71
    move-object/from16 v21, v1

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    move-wide v2, v3

    .line 75
    const-wide/16 v4, 0x0

    .line 76
    .line 77
    const/4 v6, 0x0

    .line 78
    const/4 v7, 0x0

    .line 79
    const/4 v8, 0x0

    .line 80
    const-wide/16 v9, 0x0

    .line 81
    .line 82
    const/4 v11, 0x0

    .line 83
    const/4 v12, 0x0

    .line 84
    const-wide/16 v13, 0x0

    .line 85
    .line 86
    const/4 v15, 0x0

    .line 87
    const/16 v16, 0x0

    .line 88
    .line 89
    const/16 v17, 0x1

    .line 90
    .line 91
    const/16 v23, 0x6000

    .line 92
    .line 93
    const v24, 0x1bffa

    .line 94
    .line 95
    .line 96
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 97
    .line 98
    .line 99
    :goto_2
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-eqz v1, :cond_3

    .line 104
    .line 105
    new-instance v2, LSb/b3;

    .line 106
    .line 107
    const/4 v3, 0x0

    .line 108
    move/from16 v4, p2

    .line 109
    .line 110
    invoke-direct {v2, v0, v4, v3}, LSb/b3;-><init>(Ljava/lang/String;II)V

    .line 111
    .line 112
    .line 113
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 114
    .line 115
    :cond_3
    return-void
.end method
