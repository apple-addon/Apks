.class public final LVi/g;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LVi/g$a;,
        LVi/g$b;
    }
.end annotation


# direct methods
.method public static a(Luj/H;LVi/b;ILVi/b0;ZZ)LVi/g$b;
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move/from16 v2, p5

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x1

    .line 10
    const-string v6, "<this>"

    .line 11
    .line 12
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v6, LVi/b0;->INFLEXIBLE:LVi/b0;

    .line 16
    .line 17
    if-eq v1, v6, :cond_0

    .line 18
    .line 19
    move v7, v5

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v7, v4

    .line 22
    :goto_0
    if-eqz v2, :cond_2

    .line 23
    .line 24
    if-nez p4, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v8, v4

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    :goto_1
    move v8, v5

    .line 30
    :goto_2
    const/4 v9, 0x0

    .line 31
    if-nez v7, :cond_3

    .line 32
    .line 33
    invoke-virtual/range {p0 .. p0}, Luj/z;->y()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-eqz v7, :cond_3

    .line 42
    .line 43
    new-instance v0, LVi/g$b;

    .line 44
    .line 45
    invoke-direct {v0, v9, v5, v4}, LVi/g$b;-><init>(Luj/H;IZ)V

    .line 46
    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_3
    invoke-virtual/range {p0 .. p0}, Luj/z;->n0()Luj/Y;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-interface {v7}, Luj/Y;->d()LEi/h;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    if-nez v7, :cond_4

    .line 58
    .line 59
    new-instance v0, LVi/g$b;

    .line 60
    .line 61
    invoke-direct {v0, v9, v5, v4}, LVi/g$b;-><init>(Luj/H;IZ)V

    .line 62
    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_4
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v10

    .line 69
    invoke-virtual {v0, v10}, LVi/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v10

    .line 73
    check-cast v10, LVi/h;

    .line 74
    .line 75
    sget-object v11, LVi/d0;->a:LVi/f;

    .line 76
    .line 77
    if-eq v1, v6, :cond_8

    .line 78
    .line 79
    instance-of v11, v7, LEi/e;

    .line 80
    .line 81
    if-nez v11, :cond_5

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_5
    iget-object v11, v10, LVi/h;->b:LVi/i;

    .line 85
    .line 86
    sget-object v12, LVi/i;->READ_ONLY:LVi/i;

    .line 87
    .line 88
    if-ne v11, v12, :cond_7

    .line 89
    .line 90
    sget-object v11, LVi/b0;->FLEXIBLE_LOWER:LVi/b0;

    .line 91
    .line 92
    if-ne v1, v11, :cond_7

    .line 93
    .line 94
    move-object v11, v7

    .line 95
    check-cast v11, LEi/e;

    .line 96
    .line 97
    sget-object v12, LDi/c;->a:Ljava/lang/String;

    .line 98
    .line 99
    invoke-static {v11}, Lgj/h;->g(LEi/k;)Ldj/d;

    .line 100
    .line 101
    .line 102
    move-result-object v12

    .line 103
    sget-object v13, LDi/c;->j:Ljava/util/HashMap;

    .line 104
    .line 105
    invoke-virtual {v13, v12}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    if-eqz v12, :cond_7

    .line 110
    .line 111
    invoke-static {v11}, Lgj/h;->g(LEi/k;)Ldj/d;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    invoke-virtual {v13, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    check-cast v7, Ldj/c;

    .line 120
    .line 121
    if-eqz v7, :cond_6

    .line 122
    .line 123
    invoke-static {v11}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 124
    .line 125
    .line 126
    move-result-object v11

    .line 127
    invoke-virtual {v11, v7}, LBi/m;->j(Ldj/c;)LEi/e;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    goto :goto_4

    .line 132
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 133
    .line 134
    new-instance v1, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    const-string v2, "Given class "

    .line 137
    .line 138
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string v2, " is not a mutable collection"

    .line 145
    .line 146
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw v0

    .line 157
    :cond_7
    sget-object v11, LVi/i;->MUTABLE:LVi/i;

    .line 158
    .line 159
    iget-object v12, v10, LVi/h;->b:LVi/i;

    .line 160
    .line 161
    if-ne v12, v11, :cond_8

    .line 162
    .line 163
    sget-object v11, LVi/b0;->FLEXIBLE_UPPER:LVi/b0;

    .line 164
    .line 165
    if-ne v1, v11, :cond_8

    .line 166
    .line 167
    check-cast v7, LEi/e;

    .line 168
    .line 169
    sget-object v11, LDi/c;->a:Ljava/lang/String;

    .line 170
    .line 171
    invoke-static {v7}, Lgj/h;->g(LEi/k;)Ldj/d;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    sget-object v12, LDi/c;->k:Ljava/util/HashMap;

    .line 176
    .line 177
    invoke-virtual {v12, v11}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v11

    .line 181
    if-eqz v11, :cond_8

    .line 182
    .line 183
    invoke-static {v7}, LDi/d;->a(LEi/e;)LEi/e;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    goto :goto_4

    .line 188
    :cond_8
    :goto_3
    move-object v7, v9

    .line 189
    :goto_4
    if-eq v1, v6, :cond_c

    .line 190
    .line 191
    iget-object v1, v10, LVi/h;->a:LVi/k;

    .line 192
    .line 193
    if-nez v1, :cond_9

    .line 194
    .line 195
    const/4 v1, -0x1

    .line 196
    goto :goto_5

    .line 197
    :cond_9
    sget-object v6, LVi/d0$a;->a:[I

    .line 198
    .line 199
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    aget v1, v6, v1

    .line 204
    .line 205
    :goto_5
    if-eq v1, v5, :cond_b

    .line 206
    .line 207
    if-eq v1, v3, :cond_a

    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_a
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 211
    .line 212
    goto :goto_7

    .line 213
    :cond_b
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 214
    .line 215
    goto :goto_7

    .line 216
    :cond_c
    :goto_6
    move-object v1, v9

    .line 217
    :goto_7
    if-eqz v7, :cond_d

    .line 218
    .line 219
    invoke-interface {v7}, LEi/h;->i()Luj/Y;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    if-nez v6, :cond_e

    .line 224
    .line 225
    :cond_d
    invoke-virtual/range {p0 .. p0}, Luj/z;->n0()Luj/Y;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    :cond_e
    add-int/lit8 v11, p2, 0x1

    .line 230
    .line 231
    invoke-virtual/range {p0 .. p0}, Luj/z;->y()Ljava/util/List;

    .line 232
    .line 233
    .line 234
    move-result-object v12

    .line 235
    check-cast v12, Ljava/lang/Iterable;

    .line 236
    .line 237
    invoke-interface {v6}, Luj/Y;->getParameters()Ljava/util/List;

    .line 238
    .line 239
    .line 240
    move-result-object v13

    .line 241
    const-string v14, "getParameters(...)"

    .line 242
    .line 243
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    check-cast v13, Ljava/lang/Iterable;

    .line 247
    .line 248
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 249
    .line 250
    .line 251
    move-result-object v14

    .line 252
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 253
    .line 254
    .line 255
    move-result-object v15

    .line 256
    move/from16 v16, v3

    .line 257
    .line 258
    new-instance v3, Ljava/util/ArrayList;

    .line 259
    .line 260
    const/16 v5, 0xa

    .line 261
    .line 262
    invoke-static {v12, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 263
    .line 264
    .line 265
    move-result v12

    .line 266
    invoke-static {v13, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 267
    .line 268
    .line 269
    move-result v13

    .line 270
    invoke-static {v12, v13}, Ljava/lang/Math;->min(II)I

    .line 271
    .line 272
    .line 273
    move-result v12

    .line 274
    invoke-direct {v3, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 275
    .line 276
    .line 277
    :goto_8
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 278
    .line 279
    .line 280
    move-result v12

    .line 281
    if-eqz v12, :cond_15

    .line 282
    .line 283
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 284
    .line 285
    .line 286
    move-result v12

    .line 287
    if-eqz v12, :cond_15

    .line 288
    .line 289
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v12

    .line 293
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v13

    .line 297
    check-cast v13, LEi/g0;

    .line 298
    .line 299
    check-cast v12, Luj/d0;

    .line 300
    .line 301
    if-nez v8, :cond_f

    .line 302
    .line 303
    new-instance v5, LVi/g$a;

    .line 304
    .line 305
    invoke-direct {v5, v9, v4}, LVi/g$a;-><init>(Luj/o0;I)V

    .line 306
    .line 307
    .line 308
    goto :goto_9

    .line 309
    :cond_f
    invoke-interface {v12}, Luj/d0;->b()Z

    .line 310
    .line 311
    .line 312
    move-result v5

    .line 313
    if-nez v5, :cond_10

    .line 314
    .line 315
    invoke-interface {v12}, Luj/d0;->getType()Luj/z;

    .line 316
    .line 317
    .line 318
    move-result-object v5

    .line 319
    invoke-virtual {v5}, Luj/z;->K0()Luj/o0;

    .line 320
    .line 321
    .line 322
    move-result-object v5

    .line 323
    invoke-static {v5, v0, v11, v2}, LVi/g;->b(Luj/o0;LVi/b;IZ)LVi/g$a;

    .line 324
    .line 325
    .line 326
    move-result-object v5

    .line 327
    goto :goto_9

    .line 328
    :cond_10
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 329
    .line 330
    .line 331
    move-result-object v5

    .line 332
    invoke-virtual {v0, v5}, LVi/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v5

    .line 336
    check-cast v5, LVi/h;

    .line 337
    .line 338
    iget-object v5, v5, LVi/h;->a:LVi/k;

    .line 339
    .line 340
    sget-object v9, LVi/k;->FORCE_FLEXIBILITY:LVi/k;

    .line 341
    .line 342
    if-ne v5, v9, :cond_11

    .line 343
    .line 344
    invoke-interface {v12}, Luj/d0;->getType()Luj/z;

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    invoke-virtual {v5}, Luj/z;->K0()Luj/o0;

    .line 349
    .line 350
    .line 351
    move-result-object v5

    .line 352
    new-instance v9, LVi/g$a;

    .line 353
    .line 354
    invoke-static {v5}, LL0/a;->r(Luj/z;)Luj/H;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    invoke-virtual {v0, v4}, Luj/H;->O0(Z)Luj/H;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-static {v5}, LL0/a;->x(Luj/z;)Luj/H;

    .line 363
    .line 364
    .line 365
    move-result-object v5

    .line 366
    const/4 v4, 0x1

    .line 367
    invoke-virtual {v5, v4}, Luj/H;->O0(Z)Luj/H;

    .line 368
    .line 369
    .line 370
    move-result-object v5

    .line 371
    invoke-static {v0, v5}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    invoke-direct {v9, v0, v4}, LVi/g$a;-><init>(Luj/o0;I)V

    .line 376
    .line 377
    .line 378
    move-object v5, v9

    .line 379
    goto :goto_9

    .line 380
    :cond_11
    const/4 v4, 0x1

    .line 381
    new-instance v5, LVi/g$a;

    .line 382
    .line 383
    const/4 v0, 0x0

    .line 384
    invoke-direct {v5, v0, v4}, LVi/g$a;-><init>(Luj/o0;I)V

    .line 385
    .line 386
    .line 387
    :goto_9
    iget v0, v5, LVi/g$a;->b:I

    .line 388
    .line 389
    add-int/2addr v11, v0

    .line 390
    const-string v0, "getProjectionKind(...)"

    .line 391
    .line 392
    iget-object v4, v5, LVi/g$a;->a:Luj/o0;

    .line 393
    .line 394
    if-eqz v4, :cond_12

    .line 395
    .line 396
    invoke-interface {v12}, Luj/d0;->c()Luj/p0;

    .line 397
    .line 398
    .line 399
    move-result-object v5

    .line 400
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    invoke-static {v4, v5, v13}, LD1/c;->h(Luj/z;Luj/p0;LEi/g0;)Luj/f0;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    goto :goto_a

    .line 408
    :cond_12
    if-eqz v7, :cond_13

    .line 409
    .line 410
    invoke-interface {v12}, Luj/d0;->b()Z

    .line 411
    .line 412
    .line 413
    move-result v4

    .line 414
    if-nez v4, :cond_13

    .line 415
    .line 416
    invoke-interface {v12}, Luj/d0;->getType()Luj/z;

    .line 417
    .line 418
    .line 419
    move-result-object v4

    .line 420
    const-string v5, "getType(...)"

    .line 421
    .line 422
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    invoke-interface {v12}, Luj/d0;->c()Luj/p0;

    .line 426
    .line 427
    .line 428
    move-result-object v5

    .line 429
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    invoke-static {v4, v5, v13}, LD1/c;->h(Luj/z;Luj/p0;LEi/g0;)Luj/f0;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    goto :goto_a

    .line 437
    :cond_13
    if-eqz v7, :cond_14

    .line 438
    .line 439
    invoke-static {v13}, Luj/m0;->j(LEi/g0;)Luj/O;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    goto :goto_a

    .line 444
    :cond_14
    const/4 v0, 0x0

    .line 445
    :goto_a
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-object/from16 v0, p1

    .line 449
    .line 450
    const/4 v4, 0x0

    .line 451
    const/16 v5, 0xa

    .line 452
    .line 453
    const/4 v9, 0x0

    .line 454
    goto/16 :goto_8

    .line 455
    .line 456
    :cond_15
    sub-int v11, v11, p2

    .line 457
    .line 458
    if-nez v7, :cond_18

    .line 459
    .line 460
    if-nez v1, :cond_18

    .line 461
    .line 462
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 463
    .line 464
    .line 465
    move-result v0

    .line 466
    if-eqz v0, :cond_16

    .line 467
    .line 468
    goto :goto_c

    .line 469
    :cond_16
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 474
    .line 475
    .line 476
    move-result v2

    .line 477
    if-eqz v2, :cond_17

    .line 478
    .line 479
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    check-cast v2, Luj/d0;

    .line 484
    .line 485
    if-nez v2, :cond_18

    .line 486
    .line 487
    goto :goto_b

    .line 488
    :cond_17
    :goto_c
    new-instance v0, LVi/g$b;

    .line 489
    .line 490
    const/4 v1, 0x0

    .line 491
    const/4 v2, 0x0

    .line 492
    invoke-direct {v0, v1, v11, v2}, LVi/g$b;-><init>(Luj/H;IZ)V

    .line 493
    .line 494
    .line 495
    return-object v0

    .line 496
    :cond_18
    invoke-virtual/range {p0 .. p0}, Luj/z;->getAnnotations()LFi/g;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    sget-object v2, LVi/d0;->b:LVi/f;

    .line 501
    .line 502
    if-eqz v7, :cond_19

    .line 503
    .line 504
    goto :goto_d

    .line 505
    :cond_19
    const/4 v2, 0x0

    .line 506
    :goto_d
    sget-object v4, LVi/d0;->a:LVi/f;

    .line 507
    .line 508
    if-eqz v1, :cond_1a

    .line 509
    .line 510
    goto :goto_e

    .line 511
    :cond_1a
    const/4 v4, 0x0

    .line 512
    :goto_e
    const/4 v5, 0x3

    .line 513
    new-array v5, v5, [LFi/g;

    .line 514
    .line 515
    const/16 v17, 0x0

    .line 516
    .line 517
    aput-object v0, v5, v17

    .line 518
    .line 519
    const/4 v0, 0x1

    .line 520
    aput-object v2, v5, v0

    .line 521
    .line 522
    aput-object v4, v5, v16

    .line 523
    .line 524
    invoke-static {v5}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 525
    .line 526
    .line 527
    move-result-object v2

    .line 528
    move-object v4, v2

    .line 529
    check-cast v4, Ljava/util/ArrayList;

    .line 530
    .line 531
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 532
    .line 533
    .line 534
    move-result v4

    .line 535
    if-eqz v4, :cond_21

    .line 536
    .line 537
    if-eq v4, v0, :cond_1b

    .line 538
    .line 539
    new-instance v4, LFi/n;

    .line 540
    .line 541
    invoke-static {v2}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 542
    .line 543
    .line 544
    move-result-object v2

    .line 545
    invoke-direct {v4, v2}, LFi/n;-><init>(Ljava/util/List;)V

    .line 546
    .line 547
    .line 548
    goto :goto_f

    .line 549
    :cond_1b
    invoke-static {v2}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v2

    .line 553
    move-object v4, v2

    .line 554
    check-cast v4, LFi/g;

    .line 555
    .line 556
    :goto_f
    invoke-static {v4}, LGj/p;->i(LFi/g;)Luj/W;

    .line 557
    .line 558
    .line 559
    move-result-object v2

    .line 560
    invoke-virtual/range {p0 .. p0}, Luj/z;->y()Ljava/util/List;

    .line 561
    .line 562
    .line 563
    move-result-object v4

    .line 564
    check-cast v4, Ljava/lang/Iterable;

    .line 565
    .line 566
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 567
    .line 568
    .line 569
    move-result-object v5

    .line 570
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 571
    .line 572
    .line 573
    move-result-object v7

    .line 574
    new-instance v8, Ljava/util/ArrayList;

    .line 575
    .line 576
    const/16 v9, 0xa

    .line 577
    .line 578
    invoke-static {v3, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 579
    .line 580
    .line 581
    move-result v3

    .line 582
    invoke-static {v4, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 583
    .line 584
    .line 585
    move-result v4

    .line 586
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 587
    .line 588
    .line 589
    move-result v3

    .line 590
    invoke-direct {v8, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 591
    .line 592
    .line 593
    :goto_10
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 594
    .line 595
    .line 596
    move-result v3

    .line 597
    if-eqz v3, :cond_1d

    .line 598
    .line 599
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 600
    .line 601
    .line 602
    move-result v3

    .line 603
    if-eqz v3, :cond_1d

    .line 604
    .line 605
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v3

    .line 609
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 610
    .line 611
    .line 612
    move-result-object v4

    .line 613
    check-cast v4, Luj/d0;

    .line 614
    .line 615
    check-cast v3, Luj/d0;

    .line 616
    .line 617
    if-nez v3, :cond_1c

    .line 618
    .line 619
    goto :goto_11

    .line 620
    :cond_1c
    move-object v4, v3

    .line 621
    :goto_11
    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 622
    .line 623
    .line 624
    goto :goto_10

    .line 625
    :cond_1d
    if-eqz v1, :cond_1e

    .line 626
    .line 627
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 628
    .line 629
    .line 630
    move-result v3

    .line 631
    :goto_12
    const/4 v4, 0x0

    .line 632
    goto :goto_13

    .line 633
    :cond_1e
    invoke-virtual/range {p0 .. p0}, Luj/z;->I0()Z

    .line 634
    .line 635
    .line 636
    move-result v3

    .line 637
    goto :goto_12

    .line 638
    :goto_13
    invoke-static {v2, v6, v8, v3, v4}, Luj/C;->c(Luj/W;Luj/Y;Ljava/util/List;ZLvj/g;)Luj/H;

    .line 639
    .line 640
    .line 641
    move-result-object v2

    .line 642
    iget-boolean v3, v10, LVi/h;->c:Z

    .line 643
    .line 644
    if-eqz v3, :cond_1f

    .line 645
    .line 646
    new-instance v3, LVi/j;

    .line 647
    .line 648
    invoke-direct {v3, v2}, LVi/j;-><init>(Luj/H;)V

    .line 649
    .line 650
    .line 651
    move-object v2, v3

    .line 652
    :cond_1f
    if-eqz v1, :cond_20

    .line 653
    .line 654
    iget-boolean v1, v10, LVi/h;->d:Z

    .line 655
    .line 656
    if-eqz v1, :cond_20

    .line 657
    .line 658
    move v4, v0

    .line 659
    goto :goto_14

    .line 660
    :cond_20
    move/from16 v4, v17

    .line 661
    .line 662
    :goto_14
    new-instance v0, LVi/g$b;

    .line 663
    .line 664
    invoke-direct {v0, v2, v11, v4}, LVi/g$b;-><init>(Luj/H;IZ)V

    .line 665
    .line 666
    .line 667
    return-object v0

    .line 668
    :cond_21
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 669
    .line 670
    const-string v1, "At least one Annotations object expected"

    .line 671
    .line 672
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 673
    .line 674
    .line 675
    throw v0
.end method

.method public static b(Luj/o0;LVi/b;IZ)LVi/g$a;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {v0}, Lg1/c;->l(Luj/z;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    new-instance v0, LVi/g$a;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, v2, v1}, LVi/g$a;-><init>(Luj/o0;I)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    instance-of v1, v0, Luj/t;

    .line 18
    .line 19
    if-eqz v1, :cond_b

    .line 20
    .line 21
    instance-of v7, v0, LSi/i;

    .line 22
    .line 23
    move-object v1, v0

    .line 24
    check-cast v1, Luj/t;

    .line 25
    .line 26
    sget-object v6, LVi/b0;->FLEXIBLE_LOWER:LVi/b0;

    .line 27
    .line 28
    iget-object v3, v1, Luj/t;->b:Luj/H;

    .line 29
    .line 30
    move-object/from16 v4, p1

    .line 31
    .line 32
    move/from16 v5, p2

    .line 33
    .line 34
    move/from16 v8, p3

    .line 35
    .line 36
    invoke-static/range {v3 .. v8}, LVi/g;->a(Luj/H;LVi/b;ILVi/b0;ZZ)LVi/g$b;

    .line 37
    .line 38
    .line 39
    move-result-object v9

    .line 40
    sget-object v6, LVi/b0;->FLEXIBLE_UPPER:LVi/b0;

    .line 41
    .line 42
    iget-object v3, v1, Luj/t;->c:Luj/H;

    .line 43
    .line 44
    move-object/from16 v4, p1

    .line 45
    .line 46
    move/from16 v5, p2

    .line 47
    .line 48
    move/from16 v8, p3

    .line 49
    .line 50
    invoke-static/range {v3 .. v8}, LVi/g;->a(Luj/H;LVi/b;ILVi/b0;ZZ)LVi/g$b;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget-object v4, v3, LVi/g$b;->a:Luj/H;

    .line 55
    .line 56
    iget-object v5, v9, LVi/g$b;->a:Luj/H;

    .line 57
    .line 58
    if-nez v5, :cond_1

    .line 59
    .line 60
    if-nez v4, :cond_1

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_1
    iget-boolean v2, v9, LVi/g$b;->c:Z

    .line 64
    .line 65
    if-nez v2, :cond_8

    .line 66
    .line 67
    iget-boolean v2, v3, LVi/g$b;->c:Z

    .line 68
    .line 69
    if-eqz v2, :cond_2

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    iget-object v0, v1, Luj/t;->c:Luj/H;

    .line 73
    .line 74
    iget-object v1, v1, Luj/t;->b:Luj/H;

    .line 75
    .line 76
    if-eqz v7, :cond_5

    .line 77
    .line 78
    new-instance v2, LSi/i;

    .line 79
    .line 80
    if-nez v5, :cond_3

    .line 81
    .line 82
    move-object v5, v1

    .line 83
    :cond_3
    if-nez v4, :cond_4

    .line 84
    .line 85
    move-object v4, v0

    .line 86
    :cond_4
    invoke-direct {v2, v5, v4}, LSi/i;-><init>(Luj/H;Luj/H;)V

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_5
    if-nez v5, :cond_6

    .line 91
    .line 92
    move-object v5, v1

    .line 93
    :cond_6
    if-nez v4, :cond_7

    .line 94
    .line 95
    move-object v4, v0

    .line 96
    :cond_7
    invoke-static {v5, v4}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    goto :goto_2

    .line 101
    :cond_8
    :goto_0
    if-eqz v4, :cond_a

    .line 102
    .line 103
    if-nez v5, :cond_9

    .line 104
    .line 105
    move-object v5, v4

    .line 106
    :cond_9
    invoke-static {v5, v4}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    goto :goto_1

    .line 111
    :cond_a
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :goto_1
    invoke-static {v0, v5}, LP0/o;->p(Luj/o0;Luj/z;)Luj/o0;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    :goto_2
    new-instance v0, LVi/g$a;

    .line 119
    .line 120
    iget v1, v9, LVi/g$b;->b:I

    .line 121
    .line 122
    invoke-direct {v0, v2, v1}, LVi/g$a;-><init>(Luj/o0;I)V

    .line 123
    .line 124
    .line 125
    return-object v0

    .line 126
    :cond_b
    instance-of v1, v0, Luj/H;

    .line 127
    .line 128
    if-eqz v1, :cond_d

    .line 129
    .line 130
    move-object v10, v0

    .line 131
    check-cast v10, Luj/H;

    .line 132
    .line 133
    sget-object v13, LVi/b0;->INFLEXIBLE:LVi/b0;

    .line 134
    .line 135
    const/4 v14, 0x0

    .line 136
    move-object/from16 v11, p1

    .line 137
    .line 138
    move/from16 v12, p2

    .line 139
    .line 140
    move/from16 v15, p3

    .line 141
    .line 142
    invoke-static/range {v10 .. v15}, LVi/g;->a(Luj/H;LVi/b;ILVi/b0;ZZ)LVi/g$b;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    new-instance v2, LVi/g$a;

    .line 147
    .line 148
    iget-boolean v3, v1, LVi/g$b;->c:Z

    .line 149
    .line 150
    iget-object v4, v1, LVi/g$b;->a:Luj/H;

    .line 151
    .line 152
    if-eqz v3, :cond_c

    .line 153
    .line 154
    invoke-static {v0, v4}, LP0/o;->p(Luj/o0;Luj/z;)Luj/o0;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    :cond_c
    iget v0, v1, LVi/g$b;->b:I

    .line 159
    .line 160
    invoke-direct {v2, v4, v0}, LVi/g$a;-><init>(Luj/o0;I)V

    .line 161
    .line 162
    .line 163
    return-object v2

    .line 164
    :cond_d
    new-instance v0, Lai/n;

    .line 165
    .line 166
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 167
    .line 168
    .line 169
    throw v0
.end method
