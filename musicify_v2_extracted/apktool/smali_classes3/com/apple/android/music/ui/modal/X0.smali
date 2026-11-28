.class public final Lcom/apple/android/music/ui/modal/X0;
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
    .locals 3

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lcom/apple/android/music/ui/modal/X0;->a:F

    .line 5
    .line 6
    const/16 v1, 0x10

    .line 7
    .line 8
    int-to-float v1, v1

    .line 9
    sput v1, Lcom/apple/android/music/ui/modal/X0;->b:F

    .line 10
    .line 11
    sput v1, Lcom/apple/android/music/ui/modal/X0;->c:F

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    int-to-float v2, v2

    .line 15
    sput v2, Lcom/apple/android/music/ui/modal/X0;->d:F

    .line 16
    .line 17
    sput v1, Lcom/apple/android/music/ui/modal/X0;->e:F

    .line 18
    .line 19
    sput v0, Lcom/apple/android/music/ui/modal/X0;->f:F

    .line 20
    .line 21
    return-void
.end method

.method public static final a(Ljava/lang/String;Loi/l;Loi/a;LO0/i$a;Ljava/lang/String;ZILz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v9, p4

    .line 8
    .line 9
    move/from16 v10, p5

    .line 10
    .line 11
    const-string v3, "title"

    .line 12
    .line 13
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v3, "onPinEntered"

    .line 17
    .line 18
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v3, "onDismissRequest"

    .line 22
    .line 23
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const v3, 0x57692ef7

    .line 27
    .line 28
    .line 29
    move-object/from16 v4, p7

    .line 30
    .line 31
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    invoke-virtual {v8, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    const/4 v3, 0x4

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v3, 0x2

    .line 44
    :goto_0
    or-int v3, p8, v3

    .line 45
    .line 46
    invoke-virtual {v8, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_1

    .line 51
    .line 52
    const/16 v4, 0x20

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    const/16 v4, 0x10

    .line 56
    .line 57
    :goto_1
    or-int/2addr v3, v4

    .line 58
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_2

    .line 63
    .line 64
    const/16 v4, 0x100

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    const/16 v4, 0x80

    .line 68
    .line 69
    :goto_2
    or-int/2addr v3, v4

    .line 70
    or-int/lit16 v3, v3, 0xc00

    .line 71
    .line 72
    invoke-virtual {v8, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-eqz v4, :cond_3

    .line 77
    .line 78
    const/16 v4, 0x4000

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_3
    const/16 v4, 0x2000

    .line 82
    .line 83
    :goto_3
    or-int/2addr v3, v4

    .line 84
    invoke-virtual {v8, v10}, Lz0/q;->c(Z)Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_4

    .line 89
    .line 90
    const/high16 v4, 0x20000

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_4
    const/high16 v4, 0x10000

    .line 94
    .line 95
    :goto_4
    or-int/2addr v3, v4

    .line 96
    move/from16 v11, p6

    .line 97
    .line 98
    invoke-virtual {v8, v11}, Lz0/q;->e(I)Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    const/high16 v6, 0x100000

    .line 103
    .line 104
    if-eqz v4, :cond_5

    .line 105
    .line 106
    move v4, v6

    .line 107
    goto :goto_5

    .line 108
    :cond_5
    const/high16 v4, 0x80000

    .line 109
    .line 110
    :goto_5
    or-int v12, v3, v4

    .line 111
    .line 112
    const v3, 0x92493

    .line 113
    .line 114
    .line 115
    and-int/2addr v3, v12

    .line 116
    const v4, 0x92492

    .line 117
    .line 118
    .line 119
    if-ne v3, v4, :cond_7

    .line 120
    .line 121
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    if-nez v3, :cond_6

    .line 126
    .line 127
    goto :goto_6

    .line 128
    :cond_6
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 129
    .line 130
    .line 131
    move-object/from16 v4, p3

    .line 132
    .line 133
    move-object v6, v8

    .line 134
    goto/16 :goto_d

    .line 135
    .line 136
    :cond_7
    :goto_6
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 137
    .line 138
    const v3, -0x6448d5e8

    .line 139
    .line 140
    .line 141
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 142
    .line 143
    .line 144
    const/high16 v3, 0x380000

    .line 145
    .line 146
    and-int/2addr v3, v12

    .line 147
    const/4 v4, 0x0

    .line 148
    if-ne v3, v6, :cond_8

    .line 149
    .line 150
    const/4 v3, 0x1

    .line 151
    goto :goto_7

    .line 152
    :cond_8
    move v3, v4

    .line 153
    :goto_7
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 158
    .line 159
    if-nez v3, :cond_9

    .line 160
    .line 161
    if-ne v6, v7, :cond_a

    .line 162
    .line 163
    :cond_9
    const-string v3, ""

    .line 164
    .line 165
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    :cond_a
    check-cast v6, Lz0/t0;

    .line 173
    .line 174
    const v3, -0x6448cd18

    .line 175
    .line 176
    .line 177
    invoke-static {v3, v8, v4}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    if-ne v3, v7, :cond_b

    .line 182
    .line 183
    new-instance v3, LT0/A;

    .line 184
    .line 185
    invoke-direct {v3}, LT0/A;-><init>()V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v8, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    :cond_b
    check-cast v3, LT0/A;

    .line 192
    .line 193
    invoke-virtual {v8, v4}, Lz0/q;->Y(Z)V

    .line 194
    .line 195
    .line 196
    sget-object v15, Lp1/o0;->p:Lz0/E1;

    .line 197
    .line 198
    invoke-virtual {v8, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v15

    .line 202
    check-cast v15, Lp1/a1;

    .line 203
    .line 204
    const v14, -0x6448bdfa

    .line 205
    .line 206
    .line 207
    invoke-virtual {v8, v14}, Lz0/q;->P(I)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v14

    .line 214
    if-ne v14, v7, :cond_c

    .line 215
    .line 216
    const/4 v14, 0x0

    .line 217
    invoke-static {v14}, LI/e;->a(F)LI/c;

    .line 218
    .line 219
    .line 220
    move-result-object v14

    .line 221
    invoke-virtual {v8, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    :cond_c
    check-cast v14, LI/c;

    .line 225
    .line 226
    invoke-virtual {v8, v4}, Lz0/q;->Y(Z)V

    .line 227
    .line 228
    .line 229
    sget-object v5, Lp1/o0;->h:Lz0/E1;

    .line 230
    .line 231
    invoke-virtual {v8, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    check-cast v5, LO1/c;

    .line 236
    .line 237
    sget v4, Lcom/apple/android/music/ui/modal/X0;->a:F

    .line 238
    .line 239
    invoke-interface {v5, v4}, LO1/c;->A1(F)F

    .line 240
    .line 241
    .line 242
    move-result v4

    .line 243
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 244
    .line 245
    const v0, -0x64488325

    .line 246
    .line 247
    .line 248
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v8, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    move/from16 v17, v0

    .line 256
    .line 257
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    const/4 v2, 0x0

    .line 262
    if-nez v17, :cond_d

    .line 263
    .line 264
    if-ne v0, v7, :cond_e

    .line 265
    .line 266
    :cond_d
    new-instance v0, Lcom/apple/android/music/ui/modal/R0;

    .line 267
    .line 268
    invoke-direct {v0, v3, v15, v2}, Lcom/apple/android/music/ui/modal/R0;-><init>(LT0/A;Lp1/a1;Lkotlin/coroutines/Continuation;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v8, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    :cond_e
    check-cast v0, Loi/p;

    .line 275
    .line 276
    const/4 v2, 0x0

    .line 277
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 278
    .line 279
    .line 280
    invoke-static {v5, v0, v8}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 281
    .line 282
    .line 283
    const v0, -0x64485fbd

    .line 284
    .line 285
    .line 286
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v8, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    if-nez v0, :cond_f

    .line 298
    .line 299
    if-ne v2, v7, :cond_10

    .line 300
    .line 301
    :cond_f
    new-instance v2, LCk/v;

    .line 302
    .line 303
    const/4 v0, 0x6

    .line 304
    invoke-direct {v2, v15, v0}, LCk/v;-><init>(Ljava/lang/Object;I)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v8, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    :cond_10
    check-cast v2, Loi/l;

    .line 311
    .line 312
    const/4 v0, 0x0

    .line 313
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 314
    .line 315
    .line 316
    invoke-static {v5, v2, v8}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 317
    .line 318
    .line 319
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    const v2, -0x64485314

    .line 324
    .line 325
    .line 326
    invoke-virtual {v8, v2}, Lz0/q;->P(I)V

    .line 327
    .line 328
    .line 329
    const/high16 v2, 0x70000

    .line 330
    .line 331
    and-int/2addr v2, v12

    .line 332
    const/high16 v5, 0x20000

    .line 333
    .line 334
    if-ne v2, v5, :cond_11

    .line 335
    .line 336
    const/4 v2, 0x1

    .line 337
    goto :goto_8

    .line 338
    :cond_11
    const/4 v2, 0x0

    .line 339
    :goto_8
    invoke-virtual {v8, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result v5

    .line 343
    or-int/2addr v2, v5

    .line 344
    invoke-virtual {v8, v4}, Lz0/q;->d(F)Z

    .line 345
    .line 346
    .line 347
    move-result v5

    .line 348
    or-int/2addr v2, v5

    .line 349
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v5

    .line 353
    if-nez v2, :cond_13

    .line 354
    .line 355
    if-ne v5, v7, :cond_12

    .line 356
    .line 357
    goto :goto_9

    .line 358
    :cond_12
    const/4 v2, 0x0

    .line 359
    goto :goto_a

    .line 360
    :cond_13
    :goto_9
    new-instance v5, Lcom/apple/android/music/ui/modal/S0;

    .line 361
    .line 362
    const/4 v2, 0x0

    .line 363
    invoke-direct {v5, v10, v14, v4, v2}, Lcom/apple/android/music/ui/modal/S0;-><init>(ZLI/c;FLkotlin/coroutines/Continuation;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v8, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    :goto_a
    check-cast v5, Loi/p;

    .line 370
    .line 371
    const/4 v4, 0x0

    .line 372
    invoke-virtual {v8, v4}, Lz0/q;->Y(Z)V

    .line 373
    .line 374
    .line 375
    invoke-static {v0, v5, v8}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 376
    .line 377
    .line 378
    const v0, -0x64481b23

    .line 379
    .line 380
    .line 381
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 382
    .line 383
    .line 384
    if-nez v9, :cond_14

    .line 385
    .line 386
    const/4 v4, 0x1

    .line 387
    :goto_b
    move-object/from16 v16, v2

    .line 388
    .line 389
    const/4 v0, 0x0

    .line 390
    goto :goto_c

    .line 391
    :cond_14
    new-instance v0, Lcom/apple/android/music/ui/modal/V0;

    .line 392
    .line 393
    invoke-direct {v0, v9, v10}, Lcom/apple/android/music/ui/modal/V0;-><init>(Ljava/lang/String;Z)V

    .line 394
    .line 395
    .line 396
    const v2, -0x22f11c7

    .line 397
    .line 398
    .line 399
    const/4 v4, 0x1

    .line 400
    invoke-static {v2, v4, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    goto :goto_b

    .line 405
    :goto_c
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 406
    .line 407
    .line 408
    new-instance v2, LS1/H;

    .line 409
    .line 410
    const/4 v5, 0x5

    .line 411
    invoke-direct {v2, v5, v0, v0}, LS1/H;-><init>(IZZ)V

    .line 412
    .line 413
    .line 414
    new-instance v0, LSb/t4;

    .line 415
    .line 416
    const/4 v5, 0x1

    .line 417
    invoke-direct {v0, v1, v5}, LSb/t4;-><init>(Ljava/lang/Object;I)V

    .line 418
    .line 419
    .line 420
    const v5, 0x427428dd

    .line 421
    .line 422
    .line 423
    invoke-static {v5, v4, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 424
    .line 425
    .line 426
    move-result-object v17

    .line 427
    new-instance v0, Lcom/apple/android/music/ui/modal/T0;

    .line 428
    .line 429
    move-object v5, v1

    .line 430
    move-object v7, v15

    .line 431
    move-object/from16 v1, p2

    .line 432
    .line 433
    move-object v15, v2

    .line 434
    move-object v2, v6

    .line 435
    move-object v6, v14

    .line 436
    move v14, v4

    .line 437
    move-object v4, v3

    .line 438
    move-object/from16 v3, p1

    .line 439
    .line 440
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/ui/modal/T0;-><init>(Loi/a;Lz0/t0;Loi/l;LT0/A;Ljava/lang/String;LI/c;Lp1/a1;)V

    .line 441
    .line 442
    .line 443
    const v1, -0x3f787af5

    .line 444
    .line 445
    .line 446
    invoke-static {v1, v14, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 447
    .line 448
    .line 449
    move-result-object v5

    .line 450
    shr-int/lit8 v0, v12, 0x6

    .line 451
    .line 452
    and-int/lit8 v0, v0, 0xe

    .line 453
    .line 454
    const v1, 0x30db0

    .line 455
    .line 456
    .line 457
    or-int v7, v0, v1

    .line 458
    .line 459
    move-object v6, v8

    .line 460
    const/4 v8, 0x0

    .line 461
    move-object/from16 v0, p2

    .line 462
    .line 463
    move-object v1, v13

    .line 464
    move-object v2, v15

    .line 465
    move-object/from16 v4, v16

    .line 466
    .line 467
    move-object/from16 v3, v17

    .line 468
    .line 469
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/ui/modal/p;->b(Loi/a;LO0/i;LS1/H;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 470
    .line 471
    .line 472
    move-object v4, v1

    .line 473
    :goto_d
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 474
    .line 475
    .line 476
    move-result-object v12

    .line 477
    if-eqz v12, :cond_15

    .line 478
    .line 479
    new-instance v0, Lcom/apple/android/music/ui/modal/P0;

    .line 480
    .line 481
    move-object/from16 v1, p0

    .line 482
    .line 483
    move-object/from16 v2, p1

    .line 484
    .line 485
    move-object/from16 v3, p2

    .line 486
    .line 487
    move/from16 v8, p8

    .line 488
    .line 489
    move-object v5, v9

    .line 490
    move v6, v10

    .line 491
    move v7, v11

    .line 492
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/ui/modal/P0;-><init>(Ljava/lang/String;Loi/l;Loi/a;LO0/i$a;Ljava/lang/String;ZII)V

    .line 493
    .line 494
    .line 495
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 496
    .line 497
    :cond_15
    return-void
.end method

.method public static final b(LO0/i;Lz0/n;II)V
    .locals 4

    .line 1
    const v0, 0x15d3fc86

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1, p2}, Lz0/q;->e(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p3

    .line 18
    invoke-virtual {p1, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v1, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr v0, v1

    .line 30
    and-int/lit8 v0, v0, 0x13

    .line 31
    .line 32
    const/16 v1, 0x12

    .line 33
    .line 34
    if-ne v0, v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_3
    :goto_2
    sget-object v0, Lp1/o0;->n:Lz0/E1;

    .line 48
    .line 49
    sget-object v1, LO1/n;->Ltr:LO1/n;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, Lcom/apple/android/music/ui/modal/W0;

    .line 56
    .line 57
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/ui/modal/W0;-><init>(LO0/i;I)V

    .line 58
    .line 59
    .line 60
    const v2, 0x1caa0fc6

    .line 61
    .line 62
    .line 63
    const/4 v3, 0x1

    .line 64
    invoke-static {v2, v3, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const/16 v2, 0x38

    .line 69
    .line 70
    invoke-static {v0, v1, p1, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 71
    .line 72
    .line 73
    :goto_3
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    new-instance v0, Lcom/apple/android/music/ui/modal/Q0;

    .line 80
    .line 81
    invoke-direct {v0, p2, p3, p0}, Lcom/apple/android/music/ui/modal/Q0;-><init>(IILO0/i;)V

    .line 82
    .line 83
    .line 84
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 85
    .line 86
    :cond_4
    return-void
.end method
