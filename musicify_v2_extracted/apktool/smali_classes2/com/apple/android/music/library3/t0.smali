.class public final Lcom/apple/android/music/library3/t0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:LU1/n;

.field public final synthetic c:Loi/a;

.field public final synthetic d:LU5/x;

.field public final synthetic e:LQ7/e;

.field public final synthetic f:Lcom/apple/android/music/collection/mediaapi/fragment/U0;


# direct methods
.method public constructor <init>(Lz0/t0;LU1/n;Loi/a;LU5/x;LQ7/e;Lcom/apple/android/music/collection/mediaapi/fragment/U0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/t0;->a:Lz0/t0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library3/t0;->b:LU1/n;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library3/t0;->c:Loi/a;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/library3/t0;->d:LU5/x;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/library3/t0;->e:LQ7/e;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/library3/t0;->f:Lcom/apple/android/music/collection/mediaapi/fragment/U0;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 49

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    move-object/from16 v8, p1

    .line 7
    .line 8
    check-cast v8, Lz0/n;

    .line 9
    .line 10
    move-object/from16 v4, p2

    .line 11
    .line 12
    check-cast v4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    const/4 v11, 0x3

    .line 19
    and-int/2addr v4, v11

    .line 20
    if-ne v4, v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-nez v4, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {v8}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_a

    .line 33
    .line 34
    :cond_1
    :goto_0
    iget-object v4, v0, Lcom/apple/android/music/library3/t0;->a:Lz0/t0;

    .line 35
    .line 36
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    invoke-interface {v4, v5}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object v12, v0, Lcom/apple/android/music/library3/t0;->b:LU1/n;

    .line 42
    .line 43
    iget v13, v12, LU1/j;->b:I

    .line 44
    .line 45
    invoke-virtual {v12}, LU1/n;->n()V

    .line 46
    .line 47
    .line 48
    const v4, -0x2061ae29

    .line 49
    .line 50
    .line 51
    invoke-interface {v8, v4}, Lz0/n;->P(I)V

    .line 52
    .line 53
    .line 54
    const v4, 0x7f0705ef

    .line 55
    .line 56
    .line 57
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    invoke-virtual {v12, v5}, LU1/j;->f(F)LU1/j$b;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    invoke-virtual {v12, v4}, LU1/j;->d(F)LU1/j$b;

    .line 70
    .line 71
    .line 72
    move-result-object v16

    .line 73
    const v14, 0x7f0705f2

    .line 74
    .line 75
    .line 76
    invoke-static {v8, v14}, LE1/M;->f(Lz0/n;I)F

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    invoke-virtual {v12, v4}, LU1/j;->g(F)LU1/j$a;

    .line 81
    .line 82
    .line 83
    move-result-object v15

    .line 84
    invoke-static {v8, v14}, LE1/M;->f(Lz0/n;I)F

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    invoke-virtual {v12, v4}, LU1/j;->c(F)LU1/j$a;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {v12}, LU1/n;->m()LU1/n$b;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    iget-object v6, v6, LU1/n$b;->a:LU1/n;

    .line 97
    .line 98
    invoke-virtual {v6}, LU1/n;->l()LU1/g;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-virtual {v6}, LU1/n;->l()LU1/g;

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    invoke-virtual {v6}, LU1/n;->l()LU1/g;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    move/from16 v23, v13

    .line 111
    .line 112
    invoke-virtual {v6}, LU1/n;->l()LU1/g;

    .line 113
    .line 114
    .line 115
    move-result-object v13

    .line 116
    move-object/from16 p1, v13

    .line 117
    .line 118
    invoke-virtual {v6}, LU1/n;->l()LU1/g;

    .line 119
    .line 120
    .line 121
    move-result-object v13

    .line 122
    invoke-virtual {v6}, LU1/n;->l()LU1/g;

    .line 123
    .line 124
    .line 125
    move-result-object v21

    .line 126
    new-array v6, v1, [LU1/D;

    .line 127
    .line 128
    aput-object p1, v6, v2

    .line 129
    .line 130
    aput-object v10, v6, v3

    .line 131
    .line 132
    int-to-float v14, v2

    .line 133
    move/from16 v17, v3

    .line 134
    .line 135
    new-instance v3, LU1/E;

    .line 136
    .line 137
    invoke-virtual {v12}, LU1/j;->h()I

    .line 138
    .line 139
    .line 140
    move-result v18

    .line 141
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    invoke-direct {v3, v11}, LU1/D;-><init>(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    new-instance v11, LY1/a;

    .line 149
    .line 150
    new-array v1, v2, [C

    .line 151
    .line 152
    invoke-direct {v11, v1}, LY1/b;-><init>([C)V

    .line 153
    .line 154
    .line 155
    move v1, v2

    .line 156
    :goto_1
    const/4 v2, 0x2

    .line 157
    if-ge v1, v2, :cond_2

    .line 158
    .line 159
    aget-object v2, v6, v1

    .line 160
    .line 161
    invoke-virtual {v2}, LU1/D;->a()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-static {v2}, LY1/h;->s(Ljava/lang/String;)LY1/h;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    invoke-virtual {v11, v2}, LY1/b;->s(LY1/c;)V

    .line 174
    .line 175
    .line 176
    add-int/lit8 v1, v1, 0x1

    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_2
    invoke-virtual {v12, v3}, LU1/j;->b(LU1/D;)LY1/f;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    const-string v2, "type"

    .line 184
    .line 185
    move-object/from16 v19, v6

    .line 186
    .line 187
    const-string v6, "barrier"

    .line 188
    .line 189
    invoke-virtual {v1, v2, v6}, LY1/b;->R(Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    const-string v2, "direction"

    .line 193
    .line 194
    const-string v6, "bottom"

    .line 195
    .line 196
    invoke-virtual {v1, v2, v6}, LY1/b;->R(Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    const-string v2, "margin"

    .line 200
    .line 201
    invoke-virtual {v1, v2, v14}, LY1/b;->Q(Ljava/lang/String;F)V

    .line 202
    .line 203
    .line 204
    const-string v2, "contains"

    .line 205
    .line 206
    invoke-virtual {v1, v2, v11}, LY1/b;->P(Ljava/lang/String;LY1/c;)V

    .line 207
    .line 208
    .line 209
    const/16 v1, 0xf

    .line 210
    .line 211
    invoke-virtual {v12, v1}, LU1/j;->j(I)V

    .line 212
    .line 213
    .line 214
    const/4 v1, 0x0

    .line 215
    const/4 v2, 0x2

    .line 216
    :goto_2
    if-ge v1, v2, :cond_3

    .line 217
    .line 218
    aget-object v6, v19, v1

    .line 219
    .line 220
    invoke-virtual {v6}, LU1/D;->hashCode()I

    .line 221
    .line 222
    .line 223
    move-result v6

    .line 224
    invoke-virtual {v12, v6}, LU1/j;->j(I)V

    .line 225
    .line 226
    .line 227
    add-int/lit8 v1, v1, 0x1

    .line 228
    .line 229
    goto :goto_2

    .line 230
    :cond_3
    invoke-static {v14}, Ljava/lang/Float;->hashCode(F)I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    invoke-virtual {v12, v1}, LU1/j;->j(I)V

    .line 235
    .line 236
    .line 237
    new-instance v1, LU1/j$a;

    .line 238
    .line 239
    iget-object v2, v3, LU1/D;->a:Ljava/lang/Object;

    .line 240
    .line 241
    const/4 v6, 0x0

    .line 242
    invoke-direct {v1, v2, v6, v3}, LU1/j$a;-><init>(Ljava/lang/Object;ILU1/D;)V

    .line 243
    .line 244
    .line 245
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 246
    .line 247
    const/4 v3, 0x0

    .line 248
    const/4 v11, 0x3

    .line 249
    invoke-static {v2, v3, v11}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 250
    .line 251
    .line 252
    move-result-object v29

    .line 253
    const v6, -0x3ad97de6

    .line 254
    .line 255
    .line 256
    invoke-interface {v8, v6}, Lz0/n;->P(I)V

    .line 257
    .line 258
    .line 259
    iget-object v6, v0, Lcom/apple/android/music/library3/t0;->d:LU5/x;

    .line 260
    .line 261
    invoke-interface {v8, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v14

    .line 265
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v11

    .line 269
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 270
    .line 271
    if-nez v14, :cond_4

    .line 272
    .line 273
    if-ne v11, v3, :cond_5

    .line 274
    .line 275
    :cond_4
    new-instance v11, LRi/j;

    .line 276
    .line 277
    move/from16 v14, v17

    .line 278
    .line 279
    invoke-direct {v11, v6, v14}, LRi/j;-><init>(Ljava/lang/Object;I)V

    .line 280
    .line 281
    .line 282
    invoke-interface {v8, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    :cond_5
    move-object/from16 v33, v11

    .line 286
    .line 287
    check-cast v33, Loi/a;

    .line 288
    .line 289
    invoke-interface {v8}, Lz0/n;->J()V

    .line 290
    .line 291
    .line 292
    const/16 v31, 0x0

    .line 293
    .line 294
    const/16 v34, 0xf

    .line 295
    .line 296
    const/16 v30, 0x0

    .line 297
    .line 298
    const/16 v32, 0x0

    .line 299
    .line 300
    invoke-static/range {v29 .. v34}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 301
    .line 302
    .line 303
    move-result-object v6

    .line 304
    const v11, -0x3ad9712f

    .line 305
    .line 306
    .line 307
    invoke-interface {v8, v11}, Lz0/n;->P(I)V

    .line 308
    .line 309
    .line 310
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v11

    .line 314
    if-ne v11, v3, :cond_6

    .line 315
    .line 316
    sget-object v11, Lcom/apple/android/music/library3/j0;->a:Lcom/apple/android/music/library3/j0;

    .line 317
    .line 318
    invoke-interface {v8, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    :cond_6
    check-cast v11, Loi/l;

    .line 322
    .line 323
    invoke-interface {v8}, Lz0/n;->J()V

    .line 324
    .line 325
    .line 326
    invoke-static {v6, v7, v11}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 327
    .line 328
    .line 329
    move-result-object v6

    .line 330
    const/4 v11, 0x0

    .line 331
    invoke-static {v6, v8, v11}, Lcom/apple/android/music/library3/v0;->a(LO0/i;Lz0/n;I)V

    .line 332
    .line 333
    .line 334
    iget-object v11, v0, Lcom/apple/android/music/library3/t0;->e:LQ7/e;

    .line 335
    .line 336
    iget v6, v11, LQ7/e;->c:I

    .line 337
    .line 338
    const/4 v14, 0x6

    .line 339
    invoke-static {v6, v8, v14}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 340
    .line 341
    .line 342
    move-result-object v6

    .line 343
    const v14, 0x7f0705f8

    .line 344
    .line 345
    .line 346
    move-object/from16 v17, v6

    .line 347
    .line 348
    invoke-static {v8, v14}, LE1/M;->f(Lz0/n;I)F

    .line 349
    .line 350
    .line 351
    move-result v6

    .line 352
    invoke-static {v2, v6}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 353
    .line 354
    .line 355
    move-result-object v6

    .line 356
    invoke-static {v8, v14}, LE1/M;->f(Lz0/n;I)F

    .line 357
    .line 358
    .line 359
    move-result v14

    .line 360
    invoke-static {v6, v14}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 361
    .line 362
    .line 363
    move-result-object v6

    .line 364
    const v14, -0x3ad93352

    .line 365
    .line 366
    .line 367
    invoke-interface {v8, v14}, Lz0/n;->P(I)V

    .line 368
    .line 369
    .line 370
    invoke-interface {v8, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v14

    .line 374
    invoke-interface {v8, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result v18

    .line 378
    or-int v14, v14, v18

    .line 379
    .line 380
    invoke-interface {v8, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    move-result v18

    .line 384
    or-int v14, v14, v18

    .line 385
    .line 386
    move-object/from16 v19, v7

    .line 387
    .line 388
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v7

    .line 392
    if-nez v14, :cond_7

    .line 393
    .line 394
    if-ne v7, v3, :cond_8

    .line 395
    .line 396
    :cond_7
    new-instance v7, Lcom/apple/android/music/library3/k0;

    .line 397
    .line 398
    invoke-direct {v7, v5, v15, v4}, Lcom/apple/android/music/library3/k0;-><init>(LU1/j$b;LU1/j$a;LU1/j$a;)V

    .line 399
    .line 400
    .line 401
    invoke-interface {v8, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 402
    .line 403
    .line 404
    :cond_8
    check-cast v7, Loi/l;

    .line 405
    .line 406
    invoke-interface {v8}, Lz0/n;->J()V

    .line 407
    .line 408
    .line 409
    invoke-static {v6, v9, v7}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 410
    .line 411
    .line 412
    move-result-object v6

    .line 413
    const v5, 0x7f0603f2

    .line 414
    .line 415
    .line 416
    move-object v7, v4

    .line 417
    invoke-static {v8, v5}, Lu1/a;->a(Lz0/n;I)J

    .line 418
    .line 419
    .line 420
    move-result-wide v4

    .line 421
    move-object v14, v7

    .line 422
    new-instance v7, LV0/r;

    .line 423
    .line 424
    move-object/from16 v25, v12

    .line 425
    .line 426
    const/4 v12, 0x5

    .line 427
    invoke-direct {v7, v4, v5, v12}, LV0/r;-><init>(JI)V

    .line 428
    .line 429
    .line 430
    move-object/from16 v18, v9

    .line 431
    .line 432
    const/16 v9, 0x6030

    .line 433
    .line 434
    move-object v4, v10

    .line 435
    const/16 v10, 0x28

    .line 436
    .line 437
    const-string v5, ""

    .line 438
    .line 439
    move-object/from16 v27, v13

    .line 440
    .line 441
    move-object/from16 v28, v14

    .line 442
    .line 443
    move-object/from16 v13, v18

    .line 444
    .line 445
    move-object/from16 v12, v19

    .line 446
    .line 447
    move-object/from16 v0, v21

    .line 448
    .line 449
    move-object v14, v4

    .line 450
    move-object/from16 v4, v17

    .line 451
    .line 452
    invoke-static/range {v4 .. v10}, LK/A0;->b(Lb1/d;Ljava/lang/String;LO0/i;LV0/r;Lz0/n;II)V

    .line 453
    .line 454
    .line 455
    const v4, 0x7f0705f1

    .line 456
    .line 457
    .line 458
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 459
    .line 460
    .line 461
    move-result v4

    .line 462
    iget-object v5, v11, LQ7/e;->b:Ljava/lang/String;

    .line 463
    .line 464
    const-string v29, ""

    .line 465
    .line 466
    if-nez v5, :cond_9

    .line 467
    .line 468
    move-object/from16 v5, v29

    .line 469
    .line 470
    :cond_9
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 471
    .line 472
    invoke-interface {v8, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v7

    .line 476
    check-cast v7, Lbc/g;

    .line 477
    .line 478
    iget-object v7, v7, Lbc/g;->n:Lg8/a;

    .line 479
    .line 480
    invoke-virtual {v7, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 481
    .line 482
    .line 483
    move-result-object v7

    .line 484
    sget-object v9, LRb/n;->d:Lz0/E1;

    .line 485
    .line 486
    invoke-interface {v8, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v10

    .line 490
    check-cast v10, Lbc/a;

    .line 491
    .line 492
    move-object/from16 v30, v5

    .line 493
    .line 494
    move-object/from16 v31, v6

    .line 495
    .line 496
    iget-wide v5, v10, Lbc/a;->z:J

    .line 497
    .line 498
    const v10, -0x3ad8b282

    .line 499
    .line 500
    .line 501
    invoke-interface {v8, v10}, Lz0/n;->P(I)V

    .line 502
    .line 503
    .line 504
    invoke-interface {v8, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 505
    .line 506
    .line 507
    move-result v10

    .line 508
    invoke-interface {v8, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    move-result v17

    .line 512
    or-int v10, v10, v17

    .line 513
    .line 514
    invoke-interface {v8, v4}, Lz0/n;->d(F)Z

    .line 515
    .line 516
    .line 517
    move-result v17

    .line 518
    or-int v10, v10, v17

    .line 519
    .line 520
    invoke-interface {v8, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 521
    .line 522
    .line 523
    move-result v17

    .line 524
    or-int v10, v10, v17

    .line 525
    .line 526
    invoke-interface {v8, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    move-result v17

    .line 530
    or-int v10, v10, v17

    .line 531
    .line 532
    move-object/from16 v22, v1

    .line 533
    .line 534
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object v1

    .line 538
    if-nez v10, :cond_b

    .line 539
    .line 540
    if-ne v1, v3, :cond_a

    .line 541
    .line 542
    goto :goto_3

    .line 543
    :cond_a
    move/from16 v19, v4

    .line 544
    .line 545
    move-object/from16 v18, v13

    .line 546
    .line 547
    goto :goto_4

    .line 548
    :cond_b
    :goto_3
    new-instance v17, Lcom/apple/android/music/library3/l0;

    .line 549
    .line 550
    move/from16 v20, v4

    .line 551
    .line 552
    move-object/from16 v19, v12

    .line 553
    .line 554
    move-object/from16 v18, v13

    .line 555
    .line 556
    move-object/from16 v21, v15

    .line 557
    .line 558
    invoke-direct/range {v17 .. v22}, Lcom/apple/android/music/library3/l0;-><init>(LU1/g;LU1/g;FLU1/j$a;LU1/j$a;)V

    .line 559
    .line 560
    .line 561
    move-object/from16 v1, v17

    .line 562
    .line 563
    move/from16 v19, v20

    .line 564
    .line 565
    invoke-interface {v8, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 566
    .line 567
    .line 568
    :goto_4
    check-cast v1, Loi/l;

    .line 569
    .line 570
    invoke-interface {v8}, Lz0/n;->J()V

    .line 571
    .line 572
    .line 573
    invoke-static {v2, v14, v1}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 574
    .line 575
    .line 576
    move-result-object v1

    .line 577
    new-instance v4, LK1/h;

    .line 578
    .line 579
    const/4 v10, 0x5

    .line 580
    invoke-direct {v4, v10}, LK1/h;-><init>(I)V

    .line 581
    .line 582
    .line 583
    move-object/from16 v12, v27

    .line 584
    .line 585
    const/16 v27, 0x180

    .line 586
    .line 587
    move-object/from16 v13, v28

    .line 588
    .line 589
    const v28, 0x1ebf8

    .line 590
    .line 591
    .line 592
    move-object/from16 v17, v9

    .line 593
    .line 594
    move-object/from16 v15, v25

    .line 595
    .line 596
    move-object/from16 v25, v8

    .line 597
    .line 598
    const-wide/16 v8, 0x0

    .line 599
    .line 600
    move/from16 v26, v10

    .line 601
    .line 602
    const/4 v10, 0x0

    .line 603
    move-object/from16 v20, v11

    .line 604
    .line 605
    const/4 v11, 0x0

    .line 606
    move-object/from16 v21, v12

    .line 607
    .line 608
    const/4 v12, 0x0

    .line 609
    move-object/from16 v32, v13

    .line 610
    .line 611
    move-object/from16 v33, v14

    .line 612
    .line 613
    const-wide/16 v13, 0x0

    .line 614
    .line 615
    move-object/from16 v34, v15

    .line 616
    .line 617
    const/4 v15, 0x0

    .line 618
    move-object/from16 v36, v17

    .line 619
    .line 620
    move-object/from16 v35, v18

    .line 621
    .line 622
    const-wide/16 v17, 0x0

    .line 623
    .line 624
    move/from16 v37, v19

    .line 625
    .line 626
    const/16 v19, 0x2

    .line 627
    .line 628
    move-object/from16 v38, v20

    .line 629
    .line 630
    const/16 v20, 0x0

    .line 631
    .line 632
    move-object/from16 v39, v21

    .line 633
    .line 634
    const/16 v21, 0x0

    .line 635
    .line 636
    move-object/from16 v40, v22

    .line 637
    .line 638
    const/16 v22, 0x0

    .line 639
    .line 640
    move/from16 v41, v23

    .line 641
    .line 642
    const/16 v23, 0x0

    .line 643
    .line 644
    move/from16 v42, v26

    .line 645
    .line 646
    const/16 v26, 0x0

    .line 647
    .line 648
    move-object/from16 v24, v31

    .line 649
    .line 650
    move-object/from16 v31, v0

    .line 651
    .line 652
    move-object/from16 v0, v24

    .line 653
    .line 654
    move-object/from16 v46, p1

    .line 655
    .line 656
    move-object/from16 p1, v2

    .line 657
    .line 658
    move-object/from16 v24, v7

    .line 659
    .line 660
    move-object/from16 v45, v32

    .line 661
    .line 662
    move-object/from16 v2, v33

    .line 663
    .line 664
    move-object/from16 v43, v34

    .line 665
    .line 666
    move/from16 v48, v37

    .line 667
    .line 668
    move-object/from16 v47, v39

    .line 669
    .line 670
    move/from16 v44, v41

    .line 671
    .line 672
    move-object/from16 v32, v3

    .line 673
    .line 674
    move-wide v6, v5

    .line 675
    move-object/from16 v33, v16

    .line 676
    .line 677
    move-object/from16 v3, v36

    .line 678
    .line 679
    move-object v5, v1

    .line 680
    move-object/from16 v16, v4

    .line 681
    .line 682
    move-object/from16 v4, v30

    .line 683
    .line 684
    move-object/from16 v1, v38

    .line 685
    .line 686
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 687
    .line 688
    .line 689
    move-object/from16 v8, v25

    .line 690
    .line 691
    const v4, -0x3ad870ed

    .line 692
    .line 693
    .line 694
    invoke-interface {v8, v4}, Lz0/n;->P(I)V

    .line 695
    .line 696
    .line 697
    iget-object v4, v1, LQ7/e;->d:Ljava/lang/String;

    .line 698
    .line 699
    if-eqz v4, :cond_c

    .line 700
    .line 701
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 702
    .line 703
    .line 704
    move-result v4

    .line 705
    if-nez v4, :cond_d

    .line 706
    .line 707
    :cond_c
    move-object/from16 v38, v1

    .line 708
    .line 709
    move-object/from16 v34, v32

    .line 710
    .line 711
    move-object/from16 v2, v35

    .line 712
    .line 713
    move/from16 v3, v48

    .line 714
    .line 715
    move-object/from16 v1, p1

    .line 716
    .line 717
    move-object/from16 v32, v0

    .line 718
    .line 719
    move-object/from16 v0, v40

    .line 720
    .line 721
    goto/16 :goto_7

    .line 722
    .line 723
    :cond_d
    invoke-interface {v8, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v4

    .line 727
    check-cast v4, Lbc/g;

    .line 728
    .line 729
    iget-object v4, v4, Lbc/g;->t:Lg8/a;

    .line 730
    .line 731
    invoke-virtual {v4, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 732
    .line 733
    .line 734
    move-result-object v24

    .line 735
    invoke-interface {v8, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 736
    .line 737
    .line 738
    move-result-object v3

    .line 739
    check-cast v3, Lbc/a;

    .line 740
    .line 741
    iget-wide v6, v3, Lbc/a;->A:J

    .line 742
    .line 743
    const v3, -0x3ad846ab

    .line 744
    .line 745
    .line 746
    invoke-interface {v8, v3}, Lz0/n;->P(I)V

    .line 747
    .line 748
    .line 749
    invoke-interface {v8, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 750
    .line 751
    .line 752
    move-result v3

    .line 753
    move-object/from16 v4, v40

    .line 754
    .line 755
    invoke-interface {v8, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 756
    .line 757
    .line 758
    move-result v5

    .line 759
    or-int/2addr v3, v5

    .line 760
    move-object/from16 v13, v35

    .line 761
    .line 762
    invoke-interface {v8, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 763
    .line 764
    .line 765
    move-result v5

    .line 766
    or-int/2addr v3, v5

    .line 767
    move-object/from16 v5, v33

    .line 768
    .line 769
    invoke-interface {v8, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 770
    .line 771
    .line 772
    move-result v9

    .line 773
    or-int/2addr v3, v9

    .line 774
    move/from16 v9, v48

    .line 775
    .line 776
    invoke-interface {v8, v9}, Lz0/n;->d(F)Z

    .line 777
    .line 778
    .line 779
    move-result v10

    .line 780
    or-int/2addr v3, v10

    .line 781
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 782
    .line 783
    .line 784
    move-result-object v10

    .line 785
    if-nez v3, :cond_f

    .line 786
    .line 787
    move-object/from16 v3, v32

    .line 788
    .line 789
    if-ne v10, v3, :cond_e

    .line 790
    .line 791
    goto :goto_5

    .line 792
    :cond_e
    move-object/from16 v22, v4

    .line 793
    .line 794
    move-object v2, v5

    .line 795
    move/from16 v19, v9

    .line 796
    .line 797
    move-object/from16 v18, v13

    .line 798
    .line 799
    goto :goto_6

    .line 800
    :cond_f
    move-object/from16 v3, v32

    .line 801
    .line 802
    :goto_5
    new-instance v14, Lcom/apple/android/music/library3/m0;

    .line 803
    .line 804
    move-object v15, v2

    .line 805
    move-object/from16 v16, v4

    .line 806
    .line 807
    move-object/from16 v18, v5

    .line 808
    .line 809
    move/from16 v19, v9

    .line 810
    .line 811
    move-object/from16 v17, v13

    .line 812
    .line 813
    invoke-direct/range {v14 .. v19}, Lcom/apple/android/music/library3/m0;-><init>(LU1/g;LU1/j$a;LU1/g;LU1/j$b;F)V

    .line 814
    .line 815
    .line 816
    move-object/from16 v22, v16

    .line 817
    .line 818
    move-object/from16 v2, v18

    .line 819
    .line 820
    move-object/from16 v18, v17

    .line 821
    .line 822
    invoke-interface {v8, v14}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 823
    .line 824
    .line 825
    move-object v10, v14

    .line 826
    :goto_6
    check-cast v10, Loi/l;

    .line 827
    .line 828
    invoke-interface {v8}, Lz0/n;->J()V

    .line 829
    .line 830
    .line 831
    move-object/from16 v5, p1

    .line 832
    .line 833
    move-object/from16 v4, v46

    .line 834
    .line 835
    invoke-static {v5, v4, v10}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 836
    .line 837
    .line 838
    move-result-object v4

    .line 839
    const/16 v27, 0x0

    .line 840
    .line 841
    const v28, 0x1fff8

    .line 842
    .line 843
    .line 844
    move-object v9, v5

    .line 845
    move-object v5, v4

    .line 846
    iget-object v4, v1, LQ7/e;->d:Ljava/lang/String;

    .line 847
    .line 848
    move-object/from16 v25, v8

    .line 849
    .line 850
    move-object v10, v9

    .line 851
    const-wide/16 v8, 0x0

    .line 852
    .line 853
    move-object v11, v10

    .line 854
    const/4 v10, 0x0

    .line 855
    move-object v12, v11

    .line 856
    const/4 v11, 0x0

    .line 857
    move-object v13, v12

    .line 858
    const/4 v12, 0x0

    .line 859
    move-object v15, v13

    .line 860
    const-wide/16 v13, 0x0

    .line 861
    .line 862
    move-object/from16 v16, v15

    .line 863
    .line 864
    const/4 v15, 0x0

    .line 865
    move-object/from16 v17, v16

    .line 866
    .line 867
    const/16 v16, 0x0

    .line 868
    .line 869
    move-object/from16 v20, v17

    .line 870
    .line 871
    move-object/from16 v35, v18

    .line 872
    .line 873
    const-wide/16 v17, 0x0

    .line 874
    .line 875
    move/from16 v48, v19

    .line 876
    .line 877
    const/16 v19, 0x0

    .line 878
    .line 879
    move-object/from16 v21, v20

    .line 880
    .line 881
    const/16 v20, 0x0

    .line 882
    .line 883
    move-object/from16 v23, v21

    .line 884
    .line 885
    const/16 v21, 0x0

    .line 886
    .line 887
    move-object/from16 v40, v22

    .line 888
    .line 889
    const/16 v22, 0x0

    .line 890
    .line 891
    move-object/from16 v26, v23

    .line 892
    .line 893
    const/16 v23, 0x0

    .line 894
    .line 895
    move-object/from16 v32, v26

    .line 896
    .line 897
    const/16 v26, 0x0

    .line 898
    .line 899
    move-object/from16 v38, v1

    .line 900
    .line 901
    move-object/from16 v33, v2

    .line 902
    .line 903
    move-object/from16 v34, v3

    .line 904
    .line 905
    move-object/from16 v1, v32

    .line 906
    .line 907
    move-object/from16 v2, v35

    .line 908
    .line 909
    move/from16 v3, v48

    .line 910
    .line 911
    move-object/from16 v32, v0

    .line 912
    .line 913
    move-object/from16 v0, v40

    .line 914
    .line 915
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 916
    .line 917
    .line 918
    move-object/from16 v8, v25

    .line 919
    .line 920
    :goto_7
    invoke-interface {v8}, Lz0/n;->J()V

    .line 921
    .line 922
    .line 923
    const v4, 0x7f0705f2

    .line 924
    .line 925
    .line 926
    invoke-static {v8, v4}, LE1/M;->f(Lz0/n;I)F

    .line 927
    .line 928
    .line 929
    move-result v4

    .line 930
    const v5, 0x7f0701f0

    .line 931
    .line 932
    .line 933
    invoke-static {v8, v5}, LE1/M;->f(Lz0/n;I)F

    .line 934
    .line 935
    .line 936
    move-result v5

    .line 937
    invoke-static {v1, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 938
    .line 939
    .line 940
    move-result-object v5

    .line 941
    const v6, 0x7f060412

    .line 942
    .line 943
    .line 944
    invoke-static {v8, v6}, Lu1/a;->a(Lz0/n;I)J

    .line 945
    .line 946
    .line 947
    move-result-wide v6

    .line 948
    sget-object v9, LV0/a0;->a:LV0/a0$a;

    .line 949
    .line 950
    invoke-static {v5, v6, v7, v9}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 951
    .line 952
    .line 953
    move-result-object v5

    .line 954
    const v6, -0x3ad7d7ec

    .line 955
    .line 956
    .line 957
    invoke-interface {v8, v6}, Lz0/n;->P(I)V

    .line 958
    .line 959
    .line 960
    invoke-interface {v8, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 961
    .line 962
    .line 963
    move-result v6

    .line 964
    invoke-interface {v8, v3}, Lz0/n;->d(F)Z

    .line 965
    .line 966
    .line 967
    move-result v7

    .line 968
    or-int/2addr v6, v7

    .line 969
    invoke-interface {v8, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 970
    .line 971
    .line 972
    move-result v7

    .line 973
    or-int/2addr v6, v7

    .line 974
    move-object/from16 v7, v31

    .line 975
    .line 976
    invoke-interface {v8, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 977
    .line 978
    .line 979
    move-result v9

    .line 980
    or-int/2addr v6, v9

    .line 981
    invoke-interface {v8, v4}, Lz0/n;->d(F)Z

    .line 982
    .line 983
    .line 984
    move-result v9

    .line 985
    or-int/2addr v6, v9

    .line 986
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 987
    .line 988
    .line 989
    move-result-object v9

    .line 990
    if-nez v6, :cond_11

    .line 991
    .line 992
    move-object/from16 v6, v34

    .line 993
    .line 994
    if-ne v9, v6, :cond_10

    .line 995
    .line 996
    goto :goto_8

    .line 997
    :cond_10
    move-object v13, v2

    .line 998
    move v2, v4

    .line 999
    move-object v0, v7

    .line 1000
    goto :goto_9

    .line 1001
    :cond_11
    move-object/from16 v6, v34

    .line 1002
    .line 1003
    :goto_8
    new-instance v17, Lcom/apple/android/music/library3/n0;

    .line 1004
    .line 1005
    move-object/from16 v20, v0

    .line 1006
    .line 1007
    move-object/from16 v18, v2

    .line 1008
    .line 1009
    move/from16 v19, v3

    .line 1010
    .line 1011
    move/from16 v22, v4

    .line 1012
    .line 1013
    move-object/from16 v21, v7

    .line 1014
    .line 1015
    invoke-direct/range {v17 .. v22}, Lcom/apple/android/music/library3/n0;-><init>(LU1/g;FLU1/j$a;LU1/g;F)V

    .line 1016
    .line 1017
    .line 1018
    move-object/from16 v9, v17

    .line 1019
    .line 1020
    move-object/from16 v13, v18

    .line 1021
    .line 1022
    move-object/from16 v0, v21

    .line 1023
    .line 1024
    move/from16 v2, v22

    .line 1025
    .line 1026
    invoke-interface {v8, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1027
    .line 1028
    .line 1029
    :goto_9
    check-cast v9, Loi/l;

    .line 1030
    .line 1031
    invoke-interface {v8}, Lz0/n;->J()V

    .line 1032
    .line 1033
    .line 1034
    move-object/from16 v12, v47

    .line 1035
    .line 1036
    invoke-static {v5, v12, v9}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v4

    .line 1040
    invoke-static {v4, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 1041
    .line 1042
    .line 1043
    move-object/from16 v4, v38

    .line 1044
    .line 1045
    iget-object v4, v4, LQ7/e;->e:Ljava/lang/String;

    .line 1046
    .line 1047
    if-nez v4, :cond_12

    .line 1048
    .line 1049
    move-object/from16 v4, v29

    .line 1050
    .line 1051
    :cond_12
    move-object/from16 v5, v32

    .line 1052
    .line 1053
    invoke-interface {v8, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v5

    .line 1057
    check-cast v5, Lbc/g;

    .line 1058
    .line 1059
    iget-object v5, v5, Lbc/g;->l:Lg8/a;

    .line 1060
    .line 1061
    invoke-virtual {v5, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v24

    .line 1065
    const v5, 0x7f060081

    .line 1066
    .line 1067
    .line 1068
    invoke-static {v8, v5}, Lu1/a;->a(Lz0/n;I)J

    .line 1069
    .line 1070
    .line 1071
    move-result-wide v9

    .line 1072
    const/4 v5, 0x0

    .line 1073
    const/4 v11, 0x3

    .line 1074
    invoke-static {v1, v5, v11}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v1

    .line 1078
    const v5, -0x3ad76350

    .line 1079
    .line 1080
    .line 1081
    invoke-interface {v8, v5}, Lz0/n;->P(I)V

    .line 1082
    .line 1083
    .line 1084
    invoke-interface {v8, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1085
    .line 1086
    .line 1087
    move-result v5

    .line 1088
    move-object/from16 v7, v33

    .line 1089
    .line 1090
    invoke-interface {v8, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1091
    .line 1092
    .line 1093
    move-result v11

    .line 1094
    or-int/2addr v5, v11

    .line 1095
    invoke-interface {v8, v3}, Lz0/n;->d(F)Z

    .line 1096
    .line 1097
    .line 1098
    move-result v11

    .line 1099
    or-int/2addr v5, v11

    .line 1100
    invoke-interface {v8, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1101
    .line 1102
    .line 1103
    move-result v11

    .line 1104
    or-int/2addr v5, v11

    .line 1105
    move-object/from16 v14, v45

    .line 1106
    .line 1107
    invoke-interface {v8, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1108
    .line 1109
    .line 1110
    move-result v11

    .line 1111
    or-int/2addr v5, v11

    .line 1112
    invoke-interface {v8, v2}, Lz0/n;->d(F)Z

    .line 1113
    .line 1114
    .line 1115
    move-result v11

    .line 1116
    or-int/2addr v5, v11

    .line 1117
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v11

    .line 1121
    if-nez v5, :cond_13

    .line 1122
    .line 1123
    if-ne v11, v6, :cond_14

    .line 1124
    .line 1125
    :cond_13
    move-object/from16 v45, v14

    .line 1126
    .line 1127
    new-instance v14, Lcom/apple/android/music/library3/o0;

    .line 1128
    .line 1129
    move/from16 v20, v2

    .line 1130
    .line 1131
    move/from16 v17, v3

    .line 1132
    .line 1133
    move-object/from16 v16, v7

    .line 1134
    .line 1135
    move-object/from16 v18, v12

    .line 1136
    .line 1137
    move-object v15, v13

    .line 1138
    move-object/from16 v19, v45

    .line 1139
    .line 1140
    invoke-direct/range {v14 .. v20}, Lcom/apple/android/music/library3/o0;-><init>(LU1/g;LU1/j$b;FLU1/g;LU1/j$a;F)V

    .line 1141
    .line 1142
    .line 1143
    invoke-interface {v8, v14}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1144
    .line 1145
    .line 1146
    move-object v11, v14

    .line 1147
    :cond_14
    check-cast v11, Loi/l;

    .line 1148
    .line 1149
    invoke-interface {v8}, Lz0/n;->J()V

    .line 1150
    .line 1151
    .line 1152
    invoke-static {v1, v0, v11}, LU1/n;->k(LO0/i;LU1/g;Loi/l;)LO0/i;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v12

    .line 1156
    const v0, -0x3ad716e5

    .line 1157
    .line 1158
    .line 1159
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 1160
    .line 1161
    .line 1162
    move-object/from16 v0, p0

    .line 1163
    .line 1164
    iget-object v1, v0, Lcom/apple/android/music/library3/t0;->f:Lcom/apple/android/music/collection/mediaapi/fragment/U0;

    .line 1165
    .line 1166
    invoke-interface {v8, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 1167
    .line 1168
    .line 1169
    move-result v2

    .line 1170
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v3

    .line 1174
    if-nez v2, :cond_15

    .line 1175
    .line 1176
    if-ne v3, v6, :cond_16

    .line 1177
    .line 1178
    :cond_15
    new-instance v3, Lcom/apple/android/music/library3/p0;

    .line 1179
    .line 1180
    const/4 v6, 0x0

    .line 1181
    invoke-direct {v3, v1, v6}, Lcom/apple/android/music/library3/p0;-><init>(Ljava/lang/Object;I)V

    .line 1182
    .line 1183
    .line 1184
    invoke-interface {v8, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 1185
    .line 1186
    .line 1187
    :cond_16
    move-object/from16 v16, v3

    .line 1188
    .line 1189
    check-cast v16, Loi/a;

    .line 1190
    .line 1191
    invoke-interface {v8}, Lz0/n;->J()V

    .line 1192
    .line 1193
    .line 1194
    const/4 v14, 0x0

    .line 1195
    const/16 v17, 0xf

    .line 1196
    .line 1197
    const/4 v13, 0x0

    .line 1198
    const/4 v15, 0x0

    .line 1199
    invoke-static/range {v12 .. v17}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v5

    .line 1203
    new-instance v1, LK1/h;

    .line 1204
    .line 1205
    const/4 v2, 0x5

    .line 1206
    invoke-direct {v1, v2}, LK1/h;-><init>(I)V

    .line 1207
    .line 1208
    .line 1209
    const/16 v27, 0x0

    .line 1210
    .line 1211
    const v28, 0x1fbf8

    .line 1212
    .line 1213
    .line 1214
    move-object/from16 v25, v8

    .line 1215
    .line 1216
    move-wide v6, v9

    .line 1217
    const-wide/16 v8, 0x0

    .line 1218
    .line 1219
    const/4 v10, 0x0

    .line 1220
    const/4 v11, 0x0

    .line 1221
    const/4 v12, 0x0

    .line 1222
    const-wide/16 v13, 0x0

    .line 1223
    .line 1224
    const/4 v15, 0x0

    .line 1225
    const-wide/16 v17, 0x0

    .line 1226
    .line 1227
    const/16 v19, 0x0

    .line 1228
    .line 1229
    const/16 v20, 0x0

    .line 1230
    .line 1231
    const/16 v21, 0x0

    .line 1232
    .line 1233
    const/16 v22, 0x0

    .line 1234
    .line 1235
    const/16 v23, 0x0

    .line 1236
    .line 1237
    const/16 v26, 0x0

    .line 1238
    .line 1239
    move-object/from16 v16, v1

    .line 1240
    .line 1241
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 1242
    .line 1243
    .line 1244
    move-object/from16 v8, v25

    .line 1245
    .line 1246
    invoke-interface {v8}, Lz0/n;->J()V

    .line 1247
    .line 1248
    .line 1249
    move-object/from16 v15, v43

    .line 1250
    .line 1251
    iget v1, v15, LU1/j;->b:I

    .line 1252
    .line 1253
    move/from16 v2, v44

    .line 1254
    .line 1255
    if-eq v1, v2, :cond_17

    .line 1256
    .line 1257
    sget-object v1, Lz0/V;->a:Lz0/S;

    .line 1258
    .line 1259
    iget-object v0, v0, Lcom/apple/android/music/library3/t0;->c:Loi/a;

    .line 1260
    .line 1261
    invoke-interface {v8, v0}, Lz0/n;->D(Loi/a;)V

    .line 1262
    .line 1263
    .line 1264
    :cond_17
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1265
    .line 1266
    return-object v0
.end method
