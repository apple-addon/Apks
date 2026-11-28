.class public final Lk8/y1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Loi/a;LO0/i;LH0/h;La0/g;Lz0/n;II)V
    .locals 38

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move/from16 v2, p6

    .line 6
    .line 7
    const-string v3, "sectionHeader"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v3, 0x11aff76e

    .line 13
    .line 14
    .line 15
    move-object/from16 v4, p5

    .line 16
    .line 17
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v10

    .line 21
    and-int/lit8 v3, v2, 0x6

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    if-nez v3, :cond_1

    .line 25
    .line 26
    invoke-virtual {v10, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    const/4 v3, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v3, v4

    .line 35
    :goto_0
    or-int/2addr v3, v2

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v3, v2

    .line 38
    :goto_1
    and-int/lit8 v5, p7, 0x2

    .line 39
    .line 40
    if-eqz v5, :cond_3

    .line 41
    .line 42
    or-int/lit8 v3, v3, 0x30

    .line 43
    .line 44
    :cond_2
    move-object/from16 v6, p1

    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_3
    and-int/lit8 v6, v2, 0x30

    .line 48
    .line 49
    if-nez v6, :cond_2

    .line 50
    .line 51
    move-object/from16 v6, p1

    .line 52
    .line 53
    invoke-virtual {v10, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-eqz v7, :cond_4

    .line 58
    .line 59
    const/16 v7, 0x20

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_4
    const/16 v7, 0x10

    .line 63
    .line 64
    :goto_2
    or-int/2addr v3, v7

    .line 65
    :goto_3
    and-int/lit8 v7, p7, 0x4

    .line 66
    .line 67
    if-eqz v7, :cond_6

    .line 68
    .line 69
    or-int/lit16 v3, v3, 0x180

    .line 70
    .line 71
    :cond_5
    move-object/from16 v8, p2

    .line 72
    .line 73
    goto :goto_5

    .line 74
    :cond_6
    and-int/lit16 v8, v2, 0x180

    .line 75
    .line 76
    if-nez v8, :cond_5

    .line 77
    .line 78
    move-object/from16 v8, p2

    .line 79
    .line 80
    invoke-virtual {v10, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    if-eqz v9, :cond_7

    .line 85
    .line 86
    const/16 v9, 0x100

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_7
    const/16 v9, 0x80

    .line 90
    .line 91
    :goto_4
    or-int/2addr v3, v9

    .line 92
    :goto_5
    and-int/lit16 v9, v2, 0xc00

    .line 93
    .line 94
    if-nez v9, :cond_9

    .line 95
    .line 96
    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v9

    .line 100
    if-eqz v9, :cond_8

    .line 101
    .line 102
    const/16 v9, 0x800

    .line 103
    .line 104
    goto :goto_6

    .line 105
    :cond_8
    const/16 v9, 0x400

    .line 106
    .line 107
    :goto_6
    or-int/2addr v3, v9

    .line 108
    :cond_9
    and-int/lit16 v9, v2, 0x6000

    .line 109
    .line 110
    if-nez v9, :cond_b

    .line 111
    .line 112
    move-object/from16 v9, p4

    .line 113
    .line 114
    invoke-virtual {v10, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v11

    .line 118
    if-eqz v11, :cond_a

    .line 119
    .line 120
    const/16 v11, 0x4000

    .line 121
    .line 122
    goto :goto_7

    .line 123
    :cond_a
    const/16 v11, 0x2000

    .line 124
    .line 125
    :goto_7
    or-int/2addr v3, v11

    .line 126
    goto :goto_8

    .line 127
    :cond_b
    move-object/from16 v9, p4

    .line 128
    .line 129
    :goto_8
    and-int/lit16 v11, v3, 0x2493

    .line 130
    .line 131
    const/16 v12, 0x2492

    .line 132
    .line 133
    if-ne v11, v12, :cond_d

    .line 134
    .line 135
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-nez v11, :cond_c

    .line 140
    .line 141
    goto :goto_9

    .line 142
    :cond_c
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 143
    .line 144
    .line 145
    move-object v2, v6

    .line 146
    move-object v3, v8

    .line 147
    move-object/from16 v25, v10

    .line 148
    .line 149
    goto/16 :goto_d

    .line 150
    .line 151
    :cond_d
    :goto_9
    if-eqz v5, :cond_e

    .line 152
    .line 153
    const/4 v5, 0x0

    .line 154
    goto :goto_a

    .line 155
    :cond_e
    move-object v5, v6

    .line 156
    :goto_a
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 157
    .line 158
    if-eqz v7, :cond_f

    .line 159
    .line 160
    move-object v8, v6

    .line 161
    :cond_f
    const/high16 v7, 0x3f800000    # 1.0f

    .line 162
    .line 163
    invoke-static {v6, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 164
    .line 165
    .line 166
    move-result-object v11

    .line 167
    sget v12, Lk8/z1;->a:F

    .line 168
    .line 169
    const/4 v13, 0x0

    .line 170
    invoke-static {v11, v12, v13, v4}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v14

    .line 174
    sget v16, Lk8/z1;->b:F

    .line 175
    .line 176
    sget v18, Lk8/z1;->c:F

    .line 177
    .line 178
    const/4 v15, 0x0

    .line 179
    const/16 v17, 0x0

    .line 180
    .line 181
    const/16 v19, 0x5

    .line 182
    .line 183
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 184
    .line 185
    .line 186
    move-result-object v11

    .line 187
    sget v12, Lk8/z1;->d:F

    .line 188
    .line 189
    invoke-static {v11, v12, v13, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    sget-object v11, LO0/c$a;->a:LO0/e;

    .line 194
    .line 195
    const/4 v12, 0x0

    .line 196
    invoke-static {v11, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 197
    .line 198
    .line 199
    move-result-object v11

    .line 200
    iget-wide v13, v10, Lz0/q;->T:J

    .line 201
    .line 202
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 203
    .line 204
    .line 205
    move-result v13

    .line 206
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 207
    .line 208
    .line 209
    move-result-object v14

    .line 210
    invoke-static {v4, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 215
    .line 216
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 220
    .line 221
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 222
    .line 223
    .line 224
    iget-boolean v7, v10, Lz0/q;->S:Z

    .line 225
    .line 226
    if-eqz v7, :cond_10

    .line 227
    .line 228
    invoke-virtual {v10, v15}, Lz0/q;->H(Loi/a;)V

    .line 229
    .line 230
    .line 231
    goto :goto_b

    .line 232
    :cond_10
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 233
    .line 234
    .line 235
    :goto_b
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 236
    .line 237
    invoke-static {v11, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 238
    .line 239
    .line 240
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 241
    .line 242
    invoke-static {v14, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 243
    .line 244
    .line 245
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 250
    .line 251
    invoke-static {v10, v7, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 252
    .line 253
    .line 254
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 255
    .line 256
    invoke-static {v10, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 257
    .line 258
    .line 259
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 260
    .line 261
    invoke-static {v4, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 262
    .line 263
    .line 264
    sget-object v4, LS/q;->a:LS/q;

    .line 265
    .line 266
    sget-object v7, LO0/c$a;->d:LO0/e;

    .line 267
    .line 268
    invoke-virtual {v4, v6, v7}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    sget-object v11, LRb/n;->d:Lz0/E1;

    .line 273
    .line 274
    invoke-virtual {v10, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v13

    .line 278
    check-cast v13, Lbc/a;

    .line 279
    .line 280
    iget-wide v13, v13, Lbc/a;->z:J

    .line 281
    .line 282
    sget-object v15, LRb/n;->e:Lz0/E1;

    .line 283
    .line 284
    invoke-virtual {v10, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v16

    .line 288
    move-object/from16 v12, v16

    .line 289
    .line 290
    check-cast v12, Lbc/g;

    .line 291
    .line 292
    iget-object v12, v12, Lbc/g;->n:Lg8/a;

    .line 293
    .line 294
    invoke-virtual {v12, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 295
    .line 296
    .line 297
    move-result-object v20

    .line 298
    and-int/lit8 v22, v3, 0xe

    .line 299
    .line 300
    const/16 v18, 0x0

    .line 301
    .line 302
    const/16 v19, 0x0

    .line 303
    .line 304
    move-object/from16 v16, v4

    .line 305
    .line 306
    move-object v12, v5

    .line 307
    const-wide/16 v4, 0x0

    .line 308
    .line 309
    move-object/from16 v17, v6

    .line 310
    .line 311
    const/4 v6, 0x0

    .line 312
    move-object v1, v7

    .line 313
    const/4 v7, 0x0

    .line 314
    move-object/from16 v21, v8

    .line 315
    .line 316
    const/4 v8, 0x0

    .line 317
    move-object/from16 v25, v10

    .line 318
    .line 319
    const-wide/16 v9, 0x0

    .line 320
    .line 321
    move-object/from16 v23, v11

    .line 322
    .line 323
    const/4 v11, 0x0

    .line 324
    move-object/from16 v24, v12

    .line 325
    .line 326
    const/4 v12, 0x0

    .line 327
    move/from16 v26, v3

    .line 328
    .line 329
    move-wide v2, v13

    .line 330
    const-wide/16 v13, 0x0

    .line 331
    .line 332
    move-object/from16 v27, v15

    .line 333
    .line 334
    const/4 v15, 0x0

    .line 335
    move-object/from16 v28, v16

    .line 336
    .line 337
    const/16 v16, 0x0

    .line 338
    .line 339
    move-object/from16 v29, v17

    .line 340
    .line 341
    const/16 v17, 0x1

    .line 342
    .line 343
    move-object/from16 v30, v23

    .line 344
    .line 345
    const/16 v23, 0x6000

    .line 346
    .line 347
    move-object/from16 v31, v24

    .line 348
    .line 349
    const v24, 0x1bff8

    .line 350
    .line 351
    .line 352
    move-object/from16 v34, v21

    .line 353
    .line 354
    move-object/from16 v21, v25

    .line 355
    .line 356
    move-object/from16 v37, v27

    .line 357
    .line 358
    move-object/from16 v35, v28

    .line 359
    .line 360
    move-object/from16 v33, v29

    .line 361
    .line 362
    move-object/from16 v36, v30

    .line 363
    .line 364
    move-object/from16 v32, v31

    .line 365
    .line 366
    move/from16 v29, v26

    .line 367
    .line 368
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 369
    .line 370
    .line 371
    move-object/from16 v10, v21

    .line 372
    .line 373
    const v0, 0x7e706a61

    .line 374
    .line 375
    .line 376
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 377
    .line 378
    .line 379
    move-object/from16 v0, v32

    .line 380
    .line 381
    if-nez v0, :cond_11

    .line 382
    .line 383
    move-object/from16 v2, v36

    .line 384
    .line 385
    const/4 v1, 0x0

    .line 386
    goto/16 :goto_c

    .line 387
    .line 388
    :cond_11
    sget-object v1, LO0/c$a;->f:LO0/e;

    .line 389
    .line 390
    move-object/from16 v2, v33

    .line 391
    .line 392
    move-object/from16 v3, v35

    .line 393
    .line 394
    invoke-virtual {v3, v2, v1}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    const v1, -0x2017a254

    .line 399
    .line 400
    .line 401
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v10, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    if-nez v1, :cond_12

    .line 413
    .line 414
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 415
    .line 416
    if-ne v2, v1, :cond_13

    .line 417
    .line 418
    :cond_12
    new-instance v2, Lk8/v1;

    .line 419
    .line 420
    const/4 v1, 0x0

    .line 421
    invoke-direct {v2, v1, v0}, Lk8/v1;-><init>(ILoi/a;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v10, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 425
    .line 426
    .line 427
    :cond_13
    move-object v8, v2

    .line 428
    check-cast v8, Loi/a;

    .line 429
    .line 430
    const/4 v1, 0x0

    .line 431
    invoke-virtual {v10, v1}, Lz0/q;->Y(Z)V

    .line 432
    .line 433
    .line 434
    const/4 v6, 0x0

    .line 435
    const/4 v7, 0x0

    .line 436
    const/4 v5, 0x0

    .line 437
    const/16 v9, 0xf

    .line 438
    .line 439
    invoke-static/range {v4 .. v9}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 440
    .line 441
    .line 442
    move-result-object v5

    .line 443
    const v2, 0x7f140300

    .line 444
    .line 445
    .line 446
    invoke-static {v10, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v4

    .line 450
    move-object/from16 v2, v36

    .line 451
    .line 452
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v3

    .line 456
    check-cast v3, Lbc/a;

    .line 457
    .line 458
    iget-wide v6, v3, Lbc/a;->h:J

    .line 459
    .line 460
    move-object/from16 v3, v37

    .line 461
    .line 462
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v3

    .line 466
    check-cast v3, Lbc/g;

    .line 467
    .line 468
    iget-object v3, v3, Lbc/g;->t:Lg8/a;

    .line 469
    .line 470
    invoke-virtual {v3, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 471
    .line 472
    .line 473
    move-result-object v24

    .line 474
    const/16 v23, 0x0

    .line 475
    .line 476
    const/16 v26, 0x0

    .line 477
    .line 478
    const-wide/16 v8, 0x0

    .line 479
    .line 480
    move-object/from16 v25, v10

    .line 481
    .line 482
    const/4 v10, 0x0

    .line 483
    const/4 v11, 0x0

    .line 484
    const/4 v12, 0x0

    .line 485
    const-wide/16 v13, 0x0

    .line 486
    .line 487
    const/4 v15, 0x0

    .line 488
    const/16 v16, 0x0

    .line 489
    .line 490
    const-wide/16 v17, 0x0

    .line 491
    .line 492
    const/16 v19, 0x0

    .line 493
    .line 494
    const/16 v20, 0x0

    .line 495
    .line 496
    const/16 v21, 0x0

    .line 497
    .line 498
    const/16 v22, 0x0

    .line 499
    .line 500
    const/16 v27, 0x0

    .line 501
    .line 502
    const v28, 0x1fff8

    .line 503
    .line 504
    .line 505
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 506
    .line 507
    .line 508
    move-object/from16 v10, v25

    .line 509
    .line 510
    :goto_c
    invoke-virtual {v10, v1}, Lz0/q;->Y(Z)V

    .line 511
    .line 512
    .line 513
    const/4 v1, 0x1

    .line 514
    invoke-virtual {v10, v1}, Lz0/q;->Y(Z)V

    .line 515
    .line 516
    .line 517
    invoke-static {}, LS/f1;->j()LO0/i;

    .line 518
    .line 519
    .line 520
    move-result-object v3

    .line 521
    const/high16 v4, 0x3f800000    # 1.0f

    .line 522
    .line 523
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 524
    .line 525
    .line 526
    move-result-object v3

    .line 527
    move-object/from16 v13, v34

    .line 528
    .line 529
    invoke-interface {v3, v13}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 530
    .line 531
    .line 532
    move-result-object v3

    .line 533
    const-string v4, "concert_hub_location_section"

    .line 534
    .line 535
    invoke-static {v3, v4, v10}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 536
    .line 537
    .line 538
    move-result-object v4

    .line 539
    new-instance v14, Lw0/N;

    .line 540
    .line 541
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    check-cast v3, Lbc/a;

    .line 546
    .line 547
    iget-wide v5, v3, Lbc/a;->y:J

    .line 548
    .line 549
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v3

    .line 553
    check-cast v3, Lbc/a;

    .line 554
    .line 555
    iget-wide v7, v3, Lbc/a;->y:J

    .line 556
    .line 557
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v3

    .line 561
    check-cast v3, Lbc/a;

    .line 562
    .line 563
    iget-wide v11, v3, Lbc/a;->y:J

    .line 564
    .line 565
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v2

    .line 569
    check-cast v2, Lbc/a;

    .line 570
    .line 571
    iget-wide v2, v2, Lbc/a;->y:J

    .line 572
    .line 573
    move-wide/from16 v21, v2

    .line 574
    .line 575
    move-wide v15, v5

    .line 576
    move-wide/from16 v17, v7

    .line 577
    .line 578
    move-wide/from16 v19, v11

    .line 579
    .line 580
    invoke-direct/range {v14 .. v22}, Lw0/N;-><init>(JJJJ)V

    .line 581
    .line 582
    .line 583
    new-instance v2, Lk8/x1;

    .line 584
    .line 585
    move-object/from16 v3, p3

    .line 586
    .line 587
    invoke-direct {v2, v3}, Lk8/x1;-><init>(LH0/h;)V

    .line 588
    .line 589
    .line 590
    const v5, -0x3c716920

    .line 591
    .line 592
    .line 593
    invoke-static {v5, v1, v2, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 594
    .line 595
    .line 596
    move-result-object v9

    .line 597
    shr-int/lit8 v1, v29, 0x9

    .line 598
    .line 599
    and-int/lit8 v1, v1, 0x70

    .line 600
    .line 601
    const/high16 v2, 0x30000

    .line 602
    .line 603
    or-int v11, v1, v2

    .line 604
    .line 605
    const/4 v7, 0x0

    .line 606
    const/4 v8, 0x0

    .line 607
    const/16 v12, 0x18

    .line 608
    .line 609
    move-object/from16 v5, p4

    .line 610
    .line 611
    move-object v6, v14

    .line 612
    invoke-static/range {v4 .. v12}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 613
    .line 614
    .line 615
    move-object/from16 v25, v10

    .line 616
    .line 617
    move-object v2, v0

    .line 618
    move-object v3, v13

    .line 619
    :goto_d
    invoke-virtual/range {v25 .. v25}, Lz0/q;->a0()Lz0/S0;

    .line 620
    .line 621
    .line 622
    move-result-object v8

    .line 623
    if-eqz v8, :cond_14

    .line 624
    .line 625
    new-instance v0, Lk8/w1;

    .line 626
    .line 627
    move-object/from16 v1, p0

    .line 628
    .line 629
    move-object/from16 v4, p3

    .line 630
    .line 631
    move-object/from16 v5, p4

    .line 632
    .line 633
    move/from16 v6, p6

    .line 634
    .line 635
    move/from16 v7, p7

    .line 636
    .line 637
    invoke-direct/range {v0 .. v7}, Lk8/w1;-><init>(Ljava/lang/String;Loi/a;LO0/i;LH0/h;La0/g;II)V

    .line 638
    .line 639
    .line 640
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 641
    .line 642
    :cond_14
    return-void
.end method
