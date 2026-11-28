.class public final Lw7/c0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ln7/a$a;Ljava/lang/String;ZLoi/l;Loi/a;Lz0/n;I)V
    .locals 52

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    const/16 v7, 0x9

    .line 10
    .line 11
    const/4 v10, 0x3

    .line 12
    const-string v1, "modifier"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "playlistTitle"

    .line 18
    .line 19
    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "onSaveCoverBitmap"

    .line 23
    .line 24
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const v1, -0x62f17c49

    .line 28
    .line 29
    .line 30
    move-object/from16 v2, p6

    .line 31
    .line 32
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 33
    .line 34
    .line 35
    move-result-object v15

    .line 36
    invoke-virtual {v15, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    const/4 v1, 0x4

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v1, 0x2

    .line 45
    :goto_0
    or-int v1, p7, v1

    .line 46
    .line 47
    invoke-virtual {v15, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_1

    .line 52
    .line 53
    const/16 v2, 0x20

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    const/16 v2, 0x10

    .line 57
    .line 58
    :goto_1
    or-int/2addr v1, v2

    .line 59
    invoke-virtual {v15, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    const/16 v2, 0x100

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    const/16 v2, 0x80

    .line 69
    .line 70
    :goto_2
    or-int/2addr v1, v2

    .line 71
    move/from16 v2, p3

    .line 72
    .line 73
    invoke-virtual {v15, v2}, Lz0/q;->c(Z)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    const/16 v5, 0x800

    .line 78
    .line 79
    if-eqz v3, :cond_3

    .line 80
    .line 81
    move v3, v5

    .line 82
    goto :goto_3

    .line 83
    :cond_3
    const/16 v3, 0x400

    .line 84
    .line 85
    :goto_3
    or-int/2addr v1, v3

    .line 86
    invoke-virtual {v15, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    const/16 v6, 0x4000

    .line 91
    .line 92
    if-eqz v3, :cond_4

    .line 93
    .line 94
    move v3, v6

    .line 95
    goto :goto_4

    .line 96
    :cond_4
    const/16 v3, 0x2000

    .line 97
    .line 98
    :goto_4
    or-int/2addr v1, v3

    .line 99
    const/high16 v3, 0x30000

    .line 100
    .line 101
    or-int v12, v1, v3

    .line 102
    .line 103
    const v1, 0x12493

    .line 104
    .line 105
    .line 106
    and-int/2addr v1, v12

    .line 107
    const v3, 0x12492

    .line 108
    .line 109
    .line 110
    if-ne v1, v3, :cond_6

    .line 111
    .line 112
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-nez v1, :cond_5

    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_5
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 120
    .line 121
    .line 122
    move-object/from16 v6, p5

    .line 123
    .line 124
    goto/16 :goto_12

    .line 125
    .line 126
    :cond_6
    :goto_5
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 127
    .line 128
    const v1, 0x28b83d9a

    .line 129
    .line 130
    .line 131
    invoke-virtual {v15, v1}, Lz0/q;->P(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    if-ne v1, v13, :cond_7

    .line 139
    .line 140
    new-instance v1, Lcb/F;

    .line 141
    .line 142
    invoke-direct {v1, v10}, Lcb/F;-><init>(I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v15, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_7
    check-cast v1, Loi/a;

    .line 149
    .line 150
    const/4 v14, 0x0

    .line 151
    invoke-virtual {v15, v14}, Lz0/q;->Y(Z)V

    .line 152
    .line 153
    .line 154
    invoke-static {v15}, LV0/N;->a(Lz0/n;)LY0/e;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 159
    .line 160
    .line 161
    move-result-object v10

    .line 162
    const v11, 0x28b85121

    .line 163
    .line 164
    .line 165
    invoke-virtual {v15, v11}, Lz0/q;->P(I)V

    .line 166
    .line 167
    .line 168
    and-int/lit16 v11, v12, 0x1c00

    .line 169
    .line 170
    move/from16 v16, v12

    .line 171
    .line 172
    const/4 v12, 0x1

    .line 173
    if-ne v11, v5, :cond_8

    .line 174
    .line 175
    move v5, v12

    .line 176
    goto :goto_6

    .line 177
    :cond_8
    move v5, v14

    .line 178
    :goto_6
    invoke-virtual {v15, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v11

    .line 182
    or-int/2addr v5, v11

    .line 183
    const v11, 0xe000

    .line 184
    .line 185
    .line 186
    and-int v11, v16, v11

    .line 187
    .line 188
    if-ne v11, v6, :cond_9

    .line 189
    .line 190
    move v6, v12

    .line 191
    goto :goto_7

    .line 192
    :cond_9
    move v6, v14

    .line 193
    :goto_7
    or-int/2addr v5, v6

    .line 194
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    if-nez v5, :cond_a

    .line 199
    .line 200
    if-ne v6, v13, :cond_b

    .line 201
    .line 202
    :cond_a
    move-object v5, v1

    .line 203
    goto :goto_8

    .line 204
    :cond_b
    move-object/from16 v34, v1

    .line 205
    .line 206
    goto :goto_9

    .line 207
    :goto_8
    new-instance v1, Lw7/b0;

    .line 208
    .line 209
    const/4 v6, 0x0

    .line 210
    invoke-direct/range {v1 .. v6}, Lw7/b0;-><init>(ZLY0/e;Loi/l;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 211
    .line 212
    .line 213
    move-object/from16 v34, v5

    .line 214
    .line 215
    invoke-virtual {v15, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    move-object v6, v1

    .line 219
    :goto_9
    check-cast v6, Loi/p;

    .line 220
    .line 221
    invoke-virtual {v15, v14}, Lz0/q;->Y(Z)V

    .line 222
    .line 223
    .line 224
    invoke-static {v10, v6, v15}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 225
    .line 226
    .line 227
    const v1, 0x28b8933a

    .line 228
    .line 229
    .line 230
    invoke-virtual {v15, v1}, Lz0/q;->P(I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    if-ne v1, v13, :cond_c

    .line 238
    .line 239
    new-instance v1, LK/D;

    .line 240
    .line 241
    invoke-direct {v1, v7}, LK/D;-><init>(I)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v15, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    :cond_c
    check-cast v1, Loi/l;

    .line 248
    .line 249
    invoke-virtual {v15, v14}, Lz0/q;->Y(Z)V

    .line 250
    .line 251
    .line 252
    invoke-static {v0, v12, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    const v2, 0x28b898ed

    .line 257
    .line 258
    .line 259
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 260
    .line 261
    .line 262
    iget-boolean v2, v8, Ln7/a$a;->j:Z

    .line 263
    .line 264
    sget-object v4, LV0/a0;->a:LV0/a0$a;

    .line 265
    .line 266
    if-eqz v2, :cond_d

    .line 267
    .line 268
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 269
    .line 270
    invoke-virtual {v15, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    check-cast v2, Lbc/a;

    .line 275
    .line 276
    iget-wide v5, v2, Lbc/a;->l:J

    .line 277
    .line 278
    const v2, 0x3ca3d70a    # 0.02f

    .line 279
    .line 280
    .line 281
    invoke-static {v5, v6, v2}, LV0/y;->b(JF)J

    .line 282
    .line 283
    .line 284
    move-result-wide v5

    .line 285
    invoke-static {v0, v5, v6, v4}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    goto :goto_a

    .line 290
    :cond_d
    move-object v2, v0

    .line 291
    :goto_a
    invoke-virtual {v15, v14}, Lz0/q;->Y(Z)V

    .line 292
    .line 293
    .line 294
    invoke-interface {v1, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    const v2, 0x28b8bda0

    .line 299
    .line 300
    .line 301
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v15, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v2

    .line 308
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v5

    .line 312
    if-nez v2, :cond_e

    .line 313
    .line 314
    if-ne v5, v13, :cond_f

    .line 315
    .line 316
    :cond_e
    new-instance v5, LK/F;

    .line 317
    .line 318
    invoke-direct {v5, v3, v7}, LK/F;-><init>(Ljava/lang/Object;I)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v15, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    :cond_f
    check-cast v5, Loi/l;

    .line 325
    .line 326
    invoke-virtual {v15, v14}, Lz0/q;->Y(Z)V

    .line 327
    .line 328
    .line 329
    invoke-static {v1, v5}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    sget-object v10, LO0/c$a;->a:LO0/e;

    .line 334
    .line 335
    invoke-static {v10, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    iget-wide v5, v15, Lz0/q;->T:J

    .line 340
    .line 341
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 342
    .line 343
    .line 344
    move-result v3

    .line 345
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 346
    .line 347
    .line 348
    move-result-object v5

    .line 349
    invoke-static {v1, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 354
    .line 355
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 356
    .line 357
    .line 358
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 359
    .line 360
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 361
    .line 362
    .line 363
    iget-boolean v7, v15, Lz0/q;->S:Z

    .line 364
    .line 365
    if-eqz v7, :cond_10

    .line 366
    .line 367
    invoke-virtual {v15, v6}, Lz0/q;->H(Loi/a;)V

    .line 368
    .line 369
    .line 370
    goto :goto_b

    .line 371
    :cond_10
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 372
    .line 373
    .line 374
    :goto_b
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 375
    .line 376
    invoke-static {v2, v6, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 377
    .line 378
    .line 379
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 380
    .line 381
    invoke-static {v5, v2, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 382
    .line 383
    .line 384
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 389
    .line 390
    invoke-static {v15, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 391
    .line 392
    .line 393
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 394
    .line 395
    invoke-static {v15, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 396
    .line 397
    .line 398
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 399
    .line 400
    invoke-static {v1, v2, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 401
    .line 402
    .line 403
    sget-object v7, LS/q;->a:LS/q;

    .line 404
    .line 405
    sget-object v11, LO0/c$a;->e:LO0/e;

    .line 406
    .line 407
    iget-object v1, v8, Ln7/a$a;->f:Landroid/graphics/drawable/Drawable;

    .line 408
    .line 409
    const/16 v2, 0x8

    .line 410
    .line 411
    iget-object v3, v8, Ln7/a$a;->g:Landroid/graphics/drawable/Drawable;

    .line 412
    .line 413
    if-eqz v1, :cond_12

    .line 414
    .line 415
    const v4, 0x45247227

    .line 416
    .line 417
    .line 418
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 419
    .line 420
    .line 421
    if-eqz v3, :cond_11

    .line 422
    .line 423
    const v4, 0x45251753

    .line 424
    .line 425
    .line 426
    invoke-virtual {v15, v4}, Lz0/q;->P(I)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 430
    .line 431
    .line 432
    move-result v4

    .line 433
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 434
    .line 435
    .line 436
    move-result v3

    .line 437
    const/4 v5, 0x4

    .line 438
    invoke-static {v1, v4, v3, v5}, Lo2/b;->b(Landroid/graphics/drawable/Drawable;III)Landroid/graphics/Bitmap;

    .line 439
    .line 440
    .line 441
    move-result-object v1

    .line 442
    new-instance v3, LV0/g;

    .line 443
    .line 444
    invoke-direct {v3, v1}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 445
    .line 446
    .line 447
    new-instance v1, LZ0/a;

    .line 448
    .line 449
    invoke-direct {v1, v3}, LZ0/a;-><init>(LV0/O;)V

    .line 450
    .line 451
    .line 452
    const/4 v4, 0x0

    .line 453
    const/4 v5, 0x0

    .line 454
    move v3, v2

    .line 455
    const/4 v2, 0x0

    .line 456
    move v6, v3

    .line 457
    const/4 v3, 0x0

    .line 458
    move/from16 v17, v6

    .line 459
    .line 460
    const/16 v6, 0x3e

    .line 461
    .line 462
    invoke-static/range {v0 .. v6}, LS0/r;->a(LO0/i;LZ0/c;LO0/c;Lm1/k;FLV0/z;I)LO0/i;

    .line 463
    .line 464
    .line 465
    move-result-object v1

    .line 466
    invoke-virtual {v7, v1, v11}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    move-object/from16 v30, v15

    .line 471
    .line 472
    const/4 v15, 0x0

    .line 473
    const/16 v17, 0x30

    .line 474
    .line 475
    iget-object v11, v8, Ln7/a$a;->g:Landroid/graphics/drawable/Drawable;

    .line 476
    .line 477
    move v1, v12

    .line 478
    const/4 v12, 0x0

    .line 479
    move v2, v14

    .line 480
    const/4 v14, 0x0

    .line 481
    const/16 v18, 0xff8

    .line 482
    .line 483
    move-object/from16 v20, v13

    .line 484
    .line 485
    move-object v13, v0

    .line 486
    move v0, v2

    .line 487
    move v2, v1

    .line 488
    move-object/from16 v1, v20

    .line 489
    .line 490
    move/from16 v20, v16

    .line 491
    .line 492
    move-object/from16 v16, v30

    .line 493
    .line 494
    invoke-static/range {v11 .. v18}, LY5/r;->b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V

    .line 495
    .line 496
    .line 497
    move-object/from16 v15, v16

    .line 498
    .line 499
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 500
    .line 501
    .line 502
    move v13, v0

    .line 503
    move-object v12, v1

    .line 504
    move v14, v2

    .line 505
    move-object v5, v15

    .line 506
    move-object/from16 v0, p0

    .line 507
    .line 508
    move-object v15, v7

    .line 509
    goto :goto_c

    .line 510
    :cond_11
    move v2, v12

    .line 511
    move-object v1, v13

    .line 512
    move v0, v14

    .line 513
    move/from16 v20, v16

    .line 514
    .line 515
    const v3, 0x452d9b22

    .line 516
    .line 517
    .line 518
    invoke-virtual {v15, v3}, Lz0/q;->P(I)V

    .line 519
    .line 520
    .line 521
    shl-int/lit8 v3, v20, 0x6

    .line 522
    .line 523
    and-int/lit16 v3, v3, 0x380

    .line 524
    .line 525
    or-int/lit8 v6, v3, 0x30

    .line 526
    .line 527
    const/4 v3, 0x0

    .line 528
    const/4 v4, 0x0

    .line 529
    move v5, v0

    .line 530
    iget-object v0, v8, Ln7/a$a;->f:Landroid/graphics/drawable/Drawable;

    .line 531
    .line 532
    move-object v11, v1

    .line 533
    const/4 v1, 0x0

    .line 534
    move-object v12, v7

    .line 535
    const/16 v7, 0xff8

    .line 536
    .line 537
    move v14, v2

    .line 538
    move v13, v5

    .line 539
    move-object v5, v15

    .line 540
    move-object/from16 v2, p0

    .line 541
    .line 542
    move-object v15, v12

    .line 543
    move-object v12, v11

    .line 544
    invoke-static/range {v0 .. v7}, LY5/r;->b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V

    .line 545
    .line 546
    .line 547
    move-object v0, v2

    .line 548
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 549
    .line 550
    .line 551
    :goto_c
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 552
    .line 553
    .line 554
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 555
    .line 556
    move-object v1, v12

    .line 557
    move v2, v13

    .line 558
    move v3, v14

    .line 559
    move-object v4, v15

    .line 560
    const/16 v6, 0x8

    .line 561
    .line 562
    move-object v15, v5

    .line 563
    goto/16 :goto_f

    .line 564
    .line 565
    :cond_12
    move v5, v14

    .line 566
    move v14, v12

    .line 567
    move-object v12, v13

    .line 568
    move v13, v5

    .line 569
    move-object v5, v15

    .line 570
    move/from16 v20, v16

    .line 571
    .line 572
    move-object v15, v7

    .line 573
    iget-object v1, v8, Ln7/a$a;->e:Ljava/lang/Integer;

    .line 574
    .line 575
    if-eqz v1, :cond_14

    .line 576
    .line 577
    const v2, 0x4531916a

    .line 578
    .line 579
    .line 580
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 581
    .line 582
    .line 583
    if-nez v3, :cond_13

    .line 584
    .line 585
    move-object v1, v12

    .line 586
    move v2, v13

    .line 587
    move v3, v14

    .line 588
    move-object v4, v15

    .line 589
    move-object v15, v5

    .line 590
    goto :goto_d

    .line 591
    :cond_13
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 592
    .line 593
    .line 594
    move-result v1

    .line 595
    invoke-static {v1}, LF3/m;->c(I)J

    .line 596
    .line 597
    .line 598
    move-result-wide v1

    .line 599
    invoke-static {v0, v1, v2, v4}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    invoke-virtual {v15, v1, v11}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 604
    .line 605
    .line 606
    move-result-object v1

    .line 607
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 608
    .line 609
    .line 610
    move-result v2

    .line 611
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 612
    .line 613
    .line 614
    move-result v4

    .line 615
    const/4 v6, 0x4

    .line 616
    invoke-static {v3, v2, v4, v6}, Lo2/b;->b(Landroid/graphics/drawable/Drawable;III)Landroid/graphics/Bitmap;

    .line 617
    .line 618
    .line 619
    move-result-object v2

    .line 620
    new-instance v11, LV0/g;

    .line 621
    .line 622
    invoke-direct {v11, v2}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 623
    .line 624
    .line 625
    move-object v2, v12

    .line 626
    const-string v12, ""

    .line 627
    .line 628
    move v3, v14

    .line 629
    const/4 v14, 0x0

    .line 630
    const/16 v16, 0x30

    .line 631
    .line 632
    const/16 v17, 0xf8

    .line 633
    .line 634
    move v4, v13

    .line 635
    move-object v13, v1

    .line 636
    move-object v1, v2

    .line 637
    move v2, v4

    .line 638
    move-object v4, v15

    .line 639
    move-object v15, v5

    .line 640
    invoke-static/range {v11 .. v17}, LK/A0;->c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V

    .line 641
    .line 642
    .line 643
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 644
    .line 645
    :goto_d
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 646
    .line 647
    .line 648
    const/16 v6, 0x8

    .line 649
    .line 650
    goto :goto_f

    .line 651
    :cond_14
    move-object v1, v12

    .line 652
    move v2, v13

    .line 653
    move v3, v14

    .line 654
    move-object v4, v15

    .line 655
    move-object v15, v5

    .line 656
    const v5, 0x4539f902

    .line 657
    .line 658
    .line 659
    invoke-virtual {v15, v5}, Lz0/q;->P(I)V

    .line 660
    .line 661
    .line 662
    iget-object v5, v8, Ln7/a$a;->h:Lp1/a;

    .line 663
    .line 664
    if-nez v5, :cond_15

    .line 665
    .line 666
    const/16 v6, 0x8

    .line 667
    .line 668
    goto :goto_e

    .line 669
    :cond_15
    sget v6, Lp1/a;->j:I

    .line 670
    .line 671
    const/16 v6, 0x8

    .line 672
    .line 673
    invoke-virtual {v5, v15, v6}, Lp1/a;->a(Lz0/n;I)V

    .line 674
    .line 675
    .line 676
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 677
    .line 678
    :goto_e
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 679
    .line 680
    .line 681
    :goto_f
    sget-object v5, Lp1/o0;->h:Lz0/E1;

    .line 682
    .line 683
    invoke-virtual {v15, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v5

    .line 687
    check-cast v5, LO1/c;

    .line 688
    .line 689
    const v7, -0x60dcefdf

    .line 690
    .line 691
    .line 692
    invoke-virtual {v15, v7}, Lz0/q;->P(I)V

    .line 693
    .line 694
    .line 695
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 696
    .line 697
    .line 698
    move-result v7

    .line 699
    const/16 v11, 0x1e

    .line 700
    .line 701
    if-gt v7, v11, :cond_16

    .line 702
    .line 703
    const v7, 0x166d616b

    .line 704
    .line 705
    .line 706
    invoke-virtual {v15, v7}, Lz0/q;->P(I)V

    .line 707
    .line 708
    .line 709
    new-instance v7, Lkotlin/Pair;

    .line 710
    .line 711
    const v11, 0x7f07006e

    .line 712
    .line 713
    .line 714
    invoke-static {v15, v11}, LE1/M;->f(Lz0/n;I)F

    .line 715
    .line 716
    .line 717
    move-result v11

    .line 718
    invoke-interface {v5, v11}, LO1/c;->B(F)J

    .line 719
    .line 720
    .line 721
    move-result-wide v11

    .line 722
    new-instance v13, LO1/p;

    .line 723
    .line 724
    invoke-direct {v13, v11, v12}, LO1/p;-><init>(J)V

    .line 725
    .line 726
    .line 727
    const v11, 0x7f07006b

    .line 728
    .line 729
    .line 730
    invoke-static {v15, v11}, LE1/M;->f(Lz0/n;I)F

    .line 731
    .line 732
    .line 733
    move-result v11

    .line 734
    invoke-interface {v5, v11}, LO1/c;->B(F)J

    .line 735
    .line 736
    .line 737
    move-result-wide v11

    .line 738
    new-instance v5, LO1/p;

    .line 739
    .line 740
    invoke-direct {v5, v11, v12}, LO1/p;-><init>(J)V

    .line 741
    .line 742
    .line 743
    invoke-direct {v7, v13, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 744
    .line 745
    .line 746
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 747
    .line 748
    .line 749
    goto :goto_10

    .line 750
    :cond_16
    const v7, 0x1670e08b

    .line 751
    .line 752
    .line 753
    invoke-virtual {v15, v7}, Lz0/q;->P(I)V

    .line 754
    .line 755
    .line 756
    new-instance v7, Lkotlin/Pair;

    .line 757
    .line 758
    const v11, 0x7f07006f

    .line 759
    .line 760
    .line 761
    invoke-static {v15, v11}, LE1/M;->f(Lz0/n;I)F

    .line 762
    .line 763
    .line 764
    move-result v11

    .line 765
    invoke-interface {v5, v11}, LO1/c;->B(F)J

    .line 766
    .line 767
    .line 768
    move-result-wide v11

    .line 769
    new-instance v13, LO1/p;

    .line 770
    .line 771
    invoke-direct {v13, v11, v12}, LO1/p;-><init>(J)V

    .line 772
    .line 773
    .line 774
    const v11, 0x7f07006d

    .line 775
    .line 776
    .line 777
    invoke-static {v15, v11}, LE1/M;->f(Lz0/n;I)F

    .line 778
    .line 779
    .line 780
    move-result v11

    .line 781
    invoke-interface {v5, v11}, LO1/c;->B(F)J

    .line 782
    .line 783
    .line 784
    move-result-wide v11

    .line 785
    new-instance v5, LO1/p;

    .line 786
    .line 787
    invoke-direct {v5, v11, v12}, LO1/p;-><init>(J)V

    .line 788
    .line 789
    .line 790
    invoke-direct {v7, v13, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 791
    .line 792
    .line 793
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 794
    .line 795
    .line 796
    :goto_10
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 797
    .line 798
    .line 799
    invoke-virtual {v7}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 800
    .line 801
    .line 802
    move-result-object v5

    .line 803
    check-cast v5, LO1/p;

    .line 804
    .line 805
    iget-wide v11, v5, LO1/p;->a:J

    .line 806
    .line 807
    invoke-virtual {v7}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 808
    .line 809
    .line 810
    move-result-object v5

    .line 811
    check-cast v5, LO1/p;

    .line 812
    .line 813
    iget-wide v13, v5, LO1/p;->a:J

    .line 814
    .line 815
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 816
    .line 817
    invoke-virtual {v15, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 818
    .line 819
    .line 820
    move-result-object v5

    .line 821
    check-cast v5, Lbc/g;

    .line 822
    .line 823
    iget-object v5, v5, Lbc/g;->g:Lg8/a;

    .line 824
    .line 825
    invoke-virtual {v5, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 826
    .line 827
    .line 828
    move-result-object v35

    .line 829
    const/16 v49, 0x0

    .line 830
    .line 831
    const/16 v50, 0x0

    .line 832
    .line 833
    const-wide/16 v36, 0x0

    .line 834
    .line 835
    const/16 v40, 0x0

    .line 836
    .line 837
    const/16 v41, 0x0

    .line 838
    .line 839
    const-wide/16 v42, 0x0

    .line 840
    .line 841
    const/16 v44, 0x0

    .line 842
    .line 843
    const/16 v45, 0x0

    .line 844
    .line 845
    const/16 v48, 0x0

    .line 846
    .line 847
    const v51, 0xfdfffd

    .line 848
    .line 849
    .line 850
    move-wide/from16 v38, v11

    .line 851
    .line 852
    move-wide/from16 v46, v13

    .line 853
    .line 854
    invoke-static/range {v35 .. v51}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 855
    .line 856
    .line 857
    move-result-object v29

    .line 858
    iget-object v5, v8, Ln7/a$a;->d:Ljava/lang/Integer;

    .line 859
    .line 860
    if-eqz v5, :cond_17

    .line 861
    .line 862
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 863
    .line 864
    .line 865
    move-result v14

    .line 866
    goto :goto_11

    .line 867
    :cond_17
    move v14, v2

    .line 868
    :goto_11
    invoke-static {v14}, LF3/m;->c(I)J

    .line 869
    .line 870
    .line 871
    move-result-wide v11

    .line 872
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 873
    .line 874
    const v7, -0x60dc82a7

    .line 875
    .line 876
    .line 877
    invoke-virtual {v15, v7}, Lz0/q;->P(I)V

    .line 878
    .line 879
    .line 880
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 881
    .line 882
    .line 883
    move-result-object v7

    .line 884
    if-ne v7, v1, :cond_18

    .line 885
    .line 886
    new-instance v7, LSb/O4;

    .line 887
    .line 888
    const/4 v1, 0x5

    .line 889
    invoke-direct {v7, v1}, LSb/O4;-><init>(I)V

    .line 890
    .line 891
    .line 892
    invoke-virtual {v15, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 893
    .line 894
    .line 895
    :cond_18
    check-cast v7, Loi/l;

    .line 896
    .line 897
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 898
    .line 899
    .line 900
    invoke-static {v5, v7}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 901
    .line 902
    .line 903
    move-result-object v1

    .line 904
    invoke-virtual {v4, v1, v10}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 905
    .line 906
    .line 907
    move-result-object v1

    .line 908
    const/4 v2, 0x0

    .line 909
    const/4 v4, 0x3

    .line 910
    invoke-static {v1, v2, v4}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 911
    .line 912
    .line 913
    move-result-object v1

    .line 914
    const/16 v2, 0xc

    .line 915
    .line 916
    int-to-float v2, v2

    .line 917
    int-to-float v4, v6

    .line 918
    invoke-static {v1, v2, v4}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 919
    .line 920
    .line 921
    move-result-object v10

    .line 922
    shr-int/lit8 v1, v20, 0x6

    .line 923
    .line 924
    and-int/lit8 v31, v1, 0xe

    .line 925
    .line 926
    const/16 v27, 0x0

    .line 927
    .line 928
    const/16 v28, 0x0

    .line 929
    .line 930
    const-wide/16 v13, 0x0

    .line 931
    .line 932
    move-object/from16 v30, v15

    .line 933
    .line 934
    const/4 v15, 0x0

    .line 935
    const/16 v16, 0x0

    .line 936
    .line 937
    const/16 v17, 0x0

    .line 938
    .line 939
    const-wide/16 v18, 0x0

    .line 940
    .line 941
    const/16 v20, 0x0

    .line 942
    .line 943
    const/16 v21, 0x0

    .line 944
    .line 945
    const-wide/16 v22, 0x0

    .line 946
    .line 947
    const/16 v24, 0x0

    .line 948
    .line 949
    const/16 v25, 0x0

    .line 950
    .line 951
    const/16 v26, 0x8

    .line 952
    .line 953
    const/16 v32, 0x6000

    .line 954
    .line 955
    const v33, 0x1bff8

    .line 956
    .line 957
    .line 958
    invoke-static/range {v9 .. v33}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 959
    .line 960
    .line 961
    move-object/from16 v15, v30

    .line 962
    .line 963
    invoke-virtual {v15, v3}, Lz0/q;->Y(Z)V

    .line 964
    .line 965
    .line 966
    move-object/from16 v6, v34

    .line 967
    .line 968
    :goto_12
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 969
    .line 970
    .line 971
    move-result-object v9

    .line 972
    if-eqz v9, :cond_19

    .line 973
    .line 974
    new-instance v0, Lw7/a0;

    .line 975
    .line 976
    move-object/from16 v1, p0

    .line 977
    .line 978
    move-object/from16 v3, p2

    .line 979
    .line 980
    move/from16 v4, p3

    .line 981
    .line 982
    move-object/from16 v5, p4

    .line 983
    .line 984
    move/from16 v7, p7

    .line 985
    .line 986
    move-object v2, v8

    .line 987
    invoke-direct/range {v0 .. v7}, Lw7/a0;-><init>(LO0/i;Ln7/a$a;Ljava/lang/String;ZLoi/l;Loi/a;I)V

    .line 988
    .line 989
    .line 990
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 991
    .line 992
    :cond_19
    return-void
.end method

.method public static final b(Landroid/graphics/Bitmap;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    new-instance p2, Ljava/io/File;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    new-instance v2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    const-string v3, "plCover-"

    .line 26
    .line 27
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, ".png"

    .line 34
    .line 35
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-direct {p2, p1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-direct {v0, p1, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    move-object p2, v0

    .line 56
    :goto_0
    sget-object p1, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 57
    .line 58
    new-instance v0, Ljava/io/FileOutputStream;

    .line 59
    .line 60
    invoke-direct {v0, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 61
    .line 62
    .line 63
    const/16 v1, 0x64

    .line 64
    .line 65
    :try_start_0
    invoke-virtual {p0, p1, v1, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V

    .line 69
    .line 70
    .line 71
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    if-eqz p0, :cond_1

    .line 81
    .line 82
    invoke-static {p2}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :cond_1
    const/4 p0, 0x0

    .line 92
    return-object p0

    .line 93
    :catchall_0
    move-exception p0

    .line 94
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 95
    :catchall_1
    move-exception p1

    .line 96
    invoke-static {v0, p0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    throw p1
.end method
