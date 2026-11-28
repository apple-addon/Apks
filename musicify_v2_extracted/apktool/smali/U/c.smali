.class public final LU/c;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V
    .locals 27

    .line 1
    move/from16 v10, p10

    .line 2
    .line 3
    const v0, 0x3335543

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p9

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    and-int/lit8 v1, p11, 0x1

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    or-int/lit8 v2, v10, 0x6

    .line 17
    .line 18
    move v3, v2

    .line 19
    move-object/from16 v2, p0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v2, v10, 0x6

    .line 23
    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    move-object/from16 v2, p0

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v10

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v2, p0

    .line 40
    .line 41
    move v3, v10

    .line 42
    :goto_1
    and-int/lit8 v4, v10, 0x30

    .line 43
    .line 44
    if-nez v4, :cond_5

    .line 45
    .line 46
    and-int/lit8 v4, p11, 0x2

    .line 47
    .line 48
    if-nez v4, :cond_3

    .line 49
    .line 50
    move-object/from16 v4, p1

    .line 51
    .line 52
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_4

    .line 57
    .line 58
    const/16 v5, 0x20

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    move-object/from16 v4, p1

    .line 62
    .line 63
    :cond_4
    const/16 v5, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v3, v5

    .line 66
    goto :goto_3

    .line 67
    :cond_5
    move-object/from16 v4, p1

    .line 68
    .line 69
    :goto_3
    and-int/lit8 v5, p11, 0x4

    .line 70
    .line 71
    if-eqz v5, :cond_7

    .line 72
    .line 73
    or-int/lit16 v3, v3, 0x180

    .line 74
    .line 75
    :cond_6
    move-object/from16 v6, p2

    .line 76
    .line 77
    goto :goto_5

    .line 78
    :cond_7
    and-int/lit16 v6, v10, 0x180

    .line 79
    .line 80
    if-nez v6, :cond_6

    .line 81
    .line 82
    move-object/from16 v6, p2

    .line 83
    .line 84
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-eqz v7, :cond_8

    .line 89
    .line 90
    const/16 v7, 0x100

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_8
    const/16 v7, 0x80

    .line 94
    .line 95
    :goto_4
    or-int/2addr v3, v7

    .line 96
    :goto_5
    or-int/lit16 v3, v3, 0xc00

    .line 97
    .line 98
    and-int/lit16 v7, v10, 0x6000

    .line 99
    .line 100
    if-nez v7, :cond_b

    .line 101
    .line 102
    and-int/lit8 v7, p11, 0x10

    .line 103
    .line 104
    if-nez v7, :cond_9

    .line 105
    .line 106
    move-object/from16 v7, p3

    .line 107
    .line 108
    invoke-virtual {v0, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    if-eqz v8, :cond_a

    .line 113
    .line 114
    const/16 v8, 0x4000

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_9
    move-object/from16 v7, p3

    .line 118
    .line 119
    :cond_a
    const/16 v8, 0x2000

    .line 120
    .line 121
    :goto_6
    or-int/2addr v3, v8

    .line 122
    goto :goto_7

    .line 123
    :cond_b
    move-object/from16 v7, p3

    .line 124
    .line 125
    :goto_7
    and-int/lit8 v8, p11, 0x20

    .line 126
    .line 127
    const/high16 v9, 0x30000

    .line 128
    .line 129
    if-eqz v8, :cond_d

    .line 130
    .line 131
    or-int/2addr v3, v9

    .line 132
    :cond_c
    move-object/from16 v9, p4

    .line 133
    .line 134
    goto :goto_9

    .line 135
    :cond_d
    and-int/2addr v9, v10

    .line 136
    if-nez v9, :cond_c

    .line 137
    .line 138
    move-object/from16 v9, p4

    .line 139
    .line 140
    invoke-virtual {v0, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v11

    .line 144
    if-eqz v11, :cond_e

    .line 145
    .line 146
    const/high16 v11, 0x20000

    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_e
    const/high16 v11, 0x10000

    .line 150
    .line 151
    :goto_8
    or-int/2addr v3, v11

    .line 152
    :goto_9
    const/high16 v11, 0x180000

    .line 153
    .line 154
    and-int/2addr v11, v10

    .line 155
    if-nez v11, :cond_f

    .line 156
    .line 157
    const/high16 v11, 0x80000

    .line 158
    .line 159
    or-int/2addr v3, v11

    .line 160
    :cond_f
    const/high16 v11, 0xc00000

    .line 161
    .line 162
    or-int/2addr v11, v3

    .line 163
    const/high16 v12, 0x6000000

    .line 164
    .line 165
    and-int/2addr v12, v10

    .line 166
    if-nez v12, :cond_10

    .line 167
    .line 168
    const/high16 v11, 0x2c00000

    .line 169
    .line 170
    or-int/2addr v11, v3

    .line 171
    :cond_10
    const/high16 v3, 0x30000000

    .line 172
    .line 173
    and-int/2addr v3, v10

    .line 174
    if-nez v3, :cond_12

    .line 175
    .line 176
    move-object/from16 v3, p8

    .line 177
    .line 178
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v12

    .line 182
    if-eqz v12, :cond_11

    .line 183
    .line 184
    const/high16 v12, 0x20000000

    .line 185
    .line 186
    goto :goto_a

    .line 187
    :cond_11
    const/high16 v12, 0x10000000

    .line 188
    .line 189
    :goto_a
    or-int/2addr v11, v12

    .line 190
    goto :goto_b

    .line 191
    :cond_12
    move-object/from16 v3, p8

    .line 192
    .line 193
    :goto_b
    const v12, 0x12492493

    .line 194
    .line 195
    .line 196
    and-int/2addr v12, v11

    .line 197
    const/4 v13, 0x1

    .line 198
    const v14, 0x12492492

    .line 199
    .line 200
    .line 201
    const/4 v15, 0x0

    .line 202
    if-eq v12, v14, :cond_13

    .line 203
    .line 204
    move v12, v13

    .line 205
    goto :goto_c

    .line 206
    :cond_13
    move v12, v15

    .line 207
    :goto_c
    and-int/lit8 v14, v11, 0x1

    .line 208
    .line 209
    invoke-virtual {v0, v14, v12}, Lz0/q;->s(IZ)Z

    .line 210
    .line 211
    .line 212
    move-result v12

    .line 213
    if-eqz v12, :cond_1f

    .line 214
    .line 215
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 216
    .line 217
    .line 218
    and-int/lit8 v12, v10, 0x1

    .line 219
    .line 220
    const v14, -0xe380001

    .line 221
    .line 222
    .line 223
    const v16, -0xe001

    .line 224
    .line 225
    .line 226
    if-eqz v12, :cond_17

    .line 227
    .line 228
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 229
    .line 230
    .line 231
    move-result v12

    .line 232
    if-eqz v12, :cond_14

    .line 233
    .line 234
    goto :goto_e

    .line 235
    :cond_14
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 236
    .line 237
    .line 238
    and-int/lit8 v1, p11, 0x2

    .line 239
    .line 240
    if-eqz v1, :cond_15

    .line 241
    .line 242
    and-int/lit8 v11, v11, -0x71

    .line 243
    .line 244
    :cond_15
    and-int/lit8 v1, p11, 0x10

    .line 245
    .line 246
    if-eqz v1, :cond_16

    .line 247
    .line 248
    and-int v11, v11, v16

    .line 249
    .line 250
    :cond_16
    and-int v1, v11, v14

    .line 251
    .line 252
    move-object/from16 v15, p5

    .line 253
    .line 254
    move/from16 v16, p6

    .line 255
    .line 256
    move-object/from16 v17, p7

    .line 257
    .line 258
    move-object v11, v2

    .line 259
    move-object v13, v6

    .line 260
    :goto_d
    move-object v12, v4

    .line 261
    move-object/from16 v19, v7

    .line 262
    .line 263
    move-object/from16 v18, v9

    .line 264
    .line 265
    goto :goto_11

    .line 266
    :cond_17
    :goto_e
    if-eqz v1, :cond_18

    .line 267
    .line 268
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 269
    .line 270
    goto :goto_f

    .line 271
    :cond_18
    move-object v1, v2

    .line 272
    :goto_f
    and-int/lit8 v2, p11, 0x2

    .line 273
    .line 274
    if-eqz v2, :cond_19

    .line 275
    .line 276
    const/4 v2, 0x3

    .line 277
    invoke-static {v15, v0, v2}, LU/O;->a(ILz0/n;I)LU/L;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    and-int/lit8 v11, v11, -0x71

    .line 282
    .line 283
    move-object v4, v2

    .line 284
    :cond_19
    if-eqz v5, :cond_1a

    .line 285
    .line 286
    int-to-float v2, v15

    .line 287
    new-instance v5, LS/T0;

    .line 288
    .line 289
    invoke-direct {v5, v2, v2, v2, v2}, LS/T0;-><init>(FFFF)V

    .line 290
    .line 291
    .line 292
    goto :goto_10

    .line 293
    :cond_1a
    move-object v5, v6

    .line 294
    :goto_10
    and-int/lit8 v2, p11, 0x10

    .line 295
    .line 296
    if-eqz v2, :cond_1b

    .line 297
    .line 298
    sget-object v2, LS/e;->c:LS/e$l;

    .line 299
    .line 300
    and-int v11, v11, v16

    .line 301
    .line 302
    move-object v7, v2

    .line 303
    :cond_1b
    if-eqz v8, :cond_1c

    .line 304
    .line 305
    sget-object v2, LO0/c$a;->m:LO0/e$a;

    .line 306
    .line 307
    move-object v9, v2

    .line 308
    :cond_1c
    invoke-static {v0}, LH/e1;->a(Lz0/n;)LI/y;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v6

    .line 316
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v8

    .line 320
    if-nez v6, :cond_1d

    .line 321
    .line 322
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 323
    .line 324
    if-ne v8, v6, :cond_1e

    .line 325
    .line 326
    :cond_1d
    new-instance v8, LO/C;

    .line 327
    .line 328
    invoke-direct {v8, v2}, LO/C;-><init>(LI/y;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v0, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    :cond_1e
    move-object v2, v8

    .line 335
    check-cast v2, LO/C;

    .line 336
    .line 337
    invoke-static {v0}, LK/a1;->a(Lz0/n;)LK/X0;

    .line 338
    .line 339
    .line 340
    move-result-object v6

    .line 341
    and-int v8, v11, v14

    .line 342
    .line 343
    move-object v11, v1

    .line 344
    move-object v15, v2

    .line 345
    move-object/from16 v17, v6

    .line 346
    .line 347
    move v1, v8

    .line 348
    move/from16 v16, v13

    .line 349
    .line 350
    move-object v13, v5

    .line 351
    goto :goto_d

    .line 352
    :goto_11
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 353
    .line 354
    .line 355
    and-int/lit8 v2, v1, 0xe

    .line 356
    .line 357
    or-int/lit16 v2, v2, 0x6000

    .line 358
    .line 359
    and-int/lit8 v4, v1, 0x70

    .line 360
    .line 361
    or-int/2addr v2, v4

    .line 362
    and-int/lit16 v4, v1, 0x380

    .line 363
    .line 364
    or-int/2addr v2, v4

    .line 365
    and-int/lit16 v4, v1, 0x1c00

    .line 366
    .line 367
    or-int/2addr v2, v4

    .line 368
    shr-int/lit8 v4, v1, 0x3

    .line 369
    .line 370
    const/high16 v5, 0x380000

    .line 371
    .line 372
    and-int/2addr v4, v5

    .line 373
    or-int/2addr v2, v4

    .line 374
    shl-int/lit8 v4, v1, 0xc

    .line 375
    .line 376
    const/high16 v5, 0x70000000

    .line 377
    .line 378
    and-int/2addr v4, v5

    .line 379
    or-int v24, v2, v4

    .line 380
    .line 381
    shr-int/lit8 v2, v1, 0xc

    .line 382
    .line 383
    and-int/lit8 v2, v2, 0xe

    .line 384
    .line 385
    shr-int/lit8 v1, v1, 0x12

    .line 386
    .line 387
    and-int/lit16 v1, v1, 0x1c00

    .line 388
    .line 389
    or-int v25, v2, v1

    .line 390
    .line 391
    const/16 v20, 0x0

    .line 392
    .line 393
    const/16 v21, 0x0

    .line 394
    .line 395
    const/4 v14, 0x1

    .line 396
    const/16 v26, 0x1900

    .line 397
    .line 398
    move-object/from16 v23, v0

    .line 399
    .line 400
    move-object/from16 v22, v3

    .line 401
    .line 402
    invoke-static/range {v11 .. v26}, LU/v;->a(LO0/i;LU/L;LS/T0;ZLO/C;ZLK/X0;LO0/e$a;LS/e$m;LO0/e$b;LS/e$e;Loi/l;Lz0/n;III)V

    .line 403
    .line 404
    .line 405
    move-object v1, v11

    .line 406
    move-object v2, v12

    .line 407
    move-object v3, v13

    .line 408
    move-object v6, v15

    .line 409
    move/from16 v7, v16

    .line 410
    .line 411
    move-object/from16 v8, v17

    .line 412
    .line 413
    move-object/from16 v5, v18

    .line 414
    .line 415
    move-object/from16 v4, v19

    .line 416
    .line 417
    goto :goto_12

    .line 418
    :cond_1f
    move-object/from16 v23, v0

    .line 419
    .line 420
    invoke-virtual/range {v23 .. v23}, Lz0/q;->I()V

    .line 421
    .line 422
    .line 423
    move-object/from16 v8, p7

    .line 424
    .line 425
    move-object v1, v2

    .line 426
    move-object v2, v4

    .line 427
    move-object v3, v6

    .line 428
    move-object v4, v7

    .line 429
    move-object v5, v9

    .line 430
    move-object/from16 v6, p5

    .line 431
    .line 432
    move/from16 v7, p6

    .line 433
    .line 434
    :goto_12
    invoke-virtual/range {v23 .. v23}, Lz0/q;->a0()Lz0/S0;

    .line 435
    .line 436
    .line 437
    move-result-object v12

    .line 438
    if-eqz v12, :cond_20

    .line 439
    .line 440
    new-instance v0, LU/b;

    .line 441
    .line 442
    move-object/from16 v9, p8

    .line 443
    .line 444
    move/from16 v11, p11

    .line 445
    .line 446
    invoke-direct/range {v0 .. v11}, LU/b;-><init>(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;II)V

    .line 447
    .line 448
    .line 449
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 450
    .line 451
    :cond_20
    return-void
.end method

.method public static final b(LO0/i$a;LU/L;LS/T0;LS/e$e;LO0/e$b;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V
    .locals 27

    .line 1
    move/from16 v10, p10

    .line 2
    .line 3
    const v0, -0x705086e1

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p9

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    or-int/lit8 v1, v10, 0x6

    .line 13
    .line 14
    and-int/lit8 v2, p11, 0x2

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    move-object/from16 v2, p1

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    const/16 v3, 0x20

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object/from16 v2, p1

    .line 30
    .line 31
    :cond_1
    const/16 v3, 0x10

    .line 32
    .line 33
    :goto_0
    or-int/2addr v1, v3

    .line 34
    and-int/lit16 v3, v10, 0x180

    .line 35
    .line 36
    move-object/from16 v13, p2

    .line 37
    .line 38
    if-nez v3, :cond_3

    .line 39
    .line 40
    invoke-virtual {v0, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    goto :goto_1

    .line 49
    :cond_2
    const/16 v3, 0x80

    .line 50
    .line 51
    :goto_1
    or-int/2addr v1, v3

    .line 52
    :cond_3
    or-int/lit16 v1, v1, 0xc00

    .line 53
    .line 54
    and-int/lit16 v3, v10, 0x6000

    .line 55
    .line 56
    if-nez v3, :cond_6

    .line 57
    .line 58
    and-int/lit8 v3, p11, 0x10

    .line 59
    .line 60
    if-nez v3, :cond_4

    .line 61
    .line 62
    move-object/from16 v3, p3

    .line 63
    .line 64
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_5

    .line 69
    .line 70
    const/16 v4, 0x4000

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    move-object/from16 v3, p3

    .line 74
    .line 75
    :cond_5
    const/16 v4, 0x2000

    .line 76
    .line 77
    :goto_2
    or-int/2addr v1, v4

    .line 78
    goto :goto_3

    .line 79
    :cond_6
    move-object/from16 v3, p3

    .line 80
    .line 81
    :goto_3
    const/high16 v4, 0x2cb0000

    .line 82
    .line 83
    or-int/2addr v1, v4

    .line 84
    move-object/from16 v9, p8

    .line 85
    .line 86
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_7

    .line 91
    .line 92
    const/high16 v4, 0x20000000

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_7
    const/high16 v4, 0x10000000

    .line 96
    .line 97
    :goto_4
    or-int/2addr v1, v4

    .line 98
    const v4, 0x12492493

    .line 99
    .line 100
    .line 101
    and-int/2addr v4, v1

    .line 102
    const/4 v5, 0x1

    .line 103
    const v6, 0x12492492

    .line 104
    .line 105
    .line 106
    const/4 v7, 0x0

    .line 107
    if-eq v4, v6, :cond_8

    .line 108
    .line 109
    move v4, v5

    .line 110
    goto :goto_5

    .line 111
    :cond_8
    move v4, v7

    .line 112
    :goto_5
    and-int/lit8 v6, v1, 0x1

    .line 113
    .line 114
    invoke-virtual {v0, v6, v4}, Lz0/q;->s(IZ)Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    if-eqz v4, :cond_11

    .line 119
    .line 120
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 121
    .line 122
    .line 123
    and-int/lit8 v4, v10, 0x1

    .line 124
    .line 125
    const v6, -0xe380001

    .line 126
    .line 127
    .line 128
    const v8, -0xe001

    .line 129
    .line 130
    .line 131
    if-eqz v4, :cond_c

    .line 132
    .line 133
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-eqz v4, :cond_9

    .line 138
    .line 139
    goto :goto_7

    .line 140
    :cond_9
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 141
    .line 142
    .line 143
    and-int/lit8 v4, p11, 0x2

    .line 144
    .line 145
    if-eqz v4, :cond_a

    .line 146
    .line 147
    and-int/lit8 v1, v1, -0x71

    .line 148
    .line 149
    :cond_a
    and-int/lit8 v4, p11, 0x10

    .line 150
    .line 151
    if-eqz v4, :cond_b

    .line 152
    .line 153
    and-int/2addr v1, v8

    .line 154
    :cond_b
    and-int/2addr v1, v6

    .line 155
    move-object/from16 v11, p0

    .line 156
    .line 157
    move-object/from16 v20, p4

    .line 158
    .line 159
    move-object/from16 v15, p5

    .line 160
    .line 161
    move/from16 v16, p6

    .line 162
    .line 163
    move-object/from16 v17, p7

    .line 164
    .line 165
    :goto_6
    move-object v12, v2

    .line 166
    move-object/from16 v21, v3

    .line 167
    .line 168
    goto :goto_8

    .line 169
    :cond_c
    :goto_7
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 170
    .line 171
    and-int/lit8 v11, p11, 0x2

    .line 172
    .line 173
    if-eqz v11, :cond_d

    .line 174
    .line 175
    const/4 v2, 0x3

    .line 176
    invoke-static {v7, v0, v2}, LU/O;->a(ILz0/n;I)LU/L;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    and-int/lit8 v1, v1, -0x71

    .line 181
    .line 182
    :cond_d
    and-int/lit8 v7, p11, 0x10

    .line 183
    .line 184
    if-eqz v7, :cond_e

    .line 185
    .line 186
    sget-object v3, LS/e;->a:LS/e$k;

    .line 187
    .line 188
    and-int/2addr v1, v8

    .line 189
    :cond_e
    sget-object v7, LO0/c$a;->j:LO0/e$b;

    .line 190
    .line 191
    invoke-static {v0}, LH/e1;->a(Lz0/n;)LI/y;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    invoke-virtual {v0, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v11

    .line 199
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v12

    .line 203
    if-nez v11, :cond_f

    .line 204
    .line 205
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 206
    .line 207
    if-ne v12, v11, :cond_10

    .line 208
    .line 209
    :cond_f
    new-instance v12, LO/C;

    .line 210
    .line 211
    invoke-direct {v12, v8}, LO/C;-><init>(LI/y;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    :cond_10
    move-object v8, v12

    .line 218
    check-cast v8, LO/C;

    .line 219
    .line 220
    invoke-static {v0}, LK/a1;->a(Lz0/n;)LK/X0;

    .line 221
    .line 222
    .line 223
    move-result-object v11

    .line 224
    and-int/2addr v1, v6

    .line 225
    move/from16 v16, v5

    .line 226
    .line 227
    move-object/from16 v20, v7

    .line 228
    .line 229
    move-object v15, v8

    .line 230
    move-object/from16 v17, v11

    .line 231
    .line 232
    move-object v11, v4

    .line 233
    goto :goto_6

    .line 234
    :goto_8
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 235
    .line 236
    .line 237
    and-int/lit8 v2, v1, 0x70

    .line 238
    .line 239
    const/16 v3, 0x6006

    .line 240
    .line 241
    or-int/2addr v2, v3

    .line 242
    and-int/lit16 v3, v1, 0x380

    .line 243
    .line 244
    or-int/2addr v2, v3

    .line 245
    const v3, 0x180c00

    .line 246
    .line 247
    .line 248
    or-int v24, v2, v3

    .line 249
    .line 250
    shr-int/lit8 v2, v1, 0x6

    .line 251
    .line 252
    and-int/lit16 v2, v2, 0x380

    .line 253
    .line 254
    const/16 v3, 0x30

    .line 255
    .line 256
    or-int/2addr v2, v3

    .line 257
    shr-int/lit8 v1, v1, 0x12

    .line 258
    .line 259
    and-int/lit16 v1, v1, 0x1c00

    .line 260
    .line 261
    or-int v25, v2, v1

    .line 262
    .line 263
    const/16 v18, 0x0

    .line 264
    .line 265
    const/16 v19, 0x0

    .line 266
    .line 267
    const/4 v14, 0x0

    .line 268
    const/16 v26, 0x700

    .line 269
    .line 270
    move-object/from16 v23, v0

    .line 271
    .line 272
    move-object/from16 v22, v9

    .line 273
    .line 274
    invoke-static/range {v11 .. v26}, LU/v;->a(LO0/i;LU/L;LS/T0;ZLO/C;ZLK/X0;LO0/e$a;LS/e$m;LO0/e$b;LS/e$e;Loi/l;Lz0/n;III)V

    .line 275
    .line 276
    .line 277
    move-object v1, v11

    .line 278
    move-object v2, v12

    .line 279
    move-object v6, v15

    .line 280
    move/from16 v7, v16

    .line 281
    .line 282
    move-object/from16 v8, v17

    .line 283
    .line 284
    move-object/from16 v5, v20

    .line 285
    .line 286
    move-object/from16 v4, v21

    .line 287
    .line 288
    goto :goto_9

    .line 289
    :cond_11
    move-object/from16 v23, v0

    .line 290
    .line 291
    invoke-virtual/range {v23 .. v23}, Lz0/q;->I()V

    .line 292
    .line 293
    .line 294
    move-object/from16 v1, p0

    .line 295
    .line 296
    move-object/from16 v5, p4

    .line 297
    .line 298
    move-object/from16 v6, p5

    .line 299
    .line 300
    move/from16 v7, p6

    .line 301
    .line 302
    move-object/from16 v8, p7

    .line 303
    .line 304
    move-object v4, v3

    .line 305
    :goto_9
    invoke-virtual/range {v23 .. v23}, Lz0/q;->a0()Lz0/S0;

    .line 306
    .line 307
    .line 308
    move-result-object v12

    .line 309
    if-eqz v12, :cond_12

    .line 310
    .line 311
    new-instance v0, LSb/a3;

    .line 312
    .line 313
    move-object/from16 v3, p2

    .line 314
    .line 315
    move-object/from16 v9, p8

    .line 316
    .line 317
    move/from16 v11, p11

    .line 318
    .line 319
    invoke-direct/range {v0 .. v11}, LSb/a3;-><init>(LO0/i$a;LU/L;LS/T0;LS/e$e;LO0/e$b;LO/C;ZLK/X0;Loi/l;II)V

    .line 320
    .line 321
    .line 322
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 323
    .line 324
    :cond_12
    return-void
.end method
