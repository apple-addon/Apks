.class public final Lk8/U0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LU/L;Ljava/lang/String;Lcom/apple/android/music/concerts/z;Lj8/C;LSb/B3;Lj8/C;Loi/l;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;FLN8/q;Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v12, p1

    .line 4
    .line 5
    move-object/from16 v13, p2

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move-object/from16 v14, p6

    .line 10
    .line 11
    move-object/from16 v9, p10

    .line 12
    .line 13
    move/from16 v15, p12

    .line 14
    .line 15
    const-string v0, "listState"

    .line 16
    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "searchResultUiState"

    .line 21
    .line 22
    invoke-static {v13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "recentLocationsState"

    .line 26
    .line 27
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "onUpdateSelection"

    .line 31
    .line 32
    invoke-static {v14, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "metricProvider"

    .line 36
    .line 37
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const v0, -0xffac99d

    .line 41
    .line 42
    .line 43
    move-object/from16 v2, p11

    .line 44
    .line 45
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    and-int/lit8 v2, v15, 0x6

    .line 50
    .line 51
    if-nez v2, :cond_1

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    const/4 v2, 0x4

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/4 v2, 0x2

    .line 62
    :goto_0
    or-int/2addr v2, v15

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    move v2, v15

    .line 65
    :goto_1
    and-int/lit8 v6, v15, 0x30

    .line 66
    .line 67
    if-nez v6, :cond_3

    .line 68
    .line 69
    invoke-virtual {v0, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_2

    .line 74
    .line 75
    const/16 v6, 0x20

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    const/16 v6, 0x10

    .line 79
    .line 80
    :goto_2
    or-int/2addr v2, v6

    .line 81
    :cond_3
    and-int/lit16 v6, v15, 0x180

    .line 82
    .line 83
    if-nez v6, :cond_5

    .line 84
    .line 85
    invoke-virtual {v0, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    if-eqz v6, :cond_4

    .line 90
    .line 91
    const/16 v6, 0x100

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_4
    const/16 v6, 0x80

    .line 95
    .line 96
    :goto_3
    or-int/2addr v2, v6

    .line 97
    :cond_5
    and-int/lit16 v6, v15, 0xc00

    .line 98
    .line 99
    if-nez v6, :cond_7

    .line 100
    .line 101
    move-object/from16 v6, p3

    .line 102
    .line 103
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    if-eqz v8, :cond_6

    .line 108
    .line 109
    const/16 v8, 0x800

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_6
    const/16 v8, 0x400

    .line 113
    .line 114
    :goto_4
    or-int/2addr v2, v8

    .line 115
    goto :goto_5

    .line 116
    :cond_7
    move-object/from16 v6, p3

    .line 117
    .line 118
    :goto_5
    and-int/lit16 v8, v15, 0x6000

    .line 119
    .line 120
    if-nez v8, :cond_9

    .line 121
    .line 122
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    if-eqz v8, :cond_8

    .line 127
    .line 128
    const/16 v8, 0x4000

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :cond_8
    const/16 v8, 0x2000

    .line 132
    .line 133
    :goto_6
    or-int/2addr v2, v8

    .line 134
    :cond_9
    const/high16 v8, 0x30000

    .line 135
    .line 136
    and-int/2addr v8, v15

    .line 137
    if-nez v8, :cond_b

    .line 138
    .line 139
    move-object/from16 v8, p5

    .line 140
    .line 141
    invoke-virtual {v0, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v16

    .line 145
    if-eqz v16, :cond_a

    .line 146
    .line 147
    const/high16 v16, 0x20000

    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_a
    const/high16 v16, 0x10000

    .line 151
    .line 152
    :goto_7
    or-int v2, v2, v16

    .line 153
    .line 154
    goto :goto_8

    .line 155
    :cond_b
    move-object/from16 v8, p5

    .line 156
    .line 157
    :goto_8
    const/high16 v16, 0x180000

    .line 158
    .line 159
    and-int v16, v15, v16

    .line 160
    .line 161
    if-nez v16, :cond_d

    .line 162
    .line 163
    invoke-virtual {v0, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v16

    .line 167
    if-eqz v16, :cond_c

    .line 168
    .line 169
    const/high16 v16, 0x100000

    .line 170
    .line 171
    goto :goto_9

    .line 172
    :cond_c
    const/high16 v16, 0x80000

    .line 173
    .line 174
    :goto_9
    or-int v2, v2, v16

    .line 175
    .line 176
    :cond_d
    const/high16 v16, 0xc00000

    .line 177
    .line 178
    and-int v16, v15, v16

    .line 179
    .line 180
    move-object/from16 v10, p7

    .line 181
    .line 182
    if-nez v16, :cond_f

    .line 183
    .line 184
    invoke-virtual {v0, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v17

    .line 188
    if-eqz v17, :cond_e

    .line 189
    .line 190
    const/high16 v17, 0x800000

    .line 191
    .line 192
    goto :goto_a

    .line 193
    :cond_e
    const/high16 v17, 0x400000

    .line 194
    .line 195
    :goto_a
    or-int v2, v2, v17

    .line 196
    .line 197
    :cond_f
    const/high16 v17, 0x6000000

    .line 198
    .line 199
    and-int v17, v15, v17

    .line 200
    .line 201
    move-object/from16 v7, p8

    .line 202
    .line 203
    if-nez v17, :cond_11

    .line 204
    .line 205
    invoke-virtual {v0, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v18

    .line 209
    if-eqz v18, :cond_10

    .line 210
    .line 211
    const/high16 v18, 0x4000000

    .line 212
    .line 213
    goto :goto_b

    .line 214
    :cond_10
    const/high16 v18, 0x2000000

    .line 215
    .line 216
    :goto_b
    or-int v2, v2, v18

    .line 217
    .line 218
    :cond_11
    const/high16 v18, 0x30000000

    .line 219
    .line 220
    and-int v18, v15, v18

    .line 221
    .line 222
    move/from16 v11, p9

    .line 223
    .line 224
    if-nez v18, :cond_13

    .line 225
    .line 226
    invoke-virtual {v0, v11}, Lz0/q;->d(F)Z

    .line 227
    .line 228
    .line 229
    move-result v19

    .line 230
    if-eqz v19, :cond_12

    .line 231
    .line 232
    const/high16 v19, 0x20000000

    .line 233
    .line 234
    goto :goto_c

    .line 235
    :cond_12
    const/high16 v19, 0x10000000

    .line 236
    .line 237
    :goto_c
    or-int v2, v2, v19

    .line 238
    .line 239
    :cond_13
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v19

    .line 243
    if-eqz v19, :cond_14

    .line 244
    .line 245
    const/16 v19, 0x4

    .line 246
    .line 247
    goto :goto_d

    .line 248
    :cond_14
    const/16 v19, 0x2

    .line 249
    .line 250
    :goto_d
    const v20, 0x12492493

    .line 251
    .line 252
    .line 253
    and-int v3, v2, v20

    .line 254
    .line 255
    const v4, 0x12492492

    .line 256
    .line 257
    .line 258
    if-ne v3, v4, :cond_16

    .line 259
    .line 260
    and-int/lit8 v3, v19, 0x3

    .line 261
    .line 262
    const/4 v4, 0x2

    .line 263
    if-ne v3, v4, :cond_16

    .line 264
    .line 265
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    if-nez v3, :cond_15

    .line 270
    .line 271
    goto :goto_f

    .line 272
    :cond_15
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 273
    .line 274
    .line 275
    :goto_e
    move-object v9, v0

    .line 276
    goto/16 :goto_1b

    .line 277
    .line 278
    :cond_16
    :goto_f
    const v3, 0x64b94981

    .line 279
    .line 280
    .line 281
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 282
    .line 283
    .line 284
    const/high16 v3, 0x380000

    .line 285
    .line 286
    and-int/2addr v3, v2

    .line 287
    const/16 v19, 0x1

    .line 288
    .line 289
    const/high16 v4, 0x100000

    .line 290
    .line 291
    if-ne v3, v4, :cond_17

    .line 292
    .line 293
    move/from16 v3, v19

    .line 294
    .line 295
    goto :goto_10

    .line 296
    :cond_17
    const/4 v3, 0x0

    .line 297
    :goto_10
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    move-result v4

    .line 301
    or-int/2addr v3, v4

    .line 302
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v4

    .line 306
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 307
    .line 308
    if-nez v3, :cond_18

    .line 309
    .line 310
    if-ne v4, v1, :cond_19

    .line 311
    .line 312
    :cond_18
    new-instance v4, LV/z;

    .line 313
    .line 314
    const/4 v3, 0x4

    .line 315
    invoke-direct {v4, v14, v3, v9}, LV/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v0, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    :cond_19
    check-cast v4, Loi/l;

    .line 322
    .line 323
    const/4 v3, 0x0

    .line 324
    invoke-virtual {v0, v3}, Lz0/q;->Y(Z)V

    .line 325
    .line 326
    .line 327
    if-eqz v12, :cond_1e

    .line 328
    .line 329
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 330
    .line 331
    .line 332
    move-result v3

    .line 333
    if-nez v3, :cond_1a

    .line 334
    .line 335
    goto :goto_12

    .line 336
    :cond_1a
    const v1, 0x3288c1dd

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 340
    .line 341
    .line 342
    instance-of v1, v13, Lcom/apple/android/music/concerts/z$c;

    .line 343
    .line 344
    if-eqz v1, :cond_1b

    .line 345
    .line 346
    const v1, 0x3289e68c

    .line 347
    .line 348
    .line 349
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 350
    .line 351
    .line 352
    move-object v1, v13

    .line 353
    check-cast v1, Lcom/apple/android/music/concerts/z$c;

    .line 354
    .line 355
    iget-object v1, v1, Lcom/apple/android/music/concerts/z$c;->a:LSb/B3;

    .line 356
    .line 357
    const/4 v2, 0x6

    .line 358
    invoke-static {v4, v1, v0, v2}, Lk8/u1;->a(Loi/l;LSb/B3;Lz0/n;I)V

    .line 359
    .line 360
    .line 361
    const/4 v3, 0x0

    .line 362
    invoke-virtual {v0, v3}, Lz0/q;->Y(Z)V

    .line 363
    .line 364
    .line 365
    goto :goto_11

    .line 366
    :cond_1b
    const/4 v3, 0x0

    .line 367
    instance-of v1, v13, Lcom/apple/android/music/concerts/z$b;

    .line 368
    .line 369
    const/4 v4, 0x0

    .line 370
    if-eqz v1, :cond_1c

    .line 371
    .line 372
    const v1, 0x328e677b

    .line 373
    .line 374
    .line 375
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 376
    .line 377
    .line 378
    move-object v1, v13

    .line 379
    check-cast v1, Lcom/apple/android/music/concerts/z$b;

    .line 380
    .line 381
    const/4 v1, 0x2

    .line 382
    invoke-static {v4, v4, v0, v3, v1}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v0, v3}, Lz0/q;->Y(Z)V

    .line 386
    .line 387
    .line 388
    goto :goto_11

    .line 389
    :cond_1c
    instance-of v1, v13, Lcom/apple/android/music/concerts/z$a;

    .line 390
    .line 391
    if-eqz v1, :cond_1d

    .line 392
    .line 393
    const v1, 0x32905873

    .line 394
    .line 395
    .line 396
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 397
    .line 398
    .line 399
    and-int/lit8 v1, v2, 0x70

    .line 400
    .line 401
    invoke-static {v1, v4, v12, v0}, Lk8/Z0;->a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v0, v3}, Lz0/q;->Y(Z)V

    .line 405
    .line 406
    .line 407
    :goto_11
    invoke-virtual {v0, v3}, Lz0/q;->Y(Z)V

    .line 408
    .line 409
    .line 410
    goto/16 :goto_e

    .line 411
    .line 412
    :cond_1d
    const v1, 0x64ba17f5

    .line 413
    .line 414
    .line 415
    invoke-static {v1, v0, v3}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    throw v0

    .line 420
    :cond_1e
    :goto_12
    const v3, 0x327574c1

    .line 421
    .line 422
    .line 423
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 424
    .line 425
    .line 426
    const v3, 0x64b97efc

    .line 427
    .line 428
    .line 429
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 430
    .line 431
    .line 432
    const/high16 v3, 0x70000

    .line 433
    .line 434
    and-int/2addr v3, v2

    .line 435
    const/high16 v5, 0x20000

    .line 436
    .line 437
    if-ne v3, v5, :cond_1f

    .line 438
    .line 439
    move/from16 v3, v19

    .line 440
    .line 441
    goto :goto_13

    .line 442
    :cond_1f
    const/4 v3, 0x0

    .line 443
    :goto_13
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v5

    .line 447
    or-int/2addr v3, v5

    .line 448
    and-int/lit16 v5, v2, 0x1c00

    .line 449
    .line 450
    move/from16 p11, v2

    .line 451
    .line 452
    const/16 v2, 0x800

    .line 453
    .line 454
    if-ne v5, v2, :cond_20

    .line 455
    .line 456
    move/from16 v2, v19

    .line 457
    .line 458
    goto :goto_14

    .line 459
    :cond_20
    const/4 v2, 0x0

    .line 460
    :goto_14
    or-int/2addr v2, v3

    .line 461
    const/high16 v3, 0x1c00000

    .line 462
    .line 463
    and-int v3, p11, v3

    .line 464
    .line 465
    const/high16 v5, 0x800000

    .line 466
    .line 467
    if-ne v3, v5, :cond_21

    .line 468
    .line 469
    move/from16 v3, v19

    .line 470
    .line 471
    goto :goto_15

    .line 472
    :cond_21
    const/4 v3, 0x0

    .line 473
    :goto_15
    or-int/2addr v2, v3

    .line 474
    const v3, 0xe000

    .line 475
    .line 476
    .line 477
    and-int v3, p11, v3

    .line 478
    .line 479
    const/16 v5, 0x4000

    .line 480
    .line 481
    if-ne v3, v5, :cond_22

    .line 482
    .line 483
    move/from16 v3, v19

    .line 484
    .line 485
    goto :goto_16

    .line 486
    :cond_22
    const/4 v3, 0x0

    .line 487
    :goto_16
    or-int/2addr v2, v3

    .line 488
    const/high16 v3, 0xe000000

    .line 489
    .line 490
    and-int v3, p11, v3

    .line 491
    .line 492
    const/high16 v5, 0x4000000

    .line 493
    .line 494
    if-ne v3, v5, :cond_23

    .line 495
    .line 496
    move/from16 v3, v19

    .line 497
    .line 498
    goto :goto_17

    .line 499
    :cond_23
    const/4 v3, 0x0

    .line 500
    :goto_17
    or-int/2addr v2, v3

    .line 501
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    move-result v3

    .line 505
    or-int/2addr v2, v3

    .line 506
    const/high16 v3, 0x70000000

    .line 507
    .line 508
    and-int v3, p11, v3

    .line 509
    .line 510
    const/high16 v5, 0x20000000

    .line 511
    .line 512
    if-ne v3, v5, :cond_24

    .line 513
    .line 514
    goto :goto_18

    .line 515
    :cond_24
    const/16 v19, 0x0

    .line 516
    .line 517
    :goto_18
    or-int v2, v2, v19

    .line 518
    .line 519
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v3

    .line 523
    if-nez v2, :cond_26

    .line 524
    .line 525
    if-ne v3, v1, :cond_25

    .line 526
    .line 527
    goto :goto_19

    .line 528
    :cond_25
    move/from16 v1, p11

    .line 529
    .line 530
    const/4 v11, 0x0

    .line 531
    goto :goto_1a

    .line 532
    :cond_26
    :goto_19
    new-instance v2, Lk8/Q0;

    .line 533
    .line 534
    move/from16 v1, p11

    .line 535
    .line 536
    move-object v5, v6

    .line 537
    move-object v3, v8

    .line 538
    move-object v6, v10

    .line 539
    move v10, v11

    .line 540
    const/4 v11, 0x0

    .line 541
    move-object v8, v7

    .line 542
    move-object/from16 v7, p4

    .line 543
    .line 544
    invoke-direct/range {v2 .. v10}, Lk8/Q0;-><init>(Lj8/C;Loi/l;Lj8/C;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;LSb/B3;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;LN8/q;F)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v0, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 548
    .line 549
    .line 550
    move-object v3, v2

    .line 551
    :goto_1a
    move-object v8, v3

    .line 552
    check-cast v8, Loi/l;

    .line 553
    .line 554
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 555
    .line 556
    .line 557
    shl-int/lit8 v1, v1, 0x3

    .line 558
    .line 559
    and-int/lit8 v10, v1, 0x70

    .line 560
    .line 561
    const/4 v6, 0x0

    .line 562
    const/4 v7, 0x0

    .line 563
    move-object v9, v0

    .line 564
    const/4 v0, 0x0

    .line 565
    const/4 v2, 0x0

    .line 566
    const/4 v3, 0x0

    .line 567
    const/4 v4, 0x0

    .line 568
    const/4 v5, 0x0

    .line 569
    move/from16 v21, v11

    .line 570
    .line 571
    const/16 v11, 0x1fd

    .line 572
    .line 573
    move-object/from16 v1, p0

    .line 574
    .line 575
    move/from16 v12, v21

    .line 576
    .line 577
    invoke-static/range {v0 .. v11}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v9, v12}, Lz0/q;->Y(Z)V

    .line 581
    .line 582
    .line 583
    :goto_1b
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 584
    .line 585
    .line 586
    move-result-object v0

    .line 587
    if-eqz v0, :cond_27

    .line 588
    .line 589
    move-object v1, v0

    .line 590
    new-instance v0, Lk8/R0;

    .line 591
    .line 592
    move-object/from16 v2, p1

    .line 593
    .line 594
    move-object/from16 v4, p3

    .line 595
    .line 596
    move-object/from16 v5, p4

    .line 597
    .line 598
    move-object/from16 v6, p5

    .line 599
    .line 600
    move-object/from16 v8, p7

    .line 601
    .line 602
    move-object/from16 v9, p8

    .line 603
    .line 604
    move/from16 v10, p9

    .line 605
    .line 606
    move-object/from16 v11, p10

    .line 607
    .line 608
    move-object v3, v13

    .line 609
    move-object v7, v14

    .line 610
    move v12, v15

    .line 611
    move-object v13, v1

    .line 612
    move-object/from16 v1, p0

    .line 613
    .line 614
    invoke-direct/range {v0 .. v12}, Lk8/R0;-><init>(LU/L;Ljava/lang/String;Lcom/apple/android/music/concerts/z;Lj8/C;LSb/B3;Lj8/C;Loi/l;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;FLN8/q;I)V

    .line 615
    .line 616
    .line 617
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 618
    .line 619
    :cond_27
    return-void
.end method
