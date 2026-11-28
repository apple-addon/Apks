.class public final LSb/S4;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;ZZZZLoi/a;LH0/h;LH0/h;Lz0/n;II)V
    .locals 47

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v4, p3

    .line 4
    .line 5
    move-object/from16 v5, p7

    .line 6
    .line 7
    move/from16 v7, p11

    .line 8
    .line 9
    move/from16 v8, p12

    .line 10
    .line 11
    const/16 v1, 0x100

    .line 12
    .line 13
    const/16 v10, 0x30

    .line 14
    .line 15
    const/4 v6, 0x4

    .line 16
    const-string v11, "title"

    .line 17
    .line 18
    invoke-static {v0, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v11, -0x686faa05

    .line 22
    .line 23
    .line 24
    move-object/from16 v12, p10

    .line 25
    .line 26
    invoke-interface {v12, v11}, Lz0/n;->i(I)Lz0/q;

    .line 27
    .line 28
    .line 29
    move-result-object v11

    .line 30
    const/4 v12, 0x1

    .line 31
    and-int/lit8 v13, v8, 0x1

    .line 32
    .line 33
    if-eqz v13, :cond_0

    .line 34
    .line 35
    or-int/lit8 v15, v7, 0x6

    .line 36
    .line 37
    move/from16 v16, v15

    .line 38
    .line 39
    move-object/from16 v15, p0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    and-int/lit8 v15, v7, 0x6

    .line 43
    .line 44
    if-nez v15, :cond_2

    .line 45
    .line 46
    move-object/from16 v15, p0

    .line 47
    .line 48
    invoke-virtual {v11, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v16

    .line 52
    if-eqz v16, :cond_1

    .line 53
    .line 54
    move/from16 v16, v6

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const/16 v16, 0x2

    .line 58
    .line 59
    :goto_0
    or-int v16, v7, v16

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    move-object/from16 v15, p0

    .line 63
    .line 64
    move/from16 v16, v7

    .line 65
    .line 66
    :goto_1
    and-int/lit8 v17, v7, 0x30

    .line 67
    .line 68
    if-nez v17, :cond_4

    .line 69
    .line 70
    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v17

    .line 74
    if-eqz v17, :cond_3

    .line 75
    .line 76
    const/16 v17, 0x20

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    const/16 v17, 0x10

    .line 80
    .line 81
    :goto_2
    or-int v16, v16, v17

    .line 82
    .line 83
    :cond_4
    move/from16 v2, v16

    .line 84
    .line 85
    const/16 v17, 0x10

    .line 86
    .line 87
    and-int/2addr v6, v8

    .line 88
    if-eqz v6, :cond_5

    .line 89
    .line 90
    or-int/lit16 v2, v2, 0x180

    .line 91
    .line 92
    move-object/from16 v3, p2

    .line 93
    .line 94
    const/16 v16, 0x20

    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_5
    const/16 v16, 0x20

    .line 98
    .line 99
    and-int/lit16 v3, v7, 0x180

    .line 100
    .line 101
    if-nez v3, :cond_7

    .line 102
    .line 103
    move-object/from16 v3, p2

    .line 104
    .line 105
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v18

    .line 109
    if-eqz v18, :cond_6

    .line 110
    .line 111
    move/from16 v18, v1

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_6
    const/16 v18, 0x80

    .line 115
    .line 116
    :goto_3
    or-int v2, v2, v18

    .line 117
    .line 118
    goto :goto_4

    .line 119
    :cond_7
    move-object/from16 v3, p2

    .line 120
    .line 121
    :goto_4
    and-int/lit16 v12, v7, 0xc00

    .line 122
    .line 123
    if-nez v12, :cond_9

    .line 124
    .line 125
    invoke-virtual {v11, v4}, Lz0/q;->c(Z)Z

    .line 126
    .line 127
    .line 128
    move-result v12

    .line 129
    if-eqz v12, :cond_8

    .line 130
    .line 131
    const/16 v12, 0x800

    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_8
    const/16 v12, 0x400

    .line 135
    .line 136
    :goto_5
    or-int/2addr v2, v12

    .line 137
    :cond_9
    and-int/lit8 v12, v8, 0x20

    .line 138
    .line 139
    const/high16 v16, 0x30000

    .line 140
    .line 141
    if-eqz v12, :cond_a

    .line 142
    .line 143
    or-int v2, v2, v16

    .line 144
    .line 145
    move/from16 v10, p5

    .line 146
    .line 147
    goto :goto_7

    .line 148
    :cond_a
    and-int v16, v7, v16

    .line 149
    .line 150
    move/from16 v10, p5

    .line 151
    .line 152
    if-nez v16, :cond_c

    .line 153
    .line 154
    invoke-virtual {v11, v10}, Lz0/q;->c(Z)Z

    .line 155
    .line 156
    .line 157
    move-result v18

    .line 158
    if-eqz v18, :cond_b

    .line 159
    .line 160
    const/high16 v18, 0x20000

    .line 161
    .line 162
    goto :goto_6

    .line 163
    :cond_b
    const/high16 v18, 0x10000

    .line 164
    .line 165
    :goto_6
    or-int v2, v2, v18

    .line 166
    .line 167
    :cond_c
    :goto_7
    const/high16 v18, 0xc00000

    .line 168
    .line 169
    and-int v18, v7, v18

    .line 170
    .line 171
    if-nez v18, :cond_e

    .line 172
    .line 173
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v18

    .line 177
    if-eqz v18, :cond_d

    .line 178
    .line 179
    const/high16 v18, 0x800000

    .line 180
    .line 181
    goto :goto_8

    .line 182
    :cond_d
    const/high16 v18, 0x400000

    .line 183
    .line 184
    :goto_8
    or-int v2, v2, v18

    .line 185
    .line 186
    :cond_e
    and-int/2addr v1, v8

    .line 187
    const/high16 v18, 0x6000000

    .line 188
    .line 189
    if-eqz v1, :cond_f

    .line 190
    .line 191
    or-int v2, v2, v18

    .line 192
    .line 193
    move-object/from16 v14, p8

    .line 194
    .line 195
    goto :goto_a

    .line 196
    :cond_f
    and-int v18, v7, v18

    .line 197
    .line 198
    move-object/from16 v14, p8

    .line 199
    .line 200
    if-nez v18, :cond_11

    .line 201
    .line 202
    invoke-virtual {v11, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v19

    .line 206
    if-eqz v19, :cond_10

    .line 207
    .line 208
    const/high16 v19, 0x4000000

    .line 209
    .line 210
    goto :goto_9

    .line 211
    :cond_10
    const/high16 v19, 0x2000000

    .line 212
    .line 213
    :goto_9
    or-int v2, v2, v19

    .line 214
    .line 215
    :cond_11
    :goto_a
    and-int/lit16 v9, v8, 0x200

    .line 216
    .line 217
    const/high16 v20, 0x30000000

    .line 218
    .line 219
    if-eqz v9, :cond_13

    .line 220
    .line 221
    or-int v2, v2, v20

    .line 222
    .line 223
    move-object/from16 v0, p9

    .line 224
    .line 225
    :cond_12
    :goto_b
    move/from16 v37, v2

    .line 226
    .line 227
    goto :goto_d

    .line 228
    :cond_13
    and-int v20, v7, v20

    .line 229
    .line 230
    move-object/from16 v0, p9

    .line 231
    .line 232
    if-nez v20, :cond_12

    .line 233
    .line 234
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v20

    .line 238
    if-eqz v20, :cond_14

    .line 239
    .line 240
    const/high16 v20, 0x20000000

    .line 241
    .line 242
    goto :goto_c

    .line 243
    :cond_14
    const/high16 v20, 0x10000000

    .line 244
    .line 245
    :goto_c
    or-int v2, v2, v20

    .line 246
    .line 247
    goto :goto_b

    .line 248
    :goto_d
    const v2, 0x12410493    # 6.09057E-28f

    .line 249
    .line 250
    .line 251
    and-int v2, v37, v2

    .line 252
    .line 253
    const v0, 0x12410492

    .line 254
    .line 255
    .line 256
    if-ne v2, v0, :cond_15

    .line 257
    .line 258
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-nez v0, :cond_16

    .line 263
    .line 264
    :cond_15
    move v0, v1

    .line 265
    goto :goto_e

    .line 266
    :cond_16
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 267
    .line 268
    .line 269
    move/from16 v5, p4

    .line 270
    .line 271
    move/from16 v7, p6

    .line 272
    .line 273
    move v6, v10

    .line 274
    move-object v0, v11

    .line 275
    move-object v9, v14

    .line 276
    move-object v1, v15

    .line 277
    move-object/from16 v10, p9

    .line 278
    .line 279
    goto/16 :goto_1d

    .line 280
    .line 281
    :goto_e
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 282
    .line 283
    if-eqz v13, :cond_17

    .line 284
    .line 285
    move-object v13, v1

    .line 286
    goto :goto_f

    .line 287
    :cond_17
    move-object v13, v15

    .line 288
    :goto_f
    const/4 v2, 0x0

    .line 289
    if-eqz v6, :cond_18

    .line 290
    .line 291
    move-object/from16 v25, v2

    .line 292
    .line 293
    goto :goto_10

    .line 294
    :cond_18
    move-object/from16 v25, v3

    .line 295
    .line 296
    :goto_10
    and-int/lit8 v3, v8, 0x10

    .line 297
    .line 298
    const/4 v15, 0x0

    .line 299
    if-eqz v3, :cond_19

    .line 300
    .line 301
    move/from16 v38, v15

    .line 302
    .line 303
    goto :goto_11

    .line 304
    :cond_19
    move/from16 v38, p4

    .line 305
    .line 306
    :goto_11
    if-eqz v12, :cond_1a

    .line 307
    .line 308
    move/from16 v39, v15

    .line 309
    .line 310
    goto :goto_12

    .line 311
    :cond_1a
    move/from16 v39, v10

    .line 312
    .line 313
    :goto_12
    and-int/lit8 v3, v8, 0x40

    .line 314
    .line 315
    if-eqz v3, :cond_1b

    .line 316
    .line 317
    move/from16 v40, v15

    .line 318
    .line 319
    goto :goto_13

    .line 320
    :cond_1b
    move/from16 v40, p6

    .line 321
    .line 322
    :goto_13
    if-eqz v0, :cond_1c

    .line 323
    .line 324
    move-object v0, v2

    .line 325
    goto :goto_14

    .line 326
    :cond_1c
    move-object v0, v14

    .line 327
    :goto_14
    if-eqz v9, :cond_1d

    .line 328
    .line 329
    move-object v9, v2

    .line 330
    goto :goto_15

    .line 331
    :cond_1d
    move-object/from16 v9, p9

    .line 332
    .line 333
    :goto_15
    const v3, 0x7f070585

    .line 334
    .line 335
    .line 336
    invoke-static {v11, v3}, LE1/M;->f(Lz0/n;I)F

    .line 337
    .line 338
    .line 339
    move-result v10

    .line 340
    const v3, 0x7f070586

    .line 341
    .line 342
    .line 343
    invoke-static {v11, v3}, LE1/M;->f(Lz0/n;I)F

    .line 344
    .line 345
    .line 346
    move-result v12

    .line 347
    const/high16 v14, 0x3f800000    # 1.0f

    .line 348
    .line 349
    invoke-static {v13, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    const/4 v6, 0x3

    .line 354
    invoke-static {v3, v2, v6}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    const v3, 0x7f070543

    .line 359
    .line 360
    .line 361
    invoke-static {v11, v3}, LE1/M;->f(Lz0/n;I)F

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    const/4 v6, 0x0

    .line 366
    const/4 v14, 0x2

    .line 367
    invoke-static {v2, v3, v6, v14}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    if-eqz v4, :cond_1e

    .line 372
    .line 373
    const/high16 v3, 0x3f800000    # 1.0f

    .line 374
    .line 375
    goto :goto_16

    .line 376
    :cond_1e
    const v3, 0x3ec28f5c    # 0.38f

    .line 377
    .line 378
    .line 379
    :goto_16
    invoke-static {v2, v3}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 380
    .line 381
    .line 382
    move-result-object v14

    .line 383
    if-nez v5, :cond_1f

    .line 384
    .line 385
    move-object v3, v1

    .line 386
    goto :goto_17

    .line 387
    :cond_1f
    const/4 v3, 0x0

    .line 388
    const/4 v4, 0x0

    .line 389
    const/16 v6, 0xe

    .line 390
    .line 391
    move/from16 v2, p3

    .line 392
    .line 393
    invoke-static/range {v1 .. v6}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    :goto_17
    invoke-interface {v14, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    invoke-static {v2, v10, v12}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    sget-object v3, LO0/c$a;->k:LO0/e$b;

    .line 406
    .line 407
    sget-object v4, LS/e;->a:LS/e$k;

    .line 408
    .line 409
    const/16 v5, 0x30

    .line 410
    .line 411
    invoke-static {v4, v3, v11, v5}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 412
    .line 413
    .line 414
    move-result-object v3

    .line 415
    iget-wide v4, v11, Lz0/q;->T:J

    .line 416
    .line 417
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 418
    .line 419
    .line 420
    move-result v4

    .line 421
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 422
    .line 423
    .line 424
    move-result-object v5

    .line 425
    invoke-static {v2, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 430
    .line 431
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 432
    .line 433
    .line 434
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 435
    .line 436
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 437
    .line 438
    .line 439
    iget-boolean v10, v11, Lz0/q;->S:Z

    .line 440
    .line 441
    if-eqz v10, :cond_20

    .line 442
    .line 443
    invoke-virtual {v11, v6}, Lz0/q;->H(Loi/a;)V

    .line 444
    .line 445
    .line 446
    goto :goto_18

    .line 447
    :cond_20
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 448
    .line 449
    .line 450
    :goto_18
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 451
    .line 452
    invoke-static {v3, v10, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 453
    .line 454
    .line 455
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 456
    .line 457
    invoke-static {v5, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 458
    .line 459
    .line 460
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 461
    .line 462
    .line 463
    move-result-object v4

    .line 464
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 465
    .line 466
    invoke-static {v11, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 467
    .line 468
    .line 469
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 470
    .line 471
    invoke-static {v11, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 472
    .line 473
    .line 474
    sget-object v12, Lo1/g$a;->d:Lo1/g$a$d;

    .line 475
    .line 476
    invoke-static {v2, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 477
    .line 478
    .line 479
    const v2, -0x534844d2

    .line 480
    .line 481
    .line 482
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 483
    .line 484
    .line 485
    if-eqz v0, :cond_21

    .line 486
    .line 487
    shr-int/lit8 v2, v37, 0x18

    .line 488
    .line 489
    and-int/lit8 v2, v2, 0xe

    .line 490
    .line 491
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 492
    .line 493
    .line 494
    move-result-object v2

    .line 495
    invoke-virtual {v0, v11, v2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    const v2, 0x7f0700e6

    .line 499
    .line 500
    .line 501
    invoke-static {v11, v2}, LE1/M;->f(Lz0/n;I)F

    .line 502
    .line 503
    .line 504
    move-result v2

    .line 505
    invoke-static {v1, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 506
    .line 507
    .line 508
    move-result-object v2

    .line 509
    invoke-static {v2, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 510
    .line 511
    .line 512
    :cond_21
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 513
    .line 514
    .line 515
    const/high16 v2, 0x3f800000    # 1.0f

    .line 516
    .line 517
    float-to-double v7, v2

    .line 518
    const-wide/16 v16, 0x0

    .line 519
    .line 520
    cmpl-double v7, v7, v16

    .line 521
    .line 522
    if-lez v7, :cond_22

    .line 523
    .line 524
    goto :goto_19

    .line 525
    :cond_22
    const-string v7, "invalid weight; must be greater than zero"

    .line 526
    .line 527
    invoke-static {v7}, LT/a;->a(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    :goto_19
    new-instance v7, LS/x0;

    .line 531
    .line 532
    const/4 v8, 0x1

    .line 533
    invoke-direct {v7, v2, v8}, LS/x0;-><init>(FZ)V

    .line 534
    .line 535
    .line 536
    new-instance v2, LS/r1;

    .line 537
    .line 538
    invoke-direct {v2}, LS/r1;-><init>()V

    .line 539
    .line 540
    .line 541
    invoke-interface {v7, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 542
    .line 543
    .line 544
    move-result-object v2

    .line 545
    sget-object v7, LS/e;->c:LS/e$l;

    .line 546
    .line 547
    sget-object v14, LO0/c$a;->m:LO0/e$a;

    .line 548
    .line 549
    invoke-static {v7, v14, v11, v15}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 550
    .line 551
    .line 552
    move-result-object v7

    .line 553
    move-object/from16 p0, v9

    .line 554
    .line 555
    iget-wide v8, v11, Lz0/q;->T:J

    .line 556
    .line 557
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 558
    .line 559
    .line 560
    move-result v8

    .line 561
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 562
    .line 563
    .line 564
    move-result-object v9

    .line 565
    invoke-static {v2, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 566
    .line 567
    .line 568
    move-result-object v2

    .line 569
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 570
    .line 571
    .line 572
    iget-boolean v14, v11, Lz0/q;->S:Z

    .line 573
    .line 574
    if-eqz v14, :cond_23

    .line 575
    .line 576
    invoke-virtual {v11, v6}, Lz0/q;->H(Loi/a;)V

    .line 577
    .line 578
    .line 579
    goto :goto_1a

    .line 580
    :cond_23
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 581
    .line 582
    .line 583
    :goto_1a
    invoke-static {v7, v10, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 584
    .line 585
    .line 586
    invoke-static {v9, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 587
    .line 588
    .line 589
    invoke-static {v8, v11, v5, v11, v4}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 590
    .line 591
    .line 592
    invoke-static {v2, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 593
    .line 594
    .line 595
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 596
    .line 597
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 598
    .line 599
    .line 600
    move-result-object v3

    .line 601
    check-cast v3, Lbc/g;

    .line 602
    .line 603
    iget-object v3, v3, Lbc/g;->l:Lg8/a;

    .line 604
    .line 605
    invoke-virtual {v3, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 606
    .line 607
    .line 608
    move-result-object v20

    .line 609
    const-string v3, "basic_preference"

    .line 610
    .line 611
    invoke-static {v1, v3, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 612
    .line 613
    .line 614
    move-result-object v3

    .line 615
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 616
    .line 617
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v5

    .line 621
    check-cast v5, Lbc/a;

    .line 622
    .line 623
    iget-wide v5, v5, Lbc/a;->z:J

    .line 624
    .line 625
    const/16 v19, 0x3

    .line 626
    .line 627
    shr-int/lit8 v7, v37, 0x3

    .line 628
    .line 629
    and-int/lit8 v22, v7, 0xe

    .line 630
    .line 631
    const/16 v18, 0x0

    .line 632
    .line 633
    const/16 v19, 0x0

    .line 634
    .line 635
    move-object v8, v1

    .line 636
    move-object v7, v2

    .line 637
    move-object v1, v3

    .line 638
    move-wide v2, v5

    .line 639
    move-object v6, v4

    .line 640
    const-wide/16 v4, 0x0

    .line 641
    .line 642
    move-object v9, v6

    .line 643
    const/4 v6, 0x0

    .line 644
    move-object v10, v7

    .line 645
    const/4 v7, 0x0

    .line 646
    move-object v12, v8

    .line 647
    const/4 v8, 0x0

    .line 648
    move-object/from16 v16, v9

    .line 649
    .line 650
    move-object v14, v10

    .line 651
    const-wide/16 v9, 0x0

    .line 652
    .line 653
    move-object/from16 v21, v11

    .line 654
    .line 655
    const/4 v11, 0x0

    .line 656
    move-object/from16 v17, v12

    .line 657
    .line 658
    const/4 v12, 0x0

    .line 659
    move-object/from16 v23, v13

    .line 660
    .line 661
    move-object/from16 v24, v14

    .line 662
    .line 663
    const-wide/16 v13, 0x0

    .line 664
    .line 665
    move/from16 v26, v15

    .line 666
    .line 667
    const/4 v15, 0x0

    .line 668
    move-object/from16 v27, v16

    .line 669
    .line 670
    const/16 v16, 0x0

    .line 671
    .line 672
    move-object/from16 v28, v17

    .line 673
    .line 674
    const/16 v17, 0x0

    .line 675
    .line 676
    move-object/from16 v29, v23

    .line 677
    .line 678
    const/16 v23, 0x0

    .line 679
    .line 680
    move-object/from16 v30, v24

    .line 681
    .line 682
    const v24, 0x1fff8

    .line 683
    .line 684
    .line 685
    move-object/from16 v44, p0

    .line 686
    .line 687
    move-object/from16 v43, v0

    .line 688
    .line 689
    move-object/from16 v46, v27

    .line 690
    .line 691
    move-object/from16 v41, v28

    .line 692
    .line 693
    move-object/from16 v42, v29

    .line 694
    .line 695
    move-object/from16 v45, v30

    .line 696
    .line 697
    move-object/from16 v0, p1

    .line 698
    .line 699
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 700
    .line 701
    .line 702
    move-object/from16 v0, v21

    .line 703
    .line 704
    const v1, -0x43774a20

    .line 705
    .line 706
    .line 707
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 708
    .line 709
    .line 710
    if-nez v25, :cond_24

    .line 711
    .line 712
    move-object/from16 v3, v25

    .line 713
    .line 714
    move-object/from16 v6, v46

    .line 715
    .line 716
    :goto_1b
    const/4 v1, 0x0

    .line 717
    goto :goto_1c

    .line 718
    :cond_24
    const v1, 0x7f0705a8

    .line 719
    .line 720
    .line 721
    invoke-static {v0, v1}, LE1/M;->f(Lz0/n;I)F

    .line 722
    .line 723
    .line 724
    move-result v1

    .line 725
    move-object/from16 v8, v41

    .line 726
    .line 727
    invoke-static {v8, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 728
    .line 729
    .line 730
    move-result-object v1

    .line 731
    invoke-static {v1, v0}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 732
    .line 733
    .line 734
    const-string v1, "preference_summary"

    .line 735
    .line 736
    invoke-static {v8, v1, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 737
    .line 738
    .line 739
    move-result-object v13

    .line 740
    move-object/from16 v7, v45

    .line 741
    .line 742
    invoke-virtual {v0, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v1

    .line 746
    check-cast v1, Lbc/g;

    .line 747
    .line 748
    iget-object v1, v1, Lbc/g;->w:Lg8/a;

    .line 749
    .line 750
    invoke-virtual {v1, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 751
    .line 752
    .line 753
    move-result-object v32

    .line 754
    move-object/from16 v6, v46

    .line 755
    .line 756
    invoke-virtual {v0, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 757
    .line 758
    .line 759
    move-result-object v1

    .line 760
    check-cast v1, Lbc/a;

    .line 761
    .line 762
    iget-wide v14, v1, Lbc/a;->A:J

    .line 763
    .line 764
    const/16 v31, 0x0

    .line 765
    .line 766
    const/16 v34, 0x0

    .line 767
    .line 768
    const-wide/16 v16, 0x0

    .line 769
    .line 770
    const/16 v18, 0x0

    .line 771
    .line 772
    const/16 v19, 0x0

    .line 773
    .line 774
    const/16 v20, 0x0

    .line 775
    .line 776
    const-wide/16 v21, 0x0

    .line 777
    .line 778
    const/16 v23, 0x0

    .line 779
    .line 780
    const/16 v24, 0x0

    .line 781
    .line 782
    move-object/from16 v12, v25

    .line 783
    .line 784
    const-wide/16 v25, 0x0

    .line 785
    .line 786
    const/16 v27, 0x0

    .line 787
    .line 788
    const/16 v28, 0x0

    .line 789
    .line 790
    const/16 v29, 0x0

    .line 791
    .line 792
    const/16 v30, 0x0

    .line 793
    .line 794
    const/16 v35, 0x0

    .line 795
    .line 796
    const v36, 0x1fff8

    .line 797
    .line 798
    .line 799
    move-object/from16 v33, v0

    .line 800
    .line 801
    invoke-static/range {v12 .. v36}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 802
    .line 803
    .line 804
    move-object v3, v12

    .line 805
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 806
    .line 807
    goto :goto_1b

    .line 808
    :goto_1c
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 809
    .line 810
    .line 811
    const/4 v8, 0x1

    .line 812
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 813
    .line 814
    .line 815
    const v2, -0x5347baf8

    .line 816
    .line 817
    .line 818
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 819
    .line 820
    .line 821
    if-eqz v39, :cond_25

    .line 822
    .line 823
    const v2, 0x7f0804de

    .line 824
    .line 825
    .line 826
    const/16 v4, 0x36

    .line 827
    .line 828
    invoke-static {v2, v0, v4}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 829
    .line 830
    .line 831
    move-result-object v12

    .line 832
    invoke-virtual {v0, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 833
    .line 834
    .line 835
    move-result-object v2

    .line 836
    check-cast v2, Lbc/a;

    .line 837
    .line 838
    iget-wide v4, v2, Lbc/a;->J:J

    .line 839
    .line 840
    const/4 v13, 0x0

    .line 841
    const/4 v14, 0x0

    .line 842
    const/16 v18, 0x30

    .line 843
    .line 844
    const/16 v19, 0x4

    .line 845
    .line 846
    move-object/from16 v17, v0

    .line 847
    .line 848
    move-wide v15, v4

    .line 849
    invoke-static/range {v12 .. v19}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 850
    .line 851
    .line 852
    :cond_25
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 853
    .line 854
    .line 855
    const v2, -0x5347830e

    .line 856
    .line 857
    .line 858
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 859
    .line 860
    .line 861
    move-object/from16 v2, v44

    .line 862
    .line 863
    if-eqz v2, :cond_26

    .line 864
    .line 865
    shr-int/lit8 v4, v37, 0x1b

    .line 866
    .line 867
    and-int/lit8 v4, v4, 0xe

    .line 868
    .line 869
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 870
    .line 871
    .line 872
    move-result-object v4

    .line 873
    invoke-virtual {v2, v0, v4}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 874
    .line 875
    .line 876
    :cond_26
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 877
    .line 878
    .line 879
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 880
    .line 881
    .line 882
    move-object v10, v2

    .line 883
    move/from16 v5, v38

    .line 884
    .line 885
    move/from16 v6, v39

    .line 886
    .line 887
    move/from16 v7, v40

    .line 888
    .line 889
    move-object/from16 v1, v42

    .line 890
    .line 891
    move-object/from16 v9, v43

    .line 892
    .line 893
    :goto_1d
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 894
    .line 895
    .line 896
    move-result-object v13

    .line 897
    if-eqz v13, :cond_27

    .line 898
    .line 899
    new-instance v0, LSb/R4;

    .line 900
    .line 901
    move-object/from16 v2, p1

    .line 902
    .line 903
    move/from16 v4, p3

    .line 904
    .line 905
    move-object/from16 v8, p7

    .line 906
    .line 907
    move/from16 v11, p11

    .line 908
    .line 909
    move/from16 v12, p12

    .line 910
    .line 911
    invoke-direct/range {v0 .. v12}, LSb/R4;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;ZZZZLoi/a;LH0/h;LH0/h;II)V

    .line 912
    .line 913
    .line 914
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 915
    .line 916
    :cond_27
    return-void
.end method
