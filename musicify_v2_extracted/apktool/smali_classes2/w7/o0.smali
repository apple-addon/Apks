.class public final Lw7/o0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lq7/j;Ljava/util/List;IZLz0/n;I)V
    .locals 52

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move/from16 v8, p3

    .line 6
    .line 7
    move/from16 v9, p5

    .line 8
    .line 9
    const-string v0, "playlistAudioPreviewState"

    .line 10
    .line 11
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "dataList"

    .line 15
    .line 16
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const v0, -0x25c639ef

    .line 20
    .line 21
    .line 22
    move-object/from16 v2, p4

    .line 23
    .line 24
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v5}, Lz0/q;->b()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {v5, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    const/4 v2, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v2, 0x2

    .line 41
    :goto_0
    or-int/2addr v2, v9

    .line 42
    invoke-virtual {v5, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    const/16 v3, 0x20

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const/16 v3, 0x10

    .line 52
    .line 53
    :goto_1
    or-int/2addr v2, v3

    .line 54
    or-int/lit16 v2, v2, 0x180

    .line 55
    .line 56
    invoke-virtual {v5, v8}, Lz0/q;->c(Z)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_2

    .line 61
    .line 62
    const/16 v3, 0x800

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    const/16 v3, 0x400

    .line 66
    .line 67
    :goto_2
    or-int v14, v2, v3

    .line 68
    .line 69
    and-int/lit16 v2, v14, 0x493

    .line 70
    .line 71
    const/16 v3, 0x492

    .line 72
    .line 73
    if-ne v2, v3, :cond_4

    .line 74
    .line 75
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-nez v2, :cond_3

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_3
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 83
    .line 84
    .line 85
    move/from16 v3, p2

    .line 86
    .line 87
    goto/16 :goto_1e

    .line 88
    .line 89
    :cond_4
    :goto_3
    sget-object v2, LRb/n;->i:Lz0/E1;

    .line 90
    .line 91
    invoke-virtual {v5, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    check-cast v2, LN8/q;

    .line 96
    .line 97
    invoke-interface {v2}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 98
    .line 99
    .line 100
    move-result-object v15

    .line 101
    invoke-static {v5}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    if-eqz v2, :cond_20

    .line 106
    .line 107
    instance-of v3, v2, Landroidx/lifecycle/q;

    .line 108
    .line 109
    if-eqz v3, :cond_5

    .line 110
    .line 111
    move-object v3, v2

    .line 112
    check-cast v3, Landroidx/lifecycle/q;

    .line 113
    .line 114
    invoke-interface {v3}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    goto :goto_4

    .line 119
    :cond_5
    sget-object v3, Ls3/a$a;->b:Ls3/a$a;

    .line 120
    .line 121
    :goto_4
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 122
    .line 123
    const-class v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 124
    .line 125
    invoke-virtual {v4, v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-static {v4, v2, v3, v5}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 134
    .line 135
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 136
    .line 137
    invoke-virtual {v5, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Landroid/content/Context;

    .line 142
    .line 143
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 144
    .line 145
    const/high16 v6, 0x3f800000    # 1.0f

    .line 146
    .line 147
    invoke-static {v4, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v13

    .line 151
    const/4 v11, 0x0

    .line 152
    const/16 v38, 0x6

    .line 153
    .line 154
    const/4 v10, 0x3

    .line 155
    invoke-static {v13, v11, v10}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 156
    .line 157
    .line 158
    move-result-object v16

    .line 159
    sget v20, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 160
    .line 161
    const/16 v18, 0x0

    .line 162
    .line 163
    const/16 v19, 0x0

    .line 164
    .line 165
    const/16 v17, 0x0

    .line 166
    .line 167
    const/16 v21, 0x7

    .line 168
    .line 169
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 170
    .line 171
    .line 172
    move-result-object v13

    .line 173
    const/16 v39, 0x1

    .line 174
    .line 175
    sget-object v12, LS/e;->c:LS/e$l;

    .line 176
    .line 177
    move/from16 v16, v14

    .line 178
    .line 179
    sget-object v14, LO0/c$a;->m:LO0/e$a;

    .line 180
    .line 181
    move-object/from16 p2, v3

    .line 182
    .line 183
    const/4 v3, 0x0

    .line 184
    invoke-static {v12, v14, v5, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 185
    .line 186
    .line 187
    move-result-object v10

    .line 188
    move-object/from16 v17, v12

    .line 189
    .line 190
    iget-wide v11, v5, Lz0/q;->T:J

    .line 191
    .line 192
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 193
    .line 194
    .line 195
    move-result v11

    .line 196
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 197
    .line 198
    .line 199
    move-result-object v12

    .line 200
    invoke-static {v13, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 201
    .line 202
    .line 203
    move-result-object v13

    .line 204
    sget-object v18, Lo1/g;->I:Lo1/g$a;

    .line 205
    .line 206
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 210
    .line 211
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 212
    .line 213
    .line 214
    iget-boolean v6, v5, Lz0/q;->S:Z

    .line 215
    .line 216
    if-eqz v6, :cond_6

    .line 217
    .line 218
    invoke-virtual {v5, v3}, Lz0/q;->H(Loi/a;)V

    .line 219
    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_6
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 223
    .line 224
    .line 225
    :goto_5
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 226
    .line 227
    invoke-static {v10, v6, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 228
    .line 229
    .line 230
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 231
    .line 232
    invoke-static {v12, v10, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 233
    .line 234
    .line 235
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 236
    .line 237
    .line 238
    move-result-object v11

    .line 239
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 240
    .line 241
    invoke-static {v5, v11, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 242
    .line 243
    .line 244
    sget-object v11, Lo1/g$a;->h:Lo1/g$a$a;

    .line 245
    .line 246
    invoke-static {v5, v11}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 247
    .line 248
    .line 249
    move-object/from16 v21, v2

    .line 250
    .line 251
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 252
    .line 253
    invoke-static {v13, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 254
    .line 255
    .line 256
    const v13, 0x2dd8123c

    .line 257
    .line 258
    .line 259
    invoke-virtual {v5, v13}, Lz0/q;->P(I)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 263
    .line 264
    .line 265
    move-result v13

    .line 266
    if-eqz v13, :cond_7

    .line 267
    .line 268
    invoke-virtual {v5, v0}, Lz0/q;->n(I)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    if-eqz v0, :cond_1f

    .line 276
    .line 277
    new-instance v2, Lw7/j0;

    .line 278
    .line 279
    invoke-direct {v2, v1, v7, v8, v9}, Lw7/j0;-><init>(Lq7/j;Ljava/util/List;ZI)V

    .line 280
    .line 281
    .line 282
    iput-object v2, v0, Lz0/S0;->d:Loi/p;

    .line 283
    .line 284
    return-void

    .line 285
    :cond_7
    shr-int/lit8 v0, v16, 0x9

    .line 286
    .line 287
    and-int/lit8 v0, v0, 0xe

    .line 288
    .line 289
    invoke-static {v8, v5, v0}, Lw7/o0;->b(ZLz0/n;I)V

    .line 290
    .line 291
    .line 292
    const/high16 v0, 0x3f800000    # 1.0f

    .line 293
    .line 294
    invoke-static {v4, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 295
    .line 296
    .line 297
    move-result-object v13

    .line 298
    const/4 v0, 0x0

    .line 299
    const/4 v1, 0x3

    .line 300
    invoke-static {v13, v0, v1}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 301
    .line 302
    .line 303
    move-result-object v13

    .line 304
    sget v0, Lcom/apple/android/music/ui/modal/L;->i:F

    .line 305
    .line 306
    invoke-static {v0}, La0/h;->a(F)La0/g;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 311
    .line 312
    invoke-virtual {v5, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    check-cast v1, Lbc/a;

    .line 317
    .line 318
    iget-wide v7, v1, Lbc/a;->l:J

    .line 319
    .line 320
    const v1, 0x3d4ccccd    # 0.05f

    .line 321
    .line 322
    .line 323
    invoke-static {v7, v8, v1}, LV0/y;->b(JF)J

    .line 324
    .line 325
    .line 326
    move-result-wide v7

    .line 327
    invoke-static {v13, v7, v8, v0}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 328
    .line 329
    .line 330
    move-result-object v22

    .line 331
    sget v0, Lcom/apple/android/music/ui/modal/L;->d:F

    .line 332
    .line 333
    sub-float v24, v20, v0

    .line 334
    .line 335
    const/16 v23, 0x0

    .line 336
    .line 337
    const/16 v25, 0x0

    .line 338
    .line 339
    const/16 v27, 0x5

    .line 340
    .line 341
    move/from16 v26, v24

    .line 342
    .line 343
    invoke-static/range {v22 .. v27}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    move-object/from16 v1, v17

    .line 348
    .line 349
    const/4 v7, 0x0

    .line 350
    invoke-static {v1, v14, v5, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    iget-wide v7, v5, Lz0/q;->T:J

    .line 355
    .line 356
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 357
    .line 358
    .line 359
    move-result v7

    .line 360
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 361
    .line 362
    .line 363
    move-result-object v8

    .line 364
    invoke-static {v0, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 369
    .line 370
    .line 371
    iget-boolean v13, v5, Lz0/q;->S:Z

    .line 372
    .line 373
    if-eqz v13, :cond_8

    .line 374
    .line 375
    invoke-virtual {v5, v3}, Lz0/q;->H(Loi/a;)V

    .line 376
    .line 377
    .line 378
    goto :goto_6

    .line 379
    :cond_8
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 380
    .line 381
    .line 382
    :goto_6
    invoke-static {v1, v6, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 383
    .line 384
    .line 385
    invoke-static {v8, v10, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 386
    .line 387
    .line 388
    invoke-static {v7, v5, v12, v5, v11}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 389
    .line 390
    .line 391
    invoke-static {v0, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 392
    .line 393
    .line 394
    const v0, 0xdb0b1d8

    .line 395
    .line 396
    .line 397
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 398
    .line 399
    .line 400
    move-object/from16 v0, p1

    .line 401
    .line 402
    check-cast v0, Ljava/lang/Iterable;

    .line 403
    .line 404
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 405
    .line 406
    .line 407
    move-result-object v7

    .line 408
    const/4 v8, 0x0

    .line 409
    :goto_7
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 410
    .line 411
    .line 412
    move-result v0

    .line 413
    const/4 v1, 0x5

    .line 414
    if-eqz v0, :cond_1e

    .line 415
    .line 416
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    add-int/lit8 v10, v8, 0x1

    .line 421
    .line 422
    if-ltz v8, :cond_1d

    .line 423
    .line 424
    check-cast v0, Lw7/p0;

    .line 425
    .line 426
    const v2, 0xdb0b8d0

    .line 427
    .line 428
    .line 429
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 430
    .line 431
    .line 432
    if-ge v8, v1, :cond_1c

    .line 433
    .line 434
    new-instance v1, Ljava/lang/StringBuilder;

    .line 435
    .line 436
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 437
    .line 438
    .line 439
    iget-object v2, v0, Lw7/p0;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 440
    .line 441
    if-eqz v2, :cond_9

    .line 442
    .line 443
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    if-nez v2, :cond_a

    .line 448
    .line 449
    :cond_9
    const-string v2, ""

    .line 450
    .line 451
    :cond_a
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    iget-object v0, v0, Lw7/p0;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 455
    .line 456
    if-eqz v0, :cond_b

    .line 457
    .line 458
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v2

    .line 462
    if-eqz v2, :cond_b

    .line 463
    .line 464
    const-string v3, ", "

    .line 465
    .line 466
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 473
    .line 474
    :cond_b
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v11

    .line 478
    const/high16 v1, 0x3f800000    # 1.0f

    .line 479
    .line 480
    invoke-static {v4, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 481
    .line 482
    .line 483
    move-result-object v2

    .line 484
    const/4 v3, 0x0

    .line 485
    const/4 v6, 0x3

    .line 486
    invoke-static {v2, v3, v6}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 487
    .line 488
    .line 489
    move-result-object v2

    .line 490
    sget v3, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 491
    .line 492
    sget v6, Lcom/apple/android/music/ui/modal/L;->d:F

    .line 493
    .line 494
    invoke-static {v2, v3, v6}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    const v3, 0x21d3e096

    .line 499
    .line 500
    .line 501
    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v5, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 505
    .line 506
    .line 507
    move-result v3

    .line 508
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v6

    .line 512
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 513
    .line 514
    if-nez v3, :cond_d

    .line 515
    .line 516
    if-ne v6, v12, :cond_c

    .line 517
    .line 518
    goto :goto_8

    .line 519
    :cond_c
    move/from16 v3, v39

    .line 520
    .line 521
    goto :goto_9

    .line 522
    :cond_d
    :goto_8
    new-instance v6, LU5/d;

    .line 523
    .line 524
    move/from16 v3, v39

    .line 525
    .line 526
    invoke-direct {v6, v11, v3}, LU5/d;-><init>(Ljava/lang/String;I)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v5, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 530
    .line 531
    .line 532
    :goto_9
    check-cast v6, Loi/l;

    .line 533
    .line 534
    const/4 v13, 0x0

    .line 535
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 536
    .line 537
    .line 538
    invoke-static {v2, v3, v6}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 539
    .line 540
    .line 541
    move-result-object v2

    .line 542
    sget-object v3, LS/e;->a:LS/e$k;

    .line 543
    .line 544
    sget-object v6, LO0/c$a;->j:LO0/e$b;

    .line 545
    .line 546
    invoke-static {v3, v6, v5, v13}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 547
    .line 548
    .line 549
    move-result-object v3

    .line 550
    move-object/from16 v17, v14

    .line 551
    .line 552
    iget-wide v13, v5, Lz0/q;->T:J

    .line 553
    .line 554
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 555
    .line 556
    .line 557
    move-result v6

    .line 558
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 559
    .line 560
    .line 561
    move-result-object v13

    .line 562
    invoke-static {v2, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 563
    .line 564
    .line 565
    move-result-object v2

    .line 566
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 567
    .line 568
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 569
    .line 570
    .line 571
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 572
    .line 573
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 574
    .line 575
    .line 576
    iget-boolean v1, v5, Lz0/q;->S:Z

    .line 577
    .line 578
    if-eqz v1, :cond_e

    .line 579
    .line 580
    invoke-virtual {v5, v14}, Lz0/q;->H(Loi/a;)V

    .line 581
    .line 582
    .line 583
    goto :goto_a

    .line 584
    :cond_e
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 585
    .line 586
    .line 587
    :goto_a
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 588
    .line 589
    invoke-static {v3, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 590
    .line 591
    .line 592
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 593
    .line 594
    invoke-static {v13, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 595
    .line 596
    .line 597
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 598
    .line 599
    .line 600
    move-result-object v6

    .line 601
    sget-object v13, Lo1/g$a;->g:Lo1/g$a$b;

    .line 602
    .line 603
    invoke-static {v5, v6, v13}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 604
    .line 605
    .line 606
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 607
    .line 608
    invoke-static {v5, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 609
    .line 610
    .line 611
    move-object/from16 v20, v3

    .line 612
    .line 613
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 614
    .line 615
    invoke-static {v2, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 616
    .line 617
    .line 618
    const v2, 0x22cf45ed

    .line 619
    .line 620
    .line 621
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 622
    .line 623
    .line 624
    if-nez v0, :cond_f

    .line 625
    .line 626
    move-object/from16 v44, p2

    .line 627
    .line 628
    move-object/from16 v46, v1

    .line 629
    .line 630
    move-object/from16 v49, v3

    .line 631
    .line 632
    move-object/from16 v45, v4

    .line 633
    .line 634
    move-object/from16 v48, v6

    .line 635
    .line 636
    move-object/from16 v42, v7

    .line 637
    .line 638
    move-object/from16 v47, v20

    .line 639
    .line 640
    move-object/from16 v43, v21

    .line 641
    .line 642
    const/4 v7, 0x0

    .line 643
    move-object v1, v0

    .line 644
    goto :goto_b

    .line 645
    :cond_f
    move-object v2, v1

    .line 646
    move-object v1, v0

    .line 647
    new-instance v0, LS/r1;

    .line 648
    .line 649
    invoke-direct {v0}, LS/r1;-><init>()V

    .line 650
    .line 651
    .line 652
    move-object/from16 v22, v0

    .line 653
    .line 654
    shl-int/lit8 v0, v16, 0x6

    .line 655
    .line 656
    and-int/lit16 v0, v0, 0x380

    .line 657
    .line 658
    or-int/lit16 v0, v0, 0x6c00

    .line 659
    .line 660
    move-object/from16 v23, v3

    .line 661
    .line 662
    const/4 v3, 0x0

    .line 663
    move-object/from16 v24, v4

    .line 664
    .line 665
    const/4 v4, 0x0

    .line 666
    move-object/from16 v44, p2

    .line 667
    .line 668
    move-object/from16 v46, v2

    .line 669
    .line 670
    move-object/from16 v48, v6

    .line 671
    .line 672
    move-object/from16 v42, v7

    .line 673
    .line 674
    move-object/from16 v47, v20

    .line 675
    .line 676
    move-object/from16 v43, v21

    .line 677
    .line 678
    move-object/from16 v49, v23

    .line 679
    .line 680
    move-object/from16 v45, v24

    .line 681
    .line 682
    const/4 v7, 0x0

    .line 683
    move-object/from16 v2, p0

    .line 684
    .line 685
    move v6, v0

    .line 686
    move-object/from16 v0, v22

    .line 687
    .line 688
    invoke-static/range {v0 .. v6}, Ly7/O;->a(LO0/i;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/j;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 689
    .line 690
    .line 691
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 692
    .line 693
    :goto_b
    invoke-virtual {v5, v7}, Lz0/q;->Y(Z)V

    .line 694
    .line 695
    .line 696
    move-object/from16 v0, v45

    .line 697
    .line 698
    const/high16 v2, 0x3f800000    # 1.0f

    .line 699
    .line 700
    invoke-static {v0, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 701
    .line 702
    .line 703
    move-result-object v3

    .line 704
    move/from16 p2, v8

    .line 705
    .line 706
    float-to-double v7, v2

    .line 707
    const-wide/16 v18, 0x0

    .line 708
    .line 709
    cmpl-double v6, v7, v18

    .line 710
    .line 711
    if-lez v6, :cond_10

    .line 712
    .line 713
    goto :goto_c

    .line 714
    :cond_10
    const-string v6, "invalid weight; must be greater than zero"

    .line 715
    .line 716
    invoke-static {v6}, LT/a;->a(Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    :goto_c
    new-instance v6, LS/x0;

    .line 720
    .line 721
    const/4 v7, 0x1

    .line 722
    invoke-direct {v6, v2, v7}, LS/x0;-><init>(FZ)V

    .line 723
    .line 724
    .line 725
    invoke-interface {v3, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 726
    .line 727
    .line 728
    move-result-object v18

    .line 729
    const/16 v3, 0xc

    .line 730
    .line 731
    int-to-float v3, v3

    .line 732
    const/16 v20, 0x0

    .line 733
    .line 734
    const/16 v22, 0x0

    .line 735
    .line 736
    const/16 v23, 0xa

    .line 737
    .line 738
    move/from16 v21, v3

    .line 739
    .line 740
    move/from16 v19, v3

    .line 741
    .line 742
    invoke-static/range {v18 .. v23}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 743
    .line 744
    .line 745
    move-result-object v3

    .line 746
    new-instance v6, LS/r1;

    .line 747
    .line 748
    invoke-direct {v6}, LS/r1;-><init>()V

    .line 749
    .line 750
    .line 751
    invoke-interface {v3, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 752
    .line 753
    .line 754
    move-result-object v3

    .line 755
    sget-object v6, LS/e;->c:LS/e$l;

    .line 756
    .line 757
    move-object/from16 v7, v17

    .line 758
    .line 759
    const/4 v4, 0x0

    .line 760
    invoke-static {v6, v7, v5, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 761
    .line 762
    .line 763
    move-result-object v6

    .line 764
    move-object v8, v3

    .line 765
    iget-wide v2, v5, Lz0/q;->T:J

    .line 766
    .line 767
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 768
    .line 769
    .line 770
    move-result v2

    .line 771
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 772
    .line 773
    .line 774
    move-result-object v3

    .line 775
    invoke-static {v8, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 776
    .line 777
    .line 778
    move-result-object v8

    .line 779
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 780
    .line 781
    .line 782
    iget-boolean v4, v5, Lz0/q;->S:Z

    .line 783
    .line 784
    if-eqz v4, :cond_11

    .line 785
    .line 786
    invoke-virtual {v5, v14}, Lz0/q;->H(Loi/a;)V

    .line 787
    .line 788
    .line 789
    :goto_d
    move-object/from16 v4, v46

    .line 790
    .line 791
    goto :goto_e

    .line 792
    :cond_11
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 793
    .line 794
    .line 795
    goto :goto_d

    .line 796
    :goto_e
    invoke-static {v6, v4, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 797
    .line 798
    .line 799
    move-object/from16 v4, v47

    .line 800
    .line 801
    invoke-static {v3, v4, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 802
    .line 803
    .line 804
    move-object/from16 v3, v48

    .line 805
    .line 806
    invoke-static {v2, v5, v13, v5, v3}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 807
    .line 808
    .line 809
    move-object/from16 v2, v49

    .line 810
    .line 811
    invoke-static {v8, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 812
    .line 813
    .line 814
    if-eqz v1, :cond_12

    .line 815
    .line 816
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 817
    .line 818
    .line 819
    move-result-object v2

    .line 820
    move-object v13, v2

    .line 821
    goto :goto_f

    .line 822
    :cond_12
    const/4 v13, 0x0

    .line 823
    :goto_f
    const v2, -0x43c6bdc4

    .line 824
    .line 825
    .line 826
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 827
    .line 828
    .line 829
    if-nez v13, :cond_13

    .line 830
    .line 831
    move-object v6, v5

    .line 832
    move-object v5, v15

    .line 833
    move/from16 v3, v16

    .line 834
    .line 835
    const/16 v2, 0x800

    .line 836
    .line 837
    :goto_10
    const/4 v4, 0x0

    .line 838
    goto :goto_11

    .line 839
    :cond_13
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 840
    .line 841
    invoke-virtual {v5, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 842
    .line 843
    .line 844
    move-result-object v2

    .line 845
    check-cast v2, Lbc/g;

    .line 846
    .line 847
    iget-object v2, v2, Lbc/g;->q:Lg8/a;

    .line 848
    .line 849
    invoke-virtual {v2, v5}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 850
    .line 851
    .line 852
    move-result-object v33

    .line 853
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 854
    .line 855
    invoke-virtual {v5, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 856
    .line 857
    .line 858
    move-result-object v2

    .line 859
    check-cast v2, Lbc/a;

    .line 860
    .line 861
    iget-wide v2, v2, Lbc/a;->l:J

    .line 862
    .line 863
    const/16 v32, 0x0

    .line 864
    .line 865
    const/16 v35, 0x0

    .line 866
    .line 867
    const/4 v14, 0x0

    .line 868
    const-wide/16 v17, 0x0

    .line 869
    .line 870
    const/16 v19, 0x0

    .line 871
    .line 872
    const/16 v20, 0x0

    .line 873
    .line 874
    const/16 v21, 0x0

    .line 875
    .line 876
    const-wide/16 v22, 0x0

    .line 877
    .line 878
    const/16 v24, 0x0

    .line 879
    .line 880
    const/16 v25, 0x0

    .line 881
    .line 882
    const-wide/16 v26, 0x0

    .line 883
    .line 884
    const/16 v28, 0x2

    .line 885
    .line 886
    const/16 v29, 0x0

    .line 887
    .line 888
    const/16 v30, 0x1

    .line 889
    .line 890
    const/16 v31, 0x0

    .line 891
    .line 892
    const/16 v36, 0x6180

    .line 893
    .line 894
    const v37, 0x1affa

    .line 895
    .line 896
    .line 897
    move-object/from16 v34, v5

    .line 898
    .line 899
    move-object v5, v15

    .line 900
    move-wide/from16 v50, v2

    .line 901
    .line 902
    move/from16 v3, v16

    .line 903
    .line 904
    move-wide/from16 v15, v50

    .line 905
    .line 906
    const/16 v2, 0x800

    .line 907
    .line 908
    invoke-static/range {v13 .. v37}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 909
    .line 910
    .line 911
    move-object/from16 v6, v34

    .line 912
    .line 913
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 914
    .line 915
    goto :goto_10

    .line 916
    :goto_11
    invoke-virtual {v6, v4}, Lz0/q;->Y(Z)V

    .line 917
    .line 918
    .line 919
    if-eqz v1, :cond_14

    .line 920
    .line 921
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 922
    .line 923
    .line 924
    move-result-object v8

    .line 925
    move-object v13, v8

    .line 926
    goto :goto_12

    .line 927
    :cond_14
    const/4 v13, 0x0

    .line 928
    :goto_12
    const v8, -0x43c67a70

    .line 929
    .line 930
    .line 931
    invoke-virtual {v6, v8}, Lz0/q;->P(I)V

    .line 932
    .line 933
    .line 934
    if-nez v13, :cond_15

    .line 935
    .line 936
    :goto_13
    const/4 v4, 0x0

    .line 937
    goto :goto_14

    .line 938
    :cond_15
    sget-object v8, LRb/n;->e:Lz0/E1;

    .line 939
    .line 940
    invoke-virtual {v6, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 941
    .line 942
    .line 943
    move-result-object v8

    .line 944
    check-cast v8, Lbc/g;

    .line 945
    .line 946
    iget-object v8, v8, Lbc/g;->w:Lg8/a;

    .line 947
    .line 948
    invoke-virtual {v8, v6}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 949
    .line 950
    .line 951
    move-result-object v33

    .line 952
    sget-wide v15, Lbc/h;->u0:J

    .line 953
    .line 954
    const/16 v32, 0x0

    .line 955
    .line 956
    const/16 v35, 0x180

    .line 957
    .line 958
    const/4 v14, 0x0

    .line 959
    const-wide/16 v17, 0x0

    .line 960
    .line 961
    const/16 v19, 0x0

    .line 962
    .line 963
    const/16 v20, 0x0

    .line 964
    .line 965
    const/16 v21, 0x0

    .line 966
    .line 967
    const-wide/16 v22, 0x0

    .line 968
    .line 969
    const/16 v24, 0x0

    .line 970
    .line 971
    const/16 v25, 0x0

    .line 972
    .line 973
    const-wide/16 v26, 0x0

    .line 974
    .line 975
    const/16 v28, 0x0

    .line 976
    .line 977
    const/16 v29, 0x0

    .line 978
    .line 979
    const/16 v30, 0x1

    .line 980
    .line 981
    const/16 v31, 0x0

    .line 982
    .line 983
    const/16 v36, 0x6000

    .line 984
    .line 985
    const v37, 0x1bffa

    .line 986
    .line 987
    .line 988
    move-object/from16 v34, v6

    .line 989
    .line 990
    invoke-static/range {v13 .. v37}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 991
    .line 992
    .line 993
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 994
    .line 995
    goto :goto_13

    .line 996
    :goto_14
    invoke-virtual {v6, v4}, Lz0/q;->Y(Z)V

    .line 997
    .line 998
    .line 999
    const/4 v8, 0x1

    .line 1000
    invoke-virtual {v6, v8}, Lz0/q;->Y(Z)V

    .line 1001
    .line 1002
    .line 1003
    const v8, 0x7f080797

    .line 1004
    .line 1005
    .line 1006
    move/from16 v13, v38

    .line 1007
    .line 1008
    invoke-static {v8, v6, v13}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v8

    .line 1012
    const/4 v14, 0x0

    .line 1013
    const/4 v15, 0x3

    .line 1014
    invoke-static {v0, v14, v15}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v4

    .line 1018
    new-instance v14, LS/r1;

    .line 1019
    .line 1020
    invoke-direct {v14}, LS/r1;-><init>()V

    .line 1021
    .line 1022
    .line 1023
    invoke-interface {v4, v14}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v4

    .line 1027
    sget-object v14, La0/h;->a:La0/g;

    .line 1028
    .line 1029
    invoke-static {v4, v14}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v19

    .line 1033
    const v4, 0x22d064d6

    .line 1034
    .line 1035
    .line 1036
    invoke-virtual {v6, v4}, Lz0/q;->P(I)V

    .line 1037
    .line 1038
    .line 1039
    and-int/lit16 v4, v3, 0x1c00

    .line 1040
    .line 1041
    if-ne v4, v2, :cond_16

    .line 1042
    .line 1043
    const/4 v4, 0x1

    .line 1044
    :goto_15
    move-object/from16 v14, v43

    .line 1045
    .line 1046
    goto :goto_16

    .line 1047
    :cond_16
    const/4 v4, 0x0

    .line 1048
    goto :goto_15

    .line 1049
    :goto_16
    invoke-virtual {v6, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1050
    .line 1051
    .line 1052
    move-result v16

    .line 1053
    or-int v4, v4, v16

    .line 1054
    .line 1055
    move/from16 v2, p2

    .line 1056
    .line 1057
    invoke-virtual {v6, v2}, Lz0/q;->e(I)Z

    .line 1058
    .line 1059
    .line 1060
    move-result v16

    .line 1061
    or-int v4, v4, v16

    .line 1062
    .line 1063
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v13

    .line 1067
    if-nez v4, :cond_18

    .line 1068
    .line 1069
    if-ne v13, v12, :cond_17

    .line 1070
    .line 1071
    goto :goto_17

    .line 1072
    :cond_17
    move/from16 v4, p3

    .line 1073
    .line 1074
    goto :goto_18

    .line 1075
    :cond_18
    :goto_17
    new-instance v13, Lw7/k0;

    .line 1076
    .line 1077
    move/from16 v4, p3

    .line 1078
    .line 1079
    invoke-direct {v13, v4, v14, v2}, Lw7/k0;-><init>(ZLcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;I)V

    .line 1080
    .line 1081
    .line 1082
    invoke-virtual {v6, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1083
    .line 1084
    .line 1085
    :goto_18
    move-object/from16 v23, v13

    .line 1086
    .line 1087
    check-cast v23, Loi/a;

    .line 1088
    .line 1089
    const/4 v13, 0x0

    .line 1090
    invoke-virtual {v6, v13}, Lz0/q;->Y(Z)V

    .line 1091
    .line 1092
    .line 1093
    const/16 v21, 0x0

    .line 1094
    .line 1095
    const/16 v22, 0x0

    .line 1096
    .line 1097
    const/16 v20, 0x0

    .line 1098
    .line 1099
    const/16 v24, 0xf

    .line 1100
    .line 1101
    invoke-static/range {v19 .. v24}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v2

    .line 1105
    sget-object v13, LRb/n;->d:Lz0/E1;

    .line 1106
    .line 1107
    invoke-virtual {v6, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v13

    .line 1111
    check-cast v13, Lbc/a;

    .line 1112
    .line 1113
    move-object/from16 v21, v5

    .line 1114
    .line 1115
    iget-wide v4, v13, Lbc/a;->l:J

    .line 1116
    .line 1117
    const v13, 0x7f140183

    .line 1118
    .line 1119
    .line 1120
    move-object/from16 v24, v0

    .line 1121
    .line 1122
    move-object/from16 v0, v44

    .line 1123
    .line 1124
    invoke-virtual {v0, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1125
    .line 1126
    .line 1127
    move-result-object v13

    .line 1128
    const-string v15, " "

    .line 1129
    .line 1130
    invoke-static {v13, v15, v11}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v11

    .line 1134
    const/16 v19, 0x8

    .line 1135
    .line 1136
    const/16 v20, 0x0

    .line 1137
    .line 1138
    move-object v15, v2

    .line 1139
    move-wide/from16 v16, v4

    .line 1140
    .line 1141
    move-object/from16 v18, v6

    .line 1142
    .line 1143
    move-object v13, v8

    .line 1144
    move-object/from16 v43, v14

    .line 1145
    .line 1146
    const/16 v38, 0x6

    .line 1147
    .line 1148
    const/16 v40, 0x3

    .line 1149
    .line 1150
    move-object v14, v11

    .line 1151
    invoke-static/range {v13 .. v20}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 1152
    .line 1153
    .line 1154
    move-object/from16 v5, v18

    .line 1155
    .line 1156
    const v2, 0x22d0a40b

    .line 1157
    .line 1158
    .line 1159
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 1160
    .line 1161
    .line 1162
    if-nez v1, :cond_19

    .line 1163
    .line 1164
    move-object/from16 v6, v21

    .line 1165
    .line 1166
    const/4 v4, 0x2

    .line 1167
    const/4 v13, 0x0

    .line 1168
    :goto_19
    const/4 v8, 0x1

    .line 1169
    goto :goto_1c

    .line 1170
    :cond_19
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v2

    .line 1174
    const v4, -0x43c5cd58

    .line 1175
    .line 1176
    .line 1177
    invoke-virtual {v5, v4}, Lz0/q;->P(I)V

    .line 1178
    .line 1179
    .line 1180
    invoke-virtual {v5, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1181
    .line 1182
    .line 1183
    move-result v4

    .line 1184
    move-object/from16 v6, v21

    .line 1185
    .line 1186
    invoke-virtual {v5, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1187
    .line 1188
    .line 1189
    move-result v8

    .line 1190
    or-int/2addr v4, v8

    .line 1191
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v8

    .line 1195
    if-nez v4, :cond_1b

    .line 1196
    .line 1197
    if-ne v8, v12, :cond_1a

    .line 1198
    .line 1199
    goto :goto_1a

    .line 1200
    :cond_1a
    const/4 v4, 0x2

    .line 1201
    goto :goto_1b

    .line 1202
    :cond_1b
    :goto_1a
    new-instance v8, LU5/i;

    .line 1203
    .line 1204
    const/4 v4, 0x2

    .line 1205
    invoke-direct {v8, v1, v4, v6}, LU5/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1206
    .line 1207
    .line 1208
    invoke-virtual {v5, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1209
    .line 1210
    .line 1211
    :goto_1b
    check-cast v8, Loi/l;

    .line 1212
    .line 1213
    const/4 v13, 0x0

    .line 1214
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 1215
    .line 1216
    .line 1217
    invoke-static {v2, v8, v5}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 1218
    .line 1219
    .line 1220
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1221
    .line 1222
    goto :goto_19

    .line 1223
    :goto_1c
    invoke-static {v5, v13, v8, v13}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 1224
    .line 1225
    .line 1226
    goto :goto_1d

    .line 1227
    :cond_1c
    move-object/from16 v0, p2

    .line 1228
    .line 1229
    move-object/from16 v24, v4

    .line 1230
    .line 1231
    move-object/from16 v42, v7

    .line 1232
    .line 1233
    move-object v7, v14

    .line 1234
    move-object v6, v15

    .line 1235
    move/from16 v3, v16

    .line 1236
    .line 1237
    move-object/from16 v43, v21

    .line 1238
    .line 1239
    move/from16 v8, v39

    .line 1240
    .line 1241
    const/4 v4, 0x2

    .line 1242
    const/4 v13, 0x0

    .line 1243
    const/16 v40, 0x3

    .line 1244
    .line 1245
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 1246
    .line 1247
    .line 1248
    :goto_1d
    move-object/from16 p2, v0

    .line 1249
    .line 1250
    move/from16 v16, v3

    .line 1251
    .line 1252
    move-object v15, v6

    .line 1253
    move-object v14, v7

    .line 1254
    move/from16 v39, v8

    .line 1255
    .line 1256
    move v8, v10

    .line 1257
    move-object/from16 v4, v24

    .line 1258
    .line 1259
    move-object/from16 v7, v42

    .line 1260
    .line 1261
    move-object/from16 v21, v43

    .line 1262
    .line 1263
    goto/16 :goto_7

    .line 1264
    .line 1265
    :cond_1d
    invoke-static {}, Lbi/o;->z()V

    .line 1266
    .line 1267
    .line 1268
    const/16 v41, 0x0

    .line 1269
    .line 1270
    throw v41

    .line 1271
    :cond_1e
    move/from16 v8, v39

    .line 1272
    .line 1273
    const/4 v13, 0x0

    .line 1274
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 1275
    .line 1276
    .line 1277
    invoke-virtual {v5, v8}, Lz0/q;->Y(Z)V

    .line 1278
    .line 1279
    .line 1280
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 1281
    .line 1282
    .line 1283
    invoke-virtual {v5, v8}, Lz0/q;->Y(Z)V

    .line 1284
    .line 1285
    .line 1286
    move v3, v1

    .line 1287
    :goto_1e
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v6

    .line 1291
    if-eqz v6, :cond_1f

    .line 1292
    .line 1293
    new-instance v0, Lw7/l0;

    .line 1294
    .line 1295
    move-object/from16 v1, p0

    .line 1296
    .line 1297
    move-object/from16 v2, p1

    .line 1298
    .line 1299
    move/from16 v4, p3

    .line 1300
    .line 1301
    move v5, v9

    .line 1302
    invoke-direct/range {v0 .. v5}, Lw7/l0;-><init>(Lq7/j;Ljava/util/List;IZI)V

    .line 1303
    .line 1304
    .line 1305
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 1306
    .line 1307
    :cond_1f
    return-void

    .line 1308
    :cond_20
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1309
    .line 1310
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 1311
    .line 1312
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1313
    .line 1314
    .line 1315
    throw v0
.end method

.method public static final b(ZLz0/n;I)V
    .locals 40

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    const v2, -0x61ca5a48

    .line 4
    .line 5
    .line 6
    move-object/from16 v3, p1

    .line 7
    .line 8
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v8

    .line 12
    and-int/lit8 v2, p2, 0x6

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v8, v0}, Lz0/q;->c(Z)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v2, v3

    .line 26
    :goto_0
    or-int v2, p2, v2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move/from16 v2, p2

    .line 30
    .line 31
    :goto_1
    and-int/lit8 v5, v2, 0x3

    .line 32
    .line 33
    if-ne v5, v3, :cond_3

    .line 34
    .line 35
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_2

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 43
    .line 44
    .line 45
    move v15, v0

    .line 46
    goto/16 :goto_d

    .line 47
    .line 48
    :cond_3
    :goto_2
    invoke-static {v8}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    if-eqz v3, :cond_e

    .line 53
    .line 54
    instance-of v5, v3, Landroidx/lifecycle/q;

    .line 55
    .line 56
    if-eqz v5, :cond_4

    .line 57
    .line 58
    move-object v5, v3

    .line 59
    check-cast v5, Landroidx/lifecycle/q;

    .line 60
    .line 61
    invoke-interface {v5}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    sget-object v5, Ls3/a$a;->b:Ls3/a$a;

    .line 67
    .line 68
    :goto_3
    sget-object v6, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 69
    .line 70
    const-class v7, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 71
    .line 72
    invoke-virtual {v6, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    invoke-static {v6, v3, v5, v8}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 81
    .line 82
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 83
    .line 84
    invoke-virtual {v8, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    check-cast v5, Landroid/content/Context;

    .line 89
    .line 90
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 91
    .line 92
    const/high16 v6, 0x3f800000    # 1.0f

    .line 93
    .line 94
    invoke-static {v9, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v10

    .line 98
    const/16 v7, 0xa

    .line 99
    .line 100
    int-to-float v14, v7

    .line 101
    const/16 v7, 0x10

    .line 102
    .line 103
    int-to-float v13, v7

    .line 104
    const/4 v11, 0x0

    .line 105
    const/4 v12, 0x0

    .line 106
    const/4 v15, 0x3

    .line 107
    invoke-static/range {v10 .. v15}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    sget-object v10, LO0/c$a;->k:LO0/e$b;

    .line 112
    .line 113
    sget-object v11, LS/e;->a:LS/e$k;

    .line 114
    .line 115
    const/16 v12, 0x30

    .line 116
    .line 117
    invoke-static {v11, v10, v8, v12}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 118
    .line 119
    .line 120
    move-result-object v10

    .line 121
    iget-wide v11, v8, Lz0/q;->T:J

    .line 122
    .line 123
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 124
    .line 125
    .line 126
    move-result v11

    .line 127
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 128
    .line 129
    .line 130
    move-result-object v12

    .line 131
    invoke-static {v7, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 136
    .line 137
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 141
    .line 142
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 143
    .line 144
    .line 145
    iget-boolean v14, v8, Lz0/q;->S:Z

    .line 146
    .line 147
    if-eqz v14, :cond_5

    .line 148
    .line 149
    invoke-virtual {v8, v13}, Lz0/q;->H(Loi/a;)V

    .line 150
    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_5
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 154
    .line 155
    .line 156
    :goto_4
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 157
    .line 158
    invoke-static {v10, v14, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 159
    .line 160
    .line 161
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 162
    .line 163
    invoke-static {v12, v10, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 164
    .line 165
    .line 166
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v11

    .line 170
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 171
    .line 172
    invoke-static {v8, v11, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 173
    .line 174
    .line 175
    sget-object v11, Lo1/g$a;->h:Lo1/g$a$a;

    .line 176
    .line 177
    invoke-static {v8, v11}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 178
    .line 179
    .line 180
    sget-object v15, Lo1/g$a;->d:Lo1/g$a$d;

    .line 181
    .line 182
    invoke-static {v7, v15, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 183
    .line 184
    .line 185
    sget-object v7, LRb/n;->i:Lz0/E1;

    .line 186
    .line 187
    invoke-virtual {v8, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v7

    .line 191
    check-cast v7, LN8/q;

    .line 192
    .line 193
    invoke-interface {v7}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    new-instance v4, Ljava/util/ArrayList;

    .line 198
    .line 199
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 200
    .line 201
    .line 202
    new-instance v6, Ljava/util/ArrayList;

    .line 203
    .line 204
    move/from16 v28, v2

    .line 205
    .line 206
    const/4 v2, 0x1

    .line 207
    invoke-direct {v6, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 208
    .line 209
    .line 210
    if-eqz v7, :cond_6

    .line 211
    .line 212
    new-instance v2, LN8/c;

    .line 213
    .line 214
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 215
    .line 216
    .line 217
    new-instance v17, Ljava/util/ArrayList;

    .line 218
    .line 219
    invoke-direct/range {v17 .. v17}, Ljava/util/ArrayList;-><init>()V

    .line 220
    .line 221
    .line 222
    move-object/from16 v17, v3

    .line 223
    .line 224
    const-string v3, "SuggestedSongs"

    .line 225
    .line 226
    iput-object v3, v2, LN8/c;->a:Ljava/lang/String;

    .line 227
    .line 228
    const/4 v3, 0x0

    .line 229
    iput v3, v2, LN8/c;->b:I

    .line 230
    .line 231
    const-string v3, "Shelf"

    .line 232
    .line 233
    iput-object v3, v2, LN8/c;->c:Ljava/lang/String;

    .line 234
    .line 235
    const/4 v3, 0x0

    .line 236
    iput-object v3, v2, LN8/c;->d:Ljava/lang/String;

    .line 237
    .line 238
    const/4 v3, 0x0

    .line 239
    iput v3, v2, LN8/c;->e:I

    .line 240
    .line 241
    iput-object v4, v2, LN8/c;->f:Ljava/util/List;

    .line 242
    .line 243
    const/4 v3, 0x0

    .line 244
    iput-object v3, v2, LN8/c;->g:Ljava/lang/Integer;

    .line 245
    .line 246
    iput-object v3, v2, LN8/c;->i:Ljava/util/Map;

    .line 247
    .line 248
    iput-object v3, v2, LN8/c;->j:Ljava/util/Map;

    .line 249
    .line 250
    iput-object v3, v2, LN8/c;->n:Ljava/lang/String;

    .line 251
    .line 252
    iput-object v3, v2, LN8/c;->o:Ljava/lang/String;

    .line 253
    .line 254
    iput-object v6, v2, LN8/c;->k:Ljava/util/List;

    .line 255
    .line 256
    iput-object v3, v2, LN8/c;->p:Ljava/lang/String;

    .line 257
    .line 258
    iput-object v3, v2, LN8/c;->q:Ljava/lang/String;

    .line 259
    .line 260
    const/4 v4, 0x0

    .line 261
    iput-boolean v4, v2, LN8/c;->r:Z

    .line 262
    .line 263
    iput-boolean v4, v2, LN8/c;->s:Z

    .line 264
    .line 265
    iput-object v3, v2, LN8/c;->l:LN8/c$d;

    .line 266
    .line 267
    iput-object v3, v2, LN8/c;->m:Ljava/lang/String;

    .line 268
    .line 269
    iput-object v3, v2, LN8/c;->h:Ljava/lang/String;

    .line 270
    .line 271
    iput-object v3, v2, LN8/c;->t:Ljava/lang/String;

    .line 272
    .line 273
    invoke-virtual {v7, v2, v3}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    :goto_5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 277
    .line 278
    goto :goto_6

    .line 279
    :cond_6
    move-object/from16 v17, v3

    .line 280
    .line 281
    goto :goto_5

    .line 282
    :goto_6
    invoke-static {v9, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    float-to-double v6, v2

    .line 287
    const-wide/16 v18, 0x0

    .line 288
    .line 289
    cmpl-double v4, v6, v18

    .line 290
    .line 291
    if-lez v4, :cond_7

    .line 292
    .line 293
    goto :goto_7

    .line 294
    :cond_7
    const-string v4, "invalid weight; must be greater than zero"

    .line 295
    .line 296
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    :goto_7
    new-instance v4, LS/x0;

    .line 300
    .line 301
    const/4 v6, 0x1

    .line 302
    invoke-direct {v4, v2, v6}, LS/x0;-><init>(FZ)V

    .line 303
    .line 304
    .line 305
    invoke-interface {v3, v4}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    new-instance v3, LS/r1;

    .line 310
    .line 311
    invoke-direct {v3}, LS/r1;-><init>()V

    .line 312
    .line 313
    .line 314
    invoke-interface {v2, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    sget-object v3, LS/e;->c:LS/e$l;

    .line 319
    .line 320
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 321
    .line 322
    const/4 v6, 0x0

    .line 323
    invoke-static {v3, v4, v8, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    iget-wide v6, v8, Lz0/q;->T:J

    .line 328
    .line 329
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 330
    .line 331
    .line 332
    move-result v4

    .line 333
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 334
    .line 335
    .line 336
    move-result-object v6

    .line 337
    invoke-static {v2, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 342
    .line 343
    .line 344
    iget-boolean v7, v8, Lz0/q;->S:Z

    .line 345
    .line 346
    if-eqz v7, :cond_8

    .line 347
    .line 348
    invoke-virtual {v8, v13}, Lz0/q;->H(Loi/a;)V

    .line 349
    .line 350
    .line 351
    goto :goto_8

    .line 352
    :cond_8
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 353
    .line 354
    .line 355
    :goto_8
    invoke-static {v3, v14, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 356
    .line 357
    .line 358
    invoke-static {v6, v10, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 359
    .line 360
    .line 361
    invoke-static {v4, v8, v12, v8, v11}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 362
    .line 363
    .line 364
    invoke-static {v2, v15, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 365
    .line 366
    .line 367
    sget v11, Lcom/apple/android/music/ui/modal/L;->f:F

    .line 368
    .line 369
    const/4 v12, 0x0

    .line 370
    const/4 v13, 0x0

    .line 371
    const/4 v10, 0x0

    .line 372
    const/16 v14, 0xd

    .line 373
    .line 374
    invoke-static/range {v9 .. v14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    move-object/from16 v29, v9

    .line 379
    .line 380
    move/from16 v30, v11

    .line 381
    .line 382
    const v3, 0x27ab9784

    .line 383
    .line 384
    .line 385
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 393
    .line 394
    if-ne v3, v4, :cond_9

    .line 395
    .line 396
    new-instance v3, LEc/a;

    .line 397
    .line 398
    const/4 v6, 0x4

    .line 399
    invoke-direct {v3, v6}, LEc/a;-><init>(I)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v8, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 403
    .line 404
    .line 405
    :cond_9
    check-cast v3, Loi/l;

    .line 406
    .line 407
    const/4 v6, 0x0

    .line 408
    invoke-virtual {v8, v6}, Lz0/q;->Y(Z)V

    .line 409
    .line 410
    .line 411
    invoke-static {v2, v6, v3}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 412
    .line 413
    .line 414
    move-result-object v2

    .line 415
    const v3, 0x7f140b11

    .line 416
    .line 417
    .line 418
    invoke-virtual {v5, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v3

    .line 422
    const-string v6, "getString(...)"

    .line 423
    .line 424
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 428
    .line 429
    invoke-virtual {v8, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v9

    .line 433
    check-cast v9, Lbc/g;

    .line 434
    .line 435
    iget-object v9, v9, Lbc/g;->u:Lg8/a;

    .line 436
    .line 437
    invoke-virtual {v9, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 438
    .line 439
    .line 440
    move-result-object v23

    .line 441
    sget-object v9, LRb/n;->d:Lz0/E1;

    .line 442
    .line 443
    invoke-virtual {v8, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v10

    .line 447
    check-cast v10, Lbc/a;

    .line 448
    .line 449
    iget-wide v10, v10, Lbc/a;->D:J

    .line 450
    .line 451
    const/16 v22, 0x0

    .line 452
    .line 453
    const/16 v25, 0x0

    .line 454
    .line 455
    move-object v12, v7

    .line 456
    move-object/from16 v24, v8

    .line 457
    .line 458
    const-wide/16 v7, 0x0

    .line 459
    .line 460
    move-object v13, v9

    .line 461
    const/4 v9, 0x0

    .line 462
    move-object v14, v6

    .line 463
    move-wide/from16 v38, v10

    .line 464
    .line 465
    move-object v11, v5

    .line 466
    move-wide/from16 v5, v38

    .line 467
    .line 468
    const/4 v10, 0x0

    .line 469
    move-object v15, v11

    .line 470
    const/4 v11, 0x0

    .line 471
    move-object/from16 v16, v12

    .line 472
    .line 473
    move-object/from16 v18, v13

    .line 474
    .line 475
    const-wide/16 v12, 0x0

    .line 476
    .line 477
    move-object/from16 v19, v14

    .line 478
    .line 479
    const/4 v14, 0x0

    .line 480
    move-object/from16 v20, v15

    .line 481
    .line 482
    const/4 v15, 0x0

    .line 483
    move-object/from16 v26, v16

    .line 484
    .line 485
    move-object/from16 v21, v17

    .line 486
    .line 487
    const-wide/16 v16, 0x0

    .line 488
    .line 489
    move-object/from16 v27, v18

    .line 490
    .line 491
    const/16 v18, 0x0

    .line 492
    .line 493
    move-object/from16 v31, v19

    .line 494
    .line 495
    const/16 v19, 0x0

    .line 496
    .line 497
    move-object/from16 v32, v20

    .line 498
    .line 499
    const/16 v20, 0x0

    .line 500
    .line 501
    move-object/from16 v33, v21

    .line 502
    .line 503
    const/16 v21, 0x0

    .line 504
    .line 505
    move-object/from16 v34, v26

    .line 506
    .line 507
    const/16 v26, 0x0

    .line 508
    .line 509
    move-object/from16 v35, v27

    .line 510
    .line 511
    const v27, 0x1fff8

    .line 512
    .line 513
    .line 514
    move-object/from16 v0, v31

    .line 515
    .line 516
    move-object/from16 v36, v33

    .line 517
    .line 518
    move-object/from16 v1, v34

    .line 519
    .line 520
    move-object/from16 v37, v35

    .line 521
    .line 522
    move-object/from16 v31, v4

    .line 523
    .line 524
    move-object v4, v2

    .line 525
    move-object/from16 v2, v32

    .line 526
    .line 527
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 528
    .line 529
    .line 530
    move-object/from16 v8, v24

    .line 531
    .line 532
    const/4 v3, 0x3

    .line 533
    int-to-float v11, v3

    .line 534
    const/4 v12, 0x0

    .line 535
    const/4 v13, 0x0

    .line 536
    const/4 v10, 0x0

    .line 537
    const/16 v14, 0xd

    .line 538
    .line 539
    move-object/from16 v9, v29

    .line 540
    .line 541
    invoke-static/range {v9 .. v14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 542
    .line 543
    .line 544
    move-result-object v4

    .line 545
    const v3, 0x7f140b10

    .line 546
    .line 547
    .line 548
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    check-cast v0, Lbc/g;

    .line 560
    .line 561
    iget-object v0, v0, Lbc/g;->t:Lg8/a;

    .line 562
    .line 563
    invoke-virtual {v0, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 564
    .line 565
    .line 566
    move-result-object v23

    .line 567
    move-object/from16 v0, v37

    .line 568
    .line 569
    invoke-virtual {v8, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object v1

    .line 573
    check-cast v1, Lbc/a;

    .line 574
    .line 575
    iget-wide v5, v1, Lbc/a;->F:J

    .line 576
    .line 577
    const/16 v22, 0x0

    .line 578
    .line 579
    const/16 v25, 0x30

    .line 580
    .line 581
    move-object/from16 v24, v8

    .line 582
    .line 583
    const-wide/16 v7, 0x0

    .line 584
    .line 585
    const/4 v9, 0x0

    .line 586
    const/4 v10, 0x0

    .line 587
    const/4 v11, 0x0

    .line 588
    const-wide/16 v12, 0x0

    .line 589
    .line 590
    const/4 v14, 0x0

    .line 591
    const/4 v15, 0x0

    .line 592
    const-wide/16 v16, 0x0

    .line 593
    .line 594
    const/16 v18, 0x0

    .line 595
    .line 596
    const/16 v19, 0x0

    .line 597
    .line 598
    const/16 v20, 0x0

    .line 599
    .line 600
    const/16 v21, 0x0

    .line 601
    .line 602
    const/16 v26, 0x0

    .line 603
    .line 604
    const v27, 0x1fff8

    .line 605
    .line 606
    .line 607
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 608
    .line 609
    .line 610
    move-object/from16 v8, v24

    .line 611
    .line 612
    const/4 v6, 0x1

    .line 613
    invoke-virtual {v8, v6}, Lz0/q;->Y(Z)V

    .line 614
    .line 615
    .line 616
    const/4 v12, 0x0

    .line 617
    const/4 v13, 0x0

    .line 618
    const/4 v10, 0x0

    .line 619
    const/16 v14, 0xd

    .line 620
    .line 621
    move-object/from16 v9, v29

    .line 622
    .line 623
    move/from16 v11, v30

    .line 624
    .line 625
    invoke-static/range {v9 .. v14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 626
    .line 627
    .line 628
    move-result-object v1

    .line 629
    new-instance v3, LS/r1;

    .line 630
    .line 631
    invoke-direct {v3}, LS/r1;-><init>()V

    .line 632
    .line 633
    .line 634
    invoke-interface {v1, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 635
    .line 636
    .line 637
    move-result-object v1

    .line 638
    sget-object v3, La0/h;->a:La0/g;

    .line 639
    .line 640
    invoke-static {v1, v3}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 641
    .line 642
    .line 643
    move-result-object v9

    .line 644
    const v1, -0x45321d80

    .line 645
    .line 646
    .line 647
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 648
    .line 649
    .line 650
    and-int/lit8 v1, v28, 0xe

    .line 651
    .line 652
    const/4 v3, 0x4

    .line 653
    if-ne v1, v3, :cond_a

    .line 654
    .line 655
    const/4 v3, 0x1

    .line 656
    :goto_9
    move-object/from16 v1, v36

    .line 657
    .line 658
    goto :goto_a

    .line 659
    :cond_a
    const/4 v3, 0x0

    .line 660
    goto :goto_9

    .line 661
    :goto_a
    invoke-virtual {v8, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 662
    .line 663
    .line 664
    move-result v4

    .line 665
    or-int/2addr v3, v4

    .line 666
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v4

    .line 670
    if-nez v3, :cond_c

    .line 671
    .line 672
    move-object/from16 v3, v31

    .line 673
    .line 674
    if-ne v4, v3, :cond_b

    .line 675
    .line 676
    goto :goto_b

    .line 677
    :cond_b
    move/from16 v15, p0

    .line 678
    .line 679
    goto :goto_c

    .line 680
    :cond_c
    :goto_b
    new-instance v4, Lw7/m0;

    .line 681
    .line 682
    move/from16 v15, p0

    .line 683
    .line 684
    invoke-direct {v4, v1, v15}, Lw7/m0;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Z)V

    .line 685
    .line 686
    .line 687
    invoke-virtual {v8, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 688
    .line 689
    .line 690
    :goto_c
    move-object v13, v4

    .line 691
    check-cast v13, Loi/a;

    .line 692
    .line 693
    const/4 v3, 0x0

    .line 694
    invoke-virtual {v8, v3}, Lz0/q;->Y(Z)V

    .line 695
    .line 696
    .line 697
    const/4 v11, 0x0

    .line 698
    const/4 v12, 0x0

    .line 699
    const/4 v10, 0x0

    .line 700
    const/16 v14, 0xf

    .line 701
    .line 702
    invoke-static/range {v9 .. v14}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 703
    .line 704
    .line 705
    move-result-object v5

    .line 706
    const v1, 0x7f080798

    .line 707
    .line 708
    .line 709
    const/4 v3, 0x6

    .line 710
    invoke-static {v1, v8, v3}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 711
    .line 712
    .line 713
    move-result-object v3

    .line 714
    const v1, 0x7f140116

    .line 715
    .line 716
    .line 717
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 718
    .line 719
    .line 720
    move-result-object v4

    .line 721
    invoke-virtual {v8, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 722
    .line 723
    .line 724
    move-result-object v0

    .line 725
    check-cast v0, Lbc/a;

    .line 726
    .line 727
    iget-wide v6, v0, Lbc/a;->l:J

    .line 728
    .line 729
    const/16 v9, 0x8

    .line 730
    .line 731
    const/4 v10, 0x0

    .line 732
    invoke-static/range {v3 .. v10}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 733
    .line 734
    .line 735
    const/4 v6, 0x1

    .line 736
    invoke-virtual {v8, v6}, Lz0/q;->Y(Z)V

    .line 737
    .line 738
    .line 739
    :goto_d
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 740
    .line 741
    .line 742
    move-result-object v0

    .line 743
    if-eqz v0, :cond_d

    .line 744
    .line 745
    new-instance v1, Lw7/n0;

    .line 746
    .line 747
    move/from16 v2, p2

    .line 748
    .line 749
    invoke-direct {v1, v15, v2}, Lw7/n0;-><init>(ZI)V

    .line 750
    .line 751
    .line 752
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 753
    .line 754
    :cond_d
    return-void

    .line 755
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 756
    .line 757
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 758
    .line 759
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    throw v0
.end method
