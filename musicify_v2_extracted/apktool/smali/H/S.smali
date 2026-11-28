.class public final LH/S;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LI/C0;Loi/l;LO0/i;LH/M0;LH/O0;Loi/p;LH0/h;Lz0/n;I)V
    .locals 19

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
    move-object/from16 v6, p5

    .line 8
    .line 9
    move-object/from16 v7, p6

    .line 10
    .line 11
    move/from16 v8, p8

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    const/4 v4, 0x1

    .line 15
    const v5, 0x72039c2f

    .line 16
    .line 17
    .line 18
    move-object/from16 v9, p7

    .line 19
    .line 20
    invoke-interface {v9, v5}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v13

    .line 24
    and-int/lit8 v5, v8, 0x6

    .line 25
    .line 26
    const/4 v9, 0x4

    .line 27
    if-nez v5, :cond_1

    .line 28
    .line 29
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_0

    .line 34
    .line 35
    move v5, v9

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v5, 0x2

    .line 38
    :goto_0
    or-int/2addr v5, v8

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v5, v8

    .line 41
    :goto_1
    and-int/lit8 v10, v8, 0x30

    .line 42
    .line 43
    if-nez v10, :cond_3

    .line 44
    .line 45
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v10

    .line 49
    if-eqz v10, :cond_2

    .line 50
    .line 51
    const/16 v10, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v10, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v5, v10

    .line 57
    :cond_3
    and-int/lit16 v10, v8, 0x180

    .line 58
    .line 59
    if-nez v10, :cond_5

    .line 60
    .line 61
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v10

    .line 65
    if-eqz v10, :cond_4

    .line 66
    .line 67
    const/16 v10, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v10, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v5, v10

    .line 73
    :cond_5
    and-int/lit16 v10, v8, 0xc00

    .line 74
    .line 75
    if-nez v10, :cond_7

    .line 76
    .line 77
    move-object/from16 v10, p3

    .line 78
    .line 79
    invoke-virtual {v13, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v11

    .line 83
    if-eqz v11, :cond_6

    .line 84
    .line 85
    const/16 v11, 0x800

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    const/16 v11, 0x400

    .line 89
    .line 90
    :goto_4
    or-int/2addr v5, v11

    .line 91
    goto :goto_5

    .line 92
    :cond_7
    move-object/from16 v10, p3

    .line 93
    .line 94
    :goto_5
    and-int/lit16 v11, v8, 0x6000

    .line 95
    .line 96
    if-nez v11, :cond_9

    .line 97
    .line 98
    move-object/from16 v11, p4

    .line 99
    .line 100
    invoke-virtual {v13, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v12

    .line 104
    if-eqz v12, :cond_8

    .line 105
    .line 106
    const/16 v12, 0x4000

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_8
    const/16 v12, 0x2000

    .line 110
    .line 111
    :goto_6
    or-int/2addr v5, v12

    .line 112
    goto :goto_7

    .line 113
    :cond_9
    move-object/from16 v11, p4

    .line 114
    .line 115
    :goto_7
    const/high16 v12, 0x30000

    .line 116
    .line 117
    and-int/2addr v12, v8

    .line 118
    if-nez v12, :cond_b

    .line 119
    .line 120
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v12

    .line 124
    if-eqz v12, :cond_a

    .line 125
    .line 126
    const/high16 v12, 0x20000

    .line 127
    .line 128
    goto :goto_8

    .line 129
    :cond_a
    const/high16 v12, 0x10000

    .line 130
    .line 131
    :goto_8
    or-int/2addr v5, v12

    .line 132
    :cond_b
    const/high16 v12, 0x180000

    .line 133
    .line 134
    or-int/2addr v5, v12

    .line 135
    const/high16 v12, 0xc00000

    .line 136
    .line 137
    and-int/2addr v12, v8

    .line 138
    if-nez v12, :cond_d

    .line 139
    .line 140
    invoke-virtual {v13, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v12

    .line 144
    if-eqz v12, :cond_c

    .line 145
    .line 146
    const/high16 v12, 0x800000

    .line 147
    .line 148
    goto :goto_9

    .line 149
    :cond_c
    const/high16 v12, 0x400000

    .line 150
    .line 151
    :goto_9
    or-int/2addr v5, v12

    .line 152
    :cond_d
    const v12, 0x492493

    .line 153
    .line 154
    .line 155
    and-int/2addr v12, v5

    .line 156
    const v14, 0x492492

    .line 157
    .line 158
    .line 159
    if-eq v12, v14, :cond_e

    .line 160
    .line 161
    move v12, v4

    .line 162
    goto :goto_a

    .line 163
    :cond_e
    move v12, v0

    .line 164
    :goto_a
    and-int/lit8 v14, v5, 0x1

    .line 165
    .line 166
    invoke-virtual {v13, v14, v12}, Lz0/q;->s(IZ)Z

    .line 167
    .line 168
    .line 169
    move-result v12

    .line 170
    if-eqz v12, :cond_2b

    .line 171
    .line 172
    iget-object v12, v1, LI/C0;->d:Lz0/C0;

    .line 173
    .line 174
    invoke-virtual {v12}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v12

    .line 178
    invoke-interface {v2, v12}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v12

    .line 182
    check-cast v12, Ljava/lang/Boolean;

    .line 183
    .line 184
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 185
    .line 186
    .line 187
    move-result v12

    .line 188
    const v14, -0x103b79ed

    .line 189
    .line 190
    .line 191
    iget-object v15, v1, LI/C0;->a:LI/b0;

    .line 192
    .line 193
    if-nez v12, :cond_10

    .line 194
    .line 195
    iget-object v12, v15, LI/b0;->b:Lz0/C0;

    .line 196
    .line 197
    invoke-virtual {v12}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v12

    .line 201
    invoke-interface {v2, v12}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v12

    .line 205
    check-cast v12, Ljava/lang/Boolean;

    .line 206
    .line 207
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 208
    .line 209
    .line 210
    move-result v12

    .line 211
    if-nez v12, :cond_10

    .line 212
    .line 213
    invoke-virtual {v1}, LI/C0;->f()Z

    .line 214
    .line 215
    .line 216
    move-result v12

    .line 217
    if-nez v12, :cond_10

    .line 218
    .line 219
    invoke-virtual {v1}, LI/C0;->c()Z

    .line 220
    .line 221
    .line 222
    move-result v12

    .line 223
    if-eqz v12, :cond_f

    .line 224
    .line 225
    goto :goto_b

    .line 226
    :cond_f
    invoke-virtual {v13, v14}, Lz0/q;->P(I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 230
    .line 231
    .line 232
    goto/16 :goto_18

    .line 233
    .line 234
    :cond_10
    :goto_b
    const v12, -0xdda5963

    .line 235
    .line 236
    .line 237
    invoke-virtual {v13, v12}, Lz0/q;->P(I)V

    .line 238
    .line 239
    .line 240
    and-int/lit8 v12, v5, 0xe

    .line 241
    .line 242
    or-int/lit8 v16, v12, 0x30

    .line 243
    .line 244
    and-int/lit8 v4, v16, 0xe

    .line 245
    .line 246
    xor-int/lit8 v14, v4, 0x6

    .line 247
    .line 248
    if-le v14, v9, :cond_11

    .line 249
    .line 250
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v14

    .line 254
    if-nez v14, :cond_12

    .line 255
    .line 256
    :cond_11
    and-int/lit8 v14, v16, 0x6

    .line 257
    .line 258
    if-ne v14, v9, :cond_13

    .line 259
    .line 260
    :cond_12
    const/4 v14, 0x1

    .line 261
    goto :goto_c

    .line 262
    :cond_13
    move v14, v0

    .line 263
    :goto_c
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v9

    .line 267
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 268
    .line 269
    if-nez v14, :cond_14

    .line 270
    .line 271
    if-ne v9, v0, :cond_15

    .line 272
    .line 273
    :cond_14
    iget-object v9, v15, LI/b0;->b:Lz0/C0;

    .line 274
    .line 275
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v9

    .line 279
    invoke-virtual {v13, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    :cond_15
    invoke-virtual {v1}, LI/C0;->f()Z

    .line 283
    .line 284
    .line 285
    move-result v14

    .line 286
    if-eqz v14, :cond_16

    .line 287
    .line 288
    iget-object v9, v15, LI/b0;->b:Lz0/C0;

    .line 289
    .line 290
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v9

    .line 294
    :cond_16
    const v14, 0x6defb3b0

    .line 295
    .line 296
    .line 297
    invoke-virtual {v13, v14}, Lz0/q;->P(I)V

    .line 298
    .line 299
    .line 300
    invoke-static {v1, v2, v9, v13}, LH/S;->h(LI/C0;Loi/l;Ljava/lang/Object;Lz0/n;)LH/m0;

    .line 301
    .line 302
    .line 303
    move-result-object v9

    .line 304
    const/4 v15, 0x0

    .line 305
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 306
    .line 307
    .line 308
    iget-object v15, v1, LI/C0;->d:Lz0/C0;

    .line 309
    .line 310
    invoke-virtual {v15}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v15

    .line 314
    invoke-virtual {v13, v14}, Lz0/q;->P(I)V

    .line 315
    .line 316
    .line 317
    invoke-static {v1, v2, v15, v13}, LH/S;->h(LI/C0;Loi/l;Ljava/lang/Object;Lz0/n;)LH/m0;

    .line 318
    .line 319
    .line 320
    move-result-object v14

    .line 321
    const/4 v15, 0x0

    .line 322
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 323
    .line 324
    .line 325
    or-int/lit16 v4, v4, 0xc00

    .line 326
    .line 327
    sget-object v15, LI/P0;->a:LI/H0;

    .line 328
    .line 329
    and-int/lit8 v15, v4, 0xe

    .line 330
    .line 331
    xor-int/lit8 v15, v15, 0x6

    .line 332
    .line 333
    const/4 v2, 0x4

    .line 334
    if-le v15, v2, :cond_17

    .line 335
    .line 336
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v16

    .line 340
    if-nez v16, :cond_18

    .line 341
    .line 342
    :cond_17
    move/from16 v17, v4

    .line 343
    .line 344
    goto :goto_d

    .line 345
    :cond_18
    move/from16 v17, v4

    .line 346
    .line 347
    goto :goto_e

    .line 348
    :goto_d
    and-int/lit8 v4, v17, 0x6

    .line 349
    .line 350
    if-ne v4, v2, :cond_19

    .line 351
    .line 352
    :goto_e
    const/4 v2, 0x1

    .line 353
    goto :goto_f

    .line 354
    :cond_19
    const/4 v2, 0x0

    .line 355
    :goto_f
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v4

    .line 359
    if-nez v2, :cond_1b

    .line 360
    .line 361
    if-ne v4, v0, :cond_1a

    .line 362
    .line 363
    goto :goto_10

    .line 364
    :cond_1a
    move/from16 v18, v5

    .line 365
    .line 366
    goto :goto_11

    .line 367
    :cond_1b
    :goto_10
    new-instance v4, LI/C0;

    .line 368
    .line 369
    new-instance v2, LI/b0;

    .line 370
    .line 371
    invoke-direct {v2, v9}, LI/b0;-><init>(Ljava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    move/from16 v18, v5

    .line 375
    .line 376
    new-instance v5, Ljava/lang/StringBuilder;

    .line 377
    .line 378
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 379
    .line 380
    .line 381
    iget-object v8, v1, LI/C0;->c:Ljava/lang/String;

    .line 382
    .line 383
    const-string v10, " > EnterExitTransition"

    .line 384
    .line 385
    invoke-static {v5, v8, v10}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v5

    .line 389
    invoke-direct {v4, v2, v1, v5}, LI/C0;-><init>(LI/b0;LI/C0;Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v13, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    :goto_11
    check-cast v4, LI/C0;

    .line 396
    .line 397
    const/4 v2, 0x4

    .line 398
    if-le v15, v2, :cond_1c

    .line 399
    .line 400
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v5

    .line 404
    if-nez v5, :cond_1d

    .line 405
    .line 406
    :cond_1c
    and-int/lit8 v5, v17, 0x6

    .line 407
    .line 408
    if-ne v5, v2, :cond_1e

    .line 409
    .line 410
    :cond_1d
    const/4 v2, 0x1

    .line 411
    goto :goto_12

    .line 412
    :cond_1e
    const/4 v2, 0x0

    .line 413
    :goto_12
    invoke-virtual {v13, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result v5

    .line 417
    or-int/2addr v2, v5

    .line 418
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v5

    .line 422
    if-nez v2, :cond_1f

    .line 423
    .line 424
    if-ne v5, v0, :cond_20

    .line 425
    .line 426
    :cond_1f
    new-instance v5, LI/F0;

    .line 427
    .line 428
    const/4 v15, 0x0

    .line 429
    invoke-direct {v5, v1, v15, v4}, LI/F0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v13, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 433
    .line 434
    .line 435
    :cond_20
    check-cast v5, Loi/l;

    .line 436
    .line 437
    invoke-static {v4, v5, v13}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v1}, LI/C0;->f()Z

    .line 441
    .line 442
    .line 443
    move-result v2

    .line 444
    if-eqz v2, :cond_21

    .line 445
    .line 446
    invoke-virtual {v4, v9, v14}, LI/C0;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 447
    .line 448
    .line 449
    goto :goto_13

    .line 450
    :cond_21
    invoke-virtual {v4, v14}, LI/C0;->j(Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 454
    .line 455
    iget-object v5, v4, LI/C0;->k:Lz0/C0;

    .line 456
    .line 457
    invoke-virtual {v5, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    :goto_13
    invoke-static {v6, v13}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 461
    .line 462
    .line 463
    move-result-object v2

    .line 464
    iget-object v5, v4, LI/C0;->a:LI/b0;

    .line 465
    .line 466
    iget-object v5, v5, LI/b0;->b:Lz0/C0;

    .line 467
    .line 468
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v5

    .line 472
    iget-object v8, v4, LI/C0;->d:Lz0/C0;

    .line 473
    .line 474
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v9

    .line 478
    invoke-interface {v6, v5, v9}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v5

    .line 482
    invoke-virtual {v13, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 483
    .line 484
    .line 485
    move-result v9

    .line 486
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    move-result v10

    .line 490
    or-int/2addr v9, v10

    .line 491
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v10

    .line 495
    if-nez v9, :cond_22

    .line 496
    .line 497
    if-ne v10, v0, :cond_23

    .line 498
    .line 499
    :cond_22
    new-instance v10, LH/C;

    .line 500
    .line 501
    const/4 v9, 0x0

    .line 502
    invoke-direct {v10, v4, v2, v9}, LH/C;-><init>(LI/C0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v13, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 506
    .line 507
    .line 508
    :cond_23
    check-cast v10, Loi/p;

    .line 509
    .line 510
    invoke-static {v5, v10, v13}, LC4/f;->i(Ljava/lang/Object;Loi/p;Lz0/n;)Lz0/t0;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    iget-object v5, v4, LI/C0;->a:LI/b0;

    .line 515
    .line 516
    iget-object v5, v5, LI/b0;->b:Lz0/C0;

    .line 517
    .line 518
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v5

    .line 522
    sget-object v9, LH/m0;->PostExit:LH/m0;

    .line 523
    .line 524
    if-ne v5, v9, :cond_25

    .line 525
    .line 526
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v5

    .line 530
    if-ne v5, v9, :cond_25

    .line 531
    .line 532
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v2

    .line 536
    check-cast v2, Ljava/lang/Boolean;

    .line 537
    .line 538
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 539
    .line 540
    .line 541
    move-result v2

    .line 542
    if-nez v2, :cond_24

    .line 543
    .line 544
    goto :goto_14

    .line 545
    :cond_24
    const v2, -0x103b79ed

    .line 546
    .line 547
    .line 548
    invoke-virtual {v13, v2}, Lz0/q;->P(I)V

    .line 549
    .line 550
    .line 551
    const/4 v15, 0x0

    .line 552
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 553
    .line 554
    .line 555
    const/4 v15, 0x0

    .line 556
    goto/16 :goto_17

    .line 557
    .line 558
    :cond_25
    :goto_14
    const v2, -0xdcaa1ed

    .line 559
    .line 560
    .line 561
    invoke-virtual {v13, v2}, Lz0/q;->P(I)V

    .line 562
    .line 563
    .line 564
    const/4 v2, 0x4

    .line 565
    if-ne v12, v2, :cond_26

    .line 566
    .line 567
    const/4 v2, 0x1

    .line 568
    goto :goto_15

    .line 569
    :cond_26
    const/4 v2, 0x0

    .line 570
    :goto_15
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v5

    .line 574
    if-nez v2, :cond_27

    .line 575
    .line 576
    if-ne v5, v0, :cond_28

    .line 577
    .line 578
    :cond_27
    new-instance v5, LH/V;

    .line 579
    .line 580
    invoke-direct {v5, v4}, LH/V;-><init>(LI/C0;)V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v13, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 584
    .line 585
    .line 586
    :cond_28
    check-cast v5, LH/V;

    .line 587
    .line 588
    shr-int/lit8 v2, v18, 0x6

    .line 589
    .line 590
    and-int/lit8 v8, v2, 0x70

    .line 591
    .line 592
    or-int/lit16 v8, v8, 0x6000

    .line 593
    .line 594
    and-int/lit16 v2, v2, 0x380

    .line 595
    .line 596
    or-int v14, v8, v2

    .line 597
    .line 598
    const-string v12, "Built-in"

    .line 599
    .line 600
    move-object/from16 v10, p3

    .line 601
    .line 602
    move-object v9, v4

    .line 603
    invoke-static/range {v9 .. v14}, LH/p0;->a(LI/C0;LH/M0;LH/O0;Ljava/lang/String;Lz0/n;I)LO0/i;

    .line 604
    .line 605
    .line 606
    move-result-object v2

    .line 607
    const v4, -0x7169e9

    .line 608
    .line 609
    .line 610
    invoke-virtual {v13, v4}, Lz0/q;->P(I)V

    .line 611
    .line 612
    .line 613
    const/4 v15, 0x0

    .line 614
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 615
    .line 616
    .line 617
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 618
    .line 619
    invoke-interface {v2, v4}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 620
    .line 621
    .line 622
    move-result-object v2

    .line 623
    invoke-interface {v3, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 624
    .line 625
    .line 626
    move-result-object v2

    .line 627
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 628
    .line 629
    .line 630
    move-result-object v4

    .line 631
    if-ne v4, v0, :cond_29

    .line 632
    .line 633
    new-instance v4, LH/A;

    .line 634
    .line 635
    invoke-direct {v4, v5}, LH/A;-><init>(LH/V;)V

    .line 636
    .line 637
    .line 638
    invoke-virtual {v13, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 639
    .line 640
    .line 641
    :cond_29
    check-cast v4, LH/A;

    .line 642
    .line 643
    iget-wide v8, v13, Lz0/q;->T:J

    .line 644
    .line 645
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 646
    .line 647
    .line 648
    move-result v0

    .line 649
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 650
    .line 651
    .line 652
    move-result-object v8

    .line 653
    invoke-static {v2, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 654
    .line 655
    .line 656
    move-result-object v2

    .line 657
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 658
    .line 659
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 660
    .line 661
    .line 662
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 663
    .line 664
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 665
    .line 666
    .line 667
    iget-boolean v10, v13, Lz0/q;->S:Z

    .line 668
    .line 669
    if-eqz v10, :cond_2a

    .line 670
    .line 671
    invoke-virtual {v13, v9}, Lz0/q;->H(Loi/a;)V

    .line 672
    .line 673
    .line 674
    goto :goto_16

    .line 675
    :cond_2a
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 676
    .line 677
    .line 678
    :goto_16
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 679
    .line 680
    invoke-static {v4, v9, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 681
    .line 682
    .line 683
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 684
    .line 685
    invoke-static {v8, v4, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 686
    .line 687
    .line 688
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 689
    .line 690
    .line 691
    move-result-object v0

    .line 692
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 693
    .line 694
    invoke-static {v13, v0, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 695
    .line 696
    .line 697
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 698
    .line 699
    invoke-static {v13, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 700
    .line 701
    .line 702
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 703
    .line 704
    invoke-static {v2, v0, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 705
    .line 706
    .line 707
    shr-int/lit8 v0, v18, 0x12

    .line 708
    .line 709
    and-int/lit8 v0, v0, 0x70

    .line 710
    .line 711
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    invoke-virtual {v7, v5, v13, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 716
    .line 717
    .line 718
    const/4 v0, 0x1

    .line 719
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 720
    .line 721
    .line 722
    const/4 v15, 0x0

    .line 723
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 724
    .line 725
    .line 726
    :goto_17
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 727
    .line 728
    .line 729
    goto :goto_18

    .line 730
    :cond_2b
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 731
    .line 732
    .line 733
    :goto_18
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 734
    .line 735
    .line 736
    move-result-object v9

    .line 737
    if-eqz v9, :cond_2c

    .line 738
    .line 739
    new-instance v0, LH/B;

    .line 740
    .line 741
    move-object/from16 v2, p1

    .line 742
    .line 743
    move-object/from16 v4, p3

    .line 744
    .line 745
    move-object/from16 v5, p4

    .line 746
    .line 747
    move/from16 v8, p8

    .line 748
    .line 749
    invoke-direct/range {v0 .. v8}, LH/B;-><init>(LI/C0;Loi/l;LO0/i;LH/M0;LH/O0;Loi/p;LH0/h;I)V

    .line 750
    .line 751
    .line 752
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 753
    .line 754
    :cond_2c
    return-void
.end method

.method public static final b(LI/b0;LO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v7, p7

    .line 4
    .line 5
    const v0, 0x272964f3

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p6

    .line 9
    .line 10
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v14

    .line 14
    and-int/lit8 v0, v7, 0x6

    .line 15
    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    and-int/lit8 v0, v7, 0x8

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v14, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    :goto_0
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v0, 0x2

    .line 36
    :goto_1
    or-int/2addr v0, v7

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v0, v7

    .line 39
    :goto_2
    or-int/lit8 v0, v0, 0x30

    .line 40
    .line 41
    and-int/lit16 v2, v7, 0x180

    .line 42
    .line 43
    move-object/from16 v11, p2

    .line 44
    .line 45
    if-nez v2, :cond_4

    .line 46
    .line 47
    invoke-virtual {v14, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_3

    .line 52
    .line 53
    const/16 v2, 0x100

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_3
    const/16 v2, 0x80

    .line 57
    .line 58
    :goto_3
    or-int/2addr v0, v2

    .line 59
    :cond_4
    and-int/lit16 v2, v7, 0xc00

    .line 60
    .line 61
    move-object/from16 v12, p3

    .line 62
    .line 63
    if-nez v2, :cond_6

    .line 64
    .line 65
    invoke-virtual {v14, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_5

    .line 70
    .line 71
    const/16 v2, 0x800

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    const/16 v2, 0x400

    .line 75
    .line 76
    :goto_4
    or-int/2addr v0, v2

    .line 77
    :cond_6
    or-int/lit16 v0, v0, 0x6000

    .line 78
    .line 79
    const/high16 v2, 0x30000

    .line 80
    .line 81
    and-int/2addr v2, v7

    .line 82
    move-object/from16 v13, p5

    .line 83
    .line 84
    if-nez v2, :cond_8

    .line 85
    .line 86
    invoke-virtual {v14, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_7

    .line 91
    .line 92
    const/high16 v2, 0x20000

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_7
    const/high16 v2, 0x10000

    .line 96
    .line 97
    :goto_5
    or-int/2addr v0, v2

    .line 98
    :cond_8
    const v2, 0x12493

    .line 99
    .line 100
    .line 101
    and-int/2addr v2, v0

    .line 102
    const v3, 0x12492

    .line 103
    .line 104
    .line 105
    if-eq v2, v3, :cond_9

    .line 106
    .line 107
    const/4 v2, 0x1

    .line 108
    goto :goto_6

    .line 109
    :cond_9
    const/4 v2, 0x0

    .line 110
    :goto_6
    and-int/lit8 v3, v0, 0x1

    .line 111
    .line 112
    invoke-virtual {v14, v3, v2}, Lz0/q;->s(IZ)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-eqz v2, :cond_b

    .line 117
    .line 118
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 119
    .line 120
    and-int/lit8 v2, v0, 0xe

    .line 121
    .line 122
    shr-int/lit8 v3, v0, 0x9

    .line 123
    .line 124
    and-int/lit8 v3, v3, 0x70

    .line 125
    .line 126
    or-int/2addr v2, v3

    .line 127
    const-string v3, "AnimatedVisibility"

    .line 128
    .line 129
    invoke-static {v1, v3, v14, v2}, LI/P0;->d(LI/b0;Ljava/lang/String;Lz0/n;I)LI/C0;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 138
    .line 139
    if-ne v2, v4, :cond_a

    .line 140
    .line 141
    sget-object v2, LH/L;->a:LH/L;

    .line 142
    .line 143
    invoke-virtual {v14, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_a
    move-object v9, v2

    .line 147
    check-cast v9, Loi/l;

    .line 148
    .line 149
    shl-int/lit8 v2, v0, 0x3

    .line 150
    .line 151
    and-int/lit16 v4, v2, 0x380

    .line 152
    .line 153
    or-int/lit8 v4, v4, 0x30

    .line 154
    .line 155
    and-int/lit16 v5, v2, 0x1c00

    .line 156
    .line 157
    or-int/2addr v4, v5

    .line 158
    const v5, 0xe000

    .line 159
    .line 160
    .line 161
    and-int/2addr v2, v5

    .line 162
    or-int/2addr v2, v4

    .line 163
    const/high16 v4, 0x70000

    .line 164
    .line 165
    and-int/2addr v0, v4

    .line 166
    or-int v15, v2, v0

    .line 167
    .line 168
    invoke-static/range {v8 .. v15}, LH/S;->g(LI/C0;Loi/l;LO0/i;LH/N0;LH/P0;LH0/h;Lz0/n;I)V

    .line 169
    .line 170
    .line 171
    move-object v5, v3

    .line 172
    move-object v2, v10

    .line 173
    goto :goto_7

    .line 174
    :cond_b
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 175
    .line 176
    .line 177
    move-object/from16 v2, p1

    .line 178
    .line 179
    move-object/from16 v5, p4

    .line 180
    .line 181
    :goto_7
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    if-eqz v8, :cond_c

    .line 186
    .line 187
    new-instance v0, LH/M;

    .line 188
    .line 189
    move-object/from16 v3, p2

    .line 190
    .line 191
    move-object/from16 v4, p3

    .line 192
    .line 193
    move-object/from16 v6, p5

    .line 194
    .line 195
    invoke-direct/range {v0 .. v7}, LH/M;-><init>(LI/b0;LO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;I)V

    .line 196
    .line 197
    .line 198
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 199
    .line 200
    :cond_c
    return-void
.end method

.method public static final c(ZLO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;I)V
    .locals 16

    .line 1
    const v0, 0xdf36d93

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p6

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v7

    .line 10
    move/from16 v9, p0

    .line 11
    .line 12
    invoke-virtual {v7, v9}, Lz0/q;->c(Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/16 v0, 0x20

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/16 v0, 0x10

    .line 22
    .line 23
    :goto_0
    or-int v0, p7, v0

    .line 24
    .line 25
    const v1, 0x30180

    .line 26
    .line 27
    .line 28
    or-int/2addr v0, v1

    .line 29
    const v1, 0x92491

    .line 30
    .line 31
    .line 32
    and-int/2addr v1, v0

    .line 33
    const v2, 0x92490

    .line 34
    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    if-eq v1, v2, :cond_1

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v1, v3

    .line 42
    :goto_1
    and-int/lit8 v2, v0, 0x1

    .line 43
    .line 44
    invoke-virtual {v7, v2, v1}, Lz0/q;->s(IZ)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 51
    .line 52
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    shr-int/lit8 v0, v0, 0x3

    .line 57
    .line 58
    and-int/lit8 v0, v0, 0xe

    .line 59
    .line 60
    or-int/lit8 v0, v0, 0x30

    .line 61
    .line 62
    const-string v10, "AnimatedVisibility"

    .line 63
    .line 64
    invoke-static {v2, v10, v7, v0, v3}, LI/P0;->e(Ljava/lang/Object;Ljava/lang/String;Lz0/n;II)LI/C0;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 73
    .line 74
    if-ne v2, v3, :cond_2

    .line 75
    .line 76
    sget-object v2, LH/H;->a:LH/H;

    .line 77
    .line 78
    invoke-virtual {v7, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    check-cast v2, Loi/l;

    .line 82
    .line 83
    const v8, 0x36db0

    .line 84
    .line 85
    .line 86
    move-object/from16 v4, p2

    .line 87
    .line 88
    move-object/from16 v5, p3

    .line 89
    .line 90
    move-object/from16 v6, p5

    .line 91
    .line 92
    move-object v3, v1

    .line 93
    move-object v1, v0

    .line 94
    invoke-static/range {v1 .. v8}, LH/S;->g(LI/C0;Loi/l;LO0/i;LH/N0;LH/P0;LH0/h;Lz0/n;I)V

    .line 95
    .line 96
    .line 97
    move-object v13, v10

    .line 98
    move-object v10, v3

    .line 99
    goto :goto_2

    .line 100
    :cond_3
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 101
    .line 102
    .line 103
    move-object/from16 v10, p1

    .line 104
    .line 105
    move-object/from16 v13, p4

    .line 106
    .line 107
    :goto_2
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    if-eqz v0, :cond_4

    .line 112
    .line 113
    new-instance v8, LH/I;

    .line 114
    .line 115
    move-object/from16 v11, p2

    .line 116
    .line 117
    move-object/from16 v12, p3

    .line 118
    .line 119
    move-object/from16 v14, p5

    .line 120
    .line 121
    move/from16 v15, p7

    .line 122
    .line 123
    invoke-direct/range {v8 .. v15}, LH/I;-><init>(ZLO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;I)V

    .line 124
    .line 125
    .line 126
    iput-object v8, v0, Lz0/S0;->d:Loi/p;

    .line 127
    .line 128
    :cond_4
    return-void
.end method

.method public static final d(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V
    .locals 16

    .line 1
    move/from16 v7, p7

    .line 2
    .line 3
    const v0, -0x5659dfc5

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p6

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v14

    .line 12
    and-int/lit8 v0, v7, 0x6

    .line 13
    .line 14
    move/from16 v1, p0

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v14, v1}, Lz0/q;->c(Z)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int/2addr v0, v7

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v0, v7

    .line 30
    :goto_1
    and-int/lit8 v2, p8, 0x2

    .line 31
    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    or-int/lit8 v0, v0, 0x30

    .line 35
    .line 36
    :cond_2
    move-object/from16 v3, p1

    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v3, v7, 0x30

    .line 40
    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    move-object/from16 v3, p1

    .line 44
    .line 45
    invoke-virtual {v14, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_4

    .line 50
    .line 51
    const/16 v4, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v4, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v0, v4

    .line 57
    :goto_3
    and-int/lit16 v4, v7, 0x180

    .line 58
    .line 59
    move-object/from16 v11, p2

    .line 60
    .line 61
    if-nez v4, :cond_6

    .line 62
    .line 63
    invoke-virtual {v14, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_5

    .line 68
    .line 69
    const/16 v4, 0x100

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_5
    const/16 v4, 0x80

    .line 73
    .line 74
    :goto_4
    or-int/2addr v0, v4

    .line 75
    :cond_6
    and-int/lit16 v4, v7, 0xc00

    .line 76
    .line 77
    move-object/from16 v12, p3

    .line 78
    .line 79
    if-nez v4, :cond_8

    .line 80
    .line 81
    invoke-virtual {v14, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_7

    .line 86
    .line 87
    const/16 v4, 0x800

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_7
    const/16 v4, 0x400

    .line 91
    .line 92
    :goto_5
    or-int/2addr v0, v4

    .line 93
    :cond_8
    or-int/lit16 v0, v0, 0x6000

    .line 94
    .line 95
    const/high16 v4, 0x30000

    .line 96
    .line 97
    and-int/2addr v4, v7

    .line 98
    move-object/from16 v13, p5

    .line 99
    .line 100
    if-nez v4, :cond_a

    .line 101
    .line 102
    invoke-virtual {v14, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-eqz v4, :cond_9

    .line 107
    .line 108
    const/high16 v4, 0x20000

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_9
    const/high16 v4, 0x10000

    .line 112
    .line 113
    :goto_6
    or-int/2addr v0, v4

    .line 114
    :cond_a
    const v4, 0x12493

    .line 115
    .line 116
    .line 117
    and-int/2addr v4, v0

    .line 118
    const v5, 0x12492

    .line 119
    .line 120
    .line 121
    const/4 v6, 0x0

    .line 122
    if-eq v4, v5, :cond_b

    .line 123
    .line 124
    const/4 v4, 0x1

    .line 125
    goto :goto_7

    .line 126
    :cond_b
    move v4, v6

    .line 127
    :goto_7
    and-int/lit8 v5, v0, 0x1

    .line 128
    .line 129
    invoke-virtual {v14, v5, v4}, Lz0/q;->s(IZ)Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-eqz v4, :cond_e

    .line 134
    .line 135
    if-eqz v2, :cond_c

    .line 136
    .line 137
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 138
    .line 139
    move-object v10, v2

    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object v10, v3

    .line 142
    :goto_8
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    and-int/lit8 v3, v0, 0xe

    .line 147
    .line 148
    shr-int/lit8 v4, v0, 0x9

    .line 149
    .line 150
    and-int/lit8 v4, v4, 0x70

    .line 151
    .line 152
    or-int/2addr v3, v4

    .line 153
    const-string v4, "AnimatedVisibility"

    .line 154
    .line 155
    invoke-static {v2, v4, v14, v3, v6}, LI/P0;->e(Ljava/lang/Object;Ljava/lang/String;Lz0/n;II)LI/C0;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 164
    .line 165
    if-ne v2, v3, :cond_d

    .line 166
    .line 167
    sget-object v2, LH/D;->a:LH/D;

    .line 168
    .line 169
    invoke-virtual {v14, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    :cond_d
    move-object v9, v2

    .line 173
    check-cast v9, Loi/l;

    .line 174
    .line 175
    shl-int/lit8 v2, v0, 0x3

    .line 176
    .line 177
    and-int/lit16 v3, v2, 0x380

    .line 178
    .line 179
    or-int/lit8 v3, v3, 0x30

    .line 180
    .line 181
    and-int/lit16 v5, v2, 0x1c00

    .line 182
    .line 183
    or-int/2addr v3, v5

    .line 184
    const v5, 0xe000

    .line 185
    .line 186
    .line 187
    and-int/2addr v2, v5

    .line 188
    or-int/2addr v2, v3

    .line 189
    const/high16 v3, 0x70000

    .line 190
    .line 191
    and-int/2addr v0, v3

    .line 192
    or-int v15, v2, v0

    .line 193
    .line 194
    invoke-static/range {v8 .. v15}, LH/S;->g(LI/C0;Loi/l;LO0/i;LH/N0;LH/P0;LH0/h;Lz0/n;I)V

    .line 195
    .line 196
    .line 197
    move-object v5, v4

    .line 198
    move-object v2, v10

    .line 199
    goto :goto_9

    .line 200
    :cond_e
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 201
    .line 202
    .line 203
    move-object/from16 v5, p4

    .line 204
    .line 205
    move-object v2, v3

    .line 206
    :goto_9
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 207
    .line 208
    .line 209
    move-result-object v9

    .line 210
    if-eqz v9, :cond_f

    .line 211
    .line 212
    new-instance v0, LH/G;

    .line 213
    .line 214
    move-object/from16 v3, p2

    .line 215
    .line 216
    move-object/from16 v4, p3

    .line 217
    .line 218
    move-object/from16 v6, p5

    .line 219
    .line 220
    move/from16 v8, p8

    .line 221
    .line 222
    invoke-direct/range {v0 .. v8}, LH/G;-><init>(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;II)V

    .line 223
    .line 224
    .line 225
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 226
    .line 227
    :cond_f
    return-void
.end method

.method public static final e(LI/b0;LO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;I)V
    .locals 11

    .line 1
    const v0, -0x49d6a37d

    .line 2
    .line 3
    .line 4
    move-object/from16 v2, p6

    .line 5
    .line 6
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v8

    .line 10
    invoke-virtual {v8, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/16 v0, 0x20

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/16 v0, 0x10

    .line 20
    .line 21
    :goto_0
    or-int v0, p7, v0

    .line 22
    .line 23
    or-int/lit16 v0, v0, 0x180

    .line 24
    .line 25
    invoke-virtual {v8, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    const/16 v2, 0x800

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v2, 0x400

    .line 35
    .line 36
    :goto_1
    or-int/2addr v0, v2

    .line 37
    invoke-virtual {v8, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    const/16 v2, 0x4000

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v2, 0x2000

    .line 47
    .line 48
    :goto_2
    or-int/2addr v0, v2

    .line 49
    const/high16 v2, 0x30000

    .line 50
    .line 51
    or-int/2addr v0, v2

    .line 52
    const v5, 0x92491

    .line 53
    .line 54
    .line 55
    and-int/2addr v5, v0

    .line 56
    const v6, 0x92490

    .line 57
    .line 58
    .line 59
    if-eq v5, v6, :cond_3

    .line 60
    .line 61
    const/4 v5, 0x1

    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/4 v5, 0x0

    .line 64
    :goto_3
    and-int/lit8 v6, v0, 0x1

    .line 65
    .line 66
    invoke-virtual {v8, v6, v5}, Lz0/q;->s(IZ)Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    if-eqz v5, :cond_5

    .line 71
    .line 72
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 73
    .line 74
    shr-int/lit8 v5, v0, 0x3

    .line 75
    .line 76
    and-int/lit8 v5, v5, 0xe

    .line 77
    .line 78
    or-int/lit8 v5, v5, 0x30

    .line 79
    .line 80
    const-string v10, "AnimatedVisibility"

    .line 81
    .line 82
    invoke-static {p0, v10, v8, v5}, LI/P0;->d(LI/b0;Ljava/lang/String;Lz0/n;I)LI/C0;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 91
    .line 92
    if-ne v6, v7, :cond_4

    .line 93
    .line 94
    sget-object v6, LH/E;->a:LH/E;

    .line 95
    .line 96
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    check-cast v6, Loi/l;

    .line 100
    .line 101
    and-int/lit16 v7, v0, 0x1c00

    .line 102
    .line 103
    const/16 v9, 0x1b0

    .line 104
    .line 105
    or-int/2addr v7, v9

    .line 106
    const v9, 0xe000

    .line 107
    .line 108
    .line 109
    and-int/2addr v0, v9

    .line 110
    or-int/2addr v0, v7

    .line 111
    or-int v9, v0, v2

    .line 112
    .line 113
    move-object/from16 v7, p5

    .line 114
    .line 115
    move-object v2, v5

    .line 116
    move-object v3, v6

    .line 117
    move-object v5, p2

    .line 118
    move-object v6, p3

    .line 119
    invoke-static/range {v2 .. v9}, LH/S;->g(LI/C0;Loi/l;LO0/i;LH/N0;LH/P0;LH0/h;Lz0/n;I)V

    .line 120
    .line 121
    .line 122
    move-object v2, v4

    .line 123
    move-object v5, v10

    .line 124
    goto :goto_4

    .line 125
    :cond_5
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 126
    .line 127
    .line 128
    move-object v2, p1

    .line 129
    move-object v5, p4

    .line 130
    :goto_4
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    if-eqz v8, :cond_6

    .line 135
    .line 136
    new-instance v0, LH/F;

    .line 137
    .line 138
    move-object v1, p0

    .line 139
    move-object v3, p2

    .line 140
    move-object v4, p3

    .line 141
    move-object/from16 v6, p5

    .line 142
    .line 143
    move/from16 v7, p7

    .line 144
    .line 145
    invoke-direct/range {v0 .. v7}, LH/F;-><init>(LI/b0;LO0/i$a;LH/N0;LH/P0;Ljava/lang/String;LH0/h;I)V

    .line 146
    .line 147
    .line 148
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 149
    .line 150
    :cond_6
    return-void
.end method

.method public static final f(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V
    .locals 16

    .line 1
    move/from16 v7, p7

    .line 2
    .line 3
    const v0, 0x6b47faab

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p6

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v14

    .line 12
    move/from16 v1, p0

    .line 13
    .line 14
    invoke-virtual {v14, v1}, Lz0/q;->c(Z)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/16 v0, 0x20

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 v0, 0x10

    .line 24
    .line 25
    :goto_0
    or-int/2addr v0, v7

    .line 26
    and-int/lit8 v2, p8, 0x2

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    or-int/lit16 v0, v0, 0x180

    .line 31
    .line 32
    move-object/from16 v3, p1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    move-object/from16 v3, p1

    .line 36
    .line 37
    invoke-virtual {v14, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    const/16 v4, 0x100

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const/16 v4, 0x80

    .line 47
    .line 48
    :goto_1
    or-int/2addr v0, v4

    .line 49
    :goto_2
    and-int/lit16 v4, v7, 0xc00

    .line 50
    .line 51
    move-object/from16 v11, p2

    .line 52
    .line 53
    if-nez v4, :cond_4

    .line 54
    .line 55
    invoke-virtual {v14, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_3

    .line 60
    .line 61
    const/16 v4, 0x800

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v4, 0x400

    .line 65
    .line 66
    :goto_3
    or-int/2addr v0, v4

    .line 67
    :cond_4
    and-int/lit16 v4, v7, 0x6000

    .line 68
    .line 69
    move-object/from16 v12, p3

    .line 70
    .line 71
    if-nez v4, :cond_6

    .line 72
    .line 73
    invoke-virtual {v14, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-eqz v4, :cond_5

    .line 78
    .line 79
    const/16 v4, 0x4000

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_5
    const/16 v4, 0x2000

    .line 83
    .line 84
    :goto_4
    or-int/2addr v0, v4

    .line 85
    :cond_6
    const/high16 v4, 0x30000

    .line 86
    .line 87
    or-int/2addr v0, v4

    .line 88
    const v5, 0x92491

    .line 89
    .line 90
    .line 91
    and-int/2addr v5, v0

    .line 92
    const v6, 0x92490

    .line 93
    .line 94
    .line 95
    const/4 v8, 0x0

    .line 96
    if-eq v5, v6, :cond_7

    .line 97
    .line 98
    const/4 v5, 0x1

    .line 99
    goto :goto_5

    .line 100
    :cond_7
    move v5, v8

    .line 101
    :goto_5
    and-int/lit8 v6, v0, 0x1

    .line 102
    .line 103
    invoke-virtual {v14, v6, v5}, Lz0/q;->s(IZ)Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    if-eqz v5, :cond_a

    .line 108
    .line 109
    if-eqz v2, :cond_8

    .line 110
    .line 111
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 112
    .line 113
    move-object v10, v2

    .line 114
    goto :goto_6

    .line 115
    :cond_8
    move-object v10, v3

    .line 116
    :goto_6
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    shr-int/lit8 v3, v0, 0x3

    .line 121
    .line 122
    and-int/lit8 v3, v3, 0xe

    .line 123
    .line 124
    or-int/lit8 v3, v3, 0x30

    .line 125
    .line 126
    const-string v5, "AnimatedVisibility"

    .line 127
    .line 128
    invoke-static {v2, v5, v14, v3, v8}, LI/P0;->e(Ljava/lang/Object;Ljava/lang/String;Lz0/n;II)LI/C0;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 137
    .line 138
    if-ne v2, v3, :cond_9

    .line 139
    .line 140
    sget-object v2, LH/J;->a:LH/J;

    .line 141
    .line 142
    invoke-virtual {v14, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    :cond_9
    move-object v9, v2

    .line 146
    check-cast v9, Loi/l;

    .line 147
    .line 148
    and-int/lit16 v2, v0, 0x380

    .line 149
    .line 150
    or-int/lit8 v2, v2, 0x30

    .line 151
    .line 152
    and-int/lit16 v3, v0, 0x1c00

    .line 153
    .line 154
    or-int/2addr v2, v3

    .line 155
    const v3, 0xe000

    .line 156
    .line 157
    .line 158
    and-int/2addr v0, v3

    .line 159
    or-int/2addr v0, v2

    .line 160
    or-int v15, v0, v4

    .line 161
    .line 162
    move-object/from16 v13, p5

    .line 163
    .line 164
    invoke-static/range {v8 .. v15}, LH/S;->g(LI/C0;Loi/l;LO0/i;LH/N0;LH/P0;LH0/h;Lz0/n;I)V

    .line 165
    .line 166
    .line 167
    move-object v2, v10

    .line 168
    goto :goto_7

    .line 169
    :cond_a
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 170
    .line 171
    .line 172
    move-object/from16 v5, p4

    .line 173
    .line 174
    move-object v2, v3

    .line 175
    :goto_7
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    if-eqz v9, :cond_b

    .line 180
    .line 181
    new-instance v0, LH/K;

    .line 182
    .line 183
    move-object/from16 v3, p2

    .line 184
    .line 185
    move-object/from16 v4, p3

    .line 186
    .line 187
    move-object/from16 v6, p5

    .line 188
    .line 189
    move/from16 v8, p8

    .line 190
    .line 191
    invoke-direct/range {v0 .. v8}, LH/K;-><init>(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;II)V

    .line 192
    .line 193
    .line 194
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 195
    .line 196
    :cond_b
    return-void
.end method

.method public static final g(LI/C0;Loi/l;LO0/i;LH/N0;LH/P0;LH0/h;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    move/from16 v10, p7

    .line 8
    .line 9
    const v2, 0x65b46798

    .line 10
    .line 11
    .line 12
    move-object/from16 v3, p6

    .line 13
    .line 14
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v7

    .line 18
    and-int/lit8 v2, v10, 0x6

    .line 19
    .line 20
    const/4 v3, 0x4

    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    move v2, v3

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v2, 0x2

    .line 32
    :goto_0
    or-int/2addr v2, v10

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v2, v10

    .line 35
    :goto_1
    and-int/lit8 v4, v10, 0x30

    .line 36
    .line 37
    const/16 v5, 0x20

    .line 38
    .line 39
    if-nez v4, :cond_3

    .line 40
    .line 41
    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_2

    .line 46
    .line 47
    move v4, v5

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
    :cond_3
    and-int/lit16 v4, v10, 0x180

    .line 53
    .line 54
    if-nez v4, :cond_5

    .line 55
    .line 56
    invoke-virtual {v7, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_4

    .line 61
    .line 62
    const/16 v4, 0x100

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v4, 0x80

    .line 66
    .line 67
    :goto_3
    or-int/2addr v2, v4

    .line 68
    :cond_5
    and-int/lit16 v4, v10, 0xc00

    .line 69
    .line 70
    if-nez v4, :cond_7

    .line 71
    .line 72
    move-object/from16 v4, p3

    .line 73
    .line 74
    invoke-virtual {v7, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    if-eqz v6, :cond_6

    .line 79
    .line 80
    const/16 v6, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v6, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v2, v6

    .line 86
    goto :goto_5

    .line 87
    :cond_7
    move-object/from16 v4, p3

    .line 88
    .line 89
    :goto_5
    and-int/lit16 v6, v10, 0x6000

    .line 90
    .line 91
    if-nez v6, :cond_9

    .line 92
    .line 93
    move-object/from16 v6, p4

    .line 94
    .line 95
    invoke-virtual {v7, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    if-eqz v8, :cond_8

    .line 100
    .line 101
    const/16 v8, 0x4000

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_8
    const/16 v8, 0x2000

    .line 105
    .line 106
    :goto_6
    or-int/2addr v2, v8

    .line 107
    goto :goto_7

    .line 108
    :cond_9
    move-object/from16 v6, p4

    .line 109
    .line 110
    :goto_7
    const/high16 v8, 0x30000

    .line 111
    .line 112
    and-int v11, v10, v8

    .line 113
    .line 114
    if-nez v11, :cond_b

    .line 115
    .line 116
    move-object/from16 v11, p5

    .line 117
    .line 118
    invoke-virtual {v7, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v12

    .line 122
    if-eqz v12, :cond_a

    .line 123
    .line 124
    const/high16 v12, 0x20000

    .line 125
    .line 126
    goto :goto_8

    .line 127
    :cond_a
    const/high16 v12, 0x10000

    .line 128
    .line 129
    :goto_8
    or-int/2addr v2, v12

    .line 130
    goto :goto_9

    .line 131
    :cond_b
    move-object/from16 v11, p5

    .line 132
    .line 133
    :goto_9
    const v12, 0x12493

    .line 134
    .line 135
    .line 136
    and-int/2addr v12, v2

    .line 137
    const/4 v13, 0x1

    .line 138
    const v14, 0x12492

    .line 139
    .line 140
    .line 141
    const/4 v15, 0x0

    .line 142
    if-eq v12, v14, :cond_c

    .line 143
    .line 144
    move v12, v13

    .line 145
    goto :goto_a

    .line 146
    :cond_c
    move v12, v15

    .line 147
    :goto_a
    and-int/lit8 v14, v2, 0x1

    .line 148
    .line 149
    invoke-virtual {v7, v14, v12}, Lz0/q;->s(IZ)Z

    .line 150
    .line 151
    .line 152
    move-result v12

    .line 153
    if-eqz v12, :cond_12

    .line 154
    .line 155
    and-int/lit8 v12, v2, 0x70

    .line 156
    .line 157
    if-ne v12, v5, :cond_d

    .line 158
    .line 159
    move v5, v13

    .line 160
    goto :goto_b

    .line 161
    :cond_d
    move v5, v15

    .line 162
    :goto_b
    and-int/lit8 v14, v2, 0xe

    .line 163
    .line 164
    if-ne v14, v3, :cond_e

    .line 165
    .line 166
    goto :goto_c

    .line 167
    :cond_e
    move v13, v15

    .line 168
    :goto_c
    or-int v3, v5, v13

    .line 169
    .line 170
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 175
    .line 176
    if-nez v3, :cond_f

    .line 177
    .line 178
    if-ne v5, v13, :cond_10

    .line 179
    .line 180
    :cond_f
    new-instance v5, LH/O;

    .line 181
    .line 182
    invoke-direct {v5, v1, v0}, LH/O;-><init>(Loi/l;LI/C0;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v7, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :cond_10
    check-cast v5, Loi/q;

    .line 189
    .line 190
    invoke-static {v9, v5}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    if-ne v5, v13, :cond_11

    .line 199
    .line 200
    sget-object v5, LH/P;->a:LH/P;

    .line 201
    .line 202
    invoke-virtual {v7, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_11
    check-cast v5, Loi/p;

    .line 206
    .line 207
    or-int/2addr v8, v14

    .line 208
    or-int/2addr v8, v12

    .line 209
    and-int/lit16 v12, v2, 0x1c00

    .line 210
    .line 211
    or-int/2addr v8, v12

    .line 212
    const v12, 0xe000

    .line 213
    .line 214
    .line 215
    and-int/2addr v12, v2

    .line 216
    or-int/2addr v8, v12

    .line 217
    const/high16 v12, 0x1c00000

    .line 218
    .line 219
    shl-int/lit8 v2, v2, 0x6

    .line 220
    .line 221
    and-int/2addr v2, v12

    .line 222
    or-int/2addr v8, v2

    .line 223
    move-object v2, v3

    .line 224
    move-object v3, v4

    .line 225
    move-object v4, v6

    .line 226
    move-object v6, v11

    .line 227
    invoke-static/range {v0 .. v8}, LH/S;->a(LI/C0;Loi/l;LO0/i;LH/M0;LH/O0;Loi/p;LH0/h;Lz0/n;I)V

    .line 228
    .line 229
    .line 230
    goto :goto_d

    .line 231
    :cond_12
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 232
    .line 233
    .line 234
    :goto_d
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 235
    .line 236
    .line 237
    move-result-object v8

    .line 238
    if-eqz v8, :cond_13

    .line 239
    .line 240
    new-instance v0, LH/Q;

    .line 241
    .line 242
    move-object/from16 v1, p0

    .line 243
    .line 244
    move-object/from16 v2, p1

    .line 245
    .line 246
    move-object/from16 v4, p3

    .line 247
    .line 248
    move-object/from16 v5, p4

    .line 249
    .line 250
    move-object/from16 v6, p5

    .line 251
    .line 252
    move-object v3, v9

    .line 253
    move v7, v10

    .line 254
    invoke-direct/range {v0 .. v7}, LH/Q;-><init>(LI/C0;Loi/l;LO0/i;LH/N0;LH/P0;LH0/h;I)V

    .line 255
    .line 256
    .line 257
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 258
    .line 259
    :cond_13
    return-void
.end method

.method public static final h(LI/C0;Loi/l;Ljava/lang/Object;Lz0/n;)LH/m0;
    .locals 2

    .line 1
    const v0, -0x192ea2d9

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0, p0}, Lz0/n;->F(ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LI/C0;->f()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object p0, p0, LI/C0;->a:LI/b0;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    const v0, -0xca56761

    .line 16
    .line 17
    .line 18
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p3}, Lz0/n;->J()V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_0

    .line 35
    .line 36
    sget-object p0, LH/m0;->Visible:LH/m0;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    iget-object p0, p0, LI/b0;->b:Lz0/C0;

    .line 40
    .line 41
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Ljava/lang/Boolean;

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-eqz p0, :cond_1

    .line 56
    .line 57
    sget-object p0, LH/m0;->PostExit:LH/m0;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    sget-object p0, LH/m0;->PreEnter:LH/m0;

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    const v0, -0xca1388c

    .line 64
    .line 65
    .line 66
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 74
    .line 75
    if-ne v0, v1, :cond_3

    .line 76
    .line 77
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {p3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_3
    check-cast v0, Lz0/t0;

    .line 87
    .line 88
    iget-object p0, p0, LI/b0;->b:Lz0/C0;

    .line 89
    .line 90
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-eqz p0, :cond_4

    .line 105
    .line 106
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :cond_4
    invoke-interface {p1, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    check-cast p0, Ljava/lang/Boolean;

    .line 116
    .line 117
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    if-eqz p0, :cond_5

    .line 122
    .line 123
    sget-object p0, LH/m0;->Visible:LH/m0;

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_5
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    check-cast p0, Ljava/lang/Boolean;

    .line 131
    .line 132
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    if-eqz p0, :cond_6

    .line 137
    .line 138
    sget-object p0, LH/m0;->PostExit:LH/m0;

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_6
    sget-object p0, LH/m0;->PreEnter:LH/m0;

    .line 142
    .line 143
    :goto_0
    invoke-interface {p3}, Lz0/n;->J()V

    .line 144
    .line 145
    .line 146
    :goto_1
    invoke-interface {p3}, Lz0/n;->M()V

    .line 147
    .line 148
    .line 149
    return-object p0
.end method
