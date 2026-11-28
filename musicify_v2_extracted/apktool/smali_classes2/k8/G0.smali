.class public final Lk8/G0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LH0/h;Loi/a;ZLoi/a;LO1/f;Lz0/n;I)V
    .locals 43

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move/from16 v6, p6

    .line 10
    .line 11
    const v4, -0x6c3878f9

    .line 12
    .line 13
    .line 14
    move-object/from16 v7, p5

    .line 15
    .line 16
    invoke-interface {v7, v4}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v11

    .line 20
    and-int/lit8 v4, v6, 0x6

    .line 21
    .line 22
    if-nez v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    const/4 v4, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v4, 0x2

    .line 33
    :goto_0
    or-int/2addr v4, v6

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v4, v6

    .line 36
    :goto_1
    and-int/lit8 v8, v6, 0x30

    .line 37
    .line 38
    if-nez v8, :cond_3

    .line 39
    .line 40
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    if-eqz v8, :cond_2

    .line 45
    .line 46
    const/16 v8, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v8, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v4, v8

    .line 52
    :cond_3
    and-int/lit16 v8, v6, 0x180

    .line 53
    .line 54
    if-nez v8, :cond_5

    .line 55
    .line 56
    invoke-virtual {v11, v3}, Lz0/q;->c(Z)Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    if-eqz v8, :cond_4

    .line 61
    .line 62
    const/16 v8, 0x100

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v8, 0x80

    .line 66
    .line 67
    :goto_3
    or-int/2addr v4, v8

    .line 68
    :cond_5
    and-int/lit16 v8, v6, 0xc00

    .line 69
    .line 70
    if-nez v8, :cond_7

    .line 71
    .line 72
    move-object/from16 v8, p3

    .line 73
    .line 74
    invoke-virtual {v11, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    if-eqz v9, :cond_6

    .line 79
    .line 80
    const/16 v9, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v9, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v4, v9

    .line 86
    goto :goto_5

    .line 87
    :cond_7
    move-object/from16 v8, p3

    .line 88
    .line 89
    :goto_5
    and-int/lit16 v9, v6, 0x6000

    .line 90
    .line 91
    if-nez v9, :cond_9

    .line 92
    .line 93
    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v9

    .line 97
    if-eqz v9, :cond_8

    .line 98
    .line 99
    const/16 v9, 0x4000

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_8
    const/16 v9, 0x2000

    .line 103
    .line 104
    :goto_6
    or-int/2addr v4, v9

    .line 105
    :cond_9
    and-int/lit16 v9, v4, 0x2493

    .line 106
    .line 107
    const/16 v10, 0x2492

    .line 108
    .line 109
    if-ne v9, v10, :cond_b

    .line 110
    .line 111
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 112
    .line 113
    .line 114
    move-result v9

    .line 115
    if-nez v9, :cond_a

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_a
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 119
    .line 120
    .line 121
    move-object v3, v2

    .line 122
    goto/16 :goto_d

    .line 123
    .line 124
    :cond_b
    :goto_7
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 125
    .line 126
    invoke-static {v11}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 127
    .line 128
    .line 129
    move-result-object v10

    .line 130
    sget v12, Lk8/A0;->a:F

    .line 131
    .line 132
    iget-object v12, v10, LK/p1;->a:Lz0/A0;

    .line 133
    .line 134
    invoke-virtual {v12}, Lz0/q1;->p()I

    .line 135
    .line 136
    .line 137
    move-result v12

    .line 138
    int-to-float v12, v12

    .line 139
    const/high16 v13, 0x42f00000    # 120.0f

    .line 140
    .line 141
    div-float/2addr v12, v13

    .line 142
    const/4 v13, 0x0

    .line 143
    const/high16 v14, 0x3f800000    # 1.0f

    .line 144
    .line 145
    invoke-static {v12, v13, v14}, Lui/j;->g(FFF)F

    .line 146
    .line 147
    .line 148
    move-result v12

    .line 149
    sub-float v12, v14, v12

    .line 150
    .line 151
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 152
    .line 153
    const-string v0, "concert_hub_genre_bottom_sheet"

    .line 154
    .line 155
    invoke-static {v15, v0, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    const/4 v7, 0x1

    .line 160
    if-eqz v5, :cond_c

    .line 161
    .line 162
    iget v14, v5, LO1/f;->a:F

    .line 163
    .line 164
    invoke-static {v0, v13, v14, v7}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    :cond_c
    sget-object v14, LS/e;->c:LS/e$l;

    .line 169
    .line 170
    sget-object v7, LO0/c$a;->m:LO0/e$a;

    .line 171
    .line 172
    const/4 v13, 0x0

    .line 173
    invoke-static {v14, v7, v11, v13}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    iget-wide v13, v11, Lz0/q;->T:J

    .line 178
    .line 179
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 180
    .line 181
    .line 182
    move-result v13

    .line 183
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 184
    .line 185
    .line 186
    move-result-object v14

    .line 187
    invoke-static {v0, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    sget-object v20, Lo1/g;->I:Lo1/g$a;

    .line 192
    .line 193
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    move/from16 v20, v13

    .line 197
    .line 198
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 199
    .line 200
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 201
    .line 202
    .line 203
    iget-boolean v3, v11, Lz0/q;->S:Z

    .line 204
    .line 205
    if-eqz v3, :cond_d

    .line 206
    .line 207
    invoke-virtual {v11, v13}, Lz0/q;->H(Loi/a;)V

    .line 208
    .line 209
    .line 210
    goto :goto_8

    .line 211
    :cond_d
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 212
    .line 213
    .line 214
    :goto_8
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 215
    .line 216
    invoke-static {v7, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 217
    .line 218
    .line 219
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 220
    .line 221
    invoke-static {v14, v7, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 222
    .line 223
    .line 224
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 225
    .line 226
    .line 227
    move-result-object v14

    .line 228
    move/from16 v33, v4

    .line 229
    .line 230
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 231
    .line 232
    invoke-static {v11, v14, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 233
    .line 234
    .line 235
    sget-object v14, Lo1/g$a;->h:Lo1/g$a$a;

    .line 236
    .line 237
    invoke-static {v11, v14}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 238
    .line 239
    .line 240
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 241
    .line 242
    invoke-static {v0, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 243
    .line 244
    .line 245
    const/high16 v0, 0x3f800000    # 1.0f

    .line 246
    .line 247
    invoke-static {v15, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 248
    .line 249
    .line 250
    move-result-object v6

    .line 251
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 252
    .line 253
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    check-cast v0, Lbc/l;

    .line 258
    .line 259
    iget v0, v0, Lbc/l;->b:F

    .line 260
    .line 261
    move-object/from16 p5, v10

    .line 262
    .line 263
    const/4 v8, 0x2

    .line 264
    const/4 v10, 0x0

    .line 265
    invoke-static {v6, v0, v10, v8}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    sget-object v6, LO0/c$a;->a:LO0/e;

    .line 270
    .line 271
    const/4 v8, 0x0

    .line 272
    invoke-static {v6, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 273
    .line 274
    .line 275
    move-result-object v10

    .line 276
    iget-wide v1, v11, Lz0/q;->T:J

    .line 277
    .line 278
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-static {v0, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 291
    .line 292
    .line 293
    iget-boolean v8, v11, Lz0/q;->S:Z

    .line 294
    .line 295
    if-eqz v8, :cond_e

    .line 296
    .line 297
    invoke-virtual {v11, v13}, Lz0/q;->H(Loi/a;)V

    .line 298
    .line 299
    .line 300
    goto :goto_9

    .line 301
    :cond_e
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 302
    .line 303
    .line 304
    :goto_9
    invoke-static {v10, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 305
    .line 306
    .line 307
    invoke-static {v2, v7, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 308
    .line 309
    .line 310
    invoke-static {v1, v11, v4, v11, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 311
    .line 312
    .line 313
    invoke-static {v0, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 314
    .line 315
    .line 316
    sget-object v0, LS/q;->a:LS/q;

    .line 317
    .line 318
    sget-object v1, LO0/c$a;->e:LO0/e;

    .line 319
    .line 320
    invoke-virtual {v0, v15, v1}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    const v2, -0xbae4467

    .line 325
    .line 326
    .line 327
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v11, v12}, Lz0/q;->d(F)Z

    .line 331
    .line 332
    .line 333
    move-result v2

    .line 334
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v8

    .line 338
    if-nez v2, :cond_f

    .line 339
    .line 340
    if-ne v8, v9, :cond_10

    .line 341
    .line 342
    :cond_f
    new-instance v8, Lk8/E0;

    .line 343
    .line 344
    invoke-direct {v8, v12}, Lk8/E0;-><init>(F)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v11, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    :cond_10
    check-cast v8, Loi/l;

    .line 351
    .line 352
    const/4 v2, 0x0

    .line 353
    invoke-virtual {v11, v2}, Lz0/q;->Y(Z)V

    .line 354
    .line 355
    .line 356
    invoke-static {v1, v8}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 357
    .line 358
    .line 359
    move-result-object v8

    .line 360
    const v1, 0x7f14058d

    .line 361
    .line 362
    .line 363
    invoke-static {v11, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    sget-object v9, LRb/n;->e:Lz0/E1;

    .line 368
    .line 369
    invoke-virtual {v11, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v9

    .line 373
    check-cast v9, Lbc/g;

    .line 374
    .line 375
    iget-object v9, v9, Lbc/g;->m:Lg8/a;

    .line 376
    .line 377
    invoke-virtual {v9, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 378
    .line 379
    .line 380
    move-result-object v27

    .line 381
    sget-object v9, LRb/n;->d:Lz0/E1;

    .line 382
    .line 383
    invoke-virtual {v11, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v9

    .line 387
    check-cast v9, Lbc/a;

    .line 388
    .line 389
    iget-wide v9, v9, Lbc/a;->z:J

    .line 390
    .line 391
    new-instance v12, LK1/h;

    .line 392
    .line 393
    const/4 v2, 0x3

    .line 394
    invoke-direct {v12, v2}, LK1/h;-><init>(I)V

    .line 395
    .line 396
    .line 397
    const/16 v26, 0x0

    .line 398
    .line 399
    const/16 v29, 0x0

    .line 400
    .line 401
    move-object/from16 v28, v11

    .line 402
    .line 403
    move-object/from16 v19, v12

    .line 404
    .line 405
    const/4 v2, 0x0

    .line 406
    const-wide/16 v11, 0x0

    .line 407
    .line 408
    move-object/from16 v20, v13

    .line 409
    .line 410
    const/4 v13, 0x0

    .line 411
    move-object/from16 v21, v14

    .line 412
    .line 413
    const/4 v14, 0x0

    .line 414
    move-object/from16 v22, v15

    .line 415
    .line 416
    const/4 v15, 0x0

    .line 417
    const/high16 v23, 0x3f800000    # 1.0f

    .line 418
    .line 419
    const/16 v24, 0x1

    .line 420
    .line 421
    const-wide/16 v16, 0x0

    .line 422
    .line 423
    const/16 v25, 0x0

    .line 424
    .line 425
    const/16 v18, 0x0

    .line 426
    .line 427
    move-object/from16 v30, v20

    .line 428
    .line 429
    move-object/from16 v31, v21

    .line 430
    .line 431
    const-wide/16 v20, 0x0

    .line 432
    .line 433
    move-object/from16 v34, v22

    .line 434
    .line 435
    const/16 v22, 0x0

    .line 436
    .line 437
    move/from16 v35, v23

    .line 438
    .line 439
    const/16 v23, 0x0

    .line 440
    .line 441
    move/from16 v36, v24

    .line 442
    .line 443
    const/16 v24, 0x0

    .line 444
    .line 445
    move/from16 v37, v25

    .line 446
    .line 447
    const/16 v25, 0x0

    .line 448
    .line 449
    move-object/from16 v38, v30

    .line 450
    .line 451
    const/16 v30, 0x0

    .line 452
    .line 453
    move-object/from16 v39, v31

    .line 454
    .line 455
    const v31, 0x1fbf8

    .line 456
    .line 457
    .line 458
    move-object/from16 v41, v7

    .line 459
    .line 460
    move-object/from16 v2, v34

    .line 461
    .line 462
    move-object/from16 v40, v38

    .line 463
    .line 464
    move-object/from16 v42, v39

    .line 465
    .line 466
    move-object v7, v1

    .line 467
    move-object/from16 v1, p5

    .line 468
    .line 469
    move-object/from16 p5, v5

    .line 470
    .line 471
    move/from16 v5, v36

    .line 472
    .line 473
    invoke-static/range {v7 .. v31}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 474
    .line 475
    .line 476
    move-object/from16 v11, v28

    .line 477
    .line 478
    const v7, 0x7f140300

    .line 479
    .line 480
    .line 481
    invoke-static {v11, v7}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v7

    .line 485
    sget-object v8, LO0/c$a;->f:LO0/e;

    .line 486
    .line 487
    invoke-virtual {v0, v2, v8}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    if-eqz p2, :cond_11

    .line 492
    .line 493
    const/high16 v13, 0x3f800000    # 1.0f

    .line 494
    .line 495
    goto :goto_a

    .line 496
    :cond_11
    move/from16 v13, v37

    .line 497
    .line 498
    :goto_a
    invoke-static {v0, v13}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 499
    .line 500
    .line 501
    move-result-object v10

    .line 502
    const/16 v32, 0x3

    .line 503
    .line 504
    shr-int/lit8 v0, v33, 0x3

    .line 505
    .line 506
    and-int/lit16 v0, v0, 0x380

    .line 507
    .line 508
    or-int/lit8 v12, v0, 0x30

    .line 509
    .line 510
    const/4 v13, 0x0

    .line 511
    const/4 v8, 0x0

    .line 512
    move-object/from16 v9, p3

    .line 513
    .line 514
    invoke-static/range {v7 .. v13}, Lk8/u0;->a(Ljava/lang/String;ZLoi/a;LO0/i;Lz0/n;II)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 518
    .line 519
    .line 520
    invoke-static {v2, v1, v5, v5}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    const/high16 v1, 0x3f800000    # 1.0f

    .line 525
    .line 526
    float-to-double v7, v1

    .line 527
    const-wide/16 v9, 0x0

    .line 528
    .line 529
    cmpl-double v2, v7, v9

    .line 530
    .line 531
    if-lez v2, :cond_12

    .line 532
    .line 533
    goto :goto_b

    .line 534
    :cond_12
    const-string v2, "invalid weight; must be greater than zero"

    .line 535
    .line 536
    invoke-static {v2}, LT/a;->a(Ljava/lang/String;)V

    .line 537
    .line 538
    .line 539
    :goto_b
    new-instance v2, LS/x0;

    .line 540
    .line 541
    const/4 v8, 0x0

    .line 542
    invoke-direct {v2, v1, v8}, LS/x0;-><init>(FZ)V

    .line 543
    .line 544
    .line 545
    invoke-interface {v0, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    invoke-static {v6, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 550
    .line 551
    .line 552
    move-result-object v1

    .line 553
    iget-wide v6, v11, Lz0/q;->T:J

    .line 554
    .line 555
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 556
    .line 557
    .line 558
    move-result v2

    .line 559
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 560
    .line 561
    .line 562
    move-result-object v6

    .line 563
    invoke-static {v0, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 568
    .line 569
    .line 570
    iget-boolean v7, v11, Lz0/q;->S:Z

    .line 571
    .line 572
    if-eqz v7, :cond_13

    .line 573
    .line 574
    move-object/from16 v7, v40

    .line 575
    .line 576
    invoke-virtual {v11, v7}, Lz0/q;->H(Loi/a;)V

    .line 577
    .line 578
    .line 579
    goto :goto_c

    .line 580
    :cond_13
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 581
    .line 582
    .line 583
    :goto_c
    invoke-static {v1, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 584
    .line 585
    .line 586
    move-object/from16 v1, v41

    .line 587
    .line 588
    invoke-static {v6, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 589
    .line 590
    .line 591
    move-object/from16 v1, v42

    .line 592
    .line 593
    invoke-static {v2, v11, v4, v11, v1}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 594
    .line 595
    .line 596
    move-object/from16 v1, p5

    .line 597
    .line 598
    invoke-static {v0, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 599
    .line 600
    .line 601
    and-int/lit8 v0, v33, 0xe

    .line 602
    .line 603
    move-object/from16 v1, p0

    .line 604
    .line 605
    invoke-static {v0, v1, v11, v5}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 606
    .line 607
    .line 608
    const v0, 0x7f1409e3

    .line 609
    .line 610
    .line 611
    invoke-static {v11, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object v0

    .line 615
    and-int/lit8 v2, v33, 0x70

    .line 616
    .line 617
    move-object/from16 v3, p1

    .line 618
    .line 619
    invoke-static {v0, v3, v11, v2}, Lcom/apple/android/music/ui/modal/D0;->a(Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 623
    .line 624
    .line 625
    :goto_d
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 626
    .line 627
    .line 628
    move-result-object v7

    .line 629
    if-eqz v7, :cond_14

    .line 630
    .line 631
    new-instance v0, Lk8/F0;

    .line 632
    .line 633
    move-object/from16 v4, p3

    .line 634
    .line 635
    move-object/from16 v5, p4

    .line 636
    .line 637
    move/from16 v6, p6

    .line 638
    .line 639
    move-object v2, v3

    .line 640
    move/from16 v3, p2

    .line 641
    .line 642
    invoke-direct/range {v0 .. v6}, Lk8/F0;-><init>(LH0/h;Loi/a;ZLoi/a;LO1/f;I)V

    .line 643
    .line 644
    .line 645
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 646
    .line 647
    :cond_14
    return-void
.end method
