.class public final LH/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:J

.field public static final synthetic b:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    const/16 v2, 0x20

    .line 5
    .line 6
    shl-long v2, v0, v2

    .line 7
    .line 8
    const-wide v4, 0xffffffffL

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    and-long/2addr v0, v4

    .line 14
    or-long/2addr v0, v2

    .line 15
    sput-wide v0, LH/c;->a:J

    .line 16
    .line 17
    return-void
.end method

.method public static final a(LI/C0;LO0/i;Loi/l;LO0/c;Loi/l;Loi/r;Lz0/n;II)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<S:",
            "Ljava/lang/Object;",
            ">(",
            "LI/C0<",
            "TS;>;",
            "LO0/i;",
            "Loi/l<",
            "-",
            "LH/q<",
            "TS;>;",
            "LH/b0;",
            ">;",
            "LO0/c;",
            "Loi/l<",
            "-TS;+",
            "Ljava/lang/Object;",
            ">;",
            "Loi/r<",
            "-",
            "LH/m;",
            "-TS;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v8, p7

    .line 8
    .line 9
    const v0, 0x1e804e2f

    .line 10
    .line 11
    .line 12
    move-object/from16 v2, p6

    .line 13
    .line 14
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v9

    .line 18
    and-int/lit8 v0, v8, 0x6

    .line 19
    .line 20
    const/4 v2, 0x4

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    move v0, v2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x2

    .line 32
    :goto_0
    or-int/2addr v0, v8

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v0, v8

    .line 35
    :goto_1
    and-int/lit8 v4, v8, 0x30

    .line 36
    .line 37
    if-nez v4, :cond_3

    .line 38
    .line 39
    invoke-virtual {v9, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    const/16 v4, 0x20

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v4, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v0, v4

    .line 51
    :cond_3
    and-int/lit16 v4, v8, 0x180

    .line 52
    .line 53
    if-nez v4, :cond_5

    .line 54
    .line 55
    invoke-virtual {v9, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_4

    .line 60
    .line 61
    const/16 v4, 0x100

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/16 v4, 0x80

    .line 65
    .line 66
    :goto_3
    or-int/2addr v0, v4

    .line 67
    :cond_5
    and-int/lit8 v4, p8, 0x4

    .line 68
    .line 69
    if-eqz v4, :cond_7

    .line 70
    .line 71
    or-int/lit16 v0, v0, 0xc00

    .line 72
    .line 73
    :cond_6
    move-object/from16 v5, p3

    .line 74
    .line 75
    goto :goto_5

    .line 76
    :cond_7
    and-int/lit16 v5, v8, 0xc00

    .line 77
    .line 78
    if-nez v5, :cond_6

    .line 79
    .line 80
    move-object/from16 v5, p3

    .line 81
    .line 82
    invoke-virtual {v9, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_8

    .line 87
    .line 88
    const/16 v6, 0x800

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_8
    const/16 v6, 0x400

    .line 92
    .line 93
    :goto_4
    or-int/2addr v0, v6

    .line 94
    :goto_5
    and-int/lit8 v6, p8, 0x8

    .line 95
    .line 96
    if-eqz v6, :cond_a

    .line 97
    .line 98
    or-int/lit16 v0, v0, 0x6000

    .line 99
    .line 100
    :cond_9
    move-object/from16 v10, p4

    .line 101
    .line 102
    goto :goto_7

    .line 103
    :cond_a
    and-int/lit16 v10, v8, 0x6000

    .line 104
    .line 105
    if-nez v10, :cond_9

    .line 106
    .line 107
    move-object/from16 v10, p4

    .line 108
    .line 109
    invoke-virtual {v9, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    if-eqz v11, :cond_b

    .line 114
    .line 115
    const/16 v11, 0x4000

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_b
    const/16 v11, 0x2000

    .line 119
    .line 120
    :goto_6
    or-int/2addr v0, v11

    .line 121
    :goto_7
    const/high16 v11, 0x30000

    .line 122
    .line 123
    and-int/2addr v11, v8

    .line 124
    if-nez v11, :cond_d

    .line 125
    .line 126
    move-object/from16 v11, p5

    .line 127
    .line 128
    invoke-virtual {v9, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v12

    .line 132
    if-eqz v12, :cond_c

    .line 133
    .line 134
    const/high16 v12, 0x20000

    .line 135
    .line 136
    goto :goto_8

    .line 137
    :cond_c
    const/high16 v12, 0x10000

    .line 138
    .line 139
    :goto_8
    or-int/2addr v0, v12

    .line 140
    goto :goto_9

    .line 141
    :cond_d
    move-object/from16 v11, p5

    .line 142
    .line 143
    :goto_9
    const v12, 0x12493

    .line 144
    .line 145
    .line 146
    and-int/2addr v12, v0

    .line 147
    const v13, 0x12492

    .line 148
    .line 149
    .line 150
    if-eq v12, v13, :cond_e

    .line 151
    .line 152
    const/4 v12, 0x1

    .line 153
    goto :goto_a

    .line 154
    :cond_e
    const/4 v12, 0x0

    .line 155
    :goto_a
    and-int/lit8 v13, v0, 0x1

    .line 156
    .line 157
    invoke-virtual {v9, v13, v12}, Lz0/q;->s(IZ)Z

    .line 158
    .line 159
    .line 160
    move-result v12

    .line 161
    if-eqz v12, :cond_36

    .line 162
    .line 163
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 164
    .line 165
    if-eqz v4, :cond_f

    .line 166
    .line 167
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 168
    .line 169
    move-object v13, v4

    .line 170
    goto :goto_b

    .line 171
    :cond_f
    move-object v13, v5

    .line 172
    :goto_b
    if-eqz v6, :cond_11

    .line 173
    .line 174
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    if-ne v4, v12, :cond_10

    .line 179
    .line 180
    sget-object v4, LH/c$d;->a:LH/c$d;

    .line 181
    .line 182
    invoke-virtual {v9, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    :cond_10
    check-cast v4, Loi/l;

    .line 186
    .line 187
    move-object v10, v4

    .line 188
    :cond_11
    sget-object v4, Lp1/o0;->n:Lz0/E1;

    .line 189
    .line 190
    invoke-virtual {v9, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    check-cast v4, LO1/n;

    .line 195
    .line 196
    and-int/lit8 v0, v0, 0xe

    .line 197
    .line 198
    if-ne v0, v2, :cond_12

    .line 199
    .line 200
    const/4 v5, 0x1

    .line 201
    goto :goto_c

    .line 202
    :cond_12
    const/4 v5, 0x0

    .line 203
    :goto_c
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    if-nez v5, :cond_13

    .line 208
    .line 209
    if-ne v6, v12, :cond_14

    .line 210
    .line 211
    :cond_13
    new-instance v6, LH/r;

    .line 212
    .line 213
    invoke-direct {v6, v1, v13, v4}, LH/r;-><init>(LI/C0;LO0/c;LO1/n;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v9, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_14
    check-cast v6, LH/r;

    .line 220
    .line 221
    if-ne v0, v2, :cond_15

    .line 222
    .line 223
    const/4 v5, 0x1

    .line 224
    goto :goto_d

    .line 225
    :cond_15
    const/4 v5, 0x0

    .line 226
    :goto_d
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v15

    .line 230
    iget-object v14, v1, LI/C0;->a:LI/b0;

    .line 231
    .line 232
    if-nez v5, :cond_16

    .line 233
    .line 234
    if-ne v15, v12, :cond_17

    .line 235
    .line 236
    :cond_16
    iget-object v5, v14, LI/b0;->b:Lz0/C0;

    .line 237
    .line 238
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    new-instance v15, LM0/q;

    .line 247
    .line 248
    invoke-direct {v15}, LM0/q;-><init>()V

    .line 249
    .line 250
    .line 251
    invoke-static {v5}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    check-cast v5, Ljava/util/Collection;

    .line 256
    .line 257
    invoke-virtual {v15, v5}, LM0/q;->addAll(Ljava/util/Collection;)Z

    .line 258
    .line 259
    .line 260
    invoke-virtual {v9, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    :cond_17
    move-object v5, v15

    .line 264
    check-cast v5, LM0/q;

    .line 265
    .line 266
    if-ne v0, v2, :cond_18

    .line 267
    .line 268
    const/4 v0, 0x1

    .line 269
    goto :goto_e

    .line 270
    :cond_18
    const/4 v0, 0x0

    .line 271
    :goto_e
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    if-nez v0, :cond_19

    .line 276
    .line 277
    if-ne v2, v12, :cond_1a

    .line 278
    .line 279
    :cond_19
    invoke-static {}, LF/W;->b()LF/K;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    invoke-virtual {v9, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    :cond_1a
    move-object v15, v2

    .line 287
    check-cast v15, LF/K;

    .line 288
    .line 289
    iget-object v0, v14, LI/b0;->b:Lz0/C0;

    .line 290
    .line 291
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    invoke-virtual {v5, v0}, LM0/q;->contains(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v0

    .line 299
    if-nez v0, :cond_1b

    .line 300
    .line 301
    invoke-virtual {v5}, LM0/q;->clear()V

    .line 302
    .line 303
    .line 304
    iget-object v0, v14, LI/b0;->b:Lz0/C0;

    .line 305
    .line 306
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-virtual {v5, v0}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    :cond_1b
    iget-object v0, v14, LI/b0;->b:Lz0/C0;

    .line 314
    .line 315
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    iget-object v2, v1, LI/C0;->d:Lz0/C0;

    .line 320
    .line 321
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    iget-object v1, v14, LI/b0;->b:Lz0/C0;

    .line 330
    .line 331
    if-eqz v0, :cond_20

    .line 332
    .line 333
    invoke-virtual {v5}, LM0/q;->size()I

    .line 334
    .line 335
    .line 336
    move-result v0

    .line 337
    const/4 v14, 0x1

    .line 338
    if-ne v0, v14, :cond_1c

    .line 339
    .line 340
    const/4 v0, 0x0

    .line 341
    invoke-virtual {v5, v0}, LM0/q;->get(I)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v14

    .line 345
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    invoke-static {v14, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v0

    .line 353
    if-nez v0, :cond_1d

    .line 354
    .line 355
    :cond_1c
    invoke-virtual {v5}, LM0/q;->clear()V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-virtual {v5, v0}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    :cond_1d
    iget v0, v15, LF/V;->e:I

    .line 366
    .line 367
    const/4 v14, 0x1

    .line 368
    if-ne v0, v14, :cond_1e

    .line 369
    .line 370
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    invoke-virtual {v15, v0}, LF/V;->b(Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result v0

    .line 378
    if-eqz v0, :cond_1f

    .line 379
    .line 380
    :cond_1e
    invoke-virtual {v15}, LF/K;->g()V

    .line 381
    .line 382
    .line 383
    :cond_1f
    iput-object v13, v6, LH/r;->b:LO0/c;

    .line 384
    .line 385
    iput-object v4, v6, LH/r;->c:LO1/n;

    .line 386
    .line 387
    :cond_20
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v4

    .line 395
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v0

    .line 399
    if-nez v0, :cond_24

    .line 400
    .line 401
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    invoke-virtual {v5, v0}, LM0/q;->contains(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    if-nez v0, :cond_24

    .line 410
    .line 411
    invoke-virtual {v5}, LM0/q;->listIterator()Ljava/util/ListIterator;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    const/4 v4, 0x0

    .line 416
    :goto_f
    move-object v14, v0

    .line 417
    check-cast v14, LM0/u;

    .line 418
    .line 419
    invoke-virtual {v14}, LM0/u;->hasNext()Z

    .line 420
    .line 421
    .line 422
    move-result v16

    .line 423
    move-object/from16 p3, v0

    .line 424
    .line 425
    if-eqz v16, :cond_22

    .line 426
    .line 427
    invoke-virtual {v14}, LM0/u;->next()Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v14

    .line 431
    invoke-interface {v10, v14}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v14

    .line 435
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    invoke-interface {v10, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    invoke-static {v14, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v0

    .line 447
    if-eqz v0, :cond_21

    .line 448
    .line 449
    :goto_10
    const/4 v0, -0x1

    .line 450
    goto :goto_11

    .line 451
    :cond_21
    add-int/lit8 v4, v4, 0x1

    .line 452
    .line 453
    move-object/from16 v0, p3

    .line 454
    .line 455
    goto :goto_f

    .line 456
    :cond_22
    const/4 v4, -0x1

    .line 457
    goto :goto_10

    .line 458
    :goto_11
    if-ne v4, v0, :cond_23

    .line 459
    .line 460
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    invoke-virtual {v5, v0}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    goto :goto_12

    .line 468
    :cond_23
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v0

    .line 472
    invoke-virtual {v5, v4, v0}, LM0/q;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    :cond_24
    :goto_12
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    invoke-virtual {v15, v0}, LF/V;->b(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v0

    .line 483
    if-eqz v0, :cond_26

    .line 484
    .line 485
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    invoke-virtual {v15, v0}, LF/V;->b(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    move-result v0

    .line 493
    if-nez v0, :cond_25

    .line 494
    .line 495
    goto :goto_13

    .line 496
    :cond_25
    const v0, 0x72cb6333

    .line 497
    .line 498
    .line 499
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 500
    .line 501
    .line 502
    const/4 v0, 0x0

    .line 503
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 504
    .line 505
    .line 506
    move-object v0, v3

    .line 507
    move-object v1, v6

    .line 508
    goto :goto_15

    .line 509
    :cond_26
    :goto_13
    const v0, 0x75350ad1

    .line 510
    .line 511
    .line 512
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 513
    .line 514
    .line 515
    invoke-virtual {v15}, LF/K;->g()V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v5}, LM0/q;->size()I

    .line 519
    .line 520
    .line 521
    move-result v14

    .line 522
    const/4 v0, 0x0

    .line 523
    :goto_14
    if-ge v0, v14, :cond_27

    .line 524
    .line 525
    invoke-virtual {v5, v0}, LM0/q;->get(I)Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    move-result-object v2

    .line 529
    move v1, v0

    .line 530
    new-instance v0, LH/c$e;

    .line 531
    .line 532
    move-object v4, v6

    .line 533
    move-object v6, v11

    .line 534
    move v11, v1

    .line 535
    move-object/from16 v1, p0

    .line 536
    .line 537
    invoke-direct/range {v0 .. v6}, LH/c$e;-><init>(LI/C0;Ljava/lang/Object;Loi/l;LH/r;LM0/q;Loi/r;)V

    .line 538
    .line 539
    .line 540
    move-object v1, v3

    .line 541
    move-object v3, v0

    .line 542
    move-object v0, v1

    .line 543
    move-object v1, v4

    .line 544
    const v4, -0x16ceaa7

    .line 545
    .line 546
    .line 547
    const/4 v6, 0x1

    .line 548
    invoke-static {v4, v6, v3, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    invoke-virtual {v15, v2, v3}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 553
    .line 554
    .line 555
    add-int/lit8 v2, v11, 0x1

    .line 556
    .line 557
    move-object/from16 v11, p5

    .line 558
    .line 559
    move-object v3, v0

    .line 560
    move-object v6, v1

    .line 561
    move v0, v2

    .line 562
    goto :goto_14

    .line 563
    :cond_27
    move-object v0, v3

    .line 564
    move-object v1, v6

    .line 565
    const/4 v2, 0x0

    .line 566
    invoke-virtual {v9, v2}, Lz0/q;->Y(Z)V

    .line 567
    .line 568
    .line 569
    :goto_15
    invoke-virtual/range {p0 .. p0}, LI/C0;->e()LI/C0$b;

    .line 570
    .line 571
    .line 572
    move-result-object v2

    .line 573
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    move-result v3

    .line 577
    invoke-virtual {v9, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    move-result v2

    .line 581
    or-int/2addr v2, v3

    .line 582
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object v3

    .line 586
    if-nez v2, :cond_28

    .line 587
    .line 588
    if-ne v3, v12, :cond_29

    .line 589
    .line 590
    :cond_28
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v2

    .line 594
    move-object v3, v2

    .line 595
    check-cast v3, LH/b0;

    .line 596
    .line 597
    invoke-virtual {v9, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 598
    .line 599
    .line 600
    :cond_29
    check-cast v3, LH/b0;

    .line 601
    .line 602
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 603
    .line 604
    .line 605
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 606
    .line 607
    .line 608
    move-result v2

    .line 609
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 610
    .line 611
    .line 612
    move-result-object v4

    .line 613
    if-nez v2, :cond_2a

    .line 614
    .line 615
    if-ne v4, v12, :cond_2b

    .line 616
    .line 617
    :cond_2a
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 618
    .line 619
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 620
    .line 621
    .line 622
    move-result-object v4

    .line 623
    invoke-virtual {v9, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 624
    .line 625
    .line 626
    :cond_2b
    check-cast v4, Lz0/t0;

    .line 627
    .line 628
    iget-object v2, v3, LH/b0;->d:LH/b1;

    .line 629
    .line 630
    invoke-static {v2, v9}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 631
    .line 632
    .line 633
    move-result-object v11

    .line 634
    move-object v6, v1

    .line 635
    iget-object v1, v6, LH/r;->a:LI/C0;

    .line 636
    .line 637
    iget-object v2, v1, LI/C0;->a:LI/b0;

    .line 638
    .line 639
    iget-object v2, v2, LI/b0;->b:Lz0/C0;

    .line 640
    .line 641
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 642
    .line 643
    .line 644
    move-result-object v2

    .line 645
    iget-object v3, v1, LI/C0;->d:Lz0/C0;

    .line 646
    .line 647
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 648
    .line 649
    .line 650
    move-result-object v3

    .line 651
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 652
    .line 653
    .line 654
    move-result v2

    .line 655
    if-eqz v2, :cond_2c

    .line 656
    .line 657
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 658
    .line 659
    invoke-interface {v4, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 660
    .line 661
    .line 662
    goto :goto_16

    .line 663
    :cond_2c
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v2

    .line 667
    if-eqz v2, :cond_2d

    .line 668
    .line 669
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 670
    .line 671
    invoke-interface {v4, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 672
    .line 673
    .line 674
    :cond_2d
    :goto_16
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 675
    .line 676
    .line 677
    move-result-object v2

    .line 678
    check-cast v2, Ljava/lang/Boolean;

    .line 679
    .line 680
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 681
    .line 682
    .line 683
    move-result v2

    .line 684
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 685
    .line 686
    if-eqz v2, :cond_31

    .line 687
    .line 688
    const v2, 0x50a652f9

    .line 689
    .line 690
    .line 691
    invoke-virtual {v9, v2}, Lz0/q;->P(I)V

    .line 692
    .line 693
    .line 694
    sget-object v2, LI/i1;->h:LI/T0;

    .line 695
    .line 696
    move-object v3, v5

    .line 697
    const/4 v5, 0x0

    .line 698
    move-object v4, v6

    .line 699
    const/4 v6, 0x2

    .line 700
    move-object/from16 v16, v3

    .line 701
    .line 702
    const/4 v3, 0x0

    .line 703
    move-object/from16 v17, v9

    .line 704
    .line 705
    move-object v9, v4

    .line 706
    move-object/from16 v4, v17

    .line 707
    .line 708
    invoke-static/range {v1 .. v6}, LI/P0;->b(LI/C0;LI/T0;Ljava/lang/String;Lz0/n;II)LI/C0$a;

    .line 709
    .line 710
    .line 711
    move-result-object v1

    .line 712
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    move-result v2

    .line 716
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 717
    .line 718
    .line 719
    move-result-object v3

    .line 720
    if-nez v2, :cond_2e

    .line 721
    .line 722
    if-ne v3, v12, :cond_30

    .line 723
    .line 724
    :cond_2e
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 725
    .line 726
    .line 727
    move-result-object v2

    .line 728
    check-cast v2, LH/a1;

    .line 729
    .line 730
    if-eqz v2, :cond_2f

    .line 731
    .line 732
    invoke-interface {v2}, LH/a1;->a()Z

    .line 733
    .line 734
    .line 735
    move-result v2

    .line 736
    if-nez v2, :cond_2f

    .line 737
    .line 738
    goto :goto_17

    .line 739
    :cond_2f
    invoke-static {v14}, LKf/f;->g(LO0/i;)LO0/i;

    .line 740
    .line 741
    .line 742
    move-result-object v14

    .line 743
    :goto_17
    invoke-virtual {v4, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 744
    .line 745
    .line 746
    move-object v3, v14

    .line 747
    :cond_30
    move-object v14, v3

    .line 748
    check-cast v14, LO0/i;

    .line 749
    .line 750
    const/4 v2, 0x0

    .line 751
    invoke-virtual {v4, v2}, Lz0/q;->Y(Z)V

    .line 752
    .line 753
    .line 754
    goto :goto_18

    .line 755
    :cond_31
    move-object/from16 v16, v5

    .line 756
    .line 757
    move-object v4, v9

    .line 758
    const/4 v2, 0x0

    .line 759
    move-object v9, v6

    .line 760
    const v1, 0x50aa6233

    .line 761
    .line 762
    .line 763
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 764
    .line 765
    .line 766
    invoke-virtual {v4, v2}, Lz0/q;->Y(Z)V

    .line 767
    .line 768
    .line 769
    const/4 v1, 0x0

    .line 770
    iput-object v1, v9, LH/r;->f:LI/C0$a$a;

    .line 771
    .line 772
    :goto_18
    new-instance v2, LH/r$b;

    .line 773
    .line 774
    invoke-direct {v2, v1, v11, v9}, LH/r$b;-><init>(LI/C0$a;Lz0/t0;LH/r;)V

    .line 775
    .line 776
    .line 777
    invoke-interface {v14, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 778
    .line 779
    .line 780
    move-result-object v1

    .line 781
    invoke-interface {v7, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 782
    .line 783
    .line 784
    move-result-object v1

    .line 785
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 786
    .line 787
    .line 788
    move-result-object v2

    .line 789
    if-ne v2, v12, :cond_32

    .line 790
    .line 791
    new-instance v2, LH/l;

    .line 792
    .line 793
    invoke-direct {v2, v9}, LH/l;-><init>(LH/r;)V

    .line 794
    .line 795
    .line 796
    invoke-virtual {v4, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 797
    .line 798
    .line 799
    :cond_32
    check-cast v2, LH/l;

    .line 800
    .line 801
    iget-wide v5, v4, Lz0/q;->T:J

    .line 802
    .line 803
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 804
    .line 805
    .line 806
    move-result v3

    .line 807
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 808
    .line 809
    .line 810
    move-result-object v5

    .line 811
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 812
    .line 813
    .line 814
    move-result-object v1

    .line 815
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 816
    .line 817
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 818
    .line 819
    .line 820
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 821
    .line 822
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 823
    .line 824
    .line 825
    iget-boolean v9, v4, Lz0/q;->S:Z

    .line 826
    .line 827
    if-eqz v9, :cond_33

    .line 828
    .line 829
    invoke-virtual {v4, v6}, Lz0/q;->H(Loi/a;)V

    .line 830
    .line 831
    .line 832
    goto :goto_19

    .line 833
    :cond_33
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 834
    .line 835
    .line 836
    :goto_19
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 837
    .line 838
    invoke-static {v2, v6, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 839
    .line 840
    .line 841
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 842
    .line 843
    invoke-static {v5, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 844
    .line 845
    .line 846
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 847
    .line 848
    .line 849
    move-result-object v2

    .line 850
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 851
    .line 852
    invoke-static {v4, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 853
    .line 854
    .line 855
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 856
    .line 857
    invoke-static {v4, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 858
    .line 859
    .line 860
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 861
    .line 862
    invoke-static {v1, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 863
    .line 864
    .line 865
    const v1, -0x334534ba    # -9.793387E7f

    .line 866
    .line 867
    .line 868
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 869
    .line 870
    .line 871
    invoke-virtual/range {v16 .. v16}, LM0/q;->size()I

    .line 872
    .line 873
    .line 874
    move-result v1

    .line 875
    const/4 v2, 0x0

    .line 876
    :goto_1a
    if-ge v2, v1, :cond_35

    .line 877
    .line 878
    move-object/from16 v5, v16

    .line 879
    .line 880
    invoke-virtual {v5, v2}, LM0/q;->get(I)Ljava/lang/Object;

    .line 881
    .line 882
    .line 883
    move-result-object v3

    .line 884
    const v6, -0x78c25a0a

    .line 885
    .line 886
    .line 887
    invoke-interface {v10, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    move-result-object v9

    .line 891
    invoke-virtual {v4, v6, v9}, Lz0/q;->F(ILjava/lang/Object;)V

    .line 892
    .line 893
    .line 894
    invoke-virtual {v15, v3}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 895
    .line 896
    .line 897
    move-result-object v3

    .line 898
    check-cast v3, Loi/p;

    .line 899
    .line 900
    if-nez v3, :cond_34

    .line 901
    .line 902
    const v3, 0x6077a733

    .line 903
    .line 904
    .line 905
    invoke-virtual {v4, v3}, Lz0/q;->P(I)V

    .line 906
    .line 907
    .line 908
    const/4 v6, 0x0

    .line 909
    :goto_1b
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    .line 910
    .line 911
    .line 912
    goto :goto_1c

    .line 913
    :cond_34
    const/4 v6, 0x0

    .line 914
    const v9, -0x78c25572

    .line 915
    .line 916
    .line 917
    invoke-virtual {v4, v9}, Lz0/q;->P(I)V

    .line 918
    .line 919
    .line 920
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 921
    .line 922
    .line 923
    move-result-object v9

    .line 924
    invoke-interface {v3, v4, v9}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 925
    .line 926
    .line 927
    goto :goto_1b

    .line 928
    :goto_1c
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    .line 929
    .line 930
    .line 931
    add-int/lit8 v2, v2, 0x1

    .line 932
    .line 933
    move-object/from16 v16, v5

    .line 934
    .line 935
    goto :goto_1a

    .line 936
    :cond_35
    const/4 v6, 0x0

    .line 937
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    .line 938
    .line 939
    .line 940
    const/4 v14, 0x1

    .line 941
    invoke-virtual {v4, v14}, Lz0/q;->Y(Z)V

    .line 942
    .line 943
    .line 944
    :goto_1d
    move-object v5, v10

    .line 945
    goto :goto_1e

    .line 946
    :cond_36
    move-object v0, v3

    .line 947
    move-object v4, v9

    .line 948
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 949
    .line 950
    .line 951
    move-object v13, v5

    .line 952
    goto :goto_1d

    .line 953
    :goto_1e
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 954
    .line 955
    .line 956
    move-result-object v9

    .line 957
    if-eqz v9, :cond_37

    .line 958
    .line 959
    new-instance v0, LH/c$f;

    .line 960
    .line 961
    move-object/from16 v1, p0

    .line 962
    .line 963
    move-object/from16 v3, p2

    .line 964
    .line 965
    move-object/from16 v6, p5

    .line 966
    .line 967
    move-object v2, v7

    .line 968
    move v7, v8

    .line 969
    move-object v4, v13

    .line 970
    move/from16 v8, p8

    .line 971
    .line 972
    invoke-direct/range {v0 .. v8}, LH/c$f;-><init>(LI/C0;LO0/i;Loi/l;LO0/c;Loi/l;Loi/r;II)V

    .line 973
    .line 974
    .line 975
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 976
    .line 977
    :cond_37
    return-void
.end method

.method public static final b(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;Lz0/n;II)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<S:",
            "Ljava/lang/Object;",
            ">(TS;",
            "LO0/i;",
            "Loi/l<",
            "-",
            "LH/q<",
            "TS;>;",
            "LH/b0;",
            ">;",
            "LO0/c;",
            "Ljava/lang/String;",
            "Loi/l<",
            "-TS;+",
            "Ljava/lang/Object;",
            ">;",
            "Loi/r<",
            "-",
            "LH/m;",
            "-TS;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v8, p8

    .line 4
    .line 5
    const v0, 0x598416e0

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p7

    .line 9
    .line 10
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v15

    .line 14
    and-int/lit8 v0, v8, 0x6

    .line 15
    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    and-int/lit8 v0, v8, 0x8

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v15, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    :goto_0
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v0, 0x2

    .line 36
    :goto_1
    or-int/2addr v0, v8

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v0, v8

    .line 39
    :goto_2
    and-int/lit8 v2, p9, 0x2

    .line 40
    .line 41
    if-eqz v2, :cond_4

    .line 42
    .line 43
    or-int/lit8 v0, v0, 0x30

    .line 44
    .line 45
    :cond_3
    move-object/from16 v3, p1

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_4
    and-int/lit8 v3, v8, 0x30

    .line 49
    .line 50
    if-nez v3, :cond_3

    .line 51
    .line 52
    move-object/from16 v3, p1

    .line 53
    .line 54
    invoke-virtual {v15, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_5

    .line 59
    .line 60
    const/16 v4, 0x20

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_5
    const/16 v4, 0x10

    .line 64
    .line 65
    :goto_3
    or-int/2addr v0, v4

    .line 66
    :goto_4
    and-int/lit8 v4, p9, 0x4

    .line 67
    .line 68
    if-eqz v4, :cond_7

    .line 69
    .line 70
    or-int/lit16 v0, v0, 0x180

    .line 71
    .line 72
    :cond_6
    move-object/from16 v5, p2

    .line 73
    .line 74
    goto :goto_6

    .line 75
    :cond_7
    and-int/lit16 v5, v8, 0x180

    .line 76
    .line 77
    if-nez v5, :cond_6

    .line 78
    .line 79
    move-object/from16 v5, p2

    .line 80
    .line 81
    invoke-virtual {v15, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_8

    .line 86
    .line 87
    const/16 v6, 0x100

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_8
    const/16 v6, 0x80

    .line 91
    .line 92
    :goto_5
    or-int/2addr v0, v6

    .line 93
    :goto_6
    and-int/lit8 v6, p9, 0x8

    .line 94
    .line 95
    if-eqz v6, :cond_a

    .line 96
    .line 97
    or-int/lit16 v0, v0, 0xc00

    .line 98
    .line 99
    :cond_9
    move-object/from16 v7, p3

    .line 100
    .line 101
    goto :goto_8

    .line 102
    :cond_a
    and-int/lit16 v7, v8, 0xc00

    .line 103
    .line 104
    if-nez v7, :cond_9

    .line 105
    .line 106
    move-object/from16 v7, p3

    .line 107
    .line 108
    invoke-virtual {v15, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v9

    .line 112
    if-eqz v9, :cond_b

    .line 113
    .line 114
    const/16 v9, 0x800

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_b
    const/16 v9, 0x400

    .line 118
    .line 119
    :goto_7
    or-int/2addr v0, v9

    .line 120
    :goto_8
    and-int/lit8 v9, p9, 0x10

    .line 121
    .line 122
    if-eqz v9, :cond_d

    .line 123
    .line 124
    or-int/lit16 v0, v0, 0x6000

    .line 125
    .line 126
    :cond_c
    move-object/from16 v10, p4

    .line 127
    .line 128
    goto :goto_a

    .line 129
    :cond_d
    and-int/lit16 v10, v8, 0x6000

    .line 130
    .line 131
    if-nez v10, :cond_c

    .line 132
    .line 133
    move-object/from16 v10, p4

    .line 134
    .line 135
    invoke-virtual {v15, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-eqz v11, :cond_e

    .line 140
    .line 141
    const/16 v11, 0x4000

    .line 142
    .line 143
    goto :goto_9

    .line 144
    :cond_e
    const/16 v11, 0x2000

    .line 145
    .line 146
    :goto_9
    or-int/2addr v0, v11

    .line 147
    :goto_a
    const/high16 v11, 0x30000

    .line 148
    .line 149
    or-int/2addr v0, v11

    .line 150
    const/high16 v11, 0x180000

    .line 151
    .line 152
    and-int/2addr v11, v8

    .line 153
    move-object/from16 v14, p6

    .line 154
    .line 155
    if-nez v11, :cond_10

    .line 156
    .line 157
    invoke-virtual {v15, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    if-eqz v11, :cond_f

    .line 162
    .line 163
    const/high16 v11, 0x100000

    .line 164
    .line 165
    goto :goto_b

    .line 166
    :cond_f
    const/high16 v11, 0x80000

    .line 167
    .line 168
    :goto_b
    or-int/2addr v0, v11

    .line 169
    :cond_10
    const v11, 0x92493

    .line 170
    .line 171
    .line 172
    and-int/2addr v11, v0

    .line 173
    const v12, 0x92492

    .line 174
    .line 175
    .line 176
    const/4 v13, 0x0

    .line 177
    if-eq v11, v12, :cond_11

    .line 178
    .line 179
    const/4 v11, 0x1

    .line 180
    goto :goto_c

    .line 181
    :cond_11
    move v11, v13

    .line 182
    :goto_c
    and-int/lit8 v12, v0, 0x1

    .line 183
    .line 184
    invoke-virtual {v15, v12, v11}, Lz0/q;->s(IZ)Z

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    if-eqz v11, :cond_18

    .line 189
    .line 190
    if-eqz v2, :cond_12

    .line 191
    .line 192
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 193
    .line 194
    move-object v10, v2

    .line 195
    goto :goto_d

    .line 196
    :cond_12
    move-object v10, v3

    .line 197
    :goto_d
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 198
    .line 199
    if-eqz v4, :cond_14

    .line 200
    .line 201
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    if-ne v3, v2, :cond_13

    .line 206
    .line 207
    sget-object v3, LH/c$a;->a:LH/c$a;

    .line 208
    .line 209
    invoke-virtual {v15, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    :cond_13
    check-cast v3, Loi/l;

    .line 213
    .line 214
    move-object v11, v3

    .line 215
    goto :goto_e

    .line 216
    :cond_14
    move-object v11, v5

    .line 217
    :goto_e
    if-eqz v6, :cond_15

    .line 218
    .line 219
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 220
    .line 221
    move-object v12, v3

    .line 222
    goto :goto_f

    .line 223
    :cond_15
    move-object v12, v7

    .line 224
    :goto_f
    if-eqz v9, :cond_16

    .line 225
    .line 226
    const-string v3, "AnimatedContent"

    .line 227
    .line 228
    goto :goto_10

    .line 229
    :cond_16
    move-object/from16 v3, p4

    .line 230
    .line 231
    :goto_10
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    if-ne v4, v2, :cond_17

    .line 236
    .line 237
    sget-object v4, LH/c$b;->a:LH/c$b;

    .line 238
    .line 239
    invoke-virtual {v15, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    :cond_17
    move-object v2, v4

    .line 243
    check-cast v2, Loi/l;

    .line 244
    .line 245
    and-int/lit8 v4, v0, 0xe

    .line 246
    .line 247
    shr-int/lit8 v5, v0, 0x9

    .line 248
    .line 249
    and-int/lit8 v5, v5, 0x70

    .line 250
    .line 251
    or-int/2addr v4, v5

    .line 252
    invoke-static {v1, v3, v15, v4, v13}, LI/P0;->e(Ljava/lang/Object;Ljava/lang/String;Lz0/n;II)LI/C0;

    .line 253
    .line 254
    .line 255
    move-result-object v9

    .line 256
    and-int/lit16 v4, v0, 0x1ff0

    .line 257
    .line 258
    shr-int/lit8 v0, v0, 0x3

    .line 259
    .line 260
    const v5, 0xe000

    .line 261
    .line 262
    .line 263
    and-int/2addr v5, v0

    .line 264
    or-int/2addr v4, v5

    .line 265
    const/high16 v5, 0x70000

    .line 266
    .line 267
    and-int/2addr v0, v5

    .line 268
    or-int v16, v4, v0

    .line 269
    .line 270
    const/16 v17, 0x0

    .line 271
    .line 272
    move-object v13, v2

    .line 273
    invoke-static/range {v9 .. v17}, LH/c;->a(LI/C0;LO0/i;Loi/l;LO0/c;Loi/l;Loi/r;Lz0/n;II)V

    .line 274
    .line 275
    .line 276
    move-object v5, v3

    .line 277
    move-object v2, v10

    .line 278
    move-object v3, v11

    .line 279
    move-object v4, v12

    .line 280
    move-object v6, v13

    .line 281
    goto :goto_11

    .line 282
    :cond_18
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 283
    .line 284
    .line 285
    move-object/from16 v6, p5

    .line 286
    .line 287
    move-object v2, v3

    .line 288
    move-object v3, v5

    .line 289
    move-object v4, v7

    .line 290
    move-object/from16 v5, p4

    .line 291
    .line 292
    :goto_11
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 293
    .line 294
    .line 295
    move-result-object v10

    .line 296
    if-eqz v10, :cond_19

    .line 297
    .line 298
    new-instance v0, LH/c$c;

    .line 299
    .line 300
    move-object/from16 v7, p6

    .line 301
    .line 302
    move/from16 v9, p9

    .line 303
    .line 304
    invoke-direct/range {v0 .. v9}, LH/c$c;-><init>(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;II)V

    .line 305
    .line 306
    .line 307
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 308
    .line 309
    :cond_19
    return-void
.end method

.method public static c(LQj/s;I)LH/b1;
    .locals 1

    .line 1
    and-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    and-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    sget-object p0, LH/k;->a:LH/k;

    .line 13
    .line 14
    :cond_1
    new-instance p1, LH/b1;

    .line 15
    .line 16
    invoke-direct {p1, v0, p0}, LH/b1;-><init>(ZLoi/p;)V

    .line 17
    .line 18
    .line 19
    return-object p1
.end method
