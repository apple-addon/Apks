.class public final Lcom/apple/android/music/radio3/f;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/radio3/g;Loi/a;Loi/p;Loi/q;Loi/q;Loi/a;LZb/g;Lz0/n;I)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/radio3/g;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LZb/g;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v11, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v7, p4

    .line 10
    .line 11
    move-object/from16 v13, p5

    .line 12
    .line 13
    move-object/from16 v9, p6

    .line 14
    .line 15
    const-string v0, "radioUiState"

    .line 16
    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "onUpSellButtonClick"

    .line 21
    .line 22
    invoke-static {v11, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "onHeaderClicked"

    .line 26
    .line 27
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "onLockupClicked"

    .line 31
    .line 32
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "onLockupLongClicked"

    .line 36
    .line 37
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string v0, "onRetryButtonClicked"

    .line 41
    .line 42
    invoke-static {v13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v0, "mixedContentLockupFactory"

    .line 46
    .line 47
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const v0, -0x4f5aec76

    .line 51
    .line 52
    .line 53
    move-object/from16 v2, p7

    .line 54
    .line 55
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 56
    .line 57
    .line 58
    move-result-object v14

    .line 59
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_0

    .line 64
    .line 65
    const/4 v0, 0x4

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    const/4 v0, 0x2

    .line 68
    :goto_0
    or-int v0, p8, v0

    .line 69
    .line 70
    invoke-virtual {v14, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-eqz v6, :cond_1

    .line 75
    .line 76
    const/16 v6, 0x20

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    const/16 v6, 0x10

    .line 80
    .line 81
    :goto_1
    or-int/2addr v0, v6

    .line 82
    invoke-virtual {v14, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_2

    .line 87
    .line 88
    const/16 v6, 0x100

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    const/16 v6, 0x80

    .line 92
    .line 93
    :goto_2
    or-int/2addr v0, v6

    .line 94
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-eqz v6, :cond_3

    .line 99
    .line 100
    const/16 v6, 0x800

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_3
    const/16 v6, 0x400

    .line 104
    .line 105
    :goto_3
    or-int/2addr v0, v6

    .line 106
    invoke-virtual {v14, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    if-eqz v6, :cond_4

    .line 111
    .line 112
    const/16 v6, 0x4000

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_4
    const/16 v6, 0x2000

    .line 116
    .line 117
    :goto_4
    or-int/2addr v0, v6

    .line 118
    invoke-virtual {v14, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    if-eqz v6, :cond_5

    .line 123
    .line 124
    const/high16 v6, 0x20000

    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_5
    const/high16 v6, 0x10000

    .line 128
    .line 129
    :goto_5
    or-int/2addr v0, v6

    .line 130
    invoke-virtual {v14, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    if-eqz v6, :cond_6

    .line 135
    .line 136
    const/high16 v6, 0x100000

    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_6
    const/high16 v6, 0x80000

    .line 140
    .line 141
    :goto_6
    or-int/2addr v0, v6

    .line 142
    const v6, 0x92493

    .line 143
    .line 144
    .line 145
    and-int/2addr v6, v0

    .line 146
    const v15, 0x92492

    .line 147
    .line 148
    .line 149
    if-ne v6, v15, :cond_8

    .line 150
    .line 151
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    if-nez v6, :cond_7

    .line 156
    .line 157
    goto :goto_8

    .line 158
    :cond_7
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 159
    .line 160
    .line 161
    :goto_7
    move-object v10, v14

    .line 162
    goto/16 :goto_15

    .line 163
    .line 164
    :cond_8
    :goto_8
    instance-of v6, v1, Lcom/apple/android/music/radio3/g$b;

    .line 165
    .line 166
    const/4 v15, 0x1

    .line 167
    const/4 v12, 0x0

    .line 168
    const/4 v10, 0x0

    .line 169
    if-eqz v6, :cond_9

    .line 170
    .line 171
    const v0, -0x726aff48

    .line 172
    .line 173
    .line 174
    invoke-virtual {v14, v0}, Lz0/q;->P(I)V

    .line 175
    .line 176
    .line 177
    invoke-static {v10, v14, v12, v15}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v14, v12}, Lz0/q;->Y(Z)V

    .line 181
    .line 182
    .line 183
    goto :goto_7

    .line 184
    :cond_9
    instance-of v6, v1, Lcom/apple/android/music/radio3/g$a;

    .line 185
    .line 186
    if-eqz v6, :cond_a

    .line 187
    .line 188
    const v2, -0x7269b33e

    .line 189
    .line 190
    .line 191
    invoke-virtual {v14, v2}, Lz0/q;->P(I)V

    .line 192
    .line 193
    .line 194
    move-object v2, v1

    .line 195
    check-cast v2, Lcom/apple/android/music/radio3/g$a;

    .line 196
    .line 197
    shr-int/lit8 v0, v0, 0xc

    .line 198
    .line 199
    and-int/lit8 v0, v0, 0x70

    .line 200
    .line 201
    iget-object v2, v2, Lcom/apple/android/music/radio3/g$a;->a:Ljava/util/List;

    .line 202
    .line 203
    invoke-static {v2, v13, v14, v0, v12}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v14, v12}, Lz0/q;->Y(Z)V

    .line 207
    .line 208
    .line 209
    goto :goto_7

    .line 210
    :cond_a
    instance-of v6, v1, Lcom/apple/android/music/radio3/g$c;

    .line 211
    .line 212
    if-eqz v6, :cond_1c

    .line 213
    .line 214
    const v6, -0x72644991

    .line 215
    .line 216
    .line 217
    invoke-virtual {v14, v6}, Lz0/q;->P(I)V

    .line 218
    .line 219
    .line 220
    sget-object v6, LRb/n;->h:Lz0/E1;

    .line 221
    .line 222
    invoke-virtual {v14, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    check-cast v6, LZb/g;

    .line 227
    .line 228
    const/4 v15, 0x3

    .line 229
    invoke-static {v12, v14, v15}, LU/O;->a(ILz0/n;I)LU/L;

    .line 230
    .line 231
    .line 232
    move-result-object v15

    .line 233
    sget-object v8, LRb/n;->m:Lz0/E1;

    .line 234
    .line 235
    invoke-virtual {v14, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    check-cast v8, LQj/g;

    .line 240
    .line 241
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 242
    .line 243
    const v5, -0xbf2af69

    .line 244
    .line 245
    .line 246
    invoke-virtual {v14, v5}, Lz0/q;->P(I)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v14, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v5

    .line 253
    invoke-virtual {v14, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v17

    .line 257
    or-int v5, v5, v17

    .line 258
    .line 259
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v12

    .line 263
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 264
    .line 265
    if-nez v5, :cond_b

    .line 266
    .line 267
    if-ne v12, v10, :cond_c

    .line 268
    .line 269
    :cond_b
    new-instance v12, Lcom/apple/android/music/radio3/f$a;

    .line 270
    .line 271
    const/4 v5, 0x0

    .line 272
    invoke-direct {v12, v8, v15, v5}, Lcom/apple/android/music/radio3/f$a;-><init>(LQj/g;LU/L;Lkotlin/coroutines/Continuation;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v14, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    :cond_c
    check-cast v12, Loi/p;

    .line 279
    .line 280
    const/4 v5, 0x0

    .line 281
    invoke-virtual {v14, v5}, Lz0/q;->Y(Z)V

    .line 282
    .line 283
    .line 284
    invoke-static {v2, v12, v14}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 285
    .line 286
    .line 287
    move-object v2, v1

    .line 288
    check-cast v2, Lcom/apple/android/music/radio3/g$c;

    .line 289
    .line 290
    iget-object v2, v2, Lcom/apple/android/music/radio3/g$c;->b:Ljava/util/ArrayList;

    .line 291
    .line 292
    new-instance v4, Ljava/util/ArrayList;

    .line 293
    .line 294
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 295
    .line 296
    .line 297
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    :cond_d
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 302
    .line 303
    .line 304
    move-result v5

    .line 305
    if-eqz v5, :cond_e

    .line 306
    .line 307
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    instance-of v8, v5, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 312
    .line 313
    if-eqz v8, :cond_d

    .line 314
    .line 315
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    goto :goto_9

    .line 319
    :cond_e
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    :cond_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 324
    .line 325
    .line 326
    move-result v5

    .line 327
    const/16 v8, 0x13c

    .line 328
    .line 329
    if-eqz v5, :cond_10

    .line 330
    .line 331
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v5

    .line 335
    move-object v12, v5

    .line 336
    check-cast v12, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 337
    .line 338
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v12

    .line 342
    if-eqz v12, :cond_f

    .line 343
    .line 344
    invoke-static {v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 345
    .line 346
    .line 347
    move-result v12

    .line 348
    if-ne v12, v8, :cond_f

    .line 349
    .line 350
    goto :goto_a

    .line 351
    :cond_10
    const/4 v5, 0x0

    .line 352
    :goto_a
    check-cast v5, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 353
    .line 354
    if-eqz v5, :cond_11

    .line 355
    .line 356
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    if-eqz v2, :cond_11

    .line 361
    .line 362
    const-string v5, "children"

    .line 363
    .line 364
    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 369
    .line 370
    if-eqz v2, :cond_11

    .line 371
    .line 372
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    if-eqz v2, :cond_11

    .line 377
    .line 378
    array-length v2, v2

    .line 379
    goto :goto_b

    .line 380
    :cond_11
    const/4 v2, 0x2

    .line 381
    :goto_b
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 382
    .line 383
    .line 384
    move-result-object v5

    .line 385
    const/4 v8, 0x0

    .line 386
    invoke-static {v5, v8, v2}, Lcom/apple/android/music/radio3/f;->b(Ljava/lang/Integer;Ljava/lang/String;I)LW8/c;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    sget-object v5, LRb/n;->c:Lz0/E1;

    .line 391
    .line 392
    invoke-virtual {v14, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v8

    .line 396
    check-cast v8, Lbc/l;

    .line 397
    .line 398
    iget-object v8, v8, Lbc/l;->a:Loi/q;

    .line 399
    .line 400
    const/16 v17, 0x0

    .line 401
    .line 402
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 403
    .line 404
    .line 405
    move-result-object v12

    .line 406
    invoke-interface {v8, v2, v14, v12}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    check-cast v2, LW8/b;

    .line 411
    .line 412
    iget v2, v2, LW8/b;->c:F

    .line 413
    .line 414
    float-to-int v8, v2

    .line 415
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 416
    .line 417
    invoke-virtual {v14, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v5

    .line 421
    check-cast v5, Lbc/l;

    .line 422
    .line 423
    iget v5, v5, Lbc/l;->b:F

    .line 424
    .line 425
    const/4 v12, 0x0

    .line 426
    const/4 v1, 0x2

    .line 427
    invoke-static {v2, v5, v12, v1}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 428
    .line 429
    .line 430
    move-result-object v5

    .line 431
    invoke-static {v14}, LRb/I;->a(Lz0/n;)Z

    .line 432
    .line 433
    .line 434
    move-result v1

    .line 435
    invoke-static {v14}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 436
    .line 437
    .line 438
    move-result-object v12

    .line 439
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 440
    .line 441
    const/4 v7, 0x0

    .line 442
    invoke-static {v3, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    move-object v7, v10

    .line 447
    iget-wide v9, v14, Lz0/q;->T:J

    .line 448
    .line 449
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 450
    .line 451
    .line 452
    move-result v9

    .line 453
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 454
    .line 455
    .line 456
    move-result-object v10

    .line 457
    move-object/from16 v19, v7

    .line 458
    .line 459
    invoke-static {v2, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 460
    .line 461
    .line 462
    move-result-object v7

    .line 463
    sget-object v20, Lo1/g;->I:Lo1/g$a;

    .line 464
    .line 465
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 466
    .line 467
    .line 468
    move/from16 v20, v9

    .line 469
    .line 470
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 471
    .line 472
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 473
    .line 474
    .line 475
    iget-boolean v11, v14, Lz0/q;->S:Z

    .line 476
    .line 477
    if-eqz v11, :cond_12

    .line 478
    .line 479
    invoke-virtual {v14, v9}, Lz0/q;->H(Loi/a;)V

    .line 480
    .line 481
    .line 482
    goto :goto_c

    .line 483
    :cond_12
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 484
    .line 485
    .line 486
    :goto_c
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 487
    .line 488
    invoke-static {v3, v9, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 489
    .line 490
    .line 491
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 492
    .line 493
    invoke-static {v10, v3, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 494
    .line 495
    .line 496
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 501
    .line 502
    invoke-static {v14, v3, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 503
    .line 504
    .line 505
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 506
    .line 507
    invoke-static {v14, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 508
    .line 509
    .line 510
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 511
    .line 512
    invoke-static {v7, v3, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 513
    .line 514
    .line 515
    const/4 v3, 0x6

    .line 516
    const/4 v7, 0x0

    .line 517
    invoke-static {v2, v12, v7, v3}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 518
    .line 519
    .line 520
    move-result-object v18

    .line 521
    sget-object v2, LSb/v;->a:LSb/v;

    .line 522
    .line 523
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 524
    .line 525
    .line 526
    const/16 v2, 0x186

    .line 527
    .line 528
    const/4 v3, 0x0

    .line 529
    const/4 v9, 0x2

    .line 530
    invoke-static {v3, v7, v14, v2, v9}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 531
    .line 532
    .line 533
    move-result-object v16

    .line 534
    const v2, -0x4f18ba45

    .line 535
    .line 536
    .line 537
    invoke-virtual {v14, v2}, Lz0/q;->P(I)V

    .line 538
    .line 539
    .line 540
    and-int/lit8 v2, v0, 0xe

    .line 541
    .line 542
    const/4 v7, 0x4

    .line 543
    if-eq v2, v7, :cond_13

    .line 544
    .line 545
    move v2, v3

    .line 546
    goto :goto_d

    .line 547
    :cond_13
    const/4 v2, 0x1

    .line 548
    :goto_d
    invoke-virtual {v14, v1}, Lz0/q;->c(Z)Z

    .line 549
    .line 550
    .line 551
    move-result v7

    .line 552
    or-int/2addr v2, v7

    .line 553
    and-int/lit8 v7, v0, 0x70

    .line 554
    .line 555
    const/16 v9, 0x20

    .line 556
    .line 557
    if-ne v7, v9, :cond_14

    .line 558
    .line 559
    const/4 v7, 0x1

    .line 560
    goto :goto_e

    .line 561
    :cond_14
    move v7, v3

    .line 562
    :goto_e
    or-int/2addr v2, v7

    .line 563
    invoke-virtual {v14, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 564
    .line 565
    .line 566
    move-result v7

    .line 567
    or-int/2addr v2, v7

    .line 568
    invoke-virtual {v14, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    move-result v7

    .line 572
    or-int/2addr v2, v7

    .line 573
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    move-result v7

    .line 577
    or-int/2addr v2, v7

    .line 578
    and-int/lit16 v7, v0, 0x380

    .line 579
    .line 580
    const/16 v9, 0x100

    .line 581
    .line 582
    if-ne v7, v9, :cond_15

    .line 583
    .line 584
    const/4 v7, 0x1

    .line 585
    goto :goto_f

    .line 586
    :cond_15
    move v7, v3

    .line 587
    :goto_f
    or-int/2addr v2, v7

    .line 588
    and-int/lit16 v7, v0, 0x1c00

    .line 589
    .line 590
    const/16 v9, 0x800

    .line 591
    .line 592
    if-ne v7, v9, :cond_16

    .line 593
    .line 594
    const/4 v7, 0x1

    .line 595
    goto :goto_10

    .line 596
    :cond_16
    move v7, v3

    .line 597
    :goto_10
    or-int/2addr v2, v7

    .line 598
    const v7, 0xe000

    .line 599
    .line 600
    .line 601
    and-int/2addr v7, v0

    .line 602
    const/16 v9, 0x4000

    .line 603
    .line 604
    if-ne v7, v9, :cond_17

    .line 605
    .line 606
    const/4 v7, 0x1

    .line 607
    goto :goto_11

    .line 608
    :cond_17
    move v7, v3

    .line 609
    :goto_11
    or-int/2addr v2, v7

    .line 610
    invoke-virtual {v14, v8}, Lz0/q;->e(I)Z

    .line 611
    .line 612
    .line 613
    move-result v7

    .line 614
    or-int/2addr v2, v7

    .line 615
    const/high16 v7, 0x380000

    .line 616
    .line 617
    and-int/2addr v0, v7

    .line 618
    const/high16 v7, 0x100000

    .line 619
    .line 620
    if-eq v0, v7, :cond_18

    .line 621
    .line 622
    move v0, v3

    .line 623
    goto :goto_12

    .line 624
    :cond_18
    const/4 v0, 0x1

    .line 625
    :goto_12
    or-int/2addr v0, v2

    .line 626
    invoke-virtual {v14, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 627
    .line 628
    .line 629
    move-result v2

    .line 630
    or-int/2addr v0, v2

    .line 631
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object v2

    .line 635
    if-nez v0, :cond_1a

    .line 636
    .line 637
    move-object/from16 v7, v19

    .line 638
    .line 639
    if-ne v2, v7, :cond_19

    .line 640
    .line 641
    goto :goto_13

    .line 642
    :cond_19
    move-object v0, v2

    .line 643
    move v13, v3

    .line 644
    move v2, v1

    .line 645
    goto :goto_14

    .line 646
    :cond_1a
    :goto_13
    new-instance v0, Loa/o;

    .line 647
    .line 648
    move-object/from16 v11, p1

    .line 649
    .line 650
    move-object/from16 v7, p4

    .line 651
    .line 652
    move-object/from16 v9, p6

    .line 653
    .line 654
    move v2, v1

    .line 655
    move v13, v3

    .line 656
    move-object v3, v5

    .line 657
    move-object v10, v6

    .line 658
    move-object/from16 v1, p0

    .line 659
    .line 660
    move-object/from16 v5, p2

    .line 661
    .line 662
    move-object/from16 v6, p3

    .line 663
    .line 664
    invoke-direct/range {v0 .. v12}, Loa/o;-><init>(Lcom/apple/android/music/radio3/g;ZLO0/i;Ljava/util/ArrayList;Loi/p;Loi/q;Loi/q;ILZb/g;LZb/g;Loi/a;Lmh/w;)V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v14, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 668
    .line 669
    .line 670
    :goto_14
    move-object v9, v0

    .line 671
    check-cast v9, Loi/l;

    .line 672
    .line 673
    invoke-virtual {v14, v13}, Lz0/q;->Y(Z)V

    .line 674
    .line 675
    .line 676
    const/4 v7, 0x0

    .line 677
    const/4 v8, 0x0

    .line 678
    const/4 v4, 0x0

    .line 679
    const/4 v5, 0x0

    .line 680
    const/4 v6, 0x0

    .line 681
    const/4 v11, 0x0

    .line 682
    move-object v0, v12

    .line 683
    const/16 v12, 0x1f8

    .line 684
    .line 685
    move-object v10, v14

    .line 686
    move-object/from16 v3, v16

    .line 687
    .line 688
    move-object/from16 v1, v18

    .line 689
    .line 690
    move-object v14, v0

    .line 691
    move v0, v2

    .line 692
    move-object v2, v15

    .line 693
    invoke-static/range {v1 .. v12}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 694
    .line 695
    .line 696
    sget-object v1, LRb/n;->b:Lz0/E1;

    .line 697
    .line 698
    invoke-virtual {v1, v14}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 699
    .line 700
    .line 701
    move-result-object v1

    .line 702
    new-instance v3, Lcom/apple/android/music/radio3/f$d;

    .line 703
    .line 704
    invoke-direct {v3, v2, v0}, Lcom/apple/android/music/radio3/f$d;-><init>(LU/L;Z)V

    .line 705
    .line 706
    .line 707
    const v0, -0x2c4636f0

    .line 708
    .line 709
    .line 710
    const/4 v2, 0x1

    .line 711
    invoke-static {v0, v2, v3, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    const/16 v3, 0x38

    .line 716
    .line 717
    invoke-static {v1, v0, v10, v3}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 718
    .line 719
    .line 720
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 721
    .line 722
    .line 723
    invoke-virtual {v10, v13}, Lz0/q;->Y(Z)V

    .line 724
    .line 725
    .line 726
    :goto_15
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 727
    .line 728
    .line 729
    move-result-object v9

    .line 730
    if-eqz v9, :cond_1b

    .line 731
    .line 732
    new-instance v0, Loa/p;

    .line 733
    .line 734
    move-object/from16 v1, p0

    .line 735
    .line 736
    move-object/from16 v2, p1

    .line 737
    .line 738
    move-object/from16 v3, p2

    .line 739
    .line 740
    move-object/from16 v4, p3

    .line 741
    .line 742
    move-object/from16 v5, p4

    .line 743
    .line 744
    move-object/from16 v6, p5

    .line 745
    .line 746
    move-object/from16 v7, p6

    .line 747
    .line 748
    move/from16 v8, p8

    .line 749
    .line 750
    invoke-direct/range {v0 .. v8}, Loa/p;-><init>(Lcom/apple/android/music/radio3/g;Loi/a;Loi/p;Loi/q;Loi/q;Loi/a;LZb/g;I)V

    .line 751
    .line 752
    .line 753
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 754
    .line 755
    :cond_1b
    return-void

    .line 756
    :cond_1c
    move v13, v12

    .line 757
    move-object v10, v14

    .line 758
    const v0, -0xbf2e152

    .line 759
    .line 760
    .line 761
    invoke-static {v0, v10, v13}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 762
    .line 763
    .line 764
    move-result-object v0

    .line 765
    throw v0
.end method

.method public static final b(Ljava/lang/Integer;Ljava/lang/String;I)LW8/c;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x1e8

    .line 9
    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    sget-object p0, LW8/c;->a:LW8/c;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    :goto_0
    if-nez p0, :cond_2

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const/16 v0, 0x13c

    .line 23
    .line 24
    if-ne p0, v0, :cond_6

    .line 25
    .line 26
    const/4 p0, 0x6

    .line 27
    if-gt p2, p0, :cond_3

    .line 28
    .line 29
    sget-object p0, LW8/c;->lsm6:LW8/c;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_3
    const/4 p0, 0x7

    .line 33
    if-ne p2, p0, :cond_4

    .line 34
    .line 35
    sget-object p0, LW8/c;->lsm7:LW8/c;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_4
    const/16 p0, 0x9

    .line 39
    .line 40
    if-gt p2, p0, :cond_5

    .line 41
    .line 42
    sget-object p0, LW8/c;->lsm9:LW8/c;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_5
    sget-object p0, LW8/c;->lsm12:LW8/c;

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_6
    :goto_1
    const-string p0, "expanded"

    .line 49
    .line 50
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_7

    .line 55
    .line 56
    sget-object p0, LW8/c;->a:LW8/c;

    .line 57
    .line 58
    return-object p0

    .line 59
    :cond_7
    sget-object p0, LW8/c;->b:LW8/c;

    .line 60
    .line 61
    return-object p0
.end method
