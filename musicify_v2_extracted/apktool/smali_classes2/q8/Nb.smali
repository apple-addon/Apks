.class public final Lq8/Nb;
.super Lq8/Mb;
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
    const/16 v0, 0xb5

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Float;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/Nb;->o0(Ljava/lang/Float;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x15d

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/Nb;->s0(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x15b

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/Nb;->q0(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x15a

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/CharSequence;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/Nb;->p0(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/16 v0, 0x15c

    .line 43
    .line 44
    if-ne v0, p1, :cond_4

    .line 45
    .line 46
    check-cast p2, Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lq8/Nb;->r0(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/4 p0, 0x0

    .line 53
    return p0
.end method

.method public final l()V
    .locals 51

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Nb;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Nb;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Mb;->g0:Ljava/lang/Float;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Mb;->c0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Mb;->e0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Mb;->f0:Ljava/lang/CharSequence;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Mb;->d0:Ljava/lang/String;

    .line 20
    .line 21
    const-wide/16 v10, 0x21

    .line 22
    .line 23
    and-long v12, v2, v10

    .line 24
    .line 25
    cmp-long v12, v12, v4

    .line 26
    .line 27
    const/4 v13, 0x1

    .line 28
    const/4 v14, 0x0

    .line 29
    if-eqz v12, :cond_2

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    move v15, v13

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v15, v14

    .line 36
    :goto_0
    if-eqz v12, :cond_3

    .line 37
    .line 38
    if-eqz v15, :cond_1

    .line 39
    .line 40
    const-wide/16 v16, 0x800

    .line 41
    .line 42
    :goto_1
    or-long v2, v2, v16

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_1
    const-wide/16 v16, 0x400

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move v15, v14

    .line 49
    :cond_3
    :goto_2
    const-wide/16 v16, 0x32

    .line 50
    .line 51
    and-long v18, v2, v16

    .line 52
    .line 53
    cmp-long v12, v18, v4

    .line 54
    .line 55
    const-wide/32 v18, 0x20000

    .line 56
    .line 57
    .line 58
    const-wide/16 v20, 0x22

    .line 59
    .line 60
    const/16 v22, 0x8

    .line 61
    .line 62
    if-eqz v12, :cond_e

    .line 63
    .line 64
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result v23

    .line 68
    if-eqz v12, :cond_5

    .line 69
    .line 70
    if-eqz v23, :cond_4

    .line 71
    .line 72
    or-long v2, v2, v18

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    const-wide/32 v24, 0x10000

    .line 76
    .line 77
    .line 78
    or-long v2, v2, v24

    .line 79
    .line 80
    :cond_5
    :goto_3
    and-long v24, v2, v20

    .line 81
    .line 82
    cmp-long v12, v24, v4

    .line 83
    .line 84
    if-eqz v12, :cond_7

    .line 85
    .line 86
    if-eqz v23, :cond_6

    .line 87
    .line 88
    const-wide/32 v24, 0x800000

    .line 89
    .line 90
    .line 91
    :goto_4
    or-long v2, v2, v24

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_6
    const-wide/32 v24, 0x400000

    .line 95
    .line 96
    .line 97
    goto :goto_4

    .line 98
    :cond_7
    :goto_5
    and-long v24, v2, v20

    .line 99
    .line 100
    cmp-long v12, v24, v4

    .line 101
    .line 102
    if-eqz v12, :cond_8

    .line 103
    .line 104
    if-eqz v23, :cond_8

    .line 105
    .line 106
    move/from16 v24, v22

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_8
    move/from16 v24, v14

    .line 110
    .line 111
    :goto_6
    if-eqz v12, :cond_d

    .line 112
    .line 113
    if-nez v6, :cond_9

    .line 114
    .line 115
    move/from16 v25, v13

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_9
    move/from16 v25, v14

    .line 119
    .line 120
    :goto_7
    if-eqz v12, :cond_b

    .line 121
    .line 122
    if-eqz v25, :cond_a

    .line 123
    .line 124
    const-wide/32 v26, 0x20000200

    .line 125
    .line 126
    .line 127
    :goto_8
    or-long v2, v2, v26

    .line 128
    .line 129
    goto :goto_9

    .line 130
    :cond_a
    const-wide/32 v26, 0x10000100

    .line 131
    .line 132
    .line 133
    goto :goto_8

    .line 134
    :cond_b
    :goto_9
    if-eqz v25, :cond_c

    .line 135
    .line 136
    iget-object v12, v1, Lq8/Mb;->a0:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 137
    .line 138
    move-wide/from16 v26, v4

    .line 139
    .line 140
    const v4, 0x7f06010f

    .line 141
    .line 142
    .line 143
    invoke-static {v12, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    goto :goto_a

    .line 148
    :cond_c
    move-wide/from16 v26, v4

    .line 149
    .line 150
    iget-object v4, v1, Lq8/Mb;->a0:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 151
    .line 152
    const v5, 0x7f0603f2

    .line 153
    .line 154
    .line 155
    invoke-static {v4, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    :goto_a
    move/from16 v5, v24

    .line 160
    .line 161
    goto :goto_b

    .line 162
    :cond_d
    move-wide/from16 v26, v4

    .line 163
    .line 164
    move v4, v14

    .line 165
    move/from16 v25, v4

    .line 166
    .line 167
    goto :goto_a

    .line 168
    :cond_e
    move-wide/from16 v26, v4

    .line 169
    .line 170
    move v4, v14

    .line 171
    move v5, v4

    .line 172
    move/from16 v23, v5

    .line 173
    .line 174
    move/from16 v25, v23

    .line 175
    .line 176
    :goto_b
    const-wide/16 v28, 0x24

    .line 177
    .line 178
    and-long v30, v2, v28

    .line 179
    .line 180
    cmp-long v12, v30, v26

    .line 181
    .line 182
    if-eqz v12, :cond_15

    .line 183
    .line 184
    if-nez v7, :cond_f

    .line 185
    .line 186
    move/from16 v24, v13

    .line 187
    .line 188
    goto :goto_c

    .line 189
    :cond_f
    move/from16 v24, v14

    .line 190
    .line 191
    :goto_c
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 192
    .line 193
    .line 194
    move-result v30

    .line 195
    if-eqz v12, :cond_11

    .line 196
    .line 197
    if-eqz v24, :cond_10

    .line 198
    .line 199
    const-wide/32 v31, 0x8000

    .line 200
    .line 201
    .line 202
    :goto_d
    or-long v2, v2, v31

    .line 203
    .line 204
    goto :goto_e

    .line 205
    :cond_10
    const-wide/16 v31, 0x4000

    .line 206
    .line 207
    goto :goto_d

    .line 208
    :cond_11
    :goto_e
    and-long v31, v2, v28

    .line 209
    .line 210
    cmp-long v12, v31, v26

    .line 211
    .line 212
    if-eqz v12, :cond_13

    .line 213
    .line 214
    if-eqz v30, :cond_12

    .line 215
    .line 216
    const-wide/32 v31, 0x2000000

    .line 217
    .line 218
    .line 219
    :goto_f
    or-long v2, v2, v31

    .line 220
    .line 221
    goto :goto_10

    .line 222
    :cond_12
    const-wide/32 v31, 0x1000000

    .line 223
    .line 224
    .line 225
    goto :goto_f

    .line 226
    :cond_13
    :goto_10
    if-eqz v30, :cond_14

    .line 227
    .line 228
    move/from16 v12, v22

    .line 229
    .line 230
    goto :goto_11

    .line 231
    :cond_14
    move v12, v14

    .line 232
    goto :goto_11

    .line 233
    :cond_15
    move v12, v14

    .line 234
    move/from16 v24, v12

    .line 235
    .line 236
    :goto_11
    const-wide/16 v30, 0x28

    .line 237
    .line 238
    and-long v32, v2, v30

    .line 239
    .line 240
    cmp-long v32, v32, v26

    .line 241
    .line 242
    const-wide/32 v33, 0x40000

    .line 243
    .line 244
    .line 245
    const-wide/32 v35, 0x80000

    .line 246
    .line 247
    .line 248
    if-eqz v32, :cond_19

    .line 249
    .line 250
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 251
    .line 252
    .line 253
    move-result v37

    .line 254
    if-eqz v32, :cond_17

    .line 255
    .line 256
    if-eqz v37, :cond_16

    .line 257
    .line 258
    or-long v2, v2, v35

    .line 259
    .line 260
    goto :goto_12

    .line 261
    :cond_16
    or-long v2, v2, v33

    .line 262
    .line 263
    :cond_17
    :goto_12
    if-eqz v37, :cond_18

    .line 264
    .line 265
    move/from16 v32, v22

    .line 266
    .line 267
    goto :goto_13

    .line 268
    :cond_18
    move/from16 v32, v14

    .line 269
    .line 270
    :goto_13
    move-wide/from16 v37, v10

    .line 271
    .line 272
    move/from16 v10, v32

    .line 273
    .line 274
    goto :goto_14

    .line 275
    :cond_19
    move-wide/from16 v37, v10

    .line 276
    .line 277
    move v10, v14

    .line 278
    :goto_14
    const-wide/16 v39, 0x38

    .line 279
    .line 280
    and-long v41, v2, v39

    .line 281
    .line 282
    cmp-long v11, v41, v26

    .line 283
    .line 284
    const-wide/16 v41, 0x80

    .line 285
    .line 286
    const-wide/16 v43, 0x30

    .line 287
    .line 288
    const-wide/16 v45, 0x40

    .line 289
    .line 290
    if-eqz v11, :cond_1f

    .line 291
    .line 292
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 293
    .line 294
    .line 295
    move-result v32

    .line 296
    if-eqz v11, :cond_1b

    .line 297
    .line 298
    if-eqz v32, :cond_1a

    .line 299
    .line 300
    or-long v2, v2, v41

    .line 301
    .line 302
    goto :goto_15

    .line 303
    :cond_1a
    or-long v2, v2, v45

    .line 304
    .line 305
    :cond_1b
    :goto_15
    and-long v47, v2, v43

    .line 306
    .line 307
    cmp-long v11, v47, v26

    .line 308
    .line 309
    if-eqz v11, :cond_1e

    .line 310
    .line 311
    if-nez v9, :cond_1c

    .line 312
    .line 313
    move/from16 v47, v13

    .line 314
    .line 315
    goto :goto_16

    .line 316
    :cond_1c
    move/from16 v47, v14

    .line 317
    .line 318
    :goto_16
    if-eqz v11, :cond_20

    .line 319
    .line 320
    if-eqz v47, :cond_1d

    .line 321
    .line 322
    const-wide/32 v48, 0x8000000

    .line 323
    .line 324
    .line 325
    :goto_17
    or-long v2, v2, v48

    .line 326
    .line 327
    goto :goto_18

    .line 328
    :cond_1d
    const-wide/32 v48, 0x4000000

    .line 329
    .line 330
    .line 331
    goto :goto_17

    .line 332
    :cond_1e
    move/from16 v47, v14

    .line 333
    .line 334
    goto :goto_18

    .line 335
    :cond_1f
    move/from16 v32, v14

    .line 336
    .line 337
    move/from16 v47, v32

    .line 338
    .line 339
    :cond_20
    :goto_18
    and-long v48, v2, v20

    .line 340
    .line 341
    cmp-long v11, v48, v26

    .line 342
    .line 343
    const/16 v48, 0x0

    .line 344
    .line 345
    if-eqz v11, :cond_22

    .line 346
    .line 347
    if-eqz v25, :cond_21

    .line 348
    .line 349
    const-string v6, ""

    .line 350
    .line 351
    :cond_21
    invoke-static {v6}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 352
    .line 353
    .line 354
    move-result-object v6

    .line 355
    goto :goto_19

    .line 356
    :cond_22
    move-object/from16 v6, v48

    .line 357
    .line 358
    :goto_19
    and-long v49, v2, v37

    .line 359
    .line 360
    cmp-long v11, v49, v26

    .line 361
    .line 362
    if-eqz v11, :cond_24

    .line 363
    .line 364
    if-eqz v15, :cond_23

    .line 365
    .line 366
    iget-object v0, v1, Lq8/Mb;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 367
    .line 368
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    const v11, 0x7f07013a

    .line 373
    .line 374
    .line 375
    invoke-virtual {v0, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    goto :goto_1a

    .line 380
    :cond_23
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 381
    .line 382
    .line 383
    move-result v0

    .line 384
    goto :goto_1a

    .line 385
    :cond_24
    const/4 v0, 0x0

    .line 386
    :goto_1a
    and-long v49, v2, v28

    .line 387
    .line 388
    cmp-long v11, v49, v26

    .line 389
    .line 390
    if-eqz v11, :cond_26

    .line 391
    .line 392
    if-eqz v24, :cond_25

    .line 393
    .line 394
    const-string v7, ""

    .line 395
    .line 396
    :cond_25
    invoke-static {v7}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 397
    .line 398
    .line 399
    move-result-object v7

    .line 400
    goto :goto_1b

    .line 401
    :cond_26
    move-object/from16 v7, v48

    .line 402
    .line 403
    :goto_1b
    const-wide/32 v24, 0x4020000

    .line 404
    .line 405
    .line 406
    and-long v24, v2, v24

    .line 407
    .line 408
    cmp-long v11, v24, v26

    .line 409
    .line 410
    if-eqz v11, :cond_28

    .line 411
    .line 412
    and-long v18, v2, v18

    .line 413
    .line 414
    cmp-long v11, v18, v26

    .line 415
    .line 416
    if-eqz v11, :cond_28

    .line 417
    .line 418
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 419
    .line 420
    .line 421
    move-result v32

    .line 422
    and-long v18, v2, v39

    .line 423
    .line 424
    cmp-long v11, v18, v26

    .line 425
    .line 426
    if-eqz v11, :cond_28

    .line 427
    .line 428
    if-eqz v32, :cond_27

    .line 429
    .line 430
    or-long v2, v2, v41

    .line 431
    .line 432
    goto :goto_1c

    .line 433
    :cond_27
    or-long v2, v2, v45

    .line 434
    .line 435
    :cond_28
    :goto_1c
    and-long v18, v2, v16

    .line 436
    .line 437
    cmp-long v11, v18, v26

    .line 438
    .line 439
    if-eqz v11, :cond_2c

    .line 440
    .line 441
    if-eqz v23, :cond_29

    .line 442
    .line 443
    move/from16 v15, v32

    .line 444
    .line 445
    goto :goto_1d

    .line 446
    :cond_29
    move v15, v14

    .line 447
    :goto_1d
    if-eqz v11, :cond_2b

    .line 448
    .line 449
    if-eqz v15, :cond_2a

    .line 450
    .line 451
    const-wide/32 v18, 0x200000

    .line 452
    .line 453
    .line 454
    :goto_1e
    or-long v2, v2, v18

    .line 455
    .line 456
    goto :goto_1f

    .line 457
    :cond_2a
    const-wide/32 v18, 0x100000

    .line 458
    .line 459
    .line 460
    goto :goto_1e

    .line 461
    :cond_2b
    :goto_1f
    if-eqz v15, :cond_2c

    .line 462
    .line 463
    move/from16 v11, v22

    .line 464
    .line 465
    goto :goto_20

    .line 466
    :cond_2c
    move v11, v14

    .line 467
    :goto_20
    and-long v18, v2, v43

    .line 468
    .line 469
    cmp-long v15, v18, v26

    .line 470
    .line 471
    if-eqz v15, :cond_2e

    .line 472
    .line 473
    if-eqz v47, :cond_2d

    .line 474
    .line 475
    const-string v9, ""

    .line 476
    .line 477
    :cond_2d
    invoke-static {v9}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 478
    .line 479
    .line 480
    move-result-object v48

    .line 481
    :cond_2e
    move-object/from16 v9, v48

    .line 482
    .line 483
    and-long v18, v2, v45

    .line 484
    .line 485
    cmp-long v15, v18, v26

    .line 486
    .line 487
    if-eqz v15, :cond_31

    .line 488
    .line 489
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 490
    .line 491
    .line 492
    move-result v15

    .line 493
    and-long v18, v2, v30

    .line 494
    .line 495
    cmp-long v18, v18, v26

    .line 496
    .line 497
    if-eqz v18, :cond_30

    .line 498
    .line 499
    if-eqz v15, :cond_2f

    .line 500
    .line 501
    or-long v2, v2, v35

    .line 502
    .line 503
    goto :goto_21

    .line 504
    :cond_2f
    or-long v2, v2, v33

    .line 505
    .line 506
    :cond_30
    :goto_21
    xor-int/2addr v15, v13

    .line 507
    goto :goto_22

    .line 508
    :cond_31
    move v15, v14

    .line 509
    :goto_22
    and-long v18, v2, v39

    .line 510
    .line 511
    cmp-long v18, v18, v26

    .line 512
    .line 513
    if-eqz v18, :cond_35

    .line 514
    .line 515
    if-eqz v32, :cond_32

    .line 516
    .line 517
    goto :goto_23

    .line 518
    :cond_32
    move v13, v15

    .line 519
    :goto_23
    if-eqz v18, :cond_34

    .line 520
    .line 521
    if-eqz v13, :cond_33

    .line 522
    .line 523
    const-wide/16 v18, 0x2000

    .line 524
    .line 525
    :goto_24
    or-long v2, v2, v18

    .line 526
    .line 527
    goto :goto_25

    .line 528
    :cond_33
    const-wide/16 v18, 0x1000

    .line 529
    .line 530
    goto :goto_24

    .line 531
    :cond_34
    :goto_25
    if-eqz v13, :cond_35

    .line 532
    .line 533
    move/from16 v14, v22

    .line 534
    .line 535
    :cond_35
    and-long v18, v2, v37

    .line 536
    .line 537
    cmp-long v13, v18, v26

    .line 538
    .line 539
    if-eqz v13, :cond_36

    .line 540
    .line 541
    iget-object v13, v1, Lq8/Mb;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 542
    .line 543
    invoke-static {v13, v0}, Lq8/I8;->z(Landroid/view/View;F)V

    .line 544
    .line 545
    .line 546
    iget-object v13, v1, Lq8/Mb;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 547
    .line 548
    invoke-static {v13, v0}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 549
    .line 550
    .line 551
    :cond_36
    and-long v15, v2, v16

    .line 552
    .line 553
    cmp-long v0, v15, v26

    .line 554
    .line 555
    if-eqz v0, :cond_37

    .line 556
    .line 557
    iget-object v0, v1, Lq8/Mb;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 558
    .line 559
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 560
    .line 561
    .line 562
    :cond_37
    and-long v15, v2, v28

    .line 563
    .line 564
    cmp-long v0, v15, v26

    .line 565
    .line 566
    if-eqz v0, :cond_38

    .line 567
    .line 568
    iget-object v0, v1, Lq8/Mb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 569
    .line 570
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 571
    .line 572
    .line 573
    iget-object v0, v1, Lq8/Mb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 574
    .line 575
    invoke-virtual {v0, v12}, Landroid/view/View;->setVisibility(I)V

    .line 576
    .line 577
    .line 578
    :cond_38
    and-long v11, v2, v30

    .line 579
    .line 580
    cmp-long v0, v11, v26

    .line 581
    .line 582
    if-eqz v0, :cond_39

    .line 583
    .line 584
    iget-object v0, v1, Lq8/Mb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 585
    .line 586
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 587
    .line 588
    .line 589
    iget-object v0, v1, Lq8/Mb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 590
    .line 591
    invoke-virtual {v0, v10}, Landroid/view/View;->setVisibility(I)V

    .line 592
    .line 593
    .line 594
    :cond_39
    and-long v7, v2, v43

    .line 595
    .line 596
    cmp-long v0, v7, v26

    .line 597
    .line 598
    if-eqz v0, :cond_3a

    .line 599
    .line 600
    iget-object v0, v1, Lq8/Mb;->a0:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 601
    .line 602
    invoke-static {v0, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 603
    .line 604
    .line 605
    :cond_3a
    and-long v7, v2, v20

    .line 606
    .line 607
    cmp-long v0, v7, v26

    .line 608
    .line 609
    if-eqz v0, :cond_3b

    .line 610
    .line 611
    iget-object v0, v1, Lq8/Mb;->a0:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 612
    .line 613
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 614
    .line 615
    .line 616
    iget-object v0, v1, Lq8/Mb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 617
    .line 618
    invoke-static {v0, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 619
    .line 620
    .line 621
    iget-object v0, v1, Lq8/Mb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 622
    .line 623
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 624
    .line 625
    .line 626
    :cond_3b
    and-long v2, v2, v39

    .line 627
    .line 628
    cmp-long v0, v2, v26

    .line 629
    .line 630
    if-eqz v0, :cond_3c

    .line 631
    .line 632
    iget-object v0, v1, Lq8/Mb;->a0:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 633
    .line 634
    invoke-virtual {v0, v14}, Landroid/view/View;->setVisibility(I)V

    .line 635
    .line 636
    .line 637
    :cond_3c
    return-void

    .line 638
    :catchall_0
    move-exception v0

    .line 639
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 640
    throw v0
.end method

.method public final o0(Ljava/lang/Float;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Mb;->g0:Ljava/lang/Float;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Nb;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Nb;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xb5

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

.method public final p0(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Mb;->f0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Nb;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Nb;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x15a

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

.method public final q0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Mb;->e0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Nb;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Nb;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x15b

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

.method public final r0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Mb;->d0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Nb;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Nb;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x15c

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

.method public final s0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Mb;->c0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Nb;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Nb;->h0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x15d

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
    iget-wide v0, p0, Lq8/Nb;->h0:J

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
    const-wide/16 v0, 0x20

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Nb;->h0:J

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
