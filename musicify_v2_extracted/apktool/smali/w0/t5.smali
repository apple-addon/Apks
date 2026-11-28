.class public final Lw0/t5;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:LI/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/j0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Ly0/Q;->p:F

    .line 2
    .line 3
    sput v0, Lw0/t5;->a:F

    .line 4
    .line 5
    sget v1, Ly0/Q;->z:F

    .line 6
    .line 7
    sput v1, Lw0/t5;->b:F

    .line 8
    .line 9
    sget v1, Ly0/Q;->w:F

    .line 10
    .line 11
    sput v1, Lw0/t5;->c:F

    .line 12
    .line 13
    sget v1, Ly0/Q;->t:F

    .line 14
    .line 15
    sput v1, Lw0/t5;->d:F

    .line 16
    .line 17
    sub-float/2addr v1, v0

    .line 18
    const/4 v0, 0x2

    .line 19
    int-to-float v0, v0

    .line 20
    div-float/2addr v1, v0

    .line 21
    sput v1, Lw0/t5;->e:F

    .line 22
    .line 23
    new-instance v0, LI/j0;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-direct {v0, v1}, LI/j0;-><init>(I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lw0/t5;->f:LI/j0;

    .line 30
    .line 31
    return-void
.end method

.method public static final a(ZLoi/l;LO0/i;ZLw0/p5;Lz0/n;II)V
    .locals 50

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move/from16 v6, p6

    .line 4
    .line 5
    const/16 v0, 0x10

    .line 6
    .line 7
    const/4 v1, 0x4

    .line 8
    const/4 v3, 0x1

    .line 9
    const/16 v4, 0x20

    .line 10
    .line 11
    const v5, -0xfb23c9f

    .line 12
    .line 13
    .line 14
    move-object/from16 v7, p5

    .line 15
    .line 16
    invoke-interface {v7, v5}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v13

    .line 20
    and-int/lit8 v5, v6, 0x6

    .line 21
    .line 22
    move/from16 v8, p0

    .line 23
    .line 24
    if-nez v5, :cond_1

    .line 25
    .line 26
    invoke-virtual {v13, v8}, Lz0/q;->c(Z)Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    move v5, v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v5, 0x2

    .line 35
    :goto_0
    or-int/2addr v5, v6

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v5, v6

    .line 38
    :goto_1
    and-int/lit8 v9, v6, 0x30

    .line 39
    .line 40
    if-nez v9, :cond_3

    .line 41
    .line 42
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v9

    .line 46
    if-eqz v9, :cond_2

    .line 47
    .line 48
    move v9, v4

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move v9, v0

    .line 51
    :goto_2
    or-int/2addr v5, v9

    .line 52
    :cond_3
    and-int/lit8 v1, p7, 0x4

    .line 53
    .line 54
    if-eqz v1, :cond_5

    .line 55
    .line 56
    or-int/lit16 v5, v5, 0x180

    .line 57
    .line 58
    :cond_4
    move-object/from16 v9, p2

    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_5
    and-int/lit16 v9, v6, 0x180

    .line 62
    .line 63
    if-nez v9, :cond_4

    .line 64
    .line 65
    move-object/from16 v9, p2

    .line 66
    .line 67
    invoke-virtual {v13, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v10

    .line 71
    if-eqz v10, :cond_6

    .line 72
    .line 73
    const/16 v10, 0x100

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_6
    const/16 v10, 0x80

    .line 77
    .line 78
    :goto_3
    or-int/2addr v5, v10

    .line 79
    :goto_4
    or-int/lit16 v10, v5, 0xc00

    .line 80
    .line 81
    and-int/lit8 v0, p7, 0x10

    .line 82
    .line 83
    if-eqz v0, :cond_8

    .line 84
    .line 85
    or-int/lit16 v10, v5, 0x6c00

    .line 86
    .line 87
    :cond_7
    move/from16 v5, p3

    .line 88
    .line 89
    goto :goto_6

    .line 90
    :cond_8
    and-int/lit16 v5, v6, 0x6000

    .line 91
    .line 92
    if-nez v5, :cond_7

    .line 93
    .line 94
    move/from16 v5, p3

    .line 95
    .line 96
    invoke-virtual {v13, v5}, Lz0/q;->c(Z)Z

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    if-eqz v11, :cond_9

    .line 101
    .line 102
    const/16 v11, 0x4000

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_9
    const/16 v11, 0x2000

    .line 106
    .line 107
    :goto_5
    or-int/2addr v10, v11

    .line 108
    :goto_6
    const/high16 v11, 0x30000

    .line 109
    .line 110
    and-int/2addr v11, v6

    .line 111
    if-nez v11, :cond_c

    .line 112
    .line 113
    and-int/lit8 v11, p7, 0x20

    .line 114
    .line 115
    if-nez v11, :cond_a

    .line 116
    .line 117
    move-object/from16 v11, p4

    .line 118
    .line 119
    invoke-virtual {v13, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v12

    .line 123
    if-eqz v12, :cond_b

    .line 124
    .line 125
    const/high16 v12, 0x20000

    .line 126
    .line 127
    goto :goto_7

    .line 128
    :cond_a
    move-object/from16 v11, p4

    .line 129
    .line 130
    :cond_b
    const/high16 v12, 0x10000

    .line 131
    .line 132
    :goto_7
    or-int/2addr v10, v12

    .line 133
    goto :goto_8

    .line 134
    :cond_c
    move-object/from16 v11, p4

    .line 135
    .line 136
    :goto_8
    const/high16 v12, 0x180000

    .line 137
    .line 138
    or-int/2addr v10, v12

    .line 139
    const v12, 0x92493

    .line 140
    .line 141
    .line 142
    and-int/2addr v12, v10

    .line 143
    const v14, 0x92492

    .line 144
    .line 145
    .line 146
    const/4 v15, 0x0

    .line 147
    if-eq v12, v14, :cond_d

    .line 148
    .line 149
    move v12, v3

    .line 150
    goto :goto_9

    .line 151
    :cond_d
    move v12, v15

    .line 152
    :goto_9
    and-int/lit8 v14, v10, 0x1

    .line 153
    .line 154
    invoke-virtual {v13, v14, v12}, Lz0/q;->s(IZ)Z

    .line 155
    .line 156
    .line 157
    move-result v12

    .line 158
    if-eqz v12, :cond_17

    .line 159
    .line 160
    invoke-virtual {v13}, Lz0/q;->z0()V

    .line 161
    .line 162
    .line 163
    and-int/lit8 v12, v6, 0x1

    .line 164
    .line 165
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 166
    .line 167
    const v16, -0x70001

    .line 168
    .line 169
    .line 170
    if-eqz v12, :cond_10

    .line 171
    .line 172
    invoke-virtual {v13}, Lz0/q;->g0()Z

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    if-eqz v12, :cond_e

    .line 177
    .line 178
    goto :goto_a

    .line 179
    :cond_e
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 180
    .line 181
    .line 182
    and-int/lit8 v0, p7, 0x20

    .line 183
    .line 184
    if-eqz v0, :cond_f

    .line 185
    .line 186
    and-int v10, v10, v16

    .line 187
    .line 188
    :cond_f
    move-object v7, v11

    .line 189
    move v11, v10

    .line 190
    move-object v10, v7

    .line 191
    move-object v7, v9

    .line 192
    move v9, v5

    .line 193
    goto/16 :goto_c

    .line 194
    .line 195
    :cond_10
    :goto_a
    if-eqz v1, :cond_11

    .line 196
    .line 197
    move-object v9, v14

    .line 198
    :cond_11
    if-eqz v0, :cond_12

    .line 199
    .line 200
    goto :goto_b

    .line 201
    :cond_12
    move v3, v5

    .line 202
    :goto_b
    and-int/lit8 v0, p7, 0x20

    .line 203
    .line 204
    if-eqz v0, :cond_14

    .line 205
    .line 206
    sget-object v0, Lw0/q0;->a:Lz0/E1;

    .line 207
    .line 208
    invoke-virtual {v13, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    check-cast v0, Lw0/o0;

    .line 213
    .line 214
    iget-object v1, v0, Lw0/o0;->j0:Lw0/p5;

    .line 215
    .line 216
    if-nez v1, :cond_13

    .line 217
    .line 218
    new-instance v17, Lw0/p5;

    .line 219
    .line 220
    sget-object v1, Ly0/Q;->o:Ly0/m;

    .line 221
    .line 222
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 223
    .line 224
    .line 225
    move-result-wide v18

    .line 226
    sget-object v1, Ly0/Q;->r:Ly0/m;

    .line 227
    .line 228
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 229
    .line 230
    .line 231
    move-result-wide v20

    .line 232
    sget-wide v22, LV0/y;->h:J

    .line 233
    .line 234
    sget-object v1, Ly0/Q;->q:Ly0/m;

    .line 235
    .line 236
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 237
    .line 238
    .line 239
    move-result-wide v24

    .line 240
    sget-object v1, Ly0/Q;->y:Ly0/m;

    .line 241
    .line 242
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 243
    .line 244
    .line 245
    move-result-wide v26

    .line 246
    sget-object v1, Ly0/Q;->B:Ly0/m;

    .line 247
    .line 248
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 249
    .line 250
    .line 251
    move-result-wide v28

    .line 252
    sget-object v1, Ly0/Q;->x:Ly0/m;

    .line 253
    .line 254
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 255
    .line 256
    .line 257
    move-result-wide v30

    .line 258
    sget-object v1, Ly0/Q;->A:Ly0/m;

    .line 259
    .line 260
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 261
    .line 262
    .line 263
    move-result-wide v32

    .line 264
    sget-object v1, Ly0/Q;->a:Ly0/m;

    .line 265
    .line 266
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 267
    .line 268
    .line 269
    move-result-wide v4

    .line 270
    sget v1, Ly0/Q;->b:F

    .line 271
    .line 272
    invoke-static {v4, v5, v1}, LV0/y;->b(JF)J

    .line 273
    .line 274
    .line 275
    move-result-wide v4

    .line 276
    iget-wide v11, v0, Lw0/o0;->p:J

    .line 277
    .line 278
    invoke-static {v4, v5, v11, v12}, LF3/m;->A(JJ)J

    .line 279
    .line 280
    .line 281
    move-result-wide v34

    .line 282
    sget-object v1, Ly0/Q;->e:Ly0/m;

    .line 283
    .line 284
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 285
    .line 286
    .line 287
    move-result-wide v4

    .line 288
    sget v1, Ly0/Q;->f:F

    .line 289
    .line 290
    invoke-static {v4, v5, v1}, LV0/y;->b(JF)J

    .line 291
    .line 292
    .line 293
    move-result-wide v4

    .line 294
    invoke-static {v4, v5, v11, v12}, LF3/m;->A(JJ)J

    .line 295
    .line 296
    .line 297
    move-result-wide v36

    .line 298
    sget-object v4, Ly0/Q;->c:Ly0/m;

    .line 299
    .line 300
    invoke-static {v0, v4}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 301
    .line 302
    .line 303
    move-result-wide v4

    .line 304
    sget v7, Ly0/Q;->d:F

    .line 305
    .line 306
    invoke-static {v4, v5, v7}, LV0/y;->b(JF)J

    .line 307
    .line 308
    .line 309
    move-result-wide v4

    .line 310
    invoke-static {v4, v5, v11, v12}, LF3/m;->A(JJ)J

    .line 311
    .line 312
    .line 313
    move-result-wide v40

    .line 314
    sget-object v4, Ly0/Q;->g:Ly0/m;

    .line 315
    .line 316
    invoke-static {v0, v4}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 317
    .line 318
    .line 319
    move-result-wide v4

    .line 320
    sget v7, Ly0/Q;->h:F

    .line 321
    .line 322
    invoke-static {v4, v5, v7}, LV0/y;->b(JF)J

    .line 323
    .line 324
    .line 325
    move-result-wide v4

    .line 326
    invoke-static {v4, v5, v11, v12}, LF3/m;->A(JJ)J

    .line 327
    .line 328
    .line 329
    move-result-wide v42

    .line 330
    sget-object v4, Ly0/Q;->k:Ly0/m;

    .line 331
    .line 332
    invoke-static {v0, v4}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 333
    .line 334
    .line 335
    move-result-wide v4

    .line 336
    invoke-static {v4, v5, v1}, LV0/y;->b(JF)J

    .line 337
    .line 338
    .line 339
    move-result-wide v4

    .line 340
    invoke-static {v4, v5, v11, v12}, LF3/m;->A(JJ)J

    .line 341
    .line 342
    .line 343
    move-result-wide v44

    .line 344
    sget-object v4, Ly0/Q;->l:Ly0/m;

    .line 345
    .line 346
    invoke-static {v0, v4}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 347
    .line 348
    .line 349
    move-result-wide v4

    .line 350
    invoke-static {v4, v5, v1}, LV0/y;->b(JF)J

    .line 351
    .line 352
    .line 353
    move-result-wide v4

    .line 354
    invoke-static {v4, v5, v11, v12}, LF3/m;->A(JJ)J

    .line 355
    .line 356
    .line 357
    move-result-wide v46

    .line 358
    sget-object v1, Ly0/Q;->i:Ly0/m;

    .line 359
    .line 360
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 361
    .line 362
    .line 363
    move-result-wide v4

    .line 364
    sget v1, Ly0/Q;->j:F

    .line 365
    .line 366
    invoke-static {v4, v5, v1}, LV0/y;->b(JF)J

    .line 367
    .line 368
    .line 369
    move-result-wide v4

    .line 370
    invoke-static {v4, v5, v11, v12}, LF3/m;->A(JJ)J

    .line 371
    .line 372
    .line 373
    move-result-wide v48

    .line 374
    move-wide/from16 v38, v22

    .line 375
    .line 376
    invoke-direct/range {v17 .. v49}, Lw0/p5;-><init>(JJJJJJJJJJJJJJJJ)V

    .line 377
    .line 378
    .line 379
    move-object/from16 v1, v17

    .line 380
    .line 381
    iput-object v1, v0, Lw0/o0;->j0:Lw0/p5;

    .line 382
    .line 383
    :cond_13
    and-int v10, v10, v16

    .line 384
    .line 385
    move-object v11, v1

    .line 386
    :cond_14
    move-object v7, v11

    .line 387
    move v11, v10

    .line 388
    move-object v10, v7

    .line 389
    move-object v7, v9

    .line 390
    move v9, v3

    .line 391
    :goto_c
    invoke-virtual {v13}, Lz0/q;->Z()V

    .line 392
    .line 393
    .line 394
    const v0, 0x696ac19a

    .line 395
    .line 396
    .line 397
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 405
    .line 406
    if-ne v0, v1, :cond_15

    .line 407
    .line 408
    invoke-static {v13}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    :cond_15
    check-cast v0, LQ/k;

    .line 413
    .line 414
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 415
    .line 416
    .line 417
    if-eqz v2, :cond_16

    .line 418
    .line 419
    sget-object v1, Lw0/W1;->a:Lm1/o;

    .line 420
    .line 421
    move-object v2, v0

    .line 422
    sget-object v0, Lw0/k2;->a:Lw0/k2;

    .line 423
    .line 424
    new-instance v4, Lw1/l;

    .line 425
    .line 426
    const/4 v12, 0x2

    .line 427
    invoke-direct {v4, v12}, Lw1/l;-><init>(I)V

    .line 428
    .line 429
    .line 430
    move-object/from16 v5, p1

    .line 431
    .line 432
    move v1, v8

    .line 433
    move v3, v9

    .line 434
    invoke-static/range {v0 .. v5}, LZ/g;->a(Lw0/k2;ZLQ/k;ZLw1/l;Loi/l;)LO0/i;

    .line 435
    .line 436
    .line 437
    move-result-object v14

    .line 438
    move v9, v3

    .line 439
    goto :goto_d

    .line 440
    :cond_16
    move-object v2, v0

    .line 441
    const/4 v12, 0x2

    .line 442
    :goto_d
    invoke-interface {v7, v14}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    sget-object v1, LO0/c$a;->e:LO0/e;

    .line 447
    .line 448
    invoke-static {v0, v1, v12}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    sget v1, Lw0/t5;->c:F

    .line 453
    .line 454
    sget v3, Lw0/t5;->d:F

    .line 455
    .line 456
    invoke-static {v0, v1, v3}, LS/f1;->l(LO0/i;FF)LO0/i;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    sget-object v1, Ly0/Q;->m:Ly0/J;

    .line 461
    .line 462
    invoke-static {v1, v13}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 463
    .line 464
    .line 465
    move-result-object v12

    .line 466
    shl-int/lit8 v1, v11, 0x3

    .line 467
    .line 468
    and-int/lit8 v3, v1, 0x70

    .line 469
    .line 470
    shr-int/lit8 v4, v11, 0x6

    .line 471
    .line 472
    and-int/lit16 v5, v4, 0x380

    .line 473
    .line 474
    or-int/2addr v3, v5

    .line 475
    and-int/lit16 v4, v4, 0x1c00

    .line 476
    .line 477
    or-int/2addr v3, v4

    .line 478
    const v4, 0xe000

    .line 479
    .line 480
    .line 481
    and-int/2addr v1, v4

    .line 482
    or-int v14, v3, v1

    .line 483
    .line 484
    move-object v8, v7

    .line 485
    move-object v7, v0

    .line 486
    move-object v0, v8

    .line 487
    move/from16 v8, p0

    .line 488
    .line 489
    move-object v11, v2

    .line 490
    invoke-static/range {v7 .. v14}, Lw0/t5;->b(LO0/i;ZZLw0/p5;LQ/k;LV0/f0;Lz0/n;I)V

    .line 491
    .line 492
    .line 493
    move-object v3, v0

    .line 494
    move v4, v9

    .line 495
    move-object v5, v10

    .line 496
    goto :goto_e

    .line 497
    :cond_17
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 498
    .line 499
    .line 500
    move v4, v5

    .line 501
    move-object v3, v9

    .line 502
    move-object v5, v11

    .line 503
    :goto_e
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 504
    .line 505
    .line 506
    move-result-object v8

    .line 507
    if-eqz v8, :cond_18

    .line 508
    .line 509
    new-instance v0, Lw0/r5;

    .line 510
    .line 511
    move/from16 v1, p0

    .line 512
    .line 513
    move-object/from16 v2, p1

    .line 514
    .line 515
    move/from16 v7, p7

    .line 516
    .line 517
    invoke-direct/range {v0 .. v7}, Lw0/r5;-><init>(ZLoi/l;LO0/i;ZLw0/p5;II)V

    .line 518
    .line 519
    .line 520
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 521
    .line 522
    :cond_18
    return-void
.end method

.method public static final b(LO0/i;ZZLw0/p5;LQ/k;LV0/f0;Lz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move-object/from16 v6, p5

    .line 12
    .line 13
    move/from16 v7, p7

    .line 14
    .line 15
    const v0, -0x27fd625d

    .line 16
    .line 17
    .line 18
    move-object/from16 v8, p6

    .line 19
    .line 20
    invoke-interface {v8, v0}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    and-int/lit8 v8, v7, 0x6

    .line 25
    .line 26
    if-nez v8, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v8

    .line 32
    if-eqz v8, :cond_0

    .line 33
    .line 34
    const/4 v8, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v8, 0x2

    .line 37
    :goto_0
    or-int/2addr v8, v7

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v8, v7

    .line 40
    :goto_1
    and-int/lit8 v11, v7, 0x30

    .line 41
    .line 42
    if-nez v11, :cond_3

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Lz0/q;->c(Z)Z

    .line 45
    .line 46
    .line 47
    move-result v11

    .line 48
    if-eqz v11, :cond_2

    .line 49
    .line 50
    const/16 v11, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v11, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v8, v11

    .line 56
    :cond_3
    and-int/lit16 v11, v7, 0x180

    .line 57
    .line 58
    if-nez v11, :cond_5

    .line 59
    .line 60
    invoke-virtual {v0, v3}, Lz0/q;->c(Z)Z

    .line 61
    .line 62
    .line 63
    move-result v11

    .line 64
    if-eqz v11, :cond_4

    .line 65
    .line 66
    const/16 v11, 0x100

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v11, 0x80

    .line 70
    .line 71
    :goto_3
    or-int/2addr v8, v11

    .line 72
    :cond_5
    and-int/lit16 v11, v7, 0xc00

    .line 73
    .line 74
    if-nez v11, :cond_7

    .line 75
    .line 76
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v11

    .line 80
    if-eqz v11, :cond_6

    .line 81
    .line 82
    const/16 v11, 0x800

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_6
    const/16 v11, 0x400

    .line 86
    .line 87
    :goto_4
    or-int/2addr v8, v11

    .line 88
    :cond_7
    and-int/lit16 v11, v7, 0x6000

    .line 89
    .line 90
    if-nez v11, :cond_9

    .line 91
    .line 92
    const/4 v11, 0x0

    .line 93
    invoke-virtual {v0, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v11

    .line 97
    if-eqz v11, :cond_8

    .line 98
    .line 99
    const/16 v11, 0x4000

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_8
    const/16 v11, 0x2000

    .line 103
    .line 104
    :goto_5
    or-int/2addr v8, v11

    .line 105
    :cond_9
    const/high16 v11, 0x30000

    .line 106
    .line 107
    and-int/2addr v11, v7

    .line 108
    if-nez v11, :cond_b

    .line 109
    .line 110
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v11

    .line 114
    if-eqz v11, :cond_a

    .line 115
    .line 116
    const/high16 v11, 0x20000

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_a
    const/high16 v11, 0x10000

    .line 120
    .line 121
    :goto_6
    or-int/2addr v8, v11

    .line 122
    :cond_b
    const/high16 v11, 0x180000

    .line 123
    .line 124
    and-int/2addr v11, v7

    .line 125
    if-nez v11, :cond_d

    .line 126
    .line 127
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v11

    .line 131
    if-eqz v11, :cond_c

    .line 132
    .line 133
    const/high16 v11, 0x100000

    .line 134
    .line 135
    goto :goto_7

    .line 136
    :cond_c
    const/high16 v11, 0x80000

    .line 137
    .line 138
    :goto_7
    or-int/2addr v8, v11

    .line 139
    :cond_d
    const v11, 0x92493

    .line 140
    .line 141
    .line 142
    and-int/2addr v11, v8

    .line 143
    const v12, 0x92492

    .line 144
    .line 145
    .line 146
    const/4 v14, 0x1

    .line 147
    if-eq v11, v12, :cond_e

    .line 148
    .line 149
    move v11, v14

    .line 150
    goto :goto_8

    .line 151
    :cond_e
    const/4 v11, 0x0

    .line 152
    :goto_8
    and-int/2addr v8, v14

    .line 153
    invoke-virtual {v0, v8, v11}, Lz0/q;->s(IZ)Z

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    if-eqz v8, :cond_1e

    .line 158
    .line 159
    if-eqz v3, :cond_10

    .line 160
    .line 161
    if-eqz v2, :cond_f

    .line 162
    .line 163
    iget-wide v11, v4, Lw0/p5;->b:J

    .line 164
    .line 165
    goto :goto_9

    .line 166
    :cond_f
    iget-wide v11, v4, Lw0/p5;->f:J

    .line 167
    .line 168
    goto :goto_9

    .line 169
    :cond_10
    if-eqz v2, :cond_11

    .line 170
    .line 171
    iget-wide v11, v4, Lw0/p5;->j:J

    .line 172
    .line 173
    goto :goto_9

    .line 174
    :cond_11
    iget-wide v11, v4, Lw0/p5;->n:J

    .line 175
    .line 176
    :goto_9
    if-eqz v3, :cond_13

    .line 177
    .line 178
    if-eqz v2, :cond_12

    .line 179
    .line 180
    iget-wide v14, v4, Lw0/p5;->a:J

    .line 181
    .line 182
    goto :goto_a

    .line 183
    :cond_12
    iget-wide v14, v4, Lw0/p5;->e:J

    .line 184
    .line 185
    goto :goto_a

    .line 186
    :cond_13
    if-eqz v2, :cond_14

    .line 187
    .line 188
    iget-wide v14, v4, Lw0/p5;->i:J

    .line 189
    .line 190
    goto :goto_a

    .line 191
    :cond_14
    iget-wide v14, v4, Lw0/p5;->m:J

    .line 192
    .line 193
    :goto_a
    sget-object v8, Ly0/Q;->v:Ly0/J;

    .line 194
    .line 195
    invoke-static {v8, v0}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    sget v9, Ly0/Q;->u:F

    .line 200
    .line 201
    if-eqz v3, :cond_16

    .line 202
    .line 203
    if-eqz v2, :cond_15

    .line 204
    .line 205
    move-wide/from16 v16, v14

    .line 206
    .line 207
    iget-wide v13, v4, Lw0/p5;->c:J

    .line 208
    .line 209
    goto :goto_b

    .line 210
    :cond_15
    move-wide/from16 v16, v14

    .line 211
    .line 212
    iget-wide v13, v4, Lw0/p5;->g:J

    .line 213
    .line 214
    goto :goto_b

    .line 215
    :cond_16
    move-wide/from16 v16, v14

    .line 216
    .line 217
    if-eqz v2, :cond_17

    .line 218
    .line 219
    iget-wide v13, v4, Lw0/p5;->k:J

    .line 220
    .line 221
    goto :goto_b

    .line 222
    :cond_17
    iget-wide v13, v4, Lw0/p5;->o:J

    .line 223
    .line 224
    :goto_b
    invoke-static {v9, v13, v14, v1, v8}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 225
    .line 226
    .line 227
    move-result-object v9

    .line 228
    invoke-static {v9, v11, v12, v8}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 229
    .line 230
    .line 231
    move-result-object v8

    .line 232
    sget-object v9, LO0/c$a;->a:LO0/e;

    .line 233
    .line 234
    const/4 v11, 0x0

    .line 235
    invoke-static {v9, v11}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 236
    .line 237
    .line 238
    move-result-object v9

    .line 239
    invoke-interface {v0}, Lz0/n;->K()I

    .line 240
    .line 241
    .line 242
    move-result v11

    .line 243
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 244
    .line 245
    .line 246
    move-result-object v12

    .line 247
    invoke-static {v8, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 248
    .line 249
    .line 250
    move-result-object v8

    .line 251
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 252
    .line 253
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    .line 255
    .line 256
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 257
    .line 258
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 259
    .line 260
    .line 261
    iget-boolean v14, v0, Lz0/q;->S:Z

    .line 262
    .line 263
    if-eqz v14, :cond_18

    .line 264
    .line 265
    invoke-virtual {v0, v13}, Lz0/q;->H(Loi/a;)V

    .line 266
    .line 267
    .line 268
    goto :goto_c

    .line 269
    :cond_18
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 270
    .line 271
    .line 272
    :goto_c
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 273
    .line 274
    invoke-static {v9, v14, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 275
    .line 276
    .line 277
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 278
    .line 279
    invoke-static {v12, v9, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 280
    .line 281
    .line 282
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 283
    .line 284
    iget-boolean v15, v0, Lz0/q;->S:Z

    .line 285
    .line 286
    if-nez v15, :cond_19

    .line 287
    .line 288
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v15

    .line 292
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 293
    .line 294
    .line 295
    move-result-object v10

    .line 296
    invoke-static {v15, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v10

    .line 300
    if-nez v10, :cond_1a

    .line 301
    .line 302
    :cond_19
    invoke-static {v11, v0, v11, v12}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 303
    .line 304
    .line 305
    :cond_1a
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 306
    .line 307
    invoke-static {v8, v10, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 308
    .line 309
    .line 310
    sget-object v8, LS/q;->a:LS/q;

    .line 311
    .line 312
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 313
    .line 314
    sget-object v15, LO0/c$a;->d:LO0/e;

    .line 315
    .line 316
    invoke-virtual {v8, v11, v15}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 317
    .line 318
    .line 319
    move-result-object v8

    .line 320
    new-instance v11, Lw0/T5;

    .line 321
    .line 322
    sget-object v15, Ly0/A;->FastSpatial:Ly0/A;

    .line 323
    .line 324
    invoke-static {v15, v0}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 325
    .line 326
    .line 327
    move-result-object v15

    .line 328
    invoke-direct {v11, v5, v2, v15}, Lw0/T5;-><init>(LQ/k;ZLI/E;)V

    .line 329
    .line 330
    .line 331
    invoke-interface {v8, v11}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 332
    .line 333
    .line 334
    move-result-object v8

    .line 335
    sget v11, Ly0/Q;->s:F

    .line 336
    .line 337
    const/4 v15, 0x2

    .line 338
    int-to-float v15, v15

    .line 339
    div-float/2addr v11, v15

    .line 340
    const-wide/16 v1, 0x0

    .line 341
    .line 342
    const/4 v3, 0x0

    .line 343
    const/4 v15, 0x4

    .line 344
    invoke-static {v11, v15, v1, v2, v3}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    invoke-static {v8, v5, v1}, LK/E0;->a(LO0/i;LQ/k;LK/B0;)LO0/i;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    move-wide/from16 v3, v16

    .line 353
    .line 354
    invoke-static {v1, v3, v4, v6}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    sget-object v2, LO0/c$a;->e:LO0/e;

    .line 359
    .line 360
    const/4 v11, 0x0

    .line 361
    invoke-static {v2, v11}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    invoke-interface {v0}, Lz0/n;->K()I

    .line 366
    .line 367
    .line 368
    move-result v3

    .line 369
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 370
    .line 371
    .line 372
    move-result-object v4

    .line 373
    invoke-static {v1, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 378
    .line 379
    .line 380
    iget-boolean v8, v0, Lz0/q;->S:Z

    .line 381
    .line 382
    if-eqz v8, :cond_1b

    .line 383
    .line 384
    invoke-virtual {v0, v13}, Lz0/q;->H(Loi/a;)V

    .line 385
    .line 386
    .line 387
    goto :goto_d

    .line 388
    :cond_1b
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 389
    .line 390
    .line 391
    :goto_d
    invoke-static {v2, v14, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 392
    .line 393
    .line 394
    invoke-static {v4, v9, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 395
    .line 396
    .line 397
    iget-boolean v2, v0, Lz0/q;->S:Z

    .line 398
    .line 399
    if-nez v2, :cond_1c

    .line 400
    .line 401
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 406
    .line 407
    .line 408
    move-result-object v4

    .line 409
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v2

    .line 413
    if-nez v2, :cond_1d

    .line 414
    .line 415
    :cond_1c
    invoke-static {v3, v0, v3, v12}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 416
    .line 417
    .line 418
    :cond_1d
    invoke-static {v1, v10, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 419
    .line 420
    .line 421
    const v1, 0x49acf3f3

    .line 422
    .line 423
    .line 424
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 425
    .line 426
    .line 427
    const/4 v11, 0x0

    .line 428
    invoke-virtual {v0, v11}, Lz0/q;->Y(Z)V

    .line 429
    .line 430
    .line 431
    const/4 v1, 0x1

    .line 432
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 436
    .line 437
    .line 438
    goto :goto_e

    .line 439
    :cond_1e
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 440
    .line 441
    .line 442
    :goto_e
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 443
    .line 444
    .line 445
    move-result-object v8

    .line 446
    if-eqz v8, :cond_1f

    .line 447
    .line 448
    new-instance v0, Lw0/s5;

    .line 449
    .line 450
    move-object/from16 v1, p0

    .line 451
    .line 452
    move/from16 v2, p1

    .line 453
    .line 454
    move/from16 v3, p2

    .line 455
    .line 456
    move-object/from16 v4, p3

    .line 457
    .line 458
    invoke-direct/range {v0 .. v7}, Lw0/s5;-><init>(LO0/i;ZZLw0/p5;LQ/k;LV0/f0;I)V

    .line 459
    .line 460
    .line 461
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 462
    .line 463
    :cond_1f
    return-void
.end method
