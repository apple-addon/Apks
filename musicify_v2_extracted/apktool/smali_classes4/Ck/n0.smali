.class public final LCk/n0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCk/n0$a;
    }
.end annotation


# direct methods
.method public static final a(LU/d;LCk/r0;Ljava/lang/Integer;LO0/i;ZLO0/i;LH0/h;Lz0/n;I)V
    .locals 18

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
    move/from16 v0, p8

    .line 8
    .line 9
    const-string v4, "<this>"

    .line 10
    .line 11
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v4, "state"

    .line 15
    .line 16
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const v4, 0x5706cf7e

    .line 20
    .line 21
    .line 22
    move-object/from16 v5, p7

    .line 23
    .line 24
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v8

    .line 28
    and-int/lit8 v4, v0, 0x6

    .line 29
    .line 30
    if-nez v4, :cond_1

    .line 31
    .line 32
    invoke-virtual {v8, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    const/4 v4, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v4, 0x2

    .line 41
    :goto_0
    or-int/2addr v4, v0

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v4, v0

    .line 44
    :goto_1
    and-int/lit8 v6, v0, 0x30

    .line 45
    .line 46
    const/16 v7, 0x20

    .line 47
    .line 48
    if-nez v6, :cond_3

    .line 49
    .line 50
    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_2

    .line 55
    .line 56
    move v6, v7

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    const/16 v6, 0x10

    .line 59
    .line 60
    :goto_2
    or-int/2addr v4, v6

    .line 61
    :cond_3
    and-int/lit16 v6, v0, 0x180

    .line 62
    .line 63
    if-nez v6, :cond_5

    .line 64
    .line 65
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-eqz v6, :cond_4

    .line 70
    .line 71
    const/16 v6, 0x100

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_4
    const/16 v6, 0x80

    .line 75
    .line 76
    :goto_3
    or-int/2addr v4, v6

    .line 77
    :cond_5
    or-int/lit16 v4, v4, 0x6c00

    .line 78
    .line 79
    const/high16 v6, 0x30000

    .line 80
    .line 81
    and-int/2addr v6, v0

    .line 82
    move-object/from16 v10, p5

    .line 83
    .line 84
    if-nez v6, :cond_7

    .line 85
    .line 86
    invoke-virtual {v8, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-eqz v6, :cond_6

    .line 91
    .line 92
    const/high16 v6, 0x20000

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_6
    const/high16 v6, 0x10000

    .line 96
    .line 97
    :goto_4
    or-int/2addr v4, v6

    .line 98
    :cond_7
    const/high16 v6, 0x180000

    .line 99
    .line 100
    and-int/2addr v6, v0

    .line 101
    if-nez v6, :cond_9

    .line 102
    .line 103
    move-object/from16 v6, p6

    .line 104
    .line 105
    invoke-virtual {v8, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    if-eqz v9, :cond_8

    .line 110
    .line 111
    const/high16 v9, 0x100000

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_8
    const/high16 v9, 0x80000

    .line 115
    .line 116
    :goto_5
    or-int/2addr v4, v9

    .line 117
    goto :goto_6

    .line 118
    :cond_9
    move-object/from16 v6, p6

    .line 119
    .line 120
    :goto_6
    const v9, 0x92493

    .line 121
    .line 122
    .line 123
    and-int/2addr v9, v4

    .line 124
    const v11, 0x92492

    .line 125
    .line 126
    .line 127
    if-ne v9, v11, :cond_b

    .line 128
    .line 129
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    if-nez v9, :cond_a

    .line 134
    .line 135
    goto :goto_7

    .line 136
    :cond_a
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 137
    .line 138
    .line 139
    move-object/from16 v4, p3

    .line 140
    .line 141
    move/from16 v5, p4

    .line 142
    .line 143
    goto/16 :goto_12

    .line 144
    .line 145
    :cond_b
    :goto_7
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 146
    .line 147
    .line 148
    and-int/lit8 v9, v0, 0x1

    .line 149
    .line 150
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 151
    .line 152
    if-eqz v9, :cond_d

    .line 153
    .line 154
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 155
    .line 156
    .line 157
    move-result v9

    .line 158
    if-eqz v9, :cond_c

    .line 159
    .line 160
    goto :goto_8

    .line 161
    :cond_c
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 162
    .line 163
    .line 164
    move-object/from16 v13, p3

    .line 165
    .line 166
    move/from16 v9, p4

    .line 167
    .line 168
    goto :goto_9

    .line 169
    :cond_d
    :goto_8
    move-object v13, v11

    .line 170
    const/4 v9, 0x1

    .line 171
    :goto_9
    invoke-virtual {v8}, Lz0/q;->Z()V

    .line 172
    .line 173
    .line 174
    const v14, -0x631e8484

    .line 175
    .line 176
    .line 177
    invoke-virtual {v8, v14}, Lz0/q;->P(I)V

    .line 178
    .line 179
    .line 180
    and-int/lit8 v14, v4, 0x70

    .line 181
    .line 182
    const/4 v15, 0x0

    .line 183
    if-ne v14, v7, :cond_e

    .line 184
    .line 185
    const/16 v16, 0x1

    .line 186
    .line 187
    goto :goto_a

    .line 188
    :cond_e
    move/from16 v16, v15

    .line 189
    .line 190
    :goto_a
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 195
    .line 196
    if-nez v16, :cond_f

    .line 197
    .line 198
    if-ne v7, v5, :cond_10

    .line 199
    .line 200
    :cond_f
    new-instance v7, LCk/h0;

    .line 201
    .line 202
    const/4 v12, 0x0

    .line 203
    invoke-direct {v7, v2, v12}, LCk/h0;-><init>(Ljava/lang/Object;I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v8, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_10
    check-cast v7, Loi/a;

    .line 210
    .line 211
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 212
    .line 213
    .line 214
    invoke-static {v7}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    new-instance v12, LCk/E;

    .line 219
    .line 220
    const/4 v15, 0x0

    .line 221
    invoke-direct {v12, v3, v15, v2}, LCk/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    invoke-static {v12}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 225
    .line 226
    .line 227
    move-result-object v12

    .line 228
    invoke-virtual {v12}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v15

    .line 232
    check-cast v15, Ljava/lang/Boolean;

    .line 233
    .line 234
    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    .line 235
    .line 236
    .line 237
    move-result v15

    .line 238
    if-eqz v15, :cond_19

    .line 239
    .line 240
    const v15, -0xb03e01

    .line 241
    .line 242
    .line 243
    invoke-virtual {v8, v15}, Lz0/q;->P(I)V

    .line 244
    .line 245
    .line 246
    invoke-static {v11}, Lcom/apple/android/music/library3/X0;->j(LO0/i;)LO0/i;

    .line 247
    .line 248
    .line 249
    move-result-object v15

    .line 250
    invoke-virtual {v7}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v7

    .line 254
    check-cast v7, LO/D0;

    .line 255
    .line 256
    sget-object v17, LCk/n0$a;->a:[I

    .line 257
    .line 258
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 259
    .line 260
    .line 261
    move-result v7

    .line 262
    aget v7, v17, v7

    .line 263
    .line 264
    const/4 v0, 0x1

    .line 265
    if-eq v7, v0, :cond_15

    .line 266
    .line 267
    const/4 v0, 0x2

    .line 268
    if-ne v7, v0, :cond_14

    .line 269
    .line 270
    const v0, -0x631e51da

    .line 271
    .line 272
    .line 273
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 274
    .line 275
    .line 276
    const v0, -0x631e5028

    .line 277
    .line 278
    .line 279
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 280
    .line 281
    .line 282
    const/16 v0, 0x20

    .line 283
    .line 284
    if-ne v14, v0, :cond_11

    .line 285
    .line 286
    const/16 v16, 0x1

    .line 287
    .line 288
    goto :goto_b

    .line 289
    :cond_11
    const/16 v16, 0x0

    .line 290
    .line 291
    :goto_b
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    if-nez v16, :cond_12

    .line 296
    .line 297
    if-ne v0, v5, :cond_13

    .line 298
    .line 299
    :cond_12
    new-instance v0, LCk/j0;

    .line 300
    .line 301
    const/4 v5, 0x0

    .line 302
    invoke-direct {v0, v2, v5}, LCk/j0;-><init>(Ljava/lang/Object;I)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v8, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    :cond_13
    check-cast v0, Loi/l;

    .line 309
    .line 310
    const/4 v5, 0x0

    .line 311
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 312
    .line 313
    .line 314
    invoke-static {v11, v0}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 319
    .line 320
    .line 321
    goto :goto_d

    .line 322
    :cond_14
    const/4 v5, 0x0

    .line 323
    const v0, -0x631e6c32

    .line 324
    .line 325
    .line 326
    invoke-static {v0, v8, v5}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    throw v0

    .line 331
    :cond_15
    const v0, -0x631e645a

    .line 332
    .line 333
    .line 334
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 335
    .line 336
    .line 337
    const v0, -0x631e62a8

    .line 338
    .line 339
    .line 340
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 341
    .line 342
    .line 343
    const/16 v0, 0x20

    .line 344
    .line 345
    if-ne v14, v0, :cond_16

    .line 346
    .line 347
    const/16 v16, 0x1

    .line 348
    .line 349
    goto :goto_c

    .line 350
    :cond_16
    const/16 v16, 0x0

    .line 351
    .line 352
    :goto_c
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    if-nez v16, :cond_17

    .line 357
    .line 358
    if-ne v0, v5, :cond_18

    .line 359
    .line 360
    :cond_17
    new-instance v0, LCk/i0;

    .line 361
    .line 362
    const/4 v5, 0x0

    .line 363
    invoke-direct {v0, v2, v5}, LCk/i0;-><init>(Ljava/lang/Object;I)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v8, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    :cond_18
    check-cast v0, Loi/l;

    .line 370
    .line 371
    const/4 v5, 0x0

    .line 372
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 373
    .line 374
    .line 375
    invoke-static {v11, v0}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 380
    .line 381
    .line 382
    :goto_d
    invoke-interface {v15, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 387
    .line 388
    .line 389
    goto/16 :goto_11

    .line 390
    .line 391
    :cond_19
    iget-object v0, v2, LCk/K;->s:Lz0/C0;

    .line 392
    .line 393
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    move-result v0

    .line 401
    if-eqz v0, :cond_22

    .line 402
    .line 403
    const v0, -0xa9441d

    .line 404
    .line 405
    .line 406
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 407
    .line 408
    .line 409
    invoke-static {v11}, Lcom/apple/android/music/library3/X0;->j(LO0/i;)LO0/i;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    invoke-virtual {v7}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v7

    .line 417
    check-cast v7, LO/D0;

    .line 418
    .line 419
    sget-object v15, LCk/n0$a;->a:[I

    .line 420
    .line 421
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 422
    .line 423
    .line 424
    move-result v7

    .line 425
    aget v7, v15, v7

    .line 426
    .line 427
    const/4 v15, 0x1

    .line 428
    if-eq v7, v15, :cond_1e

    .line 429
    .line 430
    const/4 v15, 0x2

    .line 431
    if-ne v7, v15, :cond_1d

    .line 432
    .line 433
    const v7, -0x631e168c

    .line 434
    .line 435
    .line 436
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 437
    .line 438
    .line 439
    const v7, -0x631e14da

    .line 440
    .line 441
    .line 442
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 443
    .line 444
    .line 445
    const/16 v7, 0x20

    .line 446
    .line 447
    if-ne v14, v7, :cond_1a

    .line 448
    .line 449
    const/16 v16, 0x1

    .line 450
    .line 451
    goto :goto_e

    .line 452
    :cond_1a
    const/16 v16, 0x0

    .line 453
    .line 454
    :goto_e
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object v7

    .line 458
    if-nez v16, :cond_1b

    .line 459
    .line 460
    if-ne v7, v5, :cond_1c

    .line 461
    .line 462
    :cond_1b
    new-instance v7, LCk/l0;

    .line 463
    .line 464
    const/4 v5, 0x0

    .line 465
    invoke-direct {v7, v2, v5}, LCk/l0;-><init>(Ljava/lang/Object;I)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v8, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 469
    .line 470
    .line 471
    :cond_1c
    check-cast v7, Loi/l;

    .line 472
    .line 473
    const/4 v5, 0x0

    .line 474
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 475
    .line 476
    .line 477
    invoke-static {v11, v7}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 478
    .line 479
    .line 480
    move-result-object v7

    .line 481
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 482
    .line 483
    .line 484
    goto :goto_10

    .line 485
    :cond_1d
    const/4 v5, 0x0

    .line 486
    const v0, -0x631e3296

    .line 487
    .line 488
    .line 489
    invoke-static {v0, v8, v5}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    throw v0

    .line 494
    :cond_1e
    const v7, -0x631e2acc

    .line 495
    .line 496
    .line 497
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 498
    .line 499
    .line 500
    const v7, -0x631e291a

    .line 501
    .line 502
    .line 503
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 504
    .line 505
    .line 506
    const/16 v7, 0x20

    .line 507
    .line 508
    if-ne v14, v7, :cond_1f

    .line 509
    .line 510
    const/16 v16, 0x1

    .line 511
    .line 512
    goto :goto_f

    .line 513
    :cond_1f
    const/16 v16, 0x0

    .line 514
    .line 515
    :goto_f
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v7

    .line 519
    if-nez v16, :cond_20

    .line 520
    .line 521
    if-ne v7, v5, :cond_21

    .line 522
    .line 523
    :cond_20
    new-instance v7, LCk/k0;

    .line 524
    .line 525
    const/4 v5, 0x0

    .line 526
    invoke-direct {v7, v2, v5}, LCk/k0;-><init>(Ljava/lang/Object;I)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v8, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 530
    .line 531
    .line 532
    :cond_21
    check-cast v7, Loi/l;

    .line 533
    .line 534
    const/4 v5, 0x0

    .line 535
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 536
    .line 537
    .line 538
    invoke-static {v11, v7}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 539
    .line 540
    .line 541
    move-result-object v7

    .line 542
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 543
    .line 544
    .line 545
    :goto_10
    invoke-interface {v0, v7}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 550
    .line 551
    .line 552
    goto :goto_11

    .line 553
    :cond_22
    const/4 v5, 0x0

    .line 554
    const v0, -0xa2b4e8

    .line 555
    .line 556
    .line 557
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 561
    .line 562
    .line 563
    move-object v0, v10

    .line 564
    :goto_11
    invoke-interface {v13, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 565
    .line 566
    .line 567
    move-result-object v0

    .line 568
    invoke-virtual {v12}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    move-result-object v5

    .line 572
    check-cast v5, Ljava/lang/Boolean;

    .line 573
    .line 574
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 575
    .line 576
    .line 577
    move-result v5

    .line 578
    shr-int/lit8 v4, v4, 0x3

    .line 579
    .line 580
    const v7, 0x71c7e

    .line 581
    .line 582
    .line 583
    and-int/2addr v4, v7

    .line 584
    move-object v7, v6

    .line 585
    move v6, v5

    .line 586
    move v5, v9

    .line 587
    move v9, v4

    .line 588
    move-object v4, v0

    .line 589
    invoke-static/range {v2 .. v9}, LCk/z;->a(LCk/K;Ljava/lang/Object;LO0/i;ZZLH0/h;Lz0/n;I)V

    .line 590
    .line 591
    .line 592
    move-object v4, v13

    .line 593
    :goto_12
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 594
    .line 595
    .line 596
    move-result-object v9

    .line 597
    if-eqz v9, :cond_23

    .line 598
    .line 599
    new-instance v0, LCk/m0;

    .line 600
    .line 601
    move-object/from16 v2, p1

    .line 602
    .line 603
    move-object/from16 v3, p2

    .line 604
    .line 605
    move-object/from16 v7, p6

    .line 606
    .line 607
    move/from16 v8, p8

    .line 608
    .line 609
    move-object v6, v10

    .line 610
    invoke-direct/range {v0 .. v8}, LCk/m0;-><init>(LU/d;LCk/r0;Ljava/lang/Integer;LO0/i;ZLO0/i;LH0/h;I)V

    .line 611
    .line 612
    .line 613
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 614
    .line 615
    :cond_23
    return-void
.end method
