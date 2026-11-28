.class public final Lla/C0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lmh/w;Loi/a;ILjava/lang/String;FJJZZLz0/n;II)V
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lmh/w;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;I",
            "Ljava/lang/String;",
            "FJJZZ",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-wide/from16 v6, p5

    .line 8
    .line 9
    move-wide/from16 v8, p7

    .line 10
    .line 11
    move/from16 v0, p12

    .line 12
    .line 13
    move/from16 v2, p13

    .line 14
    .line 15
    const v5, -0x6f9acb09

    .line 16
    .line 17
    .line 18
    move-object/from16 v10, p11

    .line 19
    .line 20
    invoke-interface {v10, v5}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    and-int/lit8 v10, v0, 0x6

    .line 25
    .line 26
    if-nez v10, :cond_1

    .line 27
    .line 28
    invoke-virtual {v5, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v10

    .line 32
    if-eqz v10, :cond_0

    .line 33
    .line 34
    const/4 v10, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v10, 0x2

    .line 37
    :goto_0
    or-int/2addr v10, v0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v10, v0

    .line 40
    :goto_1
    and-int/lit8 v12, v0, 0x30

    .line 41
    .line 42
    if-nez v12, :cond_3

    .line 43
    .line 44
    move-object/from16 v12, p1

    .line 45
    .line 46
    invoke-virtual {v5, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v13

    .line 50
    if-eqz v13, :cond_2

    .line 51
    .line 52
    const/16 v13, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v13, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v10, v13

    .line 58
    goto :goto_3

    .line 59
    :cond_3
    move-object/from16 v12, p1

    .line 60
    .line 61
    :goto_3
    and-int/lit16 v13, v0, 0x180

    .line 62
    .line 63
    if-nez v13, :cond_5

    .line 64
    .line 65
    invoke-virtual {v5, v3}, Lz0/q;->e(I)Z

    .line 66
    .line 67
    .line 68
    move-result v13

    .line 69
    if-eqz v13, :cond_4

    .line 70
    .line 71
    const/16 v13, 0x100

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_4
    const/16 v13, 0x80

    .line 75
    .line 76
    :goto_4
    or-int/2addr v10, v13

    .line 77
    :cond_5
    and-int/lit16 v13, v0, 0xc00

    .line 78
    .line 79
    if-nez v13, :cond_7

    .line 80
    .line 81
    invoke-virtual {v5, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v13

    .line 85
    if-eqz v13, :cond_6

    .line 86
    .line 87
    const/16 v13, 0x800

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_6
    const/16 v13, 0x400

    .line 91
    .line 92
    :goto_5
    or-int/2addr v10, v13

    .line 93
    :cond_7
    and-int/lit16 v13, v0, 0x6000

    .line 94
    .line 95
    if-nez v13, :cond_9

    .line 96
    .line 97
    move/from16 v13, p4

    .line 98
    .line 99
    invoke-virtual {v5, v13}, Lz0/q;->d(F)Z

    .line 100
    .line 101
    .line 102
    move-result v14

    .line 103
    if-eqz v14, :cond_8

    .line 104
    .line 105
    const/16 v14, 0x4000

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_8
    const/16 v14, 0x2000

    .line 109
    .line 110
    :goto_6
    or-int/2addr v10, v14

    .line 111
    goto :goto_7

    .line 112
    :cond_9
    move/from16 v13, p4

    .line 113
    .line 114
    :goto_7
    const/high16 v14, 0x30000

    .line 115
    .line 116
    and-int/2addr v14, v0

    .line 117
    if-nez v14, :cond_b

    .line 118
    .line 119
    invoke-virtual {v5, v6, v7}, Lz0/q;->f(J)Z

    .line 120
    .line 121
    .line 122
    move-result v14

    .line 123
    if-eqz v14, :cond_a

    .line 124
    .line 125
    const/high16 v14, 0x20000

    .line 126
    .line 127
    goto :goto_8

    .line 128
    :cond_a
    const/high16 v14, 0x10000

    .line 129
    .line 130
    :goto_8
    or-int/2addr v10, v14

    .line 131
    :cond_b
    const/high16 v14, 0x180000

    .line 132
    .line 133
    and-int/2addr v14, v0

    .line 134
    if-nez v14, :cond_d

    .line 135
    .line 136
    invoke-virtual {v5, v8, v9}, Lz0/q;->f(J)Z

    .line 137
    .line 138
    .line 139
    move-result v14

    .line 140
    if-eqz v14, :cond_c

    .line 141
    .line 142
    const/high16 v14, 0x100000

    .line 143
    .line 144
    goto :goto_9

    .line 145
    :cond_c
    const/high16 v14, 0x80000

    .line 146
    .line 147
    :goto_9
    or-int/2addr v10, v14

    .line 148
    :cond_d
    and-int/lit16 v14, v2, 0x80

    .line 149
    .line 150
    const/high16 v15, 0xc00000

    .line 151
    .line 152
    if-eqz v14, :cond_f

    .line 153
    .line 154
    or-int/2addr v10, v15

    .line 155
    :cond_e
    move/from16 v15, p9

    .line 156
    .line 157
    goto :goto_b

    .line 158
    :cond_f
    and-int/2addr v15, v0

    .line 159
    if-nez v15, :cond_e

    .line 160
    .line 161
    move/from16 v15, p9

    .line 162
    .line 163
    invoke-virtual {v5, v15}, Lz0/q;->c(Z)Z

    .line 164
    .line 165
    .line 166
    move-result v16

    .line 167
    if-eqz v16, :cond_10

    .line 168
    .line 169
    const/high16 v16, 0x800000

    .line 170
    .line 171
    goto :goto_a

    .line 172
    :cond_10
    const/high16 v16, 0x400000

    .line 173
    .line 174
    :goto_a
    or-int v10, v10, v16

    .line 175
    .line 176
    :goto_b
    and-int/lit16 v11, v2, 0x100

    .line 177
    .line 178
    const/high16 v16, 0x6000000

    .line 179
    .line 180
    if-eqz v11, :cond_11

    .line 181
    .line 182
    or-int v10, v10, v16

    .line 183
    .line 184
    move/from16 v0, p10

    .line 185
    .line 186
    goto :goto_d

    .line 187
    :cond_11
    and-int v16, v0, v16

    .line 188
    .line 189
    move/from16 v0, p10

    .line 190
    .line 191
    if-nez v16, :cond_13

    .line 192
    .line 193
    invoke-virtual {v5, v0}, Lz0/q;->c(Z)Z

    .line 194
    .line 195
    .line 196
    move-result v16

    .line 197
    if-eqz v16, :cond_12

    .line 198
    .line 199
    const/high16 v16, 0x4000000

    .line 200
    .line 201
    goto :goto_c

    .line 202
    :cond_12
    const/high16 v16, 0x2000000

    .line 203
    .line 204
    :goto_c
    or-int v10, v10, v16

    .line 205
    .line 206
    :cond_13
    :goto_d
    const v16, 0x2492493

    .line 207
    .line 208
    .line 209
    and-int v0, v10, v16

    .line 210
    .line 211
    const v2, 0x2492492

    .line 212
    .line 213
    .line 214
    if-ne v0, v2, :cond_15

    .line 215
    .line 216
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-nez v0, :cond_14

    .line 221
    .line 222
    goto :goto_e

    .line 223
    :cond_14
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 224
    .line 225
    .line 226
    move/from16 v11, p10

    .line 227
    .line 228
    move-object/from16 v21, v5

    .line 229
    .line 230
    move v10, v15

    .line 231
    goto/16 :goto_18

    .line 232
    .line 233
    :cond_15
    :goto_e
    if-eqz v14, :cond_16

    .line 234
    .line 235
    const/4 v2, 0x0

    .line 236
    goto :goto_f

    .line 237
    :cond_16
    move v2, v15

    .line 238
    :goto_f
    if-eqz v11, :cond_17

    .line 239
    .line 240
    const/4 v11, 0x1

    .line 241
    goto :goto_10

    .line 242
    :cond_17
    move/from16 v11, p10

    .line 243
    .line 244
    :goto_10
    sget-wide v14, LV0/y;->e:J

    .line 245
    .line 246
    const v0, 0x3d23d70a    # 0.04f

    .line 247
    .line 248
    .line 249
    invoke-static {v14, v15, v0}, LV0/y;->b(JF)J

    .line 250
    .line 251
    .line 252
    move-result-wide v14

    .line 253
    const v0, 0x3da3d70a    # 0.08f

    .line 254
    .line 255
    .line 256
    move/from16 v17, v10

    .line 257
    .line 258
    move/from16 p10, v11

    .line 259
    .line 260
    invoke-static {v8, v9, v0}, LV0/y;->b(JF)J

    .line 261
    .line 262
    .line 263
    move-result-wide v10

    .line 264
    if-eqz p10, :cond_18

    .line 265
    .line 266
    const/high16 v0, 0x3f800000    # 1.0f

    .line 267
    .line 268
    goto :goto_11

    .line 269
    :cond_18
    const v0, 0x3eb33333    # 0.35f

    .line 270
    .line 271
    .line 272
    :goto_11
    invoke-static {v5}, LRb/I;->e(Lz0/n;)Z

    .line 273
    .line 274
    .line 275
    move-result v18

    .line 276
    if-nez v2, :cond_19

    .line 277
    .line 278
    if-eqz v18, :cond_19

    .line 279
    .line 280
    const/16 v16, 0x1

    .line 281
    .line 282
    :goto_12
    move/from16 v24, v2

    .line 283
    .line 284
    goto :goto_13

    .line 285
    :cond_19
    const/16 v16, 0x0

    .line 286
    .line 287
    goto :goto_12

    .line 288
    :goto_13
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 289
    .line 290
    if-nez v24, :cond_1b

    .line 291
    .line 292
    if-eqz v18, :cond_1a

    .line 293
    .line 294
    goto :goto_14

    .line 295
    :cond_1a
    const/4 v9, 0x0

    .line 296
    goto :goto_16

    .line 297
    :cond_1b
    :goto_14
    invoke-static {v2, v0}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 298
    .line 299
    .line 300
    move-result-object v9

    .line 301
    sget-object v8, La0/h;->a:La0/g;

    .line 302
    .line 303
    sget-object v12, Lla/D0;->l:La1/j;

    .line 304
    .line 305
    new-instance v13, LS0/x;

    .line 306
    .line 307
    invoke-direct {v13, v8, v12}, LS0/x;-><init>(LV0/f0;La1/j;)V

    .line 308
    .line 309
    .line 310
    invoke-interface {v9, v13}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 311
    .line 312
    .line 313
    move-result-object v8

    .line 314
    if-eqz v16, :cond_1c

    .line 315
    .line 316
    const/4 v9, 0x0

    .line 317
    const/4 v12, 0x6

    .line 318
    invoke-static {v2, v1, v9, v12}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 319
    .line 320
    .line 321
    move-result-object v9

    .line 322
    goto :goto_15

    .line 323
    :cond_1c
    move-object v9, v2

    .line 324
    :goto_15
    invoke-interface {v8, v9}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 325
    .line 326
    .line 327
    move-result-object v8

    .line 328
    move-object v9, v8

    .line 329
    :goto_16
    sget-object v8, La0/h;->a:La0/g;

    .line 330
    .line 331
    invoke-static {v2, v8}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 332
    .line 333
    .line 334
    move-result-object v8

    .line 335
    if-eqz v16, :cond_1d

    .line 336
    .line 337
    new-instance v25, Lmh/x;

    .line 338
    .line 339
    sget-wide v26, LV0/y;->h:J

    .line 340
    .line 341
    new-instance v12, Lmh/z;

    .line 342
    .line 343
    const/16 v13, 0x11

    .line 344
    .line 345
    move-object/from16 v16, v9

    .line 346
    .line 347
    const/4 v9, 0x0

    .line 348
    invoke-direct {v12, v10, v11, v13, v9}, Lmh/z;-><init>(JILV0/v;)V

    .line 349
    .line 350
    .line 351
    sget v29, Lla/D0;->j:F

    .line 352
    .line 353
    const/16 v31, 0x10

    .line 354
    .line 355
    const/16 v30, 0x0

    .line 356
    .line 357
    move-object/from16 v28, v12

    .line 358
    .line 359
    invoke-direct/range {v25 .. v31}, Lmh/x;-><init>(JLmh/z;FFI)V

    .line 360
    .line 361
    .line 362
    move-object/from16 v11, v25

    .line 363
    .line 364
    const/4 v10, 0x4

    .line 365
    invoke-static {v2, v1, v11, v9, v10}, Lmh/h;->b(LO0/i;Lmh/w;Lmh/x;Loi/l;I)LO0/i;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    goto :goto_17

    .line 370
    :cond_1d
    move-object/from16 v16, v9

    .line 371
    .line 372
    if-eqz v24, :cond_1e

    .line 373
    .line 374
    goto :goto_17

    .line 375
    :cond_1e
    sget-object v9, LV0/a0;->a:LV0/a0$a;

    .line 376
    .line 377
    invoke-static {v2, v10, v11, v9}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    :goto_17
    invoke-interface {v8, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 382
    .line 383
    .line 384
    move-result-object v2

    .line 385
    invoke-static {v2, v0}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 386
    .line 387
    .line 388
    move-result-object v8

    .line 389
    move/from16 v10, v17

    .line 390
    .line 391
    sget v17, Lla/D0;->k:F

    .line 392
    .line 393
    sget-object v19, Lla/D0;->m:La1/j;

    .line 394
    .line 395
    new-instance v0, Lla/C0$a;

    .line 396
    .line 397
    invoke-direct {v0, v3, v6, v7, v4}, Lla/C0$a;-><init>(IJLjava/lang/String;)V

    .line 398
    .line 399
    .line 400
    const v2, 0x76ef730a

    .line 401
    .line 402
    .line 403
    const/4 v9, 0x1

    .line 404
    invoke-static {v2, v9, v0, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 405
    .line 406
    .line 407
    move-result-object v20

    .line 408
    shr-int/lit8 v0, v10, 0x6

    .line 409
    .line 410
    and-int/lit16 v0, v0, 0x380

    .line 411
    .line 412
    const/high16 v2, 0x30d80000

    .line 413
    .line 414
    or-int/2addr v0, v2

    .line 415
    shr-int/lit8 v2, v10, 0xf

    .line 416
    .line 417
    and-int/lit16 v2, v2, 0x1c00

    .line 418
    .line 419
    or-int/2addr v0, v2

    .line 420
    shl-int/lit8 v2, v10, 0x9

    .line 421
    .line 422
    const v9, 0xe000

    .line 423
    .line 424
    .line 425
    and-int/2addr v2, v9

    .line 426
    or-int/2addr v0, v2

    .line 427
    shr-int/lit8 v2, v10, 0x3

    .line 428
    .line 429
    const/high16 v9, 0x70000

    .line 430
    .line 431
    and-int/2addr v2, v9

    .line 432
    or-int v22, v0, v2

    .line 433
    .line 434
    const/16 v23, 0x0

    .line 435
    .line 436
    const/16 v18, 0x1

    .line 437
    .line 438
    move-object/from16 v12, p1

    .line 439
    .line 440
    move/from16 v10, p4

    .line 441
    .line 442
    move/from16 v11, p10

    .line 443
    .line 444
    move-object/from16 v21, v5

    .line 445
    .line 446
    move-object/from16 v9, v16

    .line 447
    .line 448
    move-wide v15, v14

    .line 449
    move-wide/from16 v13, p7

    .line 450
    .line 451
    invoke-static/range {v8 .. v23}, LSb/e0;->a(LO0/i;LO0/i;FZLoi/a;JJFILa1/j;LH0/h;Lz0/n;II)V

    .line 452
    .line 453
    .line 454
    move/from16 v10, v24

    .line 455
    .line 456
    :goto_18
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 457
    .line 458
    .line 459
    move-result-object v14

    .line 460
    if-eqz v14, :cond_1f

    .line 461
    .line 462
    new-instance v0, Lla/w0;

    .line 463
    .line 464
    move-object/from16 v2, p1

    .line 465
    .line 466
    move/from16 v5, p4

    .line 467
    .line 468
    move-wide/from16 v8, p7

    .line 469
    .line 470
    move/from16 v12, p12

    .line 471
    .line 472
    move/from16 v13, p13

    .line 473
    .line 474
    invoke-direct/range {v0 .. v13}, Lla/w0;-><init>(Lmh/w;Loi/a;ILjava/lang/String;FJJZZII)V

    .line 475
    .line 476
    .line 477
    iput-object v0, v14, Lz0/S0;->d:Loi/p;

    .line 478
    .line 479
    :cond_1f
    return-void
.end method

.method public static final b(Lla/v0;LO0/i$a;FLz0/n;I)V
    .locals 11

    .line 1
    const-string v0, "headerInfo"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x3a275fd0

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v8

    .line 13
    and-int/lit8 p3, p4, 0x6

    .line 14
    .line 15
    if-nez p3, :cond_1

    .line 16
    .line 17
    invoke-virtual {v8, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    const/4 p3, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p3, 0x2

    .line 26
    :goto_0
    or-int/2addr p3, p4

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move p3, p4

    .line 29
    :goto_1
    or-int/lit8 p3, p3, 0x30

    .line 30
    .line 31
    and-int/lit16 v0, p4, 0x180

    .line 32
    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    invoke-virtual {v8, p2}, Lz0/q;->d(F)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    const/16 v0, 0x100

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    const/16 v0, 0x80

    .line 45
    .line 46
    :goto_2
    or-int/2addr p3, v0

    .line 47
    :cond_3
    and-int/lit16 v0, p3, 0x93

    .line 48
    .line 49
    const/16 v1, 0x92

    .line 50
    .line 51
    if-ne v0, v1, :cond_5

    .line 52
    .line 53
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_4

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_4
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 61
    .line 62
    .line 63
    move-object v1, p0

    .line 64
    move v6, p2

    .line 65
    goto/16 :goto_8

    .line 66
    .line 67
    :cond_5
    :goto_3
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 68
    .line 69
    const/4 v0, 0x1

    .line 70
    const/4 v1, 0x0

    .line 71
    iget-object v2, p0, Lla/v0;->b:Ljava/lang/String;

    .line 72
    .line 73
    if-eqz v2, :cond_6

    .line 74
    .line 75
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_7

    .line 80
    .line 81
    :cond_6
    iget-object v2, p0, Lla/v0;->d:Ljava/lang/String;

    .line 82
    .line 83
    if-eqz v2, :cond_8

    .line 84
    .line 85
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_7

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_7
    move v2, v0

    .line 93
    goto :goto_5

    .line 94
    :cond_8
    :goto_4
    move v2, v1

    .line 95
    :goto_5
    const v3, 0x5eb5c886

    .line 96
    .line 97
    .line 98
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 99
    .line 100
    .line 101
    if-eqz v2, :cond_9

    .line 102
    .line 103
    const-wide/16 v2, 0x0

    .line 104
    .line 105
    invoke-static {v2, v3, v8, v0}, LRb/a;->a(JLz0/n;I)J

    .line 106
    .line 107
    .line 108
    move-result-wide v2

    .line 109
    goto :goto_6

    .line 110
    :cond_9
    sget-wide v2, LV0/y;->h:J

    .line 111
    .line 112
    :goto_6
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 113
    .line 114
    .line 115
    const/high16 v4, 0x3f800000    # 1.0f

    .line 116
    .line 117
    invoke-static {p1, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    const/4 v6, 0x3

    .line 122
    const/4 v7, 0x0

    .line 123
    invoke-static {v5, v7, v6}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    const v6, 0x5eb5e473

    .line 128
    .line 129
    .line 130
    invoke-virtual {v8, v6}, Lz0/q;->P(I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 138
    .line 139
    if-ne v6, v7, :cond_a

    .line 140
    .line 141
    new-instance v6, LS/Z;

    .line 142
    .line 143
    const/4 v7, 0x5

    .line 144
    invoke-direct {v6, v7}, LS/Z;-><init>(I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    :cond_a
    check-cast v6, Loi/l;

    .line 151
    .line 152
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 153
    .line 154
    .line 155
    invoke-static {v5, v6}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    sget-object v6, LO0/c$a;->a:LO0/e;

    .line 160
    .line 161
    invoke-static {v6, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    iget-wide v6, v8, Lz0/q;->T:J

    .line 166
    .line 167
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 168
    .line 169
    .line 170
    move-result v6

    .line 171
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    invoke-static {v5, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 180
    .line 181
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 185
    .line 186
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 187
    .line 188
    .line 189
    iget-boolean v10, v8, Lz0/q;->S:Z

    .line 190
    .line 191
    if-eqz v10, :cond_b

    .line 192
    .line 193
    invoke-virtual {v8, v9}, Lz0/q;->H(Loi/a;)V

    .line 194
    .line 195
    .line 196
    goto :goto_7

    .line 197
    :cond_b
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 198
    .line 199
    .line 200
    :goto_7
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 201
    .line 202
    invoke-static {v1, v9, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 206
    .line 207
    invoke-static {v7, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 215
    .line 216
    invoke-static {v8, v1, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 217
    .line 218
    .line 219
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 220
    .line 221
    invoke-static {v8, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 222
    .line 223
    .line 224
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 225
    .line 226
    invoke-static {v5, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 227
    .line 228
    .line 229
    sget-object v1, LV0/a0;->a:LV0/a0$a;

    .line 230
    .line 231
    invoke-static {p1, v2, v3, v1}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-static {v1, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    and-int/lit8 v1, p3, 0xe

    .line 240
    .line 241
    const v5, 0xe000

    .line 242
    .line 243
    .line 244
    shl-int/lit8 p3, p3, 0x6

    .line 245
    .line 246
    and-int/2addr p3, v5

    .line 247
    or-int v9, v1, p3

    .line 248
    .line 249
    const/4 v5, 0x0

    .line 250
    const/4 v7, 0x0

    .line 251
    const/16 v10, 0x28

    .line 252
    .line 253
    move-object v1, p0

    .line 254
    move v6, p2

    .line 255
    invoke-static/range {v1 .. v10}, Lla/p0;->a(Lla/v0;JLO0/i;ZFLoi/r;Lz0/n;II)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 259
    .line 260
    .line 261
    :goto_8
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    if-eqz p0, :cond_c

    .line 266
    .line 267
    new-instance p2, Lla/x0;

    .line 268
    .line 269
    invoke-direct {p2, v1, p1, v6, p4}, Lla/x0;-><init>(Lla/v0;LO0/i$a;FI)V

    .line 270
    .line 271
    .line 272
    iput-object p2, p0, Lz0/S0;->d:Loi/p;

    .line 273
    .line 274
    :cond_c
    return-void
.end method

.method public static final c(LO0/i$a;Lmh/w;ZJLoi/a;Loi/a;Loi/a;ZZLz0/n;I)V
    .locals 24

    .line 1
    move/from16 v3, p2

    .line 2
    .line 3
    move-wide/from16 v9, p3

    .line 4
    .line 5
    move/from16 v0, p11

    .line 6
    .line 7
    const v1, -0x176e8cfd

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p10

    .line 11
    .line 12
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v15

    .line 16
    or-int/lit8 v1, v0, 0x6

    .line 17
    .line 18
    and-int/lit8 v2, v0, 0x30

    .line 19
    .line 20
    move-object/from16 v4, p1

    .line 21
    .line 22
    if-nez v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {v15, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    const/16 v2, 0x20

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/16 v2, 0x10

    .line 34
    .line 35
    :goto_0
    or-int/2addr v1, v2

    .line 36
    :cond_1
    and-int/lit16 v2, v0, 0x180

    .line 37
    .line 38
    if-nez v2, :cond_3

    .line 39
    .line 40
    invoke-virtual {v15, v3}, Lz0/q;->c(Z)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    const/16 v2, 0x100

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/16 v2, 0x80

    .line 50
    .line 51
    :goto_1
    or-int/2addr v1, v2

    .line 52
    :cond_3
    and-int/lit16 v2, v0, 0xc00

    .line 53
    .line 54
    if-nez v2, :cond_5

    .line 55
    .line 56
    invoke-virtual {v15, v9, v10}, Lz0/q;->f(J)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_4

    .line 61
    .line 62
    const/16 v2, 0x800

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v2, 0x400

    .line 66
    .line 67
    :goto_2
    or-int/2addr v1, v2

    .line 68
    :cond_5
    and-int/lit16 v2, v0, 0x6000

    .line 69
    .line 70
    move-object/from16 v5, p5

    .line 71
    .line 72
    if-nez v2, :cond_7

    .line 73
    .line 74
    invoke-virtual {v15, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_6

    .line 79
    .line 80
    const/16 v2, 0x4000

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_6
    const/16 v2, 0x2000

    .line 84
    .line 85
    :goto_3
    or-int/2addr v1, v2

    .line 86
    :cond_7
    const/high16 v2, 0x30000

    .line 87
    .line 88
    and-int/2addr v2, v0

    .line 89
    if-nez v2, :cond_9

    .line 90
    .line 91
    move-object/from16 v2, p6

    .line 92
    .line 93
    invoke-virtual {v15, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_8

    .line 98
    .line 99
    const/high16 v6, 0x20000

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_8
    const/high16 v6, 0x10000

    .line 103
    .line 104
    :goto_4
    or-int/2addr v1, v6

    .line 105
    goto :goto_5

    .line 106
    :cond_9
    move-object/from16 v2, p6

    .line 107
    .line 108
    :goto_5
    const/high16 v6, 0x180000

    .line 109
    .line 110
    and-int/2addr v6, v0

    .line 111
    if-nez v6, :cond_b

    .line 112
    .line 113
    move-object/from16 v6, p7

    .line 114
    .line 115
    invoke-virtual {v15, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    if-eqz v7, :cond_a

    .line 120
    .line 121
    const/high16 v7, 0x100000

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_a
    const/high16 v7, 0x80000

    .line 125
    .line 126
    :goto_6
    or-int/2addr v1, v7

    .line 127
    goto :goto_7

    .line 128
    :cond_b
    move-object/from16 v6, p7

    .line 129
    .line 130
    :goto_7
    const/high16 v7, 0xc00000

    .line 131
    .line 132
    and-int/2addr v7, v0

    .line 133
    move/from16 v14, p8

    .line 134
    .line 135
    if-nez v7, :cond_d

    .line 136
    .line 137
    invoke-virtual {v15, v14}, Lz0/q;->c(Z)Z

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    if-eqz v7, :cond_c

    .line 142
    .line 143
    const/high16 v7, 0x800000

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_c
    const/high16 v7, 0x400000

    .line 147
    .line 148
    :goto_8
    or-int/2addr v1, v7

    .line 149
    :cond_d
    const/high16 v7, 0x6000000

    .line 150
    .line 151
    and-int/2addr v7, v0

    .line 152
    if-nez v7, :cond_f

    .line 153
    .line 154
    move/from16 v7, p9

    .line 155
    .line 156
    invoke-virtual {v15, v7}, Lz0/q;->c(Z)Z

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    if-eqz v8, :cond_e

    .line 161
    .line 162
    const/high16 v8, 0x4000000

    .line 163
    .line 164
    goto :goto_9

    .line 165
    :cond_e
    const/high16 v8, 0x2000000

    .line 166
    .line 167
    :goto_9
    or-int/2addr v1, v8

    .line 168
    goto :goto_a

    .line 169
    :cond_f
    move/from16 v7, p9

    .line 170
    .line 171
    :goto_a
    const v8, 0x2492493

    .line 172
    .line 173
    .line 174
    and-int/2addr v8, v1

    .line 175
    const v11, 0x2492492

    .line 176
    .line 177
    .line 178
    if-ne v8, v11, :cond_11

    .line 179
    .line 180
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 181
    .line 182
    .line 183
    move-result v8

    .line 184
    if-nez v8, :cond_10

    .line 185
    .line 186
    goto :goto_b

    .line 187
    :cond_10
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 188
    .line 189
    .line 190
    move-object/from16 v1, p0

    .line 191
    .line 192
    goto/16 :goto_11

    .line 193
    .line 194
    :cond_11
    :goto_b
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 195
    .line 196
    sget-wide v11, LV0/y;->e:J

    .line 197
    .line 198
    const v13, 0x3ca3d70a    # 0.02f

    .line 199
    .line 200
    .line 201
    invoke-static {v11, v12, v13}, LV0/y;->b(JF)J

    .line 202
    .line 203
    .line 204
    move-result-wide v11

    .line 205
    invoke-static {v9, v10, v13}, LV0/y;->b(JF)J

    .line 206
    .line 207
    .line 208
    move-result-wide v18

    .line 209
    const/high16 v13, 0x3f800000    # 1.0f

    .line 210
    .line 211
    invoke-static {v8, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 212
    .line 213
    .line 214
    move-result-object v13

    .line 215
    sget-object v0, LO0/c$a;->k:LO0/e$b;

    .line 216
    .line 217
    move/from16 p10, v1

    .line 218
    .line 219
    sget-object v1, LS/e;->e:LS/e$c;

    .line 220
    .line 221
    const/16 v2, 0x36

    .line 222
    .line 223
    invoke-static {v1, v0, v15, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iget-wide v1, v15, Lz0/q;->T:J

    .line 228
    .line 229
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    invoke-static {v13, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 238
    .line 239
    .line 240
    move-result-object v13

    .line 241
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 242
    .line 243
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    move/from16 p0, v1

    .line 247
    .line 248
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 249
    .line 250
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 251
    .line 252
    .line 253
    iget-boolean v3, v15, Lz0/q;->S:Z

    .line 254
    .line 255
    if-eqz v3, :cond_12

    .line 256
    .line 257
    invoke-virtual {v15, v1}, Lz0/q;->H(Loi/a;)V

    .line 258
    .line 259
    .line 260
    goto :goto_c

    .line 261
    :cond_12
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 262
    .line 263
    .line 264
    :goto_c
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 265
    .line 266
    invoke-static {v0, v1, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 267
    .line 268
    .line 269
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 270
    .line 271
    invoke-static {v2, v0, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 272
    .line 273
    .line 274
    invoke-static/range {p0 .. p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 279
    .line 280
    invoke-static {v15, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 281
    .line 282
    .line 283
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 284
    .line 285
    invoke-static {v15, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 286
    .line 287
    .line 288
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 289
    .line 290
    invoke-static {v13, v0, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 291
    .line 292
    .line 293
    const v0, 0x7f14022f

    .line 294
    .line 295
    .line 296
    invoke-static {v15, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    move-object v1, v8

    .line 301
    sget v8, Lla/D0;->a:F

    .line 302
    .line 303
    shr-int/lit8 v2, p10, 0x3

    .line 304
    .line 305
    and-int/lit8 v2, v2, 0xe

    .line 306
    .line 307
    or-int/lit16 v3, v2, 0x6180

    .line 308
    .line 309
    shr-int/lit8 v13, p10, 0x9

    .line 310
    .line 311
    and-int/lit8 v13, v13, 0x70

    .line 312
    .line 313
    or-int/2addr v3, v13

    .line 314
    shl-int/lit8 v13, p10, 0x6

    .line 315
    .line 316
    const/high16 v16, 0x70000

    .line 317
    .line 318
    and-int v20, v13, v16

    .line 319
    .line 320
    or-int v3, v3, v20

    .line 321
    .line 322
    shl-int/lit8 v13, p10, 0x3

    .line 323
    .line 324
    const/high16 v21, 0xe000000

    .line 325
    .line 326
    and-int v13, v13, v21

    .line 327
    .line 328
    or-int v16, v3, v13

    .line 329
    .line 330
    const v6, 0x7f08036c

    .line 331
    .line 332
    .line 333
    const/4 v13, 0x0

    .line 334
    const/16 v17, 0x80

    .line 335
    .line 336
    move-object v7, v0

    .line 337
    invoke-static/range {v4 .. v17}, Lla/C0;->a(Lmh/w;Loi/a;ILjava/lang/String;FJJZZLz0/n;II)V

    .line 338
    .line 339
    .line 340
    move v0, v8

    .line 341
    move-wide/from16 v22, v11

    .line 342
    .line 343
    sget v3, Lla/D0;->c:F

    .line 344
    .line 345
    invoke-static {v1, v3}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 346
    .line 347
    .line 348
    move-result-object v4

    .line 349
    invoke-static {v4, v15}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 350
    .line 351
    .line 352
    const v4, 0x7f1407d1

    .line 353
    .line 354
    .line 355
    invoke-static {v15, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v7

    .line 359
    sget v8, Lla/D0;->b:F

    .line 360
    .line 361
    const v4, 0xc06180

    .line 362
    .line 363
    .line 364
    or-int/2addr v4, v2

    .line 365
    shr-int/lit8 v5, p10, 0xc

    .line 366
    .line 367
    and-int/lit8 v5, v5, 0x70

    .line 368
    .line 369
    or-int/2addr v4, v5

    .line 370
    or-int v16, v4, v20

    .line 371
    .line 372
    const/4 v13, 0x1

    .line 373
    const/4 v14, 0x0

    .line 374
    const v6, 0x7f08036d

    .line 375
    .line 376
    .line 377
    const/16 v17, 0x100

    .line 378
    .line 379
    move-object/from16 v4, p1

    .line 380
    .line 381
    move-wide/from16 v9, p3

    .line 382
    .line 383
    move-object/from16 v5, p6

    .line 384
    .line 385
    move-wide/from16 v11, v18

    .line 386
    .line 387
    invoke-static/range {v4 .. v17}, Lla/C0;->a(Lmh/w;Loi/a;ILjava/lang/String;FJJZZLz0/n;II)V

    .line 388
    .line 389
    .line 390
    invoke-static {v1, v3}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 391
    .line 392
    .line 393
    move-result-object v3

    .line 394
    invoke-static {v3, v15}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 395
    .line 396
    .line 397
    if-eqz p2, :cond_13

    .line 398
    .line 399
    const v3, 0x7f0805e6

    .line 400
    .line 401
    .line 402
    :goto_d
    move v6, v3

    .line 403
    goto :goto_e

    .line 404
    :cond_13
    const v3, 0x7f0805e5

    .line 405
    .line 406
    .line 407
    goto :goto_d

    .line 408
    :goto_e
    const/4 v3, 0x0

    .line 409
    if-eqz p2, :cond_14

    .line 410
    .line 411
    const v4, 0x1582c044

    .line 412
    .line 413
    .line 414
    const v5, 0x7f140b6e

    .line 415
    .line 416
    .line 417
    :goto_f
    invoke-static {v15, v4, v5, v15, v3}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v3

    .line 421
    move-object v7, v3

    .line 422
    goto :goto_10

    .line 423
    :cond_14
    const v4, 0x15840149

    .line 424
    .line 425
    .line 426
    const v5, 0x7f140558

    .line 427
    .line 428
    .line 429
    goto :goto_f

    .line 430
    :goto_10
    or-int/lit16 v2, v2, 0x6000

    .line 431
    .line 432
    shr-int/lit8 v3, p10, 0xf

    .line 433
    .line 434
    and-int/lit8 v3, v3, 0x70

    .line 435
    .line 436
    or-int/2addr v2, v3

    .line 437
    or-int v2, v2, v20

    .line 438
    .line 439
    and-int v3, p10, v21

    .line 440
    .line 441
    or-int v16, v2, v3

    .line 442
    .line 443
    const/16 v17, 0x80

    .line 444
    .line 445
    const/4 v13, 0x0

    .line 446
    move-object/from16 v4, p1

    .line 447
    .line 448
    move-wide/from16 v9, p3

    .line 449
    .line 450
    move-object/from16 v5, p7

    .line 451
    .line 452
    move/from16 v14, p9

    .line 453
    .line 454
    move v8, v0

    .line 455
    move-wide/from16 v11, v22

    .line 456
    .line 457
    invoke-static/range {v4 .. v17}, Lla/C0;->a(Lmh/w;Loi/a;ILjava/lang/String;FJJZZLz0/n;II)V

    .line 458
    .line 459
    .line 460
    const/4 v0, 0x1

    .line 461
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 462
    .line 463
    .line 464
    :goto_11
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 465
    .line 466
    .line 467
    move-result-object v12

    .line 468
    if-eqz v12, :cond_15

    .line 469
    .line 470
    new-instance v0, Lla/B0;

    .line 471
    .line 472
    move-object/from16 v2, p1

    .line 473
    .line 474
    move/from16 v3, p2

    .line 475
    .line 476
    move-wide/from16 v4, p3

    .line 477
    .line 478
    move-object/from16 v6, p5

    .line 479
    .line 480
    move-object/from16 v7, p6

    .line 481
    .line 482
    move-object/from16 v8, p7

    .line 483
    .line 484
    move/from16 v9, p8

    .line 485
    .line 486
    move/from16 v10, p9

    .line 487
    .line 488
    move/from16 v11, p11

    .line 489
    .line 490
    invoke-direct/range {v0 .. v11}, Lla/B0;-><init>(LO0/i$a;Lmh/w;ZJLoi/a;Loi/a;Loi/a;ZZI)V

    .line 491
    .line 492
    .line 493
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 494
    .line 495
    :cond_15
    return-void
.end method

.method public static final d(Lla/v0;Lmh/w;LO0/i$a;Lz0/n;I)V
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v13, p4

    .line 6
    .line 7
    const v1, -0x5d002e70

    .line 8
    .line 9
    .line 10
    move-object/from16 v3, p3

    .line 11
    .line 12
    invoke-interface {v3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v11

    .line 16
    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x2

    .line 25
    :goto_0
    or-int/2addr v1, v13

    .line 26
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    const/16 v3, 0x20

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/16 v3, 0x10

    .line 36
    .line 37
    :goto_1
    or-int/2addr v1, v3

    .line 38
    or-int/lit16 v9, v1, 0x180

    .line 39
    .line 40
    and-int/lit16 v1, v9, 0x93

    .line 41
    .line 42
    const/16 v3, 0x92

    .line 43
    .line 44
    if-ne v1, v3, :cond_3

    .line 45
    .line 46
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 54
    .line 55
    .line 56
    move-object/from16 v14, p2

    .line 57
    .line 58
    move-object v5, v11

    .line 59
    goto/16 :goto_e

    .line 60
    .line 61
    :cond_3
    :goto_2
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 62
    .line 63
    invoke-static {v11}, LRb/a;->b(Lz0/n;)J

    .line 64
    .line 65
    .line 66
    move-result-wide v31

    .line 67
    const/4 v12, 0x1

    .line 68
    const/4 v14, 0x0

    .line 69
    iget-object v1, v0, Lla/v0;->e:Ljava/lang/String;

    .line 70
    .line 71
    if-eqz v1, :cond_5

    .line 72
    .line 73
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_4
    move v15, v14

    .line 81
    goto :goto_4

    .line 82
    :cond_5
    :goto_3
    move v15, v12

    .line 83
    :goto_4
    const/high16 v1, 0x3f800000    # 1.0f

    .line 84
    .line 85
    invoke-static {v10, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    sget-object v3, LO0/c$a;->n:LO0/e$a;

    .line 90
    .line 91
    sget-object v4, LS/e;->c:LS/e$l;

    .line 92
    .line 93
    const/16 v5, 0x30

    .line 94
    .line 95
    invoke-static {v4, v3, v11, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    iget-wide v4, v11, Lz0/q;->T:J

    .line 100
    .line 101
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    invoke-static {v1, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 114
    .line 115
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 119
    .line 120
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 121
    .line 122
    .line 123
    iget-boolean v8, v11, Lz0/q;->S:Z

    .line 124
    .line 125
    if-eqz v8, :cond_6

    .line 126
    .line 127
    invoke-virtual {v11, v6}, Lz0/q;->H(Loi/a;)V

    .line 128
    .line 129
    .line 130
    goto :goto_5

    .line 131
    :cond_6
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 132
    .line 133
    .line 134
    :goto_5
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 135
    .line 136
    invoke-static {v3, v8, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 140
    .line 141
    invoke-static {v5, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 142
    .line 143
    .line 144
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 149
    .line 150
    invoke-static {v11, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 151
    .line 152
    .line 153
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 154
    .line 155
    invoke-static {v11, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 156
    .line 157
    .line 158
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 159
    .line 160
    invoke-static {v1, v7, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 161
    .line 162
    .line 163
    sget v1, Lla/J1;->a:F

    .line 164
    .line 165
    invoke-static {v10, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-static {v1, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 170
    .line 171
    .line 172
    const v1, -0x28c4888e

    .line 173
    .line 174
    .line 175
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 176
    .line 177
    .line 178
    iget-object v2, v0, Lla/v0;->n:Ljava/lang/String;

    .line 179
    .line 180
    if-eqz v2, :cond_8

    .line 181
    .line 182
    shl-int/lit8 v1, v9, 0x3

    .line 183
    .line 184
    and-int/lit16 v1, v1, 0x380

    .line 185
    .line 186
    move-object/from16 v17, v6

    .line 187
    .line 188
    move v6, v1

    .line 189
    const/4 v1, 0x0

    .line 190
    move-object/from16 v18, v4

    .line 191
    .line 192
    iget-object v4, v0, Lla/v0;->o:Loi/a;

    .line 193
    .line 194
    move-object/from16 v33, v3

    .line 195
    .line 196
    move-object/from16 v34, v5

    .line 197
    .line 198
    move-object v5, v11

    .line 199
    move-object/from16 v11, v17

    .line 200
    .line 201
    move-object/from16 v35, v18

    .line 202
    .line 203
    move-object/from16 v3, p1

    .line 204
    .line 205
    invoke-static/range {v1 .. v6}, Lla/t0;->c(LO0/i$a;Ljava/lang/String;Lmh/w;Loi/a;Lz0/n;I)V

    .line 206
    .line 207
    .line 208
    if-nez v15, :cond_7

    .line 209
    .line 210
    sget v1, Lla/D0;->f:F

    .line 211
    .line 212
    goto :goto_6

    .line 213
    :cond_7
    sget v1, Lla/D0;->g:F

    .line 214
    .line 215
    :goto_6
    invoke-static {v10, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-static {v1, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 220
    .line 221
    .line 222
    goto :goto_7

    .line 223
    :cond_8
    move-object/from16 v33, v3

    .line 224
    .line 225
    move-object/from16 v35, v4

    .line 226
    .line 227
    move-object/from16 v34, v5

    .line 228
    .line 229
    move-object v5, v11

    .line 230
    move-object v11, v6

    .line 231
    :goto_7
    invoke-virtual {v5, v14}, Lz0/q;->Y(Z)V

    .line 232
    .line 233
    .line 234
    const/4 v1, 0x0

    .line 235
    if-nez v15, :cond_9

    .line 236
    .line 237
    const v2, 0x103ca101

    .line 238
    .line 239
    .line 240
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 241
    .line 242
    .line 243
    sget v2, Lla/D0;->d:F

    .line 244
    .line 245
    invoke-static {v10, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    sget v3, Lla/D0;->e:F

    .line 250
    .line 251
    invoke-static {v2, v1, v3, v12}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    sget-object v19, Lm1/k$a;->b:Lm1/k$a$e;

    .line 256
    .line 257
    sget-object v2, Lcom/apple/android/music/common/coil/a;->PNG:Lcom/apple/android/music/common/coil/a;

    .line 258
    .line 259
    invoke-virtual {v2}, Lcom/apple/android/music/common/coil/a;->a()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v18

    .line 263
    sget-object v2, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 264
    .line 265
    invoke-virtual {v2}, Lj7/a;->a()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v17

    .line 269
    const/16 v26, 0x0

    .line 270
    .line 271
    const v28, 0x36036

    .line 272
    .line 273
    .line 274
    const/high16 v15, 0x40400000    # 3.0f

    .line 275
    .line 276
    iget-object v2, v0, Lla/v0;->e:Ljava/lang/String;

    .line 277
    .line 278
    const/16 v20, 0x0

    .line 279
    .line 280
    const/16 v21, 0x0

    .line 281
    .line 282
    const/16 v22, 0x0

    .line 283
    .line 284
    const/16 v23, 0x0

    .line 285
    .line 286
    const/16 v24, 0x0

    .line 287
    .line 288
    const/16 v25, 0x0

    .line 289
    .line 290
    const/16 v29, 0x0

    .line 291
    .line 292
    const/16 v30, 0x1fc0

    .line 293
    .line 294
    move-object/from16 v16, v2

    .line 295
    .line 296
    move-object/from16 v27, v5

    .line 297
    .line 298
    move v2, v14

    .line 299
    move-object v14, v1

    .line 300
    invoke-static/range {v14 .. v30}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 304
    .line 305
    .line 306
    goto :goto_a

    .line 307
    :cond_9
    move v2, v14

    .line 308
    iget-object v3, v0, Lla/v0;->g:Ljava/lang/String;

    .line 309
    .line 310
    if-eqz v3, :cond_c

    .line 311
    .line 312
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 313
    .line 314
    .line 315
    move-result v4

    .line 316
    if-eqz v4, :cond_a

    .line 317
    .line 318
    goto :goto_9

    .line 319
    :cond_a
    const v4, 0x10488efd

    .line 320
    .line 321
    .line 322
    invoke-virtual {v5, v4}, Lz0/q;->P(I)V

    .line 323
    .line 324
    .line 325
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 326
    .line 327
    invoke-virtual {v5, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    check-cast v4, Lbc/l;

    .line 332
    .line 333
    iget v4, v4, Lbc/l;->b:F

    .line 334
    .line 335
    const/4 v6, 0x2

    .line 336
    invoke-static {v10, v4, v1, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    sget-object v4, LO0/c$a;->e:LO0/e;

    .line 341
    .line 342
    invoke-static {v4, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    iget-wide v14, v5, Lz0/q;->T:J

    .line 347
    .line 348
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 349
    .line 350
    .line 351
    move-result v6

    .line 352
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 353
    .line 354
    .line 355
    move-result-object v14

    .line 356
    invoke-static {v1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 361
    .line 362
    .line 363
    iget-boolean v15, v5, Lz0/q;->S:Z

    .line 364
    .line 365
    if-eqz v15, :cond_b

    .line 366
    .line 367
    invoke-virtual {v5, v11}, Lz0/q;->H(Loi/a;)V

    .line 368
    .line 369
    .line 370
    goto :goto_8

    .line 371
    :cond_b
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 372
    .line 373
    .line 374
    :goto_8
    invoke-static {v4, v8, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 375
    .line 376
    .line 377
    move-object/from16 v4, v33

    .line 378
    .line 379
    invoke-static {v14, v4, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 380
    .line 381
    .line 382
    move-object/from16 v4, v34

    .line 383
    .line 384
    move-object/from16 v8, v35

    .line 385
    .line 386
    invoke-static {v6, v5, v4, v5, v8}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 387
    .line 388
    .line 389
    invoke-static {v1, v7, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 390
    .line 391
    .line 392
    const/4 v1, 0x0

    .line 393
    invoke-static {v2, v1, v3, v5}, Lla/t0;->b(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v5, v12}, Lz0/q;->Y(Z)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 400
    .line 401
    .line 402
    goto :goto_a

    .line 403
    :cond_c
    :goto_9
    const v1, 0x104c9b11

    .line 404
    .line 405
    .line 406
    invoke-virtual {v5, v1}, Lz0/q;->P(I)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 410
    .line 411
    .line 412
    :goto_a
    sget v1, Lla/J1;->b:F

    .line 413
    .line 414
    invoke-static {v10, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-static {v1, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 419
    .line 420
    .line 421
    const v1, -0x28c39709

    .line 422
    .line 423
    .line 424
    invoke-virtual {v5, v1}, Lz0/q;->P(I)V

    .line 425
    .line 426
    .line 427
    and-int/lit8 v1, v9, 0xe

    .line 428
    .line 429
    const/4 v3, 0x4

    .line 430
    if-ne v1, v3, :cond_d

    .line 431
    .line 432
    move v14, v12

    .line 433
    goto :goto_b

    .line 434
    :cond_d
    move v14, v2

    .line 435
    :goto_b
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 440
    .line 441
    if-nez v14, :cond_e

    .line 442
    .line 443
    if-ne v3, v4, :cond_f

    .line 444
    .line 445
    :cond_e
    new-instance v3, LK/K0;

    .line 446
    .line 447
    const/4 v6, 0x7

    .line 448
    invoke-direct {v3, v0, v6}, LK/K0;-><init>(Ljava/lang/Object;I)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v5, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 452
    .line 453
    .line 454
    :cond_f
    move-object v6, v3

    .line 455
    check-cast v6, Loi/a;

    .line 456
    .line 457
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 458
    .line 459
    .line 460
    const v3, -0x28c38ec9

    .line 461
    .line 462
    .line 463
    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 464
    .line 465
    .line 466
    const/4 v3, 0x4

    .line 467
    if-ne v1, v3, :cond_10

    .line 468
    .line 469
    move v14, v12

    .line 470
    goto :goto_c

    .line 471
    :cond_10
    move v14, v2

    .line 472
    :goto_c
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    if-nez v14, :cond_11

    .line 477
    .line 478
    if-ne v3, v4, :cond_12

    .line 479
    .line 480
    :cond_11
    new-instance v3, LO4/u;

    .line 481
    .line 482
    const/16 v7, 0x9

    .line 483
    .line 484
    invoke-direct {v3, v0, v7}, LO4/u;-><init>(Ljava/lang/Object;I)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v5, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 488
    .line 489
    .line 490
    :cond_12
    move-object v7, v3

    .line 491
    check-cast v7, Loi/a;

    .line 492
    .line 493
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 494
    .line 495
    .line 496
    const v3, -0x28c38605

    .line 497
    .line 498
    .line 499
    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 500
    .line 501
    .line 502
    const/4 v3, 0x4

    .line 503
    if-ne v1, v3, :cond_13

    .line 504
    .line 505
    move v14, v12

    .line 506
    goto :goto_d

    .line 507
    :cond_13
    move v14, v2

    .line 508
    :goto_d
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    if-nez v14, :cond_14

    .line 513
    .line 514
    if-ne v1, v4, :cond_15

    .line 515
    .line 516
    :cond_14
    new-instance v1, LF7/l;

    .line 517
    .line 518
    const/16 v3, 0xc

    .line 519
    .line 520
    invoke-direct {v1, v0, v3}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v5, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    :cond_15
    move-object v8, v1

    .line 527
    check-cast v8, Loi/a;

    .line 528
    .line 529
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 530
    .line 531
    .line 532
    and-int/lit8 v1, v9, 0x70

    .line 533
    .line 534
    iget-boolean v9, v0, Lla/v0;->l:Z

    .line 535
    .line 536
    move-object v2, v10

    .line 537
    iget-boolean v10, v0, Lla/v0;->m:Z

    .line 538
    .line 539
    move v3, v12

    .line 540
    move v12, v1

    .line 541
    const/4 v1, 0x0

    .line 542
    move v4, v3

    .line 543
    iget-boolean v3, v0, Lla/v0;->k:Z

    .line 544
    .line 545
    move-object v14, v2

    .line 546
    move v15, v4

    .line 547
    move-object v11, v5

    .line 548
    move-wide/from16 v4, v31

    .line 549
    .line 550
    move-object/from16 v2, p1

    .line 551
    .line 552
    invoke-static/range {v1 .. v12}, Lla/C0;->c(LO0/i$a;Lmh/w;ZJLoi/a;Loi/a;Loi/a;ZZLz0/n;I)V

    .line 553
    .line 554
    .line 555
    move-object v5, v11

    .line 556
    invoke-virtual {v5, v15}, Lz0/q;->Y(Z)V

    .line 557
    .line 558
    .line 559
    :goto_e
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 560
    .line 561
    .line 562
    move-result-object v1

    .line 563
    if-eqz v1, :cond_16

    .line 564
    .line 565
    new-instance v3, Lla/y0;

    .line 566
    .line 567
    invoke-direct {v3, v0, v2, v14, v13}, Lla/y0;-><init>(Lla/v0;Lmh/w;LO0/i$a;I)V

    .line 568
    .line 569
    .line 570
    iput-object v3, v1, Lz0/S0;->d:Loi/p;

    .line 571
    .line 572
    :cond_16
    return-void
.end method

.method public static final e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;FLz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v4, p3

    .line 4
    .line 5
    move/from16 v5, p5

    .line 6
    .line 7
    const v0, 0x24c79797

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p4

    .line 11
    .line 12
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    and-int/lit8 v2, v5, 0x6

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v5

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v5

    .line 32
    :goto_1
    and-int/lit8 v3, v5, 0x30

    .line 33
    .line 34
    const/16 v6, 0x20

    .line 35
    .line 36
    move-object/from16 v9, p1

    .line 37
    .line 38
    if-nez v3, :cond_3

    .line 39
    .line 40
    invoke-virtual {v0, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    move v3, v6

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v3, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v2, v3

    .line 51
    :cond_3
    and-int/lit16 v3, v5, 0x180

    .line 52
    .line 53
    const/16 v7, 0x100

    .line 54
    .line 55
    move-object/from16 v11, p2

    .line 56
    .line 57
    if-nez v3, :cond_5

    .line 58
    .line 59
    invoke-virtual {v0, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_4

    .line 64
    .line 65
    move v3, v7

    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v3, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v2, v3

    .line 70
    :cond_5
    and-int/lit16 v3, v5, 0xc00

    .line 71
    .line 72
    if-nez v3, :cond_7

    .line 73
    .line 74
    invoke-virtual {v0, v4}, Lz0/q;->d(F)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_6

    .line 79
    .line 80
    const/16 v3, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v3, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v2, v3

    .line 86
    :cond_7
    and-int/lit16 v3, v2, 0x493

    .line 87
    .line 88
    const/16 v8, 0x492

    .line 89
    .line 90
    if-ne v3, v8, :cond_9

    .line 91
    .line 92
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-nez v3, :cond_8

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_8
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 100
    .line 101
    .line 102
    goto/16 :goto_e

    .line 103
    .line 104
    :cond_9
    :goto_5
    const/4 v3, 0x0

    .line 105
    if-eqz v1, :cond_a

    .line 106
    .line 107
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    goto :goto_6

    .line 112
    :cond_a
    move-object v8, v3

    .line 113
    :goto_6
    if-eqz v1, :cond_b

    .line 114
    .line 115
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    goto :goto_7

    .line 120
    :cond_b
    move-object v10, v3

    .line 121
    :goto_7
    const v12, 0x7c42dfa8

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v12}, Lz0/q;->P(I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    invoke-virtual {v0, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v10

    .line 135
    or-int/2addr v8, v10

    .line 136
    and-int/lit8 v10, v2, 0x70

    .line 137
    .line 138
    const/4 v12, 0x0

    .line 139
    const/4 v13, 0x1

    .line 140
    if-ne v10, v6, :cond_c

    .line 141
    .line 142
    move v6, v13

    .line 143
    goto :goto_8

    .line 144
    :cond_c
    move v6, v12

    .line 145
    :goto_8
    or-int/2addr v6, v8

    .line 146
    and-int/lit16 v8, v2, 0x380

    .line 147
    .line 148
    if-ne v8, v7, :cond_d

    .line 149
    .line 150
    goto :goto_9

    .line 151
    :cond_d
    move v13, v12

    .line 152
    :goto_9
    or-int/2addr v6, v13

    .line 153
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    if-nez v6, :cond_f

    .line 158
    .line 159
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 160
    .line 161
    if-ne v7, v6, :cond_e

    .line 162
    .line 163
    goto :goto_a

    .line 164
    :cond_e
    move v6, v12

    .line 165
    goto :goto_d

    .line 166
    :cond_f
    :goto_a
    new-instance v7, Lla/v0;

    .line 167
    .line 168
    if-eqz v1, :cond_10

    .line 169
    .line 170
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    move-object v8, v6

    .line 175
    goto :goto_b

    .line 176
    :cond_10
    move-object v8, v3

    .line 177
    :goto_b
    if-eqz v1, :cond_11

    .line 178
    .line 179
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    move-object v13, v6

    .line 184
    goto :goto_c

    .line 185
    :cond_11
    move-object v13, v3

    .line 186
    :goto_c
    const/16 v20, 0x0

    .line 187
    .line 188
    const/16 v21, 0x0

    .line 189
    .line 190
    const/4 v10, 0x0

    .line 191
    move v6, v12

    .line 192
    const/4 v12, 0x0

    .line 193
    const/4 v14, 0x0

    .line 194
    const/4 v15, 0x0

    .line 195
    const/16 v16, 0x0

    .line 196
    .line 197
    const/16 v17, 0x0

    .line 198
    .line 199
    const/16 v18, 0x0

    .line 200
    .line 201
    const/16 v19, 0x0

    .line 202
    .line 203
    const/16 v22, 0x7f94

    .line 204
    .line 205
    invoke-direct/range {v7 .. v22}, Lla/v0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Loi/a;ZZZLjava/lang/String;Loi/a;I)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    :goto_d
    check-cast v7, Lla/v0;

    .line 212
    .line 213
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 214
    .line 215
    .line 216
    shr-int/lit8 v2, v2, 0x3

    .line 217
    .line 218
    and-int/lit16 v2, v2, 0x380

    .line 219
    .line 220
    invoke-static {v7, v3, v4, v0, v2}, Lla/C0;->b(Lla/v0;LO0/i$a;FLz0/n;I)V

    .line 221
    .line 222
    .line 223
    :goto_e
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    if-eqz v6, :cond_12

    .line 228
    .line 229
    new-instance v0, Lla/A0;

    .line 230
    .line 231
    move-object/from16 v2, p1

    .line 232
    .line 233
    move-object/from16 v3, p2

    .line 234
    .line 235
    invoke-direct/range {v0 .. v5}, Lla/A0;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;FI)V

    .line 236
    .line 237
    .line 238
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 239
    .line 240
    :cond_12
    return-void
.end method

.method public static final f(Lla/v0;Lmh/w;FLz0/n;I)V
    .locals 38

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v13, p2

    .line 6
    .line 7
    move/from16 v14, p4

    .line 8
    .line 9
    const v1, -0x661a1e9c

    .line 10
    .line 11
    .line 12
    move-object/from16 v3, p3

    .line 13
    .line 14
    invoke-interface {v3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v11

    .line 18
    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x2

    .line 27
    :goto_0
    or-int/2addr v1, v14

    .line 28
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    const/16 v3, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v3, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v1, v3

    .line 40
    invoke-virtual {v11, v13}, Lz0/q;->d(F)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    const/16 v3, 0x100

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v3, 0x80

    .line 50
    .line 51
    :goto_2
    or-int v9, v1, v3

    .line 52
    .line 53
    and-int/lit16 v1, v9, 0x93

    .line 54
    .line 55
    const/16 v3, 0x92

    .line 56
    .line 57
    if-ne v1, v3, :cond_4

    .line 58
    .line 59
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_3

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 67
    .line 68
    .line 69
    move-object v5, v11

    .line 70
    goto/16 :goto_f

    .line 71
    .line 72
    :cond_4
    :goto_3
    const/4 v12, 0x0

    .line 73
    iget-object v1, v0, Lla/v0;->e:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_5

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_5
    move v15, v12

    .line 85
    goto :goto_5

    .line 86
    :cond_6
    :goto_4
    const/4 v15, 0x1

    .line 87
    :goto_5
    invoke-static {v11}, LRb/a;->b(Lz0/n;)J

    .line 88
    .line 89
    .line 90
    move-result-wide v32

    .line 91
    sget v1, Lla/D0;->i:F

    .line 92
    .line 93
    add-float/2addr v1, v13

    .line 94
    sget v3, Lla/D0;->b:F

    .line 95
    .line 96
    add-float/2addr v1, v3

    .line 97
    new-instance v3, LO1/f;

    .line 98
    .line 99
    invoke-direct {v3, v1}, LO1/f;-><init>(F)V

    .line 100
    .line 101
    .line 102
    sget v1, Lla/D0;->n:F

    .line 103
    .line 104
    new-instance v4, LO1/f;

    .line 105
    .line 106
    invoke-direct {v4, v1}, LO1/f;-><init>(F)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3, v4}, LO1/f;->compareTo(Ljava/lang/Object;)I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-gez v1, :cond_7

    .line 114
    .line 115
    move-object v3, v4

    .line 116
    :cond_7
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 117
    .line 118
    const/high16 v4, 0x3f800000    # 1.0f

    .line 119
    .line 120
    invoke-static {v1, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    iget v3, v3, LO1/f;->a:F

    .line 125
    .line 126
    invoke-static {v4, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    sget-object v4, LO0/c$a;->n:LO0/e$a;

    .line 131
    .line 132
    sget-object v5, LS/e;->d:LS/e$b;

    .line 133
    .line 134
    const/16 v6, 0x36

    .line 135
    .line 136
    invoke-static {v5, v4, v11, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    iget-wide v5, v11, Lz0/q;->T:J

    .line 141
    .line 142
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    invoke-static {v3, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 155
    .line 156
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 160
    .line 161
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 162
    .line 163
    .line 164
    iget-boolean v7, v11, Lz0/q;->S:Z

    .line 165
    .line 166
    if-eqz v7, :cond_8

    .line 167
    .line 168
    invoke-virtual {v11, v8}, Lz0/q;->H(Loi/a;)V

    .line 169
    .line 170
    .line 171
    goto :goto_6

    .line 172
    :cond_8
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 173
    .line 174
    .line 175
    :goto_6
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 176
    .line 177
    invoke-static {v4, v7, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 178
    .line 179
    .line 180
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 181
    .line 182
    invoke-static {v6, v4, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 183
    .line 184
    .line 185
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 190
    .line 191
    invoke-static {v11, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 192
    .line 193
    .line 194
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 195
    .line 196
    invoke-static {v11, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 197
    .line 198
    .line 199
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 200
    .line 201
    invoke-static {v3, v10, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 202
    .line 203
    .line 204
    const v3, 0x799be27e

    .line 205
    .line 206
    .line 207
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 208
    .line 209
    .line 210
    iget-object v2, v0, Lla/v0;->n:Ljava/lang/String;

    .line 211
    .line 212
    if-eqz v2, :cond_a

    .line 213
    .line 214
    shl-int/lit8 v3, v9, 0x3

    .line 215
    .line 216
    and-int/lit16 v3, v3, 0x380

    .line 217
    .line 218
    move-object/from16 v17, v1

    .line 219
    .line 220
    const/4 v1, 0x0

    .line 221
    move-object/from16 v18, v4

    .line 222
    .line 223
    iget-object v4, v0, Lla/v0;->o:Loi/a;

    .line 224
    .line 225
    move-object/from16 v37, v5

    .line 226
    .line 227
    move-object/from16 v36, v6

    .line 228
    .line 229
    move-object v5, v11

    .line 230
    move-object/from16 v11, v17

    .line 231
    .line 232
    move-object/from16 v35, v18

    .line 233
    .line 234
    move v6, v3

    .line 235
    move-object/from16 v3, p1

    .line 236
    .line 237
    invoke-static/range {v1 .. v6}, Lla/t0;->c(LO0/i$a;Ljava/lang/String;Lmh/w;Loi/a;Lz0/n;I)V

    .line 238
    .line 239
    .line 240
    if-nez v15, :cond_9

    .line 241
    .line 242
    sget v1, Lla/D0;->f:F

    .line 243
    .line 244
    goto :goto_7

    .line 245
    :cond_9
    sget v1, Lla/D0;->g:F

    .line 246
    .line 247
    :goto_7
    invoke-static {v11, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    invoke-static {v1, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 252
    .line 253
    .line 254
    goto :goto_8

    .line 255
    :cond_a
    move-object/from16 v35, v4

    .line 256
    .line 257
    move-object/from16 v37, v5

    .line 258
    .line 259
    move-object/from16 v36, v6

    .line 260
    .line 261
    move-object v5, v11

    .line 262
    move-object v11, v1

    .line 263
    :goto_8
    invoke-virtual {v5, v12}, Lz0/q;->Y(Z)V

    .line 264
    .line 265
    .line 266
    const/4 v1, 0x0

    .line 267
    if-nez v15, :cond_b

    .line 268
    .line 269
    const v2, -0x4614573e

    .line 270
    .line 271
    .line 272
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 273
    .line 274
    .line 275
    sget v2, Lla/D0;->d:F

    .line 276
    .line 277
    invoke-static {v11, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    sget v3, Lla/D0;->e:F

    .line 282
    .line 283
    const/4 v4, 0x1

    .line 284
    invoke-static {v2, v1, v3, v4}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 285
    .line 286
    .line 287
    move-result-object v15

    .line 288
    sget-object v20, Lm1/k$a;->b:Lm1/k$a$e;

    .line 289
    .line 290
    sget-object v1, Lcom/apple/android/music/common/coil/a;->PNG:Lcom/apple/android/music/common/coil/a;

    .line 291
    .line 292
    invoke-virtual {v1}, Lcom/apple/android/music/common/coil/a;->a()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v19

    .line 296
    sget-object v1, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 297
    .line 298
    invoke-virtual {v1}, Lj7/a;->a()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v18

    .line 302
    const/16 v27, 0x0

    .line 303
    .line 304
    const v29, 0x36036

    .line 305
    .line 306
    .line 307
    const/high16 v16, 0x40400000    # 3.0f

    .line 308
    .line 309
    iget-object v1, v0, Lla/v0;->e:Ljava/lang/String;

    .line 310
    .line 311
    const/16 v21, 0x0

    .line 312
    .line 313
    const/16 v22, 0x0

    .line 314
    .line 315
    const/16 v23, 0x0

    .line 316
    .line 317
    const/16 v24, 0x0

    .line 318
    .line 319
    const/16 v25, 0x0

    .line 320
    .line 321
    const/16 v26, 0x0

    .line 322
    .line 323
    const/16 v30, 0x0

    .line 324
    .line 325
    const/16 v31, 0x1fc0

    .line 326
    .line 327
    move-object/from16 v17, v1

    .line 328
    .line 329
    move-object/from16 v28, v5

    .line 330
    .line 331
    invoke-static/range {v15 .. v31}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v5, v12}, Lz0/q;->Y(Z)V

    .line 335
    .line 336
    .line 337
    const/4 v1, 0x1

    .line 338
    goto :goto_b

    .line 339
    :cond_b
    iget-object v2, v0, Lla/v0;->g:Ljava/lang/String;

    .line 340
    .line 341
    if-eqz v2, :cond_c

    .line 342
    .line 343
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 344
    .line 345
    .line 346
    move-result v3

    .line 347
    if-eqz v3, :cond_d

    .line 348
    .line 349
    :cond_c
    move v4, v12

    .line 350
    const/4 v1, 0x1

    .line 351
    goto :goto_a

    .line 352
    :cond_d
    const v3, -0x46086942

    .line 353
    .line 354
    .line 355
    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 356
    .line 357
    .line 358
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 359
    .line 360
    invoke-virtual {v5, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    move-result-object v3

    .line 364
    check-cast v3, Lbc/l;

    .line 365
    .line 366
    iget v3, v3, Lbc/l;->b:F

    .line 367
    .line 368
    const/4 v4, 0x2

    .line 369
    invoke-static {v11, v3, v1, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 374
    .line 375
    invoke-static {v3, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    iget-wide v12, v5, Lz0/q;->T:J

    .line 380
    .line 381
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 382
    .line 383
    .line 384
    move-result v6

    .line 385
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 386
    .line 387
    .line 388
    move-result-object v12

    .line 389
    invoke-static {v1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 394
    .line 395
    .line 396
    iget-boolean v13, v5, Lz0/q;->S:Z

    .line 397
    .line 398
    if-eqz v13, :cond_e

    .line 399
    .line 400
    invoke-virtual {v5, v8}, Lz0/q;->H(Loi/a;)V

    .line 401
    .line 402
    .line 403
    goto :goto_9

    .line 404
    :cond_e
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 405
    .line 406
    .line 407
    :goto_9
    invoke-static {v3, v7, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 408
    .line 409
    .line 410
    move-object/from16 v3, v35

    .line 411
    .line 412
    invoke-static {v12, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 413
    .line 414
    .line 415
    move-object/from16 v3, v36

    .line 416
    .line 417
    move-object/from16 v7, v37

    .line 418
    .line 419
    invoke-static {v6, v5, v3, v5, v7}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 420
    .line 421
    .line 422
    invoke-static {v1, v10, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 423
    .line 424
    .line 425
    const/4 v1, 0x0

    .line 426
    const/4 v4, 0x0

    .line 427
    invoke-static {v4, v1, v2, v5}, Lla/t0;->b(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 428
    .line 429
    .line 430
    const/4 v1, 0x1

    .line 431
    invoke-virtual {v5, v1}, Lz0/q;->Y(Z)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 435
    .line 436
    .line 437
    goto :goto_b

    .line 438
    :goto_a
    const v2, -0x46045d2e

    .line 439
    .line 440
    .line 441
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 445
    .line 446
    .line 447
    :goto_b
    sget v2, Lla/D0;->h:F

    .line 448
    .line 449
    invoke-static {v11, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    invoke-static {v2, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 454
    .line 455
    .line 456
    const v2, 0x799ce4f6

    .line 457
    .line 458
    .line 459
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 460
    .line 461
    .line 462
    and-int/lit8 v2, v9, 0xe

    .line 463
    .line 464
    const/4 v3, 0x4

    .line 465
    if-ne v2, v3, :cond_f

    .line 466
    .line 467
    move v3, v1

    .line 468
    goto :goto_c

    .line 469
    :cond_f
    const/4 v3, 0x0

    .line 470
    :goto_c
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object v6

    .line 474
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 475
    .line 476
    if-nez v3, :cond_10

    .line 477
    .line 478
    if-ne v6, v7, :cond_11

    .line 479
    .line 480
    :cond_10
    new-instance v6, LF7/n;

    .line 481
    .line 482
    const/16 v3, 0x9

    .line 483
    .line 484
    invoke-direct {v6, v0, v3}, LF7/n;-><init>(Ljava/lang/Object;I)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v5, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 488
    .line 489
    .line 490
    :cond_11
    check-cast v6, Loi/a;

    .line 491
    .line 492
    const/4 v4, 0x0

    .line 493
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 494
    .line 495
    .line 496
    const v3, 0x799ced36

    .line 497
    .line 498
    .line 499
    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 500
    .line 501
    .line 502
    const/4 v3, 0x4

    .line 503
    if-ne v2, v3, :cond_12

    .line 504
    .line 505
    move v3, v1

    .line 506
    goto :goto_d

    .line 507
    :cond_12
    const/4 v3, 0x0

    .line 508
    :goto_d
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v8

    .line 512
    if-nez v3, :cond_13

    .line 513
    .line 514
    if-ne v8, v7, :cond_14

    .line 515
    .line 516
    :cond_13
    new-instance v8, LF7/o;

    .line 517
    .line 518
    const/4 v3, 0x5

    .line 519
    invoke-direct {v8, v0, v3}, LF7/o;-><init>(Ljava/lang/Object;I)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {v5, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    :cond_14
    check-cast v8, Loi/a;

    .line 526
    .line 527
    const/4 v4, 0x0

    .line 528
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 529
    .line 530
    .line 531
    const v3, 0x799cf5fa

    .line 532
    .line 533
    .line 534
    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 535
    .line 536
    .line 537
    const/4 v3, 0x4

    .line 538
    if-ne v2, v3, :cond_15

    .line 539
    .line 540
    move v2, v1

    .line 541
    goto :goto_e

    .line 542
    :cond_15
    const/4 v2, 0x0

    .line 543
    :goto_e
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    move-result-object v3

    .line 547
    if-nez v2, :cond_16

    .line 548
    .line 549
    if-ne v3, v7, :cond_17

    .line 550
    .line 551
    :cond_16
    new-instance v3, LF7/p;

    .line 552
    .line 553
    const/4 v2, 0x5

    .line 554
    invoke-direct {v3, v0, v2}, LF7/p;-><init>(Ljava/lang/Object;I)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {v5, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 558
    .line 559
    .line 560
    :cond_17
    check-cast v3, Loi/a;

    .line 561
    .line 562
    const/4 v4, 0x0

    .line 563
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 564
    .line 565
    .line 566
    and-int/lit8 v12, v9, 0x70

    .line 567
    .line 568
    iget-boolean v9, v0, Lla/v0;->l:Z

    .line 569
    .line 570
    iget-boolean v10, v0, Lla/v0;->m:Z

    .line 571
    .line 572
    move/from16 v34, v1

    .line 573
    .line 574
    const/4 v1, 0x0

    .line 575
    move-object v7, v8

    .line 576
    move-object v8, v3

    .line 577
    iget-boolean v3, v0, Lla/v0;->k:Z

    .line 578
    .line 579
    move-object/from16 v2, p1

    .line 580
    .line 581
    move-object v11, v5

    .line 582
    move-wide/from16 v4, v32

    .line 583
    .line 584
    move/from16 v13, v34

    .line 585
    .line 586
    invoke-static/range {v1 .. v12}, Lla/C0;->c(LO0/i$a;Lmh/w;ZJLoi/a;Loi/a;Loi/a;ZZLz0/n;I)V

    .line 587
    .line 588
    .line 589
    move-object v5, v11

    .line 590
    invoke-virtual {v5, v13}, Lz0/q;->Y(Z)V

    .line 591
    .line 592
    .line 593
    :goto_f
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 594
    .line 595
    .line 596
    move-result-object v1

    .line 597
    if-eqz v1, :cond_18

    .line 598
    .line 599
    new-instance v3, Lla/z0;

    .line 600
    .line 601
    move/from16 v13, p2

    .line 602
    .line 603
    invoke-direct {v3, v0, v2, v13, v14}, Lla/z0;-><init>(Lla/v0;Lmh/w;FI)V

    .line 604
    .line 605
    .line 606
    iput-object v3, v1, Lz0/S0;->d:Loi/p;

    .line 607
    .line 608
    :cond_18
    return-void
.end method
