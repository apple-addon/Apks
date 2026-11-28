.class public final Lla/n1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:F

.field public static final g:F

.field public static final h:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x208

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lla/n1;->a:F

    .line 5
    .line 6
    const/16 v0, 0x23c

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Lla/n1;->b:F

    .line 10
    .line 11
    const/16 v0, 0x30

    .line 12
    .line 13
    int-to-float v0, v0

    .line 14
    sput v0, Lla/n1;->c:F

    .line 15
    .line 16
    const/16 v0, 0x14

    .line 17
    .line 18
    int-to-float v0, v0

    .line 19
    sput v0, Lla/n1;->d:F

    .line 20
    .line 21
    const/16 v0, 0xa

    .line 22
    .line 23
    int-to-float v0, v0

    .line 24
    sput v0, Lla/n1;->e:F

    .line 25
    .line 26
    sget v0, Lla/D0;->a:F

    .line 27
    .line 28
    sget v0, Lla/D0;->i:F

    .line 29
    .line 30
    sget v1, Lla/D0;->h:F

    .line 31
    .line 32
    sub-float/2addr v0, v1

    .line 33
    sput v0, Lla/n1;->f:F

    .line 34
    .line 35
    const/16 v0, 0x4e

    .line 36
    .line 37
    int-to-float v0, v0

    .line 38
    sput v0, Lla/n1;->g:F

    .line 39
    .line 40
    const/16 v0, 0x10

    .line 41
    .line 42
    int-to-float v0, v0

    .line 43
    sput v0, Lla/n1;->h:F

    .line 44
    .line 45
    return-void
.end method

.method public static final a(Lla/v0;JLz0/D1;LI/c;FZLH0/h;Lz0/n;I)V
    .locals 24

    .line 1
    move-wide/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v10, p3

    .line 4
    .line 5
    move-object/from16 v11, p4

    .line 6
    .line 7
    move/from16 v12, p5

    .line 8
    .line 9
    move/from16 v13, p6

    .line 10
    .line 11
    move/from16 v14, p9

    .line 12
    .line 13
    const v0, 0x46100d1a

    .line 14
    .line 15
    .line 16
    move-object/from16 v3, p8

    .line 17
    .line 18
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v7

    .line 22
    and-int/lit8 v0, v14, 0x6

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    move-object/from16 v0, p0

    .line 27
    .line 28
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v14

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move-object/from16 v0, p0

    .line 40
    .line 41
    move v3, v14

    .line 42
    :goto_1
    and-int/lit8 v4, v14, 0x30

    .line 43
    .line 44
    if-nez v4, :cond_3

    .line 45
    .line 46
    invoke-virtual {v7, v1, v2}, Lz0/q;->f(J)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_2

    .line 51
    .line 52
    const/16 v4, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v4, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v3, v4

    .line 58
    :cond_3
    and-int/lit16 v4, v14, 0x180

    .line 59
    .line 60
    const/16 v5, 0x100

    .line 61
    .line 62
    if-nez v4, :cond_5

    .line 63
    .line 64
    invoke-virtual {v7, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_4

    .line 69
    .line 70
    move v4, v5

    .line 71
    goto :goto_3

    .line 72
    :cond_4
    const/16 v4, 0x80

    .line 73
    .line 74
    :goto_3
    or-int/2addr v3, v4

    .line 75
    :cond_5
    and-int/lit16 v4, v14, 0xc00

    .line 76
    .line 77
    if-nez v4, :cond_8

    .line 78
    .line 79
    and-int/lit16 v4, v14, 0x1000

    .line 80
    .line 81
    if-nez v4, :cond_6

    .line 82
    .line 83
    invoke-virtual {v7, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    invoke-virtual {v7, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    :goto_4
    if-eqz v4, :cond_7

    .line 93
    .line 94
    const/16 v4, 0x800

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_7
    const/16 v4, 0x400

    .line 98
    .line 99
    :goto_5
    or-int/2addr v3, v4

    .line 100
    :cond_8
    and-int/lit16 v4, v14, 0x6000

    .line 101
    .line 102
    if-nez v4, :cond_a

    .line 103
    .line 104
    invoke-virtual {v7, v12}, Lz0/q;->d(F)Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-eqz v4, :cond_9

    .line 109
    .line 110
    const/16 v4, 0x4000

    .line 111
    .line 112
    goto :goto_6

    .line 113
    :cond_9
    const/16 v4, 0x2000

    .line 114
    .line 115
    :goto_6
    or-int/2addr v3, v4

    .line 116
    :cond_a
    const/high16 v4, 0x30000

    .line 117
    .line 118
    and-int/2addr v4, v14

    .line 119
    if-nez v4, :cond_c

    .line 120
    .line 121
    invoke-virtual {v7, v13}, Lz0/q;->c(Z)Z

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-eqz v4, :cond_b

    .line 126
    .line 127
    const/high16 v4, 0x20000

    .line 128
    .line 129
    goto :goto_7

    .line 130
    :cond_b
    const/high16 v4, 0x10000

    .line 131
    .line 132
    :goto_7
    or-int/2addr v3, v4

    .line 133
    :cond_c
    const/high16 v4, 0x180000

    .line 134
    .line 135
    and-int/2addr v4, v14

    .line 136
    move-object/from16 v8, p7

    .line 137
    .line 138
    if-nez v4, :cond_e

    .line 139
    .line 140
    invoke-virtual {v7, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    if-eqz v4, :cond_d

    .line 145
    .line 146
    const/high16 v4, 0x100000

    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_d
    const/high16 v4, 0x80000

    .line 150
    .line 151
    :goto_8
    or-int/2addr v3, v4

    .line 152
    :cond_e
    const v4, 0x92493

    .line 153
    .line 154
    .line 155
    and-int/2addr v4, v3

    .line 156
    const v9, 0x92492

    .line 157
    .line 158
    .line 159
    if-ne v4, v9, :cond_10

    .line 160
    .line 161
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    if-nez v4, :cond_f

    .line 166
    .line 167
    goto :goto_9

    .line 168
    :cond_f
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 169
    .line 170
    .line 171
    goto/16 :goto_13

    .line 172
    .line 173
    :cond_10
    :goto_9
    sget-object v4, Lp1/o0;->h:Lz0/E1;

    .line 174
    .line 175
    invoke-virtual {v7, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    check-cast v4, LO1/c;

    .line 180
    .line 181
    invoke-interface {v4}, LO1/c;->getDensity()F

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    invoke-static {v7}, LRb/I;->e(Lz0/n;)Z

    .line 186
    .line 187
    .line 188
    move-result v9

    .line 189
    const/high16 v15, 0x3f800000    # 1.0f

    .line 190
    .line 191
    if-eqz v13, :cond_11

    .line 192
    .line 193
    move/from16 v16, v15

    .line 194
    .line 195
    goto :goto_a

    .line 196
    :cond_11
    invoke-virtual {v11}, LI/c;->d()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v16

    .line 200
    check-cast v16, Ljava/lang/Number;

    .line 201
    .line 202
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->floatValue()F

    .line 203
    .line 204
    .line 205
    move-result v16

    .line 206
    div-float v16, v16, v4

    .line 207
    .line 208
    const/16 v17, 0x0

    .line 209
    .line 210
    cmpg-float v18, v16, v17

    .line 211
    .line 212
    if-gez v18, :cond_12

    .line 213
    .line 214
    move/from16 v16, v17

    .line 215
    .line 216
    :cond_12
    const v17, 0x3b03126f    # 0.002f

    .line 217
    .line 218
    .line 219
    mul-float v16, v16, v17

    .line 220
    .line 221
    add-float v16, v16, v15

    .line 222
    .line 223
    :goto_a
    const v6, 0x798737b2

    .line 224
    .line 225
    .line 226
    invoke-virtual {v7, v6}, Lz0/q;->P(I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v7, v4}, Lz0/q;->d(F)Z

    .line 230
    .line 231
    .line 232
    move-result v6

    .line 233
    and-int/lit16 v15, v3, 0x380

    .line 234
    .line 235
    if-ne v15, v5, :cond_13

    .line 236
    .line 237
    const/16 v19, 0x1

    .line 238
    .line 239
    goto :goto_b

    .line 240
    :cond_13
    const/16 v19, 0x0

    .line 241
    .line 242
    :goto_b
    or-int v6, v6, v19

    .line 243
    .line 244
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v5

    .line 248
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 249
    .line 250
    if-nez v6, :cond_14

    .line 251
    .line 252
    if-ne v5, v12, :cond_15

    .line 253
    .line 254
    :cond_14
    new-instance v5, LSb/j5;

    .line 255
    .line 256
    const/4 v6, 0x1

    .line 257
    invoke-direct {v5, v10, v4, v6}, LSb/j5;-><init>(Ljava/lang/Object;FI)V

    .line 258
    .line 259
    .line 260
    invoke-static {v5}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    invoke-virtual {v7, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    :cond_15
    check-cast v5, Lz0/D1;

    .line 268
    .line 269
    const/4 v6, 0x0

    .line 270
    invoke-virtual {v7, v6}, Lz0/q;->Y(Z)V

    .line 271
    .line 272
    .line 273
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 274
    .line 275
    const/high16 v0, 0x3f800000    # 1.0f

    .line 276
    .line 277
    invoke-static {v6, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 282
    .line 283
    move-object/from16 v20, v5

    .line 284
    .line 285
    const/4 v2, 0x0

    .line 286
    invoke-static {v0, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    iget-wide v13, v7, Lz0/q;->T:J

    .line 291
    .line 292
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 293
    .line 294
    .line 295
    move-result v2

    .line 296
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 297
    .line 298
    .line 299
    move-result-object v13

    .line 300
    invoke-static {v1, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 305
    .line 306
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 307
    .line 308
    .line 309
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 310
    .line 311
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 312
    .line 313
    .line 314
    move/from16 v21, v2

    .line 315
    .line 316
    iget-boolean v2, v7, Lz0/q;->S:Z

    .line 317
    .line 318
    if-eqz v2, :cond_16

    .line 319
    .line 320
    invoke-virtual {v7, v14}, Lz0/q;->H(Loi/a;)V

    .line 321
    .line 322
    .line 323
    goto :goto_c

    .line 324
    :cond_16
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 325
    .line 326
    .line 327
    :goto_c
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 328
    .line 329
    invoke-static {v5, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 330
    .line 331
    .line 332
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 333
    .line 334
    invoke-static {v13, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 335
    .line 336
    .line 337
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 338
    .line 339
    .line 340
    move-result-object v13

    .line 341
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 342
    .line 343
    invoke-static {v7, v13, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 344
    .line 345
    .line 346
    sget-object v13, Lo1/g$a;->h:Lo1/g$a$a;

    .line 347
    .line 348
    invoke-static {v7, v13}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 349
    .line 350
    .line 351
    move-object/from16 v21, v8

    .line 352
    .line 353
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 354
    .line 355
    invoke-static {v1, v8, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 356
    .line 357
    .line 358
    move-object/from16 v22, v8

    .line 359
    .line 360
    const/high16 v1, 0x3f800000    # 1.0f

    .line 361
    .line 362
    invoke-static {v6, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 363
    .line 364
    .line 365
    move-result-object v8

    .line 366
    const v1, -0x312dc797

    .line 367
    .line 368
    .line 369
    invoke-virtual {v7, v1}, Lz0/q;->P(I)V

    .line 370
    .line 371
    .line 372
    and-int/lit16 v1, v3, 0x1c00

    .line 373
    .line 374
    move-object/from16 v23, v6

    .line 375
    .line 376
    const/16 v6, 0x800

    .line 377
    .line 378
    if-eq v1, v6, :cond_18

    .line 379
    .line 380
    and-int/lit16 v1, v3, 0x1000

    .line 381
    .line 382
    if-eqz v1, :cond_17

    .line 383
    .line 384
    invoke-virtual {v7, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-result v1

    .line 388
    if-eqz v1, :cond_17

    .line 389
    .line 390
    goto :goto_e

    .line 391
    :cond_17
    const/4 v1, 0x0

    .line 392
    :goto_d
    const/16 v6, 0x100

    .line 393
    .line 394
    goto :goto_f

    .line 395
    :cond_18
    :goto_e
    const/4 v1, 0x1

    .line 396
    goto :goto_d

    .line 397
    :goto_f
    if-ne v15, v6, :cond_19

    .line 398
    .line 399
    const/4 v6, 0x1

    .line 400
    goto :goto_10

    .line 401
    :cond_19
    const/4 v6, 0x0

    .line 402
    :goto_10
    or-int/2addr v1, v6

    .line 403
    invoke-virtual {v7, v4}, Lz0/q;->d(F)Z

    .line 404
    .line 405
    .line 406
    move-result v6

    .line 407
    or-int/2addr v1, v6

    .line 408
    invoke-virtual {v7, v9}, Lz0/q;->c(Z)Z

    .line 409
    .line 410
    .line 411
    move-result v6

    .line 412
    or-int/2addr v1, v6

    .line 413
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v6

    .line 417
    if-nez v1, :cond_1a

    .line 418
    .line 419
    if-ne v6, v12, :cond_1b

    .line 420
    .line 421
    :cond_1a
    new-instance v6, Lla/V0;

    .line 422
    .line 423
    invoke-direct {v6, v11, v10, v4, v9}, Lla/V0;-><init>(LI/c;Lz0/D1;FZ)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v7, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    :cond_1b
    check-cast v6, Loi/l;

    .line 430
    .line 431
    const/4 v1, 0x0

    .line 432
    invoke-virtual {v7, v1}, Lz0/q;->Y(Z)V

    .line 433
    .line 434
    .line 435
    invoke-static {v8, v6}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 436
    .line 437
    .line 438
    move-result-object v4

    .line 439
    invoke-static {v0, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    iget-wide v8, v7, Lz0/q;->T:J

    .line 444
    .line 445
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 446
    .line 447
    .line 448
    move-result v1

    .line 449
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 450
    .line 451
    .line 452
    move-result-object v6

    .line 453
    invoke-static {v4, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 454
    .line 455
    .line 456
    move-result-object v4

    .line 457
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 458
    .line 459
    .line 460
    iget-boolean v8, v7, Lz0/q;->S:Z

    .line 461
    .line 462
    if-eqz v8, :cond_1c

    .line 463
    .line 464
    invoke-virtual {v7, v14}, Lz0/q;->H(Loi/a;)V

    .line 465
    .line 466
    .line 467
    goto :goto_11

    .line 468
    :cond_1c
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 469
    .line 470
    .line 471
    :goto_11
    invoke-static {v0, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 472
    .line 473
    .line 474
    invoke-static {v6, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 475
    .line 476
    .line 477
    move-object/from16 v0, v21

    .line 478
    .line 479
    invoke-static {v1, v7, v0, v7, v13}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 480
    .line 481
    .line 482
    move-object/from16 v0, v22

    .line 483
    .line 484
    invoke-static {v4, v0, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 485
    .line 486
    .line 487
    move v2, v3

    .line 488
    move-object/from16 v1, v23

    .line 489
    .line 490
    const/high16 v0, 0x3f800000    # 1.0f

    .line 491
    .line 492
    invoke-static {v1, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 493
    .line 494
    .line 495
    move-result-object v3

    .line 496
    and-int/lit8 v0, v2, 0xe

    .line 497
    .line 498
    or-int/lit16 v0, v0, 0xd80

    .line 499
    .line 500
    and-int/lit8 v13, v2, 0x70

    .line 501
    .line 502
    or-int/2addr v0, v13

    .line 503
    shr-int/lit8 v2, v2, 0x3

    .line 504
    .line 505
    const/high16 v4, 0x70000

    .line 506
    .line 507
    and-int/2addr v2, v4

    .line 508
    or-int v8, v0, v2

    .line 509
    .line 510
    const/4 v9, 0x0

    .line 511
    const/4 v4, 0x1

    .line 512
    move-object/from16 v0, p0

    .line 513
    .line 514
    move-object/from16 v6, p7

    .line 515
    .line 516
    move-object v15, v1

    .line 517
    move/from16 v5, v16

    .line 518
    .line 519
    move-object/from16 v14, v20

    .line 520
    .line 521
    move-wide/from16 v1, p1

    .line 522
    .line 523
    invoke-static/range {v0 .. v9}, Lla/p0;->a(Lla/v0;JLO0/i;ZFLoi/r;Lz0/n;II)V

    .line 524
    .line 525
    .line 526
    const/4 v0, 0x1

    .line 527
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 528
    .line 529
    .line 530
    const/high16 v0, 0x40400000    # 3.0f

    .line 531
    .line 532
    mul-float v0, v0, p5

    .line 533
    .line 534
    const/high16 v3, 0x3f800000    # 1.0f

    .line 535
    .line 536
    invoke-static {v15, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 537
    .line 538
    .line 539
    move-result-object v3

    .line 540
    invoke-static {v3, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    const v3, -0x312ba942

    .line 545
    .line 546
    .line 547
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 548
    .line 549
    .line 550
    invoke-virtual {v7, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 551
    .line 552
    .line 553
    move-result v3

    .line 554
    const/16 v4, 0x20

    .line 555
    .line 556
    if-ne v13, v4, :cond_1d

    .line 557
    .line 558
    const/4 v6, 0x1

    .line 559
    goto :goto_12

    .line 560
    :cond_1d
    const/4 v6, 0x0

    .line 561
    :goto_12
    or-int/2addr v3, v6

    .line 562
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v4

    .line 566
    if-nez v3, :cond_1e

    .line 567
    .line 568
    if-ne v4, v12, :cond_1f

    .line 569
    .line 570
    :cond_1e
    new-instance v4, Lla/W0;

    .line 571
    .line 572
    invoke-direct {v4, v1, v2, v14}, Lla/W0;-><init>(JLz0/D1;)V

    .line 573
    .line 574
    .line 575
    invoke-virtual {v7, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 576
    .line 577
    .line 578
    :cond_1f
    check-cast v4, Loi/l;

    .line 579
    .line 580
    const/4 v6, 0x0

    .line 581
    invoke-virtual {v7, v6}, Lz0/q;->Y(Z)V

    .line 582
    .line 583
    .line 584
    invoke-static {v0, v4}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    invoke-static {v0, v7, v6}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 589
    .line 590
    .line 591
    const/4 v0, 0x1

    .line 592
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 593
    .line 594
    .line 595
    :goto_13
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 596
    .line 597
    .line 598
    move-result-object v12

    .line 599
    if-eqz v12, :cond_20

    .line 600
    .line 601
    new-instance v0, Lla/X0;

    .line 602
    .line 603
    move/from16 v6, p5

    .line 604
    .line 605
    move/from16 v7, p6

    .line 606
    .line 607
    move-object/from16 v8, p7

    .line 608
    .line 609
    move/from16 v9, p9

    .line 610
    .line 611
    move-wide v2, v1

    .line 612
    move-object v4, v10

    .line 613
    move-object v5, v11

    .line 614
    move-object/from16 v1, p0

    .line 615
    .line 616
    invoke-direct/range {v0 .. v9}, Lla/X0;-><init>(Lla/v0;JLz0/D1;LI/c;FZLH0/h;I)V

    .line 617
    .line 618
    .line 619
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 620
    .line 621
    :cond_20
    return-void
.end method

.method public static final b(Lla/U0;Lz1/c;JFLz0/n;I)V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p4

    .line 6
    .line 7
    const v3, -0x13a6a4cf

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p5

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v11

    .line 16
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const/4 v3, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v3, 0x2

    .line 25
    :goto_0
    or-int v3, p6, v3

    .line 26
    .line 27
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    const/16 v4, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v4, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v3, v4

    .line 39
    move-wide/from16 v7, p2

    .line 40
    .line 41
    invoke-virtual {v11, v7, v8}, Lz0/q;->f(J)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_2

    .line 46
    .line 47
    const/16 v4, 0x100

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v4, 0x80

    .line 51
    .line 52
    :goto_2
    or-int/2addr v3, v4

    .line 53
    invoke-virtual {v11, v0}, Lz0/q;->d(F)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_3

    .line 58
    .line 59
    const/16 v4, 0x800

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    const/16 v4, 0x400

    .line 63
    .line 64
    :goto_3
    or-int/2addr v3, v4

    .line 65
    and-int/lit16 v4, v3, 0x493

    .line 66
    .line 67
    const/16 v9, 0x492

    .line 68
    .line 69
    if-ne v4, v9, :cond_5

    .line 70
    .line 71
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    if-nez v4, :cond_4

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_4
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_1a

    .line 82
    .line 83
    :cond_5
    :goto_4
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 84
    .line 85
    sget v9, Lac/c;->a:F

    .line 86
    .line 87
    invoke-static {v4, v9, v0, v9, v9}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 88
    .line 89
    .line 90
    move-result-object v9

    .line 91
    sget-object v10, LS/e;->c:LS/e$l;

    .line 92
    .line 93
    sget-object v12, LO0/c$a;->m:LO0/e$a;

    .line 94
    .line 95
    const/4 v13, 0x0

    .line 96
    invoke-static {v10, v12, v11, v13}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    iget-wide v14, v11, Lz0/q;->T:J

    .line 101
    .line 102
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 103
    .line 104
    .line 105
    move-result v14

    .line 106
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 107
    .line 108
    .line 109
    move-result-object v15

    .line 110
    invoke-static {v9, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 111
    .line 112
    .line 113
    move-result-object v9

    .line 114
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 115
    .line 116
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 120
    .line 121
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 122
    .line 123
    .line 124
    iget-boolean v6, v11, Lz0/q;->S:Z

    .line 125
    .line 126
    if-eqz v6, :cond_6

    .line 127
    .line 128
    invoke-virtual {v11, v5}, Lz0/q;->H(Loi/a;)V

    .line 129
    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_6
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 133
    .line 134
    .line 135
    :goto_5
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 136
    .line 137
    invoke-static {v10, v6, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 138
    .line 139
    .line 140
    sget-object v10, Lo1/g$a;->e:Lo1/g$a$e;

    .line 141
    .line 142
    invoke-static {v15, v10, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 143
    .line 144
    .line 145
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v14

    .line 149
    sget-object v15, Lo1/g$a;->g:Lo1/g$a$b;

    .line 150
    .line 151
    invoke-static {v11, v14, v15}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 152
    .line 153
    .line 154
    sget-object v14, Lo1/g$a;->h:Lo1/g$a$a;

    .line 155
    .line 156
    invoke-static {v11, v14}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 157
    .line 158
    .line 159
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 160
    .line 161
    invoke-static {v9, v13, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 162
    .line 163
    .line 164
    const v9, -0x28ae2c45

    .line 165
    .line 166
    .line 167
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 168
    .line 169
    .line 170
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    const/16 v18, 0x0

    .line 175
    .line 176
    iget-object v0, v1, Lla/U0;->f:Ljava/lang/String;

    .line 177
    .line 178
    if-eqz v0, :cond_7

    .line 179
    .line 180
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 181
    .line 182
    .line 183
    move-result v19

    .line 184
    if-nez v19, :cond_7

    .line 185
    .line 186
    goto :goto_6

    .line 187
    :cond_7
    move-object/from16 v0, v18

    .line 188
    .line 189
    :goto_6
    const v2, -0x28ae25a3

    .line 190
    .line 191
    .line 192
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 193
    .line 194
    .line 195
    if-nez v0, :cond_8

    .line 196
    .line 197
    :goto_7
    const/4 v0, 0x0

    .line 198
    goto :goto_8

    .line 199
    :cond_8
    const v2, 0x7f140581

    .line 200
    .line 201
    .line 202
    invoke-static {v11, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    new-instance v7, Lkotlin/Pair;

    .line 207
    .line 208
    invoke-direct {v7, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v9, v7}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    goto :goto_7

    .line 215
    :goto_8
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 216
    .line 217
    .line 218
    iget-object v0, v1, Lla/U0;->d:Ljava/lang/String;

    .line 219
    .line 220
    if-eqz v0, :cond_9

    .line 221
    .line 222
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    if-nez v2, :cond_9

    .line 227
    .line 228
    goto :goto_9

    .line 229
    :cond_9
    move-object/from16 v0, v18

    .line 230
    .line 231
    :goto_9
    const v2, -0x28ae1284

    .line 232
    .line 233
    .line 234
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 235
    .line 236
    .line 237
    if-nez v0, :cond_a

    .line 238
    .line 239
    :goto_a
    const/4 v0, 0x0

    .line 240
    goto :goto_c

    .line 241
    :cond_a
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 242
    .line 243
    iget-object v7, v1, Lla/U0;->e:Ljava/lang/Boolean;

    .line 244
    .line 245
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    if-eqz v2, :cond_b

    .line 250
    .line 251
    const v2, 0x7f140578

    .line 252
    .line 253
    .line 254
    goto :goto_b

    .line 255
    :cond_b
    const v2, 0x7f14026d

    .line 256
    .line 257
    .line 258
    :goto_b
    invoke-static {v11, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    new-instance v7, Lkotlin/Pair;

    .line 263
    .line 264
    invoke-direct {v7, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v9, v7}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 271
    .line 272
    goto :goto_a

    .line 273
    :goto_c
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 274
    .line 275
    .line 276
    invoke-static {v9}, LBd/c;->d(Lci/b;)Lci/b;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 281
    .line 282
    .line 283
    const v0, -0x28adef6a

    .line 284
    .line 285
    .line 286
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v2}, Lci/b;->isEmpty()Z

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    const/high16 v7, 0x3f800000    # 1.0f

    .line 294
    .line 295
    if-nez v0, :cond_13

    .line 296
    .line 297
    invoke-static {v4, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    sget v9, Lla/n1;->d:F

    .line 302
    .line 303
    invoke-static {v9}, LS/e;->g(F)LS/e$j;

    .line 304
    .line 305
    .line 306
    move-result-object v9

    .line 307
    sget-object v8, LO0/c$a;->j:LO0/e$b;

    .line 308
    .line 309
    const/4 v7, 0x6

    .line 310
    invoke-static {v9, v8, v11, v7}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 311
    .line 312
    .line 313
    move-result-object v7

    .line 314
    iget-wide v8, v11, Lz0/q;->T:J

    .line 315
    .line 316
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 317
    .line 318
    .line 319
    move-result v8

    .line 320
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 321
    .line 322
    .line 323
    move-result-object v9

    .line 324
    invoke-static {v0, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 329
    .line 330
    .line 331
    move/from16 v29, v3

    .line 332
    .line 333
    iget-boolean v3, v11, Lz0/q;->S:Z

    .line 334
    .line 335
    if-eqz v3, :cond_c

    .line 336
    .line 337
    invoke-virtual {v11, v5}, Lz0/q;->H(Loi/a;)V

    .line 338
    .line 339
    .line 340
    goto :goto_d

    .line 341
    :cond_c
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 342
    .line 343
    .line 344
    :goto_d
    invoke-static {v7, v6, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 345
    .line 346
    .line 347
    invoke-static {v9, v10, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 348
    .line 349
    .line 350
    invoke-static {v8, v11, v15, v11, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 351
    .line 352
    .line 353
    invoke-static {v0, v13, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 354
    .line 355
    .line 356
    const v0, -0x51d372d3

    .line 357
    .line 358
    .line 359
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 360
    .line 361
    .line 362
    const/4 v0, 0x0

    .line 363
    invoke-virtual {v2, v0}, Lci/b;->listIterator(I)Ljava/util/ListIterator;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    :goto_e
    move-object v0, v3

    .line 368
    check-cast v0, Lci/b$b;

    .line 369
    .line 370
    invoke-virtual {v0}, Lci/b$b;->hasNext()Z

    .line 371
    .line 372
    .line 373
    move-result v5

    .line 374
    const v6, 0x7f7fffff    # Float.MAX_VALUE

    .line 375
    .line 376
    .line 377
    const-string v7, "invalid weight; must be greater than zero"

    .line 378
    .line 379
    const-wide/16 v8, 0x0

    .line 380
    .line 381
    if-eqz v5, :cond_f

    .line 382
    .line 383
    invoke-virtual {v0}, Lci/b$b;->next()Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    check-cast v0, Lkotlin/Pair;

    .line 388
    .line 389
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v5

    .line 393
    check-cast v5, Ljava/lang/String;

    .line 394
    .line 395
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    check-cast v0, Ljava/lang/String;

    .line 400
    .line 401
    const/high16 v10, 0x3f800000    # 1.0f

    .line 402
    .line 403
    float-to-double v13, v10

    .line 404
    cmpl-double v8, v13, v8

    .line 405
    .line 406
    if-lez v8, :cond_d

    .line 407
    .line 408
    goto :goto_f

    .line 409
    :cond_d
    invoke-static {v7}, LT/a;->a(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    :goto_f
    new-instance v7, LS/x0;

    .line 413
    .line 414
    cmpl-float v8, v10, v6

    .line 415
    .line 416
    if-lez v8, :cond_e

    .line 417
    .line 418
    :goto_10
    const/4 v10, 0x1

    .line 419
    goto :goto_11

    .line 420
    :cond_e
    const/high16 v6, 0x3f800000    # 1.0f

    .line 421
    .line 422
    goto :goto_10

    .line 423
    :goto_11
    invoke-direct {v7, v6, v10}, LS/x0;-><init>(FZ)V

    .line 424
    .line 425
    .line 426
    const/4 v13, 0x0

    .line 427
    invoke-static {v13, v7, v5, v0, v11}, Lla/n1;->g(ILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V

    .line 428
    .line 429
    .line 430
    goto :goto_e

    .line 431
    :cond_f
    const/4 v10, 0x1

    .line 432
    const/4 v13, 0x0

    .line 433
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 434
    .line 435
    .line 436
    const v0, -0x51d34bd5

    .line 437
    .line 438
    .line 439
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v2}, Lbi/g;->d()I

    .line 443
    .line 444
    .line 445
    move-result v0

    .line 446
    if-ne v0, v10, :cond_12

    .line 447
    .line 448
    const/high16 v10, 0x3f800000    # 1.0f

    .line 449
    .line 450
    float-to-double v2, v10

    .line 451
    cmpl-double v0, v2, v8

    .line 452
    .line 453
    if-lez v0, :cond_10

    .line 454
    .line 455
    goto :goto_12

    .line 456
    :cond_10
    invoke-static {v7}, LT/a;->a(Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    :goto_12
    new-instance v0, LS/x0;

    .line 460
    .line 461
    cmpl-float v2, v10, v6

    .line 462
    .line 463
    if-lez v2, :cond_11

    .line 464
    .line 465
    :goto_13
    const/4 v10, 0x1

    .line 466
    goto :goto_14

    .line 467
    :cond_11
    const/high16 v6, 0x3f800000    # 1.0f

    .line 468
    .line 469
    goto :goto_13

    .line 470
    :goto_14
    invoke-direct {v0, v6, v10}, LS/x0;-><init>(FZ)V

    .line 471
    .line 472
    .line 473
    invoke-static {v0, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 474
    .line 475
    .line 476
    :cond_12
    const/4 v0, 0x0

    .line 477
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 481
    .line 482
    .line 483
    const/16 v2, 0xe

    .line 484
    .line 485
    int-to-float v2, v2

    .line 486
    invoke-static {v4, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 487
    .line 488
    .line 489
    move-result-object v2

    .line 490
    invoke-static {v2, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 491
    .line 492
    .line 493
    goto :goto_15

    .line 494
    :cond_13
    move/from16 v29, v3

    .line 495
    .line 496
    const/4 v0, 0x0

    .line 497
    :goto_15
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 498
    .line 499
    .line 500
    const v0, -0x28ad8faa

    .line 501
    .line 502
    .line 503
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 504
    .line 505
    .line 506
    iget-object v0, v1, Lla/U0;->g:Ljava/util/List;

    .line 507
    .line 508
    move-object v2, v0

    .line 509
    check-cast v2, Ljava/util/Collection;

    .line 510
    .line 511
    if-eqz v2, :cond_14

    .line 512
    .line 513
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 514
    .line 515
    .line 516
    move-result v2

    .line 517
    if-eqz v2, :cond_15

    .line 518
    .line 519
    :cond_14
    move-object v3, v4

    .line 520
    const/4 v0, 0x0

    .line 521
    const/4 v2, 0x1

    .line 522
    goto/16 :goto_18

    .line 523
    .line 524
    :cond_15
    const/high16 v10, 0x3f800000    # 1.0f

    .line 525
    .line 526
    invoke-static {v4, v10}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    sget-object v3, LS/e;->c:LS/e$l;

    .line 531
    .line 532
    const/4 v13, 0x0

    .line 533
    invoke-static {v3, v12, v11, v13}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 534
    .line 535
    .line 536
    move-result-object v3

    .line 537
    iget-wide v5, v11, Lz0/q;->T:J

    .line 538
    .line 539
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 540
    .line 541
    .line 542
    move-result v5

    .line 543
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 544
    .line 545
    .line 546
    move-result-object v6

    .line 547
    invoke-static {v2, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 552
    .line 553
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 554
    .line 555
    .line 556
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 557
    .line 558
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 559
    .line 560
    .line 561
    iget-boolean v8, v11, Lz0/q;->S:Z

    .line 562
    .line 563
    if-eqz v8, :cond_16

    .line 564
    .line 565
    invoke-virtual {v11, v7}, Lz0/q;->H(Loi/a;)V

    .line 566
    .line 567
    .line 568
    goto :goto_16

    .line 569
    :cond_16
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 570
    .line 571
    .line 572
    :goto_16
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 573
    .line 574
    invoke-static {v3, v7, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 575
    .line 576
    .line 577
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 578
    .line 579
    invoke-static {v6, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 580
    .line 581
    .line 582
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 583
    .line 584
    .line 585
    move-result-object v3

    .line 586
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 587
    .line 588
    invoke-static {v11, v3, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 589
    .line 590
    .line 591
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 592
    .line 593
    invoke-static {v11, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 594
    .line 595
    .line 596
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 597
    .line 598
    invoke-static {v2, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 599
    .line 600
    .line 601
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 602
    .line 603
    .line 604
    move-result v0

    .line 605
    const/4 v10, 0x1

    .line 606
    if-le v0, v10, :cond_17

    .line 607
    .line 608
    const v0, 0x7f14058d

    .line 609
    .line 610
    .line 611
    goto :goto_17

    .line 612
    :cond_17
    const v0, 0x7f14058c

    .line 613
    .line 614
    .line 615
    :goto_17
    invoke-static {v11, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 620
    .line 621
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object v2

    .line 625
    check-cast v2, Lbc/g;

    .line 626
    .line 627
    iget-object v2, v2, Lbc/g;->H:Lg8/a;

    .line 628
    .line 629
    invoke-virtual {v2, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 630
    .line 631
    .line 632
    move-result-object v24

    .line 633
    sget-wide v6, Lla/G1;->b:J

    .line 634
    .line 635
    const/16 v23, 0x0

    .line 636
    .line 637
    const/16 v26, 0x180

    .line 638
    .line 639
    const/4 v5, 0x0

    .line 640
    const-wide/16 v8, 0x0

    .line 641
    .line 642
    move/from16 v18, v10

    .line 643
    .line 644
    const/4 v10, 0x0

    .line 645
    move-object/from16 v25, v11

    .line 646
    .line 647
    const/4 v11, 0x0

    .line 648
    const/4 v12, 0x0

    .line 649
    move/from16 v17, v13

    .line 650
    .line 651
    const-wide/16 v13, 0x0

    .line 652
    .line 653
    const/4 v15, 0x0

    .line 654
    const/16 v2, 0x20

    .line 655
    .line 656
    const/16 v16, 0x0

    .line 657
    .line 658
    move/from16 v3, v17

    .line 659
    .line 660
    move/from16 v19, v18

    .line 661
    .line 662
    const-wide/16 v17, 0x0

    .line 663
    .line 664
    move/from16 v20, v19

    .line 665
    .line 666
    const/16 v19, 0x0

    .line 667
    .line 668
    move/from16 v21, v20

    .line 669
    .line 670
    const/16 v20, 0x0

    .line 671
    .line 672
    move/from16 v22, v21

    .line 673
    .line 674
    const/16 v21, 0x0

    .line 675
    .line 676
    move/from16 v27, v22

    .line 677
    .line 678
    const/16 v22, 0x0

    .line 679
    .line 680
    move/from16 v28, v27

    .line 681
    .line 682
    const/16 v27, 0x0

    .line 683
    .line 684
    move/from16 v30, v28

    .line 685
    .line 686
    const v28, 0x1fffa

    .line 687
    .line 688
    .line 689
    move-object v2, v4

    .line 690
    move-object v4, v0

    .line 691
    move v0, v3

    .line 692
    move-object v3, v2

    .line 693
    move/from16 v2, v30

    .line 694
    .line 695
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 696
    .line 697
    .line 698
    move-object/from16 v11, v25

    .line 699
    .line 700
    const/4 v4, 0x5

    .line 701
    int-to-float v4, v4

    .line 702
    invoke-static {v3, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 703
    .line 704
    .line 705
    move-result-object v5

    .line 706
    invoke-static {v5, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 707
    .line 708
    .line 709
    invoke-static {v4}, LS/e;->g(F)LS/e$j;

    .line 710
    .line 711
    .line 712
    move-result-object v5

    .line 713
    invoke-static {v4}, LS/e;->g(F)LS/e$j;

    .line 714
    .line 715
    .line 716
    move-result-object v6

    .line 717
    new-instance v4, Lla/g1;

    .line 718
    .line 719
    invoke-direct {v4, v1}, Lla/g1;-><init>(Lla/U0;)V

    .line 720
    .line 721
    .line 722
    const v7, 0x6303cb94

    .line 723
    .line 724
    .line 725
    invoke-static {v7, v2, v4, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 726
    .line 727
    .line 728
    move-result-object v10

    .line 729
    const/4 v8, 0x0

    .line 730
    const/4 v9, 0x0

    .line 731
    const/4 v4, 0x0

    .line 732
    const/4 v7, 0x0

    .line 733
    const v12, 0x1801b0

    .line 734
    .line 735
    .line 736
    const/16 v13, 0x39

    .line 737
    .line 738
    invoke-static/range {v4 .. v13}, LS/S;->b(LO0/i;LS/e$e;LS/e$m;LO0/e$b;IILH0/h;Lz0/n;II)V

    .line 739
    .line 740
    .line 741
    invoke-virtual {v11, v2}, Lz0/q;->Y(Z)V

    .line 742
    .line 743
    .line 744
    :goto_18
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 745
    .line 746
    .line 747
    const/16 v4, 0x20

    .line 748
    .line 749
    int-to-float v4, v4

    .line 750
    invoke-static {v3, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 751
    .line 752
    .line 753
    move-result-object v4

    .line 754
    invoke-static {v4, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 755
    .line 756
    .line 757
    const v4, -0x28ac5e5b

    .line 758
    .line 759
    .line 760
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 761
    .line 762
    .line 763
    if-nez p1, :cond_18

    .line 764
    .line 765
    move v10, v2

    .line 766
    move-object v8, v3

    .line 767
    goto :goto_19

    .line 768
    :cond_18
    iget-object v4, v1, Lla/U0;->h:Ljava/lang/String;

    .line 769
    .line 770
    if-nez v4, :cond_19

    .line 771
    .line 772
    const-string v4, ""

    .line 773
    .line 774
    :cond_19
    move/from16 v5, v29

    .line 775
    .line 776
    and-int/lit16 v7, v5, 0x380

    .line 777
    .line 778
    move v10, v2

    .line 779
    move-object v8, v3

    .line 780
    move-object v2, v4

    .line 781
    move-object v6, v11

    .line 782
    move-object/from16 v3, p1

    .line 783
    .line 784
    move-wide/from16 v4, p2

    .line 785
    .line 786
    invoke-static/range {v2 .. v7}, Lla/n1;->f(Ljava/lang/String;Lz1/c;JLz0/n;I)V

    .line 787
    .line 788
    .line 789
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 790
    .line 791
    :goto_19
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 792
    .line 793
    .line 794
    const/16 v0, 0x10

    .line 795
    .line 796
    int-to-float v0, v0

    .line 797
    invoke-static {v8, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 798
    .line 799
    .line 800
    move-result-object v0

    .line 801
    invoke-static {v0, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 802
    .line 803
    .line 804
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 805
    .line 806
    .line 807
    :goto_1a
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 808
    .line 809
    .line 810
    move-result-object v7

    .line 811
    if-eqz v7, :cond_1a

    .line 812
    .line 813
    new-instance v0, Lla/d1;

    .line 814
    .line 815
    move-object/from16 v2, p1

    .line 816
    .line 817
    move-wide/from16 v3, p2

    .line 818
    .line 819
    move/from16 v5, p4

    .line 820
    .line 821
    move/from16 v6, p6

    .line 822
    .line 823
    invoke-direct/range {v0 .. v6}, Lla/d1;-><init>(Lla/U0;Lz1/c;JFI)V

    .line 824
    .line 825
    .line 826
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 827
    .line 828
    :cond_1a
    return-void
.end method

.method public static final c(Lla/U0;JLO0/i;La0/g;FLH0/h;Lb1/d;Loi/a;LS/T0;Lz0/n;I)V
    .locals 55

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v12, p4

    .line 6
    .line 7
    move-object/from16 v13, p7

    .line 8
    .line 9
    move-object/from16 v14, p8

    .line 10
    .line 11
    move-object/from16 v15, p9

    .line 12
    .line 13
    move/from16 v0, p11

    .line 14
    .line 15
    const v4, -0x907ab32

    .line 16
    .line 17
    .line 18
    move-object/from16 v5, p10

    .line 19
    .line 20
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v10

    .line 24
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    const/4 v4, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v4, 0x2

    .line 33
    :goto_0
    or-int/2addr v4, v0

    .line 34
    invoke-virtual {v10, v2, v3}, Lz0/q;->f(J)Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-eqz v5, :cond_1

    .line 39
    .line 40
    const/16 v5, 0x20

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/16 v5, 0x10

    .line 44
    .line 45
    :goto_1
    or-int/2addr v4, v5

    .line 46
    and-int/lit16 v5, v0, 0x180

    .line 47
    .line 48
    if-nez v5, :cond_3

    .line 49
    .line 50
    move-object/from16 v5, p3

    .line 51
    .line 52
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_2

    .line 57
    .line 58
    const/16 v6, 0x100

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/16 v6, 0x80

    .line 62
    .line 63
    :goto_2
    or-int/2addr v4, v6

    .line 64
    goto :goto_3

    .line 65
    :cond_3
    move-object/from16 v5, p3

    .line 66
    .line 67
    :goto_3
    and-int/lit16 v6, v0, 0xc00

    .line 68
    .line 69
    if-nez v6, :cond_5

    .line 70
    .line 71
    invoke-virtual {v10, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    if-eqz v6, :cond_4

    .line 76
    .line 77
    const/16 v6, 0x800

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_4
    const/16 v6, 0x400

    .line 81
    .line 82
    :goto_4
    or-int/2addr v4, v6

    .line 83
    :cond_5
    and-int/lit16 v6, v0, 0x6000

    .line 84
    .line 85
    if-nez v6, :cond_7

    .line 86
    .line 87
    move/from16 v6, p5

    .line 88
    .line 89
    invoke-virtual {v10, v6}, Lz0/q;->d(F)Z

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-eqz v8, :cond_6

    .line 94
    .line 95
    const/16 v8, 0x4000

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_6
    const/16 v8, 0x2000

    .line 99
    .line 100
    :goto_5
    or-int/2addr v4, v8

    .line 101
    goto :goto_6

    .line 102
    :cond_7
    move/from16 v6, p5

    .line 103
    .line 104
    :goto_6
    const/high16 v16, 0x180000

    .line 105
    .line 106
    and-int v8, v0, v16

    .line 107
    .line 108
    if-nez v8, :cond_9

    .line 109
    .line 110
    invoke-virtual {v10, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v8

    .line 114
    if-eqz v8, :cond_8

    .line 115
    .line 116
    const/high16 v8, 0x100000

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_8
    const/high16 v8, 0x80000

    .line 120
    .line 121
    :goto_7
    or-int/2addr v4, v8

    .line 122
    :cond_9
    invoke-virtual {v10, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    if-eqz v8, :cond_a

    .line 127
    .line 128
    const/high16 v8, 0x800000

    .line 129
    .line 130
    goto :goto_8

    .line 131
    :cond_a
    const/high16 v8, 0x400000

    .line 132
    .line 133
    :goto_8
    or-int/2addr v4, v8

    .line 134
    invoke-virtual {v10, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-eqz v8, :cond_b

    .line 139
    .line 140
    const/high16 v8, 0x4000000

    .line 141
    .line 142
    goto :goto_9

    .line 143
    :cond_b
    const/high16 v8, 0x2000000

    .line 144
    .line 145
    :goto_9
    or-int v17, v4, v8

    .line 146
    .line 147
    const v4, 0x2492493

    .line 148
    .line 149
    .line 150
    and-int v4, v17, v4

    .line 151
    .line 152
    const v8, 0x2492492

    .line 153
    .line 154
    .line 155
    if-ne v4, v8, :cond_d

    .line 156
    .line 157
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    if-nez v4, :cond_c

    .line 162
    .line 163
    goto :goto_a

    .line 164
    :cond_c
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 165
    .line 166
    .line 167
    move-object v8, v13

    .line 168
    move-object v9, v14

    .line 169
    goto/16 :goto_1f

    .line 170
    .line 171
    :cond_d
    :goto_a
    const/4 v4, 0x3

    .line 172
    const/4 v8, 0x0

    .line 173
    invoke-static {v8, v10, v4}, LU/O;->a(ILz0/n;I)LU/L;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    invoke-static {v4, v10}, LNj/K;->h(LU/L;Lz0/n;)Lz0/D1;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    const v9, -0x2626fdf7

    .line 182
    .line 183
    .line 184
    invoke-virtual {v10, v9}, Lz0/q;->P(I)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v9

    .line 191
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 192
    .line 193
    const/4 v0, 0x0

    .line 194
    if-ne v9, v8, :cond_e

    .line 195
    .line 196
    invoke-static {v0}, LI/e;->a(F)LI/c;

    .line 197
    .line 198
    .line 199
    move-result-object v9

    .line 200
    invoke-virtual {v10, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_e
    check-cast v9, LI/c;

    .line 204
    .line 205
    const/4 v7, 0x0

    .line 206
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 207
    .line 208
    .line 209
    invoke-static {v4, v9, v10}, LNj/K;->i(LU/L;LI/c;Lz0/n;)Lla/x1;

    .line 210
    .line 211
    .line 212
    move-result-object v11

    .line 213
    move-object/from16 v19, v8

    .line 214
    .line 215
    const-wide/16 v7, 0x0

    .line 216
    .line 217
    const/4 v0, 0x1

    .line 218
    invoke-static {v7, v8, v10, v0}, LRb/a;->a(JLz0/n;I)J

    .line 219
    .line 220
    .line 221
    move-result-wide v7

    .line 222
    move-object/from16 v22, v9

    .line 223
    .line 224
    const/16 v9, 0x180

    .line 225
    .line 226
    move-object/from16 v25, v10

    .line 227
    .line 228
    const/4 v10, 0x0

    .line 229
    move-wide v6, v7

    .line 230
    move-object/from16 v0, v19

    .line 231
    .line 232
    move-object/from16 v8, v25

    .line 233
    .line 234
    const/4 v13, 0x0

    .line 235
    invoke-static/range {v5 .. v10}, LNj/K;->j(Lz0/D1;JLz0/n;II)Lz0/D1;

    .line 236
    .line 237
    .line 238
    move-result-object v6

    .line 239
    move-object v10, v8

    .line 240
    iget-object v7, v1, Lla/U0;->c:Ljava/lang/String;

    .line 241
    .line 242
    if-eqz v7, :cond_10

    .line 243
    .line 244
    invoke-static {v7}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    if-eqz v7, :cond_f

    .line 249
    .line 250
    goto :goto_b

    .line 251
    :cond_f
    move v8, v13

    .line 252
    goto :goto_c

    .line 253
    :cond_10
    :goto_b
    const/4 v8, 0x1

    .line 254
    :goto_c
    xor-int/lit8 v7, v8, 0x1

    .line 255
    .line 256
    invoke-static {v10}, LRb/I;->a(Lz0/n;)Z

    .line 257
    .line 258
    .line 259
    move-result v20

    .line 260
    const v9, -0x2626a3fc

    .line 261
    .line 262
    .line 263
    invoke-virtual {v10, v9}, Lz0/q;->P(I)V

    .line 264
    .line 265
    .line 266
    if-nez v20, :cond_17

    .line 267
    .line 268
    invoke-static {v10}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 269
    .line 270
    .line 271
    move-result-object v13

    .line 272
    if-eqz v13, :cond_16

    .line 273
    .line 274
    instance-of v9, v13, Landroidx/lifecycle/q;

    .line 275
    .line 276
    if-eqz v9, :cond_11

    .line 277
    .line 278
    move-object v9, v13

    .line 279
    check-cast v9, Landroidx/lifecycle/q;

    .line 280
    .line 281
    invoke-interface {v9}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    :goto_d
    move-object/from16 v25, v5

    .line 286
    .line 287
    goto :goto_e

    .line 288
    :cond_11
    sget-object v9, Ls3/a$a;->b:Ls3/a$a;

    .line 289
    .line 290
    goto :goto_d

    .line 291
    :goto_e
    sget-object v5, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 292
    .line 293
    move/from16 v26, v7

    .line 294
    .line 295
    const-class v7, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 296
    .line 297
    invoke-virtual {v5, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    invoke-static {v5, v13, v9, v10}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 302
    .line 303
    .line 304
    move-result-object v5

    .line 305
    check-cast v5, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 306
    .line 307
    const v7, -0x262661aa

    .line 308
    .line 309
    .line 310
    invoke-virtual {v10, v7}, Lz0/q;->P(I)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v10, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v7

    .line 317
    invoke-virtual {v10, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v9

    .line 321
    or-int/2addr v7, v9

    .line 322
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v9

    .line 326
    if-nez v7, :cond_12

    .line 327
    .line 328
    if-ne v9, v0, :cond_13

    .line 329
    .line 330
    :cond_12
    new-instance v9, Lla/h1;

    .line 331
    .line 332
    const/4 v7, 0x0

    .line 333
    invoke-direct {v9, v6, v5, v7}, Lla/h1;-><init>(Lz0/D1;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v10, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    :cond_13
    check-cast v9, Loi/p;

    .line 340
    .line 341
    const/4 v7, 0x0

    .line 342
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 343
    .line 344
    .line 345
    invoke-static {v5, v6, v9, v10}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 346
    .line 347
    .line 348
    const v7, -0x2625f80a

    .line 349
    .line 350
    .line 351
    invoke-virtual {v10, v7}, Lz0/q;->P(I)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v10, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v7

    .line 358
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v9

    .line 362
    if-nez v7, :cond_14

    .line 363
    .line 364
    if-ne v9, v0, :cond_15

    .line 365
    .line 366
    :cond_14
    new-instance v9, LK/P;

    .line 367
    .line 368
    const/16 v7, 0x9

    .line 369
    .line 370
    invoke-direct {v9, v5, v7}, LK/P;-><init>(Ljava/lang/Object;I)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v10, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 374
    .line 375
    .line 376
    :cond_15
    check-cast v9, Loi/l;

    .line 377
    .line 378
    const/4 v7, 0x0

    .line 379
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 380
    .line 381
    .line 382
    invoke-static {v5, v9, v10}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 383
    .line 384
    .line 385
    sget-object v5, LBa/j0;->a:LBa/j0;

    .line 386
    .line 387
    const/16 v7, 0x1b0

    .line 388
    .line 389
    invoke-virtual {v5, v4, v10, v7}, LBa/j0;->g(LU/L;Lz0/n;I)V

    .line 390
    .line 391
    .line 392
    const/4 v7, 0x0

    .line 393
    goto :goto_f

    .line 394
    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 395
    .line 396
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 397
    .line 398
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    throw v0

    .line 402
    :cond_17
    move-object/from16 v25, v5

    .line 403
    .line 404
    move/from16 v26, v7

    .line 405
    .line 406
    move v7, v13

    .line 407
    :goto_f
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 408
    .line 409
    .line 410
    invoke-static/range {p3 .. p3}, LKf/f;->g(LO0/i;)LO0/i;

    .line 411
    .line 412
    .line 413
    move-result-object v5

    .line 414
    const/4 v9, 0x0

    .line 415
    invoke-static {v5, v11, v9}, Lh1/f;->a(LO0/i;Lh1/a;Lh1/b;)LO0/i;

    .line 416
    .line 417
    .line 418
    move-result-object v5

    .line 419
    sget-object v11, LO0/c$a;->a:LO0/e;

    .line 420
    .line 421
    invoke-static {v11, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 422
    .line 423
    .line 424
    move-result-object v13

    .line 425
    move-object/from16 v24, v6

    .line 426
    .line 427
    iget-wide v6, v10, Lz0/q;->T:J

    .line 428
    .line 429
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 430
    .line 431
    .line 432
    move-result v6

    .line 433
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 434
    .line 435
    .line 436
    move-result-object v7

    .line 437
    invoke-static {v5, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 438
    .line 439
    .line 440
    move-result-object v5

    .line 441
    sget-object v27, Lo1/g;->I:Lo1/g$a;

    .line 442
    .line 443
    invoke-virtual/range {v27 .. v27}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 444
    .line 445
    .line 446
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 447
    .line 448
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 449
    .line 450
    .line 451
    move-object/from16 v28, v4

    .line 452
    .line 453
    iget-boolean v4, v10, Lz0/q;->S:Z

    .line 454
    .line 455
    if-eqz v4, :cond_18

    .line 456
    .line 457
    invoke-virtual {v10, v9}, Lz0/q;->H(Loi/a;)V

    .line 458
    .line 459
    .line 460
    goto :goto_10

    .line 461
    :cond_18
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 462
    .line 463
    .line 464
    :goto_10
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 465
    .line 466
    invoke-static {v13, v4, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 467
    .line 468
    .line 469
    sget-object v13, Lo1/g$a;->e:Lo1/g$a$e;

    .line 470
    .line 471
    invoke-static {v7, v13, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 472
    .line 473
    .line 474
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 475
    .line 476
    .line 477
    move-result-object v6

    .line 478
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 479
    .line 480
    invoke-static {v10, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 481
    .line 482
    .line 483
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 484
    .line 485
    invoke-static {v10, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 486
    .line 487
    .line 488
    move/from16 v29, v8

    .line 489
    .line 490
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 491
    .line 492
    invoke-static {v5, v8, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 493
    .line 494
    .line 495
    invoke-static {v10}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 496
    .line 497
    .line 498
    move-result-object v5

    .line 499
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 500
    .line 501
    const/high16 v15, 0x3f800000    # 1.0f

    .line 502
    .line 503
    move-object/from16 v36, v0

    .line 504
    .line 505
    invoke-static {v14, v15}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    const/4 v15, 0x6

    .line 510
    const/4 v1, 0x0

    .line 511
    invoke-static {v0, v5, v1, v15}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    if-eqz v12, :cond_19

    .line 516
    .line 517
    invoke-static {v14, v12}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    goto :goto_11

    .line 522
    :cond_19
    move-object v1, v14

    .line 523
    :goto_11
    invoke-interface {v0, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    sget-object v1, LV0/a0;->a:LV0/a0$a;

    .line 528
    .line 529
    invoke-static {v0, v2, v3, v1}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    const/4 v1, 0x0

    .line 534
    invoke-static {v11, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 535
    .line 536
    .line 537
    move-result-object v11

    .line 538
    iget-wide v1, v10, Lz0/q;->T:J

    .line 539
    .line 540
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 541
    .line 542
    .line 543
    move-result v1

    .line 544
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 545
    .line 546
    .line 547
    move-result-object v2

    .line 548
    invoke-static {v0, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 549
    .line 550
    .line 551
    move-result-object v0

    .line 552
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 553
    .line 554
    .line 555
    iget-boolean v3, v10, Lz0/q;->S:Z

    .line 556
    .line 557
    if-eqz v3, :cond_1a

    .line 558
    .line 559
    invoke-virtual {v10, v9}, Lz0/q;->H(Loi/a;)V

    .line 560
    .line 561
    .line 562
    goto :goto_12

    .line 563
    :cond_1a
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 564
    .line 565
    .line 566
    :goto_12
    invoke-static {v11, v4, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 567
    .line 568
    .line 569
    invoke-static {v2, v13, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 570
    .line 571
    .line 572
    invoke-static {v1, v10, v7, v10, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 573
    .line 574
    .line 575
    invoke-static {v0, v8, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 576
    .line 577
    .line 578
    sget-object v0, LS/q;->a:LS/q;

    .line 579
    .line 580
    const v1, 0xe000

    .line 581
    .line 582
    .line 583
    if-eqz v29, :cond_1b

    .line 584
    .line 585
    const v2, 0x1a99b7b6

    .line 586
    .line 587
    .line 588
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 589
    .line 590
    .line 591
    move-object/from16 v13, p0

    .line 592
    .line 593
    iget-object v8, v13, Lla/U0;->k:Ljava/lang/String;

    .line 594
    .line 595
    iget-object v9, v13, Lla/U0;->l:Ljava/lang/String;

    .line 596
    .line 597
    const/4 v7, 0x0

    .line 598
    move-object v2, v5

    .line 599
    const/4 v5, 0x0

    .line 600
    const/4 v6, 0x1

    .line 601
    move-object/from16 v15, v24

    .line 602
    .line 603
    const/16 v24, 0x0

    .line 604
    .line 605
    invoke-static/range {v5 .. v10}, Lk8/t;->a(IILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V

    .line 606
    .line 607
    .line 608
    const/4 v7, 0x0

    .line 609
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 610
    .line 611
    .line 612
    move/from16 v16, v1

    .line 613
    .line 614
    move-object/from16 v54, v2

    .line 615
    .line 616
    move/from16 v8, v20

    .line 617
    .line 618
    move-object/from16 v6, v22

    .line 619
    .line 620
    move/from16 v53, v26

    .line 621
    .line 622
    const/4 v1, 0x4

    .line 623
    goto :goto_13

    .line 624
    :cond_1b
    move-object/from16 v13, p0

    .line 625
    .line 626
    move-object v2, v5

    .line 627
    move-object/from16 v15, v24

    .line 628
    .line 629
    const/16 v24, 0x0

    .line 630
    .line 631
    const v3, 0x1a9cf9ce

    .line 632
    .line 633
    .line 634
    invoke-virtual {v10, v3}, Lz0/q;->P(I)V

    .line 635
    .line 636
    .line 637
    new-instance v37, Lla/v0;

    .line 638
    .line 639
    const/16 v50, 0x0

    .line 640
    .line 641
    const/16 v51, 0x0

    .line 642
    .line 643
    const/16 v38, 0x0

    .line 644
    .line 645
    iget-object v3, v13, Lla/U0;->c:Ljava/lang/String;

    .line 646
    .line 647
    const/16 v40, 0x0

    .line 648
    .line 649
    const/16 v41, 0x0

    .line 650
    .line 651
    const/16 v42, 0x0

    .line 652
    .line 653
    iget-object v4, v13, Lla/U0;->b:Ljava/lang/String;

    .line 654
    .line 655
    const/16 v44, 0x0

    .line 656
    .line 657
    const/16 v45, 0x0

    .line 658
    .line 659
    const/16 v46, 0x0

    .line 660
    .line 661
    const/16 v47, 0x0

    .line 662
    .line 663
    const/16 v48, 0x0

    .line 664
    .line 665
    const/16 v49, 0x0

    .line 666
    .line 667
    const/16 v52, 0x7f9d

    .line 668
    .line 669
    move-object/from16 v39, v3

    .line 670
    .line 671
    move-object/from16 v43, v4

    .line 672
    .line 673
    invoke-direct/range {v37 .. v52}, Lla/v0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Loi/a;ZZZLjava/lang/String;Loi/a;I)V

    .line 674
    .line 675
    .line 676
    and-int/lit8 v3, v17, 0x70

    .line 677
    .line 678
    or-int/lit16 v3, v3, 0x1000

    .line 679
    .line 680
    and-int v4, v17, v1

    .line 681
    .line 682
    or-int/2addr v3, v4

    .line 683
    or-int v11, v3, v16

    .line 684
    .line 685
    move-wide/from16 v3, p1

    .line 686
    .line 687
    move/from16 v7, p5

    .line 688
    .line 689
    move-object/from16 v9, p6

    .line 690
    .line 691
    move/from16 v16, v1

    .line 692
    .line 693
    move-object/from16 v54, v2

    .line 694
    .line 695
    move/from16 v8, v20

    .line 696
    .line 697
    move-object/from16 v6, v22

    .line 698
    .line 699
    move-object/from16 v5, v25

    .line 700
    .line 701
    move/from16 v53, v26

    .line 702
    .line 703
    move-object/from16 v2, v37

    .line 704
    .line 705
    const/4 v1, 0x4

    .line 706
    invoke-static/range {v2 .. v11}, Lla/n1;->a(Lla/v0;JLz0/D1;LI/c;FZLH0/h;Lz0/n;I)V

    .line 707
    .line 708
    .line 709
    const/4 v7, 0x0

    .line 710
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 711
    .line 712
    .line 713
    :goto_13
    invoke-virtual {v0}, LS/q;->b()LO0/i;

    .line 714
    .line 715
    .line 716
    move-result-object v0

    .line 717
    const v2, 0x6c37078d

    .line 718
    .line 719
    .line 720
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 721
    .line 722
    .line 723
    invoke-virtual {v10, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 724
    .line 725
    .line 726
    move-result v2

    .line 727
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    move-result-object v3

    .line 731
    if-nez v2, :cond_1c

    .line 732
    .line 733
    move-object/from16 v2, v36

    .line 734
    .line 735
    if-ne v3, v2, :cond_1d

    .line 736
    .line 737
    goto :goto_14

    .line 738
    :cond_1c
    move-object/from16 v2, v36

    .line 739
    .line 740
    :goto_14
    new-instance v3, Lla/w;

    .line 741
    .line 742
    const/4 v4, 0x1

    .line 743
    invoke-direct {v3, v15, v4}, Lla/w;-><init>(Lz0/D1;I)V

    .line 744
    .line 745
    .line 746
    invoke-virtual {v10, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 747
    .line 748
    .line 749
    :cond_1d
    check-cast v3, Loi/l;

    .line 750
    .line 751
    const/4 v7, 0x0

    .line 752
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 753
    .line 754
    .line 755
    invoke-static {v0, v3}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 756
    .line 757
    .line 758
    move-result-object v0

    .line 759
    invoke-static {v0, v10}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 760
    .line 761
    .line 762
    iget-object v9, v13, Lla/U0;->j:Ljava/lang/String;

    .line 763
    .line 764
    if-eqz v9, :cond_1e

    .line 765
    .line 766
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 767
    .line 768
    .line 769
    move-result v0

    .line 770
    if-nez v0, :cond_1e

    .line 771
    .line 772
    goto :goto_15

    .line 773
    :cond_1e
    move-object/from16 v9, v24

    .line 774
    .line 775
    :goto_15
    const v0, 0x6c372529

    .line 776
    .line 777
    .line 778
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 779
    .line 780
    .line 781
    if-nez v9, :cond_1f

    .line 782
    .line 783
    move-object/from16 v5, v24

    .line 784
    .line 785
    const/4 v7, 0x0

    .line 786
    goto :goto_16

    .line 787
    :cond_1f
    const v0, 0x521abb11

    .line 788
    .line 789
    .line 790
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 791
    .line 792
    .line 793
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 794
    .line 795
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 796
    .line 797
    .line 798
    move-result-object v0

    .line 799
    check-cast v0, Lbc/g;

    .line 800
    .line 801
    iget-object v0, v0, Lbc/g;->p:Lg8/a;

    .line 802
    .line 803
    invoke-static {v9, v0, v10}, Lg8/c;->b(Ljava/lang/String;Lg8/a;Lz0/n;)Lz1/c;

    .line 804
    .line 805
    .line 806
    move-result-object v9

    .line 807
    const/4 v7, 0x0

    .line 808
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 809
    .line 810
    .line 811
    move-object v5, v9

    .line 812
    :goto_16
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 813
    .line 814
    .line 815
    const/high16 v0, 0x3f800000    # 1.0f

    .line 816
    .line 817
    invoke-static {v14, v0}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 818
    .line 819
    .line 820
    move-result-object v0

    .line 821
    if-eqz v8, :cond_20

    .line 822
    .line 823
    const/16 v33, 0x0

    .line 824
    .line 825
    const/16 v34, 0x0

    .line 826
    .line 827
    const/16 v31, 0x0

    .line 828
    .line 829
    move-object/from16 v15, p9

    .line 830
    .line 831
    iget v3, v15, LS/T0;->c:F

    .line 832
    .line 833
    const/16 v35, 0xd

    .line 834
    .line 835
    move/from16 v32, v3

    .line 836
    .line 837
    move-object/from16 v30, v14

    .line 838
    .line 839
    invoke-static/range {v30 .. v35}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 840
    .line 841
    .line 842
    move-result-object v14

    .line 843
    goto :goto_17

    .line 844
    :cond_20
    move-object/from16 v15, p9

    .line 845
    .line 846
    move-object/from16 v30, v14

    .line 847
    .line 848
    :goto_17
    invoke-interface {v0, v14}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 849
    .line 850
    .line 851
    move-result-object v0

    .line 852
    const v3, 0x6c3794f5

    .line 853
    .line 854
    .line 855
    invoke-virtual {v10, v3}, Lz0/q;->P(I)V

    .line 856
    .line 857
    .line 858
    invoke-virtual {v10, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 859
    .line 860
    .line 861
    move-result v3

    .line 862
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 863
    .line 864
    .line 865
    move-result-object v4

    .line 866
    if-nez v3, :cond_21

    .line 867
    .line 868
    if-ne v4, v2, :cond_22

    .line 869
    .line 870
    :cond_21
    new-instance v4, Lla/x;

    .line 871
    .line 872
    const/4 v3, 0x1

    .line 873
    invoke-direct {v4, v6, v3}, Lla/x;-><init>(LI/c;I)V

    .line 874
    .line 875
    .line 876
    invoke-virtual {v10, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 877
    .line 878
    .line 879
    :cond_22
    check-cast v4, Loi/l;

    .line 880
    .line 881
    const/4 v7, 0x0

    .line 882
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 883
    .line 884
    .line 885
    invoke-static {v0, v4}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 886
    .line 887
    .line 888
    move-result-object v6

    .line 889
    if-eqz v8, :cond_23

    .line 890
    .line 891
    const/4 v0, 0x7

    .line 892
    iget v3, v15, LS/T0;->e:F

    .line 893
    .line 894
    const/4 v4, 0x0

    .line 895
    invoke-static {v4, v4, v4, v3, v0}, LS/O0;->b(FFFFI)LS/T0;

    .line 896
    .line 897
    .line 898
    move-result-object v0

    .line 899
    move-object/from16 v18, v0

    .line 900
    .line 901
    :goto_18
    const/4 v0, 0x1

    .line 902
    goto :goto_19

    .line 903
    :cond_23
    move-object/from16 v18, v15

    .line 904
    .line 905
    goto :goto_18

    .line 906
    :goto_19
    const v3, 0x6c37ccbb

    .line 907
    .line 908
    .line 909
    invoke-virtual {v10, v3}, Lz0/q;->P(I)V

    .line 910
    .line 911
    .line 912
    and-int/lit8 v3, v17, 0xe

    .line 913
    .line 914
    if-ne v3, v1, :cond_24

    .line 915
    .line 916
    move v1, v0

    .line 917
    :goto_1a
    move/from16 v3, v53

    .line 918
    .line 919
    goto :goto_1b

    .line 920
    :cond_24
    const/4 v1, 0x0

    .line 921
    goto :goto_1a

    .line 922
    :goto_1b
    invoke-virtual {v10, v3}, Lz0/q;->c(Z)Z

    .line 923
    .line 924
    .line 925
    move-result v4

    .line 926
    or-int/2addr v1, v4

    .line 927
    invoke-virtual {v10, v8}, Lz0/q;->c(Z)Z

    .line 928
    .line 929
    .line 930
    move-result v4

    .line 931
    or-int/2addr v1, v4

    .line 932
    and-int v4, v17, v16

    .line 933
    .line 934
    const/16 v7, 0x4000

    .line 935
    .line 936
    if-ne v4, v7, :cond_25

    .line 937
    .line 938
    move v4, v0

    .line 939
    goto :goto_1c

    .line 940
    :cond_25
    const/4 v4, 0x0

    .line 941
    :goto_1c
    or-int/2addr v1, v4

    .line 942
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 943
    .line 944
    .line 945
    move-result v4

    .line 946
    or-int/2addr v1, v4

    .line 947
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 948
    .line 949
    .line 950
    move-result-object v4

    .line 951
    if-nez v1, :cond_26

    .line 952
    .line 953
    if-ne v4, v2, :cond_27

    .line 954
    .line 955
    :cond_26
    move v1, v0

    .line 956
    goto :goto_1d

    .line 957
    :cond_27
    move v7, v0

    .line 958
    goto :goto_1e

    .line 959
    :goto_1d
    new-instance v0, Lla/b1;

    .line 960
    .line 961
    move/from16 v4, p5

    .line 962
    .line 963
    move v7, v1

    .line 964
    move v2, v3

    .line 965
    move v3, v8

    .line 966
    move-object v1, v13

    .line 967
    invoke-direct/range {v0 .. v5}, Lla/b1;-><init>(Lla/U0;ZZFLz1/c;)V

    .line 968
    .line 969
    .line 970
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 971
    .line 972
    .line 973
    move-object v4, v0

    .line 974
    :goto_1e
    move-object/from16 v24, v4

    .line 975
    .line 976
    check-cast v24, Loi/l;

    .line 977
    .line 978
    const/4 v13, 0x0

    .line 979
    invoke-virtual {v10, v13}, Lz0/q;->Y(Z)V

    .line 980
    .line 981
    .line 982
    const/16 v22, 0x0

    .line 983
    .line 984
    const/16 v23, 0x0

    .line 985
    .line 986
    const/16 v19, 0x0

    .line 987
    .line 988
    const/16 v20, 0x0

    .line 989
    .line 990
    const/16 v21, 0x0

    .line 991
    .line 992
    const/16 v26, 0x0

    .line 993
    .line 994
    const/16 v27, 0x1f8

    .line 995
    .line 996
    move-object/from16 v16, v6

    .line 997
    .line 998
    move-object/from16 v25, v10

    .line 999
    .line 1000
    move-object/from16 v17, v28

    .line 1001
    .line 1002
    invoke-static/range {v16 .. v27}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 1003
    .line 1004
    .line 1005
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 1006
    .line 1007
    .line 1008
    sget-object v0, LRb/n;->b:Lz0/E1;

    .line 1009
    .line 1010
    move-object/from16 v2, v54

    .line 1011
    .line 1012
    invoke-virtual {v0, v2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v0

    .line 1016
    new-instance v1, Lla/k1;

    .line 1017
    .line 1018
    move-object/from16 v8, p7

    .line 1019
    .line 1020
    move-object/from16 v9, p8

    .line 1021
    .line 1022
    invoke-direct {v1, v8, v9}, Lla/k1;-><init>(Lb1/d;Loi/a;)V

    .line 1023
    .line 1024
    .line 1025
    const v2, -0x7418e3ec

    .line 1026
    .line 1027
    .line 1028
    invoke-static {v2, v7, v1, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v1

    .line 1032
    const/16 v2, 0x38

    .line 1033
    .line 1034
    invoke-static {v0, v1, v10, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 1035
    .line 1036
    .line 1037
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 1038
    .line 1039
    .line 1040
    :goto_1f
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v13

    .line 1044
    if-eqz v13, :cond_28

    .line 1045
    .line 1046
    new-instance v0, Lla/c1;

    .line 1047
    .line 1048
    move-object/from16 v1, p0

    .line 1049
    .line 1050
    move-wide/from16 v2, p1

    .line 1051
    .line 1052
    move-object/from16 v4, p3

    .line 1053
    .line 1054
    move/from16 v6, p5

    .line 1055
    .line 1056
    move-object/from16 v7, p6

    .line 1057
    .line 1058
    move/from16 v11, p11

    .line 1059
    .line 1060
    move-object v5, v12

    .line 1061
    move-object v10, v15

    .line 1062
    invoke-direct/range {v0 .. v11}, Lla/c1;-><init>(Lla/U0;JLO0/i;La0/g;FLH0/h;Lb1/d;Loi/a;LS/T0;I)V

    .line 1063
    .line 1064
    .line 1065
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 1066
    .line 1067
    :cond_28
    return-void
.end method

.method public static final d(Lla/U0;Lla/a;ZLoi/a;Loi/a;Lz0/n;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lla/U0;",
            "Lla/a;",
            "Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "onDismiss"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onLogPageEvent"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x30736e23

    .line 12
    .line 13
    .line 14
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object p5

    .line 18
    invoke-virtual {p5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, p6

    .line 28
    invoke-virtual {p5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v0, v1

    .line 40
    invoke-virtual {p5, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    const/16 v1, 0x800

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v1, 0x400

    .line 50
    .line 51
    :goto_2
    or-int/2addr v0, v1

    .line 52
    invoke-virtual {p5, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    const/16 v2, 0x4000

    .line 57
    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    move v1, v2

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    const/16 v1, 0x2000

    .line 63
    .line 64
    :goto_3
    or-int/2addr v0, v1

    .line 65
    and-int/lit16 v1, v0, 0x2493

    .line 66
    .line 67
    const/16 v3, 0x2492

    .line 68
    .line 69
    if-ne v1, v3, :cond_5

    .line 70
    .line 71
    invoke-virtual {p5}, Lz0/q;->j()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_4

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_4
    invoke-virtual {p5}, Lz0/q;->I()V

    .line 79
    .line 80
    .line 81
    goto :goto_8

    .line 82
    :cond_5
    :goto_4
    const/4 v1, 0x0

    .line 83
    const/4 v3, 0x1

    .line 84
    iget-object v4, p0, Lla/U0;->c:Ljava/lang/String;

    .line 85
    .line 86
    if-eqz v4, :cond_7

    .line 87
    .line 88
    invoke-static {v4}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-eqz v4, :cond_6

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_6
    move v4, v1

    .line 96
    goto :goto_6

    .line 97
    :cond_7
    :goto_5
    move v4, v3

    .line 98
    :goto_6
    xor-int/2addr v4, v3

    .line 99
    const v5, -0x45f382cf

    .line 100
    .line 101
    .line 102
    invoke-virtual {p5, v5}, Lz0/q;->P(I)V

    .line 103
    .line 104
    .line 105
    const v5, 0xe000

    .line 106
    .line 107
    .line 108
    and-int/2addr v0, v5

    .line 109
    if-ne v0, v2, :cond_8

    .line 110
    .line 111
    move v0, v3

    .line 112
    goto :goto_7

    .line 113
    :cond_8
    move v0, v1

    .line 114
    :goto_7
    invoke-virtual {p5}, Lz0/q;->A()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    if-nez v0, :cond_9

    .line 119
    .line 120
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 121
    .line 122
    if-ne v2, v0, :cond_a

    .line 123
    .line 124
    :cond_9
    new-instance v2, LXb/i;

    .line 125
    .line 126
    const/4 v0, 0x1

    .line 127
    invoke-direct {v2, v0, p4}, LXb/i;-><init>(ILoi/a;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p5, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_a
    check-cast v2, Loi/l;

    .line 134
    .line 135
    invoke-virtual {p5, v1}, Lz0/q;->Y(Z)V

    .line 136
    .line 137
    .line 138
    iget-object v0, p0, Lla/U0;->a:Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {v0, v2, p5}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 141
    .line 142
    .line 143
    sget-object v0, LRb/n;->l:Lz0/E1;

    .line 144
    .line 145
    invoke-static {p1, p5}, LRb/c;->c(Lla/a;Lz0/n;)LRb/b;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v0, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    new-instance v1, Lla/n1$a;

    .line 154
    .line 155
    invoke-direct {v1, p2, v4, p0, p3}, Lla/n1$a;-><init>(ZZLla/U0;Loi/a;)V

    .line 156
    .line 157
    .line 158
    const v2, 0x7d4ca163    # 1.700003E37f

    .line 159
    .line 160
    .line 161
    invoke-static {v2, v3, v1, p5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    const/16 v2, 0x38

    .line 166
    .line 167
    invoke-static {v0, v1, p5, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 168
    .line 169
    .line 170
    :goto_8
    invoke-virtual {p5}, Lz0/q;->a0()Lz0/S0;

    .line 171
    .line 172
    .line 173
    move-result-object p5

    .line 174
    if-eqz p5, :cond_b

    .line 175
    .line 176
    new-instance v0, Lla/a1;

    .line 177
    .line 178
    move-object v1, p0

    .line 179
    move-object v2, p1

    .line 180
    move v3, p2

    .line 181
    move-object v4, p3

    .line 182
    move-object v5, p4

    .line 183
    move v6, p6

    .line 184
    invoke-direct/range {v0 .. v6}, Lla/a1;-><init>(Lla/U0;Lla/a;ZLoi/a;Loi/a;I)V

    .line 185
    .line 186
    .line 187
    iput-object v0, p5, Lz0/S0;->d:Loi/p;

    .line 188
    .line 189
    :cond_b
    return-void
.end method

.method public static final e(Ljava/lang/String;ZFLz0/n;I)V
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    const v4, -0x64716b11

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p3

    .line 13
    .line 14
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    const/4 v6, 0x2

    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    const/4 v5, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v5, v6

    .line 28
    :goto_0
    or-int/2addr v5, v3

    .line 29
    invoke-virtual {v4, v1}, Lz0/q;->c(Z)Z

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    if-eqz v7, :cond_1

    .line 34
    .line 35
    const/16 v7, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v7, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v5, v7

    .line 41
    invoke-virtual {v4, v2}, Lz0/q;->d(F)Z

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    if-eqz v7, :cond_2

    .line 46
    .line 47
    const/16 v7, 0x100

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v7, 0x80

    .line 51
    .line 52
    :goto_2
    or-int/2addr v5, v7

    .line 53
    and-int/lit16 v5, v5, 0x93

    .line 54
    .line 55
    const/16 v7, 0x92

    .line 56
    .line 57
    if-ne v5, v7, :cond_4

    .line 58
    .line 59
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-nez v5, :cond_3

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_7

    .line 70
    .line 71
    :cond_4
    :goto_3
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 72
    .line 73
    const/high16 v7, 0x3f800000    # 1.0f

    .line 74
    .line 75
    invoke-static {v5, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    invoke-static {v5, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    goto :goto_4

    .line 86
    :cond_5
    move-object v9, v5

    .line 87
    :goto_4
    invoke-interface {v8, v9}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    sget-object v9, LS/e;->d:LS/e$b;

    .line 92
    .line 93
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    .line 94
    .line 95
    const/4 v11, 0x6

    .line 96
    invoke-static {v9, v10, v4, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    iget-wide v10, v4, Lz0/q;->T:J

    .line 101
    .line 102
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    invoke-static {v8, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 115
    .line 116
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 120
    .line 121
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 122
    .line 123
    .line 124
    iget-boolean v13, v4, Lz0/q;->S:Z

    .line 125
    .line 126
    if-eqz v13, :cond_6

    .line 127
    .line 128
    invoke-virtual {v4, v12}, Lz0/q;->H(Loi/a;)V

    .line 129
    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_6
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 133
    .line 134
    .line 135
    :goto_5
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 136
    .line 137
    invoke-static {v9, v12, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 138
    .line 139
    .line 140
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 141
    .line 142
    invoke-static {v11, v9, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 143
    .line 144
    .line 145
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 150
    .line 151
    invoke-static {v4, v9, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 152
    .line 153
    .line 154
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 155
    .line 156
    invoke-static {v4, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 157
    .line 158
    .line 159
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 160
    .line 161
    invoke-static {v8, v9, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 162
    .line 163
    .line 164
    const/4 v8, 0x0

    .line 165
    if-eqz v0, :cond_7

    .line 166
    .line 167
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 168
    .line 169
    .line 170
    move-result v9

    .line 171
    if-nez v9, :cond_7

    .line 172
    .line 173
    move-object v8, v0

    .line 174
    :cond_7
    const v9, 0x64139c23

    .line 175
    .line 176
    .line 177
    invoke-virtual {v4, v9}, Lz0/q;->P(I)V

    .line 178
    .line 179
    .line 180
    if-nez v8, :cond_8

    .line 181
    .line 182
    goto :goto_6

    .line 183
    :cond_8
    sget-object v9, LRb/n;->e:Lz0/E1;

    .line 184
    .line 185
    invoke-virtual {v4, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    check-cast v9, Lbc/g;

    .line 190
    .line 191
    iget-object v9, v9, Lbc/g;->b:Lg8/a;

    .line 192
    .line 193
    invoke-virtual {v9, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 194
    .line 195
    .line 196
    move-result-object v25

    .line 197
    sget-wide v9, Lla/G1;->a:J

    .line 198
    .line 199
    invoke-static {v5, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    sget v7, Lac/c;->a:F

    .line 204
    .line 205
    const/4 v11, 0x0

    .line 206
    invoke-static {v5, v7, v11, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 207
    .line 208
    .line 209
    move-result-object v6

    .line 210
    new-instance v5, LK1/h;

    .line 211
    .line 212
    const/4 v7, 0x5

    .line 213
    invoke-direct {v5, v7}, LK1/h;-><init>(I)V

    .line 214
    .line 215
    .line 216
    const/16 v24, 0x0

    .line 217
    .line 218
    const/16 v27, 0x1b0

    .line 219
    .line 220
    move-object/from16 v17, v5

    .line 221
    .line 222
    move-object v5, v8

    .line 223
    move-wide v7, v9

    .line 224
    const-wide/16 v9, 0x0

    .line 225
    .line 226
    const/4 v11, 0x0

    .line 227
    const/4 v12, 0x0

    .line 228
    const/4 v13, 0x0

    .line 229
    const-wide/16 v14, 0x0

    .line 230
    .line 231
    const/16 v16, 0x0

    .line 232
    .line 233
    const-wide/16 v18, 0x0

    .line 234
    .line 235
    const/16 v20, 0x2

    .line 236
    .line 237
    const/16 v21, 0x0

    .line 238
    .line 239
    const/16 v22, 0x4

    .line 240
    .line 241
    const/16 v23, 0x1

    .line 242
    .line 243
    const v28, 0x36180

    .line 244
    .line 245
    .line 246
    const v29, 0x12bf8

    .line 247
    .line 248
    .line 249
    move-object/from16 v26, v4

    .line 250
    .line 251
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 252
    .line 253
    .line 254
    :goto_6
    const/4 v5, 0x0

    .line 255
    invoke-virtual {v4, v5}, Lz0/q;->Y(Z)V

    .line 256
    .line 257
    .line 258
    const/4 v5, 0x1

    .line 259
    invoke-virtual {v4, v5}, Lz0/q;->Y(Z)V

    .line 260
    .line 261
    .line 262
    :goto_7
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    if-eqz v4, :cond_9

    .line 267
    .line 268
    new-instance v5, Lla/e1;

    .line 269
    .line 270
    invoke-direct {v5, v0, v1, v2, v3}, Lla/e1;-><init>(Ljava/lang/String;ZFI)V

    .line 271
    .line 272
    .line 273
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 274
    .line 275
    :cond_9
    return-void
.end method

.method public static final f(Ljava/lang/String;Lz1/c;JLz0/n;I)V
    .locals 31

    .line 1
    move/from16 v5, p5

    .line 2
    .line 3
    const v0, -0x499d148f

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p4

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    and-int/lit8 v1, v5, 0x6

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    move-object/from16 v1, p0

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v5

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object/from16 v1, p0

    .line 30
    .line 31
    move v2, v5

    .line 32
    :goto_1
    and-int/lit8 v3, v5, 0x30

    .line 33
    .line 34
    if-nez v3, :cond_3

    .line 35
    .line 36
    move-object/from16 v3, p1

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    const/16 v4, 0x20

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v4, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr v2, v4

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move-object/from16 v3, p1

    .line 52
    .line 53
    :goto_3
    and-int/lit16 v4, v5, 0x180

    .line 54
    .line 55
    move-wide/from16 v6, p2

    .line 56
    .line 57
    if-nez v4, :cond_5

    .line 58
    .line 59
    invoke-virtual {v0, v6, v7}, Lz0/q;->f(J)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_4

    .line 64
    .line 65
    const/16 v4, 0x100

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    const/16 v4, 0x80

    .line 69
    .line 70
    :goto_4
    or-int/2addr v2, v4

    .line 71
    :cond_5
    and-int/lit16 v4, v2, 0x93

    .line 72
    .line 73
    const/16 v8, 0x92

    .line 74
    .line 75
    if-ne v4, v8, :cond_7

    .line 76
    .line 77
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-nez v4, :cond_6

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_6
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 85
    .line 86
    .line 87
    move-object v1, v0

    .line 88
    goto/16 :goto_7

    .line 89
    .line 90
    :cond_7
    :goto_5
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 91
    .line 92
    const/high16 v8, 0x3f800000    # 1.0f

    .line 93
    .line 94
    invoke-static {v4, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    sget-object v9, LS/e;->c:LS/e$l;

    .line 99
    .line 100
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    .line 101
    .line 102
    const/4 v11, 0x0

    .line 103
    invoke-static {v9, v10, v0, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    iget-wide v10, v0, Lz0/q;->T:J

    .line 108
    .line 109
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 110
    .line 111
    .line 112
    move-result v10

    .line 113
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 114
    .line 115
    .line 116
    move-result-object v11

    .line 117
    invoke-static {v8, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 122
    .line 123
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 127
    .line 128
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 129
    .line 130
    .line 131
    iget-boolean v13, v0, Lz0/q;->S:Z

    .line 132
    .line 133
    if-eqz v13, :cond_8

    .line 134
    .line 135
    invoke-virtual {v0, v12}, Lz0/q;->H(Loi/a;)V

    .line 136
    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_8
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 140
    .line 141
    .line 142
    :goto_6
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 143
    .line 144
    invoke-static {v9, v12, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 145
    .line 146
    .line 147
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 148
    .line 149
    invoke-static {v11, v9, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 150
    .line 151
    .line 152
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 157
    .line 158
    invoke-static {v0, v9, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 159
    .line 160
    .line 161
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 162
    .line 163
    invoke-static {v0, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 164
    .line 165
    .line 166
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 167
    .line 168
    invoke-static {v8, v9, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 169
    .line 170
    .line 171
    sget-object v8, LRb/n;->e:Lz0/E1;

    .line 172
    .line 173
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    check-cast v9, Lbc/g;

    .line 178
    .line 179
    iget-object v9, v9, Lbc/g;->i:Lg8/a;

    .line 180
    .line 181
    invoke-virtual {v9, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 182
    .line 183
    .line 184
    move-result-object v26

    .line 185
    move-object v10, v8

    .line 186
    sget-wide v8, Lla/G1;->a:J

    .line 187
    .line 188
    and-int/lit8 v11, v2, 0xe

    .line 189
    .line 190
    or-int/lit16 v11, v11, 0x180

    .line 191
    .line 192
    const/16 v24, 0x0

    .line 193
    .line 194
    const/16 v25, 0x0

    .line 195
    .line 196
    const/4 v7, 0x0

    .line 197
    move-object v6, v10

    .line 198
    move/from16 v28, v11

    .line 199
    .line 200
    const-wide/16 v10, 0x0

    .line 201
    .line 202
    const/4 v12, 0x0

    .line 203
    const/4 v13, 0x0

    .line 204
    const/4 v14, 0x0

    .line 205
    const-wide/16 v15, 0x0

    .line 206
    .line 207
    const/16 v17, 0x0

    .line 208
    .line 209
    const/16 v18, 0x0

    .line 210
    .line 211
    const-wide/16 v19, 0x0

    .line 212
    .line 213
    const/16 v21, 0x0

    .line 214
    .line 215
    const/16 v22, 0x0

    .line 216
    .line 217
    const/16 v23, 0x0

    .line 218
    .line 219
    const/16 v29, 0x0

    .line 220
    .line 221
    const v30, 0x1fffa

    .line 222
    .line 223
    .line 224
    move-object/from16 v27, v0

    .line 225
    .line 226
    move-object v0, v6

    .line 227
    move-object v6, v1

    .line 228
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 229
    .line 230
    .line 231
    move-object/from16 v1, v27

    .line 232
    .line 233
    const/16 v6, 0x8

    .line 234
    .line 235
    int-to-float v6, v6

    .line 236
    invoke-static {v4, v6}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    invoke-static {v7, v1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v1, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    check-cast v0, Lbc/g;

    .line 248
    .line 249
    iget-object v0, v0, Lbc/g;->p:Lg8/a;

    .line 250
    .line 251
    invoke-virtual {v0, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 252
    .line 253
    .line 254
    move-result-object v23

    .line 255
    shr-int/lit8 v0, v2, 0x3

    .line 256
    .line 257
    and-int/lit8 v0, v0, 0xe

    .line 258
    .line 259
    and-int/lit16 v2, v2, 0x380

    .line 260
    .line 261
    or-int v25, v0, v2

    .line 262
    .line 263
    const/16 v21, 0x0

    .line 264
    .line 265
    const/16 v22, 0x0

    .line 266
    .line 267
    const/4 v7, 0x0

    .line 268
    const-wide/16 v10, 0x0

    .line 269
    .line 270
    const-wide/16 v12, 0x0

    .line 271
    .line 272
    const/4 v14, 0x0

    .line 273
    const-wide/16 v15, 0x0

    .line 274
    .line 275
    const/16 v17, 0x0

    .line 276
    .line 277
    const/16 v18, 0x0

    .line 278
    .line 279
    const/16 v19, 0x0

    .line 280
    .line 281
    const/16 v20, 0x0

    .line 282
    .line 283
    const/16 v26, 0x0

    .line 284
    .line 285
    const v27, 0x3fffa

    .line 286
    .line 287
    .line 288
    move-wide/from16 v8, p2

    .line 289
    .line 290
    move-object/from16 v24, v1

    .line 291
    .line 292
    move v0, v6

    .line 293
    move-object v6, v3

    .line 294
    invoke-static/range {v6 .. v27}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 295
    .line 296
    .line 297
    invoke-static {v4, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-static {v0, v1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 302
    .line 303
    .line 304
    const/4 v0, 0x1

    .line 305
    invoke-virtual {v1, v0}, Lz0/q;->Y(Z)V

    .line 306
    .line 307
    .line 308
    :goto_7
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    .line 309
    .line 310
    .line 311
    move-result-object v6

    .line 312
    if-eqz v6, :cond_9

    .line 313
    .line 314
    new-instance v0, Lla/Z0;

    .line 315
    .line 316
    move-object/from16 v1, p0

    .line 317
    .line 318
    move-object/from16 v2, p1

    .line 319
    .line 320
    move-wide/from16 v3, p2

    .line 321
    .line 322
    invoke-direct/range {v0 .. v5}, Lla/Z0;-><init>(Ljava/lang/String;Lz1/c;JI)V

    .line 323
    .line 324
    .line 325
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 326
    .line 327
    :cond_9
    return-void
.end method

.method public static final g(ILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V
    .locals 29

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    const v4, -0x800e782

    .line 8
    .line 9
    .line 10
    move-object/from16 v5, p4

    .line 11
    .line 12
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-virtual {v4, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    const/4 v5, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v5, 0x2

    .line 25
    :goto_0
    or-int v5, p0, v5

    .line 26
    .line 27
    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-eqz v6, :cond_1

    .line 32
    .line 33
    const/16 v6, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v6, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v5, v6

    .line 39
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_2

    .line 44
    .line 45
    const/16 v6, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v6, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v5, v6

    .line 51
    and-int/lit16 v6, v5, 0x93

    .line 52
    .line 53
    const/16 v7, 0x92

    .line 54
    .line 55
    if-ne v6, v7, :cond_4

    .line 56
    .line 57
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-nez v6, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 65
    .line 66
    .line 67
    move-object v0, v2

    .line 68
    move-object v2, v3

    .line 69
    move-object v3, v4

    .line 70
    goto/16 :goto_5

    .line 71
    .line 72
    :cond_4
    :goto_3
    sget-object v6, LS/e;->c:LS/e$l;

    .line 73
    .line 74
    sget-object v7, LO0/c$a;->m:LO0/e$a;

    .line 75
    .line 76
    const/4 v8, 0x0

    .line 77
    invoke-static {v6, v7, v4, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    iget-wide v7, v4, Lz0/q;->T:J

    .line 82
    .line 83
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 96
    .line 97
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 101
    .line 102
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 103
    .line 104
    .line 105
    iget-boolean v11, v4, Lz0/q;->S:Z

    .line 106
    .line 107
    if-eqz v11, :cond_5

    .line 108
    .line 109
    invoke-virtual {v4, v10}, Lz0/q;->H(Loi/a;)V

    .line 110
    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_5
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 114
    .line 115
    .line 116
    :goto_4
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 117
    .line 118
    invoke-static {v6, v10, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 119
    .line 120
    .line 121
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 122
    .line 123
    invoke-static {v8, v6, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 124
    .line 125
    .line 126
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 131
    .line 132
    invoke-static {v4, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 133
    .line 134
    .line 135
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 136
    .line 137
    invoke-static {v4, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 138
    .line 139
    .line 140
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 141
    .line 142
    invoke-static {v9, v6, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 143
    .line 144
    .line 145
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 146
    .line 147
    invoke-virtual {v4, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    check-cast v7, Lbc/g;

    .line 152
    .line 153
    iget-object v7, v7, Lbc/g;->H:Lg8/a;

    .line 154
    .line 155
    invoke-virtual {v7, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 156
    .line 157
    .line 158
    move-result-object v22

    .line 159
    move-object/from16 v23, v4

    .line 160
    .line 161
    move v7, v5

    .line 162
    sget-wide v4, Lla/G1;->b:J

    .line 163
    .line 164
    and-int/lit8 v8, v7, 0xe

    .line 165
    .line 166
    or-int/lit16 v8, v8, 0x180

    .line 167
    .line 168
    const/16 v20, 0x0

    .line 169
    .line 170
    const/16 v21, 0x0

    .line 171
    .line 172
    const/4 v3, 0x0

    .line 173
    move-object v10, v6

    .line 174
    move v9, v7

    .line 175
    const-wide/16 v6, 0x0

    .line 176
    .line 177
    move/from16 v24, v8

    .line 178
    .line 179
    const/4 v8, 0x0

    .line 180
    move v11, v9

    .line 181
    const/4 v9, 0x0

    .line 182
    move-object v12, v10

    .line 183
    const/4 v10, 0x0

    .line 184
    move v13, v11

    .line 185
    move-object v14, v12

    .line 186
    const-wide/16 v11, 0x0

    .line 187
    .line 188
    move v15, v13

    .line 189
    const/4 v13, 0x0

    .line 190
    move-object/from16 v16, v14

    .line 191
    .line 192
    const/4 v14, 0x0

    .line 193
    move/from16 v17, v15

    .line 194
    .line 195
    move-object/from16 v18, v16

    .line 196
    .line 197
    const-wide/16 v15, 0x0

    .line 198
    .line 199
    move/from16 v19, v17

    .line 200
    .line 201
    const/16 v17, 0x0

    .line 202
    .line 203
    move-object/from16 v25, v18

    .line 204
    .line 205
    const/16 v18, 0x0

    .line 206
    .line 207
    move/from16 v26, v19

    .line 208
    .line 209
    const/16 v19, 0x0

    .line 210
    .line 211
    move-object/from16 v27, v25

    .line 212
    .line 213
    const/16 v25, 0x0

    .line 214
    .line 215
    move/from16 v28, v26

    .line 216
    .line 217
    const v26, 0x1fffa

    .line 218
    .line 219
    .line 220
    move-object/from16 v0, v27

    .line 221
    .line 222
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 223
    .line 224
    .line 225
    move-object/from16 v2, v23

    .line 226
    .line 227
    invoke-virtual {v2, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    check-cast v0, Lbc/g;

    .line 232
    .line 233
    iget-object v0, v0, Lbc/g;->o:Lg8/a;

    .line 234
    .line 235
    invoke-virtual {v0, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 236
    .line 237
    .line 238
    move-result-object v22

    .line 239
    sget-wide v4, Lla/G1;->a:J

    .line 240
    .line 241
    shr-int/lit8 v0, v28, 0x3

    .line 242
    .line 243
    and-int/lit8 v0, v0, 0xe

    .line 244
    .line 245
    or-int/lit16 v0, v0, 0x180

    .line 246
    .line 247
    const/16 v20, 0x0

    .line 248
    .line 249
    const/16 v21, 0x0

    .line 250
    .line 251
    const/4 v3, 0x0

    .line 252
    const-wide/16 v6, 0x0

    .line 253
    .line 254
    const/4 v8, 0x0

    .line 255
    const/4 v9, 0x0

    .line 256
    const/4 v10, 0x0

    .line 257
    const-wide/16 v11, 0x0

    .line 258
    .line 259
    const/4 v13, 0x0

    .line 260
    const/4 v14, 0x0

    .line 261
    const-wide/16 v15, 0x0

    .line 262
    .line 263
    const/16 v17, 0x0

    .line 264
    .line 265
    const/16 v18, 0x0

    .line 266
    .line 267
    const/16 v19, 0x0

    .line 268
    .line 269
    const/16 v25, 0x0

    .line 270
    .line 271
    const v26, 0x1fffa

    .line 272
    .line 273
    .line 274
    move/from16 v24, v0

    .line 275
    .line 276
    move-object/from16 v23, v2

    .line 277
    .line 278
    move-object/from16 v0, p2

    .line 279
    .line 280
    move-object/from16 v2, p3

    .line 281
    .line 282
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 283
    .line 284
    .line 285
    move-object/from16 v3, v23

    .line 286
    .line 287
    const/4 v4, 0x1

    .line 288
    invoke-virtual {v3, v4}, Lz0/q;->Y(Z)V

    .line 289
    .line 290
    .line 291
    :goto_5
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    if-eqz v3, :cond_6

    .line 296
    .line 297
    new-instance v4, Lla/Y0;

    .line 298
    .line 299
    move/from16 v5, p0

    .line 300
    .line 301
    invoke-direct {v4, v5, v1, v0, v2}, Lla/Y0;-><init>(ILO0/i;Ljava/lang/String;Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 305
    .line 306
    :cond_6
    return-void
.end method
