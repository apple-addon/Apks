.class public final Lk8/g0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LH0/h;ZLoi/a;LU/L;Loi/a;LO1/f;Lz0/n;I)V
    .locals 46

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v0, p3

    .line 8
    .line 9
    move-object/from16 v10, p4

    .line 10
    .line 11
    move-object/from16 v11, p5

    .line 12
    .line 13
    move/from16 v12, p7

    .line 14
    .line 15
    const-string v4, "clearSelection"

    .line 16
    .line 17
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v4, "listState"

    .line 21
    .line 22
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v4, "onFooterButtonClick"

    .line 26
    .line 27
    invoke-static {v10, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const v4, 0xe63926e

    .line 31
    .line 32
    .line 33
    move-object/from16 v5, p6

    .line 34
    .line 35
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    and-int/lit8 v4, v12, 0x6

    .line 40
    .line 41
    if-nez v4, :cond_1

    .line 42
    .line 43
    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_0

    .line 48
    .line 49
    const/4 v4, 0x4

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const/4 v4, 0x2

    .line 52
    :goto_0
    or-int/2addr v4, v12

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    move v4, v12

    .line 55
    :goto_1
    and-int/lit8 v6, v12, 0x30

    .line 56
    .line 57
    if-nez v6, :cond_3

    .line 58
    .line 59
    invoke-virtual {v7, v2}, Lz0/q;->c(Z)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_2

    .line 64
    .line 65
    const/16 v6, 0x20

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    const/16 v6, 0x10

    .line 69
    .line 70
    :goto_2
    or-int/2addr v4, v6

    .line 71
    :cond_3
    and-int/lit16 v6, v12, 0x180

    .line 72
    .line 73
    if-nez v6, :cond_5

    .line 74
    .line 75
    invoke-virtual {v7, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    if-eqz v6, :cond_4

    .line 80
    .line 81
    const/16 v6, 0x100

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_4
    const/16 v6, 0x80

    .line 85
    .line 86
    :goto_3
    or-int/2addr v4, v6

    .line 87
    :cond_5
    and-int/lit16 v6, v12, 0xc00

    .line 88
    .line 89
    if-nez v6, :cond_7

    .line 90
    .line 91
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-eqz v6, :cond_6

    .line 96
    .line 97
    const/16 v6, 0x800

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_6
    const/16 v6, 0x400

    .line 101
    .line 102
    :goto_4
    or-int/2addr v4, v6

    .line 103
    :cond_7
    and-int/lit16 v6, v12, 0x6000

    .line 104
    .line 105
    if-nez v6, :cond_9

    .line 106
    .line 107
    invoke-virtual {v7, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v6

    .line 111
    if-eqz v6, :cond_8

    .line 112
    .line 113
    const/16 v6, 0x4000

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_8
    const/16 v6, 0x2000

    .line 117
    .line 118
    :goto_5
    or-int/2addr v4, v6

    .line 119
    :cond_9
    const/high16 v6, 0x30000

    .line 120
    .line 121
    and-int/2addr v6, v12

    .line 122
    if-nez v6, :cond_b

    .line 123
    .line 124
    invoke-virtual {v7, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    if-eqz v6, :cond_a

    .line 129
    .line 130
    const/high16 v6, 0x20000

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_a
    const/high16 v6, 0x10000

    .line 134
    .line 135
    :goto_6
    or-int/2addr v4, v6

    .line 136
    :cond_b
    const v6, 0x12493

    .line 137
    .line 138
    .line 139
    and-int/2addr v6, v4

    .line 140
    const v8, 0x12492

    .line 141
    .line 142
    .line 143
    if-ne v6, v8, :cond_d

    .line 144
    .line 145
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    if-nez v6, :cond_c

    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_c
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 153
    .line 154
    .line 155
    goto/16 :goto_c

    .line 156
    .line 157
    :cond_d
    :goto_7
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 158
    .line 159
    const-string v8, "concert_hub_date_bottom_sheet"

    .line 160
    .line 161
    invoke-static {v6, v8, v7}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 162
    .line 163
    .line 164
    move-result-object v8

    .line 165
    const/4 v9, 0x1

    .line 166
    const/4 v13, 0x0

    .line 167
    if-eqz v11, :cond_e

    .line 168
    .line 169
    iget v14, v11, LO1/f;->a:F

    .line 170
    .line 171
    invoke-static {v8, v13, v14, v9}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    :cond_e
    sget-object v14, LS/e;->c:LS/e$l;

    .line 176
    .line 177
    sget-object v15, LO0/c$a;->m:LO0/e$a;

    .line 178
    .line 179
    const/4 v9, 0x0

    .line 180
    invoke-static {v14, v15, v7, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 181
    .line 182
    .line 183
    move-result-object v14

    .line 184
    iget-wide v9, v7, Lz0/q;->T:J

    .line 185
    .line 186
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 187
    .line 188
    .line 189
    move-result v9

    .line 190
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 191
    .line 192
    .line 193
    move-result-object v10

    .line 194
    invoke-static {v8, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 199
    .line 200
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    .line 202
    .line 203
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 204
    .line 205
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 206
    .line 207
    .line 208
    iget-boolean v5, v7, Lz0/q;->S:Z

    .line 209
    .line 210
    if-eqz v5, :cond_f

    .line 211
    .line 212
    invoke-virtual {v7, v15}, Lz0/q;->H(Loi/a;)V

    .line 213
    .line 214
    .line 215
    goto :goto_8

    .line 216
    :cond_f
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 217
    .line 218
    .line 219
    :goto_8
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 220
    .line 221
    invoke-static {v14, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 222
    .line 223
    .line 224
    sget-object v14, Lo1/g$a;->e:Lo1/g$a$e;

    .line 225
    .line 226
    invoke-static {v10, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 227
    .line 228
    .line 229
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 230
    .line 231
    .line 232
    move-result-object v9

    .line 233
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 234
    .line 235
    invoke-static {v7, v9, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 236
    .line 237
    .line 238
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 239
    .line 240
    invoke-static {v7, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 241
    .line 242
    .line 243
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 244
    .line 245
    invoke-static {v8, v13, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 246
    .line 247
    .line 248
    const/high16 v8, 0x3f800000    # 1.0f

    .line 249
    .line 250
    invoke-static {v6, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    sget-object v11, LRb/n;->c:Lz0/E1;

    .line 255
    .line 256
    invoke-virtual {v7, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v18

    .line 260
    move-object/from16 v8, v18

    .line 261
    .line 262
    check-cast v8, Lbc/l;

    .line 263
    .line 264
    iget v8, v8, Lbc/l;->b:F

    .line 265
    .line 266
    const/4 v3, 0x2

    .line 267
    const/4 v12, 0x0

    .line 268
    invoke-static {v2, v8, v12, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 273
    .line 274
    const/4 v8, 0x0

    .line 275
    invoke-static {v3, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 276
    .line 277
    .line 278
    move-result-object v12

    .line 279
    move-object/from16 v38, v3

    .line 280
    .line 281
    move v8, v4

    .line 282
    iget-wide v3, v7, Lz0/q;->T:J

    .line 283
    .line 284
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 285
    .line 286
    .line 287
    move-result v3

    .line 288
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    invoke-static {v2, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 297
    .line 298
    .line 299
    move/from16 v39, v8

    .line 300
    .line 301
    iget-boolean v8, v7, Lz0/q;->S:Z

    .line 302
    .line 303
    if-eqz v8, :cond_10

    .line 304
    .line 305
    invoke-virtual {v7, v15}, Lz0/q;->H(Loi/a;)V

    .line 306
    .line 307
    .line 308
    goto :goto_9

    .line 309
    :cond_10
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 310
    .line 311
    .line 312
    :goto_9
    invoke-static {v12, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 313
    .line 314
    .line 315
    invoke-static {v4, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 316
    .line 317
    .line 318
    invoke-static {v3, v7, v10, v7, v9}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 319
    .line 320
    .line 321
    invoke-static {v2, v13, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 322
    .line 323
    .line 324
    sget-object v2, LS/q;->a:LS/q;

    .line 325
    .line 326
    const v3, -0x299ee632

    .line 327
    .line 328
    .line 329
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v3

    .line 336
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 337
    .line 338
    if-ne v3, v4, :cond_11

    .line 339
    .line 340
    new-instance v3, LI/Q;

    .line 341
    .line 342
    const/16 v8, 0xa

    .line 343
    .line 344
    invoke-direct {v3, v0, v8}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 345
    .line 346
    .line 347
    invoke-static {v3}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 348
    .line 349
    .line 350
    move-result-object v3

    .line 351
    invoke-virtual {v7, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    :cond_11
    check-cast v3, Lz0/D1;

    .line 355
    .line 356
    const/4 v8, 0x0

    .line 357
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 358
    .line 359
    .line 360
    sget-object v8, LO0/c$a;->e:LO0/e;

    .line 361
    .line 362
    invoke-virtual {v2, v6, v8}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 363
    .line 364
    .line 365
    move-result-object v8

    .line 366
    const v12, -0x299ea830

    .line 367
    .line 368
    .line 369
    invoke-virtual {v7, v12}, Lz0/q;->P(I)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v12

    .line 376
    if-ne v12, v4, :cond_12

    .line 377
    .line 378
    new-instance v12, LSb/N2;

    .line 379
    .line 380
    const/4 v4, 0x6

    .line 381
    invoke-direct {v12, v3, v4}, LSb/N2;-><init>(Ljava/lang/Object;I)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v7, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 385
    .line 386
    .line 387
    :cond_12
    check-cast v12, Loi/l;

    .line 388
    .line 389
    const/4 v3, 0x0

    .line 390
    invoke-virtual {v7, v3}, Lz0/q;->Y(Z)V

    .line 391
    .line 392
    .line 393
    invoke-static {v8, v12}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 394
    .line 395
    .line 396
    move-result-object v4

    .line 397
    const v8, 0x7f1403b0

    .line 398
    .line 399
    .line 400
    invoke-static {v7, v8}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v8

    .line 404
    sget-object v12, LRb/n;->e:Lz0/E1;

    .line 405
    .line 406
    invoke-virtual {v7, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v12

    .line 410
    check-cast v12, Lbc/g;

    .line 411
    .line 412
    iget-object v12, v12, Lbc/g;->m:Lg8/a;

    .line 413
    .line 414
    invoke-virtual {v12, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 415
    .line 416
    .line 417
    move-result-object v33

    .line 418
    sget-object v12, LRb/n;->d:Lz0/E1;

    .line 419
    .line 420
    invoke-virtual {v7, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v12

    .line 424
    check-cast v12, Lbc/a;

    .line 425
    .line 426
    move-object/from16 v16, v4

    .line 427
    .line 428
    iget-wide v3, v12, Lbc/a;->z:J

    .line 429
    .line 430
    new-instance v12, LK1/h;

    .line 431
    .line 432
    const/4 v0, 0x3

    .line 433
    invoke-direct {v12, v0}, LK1/h;-><init>(I)V

    .line 434
    .line 435
    .line 436
    const/16 v32, 0x0

    .line 437
    .line 438
    const/16 v35, 0x0

    .line 439
    .line 440
    const/4 v0, 0x0

    .line 441
    const-wide/16 v17, 0x0

    .line 442
    .line 443
    const/16 v19, 0x0

    .line 444
    .line 445
    const/16 v20, 0x0

    .line 446
    .line 447
    const/16 v21, 0x0

    .line 448
    .line 449
    const-wide/16 v22, 0x0

    .line 450
    .line 451
    const/16 v24, 0x0

    .line 452
    .line 453
    const-wide/16 v26, 0x0

    .line 454
    .line 455
    const/16 v28, 0x0

    .line 456
    .line 457
    const/16 v29, 0x0

    .line 458
    .line 459
    const/16 v30, 0x0

    .line 460
    .line 461
    const/16 v31, 0x0

    .line 462
    .line 463
    const/16 v36, 0x0

    .line 464
    .line 465
    const v37, 0x1fbf8

    .line 466
    .line 467
    .line 468
    move-object/from16 v34, v7

    .line 469
    .line 470
    move-object/from16 v25, v12

    .line 471
    .line 472
    move v12, v0

    .line 473
    move-object v0, v15

    .line 474
    move-object/from16 v43, v13

    .line 475
    .line 476
    move-object v13, v8

    .line 477
    move-wide/from16 v44, v3

    .line 478
    .line 479
    move-object/from16 v4, v43

    .line 480
    .line 481
    move-object v3, v14

    .line 482
    move-object/from16 v14, v16

    .line 483
    .line 484
    move-wide/from16 v15, v44

    .line 485
    .line 486
    invoke-static/range {v13 .. v37}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 487
    .line 488
    .line 489
    const v8, 0x7f140300

    .line 490
    .line 491
    .line 492
    invoke-static {v7, v8}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v8

    .line 496
    sget-object v13, LO0/c$a;->f:LO0/e;

    .line 497
    .line 498
    invoke-virtual {v2, v6, v13}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 499
    .line 500
    .line 501
    move-result-object v2

    .line 502
    if-eqz p1, :cond_13

    .line 503
    .line 504
    const/high16 v13, 0x3f800000    # 1.0f

    .line 505
    .line 506
    goto :goto_a

    .line 507
    :cond_13
    move v13, v12

    .line 508
    :goto_a
    invoke-static {v2, v13}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 509
    .line 510
    .line 511
    move-result-object v2

    .line 512
    move/from16 v12, v39

    .line 513
    .line 514
    and-int/lit16 v13, v12, 0x380

    .line 515
    .line 516
    or-int/lit8 v13, v13, 0x30

    .line 517
    .line 518
    move-object v14, v9

    .line 519
    const/4 v9, 0x0

    .line 520
    move-object v15, v4

    .line 521
    const/4 v4, 0x0

    .line 522
    move-object/from16 v39, v6

    .line 523
    .line 524
    move-object v6, v2

    .line 525
    move-object/from16 v2, v39

    .line 526
    .line 527
    move/from16 v39, v12

    .line 528
    .line 529
    move-object/from16 v40, v14

    .line 530
    .line 531
    move-object/from16 v41, v15

    .line 532
    .line 533
    move-object/from16 v42, v38

    .line 534
    .line 535
    const/4 v12, 0x1

    .line 536
    move-object v15, v3

    .line 537
    move-object v14, v5

    .line 538
    move-object v3, v8

    .line 539
    move v8, v13

    .line 540
    const/4 v13, 0x0

    .line 541
    move-object/from16 v5, p2

    .line 542
    .line 543
    invoke-static/range {v3 .. v9}, Lk8/u0;->a(Ljava/lang/String;ZLoi/a;LO0/i;Lz0/n;II)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v7, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v3

    .line 553
    check-cast v3, Lbc/l;

    .line 554
    .line 555
    iget v3, v3, Lbc/l;->G:F

    .line 556
    .line 557
    invoke-static {v2, v3}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 558
    .line 559
    .line 560
    move-result-object v2

    .line 561
    move-object/from16 v3, v42

    .line 562
    .line 563
    invoke-static {v3, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 564
    .line 565
    .line 566
    move-result-object v3

    .line 567
    iget-wide v4, v7, Lz0/q;->T:J

    .line 568
    .line 569
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 570
    .line 571
    .line 572
    move-result v4

    .line 573
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 574
    .line 575
    .line 576
    move-result-object v5

    .line 577
    invoke-static {v2, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 578
    .line 579
    .line 580
    move-result-object v2

    .line 581
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 582
    .line 583
    .line 584
    iget-boolean v6, v7, Lz0/q;->S:Z

    .line 585
    .line 586
    if-eqz v6, :cond_14

    .line 587
    .line 588
    invoke-virtual {v7, v0}, Lz0/q;->H(Loi/a;)V

    .line 589
    .line 590
    .line 591
    goto :goto_b

    .line 592
    :cond_14
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 593
    .line 594
    .line 595
    :goto_b
    invoke-static {v3, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 596
    .line 597
    .line 598
    invoke-static {v5, v15, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 599
    .line 600
    .line 601
    move-object/from16 v14, v40

    .line 602
    .line 603
    invoke-static {v4, v7, v10, v7, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 604
    .line 605
    .line 606
    move-object/from16 v15, v41

    .line 607
    .line 608
    invoke-static {v2, v15, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 609
    .line 610
    .line 611
    and-int/lit8 v0, v39, 0xe

    .line 612
    .line 613
    invoke-static {v0, v1, v7, v12}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 614
    .line 615
    .line 616
    const v0, 0x7f1409e3

    .line 617
    .line 618
    .line 619
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v0

    .line 623
    shr-int/lit8 v2, v39, 0x9

    .line 624
    .line 625
    and-int/lit8 v2, v2, 0x70

    .line 626
    .line 627
    move-object/from16 v10, p4

    .line 628
    .line 629
    invoke-static {v0, v10, v7, v2}, Lcom/apple/android/music/ui/modal/D0;->a(Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 630
    .line 631
    .line 632
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 633
    .line 634
    .line 635
    :goto_c
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 636
    .line 637
    .line 638
    move-result-object v8

    .line 639
    if-eqz v8, :cond_15

    .line 640
    .line 641
    new-instance v0, Lk8/f0;

    .line 642
    .line 643
    move/from16 v2, p1

    .line 644
    .line 645
    move-object/from16 v3, p2

    .line 646
    .line 647
    move-object/from16 v4, p3

    .line 648
    .line 649
    move-object/from16 v6, p5

    .line 650
    .line 651
    move/from16 v7, p7

    .line 652
    .line 653
    move-object v5, v10

    .line 654
    invoke-direct/range {v0 .. v7}, Lk8/f0;-><init>(LH0/h;ZLoi/a;LU/L;Loi/a;LO1/f;I)V

    .line 655
    .line 656
    .line 657
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 658
    .line 659
    :cond_15
    return-void
.end method
