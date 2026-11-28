.class public final LSb/e4;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;LSb/g4;Loi/a;Lz0/n;II)V
    .locals 48
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Ljava/lang/String;",
            "LSb/g4;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p3

    .line 6
    .line 7
    const-string v3, "onButtonClick"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v3, 0x59d76940

    .line 13
    .line 14
    .line 15
    move-object/from16 v4, p4

    .line 16
    .line 17
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v11

    .line 21
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/4 v14, 0x2

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    const/4 v3, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v3, v14

    .line 31
    :goto_0
    or-int v3, p5, v3

    .line 32
    .line 33
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    const/16 v4, 0x20

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v4, 0x10

    .line 43
    .line 44
    :goto_1
    or-int/2addr v3, v4

    .line 45
    and-int/lit8 v4, p6, 0x4

    .line 46
    .line 47
    if-nez v4, :cond_2

    .line 48
    .line 49
    move-object/from16 v4, p2

    .line 50
    .line 51
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_3

    .line 56
    .line 57
    const/16 v5, 0x100

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    move-object/from16 v4, p2

    .line 61
    .line 62
    :cond_3
    const/16 v5, 0x80

    .line 63
    .line 64
    :goto_2
    or-int/2addr v3, v5

    .line 65
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    const/16 v6, 0x800

    .line 70
    .line 71
    if-eqz v5, :cond_4

    .line 72
    .line 73
    move v5, v6

    .line 74
    goto :goto_3

    .line 75
    :cond_4
    const/16 v5, 0x400

    .line 76
    .line 77
    :goto_3
    or-int/2addr v3, v5

    .line 78
    and-int/lit16 v5, v3, 0x493

    .line 79
    .line 80
    const/16 v7, 0x492

    .line 81
    .line 82
    if-ne v5, v7, :cond_6

    .line 83
    .line 84
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-nez v5, :cond_5

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_5
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 92
    .line 93
    .line 94
    move-object v3, v4

    .line 95
    goto/16 :goto_12

    .line 96
    .line 97
    :cond_6
    :goto_4
    invoke-virtual {v11}, Lz0/q;->z0()V

    .line 98
    .line 99
    .line 100
    and-int/lit8 v5, p5, 0x1

    .line 101
    .line 102
    const/4 v7, 0x0

    .line 103
    if-eqz v5, :cond_9

    .line 104
    .line 105
    invoke-virtual {v11}, Lz0/q;->g0()Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-eqz v5, :cond_7

    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_7
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 113
    .line 114
    .line 115
    and-int/lit8 v5, p6, 0x4

    .line 116
    .line 117
    if-eqz v5, :cond_8

    .line 118
    .line 119
    and-int/lit16 v3, v3, -0x381

    .line 120
    .line 121
    :cond_8
    move-object/from16 v47, v4

    .line 122
    .line 123
    move v4, v3

    .line 124
    move-object/from16 v3, v47

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_9
    :goto_5
    and-int/lit8 v5, p6, 0x4

    .line 128
    .line 129
    if-eqz v5, :cond_8

    .line 130
    .line 131
    const v4, 0x6d57cf76

    .line 132
    .line 133
    .line 134
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 135
    .line 136
    .line 137
    new-instance v16, LSb/g4;

    .line 138
    .line 139
    sget-wide v17, LV0/y;->e:J

    .line 140
    .line 141
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 142
    .line 143
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    check-cast v5, Lbc/a;

    .line 148
    .line 149
    iget-wide v8, v5, Lbc/a;->J:J

    .line 150
    .line 151
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    check-cast v4, Lbc/a;

    .line 156
    .line 157
    iget-wide v4, v4, Lbc/a;->Z:J

    .line 158
    .line 159
    move-wide/from16 v21, v4

    .line 160
    .line 161
    move-wide/from16 v19, v8

    .line 162
    .line 163
    invoke-direct/range {v16 .. v22}, LSb/g4;-><init>(JJJ)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 167
    .line 168
    .line 169
    and-int/lit16 v3, v3, -0x381

    .line 170
    .line 171
    move v4, v3

    .line 172
    move-object/from16 v3, v16

    .line 173
    .line 174
    :goto_6
    invoke-virtual {v11}, Lz0/q;->Z()V

    .line 175
    .line 176
    .line 177
    sget v5, LSb/f4;->b:F

    .line 178
    .line 179
    const/4 v8, 0x0

    .line 180
    invoke-static {v1, v5, v8, v14}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    const/4 v9, 0x0

    .line 185
    const/4 v10, 0x3

    .line 186
    invoke-static {v5, v9, v10}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    sget-object v12, LRb/n;->f:Lz0/E1;

    .line 191
    .line 192
    invoke-virtual {v11, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v12

    .line 196
    check-cast v12, Lbc/f;

    .line 197
    .line 198
    iget-object v12, v12, Lbc/f;->k:La0/g;

    .line 199
    .line 200
    invoke-static {v5, v12}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    iget-wide v12, v3, LSb/g4;->b:J

    .line 205
    .line 206
    sget-object v8, LV0/a0;->a:LV0/a0$a;

    .line 207
    .line 208
    invoke-static {v5, v12, v13, v8}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 209
    .line 210
    .line 211
    move-result-object v16

    .line 212
    const v5, 0x1c5d8214

    .line 213
    .line 214
    .line 215
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 216
    .line 217
    .line 218
    and-int/lit16 v5, v4, 0x1c00

    .line 219
    .line 220
    if-ne v5, v6, :cond_a

    .line 221
    .line 222
    const/4 v5, 0x1

    .line 223
    goto :goto_7

    .line 224
    :cond_a
    move v5, v7

    .line 225
    :goto_7
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 230
    .line 231
    if-nez v5, :cond_b

    .line 232
    .line 233
    if-ne v6, v12, :cond_c

    .line 234
    .line 235
    :cond_b
    new-instance v6, LO4/B;

    .line 236
    .line 237
    const/4 v5, 0x1

    .line 238
    invoke-direct {v6, v0, v5}, LO4/B;-><init>(Ljava/lang/Object;I)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v11, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    :cond_c
    move-object/from16 v20, v6

    .line 245
    .line 246
    check-cast v20, Loi/a;

    .line 247
    .line 248
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 249
    .line 250
    .line 251
    const/16 v18, 0x0

    .line 252
    .line 253
    const/16 v19, 0x0

    .line 254
    .line 255
    const/16 v17, 0x0

    .line 256
    .line 257
    const/16 v21, 0xf

    .line 258
    .line 259
    invoke-static/range {v16 .. v21}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 260
    .line 261
    .line 262
    move-result-object v5

    .line 263
    sget-object v6, LO0/c$a;->d:LO0/e;

    .line 264
    .line 265
    invoke-static {v6, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 266
    .line 267
    .line 268
    move-result-object v6

    .line 269
    iget-wide v7, v11, Lz0/q;->T:J

    .line 270
    .line 271
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 272
    .line 273
    .line 274
    move-result v7

    .line 275
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    invoke-static {v5, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 280
    .line 281
    .line 282
    move-result-object v5

    .line 283
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 284
    .line 285
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 286
    .line 287
    .line 288
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 289
    .line 290
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 291
    .line 292
    .line 293
    iget-boolean v9, v11, Lz0/q;->S:Z

    .line 294
    .line 295
    if-eqz v9, :cond_d

    .line 296
    .line 297
    invoke-virtual {v11, v14}, Lz0/q;->H(Loi/a;)V

    .line 298
    .line 299
    .line 300
    goto :goto_8

    .line 301
    :cond_d
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 302
    .line 303
    .line 304
    :goto_8
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 305
    .line 306
    invoke-static {v6, v9, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 307
    .line 308
    .line 309
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 310
    .line 311
    invoke-static {v8, v6, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 312
    .line 313
    .line 314
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 315
    .line 316
    .line 317
    move-result-object v7

    .line 318
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 319
    .line 320
    invoke-static {v11, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 321
    .line 322
    .line 323
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 324
    .line 325
    invoke-static {v11, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 326
    .line 327
    .line 328
    move-object/from16 v18, v12

    .line 329
    .line 330
    sget-object v12, Lo1/g$a;->d:Lo1/g$a$d;

    .line 331
    .line 332
    invoke-static {v5, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 333
    .line 334
    .line 335
    sget-object v5, LS/e;->a:LS/e$k;

    .line 336
    .line 337
    sget-object v10, LO0/c$a;->k:LO0/e$b;

    .line 338
    .line 339
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 340
    .line 341
    const/16 v15, 0x36

    .line 342
    .line 343
    invoke-static {v5, v10, v11, v15}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 344
    .line 345
    .line 346
    move-result-object v5

    .line 347
    iget-wide v0, v11, Lz0/q;->T:J

    .line 348
    .line 349
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 350
    .line 351
    .line 352
    move-result v0

    .line 353
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    invoke-static {v13, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 358
    .line 359
    .line 360
    move-result-object v10

    .line 361
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 362
    .line 363
    .line 364
    iget-boolean v15, v11, Lz0/q;->S:Z

    .line 365
    .line 366
    if-eqz v15, :cond_e

    .line 367
    .line 368
    invoke-virtual {v11, v14}, Lz0/q;->H(Loi/a;)V

    .line 369
    .line 370
    .line 371
    goto :goto_9

    .line 372
    :cond_e
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 373
    .line 374
    .line 375
    :goto_9
    invoke-static {v5, v9, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 376
    .line 377
    .line 378
    invoke-static {v1, v6, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 379
    .line 380
    .line 381
    invoke-static {v0, v11, v8, v11, v7}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 382
    .line 383
    .line 384
    invoke-static {v10, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 385
    .line 386
    .line 387
    sget v0, LSb/f4;->e:F

    .line 388
    .line 389
    invoke-static {v13, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    invoke-static {v0, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 394
    .line 395
    .line 396
    sget v0, LSb/f4;->f:F

    .line 397
    .line 398
    invoke-static {v13, v0}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    const v1, 0x7f08034a

    .line 403
    .line 404
    .line 405
    const/4 v15, 0x6

    .line 406
    invoke-static {v1, v11, v15}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    new-instance v10, LV0/r;

    .line 411
    .line 412
    move-object/from16 v22, v6

    .line 413
    .line 414
    iget-wide v5, v3, LSb/g4;->a:J

    .line 415
    .line 416
    const/4 v15, 0x5

    .line 417
    invoke-direct {v10, v5, v6, v15}, LV0/r;-><init>(JI)V

    .line 418
    .line 419
    .line 420
    move-object/from16 v24, v8

    .line 421
    .line 422
    const/4 v8, 0x0

    .line 423
    move-object/from16 v25, v9

    .line 424
    .line 425
    const/4 v9, 0x0

    .line 426
    move-wide/from16 v26, v5

    .line 427
    .line 428
    const/4 v5, 0x0

    .line 429
    move-object v6, v7

    .line 430
    const/4 v7, 0x0

    .line 431
    move-object/from16 v28, v12

    .line 432
    .line 433
    const/16 v12, 0x1b8

    .line 434
    .line 435
    move-object/from16 v29, v13

    .line 436
    .line 437
    const/16 v13, 0x38

    .line 438
    .line 439
    move v15, v4

    .line 440
    move-object v4, v1

    .line 441
    move v1, v15

    .line 442
    move-object/from16 v34, v6

    .line 443
    .line 444
    move-object/from16 v30, v18

    .line 445
    .line 446
    move-object/from16 v32, v22

    .line 447
    .line 448
    move-object/from16 v33, v24

    .line 449
    .line 450
    move-object/from16 v31, v25

    .line 451
    .line 452
    move-wide/from16 v36, v26

    .line 453
    .line 454
    move-object/from16 v35, v28

    .line 455
    .line 456
    move-object/from16 v15, v29

    .line 457
    .line 458
    move-object v6, v0

    .line 459
    const/4 v0, 0x1

    .line 460
    invoke-static/range {v4 .. v13}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 461
    .line 462
    .line 463
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 464
    .line 465
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v4

    .line 469
    check-cast v4, Lbc/l;

    .line 470
    .line 471
    iget v4, v4, Lbc/l;->g:F

    .line 472
    .line 473
    invoke-static {v15, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 474
    .line 475
    .line 476
    move-result-object v4

    .line 477
    invoke-static {v4, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 478
    .line 479
    .line 480
    const/high16 v4, 0x3f800000    # 1.0f

    .line 481
    .line 482
    float-to-double v5, v4

    .line 483
    const-wide/16 v7, 0x0

    .line 484
    .line 485
    cmpl-double v5, v5, v7

    .line 486
    .line 487
    if-lez v5, :cond_f

    .line 488
    .line 489
    goto :goto_a

    .line 490
    :cond_f
    const-string v5, "invalid weight; must be greater than zero"

    .line 491
    .line 492
    invoke-static {v5}, LT/a;->a(Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    :goto_a
    new-instance v5, LS/x0;

    .line 496
    .line 497
    invoke-direct {v5, v4, v0}, LS/x0;-><init>(FZ)V

    .line 498
    .line 499
    .line 500
    sget v4, LSb/f4;->k:F

    .line 501
    .line 502
    const/4 v6, 0x0

    .line 503
    invoke-static {v5, v6, v4, v0}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 504
    .line 505
    .line 506
    move-result-object v4

    .line 507
    sget-object v5, LS/e;->e:LS/e$c;

    .line 508
    .line 509
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 510
    .line 511
    const/4 v7, 0x6

    .line 512
    invoke-static {v5, v6, v11, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 513
    .line 514
    .line 515
    move-result-object v5

    .line 516
    iget-wide v6, v11, Lz0/q;->T:J

    .line 517
    .line 518
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 519
    .line 520
    .line 521
    move-result v6

    .line 522
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 523
    .line 524
    .line 525
    move-result-object v7

    .line 526
    invoke-static {v4, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 527
    .line 528
    .line 529
    move-result-object v4

    .line 530
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 531
    .line 532
    .line 533
    iget-boolean v8, v11, Lz0/q;->S:Z

    .line 534
    .line 535
    if-eqz v8, :cond_10

    .line 536
    .line 537
    invoke-virtual {v11, v14}, Lz0/q;->H(Loi/a;)V

    .line 538
    .line 539
    .line 540
    :goto_b
    move-object/from16 v8, v31

    .line 541
    .line 542
    goto :goto_c

    .line 543
    :cond_10
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 544
    .line 545
    .line 546
    goto :goto_b

    .line 547
    :goto_c
    invoke-static {v5, v8, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 548
    .line 549
    .line 550
    move-object/from16 v5, v32

    .line 551
    .line 552
    invoke-static {v7, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 553
    .line 554
    .line 555
    move-object/from16 v7, v33

    .line 556
    .line 557
    move-object/from16 v9, v34

    .line 558
    .line 559
    invoke-static {v6, v11, v7, v11, v9}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 560
    .line 561
    .line 562
    move-object/from16 v6, v35

    .line 563
    .line 564
    invoke-static {v4, v6, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 565
    .line 566
    .line 567
    const v4, 0x7f07063b

    .line 568
    .line 569
    .line 570
    invoke-static {v11, v4}, LE1/M;->f(Lz0/n;I)F

    .line 571
    .line 572
    .line 573
    move-result v4

    .line 574
    invoke-static {v15, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 575
    .line 576
    .line 577
    move-result-object v4

    .line 578
    const v10, -0x7a869874

    .line 579
    .line 580
    .line 581
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v10

    .line 588
    move-object/from16 v12, v30

    .line 589
    .line 590
    if-ne v10, v12, :cond_11

    .line 591
    .line 592
    new-instance v10, LI/V0;

    .line 593
    .line 594
    const/4 v13, 0x2

    .line 595
    invoke-direct {v10, v13}, LI/V0;-><init>(I)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {v11, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 599
    .line 600
    .line 601
    :cond_11
    check-cast v10, Loi/l;

    .line 602
    .line 603
    const/4 v13, 0x0

    .line 604
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 605
    .line 606
    .line 607
    invoke-static {v4, v10}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 608
    .line 609
    .line 610
    move-result-object v4

    .line 611
    sget v10, LSb/f4;->i:F

    .line 612
    .line 613
    const/4 v0, 0x0

    .line 614
    const/4 v13, 0x2

    .line 615
    invoke-static {v4, v10, v0, v13}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    const v4, 0x7f080350

    .line 620
    .line 621
    .line 622
    const/4 v10, 0x6

    .line 623
    invoke-static {v4, v11, v10}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 624
    .line 625
    .line 626
    move-result-object v4

    .line 627
    move/from16 v23, v10

    .line 628
    .line 629
    new-instance v10, LV0/r;

    .line 630
    .line 631
    move-object/from16 v22, v5

    .line 632
    .line 633
    move-object/from16 v16, v14

    .line 634
    .line 635
    move-object/from16 v29, v15

    .line 636
    .line 637
    move-wide/from16 v14, v36

    .line 638
    .line 639
    const/4 v5, 0x5

    .line 640
    invoke-direct {v10, v14, v15, v5}, LV0/r;-><init>(JI)V

    .line 641
    .line 642
    .line 643
    move-object/from16 v25, v8

    .line 644
    .line 645
    const/4 v8, 0x0

    .line 646
    move-object/from16 v34, v9

    .line 647
    .line 648
    const/4 v9, 0x0

    .line 649
    move/from16 v17, v5

    .line 650
    .line 651
    const/4 v5, 0x0

    .line 652
    move-object/from16 v33, v7

    .line 653
    .line 654
    const/4 v7, 0x0

    .line 655
    move-object/from16 v30, v12

    .line 656
    .line 657
    const/16 v12, 0x38

    .line 658
    .line 659
    move/from16 v18, v13

    .line 660
    .line 661
    const/16 v13, 0x38

    .line 662
    .line 663
    move-object/from16 v42, v6

    .line 664
    .line 665
    move-object/from16 v39, v22

    .line 666
    .line 667
    move-object/from16 v38, v25

    .line 668
    .line 669
    move-object/from16 v40, v33

    .line 670
    .line 671
    move-object/from16 v41, v34

    .line 672
    .line 673
    move-object v6, v0

    .line 674
    move-object/from16 v0, v30

    .line 675
    .line 676
    invoke-static/range {v4 .. v13}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 677
    .line 678
    .line 679
    const v4, -0x7a8660d3

    .line 680
    .line 681
    .line 682
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 683
    .line 684
    .line 685
    if-eqz v2, :cond_12

    .line 686
    .line 687
    sget v4, LSb/f4;->c:F

    .line 688
    .line 689
    move-object/from16 v5, v29

    .line 690
    .line 691
    invoke-static {v5, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 692
    .line 693
    .line 694
    move-result-object v4

    .line 695
    invoke-static {v4, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 696
    .line 697
    .line 698
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 699
    .line 700
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    move-result-object v4

    .line 704
    check-cast v4, Lbc/g;

    .line 705
    .line 706
    iget-object v4, v4, Lbc/g;->q:Lg8/a;

    .line 707
    .line 708
    invoke-virtual {v4, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 709
    .line 710
    .line 711
    move-result-object v22

    .line 712
    const-wide v6, 0x200000000L

    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    const-wide v8, 0x3ff3333333333333L    # 1.2

    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    double-to-float v4, v8

    .line 723
    invoke-static {v6, v7, v4}, LO1/q;->p(JF)J

    .line 724
    .line 725
    .line 726
    move-result-wide v6

    .line 727
    shr-int/lit8 v4, v1, 0x3

    .line 728
    .line 729
    and-int/lit8 v24, v4, 0xe

    .line 730
    .line 731
    const/16 v20, 0x0

    .line 732
    .line 733
    const/16 v4, 0x100

    .line 734
    .line 735
    const/16 v21, 0x0

    .line 736
    .line 737
    const/4 v8, 0x0

    .line 738
    move v9, v4

    .line 739
    move-object/from16 v29, v5

    .line 740
    .line 741
    iget-wide v4, v3, LSb/g4;->a:J

    .line 742
    .line 743
    move-wide/from16 v36, v14

    .line 744
    .line 745
    move-object/from16 v10, v16

    .line 746
    .line 747
    move-wide v15, v6

    .line 748
    const-wide/16 v6, 0x0

    .line 749
    .line 750
    move-object v12, v3

    .line 751
    move-object v3, v8

    .line 752
    move v13, v9

    .line 753
    const/4 v9, 0x0

    .line 754
    move-object v14, v10

    .line 755
    const/4 v10, 0x0

    .line 756
    move-object/from16 v19, v12

    .line 757
    .line 758
    move/from16 v25, v23

    .line 759
    .line 760
    move-object/from16 v23, v11

    .line 761
    .line 762
    const-wide/16 v11, 0x0

    .line 763
    .line 764
    move/from16 v26, v13

    .line 765
    .line 766
    const/4 v13, 0x0

    .line 767
    move-object/from16 v28, v14

    .line 768
    .line 769
    const/4 v14, 0x0

    .line 770
    move/from16 v30, v17

    .line 771
    .line 772
    const/16 v17, 0x0

    .line 773
    .line 774
    move/from16 v31, v18

    .line 775
    .line 776
    const/16 v18, 0x0

    .line 777
    .line 778
    move-object/from16 v32, v19

    .line 779
    .line 780
    const/16 v19, 0x0

    .line 781
    .line 782
    move/from16 v33, v25

    .line 783
    .line 784
    const/16 v25, 0x30

    .line 785
    .line 786
    move/from16 v34, v26

    .line 787
    .line 788
    const v26, 0x1f7fa

    .line 789
    .line 790
    .line 791
    move-object/from16 v30, v0

    .line 792
    .line 793
    move-object/from16 v44, v28

    .line 794
    .line 795
    move-object/from16 v0, v29

    .line 796
    .line 797
    move-object/from16 v43, v32

    .line 798
    .line 799
    move-wide/from16 v45, v36

    .line 800
    .line 801
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 802
    .line 803
    .line 804
    move-object/from16 v11, v23

    .line 805
    .line 806
    :goto_d
    const/4 v13, 0x0

    .line 807
    goto :goto_e

    .line 808
    :cond_12
    move-object/from16 v30, v0

    .line 809
    .line 810
    move-object/from16 v43, v3

    .line 811
    .line 812
    move-wide/from16 v45, v14

    .line 813
    .line 814
    move-object/from16 v44, v16

    .line 815
    .line 816
    move-object/from16 v0, v29

    .line 817
    .line 818
    goto :goto_d

    .line 819
    :goto_e
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 820
    .line 821
    .line 822
    const/4 v13, 0x1

    .line 823
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 824
    .line 825
    .line 826
    sget v2, LSb/f4;->d:F

    .line 827
    .line 828
    invoke-static {v0, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 829
    .line 830
    .line 831
    move-result-object v2

    .line 832
    invoke-static {v2, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 833
    .line 834
    .line 835
    const/4 v2, 0x0

    .line 836
    const/4 v3, 0x3

    .line 837
    invoke-static {v0, v2, v3}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 838
    .line 839
    .line 840
    move-result-object v2

    .line 841
    sget v3, LSb/f4;->g:F

    .line 842
    .line 843
    invoke-static {v2, v3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 844
    .line 845
    .line 846
    move-result-object v2

    .line 847
    const v4, 0x2177994e

    .line 848
    .line 849
    .line 850
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 851
    .line 852
    .line 853
    and-int/lit16 v4, v1, 0x380

    .line 854
    .line 855
    xor-int/lit16 v4, v4, 0x180

    .line 856
    .line 857
    const/16 v9, 0x100

    .line 858
    .line 859
    move-object/from16 v14, v43

    .line 860
    .line 861
    if-le v4, v9, :cond_13

    .line 862
    .line 863
    invoke-virtual {v11, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 864
    .line 865
    .line 866
    move-result v4

    .line 867
    if-nez v4, :cond_14

    .line 868
    .line 869
    :cond_13
    and-int/lit16 v1, v1, 0x180

    .line 870
    .line 871
    if-ne v1, v9, :cond_15

    .line 872
    .line 873
    :cond_14
    const/4 v7, 0x1

    .line 874
    goto :goto_f

    .line 875
    :cond_15
    const/4 v7, 0x0

    .line 876
    :goto_f
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 877
    .line 878
    .line 879
    move-result-object v1

    .line 880
    if-nez v7, :cond_16

    .line 881
    .line 882
    move-object/from16 v12, v30

    .line 883
    .line 884
    if-ne v1, v12, :cond_17

    .line 885
    .line 886
    :cond_16
    new-instance v1, LS/M0;

    .line 887
    .line 888
    const/4 v4, 0x2

    .line 889
    invoke-direct {v1, v14, v4}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 890
    .line 891
    .line 892
    invoke-virtual {v11, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 893
    .line 894
    .line 895
    :cond_17
    check-cast v1, Loi/l;

    .line 896
    .line 897
    const/4 v13, 0x0

    .line 898
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 899
    .line 900
    .line 901
    invoke-static {v2, v1}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 902
    .line 903
    .line 904
    move-result-object v1

    .line 905
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 906
    .line 907
    invoke-static {v2, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 908
    .line 909
    .line 910
    move-result-object v2

    .line 911
    iget-wide v4, v11, Lz0/q;->T:J

    .line 912
    .line 913
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 914
    .line 915
    .line 916
    move-result v4

    .line 917
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 918
    .line 919
    .line 920
    move-result-object v5

    .line 921
    invoke-static {v1, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 922
    .line 923
    .line 924
    move-result-object v1

    .line 925
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 926
    .line 927
    .line 928
    iget-boolean v6, v11, Lz0/q;->S:Z

    .line 929
    .line 930
    if-eqz v6, :cond_18

    .line 931
    .line 932
    move-object/from16 v10, v44

    .line 933
    .line 934
    invoke-virtual {v11, v10}, Lz0/q;->H(Loi/a;)V

    .line 935
    .line 936
    .line 937
    :goto_10
    move-object/from16 v8, v38

    .line 938
    .line 939
    goto :goto_11

    .line 940
    :cond_18
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 941
    .line 942
    .line 943
    goto :goto_10

    .line 944
    :goto_11
    invoke-static {v2, v8, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 945
    .line 946
    .line 947
    move-object/from16 v2, v39

    .line 948
    .line 949
    invoke-static {v5, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 950
    .line 951
    .line 952
    move-object/from16 v7, v40

    .line 953
    .line 954
    move-object/from16 v9, v41

    .line 955
    .line 956
    invoke-static {v4, v11, v7, v11, v9}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 957
    .line 958
    .line 959
    move-object/from16 v6, v42

    .line 960
    .line 961
    invoke-static {v1, v6, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 962
    .line 963
    .line 964
    sget v1, LSb/f4;->h:F

    .line 965
    .line 966
    sub-float/2addr v3, v1

    .line 967
    const/4 v13, 0x2

    .line 968
    int-to-float v2, v13

    .line 969
    div-float/2addr v3, v2

    .line 970
    invoke-static {v0, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 971
    .line 972
    .line 973
    move-result-object v1

    .line 974
    invoke-static {v1, v3, v3}, LS/D0;->b(LO0/i;FF)LO0/i;

    .line 975
    .line 976
    .line 977
    move-result-object v6

    .line 978
    sget-object v7, LO0/c$a;->e:LO0/e;

    .line 979
    .line 980
    const v1, 0x7f0804e0

    .line 981
    .line 982
    .line 983
    const/4 v10, 0x6

    .line 984
    invoke-static {v1, v11, v10}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 985
    .line 986
    .line 987
    move-result-object v4

    .line 988
    new-instance v10, LV0/r;

    .line 989
    .line 990
    move-wide/from16 v1, v45

    .line 991
    .line 992
    const/4 v5, 0x5

    .line 993
    invoke-direct {v10, v1, v2, v5}, LV0/r;-><init>(JI)V

    .line 994
    .line 995
    .line 996
    const/4 v8, 0x0

    .line 997
    const/4 v9, 0x0

    .line 998
    const/4 v5, 0x0

    .line 999
    const/16 v12, 0xdb8

    .line 1000
    .line 1001
    const/16 v13, 0x30

    .line 1002
    .line 1003
    invoke-static/range {v4 .. v13}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 1004
    .line 1005
    .line 1006
    const/4 v13, 0x1

    .line 1007
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 1008
    .line 1009
    .line 1010
    sget v1, LSb/f4;->j:F

    .line 1011
    .line 1012
    invoke-static {v0, v1}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v0

    .line 1016
    invoke-static {v0, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 1017
    .line 1018
    .line 1019
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 1020
    .line 1021
    .line 1022
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 1023
    .line 1024
    .line 1025
    move-object v3, v14

    .line 1026
    :goto_12
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v7

    .line 1030
    if-eqz v7, :cond_19

    .line 1031
    .line 1032
    new-instance v0, LSb/d4;

    .line 1033
    .line 1034
    move-object/from16 v1, p0

    .line 1035
    .line 1036
    move-object/from16 v2, p1

    .line 1037
    .line 1038
    move-object/from16 v4, p3

    .line 1039
    .line 1040
    move/from16 v5, p5

    .line 1041
    .line 1042
    move/from16 v6, p6

    .line 1043
    .line 1044
    invoke-direct/range {v0 .. v6}, LSb/d4;-><init>(LO0/i;Ljava/lang/String;LSb/g4;Loi/a;II)V

    .line 1045
    .line 1046
    .line 1047
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 1048
    .line 1049
    :cond_19
    return-void
.end method
