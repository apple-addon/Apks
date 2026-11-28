.class public final LSb/o2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    move/from16 v11, p11

    .line 8
    .line 9
    const-string v0, "items"

    .line 10
    .line 11
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "preferencesManager"

    .line 15
    .line 16
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const v0, -0xe23e74f

    .line 20
    .line 21
    .line 22
    move-object/from16 v2, p9

    .line 23
    .line 24
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v9

    .line 28
    invoke-virtual {v9, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x2

    .line 37
    :goto_0
    or-int v0, p10, v0

    .line 38
    .line 39
    invoke-virtual {v9, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_1

    .line 44
    .line 45
    const/16 v3, 0x20

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const/16 v3, 0x10

    .line 49
    .line 50
    :goto_1
    or-int/2addr v0, v3

    .line 51
    or-int/lit16 v3, v0, 0x180

    .line 52
    .line 53
    and-int/lit8 v4, v11, 0x8

    .line 54
    .line 55
    if-eqz v4, :cond_2

    .line 56
    .line 57
    or-int/lit16 v0, v0, 0xd80

    .line 58
    .line 59
    move v3, v0

    .line 60
    move-object/from16 v0, p3

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_2
    move-object/from16 v0, p3

    .line 64
    .line 65
    invoke-virtual {v9, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-eqz v6, :cond_3

    .line 70
    .line 71
    const/16 v6, 0x800

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    const/16 v6, 0x400

    .line 75
    .line 76
    :goto_2
    or-int/2addr v3, v6

    .line 77
    :goto_3
    invoke-virtual {v9, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eqz v6, :cond_4

    .line 82
    .line 83
    const/16 v6, 0x4000

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_4
    const/16 v6, 0x2000

    .line 87
    .line 88
    :goto_4
    or-int/2addr v3, v6

    .line 89
    const/high16 v6, 0x10000

    .line 90
    .line 91
    or-int/2addr v6, v3

    .line 92
    and-int/lit8 v10, v11, 0x40

    .line 93
    .line 94
    if-eqz v10, :cond_5

    .line 95
    .line 96
    const/high16 v6, 0x190000

    .line 97
    .line 98
    or-int/2addr v3, v6

    .line 99
    move v6, v3

    .line 100
    move-object/from16 v3, p6

    .line 101
    .line 102
    goto :goto_6

    .line 103
    :cond_5
    move-object/from16 v3, p6

    .line 104
    .line 105
    invoke-virtual {v9, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    if-eqz v12, :cond_6

    .line 110
    .line 111
    const/high16 v12, 0x100000

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_6
    const/high16 v12, 0x80000

    .line 115
    .line 116
    :goto_5
    or-int/2addr v6, v12

    .line 117
    :goto_6
    and-int/lit16 v12, v11, 0x80

    .line 118
    .line 119
    const/high16 v14, 0xc00000

    .line 120
    .line 121
    if-eqz v12, :cond_8

    .line 122
    .line 123
    or-int/2addr v6, v14

    .line 124
    :cond_7
    move-object/from16 v14, p7

    .line 125
    .line 126
    goto :goto_8

    .line 127
    :cond_8
    and-int v14, p10, v14

    .line 128
    .line 129
    if-nez v14, :cond_7

    .line 130
    .line 131
    move-object/from16 v14, p7

    .line 132
    .line 133
    invoke-virtual {v9, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v15

    .line 137
    if-eqz v15, :cond_9

    .line 138
    .line 139
    const/high16 v15, 0x800000

    .line 140
    .line 141
    goto :goto_7

    .line 142
    :cond_9
    const/high16 v15, 0x400000

    .line 143
    .line 144
    :goto_7
    or-int/2addr v6, v15

    .line 145
    :goto_8
    and-int/lit16 v15, v11, 0x100

    .line 146
    .line 147
    const/high16 v16, 0x6000000

    .line 148
    .line 149
    if-eqz v15, :cond_a

    .line 150
    .line 151
    or-int v6, v6, v16

    .line 152
    .line 153
    move-object/from16 v13, p8

    .line 154
    .line 155
    goto :goto_a

    .line 156
    :cond_a
    and-int v16, p10, v16

    .line 157
    .line 158
    move-object/from16 v13, p8

    .line 159
    .line 160
    if-nez v16, :cond_c

    .line 161
    .line 162
    invoke-virtual {v9, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v17

    .line 166
    if-eqz v17, :cond_b

    .line 167
    .line 168
    const/high16 v17, 0x4000000

    .line 169
    .line 170
    goto :goto_9

    .line 171
    :cond_b
    const/high16 v17, 0x2000000

    .line 172
    .line 173
    :goto_9
    or-int v6, v6, v17

    .line 174
    .line 175
    :cond_c
    :goto_a
    const v17, 0x2492493

    .line 176
    .line 177
    .line 178
    and-int v8, v6, v17

    .line 179
    .line 180
    const v2, 0x2492492

    .line 181
    .line 182
    .line 183
    if-ne v8, v2, :cond_e

    .line 184
    .line 185
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    if-nez v2, :cond_d

    .line 190
    .line 191
    goto :goto_b

    .line 192
    :cond_d
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 193
    .line 194
    .line 195
    move-object/from16 v10, p2

    .line 196
    .line 197
    move/from16 v6, p5

    .line 198
    .line 199
    move-object v4, v0

    .line 200
    move-object v7, v3

    .line 201
    move-object v3, v9

    .line 202
    move-object v9, v13

    .line 203
    move-object v8, v14

    .line 204
    goto/16 :goto_12

    .line 205
    .line 206
    :cond_e
    :goto_b
    invoke-virtual {v9}, Lz0/q;->z0()V

    .line 207
    .line 208
    .line 209
    and-int/lit8 v2, p10, 0x1

    .line 210
    .line 211
    const v8, -0x70001

    .line 212
    .line 213
    .line 214
    if-eqz v2, :cond_11

    .line 215
    .line 216
    invoke-virtual {v9}, Lz0/q;->g0()Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-eqz v2, :cond_f

    .line 221
    .line 222
    goto :goto_c

    .line 223
    :cond_f
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 224
    .line 225
    .line 226
    and-int v2, v6, v8

    .line 227
    .line 228
    move-object/from16 v10, p2

    .line 229
    .line 230
    move/from16 v8, p5

    .line 231
    .line 232
    move-object v6, v0

    .line 233
    move v0, v2

    .line 234
    move-object v5, v3

    .line 235
    :cond_10
    move-object v4, v13

    .line 236
    move-object v2, v14

    .line 237
    goto :goto_d

    .line 238
    :cond_11
    :goto_c
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 239
    .line 240
    const/16 v19, 0x0

    .line 241
    .line 242
    if-eqz v4, :cond_12

    .line 243
    .line 244
    move-object/from16 v0, v19

    .line 245
    .line 246
    :cond_12
    const v4, 0x7f0700e6

    .line 247
    .line 248
    .line 249
    invoke-static {v9, v4}, LE1/M;->f(Lz0/n;I)F

    .line 250
    .line 251
    .line 252
    move-result v4

    .line 253
    and-int/2addr v6, v8

    .line 254
    if-eqz v10, :cond_13

    .line 255
    .line 256
    move-object/from16 v3, v19

    .line 257
    .line 258
    :cond_13
    if-eqz v12, :cond_14

    .line 259
    .line 260
    move-object/from16 v14, v19

    .line 261
    .line 262
    :cond_14
    move v5, v6

    .line 263
    move-object v6, v0

    .line 264
    move v0, v5

    .line 265
    move-object v10, v2

    .line 266
    move-object v5, v3

    .line 267
    move v8, v4

    .line 268
    if-eqz v15, :cond_10

    .line 269
    .line 270
    move-object v2, v14

    .line 271
    move-object/from16 v4, v19

    .line 272
    .line 273
    :goto_d
    invoke-virtual {v9}, Lz0/q;->Z()V

    .line 274
    .line 275
    .line 276
    const/4 v3, 0x3

    .line 277
    const/4 v12, 0x0

    .line 278
    invoke-static {v12, v9, v3}, LU/O;->a(ILz0/n;I)LU/L;

    .line 279
    .line 280
    .line 281
    move-result-object v13

    .line 282
    invoke-static {v9}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 283
    .line 284
    .line 285
    move-result-object v14

    .line 286
    const/4 v3, 0x6

    .line 287
    const/4 v15, 0x0

    .line 288
    invoke-static {v10, v14, v15, v3}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 289
    .line 290
    .line 291
    move-result-object v19

    .line 292
    sget-object v3, LSb/v;->a:LSb/v;

    .line 293
    .line 294
    if-nez p4, :cond_15

    .line 295
    .line 296
    const/4 v12, 0x1

    .line 297
    goto :goto_e

    .line 298
    :cond_15
    const/4 v12, 0x0

    .line 299
    :goto_e
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 300
    .line 301
    .line 302
    const/16 v3, 0x180

    .line 303
    .line 304
    move/from16 p5, v0

    .line 305
    .line 306
    const/4 v0, 0x2

    .line 307
    invoke-static {v12, v15, v9, v3, v0}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    sget-object v12, LRb/n;->c:Lz0/E1;

    .line 312
    .line 313
    invoke-virtual {v9, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v12

    .line 317
    check-cast v12, Lbc/l;

    .line 318
    .line 319
    iget v12, v12, Lbc/l;->b:F

    .line 320
    .line 321
    invoke-static {v12, v0}, LS/O0;->a(FI)LS/T0;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-static {v3, v0, v9}, LO2/j;->j(LS/T0;LS/R0;Lz0/n;)LS/T0;

    .line 326
    .line 327
    .line 328
    move-result-object v12

    .line 329
    const v0, 0x6d6ec5df

    .line 330
    .line 331
    .line 332
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 333
    .line 334
    .line 335
    const v0, 0xe000

    .line 336
    .line 337
    .line 338
    and-int v0, p5, v0

    .line 339
    .line 340
    const/16 v3, 0x4000

    .line 341
    .line 342
    if-ne v0, v3, :cond_16

    .line 343
    .line 344
    const/4 v0, 0x1

    .line 345
    goto :goto_f

    .line 346
    :cond_16
    const/4 v0, 0x0

    .line 347
    :goto_f
    invoke-virtual {v9, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v3

    .line 351
    or-int/2addr v0, v3

    .line 352
    const/high16 v3, 0x1c00000

    .line 353
    .line 354
    and-int v3, p5, v3

    .line 355
    .line 356
    const/high16 v15, 0x800000

    .line 357
    .line 358
    if-ne v3, v15, :cond_17

    .line 359
    .line 360
    const/4 v3, 0x1

    .line 361
    goto :goto_10

    .line 362
    :cond_17
    const/4 v3, 0x0

    .line 363
    :goto_10
    or-int/2addr v0, v3

    .line 364
    invoke-virtual {v9, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v3

    .line 368
    or-int/2addr v0, v3

    .line 369
    invoke-virtual {v9, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v3

    .line 373
    or-int/2addr v0, v3

    .line 374
    invoke-virtual {v9, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result v3

    .line 378
    or-int/2addr v0, v3

    .line 379
    invoke-virtual {v9, v8}, Lz0/q;->d(F)Z

    .line 380
    .line 381
    .line 382
    move-result v3

    .line 383
    or-int/2addr v0, v3

    .line 384
    const/high16 v3, 0xe000000

    .line 385
    .line 386
    and-int v3, p5, v3

    .line 387
    .line 388
    const/high16 v15, 0x4000000

    .line 389
    .line 390
    if-ne v3, v15, :cond_18

    .line 391
    .line 392
    const/4 v3, 0x1

    .line 393
    goto :goto_11

    .line 394
    :cond_18
    const/4 v3, 0x0

    .line 395
    :goto_11
    or-int/2addr v0, v3

    .line 396
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    if-nez v0, :cond_19

    .line 401
    .line 402
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 403
    .line 404
    if-ne v3, v0, :cond_1a

    .line 405
    .line 406
    :cond_19
    new-instance v0, LSb/c2;

    .line 407
    .line 408
    move-object v3, v1

    .line 409
    move-object/from16 v1, p4

    .line 410
    .line 411
    invoke-direct/range {v0 .. v8}, LSb/c2;-><init>(Ljava/lang/String;LH0/h;Ljava/util/List;LH0/h;Ljava/util/List;LO2/e;Lja/E0;F)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v9, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 415
    .line 416
    .line 417
    move-object v3, v0

    .line 418
    :cond_1a
    move-object/from16 v20, v3

    .line 419
    .line 420
    check-cast v20, Loi/l;

    .line 421
    .line 422
    const/4 v0, 0x0

    .line 423
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 424
    .line 425
    .line 426
    const/16 v18, 0x0

    .line 427
    .line 428
    move-object v0, v14

    .line 429
    move-object v14, v12

    .line 430
    move-object/from16 v12, v19

    .line 431
    .line 432
    const/16 v19, 0x0

    .line 433
    .line 434
    const/4 v15, 0x0

    .line 435
    const/16 v16, 0x0

    .line 436
    .line 437
    const/16 v17, 0x0

    .line 438
    .line 439
    const/16 v22, 0x0

    .line 440
    .line 441
    const/16 v23, 0x1f8

    .line 442
    .line 443
    move-object/from16 v21, v9

    .line 444
    .line 445
    const/4 v1, 0x1

    .line 446
    invoke-static/range {v12 .. v23}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 447
    .line 448
    .line 449
    move-object/from16 v3, v21

    .line 450
    .line 451
    sget-object v7, LRb/n;->b:Lz0/E1;

    .line 452
    .line 453
    invoke-virtual {v7, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    new-instance v7, LSb/n2;

    .line 458
    .line 459
    invoke-direct {v7, v5}, LSb/n2;-><init>(Ljava/util/List;)V

    .line 460
    .line 461
    .line 462
    const v9, -0xd53828f

    .line 463
    .line 464
    .line 465
    invoke-static {v9, v1, v7, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 466
    .line 467
    .line 468
    move-result-object v1

    .line 469
    const/16 v7, 0x38

    .line 470
    .line 471
    invoke-static {v0, v1, v3, v7}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 472
    .line 473
    .line 474
    move-object v9, v4

    .line 475
    move-object v7, v5

    .line 476
    move-object v4, v6

    .line 477
    move v6, v8

    .line 478
    move-object v8, v2

    .line 479
    :goto_12
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 480
    .line 481
    .line 482
    move-result-object v12

    .line 483
    if-eqz v12, :cond_1b

    .line 484
    .line 485
    new-instance v0, LSb/d2;

    .line 486
    .line 487
    move-object/from16 v1, p0

    .line 488
    .line 489
    move-object/from16 v2, p1

    .line 490
    .line 491
    move-object/from16 v5, p4

    .line 492
    .line 493
    move-object v3, v10

    .line 494
    move/from16 v10, p10

    .line 495
    .line 496
    invoke-direct/range {v0 .. v11}, LSb/d2;-><init>(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;II)V

    .line 497
    .line 498
    .line 499
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 500
    .line 501
    :cond_1b
    return-void
.end method
