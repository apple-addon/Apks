.class public final LVa/u;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lkotlin/Pair;Ljava/util/LinkedHashMap;LTa/o;LTa/k0;Lkotlin/Pair;FLV0/n;LV0/n;Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move-object/from16 v7, p6

    .line 6
    .line 7
    move/from16 v9, p9

    .line 8
    .line 9
    const v0, 0x6f16c0

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p8

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v15

    .line 18
    and-int/lit8 v0, v9, 0x6

    .line 19
    .line 20
    move-object/from16 v10, p0

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v15, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const/4 v0, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x2

    .line 33
    :goto_0
    or-int/2addr v0, v9

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v0, v9

    .line 36
    :goto_1
    and-int/lit8 v1, v9, 0x30

    .line 37
    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    invoke-virtual {v15, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    const/16 v1, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v1, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v0, v1

    .line 52
    :cond_3
    and-int/lit16 v1, v9, 0x180

    .line 53
    .line 54
    move-object/from16 v14, p2

    .line 55
    .line 56
    if-nez v1, :cond_5

    .line 57
    .line 58
    invoke-virtual {v15, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_4

    .line 63
    .line 64
    const/16 v1, 0x100

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v1, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v0, v1

    .line 70
    :cond_5
    and-int/lit16 v1, v9, 0xc00

    .line 71
    .line 72
    if-nez v1, :cond_7

    .line 73
    .line 74
    invoke-virtual {v15, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_6

    .line 79
    .line 80
    const/16 v1, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v1, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v0, v1

    .line 86
    :cond_7
    and-int/lit16 v1, v9, 0x6000

    .line 87
    .line 88
    move-object/from16 v11, p4

    .line 89
    .line 90
    if-nez v1, :cond_9

    .line 91
    .line 92
    invoke-virtual {v15, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_8

    .line 97
    .line 98
    const/16 v1, 0x4000

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_8
    const/16 v1, 0x2000

    .line 102
    .line 103
    :goto_5
    or-int/2addr v0, v1

    .line 104
    :cond_9
    const/high16 v1, 0x30000

    .line 105
    .line 106
    and-int/2addr v1, v9

    .line 107
    move/from16 v6, p5

    .line 108
    .line 109
    if-nez v1, :cond_b

    .line 110
    .line 111
    invoke-virtual {v15, v6}, Lz0/q;->d(F)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_a

    .line 116
    .line 117
    const/high16 v1, 0x20000

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_a
    const/high16 v1, 0x10000

    .line 121
    .line 122
    :goto_6
    or-int/2addr v0, v1

    .line 123
    :cond_b
    const/high16 v1, 0x180000

    .line 124
    .line 125
    and-int/2addr v1, v9

    .line 126
    const/high16 v3, 0x100000

    .line 127
    .line 128
    if-nez v1, :cond_d

    .line 129
    .line 130
    invoke-virtual {v15, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_c

    .line 135
    .line 136
    move v1, v3

    .line 137
    goto :goto_7

    .line 138
    :cond_c
    const/high16 v1, 0x80000

    .line 139
    .line 140
    :goto_7
    or-int/2addr v0, v1

    .line 141
    :cond_d
    const/high16 v1, 0xc00000

    .line 142
    .line 143
    and-int/2addr v1, v9

    .line 144
    move-object/from16 v8, p7

    .line 145
    .line 146
    if-nez v1, :cond_f

    .line 147
    .line 148
    invoke-virtual {v15, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_e

    .line 153
    .line 154
    const/high16 v1, 0x800000

    .line 155
    .line 156
    goto :goto_8

    .line 157
    :cond_e
    const/high16 v1, 0x400000

    .line 158
    .line 159
    :goto_8
    or-int/2addr v0, v1

    .line 160
    :cond_f
    const v1, 0x492493

    .line 161
    .line 162
    .line 163
    and-int/2addr v1, v0

    .line 164
    const v5, 0x492492

    .line 165
    .line 166
    .line 167
    if-ne v1, v5, :cond_11

    .line 168
    .line 169
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    if-nez v1, :cond_10

    .line 174
    .line 175
    goto :goto_9

    .line 176
    :cond_10
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 177
    .line 178
    .line 179
    goto/16 :goto_c

    .line 180
    .line 181
    :cond_11
    :goto_9
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 182
    .line 183
    const/high16 v5, 0x3f800000    # 1.0f

    .line 184
    .line 185
    invoke-static {v1, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    const v5, 0x692263db

    .line 190
    .line 191
    .line 192
    invoke-virtual {v15, v5}, Lz0/q;->P(I)V

    .line 193
    .line 194
    .line 195
    const/high16 v5, 0x380000

    .line 196
    .line 197
    and-int/2addr v5, v0

    .line 198
    const/4 v12, 0x0

    .line 199
    if-ne v5, v3, :cond_12

    .line 200
    .line 201
    const/4 v3, 0x1

    .line 202
    goto :goto_a

    .line 203
    :cond_12
    move v3, v12

    .line 204
    :goto_a
    invoke-virtual {v15, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    or-int/2addr v3, v5

    .line 209
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    if-nez v3, :cond_13

    .line 214
    .line 215
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 216
    .line 217
    if-ne v5, v3, :cond_14

    .line 218
    .line 219
    :cond_13
    new-instance v5, LAa/m;

    .line 220
    .line 221
    const/4 v3, 0x2

    .line 222
    invoke-direct {v5, v7, v3, v4}, LAa/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v15, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    :cond_14
    check-cast v5, Loi/l;

    .line 229
    .line 230
    invoke-virtual {v15, v12}, Lz0/q;->Y(Z)V

    .line 231
    .line 232
    .line 233
    invoke-static {v1, v5}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 238
    .line 239
    invoke-static {v3, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    iget-wide v13, v15, Lz0/q;->T:J

    .line 244
    .line 245
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 250
    .line 251
    .line 252
    move-result-object v12

    .line 253
    invoke-static {v1, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 258
    .line 259
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 263
    .line 264
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 265
    .line 266
    .line 267
    iget-boolean v14, v15, Lz0/q;->S:Z

    .line 268
    .line 269
    if-eqz v14, :cond_15

    .line 270
    .line 271
    invoke-virtual {v15, v13}, Lz0/q;->H(Loi/a;)V

    .line 272
    .line 273
    .line 274
    goto :goto_b

    .line 275
    :cond_15
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 276
    .line 277
    .line 278
    :goto_b
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 279
    .line 280
    invoke-static {v3, v13, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 281
    .line 282
    .line 283
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 284
    .line 285
    invoke-static {v12, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 286
    .line 287
    .line 288
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 293
    .line 294
    invoke-static {v15, v3, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 295
    .line 296
    .line 297
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 298
    .line 299
    invoke-static {v15, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 300
    .line 301
    .line 302
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 303
    .line 304
    invoke-static {v1, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 305
    .line 306
    .line 307
    const-string v1, "main"

    .line 308
    .line 309
    invoke-static {v1, v2}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    move-object v12, v3

    .line 314
    check-cast v12, LTa/f;

    .line 315
    .line 316
    and-int/lit8 v3, v0, 0xe

    .line 317
    .line 318
    shr-int/lit8 v5, v0, 0x9

    .line 319
    .line 320
    and-int/lit8 v5, v5, 0x70

    .line 321
    .line 322
    or-int/2addr v3, v5

    .line 323
    shr-int/lit8 v5, v0, 0x6

    .line 324
    .line 325
    and-int/lit16 v5, v5, 0x1c00

    .line 326
    .line 327
    or-int/2addr v5, v3

    .line 328
    shl-int/lit8 v13, v0, 0x6

    .line 329
    .line 330
    const v17, 0xe000

    .line 331
    .line 332
    .line 333
    and-int v13, v13, v17

    .line 334
    .line 335
    or-int v16, v5, v13

    .line 336
    .line 337
    move-object/from16 v14, p2

    .line 338
    .line 339
    move v13, v6

    .line 340
    const/4 v5, 0x1

    .line 341
    invoke-static/range {v10 .. v16}, LVa/u;->c(Lkotlin/Pair;Lkotlin/Pair;LTa/f;FLTa/o;Lz0/n;I)V

    .line 342
    .line 343
    .line 344
    invoke-static {v1, v2}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    move-object v13, v1

    .line 349
    check-cast v13, LTa/f;

    .line 350
    .line 351
    const-string v1, "red"

    .line 352
    .line 353
    invoke-static {v1, v2}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    move-object/from16 v16, v1

    .line 358
    .line 359
    check-cast v16, LTa/f;

    .line 360
    .line 361
    const-string v1, "orange"

    .line 362
    .line 363
    invoke-static {v1, v2}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    check-cast v1, LTa/f;

    .line 368
    .line 369
    const-string v6, "white"

    .line 370
    .line 371
    invoke-static {v6, v2}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v6

    .line 375
    move-object/from16 v18, v6

    .line 376
    .line 377
    check-cast v18, LTa/f;

    .line 378
    .line 379
    const-string v6, "blue"

    .line 380
    .line 381
    invoke-static {v6, v2}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v6

    .line 385
    move-object/from16 v19, v6

    .line 386
    .line 387
    check-cast v19, LTa/f;

    .line 388
    .line 389
    sget-object v6, LTa/T;->a:Lz0/E1;

    .line 390
    .line 391
    invoke-virtual {v15, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v6

    .line 395
    check-cast v6, LTa/m0;

    .line 396
    .line 397
    shr-int/lit8 v10, v0, 0xf

    .line 398
    .line 399
    and-int/lit16 v10, v10, 0x380

    .line 400
    .line 401
    or-int/2addr v3, v10

    .line 402
    shr-int/lit8 v0, v0, 0x3

    .line 403
    .line 404
    and-int v0, v0, v17

    .line 405
    .line 406
    or-int v21, v3, v0

    .line 407
    .line 408
    move-object/from16 v10, p0

    .line 409
    .line 410
    move-object/from16 v11, p4

    .line 411
    .line 412
    move/from16 v14, p5

    .line 413
    .line 414
    move-object/from16 v17, v1

    .line 415
    .line 416
    move-object v12, v8

    .line 417
    move-object/from16 v20, v15

    .line 418
    .line 419
    move-object v15, v6

    .line 420
    invoke-static/range {v10 .. v21}, LVa/u;->b(Lkotlin/Pair;Lkotlin/Pair;LV0/n;LTa/f;FLTa/m0;LTa/f;LTa/f;LTa/f;LTa/f;Lz0/n;I)V

    .line 421
    .line 422
    .line 423
    move-object/from16 v15, v20

    .line 424
    .line 425
    invoke-virtual {v15, v5}, Lz0/q;->Y(Z)V

    .line 426
    .line 427
    .line 428
    :goto_c
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 429
    .line 430
    .line 431
    move-result-object v10

    .line 432
    if-eqz v10, :cond_16

    .line 433
    .line 434
    new-instance v0, LVa/m;

    .line 435
    .line 436
    move-object/from16 v1, p0

    .line 437
    .line 438
    move-object/from16 v3, p2

    .line 439
    .line 440
    move-object/from16 v5, p4

    .line 441
    .line 442
    move/from16 v6, p5

    .line 443
    .line 444
    move-object/from16 v8, p7

    .line 445
    .line 446
    invoke-direct/range {v0 .. v9}, LVa/m;-><init>(Lkotlin/Pair;Ljava/util/LinkedHashMap;LTa/o;LTa/k0;Lkotlin/Pair;FLV0/n;LV0/n;I)V

    .line 447
    .line 448
    .line 449
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 450
    .line 451
    :cond_16
    return-void
.end method

.method public static final b(Lkotlin/Pair;Lkotlin/Pair;LV0/n;LTa/f;FLTa/m0;LTa/f;LTa/f;LTa/f;LTa/f;Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v4, p3

    .line 2
    .line 3
    move-object/from16 v8, p5

    .line 4
    .line 5
    move-object/from16 v11, p6

    .line 6
    .line 7
    move-object/from16 v9, p7

    .line 8
    .line 9
    move-object/from16 v10, p8

    .line 10
    .line 11
    move-object/from16 v12, p9

    .line 12
    .line 13
    move/from16 v13, p11

    .line 14
    .line 15
    const v0, -0x51df8936

    .line 16
    .line 17
    .line 18
    move-object/from16 v1, p10

    .line 19
    .line 20
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v14

    .line 24
    and-int/lit8 v0, v13, 0x6

    .line 25
    .line 26
    move-object/from16 v15, p0

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v14, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    const/4 v0, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x2

    .line 39
    :goto_0
    or-int/2addr v0, v13

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v0, v13

    .line 42
    :goto_1
    and-int/lit8 v2, v13, 0x30

    .line 43
    .line 44
    if-nez v2, :cond_3

    .line 45
    .line 46
    move-object/from16 v2, p1

    .line 47
    .line 48
    invoke-virtual {v14, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_2

    .line 53
    .line 54
    const/16 v5, 0x20

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/16 v5, 0x10

    .line 58
    .line 59
    :goto_2
    or-int/2addr v0, v5

    .line 60
    goto :goto_3

    .line 61
    :cond_3
    move-object/from16 v2, p1

    .line 62
    .line 63
    :goto_3
    and-int/lit16 v5, v13, 0x180

    .line 64
    .line 65
    if-nez v5, :cond_5

    .line 66
    .line 67
    move-object/from16 v5, p2

    .line 68
    .line 69
    invoke-virtual {v14, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-eqz v7, :cond_4

    .line 74
    .line 75
    const/16 v7, 0x100

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_4
    const/16 v7, 0x80

    .line 79
    .line 80
    :goto_4
    or-int/2addr v0, v7

    .line 81
    goto :goto_5

    .line 82
    :cond_5
    move-object/from16 v5, p2

    .line 83
    .line 84
    :goto_5
    and-int/lit16 v7, v13, 0xc00

    .line 85
    .line 86
    if-nez v7, :cond_7

    .line 87
    .line 88
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    if-eqz v7, :cond_6

    .line 93
    .line 94
    const/16 v7, 0x800

    .line 95
    .line 96
    goto :goto_6

    .line 97
    :cond_6
    const/16 v7, 0x400

    .line 98
    .line 99
    :goto_6
    or-int/2addr v0, v7

    .line 100
    :cond_7
    and-int/lit16 v7, v13, 0x6000

    .line 101
    .line 102
    const/16 p10, 0x20

    .line 103
    .line 104
    if-nez v7, :cond_9

    .line 105
    .line 106
    move/from16 v7, p4

    .line 107
    .line 108
    invoke-virtual {v14, v7}, Lz0/q;->d(F)Z

    .line 109
    .line 110
    .line 111
    move-result v16

    .line 112
    if-eqz v16, :cond_8

    .line 113
    .line 114
    const/16 v16, 0x4000

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_8
    const/16 v16, 0x2000

    .line 118
    .line 119
    :goto_7
    or-int v0, v0, v16

    .line 120
    .line 121
    goto :goto_8

    .line 122
    :cond_9
    move/from16 v7, p4

    .line 123
    .line 124
    :goto_8
    const/high16 v16, 0x30000

    .line 125
    .line 126
    and-int v16, v13, v16

    .line 127
    .line 128
    if-nez v16, :cond_b

    .line 129
    .line 130
    invoke-virtual {v14, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v16

    .line 134
    if-eqz v16, :cond_a

    .line 135
    .line 136
    const/high16 v16, 0x20000

    .line 137
    .line 138
    goto :goto_9

    .line 139
    :cond_a
    const/high16 v16, 0x10000

    .line 140
    .line 141
    :goto_9
    or-int v0, v0, v16

    .line 142
    .line 143
    :cond_b
    const/high16 v16, 0x180000

    .line 144
    .line 145
    and-int v16, v13, v16

    .line 146
    .line 147
    if-nez v16, :cond_d

    .line 148
    .line 149
    invoke-virtual {v14, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v16

    .line 153
    if-eqz v16, :cond_c

    .line 154
    .line 155
    const/high16 v16, 0x100000

    .line 156
    .line 157
    goto :goto_a

    .line 158
    :cond_c
    const/high16 v16, 0x80000

    .line 159
    .line 160
    :goto_a
    or-int v0, v0, v16

    .line 161
    .line 162
    :cond_d
    const/high16 v16, 0xc00000

    .line 163
    .line 164
    and-int v16, v13, v16

    .line 165
    .line 166
    if-nez v16, :cond_f

    .line 167
    .line 168
    invoke-virtual {v14, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v16

    .line 172
    if-eqz v16, :cond_e

    .line 173
    .line 174
    const/high16 v16, 0x800000

    .line 175
    .line 176
    goto :goto_b

    .line 177
    :cond_e
    const/high16 v16, 0x400000

    .line 178
    .line 179
    :goto_b
    or-int v0, v0, v16

    .line 180
    .line 181
    :cond_f
    const/high16 v16, 0x6000000

    .line 182
    .line 183
    and-int v16, v13, v16

    .line 184
    .line 185
    if-nez v16, :cond_11

    .line 186
    .line 187
    invoke-virtual {v14, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v16

    .line 191
    if-eqz v16, :cond_10

    .line 192
    .line 193
    const/high16 v16, 0x4000000

    .line 194
    .line 195
    goto :goto_c

    .line 196
    :cond_10
    const/high16 v16, 0x2000000

    .line 197
    .line 198
    :goto_c
    or-int v0, v0, v16

    .line 199
    .line 200
    :cond_11
    const/high16 v16, 0x30000000

    .line 201
    .line 202
    and-int v16, v13, v16

    .line 203
    .line 204
    if-nez v16, :cond_13

    .line 205
    .line 206
    invoke-virtual {v14, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v16

    .line 210
    if-eqz v16, :cond_12

    .line 211
    .line 212
    const/high16 v16, 0x20000000

    .line 213
    .line 214
    goto :goto_d

    .line 215
    :cond_12
    const/high16 v16, 0x10000000

    .line 216
    .line 217
    :goto_d
    or-int v0, v0, v16

    .line 218
    .line 219
    :cond_13
    const v16, 0x12492493

    .line 220
    .line 221
    .line 222
    and-int v3, v0, v16

    .line 223
    .line 224
    const v6, 0x12492492

    .line 225
    .line 226
    .line 227
    if-ne v3, v6, :cond_15

    .line 228
    .line 229
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    if-nez v3, :cond_14

    .line 234
    .line 235
    goto :goto_e

    .line 236
    :cond_14
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 237
    .line 238
    .line 239
    goto/16 :goto_17

    .line 240
    .line 241
    :cond_15
    :goto_e
    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    check-cast v3, Ljava/lang/Number;

    .line 246
    .line 247
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 248
    .line 249
    .line 250
    move-result v3

    .line 251
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v6

    .line 255
    check-cast v6, Ljava/lang/Number;

    .line 256
    .line 257
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 258
    .line 259
    .line 260
    move-result v6

    .line 261
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 262
    .line 263
    .line 264
    move-result v3

    .line 265
    int-to-long v1, v3

    .line 266
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 267
    .line 268
    .line 269
    move-result v3

    .line 270
    move-wide/from16 v18, v1

    .line 271
    .line 272
    int-to-long v1, v3

    .line 273
    shl-long v18, v18, p10

    .line 274
    .line 275
    const-wide v20, 0xffffffffL

    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    and-long v1, v1, v20

    .line 281
    .line 282
    or-long v1, v18, v1

    .line 283
    .line 284
    invoke-virtual/range {p1 .. p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    check-cast v3, Ljava/lang/Number;

    .line 289
    .line 290
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 291
    .line 292
    .line 293
    move-result v3

    .line 294
    const/4 v6, 0x2

    .line 295
    int-to-float v6, v6

    .line 296
    div-float/2addr v3, v6

    .line 297
    invoke-virtual/range {p1 .. p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v17

    .line 301
    check-cast v17, Ljava/lang/Number;

    .line 302
    .line 303
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Number;->floatValue()F

    .line 304
    .line 305
    .line 306
    move-result v17

    .line 307
    div-float v6, v17, v6

    .line 308
    .line 309
    const v5, -0x1b4ae8d4

    .line 310
    .line 311
    .line 312
    invoke-virtual {v14, v5}, Lz0/q;->P(I)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v5

    .line 319
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 320
    .line 321
    if-ne v5, v13, :cond_16

    .line 322
    .line 323
    const v5, 0x3f59999a    # 0.85f

    .line 324
    .line 325
    .line 326
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 327
    .line 328
    .line 329
    move-result-object v5

    .line 330
    iget-wide v9, v8, LTa/m0;->d:J

    .line 331
    .line 332
    const v7, 0x3f333333    # 0.7f

    .line 333
    .line 334
    .line 335
    invoke-static {v9, v10, v7}, LV0/y;->b(JF)J

    .line 336
    .line 337
    .line 338
    move-result-wide v9

    .line 339
    new-instance v7, LV0/y;

    .line 340
    .line 341
    invoke-direct {v7, v9, v10}, LV0/y;-><init>(J)V

    .line 342
    .line 343
    .line 344
    new-instance v9, Lkotlin/Pair;

    .line 345
    .line 346
    invoke-direct {v9, v5, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    const/high16 v5, 0x3f800000    # 1.0f

    .line 350
    .line 351
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 352
    .line 353
    .line 354
    move-result-object v5

    .line 355
    sget-wide v7, LV0/y;->e:J

    .line 356
    .line 357
    new-instance v10, LV0/y;

    .line 358
    .line 359
    invoke-direct {v10, v7, v8}, LV0/y;-><init>(J)V

    .line 360
    .line 361
    .line 362
    new-instance v7, Lkotlin/Pair;

    .line 363
    .line 364
    invoke-direct {v7, v5, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 365
    .line 366
    .line 367
    filled-new-array {v9, v7}, [Lkotlin/Pair;

    .line 368
    .line 369
    .line 370
    move-result-object v5

    .line 371
    const-wide/16 v7, 0x0

    .line 372
    .line 373
    const/4 v9, 0x0

    .line 374
    const/16 v10, 0xe

    .line 375
    .line 376
    invoke-static {v5, v7, v8, v9, v10}, LV0/v$a;->f([Lkotlin/Pair;JFI)LV0/Z;

    .line 377
    .line 378
    .line 379
    move-result-object v5

    .line 380
    invoke-virtual {v14, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 381
    .line 382
    .line 383
    :cond_16
    move-object v8, v5

    .line 384
    check-cast v8, LV0/v;

    .line 385
    .line 386
    const/4 v9, 0x0

    .line 387
    invoke-virtual {v14, v9}, Lz0/q;->Y(Z)V

    .line 388
    .line 389
    .line 390
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 391
    .line 392
    const/4 v7, 0x0

    .line 393
    const/4 v10, 0x1

    .line 394
    invoke-static {v5, v7, v10}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 395
    .line 396
    .line 397
    move-result-object v5

    .line 398
    invoke-virtual {v15}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v7

    .line 402
    check-cast v7, LO1/f;

    .line 403
    .line 404
    iget v7, v7, LO1/f;->a:F

    .line 405
    .line 406
    invoke-virtual {v15}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v17

    .line 410
    move-object/from16 v10, v17

    .line 411
    .line 412
    check-cast v10, LO1/f;

    .line 413
    .line 414
    iget v10, v10, LO1/f;->a:F

    .line 415
    .line 416
    invoke-static {v5, v7, v10}, LS/f1;->p(LO0/i;FF)LO0/i;

    .line 417
    .line 418
    .line 419
    move-result-object v10

    .line 420
    const v5, -0x1b4ac1a4

    .line 421
    .line 422
    .line 423
    invoke-virtual {v14, v5}, Lz0/q;->P(I)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v14, v3}, Lz0/q;->d(F)Z

    .line 427
    .line 428
    .line 429
    move-result v5

    .line 430
    invoke-virtual {v14, v6}, Lz0/q;->d(F)Z

    .line 431
    .line 432
    .line 433
    move-result v7

    .line 434
    or-int/2addr v5, v7

    .line 435
    invoke-virtual {v14, v1, v2}, Lz0/q;->f(J)Z

    .line 436
    .line 437
    .line 438
    move-result v7

    .line 439
    or-int/2addr v5, v7

    .line 440
    and-int/lit16 v7, v0, 0x380

    .line 441
    .line 442
    const/16 v9, 0x100

    .line 443
    .line 444
    if-ne v7, v9, :cond_17

    .line 445
    .line 446
    const/4 v7, 0x1

    .line 447
    goto :goto_f

    .line 448
    :cond_17
    const/4 v7, 0x0

    .line 449
    :goto_f
    or-int/2addr v5, v7

    .line 450
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    move-result v7

    .line 454
    or-int/2addr v5, v7

    .line 455
    const v7, 0xe000

    .line 456
    .line 457
    .line 458
    and-int/2addr v7, v0

    .line 459
    const/16 v9, 0x4000

    .line 460
    .line 461
    if-ne v7, v9, :cond_18

    .line 462
    .line 463
    const/4 v7, 0x1

    .line 464
    goto :goto_10

    .line 465
    :cond_18
    const/4 v7, 0x0

    .line 466
    :goto_10
    or-int/2addr v5, v7

    .line 467
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v7

    .line 471
    if-nez v5, :cond_19

    .line 472
    .line 473
    if-ne v7, v13, :cond_1a

    .line 474
    .line 475
    :cond_19
    move v5, v0

    .line 476
    goto :goto_11

    .line 477
    :cond_1a
    move/from16 v9, p10

    .line 478
    .line 479
    move/from16 v16, v0

    .line 480
    .line 481
    move v5, v6

    .line 482
    move-object v0, v7

    .line 483
    move-wide v6, v1

    .line 484
    move v1, v3

    .line 485
    goto :goto_12

    .line 486
    :goto_11
    new-instance v0, LVa/n;

    .line 487
    .line 488
    move/from16 v9, p10

    .line 489
    .line 490
    move/from16 v16, v5

    .line 491
    .line 492
    move v5, v6

    .line 493
    move-wide v6, v1

    .line 494
    move-object v2, v4

    .line 495
    move-object/from16 v1, p2

    .line 496
    .line 497
    move v4, v3

    .line 498
    move/from16 v3, p4

    .line 499
    .line 500
    invoke-direct/range {v0 .. v7}, LVa/n;-><init>(LV0/n;LTa/f;FFFJ)V

    .line 501
    .line 502
    .line 503
    move v1, v4

    .line 504
    move-object v4, v2

    .line 505
    invoke-virtual {v14, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 506
    .line 507
    .line 508
    :goto_12
    check-cast v0, Loi/l;

    .line 509
    .line 510
    const/4 v2, 0x0

    .line 511
    invoke-virtual {v14, v2}, Lz0/q;->Y(Z)V

    .line 512
    .line 513
    .line 514
    invoke-static {v10, v0}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    const v3, -0x1b4a4b3a

    .line 519
    .line 520
    .line 521
    invoke-virtual {v14, v3}, Lz0/q;->P(I)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {v14, v1}, Lz0/q;->d(F)Z

    .line 525
    .line 526
    .line 527
    move-result v3

    .line 528
    invoke-virtual {v14, v5}, Lz0/q;->d(F)Z

    .line 529
    .line 530
    .line 531
    move-result v10

    .line 532
    or-int/2addr v3, v10

    .line 533
    invoke-virtual {v14, v6, v7}, Lz0/q;->f(J)Z

    .line 534
    .line 535
    .line 536
    move-result v10

    .line 537
    or-int/2addr v3, v10

    .line 538
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    move-result v10

    .line 542
    or-int/2addr v3, v10

    .line 543
    and-int/lit8 v10, v16, 0x70

    .line 544
    .line 545
    if-ne v10, v9, :cond_1b

    .line 546
    .line 547
    const/4 v9, 0x1

    .line 548
    goto :goto_13

    .line 549
    :cond_1b
    move v9, v2

    .line 550
    :goto_13
    or-int/2addr v3, v9

    .line 551
    invoke-virtual {v14, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    move-result v9

    .line 555
    or-int/2addr v3, v9

    .line 556
    const/high16 v9, 0x70000

    .line 557
    .line 558
    and-int v9, v16, v9

    .line 559
    .line 560
    const/high16 v10, 0x20000

    .line 561
    .line 562
    if-ne v9, v10, :cond_1c

    .line 563
    .line 564
    const/4 v10, 0x1

    .line 565
    goto :goto_14

    .line 566
    :cond_1c
    move v10, v2

    .line 567
    :goto_14
    or-int/2addr v3, v10

    .line 568
    move-object/from16 v9, p7

    .line 569
    .line 570
    invoke-virtual {v14, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 571
    .line 572
    .line 573
    move-result v10

    .line 574
    or-int/2addr v3, v10

    .line 575
    move-object/from16 v10, p8

    .line 576
    .line 577
    invoke-virtual {v14, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    move-result v16

    .line 581
    or-int v3, v3, v16

    .line 582
    .line 583
    invoke-virtual {v14, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    move-result v16

    .line 587
    or-int v3, v3, v16

    .line 588
    .line 589
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v2

    .line 593
    if-nez v3, :cond_1d

    .line 594
    .line 595
    if-ne v2, v13, :cond_1e

    .line 596
    .line 597
    :cond_1d
    move-object v2, v0

    .line 598
    goto :goto_15

    .line 599
    :cond_1e
    move-object/from16 v22, v0

    .line 600
    .line 601
    const/4 v13, 0x0

    .line 602
    goto :goto_16

    .line 603
    :goto_15
    new-instance v0, LVa/o;

    .line 604
    .line 605
    move-object/from16 v22, v2

    .line 606
    .line 607
    move v2, v5

    .line 608
    move-object v3, v8

    .line 609
    move-object v8, v9

    .line 610
    move-object v9, v10

    .line 611
    const/4 v13, 0x0

    .line 612
    move-object/from16 v10, p1

    .line 613
    .line 614
    move-wide/from16 v23, v6

    .line 615
    .line 616
    move-object/from16 v7, p5

    .line 617
    .line 618
    move-object v6, v4

    .line 619
    move-wide/from16 v4, v23

    .line 620
    .line 621
    invoke-direct/range {v0 .. v12}, LVa/o;-><init>(FFLV0/v;JLTa/f;LTa/m0;LTa/f;LTa/f;Lkotlin/Pair;LTa/f;LTa/f;)V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v14, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 625
    .line 626
    .line 627
    move-object v2, v0

    .line 628
    :goto_16
    check-cast v2, Loi/l;

    .line 629
    .line 630
    invoke-virtual {v14, v13}, Lz0/q;->Y(Z)V

    .line 631
    .line 632
    .line 633
    move-object/from16 v0, v22

    .line 634
    .line 635
    invoke-static {v0, v2}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    invoke-static {v0, v14, v13}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 640
    .line 641
    .line 642
    :goto_17
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 643
    .line 644
    .line 645
    move-result-object v12

    .line 646
    if-eqz v12, :cond_1f

    .line 647
    .line 648
    new-instance v0, LVa/p;

    .line 649
    .line 650
    move-object/from16 v2, p1

    .line 651
    .line 652
    move-object/from16 v3, p2

    .line 653
    .line 654
    move-object/from16 v4, p3

    .line 655
    .line 656
    move/from16 v5, p4

    .line 657
    .line 658
    move-object/from16 v6, p5

    .line 659
    .line 660
    move-object/from16 v7, p6

    .line 661
    .line 662
    move-object/from16 v8, p7

    .line 663
    .line 664
    move-object/from16 v9, p8

    .line 665
    .line 666
    move-object/from16 v10, p9

    .line 667
    .line 668
    move/from16 v11, p11

    .line 669
    .line 670
    move-object v1, v15

    .line 671
    invoke-direct/range {v0 .. v11}, LVa/p;-><init>(Lkotlin/Pair;Lkotlin/Pair;LV0/n;LTa/f;FLTa/m0;LTa/f;LTa/f;LTa/f;LTa/f;I)V

    .line 672
    .line 673
    .line 674
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 675
    .line 676
    :cond_1f
    return-void
.end method

.method public static final c(Lkotlin/Pair;Lkotlin/Pair;LTa/f;FLTa/o;Lz0/n;I)V
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "LO1/f;",
            "LO1/f;",
            ">;",
            "Lkotlin/Pair<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "LTa/f;",
            "F",
            "LTa/o;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move/from16 v4, p3

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    move/from16 v6, p6

    .line 8
    .line 9
    const v0, -0x72681f11

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p5

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    and-int/lit8 v1, v6, 0x6

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    move-object/from16 v1, p0

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    if-eqz v7, :cond_0

    .line 30
    .line 31
    const/4 v7, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v7, v2

    .line 34
    :goto_0
    or-int/2addr v7, v6

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move-object/from16 v1, p0

    .line 37
    .line 38
    move v7, v6

    .line 39
    :goto_1
    and-int/lit8 v8, v6, 0x30

    .line 40
    .line 41
    move-object/from16 v12, p1

    .line 42
    .line 43
    if-nez v8, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    if-eqz v8, :cond_2

    .line 50
    .line 51
    const/16 v8, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v8, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v7, v8

    .line 57
    :cond_3
    and-int/lit16 v8, v6, 0x180

    .line 58
    .line 59
    if-nez v8, :cond_5

    .line 60
    .line 61
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-eqz v8, :cond_4

    .line 66
    .line 67
    const/16 v8, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v8, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v7, v8

    .line 73
    :cond_5
    and-int/lit16 v8, v6, 0xc00

    .line 74
    .line 75
    if-nez v8, :cond_7

    .line 76
    .line 77
    invoke-virtual {v0, v4}, Lz0/q;->d(F)Z

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    if-eqz v8, :cond_6

    .line 82
    .line 83
    const/16 v8, 0x800

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_6
    const/16 v8, 0x400

    .line 87
    .line 88
    :goto_4
    or-int/2addr v7, v8

    .line 89
    :cond_7
    and-int/lit16 v8, v6, 0x6000

    .line 90
    .line 91
    if-nez v8, :cond_9

    .line 92
    .line 93
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v8

    .line 97
    if-eqz v8, :cond_8

    .line 98
    .line 99
    const/16 v8, 0x4000

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_8
    const/16 v8, 0x2000

    .line 103
    .line 104
    :goto_5
    or-int/2addr v7, v8

    .line 105
    :cond_9
    and-int/lit16 v8, v7, 0x2493

    .line 106
    .line 107
    const/16 v11, 0x2492

    .line 108
    .line 109
    if-ne v8, v11, :cond_b

    .line 110
    .line 111
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    if-nez v8, :cond_a

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_a
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 119
    .line 120
    .line 121
    goto/16 :goto_d

    .line 122
    .line 123
    :cond_b
    :goto_6
    sget-object v8, LTa/T;->a:Lz0/E1;

    .line 124
    .line 125
    invoke-virtual {v0, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    check-cast v8, LTa/m0;

    .line 130
    .line 131
    iget-object v11, v5, LTa/o;->b:LTa/b$d;

    .line 132
    .line 133
    iget-object v13, v5, LTa/o;->a:LTa/b$d;

    .line 134
    .line 135
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v14

    .line 139
    check-cast v14, LO1/f;

    .line 140
    .line 141
    iget v14, v14, LO1/f;->a:F

    .line 142
    .line 143
    invoke-static {v14, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 144
    .line 145
    .line 146
    move-result v14

    .line 147
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v15

    .line 151
    check-cast v15, LO1/f;

    .line 152
    .line 153
    iget v15, v15, LO1/f;->a:F

    .line 154
    .line 155
    invoke-static {v15, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->B(FLz0/n;)F

    .line 156
    .line 157
    .line 158
    move-result v15

    .line 159
    invoke-virtual {v12}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v16

    .line 163
    check-cast v16, Ljava/lang/Number;

    .line 164
    .line 165
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->floatValue()F

    .line 166
    .line 167
    .line 168
    move-result v16

    .line 169
    int-to-float v2, v2

    .line 170
    div-float v21, v16, v2

    .line 171
    .line 172
    invoke-virtual {v12}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v16

    .line 176
    check-cast v16, Ljava/lang/Number;

    .line 177
    .line 178
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->floatValue()F

    .line 179
    .line 180
    .line 181
    move-result v16

    .line 182
    div-float v22, v16, v2

    .line 183
    .line 184
    const/high16 v2, 0x40000000    # 2.0f

    .line 185
    .line 186
    div-float v19, v14, v2

    .line 187
    .line 188
    div-float v20, v15, v2

    .line 189
    .line 190
    const v2, -0x2f0bce00

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 201
    .line 202
    const/high16 v15, 0x3f000000    # 0.5f

    .line 203
    .line 204
    const v16, 0x3f666666    # 0.9f

    .line 205
    .line 206
    .line 207
    const v23, 0x3f333333    # 0.7f

    .line 208
    .line 209
    .line 210
    if-ne v2, v14, :cond_c

    .line 211
    .line 212
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    sget-wide v9, LV0/y;->h:J

    .line 217
    .line 218
    move/from16 v24, v15

    .line 219
    .line 220
    new-instance v15, LV0/y;

    .line 221
    .line 222
    invoke-direct {v15, v9, v10}, LV0/y;-><init>(J)V

    .line 223
    .line 224
    .line 225
    new-instance v1, Lkotlin/Pair;

    .line 226
    .line 227
    invoke-direct {v1, v2, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    invoke-static/range {v23 .. v23}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    iget-wide v5, v8, LTa/m0;->c:J

    .line 235
    .line 236
    new-instance v15, LV0/y;

    .line 237
    .line 238
    invoke-direct {v15, v5, v6}, LV0/y;-><init>(J)V

    .line 239
    .line 240
    .line 241
    new-instance v5, Lkotlin/Pair;

    .line 242
    .line 243
    invoke-direct {v5, v2, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    new-instance v6, LV0/y;

    .line 251
    .line 252
    invoke-direct {v6, v9, v10}, LV0/y;-><init>(J)V

    .line 253
    .line 254
    .line 255
    new-instance v9, Lkotlin/Pair;

    .line 256
    .line 257
    invoke-direct {v9, v2, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    filled-new-array {v1, v5, v9}, [Lkotlin/Pair;

    .line 261
    .line 262
    .line 263
    move-result-object v18

    .line 264
    new-instance v17, LTa/Z;

    .line 265
    .line 266
    invoke-direct/range {v17 .. v22}, LTa/Z;-><init>([Lkotlin/Pair;FFFF)V

    .line 267
    .line 268
    .line 269
    move-object/from16 v2, v17

    .line 270
    .line 271
    invoke-virtual {v0, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    goto :goto_7

    .line 275
    :cond_c
    move/from16 v24, v15

    .line 276
    .line 277
    :goto_7
    move-object v15, v2

    .line 278
    check-cast v15, LV0/v;

    .line 279
    .line 280
    const/4 v1, 0x0

    .line 281
    const v2, -0x2f0b9880

    .line 282
    .line 283
    .line 284
    invoke-static {v2, v0, v1}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    if-ne v2, v14, :cond_d

    .line 289
    .line 290
    invoke-static/range {v24 .. v24}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    sget-wide v5, LV0/y;->h:J

    .line 295
    .line 296
    new-instance v9, LV0/y;

    .line 297
    .line 298
    invoke-direct {v9, v5, v6}, LV0/y;-><init>(J)V

    .line 299
    .line 300
    .line 301
    new-instance v10, Lkotlin/Pair;

    .line 302
    .line 303
    invoke-direct {v10, v2, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    invoke-static/range {v23 .. v23}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    move-object/from16 v17, v2

    .line 311
    .line 312
    iget-wide v1, v8, LTa/m0;->c:J

    .line 313
    .line 314
    new-instance v9, LV0/y;

    .line 315
    .line 316
    invoke-direct {v9, v1, v2}, LV0/y;-><init>(J)V

    .line 317
    .line 318
    .line 319
    new-instance v1, Lkotlin/Pair;

    .line 320
    .line 321
    move-object/from16 v2, v17

    .line 322
    .line 323
    invoke-direct {v1, v2, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    new-instance v9, LV0/y;

    .line 331
    .line 332
    invoke-direct {v9, v5, v6}, LV0/y;-><init>(J)V

    .line 333
    .line 334
    .line 335
    new-instance v5, Lkotlin/Pair;

    .line 336
    .line 337
    invoke-direct {v5, v2, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    filled-new-array {v10, v1, v5}, [Lkotlin/Pair;

    .line 341
    .line 342
    .line 343
    move-result-object v18

    .line 344
    new-instance v17, LTa/Z;

    .line 345
    .line 346
    invoke-direct/range {v17 .. v22}, LTa/Z;-><init>([Lkotlin/Pair;FFFF)V

    .line 347
    .line 348
    .line 349
    move-object/from16 v2, v17

    .line 350
    .line 351
    invoke-virtual {v0, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    :cond_d
    move-object/from16 v16, v2

    .line 355
    .line 356
    check-cast v16, LV0/v;

    .line 357
    .line 358
    const/4 v9, 0x0

    .line 359
    invoke-virtual {v0, v9}, Lz0/q;->Y(Z)V

    .line 360
    .line 361
    .line 362
    iget-object v1, v11, LTa/b$d;->c:LI/c;

    .line 363
    .line 364
    invoke-virtual {v1}, LI/c;->d()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    check-cast v2, Ljava/lang/Number;

    .line 369
    .line 370
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 371
    .line 372
    .line 373
    move-result v2

    .line 374
    const v5, -0x2f0b6333

    .line 375
    .line 376
    .line 377
    invoke-virtual {v0, v5}, Lz0/q;->P(I)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v0, v2}, Lz0/q;->d(F)Z

    .line 381
    .line 382
    .line 383
    move-result v2

    .line 384
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v5

    .line 388
    const v6, 0x3ecccccd    # 0.4f

    .line 389
    .line 390
    .line 391
    if-nez v2, :cond_f

    .line 392
    .line 393
    if-ne v5, v14, :cond_e

    .line 394
    .line 395
    goto :goto_8

    .line 396
    :cond_e
    move/from16 v25, v6

    .line 397
    .line 398
    goto/16 :goto_9

    .line 399
    .line 400
    :cond_f
    :goto_8
    invoke-virtual {v1}, LI/c;->d()Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    check-cast v2, Ljava/lang/Number;

    .line 405
    .line 406
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 407
    .line 408
    .line 409
    move-result v2

    .line 410
    sub-float v2, v6, v2

    .line 411
    .line 412
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 413
    .line 414
    .line 415
    move-result-object v2

    .line 416
    sget-wide v10, LV0/y;->h:J

    .line 417
    .line 418
    new-instance v5, LV0/y;

    .line 419
    .line 420
    invoke-direct {v5, v10, v11}, LV0/y;-><init>(J)V

    .line 421
    .line 422
    .line 423
    move/from16 v25, v6

    .line 424
    .line 425
    new-instance v6, Lkotlin/Pair;

    .line 426
    .line 427
    invoke-direct {v6, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    invoke-static/range {v23 .. v23}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    move-wide/from16 v17, v10

    .line 435
    .line 436
    iget-wide v9, v8, LTa/m0;->n:J

    .line 437
    .line 438
    new-instance v11, LV0/y;

    .line 439
    .line 440
    invoke-direct {v11, v9, v10}, LV0/y;-><init>(J)V

    .line 441
    .line 442
    .line 443
    new-instance v9, Lkotlin/Pair;

    .line 444
    .line 445
    invoke-direct {v9, v2, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v1}, LI/c;->d()Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v2

    .line 452
    check-cast v2, Ljava/lang/Number;

    .line 453
    .line 454
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 455
    .line 456
    .line 457
    move-result v2

    .line 458
    const/4 v10, 0x3

    .line 459
    int-to-float v10, v10

    .line 460
    div-float/2addr v2, v10

    .line 461
    add-float v2, v2, v23

    .line 462
    .line 463
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 464
    .line 465
    .line 466
    move-result-object v2

    .line 467
    iget-wide v10, v8, LTa/m0;->n:J

    .line 468
    .line 469
    move/from16 v5, v24

    .line 470
    .line 471
    invoke-static {v10, v11, v5}, LV0/y;->b(JF)J

    .line 472
    .line 473
    .line 474
    move-result-wide v10

    .line 475
    new-instance v5, LV0/y;

    .line 476
    .line 477
    invoke-direct {v5, v10, v11}, LV0/y;-><init>(J)V

    .line 478
    .line 479
    .line 480
    new-instance v10, Lkotlin/Pair;

    .line 481
    .line 482
    invoke-direct {v10, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v1}, LI/c;->d()Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    check-cast v2, Ljava/lang/Number;

    .line 490
    .line 491
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 492
    .line 493
    .line 494
    move-result v2

    .line 495
    add-float v2, v2, v23

    .line 496
    .line 497
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 498
    .line 499
    .line 500
    move-result-object v2

    .line 501
    new-instance v5, LV0/y;

    .line 502
    .line 503
    move-wide/from16 v11, v17

    .line 504
    .line 505
    invoke-direct {v5, v11, v12}, LV0/y;-><init>(J)V

    .line 506
    .line 507
    .line 508
    new-instance v11, Lkotlin/Pair;

    .line 509
    .line 510
    invoke-direct {v11, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 511
    .line 512
    .line 513
    filled-new-array {v6, v9, v10, v11}, [Lkotlin/Pair;

    .line 514
    .line 515
    .line 516
    move-result-object v18

    .line 517
    new-instance v17, LTa/Z;

    .line 518
    .line 519
    invoke-direct/range {v17 .. v22}, LTa/Z;-><init>([Lkotlin/Pair;FFFF)V

    .line 520
    .line 521
    .line 522
    move-object/from16 v5, v17

    .line 523
    .line 524
    invoke-virtual {v0, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 525
    .line 526
    .line 527
    :goto_9
    check-cast v5, LV0/v;

    .line 528
    .line 529
    const/4 v9, 0x0

    .line 530
    invoke-virtual {v0, v9}, Lz0/q;->Y(Z)V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v1}, LI/c;->d()Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v2

    .line 537
    check-cast v2, Ljava/lang/Number;

    .line 538
    .line 539
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 540
    .line 541
    .line 542
    move-result v2

    .line 543
    const v6, -0x2f0b1950

    .line 544
    .line 545
    .line 546
    invoke-virtual {v0, v6}, Lz0/q;->P(I)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v0, v2}, Lz0/q;->d(F)Z

    .line 550
    .line 551
    .line 552
    move-result v2

    .line 553
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v6

    .line 557
    if-nez v2, :cond_10

    .line 558
    .line 559
    if-ne v6, v14, :cond_11

    .line 560
    .line 561
    :cond_10
    invoke-static/range {v25 .. v25}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 562
    .line 563
    .line 564
    move-result-object v2

    .line 565
    sget-wide v10, LV0/y;->h:J

    .line 566
    .line 567
    new-instance v6, LV0/y;

    .line 568
    .line 569
    invoke-direct {v6, v10, v11}, LV0/y;-><init>(J)V

    .line 570
    .line 571
    .line 572
    new-instance v12, Lkotlin/Pair;

    .line 573
    .line 574
    invoke-direct {v12, v2, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 575
    .line 576
    .line 577
    const v2, 0x3f4ccccd    # 0.8f

    .line 578
    .line 579
    .line 580
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 581
    .line 582
    .line 583
    move-result-object v6

    .line 584
    move/from16 v17, v2

    .line 585
    .line 586
    iget-wide v2, v8, LTa/m0;->c:J

    .line 587
    .line 588
    new-instance v8, LV0/y;

    .line 589
    .line 590
    invoke-direct {v8, v2, v3}, LV0/y;-><init>(J)V

    .line 591
    .line 592
    .line 593
    new-instance v2, Lkotlin/Pair;

    .line 594
    .line 595
    invoke-direct {v2, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {v1}, LI/c;->d()Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v1

    .line 602
    check-cast v1, Ljava/lang/Number;

    .line 603
    .line 604
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 605
    .line 606
    .line 607
    move-result v1

    .line 608
    add-float v1, v1, v17

    .line 609
    .line 610
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 611
    .line 612
    .line 613
    move-result-object v1

    .line 614
    new-instance v3, LV0/y;

    .line 615
    .line 616
    invoke-direct {v3, v10, v11}, LV0/y;-><init>(J)V

    .line 617
    .line 618
    .line 619
    new-instance v6, Lkotlin/Pair;

    .line 620
    .line 621
    invoke-direct {v6, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    filled-new-array {v12, v2, v6}, [Lkotlin/Pair;

    .line 625
    .line 626
    .line 627
    move-result-object v18

    .line 628
    new-instance v17, LTa/Z;

    .line 629
    .line 630
    invoke-direct/range {v17 .. v22}, LTa/Z;-><init>([Lkotlin/Pair;FFFF)V

    .line 631
    .line 632
    .line 633
    move-object/from16 v6, v17

    .line 634
    .line 635
    invoke-virtual {v0, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 636
    .line 637
    .line 638
    :cond_11
    check-cast v6, LV0/v;

    .line 639
    .line 640
    const/4 v9, 0x0

    .line 641
    invoke-virtual {v0, v9}, Lz0/q;->Y(Z)V

    .line 642
    .line 643
    .line 644
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 645
    .line 646
    const/4 v2, 0x0

    .line 647
    const/4 v3, 0x1

    .line 648
    invoke-static {v1, v2, v3}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 649
    .line 650
    .line 651
    move-result-object v1

    .line 652
    invoke-virtual/range {p0 .. p0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 653
    .line 654
    .line 655
    move-result-object v2

    .line 656
    check-cast v2, LO1/f;

    .line 657
    .line 658
    iget v2, v2, LO1/f;->a:F

    .line 659
    .line 660
    invoke-virtual/range {p0 .. p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 661
    .line 662
    .line 663
    move-result-object v8

    .line 664
    check-cast v8, LO1/f;

    .line 665
    .line 666
    iget v8, v8, LO1/f;->a:F

    .line 667
    .line 668
    invoke-static {v1, v2, v8}, LS/f1;->p(LO0/i;FF)LO0/i;

    .line 669
    .line 670
    .line 671
    move-result-object v1

    .line 672
    const v2, -0x2f0aca52

    .line 673
    .line 674
    .line 675
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 676
    .line 677
    .line 678
    and-int/lit16 v2, v7, 0x1c00

    .line 679
    .line 680
    const/16 v8, 0x800

    .line 681
    .line 682
    if-ne v2, v8, :cond_12

    .line 683
    .line 684
    move v2, v3

    .line 685
    move v8, v2

    .line 686
    :goto_a
    move-object/from16 v3, p2

    .line 687
    .line 688
    goto :goto_b

    .line 689
    :cond_12
    move v8, v3

    .line 690
    const/4 v2, 0x0

    .line 691
    goto :goto_a

    .line 692
    :goto_b
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 693
    .line 694
    .line 695
    move-result v10

    .line 696
    or-int/2addr v2, v10

    .line 697
    iget-object v10, v13, LTa/b$d;->c:LI/c;

    .line 698
    .line 699
    invoke-virtual {v0, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 700
    .line 701
    .line 702
    move-result v11

    .line 703
    or-int/2addr v2, v11

    .line 704
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 705
    .line 706
    .line 707
    move-result-object v11

    .line 708
    if-nez v2, :cond_13

    .line 709
    .line 710
    if-ne v11, v14, :cond_14

    .line 711
    .line 712
    :cond_13
    new-instance v11, LVa/q;

    .line 713
    .line 714
    invoke-direct {v11, v4, v3, v10}, LVa/q;-><init>(FLTa/f;LI/c;)V

    .line 715
    .line 716
    .line 717
    invoke-virtual {v0, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 718
    .line 719
    .line 720
    :cond_14
    check-cast v11, Loi/l;

    .line 721
    .line 722
    const/4 v9, 0x0

    .line 723
    invoke-virtual {v0, v9}, Lz0/q;->Y(Z)V

    .line 724
    .line 725
    .line 726
    invoke-static {v1, v11}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 727
    .line 728
    .line 729
    move-result-object v1

    .line 730
    const v2, -0x2f0a8bce

    .line 731
    .line 732
    .line 733
    invoke-virtual {v0, v2}, Lz0/q;->P(I)V

    .line 734
    .line 735
    .line 736
    and-int/lit8 v2, v7, 0x70

    .line 737
    .line 738
    const/16 v7, 0x20

    .line 739
    .line 740
    if-ne v2, v7, :cond_15

    .line 741
    .line 742
    move/from16 v25, v8

    .line 743
    .line 744
    goto :goto_c

    .line 745
    :cond_15
    const/16 v25, 0x0

    .line 746
    .line 747
    :goto_c
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 748
    .line 749
    .line 750
    move-result v2

    .line 751
    or-int v2, v25, v2

    .line 752
    .line 753
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 754
    .line 755
    .line 756
    move-result v7

    .line 757
    or-int/2addr v2, v7

    .line 758
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 759
    .line 760
    .line 761
    move-result-object v7

    .line 762
    if-nez v2, :cond_16

    .line 763
    .line 764
    if-ne v7, v14, :cond_17

    .line 765
    .line 766
    :cond_16
    new-instance v10, LVa/r;

    .line 767
    .line 768
    const/4 v11, 0x0

    .line 769
    move-object/from16 v12, p1

    .line 770
    .line 771
    move-object v14, v5

    .line 772
    move-object v13, v6

    .line 773
    invoke-direct/range {v10 .. v16}, LVa/r;-><init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 774
    .line 775
    .line 776
    invoke-virtual {v0, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 777
    .line 778
    .line 779
    move-object v7, v10

    .line 780
    :cond_17
    check-cast v7, Loi/l;

    .line 781
    .line 782
    const/4 v9, 0x0

    .line 783
    invoke-virtual {v0, v9}, Lz0/q;->Y(Z)V

    .line 784
    .line 785
    .line 786
    invoke-static {v1, v7}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 787
    .line 788
    .line 789
    move-result-object v1

    .line 790
    invoke-static {v1, v0, v9}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 791
    .line 792
    .line 793
    :goto_d
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 794
    .line 795
    .line 796
    move-result-object v7

    .line 797
    if-eqz v7, :cond_18

    .line 798
    .line 799
    new-instance v0, LVa/s;

    .line 800
    .line 801
    move-object/from16 v1, p0

    .line 802
    .line 803
    move-object/from16 v2, p1

    .line 804
    .line 805
    move-object/from16 v5, p4

    .line 806
    .line 807
    move/from16 v6, p6

    .line 808
    .line 809
    invoke-direct/range {v0 .. v6}, LVa/s;-><init>(Lkotlin/Pair;Lkotlin/Pair;LTa/f;FLTa/o;I)V

    .line 810
    .line 811
    .line 812
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 813
    .line 814
    :cond_18
    return-void
.end method

.method public static final d(Lkotlin/Pair;LTa/r;Lz0/n;I)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "LO1/f;",
            "LO1/f;",
            ">;",
            "LTa/r;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move/from16 v10, p3

    .line 6
    .line 7
    const-string v1, "inputParams"

    .line 8
    .line 9
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v1, -0x2c298a95

    .line 13
    .line 14
    .line 15
    move-object/from16 v2, p2

    .line 16
    .line 17
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    and-int/lit8 v1, v10, 0x6

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v8, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const/4 v1, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v1, 0x2

    .line 34
    :goto_0
    or-int/2addr v1, v10

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v1, v10

    .line 37
    :goto_1
    and-int/lit8 v2, v10, 0x30

    .line 38
    .line 39
    const/16 v11, 0x10

    .line 40
    .line 41
    const/16 v4, 0x20

    .line 42
    .line 43
    if-nez v2, :cond_3

    .line 44
    .line 45
    invoke-virtual {v8, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    move v2, v4

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    move v2, v11

    .line 54
    :goto_2
    or-int/2addr v1, v2

    .line 55
    :cond_3
    move v12, v1

    .line 56
    and-int/lit8 v1, v12, 0x13

    .line 57
    .line 58
    const/16 v2, 0x12

    .line 59
    .line 60
    if-ne v1, v2, :cond_5

    .line 61
    .line 62
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_4

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 70
    .line 71
    .line 72
    move-object v15, v3

    .line 73
    goto/16 :goto_c

    .line 74
    .line 75
    :cond_5
    :goto_3
    invoke-static {v8}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-eqz v1, :cond_11

    .line 80
    .line 81
    instance-of v2, v1, Landroidx/lifecycle/q;

    .line 82
    .line 83
    if-eqz v2, :cond_6

    .line 84
    .line 85
    move-object v2, v1

    .line 86
    check-cast v2, Landroidx/lifecycle/q;

    .line 87
    .line 88
    invoke-interface {v2}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    goto :goto_4

    .line 93
    :cond_6
    sget-object v2, Ls3/a$a;->b:Ls3/a$a;

    .line 94
    .line 95
    :goto_4
    sget-object v5, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 96
    .line 97
    const-class v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 98
    .line 99
    invoke-virtual {v5, v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    invoke-static {v5, v1, v2, v8}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 108
    .line 109
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getTypingSpeed()LQj/x0;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {v1, v8}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    sget-object v1, LTa/s;->a:LTa/s;

    .line 118
    .line 119
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    sget-object v1, LTa/s;->d:LQj/l0;

    .line 123
    .line 124
    invoke-static {v1, v8}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    sget-object v2, LTa/g;->PRE_INPUT:LTa/g;

    .line 129
    .line 130
    sget-object v6, LTa/g;->INPUT:LTa/g;

    .line 131
    .line 132
    filled-new-array {v2, v6}, [LTa/g;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-static {v2}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    check-cast v6, LTa/a;

    .line 145
    .line 146
    iget-object v6, v6, LTa/a;->a:Ljava/lang/Enum;

    .line 147
    .line 148
    invoke-interface {v2, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    const/4 v13, 0x1

    .line 153
    const/4 v14, 0x0

    .line 154
    if-eqz v2, :cond_7

    .line 155
    .line 156
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    check-cast v1, LTa/a;

    .line 161
    .line 162
    iget-object v1, v1, LTa/a;->b:LTa/c;

    .line 163
    .line 164
    sget-object v2, LTa/c;->RUNNING:LTa/c;

    .line 165
    .line 166
    if-ne v1, v2, :cond_7

    .line 167
    .line 168
    move v2, v13

    .line 169
    goto :goto_5

    .line 170
    :cond_7
    move v2, v14

    .line 171
    :goto_5
    const v1, 0x760a18f3

    .line 172
    .line 173
    .line 174
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 182
    .line 183
    if-ne v1, v6, :cond_8

    .line 184
    .line 185
    new-instance v1, LM0/q;

    .line 186
    .line 187
    invoke-direct {v1}, LM0/q;-><init>()V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v8, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :cond_8
    check-cast v1, LM0/q;

    .line 194
    .line 195
    invoke-virtual {v8, v14}, Lz0/q;->Y(Z)V

    .line 196
    .line 197
    .line 198
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    const v9, 0x760a306f

    .line 203
    .line 204
    .line 205
    invoke-virtual {v8, v9}, Lz0/q;->P(I)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v8, v2}, Lz0/q;->c(Z)Z

    .line 209
    .line 210
    .line 211
    move-result v9

    .line 212
    invoke-virtual {v8, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v15

    .line 216
    or-int/2addr v9, v15

    .line 217
    and-int/lit8 v15, v12, 0x70

    .line 218
    .line 219
    if-ne v15, v4, :cond_9

    .line 220
    .line 221
    move v4, v13

    .line 222
    goto :goto_6

    .line 223
    :cond_9
    move v4, v14

    .line 224
    :goto_6
    or-int/2addr v4, v9

    .line 225
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v9

    .line 229
    if-nez v4, :cond_a

    .line 230
    .line 231
    if-ne v9, v6, :cond_b

    .line 232
    .line 233
    :cond_a
    move-object v4, v1

    .line 234
    goto :goto_7

    .line 235
    :cond_b
    move-object v4, v1

    .line 236
    move-object v15, v3

    .line 237
    goto :goto_8

    .line 238
    :goto_7
    new-instance v1, LVa/u$a;

    .line 239
    .line 240
    const/4 v6, 0x0

    .line 241
    invoke-direct/range {v1 .. v6}, LVa/u$a;-><init>(ZLTa/r;LM0/q;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 242
    .line 243
    .line 244
    move-object v15, v3

    .line 245
    invoke-virtual {v8, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    move-object v9, v1

    .line 249
    :goto_8
    check-cast v9, Loi/p;

    .line 250
    .line 251
    invoke-virtual {v8, v14}, Lz0/q;->Y(Z)V

    .line 252
    .line 253
    .line 254
    invoke-static {v7, v9, v8}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 255
    .line 256
    .line 257
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 258
    .line 259
    const/high16 v2, 0x3f800000    # 1.0f

    .line 260
    .line 261
    invoke-static {v1, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    sget-object v2, LO0/c$a;->e:LO0/e;

    .line 266
    .line 267
    invoke-static {v2, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    iget-wide v5, v8, Lz0/q;->T:J

    .line 272
    .line 273
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 274
    .line 275
    .line 276
    move-result v3

    .line 277
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    invoke-static {v1, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 286
    .line 287
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    .line 290
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 291
    .line 292
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 293
    .line 294
    .line 295
    iget-boolean v7, v8, Lz0/q;->S:Z

    .line 296
    .line 297
    if-eqz v7, :cond_c

    .line 298
    .line 299
    invoke-virtual {v8, v6}, Lz0/q;->H(Loi/a;)V

    .line 300
    .line 301
    .line 302
    goto :goto_9

    .line 303
    :cond_c
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 304
    .line 305
    .line 306
    :goto_9
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 307
    .line 308
    invoke-static {v2, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 309
    .line 310
    .line 311
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 312
    .line 313
    invoke-static {v5, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 314
    .line 315
    .line 316
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 321
    .line 322
    invoke-static {v8, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 323
    .line 324
    .line 325
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 326
    .line 327
    invoke-static {v8, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 328
    .line 329
    .line 330
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 331
    .line 332
    invoke-static {v1, v2, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 333
    .line 334
    .line 335
    const v1, 0x4e2ec779    # 7.3307706E8f

    .line 336
    .line 337
    .line 338
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v4}, LM0/q;->listIterator()Ljava/util/ListIterator;

    .line 342
    .line 343
    .line 344
    move-result-object v16

    .line 345
    :goto_a
    move-object/from16 v1, v16

    .line 346
    .line 347
    check-cast v1, LM0/u;

    .line 348
    .line 349
    invoke-virtual {v1}, LM0/u;->hasNext()Z

    .line 350
    .line 351
    .line 352
    move-result v2

    .line 353
    if-eqz v2, :cond_f

    .line 354
    .line 355
    invoke-virtual {v1}, LM0/u;->next()Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    check-cast v1, LVa/a;

    .line 360
    .line 361
    iget-object v2, v1, LVa/a;->c:Ljava/util/List;

    .line 362
    .line 363
    check-cast v2, Ljava/lang/Iterable;

    .line 364
    .line 365
    const/16 v3, 0xa

    .line 366
    .line 367
    invoke-static {v2, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    invoke-static {v3}, Lbi/G;->n(I)I

    .line 372
    .line 373
    .line 374
    move-result v3

    .line 375
    if-ge v3, v11, :cond_d

    .line 376
    .line 377
    move v3, v11

    .line 378
    :cond_d
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 379
    .line 380
    invoke-direct {v4, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 381
    .line 382
    .line 383
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 388
    .line 389
    .line 390
    move-result v3

    .line 391
    if-eqz v3, :cond_e

    .line 392
    .line 393
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    move-object v5, v3

    .line 398
    check-cast v5, LTa/f;

    .line 399
    .line 400
    iget-object v5, v5, LTa/f;->a:Ljava/lang/String;

    .line 401
    .line 402
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    goto :goto_b

    .line 406
    :cond_e
    and-int/lit8 v9, v12, 0xe

    .line 407
    .line 408
    iget-object v2, v1, LVa/a;->a:LTa/o;

    .line 409
    .line 410
    iget-object v3, v1, LVa/a;->b:LTa/k0;

    .line 411
    .line 412
    move-object v1, v4

    .line 413
    iget-object v4, v15, LTa/r;->c:Lkotlin/Pair;

    .line 414
    .line 415
    iget-object v6, v15, LTa/r;->h:LV0/n;

    .line 416
    .line 417
    iget-object v7, v15, LTa/r;->i:LV0/n;

    .line 418
    .line 419
    iget v5, v15, LTa/r;->d:F

    .line 420
    .line 421
    invoke-static/range {v0 .. v9}, LVa/u;->a(Lkotlin/Pair;Ljava/util/LinkedHashMap;LTa/o;LTa/k0;Lkotlin/Pair;FLV0/n;LV0/n;Lz0/n;I)V

    .line 422
    .line 423
    .line 424
    goto :goto_a

    .line 425
    :cond_f
    invoke-virtual {v8, v14}, Lz0/q;->Y(Z)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 429
    .line 430
    .line 431
    :goto_c
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    if-eqz v1, :cond_10

    .line 436
    .line 437
    new-instance v2, LTa/V;

    .line 438
    .line 439
    const/4 v3, 0x1

    .line 440
    invoke-direct {v2, v0, v15, v10, v3}, LTa/V;-><init>(Ljava/io/Serializable;Ljava/lang/Object;II)V

    .line 441
    .line 442
    .line 443
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 444
    .line 445
    :cond_10
    return-void

    .line 446
    :cond_11
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 447
    .line 448
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 449
    .line 450
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    throw v0
.end method
