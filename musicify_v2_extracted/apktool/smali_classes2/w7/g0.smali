.class public final Lw7/g0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LM0/q;ZILz0/n;I)V
    .locals 42

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    const-string v3, "dataList"

    .line 6
    .line 7
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v3, 0x186bc5b8

    .line 11
    .line 12
    .line 13
    move-object/from16 v4, p3

    .line 14
    .line 15
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    const/4 v3, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v3, 0x2

    .line 28
    :goto_0
    or-int v3, p4, v3

    .line 29
    .line 30
    invoke-virtual {v8, v1}, Lz0/q;->c(Z)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    const/16 v4, 0x20

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v4, 0x10

    .line 40
    .line 41
    :goto_1
    or-int/2addr v3, v4

    .line 42
    or-int/lit16 v3, v3, 0x180

    .line 43
    .line 44
    and-int/lit16 v4, v3, 0x93

    .line 45
    .line 46
    const/16 v5, 0x92

    .line 47
    .line 48
    if-ne v4, v5, :cond_3

    .line 49
    .line 50
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-nez v4, :cond_2

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 58
    .line 59
    .line 60
    move/from16 v0, p2

    .line 61
    .line 62
    goto/16 :goto_12

    .line 63
    .line 64
    :cond_3
    :goto_2
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 65
    .line 66
    const/high16 v15, 0x3f800000    # 1.0f

    .line 67
    .line 68
    invoke-static {v14, v15}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    const/4 v5, 0x0

    .line 73
    const/4 v6, 0x3

    .line 74
    invoke-static {v4, v5, v6}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    sget v7, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 79
    .line 80
    const/4 v9, 0x0

    .line 81
    const/4 v10, 0x1

    .line 82
    invoke-static {v4, v9, v7, v10}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    sget-object v11, LS/e;->c:LS/e$l;

    .line 87
    .line 88
    sget-object v13, LO0/c$a;->m:LO0/e$a;

    .line 89
    .line 90
    const/4 v9, 0x0

    .line 91
    invoke-static {v11, v13, v8, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 92
    .line 93
    .line 94
    move-result-object v10

    .line 95
    move-object/from16 v18, v13

    .line 96
    .line 97
    iget-wide v12, v8, Lz0/q;->T:J

    .line 98
    .line 99
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 100
    .line 101
    .line 102
    move-result v12

    .line 103
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 104
    .line 105
    .line 106
    move-result-object v13

    .line 107
    invoke-static {v4, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    sget-object v19, Lo1/g;->I:Lo1/g$a;

    .line 112
    .line 113
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 117
    .line 118
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 119
    .line 120
    .line 121
    iget-boolean v6, v8, Lz0/q;->S:Z

    .line 122
    .line 123
    if-eqz v6, :cond_4

    .line 124
    .line 125
    invoke-virtual {v8, v5}, Lz0/q;->H(Loi/a;)V

    .line 126
    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_4
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 130
    .line 131
    .line 132
    :goto_3
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 133
    .line 134
    invoke-static {v10, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 135
    .line 136
    .line 137
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 138
    .line 139
    invoke-static {v13, v10, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 140
    .line 141
    .line 142
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    sget-object v13, Lo1/g$a;->g:Lo1/g$a$b;

    .line 147
    .line 148
    invoke-static {v8, v12, v13}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 149
    .line 150
    .line 151
    sget-object v12, Lo1/g$a;->h:Lo1/g$a$a;

    .line 152
    .line 153
    invoke-static {v8, v12}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 154
    .line 155
    .line 156
    sget-object v15, Lo1/g$a;->d:Lo1/g$a$d;

    .line 157
    .line 158
    invoke-static {v4, v15, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 159
    .line 160
    .line 161
    const v4, -0x37ab9e9b

    .line 162
    .line 163
    .line 164
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 165
    .line 166
    .line 167
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    if-nez v4, :cond_14

    .line 172
    .line 173
    invoke-static {v8, v9}, Lw7/g0;->b(Lz0/n;I)V

    .line 174
    .line 175
    .line 176
    sget-object v4, LRb/n;->i:Lz0/E1;

    .line 177
    .line 178
    invoke-virtual {v8, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    check-cast v4, LN8/q;

    .line 183
    .line 184
    invoke-interface {v4}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    move/from16 v29, v3

    .line 189
    .line 190
    const/high16 v9, 0x3f800000    # 1.0f

    .line 191
    .line 192
    invoke-static {v14, v9}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    move/from16 v23, v7

    .line 197
    .line 198
    const/4 v7, 0x3

    .line 199
    const/4 v9, 0x0

    .line 200
    invoke-static {v3, v9, v7}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    sget v7, Lcom/apple/android/music/ui/modal/L;->i:F

    .line 205
    .line 206
    invoke-static {v7}, La0/h;->a(F)La0/g;

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    sget-object v9, LRb/n;->d:Lz0/E1;

    .line 211
    .line 212
    invoke-virtual {v8, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v9

    .line 216
    check-cast v9, Lbc/a;

    .line 217
    .line 218
    iget-wide v0, v9, Lbc/a;->l:J

    .line 219
    .line 220
    const v9, 0x3d4ccccd    # 0.05f

    .line 221
    .line 222
    .line 223
    invoke-static {v0, v1, v9}, LV0/y;->b(JF)J

    .line 224
    .line 225
    .line 226
    move-result-wide v0

    .line 227
    invoke-static {v3, v0, v1, v7}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    const/4 v1, 0x2

    .line 232
    int-to-float v3, v1

    .line 233
    div-float v7, v23, v3

    .line 234
    .line 235
    const/4 v1, 0x0

    .line 236
    const/4 v9, 0x1

    .line 237
    invoke-static {v0, v1, v7, v9}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    move-object/from16 v7, v18

    .line 242
    .line 243
    const/4 v1, 0x0

    .line 244
    invoke-static {v11, v7, v8, v1}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 245
    .line 246
    .line 247
    move-result-object v11

    .line 248
    move-object v1, v10

    .line 249
    iget-wide v9, v8, Lz0/q;->T:J

    .line 250
    .line 251
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 252
    .line 253
    .line 254
    move-result v9

    .line 255
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 256
    .line 257
    .line 258
    move-result-object v10

    .line 259
    invoke-static {v0, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 264
    .line 265
    .line 266
    move-object/from16 v18, v1

    .line 267
    .line 268
    iget-boolean v1, v8, Lz0/q;->S:Z

    .line 269
    .line 270
    if-eqz v1, :cond_5

    .line 271
    .line 272
    invoke-virtual {v8, v5}, Lz0/q;->H(Loi/a;)V

    .line 273
    .line 274
    .line 275
    goto :goto_4

    .line 276
    :cond_5
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 277
    .line 278
    .line 279
    :goto_4
    invoke-static {v11, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 280
    .line 281
    .line 282
    move-object/from16 v1, v18

    .line 283
    .line 284
    invoke-static {v10, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 285
    .line 286
    .line 287
    invoke-static {v9, v8, v13, v8, v12}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 288
    .line 289
    .line 290
    invoke-static {v0, v15, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 291
    .line 292
    .line 293
    const v0, -0x4fbd740d

    .line 294
    .line 295
    .line 296
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 297
    .line 298
    .line 299
    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    const/4 v1, 0x0

    .line 304
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 305
    .line 306
    .line 307
    move-result v5

    .line 308
    if-eqz v5, :cond_13

    .line 309
    .line 310
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v5

    .line 314
    add-int/lit8 v30, v1, 0x1

    .line 315
    .line 316
    if-ltz v1, :cond_12

    .line 317
    .line 318
    move-object v12, v5

    .line 319
    check-cast v12, Lw7/f;

    .line 320
    .line 321
    const v5, -0x4fbd6d95

    .line 322
    .line 323
    .line 324
    invoke-virtual {v8, v5}, Lz0/q;->P(I)V

    .line 325
    .line 326
    .line 327
    const/4 v5, 0x3

    .line 328
    if-ge v1, v5, :cond_11

    .line 329
    .line 330
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 331
    .line 332
    .line 333
    const v5, -0x322f9920

    .line 334
    .line 335
    .line 336
    invoke-virtual {v8, v5}, Lz0/q;->P(I)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v8, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result v5

    .line 343
    invoke-virtual {v8, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result v6

    .line 347
    or-int/2addr v5, v6

    .line 348
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v6

    .line 352
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 353
    .line 354
    if-nez v5, :cond_6

    .line 355
    .line 356
    if-ne v6, v9, :cond_7

    .line 357
    .line 358
    :cond_6
    new-instance v6, LY9/i;

    .line 359
    .line 360
    invoke-direct {v6, v12, v4}, LY9/i;-><init>(Lw7/f;LN8/d;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 364
    .line 365
    .line 366
    :cond_7
    check-cast v6, Loi/l;

    .line 367
    .line 368
    const/4 v5, 0x0

    .line 369
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 370
    .line 371
    .line 372
    const/4 v5, 0x0

    .line 373
    invoke-static {v5, v6, v8}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 374
    .line 375
    .line 376
    const/high16 v5, 0x3f800000    # 1.0f

    .line 377
    .line 378
    invoke-static {v14, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    const/16 v5, 0x50

    .line 383
    .line 384
    int-to-float v5, v5

    .line 385
    invoke-static {v6, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 386
    .line 387
    .line 388
    move-result-object v23

    .line 389
    const v5, -0x322f49cb

    .line 390
    .line 391
    .line 392
    invoke-virtual {v8, v5}, Lz0/q;->P(I)V

    .line 393
    .line 394
    .line 395
    and-int/lit8 v5, v29, 0x70

    .line 396
    .line 397
    const/16 v13, 0x20

    .line 398
    .line 399
    if-ne v5, v13, :cond_8

    .line 400
    .line 401
    const/4 v5, 0x1

    .line 402
    goto :goto_6

    .line 403
    :cond_8
    const/4 v5, 0x0

    .line 404
    :goto_6
    invoke-virtual {v8, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v6

    .line 408
    or-int/2addr v5, v6

    .line 409
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v6

    .line 413
    if-nez v5, :cond_a

    .line 414
    .line 415
    if-ne v6, v9, :cond_9

    .line 416
    .line 417
    goto :goto_7

    .line 418
    :cond_9
    move/from16 v15, p1

    .line 419
    .line 420
    goto :goto_8

    .line 421
    :cond_a
    :goto_7
    new-instance v6, Lw7/d0;

    .line 422
    .line 423
    move/from16 v15, p1

    .line 424
    .line 425
    invoke-direct {v6, v15, v12}, Lw7/d0;-><init>(ZLw7/f;)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    :goto_8
    move-object/from16 v27, v6

    .line 432
    .line 433
    check-cast v27, Loi/a;

    .line 434
    .line 435
    const/4 v5, 0x0

    .line 436
    invoke-virtual {v8, v5}, Lz0/q;->Y(Z)V

    .line 437
    .line 438
    .line 439
    const/16 v25, 0x0

    .line 440
    .line 441
    const/16 v26, 0x0

    .line 442
    .line 443
    const/16 v24, 0x0

    .line 444
    .line 445
    const/16 v28, 0xf

    .line 446
    .line 447
    invoke-static/range {v23 .. v28}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 448
    .line 449
    .line 450
    move-result-object v6

    .line 451
    sget v9, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 452
    .line 453
    int-to-float v10, v5

    .line 454
    div-float v11, v9, v3

    .line 455
    .line 456
    invoke-static {v6, v9, v11, v10, v11}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 457
    .line 458
    .line 459
    move-result-object v6

    .line 460
    sget-object v10, LS/e;->a:LS/e$k;

    .line 461
    .line 462
    sget-object v11, LO0/c$a;->j:LO0/e$b;

    .line 463
    .line 464
    invoke-static {v10, v11, v8, v5}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 465
    .line 466
    .line 467
    move-result-object v10

    .line 468
    move-object/from16 p3, v14

    .line 469
    .line 470
    iget-wide v13, v8, Lz0/q;->T:J

    .line 471
    .line 472
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 473
    .line 474
    .line 475
    move-result v5

    .line 476
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 477
    .line 478
    .line 479
    move-result-object v13

    .line 480
    invoke-static {v6, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 481
    .line 482
    .line 483
    move-result-object v6

    .line 484
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 485
    .line 486
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 487
    .line 488
    .line 489
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 490
    .line 491
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 492
    .line 493
    .line 494
    move-object/from16 v31, v0

    .line 495
    .line 496
    iget-boolean v0, v8, Lz0/q;->S:Z

    .line 497
    .line 498
    if-eqz v0, :cond_b

    .line 499
    .line 500
    invoke-virtual {v8, v14}, Lz0/q;->H(Loi/a;)V

    .line 501
    .line 502
    .line 503
    goto :goto_9

    .line 504
    :cond_b
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 505
    .line 506
    .line 507
    :goto_9
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 508
    .line 509
    invoke-static {v10, v0, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 510
    .line 511
    .line 512
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 513
    .line 514
    invoke-static {v13, v10, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 515
    .line 516
    .line 517
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 518
    .line 519
    .line 520
    move-result-object v5

    .line 521
    sget-object v13, Lo1/g$a;->g:Lo1/g$a$b;

    .line 522
    .line 523
    invoke-static {v8, v5, v13}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 524
    .line 525
    .line 526
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 527
    .line 528
    invoke-static {v8, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 529
    .line 530
    .line 531
    move-object/from16 v23, v5

    .line 532
    .line 533
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 534
    .line 535
    invoke-static {v6, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 536
    .line 537
    .line 538
    if-nez v1, :cond_c

    .line 539
    .line 540
    const v6, 0x7f080796

    .line 541
    .line 542
    .line 543
    :goto_a
    move/from16 v22, v1

    .line 544
    .line 545
    const/4 v1, 0x0

    .line 546
    goto :goto_b

    .line 547
    :cond_c
    const v6, 0x7f080795

    .line 548
    .line 549
    .line 550
    goto :goto_a

    .line 551
    :goto_b
    invoke-static {v6, v8, v1}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 552
    .line 553
    .line 554
    move-result-object v6

    .line 555
    move-object/from16 v20, v4

    .line 556
    .line 557
    move-object/from16 v24, v5

    .line 558
    .line 559
    const/4 v1, 0x0

    .line 560
    move-object/from16 v5, p3

    .line 561
    .line 562
    move/from16 p3, v3

    .line 563
    .line 564
    const/4 v3, 0x3

    .line 565
    invoke-static {v5, v1, v3}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 566
    .line 567
    .line 568
    move-result-object v4

    .line 569
    const/high16 v1, 0x3f800000    # 1.0f

    .line 570
    .line 571
    const/4 v3, 0x0

    .line 572
    invoke-static {v4, v1, v3}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 573
    .line 574
    .line 575
    move-result-object v4

    .line 576
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    .line 577
    .line 578
    new-instance v3, LS/r1;

    .line 579
    .line 580
    invoke-direct {v3}, LS/r1;-><init>()V

    .line 581
    .line 582
    .line 583
    invoke-interface {v4, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 584
    .line 585
    .line 586
    move-result-object v3

    .line 587
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 588
    .line 589
    invoke-virtual {v8, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v27

    .line 593
    move-object/from16 v28, v3

    .line 594
    .line 595
    move-object/from16 v3, v27

    .line 596
    .line 597
    check-cast v3, Lbc/a;

    .line 598
    .line 599
    move-object/from16 v27, v4

    .line 600
    .line 601
    iget-wide v3, v3, Lbc/a;->l:J

    .line 602
    .line 603
    move-object/from16 v32, v11

    .line 604
    .line 605
    const/4 v11, 0x0

    .line 606
    move-object/from16 v33, v5

    .line 607
    .line 608
    const/4 v5, 0x0

    .line 609
    move-object/from16 v34, v10

    .line 610
    .line 611
    const/16 v10, 0x38

    .line 612
    .line 613
    move-object v2, v7

    .line 614
    move/from16 v36, v9

    .line 615
    .line 616
    move-object/from16 v35, v20

    .line 617
    .line 618
    move-object/from16 v39, v23

    .line 619
    .line 620
    move-object/from16 v40, v24

    .line 621
    .line 622
    move-object/from16 v41, v27

    .line 623
    .line 624
    move-object/from16 v37, v32

    .line 625
    .line 626
    move-object/from16 v38, v34

    .line 627
    .line 628
    const/4 v15, 0x0

    .line 629
    const/16 v32, 0x0

    .line 630
    .line 631
    move-object v9, v8

    .line 632
    move-wide v7, v3

    .line 633
    move-object v4, v6

    .line 634
    move-object/from16 v6, v28

    .line 635
    .line 636
    move-object/from16 v3, v33

    .line 637
    .line 638
    const/16 v33, 0x3

    .line 639
    .line 640
    invoke-static/range {v4 .. v11}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 641
    .line 642
    .line 643
    move-object v8, v9

    .line 644
    const/high16 v5, 0x3f800000    # 1.0f

    .line 645
    .line 646
    invoke-static {v3, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 647
    .line 648
    .line 649
    move-result-object v4

    .line 650
    new-instance v5, LS/r1;

    .line 651
    .line 652
    invoke-direct {v5}, LS/r1;-><init>()V

    .line 653
    .line 654
    .line 655
    invoke-interface {v4, v5}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 656
    .line 657
    .line 658
    move-result-object v4

    .line 659
    sget-object v5, LS/e;->c:LS/e$l;

    .line 660
    .line 661
    invoke-static {v5, v2, v8, v15}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 662
    .line 663
    .line 664
    move-result-object v5

    .line 665
    iget-wide v6, v8, Lz0/q;->T:J

    .line 666
    .line 667
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 668
    .line 669
    .line 670
    move-result v6

    .line 671
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 672
    .line 673
    .line 674
    move-result-object v7

    .line 675
    invoke-static {v4, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 676
    .line 677
    .line 678
    move-result-object v4

    .line 679
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 680
    .line 681
    .line 682
    iget-boolean v9, v8, Lz0/q;->S:Z

    .line 683
    .line 684
    if-eqz v9, :cond_d

    .line 685
    .line 686
    invoke-virtual {v8, v14}, Lz0/q;->H(Loi/a;)V

    .line 687
    .line 688
    .line 689
    goto :goto_c

    .line 690
    :cond_d
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 691
    .line 692
    .line 693
    :goto_c
    invoke-static {v5, v0, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 694
    .line 695
    .line 696
    move-object/from16 v0, v38

    .line 697
    .line 698
    invoke-static {v7, v0, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 699
    .line 700
    .line 701
    move-object/from16 v0, v39

    .line 702
    .line 703
    invoke-static {v6, v8, v13, v8, v0}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 704
    .line 705
    .line 706
    move-object/from16 v0, v40

    .line 707
    .line 708
    invoke-static {v4, v0, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 709
    .line 710
    .line 711
    const v0, 0x8840d4f

    .line 712
    .line 713
    .line 714
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 715
    .line 716
    .line 717
    const/16 v0, 0xc

    .line 718
    .line 719
    if-lez v22, :cond_e

    .line 720
    .line 721
    const v4, 0x7f0701f0

    .line 722
    .line 723
    .line 724
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 725
    .line 726
    .line 727
    move-result v5

    .line 728
    const/high16 v9, 0x3f800000    # 1.0f

    .line 729
    .line 730
    invoke-static {v3, v9}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 731
    .line 732
    .line 733
    move-result-object v4

    .line 734
    move-object/from16 v7, v37

    .line 735
    .line 736
    const/4 v6, 0x2

    .line 737
    invoke-static {v4, v7, v6}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 738
    .line 739
    .line 740
    move-result-object v4

    .line 741
    move/from16 v6, v36

    .line 742
    .line 743
    neg-float v6, v6

    .line 744
    div-float v6, v6, p3

    .line 745
    .line 746
    const/4 v9, 0x1

    .line 747
    const/4 v11, 0x0

    .line 748
    invoke-static {v4, v11, v6, v9}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 749
    .line 750
    .line 751
    move-result-object v22

    .line 752
    int-to-float v4, v0

    .line 753
    const/16 v25, 0x0

    .line 754
    .line 755
    const/16 v26, 0x0

    .line 756
    .line 757
    const/16 v24, 0x0

    .line 758
    .line 759
    const/16 v27, 0xe

    .line 760
    .line 761
    move/from16 v23, v4

    .line 762
    .line 763
    invoke-static/range {v22 .. v27}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 764
    .line 765
    .line 766
    move-result-object v4

    .line 767
    const/4 v10, 0x4

    .line 768
    const-wide/16 v6, 0x0

    .line 769
    .line 770
    const/4 v9, 0x6

    .line 771
    invoke-static/range {v4 .. v10}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 772
    .line 773
    .line 774
    goto :goto_d

    .line 775
    :cond_e
    const/4 v11, 0x0

    .line 776
    :goto_d
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 777
    .line 778
    .line 779
    const v4, 0x88459ae

    .line 780
    .line 781
    .line 782
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 783
    .line 784
    .line 785
    iget-object v4, v12, Lw7/f;->a:Ljava/lang/String;

    .line 786
    .line 787
    if-eqz v4, :cond_10

    .line 788
    .line 789
    const/high16 v5, 0x3f800000    # 1.0f

    .line 790
    .line 791
    float-to-double v6, v5

    .line 792
    const-wide/16 v9, 0x0

    .line 793
    .line 794
    cmpl-double v4, v6, v9

    .line 795
    .line 796
    if-lez v4, :cond_f

    .line 797
    .line 798
    goto :goto_e

    .line 799
    :cond_f
    const-string v4, "invalid weight; must be greater than zero"

    .line 800
    .line 801
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 802
    .line 803
    .line 804
    :goto_e
    new-instance v4, LS/x0;

    .line 805
    .line 806
    const/4 v9, 0x1

    .line 807
    invoke-direct {v4, v5, v9}, LS/x0;-><init>(FZ)V

    .line 808
    .line 809
    .line 810
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 811
    .line 812
    .line 813
    move-result-object v4

    .line 814
    const/4 v6, 0x2

    .line 815
    invoke-static {v4, v1, v6}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 816
    .line 817
    .line 818
    move-result-object v19

    .line 819
    int-to-float v0, v0

    .line 820
    const/16 v21, 0x0

    .line 821
    .line 822
    const/16 v23, 0x0

    .line 823
    .line 824
    const/16 v24, 0xa

    .line 825
    .line 826
    move/from16 v22, v0

    .line 827
    .line 828
    move/from16 v20, v0

    .line 829
    .line 830
    invoke-static/range {v19 .. v24}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 831
    .line 832
    .line 833
    move-result-object v0

    .line 834
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 835
    .line 836
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 837
    .line 838
    .line 839
    move-result-object v1

    .line 840
    check-cast v1, Lbc/g;

    .line 841
    .line 842
    iget-object v1, v1, Lbc/g;->q:Lg8/a;

    .line 843
    .line 844
    invoke-virtual {v1, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 845
    .line 846
    .line 847
    move-result-object v24

    .line 848
    move-object/from16 v1, v41

    .line 849
    .line 850
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 851
    .line 852
    .line 853
    move-result-object v1

    .line 854
    check-cast v1, Lbc/a;

    .line 855
    .line 856
    iget-wide v9, v1, Lbc/a;->l:J

    .line 857
    .line 858
    const/16 v23, 0x0

    .line 859
    .line 860
    const/16 v26, 0x0

    .line 861
    .line 862
    iget-object v4, v12, Lw7/f;->a:Ljava/lang/String;

    .line 863
    .line 864
    move/from16 v17, v6

    .line 865
    .line 866
    move-object/from16 v25, v8

    .line 867
    .line 868
    move-wide v6, v9

    .line 869
    const-wide/16 v8, 0x0

    .line 870
    .line 871
    const/4 v10, 0x0

    .line 872
    move v1, v11

    .line 873
    const/4 v11, 0x0

    .line 874
    const/4 v12, 0x0

    .line 875
    const-wide/16 v13, 0x0

    .line 876
    .line 877
    move/from16 v22, v15

    .line 878
    .line 879
    const/4 v15, 0x0

    .line 880
    const/16 v16, 0x0

    .line 881
    .line 882
    move/from16 v19, v17

    .line 883
    .line 884
    const/16 v20, 0x20

    .line 885
    .line 886
    const-wide/16 v17, 0x0

    .line 887
    .line 888
    move/from16 v21, v19

    .line 889
    .line 890
    const/16 v19, 0x0

    .line 891
    .line 892
    move/from16 v27, v20

    .line 893
    .line 894
    const/16 v20, 0x0

    .line 895
    .line 896
    move/from16 v28, v21

    .line 897
    .line 898
    const/16 v21, 0x2

    .line 899
    .line 900
    move/from16 v36, v22

    .line 901
    .line 902
    const/16 v22, 0x0

    .line 903
    .line 904
    move/from16 v37, v27

    .line 905
    .line 906
    const/16 v27, 0x6000

    .line 907
    .line 908
    move/from16 v38, v28

    .line 909
    .line 910
    const v28, 0x1bff8

    .line 911
    .line 912
    .line 913
    move-object v5, v0

    .line 914
    move/from16 v0, v36

    .line 915
    .line 916
    move-object/from16 v36, v2

    .line 917
    .line 918
    move v2, v1

    .line 919
    move/from16 v1, p1

    .line 920
    .line 921
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 922
    .line 923
    .line 924
    move-object/from16 v8, v25

    .line 925
    .line 926
    goto :goto_f

    .line 927
    :cond_10
    move/from16 v1, p1

    .line 928
    .line 929
    move-object/from16 v36, v2

    .line 930
    .line 931
    move v2, v11

    .line 932
    move v0, v15

    .line 933
    const/16 v37, 0x20

    .line 934
    .line 935
    const/16 v38, 0x2

    .line 936
    .line 937
    :goto_f
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 938
    .line 939
    .line 940
    const/4 v9, 0x1

    .line 941
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 942
    .line 943
    .line 944
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 945
    .line 946
    .line 947
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 948
    .line 949
    .line 950
    goto :goto_10

    .line 951
    :cond_11
    move/from16 v1, p1

    .line 952
    .line 953
    move-object/from16 v31, v0

    .line 954
    .line 955
    move/from16 p3, v3

    .line 956
    .line 957
    move-object/from16 v35, v4

    .line 958
    .line 959
    move/from16 v33, v5

    .line 960
    .line 961
    move-object/from16 v36, v7

    .line 962
    .line 963
    move-object v3, v14

    .line 964
    const/4 v0, 0x0

    .line 965
    const/4 v2, 0x0

    .line 966
    const/16 v32, 0x0

    .line 967
    .line 968
    const/16 v37, 0x20

    .line 969
    .line 970
    const/16 v38, 0x2

    .line 971
    .line 972
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 973
    .line 974
    .line 975
    :goto_10
    move-object v14, v3

    .line 976
    move/from16 v1, v30

    .line 977
    .line 978
    move-object/from16 v0, v31

    .line 979
    .line 980
    move-object/from16 v4, v35

    .line 981
    .line 982
    move-object/from16 v7, v36

    .line 983
    .line 984
    move/from16 v3, p3

    .line 985
    .line 986
    goto/16 :goto_5

    .line 987
    .line 988
    :cond_12
    const/16 v32, 0x0

    .line 989
    .line 990
    invoke-static {}, Lbi/o;->z()V

    .line 991
    .line 992
    .line 993
    throw v32

    .line 994
    :cond_13
    move/from16 v1, p1

    .line 995
    .line 996
    const/4 v0, 0x0

    .line 997
    const/16 v33, 0x3

    .line 998
    .line 999
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 1000
    .line 1001
    .line 1002
    const/4 v9, 0x1

    .line 1003
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 1004
    .line 1005
    .line 1006
    goto :goto_11

    .line 1007
    :cond_14
    move v0, v9

    .line 1008
    const/4 v9, 0x1

    .line 1009
    const/16 v33, 0x3

    .line 1010
    .line 1011
    :goto_11
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 1012
    .line 1013
    .line 1014
    invoke-virtual {v8, v9}, Lz0/q;->Y(Z)V

    .line 1015
    .line 1016
    .line 1017
    move/from16 v0, v33

    .line 1018
    .line 1019
    :goto_12
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v2

    .line 1023
    if-eqz v2, :cond_15

    .line 1024
    .line 1025
    new-instance v3, Lw7/e0;

    .line 1026
    .line 1027
    move-object/from16 v4, p0

    .line 1028
    .line 1029
    move/from16 v5, p4

    .line 1030
    .line 1031
    invoke-direct {v3, v4, v1, v0, v5}, Lw7/e0;-><init>(LM0/q;ZII)V

    .line 1032
    .line 1033
    .line 1034
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 1035
    .line 1036
    :cond_15
    return-void
.end method

.method public static final b(Lz0/n;I)V
    .locals 28

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    const v1, -0x334a7492    # -9.518168E7f

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p0

    .line 7
    .line 8
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 22
    .line 23
    .line 24
    move-object v2, v1

    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Landroid/content/Context;

    .line 34
    .line 35
    sget-object v3, LRb/n;->i:Lz0/E1;

    .line 36
    .line 37
    invoke-virtual {v1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, LN8/q;

    .line 42
    .line 43
    invoke-interface {v3}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 48
    .line 49
    const/high16 v5, 0x3f800000    # 1.0f

    .line 50
    .line 51
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    const/16 v5, 0xa

    .line 56
    .line 57
    int-to-float v10, v5

    .line 58
    const/4 v8, 0x0

    .line 59
    const/4 v9, 0x0

    .line 60
    const/4 v7, 0x0

    .line 61
    const/4 v11, 0x7

    .line 62
    invoke-static/range {v6 .. v11}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    sget-object v6, LS/e;->a:LS/e$k;

    .line 67
    .line 68
    sget-object v7, LO0/c$a;->j:LO0/e$b;

    .line 69
    .line 70
    const/4 v8, 0x0

    .line 71
    invoke-static {v6, v7, v1, v8}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    iget-wide v9, v1, Lz0/q;->T:J

    .line 76
    .line 77
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    invoke-virtual {v1}, Lz0/q;->T()Lz0/J0;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    invoke-static {v5, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 90
    .line 91
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 95
    .line 96
    invoke-virtual {v1}, Lz0/q;->G()V

    .line 97
    .line 98
    .line 99
    iget-boolean v11, v1, Lz0/q;->S:Z

    .line 100
    .line 101
    if-eqz v11, :cond_2

    .line 102
    .line 103
    invoke-virtual {v1, v10}, Lz0/q;->H(Loi/a;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_2
    invoke-virtual {v1}, Lz0/q;->r()V

    .line 108
    .line 109
    .line 110
    :goto_1
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 111
    .line 112
    invoke-static {v6, v10, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 113
    .line 114
    .line 115
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 116
    .line 117
    invoke-static {v9, v6, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 125
    .line 126
    invoke-static {v1, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 127
    .line 128
    .line 129
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 130
    .line 131
    invoke-static {v1, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 132
    .line 133
    .line 134
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 135
    .line 136
    invoke-static {v5, v6, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    new-instance v5, Ljava/util/ArrayList;

    .line 140
    .line 141
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 142
    .line 143
    .line 144
    new-instance v6, Ljava/util/ArrayList;

    .line 145
    .line 146
    const/4 v10, 0x1

    .line 147
    invoke-direct {v6, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 148
    .line 149
    .line 150
    if-eqz v3, :cond_3

    .line 151
    .line 152
    new-instance v7, LN8/c;

    .line 153
    .line 154
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 155
    .line 156
    .line 157
    new-instance v9, Ljava/util/ArrayList;

    .line 158
    .line 159
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v9, "NewPlaylistIdeas"

    .line 163
    .line 164
    iput-object v9, v7, LN8/c;->a:Ljava/lang/String;

    .line 165
    .line 166
    iput v8, v7, LN8/c;->b:I

    .line 167
    .line 168
    const-string v9, "Shelf"

    .line 169
    .line 170
    iput-object v9, v7, LN8/c;->c:Ljava/lang/String;

    .line 171
    .line 172
    const/4 v9, 0x0

    .line 173
    iput-object v9, v7, LN8/c;->d:Ljava/lang/String;

    .line 174
    .line 175
    iput v8, v7, LN8/c;->e:I

    .line 176
    .line 177
    iput-object v5, v7, LN8/c;->f:Ljava/util/List;

    .line 178
    .line 179
    iput-object v9, v7, LN8/c;->g:Ljava/lang/Integer;

    .line 180
    .line 181
    iput-object v9, v7, LN8/c;->i:Ljava/util/Map;

    .line 182
    .line 183
    iput-object v9, v7, LN8/c;->j:Ljava/util/Map;

    .line 184
    .line 185
    iput-object v9, v7, LN8/c;->n:Ljava/lang/String;

    .line 186
    .line 187
    iput-object v9, v7, LN8/c;->o:Ljava/lang/String;

    .line 188
    .line 189
    iput-object v6, v7, LN8/c;->k:Ljava/util/List;

    .line 190
    .line 191
    iput-object v9, v7, LN8/c;->p:Ljava/lang/String;

    .line 192
    .line 193
    iput-object v9, v7, LN8/c;->q:Ljava/lang/String;

    .line 194
    .line 195
    iput-boolean v8, v7, LN8/c;->r:Z

    .line 196
    .line 197
    iput-boolean v8, v7, LN8/c;->s:Z

    .line 198
    .line 199
    iput-object v9, v7, LN8/c;->l:LN8/c$d;

    .line 200
    .line 201
    iput-object v9, v7, LN8/c;->m:Ljava/lang/String;

    .line 202
    .line 203
    iput-object v9, v7, LN8/c;->h:Ljava/lang/String;

    .line 204
    .line 205
    iput-object v9, v7, LN8/c;->t:Ljava/lang/String;

    .line 206
    .line 207
    invoke-virtual {v3, v7, v9}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    :cond_3
    sget v6, Lcom/apple/android/music/ui/modal/L;->f:F

    .line 211
    .line 212
    const/4 v7, 0x0

    .line 213
    const/4 v8, 0x0

    .line 214
    const/4 v5, 0x0

    .line 215
    const/16 v9, 0xd

    .line 216
    .line 217
    invoke-static/range {v4 .. v9}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    const v4, 0x7f1407fc

    .line 222
    .line 223
    .line 224
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    const-string v4, "getString(...)"

    .line 229
    .line 230
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 234
    .line 235
    invoke-virtual {v1, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    check-cast v4, Lbc/g;

    .line 240
    .line 241
    iget-object v4, v4, Lbc/g;->u:Lg8/a;

    .line 242
    .line 243
    invoke-virtual {v4, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 244
    .line 245
    .line 246
    move-result-object v22

    .line 247
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 248
    .line 249
    invoke-virtual {v1, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    check-cast v4, Lbc/a;

    .line 254
    .line 255
    iget-wide v4, v4, Lbc/a;->D:J

    .line 256
    .line 257
    const/16 v21, 0x0

    .line 258
    .line 259
    const/16 v24, 0x30

    .line 260
    .line 261
    const-wide/16 v6, 0x0

    .line 262
    .line 263
    const/4 v8, 0x0

    .line 264
    const/4 v9, 0x0

    .line 265
    move v11, v10

    .line 266
    const/4 v10, 0x0

    .line 267
    move v13, v11

    .line 268
    const-wide/16 v11, 0x0

    .line 269
    .line 270
    move v14, v13

    .line 271
    const/4 v13, 0x0

    .line 272
    move v15, v14

    .line 273
    const/4 v14, 0x0

    .line 274
    move/from16 v17, v15

    .line 275
    .line 276
    const-wide/16 v15, 0x0

    .line 277
    .line 278
    move/from16 v18, v17

    .line 279
    .line 280
    const/16 v17, 0x0

    .line 281
    .line 282
    move/from16 v19, v18

    .line 283
    .line 284
    const/16 v18, 0x0

    .line 285
    .line 286
    move/from16 v20, v19

    .line 287
    .line 288
    const/16 v19, 0x0

    .line 289
    .line 290
    move/from16 v23, v20

    .line 291
    .line 292
    const/16 v20, 0x0

    .line 293
    .line 294
    const/16 v25, 0x0

    .line 295
    .line 296
    const v26, 0x1fff8

    .line 297
    .line 298
    .line 299
    move/from16 v27, v23

    .line 300
    .line 301
    move-object/from16 v23, v1

    .line 302
    .line 303
    move/from16 v1, v27

    .line 304
    .line 305
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 306
    .line 307
    .line 308
    move-object/from16 v2, v23

    .line 309
    .line 310
    invoke-virtual {v2, v1}, Lz0/q;->Y(Z)V

    .line 311
    .line 312
    .line 313
    :goto_2
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    if-eqz v1, :cond_4

    .line 318
    .line 319
    new-instance v2, LS/d;

    .line 320
    .line 321
    invoke-direct {v2, v0}, LS/d;-><init>(I)V

    .line 322
    .line 323
    .line 324
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 325
    .line 326
    :cond_4
    return-void
.end method
