.class public final Lk8/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;LV0/y;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V
    .locals 29

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    const v2, 0x15ffa251

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p5

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v15

    .line 14
    or-int/lit8 v2, p6, 0x6

    .line 15
    .line 16
    move-object/from16 v4, p1

    .line 17
    .line 18
    invoke-virtual {v15, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    const/16 v3, 0x20

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/16 v3, 0x10

    .line 28
    .line 29
    :goto_0
    or-int/2addr v2, v3

    .line 30
    move-object/from16 v10, p2

    .line 31
    .line 32
    invoke-virtual {v15, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    const/16 v3, 0x100

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/16 v3, 0x80

    .line 42
    .line 43
    :goto_1
    or-int/2addr v2, v3

    .line 44
    invoke-virtual {v15, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    const/16 v3, 0x800

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v3, 0x400

    .line 54
    .line 55
    :goto_2
    or-int/2addr v2, v3

    .line 56
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_3

    .line 61
    .line 62
    const/16 v3, 0x4000

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    const/16 v3, 0x2000

    .line 66
    .line 67
    :goto_3
    or-int/2addr v2, v3

    .line 68
    and-int/lit16 v3, v2, 0x2493

    .line 69
    .line 70
    const/16 v5, 0x2492

    .line 71
    .line 72
    if-ne v3, v5, :cond_5

    .line 73
    .line 74
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-nez v3, :cond_4

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_4
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 82
    .line 83
    .line 84
    move-object/from16 v1, p0

    .line 85
    .line 86
    goto/16 :goto_8

    .line 87
    .line 88
    :cond_5
    :goto_4
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 89
    .line 90
    const-string v5, "artist_concert_room_header"

    .line 91
    .line 92
    invoke-static {v3, v5, v15}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    sget-object v6, LO0/c$a;->k:LO0/e$b;

    .line 97
    .line 98
    sget-object v7, LS/e;->a:LS/e$k;

    .line 99
    .line 100
    const/16 v8, 0x30

    .line 101
    .line 102
    invoke-static {v7, v6, v15, v8}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    iget-wide v7, v15, Lz0/q;->T:J

    .line 107
    .line 108
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    invoke-static {v5, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 121
    .line 122
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 126
    .line 127
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 128
    .line 129
    .line 130
    iget-boolean v11, v15, Lz0/q;->S:Z

    .line 131
    .line 132
    if-eqz v11, :cond_6

    .line 133
    .line 134
    invoke-virtual {v15, v9}, Lz0/q;->H(Loi/a;)V

    .line 135
    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_6
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 139
    .line 140
    .line 141
    :goto_5
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 142
    .line 143
    invoke-static {v6, v11, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 144
    .line 145
    .line 146
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 147
    .line 148
    invoke-static {v8, v6, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v7

    .line 155
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 156
    .line 157
    invoke-static {v15, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 158
    .line 159
    .line 160
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 161
    .line 162
    invoke-static {v15, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 163
    .line 164
    .line 165
    sget-object v12, Lo1/g$a;->d:Lo1/g$a$d;

    .line 166
    .line 167
    invoke-static {v5, v12, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 168
    .line 169
    .line 170
    sget v5, Lk8/c;->a:F

    .line 171
    .line 172
    invoke-static {v3, v5}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    sget-object v13, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 177
    .line 178
    invoke-virtual {v13}, Lj7/a;->a()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v13

    .line 182
    move-object v14, v7

    .line 183
    sget-object v7, La0/h;->a:La0/g;

    .line 184
    .line 185
    and-int/lit8 v0, v2, 0x70

    .line 186
    .line 187
    or-int/lit16 v0, v0, 0xc06

    .line 188
    .line 189
    shl-int/lit8 v16, v2, 0xf

    .line 190
    .line 191
    const/high16 v17, 0x1c00000

    .line 192
    .line 193
    and-int v16, v16, v17

    .line 194
    .line 195
    or-int v16, v0, v16

    .line 196
    .line 197
    move-object v0, v9

    .line 198
    move-object v9, v13

    .line 199
    const v13, 0x7f080841

    .line 200
    .line 201
    .line 202
    move-object/from16 v17, v14

    .line 203
    .line 204
    const/4 v14, 0x0

    .line 205
    move-object/from16 v18, v3

    .line 206
    .line 207
    move-object v3, v5

    .line 208
    const/4 v5, 0x0

    .line 209
    move-object/from16 v19, v6

    .line 210
    .line 211
    const/high16 v6, 0x3f800000    # 1.0f

    .line 212
    .line 213
    move-object/from16 v20, v8

    .line 214
    .line 215
    const/4 v8, 0x0

    .line 216
    move-object/from16 v21, v11

    .line 217
    .line 218
    const/4 v11, 0x0

    .line 219
    move-object/from16 v22, v12

    .line 220
    .line 221
    const/4 v12, 0x0

    .line 222
    move-object/from16 v23, v17

    .line 223
    .line 224
    const/16 v17, 0x6

    .line 225
    .line 226
    move-object/from16 v24, v18

    .line 227
    .line 228
    const/16 v18, 0xb24

    .line 229
    .line 230
    move/from16 p5, v2

    .line 231
    .line 232
    move-object/from16 v2, v19

    .line 233
    .line 234
    move-object/from16 v25, v20

    .line 235
    .line 236
    move-object/from16 v1, v21

    .line 237
    .line 238
    move-object/from16 v27, v22

    .line 239
    .line 240
    move-object/from16 v26, v23

    .line 241
    .line 242
    invoke-static/range {v3 .. v18}, LSb/G1;->a(LO0/i;Ljava/lang/String;Landroid/graphics/Bitmap;FLV0/f0;ZLjava/lang/String;LV0/y;Ljava/lang/String;Lm1/k;ILoi/l;Lz0/n;III)V

    .line 243
    .line 244
    .line 245
    sget v5, Lk8/c;->b:F

    .line 246
    .line 247
    const/4 v7, 0x0

    .line 248
    const/4 v8, 0x0

    .line 249
    const/4 v6, 0x0

    .line 250
    const/16 v9, 0xe

    .line 251
    .line 252
    move-object/from16 v4, v24

    .line 253
    .line 254
    invoke-static/range {v4 .. v9}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    move-object/from16 v28, v4

    .line 259
    .line 260
    sget-object v4, LS/e;->c:LS/e$l;

    .line 261
    .line 262
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    .line 263
    .line 264
    const/4 v6, 0x0

    .line 265
    invoke-static {v4, v5, v15, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    iget-wide v7, v15, Lz0/q;->T:J

    .line 270
    .line 271
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 272
    .line 273
    .line 274
    move-result v5

    .line 275
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 276
    .line 277
    .line 278
    move-result-object v7

    .line 279
    invoke-static {v3, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 284
    .line 285
    .line 286
    iget-boolean v8, v15, Lz0/q;->S:Z

    .line 287
    .line 288
    if-eqz v8, :cond_7

    .line 289
    .line 290
    invoke-virtual {v15, v0}, Lz0/q;->H(Loi/a;)V

    .line 291
    .line 292
    .line 293
    goto :goto_6

    .line 294
    :cond_7
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 295
    .line 296
    .line 297
    :goto_6
    invoke-static {v4, v1, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 298
    .line 299
    .line 300
    invoke-static {v7, v2, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 301
    .line 302
    .line 303
    move-object/from16 v0, v25

    .line 304
    .line 305
    move-object/from16 v14, v26

    .line 306
    .line 307
    invoke-static {v5, v15, v0, v15, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 308
    .line 309
    .line 310
    move-object/from16 v0, v27

    .line 311
    .line 312
    invoke-static {v3, v0, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 313
    .line 314
    .line 315
    const v0, -0x62bb0369

    .line 316
    .line 317
    .line 318
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 319
    .line 320
    .line 321
    if-eqz p3, :cond_8

    .line 322
    .line 323
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 324
    .line 325
    invoke-virtual {v15, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    check-cast v0, Lbc/a;

    .line 330
    .line 331
    iget-wide v2, v0, Lbc/a;->A:J

    .line 332
    .line 333
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 334
    .line 335
    invoke-virtual {v15, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    check-cast v0, Lbc/g;

    .line 340
    .line 341
    iget-object v0, v0, Lbc/g;->x:Lg8/a;

    .line 342
    .line 343
    invoke-virtual {v0, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 344
    .line 345
    .line 346
    move-result-object v20

    .line 347
    shr-int/lit8 v0, p5, 0x9

    .line 348
    .line 349
    and-int/lit8 v22, v0, 0xe

    .line 350
    .line 351
    const/16 v18, 0x0

    .line 352
    .line 353
    const/16 v19, 0x0

    .line 354
    .line 355
    const/4 v1, 0x0

    .line 356
    const-wide/16 v4, 0x0

    .line 357
    .line 358
    move v0, v6

    .line 359
    const/4 v6, 0x0

    .line 360
    const/4 v7, 0x0

    .line 361
    const/4 v8, 0x0

    .line 362
    const-wide/16 v9, 0x0

    .line 363
    .line 364
    const/4 v11, 0x0

    .line 365
    const/4 v12, 0x0

    .line 366
    const-wide/16 v13, 0x0

    .line 367
    .line 368
    move-object/from16 v21, v15

    .line 369
    .line 370
    const/4 v15, 0x0

    .line 371
    const/16 v16, 0x0

    .line 372
    .line 373
    const/16 v17, 0x1

    .line 374
    .line 375
    const/16 v23, 0x6000

    .line 376
    .line 377
    const v24, 0x1bffa

    .line 378
    .line 379
    .line 380
    move-object/from16 v0, p3

    .line 381
    .line 382
    move/from16 v25, p5

    .line 383
    .line 384
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 385
    .line 386
    .line 387
    move-object/from16 v15, v21

    .line 388
    .line 389
    const/4 v0, 0x0

    .line 390
    goto :goto_7

    .line 391
    :cond_8
    move/from16 v25, p5

    .line 392
    .line 393
    move v0, v6

    .line 394
    :goto_7
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 395
    .line 396
    .line 397
    const v1, -0x62badb74

    .line 398
    .line 399
    .line 400
    invoke-virtual {v15, v1}, Lz0/q;->P(I)V

    .line 401
    .line 402
    .line 403
    if-eqz p4, :cond_9

    .line 404
    .line 405
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 406
    .line 407
    invoke-virtual {v15, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v1

    .line 411
    check-cast v1, Lbc/a;

    .line 412
    .line 413
    iget-wide v2, v1, Lbc/a;->z:J

    .line 414
    .line 415
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 416
    .line 417
    invoke-virtual {v15, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    check-cast v1, Lbc/g;

    .line 422
    .line 423
    iget-object v1, v1, Lbc/g;->b:Lg8/a;

    .line 424
    .line 425
    invoke-virtual {v1, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 426
    .line 427
    .line 428
    move-result-object v20

    .line 429
    shr-int/lit8 v1, v25, 0xc

    .line 430
    .line 431
    and-int/lit8 v22, v1, 0xe

    .line 432
    .line 433
    const/16 v18, 0x0

    .line 434
    .line 435
    const/16 v19, 0x0

    .line 436
    .line 437
    const/4 v1, 0x0

    .line 438
    const-wide/16 v4, 0x0

    .line 439
    .line 440
    const/4 v6, 0x0

    .line 441
    const/4 v7, 0x0

    .line 442
    const/4 v8, 0x0

    .line 443
    const-wide/16 v9, 0x0

    .line 444
    .line 445
    const/4 v11, 0x0

    .line 446
    const/4 v12, 0x0

    .line 447
    const-wide/16 v13, 0x0

    .line 448
    .line 449
    move-object/from16 v21, v15

    .line 450
    .line 451
    const/4 v15, 0x0

    .line 452
    const/16 v16, 0x0

    .line 453
    .line 454
    const/16 v17, 0x2

    .line 455
    .line 456
    const/16 v23, 0x6000

    .line 457
    .line 458
    const v24, 0x1bffa

    .line 459
    .line 460
    .line 461
    move-object/from16 v0, p4

    .line 462
    .line 463
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 464
    .line 465
    .line 466
    move-object/from16 v15, v21

    .line 467
    .line 468
    :cond_9
    const/4 v0, 0x1

    .line 469
    const/4 v1, 0x0

    .line 470
    invoke-static {v15, v1, v0, v0}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 471
    .line 472
    .line 473
    move-object/from16 v1, v28

    .line 474
    .line 475
    :goto_8
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 476
    .line 477
    .line 478
    move-result-object v7

    .line 479
    if-eqz v7, :cond_a

    .line 480
    .line 481
    new-instance v0, Lk8/a;

    .line 482
    .line 483
    move-object/from16 v2, p1

    .line 484
    .line 485
    move-object/from16 v3, p2

    .line 486
    .line 487
    move-object/from16 v4, p3

    .line 488
    .line 489
    move-object/from16 v5, p4

    .line 490
    .line 491
    move/from16 v6, p6

    .line 492
    .line 493
    invoke-direct/range {v0 .. v6}, Lk8/a;-><init>(LO0/i;Ljava/lang/String;LV0/y;Ljava/lang/String;Ljava/lang/String;I)V

    .line 494
    .line 495
    .line 496
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 497
    .line 498
    :cond_a
    return-void
.end method
