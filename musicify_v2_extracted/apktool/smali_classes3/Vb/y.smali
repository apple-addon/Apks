.class public final LVb/y;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;ZZIZLz0/n;I)V
    .locals 34

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move/from16 v2, p7

    .line 8
    .line 9
    move/from16 v4, p10

    .line 10
    .line 11
    move/from16 v5, p12

    .line 12
    .line 13
    const v6, 0x28c8661a

    .line 14
    .line 15
    .line 16
    move-object/from16 v7, p11

    .line 17
    .line 18
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v12

    .line 22
    and-int/lit8 v6, v5, 0x6

    .line 23
    .line 24
    const/4 v7, 0x4

    .line 25
    if-nez v6, :cond_1

    .line 26
    .line 27
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-eqz v6, :cond_0

    .line 32
    .line 33
    move v6, v7

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v6, 0x2

    .line 36
    :goto_0
    or-int/2addr v6, v5

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v6, v5

    .line 39
    :goto_1
    and-int/lit8 v8, v5, 0x30

    .line 40
    .line 41
    const/16 v9, 0x10

    .line 42
    .line 43
    const/16 v10, 0x20

    .line 44
    .line 45
    if-nez v8, :cond_3

    .line 46
    .line 47
    invoke-virtual {v12, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    if-eqz v8, :cond_2

    .line 52
    .line 53
    move v8, v10

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    move v8, v9

    .line 56
    :goto_2
    or-int/2addr v6, v8

    .line 57
    :cond_3
    and-int/lit16 v8, v5, 0x180

    .line 58
    .line 59
    if-nez v8, :cond_5

    .line 60
    .line 61
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-eqz v8, :cond_4

    .line 66
    .line 67
    const/16 v8, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v8, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v6, v8

    .line 73
    :cond_5
    and-int/lit16 v8, v5, 0xc00

    .line 74
    .line 75
    move-object/from16 v14, p3

    .line 76
    .line 77
    if-nez v8, :cond_7

    .line 78
    .line 79
    invoke-virtual {v12, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    if-eqz v8, :cond_6

    .line 84
    .line 85
    const/16 v8, 0x800

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    const/16 v8, 0x400

    .line 89
    .line 90
    :goto_4
    or-int/2addr v6, v8

    .line 91
    :cond_7
    and-int/lit16 v8, v5, 0x6000

    .line 92
    .line 93
    if-nez v8, :cond_9

    .line 94
    .line 95
    move-object/from16 v8, p4

    .line 96
    .line 97
    invoke-virtual {v12, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    if-eqz v11, :cond_8

    .line 102
    .line 103
    const/16 v11, 0x4000

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_8
    const/16 v11, 0x2000

    .line 107
    .line 108
    :goto_5
    or-int/2addr v6, v11

    .line 109
    goto :goto_6

    .line 110
    :cond_9
    move-object/from16 v8, p4

    .line 111
    .line 112
    :goto_6
    const/high16 v11, 0x30000

    .line 113
    .line 114
    and-int/2addr v11, v5

    .line 115
    if-nez v11, :cond_b

    .line 116
    .line 117
    move/from16 v11, p5

    .line 118
    .line 119
    invoke-virtual {v12, v11}, Lz0/q;->d(F)Z

    .line 120
    .line 121
    .line 122
    move-result v13

    .line 123
    if-eqz v13, :cond_a

    .line 124
    .line 125
    const/high16 v13, 0x20000

    .line 126
    .line 127
    goto :goto_7

    .line 128
    :cond_a
    const/high16 v13, 0x10000

    .line 129
    .line 130
    :goto_7
    or-int/2addr v6, v13

    .line 131
    goto :goto_8

    .line 132
    :cond_b
    move/from16 v11, p5

    .line 133
    .line 134
    :goto_8
    const/high16 v13, 0x180000

    .line 135
    .line 136
    and-int/2addr v13, v5

    .line 137
    if-nez v13, :cond_d

    .line 138
    .line 139
    move-object/from16 v13, p6

    .line 140
    .line 141
    invoke-virtual {v12, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v16

    .line 145
    if-eqz v16, :cond_c

    .line 146
    .line 147
    const/high16 v16, 0x100000

    .line 148
    .line 149
    goto :goto_9

    .line 150
    :cond_c
    const/high16 v16, 0x80000

    .line 151
    .line 152
    :goto_9
    or-int v6, v6, v16

    .line 153
    .line 154
    goto :goto_a

    .line 155
    :cond_d
    move-object/from16 v13, p6

    .line 156
    .line 157
    :goto_a
    const/high16 v16, 0xc00000

    .line 158
    .line 159
    and-int v16, v5, v16

    .line 160
    .line 161
    if-nez v16, :cond_f

    .line 162
    .line 163
    invoke-virtual {v12, v2}, Lz0/q;->c(Z)Z

    .line 164
    .line 165
    .line 166
    move-result v16

    .line 167
    if-eqz v16, :cond_e

    .line 168
    .line 169
    const/high16 v16, 0x800000

    .line 170
    .line 171
    goto :goto_b

    .line 172
    :cond_e
    const/high16 v16, 0x400000

    .line 173
    .line 174
    :goto_b
    or-int v6, v6, v16

    .line 175
    .line 176
    :cond_f
    const/high16 v16, 0x6000000

    .line 177
    .line 178
    and-int v16, v5, v16

    .line 179
    .line 180
    move/from16 v14, p8

    .line 181
    .line 182
    if-nez v16, :cond_11

    .line 183
    .line 184
    invoke-virtual {v12, v14}, Lz0/q;->c(Z)Z

    .line 185
    .line 186
    .line 187
    move-result v16

    .line 188
    if-eqz v16, :cond_10

    .line 189
    .line 190
    const/high16 v16, 0x4000000

    .line 191
    .line 192
    goto :goto_c

    .line 193
    :cond_10
    const/high16 v16, 0x2000000

    .line 194
    .line 195
    :goto_c
    or-int v6, v6, v16

    .line 196
    .line 197
    :cond_11
    const/high16 v16, 0x30000000

    .line 198
    .line 199
    or-int v6, v6, v16

    .line 200
    .line 201
    move/from16 v14, p9

    .line 202
    .line 203
    invoke-virtual {v12, v14}, Lz0/q;->e(I)Z

    .line 204
    .line 205
    .line 206
    move-result v16

    .line 207
    if-eqz v16, :cond_12

    .line 208
    .line 209
    goto :goto_d

    .line 210
    :cond_12
    const/4 v7, 0x2

    .line 211
    :goto_d
    invoke-virtual {v12, v4}, Lz0/q;->c(Z)Z

    .line 212
    .line 213
    .line 214
    move-result v16

    .line 215
    if-eqz v16, :cond_13

    .line 216
    .line 217
    move v9, v10

    .line 218
    :cond_13
    or-int v16, v7, v9

    .line 219
    .line 220
    const v7, 0x12492493

    .line 221
    .line 222
    .line 223
    and-int/2addr v7, v6

    .line 224
    const v9, 0x12492492

    .line 225
    .line 226
    .line 227
    if-ne v7, v9, :cond_15

    .line 228
    .line 229
    and-int/lit8 v7, v16, 0x13

    .line 230
    .line 231
    const/16 v9, 0x12

    .line 232
    .line 233
    if-ne v7, v9, :cond_15

    .line 234
    .line 235
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 236
    .line 237
    .line 238
    move-result v7

    .line 239
    if-nez v7, :cond_14

    .line 240
    .line 241
    goto :goto_e

    .line 242
    :cond_14
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 243
    .line 244
    .line 245
    move-object v11, v12

    .line 246
    goto/16 :goto_18

    .line 247
    .line 248
    :cond_15
    :goto_e
    const/high16 v7, 0x3f800000    # 1.0f

    .line 249
    .line 250
    invoke-static {v1, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    sget-object v10, LS/e;->c:LS/e$l;

    .line 255
    .line 256
    sget-object v14, LO0/c$a;->m:LO0/e$a;

    .line 257
    .line 258
    const/4 v2, 0x0

    .line 259
    invoke-static {v10, v14, v12, v2}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 260
    .line 261
    .line 262
    move-result-object v7

    .line 263
    iget-wide v2, v12, Lz0/q;->T:J

    .line 264
    .line 265
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    invoke-static {v9, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 274
    .line 275
    .line 276
    move-result-object v9

    .line 277
    sget-object v17, Lo1/g;->I:Lo1/g$a;

    .line 278
    .line 279
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 280
    .line 281
    .line 282
    move-object/from16 v17, v14

    .line 283
    .line 284
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 285
    .line 286
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 287
    .line 288
    .line 289
    iget-boolean v15, v12, Lz0/q;->S:Z

    .line 290
    .line 291
    if-eqz v15, :cond_16

    .line 292
    .line 293
    invoke-virtual {v12, v14}, Lz0/q;->H(Loi/a;)V

    .line 294
    .line 295
    .line 296
    goto :goto_f

    .line 297
    :cond_16
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 298
    .line 299
    .line 300
    :goto_f
    sget-object v15, Lo1/g$a;->f:Lo1/g$a$c;

    .line 301
    .line 302
    invoke-static {v7, v15, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 303
    .line 304
    .line 305
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 306
    .line 307
    invoke-static {v3, v7, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 308
    .line 309
    .line 310
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 315
    .line 316
    invoke-static {v12, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 317
    .line 318
    .line 319
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 320
    .line 321
    invoke-static {v12, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 322
    .line 323
    .line 324
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 325
    .line 326
    invoke-static {v9, v13, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 327
    .line 328
    .line 329
    const v9, -0x67a17d45

    .line 330
    .line 331
    .line 332
    invoke-virtual {v12, v9}, Lz0/q;->P(I)V

    .line 333
    .line 334
    .line 335
    sget-object v24, LO0/i$a;->a:LO0/i$a;

    .line 336
    .line 337
    if-eqz p7, :cond_17

    .line 338
    .line 339
    sget-object v9, LRb/n;->c:Lz0/E1;

    .line 340
    .line 341
    invoke-virtual {v12, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v19

    .line 345
    move-object/from16 v0, v19

    .line 346
    .line 347
    check-cast v0, Lbc/l;

    .line 348
    .line 349
    iget v0, v0, Lbc/l;->b:F

    .line 350
    .line 351
    sget v19, LVb/z;->c:F

    .line 352
    .line 353
    add-float v0, v0, v19

    .line 354
    .line 355
    sget v19, LVb/z;->d:F

    .line 356
    .line 357
    add-float v25, v0, v19

    .line 358
    .line 359
    invoke-static {v12}, LRb/a;->c(Lz0/n;)J

    .line 360
    .line 361
    .line 362
    move-result-wide v19

    .line 363
    invoke-virtual {v12, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    check-cast v0, Lbc/l;

    .line 368
    .line 369
    iget v0, v0, Lbc/l;->b:F

    .line 370
    .line 371
    const/16 v26, 0x0

    .line 372
    .line 373
    const/16 v28, 0x0

    .line 374
    .line 375
    const/16 v29, 0xa

    .line 376
    .line 377
    move/from16 v27, v0

    .line 378
    .line 379
    invoke-static/range {v24 .. v29}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    const v9, 0x7f0701f0

    .line 384
    .line 385
    .line 386
    invoke-static {v12, v9}, LE1/M;->f(Lz0/n;I)F

    .line 387
    .line 388
    .line 389
    move-result v9

    .line 390
    move-object v11, v12

    .line 391
    const/4 v12, 0x0

    .line 392
    move-object/from16 v21, v13

    .line 393
    .line 394
    const/4 v13, 0x0

    .line 395
    move-object v1, v7

    .line 396
    move-object v7, v0

    .line 397
    move-object v0, v1

    .line 398
    move v8, v9

    .line 399
    move-object/from16 v30, v10

    .line 400
    .line 401
    move-wide/from16 v9, v19

    .line 402
    .line 403
    move-object/from16 v1, v21

    .line 404
    .line 405
    move-object/from16 v4, v24

    .line 406
    .line 407
    invoke-static/range {v7 .. v13}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 408
    .line 409
    .line 410
    :goto_10
    const/4 v7, 0x0

    .line 411
    goto :goto_11

    .line 412
    :cond_17
    move-object v0, v7

    .line 413
    move-object/from16 v30, v10

    .line 414
    .line 415
    move-object v11, v12

    .line 416
    move-object v1, v13

    .line 417
    move-object/from16 v4, v24

    .line 418
    .line 419
    goto :goto_10

    .line 420
    :goto_11
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 421
    .line 422
    .line 423
    sget v7, LVb/z;->a:F

    .line 424
    .line 425
    const/4 v8, 0x0

    .line 426
    const/4 v9, 0x2

    .line 427
    invoke-static {v4, v7, v8, v9}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 428
    .line 429
    .line 430
    move-result-object v7

    .line 431
    sget v10, LVb/z;->b:F

    .line 432
    .line 433
    const/4 v12, 0x1

    .line 434
    invoke-static {v7, v8, v10, v12}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 435
    .line 436
    .line 437
    move-result-object v7

    .line 438
    sget-object v10, LO0/c$a;->k:LO0/e$b;

    .line 439
    .line 440
    sget-object v13, LS/e;->a:LS/e$k;

    .line 441
    .line 442
    const/16 v8, 0x30

    .line 443
    .line 444
    invoke-static {v13, v10, v11, v8}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 445
    .line 446
    .line 447
    move-result-object v8

    .line 448
    iget-wide v9, v11, Lz0/q;->T:J

    .line 449
    .line 450
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 451
    .line 452
    .line 453
    move-result v9

    .line 454
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 455
    .line 456
    .line 457
    move-result-object v10

    .line 458
    invoke-static {v7, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 459
    .line 460
    .line 461
    move-result-object v7

    .line 462
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 463
    .line 464
    .line 465
    iget-boolean v12, v11, Lz0/q;->S:Z

    .line 466
    .line 467
    if-eqz v12, :cond_18

    .line 468
    .line 469
    invoke-virtual {v11, v14}, Lz0/q;->H(Loi/a;)V

    .line 470
    .line 471
    .line 472
    goto :goto_12

    .line 473
    :cond_18
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 474
    .line 475
    .line 476
    :goto_12
    invoke-static {v8, v15, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 477
    .line 478
    .line 479
    invoke-static {v10, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 480
    .line 481
    .line 482
    invoke-static {v9, v11, v3, v11, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 483
    .line 484
    .line 485
    invoke-static {v7, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 486
    .line 487
    .line 488
    sget-object v7, LRb/n;->c:Lz0/E1;

    .line 489
    .line 490
    invoke-virtual {v11, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v7

    .line 494
    check-cast v7, Lbc/l;

    .line 495
    .line 496
    iget v7, v7, Lbc/l;->b:F

    .line 497
    .line 498
    invoke-static {v4, v7}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 499
    .line 500
    .line 501
    move-result-object v7

    .line 502
    if-eqz p10, :cond_19

    .line 503
    .line 504
    const/high16 v8, 0x3f800000    # 1.0f

    .line 505
    .line 506
    goto :goto_13

    .line 507
    :cond_19
    const/4 v8, 0x0

    .line 508
    :goto_13
    invoke-static {v7, v8}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 509
    .line 510
    .line 511
    move-result-object v9

    .line 512
    const v7, 0x7f080680

    .line 513
    .line 514
    .line 515
    const/16 v8, 0x36

    .line 516
    .line 517
    invoke-static {v7, v11, v8}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 518
    .line 519
    .line 520
    move-result-object v7

    .line 521
    move-object v12, v11

    .line 522
    invoke-static {v12}, LRb/a;->e(Lz0/n;)J

    .line 523
    .line 524
    .line 525
    move-result-wide v10

    .line 526
    move-object/from16 v20, v14

    .line 527
    .line 528
    const/4 v14, 0x0

    .line 529
    move/from16 v21, v8

    .line 530
    .line 531
    const/4 v8, 0x0

    .line 532
    const/16 v22, 0x2

    .line 533
    .line 534
    const/16 v13, 0x30

    .line 535
    .line 536
    move-object/from16 v31, v17

    .line 537
    .line 538
    move-object/from16 v32, v20

    .line 539
    .line 540
    const/4 v5, 0x1

    .line 541
    invoke-static/range {v7 .. v14}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 542
    .line 543
    .line 544
    move-object v11, v12

    .line 545
    sget v7, LVb/z;->c:F

    .line 546
    .line 547
    invoke-static {v4, v7}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 548
    .line 549
    .line 550
    move-result-object v7

    .line 551
    invoke-virtual/range {p6 .. p6}, Lj7/a;->a()Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v13

    .line 555
    sget-object v4, LRb/n;->f:Lz0/E1;

    .line 556
    .line 557
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v4

    .line 561
    check-cast v4, Lbc/f;

    .line 562
    .line 563
    iget-object v4, v4, Lbc/f;->f:La0/g;

    .line 564
    .line 565
    shr-int/lit8 v8, v6, 0x6

    .line 566
    .line 567
    and-int/lit8 v9, v8, 0x70

    .line 568
    .line 569
    or-int/lit8 v9, v9, 0x6

    .line 570
    .line 571
    and-int/lit16 v10, v8, 0x1c00

    .line 572
    .line 573
    or-int/2addr v9, v10

    .line 574
    shl-int/lit8 v10, v6, 0x9

    .line 575
    .line 576
    const/high16 v12, 0x1c00000

    .line 577
    .line 578
    and-int/2addr v10, v12

    .line 579
    or-int v20, v9, v10

    .line 580
    .line 581
    and-int/lit8 v21, v16, 0xe

    .line 582
    .line 583
    const/16 v16, 0x0

    .line 584
    .line 585
    const/16 v18, 0x0

    .line 586
    .line 587
    const/4 v9, 0x0

    .line 588
    const/4 v12, 0x0

    .line 589
    move-object v10, v15

    .line 590
    const/4 v15, 0x0

    .line 591
    move/from16 v14, v22

    .line 592
    .line 593
    const/16 v22, 0xb24

    .line 594
    .line 595
    move/from16 v17, p9

    .line 596
    .line 597
    move/from16 v24, v8

    .line 598
    .line 599
    move-object/from16 v33, v10

    .line 600
    .line 601
    move-object/from16 v19, v11

    .line 602
    .line 603
    move-object/from16 v8, p3

    .line 604
    .line 605
    move/from16 v10, p5

    .line 606
    .line 607
    move-object v11, v4

    .line 608
    move v4, v14

    .line 609
    move-object/from16 v14, p4

    .line 610
    .line 611
    invoke-static/range {v7 .. v22}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 612
    .line 613
    .line 614
    move-object/from16 v11, v19

    .line 615
    .line 616
    const/high16 v7, 0x3f800000    # 1.0f

    .line 617
    .line 618
    float-to-double v8, v7

    .line 619
    const-wide/16 v12, 0x0

    .line 620
    .line 621
    cmpl-double v8, v8, v12

    .line 622
    .line 623
    if-lez v8, :cond_1a

    .line 624
    .line 625
    goto :goto_14

    .line 626
    :cond_1a
    const-string v8, "invalid weight; must be greater than zero"

    .line 627
    .line 628
    invoke-static {v8}, LT/a;->a(Ljava/lang/String;)V

    .line 629
    .line 630
    .line 631
    :goto_14
    new-instance v8, LS/x0;

    .line 632
    .line 633
    invoke-direct {v8, v7, v5}, LS/x0;-><init>(FZ)V

    .line 634
    .line 635
    .line 636
    sget v7, LVb/z;->d:F

    .line 637
    .line 638
    const/4 v9, 0x0

    .line 639
    invoke-static {v8, v7, v9, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 640
    .line 641
    .line 642
    move-result-object v4

    .line 643
    move-object/from16 v7, v30

    .line 644
    .line 645
    move-object/from16 v8, v31

    .line 646
    .line 647
    const/4 v9, 0x0

    .line 648
    invoke-static {v7, v8, v11, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 649
    .line 650
    .line 651
    move-result-object v7

    .line 652
    iget-wide v12, v11, Lz0/q;->T:J

    .line 653
    .line 654
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 655
    .line 656
    .line 657
    move-result v8

    .line 658
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 659
    .line 660
    .line 661
    move-result-object v10

    .line 662
    invoke-static {v4, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 663
    .line 664
    .line 665
    move-result-object v4

    .line 666
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 667
    .line 668
    .line 669
    iget-boolean v12, v11, Lz0/q;->S:Z

    .line 670
    .line 671
    if-eqz v12, :cond_1b

    .line 672
    .line 673
    move-object/from16 v12, v32

    .line 674
    .line 675
    invoke-virtual {v11, v12}, Lz0/q;->H(Loi/a;)V

    .line 676
    .line 677
    .line 678
    :goto_15
    move-object/from16 v12, v33

    .line 679
    .line 680
    goto :goto_16

    .line 681
    :cond_1b
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 682
    .line 683
    .line 684
    goto :goto_15

    .line 685
    :goto_16
    invoke-static {v7, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 686
    .line 687
    .line 688
    invoke-static {v10, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 689
    .line 690
    .line 691
    invoke-static {v8, v11, v3, v11, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 692
    .line 693
    .line 694
    invoke-static {v4, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 695
    .line 696
    .line 697
    const v0, -0x386e406f

    .line 698
    .line 699
    .line 700
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 701
    .line 702
    .line 703
    if-eqz p1, :cond_1c

    .line 704
    .line 705
    invoke-static {v11}, LRb/a;->f(Lz0/n;)J

    .line 706
    .line 707
    .line 708
    move-result-wide v7

    .line 709
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 710
    .line 711
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    check-cast v0, Lbc/g;

    .line 716
    .line 717
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 718
    .line 719
    invoke-virtual {v0, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 720
    .line 721
    .line 722
    move-result-object v4

    .line 723
    move-object/from16 v19, v11

    .line 724
    .line 725
    invoke-static/range {v19 .. v19}, LRb/a;->d(Lz0/n;)J

    .line 726
    .line 727
    .line 728
    move-result-wide v11

    .line 729
    and-int/lit8 v0, v6, 0x70

    .line 730
    .line 731
    or-int/lit16 v0, v0, 0xc00

    .line 732
    .line 733
    shl-int/lit8 v1, v6, 0x3

    .line 734
    .line 735
    const/high16 v2, 0x70000000

    .line 736
    .line 737
    and-int/2addr v1, v2

    .line 738
    or-int v17, v0, v1

    .line 739
    .line 740
    const/4 v13, 0x0

    .line 741
    const/4 v15, 0x0

    .line 742
    const/4 v2, 0x0

    .line 743
    move v0, v5

    .line 744
    const/4 v5, 0x2

    .line 745
    const/4 v6, 0x0

    .line 746
    move/from16 v23, v9

    .line 747
    .line 748
    const-wide/16 v9, 0x0

    .line 749
    .line 750
    const/16 v18, 0x551

    .line 751
    .line 752
    move-object/from16 v3, p1

    .line 753
    .line 754
    move/from16 v14, p8

    .line 755
    .line 756
    move v1, v0

    .line 757
    move-object/from16 v16, v19

    .line 758
    .line 759
    move/from16 v0, v23

    .line 760
    .line 761
    invoke-static/range {v2 .. v18}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    .line 762
    .line 763
    .line 764
    move-object/from16 v11, v16

    .line 765
    .line 766
    goto :goto_17

    .line 767
    :cond_1c
    move v1, v5

    .line 768
    move v0, v9

    .line 769
    :goto_17
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 770
    .line 771
    .line 772
    const v2, -0x386e0967

    .line 773
    .line 774
    .line 775
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 776
    .line 777
    .line 778
    const-wide/16 v2, 0x0

    .line 779
    .line 780
    if-eqz p2, :cond_1d

    .line 781
    .line 782
    invoke-static {v2, v3, v11, v1}, LRb/a;->g(JLz0/n;I)J

    .line 783
    .line 784
    .line 785
    move-result-wide v4

    .line 786
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 787
    .line 788
    invoke-virtual {v11, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 789
    .line 790
    .line 791
    move-result-object v6

    .line 792
    check-cast v6, Lbc/g;

    .line 793
    .line 794
    iget-object v6, v6, Lbc/g;->w:Lg8/a;

    .line 795
    .line 796
    invoke-virtual {v6, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 797
    .line 798
    .line 799
    move-result-object v22

    .line 800
    and-int/lit8 v24, v24, 0xe

    .line 801
    .line 802
    const/16 v20, 0x0

    .line 803
    .line 804
    const/16 v21, 0x0

    .line 805
    .line 806
    move-wide v6, v2

    .line 807
    const/4 v3, 0x0

    .line 808
    move-wide v8, v6

    .line 809
    const-wide/16 v6, 0x0

    .line 810
    .line 811
    move-wide v9, v8

    .line 812
    const/4 v8, 0x0

    .line 813
    move-wide v12, v9

    .line 814
    const/4 v9, 0x0

    .line 815
    const/4 v10, 0x0

    .line 816
    move-object/from16 v19, v11

    .line 817
    .line 818
    move-wide v13, v12

    .line 819
    const-wide/16 v11, 0x0

    .line 820
    .line 821
    move-wide v14, v13

    .line 822
    const/4 v13, 0x0

    .line 823
    move-wide v15, v14

    .line 824
    const/4 v14, 0x0

    .line 825
    move-wide/from16 v17, v15

    .line 826
    .line 827
    const-wide/16 v15, 0x0

    .line 828
    .line 829
    move-wide/from16 v25, v17

    .line 830
    .line 831
    const/16 v17, 0x2

    .line 832
    .line 833
    const/16 v18, 0x0

    .line 834
    .line 835
    move-object/from16 v23, v19

    .line 836
    .line 837
    const/16 v19, 0x2

    .line 838
    .line 839
    move-wide/from16 v26, v25

    .line 840
    .line 841
    const/16 v25, 0x6180

    .line 842
    .line 843
    move-wide/from16 v27, v26

    .line 844
    .line 845
    const v26, 0x1affa

    .line 846
    .line 847
    .line 848
    move-object/from16 v2, p2

    .line 849
    .line 850
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 851
    .line 852
    .line 853
    move-object/from16 v11, v23

    .line 854
    .line 855
    :cond_1d
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 856
    .line 857
    .line 858
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 859
    .line 860
    .line 861
    const v0, 0x7f0804f3

    .line 862
    .line 863
    .line 864
    const/16 v2, 0x36

    .line 865
    .line 866
    invoke-static {v0, v11, v2}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 867
    .line 868
    .line 869
    move-result-object v7

    .line 870
    const-wide/16 v8, 0x0

    .line 871
    .line 872
    invoke-static {v8, v9, v11, v1}, LRb/a;->g(JLz0/n;I)J

    .line 873
    .line 874
    .line 875
    move-result-wide v2

    .line 876
    const/4 v8, 0x0

    .line 877
    const/4 v9, 0x0

    .line 878
    const/16 v13, 0x30

    .line 879
    .line 880
    const/4 v14, 0x4

    .line 881
    move-object v12, v11

    .line 882
    move-wide v10, v2

    .line 883
    invoke-static/range {v7 .. v14}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 884
    .line 885
    .line 886
    move-object v11, v12

    .line 887
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 888
    .line 889
    .line 890
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 891
    .line 892
    .line 893
    :goto_18
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 894
    .line 895
    .line 896
    move-result-object v13

    .line 897
    if-eqz v13, :cond_1e

    .line 898
    .line 899
    new-instance v0, LVb/x;

    .line 900
    .line 901
    move-object/from16 v1, p0

    .line 902
    .line 903
    move-object/from16 v2, p1

    .line 904
    .line 905
    move-object/from16 v3, p2

    .line 906
    .line 907
    move-object/from16 v4, p3

    .line 908
    .line 909
    move-object/from16 v5, p4

    .line 910
    .line 911
    move/from16 v6, p5

    .line 912
    .line 913
    move-object/from16 v7, p6

    .line 914
    .line 915
    move/from16 v8, p7

    .line 916
    .line 917
    move/from16 v9, p8

    .line 918
    .line 919
    move/from16 v10, p9

    .line 920
    .line 921
    move/from16 v11, p10

    .line 922
    .line 923
    move/from16 v12, p12

    .line 924
    .line 925
    invoke-direct/range {v0 .. v12}, LVb/x;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;ZZIZI)V

    .line 926
    .line 927
    .line 928
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 929
    .line 930
    :cond_1e
    return-void
.end method
