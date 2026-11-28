.class public final LV/h;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LV/b$a;LO0/i;LV/Z;LS/T0;LS/e$m;LS/e$e;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p5

    .line 4
    .line 5
    move/from16 v0, p11

    .line 6
    .line 7
    const v2, -0x7b81c7d6

    .line 8
    .line 9
    .line 10
    move-object/from16 v3, p10

    .line 11
    .line 12
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v12

    .line 16
    and-int/lit8 v2, v0, 0x6

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    const/4 v4, 0x4

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    move v2, v4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v2, v3

    .line 31
    :goto_0
    or-int/2addr v2, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v2, v0

    .line 34
    :goto_1
    and-int/lit8 v5, v0, 0x30

    .line 35
    .line 36
    if-nez v5, :cond_3

    .line 37
    .line 38
    move-object/from16 v5, p1

    .line 39
    .line 40
    invoke-virtual {v12, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    if-eqz v8, :cond_2

    .line 45
    .line 46
    const/16 v8, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v8, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v2, v8

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move-object/from16 v5, p1

    .line 54
    .line 55
    :goto_3
    and-int/lit16 v8, v0, 0x180

    .line 56
    .line 57
    if-nez v8, :cond_5

    .line 58
    .line 59
    move-object/from16 v8, p2

    .line 60
    .line 61
    invoke-virtual {v12, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v9

    .line 65
    if-eqz v9, :cond_4

    .line 66
    .line 67
    const/16 v9, 0x100

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_4
    const/16 v9, 0x80

    .line 71
    .line 72
    :goto_4
    or-int/2addr v2, v9

    .line 73
    goto :goto_5

    .line 74
    :cond_5
    move-object/from16 v8, p2

    .line 75
    .line 76
    :goto_5
    and-int/lit16 v9, v0, 0xc00

    .line 77
    .line 78
    if-nez v9, :cond_7

    .line 79
    .line 80
    move-object/from16 v9, p3

    .line 81
    .line 82
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    if-eqz v10, :cond_6

    .line 87
    .line 88
    const/16 v10, 0x800

    .line 89
    .line 90
    goto :goto_6

    .line 91
    :cond_6
    const/16 v10, 0x400

    .line 92
    .line 93
    :goto_6
    or-int/2addr v2, v10

    .line 94
    goto :goto_7

    .line 95
    :cond_7
    move-object/from16 v9, p3

    .line 96
    .line 97
    :goto_7
    or-int/lit16 v2, v2, 0x6000

    .line 98
    .line 99
    const/high16 v10, 0x30000

    .line 100
    .line 101
    and-int v11, v0, v10

    .line 102
    .line 103
    if-nez v11, :cond_a

    .line 104
    .line 105
    and-int/lit8 v11, p12, 0x20

    .line 106
    .line 107
    if-nez v11, :cond_8

    .line 108
    .line 109
    move-object/from16 v11, p4

    .line 110
    .line 111
    invoke-virtual {v12, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v13

    .line 115
    if-eqz v13, :cond_9

    .line 116
    .line 117
    const/high16 v13, 0x20000

    .line 118
    .line 119
    goto :goto_8

    .line 120
    :cond_8
    move-object/from16 v11, p4

    .line 121
    .line 122
    :cond_9
    const/high16 v13, 0x10000

    .line 123
    .line 124
    :goto_8
    or-int/2addr v2, v13

    .line 125
    goto :goto_9

    .line 126
    :cond_a
    move-object/from16 v11, p4

    .line 127
    .line 128
    :goto_9
    const/high16 v13, 0x180000

    .line 129
    .line 130
    and-int/2addr v13, v0

    .line 131
    if-nez v13, :cond_c

    .line 132
    .line 133
    invoke-virtual {v12, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v13

    .line 137
    if-eqz v13, :cond_b

    .line 138
    .line 139
    const/high16 v13, 0x100000

    .line 140
    .line 141
    goto :goto_a

    .line 142
    :cond_b
    const/high16 v13, 0x80000

    .line 143
    .line 144
    :goto_a
    or-int/2addr v2, v13

    .line 145
    :cond_c
    const/high16 v13, 0xc00000

    .line 146
    .line 147
    and-int/2addr v13, v0

    .line 148
    if-nez v13, :cond_d

    .line 149
    .line 150
    const/high16 v13, 0x400000

    .line 151
    .line 152
    or-int/2addr v2, v13

    .line 153
    :cond_d
    const/high16 v13, 0x6000000

    .line 154
    .line 155
    or-int/2addr v13, v2

    .line 156
    const/high16 v14, 0x30000000

    .line 157
    .line 158
    and-int/2addr v14, v0

    .line 159
    if-nez v14, :cond_e

    .line 160
    .line 161
    const/high16 v13, 0x16000000

    .line 162
    .line 163
    or-int/2addr v13, v2

    .line 164
    :cond_e
    move-object/from16 v11, p9

    .line 165
    .line 166
    invoke-virtual {v12, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-eqz v2, :cond_f

    .line 171
    .line 172
    move v2, v4

    .line 173
    goto :goto_b

    .line 174
    :cond_f
    move v2, v3

    .line 175
    :goto_b
    const v14, 0x12492493

    .line 176
    .line 177
    .line 178
    and-int/2addr v14, v13

    .line 179
    move/from16 p10, v10

    .line 180
    .line 181
    const v10, 0x12492492

    .line 182
    .line 183
    .line 184
    const/16 v16, 0x0

    .line 185
    .line 186
    if-ne v14, v10, :cond_11

    .line 187
    .line 188
    and-int/lit8 v10, v2, 0x3

    .line 189
    .line 190
    if-eq v10, v3, :cond_10

    .line 191
    .line 192
    goto :goto_c

    .line 193
    :cond_10
    move/from16 v3, v16

    .line 194
    .line 195
    goto :goto_d

    .line 196
    :cond_11
    :goto_c
    const/4 v3, 0x1

    .line 197
    :goto_d
    and-int/lit8 v10, v13, 0x1

    .line 198
    .line 199
    invoke-virtual {v12, v10, v3}, Lz0/q;->s(IZ)Z

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    if-eqz v3, :cond_20

    .line 204
    .line 205
    invoke-virtual {v12}, Lz0/q;->z0()V

    .line 206
    .line 207
    .line 208
    and-int/lit8 v3, v0, 0x1

    .line 209
    .line 210
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 211
    .line 212
    const v14, -0x71c00001

    .line 213
    .line 214
    .line 215
    const v17, -0x70001

    .line 216
    .line 217
    .line 218
    if-eqz v3, :cond_14

    .line 219
    .line 220
    invoke-virtual {v12}, Lz0/q;->g0()Z

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    if-eqz v3, :cond_12

    .line 225
    .line 226
    goto :goto_e

    .line 227
    :cond_12
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 228
    .line 229
    .line 230
    and-int/lit8 v3, p12, 0x20

    .line 231
    .line 232
    if-eqz v3, :cond_13

    .line 233
    .line 234
    and-int v13, v13, v17

    .line 235
    .line 236
    :cond_13
    and-int v3, v13, v14

    .line 237
    .line 238
    move-object/from16 v14, p6

    .line 239
    .line 240
    move/from16 v13, p7

    .line 241
    .line 242
    move-object/from16 v8, p8

    .line 243
    .line 244
    move v15, v3

    .line 245
    move-object/from16 v3, p4

    .line 246
    .line 247
    goto :goto_11

    .line 248
    :cond_14
    :goto_e
    and-int/lit8 v3, p12, 0x20

    .line 249
    .line 250
    if-eqz v3, :cond_15

    .line 251
    .line 252
    sget-object v3, LS/e;->c:LS/e$l;

    .line 253
    .line 254
    and-int v13, v13, v17

    .line 255
    .line 256
    :goto_f
    move/from16 v17, v14

    .line 257
    .line 258
    goto :goto_10

    .line 259
    :cond_15
    move-object/from16 v3, p4

    .line 260
    .line 261
    goto :goto_f

    .line 262
    :goto_10
    invoke-static {v12}, LH/e1;->a(Lz0/n;)LI/y;

    .line 263
    .line 264
    .line 265
    move-result-object v14

    .line 266
    invoke-virtual {v12, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v18

    .line 270
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v15

    .line 274
    if-nez v18, :cond_16

    .line 275
    .line 276
    if-ne v15, v10, :cond_17

    .line 277
    .line 278
    :cond_16
    new-instance v15, LO/C;

    .line 279
    .line 280
    invoke-direct {v15, v14}, LO/C;-><init>(LI/y;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v12, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    :cond_17
    move-object v14, v15

    .line 287
    check-cast v14, LO/C;

    .line 288
    .line 289
    invoke-static {v12}, LK/a1;->a(Lz0/n;)LK/X0;

    .line 290
    .line 291
    .line 292
    move-result-object v15

    .line 293
    and-int v13, v13, v17

    .line 294
    .line 295
    move-object v8, v15

    .line 296
    move v15, v13

    .line 297
    const/4 v13, 0x1

    .line 298
    :goto_11
    invoke-virtual {v12}, Lz0/q;->Z()V

    .line 299
    .line 300
    .line 301
    and-int/lit8 v17, v15, 0xe

    .line 302
    .line 303
    shr-int/lit8 v18, v15, 0xf

    .line 304
    .line 305
    and-int/lit8 v18, v18, 0x70

    .line 306
    .line 307
    or-int v17, v17, v18

    .line 308
    .line 309
    and-int/lit8 v18, v17, 0xe

    .line 310
    .line 311
    xor-int/lit8 v7, v18, 0x6

    .line 312
    .line 313
    if-le v7, v4, :cond_18

    .line 314
    .line 315
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v7

    .line 319
    if-nez v7, :cond_19

    .line 320
    .line 321
    :cond_18
    and-int/lit8 v7, v17, 0x6

    .line 322
    .line 323
    if-ne v7, v4, :cond_1a

    .line 324
    .line 325
    :cond_19
    const/4 v4, 0x1

    .line 326
    goto :goto_12

    .line 327
    :cond_1a
    move/from16 v4, v16

    .line 328
    .line 329
    :goto_12
    and-int/lit8 v7, v17, 0x70

    .line 330
    .line 331
    xor-int/lit8 v7, v7, 0x30

    .line 332
    .line 333
    const/16 v0, 0x20

    .line 334
    .line 335
    if-le v7, v0, :cond_1b

    .line 336
    .line 337
    invoke-virtual {v12, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result v7

    .line 341
    if-nez v7, :cond_1c

    .line 342
    .line 343
    :cond_1b
    and-int/lit8 v7, v17, 0x30

    .line 344
    .line 345
    if-ne v7, v0, :cond_1d

    .line 346
    .line 347
    :cond_1c
    const/16 v19, 0x1

    .line 348
    .line 349
    goto :goto_13

    .line 350
    :cond_1d
    move/from16 v19, v16

    .line 351
    .line 352
    :goto_13
    or-int v0, v4, v19

    .line 353
    .line 354
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    if-nez v0, :cond_1e

    .line 359
    .line 360
    if-ne v4, v10, :cond_1f

    .line 361
    .line 362
    :cond_1e
    new-instance v4, LV/d;

    .line 363
    .line 364
    new-instance v0, LV/g;

    .line 365
    .line 366
    invoke-direct {v0, v1, v6}, LV/g;-><init>(LV/b$a;LS/e$e;)V

    .line 367
    .line 368
    .line 369
    invoke-direct {v4, v0}, LV/d;-><init>(LV/g;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v12, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    :cond_1f
    check-cast v4, LV/Q;

    .line 376
    .line 377
    shr-int/lit8 v0, v15, 0x3

    .line 378
    .line 379
    and-int/lit8 v7, v0, 0xe

    .line 380
    .line 381
    or-int v7, v7, p10

    .line 382
    .line 383
    and-int/lit8 v10, v0, 0x70

    .line 384
    .line 385
    or-int/2addr v7, v10

    .line 386
    and-int/lit16 v10, v15, 0x1c00

    .line 387
    .line 388
    or-int/2addr v7, v10

    .line 389
    const v10, 0xe000

    .line 390
    .line 391
    .line 392
    and-int/2addr v10, v15

    .line 393
    or-int/2addr v7, v10

    .line 394
    const/high16 v10, 0x1c00000

    .line 395
    .line 396
    and-int/2addr v0, v10

    .line 397
    or-int/2addr v0, v7

    .line 398
    shl-int/lit8 v7, v15, 0xc

    .line 399
    .line 400
    const/high16 v10, 0x70000000

    .line 401
    .line 402
    and-int/2addr v7, v10

    .line 403
    or-int/2addr v0, v7

    .line 404
    shr-int/lit8 v7, v15, 0x12

    .line 405
    .line 406
    and-int/lit8 v7, v7, 0xe

    .line 407
    .line 408
    shl-int/lit8 v2, v2, 0x3

    .line 409
    .line 410
    and-int/lit8 v2, v2, 0x70

    .line 411
    .line 412
    or-int/2addr v2, v7

    .line 413
    move-object v10, v6

    .line 414
    move v7, v13

    .line 415
    move-object v6, v14

    .line 416
    move v13, v0

    .line 417
    move v14, v2

    .line 418
    move-object v2, v5

    .line 419
    move-object v5, v9

    .line 420
    move-object v9, v3

    .line 421
    move-object/from16 v3, p2

    .line 422
    .line 423
    invoke-static/range {v2 .. v14}, LV/D;->a(LO0/i;LV/Z;LV/Q;LS/T0;LO/C;ZLK/X0;LS/e$m;LS/e$e;Loi/l;Lz0/n;II)V

    .line 424
    .line 425
    .line 426
    move-object v5, v9

    .line 427
    move-object v9, v8

    .line 428
    move v8, v7

    .line 429
    move-object v7, v6

    .line 430
    goto :goto_14

    .line 431
    :cond_20
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 432
    .line 433
    .line 434
    move-object/from16 v5, p4

    .line 435
    .line 436
    move-object/from16 v7, p6

    .line 437
    .line 438
    move/from16 v8, p7

    .line 439
    .line 440
    move-object/from16 v9, p8

    .line 441
    .line 442
    :goto_14
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 443
    .line 444
    .line 445
    move-result-object v13

    .line 446
    if-eqz v13, :cond_21

    .line 447
    .line 448
    new-instance v0, LV/f;

    .line 449
    .line 450
    move-object/from16 v2, p1

    .line 451
    .line 452
    move-object/from16 v3, p2

    .line 453
    .line 454
    move-object/from16 v4, p3

    .line 455
    .line 456
    move-object/from16 v6, p5

    .line 457
    .line 458
    move-object/from16 v10, p9

    .line 459
    .line 460
    move/from16 v11, p11

    .line 461
    .line 462
    move/from16 v12, p12

    .line 463
    .line 464
    invoke-direct/range {v0 .. v12}, LV/f;-><init>(LV/b$a;LO0/i;LV/Z;LS/T0;LS/e$m;LS/e$e;LO/C;ZLK/X0;Loi/l;II)V

    .line 465
    .line 466
    .line 467
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 468
    .line 469
    :cond_21
    return-void
.end method
