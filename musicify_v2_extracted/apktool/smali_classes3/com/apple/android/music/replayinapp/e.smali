.class public final Lcom/apple/android/music/replayinapp/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/replayinapp/s$d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/l;Lz0/n;I)V
    .locals 53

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
    move-object/from16 v4, p3

    .line 8
    .line 9
    const-string v0, "yearSelectorUiState"

    .line 10
    .line 11
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "selectedYear"

    .line 15
    .line 16
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "onYearSelected"

    .line 20
    .line 21
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const v0, -0x9938536

    .line 25
    .line 26
    .line 27
    move-object/from16 v5, p4

    .line 28
    .line 29
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    const/4 v5, 0x4

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v5, 0x2

    .line 42
    :goto_0
    or-int v5, p5, v5

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    if-eqz v7, :cond_1

    .line 49
    .line 50
    const/16 v7, 0x20

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/16 v7, 0x10

    .line 54
    .line 55
    :goto_1
    or-int/2addr v5, v7

    .line 56
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_2

    .line 61
    .line 62
    const/16 v7, 0x100

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    const/16 v7, 0x80

    .line 66
    .line 67
    :goto_2
    or-int/2addr v5, v7

    .line 68
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    const/16 v8, 0x800

    .line 73
    .line 74
    if-eqz v7, :cond_3

    .line 75
    .line 76
    move v7, v8

    .line 77
    goto :goto_3

    .line 78
    :cond_3
    const/16 v7, 0x400

    .line 79
    .line 80
    :goto_3
    or-int/2addr v5, v7

    .line 81
    and-int/lit16 v7, v5, 0x493

    .line 82
    .line 83
    const/16 v9, 0x492

    .line 84
    .line 85
    if-ne v7, v9, :cond_5

    .line 86
    .line 87
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-nez v7, :cond_4

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 95
    .line 96
    .line 97
    move-object v5, v0

    .line 98
    move-object v4, v1

    .line 99
    goto/16 :goto_b

    .line 100
    .line 101
    :cond_5
    :goto_4
    const v7, -0x4e1fa68

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v7}, Lz0/q;->P(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 112
    .line 113
    if-ne v7, v9, :cond_6

    .line 114
    .line 115
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 116
    .line 117
    invoke-static {v7}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 118
    .line 119
    .line 120
    move-result-object v7

    .line 121
    invoke-virtual {v0, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_6
    check-cast v7, Lz0/t0;

    .line 125
    .line 126
    const/4 v10, 0x0

    .line 127
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 128
    .line 129
    .line 130
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 131
    .line 132
    const v12, -0x4e1eca1

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v12}, Lz0/q;->P(I)V

    .line 136
    .line 137
    .line 138
    and-int/lit16 v12, v5, 0x1c00

    .line 139
    .line 140
    if-ne v12, v8, :cond_7

    .line 141
    .line 142
    const/4 v8, 0x1

    .line 143
    goto :goto_5

    .line 144
    :cond_7
    move v8, v10

    .line 145
    :goto_5
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v12

    .line 149
    if-nez v8, :cond_8

    .line 150
    .line 151
    if-ne v12, v9, :cond_9

    .line 152
    .line 153
    :cond_8
    new-instance v12, LM0/s;

    .line 154
    .line 155
    const/16 v8, 0xd

    .line 156
    .line 157
    invoke-direct {v12, v4, v8}, LM0/s;-><init>(Ljava/lang/Object;I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    :cond_9
    check-cast v12, Loi/l;

    .line 164
    .line 165
    invoke-virtual {v0, v10}, Lz0/q;->Y(Z)V

    .line 166
    .line 167
    .line 168
    invoke-static {v11, v12}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 169
    .line 170
    .line 171
    move-result-object v14

    .line 172
    sget-object v8, LRb/n;->c:Lz0/E1;

    .line 173
    .line 174
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v12

    .line 178
    check-cast v12, Lbc/l;

    .line 179
    .line 180
    iget v15, v12, Lbc/l;->b:F

    .line 181
    .line 182
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v8

    .line 186
    check-cast v8, Lbc/l;

    .line 187
    .line 188
    iget v8, v8, Lbc/l;->b:F

    .line 189
    .line 190
    sget v18, Lwa/P;->d:F

    .line 191
    .line 192
    const/16 v19, 0x2

    .line 193
    .line 194
    const/16 v16, 0x0

    .line 195
    .line 196
    move/from16 v17, v8

    .line 197
    .line 198
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    sget-object v12, LO0/c$a;->l:LO0/e$b;

    .line 203
    .line 204
    sget-object v14, LS/e;->a:LS/e$k;

    .line 205
    .line 206
    const/16 v15, 0x30

    .line 207
    .line 208
    invoke-static {v14, v12, v0, v15}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 209
    .line 210
    .line 211
    move-result-object v12

    .line 212
    move-object v14, v7

    .line 213
    iget-wide v6, v0, Lz0/q;->T:J

    .line 214
    .line 215
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 216
    .line 217
    .line 218
    move-result v6

    .line 219
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    invoke-static {v8, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 224
    .line 225
    .line 226
    move-result-object v8

    .line 227
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 228
    .line 229
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 230
    .line 231
    .line 232
    move-object/from16 v16, v9

    .line 233
    .line 234
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 235
    .line 236
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 237
    .line 238
    .line 239
    iget-boolean v10, v0, Lz0/q;->S:Z

    .line 240
    .line 241
    if-eqz v10, :cond_a

    .line 242
    .line 243
    invoke-virtual {v0, v9}, Lz0/q;->H(Loi/a;)V

    .line 244
    .line 245
    .line 246
    goto :goto_6

    .line 247
    :cond_a
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 248
    .line 249
    .line 250
    :goto_6
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 251
    .line 252
    invoke-static {v12, v10, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 253
    .line 254
    .line 255
    sget-object v12, Lo1/g$a;->e:Lo1/g$a$e;

    .line 256
    .line 257
    invoke-static {v7, v12, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 258
    .line 259
    .line 260
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 261
    .line 262
    .line 263
    move-result-object v6

    .line 264
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 265
    .line 266
    invoke-static {v0, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 267
    .line 268
    .line 269
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 270
    .line 271
    invoke-static {v0, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 272
    .line 273
    .line 274
    move-object/from16 v18, v9

    .line 275
    .line 276
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 277
    .line 278
    invoke-static {v8, v9, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 279
    .line 280
    .line 281
    const/high16 v8, 0x3f800000    # 1.0f

    .line 282
    .line 283
    move-object/from16 v20, v14

    .line 284
    .line 285
    float-to-double v13, v8

    .line 286
    const-wide/16 v21, 0x0

    .line 287
    .line 288
    cmpl-double v13, v13, v21

    .line 289
    .line 290
    if-lez v13, :cond_b

    .line 291
    .line 292
    :goto_7
    move-object v13, v6

    .line 293
    goto :goto_8

    .line 294
    :cond_b
    const-string v13, "invalid weight; must be greater than zero"

    .line 295
    .line 296
    invoke-static {v13}, LT/a;->a(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    goto :goto_7

    .line 300
    :goto_8
    new-instance v6, LS/x0;

    .line 301
    .line 302
    const/4 v14, 0x1

    .line 303
    invoke-direct {v6, v8, v14}, LS/x0;-><init>(FZ)V

    .line 304
    .line 305
    .line 306
    const v8, 0x7f14088d

    .line 307
    .line 308
    .line 309
    invoke-static {v0, v8}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v8

    .line 313
    sget-object v14, LRb/n;->e:Lz0/E1;

    .line 314
    .line 315
    invoke-virtual {v0, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v14

    .line 319
    check-cast v14, Lbc/g;

    .line 320
    .line 321
    iget-object v14, v14, Lbc/g;->b:Lg8/a;

    .line 322
    .line 323
    invoke-virtual {v14, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 324
    .line 325
    .line 326
    move-result-object v25

    .line 327
    sget-object v14, LRb/n;->d:Lz0/E1;

    .line 328
    .line 329
    invoke-virtual {v0, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v21

    .line 333
    move-object/from16 v15, v21

    .line 334
    .line 335
    check-cast v15, Lbc/a;

    .line 336
    .line 337
    move/from16 v21, v5

    .line 338
    .line 339
    iget-wide v4, v15, Lbc/a;->z:J

    .line 340
    .line 341
    const/16 v24, 0x0

    .line 342
    .line 343
    const/16 v27, 0x0

    .line 344
    .line 345
    move-object/from16 v23, v9

    .line 346
    .line 347
    move-object v15, v10

    .line 348
    const-wide/16 v9, 0x0

    .line 349
    .line 350
    move-object/from16 v26, v11

    .line 351
    .line 352
    const/4 v11, 0x0

    .line 353
    move-object/from16 v28, v12

    .line 354
    .line 355
    const/4 v12, 0x0

    .line 356
    move-object/from16 v29, v13

    .line 357
    .line 358
    const/4 v13, 0x0

    .line 359
    move-object/from16 v31, v14

    .line 360
    .line 361
    move-object/from16 v30, v15

    .line 362
    .line 363
    const-wide/16 v14, 0x0

    .line 364
    .line 365
    move-object/from16 v32, v16

    .line 366
    .line 367
    const/16 v16, 0x0

    .line 368
    .line 369
    const/16 v33, 0x0

    .line 370
    .line 371
    const/16 v17, 0x0

    .line 372
    .line 373
    move-object/from16 v35, v18

    .line 374
    .line 375
    const/16 v34, 0x1

    .line 376
    .line 377
    const-wide/16 v18, 0x0

    .line 378
    .line 379
    move-object/from16 v36, v20

    .line 380
    .line 381
    const/16 v20, 0x0

    .line 382
    .line 383
    move/from16 v37, v21

    .line 384
    .line 385
    const/16 v21, 0x0

    .line 386
    .line 387
    const/16 v38, 0x30

    .line 388
    .line 389
    const/16 v22, 0x0

    .line 390
    .line 391
    move-object/from16 v39, v23

    .line 392
    .line 393
    const/16 v23, 0x0

    .line 394
    .line 395
    move-object/from16 v40, v28

    .line 396
    .line 397
    const/16 v28, 0x0

    .line 398
    .line 399
    move-object/from16 v41, v29

    .line 400
    .line 401
    const v29, 0x1fff8

    .line 402
    .line 403
    .line 404
    move-object/from16 v47, v7

    .line 405
    .line 406
    move-object/from16 v42, v26

    .line 407
    .line 408
    move-object/from16 v45, v30

    .line 409
    .line 410
    move-object/from16 v50, v31

    .line 411
    .line 412
    move/from16 v1, v33

    .line 413
    .line 414
    move-object/from16 v44, v35

    .line 415
    .line 416
    move-object/from16 v49, v39

    .line 417
    .line 418
    move-object/from16 v46, v40

    .line 419
    .line 420
    move-object/from16 v48, v41

    .line 421
    .line 422
    move-object/from16 v26, v0

    .line 423
    .line 424
    move-object/from16 v0, v36

    .line 425
    .line 426
    move-wide/from16 v51, v4

    .line 427
    .line 428
    move-object v5, v8

    .line 429
    move-wide/from16 v7, v51

    .line 430
    .line 431
    move-object/from16 v4, v32

    .line 432
    .line 433
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 434
    .line 435
    .line 436
    move-object/from16 v5, v26

    .line 437
    .line 438
    sget-object v6, LO0/c$a;->a:LO0/e;

    .line 439
    .line 440
    invoke-static {v6, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 441
    .line 442
    .line 443
    move-result-object v6

    .line 444
    iget-wide v7, v5, Lz0/q;->T:J

    .line 445
    .line 446
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 447
    .line 448
    .line 449
    move-result v7

    .line 450
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 451
    .line 452
    .line 453
    move-result-object v8

    .line 454
    move-object/from16 v9, v42

    .line 455
    .line 456
    invoke-static {v9, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 457
    .line 458
    .line 459
    move-result-object v10

    .line 460
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 461
    .line 462
    .line 463
    iget-boolean v11, v5, Lz0/q;->S:Z

    .line 464
    .line 465
    if-eqz v11, :cond_c

    .line 466
    .line 467
    move-object/from16 v11, v44

    .line 468
    .line 469
    invoke-virtual {v5, v11}, Lz0/q;->H(Loi/a;)V

    .line 470
    .line 471
    .line 472
    :goto_9
    move-object/from16 v15, v45

    .line 473
    .line 474
    goto :goto_a

    .line 475
    :cond_c
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 476
    .line 477
    .line 478
    goto :goto_9

    .line 479
    :goto_a
    invoke-static {v6, v15, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 480
    .line 481
    .line 482
    move-object/from16 v6, v46

    .line 483
    .line 484
    invoke-static {v8, v6, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 485
    .line 486
    .line 487
    move-object/from16 v6, v47

    .line 488
    .line 489
    move-object/from16 v13, v48

    .line 490
    .line 491
    invoke-static {v7, v5, v6, v5, v13}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 492
    .line 493
    .line 494
    move-object/from16 v6, v49

    .line 495
    .line 496
    invoke-static {v10, v6, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 497
    .line 498
    .line 499
    const v6, -0x5b722f1b

    .line 500
    .line 501
    .line 502
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v6

    .line 509
    if-ne v6, v4, :cond_d

    .line 510
    .line 511
    new-instance v6, Lw7/n;

    .line 512
    .line 513
    const/4 v7, 0x1

    .line 514
    invoke-direct {v6, v0, v7}, Lw7/n;-><init>(Lz0/t0;I)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v5, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 518
    .line 519
    .line 520
    :cond_d
    check-cast v6, Loi/a;

    .line 521
    .line 522
    invoke-virtual {v5, v1}, Lz0/q;->Y(Z)V

    .line 523
    .line 524
    .line 525
    shr-int/lit8 v7, v37, 0x3

    .line 526
    .line 527
    and-int/lit8 v7, v7, 0xe

    .line 528
    .line 529
    or-int/lit8 v7, v7, 0x30

    .line 530
    .line 531
    invoke-static {v2, v6, v5, v7}, Lcom/apple/android/music/replayinapp/e;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Lz0/n;I)V

    .line 532
    .line 533
    .line 534
    sget v6, Lwa/P;->a:F

    .line 535
    .line 536
    const/4 v7, 0x0

    .line 537
    const/4 v8, 0x2

    .line 538
    invoke-static {v9, v6, v7, v8}, LS/f1;->t(LO0/i;FFI)LO0/i;

    .line 539
    .line 540
    .line 541
    move-result-object v6

    .line 542
    move-object/from16 v7, v50

    .line 543
    .line 544
    invoke-virtual {v5, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 545
    .line 546
    .line 547
    move-result-object v7

    .line 548
    check-cast v7, Lbc/a;

    .line 549
    .line 550
    iget-wide v7, v7, Lbc/a;->q:J

    .line 551
    .line 552
    sget-object v9, LV0/a0;->a:LV0/a0$a;

    .line 553
    .line 554
    invoke-static {v6, v7, v8, v9}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 555
    .line 556
    .line 557
    move-result-object v7

    .line 558
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v6

    .line 562
    check-cast v6, Ljava/lang/Boolean;

    .line 563
    .line 564
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 565
    .line 566
    .line 567
    move-result v6

    .line 568
    const v8, -0x5b7203d2

    .line 569
    .line 570
    .line 571
    invoke-virtual {v5, v8}, Lz0/q;->P(I)V

    .line 572
    .line 573
    .line 574
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v8

    .line 578
    if-ne v8, v4, :cond_e

    .line 579
    .line 580
    new-instance v8, Lb0/K;

    .line 581
    .line 582
    const/4 v4, 0x2

    .line 583
    invoke-direct {v8, v0, v4}, Lb0/K;-><init>(Lz0/t0;I)V

    .line 584
    .line 585
    .line 586
    invoke-virtual {v5, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 587
    .line 588
    .line 589
    :cond_e
    check-cast v8, Loi/a;

    .line 590
    .line 591
    invoke-virtual {v5, v1}, Lz0/q;->Y(Z)V

    .line 592
    .line 593
    .line 594
    new-instance v1, Lcom/apple/android/music/replayinapp/d;

    .line 595
    .line 596
    move-object/from16 v4, p0

    .line 597
    .line 598
    invoke-direct {v1, v4, v3, v0}, Lcom/apple/android/music/replayinapp/d;-><init>(Lcom/apple/android/music/replayinapp/s$d;Loi/l;Lz0/t0;)V

    .line 599
    .line 600
    .line 601
    const v0, 0x387fb01b

    .line 602
    .line 603
    .line 604
    const/4 v9, 0x1

    .line 605
    invoke-static {v0, v9, v1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 606
    .line 607
    .line 608
    move-result-object v17

    .line 609
    const/16 v16, 0x0

    .line 610
    .line 611
    const/16 v19, 0x30

    .line 612
    .line 613
    move-object/from16 v26, v5

    .line 614
    .line 615
    move v5, v6

    .line 616
    move-object v6, v8

    .line 617
    move/from16 v43, v9

    .line 618
    .line 619
    const-wide/16 v8, 0x0

    .line 620
    .line 621
    const/4 v10, 0x0

    .line 622
    const/4 v11, 0x0

    .line 623
    const/4 v12, 0x0

    .line 624
    const-wide/16 v13, 0x0

    .line 625
    .line 626
    const/4 v15, 0x0

    .line 627
    const/16 v20, 0x7f8

    .line 628
    .line 629
    move-object/from16 v18, v26

    .line 630
    .line 631
    move/from16 v0, v43

    .line 632
    .line 633
    invoke-static/range {v5 .. v20}, Lw0/r;->a(ZLoi/a;LO0/i;JLK/p1;LS1/T;LV0/f0;JFFLH0/h;Lz0/n;II)V

    .line 634
    .line 635
    .line 636
    move-object/from16 v5, v18

    .line 637
    .line 638
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 639
    .line 640
    .line 641
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 642
    .line 643
    .line 644
    :goto_b
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 645
    .line 646
    .line 647
    move-result-object v6

    .line 648
    if-eqz v6, :cond_f

    .line 649
    .line 650
    new-instance v0, Lwa/N;

    .line 651
    .line 652
    move/from16 v5, p5

    .line 653
    .line 654
    move-object v1, v4

    .line 655
    move-object/from16 v4, p3

    .line 656
    .line 657
    invoke-direct/range {v0 .. v5}, Lwa/N;-><init>(Lcom/apple/android/music/replayinapp/s$d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/l;I)V

    .line 658
    .line 659
    .line 660
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 661
    .line 662
    :cond_f
    return-void
.end method

.method public static final b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Lz0/n;I)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v14, p3

    .line 6
    .line 7
    const/4 v15, 0x3

    .line 8
    const v2, 0x46ae67ae

    .line 9
    .line 10
    .line 11
    move-object/from16 v3, p2

    .line 12
    .line 13
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v11

    .line 17
    and-int/lit8 v2, v14, 0x6

    .line 18
    .line 19
    if-nez v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v2, 0x2

    .line 30
    :goto_0
    or-int/2addr v2, v14

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v2, v14

    .line 33
    :goto_1
    and-int/lit8 v3, v14, 0x30

    .line 34
    .line 35
    if-nez v3, :cond_3

    .line 36
    .line 37
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    const/16 v3, 0x20

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v3, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v2, v3

    .line 49
    :cond_3
    and-int/lit8 v3, v2, 0x13

    .line 50
    .line 51
    const/16 v4, 0x12

    .line 52
    .line 53
    if-ne v3, v4, :cond_5

    .line 54
    .line 55
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-nez v3, :cond_4

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_4
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 63
    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_5
    :goto_3
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 67
    .line 68
    sget v4, Lwa/P;->c:F

    .line 69
    .line 70
    invoke-static {v3, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 71
    .line 72
    .line 73
    move-result-object v13

    .line 74
    sget-object v3, Lw0/C;->a:LS/T0;

    .line 75
    .line 76
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 77
    .line 78
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, Lbc/a;

    .line 83
    .line 84
    iget-wide v3, v3, Lbc/a;->x:J

    .line 85
    .line 86
    const-wide/16 v7, 0x0

    .line 87
    .line 88
    const-wide/16 v9, 0x0

    .line 89
    .line 90
    const-wide/16 v5, 0x0

    .line 91
    .line 92
    const/16 v12, 0xe

    .line 93
    .line 94
    invoke-static/range {v3 .. v12}, Lw0/C;->a(JJJJLz0/n;I)Lw0/B;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 99
    .line 100
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    check-cast v3, Lbc/f;

    .line 105
    .line 106
    iget-object v4, v3, Lbc/f;->i:La0/g;

    .line 107
    .line 108
    sget v3, Lwa/P;->b:F

    .line 109
    .line 110
    const/16 v6, 0xa

    .line 111
    .line 112
    const/4 v7, 0x0

    .line 113
    invoke-static {v3, v7, v3, v7, v6}, LS/O0;->b(FFFFI)LS/T0;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    new-instance v3, Lcom/apple/android/music/replayinapp/e$a;

    .line 118
    .line 119
    invoke-direct {v3, v0}, Lcom/apple/android/music/replayinapp/e$a;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 120
    .line 121
    .line 122
    const v6, -0x46588642

    .line 123
    .line 124
    .line 125
    const/4 v7, 0x1

    .line 126
    invoke-static {v6, v7, v3, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 127
    .line 128
    .line 129
    move-result-object v10

    .line 130
    shr-int/2addr v2, v15

    .line 131
    and-int/lit8 v2, v2, 0xe

    .line 132
    .line 133
    const v3, 0x30c00030

    .line 134
    .line 135
    .line 136
    or-int v12, v2, v3

    .line 137
    .line 138
    const/4 v7, 0x0

    .line 139
    const/4 v9, 0x0

    .line 140
    const/4 v3, 0x0

    .line 141
    const/4 v6, 0x0

    .line 142
    move-object v2, v13

    .line 143
    const/16 v13, 0x164

    .line 144
    .line 145
    invoke-static/range {v1 .. v13}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 146
    .line 147
    .line 148
    :goto_4
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    if-eqz v2, :cond_6

    .line 153
    .line 154
    new-instance v3, Lla/r;

    .line 155
    .line 156
    invoke-direct {v3, v14, v15, v0, v1}, Lla/r;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 160
    .line 161
    :cond_6
    return-void
.end method
