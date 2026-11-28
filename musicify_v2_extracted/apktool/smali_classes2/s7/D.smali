.class public final Ls7/D;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/List;ZLz0/n;I)V
    .locals 54
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ls7/z;",
            ">;Z",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const-string v4, "actionList"

    .line 9
    .line 10
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const v4, -0x168cc417

    .line 14
    .line 15
    .line 16
    move-object/from16 v5, p2

    .line 17
    .line 18
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v9

    .line 22
    invoke-virtual {v9, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    const/4 v4, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v4, 0x2

    .line 31
    :goto_0
    or-int/2addr v4, v2

    .line 32
    invoke-virtual {v9, v1}, Lz0/q;->c(Z)Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-eqz v6, :cond_1

    .line 37
    .line 38
    const/16 v6, 0x20

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/16 v6, 0x10

    .line 42
    .line 43
    :goto_1
    or-int/2addr v4, v6

    .line 44
    and-int/lit8 v6, v4, 0x13

    .line 45
    .line 46
    const/16 v8, 0x12

    .line 47
    .line 48
    if-ne v6, v8, :cond_3

    .line 49
    .line 50
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-nez v6, :cond_2

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_f

    .line 61
    .line 62
    :cond_3
    :goto_2
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-eqz v6, :cond_4

    .line 67
    .line 68
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    if-eqz v3, :cond_13

    .line 73
    .line 74
    new-instance v4, Ls7/A;

    .line 75
    .line 76
    invoke-direct {v4, v2, v0, v1}, Ls7/A;-><init>(ILjava/util/List;Z)V

    .line 77
    .line 78
    .line 79
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 80
    .line 81
    return-void

    .line 82
    :cond_4
    sget-object v6, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 83
    .line 84
    invoke-virtual {v9, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    check-cast v6, Landroid/content/Context;

    .line 89
    .line 90
    const v6, 0x3a56ac3c

    .line 91
    .line 92
    .line 93
    invoke-virtual {v9, v6}, Lz0/q;->P(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 101
    .line 102
    const/4 v10, 0x0

    .line 103
    if-ne v6, v8, :cond_5

    .line 104
    .line 105
    new-instance v6, Lz0/A0;

    .line 106
    .line 107
    invoke-direct {v6, v10}, Lz0/A0;-><init>(I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v9, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    :cond_5
    check-cast v6, Lz0/r0;

    .line 114
    .line 115
    invoke-virtual {v9, v10}, Lz0/q;->Y(Z)V

    .line 116
    .line 117
    .line 118
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 119
    .line 120
    const/high16 v12, 0x3f800000    # 1.0f

    .line 121
    .line 122
    invoke-static {v11, v12}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 123
    .line 124
    .line 125
    move-result-object v13

    .line 126
    const/4 v14, 0x3

    .line 127
    const/4 v15, 0x0

    .line 128
    invoke-static {v13, v15, v14}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 129
    .line 130
    .line 131
    move-result-object v13

    .line 132
    sget v14, Ls7/E;->a:F

    .line 133
    .line 134
    const/4 v12, 0x0

    .line 135
    invoke-static {v13, v12, v14, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 136
    .line 137
    .line 138
    move-result-object v13

    .line 139
    sget-object v14, LS/e;->c:LS/e$l;

    .line 140
    .line 141
    move/from16 v30, v3

    .line 142
    .line 143
    sget-object v3, LO0/c$a;->m:LO0/e$a;

    .line 144
    .line 145
    invoke-static {v14, v3, v9, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    move-object/from16 v16, v11

    .line 150
    .line 151
    iget-wide v10, v9, Lz0/q;->T:J

    .line 152
    .line 153
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 158
    .line 159
    .line 160
    move-result-object v11

    .line 161
    invoke-static {v13, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 162
    .line 163
    .line 164
    move-result-object v13

    .line 165
    sget-object v19, Lo1/g;->I:Lo1/g$a;

    .line 166
    .line 167
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    .line 169
    .line 170
    move/from16 v19, v10

    .line 171
    .line 172
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 173
    .line 174
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 175
    .line 176
    .line 177
    iget-boolean v7, v9, Lz0/q;->S:Z

    .line 178
    .line 179
    if-eqz v7, :cond_6

    .line 180
    .line 181
    invoke-virtual {v9, v10}, Lz0/q;->H(Loi/a;)V

    .line 182
    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_6
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 186
    .line 187
    .line 188
    :goto_3
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 189
    .line 190
    invoke-static {v5, v7, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 191
    .line 192
    .line 193
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 194
    .line 195
    invoke-static {v11, v5, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 196
    .line 197
    .line 198
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v11

    .line 202
    move-object/from16 v19, v10

    .line 203
    .line 204
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 205
    .line 206
    invoke-static {v9, v11, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 207
    .line 208
    .line 209
    sget-object v11, Lo1/g$a;->h:Lo1/g$a$a;

    .line 210
    .line 211
    invoke-static {v9, v11}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 212
    .line 213
    .line 214
    move-object/from16 v21, v10

    .line 215
    .line 216
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 217
    .line 218
    invoke-static {v13, v10, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 219
    .line 220
    .line 221
    const/16 v13, 0xa

    .line 222
    .line 223
    int-to-float v13, v13

    .line 224
    move-object/from16 v22, v15

    .line 225
    .line 226
    move v15, v13

    .line 227
    const/4 v13, 0x0

    .line 228
    move-object/from16 v23, v14

    .line 229
    .line 230
    const/4 v14, 0x0

    .line 231
    move/from16 v24, v12

    .line 232
    .line 233
    const/4 v12, 0x0

    .line 234
    move-object/from16 v25, v11

    .line 235
    .line 236
    move-object/from16 v11, v16

    .line 237
    .line 238
    const/16 v16, 0x7

    .line 239
    .line 240
    move-object/from16 v32, v22

    .line 241
    .line 242
    move-object/from16 v34, v23

    .line 243
    .line 244
    move-object/from16 v35, v25

    .line 245
    .line 246
    invoke-static/range {v11 .. v16}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 247
    .line 248
    .line 249
    move-result-object v12

    .line 250
    const v13, -0x30e557f9

    .line 251
    .line 252
    .line 253
    invoke-virtual {v9, v13}, Lz0/q;->P(I)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    if-ne v13, v8, :cond_7

    .line 261
    .line 262
    new-instance v13, LQ9/k;

    .line 263
    .line 264
    const/16 v14, 0x8

    .line 265
    .line 266
    invoke-direct {v13, v14}, LQ9/k;-><init>(I)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v9, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    :cond_7
    check-cast v13, Loi/l;

    .line 273
    .line 274
    const/4 v14, 0x0

    .line 275
    invoke-virtual {v9, v14}, Lz0/q;->Y(Z)V

    .line 276
    .line 277
    .line 278
    invoke-static {v12, v14, v13}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 279
    .line 280
    .line 281
    move-result-object v12

    .line 282
    const v13, 0x7f14084c

    .line 283
    .line 284
    .line 285
    invoke-static {v9, v13}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v13

    .line 289
    sget-object v15, LRb/n;->e:Lz0/E1;

    .line 290
    .line 291
    invoke-virtual {v9, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v15

    .line 295
    check-cast v15, Lbc/g;

    .line 296
    .line 297
    iget-object v15, v15, Lbc/g;->u:Lg8/a;

    .line 298
    .line 299
    invoke-virtual {v15, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 300
    .line 301
    .line 302
    move-result-object v25

    .line 303
    sget-object v15, LRb/n;->d:Lz0/E1;

    .line 304
    .line 305
    invoke-virtual {v9, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v16

    .line 309
    move-object/from16 v14, v16

    .line 310
    .line 311
    check-cast v14, Lbc/a;

    .line 312
    .line 313
    move/from16 p2, v4

    .line 314
    .line 315
    move-object/from16 v16, v5

    .line 316
    .line 317
    iget-wide v4, v14, Lbc/a;->D:J

    .line 318
    .line 319
    const/16 v24, 0x0

    .line 320
    .line 321
    const/16 v27, 0x0

    .line 322
    .line 323
    move-object/from16 v26, v9

    .line 324
    .line 325
    move-object v14, v10

    .line 326
    const-wide/16 v9, 0x0

    .line 327
    .line 328
    move-object/from16 v22, v11

    .line 329
    .line 330
    const/4 v11, 0x0

    .line 331
    move-object/from16 v23, v6

    .line 332
    .line 333
    move-object v6, v12

    .line 334
    const/4 v12, 0x0

    .line 335
    move-object/from16 v28, v7

    .line 336
    .line 337
    move-wide/from16 v52, v4

    .line 338
    .line 339
    move-object v4, v8

    .line 340
    move-wide/from16 v7, v52

    .line 341
    .line 342
    move-object v5, v13

    .line 343
    const/4 v13, 0x0

    .line 344
    move-object/from16 v29, v14

    .line 345
    .line 346
    move-object/from16 v36, v15

    .line 347
    .line 348
    const-wide/16 v14, 0x0

    .line 349
    .line 350
    move-object/from16 v37, v16

    .line 351
    .line 352
    const/16 v16, 0x0

    .line 353
    .line 354
    const/16 v38, 0x2

    .line 355
    .line 356
    const/16 v17, 0x0

    .line 357
    .line 358
    move-object/from16 v40, v19

    .line 359
    .line 360
    const/16 v39, 0x0

    .line 361
    .line 362
    const-wide/16 v18, 0x0

    .line 363
    .line 364
    const/16 v41, 0x20

    .line 365
    .line 366
    const/16 v20, 0x0

    .line 367
    .line 368
    move-object/from16 v42, v21

    .line 369
    .line 370
    const/16 v21, 0x0

    .line 371
    .line 372
    move-object/from16 v43, v22

    .line 373
    .line 374
    const/16 v22, 0x0

    .line 375
    .line 376
    move-object/from16 v44, v23

    .line 377
    .line 378
    const/16 v23, 0x0

    .line 379
    .line 380
    move-object/from16 v45, v28

    .line 381
    .line 382
    const/16 v28, 0x0

    .line 383
    .line 384
    move-object/from16 v46, v29

    .line 385
    .line 386
    const v29, 0x1fff8

    .line 387
    .line 388
    .line 389
    move-object/from16 v1, v36

    .line 390
    .line 391
    move-object/from16 v49, v37

    .line 392
    .line 393
    move-object/from16 v50, v42

    .line 394
    .line 395
    move-object/from16 v2, v43

    .line 396
    .line 397
    move-object/from16 v0, v44

    .line 398
    .line 399
    move-object/from16 v48, v45

    .line 400
    .line 401
    move-object/from16 v51, v46

    .line 402
    .line 403
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 404
    .line 405
    .line 406
    move-object/from16 v9, v26

    .line 407
    .line 408
    const/high16 v13, 0x3f800000    # 1.0f

    .line 409
    .line 410
    invoke-static {v2, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 411
    .line 412
    .line 413
    move-result-object v5

    .line 414
    const v6, -0x30e52bfb

    .line 415
    .line 416
    .line 417
    invoke-virtual {v9, v6}, Lz0/q;->P(I)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v6

    .line 424
    if-ne v6, v4, :cond_8

    .line 425
    .line 426
    new-instance v6, LU5/e;

    .line 427
    .line 428
    const/16 v7, 0x9

    .line 429
    .line 430
    invoke-direct {v6, v0, v7}, LU5/e;-><init>(Ljava/lang/Object;I)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v9, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 434
    .line 435
    .line 436
    :cond_8
    check-cast v6, Loi/l;

    .line 437
    .line 438
    const/4 v14, 0x0

    .line 439
    invoke-virtual {v9, v14}, Lz0/q;->Y(Z)V

    .line 440
    .line 441
    .line 442
    invoke-static {v5, v6}, Lm1/r0;->a(LO0/i;Loi/l;)LO0/i;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    const/16 v5, 0xf

    .line 447
    .line 448
    int-to-float v5, v5

    .line 449
    invoke-static {v5}, La0/h;->a(F)La0/g;

    .line 450
    .line 451
    .line 452
    move-result-object v5

    .line 453
    invoke-virtual {v9, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    check-cast v1, Lbc/a;

    .line 458
    .line 459
    iget-wide v6, v1, Lbc/a;->l:J

    .line 460
    .line 461
    const v1, 0x3d4ccccd    # 0.05f

    .line 462
    .line 463
    .line 464
    invoke-static {v6, v7, v1}, LV0/y;->b(JF)J

    .line 465
    .line 466
    .line 467
    move-result-wide v6

    .line 468
    invoke-static {v0, v6, v7, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 469
    .line 470
    .line 471
    move-result-object v0

    .line 472
    new-instance v1, LS/e0;

    .line 473
    .line 474
    invoke-direct {v1, v3}, LS/e0;-><init>(LO0/e$a;)V

    .line 475
    .line 476
    .line 477
    invoke-interface {v0, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    move-object/from16 v1, v34

    .line 482
    .line 483
    const/4 v14, 0x0

    .line 484
    invoke-static {v1, v3, v9, v14}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    iget-wide v5, v9, Lz0/q;->T:J

    .line 489
    .line 490
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 491
    .line 492
    .line 493
    move-result v5

    .line 494
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 495
    .line 496
    .line 497
    move-result-object v6

    .line 498
    invoke-static {v0, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 503
    .line 504
    .line 505
    iget-boolean v7, v9, Lz0/q;->S:Z

    .line 506
    .line 507
    if-eqz v7, :cond_9

    .line 508
    .line 509
    move-object/from16 v7, v40

    .line 510
    .line 511
    invoke-virtual {v9, v7}, Lz0/q;->H(Loi/a;)V

    .line 512
    .line 513
    .line 514
    :goto_4
    move-object/from16 v7, v48

    .line 515
    .line 516
    goto :goto_5

    .line 517
    :cond_9
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 518
    .line 519
    .line 520
    goto :goto_4

    .line 521
    :goto_5
    invoke-static {v1, v7, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 522
    .line 523
    .line 524
    move-object/from16 v1, v49

    .line 525
    .line 526
    invoke-static {v6, v1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 527
    .line 528
    .line 529
    move-object/from16 v6, v35

    .line 530
    .line 531
    move-object/from16 v1, v50

    .line 532
    .line 533
    invoke-static {v5, v9, v1, v9, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 534
    .line 535
    .line 536
    move-object/from16 v14, v51

    .line 537
    .line 538
    invoke-static {v0, v14, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 539
    .line 540
    .line 541
    const v0, -0x5d526b94

    .line 542
    .line 543
    .line 544
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 545
    .line 546
    .line 547
    move-object/from16 v0, p0

    .line 548
    .line 549
    check-cast v0, Ljava/lang/Iterable;

    .line 550
    .line 551
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    const/4 v1, 0x0

    .line 556
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 557
    .line 558
    .line 559
    move-result v5

    .line 560
    if-eqz v5, :cond_12

    .line 561
    .line 562
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v5

    .line 566
    add-int/lit8 v31, v1, 0x1

    .line 567
    .line 568
    if-ltz v1, :cond_11

    .line 569
    .line 570
    move-object v14, v5

    .line 571
    check-cast v14, Ls7/z;

    .line 572
    .line 573
    sget v5, Lw7/i0;->a:I

    .line 574
    .line 575
    iget-object v5, v14, Ls7/z;->a:Ljava/lang/String;

    .line 576
    .line 577
    invoke-static {v2, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 578
    .line 579
    .line 580
    move-result-object v5

    .line 581
    sget v6, Lcom/apple/android/music/ui/modal/L;->n:F

    .line 582
    .line 583
    invoke-static {v5, v6}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 584
    .line 585
    .line 586
    move-result-object v5

    .line 587
    sget v6, Lcom/apple/android/music/ui/modal/L;->m:F

    .line 588
    .line 589
    sget v7, Lcom/apple/android/music/ui/modal/L;->d:F

    .line 590
    .line 591
    invoke-static {v5, v6, v7}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 592
    .line 593
    .line 594
    move-result-object v15

    .line 595
    const v5, -0x1ebb2cff

    .line 596
    .line 597
    .line 598
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 599
    .line 600
    .line 601
    and-int/lit8 v5, p2, 0x70

    .line 602
    .line 603
    const/16 v6, 0x20

    .line 604
    .line 605
    if-ne v5, v6, :cond_a

    .line 606
    .line 607
    move/from16 v10, v30

    .line 608
    .line 609
    goto :goto_7

    .line 610
    :cond_a
    const/4 v10, 0x0

    .line 611
    :goto_7
    invoke-virtual {v9, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 612
    .line 613
    .line 614
    move-result v5

    .line 615
    or-int/2addr v5, v10

    .line 616
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 617
    .line 618
    .line 619
    move-result-object v7

    .line 620
    if-nez v5, :cond_c

    .line 621
    .line 622
    if-ne v7, v4, :cond_b

    .line 623
    .line 624
    goto :goto_8

    .line 625
    :cond_b
    move/from16 v5, p1

    .line 626
    .line 627
    goto :goto_9

    .line 628
    :cond_c
    :goto_8
    new-instance v7, Ls7/B;

    .line 629
    .line 630
    move/from16 v5, p1

    .line 631
    .line 632
    invoke-direct {v7, v5, v14}, Ls7/B;-><init>(ZLs7/z;)V

    .line 633
    .line 634
    .line 635
    invoke-virtual {v9, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 636
    .line 637
    .line 638
    :goto_9
    move-object/from16 v19, v7

    .line 639
    .line 640
    check-cast v19, Loi/a;

    .line 641
    .line 642
    const/4 v7, 0x0

    .line 643
    invoke-virtual {v9, v7}, Lz0/q;->Y(Z)V

    .line 644
    .line 645
    .line 646
    const/16 v17, 0x0

    .line 647
    .line 648
    const/16 v18, 0x0

    .line 649
    .line 650
    const/16 v16, 0x0

    .line 651
    .line 652
    const/16 v20, 0xf

    .line 653
    .line 654
    invoke-static/range {v15 .. v20}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 655
    .line 656
    .line 657
    move-result-object v8

    .line 658
    sget-object v10, LS/e;->a:LS/e$k;

    .line 659
    .line 660
    sget-object v15, LO0/c$a;->j:LO0/e$b;

    .line 661
    .line 662
    invoke-static {v10, v15, v9, v7}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 663
    .line 664
    .line 665
    move-result-object v10

    .line 666
    iget-wide v11, v9, Lz0/q;->T:J

    .line 667
    .line 668
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 669
    .line 670
    .line 671
    move-result v7

    .line 672
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 673
    .line 674
    .line 675
    move-result-object v11

    .line 676
    invoke-static {v8, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 677
    .line 678
    .line 679
    move-result-object v8

    .line 680
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 681
    .line 682
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 683
    .line 684
    .line 685
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 686
    .line 687
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 688
    .line 689
    .line 690
    iget-boolean v6, v9, Lz0/q;->S:Z

    .line 691
    .line 692
    if-eqz v6, :cond_d

    .line 693
    .line 694
    invoke-virtual {v9, v12}, Lz0/q;->H(Loi/a;)V

    .line 695
    .line 696
    .line 697
    goto :goto_a

    .line 698
    :cond_d
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 699
    .line 700
    .line 701
    :goto_a
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 702
    .line 703
    invoke-static {v10, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 704
    .line 705
    .line 706
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 707
    .line 708
    invoke-static {v11, v10, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 709
    .line 710
    .line 711
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 712
    .line 713
    .line 714
    move-result-object v7

    .line 715
    sget-object v11, Lo1/g$a;->g:Lo1/g$a$b;

    .line 716
    .line 717
    invoke-static {v9, v7, v11}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 718
    .line 719
    .line 720
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 721
    .line 722
    invoke-static {v9, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 723
    .line 724
    .line 725
    move-object/from16 v16, v6

    .line 726
    .line 727
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 728
    .line 729
    invoke-static {v8, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 730
    .line 731
    .line 732
    iget v8, v14, Ls7/z;->b:I

    .line 733
    .line 734
    const/4 v13, 0x0

    .line 735
    invoke-static {v8, v9, v13}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 736
    .line 737
    .line 738
    move-result-object v8

    .line 739
    sget v13, Ls7/E;->b:F

    .line 740
    .line 741
    invoke-static {v2, v13}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 742
    .line 743
    .line 744
    move-result-object v13

    .line 745
    move-object/from16 v34, v0

    .line 746
    .line 747
    move/from16 v18, v1

    .line 748
    .line 749
    const/4 v0, 0x0

    .line 750
    const/high16 v1, 0x3f800000    # 1.0f

    .line 751
    .line 752
    invoke-static {v13, v1, v0}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 753
    .line 754
    .line 755
    move-result-object v13

    .line 756
    sget-object v0, LO0/c$a;->k:LO0/e$b;

    .line 757
    .line 758
    new-instance v1, LS/r1;

    .line 759
    .line 760
    invoke-direct {v1}, LS/r1;-><init>()V

    .line 761
    .line 762
    .line 763
    invoke-interface {v13, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 764
    .line 765
    .line 766
    move-result-object v1

    .line 767
    sget-object v13, LRb/n;->d:Lz0/E1;

    .line 768
    .line 769
    invoke-virtual {v9, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 770
    .line 771
    .line 772
    move-result-object v19

    .line 773
    move-object/from16 v21, v1

    .line 774
    .line 775
    move-object/from16 v1, v19

    .line 776
    .line 777
    check-cast v1, Lbc/a;

    .line 778
    .line 779
    move-object/from16 v35, v4

    .line 780
    .line 781
    iget-wide v4, v1, Lbc/a;->l:J

    .line 782
    .line 783
    move-object v1, v12

    .line 784
    const/4 v12, 0x0

    .line 785
    move-object/from16 v19, v6

    .line 786
    .line 787
    const/4 v6, 0x0

    .line 788
    move-object/from16 v22, v11

    .line 789
    .line 790
    const/16 v11, 0x38

    .line 791
    .line 792
    move-object/from16 v20, v0

    .line 793
    .line 794
    move-object v0, v7

    .line 795
    move-object/from16 v7, v21

    .line 796
    .line 797
    const/16 v47, 0x20

    .line 798
    .line 799
    move-object/from16 v21, v15

    .line 800
    .line 801
    move-object/from16 v15, v19

    .line 802
    .line 803
    move-object/from16 v19, v13

    .line 804
    .line 805
    move-object/from16 v13, v22

    .line 806
    .line 807
    move-wide/from16 v52, v4

    .line 808
    .line 809
    move-object v4, v1

    .line 810
    move-object v5, v8

    .line 811
    move-object/from16 v1, v16

    .line 812
    .line 813
    move-object/from16 v16, v14

    .line 814
    .line 815
    move-object v14, v10

    .line 816
    move-object v10, v9

    .line 817
    move-wide/from16 v8, v52

    .line 818
    .line 819
    invoke-static/range {v5 .. v12}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 820
    .line 821
    .line 822
    move-object v9, v10

    .line 823
    const/high16 v5, 0x3f800000    # 1.0f

    .line 824
    .line 825
    invoke-static {v2, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 826
    .line 827
    .line 828
    move-result-object v6

    .line 829
    new-instance v5, LS/r1;

    .line 830
    .line 831
    invoke-direct {v5}, LS/r1;-><init>()V

    .line 832
    .line 833
    .line 834
    invoke-interface {v6, v5}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 835
    .line 836
    .line 837
    move-result-object v5

    .line 838
    sget-object v6, LS/e;->c:LS/e$l;

    .line 839
    .line 840
    const/4 v7, 0x0

    .line 841
    invoke-static {v6, v3, v9, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 842
    .line 843
    .line 844
    move-result-object v6

    .line 845
    iget-wide v7, v9, Lz0/q;->T:J

    .line 846
    .line 847
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 848
    .line 849
    .line 850
    move-result v7

    .line 851
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 852
    .line 853
    .line 854
    move-result-object v8

    .line 855
    invoke-static {v5, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 856
    .line 857
    .line 858
    move-result-object v5

    .line 859
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 860
    .line 861
    .line 862
    iget-boolean v10, v9, Lz0/q;->S:Z

    .line 863
    .line 864
    if-eqz v10, :cond_e

    .line 865
    .line 866
    invoke-virtual {v9, v4}, Lz0/q;->H(Loi/a;)V

    .line 867
    .line 868
    .line 869
    goto :goto_b

    .line 870
    :cond_e
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 871
    .line 872
    .line 873
    :goto_b
    invoke-static {v6, v1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 874
    .line 875
    .line 876
    invoke-static {v8, v14, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 877
    .line 878
    .line 879
    invoke-static {v7, v9, v13, v9, v0}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 880
    .line 881
    .line 882
    invoke-static {v5, v15, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 883
    .line 884
    .line 885
    const v0, 0x5337b9f1

    .line 886
    .line 887
    .line 888
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 889
    .line 890
    .line 891
    const/16 v0, 0xc

    .line 892
    .line 893
    if-lez v18, :cond_f

    .line 894
    .line 895
    const v1, 0x7f0701f0

    .line 896
    .line 897
    .line 898
    invoke-static {v9, v1}, LE1/M;->f(Lz0/n;I)F

    .line 899
    .line 900
    .line 901
    move-result v6

    .line 902
    const/high16 v13, 0x3f800000    # 1.0f

    .line 903
    .line 904
    invoke-static {v2, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 905
    .line 906
    .line 907
    move-result-object v1

    .line 908
    move-object/from16 v5, v21

    .line 909
    .line 910
    const/4 v4, 0x2

    .line 911
    invoke-static {v1, v5, v4}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 912
    .line 913
    .line 914
    move-result-object v1

    .line 915
    sget v5, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 916
    .line 917
    neg-float v5, v5

    .line 918
    int-to-float v7, v4

    .line 919
    div-float/2addr v5, v7

    .line 920
    move/from16 v7, v30

    .line 921
    .line 922
    const/4 v12, 0x0

    .line 923
    invoke-static {v1, v12, v5, v7}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 924
    .line 925
    .line 926
    move-result-object v21

    .line 927
    int-to-float v1, v0

    .line 928
    const/16 v24, 0x0

    .line 929
    .line 930
    const/16 v25, 0x0

    .line 931
    .line 932
    const/16 v23, 0x0

    .line 933
    .line 934
    const/16 v26, 0xe

    .line 935
    .line 936
    move/from16 v22, v1

    .line 937
    .line 938
    invoke-static/range {v21 .. v26}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 939
    .line 940
    .line 941
    move-result-object v5

    .line 942
    const/4 v11, 0x4

    .line 943
    const-wide/16 v7, 0x0

    .line 944
    .line 945
    const/4 v10, 0x6

    .line 946
    invoke-static/range {v5 .. v11}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 947
    .line 948
    .line 949
    :goto_c
    const/4 v14, 0x0

    .line 950
    goto :goto_d

    .line 951
    :cond_f
    const/4 v4, 0x2

    .line 952
    const/4 v12, 0x0

    .line 953
    goto :goto_c

    .line 954
    :goto_d
    invoke-virtual {v9, v14}, Lz0/q;->Y(Z)V

    .line 955
    .line 956
    .line 957
    const v1, 0x5337fd99

    .line 958
    .line 959
    .line 960
    invoke-virtual {v9, v1}, Lz0/q;->P(I)V

    .line 961
    .line 962
    .line 963
    const/high16 v13, 0x3f800000    # 1.0f

    .line 964
    .line 965
    float-to-double v5, v13

    .line 966
    const-wide/16 v7, 0x0

    .line 967
    .line 968
    cmpl-double v1, v5, v7

    .line 969
    .line 970
    if-lez v1, :cond_10

    .line 971
    .line 972
    goto :goto_e

    .line 973
    :cond_10
    const-string v1, "invalid weight; must be greater than zero"

    .line 974
    .line 975
    invoke-static {v1}, LT/a;->a(Ljava/lang/String;)V

    .line 976
    .line 977
    .line 978
    :goto_e
    new-instance v1, LS/x0;

    .line 979
    .line 980
    const/4 v7, 0x1

    .line 981
    invoke-direct {v1, v13, v7}, LS/x0;-><init>(FZ)V

    .line 982
    .line 983
    .line 984
    invoke-static {v1, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 985
    .line 986
    .line 987
    move-result-object v1

    .line 988
    move-object/from16 v5, v20

    .line 989
    .line 990
    invoke-static {v1, v5, v4}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 991
    .line 992
    .line 993
    move-result-object v20

    .line 994
    int-to-float v0, v0

    .line 995
    const/16 v22, 0x0

    .line 996
    .line 997
    const/16 v24, 0x0

    .line 998
    .line 999
    const/16 v25, 0xa

    .line 1000
    .line 1001
    move/from16 v23, v0

    .line 1002
    .line 1003
    move/from16 v21, v0

    .line 1004
    .line 1005
    invoke-static/range {v20 .. v25}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v6

    .line 1009
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 1010
    .line 1011
    invoke-virtual {v9, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v0

    .line 1015
    check-cast v0, Lbc/g;

    .line 1016
    .line 1017
    iget-object v0, v0, Lbc/g;->q:Lg8/a;

    .line 1018
    .line 1019
    invoke-virtual {v0, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v25

    .line 1023
    move-object/from16 v0, v19

    .line 1024
    .line 1025
    invoke-virtual {v9, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v0

    .line 1029
    check-cast v0, Lbc/a;

    .line 1030
    .line 1031
    iget-wide v7, v0, Lbc/a;->l:J

    .line 1032
    .line 1033
    move-object/from16 v5, v16

    .line 1034
    .line 1035
    iget-object v5, v5, Ls7/z;->a:Ljava/lang/String;

    .line 1036
    .line 1037
    const/16 v24, 0x0

    .line 1038
    .line 1039
    const/16 v27, 0x0

    .line 1040
    .line 1041
    move-object/from16 v26, v9

    .line 1042
    .line 1043
    const-wide/16 v9, 0x0

    .line 1044
    .line 1045
    const/4 v11, 0x0

    .line 1046
    move/from16 v33, v12

    .line 1047
    .line 1048
    const/4 v12, 0x0

    .line 1049
    move/from16 v17, v13

    .line 1050
    .line 1051
    const/4 v13, 0x0

    .line 1052
    const-wide/16 v14, 0x0

    .line 1053
    .line 1054
    const/16 v16, 0x0

    .line 1055
    .line 1056
    move/from16 v1, v17

    .line 1057
    .line 1058
    const/16 v17, 0x0

    .line 1059
    .line 1060
    const-wide/16 v18, 0x0

    .line 1061
    .line 1062
    const/16 v20, 0x0

    .line 1063
    .line 1064
    const/16 v21, 0x0

    .line 1065
    .line 1066
    const/16 v22, 0x2

    .line 1067
    .line 1068
    const/16 v23, 0x0

    .line 1069
    .line 1070
    const/16 v28, 0x6000

    .line 1071
    .line 1072
    const v29, 0x1bff8

    .line 1073
    .line 1074
    .line 1075
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 1076
    .line 1077
    .line 1078
    move-object/from16 v9, v26

    .line 1079
    .line 1080
    const/4 v7, 0x1

    .line 1081
    const/4 v14, 0x0

    .line 1082
    invoke-static {v9, v14, v7, v7}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 1083
    .line 1084
    .line 1085
    move v13, v1

    .line 1086
    move/from16 v30, v7

    .line 1087
    .line 1088
    move/from16 v1, v31

    .line 1089
    .line 1090
    move-object/from16 v0, v34

    .line 1091
    .line 1092
    move-object/from16 v4, v35

    .line 1093
    .line 1094
    goto/16 :goto_6

    .line 1095
    .line 1096
    :cond_11
    invoke-static {}, Lbi/o;->z()V

    .line 1097
    .line 1098
    .line 1099
    throw v32

    .line 1100
    :cond_12
    move/from16 v7, v30

    .line 1101
    .line 1102
    const/4 v14, 0x0

    .line 1103
    invoke-static {v9, v14, v7, v7}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 1104
    .line 1105
    .line 1106
    :goto_f
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v0

    .line 1110
    if-eqz v0, :cond_13

    .line 1111
    .line 1112
    new-instance v1, Ls7/C;

    .line 1113
    .line 1114
    move-object/from16 v2, p0

    .line 1115
    .line 1116
    move/from16 v5, p1

    .line 1117
    .line 1118
    move/from16 v3, p3

    .line 1119
    .line 1120
    invoke-direct {v1, v3, v2, v5}, Ls7/C;-><init>(ILjava/util/List;Z)V

    .line 1121
    .line 1122
    .line 1123
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 1124
    .line 1125
    :cond_13
    return-void
.end method
