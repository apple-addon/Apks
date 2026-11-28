.class public final LSb/r2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/settings2/model/b$b;LO2/e;Lja/E0;LO0/i;Lz0/n;II)V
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
    move/from16 v5, p5

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    const-string v6, "preference"

    .line 12
    .line 13
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v6, "preferencesManager"

    .line 17
    .line 18
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v6, 0x546f8750

    .line 22
    .line 23
    .line 24
    move-object/from16 v7, p4

    .line 25
    .line 26
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 27
    .line 28
    .line 29
    move-result-object v13

    .line 30
    and-int/lit8 v6, v5, 0x6

    .line 31
    .line 32
    const/4 v7, 0x4

    .line 33
    if-nez v6, :cond_1

    .line 34
    .line 35
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    move v6, v7

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v6, 0x2

    .line 44
    :goto_0
    or-int/2addr v6, v5

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move v6, v5

    .line 47
    :goto_1
    and-int/lit8 v8, v5, 0x30

    .line 48
    .line 49
    if-nez v8, :cond_3

    .line 50
    .line 51
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    if-eqz v8, :cond_2

    .line 56
    .line 57
    const/16 v8, 0x20

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/16 v8, 0x10

    .line 61
    .line 62
    :goto_2
    or-int/2addr v6, v8

    .line 63
    :cond_3
    and-int/lit16 v8, v5, 0x180

    .line 64
    .line 65
    if-nez v8, :cond_5

    .line 66
    .line 67
    invoke-virtual {v13, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    if-eqz v8, :cond_4

    .line 72
    .line 73
    const/16 v8, 0x100

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    const/16 v8, 0x80

    .line 77
    .line 78
    :goto_3
    or-int/2addr v6, v8

    .line 79
    :cond_5
    and-int/lit8 v8, p6, 0x8

    .line 80
    .line 81
    if-eqz v8, :cond_7

    .line 82
    .line 83
    or-int/lit16 v6, v6, 0xc00

    .line 84
    .line 85
    :cond_6
    move-object/from16 v9, p3

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_7
    and-int/lit16 v9, v5, 0xc00

    .line 89
    .line 90
    if-nez v9, :cond_6

    .line 91
    .line 92
    move-object/from16 v9, p3

    .line 93
    .line 94
    invoke-virtual {v13, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v10

    .line 98
    if-eqz v10, :cond_8

    .line 99
    .line 100
    const/16 v10, 0x800

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_8
    const/16 v10, 0x400

    .line 104
    .line 105
    :goto_4
    or-int/2addr v6, v10

    .line 106
    :goto_5
    and-int/lit16 v10, v6, 0x493

    .line 107
    .line 108
    const/16 v11, 0x492

    .line 109
    .line 110
    if-ne v10, v11, :cond_a

    .line 111
    .line 112
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 113
    .line 114
    .line 115
    move-result v10

    .line 116
    if-nez v10, :cond_9

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_9
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 120
    .line 121
    .line 122
    move-object v4, v9

    .line 123
    goto/16 :goto_15

    .line 124
    .line 125
    :cond_a
    :goto_6
    if-eqz v8, :cond_b

    .line 126
    .line 127
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 128
    .line 129
    move-object v9, v8

    .line 130
    :cond_b
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 135
    .line 136
    if-ne v8, v10, :cond_c

    .line 137
    .line 138
    sget-object v8, Lz0/V;->a:Lz0/S;

    .line 139
    .line 140
    invoke-virtual {v13}, Lz0/q;->p()Lei/e;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    invoke-static {v8, v13}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    :cond_c
    check-cast v8, LNj/G;

    .line 149
    .line 150
    instance-of v11, v1, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 151
    .line 152
    if-eqz v11, :cond_11

    .line 153
    .line 154
    const v11, -0x9d3f984

    .line 155
    .line 156
    .line 157
    invoke-virtual {v13, v11}, Lz0/q;->P(I)V

    .line 158
    .line 159
    .line 160
    move-object v11, v1

    .line 161
    check-cast v11, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 162
    .line 163
    iget-object v12, v11, Lcom/apple/android/music/settings2/model/b$b$i;->b:LSa/N;

    .line 164
    .line 165
    if-eqz v2, :cond_d

    .line 166
    .line 167
    iget-object v14, v12, LSa/N;->a:LO2/e$a;

    .line 168
    .line 169
    invoke-virtual {v2, v14}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v14

    .line 173
    check-cast v14, Ljava/lang/Boolean;

    .line 174
    .line 175
    if-eqz v14, :cond_d

    .line 176
    .line 177
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    goto :goto_7

    .line 182
    :cond_d
    iget-object v12, v12, LSa/N;->b:Ljava/lang/Boolean;

    .line 183
    .line 184
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 185
    .line 186
    .line 187
    move-result v12

    .line 188
    :goto_7
    const v14, -0x4aa3959f

    .line 189
    .line 190
    .line 191
    invoke-virtual {v13, v14}, Lz0/q;->P(I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v13, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v14

    .line 198
    invoke-virtual {v13, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v15

    .line 202
    or-int/2addr v14, v15

    .line 203
    and-int/lit8 v15, v6, 0xe

    .line 204
    .line 205
    if-ne v15, v7, :cond_e

    .line 206
    .line 207
    goto :goto_8

    .line 208
    :cond_e
    move v4, v0

    .line 209
    :goto_8
    or-int/2addr v4, v14

    .line 210
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v7

    .line 214
    if-nez v4, :cond_f

    .line 215
    .line 216
    if-ne v7, v10, :cond_10

    .line 217
    .line 218
    :cond_f
    new-instance v7, LSb/p2;

    .line 219
    .line 220
    invoke-direct {v7, v8, v3, v1, v0}, LSb/p2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v13, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    :cond_10
    check-cast v7, Loi/l;

    .line 227
    .line 228
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 229
    .line 230
    .line 231
    shr-int/lit8 v4, v6, 0x9

    .line 232
    .line 233
    and-int/lit8 v14, v4, 0xe

    .line 234
    .line 235
    iget-object v10, v11, Lcom/apple/android/music/settings2/model/b$b$i;->d:Ljava/lang/String;

    .line 236
    .line 237
    iget-boolean v4, v11, Lcom/apple/android/music/settings2/model/b$b$i;->e:Z

    .line 238
    .line 239
    iget-object v6, v11, Lcom/apple/android/music/settings2/model/b$b$i;->c:Ljava/lang/String;

    .line 240
    .line 241
    move v11, v4

    .line 242
    move v8, v12

    .line 243
    move-object v12, v7

    .line 244
    move-object v7, v9

    .line 245
    move-object v9, v6

    .line 246
    invoke-static/range {v7 .. v14}, LSb/N4;->a(LO0/i;ZLjava/lang/String;Ljava/lang/String;ZLoi/l;Lz0/n;I)V

    .line 247
    .line 248
    .line 249
    move-object v9, v7

    .line 250
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 251
    .line 252
    .line 253
    :goto_9
    move-object v7, v9

    .line 254
    goto/16 :goto_14

    .line 255
    .line 256
    :cond_11
    instance-of v8, v1, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 257
    .line 258
    if-eqz v8, :cond_15

    .line 259
    .line 260
    const v8, -0x9bcad0b

    .line 261
    .line 262
    .line 263
    invoke-virtual {v13, v8}, Lz0/q;->P(I)V

    .line 264
    .line 265
    .line 266
    move-object v8, v1

    .line 267
    check-cast v8, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 268
    .line 269
    const v11, -0x4aa2db27

    .line 270
    .line 271
    .line 272
    invoke-virtual {v13, v11}, Lz0/q;->P(I)V

    .line 273
    .line 274
    .line 275
    and-int/lit8 v11, v6, 0xe

    .line 276
    .line 277
    if-ne v11, v7, :cond_12

    .line 278
    .line 279
    move v7, v4

    .line 280
    goto :goto_a

    .line 281
    :cond_12
    move v7, v0

    .line 282
    :goto_a
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v11

    .line 286
    if-nez v7, :cond_13

    .line 287
    .line 288
    if-ne v11, v10, :cond_14

    .line 289
    .line 290
    :cond_13
    new-instance v11, LR4/i;

    .line 291
    .line 292
    invoke-direct {v11, v1, v4}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v13, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 296
    .line 297
    .line 298
    :cond_14
    move-object v12, v11

    .line 299
    check-cast v12, Loi/l;

    .line 300
    .line 301
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 302
    .line 303
    .line 304
    shr-int/lit8 v4, v6, 0x9

    .line 305
    .line 306
    and-int/lit8 v14, v4, 0xe

    .line 307
    .line 308
    iget-object v10, v8, Lcom/apple/android/music/settings2/model/b$b$e;->d:Ljava/lang/String;

    .line 309
    .line 310
    iget-boolean v11, v8, Lcom/apple/android/music/settings2/model/b$b$e;->e:Z

    .line 311
    .line 312
    iget-boolean v4, v8, Lcom/apple/android/music/settings2/model/b$b$e;->b:Z

    .line 313
    .line 314
    iget-object v6, v8, Lcom/apple/android/music/settings2/model/b$b$e;->c:Ljava/lang/String;

    .line 315
    .line 316
    move v8, v4

    .line 317
    move-object v7, v9

    .line 318
    move-object v9, v6

    .line 319
    invoke-static/range {v7 .. v14}, LSb/N4;->a(LO0/i;ZLjava/lang/String;Ljava/lang/String;ZLoi/l;Lz0/n;I)V

    .line 320
    .line 321
    .line 322
    move-object v9, v7

    .line 323
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 324
    .line 325
    .line 326
    goto :goto_9

    .line 327
    :cond_15
    instance-of v8, v1, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 328
    .line 329
    const/4 v11, 0x0

    .line 330
    if-eqz v8, :cond_18

    .line 331
    .line 332
    const v7, -0x9b58751

    .line 333
    .line 334
    .line 335
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 336
    .line 337
    .line 338
    move-object v7, v1

    .line 339
    check-cast v7, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 340
    .line 341
    const v8, -0x4aa28728

    .line 342
    .line 343
    .line 344
    invoke-virtual {v13, v8}, Lz0/q;->P(I)V

    .line 345
    .line 346
    .line 347
    iget-object v8, v7, Lcom/apple/android/music/settings2/model/b$b$b;->e:Ljava/lang/String;

    .line 348
    .line 349
    if-nez v8, :cond_16

    .line 350
    .line 351
    move-object/from16 v16, v11

    .line 352
    .line 353
    goto :goto_b

    .line 354
    :cond_16
    new-instance v10, LSb/r2$b;

    .line 355
    .line 356
    invoke-direct {v10, v8}, LSb/r2$b;-><init>(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    const v8, -0x60ff800b

    .line 360
    .line 361
    .line 362
    invoke-static {v8, v4, v10, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 363
    .line 364
    .line 365
    move-result-object v8

    .line 366
    move-object/from16 v16, v8

    .line 367
    .line 368
    :goto_b
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 369
    .line 370
    .line 371
    const v8, -0x4aa2573b

    .line 372
    .line 373
    .line 374
    invoke-virtual {v13, v8}, Lz0/q;->P(I)V

    .line 375
    .line 376
    .line 377
    iget-object v8, v7, Lcom/apple/android/music/settings2/model/b$b$b;->f:LSa/M;

    .line 378
    .line 379
    if-nez v8, :cond_17

    .line 380
    .line 381
    :goto_c
    move-object v15, v11

    .line 382
    goto :goto_d

    .line 383
    :cond_17
    new-instance v10, LSb/r2$c;

    .line 384
    .line 385
    invoke-direct {v10, v8}, LSb/r2$c;-><init>(LSa/M;)V

    .line 386
    .line 387
    .line 388
    const v8, 0x8c3914c

    .line 389
    .line 390
    .line 391
    invoke-static {v8, v4, v10, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 392
    .line 393
    .line 394
    move-result-object v11

    .line 395
    goto :goto_c

    .line 396
    :goto_d
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 397
    .line 398
    .line 399
    shr-int/lit8 v4, v6, 0x9

    .line 400
    .line 401
    and-int/lit8 v18, v4, 0xe

    .line 402
    .line 403
    move-object/from16 v17, v13

    .line 404
    .line 405
    iget-boolean v13, v7, Lcom/apple/android/music/settings2/model/b$b$b;->g:Z

    .line 406
    .line 407
    iget-object v14, v7, Lcom/apple/android/music/settings2/model/b$b$b;->j:Loi/a;

    .line 408
    .line 409
    iget-object v8, v7, Lcom/apple/android/music/settings2/model/b$b$b;->b:Ljava/lang/String;

    .line 410
    .line 411
    move-object v4, v9

    .line 412
    iget-object v9, v7, Lcom/apple/android/music/settings2/model/b$b$b;->c:Ljava/lang/String;

    .line 413
    .line 414
    iget-boolean v10, v7, Lcom/apple/android/music/settings2/model/b$b$b;->d:Z

    .line 415
    .line 416
    iget-boolean v11, v7, Lcom/apple/android/music/settings2/model/b$b$b;->h:Z

    .line 417
    .line 418
    iget-boolean v12, v7, Lcom/apple/android/music/settings2/model/b$b$b;->i:Z

    .line 419
    .line 420
    const/16 v19, 0x0

    .line 421
    .line 422
    move-object v7, v4

    .line 423
    invoke-static/range {v7 .. v19}, LSb/S4;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;ZZZZLoi/a;LH0/h;LH0/h;Lz0/n;II)V

    .line 424
    .line 425
    .line 426
    move-object v9, v7

    .line 427
    move-object/from16 v13, v17

    .line 428
    .line 429
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 430
    .line 431
    .line 432
    goto/16 :goto_9

    .line 433
    .line 434
    :cond_18
    instance-of v8, v1, Lcom/apple/android/music/settings2/model/b$b$c;

    .line 435
    .line 436
    if-eqz v8, :cond_1b

    .line 437
    .line 438
    const v7, -0x9a5598c

    .line 439
    .line 440
    .line 441
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 442
    .line 443
    .line 444
    move-object v7, v1

    .line 445
    check-cast v7, Lcom/apple/android/music/settings2/model/b$b$c;

    .line 446
    .line 447
    const v8, -0x4aa2125b

    .line 448
    .line 449
    .line 450
    invoke-virtual {v13, v8}, Lz0/q;->P(I)V

    .line 451
    .line 452
    .line 453
    iget-object v8, v7, Lcom/apple/android/music/settings2/model/b$b$c;->f:LSa/M;

    .line 454
    .line 455
    if-nez v8, :cond_19

    .line 456
    .line 457
    move-object v8, v11

    .line 458
    goto :goto_e

    .line 459
    :cond_19
    new-instance v10, LSb/r2$d;

    .line 460
    .line 461
    invoke-direct {v10, v8}, LSb/r2$d;-><init>(LSa/M;)V

    .line 462
    .line 463
    .line 464
    const v8, -0x3b5d4f2b    # -1301.526f

    .line 465
    .line 466
    .line 467
    invoke-static {v8, v4, v10, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 468
    .line 469
    .line 470
    move-result-object v8

    .line 471
    :goto_e
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 472
    .line 473
    .line 474
    const v10, -0x4aa1fda8

    .line 475
    .line 476
    .line 477
    invoke-virtual {v13, v10}, Lz0/q;->P(I)V

    .line 478
    .line 479
    .line 480
    iget-object v10, v7, Lcom/apple/android/music/settings2/model/b$b$c;->e:Ljava/lang/String;

    .line 481
    .line 482
    if-nez v10, :cond_1a

    .line 483
    .line 484
    :goto_f
    move-object v14, v11

    .line 485
    goto :goto_10

    .line 486
    :cond_1a
    new-instance v11, LSb/r2$e;

    .line 487
    .line 488
    invoke-direct {v11, v10}, LSb/r2$e;-><init>(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    const v10, -0x6e40fceb

    .line 492
    .line 493
    .line 494
    invoke-static {v10, v4, v11, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 495
    .line 496
    .line 497
    move-result-object v11

    .line 498
    goto :goto_f

    .line 499
    :goto_10
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 500
    .line 501
    .line 502
    shr-int/lit8 v4, v6, 0x9

    .line 503
    .line 504
    and-int/lit8 v17, v4, 0xe

    .line 505
    .line 506
    iget-object v12, v7, Lcom/apple/android/music/settings2/model/b$b$c;->c:Ljava/lang/String;

    .line 507
    .line 508
    iget-object v15, v7, Lcom/apple/android/music/settings2/model/b$b$c;->i:Loi/l;

    .line 509
    .line 510
    move-object/from16 v16, v13

    .line 511
    .line 512
    move-object v13, v8

    .line 513
    iget-object v8, v7, Lcom/apple/android/music/settings2/model/b$b$c;->b:Ljava/lang/String;

    .line 514
    .line 515
    move-object v4, v9

    .line 516
    iget-boolean v9, v7, Lcom/apple/android/music/settings2/model/b$b$c;->g:Z

    .line 517
    .line 518
    iget-boolean v10, v7, Lcom/apple/android/music/settings2/model/b$b$c;->h:Z

    .line 519
    .line 520
    iget-boolean v11, v7, Lcom/apple/android/music/settings2/model/b$b$c;->d:Z

    .line 521
    .line 522
    move-object v7, v4

    .line 523
    invoke-static/range {v7 .. v17}, LSb/a0;->a(LO0/i;Ljava/lang/String;ZZZLjava/lang/String;LH0/h;LH0/h;Loi/l;Lz0/n;I)V

    .line 524
    .line 525
    .line 526
    move-object v9, v7

    .line 527
    move-object/from16 v13, v16

    .line 528
    .line 529
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 530
    .line 531
    .line 532
    goto/16 :goto_9

    .line 533
    .line 534
    :cond_1b
    instance-of v8, v1, Lcom/apple/android/music/settings2/model/b$b$g;

    .line 535
    .line 536
    if-eqz v8, :cond_1c

    .line 537
    .line 538
    const v4, -0x996882a

    .line 539
    .line 540
    .line 541
    invoke-virtual {v13, v4}, Lz0/q;->P(I)V

    .line 542
    .line 543
    .line 544
    move-object v4, v1

    .line 545
    check-cast v4, Lcom/apple/android/music/settings2/model/b$b$g;

    .line 546
    .line 547
    shr-int/lit8 v6, v6, 0x9

    .line 548
    .line 549
    and-int/lit8 v14, v6, 0xe

    .line 550
    .line 551
    iget-boolean v11, v4, Lcom/apple/android/music/settings2/model/b$b$g;->e:Z

    .line 552
    .line 553
    iget-object v12, v4, Lcom/apple/android/music/settings2/model/b$b$g;->g:Loi/a;

    .line 554
    .line 555
    iget-object v8, v4, Lcom/apple/android/music/settings2/model/b$b$g;->b:Ljava/lang/String;

    .line 556
    .line 557
    move-object v7, v9

    .line 558
    iget-object v9, v4, Lcom/apple/android/music/settings2/model/b$b$g;->d:Ljava/lang/String;

    .line 559
    .line 560
    iget-boolean v10, v4, Lcom/apple/android/music/settings2/model/b$b$g;->c:Z

    .line 561
    .line 562
    invoke-static/range {v7 .. v14}, LSb/C2;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;ZZLoi/a;Lz0/n;I)V

    .line 563
    .line 564
    .line 565
    move-object v9, v7

    .line 566
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 567
    .line 568
    .line 569
    goto/16 :goto_9

    .line 570
    .line 571
    :cond_1c
    instance-of v8, v1, Lcom/apple/android/music/settings2/model/b$b$h;

    .line 572
    .line 573
    if-eqz v8, :cond_1d

    .line 574
    .line 575
    const v4, -0x9907ffa

    .line 576
    .line 577
    .line 578
    invoke-virtual {v13, v4}, Lz0/q;->P(I)V

    .line 579
    .line 580
    .line 581
    move-object v4, v1

    .line 582
    check-cast v4, Lcom/apple/android/music/settings2/model/b$b$h;

    .line 583
    .line 584
    shr-int/lit8 v6, v6, 0x9

    .line 585
    .line 586
    and-int/lit8 v18, v6, 0xe

    .line 587
    .line 588
    iget-boolean v15, v4, Lcom/apple/android/music/settings2/model/b$b$h;->d:Z

    .line 589
    .line 590
    iget-object v6, v4, Lcom/apple/android/music/settings2/model/b$b$h;->k:Loi/l;

    .line 591
    .line 592
    iget v8, v4, Lcom/apple/android/music/settings2/model/b$b$h;->b:I

    .line 593
    .line 594
    move-object v7, v9

    .line 595
    iget-object v9, v4, Lcom/apple/android/music/settings2/model/b$b$h;->f:Lui/f;

    .line 596
    .line 597
    iget-object v10, v4, Lcom/apple/android/music/settings2/model/b$b$h;->c:Ljava/lang/String;

    .line 598
    .line 599
    iget-object v11, v4, Lcom/apple/android/music/settings2/model/b$b$h;->g:Ljava/lang/String;

    .line 600
    .line 601
    iget-object v12, v4, Lcom/apple/android/music/settings2/model/b$b$h;->h:Ljava/lang/String;

    .line 602
    .line 603
    move-object/from16 v17, v13

    .line 604
    .line 605
    iget-object v13, v4, Lcom/apple/android/music/settings2/model/b$b$h;->i:Ljava/lang/String;

    .line 606
    .line 607
    iget-object v14, v4, Lcom/apple/android/music/settings2/model/b$b$h;->j:Ljava/lang/String;

    .line 608
    .line 609
    move-object/from16 v16, v6

    .line 610
    .line 611
    invoke-static/range {v7 .. v18}, LSb/f3;->a(LO0/i;ILui/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLoi/l;Lz0/n;I)V

    .line 612
    .line 613
    .line 614
    move-object v9, v7

    .line 615
    move-object/from16 v13, v17

    .line 616
    .line 617
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 618
    .line 619
    .line 620
    goto/16 :goto_9

    .line 621
    .line 622
    :cond_1d
    instance-of v8, v1, Lcom/apple/android/music/settings2/model/b$b$a;

    .line 623
    .line 624
    if-eqz v8, :cond_1f

    .line 625
    .line 626
    const v7, -0x985be10

    .line 627
    .line 628
    .line 629
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 630
    .line 631
    .line 632
    move-object v7, v1

    .line 633
    check-cast v7, Lcom/apple/android/music/settings2/model/b$b$a;

    .line 634
    .line 635
    const v8, -0x4aa0d60e

    .line 636
    .line 637
    .line 638
    invoke-virtual {v13, v8}, Lz0/q;->P(I)V

    .line 639
    .line 640
    .line 641
    iget-object v8, v7, Lcom/apple/android/music/settings2/model/b$b$a;->g:Ljava/lang/String;

    .line 642
    .line 643
    if-nez v8, :cond_1e

    .line 644
    .line 645
    :goto_11
    move-object/from16 v16, v11

    .line 646
    .line 647
    goto :goto_12

    .line 648
    :cond_1e
    new-instance v10, LSb/r2$f;

    .line 649
    .line 650
    invoke-direct {v10, v8}, LSb/r2$f;-><init>(Ljava/lang/String;)V

    .line 651
    .line 652
    .line 653
    const v8, -0x15ec3244

    .line 654
    .line 655
    .line 656
    invoke-static {v8, v4, v10, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 657
    .line 658
    .line 659
    move-result-object v11

    .line 660
    goto :goto_11

    .line 661
    :goto_12
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 662
    .line 663
    .line 664
    new-instance v8, LSb/r2$g;

    .line 665
    .line 666
    invoke-direct {v8, v1}, LSb/r2$g;-><init>(Lcom/apple/android/music/settings2/model/b$b;)V

    .line 667
    .line 668
    .line 669
    const v10, -0x793e466e

    .line 670
    .line 671
    .line 672
    invoke-static {v10, v4, v8, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 673
    .line 674
    .line 675
    move-result-object v15

    .line 676
    shr-int/lit8 v4, v6, 0x9

    .line 677
    .line 678
    and-int/lit8 v4, v4, 0xe

    .line 679
    .line 680
    const/high16 v6, 0x6000000

    .line 681
    .line 682
    or-int v18, v4, v6

    .line 683
    .line 684
    move-object/from16 v17, v13

    .line 685
    .line 686
    const/4 v13, 0x0

    .line 687
    iget-object v14, v7, Lcom/apple/android/music/settings2/model/b$b$a;->i:Loi/a;

    .line 688
    .line 689
    iget-object v8, v7, Lcom/apple/android/music/settings2/model/b$b$a;->b:Ljava/lang/String;

    .line 690
    .line 691
    move-object v4, v9

    .line 692
    iget-object v9, v7, Lcom/apple/android/music/settings2/model/b$b$a;->c:Ljava/lang/String;

    .line 693
    .line 694
    iget-boolean v10, v7, Lcom/apple/android/music/settings2/model/b$b$a;->d:Z

    .line 695
    .line 696
    iget-boolean v11, v7, Lcom/apple/android/music/settings2/model/b$b$a;->h:Z

    .line 697
    .line 698
    const/4 v12, 0x0

    .line 699
    const/16 v19, 0x0

    .line 700
    .line 701
    move-object v7, v4

    .line 702
    invoke-static/range {v7 .. v19}, LSb/S4;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;ZZZZLoi/a;LH0/h;LH0/h;Lz0/n;II)V

    .line 703
    .line 704
    .line 705
    move-object v9, v7

    .line 706
    move-object/from16 v13, v17

    .line 707
    .line 708
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 709
    .line 710
    .line 711
    goto/16 :goto_9

    .line 712
    .line 713
    :cond_1f
    instance-of v8, v1, Lcom/apple/android/music/settings2/model/b$b$f;

    .line 714
    .line 715
    if-nez v8, :cond_26

    .line 716
    .line 717
    instance-of v8, v1, Lcom/apple/android/music/settings2/model/b$b$d;

    .line 718
    .line 719
    if-eqz v8, :cond_23

    .line 720
    .line 721
    const v8, -0x963b257

    .line 722
    .line 723
    .line 724
    invoke-virtual {v13, v8}, Lz0/q;->P(I)V

    .line 725
    .line 726
    .line 727
    move-object v8, v1

    .line 728
    check-cast v8, Lcom/apple/android/music/settings2/model/b$b$d;

    .line 729
    .line 730
    const v11, -0x4a9ff707

    .line 731
    .line 732
    .line 733
    invoke-virtual {v13, v11}, Lz0/q;->P(I)V

    .line 734
    .line 735
    .line 736
    and-int/lit8 v11, v6, 0xe

    .line 737
    .line 738
    if-ne v11, v7, :cond_20

    .line 739
    .line 740
    move v7, v4

    .line 741
    goto :goto_13

    .line 742
    :cond_20
    move v7, v0

    .line 743
    :goto_13
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 744
    .line 745
    .line 746
    move-result-object v11

    .line 747
    if-nez v7, :cond_21

    .line 748
    .line 749
    if-ne v11, v10, :cond_22

    .line 750
    .line 751
    :cond_21
    new-instance v11, LL0/g;

    .line 752
    .line 753
    invoke-direct {v11, v1, v4}, LL0/g;-><init>(Ljava/lang/Object;I)V

    .line 754
    .line 755
    .line 756
    invoke-virtual {v13, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 757
    .line 758
    .line 759
    :cond_22
    check-cast v11, Loi/l;

    .line 760
    .line 761
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 762
    .line 763
    .line 764
    shr-int/lit8 v4, v6, 0x9

    .line 765
    .line 766
    and-int/lit8 v15, v4, 0xe

    .line 767
    .line 768
    move-object/from16 v17, v13

    .line 769
    .line 770
    move-object v13, v11

    .line 771
    iget-boolean v11, v8, Lcom/apple/android/music/settings2/model/b$b$d;->e:Z

    .line 772
    .line 773
    iget-object v12, v8, Lcom/apple/android/music/settings2/model/b$b$d;->f:Ljava/util/List;

    .line 774
    .line 775
    iget v4, v8, Lcom/apple/android/music/settings2/model/b$b$d;->b:I

    .line 776
    .line 777
    move-object v7, v9

    .line 778
    iget-object v9, v8, Lcom/apple/android/music/settings2/model/b$b$d;->c:Ljava/lang/String;

    .line 779
    .line 780
    iget-object v10, v8, Lcom/apple/android/music/settings2/model/b$b$d;->d:Ljava/lang/String;

    .line 781
    .line 782
    const/16 v16, 0x0

    .line 783
    .line 784
    move v8, v4

    .line 785
    move-object/from16 v14, v17

    .line 786
    .line 787
    invoke-static/range {v7 .. v16}, LSb/z1;->a(LO0/i;ILjava/lang/String;Ljava/lang/String;ZLjava/util/List;Loi/l;Lz0/n;II)V

    .line 788
    .line 789
    .line 790
    move-object v13, v14

    .line 791
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 792
    .line 793
    .line 794
    goto :goto_14

    .line 795
    :cond_23
    move-object v7, v9

    .line 796
    instance-of v4, v1, Lcom/apple/android/music/settings2/model/b$b$j;

    .line 797
    .line 798
    if-eqz v4, :cond_24

    .line 799
    .line 800
    const v4, -0x95c5337

    .line 801
    .line 802
    .line 803
    invoke-virtual {v13, v4}, Lz0/q;->P(I)V

    .line 804
    .line 805
    .line 806
    move-object v4, v1

    .line 807
    check-cast v4, Lcom/apple/android/music/settings2/model/b$b$j;

    .line 808
    .line 809
    iget-object v6, v4, Lcom/apple/android/music/settings2/model/b$b$j;->b:Ljava/lang/String;

    .line 810
    .line 811
    iget-object v4, v4, Lcom/apple/android/music/settings2/model/b$b$j;->c:Ljava/lang/String;

    .line 812
    .line 813
    invoke-static {v11, v6, v4, v13, v0}, LSb/X2;->a(LO0/i$a;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 814
    .line 815
    .line 816
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 817
    .line 818
    .line 819
    goto :goto_14

    .line 820
    :cond_24
    const v4, -0x959cec1

    .line 821
    .line 822
    .line 823
    invoke-virtual {v13, v4}, Lz0/q;->P(I)V

    .line 824
    .line 825
    .line 826
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 827
    .line 828
    .line 829
    :goto_14
    move-object v4, v7

    .line 830
    :goto_15
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 831
    .line 832
    .line 833
    move-result-object v7

    .line 834
    if-eqz v7, :cond_25

    .line 835
    .line 836
    new-instance v0, LSb/q2;

    .line 837
    .line 838
    move/from16 v6, p6

    .line 839
    .line 840
    invoke-direct/range {v0 .. v6}, LSb/q2;-><init>(Lcom/apple/android/music/settings2/model/b$b;LO2/e;Lja/E0;LO0/i;II)V

    .line 841
    .line 842
    .line 843
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 844
    .line 845
    :cond_25
    return-void

    .line 846
    :cond_26
    const v0, -0x9734997

    .line 847
    .line 848
    .line 849
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    .line 850
    .line 851
    .line 852
    move-object/from16 v0, p0

    .line 853
    .line 854
    check-cast v0, Lcom/apple/android/music/settings2/model/b$b$f;

    .line 855
    .line 856
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 857
    .line 858
    .line 859
    throw v11
.end method
