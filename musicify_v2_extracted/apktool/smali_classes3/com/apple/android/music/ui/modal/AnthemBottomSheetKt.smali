.class public final Lcom/apple/android/music/ui/modal/AnthemBottomSheetKt;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Loi/l;Loi/l;Lq7/j;Loi/l;Lxh/Q;Loi/l;Loi/l;Lz0/n;I)V
    .locals 18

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
    move-object/from16 v9, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move-object/from16 v6, p5

    .line 12
    .line 13
    move-object/from16 v7, p6

    .line 14
    .line 15
    move/from16 v0, p9

    .line 16
    .line 17
    const-string v4, "onQueryUpdate"

    .line 18
    .line 19
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v4, "onAnthemQuery"

    .line 23
    .line 24
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v4, "playlistAudioPreviewState"

    .line 28
    .line 29
    invoke-static {v9, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v4, "onEditFieldFocused"

    .line 33
    .line 34
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v4, "bottomSheetState"

    .line 38
    .line 39
    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v4, "onSpeedChanged"

    .line 43
    .line 44
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const v4, 0x41d2ef06

    .line 48
    .line 49
    .line 50
    move-object/from16 v8, p8

    .line 51
    .line 52
    invoke-interface {v8, v4}, Lz0/n;->i(I)Lz0/q;

    .line 53
    .line 54
    .line 55
    move-result-object v10

    .line 56
    and-int/lit8 v4, v0, 0x6

    .line 57
    .line 58
    if-nez v4, :cond_1

    .line 59
    .line 60
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_0

    .line 65
    .line 66
    const/4 v4, 0x4

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const/4 v4, 0x2

    .line 69
    :goto_0
    or-int/2addr v4, v0

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    move v4, v0

    .line 72
    :goto_1
    and-int/lit8 v8, v0, 0x30

    .line 73
    .line 74
    if-nez v8, :cond_3

    .line 75
    .line 76
    invoke-virtual {v10, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-eqz v8, :cond_2

    .line 81
    .line 82
    const/16 v8, 0x20

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    const/16 v8, 0x10

    .line 86
    .line 87
    :goto_2
    or-int/2addr v4, v8

    .line 88
    :cond_3
    and-int/lit16 v8, v0, 0x180

    .line 89
    .line 90
    if-nez v8, :cond_5

    .line 91
    .line 92
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-eqz v8, :cond_4

    .line 97
    .line 98
    const/16 v8, 0x100

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_4
    const/16 v8, 0x80

    .line 102
    .line 103
    :goto_3
    or-int/2addr v4, v8

    .line 104
    :cond_5
    and-int/lit16 v8, v0, 0xc00

    .line 105
    .line 106
    if-nez v8, :cond_7

    .line 107
    .line 108
    invoke-virtual {v10, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    if-eqz v8, :cond_6

    .line 113
    .line 114
    const/16 v8, 0x800

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_6
    const/16 v8, 0x400

    .line 118
    .line 119
    :goto_4
    or-int/2addr v4, v8

    .line 120
    :cond_7
    and-int/lit16 v8, v0, 0x6000

    .line 121
    .line 122
    if-nez v8, :cond_9

    .line 123
    .line 124
    invoke-virtual {v10, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-eqz v8, :cond_8

    .line 129
    .line 130
    const/16 v8, 0x4000

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_8
    const/16 v8, 0x2000

    .line 134
    .line 135
    :goto_5
    or-int/2addr v4, v8

    .line 136
    :cond_9
    const/high16 v8, 0x30000

    .line 137
    .line 138
    and-int/2addr v8, v0

    .line 139
    if-nez v8, :cond_b

    .line 140
    .line 141
    invoke-virtual {v10, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v8

    .line 145
    if-eqz v8, :cond_a

    .line 146
    .line 147
    const/high16 v8, 0x20000

    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_a
    const/high16 v8, 0x10000

    .line 151
    .line 152
    :goto_6
    or-int/2addr v4, v8

    .line 153
    :cond_b
    const/high16 v8, 0x180000

    .line 154
    .line 155
    and-int/2addr v8, v0

    .line 156
    if-nez v8, :cond_d

    .line 157
    .line 158
    invoke-virtual {v10, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v8

    .line 162
    if-eqz v8, :cond_c

    .line 163
    .line 164
    const/high16 v8, 0x100000

    .line 165
    .line 166
    goto :goto_7

    .line 167
    :cond_c
    const/high16 v8, 0x80000

    .line 168
    .line 169
    :goto_7
    or-int/2addr v4, v8

    .line 170
    :cond_d
    const/high16 v8, 0xc00000

    .line 171
    .line 172
    and-int/2addr v8, v0

    .line 173
    if-nez v8, :cond_f

    .line 174
    .line 175
    move-object/from16 v8, p7

    .line 176
    .line 177
    invoke-virtual {v10, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v11

    .line 181
    if-eqz v11, :cond_e

    .line 182
    .line 183
    const/high16 v11, 0x800000

    .line 184
    .line 185
    goto :goto_8

    .line 186
    :cond_e
    const/high16 v11, 0x400000

    .line 187
    .line 188
    :goto_8
    or-int/2addr v4, v11

    .line 189
    goto :goto_9

    .line 190
    :cond_f
    move-object/from16 v8, p7

    .line 191
    .line 192
    :goto_9
    const v11, 0x492493

    .line 193
    .line 194
    .line 195
    and-int/2addr v11, v4

    .line 196
    const v12, 0x492492

    .line 197
    .line 198
    .line 199
    if-ne v11, v12, :cond_11

    .line 200
    .line 201
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 202
    .line 203
    .line 204
    move-result v11

    .line 205
    if-nez v11, :cond_10

    .line 206
    .line 207
    goto :goto_a

    .line 208
    :cond_10
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 209
    .line 210
    .line 211
    goto/16 :goto_f

    .line 212
    .line 213
    :cond_11
    :goto_a
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 214
    .line 215
    const v12, -0x4d8d09b3

    .line 216
    .line 217
    .line 218
    invoke-virtual {v10, v12}, Lz0/q;->P(I)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v12

    .line 225
    if-ne v12, v11, :cond_12

    .line 226
    .line 227
    new-instance v12, LM0/q;

    .line 228
    .line 229
    invoke-direct {v12}, LM0/q;-><init>()V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v10, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_12
    check-cast v12, LM0/q;

    .line 236
    .line 237
    const/4 v13, 0x0

    .line 238
    invoke-virtual {v10, v13}, Lz0/q;->Y(Z)V

    .line 239
    .line 240
    .line 241
    sget-object v14, Lq3/c;->a:Lz0/O0;

    .line 242
    .line 243
    invoke-virtual {v10, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v14

    .line 247
    check-cast v14, Landroidx/lifecycle/C;

    .line 248
    .line 249
    invoke-static {v10}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 250
    .line 251
    .line 252
    move-result-object v15

    .line 253
    if-eqz v15, :cond_1c

    .line 254
    .line 255
    instance-of v13, v15, Landroidx/lifecycle/q;

    .line 256
    .line 257
    if-eqz v13, :cond_13

    .line 258
    .line 259
    move-object v13, v15

    .line 260
    check-cast v13, Landroidx/lifecycle/q;

    .line 261
    .line 262
    invoke-interface {v13}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 263
    .line 264
    .line 265
    move-result-object v13

    .line 266
    goto :goto_b

    .line 267
    :cond_13
    sget-object v13, Ls3/a$a;->b:Ls3/a$a;

    .line 268
    .line 269
    :goto_b
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 270
    .line 271
    const-class v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 272
    .line 273
    invoke-virtual {v0, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-static {v0, v15, v13, v10}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 282
    .line 283
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getShaderState()LQj/x0;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-static {v2, v10}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getEditState()LQj/x0;

    .line 292
    .line 293
    .line 294
    move-result-object v13

    .line 295
    invoke-static {v13, v10}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 296
    .line 297
    .line 298
    move-result-object v13

    .line 299
    sget-object v15, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 300
    .line 301
    move-object/from16 v16, v2

    .line 302
    .line 303
    const v2, -0x4d8ce08e

    .line 304
    .line 305
    .line 306
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v10, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v2

    .line 313
    invoke-virtual {v10, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v17

    .line 317
    or-int v2, v2, v17

    .line 318
    .line 319
    move/from16 v17, v2

    .line 320
    .line 321
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    if-nez v17, :cond_14

    .line 326
    .line 327
    if-ne v2, v11, :cond_15

    .line 328
    .line 329
    :cond_14
    new-instance v2, Lcom/apple/android/music/ui/modal/e;

    .line 330
    .line 331
    const/4 v3, 0x0

    .line 332
    invoke-direct {v2, v0, v14, v12, v3}, Lcom/apple/android/music/ui/modal/e;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Landroidx/lifecycle/C;LM0/q;Lkotlin/coroutines/Continuation;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v10, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 336
    .line 337
    .line 338
    :cond_15
    check-cast v2, Loi/p;

    .line 339
    .line 340
    const/4 v0, 0x0

    .line 341
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 342
    .line 343
    .line 344
    invoke-static {v15, v2, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 345
    .line 346
    .line 347
    const v0, -0x4d8c9c88

    .line 348
    .line 349
    .line 350
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    if-ne v0, v11, :cond_16

    .line 358
    .line 359
    const-string v0, ""

    .line 360
    .line 361
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    :cond_16
    move-object v3, v0

    .line 369
    check-cast v3, Lz0/t0;

    .line 370
    .line 371
    const/4 v0, 0x0

    .line 372
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 373
    .line 374
    .line 375
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 376
    .line 377
    invoke-static {v2, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    iget-wide v14, v10, Lz0/q;->T:J

    .line 382
    .line 383
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 384
    .line 385
    .line 386
    move-result v0

    .line 387
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 388
    .line 389
    .line 390
    move-result-object v11

    .line 391
    invoke-static {v1, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 392
    .line 393
    .line 394
    move-result-object v14

    .line 395
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 396
    .line 397
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 398
    .line 399
    .line 400
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 401
    .line 402
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 403
    .line 404
    .line 405
    move/from16 v17, v0

    .line 406
    .line 407
    iget-boolean v0, v10, Lz0/q;->S:Z

    .line 408
    .line 409
    if-eqz v0, :cond_17

    .line 410
    .line 411
    invoke-virtual {v10, v15}, Lz0/q;->H(Loi/a;)V

    .line 412
    .line 413
    .line 414
    goto :goto_c

    .line 415
    :cond_17
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 416
    .line 417
    .line 418
    :goto_c
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 419
    .line 420
    invoke-static {v2, v0, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 421
    .line 422
    .line 423
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 424
    .line 425
    invoke-static {v11, v0, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 426
    .line 427
    .line 428
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 433
    .line 434
    invoke-static {v10, v0, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 435
    .line 436
    .line 437
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 438
    .line 439
    invoke-static {v10, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 440
    .line 441
    .line 442
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 443
    .line 444
    invoke-static {v14, v0, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 445
    .line 446
    .line 447
    const v0, -0x3f33ce8a

    .line 448
    .line 449
    .line 450
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 451
    .line 452
    .line 453
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 454
    .line 455
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    check-cast v2, Lbc/l;

    .line 460
    .line 461
    iget-boolean v2, v2, Lbc/l;->x:Z

    .line 462
    .line 463
    if-nez v2, :cond_18

    .line 464
    .line 465
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v2

    .line 469
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 470
    .line 471
    const-string v11, "<this>"

    .line 472
    .line 473
    invoke-static {v2, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 474
    .line 475
    .line 476
    sget-object v11, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 477
    .line 478
    if-eq v2, v11, :cond_19

    .line 479
    .line 480
    sget-object v11, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 481
    .line 482
    if-eq v2, v11, :cond_19

    .line 483
    .line 484
    sget-object v11, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->ERROR:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 485
    .line 486
    if-ne v2, v11, :cond_18

    .line 487
    .line 488
    goto :goto_d

    .line 489
    :cond_18
    const/4 v2, 0x0

    .line 490
    goto :goto_e

    .line 491
    :cond_19
    :goto_d
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v2

    .line 495
    check-cast v2, LTa/n0;

    .line 496
    .line 497
    sget-object v11, LTa/n0$c;->a:LTa/n0$c;

    .line 498
    .line 499
    invoke-static {v2, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 500
    .line 501
    .line 502
    move-result v2

    .line 503
    if-nez v2, :cond_18

    .line 504
    .line 505
    const/4 v2, 0x0

    .line 506
    invoke-static {v10, v2}, Lcom/apple/android/music/ui/modal/AnthemBottomSheetKt;->b(Lz0/n;I)V

    .line 507
    .line 508
    .line 509
    :goto_e
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 510
    .line 511
    .line 512
    shr-int/lit8 v2, v4, 0xc

    .line 513
    .line 514
    and-int/lit8 v2, v2, 0xe

    .line 515
    .line 516
    or-int/lit16 v2, v2, 0x6030

    .line 517
    .line 518
    shl-int/lit8 v11, v4, 0x3

    .line 519
    .line 520
    and-int/lit16 v13, v11, 0x380

    .line 521
    .line 522
    or-int/2addr v2, v13

    .line 523
    and-int/lit16 v13, v11, 0x1c00

    .line 524
    .line 525
    or-int/2addr v2, v13

    .line 526
    const/high16 v13, 0x70000

    .line 527
    .line 528
    shr-int/lit8 v14, v4, 0x3

    .line 529
    .line 530
    and-int/2addr v13, v14

    .line 531
    or-int/2addr v2, v13

    .line 532
    const/high16 v13, 0x380000

    .line 533
    .line 534
    and-int/2addr v13, v11

    .line 535
    or-int/2addr v2, v13

    .line 536
    const/high16 v13, 0x1c00000

    .line 537
    .line 538
    shl-int/lit8 v4, v4, 0xc

    .line 539
    .line 540
    and-int/2addr v4, v13

    .line 541
    or-int/2addr v2, v4

    .line 542
    const/high16 v4, 0xe000000

    .line 543
    .line 544
    and-int/2addr v4, v11

    .line 545
    or-int/2addr v2, v4

    .line 546
    move-object/from16 v4, p1

    .line 547
    .line 548
    move-object v11, v10

    .line 549
    move-object v10, v8

    .line 550
    move-object v8, v6

    .line 551
    move-object v6, v12

    .line 552
    move v12, v2

    .line 553
    move-object v2, v5

    .line 554
    move-object/from16 v5, p2

    .line 555
    .line 556
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/ui/modal/AnthemBottomSheetKt;->c(Loi/l;Lz0/t0;Loi/l;Loi/l;LM0/q;Loi/l;Lxh/Q;Lq7/j;Loi/l;Lz0/n;I)V

    .line 557
    .line 558
    .line 559
    move-object v10, v11

    .line 560
    const v2, -0x3f337683

    .line 561
    .line 562
    .line 563
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v0

    .line 570
    check-cast v0, Lbc/l;

    .line 571
    .line 572
    iget-boolean v0, v0, Lbc/l;->x:Z

    .line 573
    .line 574
    const/4 v2, 0x1

    .line 575
    if-nez v0, :cond_1a

    .line 576
    .line 577
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 578
    .line 579
    sget v3, Lcom/apple/android/music/ui/modal/L;->l:F

    .line 580
    .line 581
    neg-float v4, v3

    .line 582
    const/4 v5, 0x0

    .line 583
    invoke-static {v0, v5, v4, v2}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 584
    .line 585
    .line 586
    move-result-object v0

    .line 587
    invoke-static {v0, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 588
    .line 589
    .line 590
    move-result-object v9

    .line 591
    const/4 v6, 0x2

    .line 592
    const-wide/16 v7, 0x0

    .line 593
    .line 594
    const/4 v5, 0x6

    .line 595
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/ui/modal/p0;->b(IIJLO0/i;Lz0/n;)V

    .line 596
    .line 597
    .line 598
    :cond_1a
    const/4 v0, 0x0

    .line 599
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 600
    .line 601
    .line 602
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 603
    .line 604
    .line 605
    :goto_f
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 606
    .line 607
    .line 608
    move-result-object v10

    .line 609
    if-eqz v10, :cond_1b

    .line 610
    .line 611
    new-instance v0, Lcom/apple/android/music/ui/modal/b;

    .line 612
    .line 613
    move-object/from16 v2, p1

    .line 614
    .line 615
    move-object/from16 v3, p2

    .line 616
    .line 617
    move-object/from16 v4, p3

    .line 618
    .line 619
    move-object/from16 v5, p4

    .line 620
    .line 621
    move-object/from16 v6, p5

    .line 622
    .line 623
    move-object/from16 v7, p6

    .line 624
    .line 625
    move-object/from16 v8, p7

    .line 626
    .line 627
    move/from16 v9, p9

    .line 628
    .line 629
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/ui/modal/b;-><init>(LO0/i;Loi/l;Loi/l;Lq7/j;Loi/l;Lxh/Q;Loi/l;Loi/l;I)V

    .line 630
    .line 631
    .line 632
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 633
    .line 634
    :cond_1b
    return-void

    .line 635
    :cond_1c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 636
    .line 637
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 638
    .line 639
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    throw v0
.end method

.method public static final b(Lz0/n;I)V
    .locals 9

    .line 1
    const v0, 0x191255aa

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_2

    .line 21
    .line 22
    :cond_1
    :goto_0
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 23
    .line 24
    const v0, -0x305a7666

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 35
    .line 36
    if-ne v0, v7, :cond_2

    .line 37
    .line 38
    new-instance v0, LAa/g;

    .line 39
    .line 40
    const/4 v1, 0x4

    .line 41
    invoke-direct {v0, v1}, LAa/g;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    check-cast v0, Loi/l;

    .line 48
    .line 49
    const/4 v8, 0x0

    .line 50
    invoke-virtual {v4, v8}, Lz0/q;->Y(Z)V

    .line 51
    .line 52
    .line 53
    invoke-static {p0, v0}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 58
    .line 59
    invoke-static {v0, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-wide v1, v4, Lz0/q;->T:J

    .line 64
    .line 65
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {p0, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 83
    .line 84
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 85
    .line 86
    .line 87
    iget-boolean v5, v4, Lz0/q;->S:Z

    .line 88
    .line 89
    if-eqz v5, :cond_3

    .line 90
    .line 91
    invoke-virtual {v4, v3}, Lz0/q;->H(Loi/a;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 96
    .line 97
    .line 98
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 99
    .line 100
    invoke-static {v0, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 101
    .line 102
    .line 103
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 104
    .line 105
    invoke-static {v2, v0, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 106
    .line 107
    .line 108
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 113
    .line 114
    invoke-static {v4, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 115
    .line 116
    .line 117
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 118
    .line 119
    invoke-static {v4, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 120
    .line 121
    .line 122
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 123
    .line 124
    invoke-static {p0, v0, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    sget-object p0, LUa/X;->a:Lz0/T;

    .line 128
    .line 129
    invoke-virtual {v4, p0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, LUa/c;

    .line 134
    .line 135
    iget-object v1, v0, LUa/c;->b:Loi/a;

    .line 136
    .line 137
    invoke-virtual {v4, p0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    check-cast p0, LUa/c;

    .line 142
    .line 143
    iget-object v2, p0, LUa/c;->c:Loi/a;

    .line 144
    .line 145
    const/4 v6, 0x0

    .line 146
    const/4 v3, 0x0

    .line 147
    const/16 v5, 0x180

    .line 148
    .line 149
    invoke-static/range {v1 .. v6}, LUa/X;->c(Loi/a;Loi/a;ZLz0/n;II)V

    .line 150
    .line 151
    .line 152
    const p0, 0x44d522ce

    .line 153
    .line 154
    .line 155
    invoke-virtual {v4, p0}, Lz0/q;->P(I)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    if-ne p0, v7, :cond_4

    .line 163
    .line 164
    new-instance p0, LSa/g;

    .line 165
    .line 166
    const/4 v0, 0x4

    .line 167
    invoke-direct {p0, v0}, LSa/g;-><init>(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v4, p0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    :cond_4
    check-cast p0, Loi/a;

    .line 174
    .line 175
    invoke-virtual {v4, v8}, Lz0/q;->Y(Z)V

    .line 176
    .line 177
    .line 178
    new-instance v0, LTa/h$b;

    .line 179
    .line 180
    sget-wide v1, LV0/y;->b:J

    .line 181
    .line 182
    invoke-direct {v0, v1, v2}, LTa/h$b;-><init>(J)V

    .line 183
    .line 184
    .line 185
    const/4 v1, 0x6

    .line 186
    const/16 v2, 0x10

    .line 187
    .line 188
    invoke-static {p0, v0, v2, v4, v1}, LTa/a0;->a(Loi/a;LTa/h;ILz0/n;I)V

    .line 189
    .line 190
    .line 191
    const/4 p0, 0x1

    .line 192
    invoke-virtual {v4, p0}, Lz0/q;->Y(Z)V

    .line 193
    .line 194
    .line 195
    :goto_2
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    if-eqz p0, :cond_5

    .line 200
    .line 201
    new-instance v0, Lcom/apple/android/music/ui/modal/d;

    .line 202
    .line 203
    const/4 v1, 0x0

    .line 204
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/ui/modal/d;-><init>(II)V

    .line 205
    .line 206
    .line 207
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 208
    .line 209
    :cond_5
    return-void
.end method

.method public static final c(Loi/l;Lz0/t0;Loi/l;Loi/l;LM0/q;Loi/l;Lxh/Q;Lq7/j;Loi/l;Lz0/n;I)V
    .locals 31

    .line 1
    move-object/from16 v6, p5

    .line 2
    .line 3
    move/from16 v10, p10

    .line 4
    .line 5
    const v0, -0x6084bf8c

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p9

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v14

    .line 14
    and-int/lit8 v0, v10, 0x6

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    move-object/from16 v0, p0

    .line 19
    .line 20
    invoke-virtual {v14, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v2, 0x2

    .line 29
    :goto_0
    or-int/2addr v2, v10

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object/from16 v0, p0

    .line 32
    .line 33
    move v2, v10

    .line 34
    :goto_1
    and-int/lit8 v3, v10, 0x30

    .line 35
    .line 36
    if-nez v3, :cond_3

    .line 37
    .line 38
    move-object/from16 v3, p1

    .line 39
    .line 40
    invoke-virtual {v14, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_2

    .line 45
    .line 46
    const/16 v4, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v4, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v2, v4

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move-object/from16 v3, p1

    .line 54
    .line 55
    :goto_3
    and-int/lit16 v4, v10, 0x180

    .line 56
    .line 57
    if-nez v4, :cond_5

    .line 58
    .line 59
    move-object/from16 v4, p2

    .line 60
    .line 61
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_4

    .line 66
    .line 67
    const/16 v5, 0x100

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_4
    const/16 v5, 0x80

    .line 71
    .line 72
    :goto_4
    or-int/2addr v2, v5

    .line 73
    goto :goto_5

    .line 74
    :cond_5
    move-object/from16 v4, p2

    .line 75
    .line 76
    :goto_5
    and-int/lit16 v5, v10, 0xc00

    .line 77
    .line 78
    if-nez v5, :cond_7

    .line 79
    .line 80
    move-object/from16 v5, p3

    .line 81
    .line 82
    invoke-virtual {v14, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_6

    .line 87
    .line 88
    const/16 v7, 0x800

    .line 89
    .line 90
    goto :goto_6

    .line 91
    :cond_6
    const/16 v7, 0x400

    .line 92
    .line 93
    :goto_6
    or-int/2addr v2, v7

    .line 94
    goto :goto_7

    .line 95
    :cond_7
    move-object/from16 v5, p3

    .line 96
    .line 97
    :goto_7
    and-int/lit16 v7, v10, 0x6000

    .line 98
    .line 99
    if-nez v7, :cond_9

    .line 100
    .line 101
    move-object/from16 v7, p4

    .line 102
    .line 103
    invoke-virtual {v14, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    if-eqz v8, :cond_8

    .line 108
    .line 109
    const/16 v8, 0x4000

    .line 110
    .line 111
    goto :goto_8

    .line 112
    :cond_8
    const/16 v8, 0x2000

    .line 113
    .line 114
    :goto_8
    or-int/2addr v2, v8

    .line 115
    goto :goto_9

    .line 116
    :cond_9
    move-object/from16 v7, p4

    .line 117
    .line 118
    :goto_9
    const/high16 v8, 0x30000

    .line 119
    .line 120
    and-int/2addr v8, v10

    .line 121
    if-nez v8, :cond_b

    .line 122
    .line 123
    invoke-virtual {v14, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    if-eqz v8, :cond_a

    .line 128
    .line 129
    const/high16 v8, 0x20000

    .line 130
    .line 131
    goto :goto_a

    .line 132
    :cond_a
    const/high16 v8, 0x10000

    .line 133
    .line 134
    :goto_a
    or-int/2addr v2, v8

    .line 135
    :cond_b
    const/high16 v8, 0x180000

    .line 136
    .line 137
    and-int/2addr v8, v10

    .line 138
    if-nez v8, :cond_d

    .line 139
    .line 140
    move-object/from16 v8, p6

    .line 141
    .line 142
    invoke-virtual {v14, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v11

    .line 146
    if-eqz v11, :cond_c

    .line 147
    .line 148
    const/high16 v11, 0x100000

    .line 149
    .line 150
    goto :goto_b

    .line 151
    :cond_c
    const/high16 v11, 0x80000

    .line 152
    .line 153
    :goto_b
    or-int/2addr v2, v11

    .line 154
    goto :goto_c

    .line 155
    :cond_d
    move-object/from16 v8, p6

    .line 156
    .line 157
    :goto_c
    const/high16 v11, 0xc00000

    .line 158
    .line 159
    and-int/2addr v11, v10

    .line 160
    if-nez v11, :cond_f

    .line 161
    .line 162
    move-object/from16 v11, p7

    .line 163
    .line 164
    invoke-virtual {v14, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v12

    .line 168
    if-eqz v12, :cond_e

    .line 169
    .line 170
    const/high16 v12, 0x800000

    .line 171
    .line 172
    goto :goto_d

    .line 173
    :cond_e
    const/high16 v12, 0x400000

    .line 174
    .line 175
    :goto_d
    or-int/2addr v2, v12

    .line 176
    goto :goto_e

    .line 177
    :cond_f
    move-object/from16 v11, p7

    .line 178
    .line 179
    :goto_e
    const/high16 v12, 0x6000000

    .line 180
    .line 181
    and-int/2addr v12, v10

    .line 182
    if-nez v12, :cond_11

    .line 183
    .line 184
    move-object/from16 v12, p8

    .line 185
    .line 186
    invoke-virtual {v14, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v13

    .line 190
    if-eqz v13, :cond_10

    .line 191
    .line 192
    const/high16 v13, 0x4000000

    .line 193
    .line 194
    goto :goto_f

    .line 195
    :cond_10
    const/high16 v13, 0x2000000

    .line 196
    .line 197
    :goto_f
    or-int/2addr v2, v13

    .line 198
    goto :goto_10

    .line 199
    :cond_11
    move-object/from16 v12, p8

    .line 200
    .line 201
    :goto_10
    const v13, 0x2492493

    .line 202
    .line 203
    .line 204
    and-int/2addr v13, v2

    .line 205
    const v15, 0x2492492

    .line 206
    .line 207
    .line 208
    if-ne v13, v15, :cond_13

    .line 209
    .line 210
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 211
    .line 212
    .line 213
    move-result v13

    .line 214
    if-nez v13, :cond_12

    .line 215
    .line 216
    goto :goto_11

    .line 217
    :cond_12
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_1b

    .line 221
    .line 222
    :cond_13
    :goto_11
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 223
    .line 224
    sget-object v15, Lp1/o0;->i:Lz0/E1;

    .line 225
    .line 226
    invoke-virtual {v14, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v15

    .line 230
    check-cast v15, LT0/o;

    .line 231
    .line 232
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 233
    .line 234
    invoke-virtual {v14, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    move-object/from16 v24, v1

    .line 239
    .line 240
    check-cast v24, Landroid/content/Context;

    .line 241
    .line 242
    invoke-static {v14}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    if-eqz v1, :cond_29

    .line 247
    .line 248
    instance-of v9, v1, Landroidx/lifecycle/q;

    .line 249
    .line 250
    if-eqz v9, :cond_14

    .line 251
    .line 252
    move-object v9, v1

    .line 253
    check-cast v9, Landroidx/lifecycle/q;

    .line 254
    .line 255
    invoke-interface {v9}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 256
    .line 257
    .line 258
    move-result-object v9

    .line 259
    goto :goto_12

    .line 260
    :cond_14
    sget-object v9, Ls3/a$a;->b:Ls3/a$a;

    .line 261
    .line 262
    :goto_12
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 263
    .line 264
    move/from16 v17, v2

    .line 265
    .line 266
    const-class v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 267
    .line 268
    invoke-virtual {v0, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-static {v0, v1, v9, v14}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 277
    .line 278
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getEditState()LQj/x0;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-static {v1, v14}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getMotionEnabled()LQj/x0;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    invoke-static {v2, v14}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 291
    .line 292
    .line 293
    move-result-object v27

    .line 294
    const v2, -0x63e7b66d

    .line 295
    .line 296
    .line 297
    invoke-virtual {v14, v2}, Lz0/q;->P(I)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    if-ne v2, v13, :cond_15

    .line 305
    .line 306
    new-instance v2, LM0/q;

    .line 307
    .line 308
    invoke-direct {v2}, LM0/q;-><init>()V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v14, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    :cond_15
    check-cast v2, LM0/q;

    .line 315
    .line 316
    const/4 v9, 0x0

    .line 317
    const v3, -0x63e7ae21

    .line 318
    .line 319
    .line 320
    invoke-static {v3, v14, v9}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    if-ne v3, v13, :cond_16

    .line 325
    .line 326
    const-string v3, ""

    .line 327
    .line 328
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    invoke-virtual {v14, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    :cond_16
    move-object/from16 v22, v3

    .line 336
    .line 337
    check-cast v22, Lz0/t0;

    .line 338
    .line 339
    invoke-virtual {v14, v9}, Lz0/q;->Y(Z)V

    .line 340
    .line 341
    .line 342
    invoke-interface/range {v22 .. v22}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    const v9, -0x63e7a542

    .line 347
    .line 348
    .line 349
    invoke-virtual {v14, v9}, Lz0/q;->P(I)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v9

    .line 356
    const/4 v12, 0x0

    .line 357
    if-ne v9, v13, :cond_17

    .line 358
    .line 359
    new-instance v9, Lcom/apple/android/music/ui/modal/f;

    .line 360
    .line 361
    invoke-direct {v9, v2, v12}, Lcom/apple/android/music/ui/modal/f;-><init>(LM0/q;Lkotlin/coroutines/Continuation;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v14, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 365
    .line 366
    .line 367
    :cond_17
    check-cast v9, Loi/p;

    .line 368
    .line 369
    const/4 v12, 0x0

    .line 370
    invoke-virtual {v14, v12}, Lz0/q;->Y(Z)V

    .line 371
    .line 372
    .line 373
    invoke-static {v3, v9, v14}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 374
    .line 375
    .line 376
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v3

    .line 380
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 381
    .line 382
    const v9, -0x63e795d5

    .line 383
    .line 384
    .line 385
    invoke-virtual {v14, v9}, Lz0/q;->P(I)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v9

    .line 392
    const/high16 v12, 0x70000

    .line 393
    .line 394
    and-int v12, v17, v12

    .line 395
    .line 396
    move-object/from16 v17, v15

    .line 397
    .line 398
    const/high16 v15, 0x20000

    .line 399
    .line 400
    if-ne v12, v15, :cond_18

    .line 401
    .line 402
    const/4 v12, 0x1

    .line 403
    goto :goto_13

    .line 404
    :cond_18
    const/4 v12, 0x0

    .line 405
    :goto_13
    or-int/2addr v9, v12

    .line 406
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v12

    .line 410
    if-nez v9, :cond_1a

    .line 411
    .line 412
    if-ne v12, v13, :cond_19

    .line 413
    .line 414
    goto :goto_14

    .line 415
    :cond_19
    const/4 v9, 0x0

    .line 416
    goto :goto_15

    .line 417
    :cond_1a
    :goto_14
    new-instance v12, Lcom/apple/android/music/ui/modal/h;

    .line 418
    .line 419
    const/4 v9, 0x0

    .line 420
    invoke-direct {v12, v2, v6, v1, v9}, Lcom/apple/android/music/ui/modal/h;-><init>(LM0/q;Loi/l;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v14, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 424
    .line 425
    .line 426
    :goto_15
    check-cast v12, Loi/p;

    .line 427
    .line 428
    const/4 v2, 0x0

    .line 429
    invoke-virtual {v14, v2}, Lz0/q;->Y(Z)V

    .line 430
    .line 431
    .line 432
    invoke-static {v3, v12, v14}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 433
    .line 434
    .line 435
    invoke-static {v14}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 436
    .line 437
    .line 438
    move-result-object v2

    .line 439
    const v3, -0x63e74d2a

    .line 440
    .line 441
    .line 442
    invoke-virtual {v14, v3}, Lz0/q;->P(I)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v3

    .line 449
    if-ne v3, v13, :cond_1b

    .line 450
    .line 451
    new-instance v3, LK/k1;

    .line 452
    .line 453
    const/4 v12, 0x6

    .line 454
    invoke-direct {v3, v2, v12}, LK/k1;-><init>(Ljava/lang/Object;I)V

    .line 455
    .line 456
    .line 457
    invoke-static {v3}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 458
    .line 459
    .line 460
    move-result-object v3

    .line 461
    invoke-virtual {v14, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 462
    .line 463
    .line 464
    :cond_1b
    check-cast v3, Lz0/D1;

    .line 465
    .line 466
    const/4 v12, 0x0

    .line 467
    invoke-virtual {v14, v12}, Lz0/q;->Y(Z)V

    .line 468
    .line 469
    .line 470
    sget-object v12, Lp1/o0;->h:Lz0/E1;

    .line 471
    .line 472
    invoke-virtual {v14, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v12

    .line 476
    check-cast v12, LO1/c;

    .line 477
    .line 478
    sget v15, Lcom/apple/android/music/ui/modal/L;->a:F

    .line 479
    .line 480
    invoke-interface {v12, v15}, LO1/c;->A1(F)F

    .line 481
    .line 482
    .line 483
    move-result v12

    .line 484
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v3

    .line 488
    check-cast v3, Ljava/lang/Boolean;

    .line 489
    .line 490
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 491
    .line 492
    .line 493
    move-result v3

    .line 494
    const/4 v15, 0x0

    .line 495
    if-eqz v3, :cond_1c

    .line 496
    .line 497
    move v3, v15

    .line 498
    goto :goto_16

    .line 499
    :cond_1c
    iget-object v3, v2, LK/p1;->a:Lz0/A0;

    .line 500
    .line 501
    invoke-virtual {v3}, Lz0/q1;->p()I

    .line 502
    .line 503
    .line 504
    move-result v3

    .line 505
    int-to-float v3, v3

    .line 506
    add-float/2addr v3, v12

    .line 507
    :goto_16
    const/4 v12, 0x0

    .line 508
    move-object/from16 v16, v13

    .line 509
    .line 510
    const-string v13, "topFadeHeight"

    .line 511
    .line 512
    move/from16 v18, v15

    .line 513
    .line 514
    const/16 v15, 0xc00

    .line 515
    .line 516
    move-object/from16 v20, v16

    .line 517
    .line 518
    const/16 v16, 0x16

    .line 519
    .line 520
    move-object/from16 v29, v2

    .line 521
    .line 522
    move v11, v3

    .line 523
    move-object v2, v9

    .line 524
    move-object/from16 v9, v17

    .line 525
    .line 526
    move-object/from16 v3, v20

    .line 527
    .line 528
    invoke-static/range {v11 .. v16}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 529
    .line 530
    .line 531
    move-result-object v30

    .line 532
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getLoadingText()Lz0/t0;

    .line 533
    .line 534
    .line 535
    move-result-object v11

    .line 536
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    move-result-object v11

    .line 540
    check-cast v11, Ljava/lang/String;

    .line 541
    .line 542
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 543
    .line 544
    .line 545
    move-result-object v12

    .line 546
    check-cast v12, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 547
    .line 548
    const v13, -0x63e711b8

    .line 549
    .line 550
    .line 551
    invoke-virtual {v14, v13}, Lz0/q;->P(I)V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v14, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 555
    .line 556
    .line 557
    move-result v11

    .line 558
    invoke-virtual {v14, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 559
    .line 560
    .line 561
    move-result v12

    .line 562
    or-int/2addr v11, v12

    .line 563
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v12

    .line 567
    if-nez v11, :cond_1d

    .line 568
    .line 569
    if-ne v12, v3, :cond_1e

    .line 570
    .line 571
    :cond_1d
    new-instance v11, LF7/z;

    .line 572
    .line 573
    const/4 v12, 0x3

    .line 574
    invoke-direct {v11, v0, v12, v1}, LF7/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 575
    .line 576
    .line 577
    invoke-static {v11}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 578
    .line 579
    .line 580
    move-result-object v12

    .line 581
    invoke-virtual {v14, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 582
    .line 583
    .line 584
    :cond_1e
    check-cast v12, Lz0/D1;

    .line 585
    .line 586
    const/4 v11, 0x0

    .line 587
    invoke-virtual {v14, v11}, Lz0/q;->Y(Z)V

    .line 588
    .line 589
    .line 590
    new-array v13, v11, [Ljava/lang/Object;

    .line 591
    .line 592
    const v11, -0x63e6e34a

    .line 593
    .line 594
    .line 595
    invoke-virtual {v14, v11}, Lz0/q;->P(I)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v11

    .line 602
    if-ne v11, v3, :cond_1f

    .line 603
    .line 604
    new-instance v11, LSa/e;

    .line 605
    .line 606
    const/4 v15, 0x4

    .line 607
    invoke-direct {v11, v15}, LSa/e;-><init>(I)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v14, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 611
    .line 612
    .line 613
    :cond_1f
    check-cast v11, Loi/a;

    .line 614
    .line 615
    const/4 v15, 0x0

    .line 616
    invoke-virtual {v14, v15}, Lz0/q;->Y(Z)V

    .line 617
    .line 618
    .line 619
    const/16 v15, 0x30

    .line 620
    .line 621
    invoke-static {v13, v11, v14, v15}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object v11

    .line 625
    check-cast v11, Lz0/t0;

    .line 626
    .line 627
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getLoadingText()Lz0/t0;

    .line 628
    .line 629
    .line 630
    move-result-object v13

    .line 631
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object v13

    .line 635
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v15

    .line 639
    check-cast v15, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 640
    .line 641
    const v2, -0x63e6d6f0

    .line 642
    .line 643
    .line 644
    invoke-virtual {v14, v2}, Lz0/q;->P(I)V

    .line 645
    .line 646
    .line 647
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 648
    .line 649
    .line 650
    move-result v2

    .line 651
    invoke-virtual {v14, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 652
    .line 653
    .line 654
    move-result v16

    .line 655
    or-int v2, v2, v16

    .line 656
    .line 657
    invoke-virtual {v14, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 658
    .line 659
    .line 660
    move-result v16

    .line 661
    or-int v2, v2, v16

    .line 662
    .line 663
    move/from16 v16, v2

    .line 664
    .line 665
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    move-result-object v2

    .line 669
    if-nez v16, :cond_20

    .line 670
    .line 671
    if-ne v2, v3, :cond_21

    .line 672
    .line 673
    :cond_20
    new-instance v2, Lcom/apple/android/music/ui/modal/i;

    .line 674
    .line 675
    const/4 v4, 0x0

    .line 676
    invoke-direct {v2, v0, v1, v11, v4}, Lcom/apple/android/music/ui/modal/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 677
    .line 678
    .line 679
    invoke-virtual {v14, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 680
    .line 681
    .line 682
    :cond_21
    check-cast v2, Loi/p;

    .line 683
    .line 684
    const/4 v4, 0x0

    .line 685
    invoke-virtual {v14, v4}, Lz0/q;->Y(Z)V

    .line 686
    .line 687
    .line 688
    invoke-static {v13, v15, v2, v14}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 689
    .line 690
    .line 691
    const v2, -0x63e68edf

    .line 692
    .line 693
    .line 694
    invoke-virtual {v14, v2}, Lz0/q;->P(I)V

    .line 695
    .line 696
    .line 697
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 698
    .line 699
    .line 700
    move-result-object v2

    .line 701
    if-ne v2, v3, :cond_22

    .line 702
    .line 703
    new-instance v2, Lz0/A0;

    .line 704
    .line 705
    invoke-direct {v2, v4}, Lz0/A0;-><init>(I)V

    .line 706
    .line 707
    .line 708
    invoke-virtual {v14, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 709
    .line 710
    .line 711
    :cond_22
    move-object/from16 v21, v2

    .line 712
    .line 713
    check-cast v21, Lz0/r0;

    .line 714
    .line 715
    invoke-virtual {v14, v4}, Lz0/q;->Y(Z)V

    .line 716
    .line 717
    .line 718
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 719
    .line 720
    const/high16 v4, 0x3f800000    # 1.0f

    .line 721
    .line 722
    invoke-static {v2, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 723
    .line 724
    .line 725
    move-result-object v2

    .line 726
    invoke-static {v2, v4}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 727
    .line 728
    .line 729
    move-result-object v2

    .line 730
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 731
    .line 732
    const v13, -0x63e67a0d

    .line 733
    .line 734
    .line 735
    invoke-virtual {v14, v13}, Lz0/q;->P(I)V

    .line 736
    .line 737
    .line 738
    invoke-virtual {v14, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 739
    .line 740
    .line 741
    move-result v13

    .line 742
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v15

    .line 746
    if-nez v13, :cond_23

    .line 747
    .line 748
    if-ne v15, v3, :cond_24

    .line 749
    .line 750
    :cond_23
    new-instance v15, Lcom/apple/android/music/ui/modal/j;

    .line 751
    .line 752
    invoke-direct {v15, v9}, Lcom/apple/android/music/ui/modal/j;-><init>(LT0/o;)V

    .line 753
    .line 754
    .line 755
    invoke-virtual {v14, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 756
    .line 757
    .line 758
    :cond_24
    check-cast v15, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 759
    .line 760
    const/4 v3, 0x0

    .line 761
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 762
    .line 763
    .line 764
    invoke-static {v2, v4, v15}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 765
    .line 766
    .line 767
    move-result-object v2

    .line 768
    sget v4, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 769
    .line 770
    const/4 v9, 0x2

    .line 771
    const/4 v13, 0x0

    .line 772
    invoke-static {v2, v4, v13, v9}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 773
    .line 774
    .line 775
    move-result-object v2

    .line 776
    sget-object v4, LS/e;->c:LS/e$l;

    .line 777
    .line 778
    sget-object v9, LO0/c$a;->m:LO0/e$a;

    .line 779
    .line 780
    invoke-static {v4, v9, v14, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 781
    .line 782
    .line 783
    move-result-object v4

    .line 784
    move-object/from16 v23, v0

    .line 785
    .line 786
    move-object/from16 v28, v1

    .line 787
    .line 788
    iget-wide v0, v14, Lz0/q;->T:J

    .line 789
    .line 790
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 791
    .line 792
    .line 793
    move-result v0

    .line 794
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 795
    .line 796
    .line 797
    move-result-object v1

    .line 798
    invoke-static {v2, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 799
    .line 800
    .line 801
    move-result-object v2

    .line 802
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 803
    .line 804
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 805
    .line 806
    .line 807
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 808
    .line 809
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 810
    .line 811
    .line 812
    iget-boolean v9, v14, Lz0/q;->S:Z

    .line 813
    .line 814
    if-eqz v9, :cond_25

    .line 815
    .line 816
    invoke-virtual {v14, v3}, Lz0/q;->H(Loi/a;)V

    .line 817
    .line 818
    .line 819
    goto :goto_17

    .line 820
    :cond_25
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 821
    .line 822
    .line 823
    :goto_17
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 824
    .line 825
    invoke-static {v4, v3, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 826
    .line 827
    .line 828
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 829
    .line 830
    invoke-static {v1, v3, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 831
    .line 832
    .line 833
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 834
    .line 835
    .line 836
    move-result-object v0

    .line 837
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 838
    .line 839
    invoke-static {v14, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 840
    .line 841
    .line 842
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 843
    .line 844
    invoke-static {v14, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 845
    .line 846
    .line 847
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 848
    .line 849
    invoke-static {v2, v0, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 850
    .line 851
    .line 852
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 853
    .line 854
    .line 855
    move-result-object v0

    .line 856
    check-cast v0, Ljava/lang/Boolean;

    .line 857
    .line 858
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 859
    .line 860
    .line 861
    new-instance v15, Lcom/apple/android/music/ui/modal/l;

    .line 862
    .line 863
    move-object/from16 v16, p0

    .line 864
    .line 865
    move-object/from16 v18, p1

    .line 866
    .line 867
    move-object/from16 v19, p2

    .line 868
    .line 869
    move-object/from16 v17, p8

    .line 870
    .line 871
    move-object/from16 v20, v5

    .line 872
    .line 873
    move-object/from16 v25, v8

    .line 874
    .line 875
    move-object/from16 v26, v11

    .line 876
    .line 877
    invoke-direct/range {v15 .. v28}, Lcom/apple/android/music/ui/modal/l;-><init>(Loi/l;Loi/l;Lz0/t0;Loi/l;Loi/l;Lz0/r0;Lz0/t0;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Landroid/content/Context;Lxh/Q;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 878
    .line 879
    .line 880
    const v1, -0x29754565

    .line 881
    .line 882
    .line 883
    const/4 v2, 0x1

    .line 884
    invoke-static {v1, v2, v15, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 885
    .line 886
    .line 887
    move-result-object v17

    .line 888
    const/4 v15, 0x0

    .line 889
    const/16 v16, 0x0

    .line 890
    .line 891
    const/4 v12, 0x0

    .line 892
    const/4 v13, 0x0

    .line 893
    move-object/from16 v18, v14

    .line 894
    .line 895
    const/4 v14, 0x0

    .line 896
    const/high16 v19, 0x180000

    .line 897
    .line 898
    const/16 v20, 0x3e

    .line 899
    .line 900
    move-object v11, v0

    .line 901
    invoke-static/range {v11 .. v20}, LH/c;->b(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;Lz0/n;II)V

    .line 902
    .line 903
    .line 904
    move-object/from16 v14, v18

    .line 905
    .line 906
    const v0, 0x5c8a30c5

    .line 907
    .line 908
    .line 909
    invoke-virtual {v14, v0}, Lz0/q;->P(I)V

    .line 910
    .line 911
    .line 912
    invoke-virtual/range {p6 .. p6}, Lxh/Q;->b()Ljava/lang/Object;

    .line 913
    .line 914
    .line 915
    move-result-object v0

    .line 916
    sget-object v1, Lcom/apple/android/music/ui/modal/u0;->COLLAPSED:Lcom/apple/android/music/ui/modal/u0;

    .line 917
    .line 918
    if-ne v0, v1, :cond_27

    .line 919
    .line 920
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 921
    .line 922
    invoke-virtual {v14, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 923
    .line 924
    .line 925
    move-result-object v0

    .line 926
    check-cast v0, Lbc/l;

    .line 927
    .line 928
    iget-boolean v0, v0, Lbc/l;->x:Z

    .line 929
    .line 930
    if-eqz v0, :cond_26

    .line 931
    .line 932
    goto :goto_19

    .line 933
    :cond_26
    const/4 v11, 0x0

    .line 934
    :goto_18
    const/4 v12, 0x0

    .line 935
    goto :goto_1a

    .line 936
    :cond_27
    :goto_19
    move v11, v2

    .line 937
    goto :goto_18

    .line 938
    :goto_1a
    invoke-virtual {v14, v12}, Lz0/q;->Y(Z)V

    .line 939
    .line 940
    .line 941
    const/4 v0, 0x3

    .line 942
    const/4 v9, 0x0

    .line 943
    invoke-static {v9, v0}, LH/p0;->e(LI/E;I)LH/N0;

    .line 944
    .line 945
    .line 946
    move-result-object v13

    .line 947
    invoke-static {v9, v0}, LH/p0;->f(LI/E;I)LH/P0;

    .line 948
    .line 949
    .line 950
    move-result-object v0

    .line 951
    new-instance v15, Lcom/apple/android/music/ui/modal/m;

    .line 952
    .line 953
    move-object/from16 v19, p7

    .line 954
    .line 955
    move-object/from16 v20, v7

    .line 956
    .line 957
    move-object/from16 v16, v23

    .line 958
    .line 959
    move-object/from16 v21, v28

    .line 960
    .line 961
    move-object/from16 v17, v29

    .line 962
    .line 963
    move-object/from16 v18, v30

    .line 964
    .line 965
    invoke-direct/range {v15 .. v21}, Lcom/apple/android/music/ui/modal/m;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LK/p1;Lz0/D1;Lq7/j;LM0/q;Lz0/t0;)V

    .line 966
    .line 967
    .line 968
    const v1, -0x5c0cd49a

    .line 969
    .line 970
    .line 971
    invoke-static {v1, v2, v15, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 972
    .line 973
    .line 974
    move-result-object v16

    .line 975
    const/4 v12, 0x0

    .line 976
    const/4 v15, 0x0

    .line 977
    const v18, 0x186c06

    .line 978
    .line 979
    .line 980
    const/16 v19, 0x12

    .line 981
    .line 982
    move-object/from16 v17, v14

    .line 983
    .line 984
    move-object v14, v0

    .line 985
    invoke-static/range {v11 .. v19}, LH/S;->f(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 986
    .line 987
    .line 988
    move-object/from16 v14, v17

    .line 989
    .line 990
    invoke-virtual {v14, v2}, Lz0/q;->Y(Z)V

    .line 991
    .line 992
    .line 993
    :goto_1b
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 994
    .line 995
    .line 996
    move-result-object v11

    .line 997
    if-eqz v11, :cond_28

    .line 998
    .line 999
    new-instance v0, Lcom/apple/android/music/ui/modal/c;

    .line 1000
    .line 1001
    move-object/from16 v1, p0

    .line 1002
    .line 1003
    move-object/from16 v2, p1

    .line 1004
    .line 1005
    move-object/from16 v3, p2

    .line 1006
    .line 1007
    move-object/from16 v4, p3

    .line 1008
    .line 1009
    move-object/from16 v5, p4

    .line 1010
    .line 1011
    move-object/from16 v7, p6

    .line 1012
    .line 1013
    move-object/from16 v8, p7

    .line 1014
    .line 1015
    move-object/from16 v9, p8

    .line 1016
    .line 1017
    invoke-direct/range {v0 .. v10}, Lcom/apple/android/music/ui/modal/c;-><init>(Loi/l;Lz0/t0;Loi/l;Loi/l;LM0/q;Loi/l;Lxh/Q;Lq7/j;Loi/l;I)V

    .line 1018
    .line 1019
    .line 1020
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 1021
    .line 1022
    :cond_28
    return-void

    .line 1023
    :cond_29
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1024
    .line 1025
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 1026
    .line 1027
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1028
    .line 1029
    .line 1030
    throw v0
.end method
