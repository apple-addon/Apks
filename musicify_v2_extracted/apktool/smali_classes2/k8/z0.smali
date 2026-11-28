.class public final Lk8/z0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Loi/l;Lz0/n;I)V
    .locals 26

    .line 1
    move-object/from16 v3, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v8, p4

    .line 10
    .line 11
    move-object/from16 v0, p6

    .line 12
    .line 13
    move-object/from16 v10, p7

    .line 14
    .line 15
    move-object/from16 v11, p8

    .line 16
    .line 17
    move-object/from16 v14, p9

    .line 18
    .line 19
    const-string v1, "onDatesUpdated"

    .line 20
    .line 21
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "onGenresUpdated"

    .line 25
    .line 26
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v1, "genreFilterState"

    .line 30
    .line 31
    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v1, "showDateBottomSheetState"

    .line 35
    .line 36
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v1, "showGenresBottomSheet"

    .line 40
    .line 41
    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v1, "dismissGenresBottomSheet"

    .line 45
    .line 46
    invoke-static {v11, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v1, "onShowLocationPicker"

    .line 50
    .line 51
    invoke-static {v14, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v1, "onPositioned"

    .line 55
    .line 56
    move-object/from16 v2, p10

    .line 57
    .line 58
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const v1, 0x926d460

    .line 62
    .line 63
    .line 64
    move-object/from16 v5, p11

    .line 65
    .line 66
    invoke-interface {v5, v1}, Lz0/n;->i(I)Lz0/q;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {v5, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_0

    .line 75
    .line 76
    const/4 v1, 0x4

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    const/4 v1, 0x2

    .line 79
    :goto_0
    or-int v1, p12, v1

    .line 80
    .line 81
    invoke-virtual {v5, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_1

    .line 86
    .line 87
    const/16 v6, 0x20

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_1
    const/16 v6, 0x10

    .line 91
    .line 92
    :goto_1
    or-int/2addr v1, v6

    .line 93
    invoke-virtual {v5, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_2

    .line 98
    .line 99
    const/16 v6, 0x100

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_2
    const/16 v6, 0x80

    .line 103
    .line 104
    :goto_2
    or-int/2addr v1, v6

    .line 105
    invoke-virtual {v5, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    if-eqz v6, :cond_3

    .line 110
    .line 111
    const/16 v6, 0x800

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_3
    const/16 v6, 0x400

    .line 115
    .line 116
    :goto_3
    or-int/2addr v1, v6

    .line 117
    invoke-virtual {v5, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-eqz v6, :cond_4

    .line 122
    .line 123
    const/16 v6, 0x4000

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_4
    const/16 v6, 0x2000

    .line 127
    .line 128
    :goto_4
    or-int/2addr v1, v6

    .line 129
    move-object/from16 v6, p5

    .line 130
    .line 131
    invoke-virtual {v5, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v12

    .line 135
    if-eqz v12, :cond_5

    .line 136
    .line 137
    const/high16 v12, 0x20000

    .line 138
    .line 139
    goto :goto_5

    .line 140
    :cond_5
    const/high16 v12, 0x10000

    .line 141
    .line 142
    :goto_5
    or-int/2addr v1, v12

    .line 143
    invoke-virtual {v5, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v12

    .line 147
    if-eqz v12, :cond_6

    .line 148
    .line 149
    const/high16 v12, 0x100000

    .line 150
    .line 151
    goto :goto_6

    .line 152
    :cond_6
    const/high16 v12, 0x80000

    .line 153
    .line 154
    :goto_6
    or-int/2addr v1, v12

    .line 155
    invoke-virtual {v5, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v12

    .line 159
    if-eqz v12, :cond_7

    .line 160
    .line 161
    const/high16 v12, 0x800000

    .line 162
    .line 163
    goto :goto_7

    .line 164
    :cond_7
    const/high16 v12, 0x400000

    .line 165
    .line 166
    :goto_7
    or-int/2addr v1, v12

    .line 167
    invoke-virtual {v5, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v12

    .line 171
    if-eqz v12, :cond_8

    .line 172
    .line 173
    const/high16 v12, 0x4000000

    .line 174
    .line 175
    goto :goto_8

    .line 176
    :cond_8
    const/high16 v12, 0x2000000

    .line 177
    .line 178
    :goto_8
    or-int/2addr v1, v12

    .line 179
    invoke-virtual {v5, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v12

    .line 183
    if-eqz v12, :cond_9

    .line 184
    .line 185
    const/high16 v12, 0x20000000

    .line 186
    .line 187
    goto :goto_9

    .line 188
    :cond_9
    const/high16 v12, 0x10000000

    .line 189
    .line 190
    :goto_9
    or-int v19, v1, v12

    .line 191
    .line 192
    const v1, 0x12492493

    .line 193
    .line 194
    .line 195
    and-int v1, v19, v1

    .line 196
    .line 197
    const v12, 0x12492492

    .line 198
    .line 199
    .line 200
    if-ne v1, v12, :cond_b

    .line 201
    .line 202
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-nez v1, :cond_a

    .line 207
    .line 208
    goto :goto_a

    .line 209
    :cond_a
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 210
    .line 211
    .line 212
    goto/16 :goto_14

    .line 213
    .line 214
    :cond_b
    :goto_a
    if-eqz v9, :cond_c

    .line 215
    .line 216
    const/4 v13, 0x1

    .line 217
    goto :goto_b

    .line 218
    :cond_c
    const/4 v13, 0x0

    .line 219
    :goto_b
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 220
    .line 221
    const-string v1, "concert_hub_filter_row"

    .line 222
    .line 223
    invoke-static {v15, v1, v5}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 224
    .line 225
    .line 226
    move-result-object v20

    .line 227
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 228
    .line 229
    invoke-virtual {v5, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v16

    .line 233
    move-object/from16 v12, v16

    .line 234
    .line 235
    check-cast v12, Lbc/l;

    .line 236
    .line 237
    iget v12, v12, Lbc/l;->b:F

    .line 238
    .line 239
    sget v24, Lk8/A0;->a:F

    .line 240
    .line 241
    const/16 v22, 0x0

    .line 242
    .line 243
    const/16 v23, 0x0

    .line 244
    .line 245
    const/16 v25, 0x6

    .line 246
    .line 247
    move/from16 v21, v12

    .line 248
    .line 249
    invoke-static/range {v20 .. v25}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 250
    .line 251
    .line 252
    move-result-object v12

    .line 253
    invoke-static {v5}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    move-object/from16 v20, v1

    .line 258
    .line 259
    const/16 v1, 0xe

    .line 260
    .line 261
    invoke-static {v12, v0, v1}, LK/i1;->a(LO0/i;LK/p1;I)LO0/i;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    sget-object v12, LS/e;->a:LS/e$k;

    .line 266
    .line 267
    sget v12, Lk8/A0;->b:F

    .line 268
    .line 269
    invoke-static {v12}, LS/e;->g(F)LS/e$j;

    .line 270
    .line 271
    .line 272
    move-result-object v12

    .line 273
    move/from16 v21, v1

    .line 274
    .line 275
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    .line 276
    .line 277
    const/16 v2, 0x36

    .line 278
    .line 279
    invoke-static {v12, v1, v5, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    iget-wide v2, v5, Lz0/q;->T:J

    .line 284
    .line 285
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    invoke-static {v0, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 298
    .line 299
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 300
    .line 301
    .line 302
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 303
    .line 304
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 305
    .line 306
    .line 307
    move/from16 v16, v2

    .line 308
    .line 309
    iget-boolean v2, v5, Lz0/q;->S:Z

    .line 310
    .line 311
    if-eqz v2, :cond_d

    .line 312
    .line 313
    invoke-virtual {v5, v12}, Lz0/q;->H(Loi/a;)V

    .line 314
    .line 315
    .line 316
    goto :goto_c

    .line 317
    :cond_d
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 318
    .line 319
    .line 320
    :goto_c
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 321
    .line 322
    invoke-static {v1, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 323
    .line 324
    .line 325
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 326
    .line 327
    invoke-static {v3, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 328
    .line 329
    .line 330
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 335
    .line 336
    invoke-static {v5, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 337
    .line 338
    .line 339
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 340
    .line 341
    invoke-static {v5, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 342
    .line 343
    .line 344
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 345
    .line 346
    invoke-static {v0, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 347
    .line 348
    .line 349
    if-eqz v13, :cond_f

    .line 350
    .line 351
    if-eqz v9, :cond_e

    .line 352
    .line 353
    iget-object v0, v9, Lj8/C;->a:Lj8/B;

    .line 354
    .line 355
    if-eqz v0, :cond_e

    .line 356
    .line 357
    iget-boolean v0, v0, Lj8/B;->c:Z

    .line 358
    .line 359
    goto :goto_d

    .line 360
    :cond_e
    const/4 v0, 0x0

    .line 361
    :goto_d
    if-eqz v0, :cond_f

    .line 362
    .line 363
    move-object v0, v15

    .line 364
    const/4 v15, 0x1

    .line 365
    goto :goto_e

    .line 366
    :cond_f
    move-object v0, v15

    .line 367
    const/4 v15, 0x0

    .line 368
    :goto_e
    const/16 v22, 0x0

    .line 369
    .line 370
    if-eqz v9, :cond_10

    .line 371
    .line 372
    iget-object v1, v9, Lj8/C;->c:Ljava/lang/String;

    .line 373
    .line 374
    goto :goto_f

    .line 375
    :cond_10
    move-object/from16 v1, v22

    .line 376
    .line 377
    :goto_f
    const v2, -0x1e1a6aa9

    .line 378
    .line 379
    .line 380
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 381
    .line 382
    .line 383
    if-nez v1, :cond_11

    .line 384
    .line 385
    const v1, 0x7f140636

    .line 386
    .line 387
    .line 388
    invoke-static {v5, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    :cond_11
    move-object v12, v1

    .line 393
    const/4 v1, 0x0

    .line 394
    invoke-virtual {v5, v1}, Lz0/q;->Y(Z)V

    .line 395
    .line 396
    .line 397
    shr-int/lit8 v2, v19, 0x15

    .line 398
    .line 399
    and-int/lit16 v2, v2, 0x380

    .line 400
    .line 401
    or-int/lit16 v2, v2, 0x6000

    .line 402
    .line 403
    move/from16 v16, v1

    .line 404
    .line 405
    move-object v1, v0

    .line 406
    move/from16 v0, v16

    .line 407
    .line 408
    move-object/from16 v16, p10

    .line 409
    .line 410
    move/from16 v18, v2

    .line 411
    .line 412
    move-object/from16 v17, v5

    .line 413
    .line 414
    invoke-static/range {v12 .. v18}, Lk8/d1;->a(Ljava/lang/String;ZLoi/a;ZLoi/l;Lz0/n;I)V

    .line 415
    .line 416
    .line 417
    if-eqz v4, :cond_12

    .line 418
    .line 419
    iget-object v2, v4, Lj8/x;->b:Ljava/lang/Integer;

    .line 420
    .line 421
    goto :goto_10

    .line 422
    :cond_12
    move-object/from16 v2, v22

    .line 423
    .line 424
    :goto_10
    const v3, -0x1e1a398e

    .line 425
    .line 426
    .line 427
    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 428
    .line 429
    .line 430
    if-nez v2, :cond_13

    .line 431
    .line 432
    move-object/from16 v2, v22

    .line 433
    .line 434
    goto :goto_11

    .line 435
    :cond_13
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 436
    .line 437
    .line 438
    move-result v2

    .line 439
    invoke-static {v5, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    :goto_11
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 444
    .line 445
    .line 446
    if-nez v2, :cond_15

    .line 447
    .line 448
    if-eqz v4, :cond_14

    .line 449
    .line 450
    iget-object v2, v4, Lj8/x;->c:Ljava/lang/String;

    .line 451
    .line 452
    goto :goto_12

    .line 453
    :cond_14
    move-object/from16 v2, v22

    .line 454
    .line 455
    :cond_15
    :goto_12
    const v3, -0x1e1a3c33

    .line 456
    .line 457
    .line 458
    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 459
    .line 460
    .line 461
    if-nez v2, :cond_16

    .line 462
    .line 463
    const v2, 0x7f1403b0

    .line 464
    .line 465
    .line 466
    invoke-static {v5, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v2

    .line 470
    :cond_16
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 471
    .line 472
    .line 473
    shr-int/lit8 v3, v19, 0x12

    .line 474
    .line 475
    and-int/lit8 v3, v3, 0xe

    .line 476
    .line 477
    shl-int/lit8 v12, v19, 0x9

    .line 478
    .line 479
    and-int/lit16 v12, v12, 0x1c00

    .line 480
    .line 481
    or-int/2addr v3, v12

    .line 482
    shl-int/lit8 v12, v19, 0x3

    .line 483
    .line 484
    const v14, 0xe000

    .line 485
    .line 486
    .line 487
    and-int/2addr v12, v14

    .line 488
    or-int/2addr v3, v12

    .line 489
    const/4 v12, 0x1

    .line 490
    move-object v15, v1

    .line 491
    move-object v1, v2

    .line 492
    move v6, v3

    .line 493
    move v2, v13

    .line 494
    move/from16 p11, v14

    .line 495
    .line 496
    move-object/from16 v14, v20

    .line 497
    .line 498
    move-object/from16 v3, p0

    .line 499
    .line 500
    move v13, v0

    .line 501
    move-object/from16 v0, p6

    .line 502
    .line 503
    invoke-static/range {v0 .. v6}, Lk8/p0;->d(Lz0/t0;Ljava/lang/String;ZLoi/l;Lj8/x;Lz0/n;I)V

    .line 504
    .line 505
    .line 506
    move v1, v2

    .line 507
    move-object v0, v8

    .line 508
    check-cast v0, Ljava/lang/Iterable;

    .line 509
    .line 510
    invoke-static {v0}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    check-cast v0, Lj8/A;

    .line 515
    .line 516
    if-eqz v0, :cond_17

    .line 517
    .line 518
    iget-object v0, v0, Lj8/A;->b:Ljava/lang/String;

    .line 519
    .line 520
    goto :goto_13

    .line 521
    :cond_17
    move-object/from16 v0, v22

    .line 522
    .line 523
    :goto_13
    move-object v2, v8

    .line 524
    check-cast v2, Ljava/util/Collection;

    .line 525
    .line 526
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 527
    .line 528
    .line 529
    move-result v3

    .line 530
    if-le v3, v12, :cond_18

    .line 531
    .line 532
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 533
    .line 534
    .line 535
    move-result v2

    .line 536
    sub-int/2addr v2, v12

    .line 537
    new-instance v3, Ljava/lang/StringBuilder;

    .line 538
    .line 539
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 540
    .line 541
    .line 542
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 543
    .line 544
    .line 545
    const-string v0, " +"

    .line 546
    .line 547
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 548
    .line 549
    .line 550
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 551
    .line 552
    .line 553
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    :cond_18
    const v2, -0x1e1a1346

    .line 558
    .line 559
    .line 560
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 561
    .line 562
    .line 563
    if-nez v0, :cond_19

    .line 564
    .line 565
    const v0, 0x7f14058d

    .line 566
    .line 567
    .line 568
    invoke-static {v5, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v0

    .line 572
    :cond_19
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 573
    .line 574
    .line 575
    shr-int/lit8 v2, v19, 0x6

    .line 576
    .line 577
    and-int/lit16 v3, v2, 0x380

    .line 578
    .line 579
    shl-int/lit8 v4, v19, 0x6

    .line 580
    .line 581
    and-int/lit16 v4, v4, 0x1c00

    .line 582
    .line 583
    or-int/2addr v3, v4

    .line 584
    shr-int/lit8 v4, v19, 0x3

    .line 585
    .line 586
    and-int v4, v4, p11

    .line 587
    .line 588
    or-int/2addr v3, v4

    .line 589
    const/high16 v4, 0x70000

    .line 590
    .line 591
    and-int/2addr v4, v2

    .line 592
    or-int/2addr v3, v4

    .line 593
    const/high16 v4, 0x380000

    .line 594
    .line 595
    and-int/2addr v2, v4

    .line 596
    or-int/2addr v2, v3

    .line 597
    move-object v3, v8

    .line 598
    move v8, v2

    .line 599
    move-object v2, v3

    .line 600
    move-object/from16 v4, p5

    .line 601
    .line 602
    move-object v3, v7

    .line 603
    move-object v6, v11

    .line 604
    move-object v7, v5

    .line 605
    move-object v5, v10

    .line 606
    invoke-static/range {v0 .. v8}, Lk8/M0;->a(Ljava/lang/String;ZLjava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Lz0/n;I)V

    .line 607
    .line 608
    .line 609
    move-object v5, v7

    .line 610
    invoke-virtual {v5, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    check-cast v0, Lbc/l;

    .line 615
    .line 616
    iget v0, v0, Lbc/l;->b:F

    .line 617
    .line 618
    invoke-static {v15, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 619
    .line 620
    .line 621
    move-result-object v0

    .line 622
    invoke-static {v0, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 623
    .line 624
    .line 625
    invoke-virtual {v5, v12}, Lz0/q;->Y(Z)V

    .line 626
    .line 627
    .line 628
    :goto_14
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 629
    .line 630
    .line 631
    move-result-object v13

    .line 632
    if-eqz v13, :cond_1a

    .line 633
    .line 634
    new-instance v0, Lk8/y0;

    .line 635
    .line 636
    move-object/from16 v1, p0

    .line 637
    .line 638
    move-object/from16 v2, p1

    .line 639
    .line 640
    move-object/from16 v4, p3

    .line 641
    .line 642
    move-object/from16 v5, p4

    .line 643
    .line 644
    move-object/from16 v6, p5

    .line 645
    .line 646
    move-object/from16 v7, p6

    .line 647
    .line 648
    move-object/from16 v8, p7

    .line 649
    .line 650
    move-object/from16 v10, p9

    .line 651
    .line 652
    move-object/from16 v11, p10

    .line 653
    .line 654
    move/from16 v12, p12

    .line 655
    .line 656
    move-object v3, v9

    .line 657
    move-object/from16 v9, p8

    .line 658
    .line 659
    invoke-direct/range {v0 .. v12}, Lk8/y0;-><init>(Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Loi/l;I)V

    .line 660
    .line 661
    .line 662
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 663
    .line 664
    :cond_1a
    return-void
.end method
