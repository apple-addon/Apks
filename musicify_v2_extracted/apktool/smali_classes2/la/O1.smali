.class public final Lla/O1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;IZZILz0/n;II)V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move/from16 v3, p13

    .line 8
    .line 9
    const v4, -0x5434f715

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p11

    .line 13
    .line 14
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    const/4 v6, 0x2

    .line 23
    const/4 v7, 0x4

    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    move v5, v7

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v5, v6

    .line 29
    :goto_0
    or-int v5, p12, v5

    .line 30
    .line 31
    invoke-virtual {v4, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v8

    .line 35
    const/16 v9, 0x10

    .line 36
    .line 37
    const/16 v10, 0x20

    .line 38
    .line 39
    if-eqz v8, :cond_1

    .line 40
    .line 41
    move v8, v10

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v8, v9

    .line 44
    :goto_1
    or-int/2addr v5, v8

    .line 45
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    if-eqz v8, :cond_2

    .line 50
    .line 51
    const/16 v8, 0x100

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v8, 0x80

    .line 55
    .line 56
    :goto_2
    or-int/2addr v5, v8

    .line 57
    move-object/from16 v8, p3

    .line 58
    .line 59
    invoke-virtual {v4, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v11

    .line 63
    if-eqz v11, :cond_3

    .line 64
    .line 65
    const/16 v11, 0x800

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    const/16 v11, 0x400

    .line 69
    .line 70
    :goto_3
    or-int/2addr v5, v11

    .line 71
    or-int/lit16 v5, v5, 0x6000

    .line 72
    .line 73
    move-object/from16 v12, p4

    .line 74
    .line 75
    invoke-virtual {v4, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v11

    .line 79
    if-eqz v11, :cond_4

    .line 80
    .line 81
    const/high16 v11, 0x20000

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    const/high16 v11, 0x10000

    .line 85
    .line 86
    :goto_4
    or-int/2addr v5, v11

    .line 87
    and-int/lit8 v11, v3, 0x40

    .line 88
    .line 89
    if-eqz v11, :cond_5

    .line 90
    .line 91
    const/high16 v13, 0x180000

    .line 92
    .line 93
    or-int/2addr v5, v13

    .line 94
    move/from16 v13, p5

    .line 95
    .line 96
    goto :goto_6

    .line 97
    :cond_5
    move/from16 v13, p5

    .line 98
    .line 99
    invoke-virtual {v4, v13}, Lz0/q;->d(F)Z

    .line 100
    .line 101
    .line 102
    move-result v14

    .line 103
    if-eqz v14, :cond_6

    .line 104
    .line 105
    const/high16 v14, 0x100000

    .line 106
    .line 107
    goto :goto_5

    .line 108
    :cond_6
    const/high16 v14, 0x80000

    .line 109
    .line 110
    :goto_5
    or-int/2addr v5, v14

    .line 111
    :goto_6
    and-int/lit16 v14, v3, 0x100

    .line 112
    .line 113
    if-eqz v14, :cond_7

    .line 114
    .line 115
    const/high16 v15, 0x6000000

    .line 116
    .line 117
    or-int/2addr v5, v15

    .line 118
    move/from16 v15, p7

    .line 119
    .line 120
    :goto_7
    move/from16 p11, v5

    .line 121
    .line 122
    move/from16 v5, p8

    .line 123
    .line 124
    goto :goto_9

    .line 125
    :cond_7
    move/from16 v15, p7

    .line 126
    .line 127
    invoke-virtual {v4, v15}, Lz0/q;->e(I)Z

    .line 128
    .line 129
    .line 130
    move-result v16

    .line 131
    if-eqz v16, :cond_8

    .line 132
    .line 133
    const/high16 v16, 0x4000000

    .line 134
    .line 135
    goto :goto_8

    .line 136
    :cond_8
    const/high16 v16, 0x2000000

    .line 137
    .line 138
    :goto_8
    or-int v5, v5, v16

    .line 139
    .line 140
    goto :goto_7

    .line 141
    :goto_9
    invoke-virtual {v4, v5}, Lz0/q;->c(Z)Z

    .line 142
    .line 143
    .line 144
    move-result v16

    .line 145
    if-eqz v16, :cond_9

    .line 146
    .line 147
    const/high16 v16, 0x20000000

    .line 148
    .line 149
    goto :goto_a

    .line 150
    :cond_9
    const/high16 v16, 0x10000000

    .line 151
    .line 152
    :goto_a
    or-int v21, p11, v16

    .line 153
    .line 154
    move/from16 v5, p9

    .line 155
    .line 156
    invoke-virtual {v4, v5}, Lz0/q;->c(Z)Z

    .line 157
    .line 158
    .line 159
    move-result v16

    .line 160
    if-eqz v16, :cond_a

    .line 161
    .line 162
    move v6, v7

    .line 163
    :cond_a
    move/from16 v15, p10

    .line 164
    .line 165
    invoke-virtual {v4, v15}, Lz0/q;->e(I)Z

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    if-eqz v7, :cond_b

    .line 170
    .line 171
    move v9, v10

    .line 172
    :cond_b
    or-int v22, v6, v9

    .line 173
    .line 174
    const v6, 0x12492493

    .line 175
    .line 176
    .line 177
    and-int v6, v21, v6

    .line 178
    .line 179
    const v7, 0x12492492

    .line 180
    .line 181
    .line 182
    if-ne v6, v7, :cond_d

    .line 183
    .line 184
    and-int/lit8 v6, v22, 0x13

    .line 185
    .line 186
    const/16 v7, 0x12

    .line 187
    .line 188
    if-ne v6, v7, :cond_d

    .line 189
    .line 190
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 191
    .line 192
    .line 193
    move-result v6

    .line 194
    if-nez v6, :cond_c

    .line 195
    .line 196
    goto :goto_b

    .line 197
    :cond_c
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 198
    .line 199
    .line 200
    move/from16 v8, p7

    .line 201
    .line 202
    move-object v5, v4

    .line 203
    move v6, v13

    .line 204
    goto/16 :goto_10

    .line 205
    .line 206
    :cond_d
    :goto_b
    if-eqz v11, :cond_e

    .line 207
    .line 208
    const v6, 0x3fe38e39

    .line 209
    .line 210
    .line 211
    goto :goto_c

    .line 212
    :cond_e
    move v6, v13

    .line 213
    :goto_c
    if-eqz v14, :cond_f

    .line 214
    .line 215
    const/16 v23, 0x1

    .line 216
    .line 217
    goto :goto_d

    .line 218
    :cond_f
    move/from16 v23, p7

    .line 219
    .line 220
    :goto_d
    sget-object v9, LS/e;->c:LS/e$l;

    .line 221
    .line 222
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    .line 223
    .line 224
    const/4 v11, 0x0

    .line 225
    invoke-static {v9, v10, v4, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 226
    .line 227
    .line 228
    move-result-object v9

    .line 229
    iget-wide v13, v4, Lz0/q;->T:J

    .line 230
    .line 231
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 232
    .line 233
    .line 234
    move-result v10

    .line 235
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 236
    .line 237
    .line 238
    move-result-object v13

    .line 239
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 240
    .line 241
    .line 242
    move-result-object v14

    .line 243
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 244
    .line 245
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 249
    .line 250
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 251
    .line 252
    .line 253
    iget-boolean v11, v4, Lz0/q;->S:Z

    .line 254
    .line 255
    if-eqz v11, :cond_10

    .line 256
    .line 257
    invoke-virtual {v4, v7}, Lz0/q;->H(Loi/a;)V

    .line 258
    .line 259
    .line 260
    goto :goto_e

    .line 261
    :cond_10
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 262
    .line 263
    .line 264
    :goto_e
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 265
    .line 266
    invoke-static {v9, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 267
    .line 268
    .line 269
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 270
    .line 271
    invoke-static {v13, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 272
    .line 273
    .line 274
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 275
    .line 276
    .line 277
    move-result-object v7

    .line 278
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 279
    .line 280
    invoke-static {v4, v7, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 281
    .line 282
    .line 283
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 284
    .line 285
    invoke-static {v4, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 286
    .line 287
    .line 288
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 289
    .line 290
    invoke-static {v14, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual/range {p6 .. p6}, Lj7/a;->a()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v11

    .line 297
    sget-object v7, LRb/n;->f:Lz0/E1;

    .line 298
    .line 299
    invoke-virtual {v4, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v7

    .line 303
    check-cast v7, Lbc/f;

    .line 304
    .line 305
    iget-object v9, v7, Lbc/f;->g:La0/g;

    .line 306
    .line 307
    shr-int/lit8 v7, v21, 0x6

    .line 308
    .line 309
    and-int/lit16 v10, v7, 0x3f0

    .line 310
    .line 311
    shr-int/lit8 v13, v21, 0x9

    .line 312
    .line 313
    and-int/lit16 v13, v13, 0x1c00

    .line 314
    .line 315
    or-int/2addr v10, v13

    .line 316
    shl-int/lit8 v13, v21, 0x6

    .line 317
    .line 318
    const/high16 v14, 0x1c00000

    .line 319
    .line 320
    and-int/2addr v13, v14

    .line 321
    or-int v18, v10, v13

    .line 322
    .line 323
    shr-int/lit8 v10, v22, 0x3

    .line 324
    .line 325
    and-int/lit8 v19, v10, 0xe

    .line 326
    .line 327
    const/4 v14, 0x0

    .line 328
    const/16 v16, 0x0

    .line 329
    .line 330
    const/4 v5, 0x0

    .line 331
    move v10, v7

    .line 332
    const/4 v7, 0x0

    .line 333
    move v13, v10

    .line 334
    const/4 v10, 0x0

    .line 335
    move/from16 v17, v13

    .line 336
    .line 337
    const/4 v13, 0x0

    .line 338
    const/16 v20, 0xb21

    .line 339
    .line 340
    move-object v0, v8

    .line 341
    move v8, v6

    .line 342
    move-object v6, v0

    .line 343
    move/from16 v24, v17

    .line 344
    .line 345
    const/4 v0, 0x0

    .line 346
    move-object/from16 v17, v4

    .line 347
    .line 348
    const/4 v4, 0x1

    .line 349
    invoke-static/range {v5 .. v20}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 350
    .line 351
    .line 352
    move/from16 v27, v8

    .line 353
    .line 354
    move-object/from16 v5, v17

    .line 355
    .line 356
    const v6, 0x35c80df9

    .line 357
    .line 358
    .line 359
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    .line 360
    .line 361
    .line 362
    if-eqz v2, :cond_11

    .line 363
    .line 364
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 365
    .line 366
    const v6, 0x7f0705d0

    .line 367
    .line 368
    .line 369
    invoke-static {v5, v6}, LE1/M;->f(Lz0/n;I)F

    .line 370
    .line 371
    .line 372
    move-result v9

    .line 373
    const/4 v10, 0x0

    .line 374
    const/4 v11, 0x0

    .line 375
    const/4 v8, 0x0

    .line 376
    const/16 v12, 0xd

    .line 377
    .line 378
    invoke-static/range {v7 .. v12}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    invoke-static {v5}, LRb/a;->f(Lz0/n;)J

    .line 383
    .line 384
    .line 385
    move-result-wide v7

    .line 386
    sget-object v9, LRb/n;->e:Lz0/E1;

    .line 387
    .line 388
    invoke-virtual {v5, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v9

    .line 392
    check-cast v9, Lbc/g;

    .line 393
    .line 394
    iget-object v9, v9, Lbc/g;->G:Lg8/a;

    .line 395
    .line 396
    invoke-virtual {v9, v5}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 397
    .line 398
    .line 399
    move-result-object v9

    .line 400
    invoke-static {v5}, LRb/a;->d(Lz0/n;)J

    .line 401
    .line 402
    .line 403
    move-result-wide v11

    .line 404
    move v13, v4

    .line 405
    move-object v4, v9

    .line 406
    invoke-static {v5}, LRb/a;->e(Lz0/n;)J

    .line 407
    .line 408
    .line 409
    move-result-wide v9

    .line 410
    and-int/lit8 v14, v21, 0x70

    .line 411
    .line 412
    shr-int/lit8 v15, v21, 0xf

    .line 413
    .line 414
    and-int/lit16 v15, v15, 0x1c00

    .line 415
    .line 416
    or-int/2addr v14, v15

    .line 417
    shl-int/lit8 v15, v22, 0x18

    .line 418
    .line 419
    const/high16 v16, 0xe000000

    .line 420
    .line 421
    and-int v15, v15, v16

    .line 422
    .line 423
    or-int/2addr v14, v15

    .line 424
    const/high16 v15, 0x70000000

    .line 425
    .line 426
    and-int v15, v21, v15

    .line 427
    .line 428
    or-int v17, v14, v15

    .line 429
    .line 430
    move-object v2, v6

    .line 431
    const/4 v6, 0x0

    .line 432
    const/4 v15, 0x0

    .line 433
    const/16 v18, 0x410

    .line 434
    .line 435
    move-object/from16 v3, p1

    .line 436
    .line 437
    move/from16 v14, p8

    .line 438
    .line 439
    move/from16 v13, p9

    .line 440
    .line 441
    move-object/from16 v16, v5

    .line 442
    .line 443
    move/from16 v5, v23

    .line 444
    .line 445
    invoke-static/range {v2 .. v18}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    .line 446
    .line 447
    .line 448
    move/from16 v29, v5

    .line 449
    .line 450
    move-object/from16 v5, v16

    .line 451
    .line 452
    goto :goto_f

    .line 453
    :cond_11
    move/from16 v29, v23

    .line 454
    .line 455
    :goto_f
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 456
    .line 457
    .line 458
    const v2, 0x35c856c5

    .line 459
    .line 460
    .line 461
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 462
    .line 463
    .line 464
    if-eqz p2, :cond_12

    .line 465
    .line 466
    const-wide/16 v2, 0x0

    .line 467
    .line 468
    const/4 v4, 0x1

    .line 469
    invoke-static {v2, v3, v5, v4}, LRb/a;->g(JLz0/n;I)J

    .line 470
    .line 471
    .line 472
    move-result-wide v2

    .line 473
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 474
    .line 475
    invoke-virtual {v5, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v6

    .line 479
    check-cast v6, Lbc/g;

    .line 480
    .line 481
    iget-object v6, v6, Lbc/g;->w:Lg8/a;

    .line 482
    .line 483
    invoke-virtual {v6, v5}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 484
    .line 485
    .line 486
    move-result-object v22

    .line 487
    and-int/lit8 v24, v24, 0xe

    .line 488
    .line 489
    const/16 v20, 0x0

    .line 490
    .line 491
    const/16 v21, 0x0

    .line 492
    .line 493
    move/from16 v28, v4

    .line 494
    .line 495
    move-object/from16 v23, v5

    .line 496
    .line 497
    move-wide v4, v2

    .line 498
    const/4 v3, 0x0

    .line 499
    const-wide/16 v6, 0x0

    .line 500
    .line 501
    const/4 v8, 0x0

    .line 502
    const/4 v9, 0x0

    .line 503
    const/4 v10, 0x0

    .line 504
    const-wide/16 v11, 0x0

    .line 505
    .line 506
    const/4 v13, 0x0

    .line 507
    const/4 v14, 0x0

    .line 508
    const-wide/16 v15, 0x0

    .line 509
    .line 510
    const/16 v17, 0x2

    .line 511
    .line 512
    const/16 v18, 0x0

    .line 513
    .line 514
    const/16 v19, 0x1

    .line 515
    .line 516
    const/16 v25, 0x6180

    .line 517
    .line 518
    const v26, 0x1affa

    .line 519
    .line 520
    .line 521
    move-object/from16 v2, p2

    .line 522
    .line 523
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 524
    .line 525
    .line 526
    move-object/from16 v5, v23

    .line 527
    .line 528
    :cond_12
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 529
    .line 530
    .line 531
    const/4 v4, 0x1

    .line 532
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 533
    .line 534
    .line 535
    move/from16 v6, v27

    .line 536
    .line 537
    move/from16 v8, v29

    .line 538
    .line 539
    :goto_10
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 540
    .line 541
    .line 542
    move-result-object v14

    .line 543
    if-eqz v14, :cond_13

    .line 544
    .line 545
    new-instance v0, Lla/N1;

    .line 546
    .line 547
    move-object/from16 v2, p1

    .line 548
    .line 549
    move-object/from16 v3, p2

    .line 550
    .line 551
    move-object/from16 v4, p3

    .line 552
    .line 553
    move-object/from16 v5, p4

    .line 554
    .line 555
    move-object/from16 v7, p6

    .line 556
    .line 557
    move/from16 v9, p8

    .line 558
    .line 559
    move/from16 v10, p9

    .line 560
    .line 561
    move/from16 v11, p10

    .line 562
    .line 563
    move/from16 v12, p12

    .line 564
    .line 565
    move/from16 v13, p13

    .line 566
    .line 567
    invoke-direct/range {v0 .. v13}, Lla/N1;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;IZZIII)V

    .line 568
    .line 569
    .line 570
    iput-object v0, v14, Lz0/S0;->d:Loi/p;

    .line 571
    .line 572
    :cond_13
    return-void
.end method
