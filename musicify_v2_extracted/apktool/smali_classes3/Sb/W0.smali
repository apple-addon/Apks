.class public final LSb/W0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lz1/c;JJJILz1/X;Loi/a;Lz0/n;II)V
    .locals 37
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Lz1/c;",
            "JJJI",
            "Lz1/X;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v7, p10

    .line 4
    .line 5
    move/from16 v0, p12

    .line 6
    .line 7
    const-string v1, "text"

    .line 8
    .line 9
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "onClick"

    .line 13
    .line 14
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v1, 0x58afb8cc

    .line 18
    .line 19
    .line 20
    move-object/from16 v3, p11

    .line 21
    .line 22
    invoke-interface {v3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    and-int/lit8 v3, p13, 0x1

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    or-int/lit8 v4, v0, 0x6

    .line 31
    .line 32
    move v5, v4

    .line 33
    move-object/from16 v4, p0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    and-int/lit8 v4, v0, 0x6

    .line 37
    .line 38
    if-nez v4, :cond_2

    .line 39
    .line 40
    move-object/from16 v4, p0

    .line 41
    .line 42
    invoke-virtual {v1, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_1

    .line 47
    .line 48
    const/4 v5, 0x4

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v5, 0x2

    .line 51
    :goto_0
    or-int/2addr v5, v0

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move-object/from16 v4, p0

    .line 54
    .line 55
    move v5, v0

    .line 56
    :goto_1
    and-int/lit8 v6, v0, 0x30

    .line 57
    .line 58
    if-nez v6, :cond_4

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    if-eqz v6, :cond_3

    .line 65
    .line 66
    const/16 v6, 0x20

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    const/16 v6, 0x10

    .line 70
    .line 71
    :goto_2
    or-int/2addr v5, v6

    .line 72
    :cond_4
    and-int/lit16 v6, v0, 0x180

    .line 73
    .line 74
    move-wide/from16 v9, p2

    .line 75
    .line 76
    if-nez v6, :cond_6

    .line 77
    .line 78
    invoke-virtual {v1, v9, v10}, Lz0/q;->f(J)Z

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    if-eqz v6, :cond_5

    .line 83
    .line 84
    const/16 v6, 0x100

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_5
    const/16 v6, 0x80

    .line 88
    .line 89
    :goto_3
    or-int/2addr v5, v6

    .line 90
    :cond_6
    and-int/lit16 v6, v0, 0xc00

    .line 91
    .line 92
    if-nez v6, :cond_8

    .line 93
    .line 94
    and-int/lit8 v6, p13, 0x8

    .line 95
    .line 96
    move-wide/from16 v11, p4

    .line 97
    .line 98
    if-nez v6, :cond_7

    .line 99
    .line 100
    invoke-virtual {v1, v11, v12}, Lz0/q;->f(J)Z

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_7

    .line 105
    .line 106
    const/16 v6, 0x800

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_7
    const/16 v6, 0x400

    .line 110
    .line 111
    :goto_4
    or-int/2addr v5, v6

    .line 112
    goto :goto_5

    .line 113
    :cond_8
    move-wide/from16 v11, p4

    .line 114
    .line 115
    :goto_5
    and-int/lit16 v6, v0, 0x6000

    .line 116
    .line 117
    if-nez v6, :cond_a

    .line 118
    .line 119
    and-int/lit8 v6, p13, 0x10

    .line 120
    .line 121
    move-wide/from16 v13, p6

    .line 122
    .line 123
    if-nez v6, :cond_9

    .line 124
    .line 125
    invoke-virtual {v1, v13, v14}, Lz0/q;->f(J)Z

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    if-eqz v6, :cond_9

    .line 130
    .line 131
    const/16 v6, 0x4000

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_9
    const/16 v6, 0x2000

    .line 135
    .line 136
    :goto_6
    or-int/2addr v5, v6

    .line 137
    goto :goto_7

    .line 138
    :cond_a
    move-wide/from16 v13, p6

    .line 139
    .line 140
    :goto_7
    and-int/lit8 v6, p13, 0x20

    .line 141
    .line 142
    const/high16 v8, 0x30000

    .line 143
    .line 144
    if-eqz v6, :cond_c

    .line 145
    .line 146
    or-int/2addr v5, v8

    .line 147
    :cond_b
    move/from16 v8, p8

    .line 148
    .line 149
    goto :goto_9

    .line 150
    :cond_c
    and-int/2addr v8, v0

    .line 151
    if-nez v8, :cond_b

    .line 152
    .line 153
    move/from16 v8, p8

    .line 154
    .line 155
    invoke-virtual {v1, v8}, Lz0/q;->e(I)Z

    .line 156
    .line 157
    .line 158
    move-result v16

    .line 159
    if-eqz v16, :cond_d

    .line 160
    .line 161
    const/high16 v16, 0x20000

    .line 162
    .line 163
    goto :goto_8

    .line 164
    :cond_d
    const/high16 v16, 0x10000

    .line 165
    .line 166
    :goto_8
    or-int v5, v5, v16

    .line 167
    .line 168
    :goto_9
    const/high16 v16, 0x180000

    .line 169
    .line 170
    and-int v16, v0, v16

    .line 171
    .line 172
    move-object/from16 v15, p9

    .line 173
    .line 174
    if-nez v16, :cond_f

    .line 175
    .line 176
    invoke-virtual {v1, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v16

    .line 180
    if-eqz v16, :cond_e

    .line 181
    .line 182
    const/high16 v16, 0x100000

    .line 183
    .line 184
    goto :goto_a

    .line 185
    :cond_e
    const/high16 v16, 0x80000

    .line 186
    .line 187
    :goto_a
    or-int v5, v5, v16

    .line 188
    .line 189
    :cond_f
    const/high16 v16, 0xc00000

    .line 190
    .line 191
    and-int v16, v0, v16

    .line 192
    .line 193
    if-nez v16, :cond_11

    .line 194
    .line 195
    invoke-virtual {v1, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v16

    .line 199
    if-eqz v16, :cond_10

    .line 200
    .line 201
    const/high16 v16, 0x800000

    .line 202
    .line 203
    goto :goto_b

    .line 204
    :cond_10
    const/high16 v16, 0x400000

    .line 205
    .line 206
    :goto_b
    or-int v5, v5, v16

    .line 207
    .line 208
    :cond_11
    const v16, 0x492493

    .line 209
    .line 210
    .line 211
    and-int v0, v5, v16

    .line 212
    .line 213
    const v2, 0x492492

    .line 214
    .line 215
    .line 216
    if-ne v0, v2, :cond_13

    .line 217
    .line 218
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-nez v0, :cond_12

    .line 223
    .line 224
    goto :goto_c

    .line 225
    :cond_12
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 226
    .line 227
    .line 228
    move v9, v8

    .line 229
    move-wide v5, v11

    .line 230
    move-wide v7, v13

    .line 231
    goto/16 :goto_14

    .line 232
    .line 233
    :cond_13
    :goto_c
    invoke-virtual {v1}, Lz0/q;->z0()V

    .line 234
    .line 235
    .line 236
    and-int/lit8 v0, p12, 0x1

    .line 237
    .line 238
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 239
    .line 240
    const v16, -0xe001

    .line 241
    .line 242
    .line 243
    if-eqz v0, :cond_17

    .line 244
    .line 245
    invoke-virtual {v1}, Lz0/q;->g0()Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-eqz v0, :cond_14

    .line 250
    .line 251
    goto :goto_e

    .line 252
    :cond_14
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 253
    .line 254
    .line 255
    and-int/lit8 v0, p13, 0x8

    .line 256
    .line 257
    if-eqz v0, :cond_15

    .line 258
    .line 259
    and-int/lit16 v5, v5, -0x1c01

    .line 260
    .line 261
    :cond_15
    and-int/lit8 v0, p13, 0x10

    .line 262
    .line 263
    if-eqz v0, :cond_16

    .line 264
    .line 265
    and-int v5, v5, v16

    .line 266
    .line 267
    :cond_16
    :goto_d
    move-object v3, v4

    .line 268
    move v0, v8

    .line 269
    move-wide/from16 v22, v11

    .line 270
    .line 271
    move v11, v5

    .line 272
    goto :goto_f

    .line 273
    :cond_17
    :goto_e
    if-eqz v3, :cond_18

    .line 274
    .line 275
    move-object v4, v2

    .line 276
    :cond_18
    and-int/lit8 v0, p13, 0x8

    .line 277
    .line 278
    if-eqz v0, :cond_19

    .line 279
    .line 280
    and-int/lit16 v5, v5, -0x1c01

    .line 281
    .line 282
    move-wide v11, v9

    .line 283
    :cond_19
    and-int/lit8 v0, p13, 0x10

    .line 284
    .line 285
    if-eqz v0, :cond_1a

    .line 286
    .line 287
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 288
    .line 289
    invoke-virtual {v1, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    check-cast v0, Landroid/content/Context;

    .line 294
    .line 295
    const v3, 0x7f060031

    .line 296
    .line 297
    .line 298
    invoke-virtual {v0, v3}, Landroid/content/Context;->getColor(I)I

    .line 299
    .line 300
    .line 301
    move-result v0

    .line 302
    invoke-static {v0}, LF3/m;->c(I)J

    .line 303
    .line 304
    .line 305
    move-result-wide v13

    .line 306
    and-int v0, v5, v16

    .line 307
    .line 308
    move v5, v0

    .line 309
    :cond_1a
    if-eqz v6, :cond_16

    .line 310
    .line 311
    const/4 v0, 0x3

    .line 312
    move v8, v0

    .line 313
    goto :goto_d

    .line 314
    :goto_f
    invoke-virtual {v1}, Lz0/q;->Z()V

    .line 315
    .line 316
    .line 317
    const v4, 0x4276c32e

    .line 318
    .line 319
    .line 320
    invoke-virtual {v1, v4}, Lz0/q;->P(I)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 328
    .line 329
    if-ne v4, v12, :cond_1b

    .line 330
    .line 331
    new-instance v4, Lz0/A0;

    .line 332
    .line 333
    invoke-direct {v4, v0}, Lz0/A0;-><init>(I)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v1, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    :cond_1b
    check-cast v4, Lz0/r0;

    .line 340
    .line 341
    const/4 v5, 0x0

    .line 342
    invoke-virtual {v1, v5}, Lz0/q;->Y(Z)V

    .line 343
    .line 344
    .line 345
    move v6, v5

    .line 346
    const/4 v5, 0x0

    .line 347
    move v8, v6

    .line 348
    const/4 v6, 0x0

    .line 349
    move-object/from16 v16, v4

    .line 350
    .line 351
    const/4 v4, 0x0

    .line 352
    move/from16 v17, v8

    .line 353
    .line 354
    const/16 v8, 0xf

    .line 355
    .line 356
    move-object/from16 v10, v16

    .line 357
    .line 358
    move/from16 v9, v17

    .line 359
    .line 360
    invoke-static/range {v3 .. v8}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    move-object/from16 v27, v3

    .line 365
    .line 366
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 367
    .line 368
    invoke-static {v3, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 369
    .line 370
    .line 371
    move-result-object v3

    .line 372
    iget-wide v5, v1, Lz0/q;->T:J

    .line 373
    .line 374
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 375
    .line 376
    .line 377
    move-result v5

    .line 378
    invoke-virtual {v1}, Lz0/q;->T()Lz0/J0;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    invoke-static {v4, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 383
    .line 384
    .line 385
    move-result-object v4

    .line 386
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 387
    .line 388
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 389
    .line 390
    .line 391
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 392
    .line 393
    invoke-virtual {v1}, Lz0/q;->G()V

    .line 394
    .line 395
    .line 396
    iget-boolean v8, v1, Lz0/q;->S:Z

    .line 397
    .line 398
    if-eqz v8, :cond_1c

    .line 399
    .line 400
    invoke-virtual {v1, v7}, Lz0/q;->H(Loi/a;)V

    .line 401
    .line 402
    .line 403
    goto :goto_10

    .line 404
    :cond_1c
    invoke-virtual {v1}, Lz0/q;->r()V

    .line 405
    .line 406
    .line 407
    :goto_10
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 408
    .line 409
    invoke-static {v3, v7, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 410
    .line 411
    .line 412
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 413
    .line 414
    invoke-static {v6, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 415
    .line 416
    .line 417
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 418
    .line 419
    .line 420
    move-result-object v3

    .line 421
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 422
    .line 423
    invoke-static {v1, v3, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 424
    .line 425
    .line 426
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 427
    .line 428
    invoke-static {v1, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 429
    .line 430
    .line 431
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 432
    .line 433
    invoke-static {v4, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 434
    .line 435
    .line 436
    sget-object v3, LS/q;->a:LS/q;

    .line 437
    .line 438
    const v4, 0x3f159e02

    .line 439
    .line 440
    .line 441
    invoke-virtual {v1, v4}, Lz0/q;->P(I)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v4

    .line 448
    if-ne v4, v12, :cond_1d

    .line 449
    .line 450
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 451
    .line 452
    invoke-static {v4}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 453
    .line 454
    .line 455
    move-result-object v4

    .line 456
    invoke-virtual {v1, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    :cond_1d
    check-cast v4, Lz0/t0;

    .line 460
    .line 461
    invoke-virtual {v1, v9}, Lz0/q;->Y(Z)V

    .line 462
    .line 463
    .line 464
    move-wide v5, v13

    .line 465
    invoke-interface {v10}, Lz0/r0;->p()I

    .line 466
    .line 467
    .line 468
    move-result v13

    .line 469
    const v7, 0x3f15bc0d

    .line 470
    .line 471
    .line 472
    invoke-virtual {v1, v7}, Lz0/q;->P(I)V

    .line 473
    .line 474
    .line 475
    const/high16 v7, 0x70000

    .line 476
    .line 477
    and-int/2addr v7, v11

    .line 478
    const/4 v8, 0x1

    .line 479
    const/high16 v14, 0x20000

    .line 480
    .line 481
    if-ne v7, v14, :cond_1e

    .line 482
    .line 483
    move v7, v8

    .line 484
    goto :goto_11

    .line 485
    :cond_1e
    move v7, v9

    .line 486
    :goto_11
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v14

    .line 490
    if-nez v7, :cond_1f

    .line 491
    .line 492
    if-ne v14, v12, :cond_20

    .line 493
    .line 494
    :cond_1f
    new-instance v14, LSb/U0;

    .line 495
    .line 496
    invoke-direct {v14, v0, v4, v10}, LSb/U0;-><init>(ILz0/t0;Lz0/r0;)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {v1, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 500
    .line 501
    .line 502
    :cond_20
    move-object/from16 v16, v14

    .line 503
    .line 504
    check-cast v16, Loi/l;

    .line 505
    .line 506
    invoke-virtual {v1, v9}, Lz0/q;->Y(Z)V

    .line 507
    .line 508
    .line 509
    shr-int/lit8 v7, v11, 0x3

    .line 510
    .line 511
    and-int/lit8 v10, v7, 0xe

    .line 512
    .line 513
    and-int/lit16 v12, v11, 0x380

    .line 514
    .line 515
    or-int v19, v10, v12

    .line 516
    .line 517
    const/high16 v10, 0xe000000

    .line 518
    .line 519
    const/4 v12, 0x6

    .line 520
    shl-int/2addr v11, v12

    .line 521
    and-int/2addr v10, v11

    .line 522
    or-int/lit16 v10, v10, 0x180

    .line 523
    .line 524
    const/4 v14, 0x0

    .line 525
    const/4 v15, 0x0

    .line 526
    move-object/from16 v18, v1

    .line 527
    .line 528
    const/4 v1, 0x0

    .line 529
    move-wide/from16 v20, v5

    .line 530
    .line 531
    move-object v6, v4

    .line 532
    const-wide/16 v4, 0x0

    .line 533
    .line 534
    move-object v11, v6

    .line 535
    move/from16 v17, v7

    .line 536
    .line 537
    const-wide/16 v6, 0x0

    .line 538
    .line 539
    move/from16 v24, v8

    .line 540
    .line 541
    const/4 v8, 0x0

    .line 542
    move/from16 v25, v9

    .line 543
    .line 544
    move-wide/from16 v28, v20

    .line 545
    .line 546
    move/from16 v20, v10

    .line 547
    .line 548
    const-wide/16 v9, 0x0

    .line 549
    .line 550
    move-object/from16 v21, v11

    .line 551
    .line 552
    const/4 v11, 0x2

    .line 553
    move/from16 v26, v12

    .line 554
    .line 555
    const/4 v12, 0x0

    .line 556
    move-object/from16 v30, v21

    .line 557
    .line 558
    const v21, 0x1affa

    .line 559
    .line 560
    .line 561
    move-object/from16 v31, v2

    .line 562
    .line 563
    move-object/from16 v34, v3

    .line 564
    .line 565
    move/from16 v36, v17

    .line 566
    .line 567
    move-wide/from16 v32, v28

    .line 568
    .line 569
    move-wide/from16 v2, p2

    .line 570
    .line 571
    move-object/from16 v17, p9

    .line 572
    .line 573
    move/from16 v28, v0

    .line 574
    .line 575
    move-object/from16 v0, p1

    .line 576
    .line 577
    invoke-static/range {v0 .. v21}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 578
    .line 579
    .line 580
    move-object/from16 v0, v18

    .line 581
    .line 582
    const v1, 0x3f15df62

    .line 583
    .line 584
    .line 585
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 586
    .line 587
    .line 588
    invoke-interface/range {v30 .. v30}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 589
    .line 590
    .line 591
    move-result-object v1

    .line 592
    check-cast v1, Ljava/lang/Boolean;

    .line 593
    .line 594
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 595
    .line 596
    .line 597
    move-result v1

    .line 598
    if-eqz v1, :cond_21

    .line 599
    .line 600
    const v1, 0x7f1406f7

    .line 601
    .line 602
    .line 603
    invoke-static {v0, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v1

    .line 607
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 608
    .line 609
    invoke-virtual {v1, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v2

    .line 613
    const-string v1, "toUpperCase(...)"

    .line 614
    .line 615
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 616
    .line 617
    .line 618
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 619
    .line 620
    invoke-virtual {v0, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v1

    .line 624
    check-cast v1, Lbc/g;

    .line 625
    .line 626
    iget-object v1, v1, Lbc/g;->x:Lg8/a;

    .line 627
    .line 628
    invoke-virtual {v1, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 629
    .line 630
    .line 631
    move-result-object v1

    .line 632
    new-instance v3, Lkotlin/Pair;

    .line 633
    .line 634
    const/4 v4, 0x0

    .line 635
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 636
    .line 637
    .line 638
    move-result-object v5

    .line 639
    sget-wide v6, LV0/y;->h:J

    .line 640
    .line 641
    new-instance v8, LV0/y;

    .line 642
    .line 643
    invoke-direct {v8, v6, v7}, LV0/y;-><init>(J)V

    .line 644
    .line 645
    .line 646
    invoke-direct {v3, v5, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 647
    .line 648
    .line 649
    new-instance v5, Lkotlin/Pair;

    .line 650
    .line 651
    const/high16 v6, 0x3f000000    # 0.5f

    .line 652
    .line 653
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 654
    .line 655
    .line 656
    move-result-object v7

    .line 657
    new-instance v8, LV0/y;

    .line 658
    .line 659
    move-wide/from16 v9, v32

    .line 660
    .line 661
    invoke-direct {v8, v9, v10}, LV0/y;-><init>(J)V

    .line 662
    .line 663
    .line 664
    invoke-direct {v5, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 665
    .line 666
    .line 667
    new-instance v7, Lkotlin/Pair;

    .line 668
    .line 669
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 670
    .line 671
    .line 672
    move-result-object v6

    .line 673
    new-instance v8, LV0/y;

    .line 674
    .line 675
    invoke-direct {v8, v9, v10}, LV0/y;-><init>(J)V

    .line 676
    .line 677
    .line 678
    invoke-direct {v7, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 679
    .line 680
    .line 681
    new-instance v6, Lkotlin/Pair;

    .line 682
    .line 683
    const/high16 v8, 0x3f800000    # 1.0f

    .line 684
    .line 685
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 686
    .line 687
    .line 688
    move-result-object v8

    .line 689
    new-instance v11, LV0/y;

    .line 690
    .line 691
    invoke-direct {v11, v9, v10}, LV0/y;-><init>(J)V

    .line 692
    .line 693
    .line 694
    invoke-direct {v6, v8, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 695
    .line 696
    .line 697
    filled-new-array {v3, v5, v7, v6}, [Lkotlin/Pair;

    .line 698
    .line 699
    .line 700
    move-result-object v3

    .line 701
    invoke-static {v3}, LV0/v$a;->b([Lkotlin/Pair;)LV0/S;

    .line 702
    .line 703
    .line 704
    move-result-object v3

    .line 705
    const/4 v5, 0x0

    .line 706
    move-object/from16 v6, v31

    .line 707
    .line 708
    const/4 v7, 0x6

    .line 709
    invoke-static {v6, v3, v5, v7}, LK/w;->a(LO0/i;LV0/S;La0/g;I)LO0/i;

    .line 710
    .line 711
    .line 712
    move-result-object v11

    .line 713
    sget v3, LSb/T0;->b:F

    .line 714
    .line 715
    invoke-static {v3, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->h(FLz0/n;)F

    .line 716
    .line 717
    .line 718
    move-result v12

    .line 719
    const/4 v14, 0x0

    .line 720
    const/4 v15, 0x0

    .line 721
    const/4 v13, 0x0

    .line 722
    const/16 v16, 0xe

    .line 723
    .line 724
    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 725
    .line 726
    .line 727
    move-result-object v3

    .line 728
    sget v5, LSb/T0;->a:F

    .line 729
    .line 730
    invoke-static {v5, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->h(FLz0/n;)F

    .line 731
    .line 732
    .line 733
    move-result v5

    .line 734
    const/4 v6, 0x1

    .line 735
    invoke-static {v3, v4, v5, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 736
    .line 737
    .line 738
    move-result-object v3

    .line 739
    sget-object v4, LO0/c$a;->i:LO0/e;

    .line 740
    .line 741
    move-object/from16 v5, v34

    .line 742
    .line 743
    invoke-virtual {v5, v3, v4}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 744
    .line 745
    .line 746
    move-result-object v3

    .line 747
    move/from16 v4, v36

    .line 748
    .line 749
    and-int/lit16 v4, v4, 0x380

    .line 750
    .line 751
    const/16 v20, 0x0

    .line 752
    .line 753
    const/16 v21, 0x0

    .line 754
    .line 755
    move/from16 v35, v6

    .line 756
    .line 757
    const-wide/16 v6, 0x0

    .line 758
    .line 759
    const/4 v8, 0x0

    .line 760
    move-wide/from16 v32, v9

    .line 761
    .line 762
    const/4 v9, 0x0

    .line 763
    const/4 v10, 0x0

    .line 764
    const-wide/16 v11, 0x0

    .line 765
    .line 766
    const/4 v13, 0x0

    .line 767
    const/4 v14, 0x0

    .line 768
    const-wide/16 v15, 0x0

    .line 769
    .line 770
    const/16 v17, 0x0

    .line 771
    .line 772
    const/16 v18, 0x0

    .line 773
    .line 774
    const/16 v19, 0x0

    .line 775
    .line 776
    const/16 v25, 0x0

    .line 777
    .line 778
    const v26, 0x1fff8

    .line 779
    .line 780
    .line 781
    move/from16 v24, v4

    .line 782
    .line 783
    move-wide/from16 v4, v22

    .line 784
    .line 785
    move-object/from16 v23, v0

    .line 786
    .line 787
    move-object/from16 v22, v1

    .line 788
    .line 789
    move/from16 v0, v35

    .line 790
    .line 791
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 792
    .line 793
    .line 794
    move-object/from16 v1, v23

    .line 795
    .line 796
    :goto_12
    const/4 v6, 0x0

    .line 797
    goto :goto_13

    .line 798
    :cond_21
    move-object v1, v0

    .line 799
    move-wide/from16 v4, v22

    .line 800
    .line 801
    const/4 v0, 0x1

    .line 802
    goto :goto_12

    .line 803
    :goto_13
    invoke-virtual {v1, v6}, Lz0/q;->Y(Z)V

    .line 804
    .line 805
    .line 806
    invoke-virtual {v1, v0}, Lz0/q;->Y(Z)V

    .line 807
    .line 808
    .line 809
    move-wide v5, v4

    .line 810
    move-object/from16 v4, v27

    .line 811
    .line 812
    move/from16 v9, v28

    .line 813
    .line 814
    move-wide/from16 v7, v32

    .line 815
    .line 816
    :goto_14
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    .line 817
    .line 818
    .line 819
    move-result-object v14

    .line 820
    if-eqz v14, :cond_22

    .line 821
    .line 822
    new-instance v0, LSb/V0;

    .line 823
    .line 824
    move-object/from16 v2, p1

    .line 825
    .line 826
    move-object/from16 v10, p9

    .line 827
    .line 828
    move-object/from16 v11, p10

    .line 829
    .line 830
    move/from16 v12, p12

    .line 831
    .line 832
    move/from16 v13, p13

    .line 833
    .line 834
    move-object v1, v4

    .line 835
    move-wide/from16 v3, p2

    .line 836
    .line 837
    invoke-direct/range {v0 .. v13}, LSb/V0;-><init>(LO0/i;Lz1/c;JJJILz1/X;Loi/a;II)V

    .line 838
    .line 839
    .line 840
    iput-object v0, v14, Lz0/S0;->d:Loi/p;

    .line 841
    .line 842
    :cond_22
    return-void
.end method
