.class public final LS1/k;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;

.field public static final b:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lz0/T;

    .line 2
    .line 3
    sget-object v1, LS1/k$b;->a:LS1/k$b;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lz0/T;-><init>(Loi/a;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LS1/k;->a:Lz0/T;

    .line 9
    .line 10
    new-instance v0, Lz0/T;

    .line 11
    .line 12
    sget-object v1, LS1/k$a;->a:LS1/k$a;

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lz0/T;-><init>(Loi/a;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LS1/k;->b:Lz0/T;

    .line 18
    .line 19
    return-void
.end method

.method public static final a(LS1/S;Loi/a;LS1/T;LH0/h;Lz0/n;II)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v9, p3

    .line 4
    .line 5
    move/from16 v10, p5

    .line 6
    .line 7
    const v0, -0x699ff8ef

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
    move-result-object v11

    .line 16
    and-int/lit8 v0, v10, 0x6

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x2

    .line 29
    :goto_0
    or-int/2addr v0, v10

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v0, v10

    .line 32
    :goto_1
    and-int/lit8 v2, p6, 0x2

    .line 33
    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    or-int/lit8 v0, v0, 0x30

    .line 37
    .line 38
    :cond_2
    move-object/from16 v3, p1

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v3, v10, 0x30

    .line 42
    .line 43
    if-nez v3, :cond_2

    .line 44
    .line 45
    move-object/from16 v3, p1

    .line 46
    .line 47
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_4

    .line 52
    .line 53
    const/16 v4, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v4, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v0, v4

    .line 59
    :goto_3
    and-int/lit16 v4, v10, 0x180

    .line 60
    .line 61
    if-nez v4, :cond_6

    .line 62
    .line 63
    move-object/from16 v4, p2

    .line 64
    .line 65
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_5

    .line 70
    .line 71
    const/16 v5, 0x100

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    const/16 v5, 0x80

    .line 75
    .line 76
    :goto_4
    or-int/2addr v0, v5

    .line 77
    goto :goto_5

    .line 78
    :cond_6
    move-object/from16 v4, p2

    .line 79
    .line 80
    :goto_5
    and-int/lit16 v5, v10, 0xc00

    .line 81
    .line 82
    if-nez v5, :cond_8

    .line 83
    .line 84
    invoke-virtual {v11, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-eqz v5, :cond_7

    .line 89
    .line 90
    const/16 v5, 0x800

    .line 91
    .line 92
    goto :goto_6

    .line 93
    :cond_7
    const/16 v5, 0x400

    .line 94
    .line 95
    :goto_6
    or-int/2addr v0, v5

    .line 96
    :cond_8
    move v15, v0

    .line 97
    and-int/lit16 v0, v15, 0x493

    .line 98
    .line 99
    const/16 v6, 0x492

    .line 100
    .line 101
    const/4 v7, 0x0

    .line 102
    if-eq v0, v6, :cond_9

    .line 103
    .line 104
    const/4 v0, 0x1

    .line 105
    goto :goto_7

    .line 106
    :cond_9
    move v0, v7

    .line 107
    :goto_7
    and-int/lit8 v6, v15, 0x1

    .line 108
    .line 109
    invoke-virtual {v11, v6, v0}, Lz0/q;->s(IZ)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_1f

    .line 114
    .line 115
    if-eqz v2, :cond_a

    .line 116
    .line 117
    const/16 v17, 0x0

    .line 118
    .line 119
    goto :goto_8

    .line 120
    :cond_a
    move-object/from16 v17, v3

    .line 121
    .line 122
    :goto_8
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 123
    .line 124
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    check-cast v2, Landroid/view/View;

    .line 129
    .line 130
    sget-object v3, Lp1/o0;->h:Lz0/E1;

    .line 131
    .line 132
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    check-cast v3, LO1/c;

    .line 137
    .line 138
    sget-object v6, LS1/k;->a:Lz0/T;

    .line 139
    .line 140
    invoke-virtual {v11, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    move-object/from16 v19, v6

    .line 145
    .line 146
    check-cast v19, Ljava/lang/String;

    .line 147
    .line 148
    sget-object v6, Lp1/o0;->n:Lz0/E1;

    .line 149
    .line 150
    invoke-virtual {v11, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    move-object/from16 v20, v6

    .line 155
    .line 156
    check-cast v20, LO1/n;

    .line 157
    .line 158
    invoke-virtual {v11}, Lz0/q;->L()Lz0/q$b;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    invoke-static {v9, v11}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    new-array v0, v7, [Ljava/lang/Object;

    .line 167
    .line 168
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 173
    .line 174
    if-ne v5, v12, :cond_b

    .line 175
    .line 176
    sget-object v5, LS1/u;->a:LS1/u;

    .line 177
    .line 178
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    :cond_b
    check-cast v5, Loi/a;

    .line 182
    .line 183
    const/16 v7, 0x30

    .line 184
    .line 185
    invoke-static {v0, v5, v11, v7}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    move-object v7, v0

    .line 190
    check-cast v7, Ljava/util/UUID;

    .line 191
    .line 192
    sget-object v0, LS1/k;->b:Lz0/T;

    .line 193
    .line 194
    invoke-virtual {v11, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    check-cast v0, Ljava/lang/Boolean;

    .line 199
    .line 200
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    if-ne v5, v12, :cond_c

    .line 209
    .line 210
    move-object/from16 v21, v8

    .line 211
    .line 212
    move v8, v0

    .line 213
    new-instance v0, LS1/L;

    .line 214
    .line 215
    move-object v5, v4

    .line 216
    move-object v4, v2

    .line 217
    move-object v2, v5

    .line 218
    move-object v5, v3

    .line 219
    move-object v13, v6

    .line 220
    move-object/from16 v3, v19

    .line 221
    .line 222
    move-object/from16 v14, v21

    .line 223
    .line 224
    const/16 v21, 0x0

    .line 225
    .line 226
    move-object v6, v1

    .line 227
    move-object/from16 v1, v17

    .line 228
    .line 229
    invoke-direct/range {v0 .. v8}, LS1/L;-><init>(Loi/a;LS1/T;Ljava/lang/String;Landroid/view/View;LO1/c;LS1/S;Ljava/util/UUID;Z)V

    .line 230
    .line 231
    .line 232
    move-object v1, v6

    .line 233
    new-instance v2, LS1/y;

    .line 234
    .line 235
    invoke-direct {v2, v0, v14}, LS1/y;-><init>(LS1/L;Lz0/t0;)V

    .line 236
    .line 237
    .line 238
    new-instance v4, LH0/h;

    .line 239
    .line 240
    const v5, -0x11bbdae4

    .line 241
    .line 242
    .line 243
    const/4 v6, 0x1

    .line 244
    invoke-direct {v4, v5, v2, v6}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v13, v4}, LS1/L;->k(Lz0/x;Loi/p;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v11, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    move-object v5, v0

    .line 254
    goto :goto_9

    .line 255
    :cond_c
    move-object/from16 v3, v19

    .line 256
    .line 257
    const/16 v21, 0x0

    .line 258
    .line 259
    :goto_9
    check-cast v5, LS1/L;

    .line 260
    .line 261
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    and-int/lit8 v2, v15, 0x70

    .line 266
    .line 267
    const/16 v4, 0x20

    .line 268
    .line 269
    if-ne v2, v4, :cond_d

    .line 270
    .line 271
    const/4 v4, 0x1

    .line 272
    goto :goto_a

    .line 273
    :cond_d
    move/from16 v4, v21

    .line 274
    .line 275
    :goto_a
    or-int/2addr v0, v4

    .line 276
    and-int/lit16 v4, v15, 0x380

    .line 277
    .line 278
    const/16 v6, 0x100

    .line 279
    .line 280
    if-ne v4, v6, :cond_e

    .line 281
    .line 282
    const/4 v6, 0x1

    .line 283
    goto :goto_b

    .line 284
    :cond_e
    move/from16 v6, v21

    .line 285
    .line 286
    :goto_b
    or-int/2addr v0, v6

    .line 287
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v6

    .line 291
    or-int/2addr v0, v6

    .line 292
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Enum;->ordinal()I

    .line 293
    .line 294
    .line 295
    move-result v6

    .line 296
    invoke-virtual {v11, v6}, Lz0/q;->e(I)Z

    .line 297
    .line 298
    .line 299
    move-result v6

    .line 300
    or-int/2addr v0, v6

    .line 301
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    if-nez v0, :cond_f

    .line 306
    .line 307
    if-ne v6, v12, :cond_10

    .line 308
    .line 309
    :cond_f
    move v0, v15

    .line 310
    goto :goto_c

    .line 311
    :cond_10
    move v0, v15

    .line 312
    goto :goto_d

    .line 313
    :goto_c
    new-instance v15, LS1/m;

    .line 314
    .line 315
    move-object/from16 v18, p2

    .line 316
    .line 317
    move-object/from16 v19, v3

    .line 318
    .line 319
    move-object/from16 v16, v5

    .line 320
    .line 321
    invoke-direct/range {v15 .. v20}, LS1/m;-><init>(LS1/L;Loi/a;LS1/T;Ljava/lang/String;LO1/n;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v11, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    move-object v6, v15

    .line 328
    :goto_d
    check-cast v6, Loi/l;

    .line 329
    .line 330
    invoke-static {v5, v6, v11}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v6

    .line 337
    const/16 v7, 0x20

    .line 338
    .line 339
    if-ne v2, v7, :cond_11

    .line 340
    .line 341
    const/4 v2, 0x1

    .line 342
    goto :goto_e

    .line 343
    :cond_11
    move/from16 v2, v21

    .line 344
    .line 345
    :goto_e
    or-int/2addr v2, v6

    .line 346
    const/16 v6, 0x100

    .line 347
    .line 348
    if-ne v4, v6, :cond_12

    .line 349
    .line 350
    const/4 v4, 0x1

    .line 351
    goto :goto_f

    .line 352
    :cond_12
    move/from16 v4, v21

    .line 353
    .line 354
    :goto_f
    or-int/2addr v2, v4

    .line 355
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v4

    .line 359
    or-int/2addr v2, v4

    .line 360
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Enum;->ordinal()I

    .line 361
    .line 362
    .line 363
    move-result v4

    .line 364
    invoke-virtual {v11, v4}, Lz0/q;->e(I)Z

    .line 365
    .line 366
    .line 367
    move-result v4

    .line 368
    or-int/2addr v2, v4

    .line 369
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v4

    .line 373
    if-nez v2, :cond_14

    .line 374
    .line 375
    if-ne v4, v12, :cond_13

    .line 376
    .line 377
    goto :goto_10

    .line 378
    :cond_13
    move-object/from16 v6, v20

    .line 379
    .line 380
    goto :goto_11

    .line 381
    :cond_14
    :goto_10
    new-instance v15, LS1/n;

    .line 382
    .line 383
    move-object/from16 v18, p2

    .line 384
    .line 385
    move-object/from16 v19, v3

    .line 386
    .line 387
    move-object/from16 v16, v5

    .line 388
    .line 389
    invoke-direct/range {v15 .. v20}, LS1/n;-><init>(LS1/L;Loi/a;LS1/T;Ljava/lang/String;LO1/n;)V

    .line 390
    .line 391
    .line 392
    move-object/from16 v6, v20

    .line 393
    .line 394
    invoke-virtual {v11, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 395
    .line 396
    .line 397
    move-object v4, v15

    .line 398
    :goto_11
    check-cast v4, Loi/a;

    .line 399
    .line 400
    invoke-virtual {v11, v4}, Lz0/q;->D(Loi/a;)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    and-int/lit8 v0, v0, 0xe

    .line 408
    .line 409
    const/4 v3, 0x4

    .line 410
    if-ne v0, v3, :cond_15

    .line 411
    .line 412
    const/16 v21, 0x1

    .line 413
    .line 414
    :cond_15
    or-int v0, v2, v21

    .line 415
    .line 416
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    if-nez v0, :cond_16

    .line 421
    .line 422
    if-ne v2, v12, :cond_17

    .line 423
    .line 424
    :cond_16
    new-instance v2, LS1/p;

    .line 425
    .line 426
    invoke-direct {v2, v5, v1}, LS1/p;-><init>(LS1/L;LS1/S;)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v11, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 430
    .line 431
    .line 432
    :cond_17
    check-cast v2, Loi/l;

    .line 433
    .line 434
    invoke-static {v1, v2, v11}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result v0

    .line 441
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v2

    .line 445
    if-nez v0, :cond_18

    .line 446
    .line 447
    if-ne v2, v12, :cond_19

    .line 448
    .line 449
    :cond_18
    new-instance v2, LS1/q;

    .line 450
    .line 451
    const/4 v0, 0x0

    .line 452
    invoke-direct {v2, v5, v0}, LS1/q;-><init>(LS1/L;Lkotlin/coroutines/Continuation;)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v11, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    :cond_19
    check-cast v2, Loi/p;

    .line 459
    .line 460
    invoke-static {v5, v2, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 461
    .line 462
    .line 463
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 464
    .line 465
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result v2

    .line 469
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v3

    .line 473
    if-nez v2, :cond_1a

    .line 474
    .line 475
    if-ne v3, v12, :cond_1b

    .line 476
    .line 477
    :cond_1a
    new-instance v3, LS1/r;

    .line 478
    .line 479
    const/4 v2, 0x0

    .line 480
    invoke-direct {v3, v5, v2}, LS1/r;-><init>(Landroid/view/ViewGroup;I)V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v11, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 484
    .line 485
    .line 486
    :cond_1b
    check-cast v3, Loi/l;

    .line 487
    .line 488
    invoke-static {v0, v3}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 489
    .line 490
    .line 491
    move-result-object v0

    .line 492
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    move-result v2

    .line 496
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 497
    .line 498
    .line 499
    move-result v3

    .line 500
    invoke-virtual {v11, v3}, Lz0/q;->e(I)Z

    .line 501
    .line 502
    .line 503
    move-result v3

    .line 504
    or-int/2addr v2, v3

    .line 505
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v3

    .line 509
    if-nez v2, :cond_1c

    .line 510
    .line 511
    if-ne v3, v12, :cond_1d

    .line 512
    .line 513
    :cond_1c
    new-instance v3, LS1/s;

    .line 514
    .line 515
    invoke-direct {v3, v5, v6}, LS1/s;-><init>(LS1/L;LO1/n;)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v11, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 519
    .line 520
    .line 521
    :cond_1d
    check-cast v3, Lm1/a0;

    .line 522
    .line 523
    iget-wide v4, v11, Lz0/q;->T:J

    .line 524
    .line 525
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 526
    .line 527
    .line 528
    move-result v2

    .line 529
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 530
    .line 531
    .line 532
    move-result-object v4

    .line 533
    invoke-static {v0, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 538
    .line 539
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 540
    .line 541
    .line 542
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 543
    .line 544
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 545
    .line 546
    .line 547
    iget-boolean v6, v11, Lz0/q;->S:Z

    .line 548
    .line 549
    if-eqz v6, :cond_1e

    .line 550
    .line 551
    invoke-virtual {v11, v5}, Lz0/q;->H(Loi/a;)V

    .line 552
    .line 553
    .line 554
    goto :goto_12

    .line 555
    :cond_1e
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 556
    .line 557
    .line 558
    :goto_12
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 559
    .line 560
    invoke-static {v3, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 561
    .line 562
    .line 563
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 564
    .line 565
    invoke-static {v4, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 566
    .line 567
    .line 568
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 569
    .line 570
    .line 571
    move-result-object v2

    .line 572
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 573
    .line 574
    invoke-static {v11, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 575
    .line 576
    .line 577
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 578
    .line 579
    invoke-static {v11, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 580
    .line 581
    .line 582
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 583
    .line 584
    invoke-static {v0, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 585
    .line 586
    .line 587
    const/4 v6, 0x1

    .line 588
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 589
    .line 590
    .line 591
    move-object/from16 v2, v17

    .line 592
    .line 593
    goto :goto_13

    .line 594
    :cond_1f
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 595
    .line 596
    .line 597
    move-object v2, v3

    .line 598
    :goto_13
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 599
    .line 600
    .line 601
    move-result-object v7

    .line 602
    if-eqz v7, :cond_20

    .line 603
    .line 604
    new-instance v0, LS1/t;

    .line 605
    .line 606
    move-object/from16 v3, p2

    .line 607
    .line 608
    move/from16 v6, p6

    .line 609
    .line 610
    move-object v4, v9

    .line 611
    move v5, v10

    .line 612
    invoke-direct/range {v0 .. v6}, LS1/t;-><init>(LS1/S;Loi/a;LS1/T;LH0/h;II)V

    .line 613
    .line 614
    .line 615
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 616
    .line 617
    :cond_20
    return-void
.end method

.method public static final b(Landroid/view/View;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    instance-of v0, p0, Landroid/view/WindowManager$LayoutParams;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p0, Landroid/view/WindowManager$LayoutParams;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    const/4 v0, 0x0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    iget p0, p0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 21
    .line 22
    and-int/lit16 p0, p0, 0x2000

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    return v0
.end method
