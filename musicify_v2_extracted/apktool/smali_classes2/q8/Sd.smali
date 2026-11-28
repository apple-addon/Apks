.class public final Lq8/Sd;
.super Lq8/Rd;
.source "MusicApp"


# instance fields
.field public h0:J


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x5a

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/Sd;->p0(Ljava/lang/Integer;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x59

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/Sd;->o0(Ljava/lang/Integer;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x153

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/util/List;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/Sd;->q0(Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final l()V
    .locals 52

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Sd;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Sd;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Rd;->f0:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Rd;->g0:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Rd;->e0:Ljava/util/List;

    .line 16
    .line 17
    const-wide/16 v8, 0xc

    .line 18
    .line 19
    and-long v10, v2, v8

    .line 20
    .line 21
    cmp-long v10, v10, v4

    .line 22
    .line 23
    const/4 v11, 0x1

    .line 24
    const-wide v15, 0x100000000L

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    move-wide/from16 v17, v4

    .line 30
    .line 31
    const/4 v4, 0x2

    .line 32
    const/16 v19, 0x0

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    if-eqz v10, :cond_1e

    .line 36
    .line 37
    if-eqz v7, :cond_0

    .line 38
    .line 39
    invoke-static {v4, v7}, Landroidx/databinding/ViewDataBinding;->t(ILjava/util/List;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v21

    .line 43
    check-cast v21, Lai/u;

    .line 44
    .line 45
    invoke-static {v11, v7}, Landroidx/databinding/ViewDataBinding;->t(ILjava/util/List;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v22

    .line 49
    check-cast v22, Lai/u;

    .line 50
    .line 51
    invoke-static {v5, v7}, Landroidx/databinding/ViewDataBinding;->t(ILjava/util/List;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v23

    .line 55
    check-cast v23, Lai/u;

    .line 56
    .line 57
    move-object/from16 v5, v21

    .line 58
    .line 59
    move-wide/from16 v50, v8

    .line 60
    .line 61
    move-object/from16 v8, v22

    .line 62
    .line 63
    move-object/from16 v9, v23

    .line 64
    .line 65
    move-wide/from16 v22, v50

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    move-wide/from16 v22, v8

    .line 69
    .line 70
    move-object/from16 v5, v19

    .line 71
    .line 72
    move-object v8, v5

    .line 73
    move-object v9, v8

    .line 74
    :goto_0
    if-nez v7, :cond_1

    .line 75
    .line 76
    move/from16 v24, v11

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    const/16 v24, 0x0

    .line 80
    .line 81
    :goto_1
    if-eqz v10, :cond_3

    .line 82
    .line 83
    if-eqz v24, :cond_2

    .line 84
    .line 85
    const-wide v25, 0x200000000L

    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    or-long v2, v2, v25

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_2
    or-long/2addr v2, v15

    .line 94
    :cond_3
    :goto_2
    if-eqz v5, :cond_4

    .line 95
    .line 96
    iget-object v10, v5, Lai/u;->c:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v10, Ljava/lang/String;

    .line 99
    .line 100
    iget-object v11, v5, Lai/u;->b:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v11, Ljava/lang/String;

    .line 103
    .line 104
    iget-object v5, v5, Lai/u;->a:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v5, Ljava/lang/String;

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_4
    move-object/from16 v5, v19

    .line 110
    .line 111
    move-object v10, v5

    .line 112
    move-object v11, v10

    .line 113
    :goto_3
    if-eqz v8, :cond_5

    .line 114
    .line 115
    iget-object v12, v8, Lai/u;->c:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v12, Ljava/lang/String;

    .line 118
    .line 119
    const-wide/16 v27, 0x20

    .line 120
    .line 121
    iget-object v13, v8, Lai/u;->b:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v13, Ljava/lang/String;

    .line 124
    .line 125
    iget-object v8, v8, Lai/u;->a:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v8, Ljava/lang/String;

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_5
    const-wide/16 v27, 0x20

    .line 131
    .line 132
    move-object/from16 v8, v19

    .line 133
    .line 134
    move-object v12, v8

    .line 135
    move-object v13, v12

    .line 136
    :goto_4
    if-eqz v9, :cond_6

    .line 137
    .line 138
    iget-object v14, v9, Lai/u;->b:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v14, Ljava/lang/String;

    .line 141
    .line 142
    move-wide/from16 v29, v15

    .line 143
    .line 144
    iget-object v15, v9, Lai/u;->c:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v15, Ljava/lang/String;

    .line 147
    .line 148
    iget-object v9, v9, Lai/u;->a:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v9, Ljava/lang/String;

    .line 151
    .line 152
    goto :goto_5

    .line 153
    :cond_6
    move-wide/from16 v29, v15

    .line 154
    .line 155
    move-object/from16 v9, v19

    .line 156
    .line 157
    move-object v14, v9

    .line 158
    move-object v15, v14

    .line 159
    :goto_5
    if-nez v10, :cond_7

    .line 160
    .line 161
    const/16 v16, 0x1

    .line 162
    .line 163
    goto :goto_6

    .line 164
    :cond_7
    const/16 v16, 0x0

    .line 165
    .line 166
    :goto_6
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 167
    .line 168
    .line 169
    move-result v31

    .line 170
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 171
    .line 172
    .line 173
    move-result v32

    .line 174
    if-nez v12, :cond_8

    .line 175
    .line 176
    const/16 v33, 0x1

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_8
    const/16 v33, 0x0

    .line 180
    .line 181
    :goto_7
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 182
    .line 183
    .line 184
    move-result v34

    .line 185
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 186
    .line 187
    .line 188
    move-result v35

    .line 189
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 190
    .line 191
    .line 192
    move-result v36

    .line 193
    if-nez v15, :cond_9

    .line 194
    .line 195
    const/16 v37, 0x1

    .line 196
    .line 197
    goto :goto_8

    .line 198
    :cond_9
    const/16 v37, 0x0

    .line 199
    .line 200
    :goto_8
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 201
    .line 202
    .line 203
    move-result v38

    .line 204
    and-long v39, v2, v22

    .line 205
    .line 206
    cmp-long v39, v39, v17

    .line 207
    .line 208
    if-eqz v39, :cond_b

    .line 209
    .line 210
    if-eqz v16, :cond_a

    .line 211
    .line 212
    const-wide/16 v39, 0x200

    .line 213
    .line 214
    :goto_9
    or-long v2, v2, v39

    .line 215
    .line 216
    goto :goto_a

    .line 217
    :cond_a
    const-wide/16 v39, 0x100

    .line 218
    .line 219
    goto :goto_9

    .line 220
    :cond_b
    :goto_a
    and-long v39, v2, v22

    .line 221
    .line 222
    cmp-long v39, v39, v17

    .line 223
    .line 224
    if-eqz v39, :cond_d

    .line 225
    .line 226
    if-eqz v31, :cond_c

    .line 227
    .line 228
    const-wide/32 v39, 0x20000

    .line 229
    .line 230
    .line 231
    :goto_b
    or-long v2, v2, v39

    .line 232
    .line 233
    goto :goto_c

    .line 234
    :cond_c
    const-wide/32 v39, 0x10000

    .line 235
    .line 236
    .line 237
    goto :goto_b

    .line 238
    :cond_d
    :goto_c
    and-long v39, v2, v22

    .line 239
    .line 240
    cmp-long v39, v39, v17

    .line 241
    .line 242
    if-eqz v39, :cond_f

    .line 243
    .line 244
    if-eqz v33, :cond_e

    .line 245
    .line 246
    const-wide/32 v39, 0x200000

    .line 247
    .line 248
    .line 249
    :goto_d
    or-long v2, v2, v39

    .line 250
    .line 251
    goto :goto_e

    .line 252
    :cond_e
    const-wide/32 v39, 0x100000

    .line 253
    .line 254
    .line 255
    goto :goto_d

    .line 256
    :cond_f
    :goto_e
    and-long v39, v2, v22

    .line 257
    .line 258
    cmp-long v39, v39, v17

    .line 259
    .line 260
    if-eqz v39, :cond_11

    .line 261
    .line 262
    if-eqz v34, :cond_10

    .line 263
    .line 264
    or-long v2, v2, v27

    .line 265
    .line 266
    goto :goto_f

    .line 267
    :cond_10
    const-wide/16 v39, 0x10

    .line 268
    .line 269
    or-long v2, v2, v39

    .line 270
    .line 271
    :cond_11
    :goto_f
    and-long v39, v2, v22

    .line 272
    .line 273
    cmp-long v39, v39, v17

    .line 274
    .line 275
    if-eqz v39, :cond_13

    .line 276
    .line 277
    if-eqz v36, :cond_12

    .line 278
    .line 279
    const-wide/32 v39, 0x8000000

    .line 280
    .line 281
    .line 282
    :goto_10
    or-long v2, v2, v39

    .line 283
    .line 284
    goto :goto_11

    .line 285
    :cond_12
    const-wide/32 v39, 0x4000000

    .line 286
    .line 287
    .line 288
    goto :goto_10

    .line 289
    :cond_13
    :goto_11
    and-long v39, v2, v22

    .line 290
    .line 291
    cmp-long v39, v39, v17

    .line 292
    .line 293
    if-eqz v39, :cond_15

    .line 294
    .line 295
    if-eqz v37, :cond_14

    .line 296
    .line 297
    const-wide/16 v39, 0x800

    .line 298
    .line 299
    :goto_12
    or-long v2, v2, v39

    .line 300
    .line 301
    goto :goto_13

    .line 302
    :cond_14
    const-wide/16 v39, 0x400

    .line 303
    .line 304
    goto :goto_12

    .line 305
    :cond_15
    :goto_13
    if-eqz v31, :cond_16

    .line 306
    .line 307
    const/16 v39, 0x8

    .line 308
    .line 309
    goto :goto_14

    .line 310
    :cond_16
    const/16 v39, 0x0

    .line 311
    .line 312
    :goto_14
    xor-int/lit8 v40, v32, 0x1

    .line 313
    .line 314
    xor-int/lit8 v41, v35, 0x1

    .line 315
    .line 316
    if-eqz v36, :cond_17

    .line 317
    .line 318
    const/16 v42, 0x4

    .line 319
    .line 320
    goto :goto_15

    .line 321
    :cond_17
    const/16 v42, 0x0

    .line 322
    .line 323
    :goto_15
    xor-int/lit8 v43, v38, 0x1

    .line 324
    .line 325
    and-long v44, v2, v22

    .line 326
    .line 327
    cmp-long v44, v44, v17

    .line 328
    .line 329
    if-eqz v44, :cond_19

    .line 330
    .line 331
    if-nez v32, :cond_18

    .line 332
    .line 333
    const-wide/32 v44, 0x2000000

    .line 334
    .line 335
    .line 336
    :goto_16
    or-long v2, v2, v44

    .line 337
    .line 338
    goto :goto_17

    .line 339
    :cond_18
    const-wide/32 v44, 0x1000000

    .line 340
    .line 341
    .line 342
    goto :goto_16

    .line 343
    :cond_19
    :goto_17
    and-long v44, v2, v22

    .line 344
    .line 345
    cmp-long v32, v44, v17

    .line 346
    .line 347
    if-eqz v32, :cond_1b

    .line 348
    .line 349
    if-nez v35, :cond_1a

    .line 350
    .line 351
    const-wide/32 v44, 0x8000

    .line 352
    .line 353
    .line 354
    :goto_18
    or-long v2, v2, v44

    .line 355
    .line 356
    goto :goto_19

    .line 357
    :cond_1a
    const-wide/16 v44, 0x4000

    .line 358
    .line 359
    goto :goto_18

    .line 360
    :cond_1b
    :goto_19
    and-long v44, v2, v22

    .line 361
    .line 362
    cmp-long v32, v44, v17

    .line 363
    .line 364
    if-eqz v32, :cond_1c

    .line 365
    .line 366
    if-nez v38, :cond_1d

    .line 367
    .line 368
    const-wide/16 v44, 0x2000

    .line 369
    .line 370
    :goto_1a
    or-long v2, v2, v44

    .line 371
    .line 372
    :cond_1c
    move/from16 v48, v33

    .line 373
    .line 374
    move-object/from16 v33, v11

    .line 375
    .line 376
    move/from16 v11, v48

    .line 377
    .line 378
    move/from16 v48, v36

    .line 379
    .line 380
    move-object/from16 v36, v13

    .line 381
    .line 382
    move/from16 v13, v48

    .line 383
    .line 384
    move/from16 v48, v39

    .line 385
    .line 386
    move-object/from16 v39, v14

    .line 387
    .line 388
    move/from16 v14, v48

    .line 389
    .line 390
    move/from16 v48, v42

    .line 391
    .line 392
    goto :goto_1b

    .line 393
    :cond_1d
    const-wide/16 v44, 0x1000

    .line 394
    .line 395
    goto :goto_1a

    .line 396
    :cond_1e
    move-wide/from16 v22, v8

    .line 397
    .line 398
    move-wide/from16 v29, v15

    .line 399
    .line 400
    const-wide/16 v27, 0x20

    .line 401
    .line 402
    move-object/from16 v5, v19

    .line 403
    .line 404
    move-object v8, v5

    .line 405
    move-object v9, v8

    .line 406
    move-object v10, v9

    .line 407
    move-object v12, v10

    .line 408
    move-object v15, v12

    .line 409
    move-object/from16 v33, v15

    .line 410
    .line 411
    move-object/from16 v36, v33

    .line 412
    .line 413
    move-object/from16 v39, v36

    .line 414
    .line 415
    const/4 v11, 0x0

    .line 416
    const/4 v13, 0x0

    .line 417
    const/4 v14, 0x0

    .line 418
    const/16 v16, 0x0

    .line 419
    .line 420
    const/16 v24, 0x0

    .line 421
    .line 422
    const/16 v31, 0x0

    .line 423
    .line 424
    const/16 v34, 0x0

    .line 425
    .line 426
    const/16 v37, 0x0

    .line 427
    .line 428
    const/16 v40, 0x0

    .line 429
    .line 430
    const/16 v41, 0x0

    .line 431
    .line 432
    const/16 v43, 0x0

    .line 433
    .line 434
    const/16 v48, 0x0

    .line 435
    .line 436
    :goto_1b
    and-long v44, v2, v22

    .line 437
    .line 438
    cmp-long v32, v44, v17

    .line 439
    .line 440
    if-eqz v32, :cond_2e

    .line 441
    .line 442
    if-eqz v16, :cond_1f

    .line 443
    .line 444
    const-string v10, "#00000000"

    .line 445
    .line 446
    :cond_1f
    if-eqz v37, :cond_20

    .line 447
    .line 448
    const-string v15, "#00000000"

    .line 449
    .line 450
    :cond_20
    if-eqz v43, :cond_21

    .line 451
    .line 452
    goto :goto_1c

    .line 453
    :cond_21
    const/4 v13, 0x0

    .line 454
    :goto_1c
    if-eqz v41, :cond_22

    .line 455
    .line 456
    move/from16 v16, v34

    .line 457
    .line 458
    goto :goto_1d

    .line 459
    :cond_22
    const/16 v16, 0x0

    .line 460
    .line 461
    :goto_1d
    if-eqz v11, :cond_23

    .line 462
    .line 463
    const-string v12, "#00000000"

    .line 464
    .line 465
    :cond_23
    if-eqz v40, :cond_24

    .line 466
    .line 467
    goto :goto_1e

    .line 468
    :cond_24
    const/16 v31, 0x0

    .line 469
    .line 470
    :goto_1e
    if-eqz v32, :cond_26

    .line 471
    .line 472
    if-eqz v13, :cond_25

    .line 473
    .line 474
    const-wide/32 v37, 0x20000000

    .line 475
    .line 476
    .line 477
    :goto_1f
    or-long v2, v2, v37

    .line 478
    .line 479
    goto :goto_20

    .line 480
    :cond_25
    const-wide/32 v37, 0x10000000

    .line 481
    .line 482
    .line 483
    goto :goto_1f

    .line 484
    :cond_26
    :goto_20
    and-long v37, v2, v22

    .line 485
    .line 486
    cmp-long v11, v37, v17

    .line 487
    .line 488
    if-eqz v11, :cond_28

    .line 489
    .line 490
    if-eqz v16, :cond_27

    .line 491
    .line 492
    const-wide/32 v37, 0x800000

    .line 493
    .line 494
    .line 495
    :goto_21
    or-long v2, v2, v37

    .line 496
    .line 497
    goto :goto_22

    .line 498
    :cond_27
    const-wide/32 v37, 0x400000

    .line 499
    .line 500
    .line 501
    goto :goto_21

    .line 502
    :cond_28
    :goto_22
    and-long v37, v2, v22

    .line 503
    .line 504
    cmp-long v11, v37, v17

    .line 505
    .line 506
    if-eqz v11, :cond_2a

    .line 507
    .line 508
    if-eqz v31, :cond_29

    .line 509
    .line 510
    const-wide/32 v37, 0x80000

    .line 511
    .line 512
    .line 513
    :goto_23
    or-long v2, v2, v37

    .line 514
    .line 515
    goto :goto_24

    .line 516
    :cond_29
    const-wide/32 v37, 0x40000

    .line 517
    .line 518
    .line 519
    goto :goto_23

    .line 520
    :cond_2a
    :goto_24
    if-eqz v13, :cond_2b

    .line 521
    .line 522
    const/4 v11, 0x0

    .line 523
    goto :goto_25

    .line 524
    :cond_2b
    const/16 v11, 0x8

    .line 525
    .line 526
    :goto_25
    if-eqz v16, :cond_2c

    .line 527
    .line 528
    const/4 v13, 0x0

    .line 529
    goto :goto_26

    .line 530
    :cond_2c
    const/16 v13, 0x8

    .line 531
    .line 532
    :goto_26
    if-eqz v31, :cond_2d

    .line 533
    .line 534
    const/16 v16, 0x0

    .line 535
    .line 536
    goto :goto_27

    .line 537
    :cond_2d
    const/16 v16, 0x8

    .line 538
    .line 539
    :goto_27
    move/from16 v49, v16

    .line 540
    .line 541
    goto :goto_28

    .line 542
    :cond_2e
    move-object/from16 v10, v19

    .line 543
    .line 544
    move-object v12, v10

    .line 545
    move-object v15, v12

    .line 546
    const/4 v11, 0x0

    .line 547
    const/4 v13, 0x0

    .line 548
    const/16 v49, 0x0

    .line 549
    .line 550
    :goto_28
    and-long v29, v2, v29

    .line 551
    .line 552
    cmp-long v16, v29, v17

    .line 553
    .line 554
    if-eqz v16, :cond_2f

    .line 555
    .line 556
    if-eqz v7, :cond_2f

    .line 557
    .line 558
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 559
    .line 560
    .line 561
    move-result v16

    .line 562
    goto :goto_29

    .line 563
    :cond_2f
    const/16 v16, 0x0

    .line 564
    .line 565
    :goto_29
    and-long v27, v2, v27

    .line 566
    .line 567
    cmp-long v27, v27, v17

    .line 568
    .line 569
    if-eqz v27, :cond_35

    .line 570
    .line 571
    if-eqz v7, :cond_30

    .line 572
    .line 573
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 574
    .line 575
    .line 576
    move-result v7

    .line 577
    goto :goto_2a

    .line 578
    :cond_30
    const/4 v7, 0x0

    .line 579
    :goto_2a
    if-lt v7, v4, :cond_31

    .line 580
    .line 581
    const/4 v4, 0x1

    .line 582
    goto :goto_2b

    .line 583
    :cond_31
    const/4 v4, 0x0

    .line 584
    :goto_2b
    if-eqz v27, :cond_33

    .line 585
    .line 586
    if-eqz v4, :cond_32

    .line 587
    .line 588
    const-wide/16 v27, 0x80

    .line 589
    .line 590
    :goto_2c
    or-long v2, v2, v27

    .line 591
    .line 592
    goto :goto_2d

    .line 593
    :cond_32
    const-wide/16 v27, 0x40

    .line 594
    .line 595
    goto :goto_2c

    .line 596
    :cond_33
    :goto_2d
    if-eqz v4, :cond_34

    .line 597
    .line 598
    const/16 v26, 0x4

    .line 599
    .line 600
    goto :goto_2e

    .line 601
    :cond_34
    const/16 v26, 0x8

    .line 602
    .line 603
    goto :goto_2e

    .line 604
    :cond_35
    const/16 v26, 0x0

    .line 605
    .line 606
    :goto_2e
    and-long v27, v2, v22

    .line 607
    .line 608
    cmp-long v4, v27, v17

    .line 609
    .line 610
    if-eqz v4, :cond_3b

    .line 611
    .line 612
    if-eqz v34, :cond_36

    .line 613
    .line 614
    goto :goto_2f

    .line 615
    :cond_36
    const/16 v26, 0x0

    .line 616
    .line 617
    :goto_2f
    if-eqz v24, :cond_37

    .line 618
    .line 619
    const/16 v16, 0x1

    .line 620
    .line 621
    :cond_37
    if-eqz v4, :cond_39

    .line 622
    .line 623
    if-eqz v16, :cond_38

    .line 624
    .line 625
    const-wide v24, 0x80000000L

    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    :goto_30
    or-long v2, v2, v24

    .line 631
    .line 632
    goto :goto_31

    .line 633
    :cond_38
    const-wide/32 v24, 0x40000000

    .line 634
    .line 635
    .line 636
    goto :goto_30

    .line 637
    :cond_39
    :goto_31
    if-eqz v16, :cond_3a

    .line 638
    .line 639
    const/16 v20, 0x8

    .line 640
    .line 641
    goto :goto_32

    .line 642
    :cond_3a
    const/16 v20, 0x0

    .line 643
    .line 644
    :goto_32
    move/from16 v7, v20

    .line 645
    .line 646
    move/from16 v4, v26

    .line 647
    .line 648
    goto :goto_33

    .line 649
    :cond_3b
    const/4 v4, 0x0

    .line 650
    const/4 v7, 0x0

    .line 651
    :goto_33
    and-long v20, v2, v22

    .line 652
    .line 653
    cmp-long v16, v20, v17

    .line 654
    .line 655
    if-eqz v16, :cond_3c

    .line 656
    .line 657
    move-object/from16 v16, v0

    .line 658
    .line 659
    iget-object v0, v1, Lq8/Rd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 660
    .line 661
    move-wide/from16 v20, v2

    .line 662
    .line 663
    move/from16 v2, v48

    .line 664
    .line 665
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 666
    .line 667
    .line 668
    iget-object v0, v1, Lq8/Rd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 669
    .line 670
    invoke-virtual {v0, v15}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 671
    .line 672
    .line 673
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 674
    .line 675
    move-object/from16 v37, v0

    .line 676
    .line 677
    check-cast v37, Lq8/w0;

    .line 678
    .line 679
    iget-object v0, v1, Lq8/Rd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 680
    .line 681
    sget-object v40, Lj7/a;->SQUARE_CENTER_CROP:Lj7/a;

    .line 682
    .line 683
    sget-object v38, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 684
    .line 685
    const/16 v42, 0x0

    .line 686
    .line 687
    const/16 v45, 0x0

    .line 688
    .line 689
    move-object/from16 v43, v40

    .line 690
    .line 691
    const/16 v40, 0x0

    .line 692
    .line 693
    const/16 v41, 0x0

    .line 694
    .line 695
    const/16 v46, 0x25

    .line 696
    .line 697
    const/16 v47, 0x0

    .line 698
    .line 699
    move-object/from16 v44, v38

    .line 700
    .line 701
    move-object/from16 v38, v0

    .line 702
    .line 703
    invoke-static/range {v37 .. v47}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 704
    .line 705
    .line 706
    move-object/from16 v38, v44

    .line 707
    .line 708
    iget-object v0, v1, Lq8/Rd;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 709
    .line 710
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 711
    .line 712
    .line 713
    iget-object v0, v1, Lq8/Rd;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 714
    .line 715
    invoke-virtual {v0, v12}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 716
    .line 717
    .line 718
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 719
    .line 720
    move-object/from16 v34, v0

    .line 721
    .line 722
    check-cast v34, Lq8/w0;

    .line 723
    .line 724
    iget-object v0, v1, Lq8/Rd;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 725
    .line 726
    const/16 v39, 0x0

    .line 727
    .line 728
    const/16 v42, 0x0

    .line 729
    .line 730
    const/16 v37, 0x0

    .line 731
    .line 732
    move-object/from16 v41, v38

    .line 733
    .line 734
    const/16 v38, 0x0

    .line 735
    .line 736
    move-object/from16 v40, v43

    .line 737
    .line 738
    const/16 v43, 0x25

    .line 739
    .line 740
    const/16 v44, 0x0

    .line 741
    .line 742
    move-object/from16 v35, v0

    .line 743
    .line 744
    invoke-static/range {v34 .. v44}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 745
    .line 746
    .line 747
    move-object/from16 v43, v40

    .line 748
    .line 749
    move-object/from16 v38, v41

    .line 750
    .line 751
    iget-object v0, v1, Lq8/Rd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 752
    .line 753
    invoke-virtual {v0, v14}, Landroid/view/View;->setVisibility(I)V

    .line 754
    .line 755
    .line 756
    iget-object v0, v1, Lq8/Rd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 757
    .line 758
    invoke-virtual {v0, v10}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 759
    .line 760
    .line 761
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 762
    .line 763
    move-object/from16 v31, v0

    .line 764
    .line 765
    check-cast v31, Lq8/w0;

    .line 766
    .line 767
    iget-object v0, v1, Lq8/Rd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 768
    .line 769
    const/16 v36, 0x0

    .line 770
    .line 771
    const/16 v39, 0x0

    .line 772
    .line 773
    const/16 v34, 0x0

    .line 774
    .line 775
    const/16 v35, 0x0

    .line 776
    .line 777
    const/16 v40, 0x25

    .line 778
    .line 779
    const/16 v41, 0x0

    .line 780
    .line 781
    move-object/from16 v32, v0

    .line 782
    .line 783
    move-object/from16 v37, v43

    .line 784
    .line 785
    invoke-static/range {v31 .. v41}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 786
    .line 787
    .line 788
    iget-object v0, v1, Lq8/Rd;->a0:Lcom/apple/android/music/common/views/Monogram;

    .line 789
    .line 790
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 791
    .line 792
    .line 793
    iget-object v0, v1, Lq8/Rd;->a0:Lcom/apple/android/music/common/views/Monogram;

    .line 794
    .line 795
    invoke-virtual {v0, v9}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 796
    .line 797
    .line 798
    iget-object v0, v1, Lq8/Rd;->b0:Lcom/apple/android/music/common/views/Monogram;

    .line 799
    .line 800
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 801
    .line 802
    .line 803
    iget-object v0, v1, Lq8/Rd;->b0:Lcom/apple/android/music/common/views/Monogram;

    .line 804
    .line 805
    invoke-virtual {v0, v8}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 806
    .line 807
    .line 808
    iget-object v0, v1, Lq8/Rd;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 809
    .line 810
    move/from16 v2, v49

    .line 811
    .line 812
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 813
    .line 814
    .line 815
    iget-object v0, v1, Lq8/Rd;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 816
    .line 817
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 818
    .line 819
    .line 820
    iget-object v0, v1, Lq8/Rd;->d0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 821
    .line 822
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 823
    .line 824
    .line 825
    goto :goto_34

    .line 826
    :cond_3c
    move-object/from16 v16, v0

    .line 827
    .line 828
    move-wide/from16 v20, v2

    .line 829
    .line 830
    :goto_34
    const-wide/16 v2, 0x8

    .line 831
    .line 832
    and-long v2, v20, v2

    .line 833
    .line 834
    cmp-long v0, v2, v17

    .line 835
    .line 836
    if-eqz v0, :cond_3d

    .line 837
    .line 838
    iget-object v0, v1, Lq8/Rd;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 839
    .line 840
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 841
    .line 842
    .line 843
    move-result-object v2

    .line 844
    const v3, 0x7f0705af

    .line 845
    .line 846
    .line 847
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 848
    .line 849
    .line 850
    move-result v2

    .line 851
    iget-object v4, v1, Lq8/Rd;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 852
    .line 853
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 854
    .line 855
    .line 856
    move-result-object v4

    .line 857
    const v5, 0x7f0705b0

    .line 858
    .line 859
    .line 860
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 861
    .line 862
    .line 863
    move-result v4

    .line 864
    sub-float/2addr v2, v4

    .line 865
    invoke-static {v0, v2}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 866
    .line 867
    .line 868
    iget-object v0, v1, Lq8/Rd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 869
    .line 870
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 871
    .line 872
    .line 873
    move-result-object v2

    .line 874
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 875
    .line 876
    .line 877
    move-result v2

    .line 878
    iget-object v4, v1, Lq8/Rd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 879
    .line 880
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 881
    .line 882
    .line 883
    move-result-object v4

    .line 884
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 885
    .line 886
    .line 887
    move-result v4

    .line 888
    sub-float/2addr v2, v4

    .line 889
    invoke-static {v0, v2}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 890
    .line 891
    .line 892
    iget-object v0, v1, Lq8/Rd;->b0:Lcom/apple/android/music/common/views/Monogram;

    .line 893
    .line 894
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 895
    .line 896
    .line 897
    move-result-object v2

    .line 898
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 899
    .line 900
    .line 901
    move-result v2

    .line 902
    iget-object v4, v1, Lq8/Rd;->b0:Lcom/apple/android/music/common/views/Monogram;

    .line 903
    .line 904
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 905
    .line 906
    .line 907
    move-result-object v4

    .line 908
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 909
    .line 910
    .line 911
    move-result v4

    .line 912
    sub-float/2addr v2, v4

    .line 913
    invoke-static {v0, v2}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 914
    .line 915
    .line 916
    iget-object v0, v1, Lq8/Rd;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 917
    .line 918
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 919
    .line 920
    .line 921
    move-result-object v2

    .line 922
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 923
    .line 924
    .line 925
    move-result v2

    .line 926
    iget-object v3, v1, Lq8/Rd;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 927
    .line 928
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 929
    .line 930
    .line 931
    move-result-object v3

    .line 932
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 933
    .line 934
    .line 935
    move-result v3

    .line 936
    sub-float/2addr v2, v3

    .line 937
    invoke-static {v0, v2}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 938
    .line 939
    .line 940
    :cond_3d
    const-wide/16 v2, 0x9

    .line 941
    .line 942
    and-long v2, v20, v2

    .line 943
    .line 944
    cmp-long v0, v2, v17

    .line 945
    .line 946
    if-eqz v0, :cond_3f

    .line 947
    .line 948
    iget-object v0, v1, Lq8/Rd;->d0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 949
    .line 950
    const-string v2, "view"

    .line 951
    .line 952
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 953
    .line 954
    .line 955
    if-eqz v16, :cond_3f

    .line 956
    .line 957
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 958
    .line 959
    .line 960
    move-result-object v2

    .line 961
    instance-of v3, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 962
    .line 963
    if-eqz v3, :cond_3e

    .line 964
    .line 965
    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 966
    .line 967
    goto :goto_35

    .line 968
    :cond_3e
    move-object/from16 v2, v19

    .line 969
    .line 970
    :goto_35
    if-eqz v2, :cond_3f

    .line 971
    .line 972
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 973
    .line 974
    .line 975
    move-result v3

    .line 976
    iput v3, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->k:I

    .line 977
    .line 978
    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 979
    .line 980
    .line 981
    :cond_3f
    const-wide/16 v2, 0xa

    .line 982
    .line 983
    and-long v2, v20, v2

    .line 984
    .line 985
    cmp-long v0, v2, v17

    .line 986
    .line 987
    if-eqz v0, :cond_41

    .line 988
    .line 989
    iget-object v0, v1, Lq8/Rd;->d0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 990
    .line 991
    const-string v1, "view"

    .line 992
    .line 993
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 994
    .line 995
    .line 996
    if-eqz v6, :cond_41

    .line 997
    .line 998
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 999
    .line 1000
    .line 1001
    move-result-object v1

    .line 1002
    instance-of v2, v1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 1003
    .line 1004
    if-eqz v2, :cond_40

    .line 1005
    .line 1006
    move-object/from16 v19, v1

    .line 1007
    .line 1008
    check-cast v19, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 1009
    .line 1010
    :cond_40
    move-object/from16 v1, v19

    .line 1011
    .line 1012
    if-eqz v1, :cond_41

    .line 1013
    .line 1014
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 1015
    .line 1016
    .line 1017
    move-result v2

    .line 1018
    iput v2, v1, Landroidx/constraintlayout/widget/ConstraintLayout$b;->l:I

    .line 1019
    .line 1020
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1021
    .line 1022
    .line 1023
    :cond_41
    return-void

    .line 1024
    :catchall_0
    move-exception v0

    .line 1025
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1026
    throw v0
.end method

.method public final o0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Rd;->g0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Sd;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Sd;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x59

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final p0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Rd;->f0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Sd;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Sd;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x5a

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final q0(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lai/u<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lq8/Rd;->e0:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Sd;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Sd;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x153

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Sd;->h0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    monitor-exit p0

    .line 12
    return v0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0

    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x8

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Sd;->h0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw v0
.end method
