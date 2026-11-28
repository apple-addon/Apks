.class public final Lk8/i;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/concerts/c;Loi/q;Loi/q;Ljava/lang/Object;Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    const-string v0, "uiState"

    .line 10
    .line 11
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "onLockupClicked"

    .line 15
    .line 16
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "onLockupLongClicked"

    .line 20
    .line 21
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const v0, 0x68bc0d15

    .line 25
    .line 26
    .line 27
    move-object/from16 v5, p4

    .line 28
    .line 29
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 30
    .line 31
    .line 32
    move-result-object v14

    .line 33
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v5, 0x2

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    const/4 v0, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v0, v5

    .line 43
    :goto_0
    or-int v0, p5, v0

    .line 44
    .line 45
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    if-eqz v7, :cond_1

    .line 50
    .line 51
    const/16 v7, 0x20

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const/16 v7, 0x10

    .line 55
    .line 56
    :goto_1
    or-int/2addr v0, v7

    .line 57
    invoke-virtual {v14, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_2

    .line 62
    .line 63
    const/16 v7, 0x100

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    const/16 v7, 0x80

    .line 67
    .line 68
    :goto_2
    or-int/2addr v0, v7

    .line 69
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-eqz v7, :cond_3

    .line 74
    .line 75
    const/16 v7, 0x800

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_3
    const/16 v7, 0x400

    .line 79
    .line 80
    :goto_3
    or-int/2addr v0, v7

    .line 81
    and-int/lit16 v7, v0, 0x493

    .line 82
    .line 83
    const/16 v10, 0x492

    .line 84
    .line 85
    if-ne v7, v10, :cond_5

    .line 86
    .line 87
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-nez v7, :cond_4

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 95
    .line 96
    .line 97
    goto/16 :goto_b

    .line 98
    .line 99
    :cond_5
    :goto_4
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    const v10, -0x4638c46a    # -3.8000633E-4f

    .line 102
    .line 103
    .line 104
    invoke-virtual {v14, v10}, Lz0/q;->P(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v10

    .line 111
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v11

    .line 115
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 116
    .line 117
    if-nez v10, :cond_6

    .line 118
    .line 119
    if-ne v11, v12, :cond_7

    .line 120
    .line 121
    :cond_6
    new-instance v11, Lb9/m;

    .line 122
    .line 123
    const/16 v10, 0x8

    .line 124
    .line 125
    invoke-direct {v11, v4, v10}, Lb9/m;-><init>(Ljava/lang/Object;I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v14, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    :cond_7
    check-cast v11, Loi/l;

    .line 132
    .line 133
    const/4 v10, 0x0

    .line 134
    invoke-virtual {v14, v10}, Lz0/q;->Y(Z)V

    .line 135
    .line 136
    .line 137
    invoke-static {v7, v11, v14}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 138
    .line 139
    .line 140
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 141
    .line 142
    sget-object v11, LO0/c$a;->a:LO0/e;

    .line 143
    .line 144
    invoke-static {v11, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 145
    .line 146
    .line 147
    move-result-object v11

    .line 148
    iget-wide v8, v14, Lz0/q;->T:J

    .line 149
    .line 150
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 155
    .line 156
    .line 157
    move-result-object v9

    .line 158
    invoke-static {v7, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 159
    .line 160
    .line 161
    move-result-object v15

    .line 162
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 163
    .line 164
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 168
    .line 169
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 170
    .line 171
    .line 172
    iget-boolean v6, v14, Lz0/q;->S:Z

    .line 173
    .line 174
    if-eqz v6, :cond_8

    .line 175
    .line 176
    invoke-virtual {v14, v13}, Lz0/q;->H(Loi/a;)V

    .line 177
    .line 178
    .line 179
    goto :goto_5

    .line 180
    :cond_8
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 181
    .line 182
    .line 183
    :goto_5
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 184
    .line 185
    invoke-static {v11, v6, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 186
    .line 187
    .line 188
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 189
    .line 190
    invoke-static {v9, v6, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 191
    .line 192
    .line 193
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 198
    .line 199
    invoke-static {v14, v6, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 200
    .line 201
    .line 202
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 203
    .line 204
    invoke-static {v14, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 205
    .line 206
    .line 207
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 208
    .line 209
    invoke-static {v15, v6, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 210
    .line 211
    .line 212
    invoke-static {v14}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 213
    .line 214
    .line 215
    move-result-object v6

    .line 216
    instance-of v8, v1, Lcom/apple/android/music/concerts/c$b;

    .line 217
    .line 218
    const/4 v9, 0x1

    .line 219
    const/4 v11, 0x0

    .line 220
    if-eqz v8, :cond_9

    .line 221
    .line 222
    const v0, -0x7facc91b

    .line 223
    .line 224
    .line 225
    invoke-virtual {v14, v0}, Lz0/q;->P(I)V

    .line 226
    .line 227
    .line 228
    invoke-static {v11, v14, v10, v9}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v14, v10}, Lz0/q;->Y(Z)V

    .line 232
    .line 233
    .line 234
    :goto_6
    move-object/from16 v19, v6

    .line 235
    .line 236
    goto/16 :goto_a

    .line 237
    .line 238
    :cond_9
    instance-of v8, v1, Lcom/apple/android/music/concerts/c$a;

    .line 239
    .line 240
    if-eqz v8, :cond_a

    .line 241
    .line 242
    const v0, -0x7fab2907

    .line 243
    .line 244
    .line 245
    invoke-virtual {v14, v0}, Lz0/q;->P(I)V

    .line 246
    .line 247
    .line 248
    move-object v0, v1

    .line 249
    check-cast v0, Lcom/apple/android/music/concerts/c$a;

    .line 250
    .line 251
    iget-object v0, v0, Lcom/apple/android/music/concerts/c$a;->a:Ljava/util/List;

    .line 252
    .line 253
    invoke-static {v0, v11, v14, v10, v5}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v14, v10}, Lz0/q;->Y(Z)V

    .line 257
    .line 258
    .line 259
    goto :goto_6

    .line 260
    :cond_a
    instance-of v5, v1, Lcom/apple/android/music/concerts/c$c;

    .line 261
    .line 262
    if-eqz v5, :cond_11

    .line 263
    .line 264
    const v5, -0x7fa7bd47

    .line 265
    .line 266
    .line 267
    invoke-virtual {v14, v5}, Lz0/q;->P(I)V

    .line 268
    .line 269
    .line 270
    const/4 v5, 0x3

    .line 271
    invoke-static {v10, v14, v5}, LU/O;->a(ILz0/n;I)LU/L;

    .line 272
    .line 273
    .line 274
    move-result-object v8

    .line 275
    sget-object v11, LSb/v;->a:LSb/v;

    .line 276
    .line 277
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    const/4 v11, 0x0

    .line 281
    const/16 v13, 0x180

    .line 282
    .line 283
    invoke-static {v10, v11, v14, v13, v5}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    const/4 v13, 0x6

    .line 288
    invoke-static {v7, v6, v11, v13}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 289
    .line 290
    .line 291
    move-result-object v7

    .line 292
    const-string v11, "artist_concert_room_screen"

    .line 293
    .line 294
    invoke-static {v7, v11, v14}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 295
    .line 296
    .line 297
    move-result-object v7

    .line 298
    sget v11, Lk8/j;->a:F

    .line 299
    .line 300
    iget v13, v5, LS/T0;->c:F

    .line 301
    .line 302
    add-float/2addr v13, v11

    .line 303
    sget-object v11, LRb/n;->c:Lz0/E1;

    .line 304
    .line 305
    invoke-virtual {v14, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v15

    .line 309
    check-cast v15, Lbc/l;

    .line 310
    .line 311
    iget v15, v15, Lbc/l;->b:F

    .line 312
    .line 313
    invoke-virtual {v14, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v11

    .line 317
    check-cast v11, Lbc/l;

    .line 318
    .line 319
    iget v11, v11, Lbc/l;->b:F

    .line 320
    .line 321
    move-object/from16 v18, v7

    .line 322
    .line 323
    new-instance v7, LS/T0;

    .line 324
    .line 325
    iget v5, v5, LS/T0;->e:F

    .line 326
    .line 327
    invoke-direct {v7, v15, v13, v11, v5}, LS/T0;-><init>(FFFF)V

    .line 328
    .line 329
    .line 330
    const v5, -0x67366ede

    .line 331
    .line 332
    .line 333
    invoke-virtual {v14, v5}, Lz0/q;->P(I)V

    .line 334
    .line 335
    .line 336
    and-int/lit8 v5, v0, 0xe

    .line 337
    .line 338
    const/4 v11, 0x4

    .line 339
    if-eq v5, v11, :cond_b

    .line 340
    .line 341
    move v5, v10

    .line 342
    goto :goto_7

    .line 343
    :cond_b
    move v5, v9

    .line 344
    :goto_7
    and-int/lit8 v11, v0, 0x70

    .line 345
    .line 346
    const/16 v13, 0x20

    .line 347
    .line 348
    if-ne v11, v13, :cond_c

    .line 349
    .line 350
    move v11, v9

    .line 351
    goto :goto_8

    .line 352
    :cond_c
    move v11, v10

    .line 353
    :goto_8
    or-int/2addr v5, v11

    .line 354
    and-int/lit16 v0, v0, 0x380

    .line 355
    .line 356
    const/16 v13, 0x100

    .line 357
    .line 358
    if-ne v0, v13, :cond_d

    .line 359
    .line 360
    move v0, v9

    .line 361
    goto :goto_9

    .line 362
    :cond_d
    move v0, v10

    .line 363
    :goto_9
    or-int/2addr v0, v5

    .line 364
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v5

    .line 368
    if-nez v0, :cond_e

    .line 369
    .line 370
    if-ne v5, v12, :cond_f

    .line 371
    .line 372
    :cond_e
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;

    .line 373
    .line 374
    const/4 v0, 0x1

    .line 375
    invoke-direct {v5, v1, v2, v3, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v14, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    :cond_f
    move-object v13, v5

    .line 382
    check-cast v13, Loi/l;

    .line 383
    .line 384
    invoke-virtual {v14, v10}, Lz0/q;->Y(Z)V

    .line 385
    .line 386
    .line 387
    const/4 v11, 0x0

    .line 388
    const/4 v12, 0x0

    .line 389
    move-object v0, v6

    .line 390
    move-object v6, v8

    .line 391
    const/4 v8, 0x0

    .line 392
    move v5, v9

    .line 393
    const/4 v9, 0x0

    .line 394
    move v15, v10

    .line 395
    const/4 v10, 0x0

    .line 396
    move/from16 v16, v15

    .line 397
    .line 398
    const/4 v15, 0x0

    .line 399
    move/from16 v17, v16

    .line 400
    .line 401
    const/16 v16, 0x1f8

    .line 402
    .line 403
    move-object/from16 v19, v0

    .line 404
    .line 405
    move/from16 v0, v17

    .line 406
    .line 407
    move-object/from16 v5, v18

    .line 408
    .line 409
    invoke-static/range {v5 .. v16}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 413
    .line 414
    .line 415
    :goto_a
    sget-object v0, LRb/n;->b:Lz0/E1;

    .line 416
    .line 417
    move-object/from16 v5, v19

    .line 418
    .line 419
    invoke-virtual {v0, v5}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    sget-object v5, Lk8/k;->b:LH0/h;

    .line 424
    .line 425
    const/16 v6, 0x38

    .line 426
    .line 427
    invoke-static {v0, v5, v14, v6}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 428
    .line 429
    .line 430
    const/4 v5, 0x1

    .line 431
    invoke-virtual {v14, v5}, Lz0/q;->Y(Z)V

    .line 432
    .line 433
    .line 434
    :goto_b
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 435
    .line 436
    .line 437
    move-result-object v6

    .line 438
    if-eqz v6, :cond_10

    .line 439
    .line 440
    new-instance v0, Lk8/d;

    .line 441
    .line 442
    move/from16 v5, p5

    .line 443
    .line 444
    invoke-direct/range {v0 .. v5}, Lk8/d;-><init>(Lcom/apple/android/music/concerts/c;Loi/q;Loi/q;Ljava/lang/Object;I)V

    .line 445
    .line 446
    .line 447
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 448
    .line 449
    :cond_10
    return-void

    .line 450
    :cond_11
    move v0, v10

    .line 451
    const v1, -0x67371965

    .line 452
    .line 453
    .line 454
    invoke-static {v1, v14, v0}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    throw v0
.end method
