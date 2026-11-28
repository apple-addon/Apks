.class public final Lw0/j2;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x30

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lw0/j2;->a:F

    .line 5
    .line 6
    sput v0, Lw0/j2;->b:F

    .line 7
    .line 8
    const/16 v0, 0xc

    .line 9
    .line 10
    int-to-float v0, v0

    .line 11
    sput v0, Lw0/j2;->c:F

    .line 12
    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    int-to-float v0, v0

    .line 16
    sput v0, Lw0/j2;->d:F

    .line 17
    .line 18
    const/16 v0, 0x70

    .line 19
    .line 20
    int-to-float v0, v0

    .line 21
    sput v0, Lw0/j2;->e:F

    .line 22
    .line 23
    const/16 v0, 0x118

    .line 24
    .line 25
    int-to-float v0, v0

    .line 26
    sput v0, Lw0/j2;->f:F

    .line 27
    .line 28
    return-void
.end method

.method public static final a(LO0/i;LI/b0;Lz0/t0;LK/p1;LV0/f0;JFFLH0/h;Lz0/n;I)V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move-object/from16 v0, p3

    .line 6
    .line 7
    move-object/from16 v10, p9

    .line 8
    .line 9
    const v2, 0x329a8275

    .line 10
    .line 11
    .line 12
    move-object/from16 v3, p10

    .line 13
    .line 14
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    const/4 v3, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v3, 0x2

    .line 27
    :goto_0
    or-int v3, p11, v3

    .line 28
    .line 29
    invoke-virtual {v2, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    const/16 v5, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v5, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v3, v5

    .line 41
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    const/16 v5, 0x800

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v5, 0x400

    .line 51
    .line 52
    :goto_2
    or-int/2addr v3, v5

    .line 53
    move-object/from16 v8, p4

    .line 54
    .line 55
    invoke-virtual {v2, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_3

    .line 60
    .line 61
    const/16 v5, 0x4000

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v5, 0x2000

    .line 65
    .line 66
    :goto_3
    or-int/2addr v3, v5

    .line 67
    move-wide/from16 v11, p5

    .line 68
    .line 69
    invoke-virtual {v2, v11, v12}, Lz0/q;->f(J)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_4

    .line 74
    .line 75
    const/high16 v5, 0x20000

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_4
    const/high16 v5, 0x10000

    .line 79
    .line 80
    :goto_4
    or-int/2addr v3, v5

    .line 81
    move/from16 v9, p7

    .line 82
    .line 83
    invoke-virtual {v2, v9}, Lz0/q;->d(F)Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_5

    .line 88
    .line 89
    const/high16 v5, 0x100000

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_5
    const/high16 v5, 0x80000

    .line 93
    .line 94
    :goto_5
    or-int/2addr v3, v5

    .line 95
    move/from16 v5, p8

    .line 96
    .line 97
    invoke-virtual {v2, v5}, Lz0/q;->d(F)Z

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    if-eqz v7, :cond_6

    .line 102
    .line 103
    const/high16 v7, 0x800000

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_6
    const/high16 v7, 0x400000

    .line 107
    .line 108
    :goto_6
    or-int/2addr v3, v7

    .line 109
    const/4 v7, 0x0

    .line 110
    invoke-virtual {v2, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v13

    .line 114
    if-eqz v13, :cond_7

    .line 115
    .line 116
    const/high16 v13, 0x4000000

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_7
    const/high16 v13, 0x2000000

    .line 120
    .line 121
    :goto_7
    or-int/2addr v3, v13

    .line 122
    invoke-virtual {v2, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v13

    .line 126
    if-eqz v13, :cond_8

    .line 127
    .line 128
    const/high16 v13, 0x20000000

    .line 129
    .line 130
    goto :goto_8

    .line 131
    :cond_8
    const/high16 v13, 0x10000000

    .line 132
    .line 133
    :goto_8
    or-int v18, v3, v13

    .line 134
    .line 135
    const v3, 0x12492493

    .line 136
    .line 137
    .line 138
    and-int v3, v18, v3

    .line 139
    .line 140
    const v13, 0x12492492

    .line 141
    .line 142
    .line 143
    if-eq v3, v13, :cond_9

    .line 144
    .line 145
    const/4 v3, 0x1

    .line 146
    goto :goto_9

    .line 147
    :cond_9
    const/4 v3, 0x0

    .line 148
    :goto_9
    and-int/lit8 v13, v18, 0x1

    .line 149
    .line 150
    invoke-virtual {v2, v13, v3}, Lz0/q;->s(IZ)Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-eqz v3, :cond_11

    .line 155
    .line 156
    shr-int/lit8 v3, v18, 0x3

    .line 157
    .line 158
    and-int/lit8 v3, v3, 0xe

    .line 159
    .line 160
    const/16 v13, 0x30

    .line 161
    .line 162
    or-int/2addr v3, v13

    .line 163
    and-int/lit8 v3, v3, 0x7e

    .line 164
    .line 165
    const-string v13, "DropDownMenu"

    .line 166
    .line 167
    invoke-static {v4, v13, v2, v3}, LI/P0;->d(LI/b0;Ljava/lang/String;Lz0/n;I)LI/C0;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    sget-object v13, Ly0/A;->FastSpatial:Ly0/A;

    .line 172
    .line 173
    invoke-static {v13, v2}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 174
    .line 175
    .line 176
    move-result-object v13

    .line 177
    sget-object v7, Ly0/A;->FastEffects:Ly0/A;

    .line 178
    .line 179
    invoke-static {v7, v2}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    sget-object v16, LI/i1;->a:LI/T0;

    .line 184
    .line 185
    iget-object v6, v3, LI/C0;->a:LI/b0;

    .line 186
    .line 187
    iget-object v14, v6, LI/b0;->b:Lz0/C0;

    .line 188
    .line 189
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v14

    .line 193
    check-cast v14, Ljava/lang/Boolean;

    .line 194
    .line 195
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 196
    .line 197
    .line 198
    move-result v14

    .line 199
    const v15, 0x894b891

    .line 200
    .line 201
    .line 202
    invoke-virtual {v2, v15}, Lz0/q;->P(I)V

    .line 203
    .line 204
    .line 205
    const v21, 0x3f4ccccd    # 0.8f

    .line 206
    .line 207
    .line 208
    const/high16 v22, 0x3f800000    # 1.0f

    .line 209
    .line 210
    if-eqz v14, :cond_a

    .line 211
    .line 212
    move/from16 v23, v22

    .line 213
    .line 214
    :goto_a
    const/4 v14, 0x0

    .line 215
    goto :goto_b

    .line 216
    :cond_a
    move/from16 v23, v21

    .line 217
    .line 218
    goto :goto_a

    .line 219
    :goto_b
    invoke-virtual {v2, v14}, Lz0/q;->Y(Z)V

    .line 220
    .line 221
    .line 222
    invoke-static/range {v23 .. v23}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 223
    .line 224
    .line 225
    move-result-object v14

    .line 226
    iget-object v15, v3, LI/C0;->d:Lz0/C0;

    .line 227
    .line 228
    invoke-virtual {v15}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v24

    .line 232
    check-cast v24, Ljava/lang/Boolean;

    .line 233
    .line 234
    invoke-virtual/range {v24 .. v24}, Ljava/lang/Boolean;->booleanValue()Z

    .line 235
    .line 236
    .line 237
    move-result v24

    .line 238
    move-object/from16 v25, v3

    .line 239
    .line 240
    const v3, 0x894b891

    .line 241
    .line 242
    .line 243
    invoke-virtual {v2, v3}, Lz0/q;->P(I)V

    .line 244
    .line 245
    .line 246
    if-eqz v24, :cond_b

    .line 247
    .line 248
    move/from16 v21, v22

    .line 249
    .line 250
    :cond_b
    const/4 v3, 0x0

    .line 251
    invoke-virtual {v2, v3}, Lz0/q;->Y(Z)V

    .line 252
    .line 253
    .line 254
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 255
    .line 256
    .line 257
    move-result-object v20

    .line 258
    invoke-virtual/range {v25 .. v25}, LI/C0;->e()LI/C0$b;

    .line 259
    .line 260
    .line 261
    const v3, -0x2c766954

    .line 262
    .line 263
    .line 264
    invoke-virtual {v2, v3}, Lz0/q;->P(I)V

    .line 265
    .line 266
    .line 267
    const/4 v3, 0x0

    .line 268
    invoke-virtual {v2, v3}, Lz0/q;->Y(Z)V

    .line 269
    .line 270
    .line 271
    const/16 v21, 0x1

    .line 272
    .line 273
    const/16 v17, 0x0

    .line 274
    .line 275
    move-object/from16 v11, v16

    .line 276
    .line 277
    move-object/from16 v16, v2

    .line 278
    .line 279
    move-object v2, v15

    .line 280
    move-object v15, v11

    .line 281
    move-object v12, v14

    .line 282
    move-object/from16 v11, v25

    .line 283
    .line 284
    move-object v14, v13

    .line 285
    move-object/from16 v13, v20

    .line 286
    .line 287
    invoke-static/range {v11 .. v17}, LI/P0;->c(LI/C0;Ljava/lang/Object;Ljava/lang/Object;LI/E;LI/S0;Lz0/n;I)LI/C0$d;

    .line 288
    .line 289
    .line 290
    move-result-object v12

    .line 291
    move-object/from16 v11, v16

    .line 292
    .line 293
    iget-object v6, v6, LI/b0;->b:Lz0/C0;

    .line 294
    .line 295
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v6

    .line 299
    check-cast v6, Ljava/lang/Boolean;

    .line 300
    .line 301
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 302
    .line 303
    .line 304
    move-result v6

    .line 305
    const v13, 0x353675a5

    .line 306
    .line 307
    .line 308
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 309
    .line 310
    .line 311
    const/4 v14, 0x0

    .line 312
    if-eqz v6, :cond_c

    .line 313
    .line 314
    move/from16 v6, v22

    .line 315
    .line 316
    goto :goto_c

    .line 317
    :cond_c
    move v6, v14

    .line 318
    :goto_c
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 319
    .line 320
    .line 321
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 322
    .line 323
    .line 324
    move-result-object v6

    .line 325
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    check-cast v2, Ljava/lang/Boolean;

    .line 330
    .line 331
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 336
    .line 337
    .line 338
    if-eqz v2, :cond_d

    .line 339
    .line 340
    goto :goto_d

    .line 341
    :cond_d
    move/from16 v22, v14

    .line 342
    .line 343
    :goto_d
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 344
    .line 345
    .line 346
    invoke-static/range {v22 .. v22}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 347
    .line 348
    .line 349
    move-result-object v13

    .line 350
    invoke-virtual/range {v25 .. v25}, LI/C0;->e()LI/C0$b;

    .line 351
    .line 352
    .line 353
    const v2, 0x2b53c0

    .line 354
    .line 355
    .line 356
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 360
    .line 361
    .line 362
    move-object v14, v12

    .line 363
    move-object v12, v6

    .line 364
    move-object v6, v14

    .line 365
    move-object v14, v7

    .line 366
    move-object/from16 v16, v11

    .line 367
    .line 368
    move-object/from16 v11, v25

    .line 369
    .line 370
    invoke-static/range {v11 .. v17}, LI/P0;->c(LI/C0;Ljava/lang/Object;Ljava/lang/Object;LI/E;LI/S0;Lz0/n;I)LI/C0$d;

    .line 371
    .line 372
    .line 373
    move-result-object v7

    .line 374
    move-object/from16 v11, v16

    .line 375
    .line 376
    sget-object v2, Lp1/H0;->a:Lz0/E1;

    .line 377
    .line 378
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    check-cast v2, Ljava/lang/Boolean;

    .line 383
    .line 384
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 385
    .line 386
    .line 387
    move-result v2

    .line 388
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 389
    .line 390
    invoke-virtual {v11, v2}, Lz0/q;->c(Z)Z

    .line 391
    .line 392
    .line 393
    move-result v13

    .line 394
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 395
    .line 396
    .line 397
    move-result v14

    .line 398
    or-int/2addr v13, v14

    .line 399
    and-int/lit8 v14, v18, 0x70

    .line 400
    .line 401
    const/16 v15, 0x20

    .line 402
    .line 403
    if-eq v14, v15, :cond_e

    .line 404
    .line 405
    move v14, v3

    .line 406
    goto :goto_e

    .line 407
    :cond_e
    move/from16 v14, v21

    .line 408
    .line 409
    :goto_e
    or-int v3, v13, v14

    .line 410
    .line 411
    invoke-virtual {v11, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    move-result v13

    .line 415
    or-int/2addr v3, v13

    .line 416
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v13

    .line 420
    if-nez v3, :cond_f

    .line 421
    .line 422
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 423
    .line 424
    if-ne v13, v3, :cond_10

    .line 425
    .line 426
    :cond_f
    move v3, v2

    .line 427
    goto :goto_f

    .line 428
    :cond_10
    move-object v2, v13

    .line 429
    move/from16 v13, v21

    .line 430
    .line 431
    const/16 v19, 0x0

    .line 432
    .line 433
    goto :goto_10

    .line 434
    :goto_f
    new-instance v2, Lw0/d2;

    .line 435
    .line 436
    move-object/from16 v5, p2

    .line 437
    .line 438
    move/from16 v13, v21

    .line 439
    .line 440
    const/16 v19, 0x0

    .line 441
    .line 442
    invoke-direct/range {v2 .. v7}, Lw0/d2;-><init>(ZLI/b0;Lz0/t0;LI/C0$d;LI/C0$d;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v11, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 446
    .line 447
    .line 448
    :goto_10
    check-cast v2, Loi/l;

    .line 449
    .line 450
    invoke-static {v12, v2}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 451
    .line 452
    .line 453
    move-result-object v2

    .line 454
    new-instance v3, Lw0/f2;

    .line 455
    .line 456
    invoke-direct {v3, v1, v0, v10}, Lw0/f2;-><init>(LO0/i;LK/p1;LH0/h;)V

    .line 457
    .line 458
    .line 459
    const v4, -0x5739c786

    .line 460
    .line 461
    .line 462
    invoke-static {v4, v13, v3, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 463
    .line 464
    .line 465
    move-result-object v20

    .line 466
    shr-int/lit8 v3, v18, 0x9

    .line 467
    .line 468
    and-int/lit8 v4, v3, 0x70

    .line 469
    .line 470
    const/high16 v5, 0xc00000

    .line 471
    .line 472
    or-int/2addr v4, v5

    .line 473
    and-int/lit16 v3, v3, 0x380

    .line 474
    .line 475
    or-int/2addr v3, v4

    .line 476
    shr-int/lit8 v4, v18, 0x6

    .line 477
    .line 478
    const v5, 0xe000

    .line 479
    .line 480
    .line 481
    and-int/2addr v5, v4

    .line 482
    or-int/2addr v3, v5

    .line 483
    const/high16 v5, 0x70000

    .line 484
    .line 485
    and-int/2addr v5, v4

    .line 486
    or-int/2addr v3, v5

    .line 487
    const/high16 v5, 0x380000

    .line 488
    .line 489
    and-int/2addr v4, v5

    .line 490
    or-int v22, v3, v4

    .line 491
    .line 492
    const/16 v23, 0x8

    .line 493
    .line 494
    const-wide/16 v15, 0x0

    .line 495
    .line 496
    move-wide/from16 v13, p5

    .line 497
    .line 498
    move/from16 v18, p8

    .line 499
    .line 500
    move-object v12, v8

    .line 501
    move/from16 v17, v9

    .line 502
    .line 503
    move-object/from16 v21, v11

    .line 504
    .line 505
    move-object v11, v2

    .line 506
    invoke-static/range {v11 .. v23}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 507
    .line 508
    .line 509
    move-object/from16 v11, v21

    .line 510
    .line 511
    goto :goto_11

    .line 512
    :cond_11
    move-object v11, v2

    .line 513
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 514
    .line 515
    .line 516
    :goto_11
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 517
    .line 518
    .line 519
    move-result-object v12

    .line 520
    if-eqz v12, :cond_12

    .line 521
    .line 522
    new-instance v0, Lw0/e2;

    .line 523
    .line 524
    move-object/from16 v2, p1

    .line 525
    .line 526
    move-object/from16 v3, p2

    .line 527
    .line 528
    move-object/from16 v4, p3

    .line 529
    .line 530
    move-object/from16 v5, p4

    .line 531
    .line 532
    move-wide/from16 v6, p5

    .line 533
    .line 534
    move/from16 v8, p7

    .line 535
    .line 536
    move/from16 v9, p8

    .line 537
    .line 538
    move/from16 v11, p11

    .line 539
    .line 540
    invoke-direct/range {v0 .. v11}, Lw0/e2;-><init>(LO0/i;LI/b0;Lz0/t0;LK/p1;LV0/f0;JFFLH0/h;I)V

    .line 541
    .line 542
    .line 543
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 544
    .line 545
    :cond_12
    return-void
.end method

.method public static final b(LH0/h;Loi/a;LO0/i$a;LH0/h;ZLw0/b2;LS/T0;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move/from16 v8, p4

    .line 6
    .line 7
    move-object/from16 v0, p5

    .line 8
    .line 9
    move-object/from16 v2, p6

    .line 10
    .line 11
    move/from16 v3, p8

    .line 12
    .line 13
    const v5, -0x4efcd6dc

    .line 14
    .line 15
    .line 16
    move-object/from16 v6, p7

    .line 17
    .line 18
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v12

    .line 22
    and-int/lit8 v5, v3, 0x6

    .line 23
    .line 24
    if-nez v5, :cond_1

    .line 25
    .line 26
    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    const/4 v5, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v5, 0x2

    .line 35
    :goto_0
    or-int/2addr v5, v3

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v5, v3

    .line 38
    :goto_1
    and-int/lit8 v6, v3, 0x30

    .line 39
    .line 40
    move-object/from16 v10, p1

    .line 41
    .line 42
    if-nez v6, :cond_3

    .line 43
    .line 44
    invoke-virtual {v12, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-eqz v6, :cond_2

    .line 49
    .line 50
    const/16 v6, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v6, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v5, v6

    .line 56
    :cond_3
    and-int/lit16 v6, v3, 0x180

    .line 57
    .line 58
    if-nez v6, :cond_5

    .line 59
    .line 60
    move-object/from16 v6, p2

    .line 61
    .line 62
    invoke-virtual {v12, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    if-eqz v7, :cond_4

    .line 67
    .line 68
    const/16 v7, 0x100

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/16 v7, 0x80

    .line 72
    .line 73
    :goto_3
    or-int/2addr v5, v7

    .line 74
    goto :goto_4

    .line 75
    :cond_5
    move-object/from16 v6, p2

    .line 76
    .line 77
    :goto_4
    and-int/lit16 v7, v3, 0xc00

    .line 78
    .line 79
    if-nez v7, :cond_7

    .line 80
    .line 81
    invoke-virtual {v12, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_6

    .line 86
    .line 87
    const/16 v7, 0x800

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_6
    const/16 v7, 0x400

    .line 91
    .line 92
    :goto_5
    or-int/2addr v5, v7

    .line 93
    :cond_7
    and-int/lit16 v7, v3, 0x6000

    .line 94
    .line 95
    if-nez v7, :cond_9

    .line 96
    .line 97
    const/4 v7, 0x0

    .line 98
    invoke-virtual {v12, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    if-eqz v7, :cond_8

    .line 103
    .line 104
    const/16 v7, 0x4000

    .line 105
    .line 106
    goto :goto_6

    .line 107
    :cond_8
    const/16 v7, 0x2000

    .line 108
    .line 109
    :goto_6
    or-int/2addr v5, v7

    .line 110
    :cond_9
    const/high16 v7, 0x30000

    .line 111
    .line 112
    and-int/2addr v7, v3

    .line 113
    if-nez v7, :cond_b

    .line 114
    .line 115
    invoke-virtual {v12, v8}, Lz0/q;->c(Z)Z

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    if-eqz v7, :cond_a

    .line 120
    .line 121
    const/high16 v7, 0x20000

    .line 122
    .line 123
    goto :goto_7

    .line 124
    :cond_a
    const/high16 v7, 0x10000

    .line 125
    .line 126
    :goto_7
    or-int/2addr v5, v7

    .line 127
    :cond_b
    const/high16 v7, 0x180000

    .line 128
    .line 129
    and-int/2addr v7, v3

    .line 130
    if-nez v7, :cond_d

    .line 131
    .line 132
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    if-eqz v7, :cond_c

    .line 137
    .line 138
    const/high16 v7, 0x100000

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_c
    const/high16 v7, 0x80000

    .line 142
    .line 143
    :goto_8
    or-int/2addr v5, v7

    .line 144
    :cond_d
    const/high16 v7, 0xc00000

    .line 145
    .line 146
    and-int/2addr v7, v3

    .line 147
    if-nez v7, :cond_f

    .line 148
    .line 149
    invoke-virtual {v12, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    if-eqz v7, :cond_e

    .line 154
    .line 155
    const/high16 v7, 0x800000

    .line 156
    .line 157
    goto :goto_9

    .line 158
    :cond_e
    const/high16 v7, 0x400000

    .line 159
    .line 160
    :goto_9
    or-int/2addr v5, v7

    .line 161
    :cond_f
    const/high16 v7, 0x6000000

    .line 162
    .line 163
    and-int/2addr v7, v3

    .line 164
    const/4 v6, 0x0

    .line 165
    if-nez v7, :cond_11

    .line 166
    .line 167
    invoke-virtual {v12, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v7

    .line 171
    if-eqz v7, :cond_10

    .line 172
    .line 173
    const/high16 v7, 0x4000000

    .line 174
    .line 175
    goto :goto_a

    .line 176
    :cond_10
    const/high16 v7, 0x2000000

    .line 177
    .line 178
    :goto_a
    or-int/2addr v5, v7

    .line 179
    :cond_11
    const v7, 0x2492493

    .line 180
    .line 181
    .line 182
    and-int/2addr v7, v5

    .line 183
    const v9, 0x2492492

    .line 184
    .line 185
    .line 186
    const/4 v13, 0x1

    .line 187
    if-eq v7, v9, :cond_12

    .line 188
    .line 189
    move v7, v13

    .line 190
    goto :goto_b

    .line 191
    :cond_12
    const/4 v7, 0x0

    .line 192
    :goto_b
    and-int/2addr v5, v13

    .line 193
    invoke-virtual {v12, v5, v7}, Lz0/q;->s(IZ)Z

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    if-eqz v5, :cond_16

    .line 198
    .line 199
    const/4 v5, 0x0

    .line 200
    const-wide/16 v14, 0x0

    .line 201
    .line 202
    const/4 v7, 0x6

    .line 203
    invoke-static {v5, v7, v14, v15, v13}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 204
    .line 205
    .line 206
    move-result-object v7

    .line 207
    const/16 v11, 0x18

    .line 208
    .line 209
    const/4 v9, 0x0

    .line 210
    move-object/from16 v5, p2

    .line 211
    .line 212
    invoke-static/range {v5 .. v11}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 213
    .line 214
    .line 215
    move-result-object v6

    .line 216
    const/high16 v5, 0x3f800000    # 1.0f

    .line 217
    .line 218
    invoke-static {v6, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    sget v6, Lw0/j2;->b:F

    .line 223
    .line 224
    sget v7, Lw0/j2;->f:F

    .line 225
    .line 226
    sget v9, Lw0/j2;->e:F

    .line 227
    .line 228
    const/16 v10, 0x8

    .line 229
    .line 230
    invoke-static {v5, v9, v6, v7, v10}, LS/f1;->r(LO0/i;FFFI)LO0/i;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    invoke-static {v5, v2}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    sget-object v6, LO0/c$a;->k:LO0/e$b;

    .line 239
    .line 240
    sget-object v7, LS/e;->a:LS/e$k;

    .line 241
    .line 242
    const/16 v9, 0x30

    .line 243
    .line 244
    invoke-static {v7, v6, v12, v9}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    invoke-interface {v12}, Lz0/n;->K()I

    .line 249
    .line 250
    .line 251
    move-result v7

    .line 252
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 253
    .line 254
    .line 255
    move-result-object v10

    .line 256
    invoke-static {v5, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 261
    .line 262
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 266
    .line 267
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 268
    .line 269
    .line 270
    iget-boolean v14, v12, Lz0/q;->S:Z

    .line 271
    .line 272
    if-eqz v14, :cond_13

    .line 273
    .line 274
    invoke-virtual {v12, v11}, Lz0/q;->H(Loi/a;)V

    .line 275
    .line 276
    .line 277
    goto :goto_c

    .line 278
    :cond_13
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 279
    .line 280
    .line 281
    :goto_c
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 282
    .line 283
    invoke-static {v6, v11, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 284
    .line 285
    .line 286
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 287
    .line 288
    invoke-static {v10, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 289
    .line 290
    .line 291
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 292
    .line 293
    iget-boolean v10, v12, Lz0/q;->S:Z

    .line 294
    .line 295
    if-nez v10, :cond_14

    .line 296
    .line 297
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v10

    .line 301
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 302
    .line 303
    .line 304
    move-result-object v11

    .line 305
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v10

    .line 309
    if-nez v10, :cond_15

    .line 310
    .line 311
    :cond_14
    invoke-static {v7, v12, v7, v6}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 312
    .line 313
    .line 314
    :cond_15
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 315
    .line 316
    invoke-static {v5, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 317
    .line 318
    .line 319
    sget-object v5, Lw0/o6;->a:Lz0/E1;

    .line 320
    .line 321
    invoke-virtual {v12, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    check-cast v5, Lw0/n6;

    .line 326
    .line 327
    iget-object v5, v5, Lw0/n6;->m:Lz1/X;

    .line 328
    .line 329
    new-instance v6, Lw0/i2;

    .line 330
    .line 331
    invoke-direct {v6, v4, v0, v8, v1}, Lw0/i2;-><init>(LH0/h;Lw0/b2;ZLH0/h;)V

    .line 332
    .line 333
    .line 334
    const v7, 0x339e1c39

    .line 335
    .line 336
    .line 337
    invoke-static {v7, v13, v6, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 338
    .line 339
    .line 340
    move-result-object v6

    .line 341
    invoke-static {v5, v6, v12, v9}, Lw0/S5;->a(Lz1/X;LH0/h;Lz0/n;I)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 345
    .line 346
    .line 347
    goto :goto_d

    .line 348
    :cond_16
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 349
    .line 350
    .line 351
    :goto_d
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 352
    .line 353
    .line 354
    move-result-object v9

    .line 355
    if-eqz v9, :cond_17

    .line 356
    .line 357
    new-instance v0, Lw0/c2;

    .line 358
    .line 359
    move-object/from16 v6, p5

    .line 360
    .line 361
    move-object v7, v2

    .line 362
    move v5, v8

    .line 363
    move-object/from16 v2, p1

    .line 364
    .line 365
    move v8, v3

    .line 366
    move-object/from16 v3, p2

    .line 367
    .line 368
    invoke-direct/range {v0 .. v8}, Lw0/c2;-><init>(LH0/h;Loi/a;LO0/i$a;LH0/h;ZLw0/b2;LS/T0;I)V

    .line 369
    .line 370
    .line 371
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 372
    .line 373
    :cond_17
    return-void
.end method
