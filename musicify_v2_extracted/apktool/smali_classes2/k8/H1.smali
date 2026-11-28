.class public final Lk8/H1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILO0/i;Loi/a;Lz0/n;)V
    .locals 37

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const-string v4, "onSetLocationClicked"

    .line 9
    .line 10
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const v4, -0x6ab6d379

    .line 14
    .line 15
    .line 16
    move-object/from16 v5, p3

    .line 17
    .line 18
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v13

    .line 22
    and-int/lit8 v4, v0, 0x6

    .line 23
    .line 24
    const/4 v5, 0x2

    .line 25
    if-nez v4, :cond_1

    .line 26
    .line 27
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    const/4 v4, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v4, v5

    .line 36
    :goto_0
    or-int/2addr v4, v0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v4, v0

    .line 39
    :goto_1
    and-int/lit8 v6, v0, 0x30

    .line 40
    .line 41
    const/16 v14, 0x20

    .line 42
    .line 43
    if-nez v6, :cond_3

    .line 44
    .line 45
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_2

    .line 50
    .line 51
    move v6, v14

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v6, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v4, v6

    .line 56
    :cond_3
    and-int/lit8 v6, v4, 0x13

    .line 57
    .line 58
    const/16 v7, 0x12

    .line 59
    .line 60
    if-ne v6, v7, :cond_5

    .line 61
    .line 62
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-nez v6, :cond_4

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 70
    .line 71
    .line 72
    move-object v10, v13

    .line 73
    goto/16 :goto_7

    .line 74
    .line 75
    :cond_5
    :goto_3
    sget-object v6, LRb/n;->i:Lz0/E1;

    .line 76
    .line 77
    invoke-virtual {v13, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    move-object v15, v6

    .line 82
    check-cast v15, LN8/q;

    .line 83
    .line 84
    const/high16 v6, 0x3f800000    # 1.0f

    .line 85
    .line 86
    invoke-static {v1, v6}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    const-string v7, "concert_hub_no_location"

    .line 91
    .line 92
    invoke-static {v6, v7, v13}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    sget v7, Lk8/I1;->c:F

    .line 97
    .line 98
    const/4 v8, 0x0

    .line 99
    invoke-static {v6, v7, v8, v5}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    invoke-static {v13}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    invoke-static {v5, v6, v3, v3}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    sget-object v6, LO0/c$a;->n:LO0/e$a;

    .line 112
    .line 113
    sget-object v7, LS/e;->e:LS/e$c;

    .line 114
    .line 115
    const/16 v8, 0x36

    .line 116
    .line 117
    invoke-static {v7, v6, v13, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    iget-wide v9, v13, Lz0/q;->T:J

    .line 122
    .line 123
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    invoke-static {v5, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 136
    .line 137
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 141
    .line 142
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 143
    .line 144
    .line 145
    iget-boolean v11, v13, Lz0/q;->S:Z

    .line 146
    .line 147
    if-eqz v11, :cond_6

    .line 148
    .line 149
    invoke-virtual {v13, v10}, Lz0/q;->H(Loi/a;)V

    .line 150
    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_6
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 154
    .line 155
    .line 156
    :goto_4
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 157
    .line 158
    invoke-static {v6, v10, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 159
    .line 160
    .line 161
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 162
    .line 163
    invoke-static {v9, v6, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 164
    .line 165
    .line 166
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 171
    .line 172
    invoke-static {v13, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 173
    .line 174
    .line 175
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 176
    .line 177
    invoke-static {v13, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 178
    .line 179
    .line 180
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 181
    .line 182
    invoke-static {v5, v6, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 183
    .line 184
    .line 185
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 186
    .line 187
    const v6, 0x7f0700cc

    .line 188
    .line 189
    .line 190
    invoke-static {v13, v6}, LE1/M;->f(Lz0/n;I)F

    .line 191
    .line 192
    .line 193
    move-result v6

    .line 194
    invoke-static {v5, v6}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    const v6, 0x7f0804fa

    .line 199
    .line 200
    .line 201
    invoke-static {v6, v13, v8}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    sget-object v8, LRb/n;->d:Lz0/E1;

    .line 206
    .line 207
    invoke-virtual {v13, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v9

    .line 211
    check-cast v9, Lbc/a;

    .line 212
    .line 213
    iget-wide v9, v9, Lbc/a;->A:J

    .line 214
    .line 215
    const/4 v12, 0x0

    .line 216
    move-object/from16 v16, v5

    .line 217
    .line 218
    move-object v5, v6

    .line 219
    const/4 v6, 0x0

    .line 220
    const/16 v11, 0x30

    .line 221
    .line 222
    move-object/from16 v36, v13

    .line 223
    .line 224
    move-object v13, v8

    .line 225
    move-wide v8, v9

    .line 226
    move-object/from16 v10, v36

    .line 227
    .line 228
    invoke-static/range {v5 .. v12}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 229
    .line 230
    .line 231
    sget v18, Lk8/I1;->a:F

    .line 232
    .line 233
    const/16 v19, 0x0

    .line 234
    .line 235
    const/16 v20, 0x0

    .line 236
    .line 237
    const/16 v17, 0x0

    .line 238
    .line 239
    const/16 v21, 0xd

    .line 240
    .line 241
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 242
    .line 243
    .line 244
    move-result-object v6

    .line 245
    move-object/from16 v30, v16

    .line 246
    .line 247
    const v5, 0x7f140469

    .line 248
    .line 249
    .line 250
    invoke-static {v10, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    invoke-virtual {v10, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    check-cast v7, Lbc/a;

    .line 259
    .line 260
    iget-wide v7, v7, Lbc/a;->z:J

    .line 261
    .line 262
    sget-object v9, LRb/n;->e:Lz0/E1;

    .line 263
    .line 264
    invoke-virtual {v10, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v11

    .line 268
    check-cast v11, Lbc/g;

    .line 269
    .line 270
    iget-object v11, v11, Lbc/g;->i:Lg8/a;

    .line 271
    .line 272
    invoke-virtual {v11, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 273
    .line 274
    .line 275
    move-result-object v25

    .line 276
    const/16 v24, 0x0

    .line 277
    .line 278
    const/16 v27, 0x30

    .line 279
    .line 280
    move-object v11, v9

    .line 281
    move-object/from16 v26, v10

    .line 282
    .line 283
    const-wide/16 v9, 0x0

    .line 284
    .line 285
    move-object v12, v11

    .line 286
    const/4 v11, 0x0

    .line 287
    move-object/from16 v16, v12

    .line 288
    .line 289
    const/4 v12, 0x0

    .line 290
    move-object/from16 v17, v13

    .line 291
    .line 292
    const/4 v13, 0x0

    .line 293
    move/from16 v18, v14

    .line 294
    .line 295
    move-object/from16 v19, v15

    .line 296
    .line 297
    const-wide/16 v14, 0x0

    .line 298
    .line 299
    move-object/from16 v20, v16

    .line 300
    .line 301
    const/16 v16, 0x0

    .line 302
    .line 303
    move-object/from16 v21, v17

    .line 304
    .line 305
    const/16 v17, 0x0

    .line 306
    .line 307
    move/from16 v22, v18

    .line 308
    .line 309
    move-object/from16 v23, v19

    .line 310
    .line 311
    const-wide/16 v18, 0x0

    .line 312
    .line 313
    move-object/from16 v28, v20

    .line 314
    .line 315
    const/16 v20, 0x0

    .line 316
    .line 317
    move-object/from16 v29, v21

    .line 318
    .line 319
    const/16 v21, 0x0

    .line 320
    .line 321
    move/from16 v31, v22

    .line 322
    .line 323
    const/16 v22, 0x0

    .line 324
    .line 325
    move-object/from16 v32, v23

    .line 326
    .line 327
    const/16 v23, 0x0

    .line 328
    .line 329
    move-object/from16 v33, v28

    .line 330
    .line 331
    const/16 v28, 0x0

    .line 332
    .line 333
    move-object/from16 v34, v29

    .line 334
    .line 335
    const v29, 0x1fff8

    .line 336
    .line 337
    .line 338
    move/from16 p3, v4

    .line 339
    .line 340
    move-object/from16 v35, v32

    .line 341
    .line 342
    move-object/from16 v4, v33

    .line 343
    .line 344
    move-object/from16 v3, v34

    .line 345
    .line 346
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 347
    .line 348
    .line 349
    move-object/from16 v10, v26

    .line 350
    .line 351
    sget v20, Lk8/I1;->b:F

    .line 352
    .line 353
    const/16 v18, 0x0

    .line 354
    .line 355
    const/16 v19, 0x0

    .line 356
    .line 357
    const/16 v17, 0x0

    .line 358
    .line 359
    const/16 v21, 0x7

    .line 360
    .line 361
    move-object/from16 v16, v30

    .line 362
    .line 363
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 364
    .line 365
    .line 366
    move-result-object v6

    .line 367
    const v5, 0x7f140915

    .line 368
    .line 369
    .line 370
    invoke-static {v10, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v5

    .line 374
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v7

    .line 378
    check-cast v7, Lbc/a;

    .line 379
    .line 380
    iget-wide v7, v7, Lbc/a;->A:J

    .line 381
    .line 382
    invoke-virtual {v10, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v4

    .line 386
    check-cast v4, Lbc/g;

    .line 387
    .line 388
    iget-object v4, v4, Lbc/g;->t:Lg8/a;

    .line 389
    .line 390
    invoke-virtual {v4, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 391
    .line 392
    .line 393
    move-result-object v25

    .line 394
    new-instance v4, LK1/h;

    .line 395
    .line 396
    const/4 v9, 0x3

    .line 397
    invoke-direct {v4, v9}, LK1/h;-><init>(I)V

    .line 398
    .line 399
    .line 400
    const/16 v24, 0x0

    .line 401
    .line 402
    const/16 v27, 0x30

    .line 403
    .line 404
    move-object/from16 v26, v10

    .line 405
    .line 406
    const-wide/16 v9, 0x0

    .line 407
    .line 408
    const/4 v11, 0x0

    .line 409
    const/4 v12, 0x0

    .line 410
    const/4 v13, 0x0

    .line 411
    const-wide/16 v14, 0x0

    .line 412
    .line 413
    move-object/from16 v30, v16

    .line 414
    .line 415
    const/16 v16, 0x0

    .line 416
    .line 417
    const-wide/16 v18, 0x0

    .line 418
    .line 419
    const/16 v20, 0x0

    .line 420
    .line 421
    const/16 v21, 0x0

    .line 422
    .line 423
    const/16 v22, 0x0

    .line 424
    .line 425
    const/16 v23, 0x0

    .line 426
    .line 427
    const/16 v28, 0x0

    .line 428
    .line 429
    const v29, 0x1fbf8

    .line 430
    .line 431
    .line 432
    move-object/from16 v17, v4

    .line 433
    .line 434
    move-object/from16 v4, v30

    .line 435
    .line 436
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 437
    .line 438
    .line 439
    move-object/from16 v10, v26

    .line 440
    .line 441
    const-string v5, "concert_hub_set_location_button"

    .line 442
    .line 443
    invoke-static {v4, v5, v10}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 444
    .line 445
    .line 446
    move-result-object v4

    .line 447
    sget-object v5, Lw0/C;->a:LS/T0;

    .line 448
    .line 449
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v3

    .line 453
    check-cast v3, Lbc/a;

    .line 454
    .line 455
    iget-wide v5, v3, Lbc/a;->x:J

    .line 456
    .line 457
    move-object/from16 v26, v10

    .line 458
    .line 459
    const-wide/16 v9, 0x0

    .line 460
    .line 461
    const-wide/16 v11, 0x0

    .line 462
    .line 463
    const-wide/16 v7, 0x0

    .line 464
    .line 465
    const/16 v14, 0xe

    .line 466
    .line 467
    move-object/from16 v13, v26

    .line 468
    .line 469
    invoke-static/range {v5 .. v14}, Lw0/C;->a(JJJJLz0/n;I)Lw0/B;

    .line 470
    .line 471
    .line 472
    move-result-object v9

    .line 473
    move-object v10, v13

    .line 474
    const v3, 0x46605c19

    .line 475
    .line 476
    .line 477
    invoke-virtual {v10, v3}, Lz0/q;->P(I)V

    .line 478
    .line 479
    .line 480
    and-int/lit8 v3, p3, 0x70

    .line 481
    .line 482
    const/4 v5, 0x0

    .line 483
    const/16 v6, 0x20

    .line 484
    .line 485
    if-ne v3, v6, :cond_7

    .line 486
    .line 487
    const/4 v3, 0x1

    .line 488
    :goto_5
    move-object/from16 v6, v35

    .line 489
    .line 490
    goto :goto_6

    .line 491
    :cond_7
    move v3, v5

    .line 492
    goto :goto_5

    .line 493
    :goto_6
    invoke-virtual {v10, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 494
    .line 495
    .line 496
    move-result v7

    .line 497
    or-int/2addr v3, v7

    .line 498
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v7

    .line 502
    if-nez v3, :cond_8

    .line 503
    .line 504
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 505
    .line 506
    if-ne v7, v3, :cond_9

    .line 507
    .line 508
    :cond_8
    new-instance v7, Lcom/apple/android/music/common/fragment/e;

    .line 509
    .line 510
    const/4 v3, 0x1

    .line 511
    invoke-direct {v7, v2, v6, v3}, Lcom/apple/android/music/common/fragment/e;-><init>(Lai/f;Ljava/lang/Object;I)V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v10, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 515
    .line 516
    .line 517
    :cond_9
    check-cast v7, Loi/a;

    .line 518
    .line 519
    invoke-virtual {v10, v5}, Lz0/q;->Y(Z)V

    .line 520
    .line 521
    .line 522
    sget-object v14, Lk8/o;->a:LH0/h;

    .line 523
    .line 524
    const/4 v12, 0x0

    .line 525
    const/4 v13, 0x0

    .line 526
    move-object v5, v7

    .line 527
    const/4 v7, 0x0

    .line 528
    const/4 v8, 0x0

    .line 529
    move-object/from16 v26, v10

    .line 530
    .line 531
    const/4 v10, 0x0

    .line 532
    const/4 v11, 0x0

    .line 533
    const/high16 v16, 0x30000000

    .line 534
    .line 535
    const/16 v17, 0x1ec

    .line 536
    .line 537
    move-object v6, v4

    .line 538
    move-object/from16 v15, v26

    .line 539
    .line 540
    invoke-static/range {v5 .. v17}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 541
    .line 542
    .line 543
    move-object v10, v15

    .line 544
    const/4 v3, 0x1

    .line 545
    invoke-virtual {v10, v3}, Lz0/q;->Y(Z)V

    .line 546
    .line 547
    .line 548
    :goto_7
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 549
    .line 550
    .line 551
    move-result-object v4

    .line 552
    if-eqz v4, :cond_a

    .line 553
    .line 554
    new-instance v5, Lg0/r;

    .line 555
    .line 556
    invoke-direct {v5, v1, v2, v0, v3}, Lg0/r;-><init>(LO0/i;Lai/f;II)V

    .line 557
    .line 558
    .line 559
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 560
    .line 561
    :cond_a
    return-void
.end method
