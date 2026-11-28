.class public final LCk/Y;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCk/Y$a;
    }
.end annotation


# direct methods
.method public static final a(LV/v;LCk/c0;Ljava/lang/String;LO0/i;ZLO0/i;LH0/h;Lz0/n;II)V
    .locals 22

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
    move/from16 v0, p8

    .line 8
    .line 9
    const-string v4, "<this>"

    .line 10
    .line 11
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v4, "state"

    .line 15
    .line 16
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v4, "key"

    .line 20
    .line 21
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const v4, 0x4ec32958

    .line 25
    .line 26
    .line 27
    move-object/from16 v5, p7

    .line 28
    .line 29
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    and-int/lit8 v4, v0, 0x6

    .line 34
    .line 35
    if-nez v4, :cond_1

    .line 36
    .line 37
    invoke-virtual {v8, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_0

    .line 42
    .line 43
    const/4 v4, 0x4

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v4, 0x2

    .line 46
    :goto_0
    or-int/2addr v4, v0

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move v4, v0

    .line 49
    :goto_1
    and-int/lit8 v5, v0, 0x30

    .line 50
    .line 51
    if-nez v5, :cond_3

    .line 52
    .line 53
    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_2

    .line 58
    .line 59
    const/16 v5, 0x20

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const/16 v5, 0x10

    .line 63
    .line 64
    :goto_2
    or-int/2addr v4, v5

    .line 65
    :cond_3
    and-int/lit16 v5, v0, 0x180

    .line 66
    .line 67
    if-nez v5, :cond_5

    .line 68
    .line 69
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_4

    .line 74
    .line 75
    const/16 v5, 0x100

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    const/16 v5, 0x80

    .line 79
    .line 80
    :goto_3
    or-int/2addr v4, v5

    .line 81
    :cond_5
    and-int/lit8 v5, p9, 0x4

    .line 82
    .line 83
    if-eqz v5, :cond_7

    .line 84
    .line 85
    or-int/lit16 v4, v4, 0xc00

    .line 86
    .line 87
    :cond_6
    move-object/from16 v7, p3

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_7
    and-int/lit16 v7, v0, 0xc00

    .line 91
    .line 92
    if-nez v7, :cond_6

    .line 93
    .line 94
    move-object/from16 v7, p3

    .line 95
    .line 96
    invoke-virtual {v8, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v9

    .line 100
    if-eqz v9, :cond_8

    .line 101
    .line 102
    const/16 v9, 0x800

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_8
    const/16 v9, 0x400

    .line 106
    .line 107
    :goto_4
    or-int/2addr v4, v9

    .line 108
    :goto_5
    or-int/lit16 v9, v4, 0x6000

    .line 109
    .line 110
    const/high16 v10, 0x30000

    .line 111
    .line 112
    and-int/2addr v10, v0

    .line 113
    if-nez v10, :cond_9

    .line 114
    .line 115
    const v9, 0x16000

    .line 116
    .line 117
    .line 118
    or-int/2addr v9, v4

    .line 119
    :cond_9
    const/high16 v4, 0x180000

    .line 120
    .line 121
    and-int/2addr v4, v0

    .line 122
    if-nez v4, :cond_b

    .line 123
    .line 124
    move-object/from16 v4, p6

    .line 125
    .line 126
    invoke-virtual {v8, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    if-eqz v10, :cond_a

    .line 131
    .line 132
    const/high16 v10, 0x100000

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_a
    const/high16 v10, 0x80000

    .line 136
    .line 137
    :goto_6
    or-int/2addr v9, v10

    .line 138
    goto :goto_7

    .line 139
    :cond_b
    move-object/from16 v4, p6

    .line 140
    .line 141
    :goto_7
    const v10, 0x92493

    .line 142
    .line 143
    .line 144
    and-int/2addr v10, v9

    .line 145
    const v11, 0x92492

    .line 146
    .line 147
    .line 148
    if-ne v10, v11, :cond_d

    .line 149
    .line 150
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    if-nez v10, :cond_c

    .line 155
    .line 156
    goto :goto_8

    .line 157
    :cond_c
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 158
    .line 159
    .line 160
    move/from16 v5, p4

    .line 161
    .line 162
    move-object/from16 v6, p5

    .line 163
    .line 164
    move-object v4, v7

    .line 165
    goto/16 :goto_e

    .line 166
    .line 167
    :cond_d
    :goto_8
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 168
    .line 169
    .line 170
    and-int/lit8 v10, v0, 0x1

    .line 171
    .line 172
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 173
    .line 174
    const/4 v12, 0x1

    .line 175
    const v13, -0x70001

    .line 176
    .line 177
    .line 178
    if-eqz v10, :cond_f

    .line 179
    .line 180
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 181
    .line 182
    .line 183
    move-result v10

    .line 184
    if-eqz v10, :cond_e

    .line 185
    .line 186
    goto :goto_9

    .line 187
    :cond_e
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 188
    .line 189
    .line 190
    and-int v5, v9, v13

    .line 191
    .line 192
    move-object/from16 v13, p5

    .line 193
    .line 194
    move v6, v5

    .line 195
    move-object v10, v7

    .line 196
    const/16 v16, 0x20

    .line 197
    .line 198
    move/from16 v5, p4

    .line 199
    .line 200
    goto :goto_a

    .line 201
    :cond_f
    :goto_9
    if-eqz v5, :cond_10

    .line 202
    .line 203
    move-object v7, v11

    .line 204
    :cond_10
    const/4 v5, 0x0

    .line 205
    const/high16 v10, 0x43c80000    # 400.0f

    .line 206
    .line 207
    const/4 v14, 0x0

    .line 208
    const/4 v15, 0x5

    .line 209
    move/from16 p7, v13

    .line 210
    .line 211
    invoke-static {v5, v10, v14, v15}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 212
    .line 213
    .line 214
    move-result-object v13

    .line 215
    move-object/from16 p3, v7

    .line 216
    .line 217
    const/16 v16, 0x20

    .line 218
    .line 219
    int-to-long v6, v12

    .line 220
    shl-long v17, v6, v16

    .line 221
    .line 222
    const-wide v19, 0xffffffffL

    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    and-long v6, v6, v19

    .line 228
    .line 229
    or-long v6, v17, v6

    .line 230
    .line 231
    new-instance v14, LO1/j;

    .line 232
    .line 233
    invoke-direct {v14, v6, v7}, LO1/j;-><init>(J)V

    .line 234
    .line 235
    .line 236
    invoke-static {v5, v10, v14, v12}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    const/4 v7, 0x0

    .line 241
    invoke-static {v5, v10, v7, v15}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    invoke-interface {v1, v13, v6, v5}, LV/v;->a(LI/l0;LI/l0;LI/l0;)LO0/i;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    and-int v6, v9, p7

    .line 250
    .line 251
    move-object/from16 v10, p3

    .line 252
    .line 253
    move-object v13, v5

    .line 254
    move v5, v12

    .line 255
    :goto_a
    invoke-virtual {v8}, Lz0/q;->Z()V

    .line 256
    .line 257
    .line 258
    new-instance v7, LCk/E;

    .line 259
    .line 260
    const/4 v9, 0x0

    .line 261
    invoke-direct {v7, v3, v9, v2}, LCk/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    invoke-static {v7}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    invoke-virtual {v7}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v9

    .line 272
    check-cast v9, Ljava/lang/Boolean;

    .line 273
    .line 274
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 275
    .line 276
    .line 277
    move-result v9

    .line 278
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 279
    .line 280
    const/4 v15, 0x0

    .line 281
    if-eqz v9, :cond_14

    .line 282
    .line 283
    const v9, -0xfe5a94

    .line 284
    .line 285
    .line 286
    invoke-virtual {v8, v9}, Lz0/q;->P(I)V

    .line 287
    .line 288
    .line 289
    invoke-static {v11}, Lcom/apple/android/music/library3/X0;->j(LO0/i;)LO0/i;

    .line 290
    .line 291
    .line 292
    move-result-object v9

    .line 293
    const v11, -0x6320f236

    .line 294
    .line 295
    .line 296
    invoke-virtual {v8, v11}, Lz0/q;->P(I)V

    .line 297
    .line 298
    .line 299
    and-int/lit8 v11, v6, 0x70

    .line 300
    .line 301
    move/from16 v12, v16

    .line 302
    .line 303
    if-ne v11, v12, :cond_11

    .line 304
    .line 305
    const/4 v12, 0x1

    .line 306
    goto :goto_b

    .line 307
    :cond_11
    move v12, v15

    .line 308
    :goto_b
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v11

    .line 312
    if-nez v12, :cond_12

    .line 313
    .line 314
    if-ne v11, v14, :cond_13

    .line 315
    .line 316
    :cond_12
    new-instance v11, LBa/f0;

    .line 317
    .line 318
    const/4 v12, 0x1

    .line 319
    invoke-direct {v11, v2, v12}, LBa/f0;-><init>(Ljava/lang/Object;I)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v8, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    :cond_13
    check-cast v11, Loi/l;

    .line 326
    .line 327
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 328
    .line 329
    .line 330
    invoke-static {v9, v11}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 331
    .line 332
    .line 333
    move-result-object v9

    .line 334
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 335
    .line 336
    .line 337
    goto :goto_d

    .line 338
    :cond_14
    iget-object v9, v2, LCk/K;->s:Lz0/C0;

    .line 339
    .line 340
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v9

    .line 344
    invoke-virtual {v3, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v9

    .line 348
    if-eqz v9, :cond_18

    .line 349
    .line 350
    const v9, -0xfa7638

    .line 351
    .line 352
    .line 353
    invoke-virtual {v8, v9}, Lz0/q;->P(I)V

    .line 354
    .line 355
    .line 356
    invoke-static {v11}, Lcom/apple/android/music/library3/X0;->j(LO0/i;)LO0/i;

    .line 357
    .line 358
    .line 359
    move-result-object v9

    .line 360
    const v11, -0x6320d212

    .line 361
    .line 362
    .line 363
    invoke-virtual {v8, v11}, Lz0/q;->P(I)V

    .line 364
    .line 365
    .line 366
    and-int/lit8 v11, v6, 0x70

    .line 367
    .line 368
    const/16 v12, 0x20

    .line 369
    .line 370
    if-ne v11, v12, :cond_15

    .line 371
    .line 372
    const/4 v12, 0x1

    .line 373
    goto :goto_c

    .line 374
    :cond_15
    move v12, v15

    .line 375
    :goto_c
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v11

    .line 379
    if-nez v12, :cond_16

    .line 380
    .line 381
    if-ne v11, v14, :cond_17

    .line 382
    .line 383
    :cond_16
    new-instance v11, LCk/W;

    .line 384
    .line 385
    const/4 v12, 0x0

    .line 386
    invoke-direct {v11, v2, v12}, LCk/W;-><init>(Ljava/lang/Object;I)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v8, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    :cond_17
    check-cast v11, Loi/l;

    .line 393
    .line 394
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 395
    .line 396
    .line 397
    invoke-static {v9, v11}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 398
    .line 399
    .line 400
    move-result-object v9

    .line 401
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 402
    .line 403
    .line 404
    goto :goto_d

    .line 405
    :cond_18
    const v9, -0xf65268

    .line 406
    .line 407
    .line 408
    invoke-virtual {v8, v9}, Lz0/q;->P(I)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 412
    .line 413
    .line 414
    move-object v9, v13

    .line 415
    :goto_d
    invoke-interface {v10, v9}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 416
    .line 417
    .line 418
    move-result-object v9

    .line 419
    invoke-virtual {v7}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v7

    .line 423
    check-cast v7, Ljava/lang/Boolean;

    .line 424
    .line 425
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 426
    .line 427
    .line 428
    move-result v7

    .line 429
    shr-int/lit8 v6, v6, 0x3

    .line 430
    .line 431
    const v11, 0x71c7e

    .line 432
    .line 433
    .line 434
    and-int/2addr v6, v11

    .line 435
    move/from16 v21, v7

    .line 436
    .line 437
    move-object v7, v4

    .line 438
    move-object v4, v9

    .line 439
    move v9, v6

    .line 440
    move/from16 v6, v21

    .line 441
    .line 442
    invoke-static/range {v2 .. v9}, LCk/z;->a(LCk/K;Ljava/lang/Object;LO0/i;ZZLH0/h;Lz0/n;I)V

    .line 443
    .line 444
    .line 445
    move-object v4, v10

    .line 446
    move-object v6, v13

    .line 447
    :goto_e
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 448
    .line 449
    .line 450
    move-result-object v10

    .line 451
    if-eqz v10, :cond_19

    .line 452
    .line 453
    new-instance v0, LCk/X;

    .line 454
    .line 455
    move-object/from16 v2, p1

    .line 456
    .line 457
    move-object/from16 v3, p2

    .line 458
    .line 459
    move-object/from16 v7, p6

    .line 460
    .line 461
    move/from16 v8, p8

    .line 462
    .line 463
    move/from16 v9, p9

    .line 464
    .line 465
    invoke-direct/range {v0 .. v9}, LCk/X;-><init>(LV/v;LCk/c0;Ljava/lang/String;LO0/i;ZLO0/i;LH0/h;II)V

    .line 466
    .line 467
    .line 468
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 469
    .line 470
    :cond_19
    return-void
.end method

.method public static final b(LV/Z;Loi/r;Lz0/n;)LCk/c0;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "lazyGridState"

    .line 7
    .line 8
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v3, "onMove"

    .line 12
    .line 13
    move-object/from16 v4, p1

    .line 14
    .line 15
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const v3, 0x48116013

    .line 19
    .line 20
    .line 21
    invoke-interface {v1, v3}, Lz0/n;->P(I)V

    .line 22
    .line 23
    .line 24
    int-to-float v3, v2

    .line 25
    new-instance v5, LS/T0;

    .line 26
    .line 27
    invoke-direct {v5, v3, v3, v3, v3}, LS/T0;-><init>(FFFF)V

    .line 28
    .line 29
    .line 30
    sget v6, LCk/u;->a:F

    .line 31
    .line 32
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 33
    .line 34
    const v8, -0x4a53aaa6

    .line 35
    .line 36
    .line 37
    invoke-interface {v1, v8}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    if-nez v8, :cond_0

    .line 49
    .line 50
    if-ne v9, v7, :cond_1

    .line 51
    .line 52
    :cond_0
    new-instance v9, LCk/V;

    .line 53
    .line 54
    invoke-direct {v9, v0, v2}, LCk/V;-><init>(Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v1, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    check-cast v9, Loi/a;

    .line 61
    .line 62
    invoke-interface {v1}, Lz0/n;->J()V

    .line 63
    .line 64
    .line 65
    invoke-static {v0, v9, v1}, Lcom/apple/android/music/library3/W;->d(LO/e1;Loi/a;Lz0/n;)LCk/u0;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    sget-object v8, LCk/t0;->SWAP:LCk/t0;

    .line 70
    .line 71
    sget-object v9, Lp1/o0;->h:Lz0/E1;

    .line 72
    .line 73
    invoke-interface {v1, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v9

    .line 77
    check-cast v9, LO1/c;

    .line 78
    .line 79
    invoke-interface {v9, v6}, LO1/c;->A1(F)F

    .line 80
    .line 81
    .line 82
    move-result v14

    .line 83
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    if-ne v10, v7, :cond_2

    .line 88
    .line 89
    sget-object v10, Lz0/V;->a:Lz0/S;

    .line 90
    .line 91
    invoke-interface {v1}, Lz0/n;->p()Lei/e;

    .line 92
    .line 93
    .line 94
    move-result-object v10

    .line 95
    new-instance v11, Lz0/e1;

    .line 96
    .line 97
    invoke-direct {v11, v10}, Lz0/e1;-><init>(Lei/e;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v1, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    move-object v10, v11

    .line 104
    :cond_2
    move-object v12, v10

    .line 105
    check-cast v12, LNj/G;

    .line 106
    .line 107
    invoke-static/range {p1 .. p2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 108
    .line 109
    .line 110
    move-result-object v13

    .line 111
    sget-object v4, Lp1/o0;->n:Lz0/E1;

    .line 112
    .line 113
    invoke-interface {v1, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    check-cast v4, LO1/n;

    .line 118
    .line 119
    invoke-static {v5, v4}, LS/O0;->d(LS/R0;LO1/n;)F

    .line 120
    .line 121
    .line 122
    move-result v10

    .line 123
    invoke-interface {v9, v10}, LO1/c;->A1(F)F

    .line 124
    .line 125
    .line 126
    move-result v10

    .line 127
    invoke-static {v5, v4}, LS/O0;->c(LS/R0;LO1/n;)F

    .line 128
    .line 129
    .line 130
    move-result v11

    .line 131
    invoke-interface {v9, v11}, LO1/c;->A1(F)F

    .line 132
    .line 133
    .line 134
    move-result v11

    .line 135
    invoke-interface {v9, v3}, LO1/c;->A1(F)F

    .line 136
    .line 137
    .line 138
    move-result v15

    .line 139
    invoke-interface {v9, v3}, LO1/c;->A1(F)F

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    new-instance v9, LCk/a;

    .line 144
    .line 145
    invoke-direct {v9, v10, v11, v15, v3}, LCk/a;-><init>(FFFF)V

    .line 146
    .line 147
    .line 148
    const v3, -0x4a532924

    .line 149
    .line 150
    .line 151
    invoke-interface {v1, v3}, Lz0/n;->P(I)V

    .line 152
    .line 153
    .line 154
    invoke-interface {v1, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    invoke-interface {v1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v10

    .line 162
    or-int/2addr v3, v10

    .line 163
    invoke-interface {v1, v6}, Lz0/n;->d(F)Z

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    or-int/2addr v3, v6

    .line 168
    invoke-interface {v1, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    or-int/2addr v3, v5

    .line 173
    invoke-interface {v1, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    or-int/2addr v3, v5

    .line 178
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    if-nez v3, :cond_3

    .line 183
    .line 184
    if-ne v5, v7, :cond_4

    .line 185
    .line 186
    :cond_3
    new-instance v10, LCk/c0;

    .line 187
    .line 188
    const-string v3, "scope"

    .line 189
    .line 190
    invoke-static {v12, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    const-string v3, "scroller"

    .line 194
    .line 195
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    const-string v3, "scrollMoveMode"

    .line 199
    .line 200
    invoke-static {v8, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    const-string v3, "layoutDirection"

    .line 204
    .line 205
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    new-instance v11, LCk/b0;

    .line 209
    .line 210
    invoke-direct {v11, v0}, LCk/b0;-><init>(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    const/16 v19, 0x0

    .line 214
    .line 215
    const/16 v20, 0x300

    .line 216
    .line 217
    move-object/from16 v16, v2

    .line 218
    .line 219
    move-object/from16 v18, v4

    .line 220
    .line 221
    move-object/from16 v17, v8

    .line 222
    .line 223
    move-object v15, v9

    .line 224
    invoke-direct/range {v10 .. v20}, LCk/K;-><init>(LCk/n;LNj/G;Lz0/t0;FLCk/a;LCk/u0;LCk/t0;LO1/n;Loi/p;I)V

    .line 225
    .line 226
    .line 227
    invoke-interface {v1, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    move-object v5, v10

    .line 231
    :cond_4
    check-cast v5, LCk/c0;

    .line 232
    .line 233
    invoke-interface {v1}, Lz0/n;->J()V

    .line 234
    .line 235
    .line 236
    invoke-interface {v1}, Lz0/n;->J()V

    .line 237
    .line 238
    .line 239
    return-object v5
.end method
