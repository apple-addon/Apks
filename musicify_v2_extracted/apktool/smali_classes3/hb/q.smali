.class public final Lhb/q;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/songcredits2/viewmodel/a;Loi/a;Loi/p;Loi/p;Loi/a;Loi/a;Lz0/n;I)V
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/songcredits2/viewmodel/a;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Lib/b$c;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Lib/b$c;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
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
    move-object/from16 v5, p4

    .line 10
    .line 11
    move-object/from16 v7, p5

    .line 12
    .line 13
    const-string v0, "uiState"

    .line 14
    .line 15
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "onLyricsClicked"

    .line 19
    .line 20
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "onCreditArtistClicked"

    .line 24
    .line 25
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "onCreditArtistLongClicked"

    .line 29
    .line 30
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v0, "onPlayButtonClicked"

    .line 34
    .line 35
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "onClickOptionOverflow"

    .line 39
    .line 40
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const v0, 0x5483e096

    .line 44
    .line 45
    .line 46
    move-object/from16 v6, p6

    .line 47
    .line 48
    invoke-interface {v6, v0}, Lz0/n;->i(I)Lz0/q;

    .line 49
    .line 50
    .line 51
    move-result-object v13

    .line 52
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    const/4 v6, 0x2

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    const/4 v0, 0x4

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    move v0, v6

    .line 62
    :goto_0
    or-int v0, p7, v0

    .line 63
    .line 64
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    if-eqz v8, :cond_1

    .line 69
    .line 70
    const/16 v8, 0x20

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    const/16 v8, 0x10

    .line 74
    .line 75
    :goto_1
    or-int/2addr v0, v8

    .line 76
    invoke-virtual {v13, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-eqz v8, :cond_2

    .line 81
    .line 82
    const/16 v8, 0x100

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    const/16 v8, 0x80

    .line 86
    .line 87
    :goto_2
    or-int/2addr v0, v8

    .line 88
    invoke-virtual {v13, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    if-eqz v8, :cond_3

    .line 93
    .line 94
    const/16 v8, 0x800

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_3
    const/16 v8, 0x400

    .line 98
    .line 99
    :goto_3
    or-int/2addr v0, v8

    .line 100
    invoke-virtual {v13, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    if-eqz v8, :cond_4

    .line 105
    .line 106
    const/16 v8, 0x4000

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_4
    const/16 v8, 0x2000

    .line 110
    .line 111
    :goto_4
    or-int/2addr v0, v8

    .line 112
    invoke-virtual {v13, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    if-eqz v8, :cond_5

    .line 117
    .line 118
    const/high16 v8, 0x20000

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_5
    const/high16 v8, 0x10000

    .line 122
    .line 123
    :goto_5
    or-int/2addr v0, v8

    .line 124
    const v8, 0x12493

    .line 125
    .line 126
    .line 127
    and-int/2addr v8, v0

    .line 128
    const v14, 0x12492

    .line 129
    .line 130
    .line 131
    if-ne v8, v14, :cond_7

    .line 132
    .line 133
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    if-nez v8, :cond_6

    .line 138
    .line 139
    goto :goto_6

    .line 140
    :cond_6
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_10

    .line 144
    .line 145
    :cond_7
    :goto_6
    sget-object v8, LRb/n;->i:Lz0/E1;

    .line 146
    .line 147
    invoke-virtual {v13, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    check-cast v8, LN8/q;

    .line 152
    .line 153
    invoke-interface {v8}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 154
    .line 155
    .line 156
    move-result-object v14

    .line 157
    sget-object v9, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    const v10, 0x2de514d1

    .line 160
    .line 161
    .line 162
    invoke-virtual {v13, v10}, Lz0/q;->P(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v13, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v10

    .line 169
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v11

    .line 173
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 174
    .line 175
    const/4 v12, 0x0

    .line 176
    if-nez v10, :cond_8

    .line 177
    .line 178
    if-ne v11, v15, :cond_9

    .line 179
    .line 180
    :cond_8
    new-instance v11, Lhb/q$a;

    .line 181
    .line 182
    invoke-direct {v11, v8, v12}, Lhb/q$a;-><init>(LN8/q;Lkotlin/coroutines/Continuation;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v13, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :cond_9
    check-cast v11, Loi/p;

    .line 189
    .line 190
    const/4 v8, 0x0

    .line 191
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    .line 192
    .line 193
    .line 194
    invoke-static {v9, v11, v13}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 195
    .line 196
    .line 197
    const v9, 0x2de51ed2

    .line 198
    .line 199
    .line 200
    invoke-virtual {v13, v9}, Lz0/q;->P(I)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    if-ne v9, v15, :cond_b

    .line 208
    .line 209
    const-class v9, Lhb/q$f;

    .line 210
    .line 211
    invoke-virtual {v9}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 212
    .line 213
    .line 214
    move-result-object v9

    .line 215
    if-eqz v9, :cond_a

    .line 216
    .line 217
    invoke-virtual {v9}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v9

    .line 221
    goto :goto_7

    .line 222
    :cond_a
    move-object v9, v12

    .line 223
    :goto_7
    invoke-virtual {v13, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    :cond_b
    check-cast v9, Ljava/lang/String;

    .line 227
    .line 228
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    .line 229
    .line 230
    .line 231
    instance-of v9, v1, Lcom/apple/android/music/songcredits2/viewmodel/a$b;

    .line 232
    .line 233
    const/4 v10, 0x1

    .line 234
    if-eqz v9, :cond_c

    .line 235
    .line 236
    const v0, -0x713f52bf

    .line 237
    .line 238
    .line 239
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    .line 240
    .line 241
    .line 242
    invoke-static {v12, v13, v8, v10}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    .line 246
    .line 247
    .line 248
    goto/16 :goto_10

    .line 249
    .line 250
    :cond_c
    instance-of v9, v1, Lcom/apple/android/music/songcredits2/viewmodel/a$a;

    .line 251
    .line 252
    if-eqz v9, :cond_d

    .line 253
    .line 254
    const v0, -0x713df792

    .line 255
    .line 256
    .line 257
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    .line 258
    .line 259
    .line 260
    move-object v0, v1

    .line 261
    check-cast v0, Lcom/apple/android/music/songcredits2/viewmodel/a$a;

    .line 262
    .line 263
    iget-object v0, v0, Lcom/apple/android/music/songcredits2/viewmodel/a$a;->a:Ljava/util/List;

    .line 264
    .line 265
    invoke-static {v0, v12, v13, v8, v6}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    .line 269
    .line 270
    .line 271
    goto/16 :goto_10

    .line 272
    .line 273
    :cond_d
    instance-of v6, v1, Lcom/apple/android/music/songcredits2/viewmodel/a$c;

    .line 274
    .line 275
    if-eqz v6, :cond_17

    .line 276
    .line 277
    const v6, -0x713a489d

    .line 278
    .line 279
    .line 280
    invoke-virtual {v13, v6}, Lz0/q;->P(I)V

    .line 281
    .line 282
    .line 283
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 284
    .line 285
    sget-object v9, LO0/c$a;->a:LO0/e;

    .line 286
    .line 287
    invoke-static {v9, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 288
    .line 289
    .line 290
    move-result-object v9

    .line 291
    iget-wide v11, v13, Lz0/q;->T:J

    .line 292
    .line 293
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 294
    .line 295
    .line 296
    move-result v11

    .line 297
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 298
    .line 299
    .line 300
    move-result-object v12

    .line 301
    invoke-static {v6, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 302
    .line 303
    .line 304
    move-result-object v10

    .line 305
    sget-object v20, Lo1/g;->I:Lo1/g$a;

    .line 306
    .line 307
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 308
    .line 309
    .line 310
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 311
    .line 312
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 313
    .line 314
    .line 315
    iget-boolean v1, v13, Lz0/q;->S:Z

    .line 316
    .line 317
    if-eqz v1, :cond_e

    .line 318
    .line 319
    invoke-virtual {v13, v8}, Lz0/q;->H(Loi/a;)V

    .line 320
    .line 321
    .line 322
    goto :goto_8

    .line 323
    :cond_e
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 324
    .line 325
    .line 326
    :goto_8
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 327
    .line 328
    invoke-static {v9, v1, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 329
    .line 330
    .line 331
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 332
    .line 333
    invoke-static {v12, v1, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 334
    .line 335
    .line 336
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 341
    .line 342
    invoke-static {v13, v1, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 343
    .line 344
    .line 345
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 346
    .line 347
    invoke-static {v13, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 348
    .line 349
    .line 350
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 351
    .line 352
    invoke-static {v10, v1, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 353
    .line 354
    .line 355
    const/4 v1, 0x3

    .line 356
    const/4 v8, 0x0

    .line 357
    invoke-static {v8, v13, v1}, LU/O;->a(ILz0/n;I)LU/L;

    .line 358
    .line 359
    .line 360
    move-result-object v21

    .line 361
    invoke-static {v13}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 362
    .line 363
    .line 364
    move-result-object v8

    .line 365
    const/4 v9, 0x6

    .line 366
    const/4 v10, 0x0

    .line 367
    invoke-static {v6, v8, v10, v9}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    const v9, 0x7f060094

    .line 372
    .line 373
    .line 374
    invoke-static {v13, v9}, Lu1/a;->a(Lz0/n;I)J

    .line 375
    .line 376
    .line 377
    move-result-wide v11

    .line 378
    sget-object v9, LV0/a0;->a:LV0/a0$a;

    .line 379
    .line 380
    invoke-static {v6, v11, v12, v9}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 381
    .line 382
    .line 383
    move-result-object v6

    .line 384
    const-string v9, "song_credits_lazy_column"

    .line 385
    .line 386
    invoke-static {v6, v9, v13}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 387
    .line 388
    .line 389
    move-result-object v22

    .line 390
    sget-object v6, LSb/v;->a:LSb/v;

    .line 391
    .line 392
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 393
    .line 394
    .line 395
    const/16 v6, 0x180

    .line 396
    .line 397
    const/4 v9, 0x0

    .line 398
    invoke-static {v9, v10, v13, v6, v1}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 399
    .line 400
    .line 401
    move-result-object v1

    .line 402
    sget-object v6, LRb/n;->c:Lz0/E1;

    .line 403
    .line 404
    invoke-virtual {v13, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v10

    .line 408
    check-cast v10, Lbc/l;

    .line 409
    .line 410
    iget v10, v10, Lbc/l;->b:F

    .line 411
    .line 412
    invoke-virtual {v13, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v6

    .line 416
    check-cast v6, Lbc/l;

    .line 417
    .line 418
    iget v11, v6, Lbc/l;->b:F

    .line 419
    .line 420
    move/from16 v20, v9

    .line 421
    .line 422
    move v9, v10

    .line 423
    const/4 v10, 0x0

    .line 424
    const/4 v12, 0x0

    .line 425
    move-object v6, v14

    .line 426
    const/16 v14, 0xa

    .line 427
    .line 428
    move-object/from16 v23, v6

    .line 429
    .line 430
    move-object/from16 v24, v8

    .line 431
    .line 432
    const/16 v6, 0x4000

    .line 433
    .line 434
    move-object v8, v1

    .line 435
    const/16 v1, 0x20

    .line 436
    .line 437
    invoke-static/range {v8 .. v14}, Lcom/apple/android/music/utils/ExtensionsKt;->e(LS/R0;FFFFLz0/n;I)LS/T0;

    .line 438
    .line 439
    .line 440
    move-result-object v10

    .line 441
    const v8, -0x22714c16

    .line 442
    .line 443
    .line 444
    invoke-virtual {v13, v8}, Lz0/q;->P(I)V

    .line 445
    .line 446
    .line 447
    and-int/lit8 v8, v0, 0xe

    .line 448
    .line 449
    const/4 v9, 0x4

    .line 450
    if-eq v8, v9, :cond_f

    .line 451
    .line 452
    move/from16 v8, v20

    .line 453
    .line 454
    goto :goto_9

    .line 455
    :cond_f
    const/4 v8, 0x1

    .line 456
    :goto_9
    const v9, 0xe000

    .line 457
    .line 458
    .line 459
    and-int/2addr v9, v0

    .line 460
    if-ne v9, v6, :cond_10

    .line 461
    .line 462
    const/4 v6, 0x1

    .line 463
    goto :goto_a

    .line 464
    :cond_10
    move/from16 v6, v20

    .line 465
    .line 466
    :goto_a
    or-int/2addr v6, v8

    .line 467
    and-int/lit8 v8, v0, 0x70

    .line 468
    .line 469
    if-ne v8, v1, :cond_11

    .line 470
    .line 471
    const/4 v8, 0x1

    .line 472
    goto :goto_b

    .line 473
    :cond_11
    move/from16 v8, v20

    .line 474
    .line 475
    :goto_b
    or-int v1, v6, v8

    .line 476
    .line 477
    and-int/lit16 v6, v0, 0x380

    .line 478
    .line 479
    const/16 v8, 0x100

    .line 480
    .line 481
    if-ne v6, v8, :cond_12

    .line 482
    .line 483
    const/4 v8, 0x1

    .line 484
    goto :goto_c

    .line 485
    :cond_12
    move/from16 v8, v20

    .line 486
    .line 487
    :goto_c
    or-int/2addr v1, v8

    .line 488
    and-int/lit16 v0, v0, 0x1c00

    .line 489
    .line 490
    const/16 v6, 0x800

    .line 491
    .line 492
    if-ne v0, v6, :cond_13

    .line 493
    .line 494
    const/4 v8, 0x1

    .line 495
    goto :goto_d

    .line 496
    :cond_13
    move/from16 v8, v20

    .line 497
    .line 498
    :goto_d
    or-int v0, v1, v8

    .line 499
    .line 500
    move-object/from16 v6, v23

    .line 501
    .line 502
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 503
    .line 504
    .line 505
    move-result v1

    .line 506
    or-int/2addr v0, v1

    .line 507
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v1

    .line 511
    if-nez v0, :cond_15

    .line 512
    .line 513
    if-ne v1, v15, :cond_14

    .line 514
    .line 515
    goto :goto_e

    .line 516
    :cond_14
    move/from16 v8, v20

    .line 517
    .line 518
    goto :goto_f

    .line 519
    :cond_15
    :goto_e
    new-instance v0, Lhb/o;

    .line 520
    .line 521
    move-object v1, v3

    .line 522
    move-object v3, v2

    .line 523
    move-object v2, v5

    .line 524
    move-object v5, v4

    .line 525
    move-object v4, v1

    .line 526
    move-object/from16 v1, p0

    .line 527
    .line 528
    move/from16 v8, v20

    .line 529
    .line 530
    invoke-direct/range {v0 .. v6}, Lhb/o;-><init>(Lcom/apple/android/music/songcredits2/viewmodel/a;Loi/a;Loi/a;Loi/p;Loi/p;LN8/d;)V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v13, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 534
    .line 535
    .line 536
    move-object v1, v0

    .line 537
    :goto_f
    move-object/from16 v16, v1

    .line 538
    .line 539
    check-cast v16, Loi/l;

    .line 540
    .line 541
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    .line 542
    .line 543
    .line 544
    const/4 v14, 0x0

    .line 545
    const/4 v15, 0x0

    .line 546
    const/4 v11, 0x0

    .line 547
    const/4 v12, 0x0

    .line 548
    move-object/from16 v17, v13

    .line 549
    .line 550
    const/4 v13, 0x0

    .line 551
    const/16 v18, 0x0

    .line 552
    .line 553
    const/16 v19, 0x1f8

    .line 554
    .line 555
    move v0, v8

    .line 556
    move-object/from16 v9, v21

    .line 557
    .line 558
    move-object/from16 v8, v22

    .line 559
    .line 560
    invoke-static/range {v8 .. v19}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 561
    .line 562
    .line 563
    move-object/from16 v13, v17

    .line 564
    .line 565
    sget-object v1, LRb/n;->b:Lz0/E1;

    .line 566
    .line 567
    move-object/from16 v2, v24

    .line 568
    .line 569
    invoke-virtual {v1, v2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 570
    .line 571
    .line 572
    move-result-object v1

    .line 573
    new-instance v2, Lhb/q$e;

    .line 574
    .line 575
    invoke-direct {v2, v7}, Lhb/q$e;-><init>(Loi/a;)V

    .line 576
    .line 577
    .line 578
    const v3, -0x222764b0

    .line 579
    .line 580
    .line 581
    const/4 v4, 0x1

    .line 582
    invoke-static {v3, v4, v2, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 583
    .line 584
    .line 585
    move-result-object v2

    .line 586
    const/16 v3, 0x38

    .line 587
    .line 588
    invoke-static {v1, v2, v13, v3}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 589
    .line 590
    .line 591
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 595
    .line 596
    .line 597
    :goto_10
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 598
    .line 599
    .line 600
    move-result-object v8

    .line 601
    if-eqz v8, :cond_16

    .line 602
    .line 603
    new-instance v0, Lhb/p;

    .line 604
    .line 605
    move-object/from16 v1, p0

    .line 606
    .line 607
    move-object/from16 v2, p1

    .line 608
    .line 609
    move-object/from16 v3, p2

    .line 610
    .line 611
    move-object/from16 v4, p3

    .line 612
    .line 613
    move-object/from16 v5, p4

    .line 614
    .line 615
    move-object v6, v7

    .line 616
    move/from16 v7, p7

    .line 617
    .line 618
    invoke-direct/range {v0 .. v7}, Lhb/p;-><init>(Lcom/apple/android/music/songcredits2/viewmodel/a;Loi/a;Loi/p;Loi/p;Loi/a;Loi/a;I)V

    .line 619
    .line 620
    .line 621
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 622
    .line 623
    :cond_16
    return-void

    .line 624
    :cond_17
    move v0, v8

    .line 625
    const v1, 0x2de535c4

    .line 626
    .line 627
    .line 628
    invoke-static {v1, v13, v0}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 629
    .line 630
    .line 631
    move-result-object v0

    .line 632
    throw v0
.end method
