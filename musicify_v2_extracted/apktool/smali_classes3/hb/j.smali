.class public final Lhb/j;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;ILV0/y;Ljava/lang/String;Ljava/lang/String;ZLoi/a;Loi/a;Lz0/n;II)V
    .locals 41
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "LV0/y;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    move/from16 v2, p5

    .line 6
    .line 7
    move/from16 v3, p10

    .line 8
    .line 9
    const v4, -0x67ae5775

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p8

    .line 13
    .line 14
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v9

    .line 18
    and-int/lit8 v4, v3, 0x1

    .line 19
    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    or-int/lit8 v5, p9, 0x6

    .line 23
    .line 24
    move v6, v5

    .line 25
    move-object/from16 v5, p0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    move-object/from16 v5, p0

    .line 29
    .line 30
    invoke-virtual {v9, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_1

    .line 35
    .line 36
    const/4 v6, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v6, 0x2

    .line 39
    :goto_0
    or-int v6, p9, v6

    .line 40
    .line 41
    :goto_1
    and-int/lit8 v7, v3, 0x2

    .line 42
    .line 43
    const/16 v13, 0x30

    .line 44
    .line 45
    if-eqz v7, :cond_2

    .line 46
    .line 47
    or-int/2addr v6, v13

    .line 48
    move/from16 v8, p1

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_2
    move/from16 v8, p1

    .line 52
    .line 53
    invoke-virtual {v9, v8}, Lz0/q;->e(I)Z

    .line 54
    .line 55
    .line 56
    move-result v10

    .line 57
    if-eqz v10, :cond_3

    .line 58
    .line 59
    const/16 v10, 0x20

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    const/16 v10, 0x10

    .line 63
    .line 64
    :goto_2
    or-int/2addr v6, v10

    .line 65
    :goto_3
    and-int/lit8 v10, v3, 0x4

    .line 66
    .line 67
    if-eqz v10, :cond_4

    .line 68
    .line 69
    or-int/lit16 v6, v6, 0x180

    .line 70
    .line 71
    move-object/from16 v11, p2

    .line 72
    .line 73
    goto :goto_5

    .line 74
    :cond_4
    move-object/from16 v11, p2

    .line 75
    .line 76
    invoke-virtual {v9, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v14

    .line 80
    if-eqz v14, :cond_5

    .line 81
    .line 82
    const/16 v14, 0x100

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_5
    const/16 v14, 0x80

    .line 86
    .line 87
    :goto_4
    or-int/2addr v6, v14

    .line 88
    :goto_5
    invoke-virtual {v9, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v14

    .line 92
    if-eqz v14, :cond_6

    .line 93
    .line 94
    const/16 v14, 0x800

    .line 95
    .line 96
    goto :goto_6

    .line 97
    :cond_6
    const/16 v14, 0x400

    .line 98
    .line 99
    :goto_6
    or-int/2addr v6, v14

    .line 100
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v14

    .line 104
    if-eqz v14, :cond_7

    .line 105
    .line 106
    const/16 v14, 0x4000

    .line 107
    .line 108
    goto :goto_7

    .line 109
    :cond_7
    const/16 v14, 0x2000

    .line 110
    .line 111
    :goto_7
    or-int/2addr v6, v14

    .line 112
    invoke-virtual {v9, v2}, Lz0/q;->c(Z)Z

    .line 113
    .line 114
    .line 115
    move-result v14

    .line 116
    if-eqz v14, :cond_8

    .line 117
    .line 118
    const/high16 v14, 0x20000

    .line 119
    .line 120
    goto :goto_8

    .line 121
    :cond_8
    const/high16 v14, 0x10000

    .line 122
    .line 123
    :goto_8
    or-int/2addr v6, v14

    .line 124
    and-int/lit8 v14, v3, 0x40

    .line 125
    .line 126
    if-eqz v14, :cond_9

    .line 127
    .line 128
    const/high16 v16, 0x180000

    .line 129
    .line 130
    or-int v6, v6, v16

    .line 131
    .line 132
    move-object/from16 v13, p6

    .line 133
    .line 134
    goto :goto_a

    .line 135
    :cond_9
    move-object/from16 v13, p6

    .line 136
    .line 137
    invoke-virtual {v9, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v16

    .line 141
    if-eqz v16, :cond_a

    .line 142
    .line 143
    const/high16 v16, 0x100000

    .line 144
    .line 145
    goto :goto_9

    .line 146
    :cond_a
    const/high16 v16, 0x80000

    .line 147
    .line 148
    :goto_9
    or-int v6, v6, v16

    .line 149
    .line 150
    :goto_a
    and-int/lit16 v12, v3, 0x80

    .line 151
    .line 152
    if-eqz v12, :cond_b

    .line 153
    .line 154
    const/high16 v17, 0xc00000

    .line 155
    .line 156
    or-int v6, v6, v17

    .line 157
    .line 158
    move-object/from16 v15, p7

    .line 159
    .line 160
    :goto_b
    move/from16 v25, v6

    .line 161
    .line 162
    goto :goto_d

    .line 163
    :cond_b
    move-object/from16 v15, p7

    .line 164
    .line 165
    invoke-virtual {v9, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v18

    .line 169
    if-eqz v18, :cond_c

    .line 170
    .line 171
    const/high16 v18, 0x800000

    .line 172
    .line 173
    goto :goto_c

    .line 174
    :cond_c
    const/high16 v18, 0x400000

    .line 175
    .line 176
    :goto_c
    or-int v6, v6, v18

    .line 177
    .line 178
    goto :goto_b

    .line 179
    :goto_d
    const v6, 0x492493

    .line 180
    .line 181
    .line 182
    and-int v6, v25, v6

    .line 183
    .line 184
    const v0, 0x492492

    .line 185
    .line 186
    .line 187
    if-ne v6, v0, :cond_e

    .line 188
    .line 189
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_d

    .line 194
    .line 195
    goto :goto_e

    .line 196
    :cond_d
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 197
    .line 198
    .line 199
    move-object v1, v5

    .line 200
    move v2, v8

    .line 201
    move-object v3, v11

    .line 202
    move-object v7, v13

    .line 203
    move-object v8, v15

    .line 204
    goto/16 :goto_21

    .line 205
    .line 206
    :cond_e
    :goto_e
    const/4 v0, 0x0

    .line 207
    if-eqz v4, :cond_f

    .line 208
    .line 209
    move-object v4, v0

    .line 210
    goto :goto_f

    .line 211
    :cond_f
    move-object v4, v5

    .line 212
    :goto_f
    const/4 v5, -0x1

    .line 213
    if-eqz v7, :cond_10

    .line 214
    .line 215
    move v6, v5

    .line 216
    goto :goto_10

    .line 217
    :cond_10
    move v6, v8

    .line 218
    :goto_10
    if-eqz v10, :cond_11

    .line 219
    .line 220
    move-object/from16 v18, v0

    .line 221
    .line 222
    goto :goto_11

    .line 223
    :cond_11
    move-object/from16 v18, v11

    .line 224
    .line 225
    :goto_11
    if-eqz v14, :cond_12

    .line 226
    .line 227
    move-object v13, v0

    .line 228
    :cond_12
    if-eqz v12, :cond_13

    .line 229
    .line 230
    move-object/from16 v30, v0

    .line 231
    .line 232
    goto :goto_12

    .line 233
    :cond_13
    move-object/from16 v30, v15

    .line 234
    .line 235
    :goto_12
    sget-object v19, LO0/i$a;->a:LO0/i$a;

    .line 236
    .line 237
    const v0, -0x7be9c02d

    .line 238
    .line 239
    .line 240
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 248
    .line 249
    if-ne v0, v7, :cond_14

    .line 250
    .line 251
    invoke-static {v9}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    :cond_14
    move-object/from16 v27, v0

    .line 256
    .line 257
    check-cast v27, LQ/k;

    .line 258
    .line 259
    const/4 v0, 0x0

    .line 260
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 261
    .line 262
    .line 263
    const v8, -0x7be9d6c5

    .line 264
    .line 265
    .line 266
    invoke-virtual {v9, v8}, Lz0/q;->P(I)V

    .line 267
    .line 268
    .line 269
    const/high16 v8, 0x380000

    .line 270
    .line 271
    and-int v8, v25, v8

    .line 272
    .line 273
    const/high16 v10, 0x100000

    .line 274
    .line 275
    if-ne v8, v10, :cond_15

    .line 276
    .line 277
    const/4 v8, 0x1

    .line 278
    goto :goto_13

    .line 279
    :cond_15
    move v8, v0

    .line 280
    :goto_13
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v10

    .line 284
    if-nez v8, :cond_16

    .line 285
    .line 286
    if-ne v10, v7, :cond_17

    .line 287
    .line 288
    :cond_16
    new-instance v10, LF7/c;

    .line 289
    .line 290
    const/16 v7, 0xa

    .line 291
    .line 292
    invoke-direct {v10, v13, v7}, LF7/c;-><init>(Ljava/lang/Object;I)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v9, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 296
    .line 297
    .line 298
    :cond_17
    move-object/from16 v31, v10

    .line 299
    .line 300
    check-cast v31, Loi/a;

    .line 301
    .line 302
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 303
    .line 304
    .line 305
    const/16 v28, 0x0

    .line 306
    .line 307
    const/16 v29, 0x0

    .line 308
    .line 309
    const/16 v32, 0x1bc

    .line 310
    .line 311
    move-object/from16 v26, v19

    .line 312
    .line 313
    invoke-static/range {v26 .. v32}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    sget-object v15, LS/e;->c:LS/e$l;

    .line 318
    .line 319
    sget-object v12, LO0/c$a;->m:LO0/e$a;

    .line 320
    .line 321
    invoke-static {v15, v12, v9, v0}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 322
    .line 323
    .line 324
    move-result-object v8

    .line 325
    iget-wide v10, v9, Lz0/q;->T:J

    .line 326
    .line 327
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 328
    .line 329
    .line 330
    move-result v10

    .line 331
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 332
    .line 333
    .line 334
    move-result-object v11

    .line 335
    invoke-static {v7, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 336
    .line 337
    .line 338
    move-result-object v7

    .line 339
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 340
    .line 341
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 342
    .line 343
    .line 344
    move-object/from16 v17, v13

    .line 345
    .line 346
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 347
    .line 348
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 349
    .line 350
    .line 351
    iget-boolean v14, v9, Lz0/q;->S:Z

    .line 352
    .line 353
    if-eqz v14, :cond_18

    .line 354
    .line 355
    invoke-virtual {v9, v13}, Lz0/q;->H(Loi/a;)V

    .line 356
    .line 357
    .line 358
    goto :goto_14

    .line 359
    :cond_18
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 360
    .line 361
    .line 362
    :goto_14
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 363
    .line 364
    invoke-static {v8, v14, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 365
    .line 366
    .line 367
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 368
    .line 369
    invoke-static {v11, v8, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 370
    .line 371
    .line 372
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 373
    .line 374
    .line 375
    move-result-object v10

    .line 376
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 377
    .line 378
    invoke-static {v9, v10, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 379
    .line 380
    .line 381
    sget-object v10, Lo1/g$a;->h:Lo1/g$a$a;

    .line 382
    .line 383
    invoke-static {v9, v10}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 384
    .line 385
    .line 386
    move-object/from16 p1, v15

    .line 387
    .line 388
    sget-object v15, Lo1/g$a;->d:Lo1/g$a$d;

    .line 389
    .line 390
    invoke-static {v7, v15, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 391
    .line 392
    .line 393
    const v7, -0x5f82bf80

    .line 394
    .line 395
    .line 396
    invoke-virtual {v9, v7}, Lz0/q;->P(I)V

    .line 397
    .line 398
    .line 399
    if-eqz v2, :cond_1a

    .line 400
    .line 401
    if-nez v4, :cond_19

    .line 402
    .line 403
    if-ne v6, v5, :cond_19

    .line 404
    .line 405
    sget v7, Lhb/a;->b:F

    .line 406
    .line 407
    :goto_15
    move/from16 v20, v7

    .line 408
    .line 409
    move-object v0, v8

    .line 410
    goto :goto_16

    .line 411
    :cond_19
    sget v7, Lhb/a;->b:F

    .line 412
    .line 413
    const/4 v5, 0x2

    .line 414
    int-to-float v0, v5

    .line 415
    mul-float/2addr v7, v0

    .line 416
    sget v0, Lhb/a;->a:F

    .line 417
    .line 418
    add-float/2addr v7, v0

    .line 419
    goto :goto_15

    .line 420
    :goto_16
    invoke-static {v9}, LRb/a;->c(Lz0/n;)J

    .line 421
    .line 422
    .line 423
    move-result-wide v7

    .line 424
    sget v22, Lhb/a;->b:F

    .line 425
    .line 426
    const/16 v21, 0x0

    .line 427
    .line 428
    const/16 v23, 0x0

    .line 429
    .line 430
    const/16 v24, 0xa

    .line 431
    .line 432
    invoke-static/range {v19 .. v24}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 433
    .line 434
    .line 435
    move-result-object v5

    .line 436
    move-object/from16 p6, v0

    .line 437
    .line 438
    move-object/from16 v1, v19

    .line 439
    .line 440
    const v0, 0x7f0701f0

    .line 441
    .line 442
    .line 443
    invoke-static {v9, v0}, LE1/M;->f(Lz0/n;I)F

    .line 444
    .line 445
    .line 446
    move-result v0

    .line 447
    invoke-static {v5, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 448
    .line 449
    .line 450
    move-result-object v5

    .line 451
    move-object v0, v11

    .line 452
    const/4 v11, 0x2

    .line 453
    move/from16 v19, v6

    .line 454
    .line 455
    const/4 v6, 0x0

    .line 456
    move-object/from16 v20, v10

    .line 457
    .line 458
    const/4 v10, 0x0

    .line 459
    move-object v2, v12

    .line 460
    move-object/from16 v12, p6

    .line 461
    .line 462
    move-object/from16 p6, v2

    .line 463
    .line 464
    move/from16 v2, v19

    .line 465
    .line 466
    move-object/from16 v19, v4

    .line 467
    .line 468
    move v4, v2

    .line 469
    move-object/from16 v2, v20

    .line 470
    .line 471
    invoke-static/range {v5 .. v11}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 472
    .line 473
    .line 474
    :goto_17
    const/4 v5, 0x0

    .line 475
    goto :goto_18

    .line 476
    :cond_1a
    move-object v2, v10

    .line 477
    move-object v0, v11

    .line 478
    move-object/from16 p6, v12

    .line 479
    .line 480
    move-object/from16 v1, v19

    .line 481
    .line 482
    move-object/from16 v19, v4

    .line 483
    .line 484
    move v4, v6

    .line 485
    move-object v12, v8

    .line 486
    goto :goto_17

    .line 487
    :goto_18
    invoke-virtual {v9, v5}, Lz0/q;->Y(Z)V

    .line 488
    .line 489
    .line 490
    const/high16 v5, 0x3f800000    # 1.0f

    .line 491
    .line 492
    invoke-static {v1, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 493
    .line 494
    .line 495
    move-result-object v6

    .line 496
    sget v7, Lhb/a;->e:F

    .line 497
    .line 498
    const/4 v8, 0x0

    .line 499
    const/4 v10, 0x2

    .line 500
    invoke-static {v6, v7, v8, v10}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 501
    .line 502
    .line 503
    move-result-object v6

    .line 504
    sget v7, Lhb/a;->b:F

    .line 505
    .line 506
    sget v8, Lhb/a;->c:F

    .line 507
    .line 508
    invoke-static {v6, v7, v8}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 509
    .line 510
    .line 511
    move-result-object v6

    .line 512
    sget-object v8, LO0/c$a;->k:LO0/e$b;

    .line 513
    .line 514
    sget-object v10, LS/e;->a:LS/e$k;

    .line 515
    .line 516
    const/16 v11, 0x30

    .line 517
    .line 518
    invoke-static {v10, v8, v9, v11}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 519
    .line 520
    .line 521
    move-result-object v8

    .line 522
    move-object v10, v12

    .line 523
    iget-wide v11, v9, Lz0/q;->T:J

    .line 524
    .line 525
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 526
    .line 527
    .line 528
    move-result v11

    .line 529
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 530
    .line 531
    .line 532
    move-result-object v12

    .line 533
    invoke-static {v6, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 534
    .line 535
    .line 536
    move-result-object v6

    .line 537
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 538
    .line 539
    .line 540
    iget-boolean v5, v9, Lz0/q;->S:Z

    .line 541
    .line 542
    if-eqz v5, :cond_1b

    .line 543
    .line 544
    invoke-virtual {v9, v13}, Lz0/q;->H(Loi/a;)V

    .line 545
    .line 546
    .line 547
    goto :goto_19

    .line 548
    :cond_1b
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 549
    .line 550
    .line 551
    :goto_19
    invoke-static {v8, v14, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 552
    .line 553
    .line 554
    invoke-static {v12, v10, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 555
    .line 556
    .line 557
    invoke-static {v11, v9, v0, v9, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 558
    .line 559
    .line 560
    invoke-static {v6, v15, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 561
    .line 562
    .line 563
    const/4 v5, -0x1

    .line 564
    if-eq v4, v5, :cond_1c

    .line 565
    .line 566
    const v5, 0x33bcfb3c

    .line 567
    .line 568
    .line 569
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 570
    .line 571
    .line 572
    sget v5, Lhb/a;->a:F

    .line 573
    .line 574
    invoke-static {v1, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 575
    .line 576
    .line 577
    move-result-object v5

    .line 578
    shr-int/lit8 v6, v25, 0x3

    .line 579
    .line 580
    and-int/lit8 v6, v6, 0xe

    .line 581
    .line 582
    invoke-static {v4, v9, v6}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 583
    .line 584
    .line 585
    move-result-object v6

    .line 586
    move-object/from16 v21, v9

    .line 587
    .line 588
    sget-wide v8, LV0/y;->i:J

    .line 589
    .line 590
    const/4 v12, 0x0

    .line 591
    move v11, v7

    .line 592
    move-object v7, v5

    .line 593
    move-object v5, v6

    .line 594
    const/4 v6, 0x0

    .line 595
    move/from16 v16, v11

    .line 596
    .line 597
    const/16 v11, 0xdb8

    .line 598
    .line 599
    move-object/from16 v33, p6

    .line 600
    .line 601
    move-object/from16 v34, v10

    .line 602
    .line 603
    move-object/from16 p6, v13

    .line 604
    .line 605
    move/from16 v13, v16

    .line 606
    .line 607
    move-object/from16 v10, v21

    .line 608
    .line 609
    const/16 v16, 0x30

    .line 610
    .line 611
    invoke-static/range {v5 .. v12}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 612
    .line 613
    .line 614
    move-object v9, v10

    .line 615
    invoke-static {v1, v13}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 616
    .line 617
    .line 618
    move-result-object v5

    .line 619
    invoke-static {v5, v9}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 620
    .line 621
    .line 622
    const/4 v5, 0x0

    .line 623
    invoke-virtual {v9, v5}, Lz0/q;->Y(Z)V

    .line 624
    .line 625
    .line 626
    move-object/from16 v35, p1

    .line 627
    .line 628
    move-object/from16 v36, p6

    .line 629
    .line 630
    move/from16 v21, v4

    .line 631
    .line 632
    move-object/from16 v37, v14

    .line 633
    .line 634
    move-object/from16 v38, v15

    .line 635
    .line 636
    move/from16 v26, v16

    .line 637
    .line 638
    move-object/from16 v27, v17

    .line 639
    .line 640
    move-object/from16 v29, v18

    .line 641
    .line 642
    move-object/from16 v28, v19

    .line 643
    .line 644
    :goto_1a
    const/high16 v4, 0x3f800000    # 1.0f

    .line 645
    .line 646
    goto/16 :goto_1b

    .line 647
    .line 648
    :cond_1c
    move-object/from16 v33, p6

    .line 649
    .line 650
    move-object/from16 v34, v10

    .line 651
    .line 652
    move-object/from16 p6, v13

    .line 653
    .line 654
    const/16 v16, 0x30

    .line 655
    .line 656
    move v13, v7

    .line 657
    if-eqz v19, :cond_1d

    .line 658
    .line 659
    const v5, 0x33c3beff

    .line 660
    .line 661
    .line 662
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 663
    .line 664
    .line 665
    sget v5, Lhb/a;->a:F

    .line 666
    .line 667
    invoke-static {v1, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 668
    .line 669
    .line 670
    move-result-object v5

    .line 671
    sget-object v6, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 672
    .line 673
    invoke-virtual {v6}, Lj7/a;->a()Ljava/lang/String;

    .line 674
    .line 675
    .line 676
    move-result-object v11

    .line 677
    move-object/from16 v21, v9

    .line 678
    .line 679
    sget-object v9, La0/h;->a:La0/g;

    .line 680
    .line 681
    shl-int/lit8 v6, v25, 0x3

    .line 682
    .line 683
    and-int/lit8 v6, v6, 0x70

    .line 684
    .line 685
    or-int/lit16 v6, v6, 0xc06

    .line 686
    .line 687
    shl-int/lit8 v7, v25, 0xf

    .line 688
    .line 689
    const/high16 v8, 0x1c00000

    .line 690
    .line 691
    and-int/2addr v7, v8

    .line 692
    or-int/2addr v6, v7

    .line 693
    move-object v7, v15

    .line 694
    const v15, 0x7f080785

    .line 695
    .line 696
    .line 697
    move/from16 v8, v16

    .line 698
    .line 699
    const/16 v16, 0x0

    .line 700
    .line 701
    move-object v10, v7

    .line 702
    const/4 v7, 0x0

    .line 703
    move v12, v8

    .line 704
    const/high16 v8, 0x3f800000    # 1.0f

    .line 705
    .line 706
    move-object/from16 v20, v10

    .line 707
    .line 708
    const/4 v10, 0x0

    .line 709
    move/from16 v22, v13

    .line 710
    .line 711
    const/4 v13, 0x0

    .line 712
    move-object/from16 v23, v14

    .line 713
    .line 714
    const/4 v14, 0x0

    .line 715
    move/from16 v24, v12

    .line 716
    .line 717
    move-object/from16 v12, v18

    .line 718
    .line 719
    move/from16 v18, v6

    .line 720
    .line 721
    move-object/from16 v6, v19

    .line 722
    .line 723
    const/16 v19, 0x6

    .line 724
    .line 725
    move-object/from16 v26, v20

    .line 726
    .line 727
    const/16 v20, 0xb24

    .line 728
    .line 729
    move-object/from16 v35, p1

    .line 730
    .line 731
    move-object/from16 v36, p6

    .line 732
    .line 733
    move-object/from16 v27, v17

    .line 734
    .line 735
    move-object/from16 v17, v21

    .line 736
    .line 737
    move-object/from16 v37, v23

    .line 738
    .line 739
    move-object/from16 v38, v26

    .line 740
    .line 741
    move/from16 v21, v4

    .line 742
    .line 743
    move/from16 v4, v22

    .line 744
    .line 745
    move/from16 v26, v24

    .line 746
    .line 747
    invoke-static/range {v5 .. v20}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 748
    .line 749
    .line 750
    move-object/from16 v28, v6

    .line 751
    .line 752
    move-object/from16 v29, v12

    .line 753
    .line 754
    move-object/from16 v9, v17

    .line 755
    .line 756
    invoke-static {v1, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 757
    .line 758
    .line 759
    move-result-object v4

    .line 760
    invoke-static {v4, v9}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 761
    .line 762
    .line 763
    const/4 v5, 0x0

    .line 764
    invoke-virtual {v9, v5}, Lz0/q;->Y(Z)V

    .line 765
    .line 766
    .line 767
    goto :goto_1a

    .line 768
    :cond_1d
    move-object/from16 v35, p1

    .line 769
    .line 770
    move-object/from16 v36, p6

    .line 771
    .line 772
    move/from16 v21, v4

    .line 773
    .line 774
    move-object/from16 v37, v14

    .line 775
    .line 776
    move-object/from16 v38, v15

    .line 777
    .line 778
    move/from16 v26, v16

    .line 779
    .line 780
    move-object/from16 v27, v17

    .line 781
    .line 782
    move-object/from16 v29, v18

    .line 783
    .line 784
    move-object/from16 v28, v19

    .line 785
    .line 786
    const/4 v5, 0x0

    .line 787
    const v4, 0x33cc16f8

    .line 788
    .line 789
    .line 790
    invoke-virtual {v9, v4}, Lz0/q;->P(I)V

    .line 791
    .line 792
    .line 793
    invoke-virtual {v9, v5}, Lz0/q;->Y(Z)V

    .line 794
    .line 795
    .line 796
    goto/16 :goto_1a

    .line 797
    .line 798
    :goto_1b
    float-to-double v5, v4

    .line 799
    const-wide/16 v7, 0x0

    .line 800
    .line 801
    cmpl-double v5, v5, v7

    .line 802
    .line 803
    if-lez v5, :cond_1e

    .line 804
    .line 805
    goto :goto_1c

    .line 806
    :cond_1e
    const-string v5, "invalid weight; must be greater than zero"

    .line 807
    .line 808
    invoke-static {v5}, LT/a;->a(Ljava/lang/String;)V

    .line 809
    .line 810
    .line 811
    :goto_1c
    new-instance v5, LS/x0;

    .line 812
    .line 813
    const/4 v6, 0x1

    .line 814
    invoke-direct {v5, v4, v6}, LS/x0;-><init>(FZ)V

    .line 815
    .line 816
    .line 817
    move-object/from16 v8, v33

    .line 818
    .line 819
    move-object/from16 v7, v35

    .line 820
    .line 821
    const/4 v4, 0x0

    .line 822
    invoke-static {v7, v8, v9, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 823
    .line 824
    .line 825
    move-result-object v7

    .line 826
    iget-wide v10, v9, Lz0/q;->T:J

    .line 827
    .line 828
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 829
    .line 830
    .line 831
    move-result v8

    .line 832
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 833
    .line 834
    .line 835
    move-result-object v10

    .line 836
    invoke-static {v5, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 837
    .line 838
    .line 839
    move-result-object v5

    .line 840
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 841
    .line 842
    .line 843
    iget-boolean v11, v9, Lz0/q;->S:Z

    .line 844
    .line 845
    if-eqz v11, :cond_1f

    .line 846
    .line 847
    move-object/from16 v11, v36

    .line 848
    .line 849
    invoke-virtual {v9, v11}, Lz0/q;->H(Loi/a;)V

    .line 850
    .line 851
    .line 852
    :goto_1d
    move-object/from16 v11, v37

    .line 853
    .line 854
    goto :goto_1e

    .line 855
    :cond_1f
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 856
    .line 857
    .line 858
    goto :goto_1d

    .line 859
    :goto_1e
    invoke-static {v7, v11, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 860
    .line 861
    .line 862
    move-object/from16 v12, v34

    .line 863
    .line 864
    invoke-static {v10, v12, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 865
    .line 866
    .line 867
    invoke-static {v8, v9, v0, v9, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 868
    .line 869
    .line 870
    move-object/from16 v7, v38

    .line 871
    .line 872
    invoke-static {v5, v7, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 873
    .line 874
    .line 875
    const v0, -0x361f18c5

    .line 876
    .line 877
    .line 878
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 879
    .line 880
    .line 881
    if-eqz p3, :cond_20

    .line 882
    .line 883
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 884
    .line 885
    invoke-virtual {v9, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 886
    .line 887
    .line 888
    move-result-object v0

    .line 889
    check-cast v0, Lbc/g;

    .line 890
    .line 891
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 892
    .line 893
    invoke-virtual {v0, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 894
    .line 895
    .line 896
    move-result-object v20

    .line 897
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 898
    .line 899
    invoke-virtual {v9, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 900
    .line 901
    .line 902
    move-result-object v0

    .line 903
    check-cast v0, Lbc/a;

    .line 904
    .line 905
    iget-wide v7, v0, Lbc/a;->z:J

    .line 906
    .line 907
    shr-int/lit8 v0, v25, 0x9

    .line 908
    .line 909
    and-int/lit8 v22, v0, 0xe

    .line 910
    .line 911
    const/16 v18, 0x0

    .line 912
    .line 913
    const/16 v19, 0x0

    .line 914
    .line 915
    move-object v0, v1

    .line 916
    const/4 v1, 0x0

    .line 917
    move v2, v4

    .line 918
    const-wide/16 v4, 0x0

    .line 919
    .line 920
    move v10, v6

    .line 921
    const/4 v6, 0x0

    .line 922
    move-wide/from16 v39, v7

    .line 923
    .line 924
    move v8, v2

    .line 925
    move-wide/from16 v2, v39

    .line 926
    .line 927
    const/4 v7, 0x0

    .line 928
    move v11, v8

    .line 929
    const/4 v8, 0x0

    .line 930
    move-object/from16 v17, v9

    .line 931
    .line 932
    move v12, v10

    .line 933
    const-wide/16 v9, 0x0

    .line 934
    .line 935
    move v13, v11

    .line 936
    const/4 v11, 0x0

    .line 937
    move v14, v12

    .line 938
    const/4 v12, 0x0

    .line 939
    move v15, v13

    .line 940
    move/from16 v16, v14

    .line 941
    .line 942
    const-wide/16 v13, 0x0

    .line 943
    .line 944
    move/from16 v23, v15

    .line 945
    .line 946
    const/4 v15, 0x2

    .line 947
    move/from16 v24, v16

    .line 948
    .line 949
    const/16 v16, 0x0

    .line 950
    .line 951
    move/from16 v31, v21

    .line 952
    .line 953
    move-object/from16 v21, v17

    .line 954
    .line 955
    const/16 v17, 0x1

    .line 956
    .line 957
    move/from16 v32, v23

    .line 958
    .line 959
    const/16 v23, 0x6180

    .line 960
    .line 961
    move/from16 v33, v24

    .line 962
    .line 963
    const v24, 0x1affa

    .line 964
    .line 965
    .line 966
    move-object/from16 v32, v0

    .line 967
    .line 968
    move-object/from16 v0, p3

    .line 969
    .line 970
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 971
    .line 972
    .line 973
    move-object/from16 v9, v21

    .line 974
    .line 975
    const/4 v0, 0x0

    .line 976
    goto :goto_1f

    .line 977
    :cond_20
    move-object/from16 v32, v1

    .line 978
    .line 979
    move/from16 v31, v21

    .line 980
    .line 981
    move v0, v4

    .line 982
    :goto_1f
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 983
    .line 984
    .line 985
    const v1, -0x361ee7cd

    .line 986
    .line 987
    .line 988
    invoke-virtual {v9, v1}, Lz0/q;->P(I)V

    .line 989
    .line 990
    .line 991
    if-eqz p4, :cond_21

    .line 992
    .line 993
    sget v21, Lhb/a;->d:F

    .line 994
    .line 995
    const/16 v22, 0x0

    .line 996
    .line 997
    const/16 v23, 0x0

    .line 998
    .line 999
    const/16 v20, 0x0

    .line 1000
    .line 1001
    const/16 v24, 0xd

    .line 1002
    .line 1003
    move-object/from16 v19, v32

    .line 1004
    .line 1005
    invoke-static/range {v19 .. v24}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v1

    .line 1009
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 1010
    .line 1011
    invoke-virtual {v9, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v2

    .line 1015
    check-cast v2, Lbc/g;

    .line 1016
    .line 1017
    iget-object v2, v2, Lbc/g;->w:Lg8/a;

    .line 1018
    .line 1019
    invoke-virtual {v2, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v20

    .line 1023
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 1024
    .line 1025
    invoke-virtual {v9, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v2

    .line 1029
    check-cast v2, Lbc/a;

    .line 1030
    .line 1031
    iget-wide v2, v2, Lbc/a;->A:J

    .line 1032
    .line 1033
    shr-int/lit8 v4, v25, 0xc

    .line 1034
    .line 1035
    and-int/lit8 v4, v4, 0xe

    .line 1036
    .line 1037
    or-int/lit8 v22, v4, 0x30

    .line 1038
    .line 1039
    const/16 v18, 0x0

    .line 1040
    .line 1041
    const/16 v19, 0x0

    .line 1042
    .line 1043
    const-wide/16 v4, 0x0

    .line 1044
    .line 1045
    const/4 v6, 0x0

    .line 1046
    const/4 v7, 0x0

    .line 1047
    const/4 v8, 0x0

    .line 1048
    move-object/from16 v21, v9

    .line 1049
    .line 1050
    const-wide/16 v9, 0x0

    .line 1051
    .line 1052
    const/4 v11, 0x0

    .line 1053
    const/4 v12, 0x0

    .line 1054
    const-wide/16 v13, 0x0

    .line 1055
    .line 1056
    const/4 v15, 0x2

    .line 1057
    const/16 v16, 0x0

    .line 1058
    .line 1059
    const/16 v17, 0x0

    .line 1060
    .line 1061
    const/16 v23, 0x180

    .line 1062
    .line 1063
    const v24, 0x1eff8

    .line 1064
    .line 1065
    .line 1066
    move-object/from16 v0, p4

    .line 1067
    .line 1068
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 1069
    .line 1070
    .line 1071
    move-object/from16 v9, v21

    .line 1072
    .line 1073
    const/4 v5, 0x0

    .line 1074
    goto :goto_20

    .line 1075
    :cond_21
    move v5, v0

    .line 1076
    :goto_20
    invoke-virtual {v9, v5}, Lz0/q;->Y(Z)V

    .line 1077
    .line 1078
    .line 1079
    const/4 v6, 0x1

    .line 1080
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 1081
    .line 1082
    .line 1083
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 1084
    .line 1085
    .line 1086
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 1087
    .line 1088
    .line 1089
    move-object/from16 v7, v27

    .line 1090
    .line 1091
    move-object/from16 v1, v28

    .line 1092
    .line 1093
    move-object/from16 v3, v29

    .line 1094
    .line 1095
    move-object/from16 v8, v30

    .line 1096
    .line 1097
    move/from16 v2, v31

    .line 1098
    .line 1099
    :goto_21
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v11

    .line 1103
    if-eqz v11, :cond_22

    .line 1104
    .line 1105
    new-instance v0, Lhb/f;

    .line 1106
    .line 1107
    move-object/from16 v4, p3

    .line 1108
    .line 1109
    move-object/from16 v5, p4

    .line 1110
    .line 1111
    move/from16 v6, p5

    .line 1112
    .line 1113
    move/from16 v9, p9

    .line 1114
    .line 1115
    move/from16 v10, p10

    .line 1116
    .line 1117
    invoke-direct/range {v0 .. v10}, Lhb/f;-><init>(Ljava/lang/String;ILV0/y;Ljava/lang/String;Ljava/lang/String;ZLoi/a;Loi/a;II)V

    .line 1118
    .line 1119
    .line 1120
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 1121
    .line 1122
    :cond_22
    return-void
.end method

.method public static final b(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Loi/p;Loi/p;Lz0/n;I)V
    .locals 16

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
    move-object/from16 v5, p4

    .line 10
    .line 11
    const-string v0, "creditItems"

    .line 12
    .line 13
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "onCreditArtistClicked"

    .line 17
    .line 18
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "onCreditArtistLongClicked"

    .line 22
    .line 23
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const v0, -0x2ebf165e

    .line 27
    .line 28
    .line 29
    move-object/from16 v6, p5

    .line 30
    .line 31
    invoke-interface {v6, v0}, Lz0/n;->i(I)Lz0/q;

    .line 32
    .line 33
    .line 34
    move-result-object v13

    .line 35
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    const/4 v0, 0x4

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v0, 0x2

    .line 44
    :goto_0
    or-int v0, p6, v0

    .line 45
    .line 46
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_1

    .line 51
    .line 52
    const/16 v6, 0x20

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    const/16 v6, 0x10

    .line 56
    .line 57
    :goto_1
    or-int/2addr v0, v6

    .line 58
    invoke-virtual {v13, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_2

    .line 63
    .line 64
    const/16 v6, 0x100

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    const/16 v6, 0x80

    .line 68
    .line 69
    :goto_2
    or-int/2addr v0, v6

    .line 70
    invoke-virtual {v13, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-eqz v6, :cond_3

    .line 75
    .line 76
    const/16 v6, 0x800

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_3
    const/16 v6, 0x400

    .line 80
    .line 81
    :goto_3
    or-int/2addr v0, v6

    .line 82
    invoke-virtual {v13, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_4

    .line 87
    .line 88
    const/16 v6, 0x4000

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_4
    const/16 v6, 0x2000

    .line 92
    .line 93
    :goto_4
    or-int/2addr v0, v6

    .line 94
    and-int/lit16 v0, v0, 0x2493

    .line 95
    .line 96
    const/16 v6, 0x2492

    .line 97
    .line 98
    if-ne v0, v6, :cond_6

    .line 99
    .line 100
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_5

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_5
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 108
    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_6
    :goto_5
    new-instance v0, Lhb/g;

    .line 112
    .line 113
    invoke-direct {v0, v1}, Lhb/g;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    const v6, -0x5ecca2af

    .line 117
    .line 118
    .line 119
    const/4 v7, 0x1

    .line 120
    invoke-static {v6, v7, v0, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    new-instance v6, Lhb/h;

    .line 125
    .line 126
    invoke-direct {v6, v2}, Lhb/h;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    const v8, 0x6dcda5b0

    .line 130
    .line 131
    .line 132
    invoke-static {v8, v7, v6, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 133
    .line 134
    .line 135
    move-result-object v8

    .line 136
    new-instance v6, Lhb/i;

    .line 137
    .line 138
    invoke-direct {v6, v3, v4, v5}, Lhb/i;-><init>(Ljava/util/ArrayList;Loi/p;Loi/p;)V

    .line 139
    .line 140
    .line 141
    const v9, 0x3a67ee0f

    .line 142
    .line 143
    .line 144
    invoke-static {v9, v7, v6, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 145
    .line 146
    .line 147
    move-result-object v9

    .line 148
    const-wide/16 v10, 0x0

    .line 149
    .line 150
    const/4 v12, 0x0

    .line 151
    const/4 v6, 0x0

    .line 152
    const/16 v14, 0xdb0

    .line 153
    .line 154
    const/16 v15, 0x31

    .line 155
    .line 156
    move-object v7, v0

    .line 157
    invoke-static/range {v6 .. v15}, LSb/K2;->a(LO0/i;Loi/p;Loi/p;LH0/h;JZLz0/n;II)V

    .line 158
    .line 159
    .line 160
    :goto_6
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    if-eqz v7, :cond_7

    .line 165
    .line 166
    new-instance v0, Lhb/b;

    .line 167
    .line 168
    move/from16 v6, p6

    .line 169
    .line 170
    invoke-direct/range {v0 .. v6}, Lhb/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Loi/p;Loi/p;I)V

    .line 171
    .line 172
    .line 173
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 174
    .line 175
    :cond_7
    return-void
.end method

.method public static final c(Ljava/util/ArrayList;Loi/p;Loi/p;Lz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    const v4, 0x1a14dd05

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p3

    .line 13
    .line 14
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v13

    .line 18
    invoke-virtual {v13, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    const/4 v4, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v4, 0x2

    .line 27
    :goto_0
    or-int/2addr v4, v3

    .line 28
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    const/16 v6, 0x20

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    move v5, v6

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v5, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v4, v5

    .line 41
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const/16 v7, 0x100

    .line 46
    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    move v5, v7

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v5, 0x80

    .line 52
    .line 53
    :goto_2
    or-int/2addr v4, v5

    .line 54
    and-int/lit16 v5, v4, 0x93

    .line 55
    .line 56
    const/16 v8, 0x92

    .line 57
    .line 58
    if-ne v5, v8, :cond_4

    .line 59
    .line 60
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-nez v5, :cond_3

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_3
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 68
    .line 69
    .line 70
    goto/16 :goto_c

    .line 71
    .line 72
    :cond_4
    :goto_3
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 73
    .line 74
    sget-object v8, LS/e;->c:LS/e$l;

    .line 75
    .line 76
    sget-object v9, LO0/c$a;->m:LO0/e$a;

    .line 77
    .line 78
    const/4 v10, 0x0

    .line 79
    invoke-static {v8, v9, v13, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    iget-wide v11, v13, Lz0/q;->T:J

    .line 84
    .line 85
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 90
    .line 91
    .line 92
    move-result-object v11

    .line 93
    invoke-static {v5, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 98
    .line 99
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 103
    .line 104
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 105
    .line 106
    .line 107
    iget-boolean v14, v13, Lz0/q;->S:Z

    .line 108
    .line 109
    if-eqz v14, :cond_5

    .line 110
    .line 111
    invoke-virtual {v13, v12}, Lz0/q;->H(Loi/a;)V

    .line 112
    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_5
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 116
    .line 117
    .line 118
    :goto_4
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 119
    .line 120
    invoke-static {v8, v12, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 121
    .line 122
    .line 123
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 124
    .line 125
    invoke-static {v11, v8, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 133
    .line 134
    invoke-static {v13, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 135
    .line 136
    .line 137
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 138
    .line 139
    invoke-static {v13, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 140
    .line 141
    .line 142
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 143
    .line 144
    invoke-static {v5, v8, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 145
    .line 146
    .line 147
    const v5, 0x59f4a0cf

    .line 148
    .line 149
    .line 150
    invoke-virtual {v13, v5}, Lz0/q;->P(I)V

    .line 151
    .line 152
    .line 153
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    .line 156
    move-result-object v16

    .line 157
    move v5, v10

    .line 158
    :goto_5
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 159
    .line 160
    .line 161
    move-result v8

    .line 162
    if-eqz v8, :cond_13

    .line 163
    .line 164
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    add-int/lit8 v17, v5, 0x1

    .line 169
    .line 170
    if-ltz v5, :cond_12

    .line 171
    .line 172
    check-cast v8, Lib/b;

    .line 173
    .line 174
    instance-of v11, v8, Lib/b$c;

    .line 175
    .line 176
    if-eqz v11, :cond_d

    .line 177
    .line 178
    const v11, 0x54228a2f

    .line 179
    .line 180
    .line 181
    invoke-virtual {v13, v11}, Lz0/q;->P(I)V

    .line 182
    .line 183
    .line 184
    move-object v11, v8

    .line 185
    check-cast v11, Lib/b$c;

    .line 186
    .line 187
    iget-object v12, v11, Lib/b$c;->d:Ljava/lang/String;

    .line 188
    .line 189
    if-eqz v5, :cond_6

    .line 190
    .line 191
    const/4 v14, 0x1

    .line 192
    goto :goto_6

    .line 193
    :cond_6
    move v14, v10

    .line 194
    :goto_6
    const v15, 0x1b7d26ab

    .line 195
    .line 196
    .line 197
    invoke-virtual {v13, v15}, Lz0/q;->P(I)V

    .line 198
    .line 199
    .line 200
    and-int/lit8 v15, v4, 0x70

    .line 201
    .line 202
    if-ne v15, v6, :cond_7

    .line 203
    .line 204
    const/4 v15, 0x1

    .line 205
    goto :goto_7

    .line 206
    :cond_7
    move v15, v10

    .line 207
    :goto_7
    invoke-virtual {v13, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v18

    .line 211
    or-int v15, v15, v18

    .line 212
    .line 213
    invoke-virtual {v13, v5}, Lz0/q;->e(I)Z

    .line 214
    .line 215
    .line 216
    move-result v18

    .line 217
    or-int v15, v15, v18

    .line 218
    .line 219
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 224
    .line 225
    if-nez v15, :cond_8

    .line 226
    .line 227
    if-ne v6, v9, :cond_9

    .line 228
    .line 229
    :cond_8
    new-instance v6, Lhb/c;

    .line 230
    .line 231
    move-object v15, v8

    .line 232
    check-cast v15, Lib/b$c;

    .line 233
    .line 234
    invoke-direct {v6, v1, v15, v5}, Lhb/c;-><init>(Loi/p;Lib/b$c;I)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v13, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    :cond_9
    check-cast v6, Loi/a;

    .line 241
    .line 242
    invoke-virtual {v13, v10}, Lz0/q;->Y(Z)V

    .line 243
    .line 244
    .line 245
    const v15, 0x1b7d396f

    .line 246
    .line 247
    .line 248
    invoke-virtual {v13, v15}, Lz0/q;->P(I)V

    .line 249
    .line 250
    .line 251
    and-int/lit16 v15, v4, 0x380

    .line 252
    .line 253
    if-ne v15, v7, :cond_a

    .line 254
    .line 255
    const/16 v18, 0x1

    .line 256
    .line 257
    goto :goto_8

    .line 258
    :cond_a
    move/from16 v18, v10

    .line 259
    .line 260
    :goto_8
    invoke-virtual {v13, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v15

    .line 264
    or-int v15, v18, v15

    .line 265
    .line 266
    invoke-virtual {v13, v5}, Lz0/q;->e(I)Z

    .line 267
    .line 268
    .line 269
    move-result v18

    .line 270
    or-int v15, v15, v18

    .line 271
    .line 272
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v7

    .line 276
    if-nez v15, :cond_b

    .line 277
    .line 278
    if-ne v7, v9, :cond_c

    .line 279
    .line 280
    :cond_b
    new-instance v7, Lhb/d;

    .line 281
    .line 282
    check-cast v8, Lib/b$c;

    .line 283
    .line 284
    invoke-direct {v7, v2, v8, v5}, Lhb/d;-><init>(Loi/p;Lib/b$c;I)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v13, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    :cond_c
    check-cast v7, Loi/a;

    .line 291
    .line 292
    invoke-virtual {v13, v10}, Lz0/q;->Y(Z)V

    .line 293
    .line 294
    .line 295
    const/4 v15, 0x2

    .line 296
    move-object v5, v6

    .line 297
    const/4 v6, 0x0

    .line 298
    move-object v8, v5

    .line 299
    move-object v5, v12

    .line 300
    move-object v12, v7

    .line 301
    iget-object v7, v11, Lib/b$c;->e:LV0/y;

    .line 302
    .line 303
    move-object v9, v8

    .line 304
    iget-object v8, v11, Lib/b$c;->f:Ljava/lang/String;

    .line 305
    .line 306
    iget-object v11, v11, Lib/b$c;->g:Ljava/lang/String;

    .line 307
    .line 308
    move/from16 v18, v10

    .line 309
    .line 310
    move v10, v14

    .line 311
    const/4 v14, 0x0

    .line 312
    move-object/from16 v19, v11

    .line 313
    .line 314
    move-object v11, v9

    .line 315
    move-object/from16 v9, v19

    .line 316
    .line 317
    move/from16 v20, v4

    .line 318
    .line 319
    move/from16 v4, v18

    .line 320
    .line 321
    const/16 v19, 0x20

    .line 322
    .line 323
    const/16 v21, 0x100

    .line 324
    .line 325
    invoke-static/range {v5 .. v15}, Lhb/j;->a(Ljava/lang/String;ILV0/y;Ljava/lang/String;Ljava/lang/String;ZLoi/a;Loi/a;Lz0/n;II)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 329
    .line 330
    .line 331
    goto :goto_b

    .line 332
    :cond_d
    move/from16 v20, v4

    .line 333
    .line 334
    move/from16 v19, v6

    .line 335
    .line 336
    move/from16 v21, v7

    .line 337
    .line 338
    move v4, v10

    .line 339
    instance-of v6, v8, Lib/b$b;

    .line 340
    .line 341
    if-eqz v6, :cond_f

    .line 342
    .line 343
    const v6, 0x542ce189

    .line 344
    .line 345
    .line 346
    invoke-virtual {v13, v6}, Lz0/q;->P(I)V

    .line 347
    .line 348
    .line 349
    check-cast v8, Lib/b$b;

    .line 350
    .line 351
    iget v6, v8, Lib/b$b;->a:I

    .line 352
    .line 353
    iget v7, v8, Lib/b$b;->b:I

    .line 354
    .line 355
    invoke-static {v13, v7}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v7

    .line 359
    iget v8, v8, Lib/b$b;->c:I

    .line 360
    .line 361
    invoke-static {v13, v8}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v9

    .line 365
    if-eqz v5, :cond_e

    .line 366
    .line 367
    const/4 v10, 0x1

    .line 368
    goto :goto_9

    .line 369
    :cond_e
    move v10, v4

    .line 370
    :goto_9
    const/4 v11, 0x0

    .line 371
    const/4 v12, 0x0

    .line 372
    const/4 v5, 0x0

    .line 373
    move-object v8, v7

    .line 374
    const/4 v7, 0x0

    .line 375
    const/4 v14, 0x0

    .line 376
    const/16 v15, 0xc5

    .line 377
    .line 378
    invoke-static/range {v5 .. v15}, Lhb/j;->a(Ljava/lang/String;ILV0/y;Ljava/lang/String;Ljava/lang/String;ZLoi/a;Loi/a;Lz0/n;II)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 382
    .line 383
    .line 384
    goto :goto_b

    .line 385
    :cond_f
    instance-of v6, v8, Lib/b$a;

    .line 386
    .line 387
    if-eqz v6, :cond_11

    .line 388
    .line 389
    const v6, 0x5432866d

    .line 390
    .line 391
    .line 392
    invoke-virtual {v13, v6}, Lz0/q;->P(I)V

    .line 393
    .line 394
    .line 395
    check-cast v8, Lib/b$a;

    .line 396
    .line 397
    iget-object v6, v8, Lib/b$a;->b:Ljava/lang/String;

    .line 398
    .line 399
    if-eqz v5, :cond_10

    .line 400
    .line 401
    const/4 v10, 0x1

    .line 402
    goto :goto_a

    .line 403
    :cond_10
    move v10, v4

    .line 404
    :goto_a
    const/4 v11, 0x0

    .line 405
    const/4 v12, 0x0

    .line 406
    const/4 v5, 0x0

    .line 407
    move-object v7, v6

    .line 408
    const/4 v6, 0x0

    .line 409
    move-object v9, v7

    .line 410
    const/4 v7, 0x0

    .line 411
    iget-object v8, v8, Lib/b$a;->c:Ljava/lang/String;

    .line 412
    .line 413
    const/4 v14, 0x0

    .line 414
    const/16 v15, 0xc7

    .line 415
    .line 416
    move-object/from16 v22, v9

    .line 417
    .line 418
    move-object v9, v8

    .line 419
    move-object/from16 v8, v22

    .line 420
    .line 421
    invoke-static/range {v5 .. v15}, Lhb/j;->a(Ljava/lang/String;ILV0/y;Ljava/lang/String;Ljava/lang/String;ZLoi/a;Loi/a;Lz0/n;II)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 425
    .line 426
    .line 427
    :goto_b
    move v10, v4

    .line 428
    move/from16 v5, v17

    .line 429
    .line 430
    move/from16 v6, v19

    .line 431
    .line 432
    move/from16 v4, v20

    .line 433
    .line 434
    move/from16 v7, v21

    .line 435
    .line 436
    goto/16 :goto_5

    .line 437
    .line 438
    :cond_11
    const v0, 0x1b7cf6d2

    .line 439
    .line 440
    .line 441
    invoke-static {v0, v13, v4}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    throw v0

    .line 446
    :cond_12
    invoke-static {}, Lbi/o;->z()V

    .line 447
    .line 448
    .line 449
    const/4 v0, 0x0

    .line 450
    throw v0

    .line 451
    :cond_13
    move v4, v10

    .line 452
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 453
    .line 454
    .line 455
    const/4 v4, 0x1

    .line 456
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 457
    .line 458
    .line 459
    :goto_c
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 460
    .line 461
    .line 462
    move-result-object v4

    .line 463
    if-eqz v4, :cond_14

    .line 464
    .line 465
    new-instance v5, Lhb/e;

    .line 466
    .line 467
    invoke-direct {v5, v0, v1, v2, v3}, Lhb/e;-><init>(Ljava/util/ArrayList;Loi/p;Loi/p;I)V

    .line 468
    .line 469
    .line 470
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 471
    .line 472
    :cond_14
    return-void
.end method
