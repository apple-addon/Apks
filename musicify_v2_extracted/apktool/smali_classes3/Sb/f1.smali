.class public final LSb/f1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSb/f1$a;
    }
.end annotation


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;I)V
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p5

    .line 10
    .line 11
    const/16 v6, 0x30

    .line 12
    .line 13
    const v7, 0x416528a9

    .line 14
    .line 15
    .line 16
    move-object/from16 v8, p4

    .line 17
    .line 18
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v12

    .line 22
    and-int/lit8 v7, v4, 0x6

    .line 23
    .line 24
    if-nez v7, :cond_1

    .line 25
    .line 26
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    if-eqz v7, :cond_0

    .line 31
    .line 32
    const/4 v7, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v7, 0x2

    .line 35
    :goto_0
    or-int/2addr v7, v4

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v7, v4

    .line 38
    :goto_1
    and-int/lit8 v8, v4, 0x30

    .line 39
    .line 40
    if-nez v8, :cond_3

    .line 41
    .line 42
    invoke-virtual {v12, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    if-eqz v8, :cond_2

    .line 47
    .line 48
    const/16 v8, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v8, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr v7, v8

    .line 54
    :cond_3
    and-int/lit16 v8, v4, 0x180

    .line 55
    .line 56
    if-nez v8, :cond_5

    .line 57
    .line 58
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_4

    .line 63
    .line 64
    const/16 v8, 0x100

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v8, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v7, v8

    .line 70
    :cond_5
    and-int/lit16 v8, v4, 0xc00

    .line 71
    .line 72
    if-nez v8, :cond_7

    .line 73
    .line 74
    invoke-virtual {v12, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_6

    .line 79
    .line 80
    const/16 v8, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v8, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v7, v8

    .line 86
    :cond_7
    and-int/lit16 v8, v7, 0x493

    .line 87
    .line 88
    const/16 v9, 0x492

    .line 89
    .line 90
    if-ne v8, v9, :cond_9

    .line 91
    .line 92
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-nez v8, :cond_8

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_8
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 100
    .line 101
    .line 102
    goto/16 :goto_a

    .line 103
    .line 104
    :cond_9
    :goto_5
    const/high16 v8, 0x3f800000    # 1.0f

    .line 105
    .line 106
    invoke-static {v1, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    sget-object v9, LO0/c$a;->e:LO0/e;

    .line 111
    .line 112
    const/4 v10, 0x0

    .line 113
    invoke-static {v9, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    iget-wide v13, v12, Lz0/q;->T:J

    .line 118
    .line 119
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 120
    .line 121
    .line 122
    move-result v11

    .line 123
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 124
    .line 125
    .line 126
    move-result-object v13

    .line 127
    invoke-static {v8, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 132
    .line 133
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 137
    .line 138
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 139
    .line 140
    .line 141
    iget-boolean v15, v12, Lz0/q;->S:Z

    .line 142
    .line 143
    if-eqz v15, :cond_a

    .line 144
    .line 145
    invoke-virtual {v12, v14}, Lz0/q;->H(Loi/a;)V

    .line 146
    .line 147
    .line 148
    goto :goto_6

    .line 149
    :cond_a
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 150
    .line 151
    .line 152
    :goto_6
    sget-object v15, Lo1/g$a;->f:Lo1/g$a$c;

    .line 153
    .line 154
    invoke-static {v9, v15, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 155
    .line 156
    .line 157
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 158
    .line 159
    invoke-static {v13, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v11

    .line 166
    sget-object v13, Lo1/g$a;->g:Lo1/g$a$b;

    .line 167
    .line 168
    invoke-static {v12, v11, v13}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 169
    .line 170
    .line 171
    sget-object v11, Lo1/g$a;->h:Lo1/g$a$a;

    .line 172
    .line 173
    invoke-static {v12, v11}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 174
    .line 175
    .line 176
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 177
    .line 178
    invoke-static {v8, v10, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 179
    .line 180
    .line 181
    sget-object v8, LO0/c$a;->n:LO0/e$a;

    .line 182
    .line 183
    move/from16 v16, v7

    .line 184
    .line 185
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 186
    .line 187
    sget-object v5, LS/e;->c:LS/e$l;

    .line 188
    .line 189
    invoke-static {v5, v8, v12, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    move v8, v6

    .line 194
    move-object/from16 v18, v7

    .line 195
    .line 196
    iget-wide v6, v12, Lz0/q;->T:J

    .line 197
    .line 198
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 203
    .line 204
    .line 205
    move-result-object v7

    .line 206
    move/from16 v19, v8

    .line 207
    .line 208
    move-object/from16 v8, v18

    .line 209
    .line 210
    invoke-static {v8, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 215
    .line 216
    .line 217
    iget-boolean v1, v12, Lz0/q;->S:Z

    .line 218
    .line 219
    if-eqz v1, :cond_b

    .line 220
    .line 221
    invoke-virtual {v12, v14}, Lz0/q;->H(Loi/a;)V

    .line 222
    .line 223
    .line 224
    goto :goto_7

    .line 225
    :cond_b
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 226
    .line 227
    .line 228
    :goto_7
    invoke-static {v5, v15, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 229
    .line 230
    .line 231
    invoke-static {v7, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 232
    .line 233
    .line 234
    invoke-static {v6, v12, v13, v12, v11}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 235
    .line 236
    .line 237
    invoke-static {v0, v10, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 238
    .line 239
    .line 240
    const v0, 0x22afaef7

    .line 241
    .line 242
    .line 243
    invoke-virtual {v12, v0}, Lz0/q;->P(I)V

    .line 244
    .line 245
    .line 246
    const v0, 0x3f333333    # 0.7f

    .line 247
    .line 248
    .line 249
    if-eqz v2, :cond_c

    .line 250
    .line 251
    sget v1, LSb/g1;->a:F

    .line 252
    .line 253
    invoke-static {v8, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 254
    .line 255
    .line 256
    move-result-object v20

    .line 257
    sget v24, LSb/g1;->a:F

    .line 258
    .line 259
    const/16 v22, 0x0

    .line 260
    .line 261
    const/16 v23, 0x0

    .line 262
    .line 263
    const/16 v21, 0x0

    .line 264
    .line 265
    const/16 v25, 0x7

    .line 266
    .line 267
    invoke-static/range {v20 .. v25}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 272
    .line 273
    invoke-virtual {v12, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    check-cast v5, Lbc/a;

    .line 278
    .line 279
    iget-wide v5, v5, Lbc/a;->z:J

    .line 280
    .line 281
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 282
    .line 283
    invoke-virtual {v12, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v7

    .line 287
    check-cast v7, Lbc/g;

    .line 288
    .line 289
    iget-object v7, v7, Lbc/g;->f:Lg8/a;

    .line 290
    .line 291
    invoke-virtual {v7, v12}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 292
    .line 293
    .line 294
    move-result-object v22

    .line 295
    new-instance v14, LK1/h;

    .line 296
    .line 297
    const/4 v7, 0x3

    .line 298
    invoke-direct {v14, v7}, LK1/h;-><init>(I)V

    .line 299
    .line 300
    .line 301
    shr-int/lit8 v9, v16, 0x3

    .line 302
    .line 303
    and-int/lit8 v9, v9, 0xe

    .line 304
    .line 305
    or-int/lit8 v24, v9, 0x30

    .line 306
    .line 307
    const/16 v20, 0x0

    .line 308
    .line 309
    const/16 v21, 0x0

    .line 310
    .line 311
    move-wide v4, v5

    .line 312
    move/from16 v17, v7

    .line 313
    .line 314
    const-wide/16 v6, 0x0

    .line 315
    .line 316
    move-object/from16 v18, v8

    .line 317
    .line 318
    const/4 v8, 0x0

    .line 319
    const/4 v9, 0x0

    .line 320
    const/4 v10, 0x0

    .line 321
    move-object/from16 v23, v12

    .line 322
    .line 323
    const-wide/16 v11, 0x0

    .line 324
    .line 325
    const/4 v13, 0x0

    .line 326
    move/from16 v25, v16

    .line 327
    .line 328
    const-wide/16 v15, 0x0

    .line 329
    .line 330
    move/from16 v26, v17

    .line 331
    .line 332
    const/16 v17, 0x0

    .line 333
    .line 334
    move-object/from16 v27, v18

    .line 335
    .line 336
    const/16 v18, 0x0

    .line 337
    .line 338
    move/from16 v28, v19

    .line 339
    .line 340
    const/16 v19, 0x0

    .line 341
    .line 342
    move/from16 v29, v25

    .line 343
    .line 344
    const/16 v25, 0x0

    .line 345
    .line 346
    move/from16 v30, v26

    .line 347
    .line 348
    const v26, 0x1fbf8

    .line 349
    .line 350
    .line 351
    move-object v3, v1

    .line 352
    move-object/from16 v31, v27

    .line 353
    .line 354
    const/4 v1, 0x0

    .line 355
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 356
    .line 357
    .line 358
    move-object/from16 v12, v23

    .line 359
    .line 360
    goto :goto_8

    .line 361
    :cond_c
    move-object/from16 v31, v8

    .line 362
    .line 363
    move/from16 v29, v16

    .line 364
    .line 365
    move/from16 v28, v19

    .line 366
    .line 367
    const/4 v1, 0x0

    .line 368
    :goto_8
    invoke-virtual {v12, v1}, Lz0/q;->Y(Z)V

    .line 369
    .line 370
    .line 371
    const v2, 0x22afee22

    .line 372
    .line 373
    .line 374
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 375
    .line 376
    .line 377
    if-eqz p2, :cond_d

    .line 378
    .line 379
    sget v2, LSb/g1;->a:F

    .line 380
    .line 381
    move-object/from16 v2, v31

    .line 382
    .line 383
    invoke-static {v2, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 388
    .line 389
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    check-cast v0, Lbc/a;

    .line 394
    .line 395
    iget-wide v4, v0, Lbc/a;->A:J

    .line 396
    .line 397
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 398
    .line 399
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    check-cast v0, Lbc/g;

    .line 404
    .line 405
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 406
    .line 407
    invoke-virtual {v0, v12}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 408
    .line 409
    .line 410
    move-result-object v22

    .line 411
    new-instance v14, LK1/h;

    .line 412
    .line 413
    const/4 v7, 0x3

    .line 414
    invoke-direct {v14, v7}, LK1/h;-><init>(I)V

    .line 415
    .line 416
    .line 417
    shr-int/lit8 v0, v29, 0x6

    .line 418
    .line 419
    and-int/lit8 v0, v0, 0xe

    .line 420
    .line 421
    or-int/lit8 v24, v0, 0x30

    .line 422
    .line 423
    const/16 v20, 0x0

    .line 424
    .line 425
    const/16 v21, 0x0

    .line 426
    .line 427
    const-wide/16 v6, 0x0

    .line 428
    .line 429
    const/4 v8, 0x0

    .line 430
    const/4 v9, 0x0

    .line 431
    const/4 v10, 0x0

    .line 432
    move-object/from16 v23, v12

    .line 433
    .line 434
    const-wide/16 v11, 0x0

    .line 435
    .line 436
    const/4 v13, 0x0

    .line 437
    const-wide/16 v15, 0x0

    .line 438
    .line 439
    const/16 v17, 0x0

    .line 440
    .line 441
    const/16 v18, 0x0

    .line 442
    .line 443
    const/16 v19, 0x0

    .line 444
    .line 445
    const/16 v25, 0x0

    .line 446
    .line 447
    const v26, 0x1fbf8

    .line 448
    .line 449
    .line 450
    move-object/from16 v27, v2

    .line 451
    .line 452
    move-object/from16 v2, p2

    .line 453
    .line 454
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 455
    .line 456
    .line 457
    move-object/from16 v12, v23

    .line 458
    .line 459
    goto :goto_9

    .line 460
    :cond_d
    move-object/from16 v27, v31

    .line 461
    .line 462
    :goto_9
    invoke-virtual {v12, v1}, Lz0/q;->Y(Z)V

    .line 463
    .line 464
    .line 465
    const v0, 0x22b02840

    .line 466
    .line 467
    .line 468
    invoke-virtual {v12, v0}, Lz0/q;->P(I)V

    .line 469
    .line 470
    .line 471
    if-eqz p3, :cond_e

    .line 472
    .line 473
    sget v18, LSb/g1;->b:F

    .line 474
    .line 475
    const/16 v19, 0x0

    .line 476
    .line 477
    const/16 v20, 0x0

    .line 478
    .line 479
    const/16 v17, 0x0

    .line 480
    .line 481
    const/16 v21, 0xd

    .line 482
    .line 483
    move-object/from16 v16, v27

    .line 484
    .line 485
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 486
    .line 487
    .line 488
    move-result-object v3

    .line 489
    sget-object v0, LRb/n;->f:Lz0/E1;

    .line 490
    .line 491
    invoke-virtual {v12, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    check-cast v0, Lbc/f;

    .line 496
    .line 497
    iget-object v5, v0, Lbc/f;->h:La0/g;

    .line 498
    .line 499
    sget-object v0, Lw0/C;->a:LS/T0;

    .line 500
    .line 501
    const v0, 0x7f060439

    .line 502
    .line 503
    .line 504
    invoke-static {v12, v0}, Lu1/a;->a(Lz0/n;I)J

    .line 505
    .line 506
    .line 507
    move-result-wide v8

    .line 508
    move-object/from16 v23, v12

    .line 509
    .line 510
    const-wide/16 v12, 0x0

    .line 511
    .line 512
    const-wide/16 v14, 0x0

    .line 513
    .line 514
    const-wide/16 v10, 0x0

    .line 515
    .line 516
    const/16 v17, 0xe

    .line 517
    .line 518
    move-object/from16 v16, v23

    .line 519
    .line 520
    invoke-static/range {v8 .. v17}, Lw0/C;->a(JJJJLz0/n;I)Lw0/B;

    .line 521
    .line 522
    .line 523
    move-result-object v6

    .line 524
    sget-object v11, LSb/f0;->a:LH0/h;

    .line 525
    .line 526
    shr-int/lit8 v0, v29, 0x9

    .line 527
    .line 528
    and-int/lit8 v0, v0, 0xe

    .line 529
    .line 530
    const v2, 0x30000030

    .line 531
    .line 532
    .line 533
    or-int v13, v0, v2

    .line 534
    .line 535
    const/4 v9, 0x0

    .line 536
    const/4 v10, 0x0

    .line 537
    const/4 v4, 0x0

    .line 538
    const/4 v7, 0x0

    .line 539
    const/4 v8, 0x0

    .line 540
    const/16 v14, 0x1e4

    .line 541
    .line 542
    move-object/from16 v2, p3

    .line 543
    .line 544
    move-object/from16 v12, v23

    .line 545
    .line 546
    invoke-static/range {v2 .. v14}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 547
    .line 548
    .line 549
    :cond_e
    const/4 v0, 0x1

    .line 550
    invoke-static {v12, v1, v0, v0}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 551
    .line 552
    .line 553
    :goto_a
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 554
    .line 555
    .line 556
    move-result-object v7

    .line 557
    if-eqz v7, :cond_f

    .line 558
    .line 559
    new-instance v0, LSb/d1;

    .line 560
    .line 561
    const/4 v6, 0x0

    .line 562
    move-object/from16 v1, p0

    .line 563
    .line 564
    move-object/from16 v2, p1

    .line 565
    .line 566
    move-object/from16 v3, p2

    .line 567
    .line 568
    move-object/from16 v4, p3

    .line 569
    .line 570
    move/from16 v5, p5

    .line 571
    .line 572
    invoke-direct/range {v0 .. v6}, LSb/d1;-><init>(LO0/i;Ljava/lang/Object;Ljava/lang/Object;Loi/a;II)V

    .line 573
    .line 574
    .line 575
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 576
    .line 577
    :cond_f
    return-void
.end method

.method public static final b(LO0/i;Ljava/util/List;Loi/a;Lz0/n;I)V
    .locals 11

    .line 1
    const v0, 0x7b10c0af

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p3, p4, 0x6

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-nez p3, :cond_1

    .line 12
    .line 13
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    const/4 p3, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move p3, v0

    .line 22
    :goto_0
    or-int/2addr p3, p4

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move p3, p4

    .line 25
    :goto_1
    and-int/lit8 v1, p4, 0x30

    .line 26
    .line 27
    if-nez v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v1, 0x10

    .line 39
    .line 40
    :goto_2
    or-int/2addr p3, v1

    .line 41
    :cond_3
    and-int/lit16 v1, p4, 0x180

    .line 42
    .line 43
    if-nez v1, :cond_5

    .line 44
    .line 45
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    const/16 v1, 0x100

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v1, 0x80

    .line 55
    .line 56
    :goto_3
    or-int/2addr p3, v1

    .line 57
    :cond_5
    and-int/lit16 v1, p3, 0x93

    .line 58
    .line 59
    const/16 v2, 0x92

    .line 60
    .line 61
    if-ne v1, v2, :cond_7

    .line 62
    .line 63
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_6

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_6
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 71
    .line 72
    .line 73
    move-object v1, p0

    .line 74
    goto/16 :goto_16

    .line 75
    .line 76
    :cond_7
    :goto_4
    const/4 v1, 0x0

    .line 77
    if-eqz p1, :cond_8

    .line 78
    .line 79
    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Error;

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_8
    move-object v2, v1

    .line 87
    :goto_5
    if-eqz v2, :cond_9

    .line 88
    .line 89
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    goto :goto_6

    .line 94
    :cond_9
    move-object v2, v1

    .line 95
    :goto_6
    if-nez v2, :cond_a

    .line 96
    .line 97
    goto :goto_7

    .line 98
    :cond_a
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    const/16 v4, 0x1f4

    .line 103
    .line 104
    if-eq v3, v4, :cond_10

    .line 105
    .line 106
    :goto_7
    if-nez v2, :cond_b

    .line 107
    .line 108
    goto :goto_8

    .line 109
    :cond_b
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    const/16 v4, 0x198

    .line 114
    .line 115
    if-eq v3, v4, :cond_10

    .line 116
    .line 117
    :goto_8
    if-nez v2, :cond_c

    .line 118
    .line 119
    goto :goto_9

    .line 120
    :cond_c
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    const/16 v3, 0x1f8

    .line 125
    .line 126
    if-ne v2, v3, :cond_d

    .line 127
    .line 128
    goto :goto_a

    .line 129
    :cond_d
    :goto_9
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 134
    .line 135
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    invoke-static {v3}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-virtual {v3, v4}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-eqz v2, :cond_f

    .line 159
    .line 160
    if-nez v3, :cond_e

    .line 161
    .line 162
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    invoke-static {}, Lgc/d;->g()Z

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-eqz v2, :cond_f

    .line 174
    .line 175
    :cond_e
    sget-object v2, LSb/h1;->FAIL_RETRY_SUGGESTED:LSb/h1;

    .line 176
    .line 177
    goto :goto_b

    .line 178
    :cond_f
    sget-object v2, LSb/h1;->NETWORK_FAIL:LSb/h1;

    .line 179
    .line 180
    goto :goto_b

    .line 181
    :cond_10
    :goto_a
    sget-object v2, LSb/h1;->FAIL_RETRY_SUGGESTED:LSb/h1;

    .line 182
    .line 183
    :goto_b
    sget-object v3, LSb/h1;->FAIL_RETRY_SUGGESTED:LSb/h1;

    .line 184
    .line 185
    const/4 v4, 0x0

    .line 186
    const/4 v6, 0x1

    .line 187
    if-ne v2, v3, :cond_11

    .line 188
    .line 189
    move v3, v6

    .line 190
    goto :goto_c

    .line 191
    :cond_11
    move v3, v4

    .line 192
    :goto_c
    const v7, -0x774f9b48

    .line 193
    .line 194
    .line 195
    invoke-virtual {v5, v7}, Lz0/q;->P(I)V

    .line 196
    .line 197
    .line 198
    sget-object v7, LSb/f1$a;->a:[I

    .line 199
    .line 200
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 201
    .line 202
    .line 203
    move-result v8

    .line 204
    aget v8, v7, v8

    .line 205
    .line 206
    if-eq v8, v6, :cond_15

    .line 207
    .line 208
    if-ne v8, v0, :cond_14

    .line 209
    .line 210
    const v8, -0x721906d3

    .line 211
    .line 212
    .line 213
    invoke-virtual {v5, v8}, Lz0/q;->P(I)V

    .line 214
    .line 215
    .line 216
    const v8, -0xbf0491d

    .line 217
    .line 218
    .line 219
    invoke-virtual {v5, v8}, Lz0/q;->P(I)V

    .line 220
    .line 221
    .line 222
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    sget-object v9, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 227
    .line 228
    invoke-virtual {v5, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v10

    .line 232
    check-cast v10, Landroid/content/Context;

    .line 233
    .line 234
    invoke-virtual {v8, v10}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 235
    .line 236
    .line 237
    move-result v8

    .line 238
    if-nez v8, :cond_12

    .line 239
    .line 240
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 241
    .line 242
    .line 243
    move-result-object v8

    .line 244
    invoke-virtual {v5, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v9

    .line 248
    check-cast v9, Landroid/content/Context;

    .line 249
    .line 250
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    invoke-static {v9}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 254
    .line 255
    .line 256
    move-result v8

    .line 257
    if-eqz v8, :cond_12

    .line 258
    .line 259
    move v8, v6

    .line 260
    goto :goto_d

    .line 261
    :cond_12
    move v8, v4

    .line 262
    :goto_d
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 263
    .line 264
    .line 265
    if-eqz v8, :cond_13

    .line 266
    .line 267
    const v8, -0x72165098

    .line 268
    .line 269
    .line 270
    const v9, 0x7f1402e9

    .line 271
    .line 272
    .line 273
    :goto_e
    invoke-static {v5, v8, v9, v5, v4}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v8

    .line 277
    goto :goto_f

    .line 278
    :cond_13
    const v8, -0x7214cb47

    .line 279
    .line 280
    .line 281
    const v9, 0x7f140388

    .line 282
    .line 283
    .line 284
    goto :goto_e

    .line 285
    :goto_f
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 286
    .line 287
    .line 288
    goto :goto_10

    .line 289
    :cond_14
    const p0, -0xbf05d0c

    .line 290
    .line 291
    .line 292
    invoke-static {p0, v5, v4}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    throw p0

    .line 297
    :cond_15
    const v8, -0xbf055b9

    .line 298
    .line 299
    .line 300
    const v9, 0x7f140783

    .line 301
    .line 302
    .line 303
    invoke-static {v5, v8, v9, v5, v4}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v8

    .line 307
    :goto_10
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 308
    .line 309
    .line 310
    const v9, 0x28470296

    .line 311
    .line 312
    .line 313
    invoke-virtual {v5, v9}, Lz0/q;->P(I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    aget v2, v7, v2

    .line 321
    .line 322
    if-eq v2, v6, :cond_19

    .line 323
    .line 324
    if-ne v2, v0, :cond_18

    .line 325
    .line 326
    const v0, -0x7dbba74

    .line 327
    .line 328
    .line 329
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 330
    .line 331
    .line 332
    const v0, 0x62d7e29d

    .line 333
    .line 334
    .line 335
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 336
    .line 337
    .line 338
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 343
    .line 344
    invoke-virtual {v5, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v7

    .line 348
    check-cast v7, Landroid/content/Context;

    .line 349
    .line 350
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    if-nez v0, :cond_16

    .line 355
    .line 356
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-virtual {v5, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    check-cast v2, Landroid/content/Context;

    .line 365
    .line 366
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 367
    .line 368
    .line 369
    invoke-static {v2}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    if-eqz v0, :cond_16

    .line 374
    .line 375
    goto :goto_11

    .line 376
    :cond_16
    move v6, v4

    .line 377
    :goto_11
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 378
    .line 379
    .line 380
    if-eqz v6, :cond_17

    .line 381
    .line 382
    const v0, -0x7d904d4

    .line 383
    .line 384
    .line 385
    const v2, 0x7f1402e8

    .line 386
    .line 387
    .line 388
    :goto_12
    invoke-static {v5, v0, v2, v5, v4}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    goto :goto_13

    .line 393
    :cond_17
    const v0, -0x7d77747

    .line 394
    .line 395
    .line 396
    const v2, 0x7f140386

    .line 397
    .line 398
    .line 399
    goto :goto_12

    .line 400
    :goto_13
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 401
    .line 402
    .line 403
    goto :goto_14

    .line 404
    :cond_18
    const p0, 0x62d7cdfb

    .line 405
    .line 406
    .line 407
    invoke-static {p0, v5, v4}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 408
    .line 409
    .line 410
    move-result-object p0

    .line 411
    throw p0

    .line 412
    :cond_19
    const v0, 0x62d7d547

    .line 413
    .line 414
    .line 415
    const v2, 0x7f140781

    .line 416
    .line 417
    .line 418
    invoke-static {v5, v0, v2, v5, v4}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    :goto_14
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 423
    .line 424
    .line 425
    if-eqz v3, :cond_1a

    .line 426
    .line 427
    move-object v4, p2

    .line 428
    goto :goto_15

    .line 429
    :cond_1a
    move-object v4, v1

    .line 430
    :goto_15
    and-int/lit8 v6, p3, 0xe

    .line 431
    .line 432
    move-object v1, p0

    .line 433
    move-object v3, v0

    .line 434
    move-object v2, v8

    .line 435
    invoke-static/range {v1 .. v6}, LSb/f1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 436
    .line 437
    .line 438
    :goto_16
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 439
    .line 440
    .line 441
    move-result-object p0

    .line 442
    if-eqz p0, :cond_1b

    .line 443
    .line 444
    new-instance p3, LSb/e1;

    .line 445
    .line 446
    invoke-direct {p3, v1, p1, p2, p4}, LSb/e1;-><init>(LO0/i;Ljava/util/List;Loi/a;I)V

    .line 447
    .line 448
    .line 449
    iput-object p3, p0, Lz0/S0;->d:Loi/p;

    .line 450
    .line 451
    :cond_1b
    return-void
.end method

.method public static final c(Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;II)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const v0, -0x2fdccd05

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p3, p5, 0x1

    .line 9
    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    or-int/lit8 v0, p4, 0x6

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x2

    .line 24
    :goto_0
    or-int/2addr v0, p4

    .line 25
    :goto_1
    and-int/lit8 v1, p5, 0x2

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    or-int/lit8 v0, v0, 0x30

    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_2
    invoke-virtual {v5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    const/16 v2, 0x20

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_3
    const/16 v2, 0x10

    .line 42
    .line 43
    :goto_2
    or-int/2addr v0, v2

    .line 44
    :goto_3
    and-int/lit8 v2, p5, 0x4

    .line 45
    .line 46
    if-eqz v2, :cond_4

    .line 47
    .line 48
    or-int/lit16 v0, v0, 0x180

    .line 49
    .line 50
    goto :goto_5

    .line 51
    :cond_4
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_5

    .line 56
    .line 57
    const/16 v3, 0x100

    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_5
    const/16 v3, 0x80

    .line 61
    .line 62
    :goto_4
    or-int/2addr v0, v3

    .line 63
    :goto_5
    and-int/lit16 v3, v0, 0x93

    .line 64
    .line 65
    const/16 v4, 0x92

    .line 66
    .line 67
    if-ne v3, v4, :cond_7

    .line 68
    .line 69
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-nez v3, :cond_6

    .line 74
    .line 75
    goto :goto_6

    .line 76
    :cond_6
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 77
    .line 78
    .line 79
    move-object p3, p2

    .line 80
    move-object p2, p1

    .line 81
    move-object p1, p0

    .line 82
    goto :goto_8

    .line 83
    :cond_7
    :goto_6
    const/4 v3, 0x0

    .line 84
    if-eqz p3, :cond_8

    .line 85
    .line 86
    move-object p0, v3

    .line 87
    :cond_8
    if-eqz v1, :cond_9

    .line 88
    .line 89
    move-object p1, v3

    .line 90
    :cond_9
    if-eqz v2, :cond_a

    .line 91
    .line 92
    move-object v4, v3

    .line 93
    goto :goto_7

    .line 94
    :cond_a
    move-object v4, p2

    .line 95
    :goto_7
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 96
    .line 97
    const/high16 p3, 0x3f800000    # 1.0f

    .line 98
    .line 99
    invoke-static {p2, p3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    shl-int/lit8 p2, v0, 0x3

    .line 104
    .line 105
    and-int/lit8 p3, p2, 0x70

    .line 106
    .line 107
    or-int/lit8 p3, p3, 0x6

    .line 108
    .line 109
    and-int/lit16 v0, p2, 0x380

    .line 110
    .line 111
    or-int/2addr p3, v0

    .line 112
    and-int/lit16 p2, p2, 0x1c00

    .line 113
    .line 114
    or-int v6, p3, p2

    .line 115
    .line 116
    move-object v2, p0

    .line 117
    move-object v3, p1

    .line 118
    invoke-static/range {v1 .. v6}, LSb/f1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 119
    .line 120
    .line 121
    move-object p1, v2

    .line 122
    move-object p2, v3

    .line 123
    move-object p3, v4

    .line 124
    :goto_8
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_b

    .line 129
    .line 130
    new-instance p0, LSb/c1;

    .line 131
    .line 132
    invoke-direct/range {p0 .. p5}, LSb/c1;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;II)V

    .line 133
    .line 134
    .line 135
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 136
    .line 137
    :cond_b
    return-void
.end method

.method public static final d(Ljava/util/List;Loi/a;Lz0/n;II)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/Error;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const v0, 0x1ef8721d

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v0, p3, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p2, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int/2addr v0, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p3

    .line 24
    :goto_1
    and-int/lit8 v1, p4, 0x2

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    or-int/lit8 v0, v0, 0x30

    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_2
    and-int/lit8 v2, p3, 0x30

    .line 32
    .line 33
    if-nez v2, :cond_4

    .line 34
    .line 35
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    const/16 v2, 0x20

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    const/16 v2, 0x10

    .line 45
    .line 46
    :goto_2
    or-int/2addr v0, v2

    .line 47
    :cond_4
    :goto_3
    and-int/lit8 v2, v0, 0x13

    .line 48
    .line 49
    const/16 v3, 0x12

    .line 50
    .line 51
    if-ne v2, v3, :cond_6

    .line 52
    .line 53
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_5

    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_5
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 61
    .line 62
    .line 63
    goto :goto_5

    .line 64
    :cond_6
    :goto_4
    if-eqz v1, :cond_7

    .line 65
    .line 66
    const/4 p1, 0x0

    .line 67
    :cond_7
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 68
    .line 69
    const/high16 v2, 0x3f800000    # 1.0f

    .line 70
    .line 71
    invoke-static {v1, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    shl-int/lit8 v0, v0, 0x3

    .line 76
    .line 77
    and-int/lit8 v2, v0, 0x70

    .line 78
    .line 79
    or-int/lit8 v2, v2, 0x6

    .line 80
    .line 81
    and-int/lit16 v0, v0, 0x380

    .line 82
    .line 83
    or-int/2addr v0, v2

    .line 84
    invoke-static {v1, p0, p1, p2, v0}, LSb/f1;->b(LO0/i;Ljava/util/List;Loi/a;Lz0/n;I)V

    .line 85
    .line 86
    .line 87
    :goto_5
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    if-eqz p2, :cond_8

    .line 92
    .line 93
    new-instance v0, LSb/b1;

    .line 94
    .line 95
    invoke-direct {v0, p0, p1, p3, p4}, LSb/b1;-><init>(Ljava/util/List;Loi/a;II)V

    .line 96
    .line 97
    .line 98
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 99
    .line 100
    :cond_8
    return-void
.end method
