.class public final LSb/E3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LW8/c;Ljava/util/List;Ljava/lang/String;Loi/l;Loi/q;Loi/p;LS/T0;Lz0/n;II)V
    .locals 19

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v7, p2

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    move-object/from16 v6, p5

    .line 8
    .line 9
    move-object/from16 v9, p6

    .line 10
    .line 11
    move-object/from16 v0, p7

    .line 12
    .line 13
    const-string v1, "entities"

    .line 14
    .line 15
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "onLockupClicked"

    .line 19
    .line 20
    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "onLockupLongClicked"

    .line 24
    .line 25
    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const v1, 0x1deff686

    .line 29
    .line 30
    .line 31
    move-object/from16 v3, p8

    .line 32
    .line 33
    invoke-interface {v3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 34
    .line 35
    .line 36
    move-result-object v13

    .line 37
    move-object/from16 v1, p0

    .line 38
    .line 39
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 44
    .line 45
    const/4 v3, 0x4

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v3, 0x2

    .line 48
    :goto_0
    or-int v3, p9, v3

    .line 49
    .line 50
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    if-eqz v8, :cond_1

    .line 55
    .line 56
    const/16 v8, 0x20

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const/16 v8, 0x10

    .line 60
    .line 61
    :goto_1
    or-int/2addr v3, v8

    .line 62
    invoke-virtual {v13, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    if-eqz v8, :cond_2

    .line 67
    .line 68
    const/16 v8, 0x100

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_2
    const/16 v8, 0x80

    .line 72
    .line 73
    :goto_2
    or-int/2addr v3, v8

    .line 74
    and-int/lit8 v8, p10, 0x8

    .line 75
    .line 76
    if-eqz v8, :cond_3

    .line 77
    .line 78
    or-int/lit16 v3, v3, 0xc00

    .line 79
    .line 80
    move-object/from16 v11, p3

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_3
    move-object/from16 v11, p3

    .line 84
    .line 85
    invoke-virtual {v13, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v12

    .line 89
    if-eqz v12, :cond_4

    .line 90
    .line 91
    const/16 v12, 0x800

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_4
    const/16 v12, 0x400

    .line 95
    .line 96
    :goto_3
    or-int/2addr v3, v12

    .line 97
    :goto_4
    invoke-virtual {v13, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v12

    .line 101
    if-eqz v12, :cond_5

    .line 102
    .line 103
    const/16 v12, 0x4000

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_5
    const/16 v12, 0x2000

    .line 107
    .line 108
    :goto_5
    or-int/2addr v3, v12

    .line 109
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v12

    .line 113
    if-eqz v12, :cond_6

    .line 114
    .line 115
    const/high16 v12, 0x20000

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_6
    const/high16 v12, 0x10000

    .line 119
    .line 120
    :goto_6
    or-int/2addr v3, v12

    .line 121
    invoke-virtual {v13, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v12

    .line 125
    if-eqz v12, :cond_7

    .line 126
    .line 127
    const/high16 v12, 0x100000

    .line 128
    .line 129
    goto :goto_7

    .line 130
    :cond_7
    const/high16 v12, 0x80000

    .line 131
    .line 132
    :goto_7
    or-int/2addr v3, v12

    .line 133
    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v12

    .line 137
    if-eqz v12, :cond_8

    .line 138
    .line 139
    const/high16 v12, 0x800000

    .line 140
    .line 141
    goto :goto_8

    .line 142
    :cond_8
    const/high16 v12, 0x400000

    .line 143
    .line 144
    :goto_8
    or-int/2addr v12, v3

    .line 145
    const v3, 0x492493

    .line 146
    .line 147
    .line 148
    and-int/2addr v3, v12

    .line 149
    const v15, 0x492492

    .line 150
    .line 151
    .line 152
    if-ne v3, v15, :cond_a

    .line 153
    .line 154
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-nez v3, :cond_9

    .line 159
    .line 160
    goto :goto_9

    .line 161
    :cond_9
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 162
    .line 163
    .line 164
    move-object v4, v11

    .line 165
    goto/16 :goto_11

    .line 166
    .line 167
    :cond_a
    :goto_9
    if-eqz v8, :cond_b

    .line 168
    .line 169
    const/4 v3, 0x0

    .line 170
    move-object v11, v3

    .line 171
    :cond_b
    invoke-static {v13}, LV/c0;->a(Lz0/n;)LV/Z;

    .line 172
    .line 173
    .line 174
    move-result-object v15

    .line 175
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 176
    .line 177
    invoke-virtual {v13, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    check-cast v8, Lbc/l;

    .line 182
    .line 183
    iget-object v8, v8, Lbc/l;->a:Loi/q;

    .line 184
    .line 185
    shr-int/lit8 v17, v12, 0x3

    .line 186
    .line 187
    and-int/lit8 v17, v17, 0xe

    .line 188
    .line 189
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 190
    .line 191
    .line 192
    move-result-object v10

    .line 193
    invoke-interface {v8, v2, v13, v10}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v8

    .line 197
    check-cast v8, LW8/b;

    .line 198
    .line 199
    iget v8, v8, LW8/b;->c:F

    .line 200
    .line 201
    float-to-int v8, v8

    .line 202
    const v10, -0x4b0636a6

    .line 203
    .line 204
    .line 205
    invoke-virtual {v13, v10}, Lz0/q;->P(I)V

    .line 206
    .line 207
    .line 208
    if-eqz v5, :cond_c

    .line 209
    .line 210
    const v14, -0x15c8d049

    .line 211
    .line 212
    .line 213
    invoke-virtual {v13, v14}, Lz0/q;->P(I)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v13, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v14

    .line 220
    check-cast v14, Lbc/l;

    .line 221
    .line 222
    iget v14, v14, Lbc/l;->b:F

    .line 223
    .line 224
    invoke-virtual {v13, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v18

    .line 228
    move-object/from16 v10, v18

    .line 229
    .line 230
    check-cast v10, Lbc/l;

    .line 231
    .line 232
    iget v10, v10, Lbc/l;->b:F

    .line 233
    .line 234
    invoke-virtual {v13, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v18

    .line 238
    move-object/from16 v4, v18

    .line 239
    .line 240
    check-cast v4, Lbc/l;

    .line 241
    .line 242
    iget v4, v4, Lbc/l;->h:F

    .line 243
    .line 244
    const/4 v1, 0x0

    .line 245
    const/4 v2, 0x2

    .line 246
    invoke-static {v14, v1, v10, v4, v2}, LS/O0;->b(FFFFI)LS/T0;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    const/4 v2, 0x0

    .line 251
    invoke-virtual {v13, v2}, Lz0/q;->Y(Z)V

    .line 252
    .line 253
    .line 254
    const/4 v2, 0x0

    .line 255
    goto :goto_a

    .line 256
    :cond_c
    const v1, -0x15c3a49c

    .line 257
    .line 258
    .line 259
    invoke-virtual {v13, v1}, Lz0/q;->P(I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v13, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    check-cast v1, Lbc/l;

    .line 267
    .line 268
    iget v1, v1, Lbc/l;->b:F

    .line 269
    .line 270
    invoke-virtual {v13, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    check-cast v2, Lbc/l;

    .line 275
    .line 276
    iget v2, v2, Lbc/l;->h:F

    .line 277
    .line 278
    new-instance v4, LS/T0;

    .line 279
    .line 280
    invoke-direct {v4, v1, v2, v1, v2}, LS/T0;-><init>(FFFF)V

    .line 281
    .line 282
    .line 283
    const/4 v2, 0x0

    .line 284
    invoke-virtual {v13, v2}, Lz0/q;->Y(Z)V

    .line 285
    .line 286
    .line 287
    move-object v1, v4

    .line 288
    :goto_a
    const v4, -0x4b063254

    .line 289
    .line 290
    .line 291
    invoke-virtual {v13, v4}, Lz0/q;->P(I)V

    .line 292
    .line 293
    .line 294
    if-eqz v0, :cond_d

    .line 295
    .line 296
    invoke-static {v1, v0, v13}, LO2/j;->j(LS/T0;LS/R0;Lz0/n;)LS/T0;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    :cond_d
    invoke-virtual {v13, v2}, Lz0/q;->Y(Z)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v13, v2}, Lz0/q;->Y(Z)V

    .line 304
    .line 305
    .line 306
    new-instance v2, LV/b$a;

    .line 307
    .line 308
    invoke-direct {v2, v8}, LV/b$a;-><init>(I)V

    .line 309
    .line 310
    .line 311
    sget-object v4, LS/e;->a:LS/e$k;

    .line 312
    .line 313
    invoke-virtual {v13, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    check-cast v4, Lbc/l;

    .line 318
    .line 319
    iget v4, v4, Lbc/l;->e:F

    .line 320
    .line 321
    invoke-static {v4}, LS/e;->g(F)LS/e$j;

    .line 322
    .line 323
    .line 324
    move-result-object v10

    .line 325
    invoke-virtual {v13, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    check-cast v3, Lbc/l;

    .line 330
    .line 331
    iget v3, v3, Lbc/l;->h:F

    .line 332
    .line 333
    invoke-static {v3}, LS/e;->g(F)LS/e$j;

    .line 334
    .line 335
    .line 336
    move-result-object v14

    .line 337
    const v3, -0x4b05ed4f

    .line 338
    .line 339
    .line 340
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    .line 341
    .line 342
    .line 343
    const v3, 0xe000

    .line 344
    .line 345
    .line 346
    and-int/2addr v3, v12

    .line 347
    const/16 v8, 0x4000

    .line 348
    .line 349
    if-ne v3, v8, :cond_e

    .line 350
    .line 351
    const/4 v3, 0x1

    .line 352
    goto :goto_b

    .line 353
    :cond_e
    const/4 v3, 0x0

    .line 354
    :goto_b
    invoke-virtual {v13, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v8

    .line 358
    or-int/2addr v3, v8

    .line 359
    and-int/lit16 v8, v12, 0x1c00

    .line 360
    .line 361
    const/16 v4, 0x800

    .line 362
    .line 363
    if-ne v8, v4, :cond_f

    .line 364
    .line 365
    const/4 v4, 0x1

    .line 366
    goto :goto_c

    .line 367
    :cond_f
    const/4 v4, 0x0

    .line 368
    :goto_c
    or-int/2addr v3, v4

    .line 369
    const/high16 v4, 0x70000

    .line 370
    .line 371
    and-int/2addr v4, v12

    .line 372
    const/high16 v8, 0x20000

    .line 373
    .line 374
    if-ne v4, v8, :cond_10

    .line 375
    .line 376
    const/4 v4, 0x1

    .line 377
    goto :goto_d

    .line 378
    :cond_10
    const/4 v4, 0x0

    .line 379
    :goto_d
    or-int/2addr v3, v4

    .line 380
    const/high16 v4, 0x380000

    .line 381
    .line 382
    and-int/2addr v4, v12

    .line 383
    const/high16 v8, 0x100000

    .line 384
    .line 385
    if-ne v4, v8, :cond_11

    .line 386
    .line 387
    const/16 v17, 0x1

    .line 388
    .line 389
    goto :goto_e

    .line 390
    :cond_11
    const/16 v17, 0x0

    .line 391
    .line 392
    :goto_e
    or-int v3, v3, v17

    .line 393
    .line 394
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    if-nez v3, :cond_13

    .line 399
    .line 400
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 401
    .line 402
    if-ne v4, v3, :cond_12

    .line 403
    .line 404
    goto :goto_f

    .line 405
    :cond_12
    move-object/from16 v16, v11

    .line 406
    .line 407
    goto :goto_10

    .line 408
    :cond_13
    :goto_f
    new-instance v3, LO/s0;

    .line 409
    .line 410
    const/4 v4, 0x1

    .line 411
    move-object v8, v6

    .line 412
    move-object v6, v5

    .line 413
    move-object v5, v11

    .line 414
    invoke-direct/range {v3 .. v9}, LO/s0;-><init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 415
    .line 416
    .line 417
    move-object/from16 v16, v5

    .line 418
    .line 419
    invoke-virtual {v13, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 420
    .line 421
    .line 422
    move-object v4, v3

    .line 423
    :goto_10
    check-cast v4, Loi/l;

    .line 424
    .line 425
    const/4 v3, 0x0

    .line 426
    invoke-virtual {v13, v3}, Lz0/q;->Y(Z)V

    .line 427
    .line 428
    .line 429
    shl-int/lit8 v3, v12, 0x3

    .line 430
    .line 431
    and-int/lit8 v3, v3, 0x70

    .line 432
    .line 433
    move-object v8, v10

    .line 434
    const/4 v10, 0x0

    .line 435
    const/4 v11, 0x0

    .line 436
    const/4 v9, 0x0

    .line 437
    move-object v5, v15

    .line 438
    const/16 v15, 0x390

    .line 439
    .line 440
    move-object v6, v1

    .line 441
    move-object v12, v4

    .line 442
    move-object v7, v14

    .line 443
    move-object/from16 v4, p0

    .line 444
    .line 445
    move v14, v3

    .line 446
    move-object v3, v2

    .line 447
    invoke-static/range {v3 .. v15}, LV/h;->a(LV/b$a;LO0/i;LV/Z;LS/T0;LS/e$m;LS/e$e;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 448
    .line 449
    .line 450
    move-object/from16 v4, v16

    .line 451
    .line 452
    :goto_11
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 453
    .line 454
    .line 455
    move-result-object v11

    .line 456
    if-eqz v11, :cond_14

    .line 457
    .line 458
    new-instance v0, LSb/C3;

    .line 459
    .line 460
    move-object/from16 v1, p0

    .line 461
    .line 462
    move-object/from16 v2, p1

    .line 463
    .line 464
    move-object/from16 v3, p2

    .line 465
    .line 466
    move-object/from16 v5, p4

    .line 467
    .line 468
    move-object/from16 v6, p5

    .line 469
    .line 470
    move-object/from16 v7, p6

    .line 471
    .line 472
    move-object/from16 v8, p7

    .line 473
    .line 474
    move/from16 v9, p9

    .line 475
    .line 476
    move/from16 v10, p10

    .line 477
    .line 478
    invoke-direct/range {v0 .. v10}, LSb/C3;-><init>(LO0/i;LW8/c;Ljava/util/List;Ljava/lang/String;Loi/l;Loi/q;Loi/p;LS/T0;II)V

    .line 479
    .line 480
    .line 481
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 482
    .line 483
    :cond_14
    return-void
.end method
