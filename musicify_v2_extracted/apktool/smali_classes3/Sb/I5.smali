.class public final LSb/I5;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;FJJFFLSb/A5;LH0/h;LH0/h;LH0/h;Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-wide/from16 v3, p2

    .line 6
    .line 7
    move/from16 v7, p6

    .line 8
    .line 9
    move-object/from16 v9, p8

    .line 10
    .line 11
    move-object/from16 v10, p9

    .line 12
    .line 13
    move-object/from16 v11, p10

    .line 14
    .line 15
    move-object/from16 v12, p11

    .line 16
    .line 17
    move/from16 v13, p13

    .line 18
    .line 19
    const v5, -0x1bdc6b62

    .line 20
    .line 21
    .line 22
    move-object/from16 v6, p12

    .line 23
    .line 24
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    and-int/lit8 v6, v13, 0x6

    .line 29
    .line 30
    if-nez v6, :cond_1

    .line 31
    .line 32
    invoke-virtual {v5, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-eqz v6, :cond_0

    .line 37
    .line 38
    const/4 v6, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v6, 0x2

    .line 41
    :goto_0
    or-int/2addr v6, v13

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v6, v13

    .line 44
    :goto_1
    and-int/lit8 v14, v13, 0x30

    .line 45
    .line 46
    if-nez v14, :cond_3

    .line 47
    .line 48
    invoke-virtual {v5, v2}, Lz0/q;->d(F)Z

    .line 49
    .line 50
    .line 51
    move-result v14

    .line 52
    if-eqz v14, :cond_2

    .line 53
    .line 54
    const/16 v14, 0x20

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/16 v14, 0x10

    .line 58
    .line 59
    :goto_2
    or-int/2addr v6, v14

    .line 60
    :cond_3
    and-int/lit16 v14, v13, 0x180

    .line 61
    .line 62
    if-nez v14, :cond_5

    .line 63
    .line 64
    invoke-virtual {v5, v3, v4}, Lz0/q;->f(J)Z

    .line 65
    .line 66
    .line 67
    move-result v14

    .line 68
    if-eqz v14, :cond_4

    .line 69
    .line 70
    const/16 v14, 0x100

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    const/16 v14, 0x80

    .line 74
    .line 75
    :goto_3
    or-int/2addr v6, v14

    .line 76
    :cond_5
    and-int/lit16 v14, v13, 0xc00

    .line 77
    .line 78
    move-wide/from16 v0, p4

    .line 79
    .line 80
    const/16 v21, 0x1

    .line 81
    .line 82
    if-nez v14, :cond_7

    .line 83
    .line 84
    invoke-virtual {v5, v0, v1}, Lz0/q;->f(J)Z

    .line 85
    .line 86
    .line 87
    move-result v14

    .line 88
    if-eqz v14, :cond_6

    .line 89
    .line 90
    const/16 v14, 0x800

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_6
    const/16 v14, 0x400

    .line 94
    .line 95
    :goto_4
    or-int/2addr v6, v14

    .line 96
    :cond_7
    and-int/lit16 v14, v13, 0x6000

    .line 97
    .line 98
    if-nez v14, :cond_9

    .line 99
    .line 100
    invoke-virtual {v5, v7}, Lz0/q;->d(F)Z

    .line 101
    .line 102
    .line 103
    move-result v14

    .line 104
    if-eqz v14, :cond_8

    .line 105
    .line 106
    const/16 v14, 0x4000

    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_8
    const/16 v14, 0x2000

    .line 110
    .line 111
    :goto_5
    or-int/2addr v6, v14

    .line 112
    :cond_9
    const/high16 v14, 0x30000

    .line 113
    .line 114
    or-int/2addr v6, v14

    .line 115
    const/high16 v14, 0x180000

    .line 116
    .line 117
    and-int/2addr v14, v13

    .line 118
    if-nez v14, :cond_b

    .line 119
    .line 120
    invoke-virtual {v5, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v14

    .line 124
    if-eqz v14, :cond_a

    .line 125
    .line 126
    const/high16 v14, 0x100000

    .line 127
    .line 128
    goto :goto_6

    .line 129
    :cond_a
    const/high16 v14, 0x80000

    .line 130
    .line 131
    :goto_6
    or-int/2addr v6, v14

    .line 132
    :cond_b
    const/high16 v14, 0xc00000

    .line 133
    .line 134
    and-int/2addr v14, v13

    .line 135
    if-nez v14, :cond_d

    .line 136
    .line 137
    invoke-virtual {v5, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v14

    .line 141
    if-eqz v14, :cond_c

    .line 142
    .line 143
    const/high16 v14, 0x800000

    .line 144
    .line 145
    goto :goto_7

    .line 146
    :cond_c
    const/high16 v14, 0x400000

    .line 147
    .line 148
    :goto_7
    or-int/2addr v6, v14

    .line 149
    :cond_d
    const/high16 v14, 0x6000000

    .line 150
    .line 151
    and-int/2addr v14, v13

    .line 152
    if-nez v14, :cond_f

    .line 153
    .line 154
    invoke-virtual {v5, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v14

    .line 158
    if-eqz v14, :cond_e

    .line 159
    .line 160
    const/high16 v14, 0x4000000

    .line 161
    .line 162
    goto :goto_8

    .line 163
    :cond_e
    const/high16 v14, 0x2000000

    .line 164
    .line 165
    :goto_8
    or-int/2addr v6, v14

    .line 166
    :cond_f
    const/high16 v14, 0x30000000

    .line 167
    .line 168
    and-int/2addr v14, v13

    .line 169
    if-nez v14, :cond_11

    .line 170
    .line 171
    invoke-virtual {v5, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v14

    .line 175
    if-eqz v14, :cond_10

    .line 176
    .line 177
    const/high16 v14, 0x20000000

    .line 178
    .line 179
    goto :goto_9

    .line 180
    :cond_10
    const/high16 v14, 0x10000000

    .line 181
    .line 182
    :goto_9
    or-int/2addr v6, v14

    .line 183
    :cond_11
    const v14, 0x12492493

    .line 184
    .line 185
    .line 186
    and-int/2addr v14, v6

    .line 187
    const v15, 0x12492492

    .line 188
    .line 189
    .line 190
    if-ne v14, v15, :cond_13

    .line 191
    .line 192
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 193
    .line 194
    .line 195
    move-result v14

    .line 196
    if-nez v14, :cond_12

    .line 197
    .line 198
    goto :goto_a

    .line 199
    :cond_12
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 200
    .line 201
    .line 202
    move/from16 v8, p7

    .line 203
    .line 204
    move-object v0, v5

    .line 205
    goto/16 :goto_1a

    .line 206
    .line 207
    :cond_13
    :goto_a
    invoke-virtual {v5}, Lz0/q;->z0()V

    .line 208
    .line 209
    .line 210
    and-int/lit8 v14, v13, 0x1

    .line 211
    .line 212
    if-eqz v14, :cond_15

    .line 213
    .line 214
    invoke-virtual {v5}, Lz0/q;->g0()Z

    .line 215
    .line 216
    .line 217
    move-result v14

    .line 218
    if-eqz v14, :cond_14

    .line 219
    .line 220
    goto :goto_b

    .line 221
    :cond_14
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 222
    .line 223
    .line 224
    move/from16 v15, p7

    .line 225
    .line 226
    goto :goto_c

    .line 227
    :cond_15
    :goto_b
    sget v14, Ly7/G;->i:F

    .line 228
    .line 229
    move v15, v14

    .line 230
    :goto_c
    invoke-virtual {v5}, Lz0/q;->Z()V

    .line 231
    .line 232
    .line 233
    sget-object v14, LRb/n;->c:Lz0/E1;

    .line 234
    .line 235
    invoke-virtual {v5, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v14

    .line 239
    check-cast v14, Lbc/l;

    .line 240
    .line 241
    iget v14, v14, Lbc/l;->b:F

    .line 242
    .line 243
    const/high16 v8, 0x3f800000    # 1.0f

    .line 244
    .line 245
    move-object/from16 v0, p0

    .line 246
    .line 247
    invoke-static {v0, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    const/4 v8, 0x0

    .line 252
    const/4 v0, 0x2

    .line 253
    invoke-static {v1, v2, v8, v0}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    const v1, 0x2e64465e

    .line 258
    .line 259
    .line 260
    invoke-virtual {v5, v1}, Lz0/q;->P(I)V

    .line 261
    .line 262
    .line 263
    and-int/lit16 v1, v6, 0x380

    .line 264
    .line 265
    const/16 v8, 0x100

    .line 266
    .line 267
    if-ne v1, v8, :cond_16

    .line 268
    .line 269
    move/from16 v1, v21

    .line 270
    .line 271
    goto :goto_d

    .line 272
    :cond_16
    const/4 v1, 0x0

    .line 273
    :goto_d
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v8

    .line 277
    move/from16 p12, v1

    .line 278
    .line 279
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 280
    .line 281
    if-nez p12, :cond_17

    .line 282
    .line 283
    if-ne v8, v1, :cond_18

    .line 284
    .line 285
    :cond_17
    new-instance v8, LSb/C5;

    .line 286
    .line 287
    invoke-direct {v8, v3, v4}, LSb/C5;-><init>(J)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v5, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    :cond_18
    check-cast v8, Loi/l;

    .line 294
    .line 295
    const/4 v2, 0x0

    .line 296
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 297
    .line 298
    .line 299
    invoke-static {v0, v8}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    const v2, 0x2e64c2c9

    .line 304
    .line 305
    .line 306
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v5, v14}, Lz0/q;->d(F)Z

    .line 310
    .line 311
    .line 312
    move-result v2

    .line 313
    const/high16 v8, 0x380000

    .line 314
    .line 315
    and-int/2addr v8, v6

    .line 316
    move/from16 p12, v2

    .line 317
    .line 318
    const/high16 v2, 0x100000

    .line 319
    .line 320
    if-ne v8, v2, :cond_19

    .line 321
    .line 322
    move/from16 v2, v21

    .line 323
    .line 324
    goto :goto_e

    .line 325
    :cond_19
    const/4 v2, 0x0

    .line 326
    :goto_e
    or-int v2, p12, v2

    .line 327
    .line 328
    const/high16 v8, 0x70000

    .line 329
    .line 330
    and-int/2addr v8, v6

    .line 331
    move/from16 p12, v2

    .line 332
    .line 333
    const/high16 v2, 0x20000

    .line 334
    .line 335
    if-ne v8, v2, :cond_1a

    .line 336
    .line 337
    move/from16 v2, v21

    .line 338
    .line 339
    goto :goto_f

    .line 340
    :cond_1a
    const/4 v2, 0x0

    .line 341
    :goto_f
    or-int v2, p12, v2

    .line 342
    .line 343
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v8

    .line 347
    if-nez v2, :cond_1b

    .line 348
    .line 349
    if-ne v8, v1, :cond_1c

    .line 350
    .line 351
    :cond_1b
    new-instance v8, LSb/H5;

    .line 352
    .line 353
    invoke-direct {v8, v14, v9, v15}, LSb/H5;-><init>(FLSb/A5;F)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v5, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    :cond_1c
    check-cast v8, Lm1/a0;

    .line 360
    .line 361
    const/4 v2, 0x0

    .line 362
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 363
    .line 364
    .line 365
    iget-wide v1, v5, Lz0/q;->T:J

    .line 366
    .line 367
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 368
    .line 369
    .line 370
    move-result v1

    .line 371
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    invoke-static {v0, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 380
    .line 381
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 382
    .line 383
    .line 384
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 385
    .line 386
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 387
    .line 388
    .line 389
    move/from16 p12, v1

    .line 390
    .line 391
    iget-boolean v1, v5, Lz0/q;->S:Z

    .line 392
    .line 393
    if-eqz v1, :cond_1d

    .line 394
    .line 395
    invoke-virtual {v5, v14}, Lz0/q;->H(Loi/a;)V

    .line 396
    .line 397
    .line 398
    goto :goto_10

    .line 399
    :cond_1d
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 400
    .line 401
    .line 402
    :goto_10
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 403
    .line 404
    invoke-static {v8, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 405
    .line 406
    .line 407
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 408
    .line 409
    invoke-static {v2, v8, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 410
    .line 411
    .line 412
    invoke-static/range {p12 .. p12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 413
    .line 414
    .line 415
    move-result-object v2

    .line 416
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 417
    .line 418
    invoke-static {v5, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 419
    .line 420
    .line 421
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 422
    .line 423
    invoke-static {v5, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 424
    .line 425
    .line 426
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 427
    .line 428
    invoke-static {v0, v4, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 429
    .line 430
    .line 431
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 432
    .line 433
    move/from16 p12, v6

    .line 434
    .line 435
    sget-object v6, LSb/L5;->Leading:LSb/L5;

    .line 436
    .line 437
    invoke-static {v0, v6}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 438
    .line 439
    .line 440
    move-result-object v6

    .line 441
    move/from16 v13, v21

    .line 442
    .line 443
    const/4 v9, 0x0

    .line 444
    invoke-static {v6, v9, v7, v13}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 445
    .line 446
    .line 447
    move-result-object v6

    .line 448
    sget-object v9, LO0/c$a;->a:LO0/e;

    .line 449
    .line 450
    move/from16 v16, v15

    .line 451
    .line 452
    const/4 v13, 0x0

    .line 453
    invoke-static {v9, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 454
    .line 455
    .line 456
    move-result-object v15

    .line 457
    iget-wide v12, v5, Lz0/q;->T:J

    .line 458
    .line 459
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 460
    .line 461
    .line 462
    move-result v12

    .line 463
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 464
    .line 465
    .line 466
    move-result-object v13

    .line 467
    invoke-static {v6, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 468
    .line 469
    .line 470
    move-result-object v6

    .line 471
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 472
    .line 473
    .line 474
    iget-boolean v11, v5, Lz0/q;->S:Z

    .line 475
    .line 476
    if-eqz v11, :cond_1e

    .line 477
    .line 478
    invoke-virtual {v5, v14}, Lz0/q;->H(Loi/a;)V

    .line 479
    .line 480
    .line 481
    goto :goto_11

    .line 482
    :cond_1e
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 483
    .line 484
    .line 485
    :goto_11
    invoke-static {v15, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 486
    .line 487
    .line 488
    invoke-static {v13, v8, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 489
    .line 490
    .line 491
    invoke-static {v12, v5, v3, v5, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 492
    .line 493
    .line 494
    invoke-static {v6, v4, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 495
    .line 496
    .line 497
    const v6, 0x4dee5d87    # 4.9988835E8f

    .line 498
    .line 499
    .line 500
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    .line 501
    .line 502
    .line 503
    if-nez v10, :cond_1f

    .line 504
    .line 505
    :goto_12
    const/4 v13, 0x0

    .line 506
    goto :goto_13

    .line 507
    :cond_1f
    shr-int/lit8 v6, p12, 0x15

    .line 508
    .line 509
    and-int/lit8 v6, v6, 0xe

    .line 510
    .line 511
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 512
    .line 513
    .line 514
    move-result-object v6

    .line 515
    invoke-virtual {v10, v5, v6}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 519
    .line 520
    goto :goto_12

    .line 521
    :goto_13
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 522
    .line 523
    .line 524
    const/4 v6, 0x1

    .line 525
    invoke-virtual {v5, v6}, Lz0/q;->Y(Z)V

    .line 526
    .line 527
    .line 528
    sget-object v11, LSb/L5;->Main:LSb/L5;

    .line 529
    .line 530
    invoke-static {v0, v11}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 531
    .line 532
    .line 533
    move-result-object v11

    .line 534
    const/4 v12, 0x0

    .line 535
    invoke-static {v11, v12, v7, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 536
    .line 537
    .line 538
    move-result-object v11

    .line 539
    invoke-static {v9, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 540
    .line 541
    .line 542
    move-result-object v6

    .line 543
    iget-wide v12, v5, Lz0/q;->T:J

    .line 544
    .line 545
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 546
    .line 547
    .line 548
    move-result v12

    .line 549
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 550
    .line 551
    .line 552
    move-result-object v13

    .line 553
    invoke-static {v11, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 554
    .line 555
    .line 556
    move-result-object v11

    .line 557
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 558
    .line 559
    .line 560
    iget-boolean v15, v5, Lz0/q;->S:Z

    .line 561
    .line 562
    if-eqz v15, :cond_20

    .line 563
    .line 564
    invoke-virtual {v5, v14}, Lz0/q;->H(Loi/a;)V

    .line 565
    .line 566
    .line 567
    goto :goto_14

    .line 568
    :cond_20
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 569
    .line 570
    .line 571
    :goto_14
    invoke-static {v6, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 572
    .line 573
    .line 574
    invoke-static {v13, v8, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 575
    .line 576
    .line 577
    invoke-static {v12, v5, v3, v5, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 578
    .line 579
    .line 580
    invoke-static {v11, v4, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 581
    .line 582
    .line 583
    const v6, 0x4dee6fa7    # 5.0003683E8f

    .line 584
    .line 585
    .line 586
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    .line 587
    .line 588
    .line 589
    if-nez p10, :cond_21

    .line 590
    .line 591
    move-object/from16 v11, p10

    .line 592
    .line 593
    :goto_15
    const/4 v13, 0x0

    .line 594
    goto :goto_16

    .line 595
    :cond_21
    shr-int/lit8 v6, p12, 0x18

    .line 596
    .line 597
    and-int/lit8 v6, v6, 0xe

    .line 598
    .line 599
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 600
    .line 601
    .line 602
    move-result-object v6

    .line 603
    move-object/from16 v11, p10

    .line 604
    .line 605
    invoke-virtual {v11, v5, v6}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 609
    .line 610
    goto :goto_15

    .line 611
    :goto_16
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 612
    .line 613
    .line 614
    const/4 v6, 0x1

    .line 615
    invoke-virtual {v5, v6}, Lz0/q;->Y(Z)V

    .line 616
    .line 617
    .line 618
    sget-object v12, LSb/L5;->Trailing:LSb/L5;

    .line 619
    .line 620
    invoke-static {v0, v12}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 621
    .line 622
    .line 623
    move-result-object v12

    .line 624
    const/4 v15, 0x0

    .line 625
    invoke-static {v12, v15, v7, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 626
    .line 627
    .line 628
    move-result-object v12

    .line 629
    invoke-static {v9, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 630
    .line 631
    .line 632
    move-result-object v6

    .line 633
    iget-wide v9, v5, Lz0/q;->T:J

    .line 634
    .line 635
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 636
    .line 637
    .line 638
    move-result v9

    .line 639
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 640
    .line 641
    .line 642
    move-result-object v10

    .line 643
    invoke-static {v12, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 644
    .line 645
    .line 646
    move-result-object v12

    .line 647
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 648
    .line 649
    .line 650
    iget-boolean v13, v5, Lz0/q;->S:Z

    .line 651
    .line 652
    if-eqz v13, :cond_22

    .line 653
    .line 654
    invoke-virtual {v5, v14}, Lz0/q;->H(Loi/a;)V

    .line 655
    .line 656
    .line 657
    goto :goto_17

    .line 658
    :cond_22
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 659
    .line 660
    .line 661
    :goto_17
    invoke-static {v6, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 662
    .line 663
    .line 664
    invoke-static {v10, v8, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 665
    .line 666
    .line 667
    invoke-static {v9, v5, v3, v5, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 668
    .line 669
    .line 670
    invoke-static {v12, v4, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 671
    .line 672
    .line 673
    const v1, 0x4dee82c7    # 5.001935E8f

    .line 674
    .line 675
    .line 676
    invoke-virtual {v5, v1}, Lz0/q;->P(I)V

    .line 677
    .line 678
    .line 679
    if-nez p11, :cond_23

    .line 680
    .line 681
    move-object/from16 v12, p11

    .line 682
    .line 683
    :goto_18
    const/4 v13, 0x0

    .line 684
    goto :goto_19

    .line 685
    :cond_23
    shr-int/lit8 v1, p12, 0x1b

    .line 686
    .line 687
    and-int/lit8 v1, v1, 0xe

    .line 688
    .line 689
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 690
    .line 691
    .line 692
    move-result-object v1

    .line 693
    move-object/from16 v12, p11

    .line 694
    .line 695
    invoke-virtual {v12, v5, v1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 696
    .line 697
    .line 698
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 699
    .line 700
    goto :goto_18

    .line 701
    :goto_19
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 702
    .line 703
    .line 704
    const/4 v6, 0x1

    .line 705
    invoke-virtual {v5, v6}, Lz0/q;->Y(Z)V

    .line 706
    .line 707
    .line 708
    sget-object v1, LSb/L5;->Divider:LSb/L5;

    .line 709
    .line 710
    invoke-static {v0, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 711
    .line 712
    .line 713
    move-result-object v14

    .line 714
    shr-int/lit8 v0, p12, 0xc

    .line 715
    .line 716
    and-int/lit8 v0, v0, 0x70

    .line 717
    .line 718
    or-int/lit8 v0, v0, 0x6

    .line 719
    .line 720
    shr-int/lit8 v1, p12, 0x3

    .line 721
    .line 722
    and-int/lit16 v1, v1, 0x380

    .line 723
    .line 724
    or-int v19, v0, v1

    .line 725
    .line 726
    const/16 v20, 0x0

    .line 727
    .line 728
    move-object/from16 v18, v5

    .line 729
    .line 730
    move/from16 v15, v16

    .line 731
    .line 732
    move-wide/from16 v16, p4

    .line 733
    .line 734
    invoke-static/range {v14 .. v20}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 735
    .line 736
    .line 737
    move-object/from16 v0, v18

    .line 738
    .line 739
    const/4 v6, 0x1

    .line 740
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 741
    .line 742
    .line 743
    move v8, v15

    .line 744
    :goto_1a
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 745
    .line 746
    .line 747
    move-result-object v14

    .line 748
    if-eqz v14, :cond_24

    .line 749
    .line 750
    new-instance v0, LSb/D5;

    .line 751
    .line 752
    move-object/from16 v1, p0

    .line 753
    .line 754
    move/from16 v2, p1

    .line 755
    .line 756
    move-wide/from16 v3, p2

    .line 757
    .line 758
    move-wide/from16 v5, p4

    .line 759
    .line 760
    move-object/from16 v9, p8

    .line 761
    .line 762
    move-object/from16 v10, p9

    .line 763
    .line 764
    move/from16 v13, p13

    .line 765
    .line 766
    invoke-direct/range {v0 .. v13}, LSb/D5;-><init>(LO0/i;FJJFFLSb/A5;LH0/h;LH0/h;LH0/h;I)V

    .line 767
    .line 768
    .line 769
    iput-object v0, v14, Lz0/S0;->d:Loi/p;

    .line 770
    .line 771
    :cond_24
    return-void
.end method
