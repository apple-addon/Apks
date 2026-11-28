.class public final Lw0/Z0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lw0/Z0;->a:F

    .line 5
    .line 6
    return-void
.end method

.method public static final a(Ljava/lang/Long;Ljava/lang/Long;Loi/p;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;LT0/A;Lz0/n;I)V
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "Loi/p<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Lx0/M;",
            "Lui/f;",
            "Lw0/H0;",
            "Lw0/Z3;",
            "Lw0/F0;",
            "LT0/A;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    const/4 v2, 0x6

    .line 10
    const/4 v4, 0x1

    .line 11
    const v5, 0x51d1f196

    .line 12
    .line 13
    .line 14
    move-object/from16 v6, p9

    .line 15
    .line 16
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v12

    .line 20
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    const/4 v5, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v5, 0x2

    .line 29
    :goto_0
    or-int v5, p10, v5

    .line 30
    .line 31
    invoke-virtual {v12, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    if-eqz v7, :cond_1

    .line 36
    .line 37
    const/16 v7, 0x20

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/16 v7, 0x10

    .line 41
    .line 42
    :goto_1
    or-int/2addr v5, v7

    .line 43
    invoke-virtual {v12, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-eqz v7, :cond_2

    .line 48
    .line 49
    const/16 v7, 0x100

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v7, 0x80

    .line 53
    .line 54
    :goto_2
    or-int/2addr v5, v7

    .line 55
    invoke-virtual {v12, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-eqz v7, :cond_3

    .line 60
    .line 61
    const/16 v7, 0x800

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v7, 0x400

    .line 65
    .line 66
    :goto_3
    or-int/2addr v5, v7

    .line 67
    move-object/from16 v7, p4

    .line 68
    .line 69
    invoke-virtual {v12, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    or-int/2addr v5, v10

    .line 81
    move-object/from16 v10, p5

    .line 82
    .line 83
    invoke-virtual {v12, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    const/high16 v13, 0x20000

    .line 88
    .line 89
    if-eqz v11, :cond_5

    .line 90
    .line 91
    move v11, v13

    .line 92
    goto :goto_5

    .line 93
    :cond_5
    const/high16 v11, 0x10000

    .line 94
    .line 95
    :goto_5
    or-int/2addr v5, v11

    .line 96
    move-object/from16 v11, p6

    .line 97
    .line 98
    invoke-virtual {v12, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v14

    .line 102
    if-eqz v14, :cond_6

    .line 103
    .line 104
    const/high16 v14, 0x100000

    .line 105
    .line 106
    goto :goto_6

    .line 107
    :cond_6
    const/high16 v14, 0x80000

    .line 108
    .line 109
    :goto_6
    or-int/2addr v5, v14

    .line 110
    move-object/from16 v14, p7

    .line 111
    .line 112
    invoke-virtual {v12, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v16

    .line 116
    if-eqz v16, :cond_7

    .line 117
    .line 118
    const/high16 v16, 0x800000

    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_7
    const/high16 v16, 0x400000

    .line 122
    .line 123
    :goto_7
    or-int v5, v5, v16

    .line 124
    .line 125
    move-object/from16 v6, p8

    .line 126
    .line 127
    invoke-virtual {v12, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v16

    .line 131
    if-eqz v16, :cond_8

    .line 132
    .line 133
    const/high16 v16, 0x4000000

    .line 134
    .line 135
    goto :goto_8

    .line 136
    :cond_8
    const/high16 v16, 0x2000000

    .line 137
    .line 138
    :goto_8
    or-int v5, v5, v16

    .line 139
    .line 140
    const v16, 0x2492493

    .line 141
    .line 142
    .line 143
    and-int v8, v5, v16

    .line 144
    .line 145
    const v9, 0x2492492

    .line 146
    .line 147
    .line 148
    const/16 v26, 0x0

    .line 149
    .line 150
    if-eq v8, v9, :cond_9

    .line 151
    .line 152
    move v8, v4

    .line 153
    goto :goto_9

    .line 154
    :cond_9
    move/from16 v8, v26

    .line 155
    .line 156
    :goto_9
    and-int/lit8 v9, v5, 0x1

    .line 157
    .line 158
    invoke-virtual {v12, v9, v8}, Lz0/q;->s(IZ)Z

    .line 159
    .line 160
    .line 161
    move-result v8

    .line 162
    if-eqz v8, :cond_1e

    .line 163
    .line 164
    iget-object v8, v3, Lx0/M;->a:Ljava/util/Locale;

    .line 165
    .line 166
    invoke-virtual {v12, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v8

    .line 170
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 175
    .line 176
    if-nez v8, :cond_a

    .line 177
    .line 178
    if-ne v9, v6, :cond_b

    .line 179
    .line 180
    :cond_a
    iget-object v8, v3, Lx0/M;->a:Ljava/util/Locale;

    .line 181
    .line 182
    invoke-virtual {v3, v8}, Lx0/M;->c(Ljava/util/Locale;)Lx0/T;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    invoke-virtual {v12, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    :cond_b
    move-object v8, v9

    .line 190
    check-cast v8, Lx0/T;

    .line 191
    .line 192
    const v9, 0x7f14066f

    .line 193
    .line 194
    .line 195
    invoke-static {v12, v9}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v21

    .line 199
    const v9, 0x7f140671

    .line 200
    .line 201
    .line 202
    invoke-static {v12, v9}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v22

    .line 206
    const v9, 0x7f140670

    .line 207
    .line 208
    .line 209
    invoke-static {v12, v9}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v23

    .line 213
    const v9, 0x7f140684

    .line 214
    .line 215
    .line 216
    invoke-static {v12, v9}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v24

    .line 220
    invoke-virtual {v12, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v9

    .line 224
    const/high16 v16, 0x70000

    .line 225
    .line 226
    and-int v4, v5, v16

    .line 227
    .line 228
    if-eq v4, v13, :cond_c

    .line 229
    .line 230
    move/from16 v4, v26

    .line 231
    .line 232
    goto :goto_a

    .line 233
    :cond_c
    const/4 v4, 0x1

    .line 234
    :goto_a
    or-int/2addr v4, v9

    .line 235
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v9

    .line 239
    if-nez v4, :cond_d

    .line 240
    .line 241
    if-ne v9, v6, :cond_e

    .line 242
    .line 243
    :cond_d
    new-instance v16, Lw0/E0;

    .line 244
    .line 245
    move-object/from16 v17, v7

    .line 246
    .line 247
    move-object/from16 v19, v8

    .line 248
    .line 249
    move-object/from16 v20, v10

    .line 250
    .line 251
    move-object/from16 v18, v11

    .line 252
    .line 253
    invoke-direct/range {v16 .. v24}, Lw0/E0;-><init>(Lui/f;Lw0/Z3;Lx0/T;Lw0/H0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    move-object/from16 v9, v16

    .line 257
    .line 258
    invoke-virtual {v12, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    :cond_e
    move-object v7, v9

    .line 262
    check-cast v7, Lw0/E0;

    .line 263
    .line 264
    iput-object v1, v7, Lw0/E0;->i:Ljava/lang/Long;

    .line 265
    .line 266
    iput-object v15, v7, Lw0/E0;->j:Ljava/lang/Long;

    .line 267
    .line 268
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 269
    .line 270
    sget-object v9, Lw0/D0;->a:LS/T0;

    .line 271
    .line 272
    invoke-static {v4, v9}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    sget-object v9, LS/e;->a:LS/e$k;

    .line 277
    .line 278
    sget v9, Lw0/Z0;->a:F

    .line 279
    .line 280
    invoke-static {v9}, LS/e;->g(F)LS/e$j;

    .line 281
    .line 282
    .line 283
    move-result-object v9

    .line 284
    sget-object v10, LO0/c$a;->j:LO0/e$b;

    .line 285
    .line 286
    invoke-static {v9, v10, v12, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 287
    .line 288
    .line 289
    move-result-object v9

    .line 290
    invoke-interface {v12}, Lz0/n;->K()I

    .line 291
    .line 292
    .line 293
    move-result v10

    .line 294
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 295
    .line 296
    .line 297
    move-result-object v11

    .line 298
    invoke-static {v4, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 303
    .line 304
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    .line 306
    .line 307
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 308
    .line 309
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 310
    .line 311
    .line 312
    iget-boolean v2, v12, Lz0/q;->S:Z

    .line 313
    .line 314
    if-eqz v2, :cond_f

    .line 315
    .line 316
    invoke-virtual {v12, v13}, Lz0/q;->H(Loi/a;)V

    .line 317
    .line 318
    .line 319
    goto :goto_b

    .line 320
    :cond_f
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 321
    .line 322
    .line 323
    :goto_b
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 324
    .line 325
    invoke-static {v9, v2, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 326
    .line 327
    .line 328
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 329
    .line 330
    invoke-static {v11, v2, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 331
    .line 332
    .line 333
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 334
    .line 335
    iget-boolean v9, v12, Lz0/q;->S:Z

    .line 336
    .line 337
    if-nez v9, :cond_10

    .line 338
    .line 339
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v9

    .line 343
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 344
    .line 345
    .line 346
    move-result-object v11

    .line 347
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v9

    .line 351
    if-nez v9, :cond_11

    .line 352
    .line 353
    :cond_10
    invoke-static {v10, v12, v10, v2}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 354
    .line 355
    .line 356
    :cond_11
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 357
    .line 358
    invoke-static {v4, v2, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 359
    .line 360
    .line 361
    iget-object v2, v8, Lx0/T;->a:Ljava/lang/String;

    .line 362
    .line 363
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 364
    .line 365
    invoke-virtual {v2, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    const-string v4, "toUpperCase(...)"

    .line 370
    .line 371
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    const v4, 0x7f14068a

    .line 375
    .line 376
    .line 377
    invoke-static {v12, v4}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v4

    .line 381
    const/high16 v9, 0x3f000000    # 0.5f

    .line 382
    .line 383
    float-to-double v10, v9

    .line 384
    const-wide/16 v17, 0x0

    .line 385
    .line 386
    cmpl-double v10, v10, v17

    .line 387
    .line 388
    const-string v19, "invalid weight; must be greater than zero"

    .line 389
    .line 390
    if-lez v10, :cond_12

    .line 391
    .line 392
    goto :goto_c

    .line 393
    :cond_12
    invoke-static/range {v19 .. v19}, LT/a;->a(Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    :goto_c
    new-instance v10, LS/x0;

    .line 397
    .line 398
    const v20, 0x7f7fffff    # Float.MAX_VALUE

    .line 399
    .line 400
    .line 401
    cmpl-float v11, v9, v20

    .line 402
    .line 403
    if-lez v11, :cond_13

    .line 404
    .line 405
    move/from16 v11, v20

    .line 406
    .line 407
    :goto_d
    const/4 v13, 0x1

    .line 408
    goto :goto_e

    .line 409
    :cond_13
    move v11, v9

    .line 410
    goto :goto_d

    .line 411
    :goto_e
    invoke-direct {v10, v11, v13}, LS/x0;-><init>(FZ)V

    .line 412
    .line 413
    .line 414
    and-int/lit16 v11, v5, 0x380

    .line 415
    .line 416
    const/16 v13, 0x100

    .line 417
    .line 418
    if-ne v11, v13, :cond_14

    .line 419
    .line 420
    const/16 v21, 0x1

    .line 421
    .line 422
    goto :goto_f

    .line 423
    :cond_14
    move/from16 v21, v26

    .line 424
    .line 425
    :goto_f
    and-int/lit8 v1, v5, 0x70

    .line 426
    .line 427
    const/16 v9, 0x20

    .line 428
    .line 429
    if-ne v1, v9, :cond_15

    .line 430
    .line 431
    const/4 v9, 0x1

    .line 432
    goto :goto_10

    .line 433
    :cond_15
    move/from16 v9, v26

    .line 434
    .line 435
    :goto_10
    or-int v9, v21, v9

    .line 436
    .line 437
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v13

    .line 441
    if-nez v9, :cond_16

    .line 442
    .line 443
    if-ne v13, v6, :cond_17

    .line 444
    .line 445
    :cond_16
    new-instance v13, LK/H;

    .line 446
    .line 447
    const/4 v9, 0x6

    .line 448
    invoke-direct {v13, v0, v9, v15}, LK/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v12, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 452
    .line 453
    .line 454
    :cond_17
    check-cast v13, Loi/l;

    .line 455
    .line 456
    new-instance v9, Lw0/Z0$a;

    .line 457
    .line 458
    invoke-direct {v9, v4, v2}, Lw0/Z0$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    const v4, 0x67be837c

    .line 462
    .line 463
    .line 464
    const/4 v0, 0x1

    .line 465
    invoke-static {v4, v0, v9, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 466
    .line 467
    .line 468
    move-result-object v4

    .line 469
    new-instance v9, Lw0/Z0$b;

    .line 470
    .line 471
    invoke-direct {v9, v2}, Lw0/Z0$b;-><init>(Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    move/from16 v16, v1

    .line 475
    .line 476
    const v1, 0x4949163d

    .line 477
    .line 478
    .line 479
    invoke-static {v1, v0, v9, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 480
    .line 481
    .line 482
    move-result-object v1

    .line 483
    shl-int/lit8 v9, v5, 0x3

    .line 484
    .line 485
    and-int/lit8 v9, v9, 0x70

    .line 486
    .line 487
    const v21, 0x1b6000

    .line 488
    .line 489
    .line 490
    or-int v9, v9, v21

    .line 491
    .line 492
    move-object/from16 v23, v6

    .line 493
    .line 494
    and-int/lit16 v6, v5, 0x1c00

    .line 495
    .line 496
    or-int/2addr v9, v6

    .line 497
    shr-int/lit8 v24, v5, 0x15

    .line 498
    .line 499
    and-int/lit8 v25, v24, 0xe

    .line 500
    .line 501
    and-int/lit8 v24, v24, 0x7e

    .line 502
    .line 503
    move/from16 v27, v6

    .line 504
    .line 505
    const/4 v6, 0x1

    .line 506
    move-object/from16 v28, v2

    .line 507
    .line 508
    move-object v2, v13

    .line 509
    move v13, v9

    .line 510
    iget-object v9, v3, Lx0/M;->a:Ljava/util/Locale;

    .line 511
    .line 512
    move-object v0, v10

    .line 513
    move/from16 v31, v11

    .line 514
    .line 515
    move-object v10, v14

    .line 516
    move/from16 v22, v16

    .line 517
    .line 518
    move-object/from16 v29, v23

    .line 519
    .line 520
    move/from16 v14, v24

    .line 521
    .line 522
    move/from16 v23, v27

    .line 523
    .line 524
    move-object/from16 v30, v28

    .line 525
    .line 526
    const/high16 v15, 0x3f000000    # 0.5f

    .line 527
    .line 528
    move-object/from16 v11, p8

    .line 529
    .line 530
    move/from16 v16, v5

    .line 531
    .line 532
    move-object v5, v1

    .line 533
    move-object/from16 v1, p0

    .line 534
    .line 535
    invoke-static/range {v0 .. v14}, Lw0/D0;->a(LO0/i;Ljava/lang/Long;Loi/l;Lx0/M;LH0/h;LH0/h;ILw0/E0;Lx0/T;Ljava/util/Locale;Lw0/F0;LT0/A;Lz0/n;II)V

    .line 536
    .line 537
    .line 538
    move-object v0, v1

    .line 539
    const v1, 0x7f140687

    .line 540
    .line 541
    .line 542
    invoke-static {v12, v1}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v1

    .line 546
    float-to-double v4, v15

    .line 547
    cmpl-double v2, v4, v17

    .line 548
    .line 549
    if-lez v2, :cond_18

    .line 550
    .line 551
    goto :goto_11

    .line 552
    :cond_18
    invoke-static/range {v19 .. v19}, LT/a;->a(Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    :goto_11
    new-instance v2, LS/x0;

    .line 556
    .line 557
    cmpl-float v4, v15, v20

    .line 558
    .line 559
    if-lez v4, :cond_19

    .line 560
    .line 561
    move/from16 v9, v20

    .line 562
    .line 563
    :goto_12
    const/4 v13, 0x1

    .line 564
    goto :goto_13

    .line 565
    :cond_19
    move v9, v15

    .line 566
    goto :goto_12

    .line 567
    :goto_13
    invoke-direct {v2, v9, v13}, LS/x0;-><init>(FZ)V

    .line 568
    .line 569
    .line 570
    move/from16 v4, v31

    .line 571
    .line 572
    const/16 v13, 0x100

    .line 573
    .line 574
    if-ne v4, v13, :cond_1a

    .line 575
    .line 576
    const/4 v4, 0x1

    .line 577
    goto :goto_14

    .line 578
    :cond_1a
    move/from16 v4, v26

    .line 579
    .line 580
    :goto_14
    and-int/lit8 v5, v16, 0xe

    .line 581
    .line 582
    const/4 v6, 0x4

    .line 583
    if-ne v5, v6, :cond_1b

    .line 584
    .line 585
    const/16 v26, 0x1

    .line 586
    .line 587
    :cond_1b
    or-int v4, v4, v26

    .line 588
    .line 589
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v5

    .line 593
    if-nez v4, :cond_1d

    .line 594
    .line 595
    move-object/from16 v4, v29

    .line 596
    .line 597
    if-ne v5, v4, :cond_1c

    .line 598
    .line 599
    goto :goto_15

    .line 600
    :cond_1c
    move-object/from16 v15, p2

    .line 601
    .line 602
    goto :goto_16

    .line 603
    :cond_1d
    :goto_15
    new-instance v5, LK/I;

    .line 604
    .line 605
    const/4 v4, 0x5

    .line 606
    move-object/from16 v15, p2

    .line 607
    .line 608
    invoke-direct {v5, v15, v4, v0}, LK/I;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 609
    .line 610
    .line 611
    invoke-virtual {v12, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 612
    .line 613
    .line 614
    :goto_16
    check-cast v5, Loi/l;

    .line 615
    .line 616
    new-instance v4, Lw0/Z0$c;

    .line 617
    .line 618
    move-object/from16 v6, v30

    .line 619
    .line 620
    invoke-direct {v4, v1, v6}, Lw0/Z0$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 621
    .line 622
    .line 623
    const v1, -0x3497e94d    # -1.5210163E7f

    .line 624
    .line 625
    .line 626
    const/4 v9, 0x1

    .line 627
    invoke-static {v1, v9, v4, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 628
    .line 629
    .line 630
    move-result-object v4

    .line 631
    new-instance v1, Lw0/Z0$d;

    .line 632
    .line 633
    invoke-direct {v1, v6}, Lw0/Z0$d;-><init>(Ljava/lang/String;)V

    .line 634
    .line 635
    .line 636
    const v6, 0x7498fd34

    .line 637
    .line 638
    .line 639
    invoke-static {v6, v9, v1, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 640
    .line 641
    .line 642
    move-result-object v1

    .line 643
    or-int v6, v22, v21

    .line 644
    .line 645
    or-int v13, v6, v23

    .line 646
    .line 647
    or-int/lit8 v14, v25, 0x30

    .line 648
    .line 649
    move/from16 v27, v9

    .line 650
    .line 651
    iget-object v9, v3, Lx0/M;->a:Ljava/util/Locale;

    .line 652
    .line 653
    const/4 v11, 0x0

    .line 654
    const/4 v6, 0x2

    .line 655
    move-object/from16 v10, p7

    .line 656
    .line 657
    move-object v0, v2

    .line 658
    move-object v2, v5

    .line 659
    move/from16 v15, v27

    .line 660
    .line 661
    move-object v5, v1

    .line 662
    move-object/from16 v1, p1

    .line 663
    .line 664
    invoke-static/range {v0 .. v14}, Lw0/D0;->a(LO0/i;Ljava/lang/Long;Loi/l;Lx0/M;LH0/h;LH0/h;ILw0/E0;Lx0/T;Ljava/util/Locale;Lw0/F0;LT0/A;Lz0/n;II)V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 668
    .line 669
    .line 670
    goto :goto_17

    .line 671
    :cond_1e
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 672
    .line 673
    .line 674
    :goto_17
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 675
    .line 676
    .line 677
    move-result-object v11

    .line 678
    if-eqz v11, :cond_1f

    .line 679
    .line 680
    new-instance v0, Lw0/Y0;

    .line 681
    .line 682
    move-object/from16 v1, p0

    .line 683
    .line 684
    move-object/from16 v2, p1

    .line 685
    .line 686
    move-object/from16 v3, p2

    .line 687
    .line 688
    move-object/from16 v4, p3

    .line 689
    .line 690
    move-object/from16 v5, p4

    .line 691
    .line 692
    move-object/from16 v6, p5

    .line 693
    .line 694
    move-object/from16 v7, p6

    .line 695
    .line 696
    move-object/from16 v8, p7

    .line 697
    .line 698
    move-object/from16 v9, p8

    .line 699
    .line 700
    move/from16 v10, p10

    .line 701
    .line 702
    invoke-direct/range {v0 .. v10}, Lw0/Y0;-><init>(Ljava/lang/Long;Ljava/lang/Long;Loi/p;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;LT0/A;I)V

    .line 703
    .line 704
    .line 705
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 706
    .line 707
    :cond_1f
    return-void
.end method
