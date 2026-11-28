.class public final Lk8/q1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lj8/C;Lb1/d;Loi/a;ZZZLz0/n;II)V
    .locals 42
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj8/C;",
            "Lb1/d;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;ZZZ",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move/from16 v7, p7

    .line 6
    .line 7
    const/16 v2, 0x10

    .line 8
    .line 9
    const/16 v4, 0x20

    .line 10
    .line 11
    const/4 v5, 0x2

    .line 12
    const-string v6, "onClick"

    .line 13
    .line 14
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v6, 0x49afb430    # 1439366.0f

    .line 18
    .line 19
    .line 20
    move-object/from16 v8, p6

    .line 21
    .line 22
    invoke-interface {v8, v6}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v12

    .line 26
    and-int/lit8 v6, v7, 0x6

    .line 27
    .line 28
    if-nez v6, :cond_1

    .line 29
    .line 30
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_0

    .line 35
    .line 36
    const/4 v6, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v6, v5

    .line 39
    :goto_0
    or-int/2addr v6, v7

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v6, v7

    .line 42
    :goto_1
    and-int/lit8 v8, p8, 0x2

    .line 43
    .line 44
    const/16 v9, 0x30

    .line 45
    .line 46
    if-eqz v8, :cond_2

    .line 47
    .line 48
    or-int/2addr v6, v9

    .line 49
    move-object/from16 v10, p1

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_2
    move-object/from16 v10, p1

    .line 53
    .line 54
    invoke-virtual {v12, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v11

    .line 58
    if-eqz v11, :cond_3

    .line 59
    .line 60
    move v11, v4

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    move v11, v2

    .line 63
    :goto_2
    or-int/2addr v6, v11

    .line 64
    :goto_3
    and-int/lit16 v11, v7, 0x180

    .line 65
    .line 66
    if-nez v11, :cond_5

    .line 67
    .line 68
    invoke-virtual {v12, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v11

    .line 72
    if-eqz v11, :cond_4

    .line 73
    .line 74
    const/16 v11, 0x100

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_4
    const/16 v11, 0x80

    .line 78
    .line 79
    :goto_4
    or-int/2addr v6, v11

    .line 80
    :cond_5
    and-int/lit8 v11, p8, 0x8

    .line 81
    .line 82
    if-eqz v11, :cond_6

    .line 83
    .line 84
    or-int/lit16 v6, v6, 0xc00

    .line 85
    .line 86
    move/from16 v14, p3

    .line 87
    .line 88
    goto :goto_6

    .line 89
    :cond_6
    move/from16 v14, p3

    .line 90
    .line 91
    invoke-virtual {v12, v14}, Lz0/q;->c(Z)Z

    .line 92
    .line 93
    .line 94
    move-result v15

    .line 95
    if-eqz v15, :cond_7

    .line 96
    .line 97
    const/16 v15, 0x800

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_7
    const/16 v15, 0x400

    .line 101
    .line 102
    :goto_5
    or-int/2addr v6, v15

    .line 103
    :goto_6
    and-int/lit8 v2, p8, 0x10

    .line 104
    .line 105
    if-eqz v2, :cond_9

    .line 106
    .line 107
    or-int/lit16 v6, v6, 0x6000

    .line 108
    .line 109
    :cond_8
    move/from16 v15, p4

    .line 110
    .line 111
    goto :goto_8

    .line 112
    :cond_9
    and-int/lit16 v15, v7, 0x6000

    .line 113
    .line 114
    if-nez v15, :cond_8

    .line 115
    .line 116
    move/from16 v15, p4

    .line 117
    .line 118
    invoke-virtual {v12, v15}, Lz0/q;->c(Z)Z

    .line 119
    .line 120
    .line 121
    move-result v16

    .line 122
    if-eqz v16, :cond_a

    .line 123
    .line 124
    const/16 v16, 0x4000

    .line 125
    .line 126
    goto :goto_7

    .line 127
    :cond_a
    const/16 v16, 0x2000

    .line 128
    .line 129
    :goto_7
    or-int v6, v6, v16

    .line 130
    .line 131
    :goto_8
    and-int/lit8 v4, p8, 0x20

    .line 132
    .line 133
    const/high16 v16, 0x30000

    .line 134
    .line 135
    if-eqz v4, :cond_b

    .line 136
    .line 137
    or-int v6, v6, v16

    .line 138
    .line 139
    move/from16 v9, p5

    .line 140
    .line 141
    goto :goto_a

    .line 142
    :cond_b
    and-int v16, v7, v16

    .line 143
    .line 144
    move/from16 v9, p5

    .line 145
    .line 146
    if-nez v16, :cond_d

    .line 147
    .line 148
    invoke-virtual {v12, v9}, Lz0/q;->c(Z)Z

    .line 149
    .line 150
    .line 151
    move-result v16

    .line 152
    if-eqz v16, :cond_c

    .line 153
    .line 154
    const/high16 v16, 0x20000

    .line 155
    .line 156
    goto :goto_9

    .line 157
    :cond_c
    const/high16 v16, 0x10000

    .line 158
    .line 159
    :goto_9
    or-int v6, v6, v16

    .line 160
    .line 161
    :cond_d
    :goto_a
    const v16, 0x12493

    .line 162
    .line 163
    .line 164
    and-int v0, v6, v16

    .line 165
    .line 166
    const v13, 0x12492

    .line 167
    .line 168
    .line 169
    if-ne v0, v13, :cond_f

    .line 170
    .line 171
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-nez v0, :cond_e

    .line 176
    .line 177
    goto :goto_b

    .line 178
    :cond_e
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 179
    .line 180
    .line 181
    move v6, v9

    .line 182
    move-object v2, v10

    .line 183
    move v4, v14

    .line 184
    move v5, v15

    .line 185
    goto/16 :goto_21

    .line 186
    .line 187
    :cond_f
    :goto_b
    if-eqz v8, :cond_10

    .line 188
    .line 189
    const/4 v8, 0x0

    .line 190
    goto :goto_c

    .line 191
    :cond_10
    move-object v8, v10

    .line 192
    :goto_c
    const/4 v10, 0x0

    .line 193
    if-eqz v11, :cond_11

    .line 194
    .line 195
    move/from16 v33, v10

    .line 196
    .line 197
    goto :goto_d

    .line 198
    :cond_11
    move/from16 v33, v14

    .line 199
    .line 200
    :goto_d
    if-eqz v2, :cond_12

    .line 201
    .line 202
    move v2, v10

    .line 203
    goto :goto_e

    .line 204
    :cond_12
    move v2, v15

    .line 205
    :goto_e
    if-eqz v4, :cond_13

    .line 206
    .line 207
    move v4, v10

    .line 208
    goto :goto_f

    .line 209
    :cond_13
    move v4, v9

    .line 210
    :goto_f
    sget-object v9, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 211
    .line 212
    invoke-virtual {v12, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v9

    .line 216
    check-cast v9, Landroid/content/Context;

    .line 217
    .line 218
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 219
    .line 220
    const/4 v13, 0x0

    .line 221
    if-eqz v2, :cond_14

    .line 222
    .line 223
    sget v14, Lk8/r1;->b:F

    .line 224
    .line 225
    invoke-static {v11, v14, v13, v5}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    goto :goto_10

    .line 230
    :cond_14
    sget v14, Lk8/r1;->a:F

    .line 231
    .line 232
    invoke-static {v11, v14, v13, v5}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    :goto_10
    const/high16 v13, 0x3f800000    # 1.0f

    .line 237
    .line 238
    invoke-static {v5, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 239
    .line 240
    .line 241
    move-result-object v17

    .line 242
    const v5, 0x51489023

    .line 243
    .line 244
    .line 245
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 246
    .line 247
    .line 248
    and-int/lit16 v5, v6, 0x380

    .line 249
    .line 250
    const/16 v13, 0x100

    .line 251
    .line 252
    if-ne v5, v13, :cond_15

    .line 253
    .line 254
    const/4 v5, 0x1

    .line 255
    goto :goto_11

    .line 256
    :cond_15
    move v5, v10

    .line 257
    :goto_11
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v13

    .line 261
    if-nez v5, :cond_16

    .line 262
    .line 263
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 264
    .line 265
    if-ne v13, v5, :cond_17

    .line 266
    .line 267
    :cond_16
    new-instance v13, Lcom/apple/mediaservices/amsuikit/ui/components/c;

    .line 268
    .line 269
    const/4 v5, 0x1

    .line 270
    invoke-direct {v13, v5, v3}, Lcom/apple/mediaservices/amsuikit/ui/components/c;-><init>(ILoi/a;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v12, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 274
    .line 275
    .line 276
    :cond_17
    move-object/from16 v21, v13

    .line 277
    .line 278
    check-cast v21, Loi/a;

    .line 279
    .line 280
    invoke-virtual {v12, v10}, Lz0/q;->Y(Z)V

    .line 281
    .line 282
    .line 283
    const/16 v19, 0x0

    .line 284
    .line 285
    const/16 v20, 0x0

    .line 286
    .line 287
    const/16 v18, 0x0

    .line 288
    .line 289
    const/16 v22, 0xf

    .line 290
    .line 291
    invoke-static/range {v17 .. v22}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 292
    .line 293
    .line 294
    move-result-object v5

    .line 295
    const-string v13, "concert_hub_location_row"

    .line 296
    .line 297
    invoke-static {v5, v13, v12}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    sget-object v13, LO0/c$a;->k:LO0/e$b;

    .line 302
    .line 303
    sget-object v14, LS/e;->a:LS/e$k;

    .line 304
    .line 305
    const/16 v15, 0x30

    .line 306
    .line 307
    invoke-static {v14, v13, v12, v15}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 308
    .line 309
    .line 310
    move-result-object v13

    .line 311
    iget-wide v14, v12, Lz0/q;->T:J

    .line 312
    .line 313
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 314
    .line 315
    .line 316
    move-result v14

    .line 317
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 318
    .line 319
    .line 320
    move-result-object v15

    .line 321
    invoke-static {v5, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 326
    .line 327
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 328
    .line 329
    .line 330
    sget-object v0, Lo1/g$a;->b:Lo1/E$a;

    .line 331
    .line 332
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 333
    .line 334
    .line 335
    iget-boolean v10, v12, Lz0/q;->S:Z

    .line 336
    .line 337
    if-eqz v10, :cond_18

    .line 338
    .line 339
    invoke-virtual {v12, v0}, Lz0/q;->H(Loi/a;)V

    .line 340
    .line 341
    .line 342
    goto :goto_12

    .line 343
    :cond_18
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 344
    .line 345
    .line 346
    :goto_12
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 347
    .line 348
    invoke-static {v13, v10, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 349
    .line 350
    .line 351
    sget-object v13, Lo1/g$a;->e:Lo1/g$a$e;

    .line 352
    .line 353
    invoke-static {v15, v13, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 354
    .line 355
    .line 356
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 357
    .line 358
    .line 359
    move-result-object v14

    .line 360
    sget-object v15, Lo1/g$a;->g:Lo1/g$a$b;

    .line 361
    .line 362
    invoke-static {v12, v14, v15}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 363
    .line 364
    .line 365
    sget-object v14, Lo1/g$a;->h:Lo1/g$a$a;

    .line 366
    .line 367
    invoke-static {v12, v14}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 368
    .line 369
    .line 370
    move-object/from16 p3, v9

    .line 371
    .line 372
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 373
    .line 374
    invoke-static {v5, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 375
    .line 376
    .line 377
    const v5, 0x43f96a29

    .line 378
    .line 379
    .line 380
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 381
    .line 382
    .line 383
    if-nez v8, :cond_19

    .line 384
    .line 385
    move/from16 p4, v2

    .line 386
    .line 387
    move/from16 p5, v4

    .line 388
    .line 389
    move-object/from16 v37, v8

    .line 390
    .line 391
    move-object/from16 v36, v9

    .line 392
    .line 393
    move-object v4, v10

    .line 394
    move-object v3, v11

    .line 395
    move-object v6, v13

    .line 396
    move-object/from16 v35, v14

    .line 397
    .line 398
    move-object/from16 v34, v15

    .line 399
    .line 400
    const/4 v5, 0x0

    .line 401
    move-object/from16 v2, p3

    .line 402
    .line 403
    goto/16 :goto_17

    .line 404
    .line 405
    :cond_19
    sget v18, Lk8/r1;->e:F

    .line 406
    .line 407
    const/16 v20, 0x0

    .line 408
    .line 409
    const/16 v21, 0x0

    .line 410
    .line 411
    const/16 v19, 0x0

    .line 412
    .line 413
    const/16 v22, 0xe

    .line 414
    .line 415
    move-object/from16 v17, v11

    .line 416
    .line 417
    invoke-static/range {v17 .. v22}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 418
    .line 419
    .line 420
    move-result-object v5

    .line 421
    move/from16 p4, v2

    .line 422
    .line 423
    sget v2, Lk8/r1;->c:F

    .line 424
    .line 425
    invoke-static {v5, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    if-eqz v4, :cond_1a

    .line 430
    .line 431
    const v5, -0x77f236a4

    .line 432
    .line 433
    .line 434
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 435
    .line 436
    .line 437
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 438
    .line 439
    invoke-virtual {v12, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v5

    .line 443
    check-cast v5, Lbc/a;

    .line 444
    .line 445
    move/from16 p5, v4

    .line 446
    .line 447
    iget-wide v3, v5, Lbc/a;->J:J

    .line 448
    .line 449
    :goto_13
    const/4 v5, 0x0

    .line 450
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 451
    .line 452
    .line 453
    goto :goto_14

    .line 454
    :cond_1a
    move/from16 p5, v4

    .line 455
    .line 456
    const v3, -0x77f23154

    .line 457
    .line 458
    .line 459
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    .line 460
    .line 461
    .line 462
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 463
    .line 464
    invoke-virtual {v12, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v3

    .line 468
    check-cast v3, Lbc/a;

    .line 469
    .line 470
    iget-wide v3, v3, Lbc/a;->r:J

    .line 471
    .line 472
    goto :goto_13

    .line 473
    :goto_14
    sget-object v5, La0/h;->a:La0/g;

    .line 474
    .line 475
    invoke-static {v2, v3, v4, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 476
    .line 477
    .line 478
    move-result-object v2

    .line 479
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 480
    .line 481
    const/4 v5, 0x0

    .line 482
    invoke-static {v3, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 483
    .line 484
    .line 485
    move-result-object v3

    .line 486
    iget-wide v4, v12, Lz0/q;->T:J

    .line 487
    .line 488
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 489
    .line 490
    .line 491
    move-result v4

    .line 492
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 493
    .line 494
    .line 495
    move-result-object v5

    .line 496
    invoke-static {v2, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 497
    .line 498
    .line 499
    move-result-object v2

    .line 500
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 501
    .line 502
    .line 503
    move/from16 v16, v6

    .line 504
    .line 505
    iget-boolean v6, v12, Lz0/q;->S:Z

    .line 506
    .line 507
    if-eqz v6, :cond_1b

    .line 508
    .line 509
    invoke-virtual {v12, v0}, Lz0/q;->H(Loi/a;)V

    .line 510
    .line 511
    .line 512
    goto :goto_15

    .line 513
    :cond_1b
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 514
    .line 515
    .line 516
    :goto_15
    invoke-static {v3, v10, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 517
    .line 518
    .line 519
    invoke-static {v5, v13, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 520
    .line 521
    .line 522
    invoke-static {v4, v12, v15, v12, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 523
    .line 524
    .line 525
    invoke-static {v2, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 526
    .line 527
    .line 528
    if-eqz p5, :cond_1c

    .line 529
    .line 530
    const v2, 0x509b6f3e

    .line 531
    .line 532
    .line 533
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 534
    .line 535
    .line 536
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 537
    .line 538
    invoke-virtual {v12, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v2

    .line 542
    check-cast v2, Lbc/a;

    .line 543
    .line 544
    iget-wide v2, v2, Lbc/a;->l:J

    .line 545
    .line 546
    const/4 v5, 0x0

    .line 547
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 548
    .line 549
    .line 550
    const/4 v5, 0x0

    .line 551
    goto :goto_16

    .line 552
    :cond_1c
    const v2, 0x509b74d8

    .line 553
    .line 554
    .line 555
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 556
    .line 557
    .line 558
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 559
    .line 560
    invoke-virtual {v12, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v2

    .line 564
    check-cast v2, Lbc/a;

    .line 565
    .line 566
    iget-wide v2, v2, Lbc/a;->z:J

    .line 567
    .line 568
    const/4 v5, 0x0

    .line 569
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 570
    .line 571
    .line 572
    :goto_16
    const/16 v4, 0x18

    .line 573
    .line 574
    int-to-float v4, v4

    .line 575
    invoke-static {v11, v4}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 576
    .line 577
    .line 578
    move-result-object v4

    .line 579
    shr-int/lit8 v6, v16, 0x3

    .line 580
    .line 581
    and-int/lit8 v6, v6, 0xe

    .line 582
    .line 583
    or-int/lit16 v6, v6, 0x1b0

    .line 584
    .line 585
    move-object/from16 v16, v15

    .line 586
    .line 587
    const/4 v15, 0x0

    .line 588
    move-object/from16 v17, v9

    .line 589
    .line 590
    const/4 v9, 0x0

    .line 591
    move-object/from16 v34, v10

    .line 592
    .line 593
    move-object v10, v4

    .line 594
    move-object/from16 v4, v34

    .line 595
    .line 596
    move-object/from16 v35, v14

    .line 597
    .line 598
    move-object/from16 v34, v16

    .line 599
    .line 600
    move-object/from16 v36, v17

    .line 601
    .line 602
    move v14, v6

    .line 603
    move-object v6, v13

    .line 604
    move-object v13, v12

    .line 605
    move-wide/from16 v40, v2

    .line 606
    .line 607
    move-object/from16 v2, p3

    .line 608
    .line 609
    move-object v3, v11

    .line 610
    move-wide/from16 v11, v40

    .line 611
    .line 612
    invoke-static/range {v8 .. v15}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 613
    .line 614
    .line 615
    move-object/from16 v37, v8

    .line 616
    .line 617
    move-object v12, v13

    .line 618
    const/4 v8, 0x1

    .line 619
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 620
    .line 621
    .line 622
    sget v8, Lk8/r1;->d:F

    .line 623
    .line 624
    invoke-static {v3, v8}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 625
    .line 626
    .line 627
    move-result-object v8

    .line 628
    invoke-static {v8, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 629
    .line 630
    .line 631
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 632
    .line 633
    :goto_17
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 634
    .line 635
    .line 636
    sget v20, Lk8/r1;->e:F

    .line 637
    .line 638
    const/16 v19, 0x0

    .line 639
    .line 640
    const/16 v21, 0x0

    .line 641
    .line 642
    const/16 v18, 0x0

    .line 643
    .line 644
    const/16 v22, 0xb

    .line 645
    .line 646
    move-object/from16 v17, v3

    .line 647
    .line 648
    invoke-static/range {v17 .. v22}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 649
    .line 650
    .line 651
    move-result-object v3

    .line 652
    move-object/from16 v38, v17

    .line 653
    .line 654
    move/from16 v39, v20

    .line 655
    .line 656
    sget-object v8, LS/e;->c:LS/e$l;

    .line 657
    .line 658
    sget-object v9, LO0/c$a;->m:LO0/e$a;

    .line 659
    .line 660
    invoke-static {v8, v9, v12, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 661
    .line 662
    .line 663
    move-result-object v8

    .line 664
    iget-wide v9, v12, Lz0/q;->T:J

    .line 665
    .line 666
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 667
    .line 668
    .line 669
    move-result v9

    .line 670
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 671
    .line 672
    .line 673
    move-result-object v10

    .line 674
    invoke-static {v3, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 675
    .line 676
    .line 677
    move-result-object v3

    .line 678
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 679
    .line 680
    .line 681
    iget-boolean v11, v12, Lz0/q;->S:Z

    .line 682
    .line 683
    if-eqz v11, :cond_1d

    .line 684
    .line 685
    invoke-virtual {v12, v0}, Lz0/q;->H(Loi/a;)V

    .line 686
    .line 687
    .line 688
    goto :goto_18

    .line 689
    :cond_1d
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 690
    .line 691
    .line 692
    :goto_18
    invoke-static {v8, v4, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 693
    .line 694
    .line 695
    invoke-static {v10, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 696
    .line 697
    .line 698
    move-object/from16 v0, v34

    .line 699
    .line 700
    move-object/from16 v4, v35

    .line 701
    .line 702
    invoke-static {v9, v12, v0, v12, v4}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 703
    .line 704
    .line 705
    move-object/from16 v0, v36

    .line 706
    .line 707
    invoke-static {v3, v0, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 708
    .line 709
    .line 710
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 711
    .line 712
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 713
    .line 714
    .line 715
    const-string v0, "context"

    .line 716
    .line 717
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 718
    .line 719
    .line 720
    const-string v0, "android.permission.ACCESS_COARSE_LOCATION"

    .line 721
    .line 722
    invoke-static {v2, v0}, Ll2/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 723
    .line 724
    .line 725
    move-result v0

    .line 726
    if-nez v0, :cond_1e

    .line 727
    .line 728
    const/4 v0, 0x1

    .line 729
    goto :goto_19

    .line 730
    :cond_1e
    move v0, v5

    .line 731
    :goto_19
    if-eqz v1, :cond_1f

    .line 732
    .line 733
    iget-object v2, v1, Lj8/C;->d:Ljava/lang/String;

    .line 734
    .line 735
    goto :goto_1a

    .line 736
    :cond_1f
    const/4 v2, 0x0

    .line 737
    :goto_1a
    const v3, -0x77f1c7dd

    .line 738
    .line 739
    .line 740
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    .line 741
    .line 742
    .line 743
    if-nez v2, :cond_20

    .line 744
    .line 745
    if-eqz v0, :cond_21

    .line 746
    .line 747
    const v2, 0x79b99ad5

    .line 748
    .line 749
    .line 750
    const v3, 0x7f140792

    .line 751
    .line 752
    .line 753
    invoke-static {v12, v2, v3, v12, v5}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 754
    .line 755
    .line 756
    move-result-object v2

    .line 757
    :cond_20
    :goto_1b
    move-object v8, v2

    .line 758
    goto :goto_1c

    .line 759
    :cond_21
    const v2, 0x79bb0a98

    .line 760
    .line 761
    .line 762
    const v3, 0x7f14077e

    .line 763
    .line 764
    .line 765
    invoke-static {v12, v2, v3, v12, v5}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 766
    .line 767
    .line 768
    move-result-object v2

    .line 769
    goto :goto_1b

    .line 770
    :goto_1c
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 771
    .line 772
    .line 773
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 774
    .line 775
    invoke-virtual {v12, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 776
    .line 777
    .line 778
    move-result-object v3

    .line 779
    check-cast v3, Lbc/g;

    .line 780
    .line 781
    iget-object v3, v3, Lbc/g;->q:Lg8/a;

    .line 782
    .line 783
    invoke-virtual {v3, v12}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 784
    .line 785
    .line 786
    move-result-object v28

    .line 787
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 788
    .line 789
    invoke-virtual {v12, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v4

    .line 793
    check-cast v4, Lbc/a;

    .line 794
    .line 795
    iget-wide v10, v4, Lbc/a;->z:J

    .line 796
    .line 797
    const/16 v27, 0x0

    .line 798
    .line 799
    const/16 v30, 0x0

    .line 800
    .line 801
    const/4 v9, 0x0

    .line 802
    move-object/from16 v29, v12

    .line 803
    .line 804
    const-wide/16 v12, 0x0

    .line 805
    .line 806
    const/4 v14, 0x0

    .line 807
    const/4 v15, 0x0

    .line 808
    const/16 v16, 0x0

    .line 809
    .line 810
    const-wide/16 v17, 0x0

    .line 811
    .line 812
    const/16 v19, 0x0

    .line 813
    .line 814
    const/16 v20, 0x0

    .line 815
    .line 816
    const-wide/16 v21, 0x0

    .line 817
    .line 818
    const/16 v23, 0x0

    .line 819
    .line 820
    const/16 v24, 0x0

    .line 821
    .line 822
    const/16 v25, 0x0

    .line 823
    .line 824
    const/16 v26, 0x0

    .line 825
    .line 826
    const/16 v31, 0x0

    .line 827
    .line 828
    const v32, 0x1fffa

    .line 829
    .line 830
    .line 831
    invoke-static/range {v8 .. v32}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 832
    .line 833
    .line 834
    move-object/from16 v12, v29

    .line 835
    .line 836
    if-eqz v1, :cond_22

    .line 837
    .line 838
    iget-object v4, v1, Lj8/C;->e:Ljava/lang/String;

    .line 839
    .line 840
    goto :goto_1d

    .line 841
    :cond_22
    const/4 v4, 0x0

    .line 842
    :goto_1d
    const v6, -0x77f1918e

    .line 843
    .line 844
    .line 845
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 846
    .line 847
    .line 848
    if-nez v4, :cond_23

    .line 849
    .line 850
    if-eqz v0, :cond_24

    .line 851
    .line 852
    const v0, 0x79c038ef

    .line 853
    .line 854
    .line 855
    const v4, 0x7f140791

    .line 856
    .line 857
    .line 858
    invoke-static {v12, v0, v4, v12, v5}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 859
    .line 860
    .line 861
    move-result-object v4

    .line 862
    :cond_23
    :goto_1e
    move-object v8, v4

    .line 863
    goto :goto_1f

    .line 864
    :cond_24
    const v0, 0x79c1bff2

    .line 865
    .line 866
    .line 867
    const v4, 0x7f14077d

    .line 868
    .line 869
    .line 870
    invoke-static {v12, v0, v4, v12, v5}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 871
    .line 872
    .line 873
    move-result-object v4

    .line 874
    goto :goto_1e

    .line 875
    :goto_1f
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 876
    .line 877
    .line 878
    invoke-virtual {v12, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 879
    .line 880
    .line 881
    move-result-object v0

    .line 882
    check-cast v0, Lbc/g;

    .line 883
    .line 884
    iget-object v0, v0, Lbc/g;->q:Lg8/a;

    .line 885
    .line 886
    invoke-virtual {v0, v12}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 887
    .line 888
    .line 889
    move-result-object v28

    .line 890
    invoke-virtual {v12, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 891
    .line 892
    .line 893
    move-result-object v0

    .line 894
    check-cast v0, Lbc/a;

    .line 895
    .line 896
    iget-wide v10, v0, Lbc/a;->A:J

    .line 897
    .line 898
    const/16 v27, 0x0

    .line 899
    .line 900
    const/16 v30, 0x0

    .line 901
    .line 902
    const/4 v9, 0x0

    .line 903
    move-object/from16 v29, v12

    .line 904
    .line 905
    const-wide/16 v12, 0x0

    .line 906
    .line 907
    const/4 v14, 0x0

    .line 908
    const/4 v15, 0x0

    .line 909
    const/16 v16, 0x0

    .line 910
    .line 911
    const-wide/16 v17, 0x0

    .line 912
    .line 913
    const/16 v19, 0x0

    .line 914
    .line 915
    const/16 v20, 0x0

    .line 916
    .line 917
    const-wide/16 v21, 0x0

    .line 918
    .line 919
    const/16 v23, 0x0

    .line 920
    .line 921
    const/16 v24, 0x0

    .line 922
    .line 923
    const/16 v25, 0x2

    .line 924
    .line 925
    const/16 v26, 0x0

    .line 926
    .line 927
    const/16 v31, 0x6000

    .line 928
    .line 929
    const v32, 0x1bffa

    .line 930
    .line 931
    .line 932
    invoke-static/range {v8 .. v32}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 933
    .line 934
    .line 935
    move-object/from16 v12, v29

    .line 936
    .line 937
    const/4 v8, 0x1

    .line 938
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 939
    .line 940
    .line 941
    invoke-virtual {v12, v8}, Lz0/q;->Y(Z)V

    .line 942
    .line 943
    .line 944
    if-eqz v33, :cond_26

    .line 945
    .line 946
    if-eqz v37, :cond_25

    .line 947
    .line 948
    sget v18, Lk8/r1;->f:F

    .line 949
    .line 950
    const/16 v19, 0x0

    .line 951
    .line 952
    const/16 v21, 0x0

    .line 953
    .line 954
    const/16 v22, 0xa

    .line 955
    .line 956
    move-object/from16 v17, v38

    .line 957
    .line 958
    move/from16 v20, v39

    .line 959
    .line 960
    invoke-static/range {v17 .. v22}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 961
    .line 962
    .line 963
    move-result-object v11

    .line 964
    move-object v8, v11

    .line 965
    goto :goto_20

    .line 966
    :cond_25
    move-object/from16 v17, v38

    .line 967
    .line 968
    move-object/from16 v8, v17

    .line 969
    .line 970
    :goto_20
    const/4 v9, 0x0

    .line 971
    const-wide/16 v10, 0x0

    .line 972
    .line 973
    const/4 v13, 0x0

    .line 974
    const/4 v14, 0x6

    .line 975
    invoke-static/range {v8 .. v14}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 976
    .line 977
    .line 978
    :cond_26
    move/from16 v5, p4

    .line 979
    .line 980
    move/from16 v6, p5

    .line 981
    .line 982
    move/from16 v4, v33

    .line 983
    .line 984
    move-object/from16 v2, v37

    .line 985
    .line 986
    :goto_21
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 987
    .line 988
    .line 989
    move-result-object v9

    .line 990
    if-eqz v9, :cond_27

    .line 991
    .line 992
    new-instance v0, Lk8/p1;

    .line 993
    .line 994
    move-object/from16 v3, p2

    .line 995
    .line 996
    move/from16 v8, p8

    .line 997
    .line 998
    invoke-direct/range {v0 .. v8}, Lk8/p1;-><init>(Lj8/C;Lb1/d;Loi/a;ZZZII)V

    .line 999
    .line 1000
    .line 1001
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 1002
    .line 1003
    :cond_27
    return-void
.end method
