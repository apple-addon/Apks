.class public final Lcom/apple/android/music/newtab/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/newtab/f;Loi/p;Loi/q;Loi/q;Loi/a;Loi/a;LZb/g;Lz0/n;I)V
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/newtab/f;",
            "Loi/p<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LZb/g;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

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
    move-object/from16 v8, p4

    .line 10
    .line 11
    move-object/from16 v10, p5

    .line 12
    .line 13
    move-object/from16 v7, p6

    .line 14
    .line 15
    const-string v0, "newTabUiState"

    .line 16
    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "onHeaderClicked"

    .line 21
    .line 22
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "onLockupClicked"

    .line 26
    .line 27
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "onLockupLongClicked"

    .line 31
    .line 32
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "onUpSellButtonClick"

    .line 36
    .line 37
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string v0, "onRetryButtonClicked"

    .line 41
    .line 42
    invoke-static {v10, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v0, "mixedContentLockupFactory"

    .line 46
    .line 47
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const v0, 0x2d55255d

    .line 51
    .line 52
    .line 53
    move-object/from16 v5, p7

    .line 54
    .line 55
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 56
    .line 57
    .line 58
    move-result-object v11

    .line 59
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_0

    .line 64
    .line 65
    const/4 v0, 0x4

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    const/4 v0, 0x2

    .line 68
    :goto_0
    or-int v0, p8, v0

    .line 69
    .line 70
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v9

    .line 74
    if-eqz v9, :cond_1

    .line 75
    .line 76
    const/16 v9, 0x20

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    const/16 v9, 0x10

    .line 80
    .line 81
    :goto_1
    or-int/2addr v0, v9

    .line 82
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    if-eqz v9, :cond_2

    .line 87
    .line 88
    const/16 v9, 0x100

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    const/16 v9, 0x80

    .line 92
    .line 93
    :goto_2
    or-int/2addr v0, v9

    .line 94
    invoke-virtual {v11, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v9

    .line 98
    if-eqz v9, :cond_3

    .line 99
    .line 100
    const/16 v9, 0x800

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_3
    const/16 v9, 0x400

    .line 104
    .line 105
    :goto_3
    or-int/2addr v0, v9

    .line 106
    invoke-virtual {v11, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    if-eqz v9, :cond_4

    .line 111
    .line 112
    const/16 v9, 0x4000

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_4
    const/16 v9, 0x2000

    .line 116
    .line 117
    :goto_4
    or-int/2addr v0, v9

    .line 118
    invoke-virtual {v11, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v9

    .line 122
    if-eqz v9, :cond_5

    .line 123
    .line 124
    const/high16 v9, 0x20000

    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_5
    const/high16 v9, 0x10000

    .line 128
    .line 129
    :goto_5
    or-int/2addr v0, v9

    .line 130
    invoke-virtual {v11, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v9

    .line 134
    if-eqz v9, :cond_6

    .line 135
    .line 136
    const/high16 v9, 0x100000

    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_6
    const/high16 v9, 0x80000

    .line 140
    .line 141
    :goto_6
    or-int/2addr v0, v9

    .line 142
    const v9, 0x92493

    .line 143
    .line 144
    .line 145
    and-int/2addr v9, v0

    .line 146
    const v14, 0x92492

    .line 147
    .line 148
    .line 149
    if-ne v9, v14, :cond_8

    .line 150
    .line 151
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 152
    .line 153
    .line 154
    move-result v9

    .line 155
    if-nez v9, :cond_7

    .line 156
    .line 157
    goto :goto_8

    .line 158
    :cond_7
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 159
    .line 160
    .line 161
    :goto_7
    move-object v1, v11

    .line 162
    goto/16 :goto_12

    .line 163
    .line 164
    :cond_8
    :goto_8
    instance-of v9, v1, Lcom/apple/android/music/newtab/f$b;

    .line 165
    .line 166
    const/4 v14, 0x1

    .line 167
    const/4 v13, 0x0

    .line 168
    const/4 v12, 0x0

    .line 169
    if-eqz v9, :cond_9

    .line 170
    .line 171
    const v0, 0xfc6aa1

    .line 172
    .line 173
    .line 174
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 175
    .line 176
    .line 177
    invoke-static {v12, v11, v13, v14}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 181
    .line 182
    .line 183
    goto :goto_7

    .line 184
    :cond_9
    instance-of v9, v1, Lcom/apple/android/music/newtab/f$a;

    .line 185
    .line 186
    if-eqz v9, :cond_a

    .line 187
    .line 188
    const v5, 0xfdbe8a

    .line 189
    .line 190
    .line 191
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 192
    .line 193
    .line 194
    move-object v5, v1

    .line 195
    check-cast v5, Lcom/apple/android/music/newtab/f$a;

    .line 196
    .line 197
    shr-int/lit8 v0, v0, 0xc

    .line 198
    .line 199
    and-int/lit8 v0, v0, 0x70

    .line 200
    .line 201
    iget-object v5, v5, Lcom/apple/android/music/newtab/f$a;->a:Ljava/util/List;

    .line 202
    .line 203
    invoke-static {v5, v10, v11, v0, v13}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 207
    .line 208
    .line 209
    goto :goto_7

    .line 210
    :cond_a
    instance-of v9, v1, Lcom/apple/android/music/newtab/f$c;

    .line 211
    .line 212
    if-eqz v9, :cond_17

    .line 213
    .line 214
    const v9, 0x102f74b

    .line 215
    .line 216
    .line 217
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 218
    .line 219
    .line 220
    invoke-static {v11}, LRb/I;->a(Lz0/n;)Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 225
    .line 226
    sget-object v14, LO0/c$a;->a:LO0/e;

    .line 227
    .line 228
    invoke-static {v14, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 229
    .line 230
    .line 231
    move-result-object v14

    .line 232
    iget-wide v6, v11, Lz0/q;->T:J

    .line 233
    .line 234
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    invoke-static {v9, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 243
    .line 244
    .line 245
    move-result-object v15

    .line 246
    sget-object v22, Lo1/g;->I:Lo1/g$a;

    .line 247
    .line 248
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 252
    .line 253
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 254
    .line 255
    .line 256
    iget-boolean v12, v11, Lz0/q;->S:Z

    .line 257
    .line 258
    if-eqz v12, :cond_b

    .line 259
    .line 260
    invoke-virtual {v11, v5}, Lz0/q;->H(Loi/a;)V

    .line 261
    .line 262
    .line 263
    goto :goto_9

    .line 264
    :cond_b
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 265
    .line 266
    .line 267
    :goto_9
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 268
    .line 269
    invoke-static {v14, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 270
    .line 271
    .line 272
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 273
    .line 274
    invoke-static {v7, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 275
    .line 276
    .line 277
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 282
    .line 283
    invoke-static {v11, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 284
    .line 285
    .line 286
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 287
    .line 288
    invoke-static {v11, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 289
    .line 290
    .line 291
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 292
    .line 293
    invoke-static {v15, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 294
    .line 295
    .line 296
    const/4 v5, 0x3

    .line 297
    invoke-static {v13, v11, v5}, LU/O;->a(ILz0/n;I)LU/L;

    .line 298
    .line 299
    .line 300
    move-result-object v12

    .line 301
    invoke-static {v11}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 302
    .line 303
    .line 304
    move-result-object v5

    .line 305
    sget-object v6, LRb/n;->h:Lz0/E1;

    .line 306
    .line 307
    invoke-virtual {v11, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v6

    .line 311
    move-object v7, v6

    .line 312
    check-cast v7, LZb/g;

    .line 313
    .line 314
    sget-object v6, LRb/n;->m:Lz0/E1;

    .line 315
    .line 316
    invoke-virtual {v11, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v6

    .line 320
    check-cast v6, LQj/g;

    .line 321
    .line 322
    sget-object v14, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 323
    .line 324
    const v15, 0x57fc277d

    .line 325
    .line 326
    .line 327
    invoke-virtual {v11, v15}, Lz0/q;->P(I)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v11, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    move-result v15

    .line 334
    invoke-virtual {v11, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v23

    .line 338
    or-int v15, v15, v23

    .line 339
    .line 340
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v13

    .line 344
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 345
    .line 346
    if-nez v15, :cond_c

    .line 347
    .line 348
    if-ne v13, v1, :cond_d

    .line 349
    .line 350
    :cond_c
    new-instance v13, Lcom/apple/android/music/newtab/e$a;

    .line 351
    .line 352
    const/4 v15, 0x0

    .line 353
    invoke-direct {v13, v6, v12, v15}, Lcom/apple/android/music/newtab/e$a;-><init>(LQj/g;LU/L;Lkotlin/coroutines/Continuation;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    :cond_d
    check-cast v13, Loi/p;

    .line 360
    .line 361
    const/4 v6, 0x0

    .line 362
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 363
    .line 364
    .line 365
    invoke-static {v14, v13, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 366
    .line 367
    .line 368
    const/4 v13, 0x6

    .line 369
    const/4 v14, 0x0

    .line 370
    invoke-static {v9, v5, v14, v13}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 371
    .line 372
    .line 373
    move-result-object v13

    .line 374
    sget-object v9, LSb/v;->a:LSb/v;

    .line 375
    .line 376
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 377
    .line 378
    .line 379
    const/16 v9, 0x186

    .line 380
    .line 381
    const/4 v15, 0x2

    .line 382
    invoke-static {v6, v14, v11, v9, v15}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 383
    .line 384
    .line 385
    move-result-object v14

    .line 386
    const v6, 0x57fc6a21

    .line 387
    .line 388
    .line 389
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 390
    .line 391
    .line 392
    and-int/lit8 v6, v0, 0xe

    .line 393
    .line 394
    const/4 v9, 0x4

    .line 395
    if-eq v6, v9, :cond_e

    .line 396
    .line 397
    const/4 v6, 0x0

    .line 398
    goto :goto_a

    .line 399
    :cond_e
    const/4 v6, 0x1

    .line 400
    :goto_a
    const v9, 0xe000

    .line 401
    .line 402
    .line 403
    and-int/2addr v9, v0

    .line 404
    const/16 v15, 0x4000

    .line 405
    .line 406
    if-ne v9, v15, :cond_f

    .line 407
    .line 408
    const/4 v9, 0x1

    .line 409
    goto :goto_b

    .line 410
    :cond_f
    const/4 v9, 0x0

    .line 411
    :goto_b
    or-int/2addr v6, v9

    .line 412
    invoke-virtual {v11, v2}, Lz0/q;->c(Z)Z

    .line 413
    .line 414
    .line 415
    move-result v9

    .line 416
    or-int/2addr v6, v9

    .line 417
    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v9

    .line 421
    or-int/2addr v6, v9

    .line 422
    and-int/lit8 v9, v0, 0x70

    .line 423
    .line 424
    const/16 v15, 0x20

    .line 425
    .line 426
    if-ne v9, v15, :cond_10

    .line 427
    .line 428
    const/4 v9, 0x1

    .line 429
    goto :goto_c

    .line 430
    :cond_10
    const/4 v9, 0x0

    .line 431
    :goto_c
    or-int/2addr v6, v9

    .line 432
    and-int/lit16 v9, v0, 0x380

    .line 433
    .line 434
    const/16 v15, 0x100

    .line 435
    .line 436
    if-ne v9, v15, :cond_11

    .line 437
    .line 438
    const/4 v9, 0x1

    .line 439
    goto :goto_d

    .line 440
    :cond_11
    const/4 v9, 0x0

    .line 441
    :goto_d
    or-int/2addr v6, v9

    .line 442
    and-int/lit16 v9, v0, 0x1c00

    .line 443
    .line 444
    const/16 v15, 0x800

    .line 445
    .line 446
    if-ne v9, v15, :cond_12

    .line 447
    .line 448
    const/4 v9, 0x1

    .line 449
    goto :goto_e

    .line 450
    :cond_12
    const/4 v9, 0x0

    .line 451
    :goto_e
    or-int/2addr v6, v9

    .line 452
    const/high16 v9, 0x380000

    .line 453
    .line 454
    and-int/2addr v0, v9

    .line 455
    const/high16 v9, 0x100000

    .line 456
    .line 457
    if-eq v0, v9, :cond_13

    .line 458
    .line 459
    const/4 v0, 0x0

    .line 460
    goto :goto_f

    .line 461
    :cond_13
    const/4 v0, 0x1

    .line 462
    :goto_f
    or-int/2addr v0, v6

    .line 463
    invoke-virtual {v11, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    move-result v6

    .line 467
    or-int/2addr v0, v6

    .line 468
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v6

    .line 472
    if-nez v0, :cond_15

    .line 473
    .line 474
    if-ne v6, v1, :cond_14

    .line 475
    .line 476
    goto :goto_10

    .line 477
    :cond_14
    move-object v9, v5

    .line 478
    goto :goto_11

    .line 479
    :cond_15
    :goto_10
    new-instance v0, LO9/g;

    .line 480
    .line 481
    move-object/from16 v1, p0

    .line 482
    .line 483
    move-object/from16 v6, p6

    .line 484
    .line 485
    move-object v9, v5

    .line 486
    move-object v5, v4

    .line 487
    move-object v4, v3

    .line 488
    move-object/from16 v3, p1

    .line 489
    .line 490
    invoke-direct/range {v0 .. v9}, LO9/g;-><init>(Lcom/apple/android/music/newtab/f;ZLoi/p;Loi/q;Loi/q;LZb/g;LZb/g;Loi/a;Lmh/w;)V

    .line 491
    .line 492
    .line 493
    invoke-virtual {v11, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 494
    .line 495
    .line 496
    move-object v6, v0

    .line 497
    :goto_11
    check-cast v6, Loi/l;

    .line 498
    .line 499
    const/4 v0, 0x0

    .line 500
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 501
    .line 502
    .line 503
    const/16 v17, 0x0

    .line 504
    .line 505
    const/16 v18, 0x0

    .line 506
    .line 507
    move-object/from16 v20, v11

    .line 508
    .line 509
    move-object v11, v13

    .line 510
    move-object v13, v14

    .line 511
    const/4 v14, 0x0

    .line 512
    const/4 v15, 0x0

    .line 513
    const/16 v16, 0x0

    .line 514
    .line 515
    const/16 v21, 0x0

    .line 516
    .line 517
    const/16 v22, 0x1f8

    .line 518
    .line 519
    move-object/from16 v19, v6

    .line 520
    .line 521
    move v6, v0

    .line 522
    const/4 v0, 0x1

    .line 523
    invoke-static/range {v11 .. v22}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 524
    .line 525
    .line 526
    move-object/from16 v1, v20

    .line 527
    .line 528
    sget-object v3, LRb/n;->b:Lz0/E1;

    .line 529
    .line 530
    invoke-virtual {v3, v9}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 531
    .line 532
    .line 533
    move-result-object v3

    .line 534
    new-instance v4, Lcom/apple/android/music/newtab/e$d;

    .line 535
    .line 536
    invoke-direct {v4, v12, v2}, Lcom/apple/android/music/newtab/e$d;-><init>(LU/L;Z)V

    .line 537
    .line 538
    .line 539
    const v2, -0x6bbac5e9

    .line 540
    .line 541
    .line 542
    invoke-static {v2, v0, v4, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 543
    .line 544
    .line 545
    move-result-object v2

    .line 546
    const/16 v4, 0x38

    .line 547
    .line 548
    invoke-static {v3, v2, v1, v4}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 549
    .line 550
    .line 551
    invoke-virtual {v1, v0}, Lz0/q;->Y(Z)V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v1, v6}, Lz0/q;->Y(Z)V

    .line 555
    .line 556
    .line 557
    :goto_12
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    .line 558
    .line 559
    .line 560
    move-result-object v9

    .line 561
    if-eqz v9, :cond_16

    .line 562
    .line 563
    new-instance v0, LO9/h;

    .line 564
    .line 565
    move-object/from16 v1, p0

    .line 566
    .line 567
    move-object/from16 v2, p1

    .line 568
    .line 569
    move-object/from16 v3, p2

    .line 570
    .line 571
    move-object/from16 v4, p3

    .line 572
    .line 573
    move-object/from16 v5, p4

    .line 574
    .line 575
    move-object/from16 v7, p6

    .line 576
    .line 577
    move/from16 v8, p8

    .line 578
    .line 579
    move-object v6, v10

    .line 580
    invoke-direct/range {v0 .. v8}, LO9/h;-><init>(Lcom/apple/android/music/newtab/f;Loi/p;Loi/q;Loi/q;Loi/a;Loi/a;LZb/g;I)V

    .line 581
    .line 582
    .line 583
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 584
    .line 585
    :cond_16
    return-void

    .line 586
    :cond_17
    move-object v1, v11

    .line 587
    move v6, v13

    .line 588
    const v0, 0x108c5179

    .line 589
    .line 590
    .line 591
    invoke-static {v0, v1, v6}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 592
    .line 593
    .line 594
    move-result-object v0

    .line 595
    throw v0
.end method
