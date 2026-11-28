.class public final LK/A0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move/from16 v8, p8

    .line 6
    .line 7
    const v0, 0x441d0e20

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p7

    .line 11
    .line 12
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v9

    .line 16
    and-int/lit8 v0, v8, 0x6

    .line 17
    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    and-int/lit8 v0, v8, 0x8

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v9, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    :goto_0
    if-eqz v0, :cond_1

    .line 34
    .line 35
    const/4 v0, 0x4

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v0, 0x2

    .line 38
    :goto_1
    or-int/2addr v0, v8

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move v0, v8

    .line 41
    :goto_2
    and-int/lit8 v2, v8, 0x30

    .line 42
    .line 43
    if-nez v2, :cond_4

    .line 44
    .line 45
    invoke-virtual {v9, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_3

    .line 50
    .line 51
    const/16 v2, 0x20

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_3
    const/16 v2, 0x10

    .line 55
    .line 56
    :goto_3
    or-int/2addr v0, v2

    .line 57
    :cond_4
    and-int/lit8 v2, p9, 0x4

    .line 58
    .line 59
    if-eqz v2, :cond_6

    .line 60
    .line 61
    or-int/lit16 v0, v0, 0x180

    .line 62
    .line 63
    :cond_5
    move-object/from16 v4, p2

    .line 64
    .line 65
    goto :goto_5

    .line 66
    :cond_6
    and-int/lit16 v4, v8, 0x180

    .line 67
    .line 68
    if-nez v4, :cond_5

    .line 69
    .line 70
    move-object/from16 v4, p2

    .line 71
    .line 72
    invoke-virtual {v9, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_7

    .line 77
    .line 78
    const/16 v5, 0x100

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_7
    const/16 v5, 0x80

    .line 82
    .line 83
    :goto_4
    or-int/2addr v0, v5

    .line 84
    :goto_5
    and-int/lit8 v5, p9, 0x8

    .line 85
    .line 86
    if-eqz v5, :cond_9

    .line 87
    .line 88
    or-int/lit16 v0, v0, 0xc00

    .line 89
    .line 90
    :cond_8
    move-object/from16 v6, p3

    .line 91
    .line 92
    goto :goto_7

    .line 93
    :cond_9
    and-int/lit16 v6, v8, 0xc00

    .line 94
    .line 95
    if-nez v6, :cond_8

    .line 96
    .line 97
    move-object/from16 v6, p3

    .line 98
    .line 99
    invoke-virtual {v9, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v10

    .line 103
    if-eqz v10, :cond_a

    .line 104
    .line 105
    const/16 v10, 0x800

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_a
    const/16 v10, 0x400

    .line 109
    .line 110
    :goto_6
    or-int/2addr v0, v10

    .line 111
    :goto_7
    and-int/lit8 v10, p9, 0x10

    .line 112
    .line 113
    if-eqz v10, :cond_c

    .line 114
    .line 115
    or-int/lit16 v0, v0, 0x6000

    .line 116
    .line 117
    :cond_b
    move-object/from16 v11, p4

    .line 118
    .line 119
    goto :goto_9

    .line 120
    :cond_c
    and-int/lit16 v11, v8, 0x6000

    .line 121
    .line 122
    if-nez v11, :cond_b

    .line 123
    .line 124
    move-object/from16 v11, p4

    .line 125
    .line 126
    invoke-virtual {v9, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v12

    .line 130
    if-eqz v12, :cond_d

    .line 131
    .line 132
    const/16 v12, 0x4000

    .line 133
    .line 134
    goto :goto_8

    .line 135
    :cond_d
    const/16 v12, 0x2000

    .line 136
    .line 137
    :goto_8
    or-int/2addr v0, v12

    .line 138
    :goto_9
    and-int/lit8 v12, p9, 0x20

    .line 139
    .line 140
    const/high16 v13, 0x30000

    .line 141
    .line 142
    if-eqz v12, :cond_f

    .line 143
    .line 144
    or-int/2addr v0, v13

    .line 145
    :cond_e
    move/from16 v13, p5

    .line 146
    .line 147
    goto :goto_b

    .line 148
    :cond_f
    and-int/2addr v13, v8

    .line 149
    if-nez v13, :cond_e

    .line 150
    .line 151
    move/from16 v13, p5

    .line 152
    .line 153
    invoke-virtual {v9, v13}, Lz0/q;->d(F)Z

    .line 154
    .line 155
    .line 156
    move-result v14

    .line 157
    if-eqz v14, :cond_10

    .line 158
    .line 159
    const/high16 v14, 0x20000

    .line 160
    .line 161
    goto :goto_a

    .line 162
    :cond_10
    const/high16 v14, 0x10000

    .line 163
    .line 164
    :goto_a
    or-int/2addr v0, v14

    .line 165
    :goto_b
    and-int/lit8 v14, p9, 0x40

    .line 166
    .line 167
    const/high16 v15, 0x180000

    .line 168
    .line 169
    if-eqz v14, :cond_12

    .line 170
    .line 171
    or-int/2addr v0, v15

    .line 172
    :cond_11
    move-object/from16 v15, p6

    .line 173
    .line 174
    goto :goto_d

    .line 175
    :cond_12
    and-int/2addr v15, v8

    .line 176
    if-nez v15, :cond_11

    .line 177
    .line 178
    move-object/from16 v15, p6

    .line 179
    .line 180
    invoke-virtual {v9, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v16

    .line 184
    if-eqz v16, :cond_13

    .line 185
    .line 186
    const/high16 v16, 0x100000

    .line 187
    .line 188
    goto :goto_c

    .line 189
    :cond_13
    const/high16 v16, 0x80000

    .line 190
    .line 191
    :goto_c
    or-int v0, v0, v16

    .line 192
    .line 193
    :goto_d
    const v16, 0x92493

    .line 194
    .line 195
    .line 196
    and-int v3, v0, v16

    .line 197
    .line 198
    move/from16 v16, v0

    .line 199
    .line 200
    const v0, 0x92492

    .line 201
    .line 202
    .line 203
    const/4 v6, 0x0

    .line 204
    if-eq v3, v0, :cond_14

    .line 205
    .line 206
    const/4 v0, 0x1

    .line 207
    goto :goto_e

    .line 208
    :cond_14
    move v0, v6

    .line 209
    :goto_e
    and-int/lit8 v3, v16, 0x1

    .line 210
    .line 211
    invoke-virtual {v9, v3, v0}, Lz0/q;->s(IZ)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_20

    .line 216
    .line 217
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 218
    .line 219
    if-eqz v2, :cond_15

    .line 220
    .line 221
    move-object v2, v0

    .line 222
    goto :goto_f

    .line 223
    :cond_15
    move-object v2, v4

    .line 224
    :goto_f
    if-eqz v5, :cond_16

    .line 225
    .line 226
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 227
    .line 228
    goto :goto_10

    .line 229
    :cond_16
    move-object/from16 v3, p3

    .line 230
    .line 231
    :goto_10
    if-eqz v10, :cond_17

    .line 232
    .line 233
    sget-object v4, Lm1/k$a;->b:Lm1/k$a$e;

    .line 234
    .line 235
    move-object/from16 v17, v4

    .line 236
    .line 237
    move-object v4, v3

    .line 238
    move-object/from16 v3, v17

    .line 239
    .line 240
    goto :goto_11

    .line 241
    :cond_17
    move-object v4, v3

    .line 242
    move-object v3, v11

    .line 243
    :goto_11
    if-eqz v12, :cond_18

    .line 244
    .line 245
    const/high16 v5, 0x3f800000    # 1.0f

    .line 246
    .line 247
    move/from16 v17, v5

    .line 248
    .line 249
    move-object v5, v4

    .line 250
    move/from16 v4, v17

    .line 251
    .line 252
    goto :goto_12

    .line 253
    :cond_18
    move-object v5, v4

    .line 254
    move v4, v13

    .line 255
    :goto_12
    if-eqz v14, :cond_19

    .line 256
    .line 257
    const/4 v10, 0x0

    .line 258
    move-object/from16 v17, v10

    .line 259
    .line 260
    move-object v10, v5

    .line 261
    move-object/from16 v5, v17

    .line 262
    .line 263
    goto :goto_13

    .line 264
    :cond_19
    move-object v10, v5

    .line 265
    move-object v5, v15

    .line 266
    :goto_13
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 267
    .line 268
    if-eqz v7, :cond_1d

    .line 269
    .line 270
    const v12, 0x7133d784

    .line 271
    .line 272
    .line 273
    invoke-virtual {v9, v12}, Lz0/q;->P(I)V

    .line 274
    .line 275
    .line 276
    and-int/lit8 v12, v16, 0x70

    .line 277
    .line 278
    const/16 v13, 0x20

    .line 279
    .line 280
    if-ne v12, v13, :cond_1a

    .line 281
    .line 282
    const/4 v12, 0x1

    .line 283
    goto :goto_14

    .line 284
    :cond_1a
    move v12, v6

    .line 285
    :goto_14
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v13

    .line 289
    if-nez v12, :cond_1b

    .line 290
    .line 291
    if-ne v13, v11, :cond_1c

    .line 292
    .line 293
    :cond_1b
    new-instance v13, LK/w0;

    .line 294
    .line 295
    const/4 v12, 0x0

    .line 296
    invoke-direct {v13, v7, v12}, LK/w0;-><init>(Ljava/lang/String;I)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v9, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    :cond_1c
    check-cast v13, Loi/l;

    .line 303
    .line 304
    invoke-static {v0, v6, v13}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 309
    .line 310
    .line 311
    goto :goto_15

    .line 312
    :cond_1d
    const v12, 0x713643c2

    .line 313
    .line 314
    .line 315
    invoke-virtual {v9, v12}, Lz0/q;->P(I)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v9, v6}, Lz0/q;->Y(Z)V

    .line 319
    .line 320
    .line 321
    :goto_15
    invoke-interface {v2, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-static {v0}, LKf/f;->g(LO0/i;)LO0/i;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    const/4 v6, 0x2

    .line 330
    move-object v12, v2

    .line 331
    move-object v2, v10

    .line 332
    const/4 v10, 0x1

    .line 333
    invoke-static/range {v0 .. v6}, LS0/r;->a(LO0/i;LZ0/c;LO0/c;Lm1/k;FLV0/z;I)LO0/i;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    if-ne v1, v11, :cond_1e

    .line 342
    .line 343
    sget-object v1, LK/z0;->a:LK/z0;

    .line 344
    .line 345
    invoke-virtual {v9, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    :cond_1e
    check-cast v1, Lm1/a0;

    .line 349
    .line 350
    iget-wide v13, v9, Lz0/q;->T:J

    .line 351
    .line 352
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 353
    .line 354
    .line 355
    move-result v6

    .line 356
    invoke-static {v0, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 361
    .line 362
    .line 363
    move-result-object v11

    .line 364
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 365
    .line 366
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 367
    .line 368
    .line 369
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 370
    .line 371
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 372
    .line 373
    .line 374
    iget-boolean v14, v9, Lz0/q;->S:Z

    .line 375
    .line 376
    if-eqz v14, :cond_1f

    .line 377
    .line 378
    invoke-virtual {v9, v13}, Lz0/q;->H(Loi/a;)V

    .line 379
    .line 380
    .line 381
    goto :goto_16

    .line 382
    :cond_1f
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 383
    .line 384
    .line 385
    :goto_16
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 386
    .line 387
    invoke-static {v1, v13, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 388
    .line 389
    .line 390
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 391
    .line 392
    invoke-static {v11, v1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 393
    .line 394
    .line 395
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 396
    .line 397
    invoke-static {v9, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 398
    .line 399
    .line 400
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 401
    .line 402
    invoke-static {v0, v1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 403
    .line 404
    .line 405
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 410
    .line 411
    invoke-static {v9, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v9, v10}, Lz0/q;->Y(Z)V

    .line 415
    .line 416
    .line 417
    move v6, v4

    .line 418
    move-object v7, v5

    .line 419
    move-object v4, v2

    .line 420
    move-object v5, v3

    .line 421
    move-object v3, v12

    .line 422
    goto :goto_17

    .line 423
    :cond_20
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 424
    .line 425
    .line 426
    move-object v3, v4

    .line 427
    move-object v5, v11

    .line 428
    move v6, v13

    .line 429
    move-object v7, v15

    .line 430
    move-object/from16 v4, p3

    .line 431
    .line 432
    :goto_17
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 433
    .line 434
    .line 435
    move-result-object v10

    .line 436
    if-eqz v10, :cond_21

    .line 437
    .line 438
    new-instance v0, LK/x0;

    .line 439
    .line 440
    move-object/from16 v1, p0

    .line 441
    .line 442
    move-object/from16 v2, p1

    .line 443
    .line 444
    move/from16 v9, p9

    .line 445
    .line 446
    invoke-direct/range {v0 .. v9}, LK/x0;-><init>(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;II)V

    .line 447
    .line 448
    .line 449
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 450
    .line 451
    :cond_21
    return-void
.end method

.method public static final b(Lb1/d;Ljava/lang/String;LO0/i;LV0/r;Lz0/n;II)V
    .locals 10

    .line 1
    sget-object v4, Lm1/k$a;->b:Lm1/k$a$e;

    .line 2
    .line 3
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 4
    .line 5
    invoke-static {p0, p4}, Lb1/o;->b(Lb1/d;Lz0/n;)Lb1/n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    and-int/lit8 p0, p5, 0x70

    .line 10
    .line 11
    const/16 v1, 0x8

    .line 12
    .line 13
    or-int/2addr p0, v1

    .line 14
    and-int/lit16 v1, p5, 0x380

    .line 15
    .line 16
    or-int/2addr p0, v1

    .line 17
    and-int/lit16 v1, p5, 0x1c00

    .line 18
    .line 19
    or-int/2addr p0, v1

    .line 20
    const v1, 0xe000

    .line 21
    .line 22
    .line 23
    and-int/2addr p5, v1

    .line 24
    or-int v8, p0, p5

    .line 25
    .line 26
    const/4 v9, 0x0

    .line 27
    const/high16 v5, 0x3f800000    # 1.0f

    .line 28
    .line 29
    move-object v1, p1

    .line 30
    move-object v2, p2

    .line 31
    move-object v6, p3

    .line 32
    move-object v7, p4

    .line 33
    invoke-static/range {v0 .. v9}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public static final c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V
    .locals 10

    .line 1
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 2
    .line 3
    and-int/lit8 v0, p6, 0x10

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object p3, Lm1/k$a;->b:Lm1/k$a$e;

    .line 8
    .line 9
    :cond_0
    move-object v4, p3

    .line 10
    invoke-interface {p4, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    invoke-interface {p4}, Lz0/n;->A()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez p3, :cond_1

    .line 19
    .line 20
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 21
    .line 22
    if-ne v0, p3, :cond_2

    .line 23
    .line 24
    :cond_1
    const/4 p3, 0x1

    .line 25
    invoke-static {p0, p3}, LZ0/b;->a(LV0/O;I)LZ0/a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {p4, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_2
    check-cast v0, LZ0/a;

    .line 33
    .line 34
    and-int/lit16 p0, p5, 0x380

    .line 35
    .line 36
    const/16 p3, 0x38

    .line 37
    .line 38
    or-int/2addr p0, p3

    .line 39
    const p3, 0xe000

    .line 40
    .line 41
    .line 42
    and-int/2addr p3, p5

    .line 43
    or-int v8, p0, p3

    .line 44
    .line 45
    const/4 v9, 0x0

    .line 46
    const/high16 v5, 0x3f800000    # 1.0f

    .line 47
    .line 48
    const/4 v6, 0x0

    .line 49
    move-object v1, p1

    .line 50
    move-object v2, p2

    .line 51
    move-object v7, p4

    .line 52
    invoke-static/range {v0 .. v9}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
