.class public final Lx0/K;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lw0/d6;LH0/h;Lw0/i6;LH0/h;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v1, p2

    .line 2
    .line 3
    move-object/from16 v8, p3

    .line 4
    .line 5
    move/from16 v9, p5

    .line 6
    .line 7
    const/4 v10, 0x1

    .line 8
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 9
    .line 10
    const v2, -0x48d45f10

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p4

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    and-int/lit8 v2, v9, 0x6

    .line 20
    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    move-object/from16 v2, p0

    .line 24
    .line 25
    invoke-virtual {v6, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    const/4 v3, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v3, 0x2

    .line 34
    :goto_0
    or-int/2addr v3, v9

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move-object/from16 v2, p0

    .line 37
    .line 38
    move v3, v9

    .line 39
    :goto_1
    and-int/lit8 v4, v9, 0x30

    .line 40
    .line 41
    move-object/from16 v5, p1

    .line 42
    .line 43
    if-nez v4, :cond_3

    .line 44
    .line 45
    invoke-virtual {v6, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_2

    .line 50
    .line 51
    const/16 v4, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v4, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v3, v4

    .line 57
    :cond_3
    and-int/lit16 v4, v9, 0x180

    .line 58
    .line 59
    if-nez v4, :cond_6

    .line 60
    .line 61
    and-int/lit16 v4, v9, 0x200

    .line 62
    .line 63
    if-nez v4, :cond_4

    .line 64
    .line 65
    invoke-virtual {v6, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    invoke-virtual {v6, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    :goto_3
    if-eqz v4, :cond_5

    .line 75
    .line 76
    const/16 v4, 0x100

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_5
    const/16 v4, 0x80

    .line 80
    .line 81
    :goto_4
    or-int/2addr v3, v4

    .line 82
    :cond_6
    and-int/lit16 v4, v9, 0xc00

    .line 83
    .line 84
    if-nez v4, :cond_8

    .line 85
    .line 86
    invoke-virtual {v6, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_7

    .line 91
    .line 92
    const/16 v4, 0x800

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_7
    const/16 v4, 0x400

    .line 96
    .line 97
    :goto_5
    or-int/2addr v3, v4

    .line 98
    :cond_8
    and-int/lit16 v4, v9, 0x6000

    .line 99
    .line 100
    if-nez v4, :cond_a

    .line 101
    .line 102
    const/4 v4, 0x0

    .line 103
    invoke-virtual {v6, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_9

    .line 108
    .line 109
    const/16 v4, 0x4000

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_9
    const/16 v4, 0x2000

    .line 113
    .line 114
    :goto_6
    or-int/2addr v3, v4

    .line 115
    :cond_a
    const/high16 v4, 0x30000

    .line 116
    .line 117
    and-int v7, v9, v4

    .line 118
    .line 119
    const/4 v12, 0x0

    .line 120
    if-nez v7, :cond_c

    .line 121
    .line 122
    invoke-virtual {v6, v12}, Lz0/q;->c(Z)Z

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    if-eqz v7, :cond_b

    .line 127
    .line 128
    const/high16 v7, 0x20000

    .line 129
    .line 130
    goto :goto_7

    .line 131
    :cond_b
    const/high16 v7, 0x10000

    .line 132
    .line 133
    :goto_7
    or-int/2addr v3, v7

    .line 134
    :cond_c
    const/high16 v7, 0x180000

    .line 135
    .line 136
    and-int/2addr v7, v9

    .line 137
    if-nez v7, :cond_e

    .line 138
    .line 139
    invoke-virtual {v6, v10}, Lz0/q;->c(Z)Z

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    if-eqz v7, :cond_d

    .line 144
    .line 145
    const/high16 v7, 0x100000

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_d
    const/high16 v7, 0x80000

    .line 149
    .line 150
    :goto_8
    or-int/2addr v3, v7

    .line 151
    :cond_e
    const/high16 v7, 0xc00000

    .line 152
    .line 153
    and-int/2addr v7, v9

    .line 154
    if-nez v7, :cond_10

    .line 155
    .line 156
    invoke-virtual {v6, v12}, Lz0/q;->c(Z)Z

    .line 157
    .line 158
    .line 159
    move-result v7

    .line 160
    if-eqz v7, :cond_f

    .line 161
    .line 162
    const/high16 v7, 0x800000

    .line 163
    .line 164
    goto :goto_9

    .line 165
    :cond_f
    const/high16 v7, 0x400000

    .line 166
    .line 167
    :goto_9
    or-int/2addr v3, v7

    .line 168
    :cond_10
    const/high16 v7, 0x6000000

    .line 169
    .line 170
    and-int/2addr v7, v9

    .line 171
    if-nez v7, :cond_12

    .line 172
    .line 173
    invoke-virtual {v6, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    if-eqz v7, :cond_11

    .line 178
    .line 179
    const/high16 v7, 0x4000000

    .line 180
    .line 181
    goto :goto_a

    .line 182
    :cond_11
    const/high16 v7, 0x2000000

    .line 183
    .line 184
    :goto_a
    or-int/2addr v3, v7

    .line 185
    :cond_12
    move v13, v3

    .line 186
    const v3, 0x2492493

    .line 187
    .line 188
    .line 189
    and-int/2addr v3, v13

    .line 190
    const v7, 0x2492492

    .line 191
    .line 192
    .line 193
    if-eq v3, v7, :cond_13

    .line 194
    .line 195
    move v3, v10

    .line 196
    goto :goto_b

    .line 197
    :cond_13
    move v3, v12

    .line 198
    :goto_b
    and-int/lit8 v7, v13, 0x1

    .line 199
    .line 200
    invoke-virtual {v6, v7, v3}, Lz0/q;->s(IZ)Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-eqz v3, :cond_1e

    .line 205
    .line 206
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 211
    .line 212
    if-ne v3, v14, :cond_14

    .line 213
    .line 214
    sget-object v3, Lz0/V;->a:Lz0/S;

    .line 215
    .line 216
    invoke-virtual {v6}, Lz0/q;->p()Lei/e;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    invoke-static {v3, v6}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    :cond_14
    check-cast v3, LNj/G;

    .line 225
    .line 226
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v7

    .line 230
    if-ne v7, v14, :cond_15

    .line 231
    .line 232
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 233
    .line 234
    invoke-static {v7}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    invoke-virtual {v6, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    :cond_15
    check-cast v7, Lz0/t0;

    .line 242
    .line 243
    sget-object v15, LO0/c$a;->a:LO0/e;

    .line 244
    .line 245
    invoke-static {v15, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 246
    .line 247
    .line 248
    move-result-object v15

    .line 249
    move/from16 p4, v4

    .line 250
    .line 251
    invoke-interface {v6}, Lz0/n;->K()I

    .line 252
    .line 253
    .line 254
    move-result v4

    .line 255
    invoke-virtual {v6}, Lz0/q;->T()Lz0/J0;

    .line 256
    .line 257
    .line 258
    move-result-object v11

    .line 259
    invoke-static {v0, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 264
    .line 265
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 266
    .line 267
    .line 268
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 269
    .line 270
    invoke-virtual {v6}, Lz0/q;->G()V

    .line 271
    .line 272
    .line 273
    iget-boolean v12, v6, Lz0/q;->S:Z

    .line 274
    .line 275
    if-eqz v12, :cond_16

    .line 276
    .line 277
    invoke-virtual {v6, v10}, Lz0/q;->H(Loi/a;)V

    .line 278
    .line 279
    .line 280
    goto :goto_c

    .line 281
    :cond_16
    invoke-virtual {v6}, Lz0/q;->r()V

    .line 282
    .line 283
    .line 284
    :goto_c
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 285
    .line 286
    invoke-static {v15, v10, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 287
    .line 288
    .line 289
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 290
    .line 291
    invoke-static {v11, v10, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 292
    .line 293
    .line 294
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 295
    .line 296
    iget-boolean v11, v6, Lz0/q;->S:Z

    .line 297
    .line 298
    if-nez v11, :cond_17

    .line 299
    .line 300
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v11

    .line 304
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 305
    .line 306
    .line 307
    move-result-object v12

    .line 308
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v11

    .line 312
    if-nez v11, :cond_18

    .line 313
    .line 314
    :cond_17
    invoke-static {v4, v6, v4, v10}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 315
    .line 316
    .line 317
    :cond_18
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 318
    .line 319
    invoke-static {v0, v4, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v1}, Lw0/i6;->b()Z

    .line 323
    .line 324
    .line 325
    move-result v0

    .line 326
    if-eqz v0, :cond_19

    .line 327
    .line 328
    const v0, -0x70ba143f

    .line 329
    .line 330
    .line 331
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 332
    .line 333
    .line 334
    and-int/lit8 v0, v13, 0xe

    .line 335
    .line 336
    or-int v0, v0, p4

    .line 337
    .line 338
    shr-int/lit8 v4, v13, 0x3

    .line 339
    .line 340
    and-int/lit8 v4, v4, 0x70

    .line 341
    .line 342
    or-int/2addr v0, v4

    .line 343
    shr-int/lit8 v4, v13, 0x6

    .line 344
    .line 345
    and-int/lit16 v4, v4, 0x380

    .line 346
    .line 347
    or-int/2addr v0, v4

    .line 348
    shl-int/lit8 v4, v13, 0xf

    .line 349
    .line 350
    const/high16 v10, 0x380000

    .line 351
    .line 352
    and-int/2addr v4, v10

    .line 353
    or-int/2addr v0, v4

    .line 354
    move-object v2, v3

    .line 355
    const/4 v3, 0x0

    .line 356
    move-object v4, v7

    .line 357
    move v7, v0

    .line 358
    move-object/from16 v0, p0

    .line 359
    .line 360
    invoke-static/range {v0 .. v7}, Lx0/K;->b(Lw0/d6;Lw0/i6;LNj/G;ZLz0/t0;LH0/h;Lz0/n;I)V

    .line 361
    .line 362
    .line 363
    const/4 v0, 0x0

    .line 364
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 365
    .line 366
    .line 367
    goto :goto_d

    .line 368
    :cond_19
    move-object v4, v7

    .line 369
    const/4 v0, 0x0

    .line 370
    const v2, -0x70b44974

    .line 371
    .line 372
    .line 373
    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 377
    .line 378
    .line 379
    :goto_d
    shr-int/lit8 v2, v13, 0x12

    .line 380
    .line 381
    and-int/lit8 v2, v2, 0xe

    .line 382
    .line 383
    or-int/lit16 v2, v2, 0x180

    .line 384
    .line 385
    shr-int/lit8 v3, v13, 0x3

    .line 386
    .line 387
    and-int/lit8 v3, v3, 0x70

    .line 388
    .line 389
    or-int/2addr v2, v3

    .line 390
    shr-int/lit8 v3, v13, 0xc

    .line 391
    .line 392
    and-int/lit16 v3, v3, 0x1c00

    .line 393
    .line 394
    or-int/2addr v2, v3

    .line 395
    const v3, 0xe000

    .line 396
    .line 397
    .line 398
    shl-int/lit8 v5, v13, 0x3

    .line 399
    .line 400
    and-int/2addr v3, v5

    .line 401
    or-int/2addr v2, v3

    .line 402
    shr-int/lit8 v3, v13, 0x9

    .line 403
    .line 404
    const/high16 v5, 0x70000

    .line 405
    .line 406
    and-int/2addr v3, v5

    .line 407
    or-int/2addr v2, v3

    .line 408
    invoke-static {v1, v4, v8, v6, v2}, Lx0/K;->c(Lw0/i6;Lz0/t0;LH0/h;Lz0/n;I)V

    .line 409
    .line 410
    .line 411
    const/4 v2, 0x1

    .line 412
    invoke-virtual {v6, v2}, Lz0/q;->Y(Z)V

    .line 413
    .line 414
    .line 415
    and-int/lit16 v3, v13, 0x380

    .line 416
    .line 417
    const/16 v4, 0x100

    .line 418
    .line 419
    if-eq v3, v4, :cond_1b

    .line 420
    .line 421
    and-int/lit16 v3, v13, 0x200

    .line 422
    .line 423
    if-eqz v3, :cond_1a

    .line 424
    .line 425
    invoke-virtual {v6, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    move-result v3

    .line 429
    if-eqz v3, :cond_1a

    .line 430
    .line 431
    goto :goto_e

    .line 432
    :cond_1a
    move v10, v0

    .line 433
    goto :goto_f

    .line 434
    :cond_1b
    :goto_e
    move v10, v2

    .line 435
    :goto_f
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    if-nez v10, :cond_1c

    .line 440
    .line 441
    if-ne v0, v14, :cond_1d

    .line 442
    .line 443
    :cond_1c
    new-instance v0, LCk/W;

    .line 444
    .line 445
    const/16 v2, 0x8

    .line 446
    .line 447
    invoke-direct {v0, v1, v2}, LCk/W;-><init>(Ljava/lang/Object;I)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v6, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    :cond_1d
    check-cast v0, Loi/l;

    .line 454
    .line 455
    invoke-static {v1, v0, v6}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 456
    .line 457
    .line 458
    goto :goto_10

    .line 459
    :cond_1e
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 460
    .line 461
    .line 462
    :goto_10
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 463
    .line 464
    .line 465
    move-result-object v6

    .line 466
    if-eqz v6, :cond_1f

    .line 467
    .line 468
    new-instance v0, Lx0/A;

    .line 469
    .line 470
    move-object/from16 v2, p1

    .line 471
    .line 472
    move-object v3, v1

    .line 473
    move-object v4, v8

    .line 474
    move v5, v9

    .line 475
    move-object/from16 v1, p0

    .line 476
    .line 477
    invoke-direct/range {v0 .. v5}, Lx0/A;-><init>(Lw0/d6;LH0/h;Lw0/i6;LH0/h;I)V

    .line 478
    .line 479
    .line 480
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 481
    .line 482
    :cond_1f
    return-void
.end method

.method public static final b(Lw0/d6;Lw0/i6;LNj/G;ZLz0/t0;LH0/h;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, -0x5443a8da

    .line 2
    .line 3
    .line 4
    invoke-interface {p6, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p6, p7, 0x6

    .line 9
    .line 10
    if-nez p6, :cond_1

    .line 11
    .line 12
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p6

    .line 16
    if-eqz p6, :cond_0

    .line 17
    .line 18
    const/4 p6, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p6, 0x2

    .line 21
    :goto_0
    or-int/2addr p6, p7

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p6, p7

    .line 24
    :goto_1
    and-int/lit8 v0, p7, 0x30

    .line 25
    .line 26
    const/16 v1, 0x20

    .line 27
    .line 28
    if-nez v0, :cond_4

    .line 29
    .line 30
    and-int/lit8 v0, p7, 0x40

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    :goto_2
    if-eqz v0, :cond_3

    .line 44
    .line 45
    move v0, v1

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    const/16 v0, 0x10

    .line 48
    .line 49
    :goto_3
    or-int/2addr p6, v0

    .line 50
    :cond_4
    and-int/lit16 v0, p7, 0x180

    .line 51
    .line 52
    const/16 v2, 0x100

    .line 53
    .line 54
    if-nez v0, :cond_6

    .line 55
    .line 56
    const/4 v0, 0x0

    .line 57
    invoke-virtual {v5, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    move v0, v2

    .line 64
    goto :goto_4

    .line 65
    :cond_5
    const/16 v0, 0x80

    .line 66
    .line 67
    :goto_4
    or-int/2addr p6, v0

    .line 68
    :cond_6
    and-int/lit16 v0, p7, 0xc00

    .line 69
    .line 70
    if-nez v0, :cond_8

    .line 71
    .line 72
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_7

    .line 77
    .line 78
    const/16 v0, 0x800

    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_7
    const/16 v0, 0x400

    .line 82
    .line 83
    :goto_5
    or-int/2addr p6, v0

    .line 84
    :cond_8
    and-int/lit16 v0, p7, 0x6000

    .line 85
    .line 86
    if-nez v0, :cond_a

    .line 87
    .line 88
    invoke-virtual {v5, p3}, Lz0/q;->c(Z)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_9

    .line 93
    .line 94
    const/16 v0, 0x4000

    .line 95
    .line 96
    goto :goto_6

    .line 97
    :cond_9
    const/16 v0, 0x2000

    .line 98
    .line 99
    :goto_6
    or-int/2addr p6, v0

    .line 100
    :cond_a
    const/high16 v0, 0x30000

    .line 101
    .line 102
    and-int/2addr v0, p7

    .line 103
    const/high16 v3, 0x20000

    .line 104
    .line 105
    if-nez v0, :cond_c

    .line 106
    .line 107
    invoke-virtual {v5, p4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_b

    .line 112
    .line 113
    move v0, v3

    .line 114
    goto :goto_7

    .line 115
    :cond_b
    const/high16 v0, 0x10000

    .line 116
    .line 117
    :goto_7
    or-int/2addr p6, v0

    .line 118
    :cond_c
    const/high16 v0, 0x180000

    .line 119
    .line 120
    and-int/2addr v0, p7

    .line 121
    if-nez v0, :cond_e

    .line 122
    .line 123
    invoke-virtual {v5, p5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_d

    .line 128
    .line 129
    const/high16 v0, 0x100000

    .line 130
    .line 131
    goto :goto_8

    .line 132
    :cond_d
    const/high16 v0, 0x80000

    .line 133
    .line 134
    :goto_8
    or-int/2addr p6, v0

    .line 135
    :cond_e
    const v0, 0x92493

    .line 136
    .line 137
    .line 138
    and-int/2addr v0, p6

    .line 139
    const/4 v4, 0x1

    .line 140
    const v6, 0x92492

    .line 141
    .line 142
    .line 143
    const/4 v7, 0x0

    .line 144
    if-eq v0, v6, :cond_f

    .line 145
    .line 146
    move v0, v4

    .line 147
    goto :goto_9

    .line 148
    :cond_f
    move v0, v7

    .line 149
    :goto_9
    and-int/lit8 v6, p6, 0x1

    .line 150
    .line 151
    invoke-virtual {v5, v6, v0}, Lz0/q;->s(IZ)Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_16

    .line 156
    .line 157
    const v0, 0x7f140b33

    .line 158
    .line 159
    .line 160
    invoke-static {v5, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    and-int/lit16 v6, p6, 0x380

    .line 165
    .line 166
    if-ne v6, v2, :cond_10

    .line 167
    .line 168
    move v2, v4

    .line 169
    goto :goto_a

    .line 170
    :cond_10
    move v2, v7

    .line 171
    :goto_a
    and-int/lit8 v6, p6, 0x70

    .line 172
    .line 173
    if-eq v6, v1, :cond_12

    .line 174
    .line 175
    and-int/lit8 v1, p6, 0x40

    .line 176
    .line 177
    if-eqz v1, :cond_11

    .line 178
    .line 179
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_11

    .line 184
    .line 185
    goto :goto_b

    .line 186
    :cond_11
    move v1, v7

    .line 187
    goto :goto_c

    .line 188
    :cond_12
    :goto_b
    move v1, v4

    .line 189
    :goto_c
    or-int/2addr v1, v2

    .line 190
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    or-int/2addr v1, v2

    .line 195
    const/high16 v2, 0x70000

    .line 196
    .line 197
    and-int/2addr v2, p6

    .line 198
    if-ne v2, v3, :cond_13

    .line 199
    .line 200
    move v7, v4

    .line 201
    :cond_13
    or-int/2addr v1, v7

    .line 202
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    if-nez v1, :cond_14

    .line 207
    .line 208
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 209
    .line 210
    if-ne v2, v1, :cond_15

    .line 211
    .line 212
    :cond_14
    new-instance v2, Lcom/apple/android/music/player/K0;

    .line 213
    .line 214
    const/4 v1, 0x2

    .line 215
    invoke-direct {v2, p1, p2, p4, v1}, Lcom/apple/android/music/player/K0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v5, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    :cond_15
    check-cast v2, Loi/a;

    .line 222
    .line 223
    new-instance v3, LS1/T;

    .line 224
    .line 225
    const/16 v1, 0xe

    .line 226
    .line 227
    invoke-direct {v3, p3, v1}, LS1/T;-><init>(ZI)V

    .line 228
    .line 229
    .line 230
    new-instance v6, Lx0/E;

    .line 231
    .line 232
    invoke-direct {v6, v0, p5}, Lx0/E;-><init>(Ljava/lang/String;LH0/h;)V

    .line 233
    .line 234
    .line 235
    const v0, -0x4cc0d43c

    .line 236
    .line 237
    .line 238
    invoke-static {v0, v4, v6, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    and-int/2addr p6, v1

    .line 243
    or-int/lit16 v6, p6, 0xc00

    .line 244
    .line 245
    const/4 v7, 0x0

    .line 246
    move-object v1, p0

    .line 247
    invoke-static/range {v1 .. v7}, LS1/k;->a(LS1/S;Loi/a;LS1/T;LH0/h;Lz0/n;II)V

    .line 248
    .line 249
    .line 250
    goto :goto_d

    .line 251
    :cond_16
    move-object v1, p0

    .line 252
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 253
    .line 254
    .line 255
    :goto_d
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    if-eqz v0, :cond_17

    .line 260
    .line 261
    new-instance p0, Lx0/B;

    .line 262
    .line 263
    move-object p6, p5

    .line 264
    move-object p5, p4

    .line 265
    move p4, p3

    .line 266
    move-object p3, p2

    .line 267
    move-object p2, p1

    .line 268
    move-object p1, v1

    .line 269
    invoke-direct/range {p0 .. p7}, Lx0/B;-><init>(Lw0/d6;Lw0/i6;LNj/G;ZLz0/t0;LH0/h;I)V

    .line 270
    .line 271
    .line 272
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 273
    .line 274
    :cond_17
    return-void
.end method

.method public static final c(Lw0/i6;Lz0/t0;LH0/h;Lz0/n;I)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x6

    .line 3
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 4
    .line 5
    const v3, 0x6fa740c0

    .line 6
    .line 7
    .line 8
    invoke-interface {p3, v3}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    and-int/lit8 v3, p4, 0x6

    .line 13
    .line 14
    if-nez v3, :cond_1

    .line 15
    .line 16
    invoke-virtual {p3, v0}, Lz0/q;->c(Z)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const/4 v3, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v3, 0x2

    .line 25
    :goto_0
    or-int/2addr v3, p4

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v3, p4

    .line 28
    :goto_1
    and-int/lit8 v4, p4, 0x30

    .line 29
    .line 30
    if-nez v4, :cond_4

    .line 31
    .line 32
    and-int/lit8 v4, p4, 0x40

    .line 33
    .line 34
    if-nez v4, :cond_2

    .line 35
    .line 36
    invoke-virtual {p3, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    :goto_2
    if-eqz v4, :cond_3

    .line 46
    .line 47
    const/16 v4, 0x20

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_3
    const/16 v4, 0x10

    .line 51
    .line 52
    :goto_3
    or-int/2addr v3, v4

    .line 53
    :cond_4
    and-int/lit16 v4, p4, 0x180

    .line 54
    .line 55
    if-nez v4, :cond_6

    .line 56
    .line 57
    invoke-virtual {p3, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_5

    .line 62
    .line 63
    const/16 v4, 0x100

    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_5
    const/16 v4, 0x80

    .line 67
    .line 68
    :goto_4
    or-int/2addr v3, v4

    .line 69
    :cond_6
    and-int/lit16 v4, p4, 0xc00

    .line 70
    .line 71
    const/4 v5, 0x0

    .line 72
    if-nez v4, :cond_8

    .line 73
    .line 74
    invoke-virtual {p3, v5}, Lz0/q;->c(Z)Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_7

    .line 79
    .line 80
    const/16 v4, 0x800

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_7
    const/16 v4, 0x400

    .line 84
    .line 85
    :goto_5
    or-int/2addr v3, v4

    .line 86
    :cond_8
    and-int/lit16 v4, p4, 0x6000

    .line 87
    .line 88
    if-nez v4, :cond_a

    .line 89
    .line 90
    invoke-virtual {p3, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_9

    .line 95
    .line 96
    const/16 v4, 0x4000

    .line 97
    .line 98
    goto :goto_6

    .line 99
    :cond_9
    const/16 v4, 0x2000

    .line 100
    .line 101
    :goto_6
    or-int/2addr v3, v4

    .line 102
    :cond_a
    const/high16 v4, 0x30000

    .line 103
    .line 104
    and-int/2addr v4, p4

    .line 105
    if-nez v4, :cond_c

    .line 106
    .line 107
    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-eqz v4, :cond_b

    .line 112
    .line 113
    const/high16 v4, 0x20000

    .line 114
    .line 115
    goto :goto_7

    .line 116
    :cond_b
    const/high16 v4, 0x10000

    .line 117
    .line 118
    :goto_7
    or-int/2addr v3, v4

    .line 119
    :cond_c
    const v4, 0x12493

    .line 120
    .line 121
    .line 122
    and-int/2addr v4, v3

    .line 123
    const v6, 0x12492

    .line 124
    .line 125
    .line 126
    if-eq v4, v6, :cond_d

    .line 127
    .line 128
    move v4, v0

    .line 129
    goto :goto_8

    .line 130
    :cond_d
    move v4, v5

    .line 131
    :goto_8
    and-int/lit8 v6, v3, 0x1

    .line 132
    .line 133
    invoke-virtual {p3, v6, v4}, Lz0/q;->s(IZ)Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-eqz v4, :cond_12

    .line 138
    .line 139
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 144
    .line 145
    if-ne v4, v6, :cond_e

    .line 146
    .line 147
    sget-object v4, Lz0/V;->a:Lz0/S;

    .line 148
    .line 149
    invoke-virtual {p3}, Lz0/q;->p()Lei/e;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-static {v4, p3}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    :cond_e
    check-cast v4, LNj/G;

    .line 158
    .line 159
    const v6, 0x7f140b36

    .line 160
    .line 161
    .line 162
    invoke-static {p3, v6}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    new-instance v7, Lx0/G;

    .line 167
    .line 168
    invoke-direct {v7, p0}, Lx0/G;-><init>(Lw0/i6;)V

    .line 169
    .line 170
    .line 171
    invoke-static {v2, p0, v7}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    new-instance v7, Lx0/H;

    .line 176
    .line 177
    invoke-direct {v7, p0}, Lx0/H;-><init>(Lw0/i6;)V

    .line 178
    .line 179
    .line 180
    invoke-static {v2, p0, v7}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    new-instance v7, Lx0/z;

    .line 185
    .line 186
    invoke-direct {v7, v6, v4, p0}, Lx0/z;-><init>(Ljava/lang/String;LNj/G;Lw0/i6;)V

    .line 187
    .line 188
    .line 189
    new-instance v6, Lx0/k0;

    .line 190
    .line 191
    invoke-direct {v6, v7}, Lx0/k0;-><init>(Lx0/z;)V

    .line 192
    .line 193
    .line 194
    invoke-interface {v2, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    new-instance v6, LBa/d0;

    .line 199
    .line 200
    invoke-direct {v6, v4, v1, p0}, LBa/d0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    invoke-static {v2, v6}, LT0/e;->a(LO0/i;Loi/l;)LO0/i;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    new-instance v2, Lx0/J;

    .line 208
    .line 209
    invoke-direct {v2, p0, p1}, Lx0/J;-><init>(Lw0/i6;Lz0/t0;)V

    .line 210
    .line 211
    .line 212
    invoke-static {v1, v2}, Lg1/e;->b(LO0/i;Loi/l;)LO0/i;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 217
    .line 218
    invoke-static {v2, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    invoke-interface {p3}, Lz0/n;->K()I

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    invoke-virtual {p3}, Lz0/q;->T()Lz0/J0;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    invoke-static {v1, p3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 235
    .line 236
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 240
    .line 241
    invoke-virtual {p3}, Lz0/q;->G()V

    .line 242
    .line 243
    .line 244
    iget-boolean v7, p3, Lz0/q;->S:Z

    .line 245
    .line 246
    if-eqz v7, :cond_f

    .line 247
    .line 248
    invoke-virtual {p3, v6}, Lz0/q;->H(Loi/a;)V

    .line 249
    .line 250
    .line 251
    goto :goto_9

    .line 252
    :cond_f
    invoke-virtual {p3}, Lz0/q;->r()V

    .line 253
    .line 254
    .line 255
    :goto_9
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 256
    .line 257
    invoke-static {v2, v6, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 258
    .line 259
    .line 260
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 261
    .line 262
    invoke-static {v5, v2, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 263
    .line 264
    .line 265
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 266
    .line 267
    iget-boolean v5, p3, Lz0/q;->S:Z

    .line 268
    .line 269
    if-nez v5, :cond_10

    .line 270
    .line 271
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 276
    .line 277
    .line 278
    move-result-object v6

    .line 279
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v5

    .line 283
    if-nez v5, :cond_11

    .line 284
    .line 285
    :cond_10
    invoke-static {v4, p3, v4, v2}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 286
    .line 287
    .line 288
    :cond_11
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 289
    .line 290
    invoke-static {v1, v2, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 291
    .line 292
    .line 293
    shr-int/lit8 v1, v3, 0xf

    .line 294
    .line 295
    and-int/lit8 v1, v1, 0xe

    .line 296
    .line 297
    invoke-static {v1, p2, p3, v0}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 298
    .line 299
    .line 300
    goto :goto_a

    .line 301
    :cond_12
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 302
    .line 303
    .line 304
    :goto_a
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 305
    .line 306
    .line 307
    move-result-object p3

    .line 308
    if-eqz p3, :cond_13

    .line 309
    .line 310
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;

    .line 311
    .line 312
    invoke-direct {v0, p0, p1, p2, p4}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;-><init>(Lw0/i6;Lz0/t0;LH0/h;I)V

    .line 313
    .line 314
    .line 315
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 316
    .line 317
    :cond_13
    return-void
.end method
