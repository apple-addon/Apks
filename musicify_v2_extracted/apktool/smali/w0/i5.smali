.class public final Lw0/i5;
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
    .locals 2

    .line 1
    const/16 v0, 0x258

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lw0/i5;->a:F

    .line 5
    .line 6
    const/16 v0, 0x1e

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Lw0/i5;->b:F

    .line 10
    .line 11
    const/16 v0, 0x10

    .line 12
    .line 13
    int-to-float v0, v0

    .line 14
    sput v0, Lw0/i5;->c:F

    .line 15
    .line 16
    const/16 v0, 0x8

    .line 17
    .line 18
    int-to-float v0, v0

    .line 19
    sput v0, Lw0/i5;->d:F

    .line 20
    .line 21
    const/4 v1, 0x6

    .line 22
    int-to-float v1, v1

    .line 23
    sput v1, Lw0/i5;->e:F

    .line 24
    .line 25
    sput v0, Lw0/i5;->f:F

    .line 26
    .line 27
    return-void
.end method

.method public static final a(LH0/h;LH0/h;LH0/h;Lz1/X;JJLz0/n;I)V
    .locals 20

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
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-wide/from16 v5, p4

    .line 10
    .line 11
    move-wide/from16 v7, p6

    .line 12
    .line 13
    const v0, -0x3782e5cc

    .line 14
    .line 15
    .line 16
    move-object/from16 v9, p8

    .line 17
    .line 18
    invoke-interface {v9, v0}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v9

    .line 26
    if-eqz v9, :cond_0

    .line 27
    .line 28
    const/4 v9, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v9, 0x2

    .line 31
    :goto_0
    or-int v9, p9, v9

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v10

    .line 37
    if-eqz v10, :cond_1

    .line 38
    .line 39
    const/16 v10, 0x20

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v10, 0x10

    .line 43
    .line 44
    :goto_1
    or-int/2addr v9, v10

    .line 45
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v10

    .line 49
    if-eqz v10, :cond_2

    .line 50
    .line 51
    const/16 v10, 0x100

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v10, 0x80

    .line 55
    .line 56
    :goto_2
    or-int/2addr v9, v10

    .line 57
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v10

    .line 61
    if-eqz v10, :cond_3

    .line 62
    .line 63
    const/16 v10, 0x800

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    const/16 v10, 0x400

    .line 67
    .line 68
    :goto_3
    or-int/2addr v9, v10

    .line 69
    invoke-virtual {v0, v5, v6}, Lz0/q;->f(J)Z

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    if-eqz v10, :cond_4

    .line 74
    .line 75
    const/16 v10, 0x4000

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_4
    const/16 v10, 0x2000

    .line 79
    .line 80
    :goto_4
    or-int/2addr v9, v10

    .line 81
    invoke-virtual {v0, v7, v8}, Lz0/q;->f(J)Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    if-eqz v10, :cond_5

    .line 86
    .line 87
    const/high16 v10, 0x20000

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_5
    const/high16 v10, 0x10000

    .line 91
    .line 92
    :goto_5
    or-int/2addr v9, v10

    .line 93
    const v10, 0x12493

    .line 94
    .line 95
    .line 96
    and-int/2addr v10, v9

    .line 97
    const v11, 0x12492

    .line 98
    .line 99
    .line 100
    const/4 v12, 0x0

    .line 101
    if-eq v10, v11, :cond_6

    .line 102
    .line 103
    const/4 v10, 0x1

    .line 104
    goto :goto_6

    .line 105
    :cond_6
    move v10, v12

    .line 106
    :goto_6
    and-int/lit8 v11, v9, 0x1

    .line 107
    .line 108
    invoke-virtual {v0, v11, v10}, Lz0/q;->s(IZ)Z

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    if-eqz v10, :cond_17

    .line 113
    .line 114
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 115
    .line 116
    if-nez v3, :cond_7

    .line 117
    .line 118
    sget v10, Lw0/i5;->d:F

    .line 119
    .line 120
    :goto_7
    move/from16 v17, v10

    .line 121
    .line 122
    goto :goto_8

    .line 123
    :cond_7
    int-to-float v10, v12

    .line 124
    goto :goto_7

    .line 125
    :goto_8
    const/16 v16, 0x0

    .line 126
    .line 127
    const/16 v18, 0x0

    .line 128
    .line 129
    sget v15, Lw0/i5;->c:F

    .line 130
    .line 131
    const/16 v19, 0xa

    .line 132
    .line 133
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 134
    .line 135
    .line 136
    move-result-object v10

    .line 137
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 142
    .line 143
    if-ne v11, v15, :cond_8

    .line 144
    .line 145
    new-instance v11, Lw0/c5;

    .line 146
    .line 147
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    :cond_8
    check-cast v11, Lm1/a0;

    .line 154
    .line 155
    invoke-interface {v0}, Lz0/n;->K()I

    .line 156
    .line 157
    .line 158
    move-result v15

    .line 159
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 160
    .line 161
    .line 162
    move-result-object v12

    .line 163
    invoke-static {v10, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 168
    .line 169
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 173
    .line 174
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 175
    .line 176
    .line 177
    move/from16 v17, v9

    .line 178
    .line 179
    iget-boolean v9, v0, Lz0/q;->S:Z

    .line 180
    .line 181
    if-eqz v9, :cond_9

    .line 182
    .line 183
    invoke-virtual {v0, v13}, Lz0/q;->H(Loi/a;)V

    .line 184
    .line 185
    .line 186
    goto :goto_9

    .line 187
    :cond_9
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 188
    .line 189
    .line 190
    :goto_9
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 191
    .line 192
    invoke-static {v11, v9, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 193
    .line 194
    .line 195
    sget-object v11, Lo1/g$a;->e:Lo1/g$a$e;

    .line 196
    .line 197
    invoke-static {v12, v11, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 198
    .line 199
    .line 200
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 201
    .line 202
    iget-boolean v3, v0, Lz0/q;->S:Z

    .line 203
    .line 204
    if-nez v3, :cond_a

    .line 205
    .line 206
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v7

    .line 214
    invoke-static {v3, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    if-nez v3, :cond_b

    .line 219
    .line 220
    :cond_a
    invoke-static {v15, v0, v15, v12}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 221
    .line 222
    .line 223
    :cond_b
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 224
    .line 225
    invoke-static {v10, v3, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 226
    .line 227
    .line 228
    const-string v7, "text"

    .line 229
    .line 230
    invoke-static {v14, v7}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 231
    .line 232
    .line 233
    move-result-object v7

    .line 234
    const/4 v8, 0x0

    .line 235
    sget v10, Lw0/i5;->e:F

    .line 236
    .line 237
    const/4 v15, 0x1

    .line 238
    invoke-static {v7, v8, v10, v15}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    sget-object v8, LO0/c$a;->a:LO0/e;

    .line 243
    .line 244
    const/4 v10, 0x0

    .line 245
    invoke-static {v8, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 246
    .line 247
    .line 248
    move-result-object v15

    .line 249
    invoke-interface {v0}, Lz0/n;->K()I

    .line 250
    .line 251
    .line 252
    move-result v10

    .line 253
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-static {v7, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 262
    .line 263
    .line 264
    iget-boolean v4, v0, Lz0/q;->S:Z

    .line 265
    .line 266
    if-eqz v4, :cond_c

    .line 267
    .line 268
    invoke-virtual {v0, v13}, Lz0/q;->H(Loi/a;)V

    .line 269
    .line 270
    .line 271
    goto :goto_a

    .line 272
    :cond_c
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 273
    .line 274
    .line 275
    :goto_a
    invoke-static {v15, v9, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 276
    .line 277
    .line 278
    invoke-static {v2, v11, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 279
    .line 280
    .line 281
    iget-boolean v2, v0, Lz0/q;->S:Z

    .line 282
    .line 283
    if-nez v2, :cond_d

    .line 284
    .line 285
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 290
    .line 291
    .line 292
    move-result-object v4

    .line 293
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v2

    .line 297
    if-nez v2, :cond_e

    .line 298
    .line 299
    :cond_d
    invoke-static {v10, v0, v10, v12}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 300
    .line 301
    .line 302
    :cond_e
    invoke-static {v7, v3, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 303
    .line 304
    .line 305
    and-int/lit8 v2, v17, 0xe

    .line 306
    .line 307
    const/4 v15, 0x1

    .line 308
    invoke-static {v2, v1, v0, v15}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 309
    .line 310
    .line 311
    if-eqz p1, :cond_12

    .line 312
    .line 313
    const v4, -0x3c72f9f1

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 317
    .line 318
    .line 319
    const-string v4, "action"

    .line 320
    .line 321
    invoke-static {v14, v4}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    const/4 v10, 0x0

    .line 326
    invoke-static {v8, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 327
    .line 328
    .line 329
    move-result-object v7

    .line 330
    invoke-interface {v0}, Lz0/n;->K()I

    .line 331
    .line 332
    .line 333
    move-result v10

    .line 334
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 335
    .line 336
    .line 337
    move-result-object v15

    .line 338
    invoke-static {v4, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 343
    .line 344
    .line 345
    const/16 v18, 0x8

    .line 346
    .line 347
    iget-boolean v2, v0, Lz0/q;->S:Z

    .line 348
    .line 349
    if-eqz v2, :cond_f

    .line 350
    .line 351
    invoke-virtual {v0, v13}, Lz0/q;->H(Loi/a;)V

    .line 352
    .line 353
    .line 354
    goto :goto_b

    .line 355
    :cond_f
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 356
    .line 357
    .line 358
    :goto_b
    invoke-static {v7, v9, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 359
    .line 360
    .line 361
    invoke-static {v15, v11, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 362
    .line 363
    .line 364
    iget-boolean v2, v0, Lz0/q;->S:Z

    .line 365
    .line 366
    if-nez v2, :cond_10

    .line 367
    .line 368
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v2

    .line 372
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 373
    .line 374
    .line 375
    move-result-object v7

    .line 376
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v2

    .line 380
    if-nez v2, :cond_11

    .line 381
    .line 382
    :cond_10
    invoke-static {v10, v0, v10, v12}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 383
    .line 384
    .line 385
    :cond_11
    invoke-static {v4, v3, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 386
    .line 387
    .line 388
    sget-object v2, Lw0/w0;->a:Lz0/T;

    .line 389
    .line 390
    new-instance v4, LV0/y;

    .line 391
    .line 392
    invoke-direct {v4, v5, v6}, LV0/y;-><init>(J)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v2, v4}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    sget-object v4, Lw0/S5;->a:Lz0/T;

    .line 400
    .line 401
    move-object/from16 v7, p3

    .line 402
    .line 403
    invoke-virtual {v4, v7}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    filled-new-array {v2, v4}, [Lz0/P0;

    .line 408
    .line 409
    .line 410
    move-result-object v2

    .line 411
    and-int/lit8 v4, v17, 0x70

    .line 412
    .line 413
    or-int v4, v18, v4

    .line 414
    .line 415
    move-object/from16 v10, p1

    .line 416
    .line 417
    invoke-static {v2, v10, v0, v4}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 418
    .line 419
    .line 420
    const/4 v15, 0x1

    .line 421
    invoke-virtual {v0, v15}, Lz0/q;->Y(Z)V

    .line 422
    .line 423
    .line 424
    const/4 v2, 0x0

    .line 425
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 426
    .line 427
    .line 428
    goto :goto_c

    .line 429
    :cond_12
    move-object/from16 v10, p1

    .line 430
    .line 431
    move-object/from16 v7, p3

    .line 432
    .line 433
    const/4 v2, 0x0

    .line 434
    const/16 v18, 0x8

    .line 435
    .line 436
    const v4, -0x3c6e2aa9

    .line 437
    .line 438
    .line 439
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 443
    .line 444
    .line 445
    :goto_c
    if-eqz p2, :cond_16

    .line 446
    .line 447
    const v4, -0x3c6d6dc1

    .line 448
    .line 449
    .line 450
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 451
    .line 452
    .line 453
    const-string v4, "dismissAction"

    .line 454
    .line 455
    invoke-static {v14, v4}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 456
    .line 457
    .line 458
    move-result-object v4

    .line 459
    invoke-static {v8, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 460
    .line 461
    .line 462
    move-result-object v8

    .line 463
    invoke-interface {v0}, Lz0/n;->K()I

    .line 464
    .line 465
    .line 466
    move-result v2

    .line 467
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 468
    .line 469
    .line 470
    move-result-object v14

    .line 471
    invoke-static {v4, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 472
    .line 473
    .line 474
    move-result-object v4

    .line 475
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 476
    .line 477
    .line 478
    iget-boolean v15, v0, Lz0/q;->S:Z

    .line 479
    .line 480
    if-eqz v15, :cond_13

    .line 481
    .line 482
    invoke-virtual {v0, v13}, Lz0/q;->H(Loi/a;)V

    .line 483
    .line 484
    .line 485
    goto :goto_d

    .line 486
    :cond_13
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 487
    .line 488
    .line 489
    :goto_d
    invoke-static {v8, v9, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 490
    .line 491
    .line 492
    invoke-static {v14, v11, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 493
    .line 494
    .line 495
    iget-boolean v8, v0, Lz0/q;->S:Z

    .line 496
    .line 497
    if-nez v8, :cond_14

    .line 498
    .line 499
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v8

    .line 503
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 504
    .line 505
    .line 506
    move-result-object v9

    .line 507
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 508
    .line 509
    .line 510
    move-result v8

    .line 511
    if-nez v8, :cond_15

    .line 512
    .line 513
    :cond_14
    invoke-static {v2, v0, v2, v12}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 514
    .line 515
    .line 516
    :cond_15
    invoke-static {v4, v3, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 517
    .line 518
    .line 519
    sget-object v2, Lw0/w0;->a:Lz0/T;

    .line 520
    .line 521
    new-instance v3, LV0/y;

    .line 522
    .line 523
    move-wide/from16 v8, p6

    .line 524
    .line 525
    invoke-direct {v3, v8, v9}, LV0/y;-><init>(J)V

    .line 526
    .line 527
    .line 528
    invoke-virtual {v2, v3}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 529
    .line 530
    .line 531
    move-result-object v2

    .line 532
    shr-int/lit8 v3, v17, 0x3

    .line 533
    .line 534
    and-int/lit8 v3, v3, 0x70

    .line 535
    .line 536
    or-int v3, v18, v3

    .line 537
    .line 538
    move-object/from16 v4, p2

    .line 539
    .line 540
    invoke-static {v2, v4, v0, v3}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 541
    .line 542
    .line 543
    const/4 v15, 0x1

    .line 544
    invoke-virtual {v0, v15}, Lz0/q;->Y(Z)V

    .line 545
    .line 546
    .line 547
    const/4 v2, 0x0

    .line 548
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 549
    .line 550
    .line 551
    goto :goto_e

    .line 552
    :cond_16
    move-object/from16 v4, p2

    .line 553
    .line 554
    move-wide/from16 v8, p6

    .line 555
    .line 556
    const/4 v15, 0x1

    .line 557
    const v3, -0x3c6952a9

    .line 558
    .line 559
    .line 560
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 561
    .line 562
    .line 563
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 564
    .line 565
    .line 566
    :goto_e
    invoke-virtual {v0, v15}, Lz0/q;->Y(Z)V

    .line 567
    .line 568
    .line 569
    goto :goto_f

    .line 570
    :cond_17
    move-object v10, v2

    .line 571
    move-wide v8, v7

    .line 572
    move-object v7, v4

    .line 573
    move-object v4, v3

    .line 574
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 575
    .line 576
    .line 577
    :goto_f
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 578
    .line 579
    .line 580
    move-result-object v11

    .line 581
    if-eqz v11, :cond_18

    .line 582
    .line 583
    new-instance v0, Lw0/a5;

    .line 584
    .line 585
    move-object v3, v4

    .line 586
    move-object v4, v7

    .line 587
    move-wide v7, v8

    .line 588
    move-object v2, v10

    .line 589
    move/from16 v9, p9

    .line 590
    .line 591
    invoke-direct/range {v0 .. v9}, Lw0/a5;-><init>(LH0/h;LH0/h;LH0/h;Lz1/X;JJI)V

    .line 592
    .line 593
    .line 594
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 595
    .line 596
    :cond_18
    return-void
.end method

.method public static final b(LO0/i;LH0/h;LH0/h;LV0/f0;JJJJLH0/h;Lz0/n;I)V
    .locals 17

    .line 1
    move/from16 v14, p14

    .line 2
    .line 3
    const v0, -0x48a51b14

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p13

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v11

    .line 12
    and-int/lit8 v0, v14, 0x6

    .line 13
    .line 14
    move-object/from16 v1, p0

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, v14

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v0, v14

    .line 30
    :goto_1
    and-int/lit8 v2, v14, 0x30

    .line 31
    .line 32
    if-nez v2, :cond_3

    .line 33
    .line 34
    move-object/from16 v2, p1

    .line 35
    .line 36
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    const/16 v3, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v3, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v0, v3

    .line 48
    goto :goto_3

    .line 49
    :cond_3
    move-object/from16 v2, p1

    .line 50
    .line 51
    :goto_3
    and-int/lit16 v3, v14, 0x180

    .line 52
    .line 53
    if-nez v3, :cond_5

    .line 54
    .line 55
    move-object/from16 v3, p2

    .line 56
    .line 57
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_4

    .line 62
    .line 63
    const/16 v4, 0x100

    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_4
    const/16 v4, 0x80

    .line 67
    .line 68
    :goto_4
    or-int/2addr v0, v4

    .line 69
    goto :goto_5

    .line 70
    :cond_5
    move-object/from16 v3, p2

    .line 71
    .line 72
    :goto_5
    and-int/lit16 v4, v14, 0xc00

    .line 73
    .line 74
    const/4 v5, 0x0

    .line 75
    if-nez v4, :cond_7

    .line 76
    .line 77
    invoke-virtual {v11, v5}, Lz0/q;->c(Z)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-eqz v4, :cond_6

    .line 82
    .line 83
    const/16 v4, 0x800

    .line 84
    .line 85
    goto :goto_6

    .line 86
    :cond_6
    const/16 v4, 0x400

    .line 87
    .line 88
    :goto_6
    or-int/2addr v0, v4

    .line 89
    :cond_7
    and-int/lit16 v4, v14, 0x6000

    .line 90
    .line 91
    move-object/from16 v12, p3

    .line 92
    .line 93
    if-nez v4, :cond_9

    .line 94
    .line 95
    invoke-virtual {v11, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-eqz v4, :cond_8

    .line 100
    .line 101
    const/16 v4, 0x4000

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_8
    const/16 v4, 0x2000

    .line 105
    .line 106
    :goto_7
    or-int/2addr v0, v4

    .line 107
    :cond_9
    const/high16 v4, 0x30000

    .line 108
    .line 109
    and-int/2addr v4, v14

    .line 110
    move-wide/from16 v6, p4

    .line 111
    .line 112
    if-nez v4, :cond_b

    .line 113
    .line 114
    invoke-virtual {v11, v6, v7}, Lz0/q;->f(J)Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    if-eqz v4, :cond_a

    .line 119
    .line 120
    const/high16 v4, 0x20000

    .line 121
    .line 122
    goto :goto_8

    .line 123
    :cond_a
    const/high16 v4, 0x10000

    .line 124
    .line 125
    :goto_8
    or-int/2addr v0, v4

    .line 126
    :cond_b
    const/high16 v4, 0x180000

    .line 127
    .line 128
    and-int/2addr v4, v14

    .line 129
    move-wide/from16 v8, p6

    .line 130
    .line 131
    if-nez v4, :cond_d

    .line 132
    .line 133
    invoke-virtual {v11, v8, v9}, Lz0/q;->f(J)Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-eqz v4, :cond_c

    .line 138
    .line 139
    const/high16 v4, 0x100000

    .line 140
    .line 141
    goto :goto_9

    .line 142
    :cond_c
    const/high16 v4, 0x80000

    .line 143
    .line 144
    :goto_9
    or-int/2addr v0, v4

    .line 145
    :cond_d
    const/high16 v4, 0xc00000

    .line 146
    .line 147
    and-int/2addr v4, v14

    .line 148
    move-wide/from16 v5, p8

    .line 149
    .line 150
    if-nez v4, :cond_f

    .line 151
    .line 152
    invoke-virtual {v11, v5, v6}, Lz0/q;->f(J)Z

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    if-eqz v4, :cond_e

    .line 157
    .line 158
    const/high16 v4, 0x800000

    .line 159
    .line 160
    goto :goto_a

    .line 161
    :cond_e
    const/high16 v4, 0x400000

    .line 162
    .line 163
    :goto_a
    or-int/2addr v0, v4

    .line 164
    :cond_f
    const/high16 v4, 0x6000000

    .line 165
    .line 166
    and-int/2addr v4, v14

    .line 167
    if-nez v4, :cond_11

    .line 168
    .line 169
    move v4, v0

    .line 170
    move-wide/from16 v0, p10

    .line 171
    .line 172
    invoke-virtual {v11, v0, v1}, Lz0/q;->f(J)Z

    .line 173
    .line 174
    .line 175
    move-result v7

    .line 176
    if-eqz v7, :cond_10

    .line 177
    .line 178
    const/high16 v7, 0x4000000

    .line 179
    .line 180
    goto :goto_b

    .line 181
    :cond_10
    const/high16 v7, 0x2000000

    .line 182
    .line 183
    :goto_b
    or-int/2addr v4, v7

    .line 184
    goto :goto_c

    .line 185
    :cond_11
    move v4, v0

    .line 186
    move-wide/from16 v0, p10

    .line 187
    .line 188
    :goto_c
    const/high16 v7, 0x30000000

    .line 189
    .line 190
    and-int/2addr v7, v14

    .line 191
    move-object/from16 v13, p12

    .line 192
    .line 193
    if-nez v7, :cond_13

    .line 194
    .line 195
    invoke-virtual {v11, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v7

    .line 199
    if-eqz v7, :cond_12

    .line 200
    .line 201
    const/high16 v7, 0x20000000

    .line 202
    .line 203
    goto :goto_d

    .line 204
    :cond_12
    const/high16 v7, 0x10000000

    .line 205
    .line 206
    :goto_d
    or-int/2addr v4, v7

    .line 207
    :cond_13
    move v15, v4

    .line 208
    const v4, 0x12492493

    .line 209
    .line 210
    .line 211
    and-int/2addr v4, v15

    .line 212
    const v7, 0x12492492

    .line 213
    .line 214
    .line 215
    const/4 v10, 0x1

    .line 216
    if-eq v4, v7, :cond_14

    .line 217
    .line 218
    move v4, v10

    .line 219
    goto :goto_e

    .line 220
    :cond_14
    const/4 v4, 0x0

    .line 221
    :goto_e
    and-int/lit8 v7, v15, 0x1

    .line 222
    .line 223
    invoke-virtual {v11, v7, v4}, Lz0/q;->s(IZ)Z

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    if-eqz v4, :cond_17

    .line 228
    .line 229
    invoke-virtual {v11}, Lz0/q;->z0()V

    .line 230
    .line 231
    .line 232
    and-int/lit8 v4, v14, 0x1

    .line 233
    .line 234
    if-eqz v4, :cond_16

    .line 235
    .line 236
    invoke-virtual {v11}, Lz0/q;->g0()Z

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    if-eqz v4, :cond_15

    .line 241
    .line 242
    goto :goto_f

    .line 243
    :cond_15
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 244
    .line 245
    .line 246
    :cond_16
    :goto_f
    invoke-virtual {v11}, Lz0/q;->Z()V

    .line 247
    .line 248
    .line 249
    sget v16, Ly0/O;->d:F

    .line 250
    .line 251
    new-instance v3, Lw0/e5;

    .line 252
    .line 253
    move-wide v7, v0

    .line 254
    move v0, v10

    .line 255
    move-wide v9, v7

    .line 256
    move-object v4, v2

    .line 257
    move-wide v7, v5

    .line 258
    move-object v5, v13

    .line 259
    move-object/from16 v6, p2

    .line 260
    .line 261
    invoke-direct/range {v3 .. v10}, Lw0/e5;-><init>(LH0/h;LH0/h;LH0/h;JJ)V

    .line 262
    .line 263
    .line 264
    const v1, -0x5014900f

    .line 265
    .line 266
    .line 267
    invoke-static {v1, v0, v3, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 268
    .line 269
    .line 270
    move-result-object v10

    .line 271
    and-int/lit8 v0, v15, 0xe

    .line 272
    .line 273
    const/high16 v1, 0xc30000

    .line 274
    .line 275
    or-int/2addr v0, v1

    .line 276
    shr-int/lit8 v1, v15, 0x9

    .line 277
    .line 278
    and-int/lit8 v2, v1, 0x70

    .line 279
    .line 280
    or-int/2addr v0, v2

    .line 281
    and-int/lit16 v2, v1, 0x380

    .line 282
    .line 283
    or-int/2addr v0, v2

    .line 284
    and-int/lit16 v1, v1, 0x1c00

    .line 285
    .line 286
    or-int/2addr v0, v1

    .line 287
    const/4 v7, 0x0

    .line 288
    const/4 v9, 0x0

    .line 289
    const/16 v13, 0x50

    .line 290
    .line 291
    move-object/from16 v1, p0

    .line 292
    .line 293
    move-wide/from16 v3, p4

    .line 294
    .line 295
    move-wide/from16 v5, p6

    .line 296
    .line 297
    move-object v2, v12

    .line 298
    move/from16 v8, v16

    .line 299
    .line 300
    move v12, v0

    .line 301
    invoke-static/range {v1 .. v13}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 302
    .line 303
    .line 304
    goto :goto_10

    .line 305
    :cond_17
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 306
    .line 307
    .line 308
    :goto_10
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 309
    .line 310
    .line 311
    move-result-object v15

    .line 312
    if-eqz v15, :cond_18

    .line 313
    .line 314
    new-instance v0, Lw0/Z4;

    .line 315
    .line 316
    move-object/from16 v1, p0

    .line 317
    .line 318
    move-object/from16 v2, p1

    .line 319
    .line 320
    move-object/from16 v3, p2

    .line 321
    .line 322
    move-object/from16 v4, p3

    .line 323
    .line 324
    move-wide/from16 v5, p4

    .line 325
    .line 326
    move-wide/from16 v7, p6

    .line 327
    .line 328
    move-wide/from16 v9, p8

    .line 329
    .line 330
    move-wide/from16 v11, p10

    .line 331
    .line 332
    move-object/from16 v13, p12

    .line 333
    .line 334
    invoke-direct/range {v0 .. v14}, Lw0/Z4;-><init>(LO0/i;LH0/h;LH0/h;LV0/f0;JJJJLH0/h;I)V

    .line 335
    .line 336
    .line 337
    iput-object v0, v15, Lz0/S0;->d:Loi/p;

    .line 338
    .line 339
    :cond_18
    return-void
.end method

.method public static final c(Lw0/N4;LO0/i;LV0/f0;JJJJJLz0/n;I)V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v14, p14

    .line 4
    .line 5
    const v0, 0x105e641f

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p13

    .line 9
    .line 10
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    and-int/lit8 v2, v14, 0x6

    .line 15
    .line 16
    if-nez v2, :cond_1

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
    or-int/2addr v2, v14

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v14

    .line 30
    :goto_1
    or-int/lit16 v3, v2, 0x1b0

    .line 31
    .line 32
    and-int/lit16 v4, v14, 0xc00

    .line 33
    .line 34
    if-nez v4, :cond_2

    .line 35
    .line 36
    or-int/lit16 v3, v2, 0x5b0

    .line 37
    .line 38
    :cond_2
    and-int/lit16 v2, v14, 0x6000

    .line 39
    .line 40
    if-nez v2, :cond_3

    .line 41
    .line 42
    or-int/lit16 v3, v3, 0x2000

    .line 43
    .line 44
    :cond_3
    const/high16 v2, 0x30000

    .line 45
    .line 46
    and-int/2addr v2, v14

    .line 47
    if-nez v2, :cond_4

    .line 48
    .line 49
    const/high16 v2, 0x10000

    .line 50
    .line 51
    or-int/2addr v3, v2

    .line 52
    :cond_4
    const/high16 v2, 0x180000

    .line 53
    .line 54
    and-int/2addr v2, v14

    .line 55
    if-nez v2, :cond_5

    .line 56
    .line 57
    const/high16 v2, 0x80000

    .line 58
    .line 59
    or-int/2addr v3, v2

    .line 60
    :cond_5
    const/high16 v2, 0xc00000

    .line 61
    .line 62
    and-int/2addr v2, v14

    .line 63
    if-nez v2, :cond_6

    .line 64
    .line 65
    const/high16 v2, 0x400000

    .line 66
    .line 67
    or-int/2addr v3, v2

    .line 68
    :cond_6
    const/high16 v2, 0x6000000

    .line 69
    .line 70
    and-int/2addr v2, v14

    .line 71
    if-nez v2, :cond_7

    .line 72
    .line 73
    const/high16 v2, 0x2000000

    .line 74
    .line 75
    or-int/2addr v3, v2

    .line 76
    :cond_7
    const v2, 0x2492493

    .line 77
    .line 78
    .line 79
    and-int/2addr v2, v3

    .line 80
    const v4, 0x2492492

    .line 81
    .line 82
    .line 83
    const/4 v5, 0x1

    .line 84
    const/4 v6, 0x0

    .line 85
    if-eq v2, v4, :cond_8

    .line 86
    .line 87
    move v2, v5

    .line 88
    goto :goto_2

    .line 89
    :cond_8
    move v2, v6

    .line 90
    :goto_2
    and-int/lit8 v4, v3, 0x1

    .line 91
    .line 92
    invoke-virtual {v0, v4, v2}, Lz0/q;->s(IZ)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_d

    .line 97
    .line 98
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 99
    .line 100
    .line 101
    and-int/lit8 v2, v14, 0x1

    .line 102
    .line 103
    const v4, -0xffffc01

    .line 104
    .line 105
    .line 106
    if-eqz v2, :cond_a

    .line 107
    .line 108
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_9

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_9
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 116
    .line 117
    .line 118
    and-int v2, v3, v4

    .line 119
    .line 120
    move-object/from16 v18, p2

    .line 121
    .line 122
    move-wide/from16 v19, p3

    .line 123
    .line 124
    move-wide/from16 v21, p5

    .line 125
    .line 126
    move-wide/from16 v3, p7

    .line 127
    .line 128
    move-wide/from16 v23, p9

    .line 129
    .line 130
    move-wide/from16 v25, p11

    .line 131
    .line 132
    move v7, v2

    .line 133
    move-object/from16 v2, p1

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_a
    :goto_3
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 137
    .line 138
    sget-object v7, Ly0/O;->e:Ly0/J;

    .line 139
    .line 140
    invoke-static {v7, v0}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    sget-object v8, Ly0/O;->c:Ly0/m;

    .line 145
    .line 146
    invoke-static {v8, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 147
    .line 148
    .line 149
    move-result-wide v8

    .line 150
    sget-object v10, Ly0/O;->g:Ly0/m;

    .line 151
    .line 152
    invoke-static {v10, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 153
    .line 154
    .line 155
    move-result-wide v10

    .line 156
    sget-object v12, Ly0/O;->a:Ly0/m;

    .line 157
    .line 158
    invoke-static {v12, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 159
    .line 160
    .line 161
    move-result-wide v15

    .line 162
    invoke-static {v12, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 163
    .line 164
    .line 165
    move-result-wide v12

    .line 166
    move/from16 p13, v4

    .line 167
    .line 168
    sget-object v4, Ly0/O;->f:Ly0/m;

    .line 169
    .line 170
    invoke-static {v4, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 171
    .line 172
    .line 173
    move-result-wide v17

    .line 174
    and-int v3, v3, p13

    .line 175
    .line 176
    move-wide/from16 v19, v8

    .line 177
    .line 178
    move-wide/from16 v21, v10

    .line 179
    .line 180
    move-wide/from16 v23, v12

    .line 181
    .line 182
    move-wide/from16 v25, v17

    .line 183
    .line 184
    move-object/from16 v18, v7

    .line 185
    .line 186
    move v7, v3

    .line 187
    move-wide v3, v15

    .line 188
    :goto_4
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 189
    .line 190
    .line 191
    invoke-interface {v1}, Lw0/N4;->a()Lw0/k5;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    invoke-interface {v8}, Lw0/k5;->a()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    const/4 v9, 0x0

    .line 200
    if-eqz v8, :cond_b

    .line 201
    .line 202
    const v10, -0x2791072d

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v10}, Lz0/q;->P(I)V

    .line 206
    .line 207
    .line 208
    new-instance v10, Lw0/h5;

    .line 209
    .line 210
    invoke-direct {v10, v3, v4, v1, v8}, Lw0/h5;-><init>(JLw0/N4;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    const v8, -0x5227657f

    .line 214
    .line 215
    .line 216
    invoke-static {v8, v5, v10, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 217
    .line 218
    .line 219
    move-result-object v8

    .line 220
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 221
    .line 222
    .line 223
    move-object/from16 v16, v8

    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_b
    const v8, -0x278c7759

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, v8}, Lz0/q;->P(I)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 233
    .line 234
    .line 235
    move-object/from16 v16, v9

    .line 236
    .line 237
    :goto_5
    invoke-interface {v1}, Lw0/N4;->a()Lw0/k5;

    .line 238
    .line 239
    .line 240
    move-result-object v8

    .line 241
    invoke-interface {v8}, Lw0/k5;->b()Z

    .line 242
    .line 243
    .line 244
    move-result v8

    .line 245
    if-eqz v8, :cond_c

    .line 246
    .line 247
    const v8, -0x278a242c

    .line 248
    .line 249
    .line 250
    invoke-virtual {v0, v8}, Lz0/q;->P(I)V

    .line 251
    .line 252
    .line 253
    new-instance v8, Lw0/V0;

    .line 254
    .line 255
    const/4 v9, 0x1

    .line 256
    invoke-direct {v8, v1, v9}, Lw0/V0;-><init>(Ljava/lang/Object;I)V

    .line 257
    .line 258
    .line 259
    const v9, -0x6c0a98b1

    .line 260
    .line 261
    .line 262
    invoke-static {v9, v5, v8, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 263
    .line 264
    .line 265
    move-result-object v9

    .line 266
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 267
    .line 268
    .line 269
    :goto_6
    move-object/from16 v17, v9

    .line 270
    .line 271
    goto :goto_7

    .line 272
    :cond_c
    const v8, -0x27842fb9

    .line 273
    .line 274
    .line 275
    invoke-virtual {v0, v8}, Lz0/q;->P(I)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 279
    .line 280
    .line 281
    goto :goto_6

    .line 282
    :goto_7
    const/16 v6, 0xc

    .line 283
    .line 284
    int-to-float v6, v6

    .line 285
    invoke-static {v2, v6}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 286
    .line 287
    .line 288
    move-result-object v15

    .line 289
    new-instance v6, Lw0/f5;

    .line 290
    .line 291
    invoke-direct {v6, v1}, Lw0/f5;-><init>(Lw0/N4;)V

    .line 292
    .line 293
    .line 294
    const v8, -0x4b7b9086

    .line 295
    .line 296
    .line 297
    invoke-static {v8, v5, v6, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 298
    .line 299
    .line 300
    move-result-object v27

    .line 301
    shl-int/lit8 v5, v7, 0x3

    .line 302
    .line 303
    and-int/lit16 v5, v5, 0x1c00

    .line 304
    .line 305
    const/high16 v6, 0x30000000

    .line 306
    .line 307
    or-int v29, v5, v6

    .line 308
    .line 309
    move-object/from16 v28, v0

    .line 310
    .line 311
    invoke-static/range {v15 .. v29}, Lw0/i5;->b(LO0/i;LH0/h;LH0/h;LV0/f0;JJJJLH0/h;Lz0/n;I)V

    .line 312
    .line 313
    .line 314
    move-wide v8, v3

    .line 315
    move-object/from16 v3, v18

    .line 316
    .line 317
    move-wide/from16 v4, v19

    .line 318
    .line 319
    move-wide/from16 v6, v21

    .line 320
    .line 321
    move-wide/from16 v10, v23

    .line 322
    .line 323
    move-wide/from16 v12, v25

    .line 324
    .line 325
    goto :goto_8

    .line 326
    :cond_d
    move-object/from16 v28, v0

    .line 327
    .line 328
    invoke-virtual/range {v28 .. v28}, Lz0/q;->I()V

    .line 329
    .line 330
    .line 331
    move-object/from16 v2, p1

    .line 332
    .line 333
    move-object/from16 v3, p2

    .line 334
    .line 335
    move-wide/from16 v4, p3

    .line 336
    .line 337
    move-wide/from16 v6, p5

    .line 338
    .line 339
    move-wide/from16 v8, p7

    .line 340
    .line 341
    move-wide/from16 v10, p9

    .line 342
    .line 343
    move-wide/from16 v12, p11

    .line 344
    .line 345
    :goto_8
    invoke-virtual/range {v28 .. v28}, Lz0/q;->a0()Lz0/S0;

    .line 346
    .line 347
    .line 348
    move-result-object v15

    .line 349
    if-eqz v15, :cond_e

    .line 350
    .line 351
    new-instance v0, Lw0/Y4;

    .line 352
    .line 353
    invoke-direct/range {v0 .. v14}, Lw0/Y4;-><init>(Lw0/N4;LO0/i;LV0/f0;JJJJJI)V

    .line 354
    .line 355
    .line 356
    iput-object v0, v15, Lz0/S0;->d:Loi/p;

    .line 357
    .line 358
    :cond_e
    return-void
.end method
