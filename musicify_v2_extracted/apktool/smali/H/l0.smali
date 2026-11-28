.class public final LH/l0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LI/C0;LO0/i;LI/E;Loi/l;LH0/h;Lz0/n;I)V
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
    move-object/from16 v5, p4

    .line 8
    .line 9
    move/from16 v6, p6

    .line 10
    .line 11
    const v0, -0x6fe6665e

    .line 12
    .line 13
    .line 14
    move-object/from16 v4, p5

    .line 15
    .line 16
    invoke-interface {v4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    and-int/lit8 v4, v6, 0x6

    .line 21
    .line 22
    if-nez v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    or-int/lit16 v4, v4, 0xc00

    .line 69
    .line 70
    and-int/lit16 v8, v6, 0x6000

    .line 71
    .line 72
    if-nez v8, :cond_7

    .line 73
    .line 74
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_6

    .line 79
    .line 80
    const/16 v8, 0x4000

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v8, 0x2000

    .line 84
    .line 85
    :goto_4
    or-int/2addr v4, v8

    .line 86
    :cond_7
    and-int/lit16 v8, v4, 0x2493

    .line 87
    .line 88
    const/16 v9, 0x2492

    .line 89
    .line 90
    const/4 v10, 0x1

    .line 91
    const/4 v11, 0x0

    .line 92
    if-eq v8, v9, :cond_8

    .line 93
    .line 94
    move v8, v10

    .line 95
    goto :goto_5

    .line 96
    :cond_8
    move v8, v11

    .line 97
    :goto_5
    and-int/lit8 v9, v4, 0x1

    .line 98
    .line 99
    invoke-virtual {v0, v9, v8}, Lz0/q;->s(IZ)Z

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    if-eqz v8, :cond_1a

    .line 104
    .line 105
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 106
    .line 107
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    if-ne v9, v8, :cond_9

    .line 112
    .line 113
    sget-object v9, LH/d0;->a:LH/d0;

    .line 114
    .line 115
    invoke-virtual {v0, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_9
    check-cast v9, Loi/l;

    .line 119
    .line 120
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v12

    .line 124
    iget-object v13, v1, LI/C0;->a:LI/b0;

    .line 125
    .line 126
    if-ne v12, v8, :cond_a

    .line 127
    .line 128
    new-instance v12, LM0/q;

    .line 129
    .line 130
    invoke-direct {v12}, LM0/q;-><init>()V

    .line 131
    .line 132
    .line 133
    iget-object v14, v13, LI/b0;->b:Lz0/C0;

    .line 134
    .line 135
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v14

    .line 139
    invoke-virtual {v12, v14}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    :cond_a
    check-cast v12, LM0/q;

    .line 146
    .line 147
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v14

    .line 151
    if-ne v14, v8, :cond_b

    .line 152
    .line 153
    invoke-static {}, LF/W;->b()LF/K;

    .line 154
    .line 155
    .line 156
    move-result-object v14

    .line 157
    invoke-virtual {v0, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    :cond_b
    check-cast v14, LF/K;

    .line 161
    .line 162
    iget-object v13, v13, LI/b0;->b:Lz0/C0;

    .line 163
    .line 164
    invoke-virtual {v13}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v13

    .line 168
    iget-object v15, v1, LI/C0;->d:Lz0/C0;

    .line 169
    .line 170
    invoke-virtual {v15}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v7

    .line 174
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    const v13, 0x12da4980

    .line 179
    .line 180
    .line 181
    if-eqz v7, :cond_11

    .line 182
    .line 183
    const v7, 0x13244968

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, v7}, Lz0/q;->P(I)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v12}, LM0/q;->size()I

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    if-ne v7, v10, :cond_d

    .line 194
    .line 195
    invoke-virtual {v12, v11}, LM0/q;->get(I)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v7

    .line 199
    invoke-virtual {v15}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v10

    .line 203
    invoke-static {v7, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v7

    .line 207
    if-nez v7, :cond_c

    .line 208
    .line 209
    goto :goto_7

    .line 210
    :cond_c
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 211
    .line 212
    .line 213
    :goto_6
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 214
    .line 215
    .line 216
    goto :goto_9

    .line 217
    :cond_d
    :goto_7
    const v7, 0x1326563a

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0, v7}, Lz0/q;->P(I)V

    .line 221
    .line 222
    .line 223
    and-int/lit8 v4, v4, 0xe

    .line 224
    .line 225
    const/4 v7, 0x4

    .line 226
    if-ne v4, v7, :cond_e

    .line 227
    .line 228
    const/4 v4, 0x1

    .line 229
    goto :goto_8

    .line 230
    :cond_e
    move v4, v11

    .line 231
    :goto_8
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v7

    .line 235
    if-nez v4, :cond_f

    .line 236
    .line 237
    if-ne v7, v8, :cond_10

    .line 238
    .line 239
    :cond_f
    new-instance v7, LH/e0;

    .line 240
    .line 241
    const/4 v4, 0x0

    .line 242
    invoke-direct {v7, v1, v4}, LH/e0;-><init>(Ljava/lang/Object;I)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    :cond_10
    check-cast v7, Loi/l;

    .line 249
    .line 250
    invoke-static {v12, v7}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 251
    .line 252
    .line 253
    invoke-virtual {v14}, LF/K;->g()V

    .line 254
    .line 255
    .line 256
    goto :goto_6

    .line 257
    :goto_9
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 258
    .line 259
    .line 260
    goto :goto_a

    .line 261
    :cond_11
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 262
    .line 263
    .line 264
    goto :goto_9

    .line 265
    :goto_a
    invoke-virtual {v15}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    invoke-virtual {v14, v4}, LF/V;->a(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v4

    .line 273
    if-nez v4, :cond_16

    .line 274
    .line 275
    const v4, 0x132a41bb

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v12}, LM0/q;->listIterator()Ljava/util/ListIterator;

    .line 282
    .line 283
    .line 284
    move-result-object v4

    .line 285
    move v7, v11

    .line 286
    :goto_b
    move-object v8, v4

    .line 287
    check-cast v8, LM0/u;

    .line 288
    .line 289
    invoke-virtual {v8}, LM0/u;->hasNext()Z

    .line 290
    .line 291
    .line 292
    move-result v10

    .line 293
    const/4 v13, -0x1

    .line 294
    if-eqz v10, :cond_13

    .line 295
    .line 296
    invoke-virtual {v8}, LM0/u;->next()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v8

    .line 300
    invoke-interface {v9, v8}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v8

    .line 304
    invoke-virtual {v15}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v10

    .line 308
    invoke-interface {v9, v10}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v8

    .line 316
    if-eqz v8, :cond_12

    .line 317
    .line 318
    goto :goto_c

    .line 319
    :cond_12
    add-int/lit8 v7, v7, 0x1

    .line 320
    .line 321
    goto :goto_b

    .line 322
    :cond_13
    move v7, v13

    .line 323
    :goto_c
    if-ne v7, v13, :cond_14

    .line 324
    .line 325
    invoke-virtual {v15}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    invoke-virtual {v12, v4}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    goto :goto_d

    .line 333
    :cond_14
    invoke-virtual {v15}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v4

    .line 337
    invoke-virtual {v12, v7, v4}, LM0/q;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    :goto_d
    invoke-virtual {v14}, LF/K;->g()V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v12}, LM0/q;->size()I

    .line 344
    .line 345
    .line 346
    move-result v4

    .line 347
    move v7, v11

    .line 348
    :goto_e
    if-ge v7, v4, :cond_15

    .line 349
    .line 350
    invoke-virtual {v12, v7}, LM0/q;->get(I)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v8

    .line 354
    new-instance v10, LH/j0;

    .line 355
    .line 356
    invoke-direct {v10, v1, v3, v8, v5}, LH/j0;-><init>(LI/C0;LI/E;Ljava/lang/Object;LH0/h;)V

    .line 357
    .line 358
    .line 359
    const v13, -0x37b2e7f5

    .line 360
    .line 361
    .line 362
    const/4 v15, 0x1

    .line 363
    invoke-static {v13, v15, v10, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 364
    .line 365
    .line 366
    move-result-object v10

    .line 367
    invoke-virtual {v14, v8, v10}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    add-int/lit8 v7, v7, 0x1

    .line 371
    .line 372
    goto :goto_e

    .line 373
    :cond_15
    :goto_f
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 374
    .line 375
    .line 376
    goto :goto_10

    .line 377
    :cond_16
    invoke-virtual {v0, v13}, Lz0/q;->P(I)V

    .line 378
    .line 379
    .line 380
    goto :goto_f

    .line 381
    :goto_10
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 382
    .line 383
    invoke-static {v4, v11}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 384
    .line 385
    .line 386
    move-result-object v4

    .line 387
    iget-wide v7, v0, Lz0/q;->T:J

    .line 388
    .line 389
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 390
    .line 391
    .line 392
    move-result v7

    .line 393
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 394
    .line 395
    .line 396
    move-result-object v8

    .line 397
    invoke-static {v2, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 398
    .line 399
    .line 400
    move-result-object v10

    .line 401
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 402
    .line 403
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 404
    .line 405
    .line 406
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 407
    .line 408
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 409
    .line 410
    .line 411
    iget-boolean v15, v0, Lz0/q;->S:Z

    .line 412
    .line 413
    if-eqz v15, :cond_17

    .line 414
    .line 415
    invoke-virtual {v0, v13}, Lz0/q;->H(Loi/a;)V

    .line 416
    .line 417
    .line 418
    goto :goto_11

    .line 419
    :cond_17
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 420
    .line 421
    .line 422
    :goto_11
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 423
    .line 424
    invoke-static {v4, v13, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 425
    .line 426
    .line 427
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 428
    .line 429
    invoke-static {v8, v4, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 430
    .line 431
    .line 432
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 433
    .line 434
    .line 435
    move-result-object v4

    .line 436
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 437
    .line 438
    invoke-static {v0, v4, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 439
    .line 440
    .line 441
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 442
    .line 443
    invoke-static {v0, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 444
    .line 445
    .line 446
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 447
    .line 448
    invoke-static {v10, v4, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 449
    .line 450
    .line 451
    const v4, -0x4e3e53b8

    .line 452
    .line 453
    .line 454
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v12}, LM0/q;->size()I

    .line 458
    .line 459
    .line 460
    move-result v4

    .line 461
    move v7, v11

    .line 462
    :goto_12
    if-ge v7, v4, :cond_19

    .line 463
    .line 464
    invoke-virtual {v12, v7}, LM0/q;->get(I)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v8

    .line 468
    const v10, 0x45d4d0b9

    .line 469
    .line 470
    .line 471
    invoke-interface {v9, v8}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object v13

    .line 475
    invoke-virtual {v0, v10, v13}, Lz0/q;->F(ILjava/lang/Object;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v14, v8}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v8

    .line 482
    check-cast v8, Loi/p;

    .line 483
    .line 484
    if-nez v8, :cond_18

    .line 485
    .line 486
    const v8, 0x74c5d4d0

    .line 487
    .line 488
    .line 489
    invoke-virtual {v0, v8}, Lz0/q;->P(I)V

    .line 490
    .line 491
    .line 492
    :goto_13
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 493
    .line 494
    .line 495
    goto :goto_14

    .line 496
    :cond_18
    const v10, 0x45d4d551

    .line 497
    .line 498
    .line 499
    invoke-virtual {v0, v10}, Lz0/q;->P(I)V

    .line 500
    .line 501
    .line 502
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 503
    .line 504
    .line 505
    move-result-object v10

    .line 506
    invoke-interface {v8, v0, v10}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    goto :goto_13

    .line 510
    :goto_14
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 511
    .line 512
    .line 513
    add-int/lit8 v7, v7, 0x1

    .line 514
    .line 515
    goto :goto_12

    .line 516
    :cond_19
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 517
    .line 518
    .line 519
    const/4 v15, 0x1

    .line 520
    invoke-virtual {v0, v15}, Lz0/q;->Y(Z)V

    .line 521
    .line 522
    .line 523
    move-object v4, v9

    .line 524
    goto :goto_15

    .line 525
    :cond_1a
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 526
    .line 527
    .line 528
    move-object/from16 v4, p3

    .line 529
    .line 530
    :goto_15
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 531
    .line 532
    .line 533
    move-result-object v7

    .line 534
    if-eqz v7, :cond_1b

    .line 535
    .line 536
    new-instance v0, LH/k0;

    .line 537
    .line 538
    invoke-direct/range {v0 .. v6}, LH/k0;-><init>(LI/C0;LO0/i;LI/E;Loi/l;LH0/h;I)V

    .line 539
    .line 540
    .line 541
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 542
    .line 543
    :cond_1b
    return-void
.end method

.method public static final b(Ljava/lang/Object;LO0/i;LI/E;Ljava/lang/String;LH0/h;Lz0/n;II)V
    .locals 14

    .line 1
    move/from16 v6, p6

    .line 2
    .line 3
    const v0, -0x1e970fed

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p5

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v12

    .line 12
    and-int/lit8 v0, v6, 0x6

    .line 13
    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    and-int/lit8 v0, v6, 0x8

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v12, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v12, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    :goto_0
    if-eqz v0, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x4

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v0, 0x2

    .line 34
    :goto_1
    or-int/2addr v0, v6

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    move v0, v6

    .line 37
    :goto_2
    and-int/lit8 v1, p7, 0x2

    .line 38
    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    or-int/lit8 v0, v0, 0x30

    .line 42
    .line 43
    goto :goto_4

    .line 44
    :cond_3
    and-int/lit8 v2, v6, 0x30

    .line 45
    .line 46
    if-nez v2, :cond_5

    .line 47
    .line 48
    invoke-virtual {v12, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_4

    .line 53
    .line 54
    const/16 v2, 0x20

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_4
    const/16 v2, 0x10

    .line 58
    .line 59
    :goto_3
    or-int/2addr v0, v2

    .line 60
    :cond_5
    :goto_4
    and-int/lit16 v2, v6, 0x180

    .line 61
    .line 62
    move-object/from16 v9, p2

    .line 63
    .line 64
    if-nez v2, :cond_7

    .line 65
    .line 66
    invoke-virtual {v12, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_6

    .line 71
    .line 72
    const/16 v2, 0x100

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_6
    const/16 v2, 0x80

    .line 76
    .line 77
    :goto_5
    or-int/2addr v0, v2

    .line 78
    :cond_7
    and-int/lit8 v2, p7, 0x8

    .line 79
    .line 80
    if-eqz v2, :cond_9

    .line 81
    .line 82
    or-int/lit16 v0, v0, 0xc00

    .line 83
    .line 84
    :cond_8
    move-object/from16 v3, p3

    .line 85
    .line 86
    goto :goto_7

    .line 87
    :cond_9
    and-int/lit16 v3, v6, 0xc00

    .line 88
    .line 89
    if-nez v3, :cond_8

    .line 90
    .line 91
    move-object/from16 v3, p3

    .line 92
    .line 93
    invoke-virtual {v12, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_a

    .line 98
    .line 99
    const/16 v4, 0x800

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_a
    const/16 v4, 0x400

    .line 103
    .line 104
    :goto_6
    or-int/2addr v0, v4

    .line 105
    :goto_7
    and-int/lit16 v4, v6, 0x6000

    .line 106
    .line 107
    move-object/from16 v11, p4

    .line 108
    .line 109
    if-nez v4, :cond_c

    .line 110
    .line 111
    invoke-virtual {v12, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-eqz v4, :cond_b

    .line 116
    .line 117
    const/16 v4, 0x4000

    .line 118
    .line 119
    goto :goto_8

    .line 120
    :cond_b
    const/16 v4, 0x2000

    .line 121
    .line 122
    :goto_8
    or-int/2addr v0, v4

    .line 123
    :cond_c
    and-int/lit16 v4, v0, 0x2493

    .line 124
    .line 125
    const/16 v5, 0x2492

    .line 126
    .line 127
    const/4 v7, 0x0

    .line 128
    if-eq v4, v5, :cond_d

    .line 129
    .line 130
    const/4 v4, 0x1

    .line 131
    goto :goto_9

    .line 132
    :cond_d
    move v4, v7

    .line 133
    :goto_9
    and-int/lit8 v5, v0, 0x1

    .line 134
    .line 135
    invoke-virtual {v12, v5, v4}, Lz0/q;->s(IZ)Z

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    if-eqz v4, :cond_10

    .line 140
    .line 141
    if-eqz v1, :cond_e

    .line 142
    .line 143
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 144
    .line 145
    :cond_e
    move-object v8, p1

    .line 146
    if-eqz v2, :cond_f

    .line 147
    .line 148
    const-string p1, "Crossfade"

    .line 149
    .line 150
    goto :goto_a

    .line 151
    :cond_f
    move-object p1, v3

    .line 152
    :goto_a
    and-int/lit8 v1, v0, 0xe

    .line 153
    .line 154
    shr-int/lit8 v2, v0, 0x6

    .line 155
    .line 156
    and-int/lit8 v2, v2, 0x70

    .line 157
    .line 158
    or-int/2addr v1, v2

    .line 159
    invoke-static {p0, p1, v12, v1, v7}, LI/P0;->e(Ljava/lang/Object;Ljava/lang/String;Lz0/n;II)LI/C0;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    const v1, 0xe3f0

    .line 164
    .line 165
    .line 166
    and-int v13, v0, v1

    .line 167
    .line 168
    const/4 v10, 0x0

    .line 169
    invoke-static/range {v7 .. v13}, LH/l0;->a(LI/C0;LO0/i;LI/E;Loi/l;LH0/h;Lz0/n;I)V

    .line 170
    .line 171
    .line 172
    move-object v4, p1

    .line 173
    move-object v2, v8

    .line 174
    goto :goto_b

    .line 175
    :cond_10
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 176
    .line 177
    .line 178
    move-object v2, p1

    .line 179
    move-object v4, v3

    .line 180
    :goto_b
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    if-eqz p1, :cond_11

    .line 185
    .line 186
    new-instance v0, LH/c0;

    .line 187
    .line 188
    move-object v1, p0

    .line 189
    move-object/from16 v3, p2

    .line 190
    .line 191
    move-object/from16 v5, p4

    .line 192
    .line 193
    move/from16 v7, p7

    .line 194
    .line 195
    invoke-direct/range {v0 .. v7}, LH/c0;-><init>(Ljava/lang/Object;LO0/i;LI/E;Ljava/lang/String;LH0/h;II)V

    .line 196
    .line 197
    .line 198
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 199
    .line 200
    :cond_11
    return-void
.end method
