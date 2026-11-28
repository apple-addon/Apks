.class public final Lk8/X;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/concerts/l;Lz0/t0;Loi/l;Loi/s;Loi/l;Loi/l;Loi/l;Loi/p;Loi/q;Loi/q;Ljava/util/List;Loi/a;Lz0/n;I)V
    .locals 20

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
    move-object/from16 v6, p5

    .line 12
    .line 13
    move-object/from16 v7, p6

    .line 14
    .line 15
    move-object/from16 v8, p7

    .line 16
    .line 17
    move-object/from16 v9, p8

    .line 18
    .line 19
    move-object/from16 v10, p9

    .line 20
    .line 21
    move-object/from16 v12, p11

    .line 22
    .line 23
    const-string v0, "uiState"

    .line 24
    .line 25
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "showTicketSheetState"

    .line 29
    .line 30
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v0, "onLinkClicked"

    .line 34
    .line 35
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "onAddToCalendarClicked"

    .line 39
    .line 40
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v0, "onVenueLocationClicked"

    .line 44
    .line 45
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v0, "onSetListCardClicked"

    .line 49
    .line 50
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v0, "onPlayableContentPlayed"

    .line 54
    .line 55
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v0, "onHeaderClicked"

    .line 59
    .line 60
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string v0, "onLockupClicked"

    .line 64
    .line 65
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v0, "onLockupLongClicked"

    .line 69
    .line 70
    invoke-static {v10, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v0, "onClickOptionOverflow"

    .line 74
    .line 75
    invoke-static {v12, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const v0, 0x4d6ad1bf    # 2.462259E8f

    .line 79
    .line 80
    .line 81
    move-object/from16 v11, p12

    .line 82
    .line 83
    invoke-interface {v11, v0}, Lz0/n;->i(I)Lz0/q;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v11

    .line 91
    if-eqz v11, :cond_0

    .line 92
    .line 93
    const/4 v11, 0x4

    .line 94
    goto :goto_0

    .line 95
    :cond_0
    const/4 v11, 0x2

    .line 96
    :goto_0
    or-int v11, p13, v11

    .line 97
    .line 98
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v15

    .line 102
    const/16 v16, 0x10

    .line 103
    .line 104
    if-eqz v15, :cond_1

    .line 105
    .line 106
    const/16 v15, 0x20

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_1
    move/from16 v15, v16

    .line 110
    .line 111
    :goto_1
    or-int/2addr v11, v15

    .line 112
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v15

    .line 116
    if-eqz v15, :cond_2

    .line 117
    .line 118
    const/16 v15, 0x100

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_2
    const/16 v15, 0x80

    .line 122
    .line 123
    :goto_2
    or-int/2addr v11, v15

    .line 124
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v15

    .line 128
    if-eqz v15, :cond_3

    .line 129
    .line 130
    const/16 v15, 0x800

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_3
    const/16 v15, 0x400

    .line 134
    .line 135
    :goto_3
    or-int/2addr v11, v15

    .line 136
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v15

    .line 140
    if-eqz v15, :cond_4

    .line 141
    .line 142
    const/16 v15, 0x4000

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_4
    const/16 v15, 0x2000

    .line 146
    .line 147
    :goto_4
    or-int/2addr v11, v15

    .line 148
    invoke-virtual {v0, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v15

    .line 152
    if-eqz v15, :cond_5

    .line 153
    .line 154
    const/high16 v15, 0x20000

    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_5
    const/high16 v15, 0x10000

    .line 158
    .line 159
    :goto_5
    or-int/2addr v11, v15

    .line 160
    invoke-virtual {v0, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v15

    .line 164
    if-eqz v15, :cond_6

    .line 165
    .line 166
    const/high16 v15, 0x100000

    .line 167
    .line 168
    goto :goto_6

    .line 169
    :cond_6
    const/high16 v15, 0x80000

    .line 170
    .line 171
    :goto_6
    or-int/2addr v11, v15

    .line 172
    invoke-virtual {v0, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v15

    .line 176
    if-eqz v15, :cond_7

    .line 177
    .line 178
    const/high16 v15, 0x800000

    .line 179
    .line 180
    goto :goto_7

    .line 181
    :cond_7
    const/high16 v15, 0x400000

    .line 182
    .line 183
    :goto_7
    or-int/2addr v11, v15

    .line 184
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v15

    .line 188
    if-eqz v15, :cond_8

    .line 189
    .line 190
    const/high16 v15, 0x4000000

    .line 191
    .line 192
    goto :goto_8

    .line 193
    :cond_8
    const/high16 v15, 0x2000000

    .line 194
    .line 195
    :goto_8
    or-int/2addr v11, v15

    .line 196
    invoke-virtual {v0, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v15

    .line 200
    if-eqz v15, :cond_9

    .line 201
    .line 202
    const/high16 v15, 0x20000000

    .line 203
    .line 204
    goto :goto_9

    .line 205
    :cond_9
    const/high16 v15, 0x10000000

    .line 206
    .line 207
    :goto_9
    or-int/2addr v11, v15

    .line 208
    move-object/from16 v15, p10

    .line 209
    .line 210
    invoke-virtual {v0, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v17

    .line 214
    if-eqz v17, :cond_a

    .line 215
    .line 216
    const/16 v17, 0x4

    .line 217
    .line 218
    goto :goto_a

    .line 219
    :cond_a
    const/16 v17, 0x2

    .line 220
    .line 221
    :goto_a
    invoke-virtual {v0, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v18

    .line 225
    if-eqz v18, :cond_b

    .line 226
    .line 227
    const/16 v16, 0x20

    .line 228
    .line 229
    :cond_b
    or-int v16, v17, v16

    .line 230
    .line 231
    const v17, 0x12492493

    .line 232
    .line 233
    .line 234
    and-int v14, v11, v17

    .line 235
    .line 236
    const v13, 0x12492492

    .line 237
    .line 238
    .line 239
    if-ne v14, v13, :cond_d

    .line 240
    .line 241
    and-int/lit8 v13, v16, 0x13

    .line 242
    .line 243
    const/16 v14, 0x12

    .line 244
    .line 245
    if-ne v13, v14, :cond_d

    .line 246
    .line 247
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 248
    .line 249
    .line 250
    move-result v13

    .line 251
    if-nez v13, :cond_c

    .line 252
    .line 253
    goto :goto_c

    .line 254
    :cond_c
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 255
    .line 256
    .line 257
    :goto_b
    move-object v11, v0

    .line 258
    goto/16 :goto_f

    .line 259
    .line 260
    :cond_d
    :goto_c
    sget-object v13, LRb/n;->i:Lz0/E1;

    .line 261
    .line 262
    invoke-virtual {v0, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v13

    .line 266
    check-cast v13, LN8/q;

    .line 267
    .line 268
    invoke-interface {v13}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 269
    .line 270
    .line 271
    move-result-object v10

    .line 272
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v14

    .line 276
    const v3, 0x6209bb65

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 280
    .line 281
    .line 282
    and-int/lit8 v3, v11, 0x70

    .line 283
    .line 284
    const/16 v11, 0x20

    .line 285
    .line 286
    if-ne v3, v11, :cond_e

    .line 287
    .line 288
    const/4 v3, 0x1

    .line 289
    goto :goto_d

    .line 290
    :cond_e
    const/4 v3, 0x0

    .line 291
    :goto_d
    invoke-virtual {v0, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v11

    .line 295
    or-int/2addr v3, v11

    .line 296
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v11

    .line 300
    move/from16 v17, v3

    .line 301
    .line 302
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 303
    .line 304
    if-nez v17, :cond_f

    .line 305
    .line 306
    if-ne v11, v3, :cond_10

    .line 307
    .line 308
    :cond_f
    new-instance v11, LV/F;

    .line 309
    .line 310
    const/4 v4, 0x3

    .line 311
    invoke-direct {v11, v2, v4, v13}, LV/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v0, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    :cond_10
    check-cast v11, Loi/l;

    .line 318
    .line 319
    const/4 v4, 0x0

    .line 320
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 321
    .line 322
    .line 323
    invoke-static {v14, v11, v0}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 324
    .line 325
    .line 326
    const v4, 0x6209ebc9

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v4

    .line 336
    const/4 v11, 0x0

    .line 337
    if-ne v4, v3, :cond_12

    .line 338
    .line 339
    const-class v3, Lk8/V;

    .line 340
    .line 341
    invoke-virtual {v3}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    if-eqz v3, :cond_11

    .line 346
    .line 347
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v3

    .line 351
    move-object v4, v3

    .line 352
    goto :goto_e

    .line 353
    :cond_11
    move-object v4, v11

    .line 354
    :goto_e
    invoke-virtual {v0, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 355
    .line 356
    .line 357
    :cond_12
    check-cast v4, Ljava/lang/String;

    .line 358
    .line 359
    const/4 v4, 0x0

    .line 360
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 361
    .line 362
    .line 363
    instance-of v3, v1, Lcom/apple/android/music/concerts/l$b;

    .line 364
    .line 365
    if-eqz v3, :cond_13

    .line 366
    .line 367
    const v3, -0x20ca6b67

    .line 368
    .line 369
    .line 370
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 371
    .line 372
    .line 373
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 374
    .line 375
    const-string v10, "concert_details_loading_state"

    .line 376
    .line 377
    invoke-static {v3, v10, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    invoke-static {v3, v0, v4, v4}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 385
    .line 386
    .line 387
    goto/16 :goto_b

    .line 388
    .line 389
    :cond_13
    instance-of v3, v1, Lcom/apple/android/music/concerts/l$a;

    .line 390
    .line 391
    if-eqz v3, :cond_14

    .line 392
    .line 393
    const v3, -0x20c75c69

    .line 394
    .line 395
    .line 396
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 397
    .line 398
    .line 399
    move-object v3, v1

    .line 400
    check-cast v3, Lcom/apple/android/music/concerts/l$a;

    .line 401
    .line 402
    iget-object v3, v3, Lcom/apple/android/music/concerts/l$a;->a:Ljava/util/List;

    .line 403
    .line 404
    const/4 v10, 0x2

    .line 405
    invoke-static {v3, v11, v0, v4, v10}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 409
    .line 410
    .line 411
    goto/16 :goto_b

    .line 412
    .line 413
    :cond_14
    instance-of v3, v1, Lcom/apple/android/music/concerts/l$c;

    .line 414
    .line 415
    if-eqz v3, :cond_16

    .line 416
    .line 417
    const v3, -0x20bdf54f

    .line 418
    .line 419
    .line 420
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 421
    .line 422
    .line 423
    const/4 v3, 0x3

    .line 424
    invoke-static {v4, v0, v3}, LU/O;->a(ILz0/n;I)LU/L;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    sget-object v11, LBa/j0;->a:LBa/j0;

    .line 429
    .line 430
    const/16 v14, 0x1b0

    .line 431
    .line 432
    invoke-virtual {v11, v3, v0, v14}, LBa/j0;->g(LU/L;Lz0/n;I)V

    .line 433
    .line 434
    .line 435
    move-object v11, v0

    .line 436
    new-instance v0, Lk8/U;

    .line 437
    .line 438
    move-object v4, v3

    .line 439
    move-object v3, v2

    .line 440
    move-object v2, v4

    .line 441
    move-object/from16 v19, v11

    .line 442
    .line 443
    move-object v4, v13

    .line 444
    move-object v14, v15

    .line 445
    move-object/from16 v13, p9

    .line 446
    .line 447
    move-object v11, v8

    .line 448
    move-object v15, v12

    .line 449
    move-object v8, v5

    .line 450
    move-object v12, v9

    .line 451
    move-object/from16 v5, p2

    .line 452
    .line 453
    move-object v9, v6

    .line 454
    move-object v6, v7

    .line 455
    move-object/from16 v7, p3

    .line 456
    .line 457
    invoke-direct/range {v0 .. v15}, Lk8/U;-><init>(Lcom/apple/android/music/concerts/l;LU/L;Lz0/t0;LN8/q;Loi/l;Loi/l;Loi/s;Loi/l;Loi/l;LN8/d;Loi/p;Loi/q;Loi/q;Ljava/util/List;Loi/a;)V

    .line 458
    .line 459
    .line 460
    const v1, 0x39890191

    .line 461
    .line 462
    .line 463
    move-object/from16 v11, v19

    .line 464
    .line 465
    const/4 v2, 0x1

    .line 466
    invoke-static {v1, v2, v0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    const/16 v1, 0x36

    .line 471
    .line 472
    const/4 v4, 0x0

    .line 473
    invoke-static {v2, v0, v11, v1, v4}, Lbc/e;->b(ZLH0/h;Lz0/n;II)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v11, v4}, Lz0/q;->Y(Z)V

    .line 477
    .line 478
    .line 479
    :goto_f
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 480
    .line 481
    .line 482
    move-result-object v14

    .line 483
    if-eqz v14, :cond_15

    .line 484
    .line 485
    new-instance v0, Lk8/D;

    .line 486
    .line 487
    move-object/from16 v1, p0

    .line 488
    .line 489
    move-object/from16 v2, p1

    .line 490
    .line 491
    move-object/from16 v3, p2

    .line 492
    .line 493
    move-object/from16 v4, p3

    .line 494
    .line 495
    move-object/from16 v5, p4

    .line 496
    .line 497
    move-object/from16 v6, p5

    .line 498
    .line 499
    move-object/from16 v7, p6

    .line 500
    .line 501
    move-object/from16 v8, p7

    .line 502
    .line 503
    move-object/from16 v9, p8

    .line 504
    .line 505
    move-object/from16 v10, p9

    .line 506
    .line 507
    move-object/from16 v11, p10

    .line 508
    .line 509
    move-object/from16 v12, p11

    .line 510
    .line 511
    move/from16 v13, p13

    .line 512
    .line 513
    invoke-direct/range {v0 .. v13}, Lk8/D;-><init>(Lcom/apple/android/music/concerts/l;Lz0/t0;Loi/l;Loi/s;Loi/l;Loi/l;Loi/l;Loi/p;Loi/q;Loi/q;Ljava/util/List;Loi/a;I)V

    .line 514
    .line 515
    .line 516
    iput-object v0, v14, Lz0/S0;->d:Loi/p;

    .line 517
    .line 518
    :cond_15
    return-void

    .line 519
    :cond_16
    move-object v11, v0

    .line 520
    const v0, 0x620a320f

    .line 521
    .line 522
    .line 523
    invoke-static {v0, v11, v4}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    throw v0
.end method
